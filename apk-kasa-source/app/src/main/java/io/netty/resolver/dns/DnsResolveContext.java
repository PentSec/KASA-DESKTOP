package io.netty.resolver.dns;

import androidx.core.location.LocationRequestCompat;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.channel.AddressedEnvelope;
import io.netty.channel.ChannelPromise;
import io.netty.channel.EventLoop;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.handler.codec.dns.DefaultDnsQuestion;
import io.netty.handler.codec.dns.DefaultDnsRecordDecoder;
import io.netty.handler.codec.dns.DnsQuestion;
import io.netty.handler.codec.dns.DnsRawRecord;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.handler.codec.dns.DnsRecordType;
import io.netty.handler.codec.dns.DnsResponse;
import io.netty.handler.codec.dns.DnsResponseCode;
import io.netty.handler.codec.dns.DnsSection;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.Promise;
import io.netty.util.concurrent.a;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.SuppressJava6Requirement;
import io.netty.util.internal.ThrowableUtil;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
abstract class DnsResolveContext<T> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    final DnsRecord[] additionals;
    private int allowedQueries;
    private boolean completeEarly;
    private final int dnsClass;
    private final DnsRecordType[] expectedTypes;
    private List<T> finalResult;
    private final String hostname;
    private final int maxAllowedQueries;
    private final DnsServerAddressStream nameServerAddrs;
    private final Promise<?> originalPromise;
    final DnsNameResolver parent;
    private final Set<Future<AddressedEnvelope<DnsResponse, InetSocketAddress>>> queriesInProgress = Collections.newSetFromMap(new IdentityHashMap());
    private boolean triedCNAME;
    private static final RuntimeException NXDOMAIN_QUERY_FAILED_EXCEPTION = (RuntimeException) ThrowableUtil.unknownStackTrace(DnsResolveContextException.newStatic("No answer found and NXDOMAIN response code returned"), DnsResolveContext.class, "onResponse(..)");
    private static final RuntimeException CNAME_NOT_FOUND_QUERY_FAILED_EXCEPTION = (RuntimeException) ThrowableUtil.unknownStackTrace(DnsResolveContextException.newStatic("No matching CNAME record found"), DnsResolveContext.class, "onResponseCNAME(..)");
    private static final RuntimeException NO_MATCHING_RECORD_QUERY_FAILED_EXCEPTION = (RuntimeException) ThrowableUtil.unknownStackTrace(DnsResolveContextException.newStatic("No matching record type found"), DnsResolveContext.class, "onResponseAorAAAA(..)");
    private static final RuntimeException UNRECOGNIZED_TYPE_QUERY_FAILED_EXCEPTION = (RuntimeException) ThrowableUtil.unknownStackTrace(new RuntimeException("Response type was unrecognized"), DnsResolveContext.class, "onResponse(..)");
    private static final RuntimeException NAME_SERVERS_EXHAUSTED_EXCEPTION = (RuntimeException) ThrowableUtil.unknownStackTrace(DnsResolveContextException.newStatic("No name servers returned an answer"), DnsResolveContext.class, "tryToFinishResolve(..)");

    private static final class AuthoritativeNameServerList {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private AuthoritativeNameServer head;
        private int nameServerCount;
        private final String questionName;

        AuthoritativeNameServerList(String str) {
            this.questionName = str.toLowerCase(Locale.US);
        }

        private static void cache(AuthoritativeNameServer authoritativeNameServer, AuthoritativeDnsServerCache authoritativeDnsServerCache, EventLoop eventLoop) {
            if (authoritativeNameServer.isRootServer()) {
                return;
            }
            authoritativeDnsServerCache.cache(authoritativeNameServer.domainName, authoritativeNameServer.address, authoritativeNameServer.ttl, eventLoop);
        }

        private static void cacheUnresolved(AuthoritativeNameServer authoritativeNameServer, AuthoritativeDnsServerCache authoritativeDnsServerCache, EventLoop eventLoop) {
            authoritativeNameServer.address = InetSocketAddress.createUnresolved(authoritativeNameServer.nsName, 53);
            cache(authoritativeNameServer, authoritativeDnsServerCache, eventLoop);
        }

        void add(DnsRecord dnsRecord) {
            String strDecodeDomainName;
            if (dnsRecord.type() != DnsRecordType.NS || !(dnsRecord instanceof DnsRawRecord) || this.questionName.length() < dnsRecord.name().length()) {
                return;
            }
            String lowerCase = dnsRecord.name().toLowerCase(Locale.US);
            int length = lowerCase.length() - 1;
            int length2 = this.questionName.length() - 1;
            int i11 = 0;
            while (length >= 0) {
                char cCharAt = lowerCase.charAt(length);
                if (this.questionName.charAt(length2) != cCharAt) {
                    return;
                }
                if (cCharAt == '.') {
                    i11++;
                }
                length--;
                length2--;
            }
            AuthoritativeNameServer authoritativeNameServer = this.head;
            if ((authoritativeNameServer != null && authoritativeNameServer.dots > i11) || (strDecodeDomainName = DnsResolveContext.decodeDomainName(((ByteBufHolder) dnsRecord).content())) == null) {
                return;
            }
            AuthoritativeNameServer authoritativeNameServer2 = this.head;
            if (authoritativeNameServer2 == null || authoritativeNameServer2.dots < i11) {
                this.nameServerCount = 1;
                this.head = new AuthoritativeNameServer(i11, dnsRecord.timeToLive(), lowerCase, strDecodeDomainName);
            } else {
                if (this.head.dots != i11) {
                    return;
                }
                AuthoritativeNameServer authoritativeNameServer3 = this.head;
                while (true) {
                    AuthoritativeNameServer authoritativeNameServer4 = authoritativeNameServer3.next;
                    if (authoritativeNameServer4 == null) {
                        authoritativeNameServer3.next = new AuthoritativeNameServer(i11, dnsRecord.timeToLive(), lowerCase, strDecodeDomainName);
                        this.nameServerCount++;
                        return;
                    }
                    authoritativeNameServer3 = authoritativeNameServer4;
                }
            }
        }

        List<InetSocketAddress> addressList() {
            ArrayList arrayList = new ArrayList(this.nameServerCount);
            for (AuthoritativeNameServer authoritativeNameServer = this.head; authoritativeNameServer != null; authoritativeNameServer = authoritativeNameServer.next) {
                if (authoritativeNameServer.address != null) {
                    arrayList.add(authoritativeNameServer.address);
                }
            }
            return arrayList;
        }

        void handleWithAdditional(DnsNameResolver dnsNameResolver, DnsRecord dnsRecord, AuthoritativeDnsServerCache authoritativeDnsServerCache) {
            AuthoritativeNameServer authoritativeNameServer = this.head;
            String strName = dnsRecord.name();
            InetAddress inetAddressDecodeAddress = DnsAddressDecoder.decodeAddress(dnsRecord, strName, dnsNameResolver.isDecodeIdn());
            if (inetAddressDecodeAddress == null) {
                return;
            }
            while (authoritativeNameServer != null) {
                if (authoritativeNameServer.nsName.equalsIgnoreCase(strName)) {
                    if (authoritativeNameServer.address != null) {
                        while (true) {
                            AuthoritativeNameServer authoritativeNameServer2 = authoritativeNameServer.next;
                            if (authoritativeNameServer2 == null || !authoritativeNameServer2.isCopy) {
                                break;
                            } else {
                                authoritativeNameServer = authoritativeNameServer2;
                            }
                        }
                        AuthoritativeNameServer authoritativeNameServer3 = new AuthoritativeNameServer(authoritativeNameServer);
                        authoritativeNameServer3.next = authoritativeNameServer.next;
                        authoritativeNameServer.next = authoritativeNameServer3;
                        this.nameServerCount++;
                        authoritativeNameServer = authoritativeNameServer3;
                    }
                    authoritativeNameServer.update(dnsNameResolver.newRedirectServerAddress(inetAddressDecodeAddress), dnsRecord.timeToLive());
                    cache(authoritativeNameServer, authoritativeDnsServerCache, dnsNameResolver.executor());
                    return;
                }
                authoritativeNameServer = authoritativeNameServer.next;
            }
        }

        void handleWithoutAdditionals(DnsNameResolver dnsNameResolver, DnsCache dnsCache, AuthoritativeDnsServerCache authoritativeDnsServerCache) {
            InetAddress inetAddressAddress;
            AuthoritativeNameServer authoritativeNameServer = this.head;
            while (authoritativeNameServer != null) {
                if (authoritativeNameServer.address == null) {
                    cacheUnresolved(authoritativeNameServer, authoritativeDnsServerCache, dnsNameResolver.executor());
                    List<? extends DnsCacheEntry> list = dnsCache.get(authoritativeNameServer.nsName, null);
                    if (list != null && !list.isEmpty() && (inetAddressAddress = list.get(0).address()) != null) {
                        authoritativeNameServer.update(dnsNameResolver.newRedirectServerAddress(inetAddressAddress));
                        int i11 = 1;
                        while (i11 < list.size()) {
                            InetAddress inetAddressAddress2 = list.get(i11).address();
                            AuthoritativeNameServer authoritativeNameServer2 = new AuthoritativeNameServer(authoritativeNameServer);
                            authoritativeNameServer2.next = authoritativeNameServer.next;
                            authoritativeNameServer.next = authoritativeNameServer2;
                            authoritativeNameServer2.update(dnsNameResolver.newRedirectServerAddress(inetAddressAddress2));
                            this.nameServerCount++;
                            i11++;
                            authoritativeNameServer = authoritativeNameServer2;
                        }
                    }
                }
                authoritativeNameServer = authoritativeNameServer.next;
            }
        }

        boolean isEmpty() {
            return this.nameServerCount == 0;
        }
    }

    private final class CombinedDnsServerAddressStream implements DnsServerAddressStream {
        private final DnsServerAddressStream originalStream;
        private final InetSocketAddress replaced;
        private Iterator<InetAddress> resolved;
        private final List<InetAddress> resolvedAddresses;

        CombinedDnsServerAddressStream(InetSocketAddress inetSocketAddress, List<InetAddress> list, DnsServerAddressStream dnsServerAddressStream) {
            this.replaced = inetSocketAddress;
            this.resolvedAddresses = list;
            this.originalStream = dnsServerAddressStream;
            this.resolved = list.iterator();
        }

        private InetSocketAddress nextResolved0() {
            return DnsResolveContext.this.parent.newRedirectServerAddress(this.resolved.next());
        }

        @Override // io.netty.resolver.dns.DnsServerAddressStream
        public DnsServerAddressStream duplicate() {
            return new CombinedDnsServerAddressStream(this.replaced, this.resolvedAddresses, this.originalStream.duplicate());
        }

        @Override // io.netty.resolver.dns.DnsServerAddressStream
        public InetSocketAddress next() {
            if (this.resolved.hasNext()) {
                return nextResolved0();
            }
            InetSocketAddress next = this.originalStream.next();
            if (!next.equals(this.replaced)) {
                return next;
            }
            this.resolved = this.resolvedAddresses.iterator();
            return nextResolved0();
        }

        @Override // io.netty.resolver.dns.DnsServerAddressStream
        public int size() {
            return (this.originalStream.size() + this.resolvedAddresses.size()) - 1;
        }
    }

    private static final class DnsAddressStreamList extends AbstractList<InetSocketAddress> {
        private List<InetSocketAddress> addresses;
        private final DnsServerAddressStream duplicate;

        DnsAddressStreamList(DnsServerAddressStream dnsServerAddressStream) {
            this.duplicate = dnsServerAddressStream.duplicate();
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<InetSocketAddress> iterator() {
            return new Iterator<InetSocketAddress>() { // from class: io.netty.resolver.dns.DnsResolveContext.DnsAddressStreamList.1

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                private int f78769i;
                private final DnsServerAddressStream stream;

                {
                    this.stream = DnsAddressStreamList.this.duplicate.duplicate();
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.f78769i < this.stream.size();
                }

                @Override // java.util.Iterator
                public void remove() {
                    throw new UnsupportedOperationException();
                }

                @Override // java.util.Iterator
                public InetSocketAddress next() {
                    if (!hasNext()) {
                        throw new NoSuchElementException();
                    }
                    this.f78769i++;
                    return this.stream.next();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.duplicate.size();
        }

        @Override // java.util.AbstractList, java.util.List
        public InetSocketAddress get(int i11) {
            if (this.addresses == null) {
                DnsServerAddressStream dnsServerAddressStreamDuplicate = this.duplicate.duplicate();
                this.addresses = new ArrayList(size());
                for (int i12 = 0; i12 < dnsServerAddressStreamDuplicate.size(); i12++) {
                    this.addresses.add(dnsServerAddressStreamDuplicate.next());
                }
            }
            return this.addresses.get(i11);
        }
    }

    static final class DnsResolveContextException extends RuntimeException {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        private DnsResolveContextException(String str) {
            super(str);
        }

        static DnsResolveContextException newStatic(String str) {
            return PlatformDependent.javaVersion() >= 7 ? new DnsResolveContextException(str, true) : new DnsResolveContextException(str);
        }

        @SuppressJava6Requirement(reason = "uses Java 7+ Exception.<init>(String, Throwable, boolean, boolean) but is guarded by version checks")
        private DnsResolveContextException(String str, boolean z11) {
            super(str, null, false, true);
        }
    }

    private static final class RedirectAuthoritativeDnsServerCache implements AuthoritativeDnsServerCache {
        private final AuthoritativeDnsServerCache wrapped;

        RedirectAuthoritativeDnsServerCache(AuthoritativeDnsServerCache authoritativeDnsServerCache) {
            this.wrapped = authoritativeDnsServerCache;
        }

        @Override // io.netty.resolver.dns.AuthoritativeDnsServerCache
        public void cache(String str, InetSocketAddress inetSocketAddress, long j11, EventLoop eventLoop) {
            this.wrapped.cache(str, inetSocketAddress, j11, eventLoop);
        }

        @Override // io.netty.resolver.dns.AuthoritativeDnsServerCache
        public void clear() {
            this.wrapped.clear();
        }

        @Override // io.netty.resolver.dns.AuthoritativeDnsServerCache
        public DnsServerAddressStream get(String str) {
            return null;
        }

        @Override // io.netty.resolver.dns.AuthoritativeDnsServerCache
        public boolean clear(String str) {
            return this.wrapped.clear(str);
        }
    }

    DnsResolveContext(DnsNameResolver dnsNameResolver, Promise<?> promise, String str, int i11, DnsRecordType[] dnsRecordTypeArr, DnsRecord[] dnsRecordArr, DnsServerAddressStream dnsServerAddressStream) {
        this.parent = dnsNameResolver;
        this.originalPromise = promise;
        this.hostname = str;
        this.dnsClass = i11;
        this.expectedTypes = dnsRecordTypeArr;
        this.additionals = dnsRecordArr;
        this.nameServerAddrs = (DnsServerAddressStream) ObjectUtil.checkNotNull(dnsServerAddressStream, "nameServerAddrs");
        int iMaxQueriesPerResolve = dnsNameResolver.maxQueriesPerResolve();
        this.maxAllowedQueries = iMaxQueriesPerResolve;
        this.allowedQueries = iMaxQueriesPerResolve;
    }

    private static Map<String, String> buildAliasMap(DnsResponse dnsResponse, DnsCnameCache dnsCnameCache, EventLoop eventLoop) {
        String strDecodeDomainName;
        int iCount = dnsResponse.count(DnsSection.ANSWER);
        HashMap map = null;
        for (int i11 = 0; i11 < iCount; i11++) {
            DnsRecord dnsRecordRecordAt = dnsResponse.recordAt(DnsSection.ANSWER, i11);
            if (dnsRecordRecordAt.type() == DnsRecordType.CNAME && (dnsRecordRecordAt instanceof DnsRawRecord) && (strDecodeDomainName = decodeDomainName(((ByteBufHolder) dnsRecordRecordAt).content())) != null) {
                if (map == null) {
                    map = new HashMap(Math.min(8, iCount));
                }
                String strName = dnsRecordRecordAt.name();
                Locale locale = Locale.US;
                String lowerCase = strName.toLowerCase(locale);
                String lowerCase2 = strDecodeDomainName.toLowerCase(locale);
                String strHostnameWithDot = hostnameWithDot(lowerCase);
                String strHostnameWithDot2 = hostnameWithDot(lowerCase2);
                if (!strHostnameWithDot.equalsIgnoreCase(strHostnameWithDot2)) {
                    dnsCnameCache.cache(strHostnameWithDot, strHostnameWithDot2, dnsRecordRecordAt.timeToLive(), eventLoop);
                    map.put(lowerCase, lowerCase2);
                }
            }
        }
        return map != null ? map : Collections.emptyMap();
    }

    private static void checkCnameLoop(String str, String str2, String str3) throws UnknownHostException {
        if (str2.equals(str3)) {
            throw new UnknownHostException("CNAME loop detected for '" + str + '\'');
        }
    }

    static String cnameResolveFromCache(DnsCnameCache dnsCnameCache, String str) throws UnknownHostException {
        String str2 = dnsCnameCache.get(hostnameWithDot(str));
        if (str2 == null) {
            return str;
        }
        String str3 = dnsCnameCache.get(hostnameWithDot(str2));
        if (str3 == null) {
            return str2;
        }
        checkCnameLoop(str, str2, str3);
        return cnameResolveFromCacheLoop(dnsCnameCache, str, str2, str3);
    }

    private static String cnameResolveFromCacheLoop(DnsCnameCache dnsCnameCache, String str, String str2, String str3) throws UnknownHostException {
        boolean z11 = false;
        while (true) {
            String str4 = dnsCnameCache.get(hostnameWithDot(str3));
            if (str4 == null) {
                return str3;
            }
            checkCnameLoop(str, str2, str4);
            if (z11) {
                str2 = dnsCnameCache.get(str2);
            }
            z11 = !z11;
            str3 = str4;
        }
    }

    static String decodeDomainName(ByteBuf byteBuf) {
        byteBuf.markReaderIndex();
        try {
            String strDecodeName = DefaultDnsRecordDecoder.decodeName(byteBuf);
            byteBuf.resetReaderIndex();
            return strDecodeName;
        } catch (CorruptedFrameException unused) {
            byteBuf.resetReaderIndex();
            return null;
        } catch (Throwable th2) {
            byteBuf.resetReaderIndex();
            throw th2;
        }
    }

    private static AuthoritativeNameServerList extractAuthoritativeNameServers(String str, DnsResponse dnsResponse) {
        int iCount = dnsResponse.count(DnsSection.AUTHORITY);
        if (iCount == 0) {
            return null;
        }
        AuthoritativeNameServerList authoritativeNameServerList = new AuthoritativeNameServerList(str);
        for (int i11 = 0; i11 < iCount; i11++) {
            authoritativeNameServerList.add(dnsResponse.recordAt(DnsSection.AUTHORITY, i11));
        }
        if (authoritativeNameServerList.isEmpty()) {
            return null;
        }
        return authoritativeNameServerList;
    }

    private void finishResolve(Promise<List<T>> promise, Throwable th2) {
        if (!this.completeEarly && !this.queriesInProgress.isEmpty()) {
            Iterator<Future<AddressedEnvelope<DnsResponse, InetSocketAddress>>> it = this.queriesInProgress.iterator();
            while (it.hasNext()) {
                Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> next = it.next();
                it.remove();
                next.cancel(false);
            }
        }
        if (this.finalResult != null) {
            if (promise.isDone()) {
                return;
            }
            DnsNameResolver.trySuccess(promise, filterResults(this.finalResult));
            return;
        }
        int i11 = this.maxAllowedQueries - this.allowedQueries;
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append("failed to resolve '");
        sb2.append(this.hostname);
        sb2.append('\'');
        if (i11 > 1) {
            if (i11 < this.maxAllowedQueries) {
                sb2.append(" after ");
                sb2.append(i11);
                sb2.append(" queries ");
            } else {
                sb2.append(". Exceeded max queries per resolve ");
                sb2.append(this.maxAllowedQueries);
                sb2.append(' ');
            }
        }
        UnknownHostException unknownHostException = new UnknownHostException(sb2.toString());
        if (th2 == null) {
            cache(this.hostname, this.additionals, unknownHostException);
        } else {
            unknownHostException.initCause(th2);
        }
        promise.tryFailure(unknownHostException);
    }

    private void followCname(DnsQuestion dnsQuestion, String str, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise<List<T>> promise) {
        try {
            String strCnameResolveFromCache = cnameResolveFromCache(cnameCache(), str);
            DnsServerAddressStream nameServers = getNameServers(strCnameResolveFromCache);
            DefaultDnsQuestion defaultDnsQuestion = new DefaultDnsQuestion(strCnameResolveFromCache, dnsQuestion.type(), this.dnsClass);
            query(nameServers, 0, defaultDnsQuestion, dnsQueryLifecycleObserver.queryCNAMEd(defaultDnsQuestion), true, promise, null);
        } catch (Throwable th2) {
            dnsQueryLifecycleObserver.queryFailed(th2);
            PlatformDependent.throwException(th2);
        }
    }

    private DnsServerAddressStream getNameServers(String str) {
        DnsServerAddressStream nameServersFromCache = getNameServersFromCache(str);
        return nameServersFromCache == null ? this.parent.newNameServerAddressStream(str) : nameServersFromCache;
    }

    private DnsServerAddressStream getNameServersFromCache(String str) {
        DnsServerAddressStream dnsServerAddressStream;
        int length = str.length();
        if (length == 0) {
            return null;
        }
        if (str.charAt(length - 1) != '.') {
            str = str + ".";
        }
        int iIndexOf = str.indexOf(46);
        if (iIndexOf == str.length() - 1) {
            return null;
        }
        do {
            str = str.substring(iIndexOf + 1);
            iIndexOf = str.indexOf(46);
            if (iIndexOf <= 0 || iIndexOf == str.length() - 1) {
                return null;
            }
            dnsServerAddressStream = authoritativeDnsServerCache().get(str);
        } while (dnsServerAddressStream == null);
        return dnsServerAddressStream;
    }

    private boolean handleRedirect(DnsQuestion dnsQuestion, AddressedEnvelope<DnsResponse, InetSocketAddress> addressedEnvelope, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise<List<T>> promise) {
        AuthoritativeNameServerList authoritativeNameServerListExtractAuthoritativeNameServers;
        DnsResponse dnsResponseContent = addressedEnvelope.content();
        if (dnsResponseContent.count(DnsSection.ANSWER) == 0 && (authoritativeNameServerListExtractAuthoritativeNameServers = extractAuthoritativeNameServers(dnsQuestion.name(), dnsResponseContent)) != null) {
            int iCount = dnsResponseContent.count(DnsSection.ADDITIONAL);
            AuthoritativeDnsServerCache authoritativeDnsServerCache = authoritativeDnsServerCache();
            for (int i11 = 0; i11 < iCount; i11++) {
                DnsRecord dnsRecordRecordAt = dnsResponseContent.recordAt(DnsSection.ADDITIONAL, i11);
                if ((dnsRecordRecordAt.type() != DnsRecordType.A || this.parent.supportsARecords()) && (dnsRecordRecordAt.type() != DnsRecordType.AAAA || this.parent.supportsAAAARecords())) {
                    authoritativeNameServerListExtractAuthoritativeNameServers.handleWithAdditional(this.parent, dnsRecordRecordAt, authoritativeDnsServerCache);
                }
            }
            authoritativeNameServerListExtractAuthoritativeNameServers.handleWithoutAdditionals(this.parent, resolveCache(), authoritativeDnsServerCache);
            DnsServerAddressStream dnsServerAddressStreamNewRedirectDnsServerStream = this.parent.newRedirectDnsServerStream(dnsQuestion.name(), authoritativeNameServerListExtractAuthoritativeNameServers.addressList());
            if (dnsServerAddressStreamNewRedirectDnsServerStream != null) {
                query(dnsServerAddressStreamNewRedirectDnsServerStream, 0, dnsQuestion, dnsQueryLifecycleObserver.queryRedirected(new DnsAddressStreamList(dnsServerAddressStreamNewRedirectDnsServerStream)), true, promise, null);
                return true;
            }
        }
        return false;
    }

    private boolean hasNDots() {
        int i11 = 0;
        for (int length = this.hostname.length() - 1; length >= 0; length--) {
            if (this.hostname.charAt(length) == '.' && (i11 = i11 + 1) >= this.parent.ndots()) {
                return true;
            }
        }
        return false;
    }

    private static String hostnameWithDot(String str) {
        if (StringUtil.endsWith(str, '.')) {
            return str;
        }
        return str + '.';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void internalResolve(String str, Promise<List<T>> promise) {
        try {
            String strCnameResolveFromCache = cnameResolveFromCache(cnameCache(), str);
            try {
                DnsServerAddressStream nameServers = getNameServers(strCnameResolveFromCache);
                int length = this.expectedTypes.length - 1;
                for (int i11 = 0; i11 < length; i11++) {
                    if (!query(strCnameResolveFromCache, this.expectedTypes[i11], nameServers.duplicate(), false, promise)) {
                        return;
                    }
                }
                query(strCnameResolveFromCache, this.expectedTypes[length], nameServers, false, promise);
            } finally {
                this.parent.flushQueries();
            }
        } catch (Throwable th2) {
            promise.tryFailure(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DnsQueryLifecycleObserver newDnsQueryLifecycleObserver(DnsQuestion dnsQuestion) {
        return this.parent.dnsQueryLifecycleObserverFactory().newDnsQueryLifecycleObserver(dnsQuestion);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void onExpectedResponse(io.netty.handler.codec.dns.DnsQuestion r16, io.netty.channel.AddressedEnvelope<io.netty.handler.codec.dns.DnsResponse, java.net.InetSocketAddress> r17, io.netty.resolver.dns.DnsQueryLifecycleObserver r18, io.netty.util.concurrent.Promise<java.util.List<T>> r19) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.resolver.dns.DnsResolveContext.onExpectedResponse(io.netty.handler.codec.dns.DnsQuestion, io.netty.channel.AddressedEnvelope, io.netty.resolver.dns.DnsQueryLifecycleObserver, io.netty.util.concurrent.Promise):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onResponse(DnsServerAddressStream dnsServerAddressStream, int i11, DnsQuestion dnsQuestion, AddressedEnvelope<DnsResponse, InetSocketAddress> addressedEnvelope, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise<List<T>> promise) {
        try {
            DnsResponse dnsResponseContent = addressedEnvelope.content();
            DnsResponseCode dnsResponseCodeCode = dnsResponseContent.code();
            if (dnsResponseCodeCode != DnsResponseCode.NOERROR) {
                if (dnsResponseCodeCode != DnsResponseCode.NXDOMAIN) {
                    query(dnsServerAddressStream, i11 + 1, dnsQuestion, dnsQueryLifecycleObserver.queryNoAnswer(dnsResponseCodeCode), true, promise, null);
                } else {
                    dnsQueryLifecycleObserver.queryFailed(NXDOMAIN_QUERY_FAILED_EXCEPTION);
                    if (!dnsResponseContent.isAuthoritativeAnswer()) {
                        query(dnsServerAddressStream, i11 + 1, dnsQuestion, newDnsQueryLifecycleObserver(dnsQuestion), true, promise, null);
                    }
                }
                return;
            }
            if (handleRedirect(dnsQuestion, addressedEnvelope, dnsQueryLifecycleObserver, promise)) {
                return;
            }
            DnsRecordType dnsRecordTypeType = dnsQuestion.type();
            if (dnsRecordTypeType == DnsRecordType.CNAME) {
                onResponseCNAME(dnsQuestion, buildAliasMap(addressedEnvelope.content(), cnameCache(), this.parent.executor()), dnsQueryLifecycleObserver, promise);
                return;
            }
            for (DnsRecordType dnsRecordType : this.expectedTypes) {
                if (dnsRecordTypeType == dnsRecordType) {
                    onExpectedResponse(dnsQuestion, addressedEnvelope, dnsQueryLifecycleObserver, promise);
                    return;
                }
            }
            dnsQueryLifecycleObserver.queryFailed(UNRECOGNIZED_TYPE_QUERY_FAILED_EXCEPTION);
        } finally {
            ReferenceCountUtil.safeRelease(addressedEnvelope);
        }
    }

    private void onResponseCNAME(DnsQuestion dnsQuestion, Map<String, String> map, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise<List<T>> promise) {
        String strRemove;
        String lowerCase = dnsQuestion.name().toLowerCase(Locale.US);
        boolean z11 = false;
        while (!map.isEmpty() && (strRemove = map.remove(lowerCase)) != null) {
            z11 = true;
            lowerCase = strRemove;
        }
        if (z11) {
            followCname(dnsQuestion, lowerCase, dnsQueryLifecycleObserver, promise);
        } else {
            dnsQueryLifecycleObserver.queryFailed(CNAME_NOT_FOUND_QUERY_FAILED_EXCEPTION);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void query(final DnsServerAddressStream dnsServerAddressStream, final int i11, final DnsQuestion dnsQuestion, final DnsQueryLifecycleObserver dnsQueryLifecycleObserver, boolean z11, final Promise<List<T>> promise, Throwable th2) {
        if (!this.completeEarly && i11 < dnsServerAddressStream.size() && this.allowedQueries != 0 && !this.originalPromise.isCancelled() && !promise.isCancelled()) {
            this.allowedQueries--;
            InetSocketAddress next = dnsServerAddressStream.next();
            if (next.isUnresolved()) {
                queryUnresolvedNameServer(next, dnsServerAddressStream, i11, dnsQuestion, dnsQueryLifecycleObserver, promise, th2);
                return;
            }
            ChannelPromise channelPromiseNewPromise = this.parent.f78767ch.newPromise();
            Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> futureQuery0 = this.parent.query0(next, dnsQuestion, this.additionals, z11, channelPromiseNewPromise, this.parent.f78767ch.eventLoop().newPromise());
            this.queriesInProgress.add(futureQuery0);
            dnsQueryLifecycleObserver.queryWritten(next, channelPromiseNewPromise);
            futureQuery0.addListener(new a<AddressedEnvelope<DnsResponse, InetSocketAddress>>() { // from class: io.netty.resolver.dns.DnsResolveContext.2
                @Override // io.netty.util.concurrent.GenericFutureListener
                public void operationComplete(Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> future) {
                    DnsResolveContext.this.queriesInProgress.remove(future);
                    if (promise.isDone() || future.isCancelled()) {
                        dnsQueryLifecycleObserver.queryCancelled(DnsResolveContext.this.allowedQueries);
                        AddressedEnvelope<DnsResponse, InetSocketAddress> now = future.getNow();
                        if (now != null) {
                            now.release();
                            return;
                        }
                        return;
                    }
                    Throwable thCause = future.cause();
                    try {
                        if (thCause == null) {
                            DnsResolveContext.this.onResponse(dnsServerAddressStream, i11, dnsQuestion, future.getNow(), dnsQueryLifecycleObserver, promise);
                        } else {
                            dnsQueryLifecycleObserver.queryFailed(thCause);
                            DnsResolveContext dnsResolveContext = DnsResolveContext.this;
                            DnsServerAddressStream dnsServerAddressStream2 = dnsServerAddressStream;
                            int i12 = i11 + 1;
                            DnsQuestion dnsQuestion2 = dnsQuestion;
                            dnsResolveContext.query(dnsServerAddressStream2, i12, dnsQuestion2, dnsResolveContext.newDnsQueryLifecycleObserver(dnsQuestion2), true, promise, thCause);
                        }
                    } finally {
                        DnsResolveContext.this.tryToFinishResolve(dnsServerAddressStream, i11, dnsQuestion, NoopDnsQueryLifecycleObserver.INSTANCE, promise, thCause);
                    }
                }
            });
            return;
        }
        tryToFinishResolve(dnsServerAddressStream, i11, dnsQuestion, dnsQueryLifecycleObserver, promise, th2);
    }

    private void queryUnresolvedNameServer(final InetSocketAddress inetSocketAddress, final DnsServerAddressStream dnsServerAddressStream, final int i11, final DnsQuestion dnsQuestion, final DnsQueryLifecycleObserver dnsQueryLifecycleObserver, final Promise<List<T>> promise, final Throwable th2) {
        String hostString = PlatformDependent.javaVersion() >= 7 ? inetSocketAddress.getHostString() : inetSocketAddress.getHostName();
        final Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> futureNewSucceededFuture = this.parent.executor().newSucceededFuture(null);
        this.queriesInProgress.add(futureNewSucceededFuture);
        Promise<List<T>> promiseNewPromise = this.parent.executor().newPromise();
        promiseNewPromise.addListener((GenericFutureListener<? extends Future<? super List<T>>>) new a<List<InetAddress>>() { // from class: io.netty.resolver.dns.DnsResolveContext.3
            @Override // io.netty.util.concurrent.GenericFutureListener
            public void operationComplete(Future<List<InetAddress>> future) {
                DnsResolveContext.this.queriesInProgress.remove(futureNewSucceededFuture);
                if (!future.isSuccess()) {
                    DnsResolveContext.this.query(dnsServerAddressStream, i11 + 1, dnsQuestion, dnsQueryLifecycleObserver, true, promise, th2);
                    return;
                }
                DnsResolveContext.this.query(new CombinedDnsServerAddressStream(inetSocketAddress, future.getNow(), dnsServerAddressStream), i11, dnsQuestion, dnsQueryLifecycleObserver, true, promise, th2);
            }
        });
        DnsCache dnsCacheResolveCache = resolveCache();
        if (DnsNameResolver.doResolveAllCached(hostString, this.additionals, promiseNewPromise, dnsCacheResolveCache, this.parent.resolvedInternetProtocolFamiliesUnsafe())) {
            return;
        }
        DnsNameResolver dnsNameResolver = this.parent;
        new DnsAddressResolveContext(dnsNameResolver, this.originalPromise, hostString, this.additionals, dnsNameResolver.newNameServerAddressStream(hostString), dnsCacheResolveCache, redirectAuthoritativeDnsServerCache(authoritativeDnsServerCache()), false).resolve(promiseNewPromise);
    }

    private static AuthoritativeDnsServerCache redirectAuthoritativeDnsServerCache(AuthoritativeDnsServerCache authoritativeDnsServerCache) {
        return authoritativeDnsServerCache instanceof RedirectAuthoritativeDnsServerCache ? authoritativeDnsServerCache : new RedirectAuthoritativeDnsServerCache(authoritativeDnsServerCache);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryToFinishResolve(DnsServerAddressStream dnsServerAddressStream, int i11, DnsQuestion dnsQuestion, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise<List<T>> promise, Throwable th2) {
        if (!this.completeEarly && !this.queriesInProgress.isEmpty()) {
            dnsQueryLifecycleObserver.queryCancelled(this.allowedQueries);
            return;
        }
        if (this.finalResult != null) {
            dnsQueryLifecycleObserver.queryCancelled(this.allowedQueries);
        } else {
            if (i11 < dnsServerAddressStream.size()) {
                if (dnsQueryLifecycleObserver == NoopDnsQueryLifecycleObserver.INSTANCE) {
                    query(dnsServerAddressStream, 1 + i11, dnsQuestion, newDnsQueryLifecycleObserver(dnsQuestion), true, promise, th2);
                    return;
                } else {
                    query(dnsServerAddressStream, 1 + i11, dnsQuestion, dnsQueryLifecycleObserver, true, promise, th2);
                    return;
                }
            }
            dnsQueryLifecycleObserver.queryFailed(NAME_SERVERS_EXHAUSTED_EXCEPTION);
            if (th2 == null && !this.triedCNAME) {
                this.triedCNAME = true;
                String str = this.hostname;
                query(str, DnsRecordType.CNAME, getNameServers(str), true, promise);
                return;
            }
        }
        finishResolve(promise, th2);
    }

    AuthoritativeDnsServerCache authoritativeDnsServerCache() {
        return this.parent.authoritativeDnsServerCache();
    }

    abstract void cache(String str, DnsRecord[] dnsRecordArr, DnsRecord dnsRecord, T t11);

    abstract void cache(String str, DnsRecord[] dnsRecordArr, UnknownHostException unknownHostException);

    DnsCnameCache cnameCache() {
        return this.parent.cnameCache();
    }

    abstract T convertRecord(DnsRecord dnsRecord, String str, DnsRecord[] dnsRecordArr, EventLoop eventLoop);

    void doSearchDomainQuery(String str, Promise<List<T>> promise) {
        newResolverContext(this.parent, this.originalPromise, str, this.dnsClass, this.expectedTypes, this.additionals, this.nameServerAddrs).internalResolve(str, promise);
    }

    abstract List<T> filterResults(List<T> list);

    abstract boolean isCompleteEarly(T t11);

    abstract boolean isDuplicateAllowed();

    abstract DnsResolveContext<T> newResolverContext(DnsNameResolver dnsNameResolver, Promise<?> promise, String str, int i11, DnsRecordType[] dnsRecordTypeArr, DnsRecord[] dnsRecordArr, DnsServerAddressStream dnsServerAddressStream);

    void resolve(Promise<List<T>> promise) {
        String str;
        String[] strArrSearchDomains = this.parent.searchDomains();
        if (strArrSearchDomains.length == 0 || this.parent.ndots() == 0 || StringUtil.endsWith(this.hostname, '.')) {
            internalResolve(this.hostname, promise);
            return;
        }
        boolean zHasNDots = hasNDots();
        if (zHasNDots) {
            str = this.hostname;
        } else {
            str = this.hostname + '.' + strArrSearchDomains[0];
        }
        int i11 = !zHasNDots ? 1 : 0;
        Promise<List<T>> promiseNewPromise = this.parent.executor().newPromise();
        promiseNewPromise.addListener((GenericFutureListener<? extends Future<? super List<T>>>) new a<List<T>>(i11, promise, strArrSearchDomains, zHasNDots) { // from class: io.netty.resolver.dns.DnsResolveContext.1
            private int searchDomainIdx;
            final /* synthetic */ int val$initialSearchDomainIdx;
            final /* synthetic */ Promise val$promise;
            final /* synthetic */ String[] val$searchDomains;
            final /* synthetic */ boolean val$startWithoutSearchDomain;

            {
                this.val$initialSearchDomainIdx = i11;
                this.val$promise = promise;
                this.val$searchDomains = strArrSearchDomains;
                this.val$startWithoutSearchDomain = zHasNDots;
                this.searchDomainIdx = i11;
            }

            @Override // io.netty.util.concurrent.GenericFutureListener
            public void operationComplete(Future<List<T>> future) {
                Throwable thCause = future.cause();
                if (thCause == null) {
                    this.val$promise.trySuccess(future.getNow());
                    return;
                }
                if (DnsNameResolver.isTransportOrTimeoutError(thCause)) {
                    this.val$promise.tryFailure(new SearchDomainUnknownHostException(thCause, DnsResolveContext.this.hostname));
                    return;
                }
                if (this.searchDomainIdx >= this.val$searchDomains.length) {
                    if (this.val$startWithoutSearchDomain) {
                        this.val$promise.tryFailure(new SearchDomainUnknownHostException(thCause, DnsResolveContext.this.hostname));
                        return;
                    } else {
                        DnsResolveContext dnsResolveContext = DnsResolveContext.this;
                        dnsResolveContext.internalResolve(dnsResolveContext.hostname, this.val$promise);
                        return;
                    }
                }
                Promise<List<T>> promiseNewPromise2 = DnsResolveContext.this.parent.executor().newPromise();
                promiseNewPromise2.addListener((GenericFutureListener<? extends Future<? super List<T>>>) this);
                DnsResolveContext dnsResolveContext2 = DnsResolveContext.this;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(DnsResolveContext.this.hostname);
                sb2.append('.');
                String[] strArr = this.val$searchDomains;
                int i12 = this.searchDomainIdx;
                this.searchDomainIdx = i12 + 1;
                sb2.append(strArr[i12]);
                dnsResolveContext2.doSearchDomainQuery(sb2.toString(), promiseNewPromise2);
            }
        });
        doSearchDomainQuery(str, promiseNewPromise);
    }

    DnsCache resolveCache() {
        return this.parent.resolveCache();
    }

    private static final class AuthoritativeNameServer {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private InetSocketAddress address;
        private final String domainName;
        private final int dots;
        final boolean isCopy = false;
        AuthoritativeNameServer next;
        final String nsName;
        private long ttl;

        AuthoritativeNameServer(int i11, long j11, String str, String str2) {
            this.dots = i11;
            this.ttl = j11;
            this.nsName = str2;
            this.domainName = str;
        }

        boolean isRootServer() {
            return this.dots == 1;
        }

        void update(InetSocketAddress inetSocketAddress, long j11) {
            this.address = inetSocketAddress;
            this.ttl = Math.min(this.ttl, j11);
        }

        void update(InetSocketAddress inetSocketAddress) {
            update(inetSocketAddress, LocationRequestCompat.PASSIVE_INTERVAL);
        }

        AuthoritativeNameServer(AuthoritativeNameServer authoritativeNameServer) {
            this.dots = authoritativeNameServer.dots;
            this.ttl = authoritativeNameServer.ttl;
            this.nsName = authoritativeNameServer.nsName;
            this.domainName = authoritativeNameServer.domainName;
        }
    }

    private static final class SearchDomainUnknownHostException extends UnknownHostException {
        private static final long serialVersionUID = -8573510133644997085L;

        SearchDomainUnknownHostException(Throwable th2, String str) {
            super("Search domain query failed. Original hostname: '" + str + "' " + th2.getMessage());
            setStackTrace(th2.getStackTrace());
            initCause(th2.getCause());
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }
    }

    private boolean query(String str, DnsRecordType dnsRecordType, DnsServerAddressStream dnsServerAddressStream, boolean z11, Promise<List<T>> promise) {
        try {
            DefaultDnsQuestion defaultDnsQuestion = new DefaultDnsQuestion(str, dnsRecordType, this.dnsClass);
            query(dnsServerAddressStream, 0, defaultDnsQuestion, newDnsQueryLifecycleObserver(defaultDnsQuestion), z11, promise, null);
            return true;
        } catch (Throwable th2) {
            promise.tryFailure(new IllegalArgumentException("Unable to create DNS Question for: [" + str + ", " + dnsRecordType + ']', th2));
            return false;
        }
    }
}

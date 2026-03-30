package io.netty.resolver.dns;

import io.netty.resolver.dns.UnixResolverOptions;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public final class UnixResolverDnsServerAddressStreamProvider implements DnsServerAddressStreamProvider {
    private static final String DOMAIN_ROW_LABEL = "domain";
    private static final String ETC_RESOLVER_DIR = "/etc/resolver";
    private static final String ETC_RESOLV_CONF_FILE = "/etc/resolv.conf";
    private static final String NAMESERVER_ROW_LABEL = "nameserver";
    private static final String OPTIONS_ROTATE_FLAG = "rotate";
    private static final String OPTIONS_ROW_LABEL = "options ";
    private static final String PORT_ROW_LABEL = "port";
    private static final String SEARCH_ROW_LABEL = "search";
    private static final String SORTLIST_ROW_LABEL = "sortlist";
    private final DnsServerAddresses defaultNameServerAddresses;
    private final Map<String, DnsServerAddresses> domainToNameServerStreamMap;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) UnixResolverDnsServerAddressStreamProvider.class);
    private static final Pattern WHITESPACE_PATTERN = Pattern.compile("\\s+");
    private static final String RES_OPTIONS = System.getenv("RES_OPTIONS");

    public UnixResolverDnsServerAddressStreamProvider(File file, File... fileArr) throws Throwable {
        Map<? extends String, ? extends DnsServerAddresses> map = parse((File) ObjectUtil.checkNotNull(file, "etcResolvConf"));
        boolean z11 = (fileArr == null || fileArr.length == 0) ? false : true;
        Map<String, DnsServerAddresses> map2 = z11 ? parse(fileArr) : map;
        this.domainToNameServerStreamMap = map2;
        DnsServerAddresses dnsServerAddresses = map.get(file.getName());
        if (dnsServerAddresses == null) {
            Collection<? extends DnsServerAddresses> collectionValues = map.values();
            if (collectionValues.isEmpty()) {
                throw new IllegalArgumentException(file + " didn't provide any name servers");
            }
            this.defaultNameServerAddresses = collectionValues.iterator().next();
        } else {
            this.defaultNameServerAddresses = dnsServerAddresses;
        }
        if (z11) {
            map2.putAll(map);
        }
    }

    private boolean mayOverrideNameServers() {
        return (this.domainToNameServerStreamMap.isEmpty() && this.defaultNameServerAddresses.stream().next() == null) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x013a, code lost:
    
        throw new java.lang.IllegalArgumentException("error parsing label nameserver in file " + r9 + ". value: " + r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008b A[Catch: IllegalArgumentException -> 0x023c, all -> 0x0277, TRY_ENTER, TRY_LEAVE, TryCatch #6 {IllegalArgumentException -> 0x023c, blocks: (B:19:0x0054, B:35:0x008b), top: B:162:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.Map<java.lang.String, io.netty.resolver.dns.DnsServerAddresses> parse(java.io.File... r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 646
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider.parse(java.io.File[]):java.util.Map");
    }

    static UnixResolverOptions parseEtcResolverOptions() throws IOException {
        return parseEtcResolverOptions(new File(ETC_RESOLV_CONF_FILE));
    }

    static List<String> parseEtcResolverSearchDomains() throws IOException {
        return parseEtcResolverSearchDomains(new File(ETC_RESOLV_CONF_FILE));
    }

    private static int parseResIntOption(String str, String str2) {
        return Integer.parseInt(str.substring(str2.length()));
    }

    private static void parseResOptions(String str, UnixResolverOptions.Builder builder) {
        for (String str2 : WHITESPACE_PATTERN.split(str)) {
            try {
                if (str2.startsWith("ndots:")) {
                    builder.setNdots(parseResIntOption(str2, "ndots:"));
                } else if (str2.startsWith("attempts:")) {
                    builder.setAttempts(parseResIntOption(str2, "attempts:"));
                } else if (str2.startsWith("timeout:")) {
                    builder.setTimeout(parseResIntOption(str2, "timeout:"));
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    static DnsServerAddressStreamProvider parseSilently() {
        try {
            UnixResolverDnsServerAddressStreamProvider unixResolverDnsServerAddressStreamProvider = new UnixResolverDnsServerAddressStreamProvider(ETC_RESOLV_CONF_FILE, ETC_RESOLVER_DIR);
            return unixResolverDnsServerAddressStreamProvider.mayOverrideNameServers() ? unixResolverDnsServerAddressStreamProvider : DefaultDnsServerAddressStreamProvider.INSTANCE;
        } catch (Exception e11) {
            InternalLogger internalLogger = logger;
            if (internalLogger.isDebugEnabled()) {
                internalLogger.debug("failed to parse {} and/or {}", ETC_RESOLV_CONF_FILE, ETC_RESOLVER_DIR, e11);
            }
            return DefaultDnsServerAddressStreamProvider.INSTANCE;
        }
    }

    private static void putIfAbsent(Map<String, DnsServerAddresses> map, String str, List<InetSocketAddress> list, boolean z11) {
        putIfAbsent(map, str, z11 ? DnsServerAddresses.rotational(list) : DnsServerAddresses.sequential(list));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        return r3.defaultNameServerAddresses.stream();
     */
    @Override // io.netty.resolver.dns.DnsServerAddressStreamProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public io.netty.resolver.dns.DnsServerAddressStream nameServerAddressStream(java.lang.String r4) {
        /*
            r3 = this;
        L0:
            r0 = 46
            r1 = 1
            int r0 = r4.indexOf(r0, r1)
            if (r0 < 0) goto L27
            int r2 = r4.length()
            int r2 = r2 - r1
            if (r0 != r2) goto L11
            goto L27
        L11:
            java.util.Map<java.lang.String, io.netty.resolver.dns.DnsServerAddresses> r1 = r3.domainToNameServerStreamMap
            java.lang.Object r1 = r1.get(r4)
            io.netty.resolver.dns.DnsServerAddresses r1 = (io.netty.resolver.dns.DnsServerAddresses) r1
            if (r1 == 0) goto L20
            io.netty.resolver.dns.DnsServerAddressStream r4 = r1.stream()
            return r4
        L20:
            int r0 = r0 + 1
            java.lang.String r4 = r4.substring(r0)
            goto L0
        L27:
            io.netty.resolver.dns.DnsServerAddresses r4 = r3.defaultNameServerAddresses
            io.netty.resolver.dns.DnsServerAddressStream r4 = r4.stream()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider.nameServerAddressStream(java.lang.String):io.netty.resolver.dns.DnsServerAddressStream");
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
    
        parseResOptions(r4.substring(8), r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static io.netty.resolver.dns.UnixResolverOptions parseEtcResolverOptions(java.io.File r4) throws java.lang.Throwable {
        /*
            io.netty.resolver.dns.UnixResolverOptions$Builder r0 = io.netty.resolver.dns.UnixResolverOptions.newBuilder()
            java.io.FileReader r1 = new java.io.FileReader
            r1.<init>(r4)
            r4 = 0
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L37
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L37
        Lf:
            java.lang.String r4 = r2.readLine()     // Catch: java.lang.Throwable -> L35
            if (r4 == 0) goto L26
            java.lang.String r3 = "options "
            boolean r3 = r4.startsWith(r3)     // Catch: java.lang.Throwable -> L35
            if (r3 == 0) goto Lf
            r3 = 8
            java.lang.String r4 = r4.substring(r3)     // Catch: java.lang.Throwable -> L35
            parseResOptions(r4, r0)     // Catch: java.lang.Throwable -> L35
        L26:
            r2.close()
            java.lang.String r4 = io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider.RES_OPTIONS
            if (r4 == 0) goto L30
            parseResOptions(r4, r0)
        L30:
            io.netty.resolver.dns.UnixResolverOptions r4 = r0.build()
            return r4
        L35:
            r4 = move-exception
            goto L3a
        L37:
            r0 = move-exception
            r2 = r4
            r4 = r0
        L3a:
            if (r2 != 0) goto L40
            r1.close()
            goto L43
        L40:
            r2.close()
        L43:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider.parseEtcResolverOptions(java.io.File):io.netty.resolver.dns.UnixResolverOptions");
    }

    static List<String> parseEtcResolverSearchDomains(File file) throws Throwable {
        BufferedReader bufferedReader;
        Throwable th2;
        int iIndexOfNonWhiteSpace;
        ArrayList arrayList = new ArrayList();
        FileReader fileReader = new FileReader(file);
        String strSubstring = null;
        try {
            bufferedReader = new BufferedReader(fileReader);
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (strSubstring == null && line.startsWith(DOMAIN_ROW_LABEL)) {
                        int iIndexOfNonWhiteSpace2 = StringUtil.indexOfNonWhiteSpace(line, 6);
                        if (iIndexOfNonWhiteSpace2 >= 0) {
                            strSubstring = line.substring(iIndexOfNonWhiteSpace2);
                        }
                    } else if (line.startsWith("search") && (iIndexOfNonWhiteSpace = StringUtil.indexOfNonWhiteSpace(line, 6)) >= 0) {
                        Collections.addAll(arrayList, WHITESPACE_PATTERN.split(line.substring(iIndexOfNonWhiteSpace)));
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    if (bufferedReader == null) {
                        fileReader.close();
                    } else {
                        bufferedReader.close();
                    }
                    throw th2;
                }
            }
            bufferedReader.close();
            return (strSubstring == null || !arrayList.isEmpty()) ? arrayList : Collections.singletonList(strSubstring);
        } catch (Throwable th4) {
            bufferedReader = null;
            th2 = th4;
        }
    }

    private static void putIfAbsent(Map<String, DnsServerAddresses> map, String str, DnsServerAddresses dnsServerAddresses) {
        DnsServerAddresses dnsServerAddressesPut = map.put(str, dnsServerAddresses);
        if (dnsServerAddressesPut != null) {
            map.put(str, dnsServerAddressesPut);
            InternalLogger internalLogger = logger;
            if (internalLogger.isDebugEnabled()) {
                internalLogger.debug("Domain name {} already maps to addresses {} so new addresses {} will be discarded", str, dnsServerAddressesPut, dnsServerAddresses);
            }
        }
    }

    public UnixResolverDnsServerAddressStreamProvider(String str, String str2) throws IOException {
        this(str == null ? null : new File(str), str2 != null ? new File(str2).listFiles() : null);
    }
}

package io.netty.resolver.dns.macos;

import io.netty.resolver.dns.DnsServerAddressStreamProvider;
import io.netty.resolver.dns.DnsServerAddresses;
import io.netty.util.internal.NativeLibraryLoader;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.ThrowableUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.InetSocketAddress;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes7.dex */
public final class MacOSDnsServerAddressStreamProvider implements DnsServerAddressStreamProvider {
    private static final Throwable UNAVAILABILITY_CAUSE;
    private volatile Map<String, DnsServerAddresses> currentMappings = retrieveCurrentMappings();
    private final AtomicLong lastRefresh = new AtomicLong(System.nanoTime());
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) MacOSDnsServerAddressStreamProvider.class);
    private static final long REFRESH_INTERVAL = TimeUnit.SECONDS.toNanos(10);

    static {
        try {
            loadNativeLibrary();
            th = null;
        } catch (Throwable th2) {
            th = th2;
        }
        UNAVAILABILITY_CAUSE = th;
    }

    public MacOSDnsServerAddressStreamProvider() {
        ensureAvailability();
    }

    public static void ensureAvailability() {
        Throwable th2 = UNAVAILABILITY_CAUSE;
        if (th2 != null) {
            throw ((Error) new UnsatisfiedLinkError("failed to load the required native library").initCause(th2));
        }
    }

    public static boolean isAvailable() {
        return UNAVAILABILITY_CAUSE == null;
    }

    private static void loadNativeLibrary() throws Throwable {
        if (!SystemPropertyUtil.get("os.name").toLowerCase(Locale.UK).trim().startsWith("mac")) {
            throw new IllegalStateException("Only supported on MacOS");
        }
        String str = "netty_resolver_dns_native_macos_" + PlatformDependent.normalizedArch();
        ClassLoader classLoader = PlatformDependent.getClassLoader(MacOSDnsServerAddressStreamProvider.class);
        try {
            NativeLibraryLoader.load(str, classLoader);
        } catch (UnsatisfiedLinkError e11) {
            try {
                NativeLibraryLoader.load("netty_resolver_dns_native_macos", classLoader);
                logger.debug("Failed to load {}", str, e11);
            } catch (UnsatisfiedLinkError e12) {
                ThrowableUtil.addSuppressed(e11, e12);
                throw e11;
            }
        }
    }

    private static native DnsResolver[] resolvers();

    private static Map<String, DnsServerAddresses> retrieveCurrentMappings() {
        InetSocketAddress[] inetSocketAddressArrNameservers;
        DnsResolver[] dnsResolverArrResolvers = resolvers();
        if (dnsResolverArrResolvers == null || dnsResolverArrResolvers.length == 0) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap(dnsResolverArrResolvers.length);
        for (DnsResolver dnsResolver : dnsResolverArrResolvers) {
            if (!"mdns".equalsIgnoreCase(dnsResolver.options()) && (inetSocketAddressArrNameservers = dnsResolver.nameservers()) != null && inetSocketAddressArrNameservers.length != 0) {
                String strDomain = dnsResolver.domain();
                if (strDomain == null) {
                    strDomain = "";
                }
                InetSocketAddress[] inetSocketAddressArrNameservers2 = dnsResolver.nameservers();
                for (int i11 = 0; i11 < inetSocketAddressArrNameservers2.length; i11++) {
                    InetSocketAddress inetSocketAddress = inetSocketAddressArrNameservers2[i11];
                    if (inetSocketAddress.getPort() == 0) {
                        int iPort = dnsResolver.port();
                        if (iPort == 0) {
                            iPort = 53;
                        }
                        inetSocketAddressArrNameservers2[i11] = new InetSocketAddress(inetSocketAddress.getAddress(), iPort);
                    }
                }
                map.put(strDomain, DnsServerAddresses.sequential(inetSocketAddressArrNameservers2));
            }
        }
        return map;
    }

    public static Throwable unavailabilityCause() {
        return UNAVAILABILITY_CAUSE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
    
        r0 = r2.get("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
    
        if (r0 == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0059, code lost:
    
        return r0.stream();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
    
        return io.netty.resolver.dns.DnsServerAddressStreamProviders.unixDefault().nameServerAddressStream(r8);
     */
    @Override // io.netty.resolver.dns.DnsServerAddressStreamProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public io.netty.resolver.dns.DnsServerAddressStream nameServerAddressStream(java.lang.String r8) {
        /*
            r7 = this;
            java.util.concurrent.atomic.AtomicLong r0 = r7.lastRefresh
            long r0 = r0.get()
            java.util.Map<java.lang.String, io.netty.resolver.dns.DnsServerAddresses> r2 = r7.currentMappings
            long r3 = java.lang.System.nanoTime()
            long r3 = r3 - r0
            long r5 = io.netty.resolver.dns.macos.MacOSDnsServerAddressStreamProvider.REFRESH_INTERVAL
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L25
            java.util.concurrent.atomic.AtomicLong r3 = r7.lastRefresh
            long r4 = java.lang.System.nanoTime()
            boolean r0 = r3.compareAndSet(r0, r4)
            if (r0 == 0) goto L25
            java.util.Map r2 = retrieveCurrentMappings()
            r7.currentMappings = r2
        L25:
            r0 = r8
        L26:
            r1 = 46
            r3 = 1
            int r1 = r0.indexOf(r1, r3)
            if (r1 < 0) goto L4b
            int r4 = r0.length()
            int r4 = r4 - r3
            if (r1 != r4) goto L37
            goto L4b
        L37:
            java.lang.Object r3 = r2.get(r0)
            io.netty.resolver.dns.DnsServerAddresses r3 = (io.netty.resolver.dns.DnsServerAddresses) r3
            if (r3 == 0) goto L44
            io.netty.resolver.dns.DnsServerAddressStream r8 = r3.stream()
            return r8
        L44:
            int r1 = r1 + 1
            java.lang.String r0 = r0.substring(r1)
            goto L26
        L4b:
            java.lang.String r0 = ""
            java.lang.Object r0 = r2.get(r0)
            io.netty.resolver.dns.DnsServerAddresses r0 = (io.netty.resolver.dns.DnsServerAddresses) r0
            if (r0 == 0) goto L5a
            io.netty.resolver.dns.DnsServerAddressStream r8 = r0.stream()
            return r8
        L5a:
            io.netty.resolver.dns.DnsServerAddressStreamProvider r0 = io.netty.resolver.dns.DnsServerAddressStreamProviders.unixDefault()
            io.netty.resolver.dns.DnsServerAddressStream r8 = r0.nameServerAddressStream(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.resolver.dns.macos.MacOSDnsServerAddressStreamProvider.nameServerAddressStream(java.lang.String):io.netty.resolver.dns.DnsServerAddressStream");
    }
}

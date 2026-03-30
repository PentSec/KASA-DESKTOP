package io.netty.resolver.dns;

import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes7.dex */
public final class DnsServerAddressStreamProviders {
    private static final InternalLogger LOGGER = InternalLoggerFactory.getInstance((Class<?>) DnsServerAddressStreamProviders.class);
    private static final Constructor<? extends DnsServerAddressStreamProvider> STREAM_PROVIDER_CONSTRUCTOR;

    private static final class DefaultProviderHolder {
        private static final long REFRESH_INTERVAL = TimeUnit.MINUTES.toNanos(5);
        static final DnsServerAddressStreamProvider DEFAULT_DNS_SERVER_ADDRESS_STREAM_PROVIDER = new DnsServerAddressStreamProvider() { // from class: io.netty.resolver.dns.DnsServerAddressStreamProviders.DefaultProviderHolder.1
            private volatile DnsServerAddressStreamProvider currentProvider = provider();
            private final AtomicLong lastRefresh = new AtomicLong(System.nanoTime());

            private DnsServerAddressStreamProvider provider() {
                return PlatformDependent.isWindows() ? DefaultDnsServerAddressStreamProvider.INSTANCE : UnixResolverDnsServerAddressStreamProvider.parseSilently();
            }

            @Override // io.netty.resolver.dns.DnsServerAddressStreamProvider
            public DnsServerAddressStream nameServerAddressStream(String str) {
                long j11 = this.lastRefresh.get();
                DnsServerAddressStreamProvider dnsServerAddressStreamProviderProvider = this.currentProvider;
                if (System.nanoTime() - j11 > DefaultProviderHolder.REFRESH_INTERVAL && this.lastRefresh.compareAndSet(j11, System.nanoTime())) {
                    dnsServerAddressStreamProviderProvider = provider();
                    this.currentProvider = dnsServerAddressStreamProviderProvider;
                }
                return dnsServerAddressStreamProviderProvider.nameServerAddressStream(str);
            }
        };

        private DefaultProviderHolder() {
        }
    }

    static {
        Constructor<? extends DnsServerAddressStreamProvider> constructor = null;
        if (PlatformDependent.isOsx()) {
            try {
                Object objDoPrivileged = AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: io.netty.resolver.dns.DnsServerAddressStreamProviders.1
                    @Override // java.security.PrivilegedAction
                    public Object run() {
                        try {
                            return Class.forName("io.netty.resolver.dns.macos.MacOSDnsServerAddressStreamProvider", true, DnsServerAddressStreamProviders.class.getClassLoader());
                        } catch (Throwable th2) {
                            return th2;
                        }
                    }
                });
                if (objDoPrivileged instanceof Class) {
                    Class cls = (Class) objDoPrivileged;
                    cls.getMethod("ensureAvailability", new Class[0]).invoke(null, new Object[0]);
                    Constructor<? extends DnsServerAddressStreamProvider> constructor2 = cls.getConstructor(new Class[0]);
                    constructor2.newInstance(new Object[0]);
                    constructor = constructor2;
                } else if (!(objDoPrivileged instanceof ClassNotFoundException)) {
                    throw ((Throwable) objDoPrivileged);
                }
            } catch (Throwable th2) {
                LOGGER.debug("Unable to use MacOSDnsServerAddressStreamProvider, fallback to system defaults", th2);
            }
        }
        STREAM_PROVIDER_CONSTRUCTOR = constructor;
    }

    private DnsServerAddressStreamProviders() {
    }

    public static DnsServerAddressStreamProvider platformDefault() {
        Constructor<? extends DnsServerAddressStreamProvider> constructor = STREAM_PROVIDER_CONSTRUCTOR;
        if (constructor != null) {
            try {
                return constructor.newInstance(new Object[0]);
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            }
        }
        return unixDefault();
    }

    public static DnsServerAddressStreamProvider unixDefault() {
        return DefaultProviderHolder.DEFAULT_DNS_SERVER_ADDRESS_STREAM_PROVIDER;
    }
}

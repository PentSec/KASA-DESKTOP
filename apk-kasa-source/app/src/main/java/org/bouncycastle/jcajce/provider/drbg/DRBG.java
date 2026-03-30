package org.bouncycastle.jcajce.provider.drbg;

import com.tplinkra.iot.notifications.model.NotificationCategories;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.SecureRandomSpi;
import java.security.Security;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.bouncycastle.crypto.prng.SP800SecureRandom;
import org.bouncycastle.crypto.prng.d;
import org.bouncycastle.crypto.prng.e;
import org.bouncycastle.crypto.prng.h;
import org.bouncycastle.util.f;
import org.bouncycastle.util.i;

/* JADX INFO: loaded from: classes8.dex */
public class DRBG {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[][] f85277a = {new String[]{"sun.security.provider.Sun", "sun.security.provider.SecureRandom"}, new String[]{"org.apache.harmony.security.provider.crypto.CryptoProvider", "org.apache.harmony.security.provider.crypto.SHA1PRNG_SecureRandomImpl"}, new String[]{"com.android.org.conscrypt.OpenSSLProvider", "com.android.org.conscrypt.OpenSSLRandom"}, new String[]{"org.conscrypt.OpenSSLProvider", "org.conscrypt.OpenSSLRandom"}};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object[] f85278b = i();

    private static class CoreSecureRandom extends SecureRandom {
        CoreSecureRandom() {
            super((SecureRandomSpi) DRBG.f85278b[1], (Provider) DRBG.f85278b[0]);
        }
    }

    public static class Default extends SecureRandomSpi {
        private static final SecureRandom random = DRBG.e(true);

        @Override // java.security.SecureRandomSpi
        protected byte[] engineGenerateSeed(int i11) {
            return random.generateSeed(i11);
        }

        @Override // java.security.SecureRandomSpi
        protected void engineNextBytes(byte[] bArr) {
            random.nextBytes(bArr);
        }

        @Override // java.security.SecureRandomSpi
        protected void engineSetSeed(byte[] bArr) {
            random.setSeed(bArr);
        }
    }

    private static class HybridRandomProvider extends Provider {
        protected HybridRandomProvider() {
            super("BCHEP", 1.0d, "Bouncy Castle Hybrid Entropy Provider");
        }
    }

    private static class HybridSecureRandom extends SecureRandom {
        private final SecureRandom baseRandom;
        private final SP800SecureRandom drbg;
        private final AtomicInteger samples;
        private final AtomicBoolean seedAvailable;

        class a implements e {
            a() {
            }

            @Override // org.bouncycastle.crypto.prng.e
            public d get(int i11) {
                return HybridSecureRandom.this.new b(i11);
            }
        }

        private class b implements d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f85280a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final AtomicReference f85281b = new AtomicReference();

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final AtomicBoolean f85282c = new AtomicBoolean(false);

            private class a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final int f85284a;

                a(int i11) {
                    this.f85284a = i11;
                }

                @Override // java.lang.Runnable
                public void run() {
                    b.this.f85281b.set(HybridSecureRandom.this.baseRandom.generateSeed(this.f85284a));
                    HybridSecureRandom.this.seedAvailable.set(true);
                }
            }

            b(int i11) {
                this.f85280a = (i11 + 7) / 8;
            }

            @Override // org.bouncycastle.crypto.prng.d
            public byte[] a() {
                byte[] bArrGenerateSeed = (byte[]) this.f85281b.getAndSet(null);
                if (bArrGenerateSeed == null || bArrGenerateSeed.length != this.f85280a) {
                    bArrGenerateSeed = HybridSecureRandom.this.baseRandom.generateSeed(this.f85280a);
                } else {
                    this.f85282c.set(false);
                }
                if (!this.f85282c.getAndSet(true)) {
                    new Thread(new a(this.f85280a)).start();
                }
                return bArrGenerateSeed;
            }

            @Override // org.bouncycastle.crypto.prng.d
            public int b() {
                return this.f85280a * 8;
            }
        }

        HybridSecureRandom() {
            super(null, new HybridRandomProvider());
            this.seedAvailable = new AtomicBoolean(false);
            this.samples = new AtomicInteger(0);
            SecureRandom secureRandomH = DRBG.h();
            this.baseRandom = secureRandomH;
            this.drbg = new h(new a()).c(i.e("Bouncy Castle Hybrid Entropy Source")).a(new ri0.b(new mi0.i()), secureRandomH.generateSeed(32), false);
        }

        @Override // java.security.SecureRandom
        public byte[] generateSeed(int i11) {
            byte[] bArr = new byte[i11];
            if (this.samples.getAndIncrement() > 20 && this.seedAvailable.getAndSet(false)) {
                this.samples.set(0);
                this.drbg.reseed(null);
            }
            this.drbg.nextBytes(bArr);
            return bArr;
        }

        @Override // java.security.SecureRandom, java.util.Random
        public void setSeed(long j11) {
            SP800SecureRandom sP800SecureRandom = this.drbg;
            if (sP800SecureRandom != null) {
                sP800SecureRandom.setSeed(j11);
            }
        }

        @Override // java.security.SecureRandom
        public void setSeed(byte[] bArr) {
            SP800SecureRandom sP800SecureRandom = this.drbg;
            if (sP800SecureRandom != null) {
                sP800SecureRandom.setSeed(bArr);
            }
        }
    }

    public static class NonceAndIV extends SecureRandomSpi {
        private static final SecureRandom random = DRBG.e(false);

        @Override // java.security.SecureRandomSpi
        protected byte[] engineGenerateSeed(int i11) {
            return random.generateSeed(i11);
        }

        @Override // java.security.SecureRandomSpi
        protected void engineNextBytes(byte[] bArr) {
            random.nextBytes(bArr);
        }

        @Override // java.security.SecureRandomSpi
        protected void engineSetSeed(byte[] bArr) {
            random.setSeed(bArr);
        }
    }

    private static class URLSeededSecureRandom extends SecureRandom {
        private final InputStream seedStream;

        class a implements PrivilegedAction<InputStream> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ URL f85286a;

            a(URL url) {
                this.f85286a = url;
            }

            @Override // java.security.PrivilegedAction
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InputStream run() {
                try {
                    return this.f85286a.openStream();
                } catch (IOException unused) {
                    throw new InternalError("unable to open random source");
                }
            }
        }

        class b implements PrivilegedAction<Integer> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ byte[] f85288a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f85289b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f85290c;

            b(byte[] bArr, int i11, int i12) {
                this.f85288a = bArr;
                this.f85289b = i11;
                this.f85290c = i12;
            }

            @Override // java.security.PrivilegedAction
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer run() {
                try {
                    return Integer.valueOf(URLSeededSecureRandom.this.seedStream.read(this.f85288a, this.f85289b, this.f85290c));
                } catch (IOException unused) {
                    throw new InternalError("unable to read random source");
                }
            }
        }

        URLSeededSecureRandom(URL url) {
            super(null, new HybridRandomProvider());
            this.seedStream = (InputStream) AccessController.doPrivileged(new a(url));
        }

        private int a(byte[] bArr, int i11, int i12) {
            return ((Integer) AccessController.doPrivileged(new b(bArr, i11, i12))).intValue();
        }

        @Override // java.security.SecureRandom
        public byte[] generateSeed(int i11) {
            byte[] bArr;
            synchronized (this) {
                bArr = new byte[i11];
                int i12 = 0;
                while (i12 != i11) {
                    int iA = a(bArr, i12, i11 - i12);
                    if (iA <= -1) {
                        break;
                    }
                    i12 += iA;
                }
                if (i12 != i11) {
                    throw new InternalError("unable to fully read random source");
                }
            }
            return bArr;
        }

        @Override // java.security.SecureRandom, java.util.Random
        public void setSeed(long j11) {
        }

        @Override // java.security.SecureRandom
        public void setSeed(byte[] bArr) {
        }
    }

    static class a implements PrivilegedAction<Boolean> {
        a() {
        }

        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean run() {
            try {
                return Boolean.valueOf(SecureRandom.class.getMethod("getInstanceStrong", new Class[0]) != null);
            } catch (Exception unused) {
                return Boolean.FALSE;
            }
        }
    }

    static class b implements PrivilegedAction<SecureRandom> {
        b() {
        }

        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SecureRandom run() {
            try {
                return (SecureRandom) SecureRandom.class.getMethod("getInstanceStrong", new Class[0]).invoke(null, new Object[0]);
            } catch (Exception unused) {
                return DRBG.f();
            }
        }
    }

    static class c implements PrivilegedAction<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f85292a;

        c(String str) {
            this.f85292a = str;
        }

        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e run() {
            try {
                return (e) org.bouncycastle.jcajce.provider.symmetric.util.a.a(DRBG.class, this.f85292a).newInstance();
            } catch (Exception e11) {
                throw new IllegalStateException("entropy source " + this.f85292a + " not created: " + e11.getMessage(), e11);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SecureRandom e(boolean z11) {
        if (System.getProperty("org.bouncycastle.drbg.entropysource") == null) {
            HybridSecureRandom hybridSecureRandom = new HybridSecureRandom();
            byte[] bArrGenerateSeed = hybridSecureRandom.generateSeed(16);
            return new h(hybridSecureRandom, true).c(z11 ? j(bArrGenerateSeed) : k(bArrGenerateSeed)).b(new mi0.i(), hybridSecureRandom.generateSeed(32), z11);
        }
        e eVarG = g();
        d dVar = eVarG.get(128);
        byte[] bArrA = dVar.a();
        return new h(eVarG).c(z11 ? j(bArrA) : k(bArrA)).b(new mi0.i(), org.bouncycastle.util.a.l(dVar.a(), dVar.a()), z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SecureRandom f() {
        if (f85278b != null) {
            return new CoreSecureRandom();
        }
        try {
            return new URLSeededSecureRandom(new URL(Security.getProperty("securerandom.source")));
        } catch (Exception unused) {
            return new SecureRandom();
        }
    }

    private static e g() {
        return (e) AccessController.doPrivileged(new c(System.getProperty("org.bouncycastle.drbg.entropysource")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SecureRandom h() {
        return ((Boolean) AccessController.doPrivileged(new a())).booleanValue() ? (SecureRandom) AccessController.doPrivileged(new b()) : f();
    }

    private static final Object[] i() {
        int i11 = 0;
        while (true) {
            String[][] strArr = f85277a;
            if (i11 >= strArr.length) {
                return null;
            }
            String[] strArr2 = strArr[i11];
            try {
                return new Object[]{Class.forName(strArr2[0]).newInstance(), Class.forName(strArr2[1]).newInstance()};
            } catch (Throwable unused) {
                i11++;
            }
        }
    }

    private static byte[] j(byte[] bArr) {
        return org.bouncycastle.util.a.n(i.e(NotificationCategories.DEFAULT), bArr, f.n(Thread.currentThread().getId()), f.n(System.currentTimeMillis()));
    }

    private static byte[] k(byte[] bArr) {
        return org.bouncycastle.util.a.n(i.e("Nonce"), bArr, f.q(Thread.currentThread().getId()), f.q(System.currentTimeMillis()));
    }
}

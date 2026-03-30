package ia0;

import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: UDTInputStream.java */
/* JADX INFO: loaded from: classes6.dex */
public class g extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f77998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ma0.d f77999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f78000c = new AtomicBoolean(true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f78001d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f78002e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f78003f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final byte[] f78004g = new byte[1];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f78005i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f78006k = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    long f78007o = -1;

    /* JADX INFO: compiled from: UDTInputStream.java */
    public static class a implements Comparable<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long f78008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final byte[] f78009b;

        public a(long sequenceNumber, byte[] data) {
            this.f78008a = sequenceNumber;
            this.f78009b = data;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a o11) {
            return (int) (this.f78008a - o11.f78008a);
        }

        public long b() {
            return this.f78008a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && getClass() == obj.getClass() && this.f78008a == ((a) obj).f78008a;
        }

        public int hashCode() {
            long j11 = this.f78008a;
            return 31 + ((int) (j11 ^ (j11 >>> 32)));
        }

        public String toString() {
            return this.f78008a + "[" + this.f78009b.length + "]";
        }
    }

    public g(l socket) throws IOException {
        this.f77998a = socket;
        this.f77999b = new ma0.d(socket != null ? socket.h().e() * 2 : 128, socket != null ? socket.h().f() : 1L);
    }

    private void c(boolean block) throws IOException {
        if (this.f78005i != null) {
            return;
        }
        try {
            if (!block) {
                this.f78005i = this.f77999b.g(10, TimeUnit.MILLISECONDS);
                return;
            }
            this.f78005i = this.f77999b.g(1, TimeUnit.MILLISECONDS);
            while (!this.f78001d && this.f78005i == null) {
                this.f78005i = this.f77999b.g(10000, TimeUnit.MILLISECONDS);
            }
        } catch (InterruptedException e11) {
            IOException iOException = new IOException();
            iOException.initCause(e11);
            throw iOException;
        }
    }

    protected boolean a(long sequenceNumber, byte[] data) throws IOException {
        this.f78003f = true;
        return this.f77999b.e(new a(sequenceNumber, data));
    }

    protected void b() throws IOException {
        this.f78000c.set(false);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f78001d) {
            return;
        }
        this.f78001d = true;
        b();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i11 = 0;
        while (i11 == 0) {
            i11 = read(this.f78004g);
        }
        return i11 > 0 ? this.f78004g[0] : i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        if (r1 <= 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
    
        if (r6.f78001d == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0043, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004a, code lost:
    
        if (r6.f78000c.get() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
    
        if (r6.f77999b.d() != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0056, code lost:
    
        return 0;
     */
    @Override // java.io.InputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int read(byte[] r7) throws java.io.IOException {
        /*
            r6 = this;
            boolean r0 = r6.f78002e     // Catch: java.lang.Exception -> L57
            r6.c(r0)     // Catch: java.lang.Exception -> L57
            r0 = 0
            r1 = r0
        L7:
            ia0.g$a r2 = r6.f78005i     // Catch: java.lang.Exception -> L57
            if (r2 == 0) goto L3b
            byte[] r2 = r2.f78009b     // Catch: java.lang.Exception -> L57
            int r3 = r7.length     // Catch: java.lang.Exception -> L57
            int r3 = r3 - r1
            int r4 = r2.length     // Catch: java.lang.Exception -> L57
            int r5 = r6.f78006k     // Catch: java.lang.Exception -> L57
            int r4 = r4 - r5
            int r3 = java.lang.Math.min(r3, r4)     // Catch: java.lang.Exception -> L57
            int r4 = r6.f78006k     // Catch: java.lang.Exception -> L57
            java.lang.System.arraycopy(r2, r4, r7, r1, r3)     // Catch: java.lang.Exception -> L57
            int r1 = r1 + r3
            int r4 = r6.f78006k     // Catch: java.lang.Exception -> L57
            int r4 = r4 + r3
            r6.f78006k = r4     // Catch: java.lang.Exception -> L57
            int r2 = r2.length     // Catch: java.lang.Exception -> L57
            if (r4 < r2) goto L2a
            r2 = 0
            r6.f78005i = r2     // Catch: java.lang.Exception -> L57
            r6.f78006k = r0     // Catch: java.lang.Exception -> L57
        L2a:
            int r2 = r7.length     // Catch: java.lang.Exception -> L57
            if (r1 != r2) goto L2e
            return r1
        L2e:
            boolean r2 = r6.f78002e     // Catch: java.lang.Exception -> L57
            if (r2 == 0) goto L36
            if (r1 != 0) goto L36
            r2 = 1
            goto L37
        L36:
            r2 = r0
        L37:
            r6.c(r2)     // Catch: java.lang.Exception -> L57
            goto L7
        L3b:
            if (r1 <= 0) goto L3e
            return r1
        L3e:
            boolean r7 = r6.f78001d     // Catch: java.lang.Exception -> L57
            r1 = -1
            if (r7 == 0) goto L44
            return r1
        L44:
            java.util.concurrent.atomic.AtomicBoolean r7 = r6.f78000c     // Catch: java.lang.Exception -> L57
            boolean r7 = r7.get()     // Catch: java.lang.Exception -> L57
            if (r7 != 0) goto L56
            ma0.d r7 = r6.f77999b     // Catch: java.lang.Exception -> L57
            boolean r7 = r7.d()     // Catch: java.lang.Exception -> L57
            if (r7 != 0) goto L55
            goto L56
        L55:
            return r1
        L56:
            return r0
        L57:
            r7 = move-exception
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ia0.g.read(byte[]):int");
    }
}

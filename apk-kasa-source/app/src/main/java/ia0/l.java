package ia0;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: UDTSocket.java */
/* JADX INFO: loaded from: classes6.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f78080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f78081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f78082c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private i f78083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private j f78084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k f78085f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private g f78086g;

    public l(d endpoint, k session) {
        this.f78080a = endpoint;
        this.f78085f = session;
        this.f78083d = new i(session, endpoint);
        this.f78084e = new j(session, endpoint);
    }

    public void a() throws IOException {
        g gVar = this.f78086g;
        if (gVar != null) {
            gVar.close();
        }
        this.f78081b = false;
        this.f78082c = true;
    }

    protected void b(byte[] data) throws IOException {
        c(data, 0, data.length);
    }

    protected void c(byte[] data, int offset, int length) throws IOException {
        try {
            d(data, offset, length, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e11) {
            IOException iOException = new IOException();
            iOException.initCause(e11);
            throw iOException;
        }
    }

    protected void d(byte[] data, int offset, int length, int timeout, TimeUnit units) throws InterruptedException, IOException {
        int iC = this.f78085f.c() - 24;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(data, offset, length);
        while (byteBufferWrap.remaining() > 0) {
            byte[] bArr = new byte[Math.min(byteBufferWrap.remaining(), iC)];
            byteBufferWrap.get(bArr);
            ja0.a aVar = new ja0.a();
            aVar.g(this.f78084e.h());
            aVar.h(this.f78085f);
            aVar.f(this.f78085f.d().c());
            aVar.d(bArr);
            if (!this.f78084e.r(aVar, timeout, units)) {
                throw new IOException("Queue full");
            }
        }
        if (length > 0) {
            this.f78081b = true;
        }
    }

    public synchronized g e() throws IOException {
        if (this.f78086g == null) {
            this.f78086g = new g(this);
        }
        return this.f78086g;
    }

    public i f() {
        return this.f78083d;
    }

    public j g() {
        return this.f78084e;
    }

    public final k h() {
        return this.f78085f;
    }
}

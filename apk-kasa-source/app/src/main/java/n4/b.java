package n4;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MemoryDataSourceImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ByteBuffer f83176a;

    public b(byte[] bArr) {
        this.f83176a = ByteBuffer.wrap(bArr);
    }

    @Override // n4.a
    public long position() throws IOException {
        return this.f83176a.position();
    }

    @Override // n4.a
    public int read(ByteBuffer byteBuffer) throws IOException {
        if (this.f83176a.remaining() == 0 && byteBuffer.remaining() != 0) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), this.f83176a.remaining());
        if (byteBuffer.hasArray()) {
            byteBuffer.put(this.f83176a.array(), this.f83176a.position(), iMin);
            ByteBuffer byteBuffer2 = this.f83176a;
            byteBuffer2.position(byteBuffer2.position() + iMin);
        } else {
            byte[] bArr = new byte[iMin];
            this.f83176a.get(bArr);
            byteBuffer.put(bArr);
        }
        return iMin;
    }

    @Override // n4.a
    public void position(long j11) throws IOException {
        this.f83176a.position(o4.a.a(j11));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }
}

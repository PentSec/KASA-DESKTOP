package kk0;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Dynamic64Structure.java */
/* JADX INFO: loaded from: classes8.dex */
public class b extends c {
    public b(i iVar, d dVar, long j11, int i11) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(dVar.f81082a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j12 = j11 + ((long) (i11 * 16));
        this.f81080a = iVar.i(byteBufferAllocate, j12);
        this.f81081b = iVar.i(byteBufferAllocate, j12 + 8);
    }
}

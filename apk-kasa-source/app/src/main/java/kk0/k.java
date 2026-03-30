package kk0;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Program64Header.java */
/* JADX INFO: loaded from: classes8.dex */
public class k extends e {
    public k(i iVar, d dVar, long j11) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(dVar.f81082a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j12 = dVar.f81084c + (j11 * ((long) dVar.f81086e));
        this.f81091a = iVar.k(byteBufferAllocate, j12);
        this.f81092b = iVar.i(byteBufferAllocate, 8 + j12);
        this.f81093c = iVar.i(byteBufferAllocate, 16 + j12);
        this.f81094d = iVar.i(byteBufferAllocate, j12 + 40);
    }
}

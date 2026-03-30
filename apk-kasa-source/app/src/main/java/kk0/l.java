package kk0;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Section32Header.java */
/* JADX INFO: loaded from: classes8.dex */
public class l extends f {
    public l(i iVar, d dVar, int i11) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(dVar.f81082a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.f81095a = iVar.k(byteBufferAllocate, dVar.f81085d + ((long) (i11 * dVar.f81088g)) + 28);
    }
}

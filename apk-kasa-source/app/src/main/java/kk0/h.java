package kk0;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Elf64Header.java */
/* JADX INFO: loaded from: classes8.dex */
public class h extends d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final i f81097j;

    public h(boolean z11, i iVar) throws IOException {
        this.f81082a = z11;
        this.f81097j = iVar;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(z11 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.f81083b = iVar.g(byteBufferAllocate, 16L);
        this.f81084c = iVar.i(byteBufferAllocate, 32L);
        this.f81085d = iVar.i(byteBufferAllocate, 40L);
        this.f81086e = iVar.g(byteBufferAllocate, 54L);
        this.f81087f = iVar.g(byteBufferAllocate, 56L);
        this.f81088g = iVar.g(byteBufferAllocate, 58L);
        this.f81089h = iVar.g(byteBufferAllocate, 60L);
        this.f81090i = iVar.g(byteBufferAllocate, 62L);
    }

    @Override // kk0.d
    public c a(long j11, int i11) throws IOException {
        return new b(this.f81097j, this, j11, i11);
    }

    @Override // kk0.d
    public e b(long j11) throws IOException {
        return new k(this.f81097j, this, j11);
    }

    @Override // kk0.d
    public f c(int i11) throws IOException {
        return new m(this.f81097j, this, i11);
    }
}

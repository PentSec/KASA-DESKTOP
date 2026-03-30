package kk0;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Elf32Header.java */
/* JADX INFO: loaded from: classes8.dex */
public class g extends d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final i f81096j;

    public g(boolean z11, i iVar) throws IOException {
        this.f81082a = z11;
        this.f81096j = iVar;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(z11 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.f81083b = iVar.g(byteBufferAllocate, 16L);
        this.f81084c = iVar.k(byteBufferAllocate, 28L);
        this.f81085d = iVar.k(byteBufferAllocate, 32L);
        this.f81086e = iVar.g(byteBufferAllocate, 42L);
        this.f81087f = iVar.g(byteBufferAllocate, 44L);
        this.f81088g = iVar.g(byteBufferAllocate, 46L);
        this.f81089h = iVar.g(byteBufferAllocate, 48L);
        this.f81090i = iVar.g(byteBufferAllocate, 50L);
    }

    @Override // kk0.d
    public c a(long j11, int i11) throws IOException {
        return new a(this.f81096j, this, j11, i11);
    }

    @Override // kk0.d
    public e b(long j11) throws IOException {
        return new j(this.f81096j, this, j11);
    }

    @Override // kk0.d
    public f c(int i11) throws IOException {
        return new l(this.f81096j, this, i11);
    }
}

package na0;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: PanoramicBuffer.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f83290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f83291b;

    public b(int index, ByteBuffer byteBuffer) {
        this.f83290a = index;
        this.f83291b = byteBuffer;
    }

    public ByteBuffer a() {
        return this.f83291b;
    }

    public int b() {
        return this.f83290a;
    }

    public void c() {
        this.f83291b = null;
    }
}

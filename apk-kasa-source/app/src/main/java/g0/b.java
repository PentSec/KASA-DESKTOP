package g0;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.s;
import r0.i;

/* JADX INFO: compiled from: BytesResource.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements s<byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f76264a;

    public b(byte[] bArr) {
        this.f76264a = (byte[]) i.d(bArr);
    }

    @Override // com.bumptech.glide.load.engine.s
    public int a() {
        return this.f76264a.length;
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public Class<byte[]> b() {
        return byte[].class;
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.f76264a;
    }

    @Override // com.bumptech.glide.load.engine.s
    public void recycle() {
    }
}

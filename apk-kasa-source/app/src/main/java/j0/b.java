package j0;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import x.a;

/* JADX INFO: compiled from: GifBitmapProvider.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements a.InterfaceC0792a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0.d f79699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final a0.b f79700b;

    public b(a0.d dVar, @Nullable a0.b bVar) {
        this.f79699a = dVar;
        this.f79700b = bVar;
    }

    @Override // x.a.InterfaceC0792a
    @NonNull
    public byte[] a(int i11) {
        a0.b bVar = this.f79700b;
        return bVar == null ? new byte[i11] : (byte[]) bVar.c(i11, byte[].class);
    }

    @Override // x.a.InterfaceC0792a
    @NonNull
    public Bitmap b(int i11, int i12, @NonNull Bitmap.Config config) {
        return this.f79699a.e(i11, i12, config);
    }

    @Override // x.a.InterfaceC0792a
    @NonNull
    public int[] c(int i11) {
        a0.b bVar = this.f79700b;
        return bVar == null ? new int[i11] : (int[]) bVar.c(i11, int[].class);
    }

    @Override // x.a.InterfaceC0792a
    public void d(@NonNull Bitmap bitmap) {
        this.f79699a.c(bitmap);
    }

    @Override // x.a.InterfaceC0792a
    public void e(@NonNull byte[] bArr) {
        a0.b bVar = this.f79700b;
        if (bVar == null) {
            return;
        }
        bVar.put(bArr);
    }

    @Override // x.a.InterfaceC0792a
    public void f(@NonNull int[] iArr) {
        a0.b bVar = this.f79700b;
        if (bVar == null) {
            return;
        }
        bVar.put(iArr);
    }
}

package com.felipecsl.gifimageview.library;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.felipecsl.gifimageview.library.a;

/* JADX INFO: compiled from: SimpleBitmapProvider.java */
/* JADX INFO: loaded from: classes.dex */
final class e implements a.InterfaceC0066a {
    e() {
    }

    @Override // com.felipecsl.gifimageview.library.a.InterfaceC0066a
    public byte[] a(int i11) {
        return new byte[i11];
    }

    @Override // com.felipecsl.gifimageview.library.a.InterfaceC0066a
    @NonNull
    public Bitmap b(int i11, int i12, Bitmap.Config config) {
        return Bitmap.createBitmap(i11, i12, config);
    }

    @Override // com.felipecsl.gifimageview.library.a.InterfaceC0066a
    public int[] c(int i11) {
        return new int[i11];
    }
}

package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.EncodeStrategy;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: BitmapEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements y.g<Bitmap> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y.d<Integer> f3015b = y.d.f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y.d<Bitmap.CompressFormat> f3016c = y.d.e("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final a0.b f3017a;

    public c(@NonNull a0.b bVar) {
        this.f3017a = bVar;
    }

    private Bitmap.CompressFormat d(Bitmap bitmap, y.e eVar) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) eVar.c(f3016c);
        return compressFormat != null ? compressFormat : bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    @Override // y.g
    @NonNull
    public EncodeStrategy a(@NonNull y.e eVar) {
        return EncodeStrategy.TRANSFORMED;
    }

    @Override // y.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull com.bumptech.glide.load.engine.s<Bitmap> sVar, @NonNull File file, @NonNull y.e eVar) {
        boolean z11;
        Bitmap bitmap = sVar.get();
        Bitmap.CompressFormat compressFormatD = d(bitmap, eVar);
        s0.b.c("encode: [%dx%d] %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), compressFormatD);
        try {
            long jB = r0.e.b();
            int iIntValue = ((Integer) eVar.c(f3015b)).intValue();
            OutputStream cVar = null;
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        cVar = this.f3017a != null ? new com.bumptech.glide.load.data.c(fileOutputStream, this.f3017a) : fileOutputStream;
                        bitmap.compress(compressFormatD, iIntValue, cVar);
                        cVar.close();
                        try {
                            cVar.close();
                        } catch (IOException unused) {
                        }
                        z11 = true;
                    } catch (IOException e11) {
                        e = e11;
                        cVar = fileOutputStream;
                        if (Log.isLoggable("BitmapEncoder", 3)) {
                            Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                        }
                        if (cVar != null) {
                            try {
                                cVar.close();
                            } catch (IOException unused2) {
                            }
                        }
                        z11 = false;
                    } catch (Throwable th2) {
                        th = th2;
                        cVar = fileOutputStream;
                        if (cVar != null) {
                            try {
                                cVar.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (IOException e12) {
                e = e12;
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                Log.v("BitmapEncoder", "Compressed with type: " + compressFormatD + " of size " + r0.j.h(bitmap) + " in " + r0.e.a(jB) + ", options format: " + eVar.c(f3016c) + ", hasAlpha: " + bitmap.hasAlpha());
            }
            return z11;
        } finally {
            s0.b.d();
        }
    }
}

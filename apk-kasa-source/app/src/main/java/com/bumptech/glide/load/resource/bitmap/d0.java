package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.bitmap.r;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: StreamBitmapDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class d0 implements y.f<InputStream, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f3021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0.b f3022b;

    /* JADX INFO: compiled from: StreamBitmapDecoder.java */
    static class a implements r.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final RecyclableBufferedInputStream f3023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final r0.c f3024b;

        a(RecyclableBufferedInputStream recyclableBufferedInputStream, r0.c cVar) {
            this.f3023a = recyclableBufferedInputStream;
            this.f3024b = cVar;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.r.b
        public void a(a0.d dVar, Bitmap bitmap) throws IOException {
            IOException iOExceptionA = this.f3024b.a();
            if (iOExceptionA != null) {
                if (bitmap == null) {
                    throw iOExceptionA;
                }
                dVar.c(bitmap);
                throw iOExceptionA;
            }
        }

        @Override // com.bumptech.glide.load.resource.bitmap.r.b
        public void b() {
            this.f3023a.b();
        }
    }

    public d0(r rVar, a0.b bVar) {
        this.f3021a = rVar;
        this.f3022b = bVar;
    }

    @Override // y.f
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.bumptech.glide.load.engine.s<Bitmap> b(@NonNull InputStream inputStream, int i11, int i12, @NonNull y.e eVar) throws IOException {
        boolean z11;
        RecyclableBufferedInputStream recyclableBufferedInputStream;
        if (inputStream instanceof RecyclableBufferedInputStream) {
            recyclableBufferedInputStream = (RecyclableBufferedInputStream) inputStream;
            z11 = false;
        } else {
            z11 = true;
            recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream, this.f3022b);
        }
        r0.c cVarB = r0.c.b(recyclableBufferedInputStream);
        try {
            return this.f3021a.g(new r0.g(cVarB), i11, i12, eVar, new a(recyclableBufferedInputStream, cVarB));
        } finally {
            cVarB.release();
            if (z11) {
                recyclableBufferedInputStream.release();
            }
        }
    }

    @Override // y.f
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull InputStream inputStream, @NonNull y.e eVar) {
        return this.f3021a.p(inputStream);
    }
}

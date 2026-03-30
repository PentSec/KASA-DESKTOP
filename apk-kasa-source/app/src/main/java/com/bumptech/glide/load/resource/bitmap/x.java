package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: compiled from: ImageReader.java */
/* JADX INFO: loaded from: classes.dex */
interface x {

    /* JADX INFO: compiled from: ImageReader.java */
    public static final class a implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.load.data.k f3068a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a0.b f3069b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<ImageHeaderParser> f3070c;

        a(InputStream inputStream, List<ImageHeaderParser> list, a0.b bVar) {
            this.f3069b = (a0.b) r0.i.d(bVar);
            this.f3070c = (List) r0.i.d(list);
            this.f3068a = new com.bumptech.glide.load.data.k(inputStream, bVar);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.x
        public void a() {
            this.f3068a.c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.x
        public int b() throws IOException {
            return com.bumptech.glide.load.a.b(this.f3070c, this.f3068a.b(), this.f3069b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.x
        @Nullable
        public Bitmap c(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeStream(this.f3068a.b(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.x
        public ImageHeaderParser.ImageType d() throws IOException {
            return com.bumptech.glide.load.a.e(this.f3070c, this.f3068a.b(), this.f3069b);
        }
    }

    void a();

    int b() throws IOException;

    @Nullable
    Bitmap c(BitmapFactory.Options options) throws IOException;

    ImageHeaderParser.ImageType d() throws IOException;

    /* JADX INFO: compiled from: ImageReader.java */
    @RequiresApi(21)
    public static final class b implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a0.b f3071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<ImageHeaderParser> f3072b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ParcelFileDescriptorRewinder f3073c;

        b(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, a0.b bVar) {
            this.f3071a = (a0.b) r0.i.d(bVar);
            this.f3072b = (List) r0.i.d(list);
            this.f3073c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.x
        public int b() throws IOException {
            return com.bumptech.glide.load.a.a(this.f3072b, this.f3073c, this.f3071a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.x
        @Nullable
        public Bitmap c(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeFileDescriptor(this.f3073c.b().getFileDescriptor(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.x
        public ImageHeaderParser.ImageType d() throws IOException {
            return com.bumptech.glide.load.a.d(this.f3072b, this.f3073c, this.f3071a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.x
        public void a() {
        }
    }
}

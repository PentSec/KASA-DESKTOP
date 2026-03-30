package d0;

import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import d0.n;
import java.io.InputStream;

/* JADX INFO: compiled from: AssetUriLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class a<Data> implements n<Uri, Data> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f74106c = 22;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AssetManager f74107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0435a<Data> f74108b;

    /* JADX INFO: renamed from: d0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AssetUriLoader.java */
    public interface InterfaceC0435a<Data> {
        com.bumptech.glide.load.data.d<Data> a(AssetManager assetManager, String str);
    }

    /* JADX INFO: compiled from: AssetUriLoader.java */
    public static class b implements o<Uri, ParcelFileDescriptor>, InterfaceC0435a<ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f74109a;

        public b(AssetManager assetManager) {
            this.f74109a = assetManager;
        }

        @Override // d0.a.InterfaceC0435a
        public com.bumptech.glide.load.data.d<ParcelFileDescriptor> a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.h(assetManager, str);
        }

        @Override // d0.o
        @NonNull
        public n<Uri, ParcelFileDescriptor> b(r rVar) {
            return new a(this.f74109a, this);
        }
    }

    /* JADX INFO: compiled from: AssetUriLoader.java */
    public static class c implements o<Uri, InputStream>, InterfaceC0435a<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f74110a;

        public c(AssetManager assetManager) {
            this.f74110a = assetManager;
        }

        @Override // d0.a.InterfaceC0435a
        public com.bumptech.glide.load.data.d<InputStream> a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.m(assetManager, str);
        }

        @Override // d0.o
        @NonNull
        public n<Uri, InputStream> b(r rVar) {
            return new a(this.f74110a, this);
        }
    }

    public a(AssetManager assetManager, InterfaceC0435a<Data> interfaceC0435a) {
        this.f74107a = assetManager;
        this.f74108b = interfaceC0435a;
    }

    @Override // d0.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<Data> b(@NonNull Uri uri, int i11, int i12, @NonNull y.e eVar) {
        return new n.a<>(new q0.d(uri), this.f74108b.a(this.f74107a, uri.toString().substring(f74106c)));
    }

    @Override // d0.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }
}

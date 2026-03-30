package d0;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import d0.n;
import java.io.InputStream;

/* JADX INFO: compiled from: ResourceLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class s<Data> implements n<Integer, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n<Uri, Data> f74181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f74182b;

    /* JADX INFO: compiled from: ResourceLoader.java */
    public static final class a implements o<Integer, AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f74183a;

        public a(Resources resources) {
            this.f74183a = resources;
        }

        @Override // d0.o
        public n<Integer, AssetFileDescriptor> b(r rVar) {
            return new s(this.f74183a, rVar.d(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* JADX INFO: compiled from: ResourceLoader.java */
    public static class b implements o<Integer, ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f74184a;

        public b(Resources resources) {
            this.f74184a = resources;
        }

        @Override // d0.o
        @NonNull
        public n<Integer, ParcelFileDescriptor> b(r rVar) {
            return new s(this.f74184a, rVar.d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    /* JADX INFO: compiled from: ResourceLoader.java */
    public static class c implements o<Integer, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f74185a;

        public c(Resources resources) {
            this.f74185a = resources;
        }

        @Override // d0.o
        @NonNull
        public n<Integer, InputStream> b(r rVar) {
            return new s(this.f74185a, rVar.d(Uri.class, InputStream.class));
        }
    }

    /* JADX INFO: compiled from: ResourceLoader.java */
    public static class d implements o<Integer, Uri> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f74186a;

        public d(Resources resources) {
            this.f74186a = resources;
        }

        @Override // d0.o
        @NonNull
        public n<Integer, Uri> b(r rVar) {
            return new s(this.f74186a, v.c());
        }
    }

    public s(Resources resources, n<Uri, Data> nVar) {
        this.f74182b = resources;
        this.f74181a = nVar;
    }

    @Nullable
    private Uri d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f74182b.getResourcePackageName(num.intValue()) + '/' + this.f74182b.getResourceTypeName(num.intValue()) + '/' + this.f74182b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e11) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            Log.w("ResourceLoader", "Received invalid resource id: " + num, e11);
            return null;
        }
    }

    @Override // d0.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<Data> b(@NonNull Integer num, int i11, int i12, @NonNull y.e eVar) {
        Uri uriD = d(num);
        if (uriD == null) {
            return null;
        }
        return this.f74181a.b(uriD, i11, i12, eVar);
    }

    @Override // d0.n
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Integer num) {
        return true;
    }
}

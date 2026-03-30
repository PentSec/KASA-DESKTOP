package e0;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import d0.n;
import d0.o;
import d0.r;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* JADX INFO: compiled from: QMediaStoreUriLoader.java */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi(29)
public final class d<DataT> implements n<Uri, DataT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f74879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n<File, DataT> f74880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n<Uri, DataT> f74881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Class<DataT> f74882d;

    /* JADX INFO: compiled from: QMediaStoreUriLoader.java */
    private static abstract class a<DataT> implements o<Uri, DataT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f74883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<DataT> f74884b;

        a(Context context, Class<DataT> cls) {
            this.f74883a = context;
            this.f74884b = cls;
        }

        @Override // d0.o
        @NonNull
        public final n<Uri, DataT> b(@NonNull r rVar) {
            return new d(this.f74883a, rVar.d(File.class, this.f74884b), rVar.d(Uri.class, this.f74884b), this.f74884b);
        }
    }

    /* JADX INFO: compiled from: QMediaStoreUriLoader.java */
    @RequiresApi(29)
    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* JADX INFO: compiled from: QMediaStoreUriLoader.java */
    @RequiresApi(29)
    public static final class c extends a<InputStream> {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* JADX INFO: renamed from: e0.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: QMediaStoreUriLoader.java */
    private static final class C0459d<DataT> implements com.bumptech.glide.load.data.d<DataT> {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String[] f74885p = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f74886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n<File, DataT> f74887b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final n<Uri, DataT> f74888c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Uri f74889d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f74890e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f74891f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final y.e f74892g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final Class<DataT> f74893i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private volatile boolean f74894k;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @Nullable
        private volatile com.bumptech.glide.load.data.d<DataT> f74895o;

        C0459d(Context context, n<File, DataT> nVar, n<Uri, DataT> nVar2, Uri uri, int i11, int i12, y.e eVar, Class<DataT> cls) {
            this.f74886a = context.getApplicationContext();
            this.f74887b = nVar;
            this.f74888c = nVar2;
            this.f74889d = uri;
            this.f74890e = i11;
            this.f74891f = i12;
            this.f74892g = eVar;
            this.f74893i = cls;
        }

        @Nullable
        private n.a<DataT> b() throws FileNotFoundException {
            if (Environment.isExternalStorageLegacy()) {
                return this.f74887b.b(g(this.f74889d), this.f74890e, this.f74891f, this.f74892g);
            }
            return this.f74888c.b(f() ? MediaStore.setRequireOriginal(this.f74889d) : this.f74889d, this.f74890e, this.f74891f, this.f74892g);
        }

        @Nullable
        private com.bumptech.glide.load.data.d<DataT> c() throws FileNotFoundException {
            n.a<DataT> aVarB = b();
            if (aVarB != null) {
                return aVarB.f74158c;
            }
            return null;
        }

        private boolean f() {
            return this.f74886a.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        @NonNull
        private File g(Uri uri) throws FileNotFoundException {
            Cursor cursor = null;
            try {
                Cursor cursorQuery = this.f74886a.getContentResolver().query(uri, f74885p, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string)) {
                    File file = new File(string);
                    cursorQuery.close();
                    return file;
                }
                throw new FileNotFoundException("File path was empty in media store for: " + uri);
            } catch (Throwable th2) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th2;
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void a() {
            com.bumptech.glide.load.data.d<DataT> dVar = this.f74895o;
            if (dVar != null) {
                dVar.a();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.f74894k = true;
            com.bumptech.glide.load.data.d<DataT> dVar = this.f74895o;
            if (dVar != null) {
                dVar.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public DataSource d() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(@NonNull Priority priority, @NonNull d.a<? super DataT> aVar) {
            try {
                com.bumptech.glide.load.data.d<DataT> dVarC = c();
                if (dVarC == null) {
                    aVar.c(new IllegalArgumentException("Failed to build fetcher for: " + this.f74889d));
                    return;
                }
                this.f74895o = dVarC;
                if (this.f74894k) {
                    cancel();
                } else {
                    dVarC.e(priority, aVar);
                }
            } catch (FileNotFoundException e11) {
                aVar.c(e11);
            }
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public Class<DataT> getDataClass() {
            return this.f74893i;
        }
    }

    d(Context context, n<File, DataT> nVar, n<Uri, DataT> nVar2, Class<DataT> cls) {
        this.f74879a = context.getApplicationContext();
        this.f74880b = nVar;
        this.f74881c = nVar2;
        this.f74882d = cls;
    }

    @Override // d0.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<DataT> b(@NonNull Uri uri, int i11, int i12, @NonNull y.e eVar) {
        return new n.a<>(new q0.d(uri), new C0459d(this.f74879a, this.f74880b, this.f74881c, uri, i11, i12, eVar, this.f74882d));
    }

    @Override // d0.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && z.b.b(uri);
    }
}

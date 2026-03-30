package d0;

import android.util.Base64;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import d0.n;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: DataUrlLoader.java */
/* JADX INFO: loaded from: classes.dex */
public final class e<Model, Data> implements n<Model, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<Data> f74117a;

    /* JADX INFO: compiled from: DataUrlLoader.java */
    public interface a<Data> {
        Data a(String str) throws IllegalArgumentException;

        void close(Data data) throws IOException;

        Class<Data> getDataClass();
    }

    /* JADX INFO: compiled from: DataUrlLoader.java */
    public static final class c<Model> implements o<Model, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a<InputStream> f74121a = new a();

        /* JADX INFO: compiled from: DataUrlLoader.java */
        class a implements a<InputStream> {
            a() {
            }

            @Override // d0.e.a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void close(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // d0.e.a
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public InputStream a(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }

            @Override // d0.e.a
            public Class<InputStream> getDataClass() {
                return InputStream.class;
            }
        }

        @Override // d0.o
        @NonNull
        public n<Model, InputStream> b(@NonNull r rVar) {
            return new e(this.f74121a);
        }
    }

    public e(a<Data> aVar) {
        this.f74117a = aVar;
    }

    @Override // d0.n
    public boolean a(@NonNull Model model) {
        return model.toString().startsWith("data:image");
    }

    @Override // d0.n
    public n.a<Data> b(@NonNull Model model, int i11, int i12, @NonNull y.e eVar) {
        return new n.a<>(new q0.d(model), new b(model.toString(), this.f74117a));
    }

    /* JADX INFO: compiled from: DataUrlLoader.java */
    private static final class b<Data> implements com.bumptech.glide.load.data.d<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f74118a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a<Data> f74119b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Data f74120c;

        b(String str, a<Data> aVar) {
            this.f74118a = str;
            this.f74119b = aVar;
        }

        @Override // com.bumptech.glide.load.data.d
        public void a() {
            try {
                this.f74119b.close(this.f74120c);
            } catch (IOException unused) {
            }
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public DataSource d() {
            return DataSource.LOCAL;
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [Data, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.d
        public void e(@NonNull Priority priority, @NonNull d.a<? super Data> aVar) {
            try {
                Data dataA = this.f74119b.a(this.f74118a);
                this.f74120c = dataA;
                aVar.b(dataA);
            } catch (IllegalArgumentException e11) {
                aVar.c(e11);
            }
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public Class<Data> getDataClass() {
            return this.f74119b.getDataClass();
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }
}

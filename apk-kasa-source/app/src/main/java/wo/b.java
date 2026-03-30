package wo;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import d0.m;
import d0.n;
import d0.o;
import d0.r;
import java.io.InputStream;
import q0.d;
import y.e;

/* JADX INFO: compiled from: AesImageLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements n<c, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m<c, c> f92239a;

    /* JADX INFO: compiled from: AesImageLoader.java */
    public static class a implements o<c, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m<c, c> f92240a = new m<>(256);

        @Override // d0.o
        @NonNull
        public n<c, InputStream> b(@NonNull r rVar) {
            return new b(this.f92240a);
        }
    }

    public b(m<c, c> mVar) {
        this.f92239a = mVar;
    }

    @Override // d0.n
    @Nullable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<InputStream> b(@NonNull c cVar, int i11, int i12, @NonNull e eVar) {
        m<c, c> mVar = this.f92239a;
        if (mVar != null) {
            c cVarA = mVar.a(cVar, 0, 0);
            if (cVarA == null) {
                this.f92239a.b(cVar, 0, 0, cVar);
            } else {
                cVar = cVarA;
            }
        }
        return new n.a<>(new d(cVar), new wo.a(cVar));
    }

    @Override // d0.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull c cVar) {
        return cVar.f92242j != null;
    }
}

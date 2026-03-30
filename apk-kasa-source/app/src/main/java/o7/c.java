package o7;

import retrofit2.w;

/* JADX INFO: compiled from: RetrofitProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f83954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f83955b;

    /* JADX INFO: compiled from: RetrofitProvider.java */
    public interface a {
        w create();
    }

    public c(e eVar, a aVar) {
        this.f83954a = aVar;
        this.f83955b = eVar;
    }

    public w a(String str) {
        String str2;
        String string = this.f83954a.toString();
        if (str != null) {
            str2 = str + string;
        } else {
            str2 = str + this.f83954a.getClass().getCanonicalName();
        }
        w wVarA = this.f83955b.a(str2);
        if (wVarA != null) {
            return wVarA;
        }
        w wVarCreate = this.f83954a.create();
        this.f83955b.b(str2, wVarCreate);
        return wVarCreate;
    }
}

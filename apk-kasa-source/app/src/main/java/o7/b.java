package o7;

import o7.c;
import retrofit2.w;

/* JADX INFO: compiled from: RetrofitClient.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f83951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected volatile w f83952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected c.a f83953c;

    public b(String str) {
        this.f83951a = str;
    }

    @Override // o7.c.a
    public w create() {
        c.a aVar = this.f83953c;
        if (aVar != null) {
            return d.b(aVar).a(this.f83951a);
        }
        return null;
    }

    public void v1() {
        String str = this.f83951a;
        if (str != null) {
            d.a(str);
        }
    }

    public final <T> T w1(Class<T> cls) {
        if (this.f83952b == null) {
            this.f83952b = create();
        }
        if (this.f83952b != null) {
            return (T) this.f83952b.b(cls);
        }
        throw new IllegalArgumentException("Must be set Retrofit");
    }

    public b(String str, c.a aVar) {
        this.f83951a = str;
        this.f83953c = aVar;
    }
}

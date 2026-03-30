package f40;

import w30.e;

/* JADX INFO: compiled from: ParamsContainer.java */
/* JADX INFO: loaded from: classes6.dex */
public class b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f75667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f75668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private T f75669c;

    public b(String str, e eVar) {
        this.f75667a = str;
        this.f75668b = eVar;
    }

    public String a() {
        return this.f75667a;
    }

    public T b() {
        return this.f75669c;
    }

    public e c() {
        return this.f75668b;
    }

    public void d(T t11) {
        this.f75669c = t11;
    }
}

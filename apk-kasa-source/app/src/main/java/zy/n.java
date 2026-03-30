package zy;

/* JADX INFO: compiled from: TMPDataWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class n<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f94031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f94032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private T f94033c;

    public n(int i11, T t11) {
        this.f94031a = i11;
        this.f94033c = t11;
    }

    public T a() {
        return this.f94033c;
    }

    public int b() {
        return this.f94031a;
    }

    public void c(T t11) {
        this.f94033c = t11;
    }

    public n(int i11, String str, T t11) {
        this.f94031a = i11;
        this.f94032b = str;
        this.f94033c = t11;
    }
}

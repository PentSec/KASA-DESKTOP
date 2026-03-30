package xn;

/* JADX INFO: compiled from: BaseSingleChoiceListItemViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class a<T> implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f92855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    T f92856b;

    public a(String str, T t11) {
        this.f92855a = str;
        this.f92856b = t11;
    }

    @Override // xn.b
    public String getTitle() {
        return this.f92855a;
    }
}

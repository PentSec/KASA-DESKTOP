package b5;

/* JADX INFO: compiled from: Sum.java */
/* JADX INFO: loaded from: classes2.dex */
public class f extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Double f1017a = Double.valueOf(0.0d);

    @Override // b5.a
    protected Number b() {
        return this.f1017a;
    }

    @Override // b5.a
    protected void c(Number number) {
        this.f1017a = Double.valueOf(this.f1017a.doubleValue() + number.doubleValue());
    }
}

package b5;

/* JADX INFO: compiled from: StandardDeviation.java */
/* JADX INFO: loaded from: classes2.dex */
public class e extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Double f1014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Double f1015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Double f1016c;

    public e() {
        Double dValueOf = Double.valueOf(0.0d);
        this.f1014a = dValueOf;
        this.f1015b = dValueOf;
        this.f1016c = dValueOf;
    }

    @Override // b5.a
    protected Number b() {
        return Double.valueOf(Math.sqrt((this.f1014a.doubleValue() / this.f1016c.doubleValue()) - (((this.f1015b.doubleValue() * this.f1015b.doubleValue()) / this.f1016c.doubleValue()) / this.f1016c.doubleValue())));
    }

    @Override // b5.a
    protected void c(Number number) {
        this.f1015b = Double.valueOf(this.f1015b.doubleValue() + number.doubleValue());
        this.f1014a = Double.valueOf(this.f1014a.doubleValue() + (number.doubleValue() * number.doubleValue()));
        this.f1016c = Double.valueOf(this.f1016c.doubleValue() + 1.0d);
    }
}

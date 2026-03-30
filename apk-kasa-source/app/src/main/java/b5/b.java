package b5;

/* JADX INFO: compiled from: Average.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Double f1010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Double f1011b;

    public b() {
        Double dValueOf = Double.valueOf(0.0d);
        this.f1010a = dValueOf;
        this.f1011b = dValueOf;
    }

    @Override // b5.a
    protected Number b() {
        return this.f1011b.doubleValue() != 0.0d ? Double.valueOf(this.f1010a.doubleValue() / this.f1011b.doubleValue()) : Double.valueOf(0.0d);
    }

    @Override // b5.a
    protected void c(Number number) {
        this.f1011b = Double.valueOf(this.f1011b.doubleValue() + 1.0d);
        this.f1010a = Double.valueOf(this.f1010a.doubleValue() + number.doubleValue());
    }
}

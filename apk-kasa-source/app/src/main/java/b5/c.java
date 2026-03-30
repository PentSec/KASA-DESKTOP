package b5;

/* JADX INFO: compiled from: Max.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Double f1012a = Double.valueOf(Double.MIN_VALUE);

    @Override // b5.a
    protected Number b() {
        return this.f1012a;
    }

    @Override // b5.a
    protected void c(Number number) {
        if (this.f1012a.doubleValue() < number.doubleValue()) {
            this.f1012a = Double.valueOf(number.doubleValue());
        }
    }
}

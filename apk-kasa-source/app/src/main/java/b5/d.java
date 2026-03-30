package b5;

/* JADX INFO: compiled from: Min.java */
/* JADX INFO: loaded from: classes2.dex */
public class d extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Double f1013a = Double.valueOf(Double.MAX_VALUE);

    @Override // b5.a
    protected Number b() {
        return this.f1013a;
    }

    @Override // b5.a
    protected void c(Number number) {
        if (this.f1013a.doubleValue() > number.doubleValue()) {
            this.f1013a = Double.valueOf(number.doubleValue());
        }
    }
}

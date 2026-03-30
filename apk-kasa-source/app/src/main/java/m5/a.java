package m5;

import java.math.BigDecimal;

/* JADX INFO: compiled from: Location.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BigDecimal f82507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BigDecimal f82508b;

    public a(String str, String str2) {
        this.f82507a = new BigDecimal(str);
        this.f82508b = new BigDecimal(str2);
    }

    public BigDecimal a() {
        return this.f82507a;
    }

    public BigDecimal b() {
        return this.f82508b;
    }

    public a(double d11, double d12) {
        this.f82507a = new BigDecimal(d11);
        this.f82508b = new BigDecimal(d12);
    }
}

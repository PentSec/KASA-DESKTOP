package ma0;

import com.tplink.libtpmediastatistics.SSLClient;
import java.text.NumberFormat;
import java.util.Locale;

/* JADX INFO: compiled from: MeanValue.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f82636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f82637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final NumberFormat f82638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f82639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f82640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f82641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f82642g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f82643h;

    public c(String name) {
        this(name, false, 64);
    }

    public void a(double value) {
        double d11 = this.f82636a;
        int i11 = this.f82637b;
        this.f82636a = ((d11 * ((double) i11)) + value) / ((double) (i11 + 1));
        int i12 = i11 + 1;
        this.f82637b = i12;
        if (this.f82639d && ((long) i12) % this.f82640e == 0) {
            if (this.f82642g == null) {
                v70.d.a(this.f82643h + d());
                return;
            }
            v70.d.a(this.f82642g + SSLClient.WHITE_SPACE + d());
        }
    }

    public void b() {
        this.f82641f = j.a();
    }

    public void c() {
        if (this.f82641f > 0) {
            a(j.a() - this.f82641f);
        }
    }

    public String d() {
        return this.f82638c.format(e());
    }

    public double e() {
        return this.f82636a;
    }

    public String f() {
        return this.f82643h;
    }

    public String toString() {
        return this.f82643h;
    }

    public c(String name, boolean verbose, int nValue) {
        this.f82636a = 0.0d;
        this.f82637b = 0;
        NumberFormat numberInstance = NumberFormat.getNumberInstance(Locale.ENGLISH);
        this.f82638c = numberInstance;
        numberInstance.setMaximumFractionDigits(2);
        numberInstance.setGroupingUsed(false);
        this.f82639d = verbose;
        this.f82640e = nValue;
        this.f82643h = name;
    }
}

package ma0;

/* JADX INFO: compiled from: MeanThroughput.java */
/* JADX INFO: loaded from: classes6.dex */
public class b extends c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final double f82635i;

    public b(String name, int packetSize) {
        this(name, false, 64, packetSize);
    }

    @Override // ma0.c
    public double e() {
        return this.f82635i / super.e();
    }

    public b(String name, boolean verbose, int nValue, int packetSize) {
        super(name, verbose, nValue);
        this.f82635i = packetSize;
    }
}

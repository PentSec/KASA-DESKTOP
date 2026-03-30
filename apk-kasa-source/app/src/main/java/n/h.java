package n;

/* JADX INFO: compiled from: MeanCalculator.java */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f83041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f83042b;

    public void a(float f11) {
        float f12 = this.f83041a + f11;
        this.f83041a = f12;
        int i11 = this.f83042b + 1;
        this.f83042b = i11;
        if (i11 == Integer.MAX_VALUE) {
            this.f83041a = f12 / 2.0f;
            this.f83042b = i11 / 2;
        }
    }
}

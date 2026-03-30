package ec0;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: VideoInfo.java */
/* JADX INFO: loaded from: classes6.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private String f75129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f75130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f75131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f75132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int[] f75133e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f75135g = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f75134f = 0;

    public m(@NonNull String deviceIdMD5, int clientID, long startTime, long endTime) {
        this.f75129a = deviceIdMD5;
        this.f75130b = clientID;
        this.f75131c = startTime;
        this.f75132d = endTime;
    }

    public int a() {
        return this.f75130b;
    }

    @NonNull
    public String b() {
        return this.f75129a;
    }

    public long c() {
        return this.f75132d;
    }

    public int[] d() {
        return this.f75133e;
    }

    public int e() {
        return this.f75134f;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (!(o11 instanceof m)) {
            return false;
        }
        m mVar = (m) o11;
        return b().equals(mVar.b()) && f() == mVar.f() && c() == mVar.c() && e() == mVar.e();
    }

    public long f() {
        return this.f75131c;
    }

    public String g() {
        return this.f75129a + "_" + this.f75134f + "_" + this.f75131c + "_" + this.f75132d;
    }

    public void h(int clientID) {
        this.f75130b = clientID;
    }

    public int hashCode() {
        return ((f() + "_" + c()).hashCode() * 31) + b().hashCode();
    }

    public void i(int[] eventType) {
        this.f75133e = eventType;
    }
}

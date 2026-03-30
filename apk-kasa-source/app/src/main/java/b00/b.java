package b00;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: M3U8Ts.java */
/* JADX INFO: loaded from: classes6.dex */
public class b implements Comparable<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f955f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f956g;

    public b(String str, float f11, long j11, long j12) {
        this.f955f = null;
        this.f956g = null;
        this.f950a = str;
        this.f951b = f11;
        this.f953d = j11;
        this.f952c = j12;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull b bVar) {
        return this.f950a.compareTo(bVar.f950a);
    }

    public String b() {
        return this.f956g;
    }

    public String c() {
        return this.f955f;
    }

    public int d() {
        return this.f954e;
    }

    public long f() {
        return this.f952c;
    }

    public long g() {
        return this.f953d;
    }

    public float h() {
        return this.f951b;
    }

    public String toString() {
        return this.f950a + " (" + this.f951b + "sec)";
    }

    public b(String str, float f11, long j11, long j12, int i11, String str2, String str3) {
        this.f950a = str;
        this.f951b = f11;
        this.f953d = j11;
        this.f952c = j12;
        this.f954e = i11;
        this.f955f = str2;
        this.f956g = str3;
    }
}

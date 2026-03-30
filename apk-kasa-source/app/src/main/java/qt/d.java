package qt;

import java.util.Objects;

/* JADX INFO: compiled from: SnapshotBean.java */
/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f87295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f87296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f87297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f87298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f87299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f87300f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f87301g;

    public d(String str, int i11, String str2, long j11, long j12, int i12) {
        this.f87295a = str;
        this.f87296b = i11;
        this.f87297c = str2;
        this.f87298d = j11;
        this.f87299e = j12;
        this.f87300f = i12;
    }

    public String a() {
        return this.f87295a;
    }

    public String b() {
        return this.f87301g;
    }

    public long c() {
        return this.f87299e;
    }

    public String d() {
        return this.f87297c;
    }

    public long e() {
        return this.f87298d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f87298d == dVar.f87298d && this.f87299e == dVar.f87299e && this.f87300f == dVar.f87300f && this.f87295a.equals(dVar.f87295a);
    }

    public int f() {
        return this.f87300f;
    }

    public int g() {
        return this.f87296b;
    }

    public void h(String str) {
        this.f87301g = str;
    }

    public int hashCode() {
        return Objects.hash(this.f87295a, Long.valueOf(this.f87298d), Long.valueOf(this.f87299e), Integer.valueOf(this.f87300f));
    }
}

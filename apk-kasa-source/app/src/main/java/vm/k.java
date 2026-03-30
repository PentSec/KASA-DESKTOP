package vm;

/* JADX INFO: compiled from: StandardTimezone.java */
/* JADX INFO: loaded from: classes3.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f91697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f91698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f91699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f91700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f91701e;

    public k(String str, String str2, String str3, Boolean bool, String str4) {
        this.f91697a = str;
        this.f91698b = str2;
        this.f91699c = str3;
        this.f91700d = bool;
        this.f91701e = str4;
    }

    public String a() {
        return this.f91699c;
    }

    public String b() {
        return this.f91697a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f91697a.equals(((k) obj).f91697a);
    }

    public int hashCode() {
        return this.f91697a.hashCode();
    }
}

package ik0;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f78587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f78588b;

    public a(String str, String str2) {
        this.f78587a = str;
        this.f78588b = str2;
    }

    private int a(String str) {
        if (str == null) {
            return 1;
        }
        return str.hashCode();
    }

    private boolean d(String str, String str2) {
        if (str == str2) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        return str.equals(str2);
    }

    public String b() {
        return this.f78587a;
    }

    public String c() {
        return this.f78588b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return aVar == this || (d(this.f78587a, aVar.f78587a) && d(this.f78588b, aVar.f78588b));
    }

    public int hashCode() {
        return a(this.f78587a) + (a(this.f78588b) * 31);
    }
}

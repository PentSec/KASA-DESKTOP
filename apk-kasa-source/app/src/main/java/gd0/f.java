package gd0;

/* JADX INFO: compiled from: ShortcutItemViewModel.java */
/* JADX INFO: loaded from: classes6.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f76575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f76576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f76577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f76578d;

    private f(String str, String str2, String str3) {
        this.f76575a = str;
        this.f76576b = str2;
        this.f76577c = str3;
    }

    public static f a(String str, String str2, String str3) {
        return new f(str, str2, str3);
    }

    public String b() {
        return this.f76577c;
    }

    public String c() {
        return this.f76575a;
    }

    public String d() {
        return this.f76576b;
    }

    public boolean e() {
        return this.f76578d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f76575a.equals(((f) obj).f76575a);
    }

    public void f(boolean z11) {
        this.f76578d = z11;
    }

    public int hashCode() {
        return this.f76575a.hashCode();
    }
}

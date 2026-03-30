package x40;

/* JADX INFO: compiled from: AppPackageUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static String a() {
        try {
            return t40.b.f89910a.getPackageManager().getPackageInfo(t40.b.f89910a.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return "UnKnown";
        }
    }
}

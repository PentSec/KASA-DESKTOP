package i;

/* JADX INFO: compiled from: Marker.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f77666d = "\r";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f77667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f77668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f77669c;

    public g(String str, float f11, float f12) {
        this.f77667a = str;
        this.f77669c = f12;
        this.f77668b = f11;
    }

    public boolean a(String str) {
        if (this.f77667a.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.f77667a.endsWith(f77666d)) {
            String str2 = this.f77667a;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}

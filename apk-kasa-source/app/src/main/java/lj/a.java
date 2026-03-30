package lj;

import android.text.TextUtils;

/* JADX INFO: compiled from: DeviceVersionInstance.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f81966b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f81967a;

    public static a b() {
        if (f81966b == null) {
            f81966b = new a();
        }
        return f81966b;
    }

    public static boolean c() {
        String strA = b().a();
        return strA != null && TextUtils.equals(strA, "V1");
    }

    public String a() {
        return this.f81967a;
    }

    public void d(String str) {
        if (str == null) {
            this.f81967a = null;
            return;
        }
        if (str.startsWith("1.")) {
            this.f81967a = "V1";
        } else if (str.startsWith("2.")) {
            this.f81967a = "V2";
        } else {
            this.f81967a = str;
        }
    }
}

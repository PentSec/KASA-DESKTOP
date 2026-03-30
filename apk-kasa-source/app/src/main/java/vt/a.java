package vt;

import android.util.Log;

/* JADX INFO: compiled from: AESEncryptUtil.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f91797a = a.class.getSimpleName() + " --> ";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static xb0.a f91798b;

    public a(String str, String str2) {
        f91798b = new xb0.a(str, str2);
    }

    private void c(Exception exc) {
        exc.printStackTrace();
        String str = f91797a;
        Log.e(str, str + exc);
    }

    public String a(String str) {
        try {
            return f91798b.a(str);
        } catch (Exception e11) {
            c(e11);
            return null;
        }
    }

    public String b(String str) {
        try {
            return f91798b.c(str);
        } catch (Exception e11) {
            c(e11);
            return null;
        }
    }
}

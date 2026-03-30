package g80;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* JADX INFO: compiled from: PreferenceHelper.java */
/* JADX INFO: loaded from: classes6.dex */
public class k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static k f76471f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f76472a = "PreferenceHelper";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f76473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f76474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SharedPreferences f76475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f76476e;

    private k() {
    }

    public static k a() {
        if (f76471f == null) {
            synchronized (k.class) {
                if (f76471f == null) {
                    f76471f = new k();
                }
            }
        }
        return f76471f;
    }

    private String b(String str, String str2) {
        return this.f76475d.getString(str, str2);
    }

    private void d(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f76475d.edit();
        editorEdit.putString(str, str2);
        editorEdit.commit();
    }

    public void c(Context context, String str) {
        this.f76473b = context;
        this.f76474c = str;
        this.f76475d = context.getSharedPreferences("DecoSmartPrefsFile", 0);
        this.f76476e = new a(this.f76474c);
    }

    public boolean e(String str, boolean z11) {
        return this.f76475d.getBoolean(str, z11);
    }

    public String f(String str, String str2) {
        if (this.f76476e == null) {
            return b(str, str2);
        }
        try {
            return this.f76476e.c(b(str, str2), this.f76473b);
        } catch (Exception unused) {
            return str2;
        }
    }

    public void g(String str) {
        SharedPreferences.Editor editorEdit = this.f76475d.edit();
        editorEdit.remove(str);
        editorEdit.commit();
    }

    public void h(String str, boolean z11) {
        SharedPreferences.Editor editorEdit = this.f76475d.edit();
        editorEdit.putBoolean(str, z11);
        editorEdit.commit();
    }

    public void i(String str, String str2) {
        String strF;
        a aVar = this.f76476e;
        if (aVar == null) {
            d(str, str2);
            return;
        }
        if (str2 == null) {
            strF = null;
        } else {
            try {
                strF = aVar.f(str2, this.f76473b);
            } catch (Exception unused) {
                return;
            }
        }
        d(str, strF);
    }
}

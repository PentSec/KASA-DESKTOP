package x7;

import android.content.Context;
import android.content.SharedPreferences;
import com.tplink.hellotp.util.r;

/* JADX INFO: compiled from: TPSettings.java */
/* JADX INFO: loaded from: classes3.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f92560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f92561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SharedPreferences f92562c;

    public k(Context context, String str) {
        r.e("TPSettings", "object of " + str + " created");
        this.f92560a = context;
        this.f92561b = str;
        this.f92562c = context.getSharedPreferences(str, 0);
    }

    public String a(String str) {
        return this.f92562c.getString(str, "");
    }

    public String b(String str, String str2) {
        return this.f92562c.getString(str, str2);
    }

    public void c(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.f92562c.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }
}

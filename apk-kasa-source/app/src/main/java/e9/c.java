package e9;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.tplink.hellotp.features.accountmanagement.accountsetting.AccountSettingCountry;
import com.tplink.hellotp.util.r;
import com.tplink.libbaseui.base.utils.login.CloudRegionCode;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.common.utils.Utils;
import java.util.HashMap;

/* JADX INFO: compiled from: AccountSettingPersistence.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f74988a = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f74989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f74990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f74991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static SharedPreferences f74992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static c f74993f;

    static {
        String simpleName = c.class.getSimpleName();
        f74989b = simpleName + ".KEY_USER_COUNTRY_CODE";
        f74990c = simpleName + ".KEY_COUNTRY_LIST_MAP";
        f74991d = simpleName + ".KEY_COUNTRY_LIST_JSON";
    }

    private c(Context context) {
        f74992e = context.getApplicationContext().getSharedPreferences("user_account_setting_pref_file", 0);
    }

    public static c d(Context context) {
        if (f74993f == null) {
            f74993f = new c(context);
        }
        return f74993f;
    }

    public void a() {
        SharedPreferences.Editor editorEdit = f74992e.edit();
        editorEdit.remove(f74989b);
        editorEdit.apply();
    }

    public String b() {
        try {
            String string = f74992e.getString(f74989b, null);
            if (string != null) {
                return string;
            }
        } catch (Exception e11) {
            r.b(f74988a, Log.getStackTraceString(e11));
        }
        return zd0.b.f();
    }

    public boolean c() {
        return CloudRegionCode.isSymbolEuRegion(b());
    }

    public boolean e(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            SharedPreferences.Editor editorEdit = f74992e.edit();
            editorEdit.putString(f74989b, str);
            return editorEdit.commit();
        } catch (Exception e11) {
            r.b(f74988a, Log.getStackTraceString(e11));
            return false;
        }
    }

    public void f(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = f74992e.edit();
            editorEdit.putString(f74991d, str);
            HashMap map = new HashMap();
            for (AccountSettingCountry accountSettingCountry : (AccountSettingCountry[]) Utils.C(str, AccountSettingCountry[].class)) {
                map.put(accountSettingCountry.getCode(), accountSettingCountry.getName());
            }
            editorEdit.putString(f74990c, JsonUtils.p(map));
            editorEdit.commit();
        } catch (Exception e11) {
            r.b(f74988a, Log.getStackTraceString(e11));
        }
    }
}

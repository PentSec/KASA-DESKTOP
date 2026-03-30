package b70;

import android.app.Application;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.MaterialsResult;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.TokenInfo;
import j70.e;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import l70.d;
import l70.g;
import l70.h;

/* JADX INFO: compiled from: IAMCacheImp.java */
/* JADX INFO: loaded from: classes6.dex */
public class c implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f1077d = e.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences f1078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f1080c;

    /* JADX INFO: compiled from: IAMCacheImp.java */
    class a extends com.google.gson.reflect.a<HashMap<String, String>> {
        a() {
        }
    }

    /* JADX INFO: compiled from: IAMCacheImp.java */
    class b extends com.google.gson.reflect.a<HashMap<String, String>> {
        b() {
        }
    }

    /* JADX INFO: renamed from: b70.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IAMCacheImp.java */
    class C0029c extends com.google.gson.reflect.a<HashMap<String, Integer>> {
        C0029c() {
        }
    }

    public c(Application application, String str, String str2) {
        this.f1078a = application.getSharedPreferences("tp_iam_sp", 0);
        this.f1079b = str;
        this.f1080c = str2;
        h.d(application);
        r();
    }

    private void r() {
        File file = new File(this.f1079b);
        if (!file.exists()) {
            file.mkdir();
        }
        File file2 = new File(this.f1080c);
        if (file2.exists()) {
            return;
        }
        file2.mkdir();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s() {
        d.a(this.f1079b + File.separator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(String str) {
        String str2 = this.f1079b + File.separator + str;
        File file = new File(str2);
        if (file.exists()) {
            file.delete();
        }
        g.b(f1077d + " delete \n[file]:" + str2);
    }

    @Override // j70.e
    public String a(String str, String str2) {
        String string = this.f1078a.getString(str + str2, "");
        if (!string.isEmpty()) {
            String[] strArrSplit = string.split("\\|");
            if (strArrSplit.length == 2 && !strArrSplit[1].isEmpty()) {
                if (!l70.c.b(strArrSplit[1], l70.c.a(), 7)) {
                    return strArrSplit[0];
                }
                g.b("cached url is expired");
                return "";
            }
        }
        return "";
    }

    @Override // j70.e
    public void b(Map<String, String> map) {
        try {
            String strU = l70.e.f81742a.u(map);
            g.b(f1077d + " saveResourcesMap \n[resMapString]:" + strU);
            SharedPreferences.Editor editorEdit = this.f1078a.edit();
            editorEdit.putString("tp_iam_resources_map", strU);
            editorEdit.apply();
        } catch (Exception e11) {
            g.a(Log.getStackTraceString(e11));
        }
    }

    @Override // j70.e
    public void c(Map<String, String> map) {
        try {
            String strU = l70.e.f81742a.u(map);
            g.b(f1077d + " saveSplashResourcesMap \n[resMapString]:" + strU);
            SharedPreferences.Editor editorEdit = this.f1078a.edit();
            editorEdit.putString("tp_iam_splash_resources_map", strU);
            editorEdit.apply();
        } catch (Exception e11) {
            g.a(Log.getStackTraceString(e11));
        }
    }

    @Override // j70.e
    public void clear(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                h.g("tpIamCacheDirectory", "tpIam", "tp_iam_resources_map");
                h.g("tpIamCacheDirectory", "tpIam", "tasks" + str);
            }
        } catch (Exception e11) {
            g.a(Log.getStackTraceString(e11));
            e11.printStackTrace();
        }
        SharedPreferences.Editor editorEdit = this.f1078a.edit();
        String string = this.f1078a.getString("tp_iam_server_url_key", "");
        if (!string.isEmpty()) {
            editorEdit.remove(string);
            editorEdit.remove("tp_iam_server_url_key");
        }
        editorEdit.apply();
    }

    @Override // j70.e
    public void d(String str, MaterialsResult materialsResult) throws Throwable {
        if (TextUtils.isEmpty(str) || materialsResult == null) {
            return;
        }
        try {
            g.b(f1077d + " saveSplashMaterialsTask: " + l70.e.f81742a.u(materialsResult));
            StringBuilder sb2 = new StringBuilder();
            sb2.append("tasks");
            sb2.append(str);
            h.j("tpIamCacheDirectory", materialsResult, "tpIam", sb2.toString());
        } catch (Exception e11) {
            g.a(Log.getStackTraceString(e11));
            e11.printStackTrace();
        }
    }

    @Override // j70.e
    public void e(String str, String str2, TokenInfo tokenInfo) throws Throwable {
        try {
            h.i("tpIamCacheDirectory", tokenInfo, "tpIam", "tp_token_info_key" + str + str2);
        } catch (Exception e11) {
            g.a(Log.getStackTraceString(e11));
        }
    }

    @Override // j70.e
    public void f(Map<String, Integer> map) {
        try {
            String strU = l70.e.f81742a.u(map);
            g.b(f1077d + " saveBannerVersionsMap \n[resMapString]:" + strU);
            SharedPreferences.Editor editorEdit = this.f1078a.edit();
            editorEdit.putString("tp_iam_banner_version_map", strU);
            editorEdit.apply();
        } catch (Exception e11) {
            g.a(Log.getStackTraceString(e11));
        }
    }

    @Override // j70.e
    public Map<String, String> g() {
        try {
            String string = this.f1078a.getString("tp_iam_splash_resources_map", "");
            if (TextUtils.isEmpty(string)) {
                return new HashMap();
            }
            Map<String, String> map = (Map) l70.e.f81742a.m(string, new b().getType());
            g.b(f1077d + " getSplashResourcesMap \n[resMapString]:" + map);
            return map;
        } catch (Exception e11) {
            g.a(Log.getStackTraceString(e11));
            return new HashMap();
        }
    }

    @Override // j70.e
    public String getAccountId() {
        try {
            String str = (String) h.a("tpIamCacheDirectory", "tpIam", "tp_iam_account_id");
            g.b(f1077d + " getAccountId: " + str);
            return str;
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    @Override // j70.e
    public Map<String, String> h() {
        try {
            String string = this.f1078a.getString("tp_iam_resources_map", "");
            if (TextUtils.isEmpty(string)) {
                return new HashMap();
            }
            Map<String, String> map = (Map) l70.e.f81742a.m(string, new a().getType());
            g.b(f1077d + " getResourcesMap \n[resMapString]:" + map);
            return map;
        } catch (Exception e11) {
            g.a(Log.getStackTraceString(e11));
            return new HashMap();
        }
    }

    @Override // j70.e
    public void i(String str) throws Throwable {
        try {
            g.b(f1077d + " saveAccountId: " + str);
            h.i("tpIamCacheDirectory", str, "tpIam", "tp_iam_account_id");
        } catch (Exception e11) {
            e11.printStackTrace();
            g.a(Log.getStackTraceString(e11));
        }
    }

    @Override // j70.e
    public TokenInfo j(String str, String str2) {
        try {
            TokenInfo tokenInfo = (TokenInfo) h.a("tpIamCacheDirectory", "tpIam", "tp_token_info_key" + str + str2);
            return tokenInfo == null ? new TokenInfo() : tokenInfo;
        } catch (Exception e11) {
            g.a(Log.getStackTraceString(e11));
            return new TokenInfo();
        }
    }

    @Override // j70.e
    public Map<String, Integer> k() {
        try {
            String string = this.f1078a.getString("tp_iam_banner_version_map", "");
            if (TextUtils.isEmpty(string)) {
                return new HashMap();
            }
            Map<String, Integer> map = (Map) l70.e.f81742a.m(string, new C0029c().getType());
            g.b(f1077d + " getBannerVersionMap \n[resMapString]:" + map);
            return map;
        } catch (Exception e11) {
            g.a(Log.getStackTraceString(e11));
            return new HashMap();
        }
    }

    @Override // j70.e
    public void l(final String str) {
        i70.a.a().execute(new Runnable() { // from class: b70.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f1075a.t(str);
            }
        });
    }

    @Override // j70.e
    public void m() {
        i70.a.a().execute(new Runnable() { // from class: b70.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f1074a.s();
            }
        });
    }

    @Override // j70.e
    @Nullable
    public MaterialsResult n(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            MaterialsResult materialsResult = (MaterialsResult) h.b("tpIamCacheDirectory", "tpIam", "tasks" + str, MaterialsResult.class);
            g.b(f1077d + " getCacheSplashMaterialsTask: " + l70.e.f81742a.u(materialsResult));
            return materialsResult;
        } catch (Exception e11) {
            g.a(Log.getStackTraceString(e11));
            e11.printStackTrace();
            return null;
        }
    }

    @Override // j70.e
    public void o(String str, String str2, String str3) {
        SharedPreferences.Editor editorEdit = this.f1078a.edit();
        String str4 = str3 + "|" + l70.c.a();
        String string = this.f1078a.getString("tp_iam_server_url_key", "");
        String str5 = str + str2;
        if (!string.isEmpty() && !string.equals(str5)) {
            editorEdit.remove(string);
        }
        editorEdit.putString("tp_iam_server_url_key", str + str2);
        editorEdit.putString(str5, str4);
        editorEdit.apply();
    }
}

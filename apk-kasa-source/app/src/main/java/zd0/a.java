package zd0;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.tplink.common.g;
import com.tplink.hellotp.dependencyinjection.m1;
import com.tplink.hellotp.features.accountmanagement.logout.postlogout.PostLogoutTasksService;
import com.tplink.hellotp.service.HelloIOTCloudService;
import com.tplink.hellotp.util.r;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.android.db.AndroidDatabaseManager;
import com.tplinkra.common.crypto.Crypto;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.dao.AccountDAO;
import com.tplinkra.db.android.model.Account;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.exceptions.DBRuntimeException;
import com.tplinkra.tpcommon.tpclient.klap.KLAPSessionManager;
import e70.e;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import n8.f;
import u7.p;
import x7.i;
import z9.d;

/* JADX INFO: compiled from: AppConfig.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: m */
    private static a f93778m;

    /* JADX INFO: renamed from: n */
    private static SharedPreferences f93779n;

    /* JADX INFO: renamed from: a */
    private String f93780a;

    /* JADX INFO: renamed from: b */
    private String f93781b;

    /* JADX INFO: renamed from: c */
    private String f93782c;

    /* JADX INFO: renamed from: d */
    private boolean f93783d = false;

    /* JADX INFO: renamed from: e */
    private String f93784e;

    /* JADX INFO: renamed from: f */
    private AndroidDatabaseManager f93785f;

    /* JADX INFO: renamed from: g */
    private bn.a f93786g;

    /* JADX INFO: renamed from: h */
    private Application f93787h;

    /* JADX INFO: renamed from: i */
    private String f93788i;

    /* JADX INFO: renamed from: j */
    private String f93789j;

    /* JADX INFO: renamed from: k */
    private String f93790k;

    /* JADX INFO: renamed from: l */
    private String f93791l;

    private AndroidDatabaseManager A() {
        if (this.f93785f == null) {
            this.f93785f = m8.a.a(this.f93787h);
        }
        return this.f93785f;
    }

    @Nullable
    private DeviceContext B(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            Device device = (Device) Utils.C(str, Device.class);
            i iVarU = i.u();
            se.b.b(device, z());
            return iVarU.f().b().f(device);
        } catch (Exception e11) {
            Log.e("AppConfig", "failed to deserialize device", e11);
            return null;
        }
    }

    private synchronized boolean B0() {
        return x0("if_account_info_migrated", true);
    }

    private Device F(DeviceContext deviceContext) {
        Device deviceE = i.u().f().b().e(deviceContext);
        se.b.g(deviceE, z());
        return deviceE;
    }

    @Nullable
    private String Q() {
        String strU = U("password");
        if (!TextUtils.isEmpty(strU)) {
            return strU;
        }
        List<Account> allAccounts = A().getAccountDAO().getAllAccounts();
        if (allAccounts == null || allAccounts.size() <= 0) {
            return null;
        }
        return allAccounts.get(0).getPassword();
    }

    public static String W() {
        try {
            return Build.VERSION.RELEASE;
        } catch (UnsupportedOperationException e11) {
            Log.e("AppConfig", e11.toString());
            return "";
        }
    }

    private void a() {
        if (this.f93787h == null) {
            return;
        }
        ((com.tplink.hellotp.data.appsetting.a) i.u().h().get(com.tplink.hellotp.data.appsetting.a.class)).D();
    }

    private void b() {
        KLAPSessionManager.INSTANCE.clearSessionInfos();
    }

    private void c() {
        i iVarU;
        da.a aVarJ;
        if (this.f93787h == null || (aVarJ = (iVarU = i.u()).j()) == null) {
            return;
        }
        aVarJ.b().d();
        ((d) iVarU.h().get(d.class)).b(null);
    }

    private void d() {
        com.tplink.hellotp.features.rules.b bVarM;
        if (this.f93787h == null || (bVarM = i.u().m()) == null) {
            return;
        }
        ((com.tplink.hellotp.features.rules.a) bVarM.b()).e();
    }

    private void e() {
        if (this.f93787h == null) {
            return;
        }
        km.c cVar = (km.c) i.u().h().get(km.c.class);
        cVar.b();
        cVar.a();
    }

    private void f() {
        try {
            AccountDAO accountDAO = A().getAccountDAO();
            List<Account> allAccounts = accountDAO.getAllAccounts();
            if (allAccounts == null || allAccounts.isEmpty()) {
                return;
            }
            Iterator<Account> it = allAccounts.iterator();
            while (it.hasNext()) {
                accountDAO.remove(it.next());
            }
        } catch (DBRuntimeException e11) {
            Log.e("AppConfig", "Cleanup accounts failed " + e11.getMessage());
        }
    }

    private void g() {
        lh.d dVar;
        m1 m1VarH = i.u().h();
        if (m1VarH == null || (dVar = (lh.d) m1VarH.get(lh.d.class)) == null) {
            return;
        }
        dVar.g();
    }

    private void i() {
        com.tplink.hellotp.features.scene.b bVarN = i.u().n();
        if (bVarN != null) {
            bVarN.a().f();
        }
    }

    private void j() {
        i.u().c().getDiscoveryManager().m();
    }

    private void l(String str, Object obj) {
        r.a("AppConfig", "emit app config changed: " + str + SSLClient.WHITE_SPACE + obj);
        ve0.c.b().i(new cn.b(str, obj));
    }

    private void m() {
        x0("if_account_activated", false);
    }

    public static a m0() {
        return r();
    }

    private void n() {
        rh.b.f(this.f93787h).a();
        e9.c.d(this.f93787h).a();
    }

    public static a n0(Context context) {
        return s(context);
    }

    private void o() {
        Application application = this.f93787h;
        if (application != null) {
            ul.b.b(application).a();
        }
    }

    private void p() {
        if (TextUtils.isEmpty(V())) {
            N0("conf_subscription_session_terminal_uuid", UUID.randomUUID().toString());
        }
    }

    public static a r() {
        return s(i.e());
    }

    private String r0(String str) {
        return str == null ? "" : str.replace(SSLClient.COLON, "").replace("-", "").toLowerCase();
    }

    public static a s(Context context) {
        if (f93778m == null) {
            String string = context.getString(p.kasa_app_name);
            if (string == null) {
                string = "SmartHome";
            }
            f93779n = context.getSharedPreferences(string, 0);
            qb0.a.d("AppConfig", "wwww: mPreferences =" + f93779n + "   app name = " + string);
            f93778m = new a();
        }
        return f93778m;
    }

    private void s0() {
        Application application = this.f93787h;
        if (application != null) {
            HelloIOTCloudService.b(application, false);
        }
    }

    public static a t(i iVar) {
        return r();
    }

    private Crypto z() {
        return com.tplink.hellotp.features.device.security.crypto.a.b(f.b(), i.u());
    }

    public boolean A0(boolean z11) {
        return x0("hardware_acceleration_enabled", z11);
    }

    public String C(String str) {
        return U(r0(str) + "donlink_ssid");
    }

    public boolean C0(boolean z11) {
        return x0("CONF_HAS_PRIVACY_POLICE_SHOWN_V2", z11);
    }

    @Deprecated
    public DeviceContext D() {
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) B(U("active_device"));
        if (deviceContextImpl == null) {
            return null;
        }
        return deviceContextImpl;
    }

    public boolean D0(boolean z11) {
        return x0("CONF_HAS_TERM_OF_USE_SHOWN", z11);
    }

    @Nullable
    public String E() {
        return b.d();
    }

    public boolean E0(String str, Integer num) {
        SharedPreferences.Editor editorEdit = f93779n.edit();
        editorEdit.putInt(str, num.intValue());
        boolean zCommit = editorEdit.commit();
        l(str, num);
        return zCommit;
    }

    public synchronized boolean F0(boolean z11) {
        this.f93783d = z11;
        return x0("logged_in", z11);
    }

    public boolean G() {
        return w("hardware_acceleration_enabled", true);
    }

    public void G0(String str, String str2) {
        try {
            N0("saved_wifi_ssid", str);
            N0("saved_wifi_password", z().b(str2));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public Integer H(String str) {
        return Integer.valueOf(f93779n.getInt(str, 0));
    }

    public void H0(String str, String str2) {
        try {
            N0("saved_wifi_ssid_5g", str);
            N0("saved_wifi_password_5g", z().b(str2));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public String I() {
        String strX = X();
        return TextUtils.isEmpty(strX) ? K() : strX;
    }

    public boolean I0(int i11) {
        return E0("security_version", Integer.valueOf(i11));
    }

    public String J() {
        return !TextUtils.isEmpty(this.f93784e) ? this.f93784e : U("appserver_url");
    }

    public boolean J0(boolean z11) {
        return x0("is_skip_onboarding_location_permission", z11);
    }

    public String K() {
        if (TextUtils.isEmpty(this.f93791l)) {
            this.f93791l = U("CONF_OLD_TERMINAL_ID");
        }
        return this.f93791l;
    }

    public boolean K0(boolean z11) {
        return x0("is_skip_onboarding_nearby_device_permission", z11);
    }

    public String L() {
        if (TextUtils.isEmpty(this.f93782c)) {
            this.f93782c = U("CONF_ACCOUNT_ID");
        }
        return this.f93782c;
    }

    public boolean L0() {
        return x0("has_smart_mode_appealed", true);
    }

    @Nullable
    public String M() {
        if (TextUtils.isEmpty(this.f93780a)) {
            List<Account> allAccounts = A().getAccountDAO().getAllAccounts();
            if (allAccounts == null || allAccounts.size() <= 0) {
                return null;
            }
            this.f93780a = allAccounts.get(0).getEmail();
        }
        return this.f93780a;
    }

    public boolean M0() {
        return x0("has_smart_mode_ke100_showed", true);
    }

    public String N() {
        if (TextUtils.isEmpty(this.f93781b)) {
            this.f93781b = Q();
        }
        return this.f93781b;
    }

    public synchronized boolean N0(String str, String str2) {
        boolean zCommit;
        SharedPreferences.Editor editorEdit = f93779n.edit();
        editorEdit.putString(str, str2);
        zCommit = editorEdit.commit();
        l(str, str2);
        return zCommit;
    }

    @Nullable
    public String O() {
        List<Account> allAccounts = A().getAccountDAO().getAllAccounts();
        if (allAccounts == null || allAccounts.size() <= 0) {
            return null;
        }
        return allAccounts.get(0).getToken();
    }

    public void O0(String str, String str2) {
        N0(r0(str) + "uplink_ssid", str2);
    }

    @Nullable
    public String P() {
        return b.e();
    }

    public boolean P0(boolean z11) {
        return x0("use_software_decoder", z11);
    }

    public String R() {
        String strU = U("saved_wifi_password");
        if (TextUtils.isEmpty(strU)) {
            return "";
        }
        try {
            return z().a(strU);
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    public String S() {
        String strU = U("saved_wifi_password_5g");
        if (TextUtils.isEmpty(strU)) {
            return "";
        }
        try {
            return z().a(strU);
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    public int T() {
        return H("security_version").intValue();
    }

    public String U(String str) {
        return f93779n.getString(str, "");
    }

    @Nullable
    public String V() {
        return U("conf_subscription_session_terminal_uuid");
    }

    @Nullable
    public String X() {
        Application application = this.f93787h;
        if (application == null) {
            return "";
        }
        if (this.f93786g == null) {
            this.f93786g = bn.a.a(application);
        }
        return this.f93786g.c();
    }

    @Nullable
    public String Y() {
        return b.g();
    }

    public String Z(String str) {
        return U(r0(str) + "uplink_ssid");
    }

    public boolean a0() {
        return w("use_software_decoder", false);
    }

    public boolean b0() {
        return w("has_ambiance_guide_shown", false);
    }

    public synchronized boolean c0() {
        return b.h();
    }

    public synchronized boolean d0() {
        if (!this.f93783d) {
            this.f93783d = v("logged_in");
        }
        return this.f93783d;
    }

    public synchronized boolean e0() {
        return v("if_account_info_migrated");
    }

    public boolean f0() {
        return w("CONF_HAS_PRIVACY_POLICE_SHOWN_V2", false);
    }

    public boolean g0() {
        return w("has_smart_mode_appealed", false);
    }

    public void h(String str) {
        vm.c cVarI = i.u().i();
        if (cVarI == null) {
            return;
        }
        vm.f fVarA = cVarI.a();
        fVarA.g();
        fVarA.f();
    }

    public boolean h0() {
        return w("has_smart_mode_ke100_showed", false);
    }

    public boolean i0() {
        return w("CONF_HAS_TERM_OF_USE_SHOWN", false);
    }

    public boolean j0() {
        return w("CONF_HAS_TURN_ON_2FA_INTRODUCTION_SHOW", false);
    }

    public void k() {
        B0();
        F0(false);
        m();
        q0();
    }

    public boolean k0() {
        return true;
    }

    public void l0(Application application) {
        this.f93787h = application;
        this.f93788i = g.b(application);
        String strD = u7.b.d(application);
        this.f93790k = strD;
        N0("conf_terminalId", strD);
        String strA = u7.c.a(application);
        this.f93791l = strA;
        N0("CONF_OLD_TERMINAL_ID", strA);
        p();
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Android ");
            r();
            sb2.append(W());
            this.f93789j = URLEncoder.encode(sb2.toString(), "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            Log.e("AppConfig", e11.toString());
        }
    }

    public boolean o0() {
        return w("is_skip_onboarding_location_permission", false);
    }

    public boolean p0() {
        return w("is_skip_onboarding_nearby_device_permission", false);
    }

    @Deprecated
    public boolean q() {
        return v("active_device_exists");
    }

    public synchronized void q0() {
        PostLogoutTasksService.INSTANCE.a(this.f93787h);
        j();
        n();
        i();
        g();
        h(E());
        d();
        e();
        a();
        f();
        c();
        s0();
        o();
        b();
        e.t().h();
        e.t().clear();
        s30.e.p().a("");
    }

    public void t0(String str) {
        SharedPreferences.Editor editorEdit = f93779n.edit();
        editorEdit.remove(str);
        editorEdit.commit();
    }

    public String u() {
        return b.a();
    }

    @Deprecated
    public void u0(boolean z11) {
        x0("active_device_exists", z11);
    }

    public boolean v(String str) {
        return f93779n.getBoolean(str, false);
    }

    public boolean v0() {
        return x0("has_ambiance_guide_shown", true);
    }

    public boolean w(String str, boolean z11) {
        return f93779n.getBoolean(str, z11);
    }

    public void w0(String str) {
        this.f93788i = str;
    }

    public String x() {
        return U("saved_wifi_ssid");
    }

    public boolean x0(String str, boolean z11) {
        SharedPreferences.Editor editorEdit = f93779n.edit();
        editorEdit.putBoolean(str, z11);
        boolean zCommit = editorEdit.commit();
        l(str, Boolean.valueOf(z11));
        return zCommit;
    }

    public String y() {
        return U("saved_wifi_ssid_5g");
    }

    public void y0(String str, String str2) {
        N0(r0(str) + "donlink_ssid", str2);
    }

    @Deprecated
    public void z0(DeviceContext deviceContext) {
        N0("active_device", Utils.A0(F(deviceContext)));
    }
}

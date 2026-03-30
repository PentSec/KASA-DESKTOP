package u10;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.cloud.bean.common.IoTWebServiceIdParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.PlaySelectAudioParams;
import java.util.HashMap;
import java.util.Map;
import r10.d;
import xc0.b;

/* JADX INFO: compiled from: TPAppCloudContext.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final a f90401h = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, zp.a> f90402a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zp.a f90403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private n7.a f90404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f90405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private IoTWebServiceIdParams f90406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private zp.a f90407f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private zp.a f90408g;

    private a() {
    }

    private zp.a a(@NonNull TCAccountBean tCAccountBean) {
        if (this.f90404c == null) {
            throw new NullPointerException("mDefaultCloudEnvironment must be inited");
        }
        zp.a aVar = this.f90402a.get(tCAccountBean.getCloudUserName());
        if (aVar != null) {
            return aVar;
        }
        HashMap map = new HashMap(tCAccountBean.getAppServerMap());
        zp.a aVar2 = new zp.a(tCAccountBean, this.f90404c, this.f90405d, this.f90406e);
        tCAccountBean.setAppServerMap(map);
        this.f90403b = aVar2;
        this.f90402a.put(tCAccountBean.getCloudUserName(), aVar2);
        p10.a.a("cacheServerMap", b.i(tCAccountBean.getAppServerMap()));
        return aVar2;
    }

    private zp.a b() {
        return this.f90403b;
    }

    public static zp.a c(@NonNull TCAccountBean tCAccountBean) {
        return f90401h.a(tCAccountBean);
    }

    public static String d() {
        TCAccountBean tCAccountBeanE;
        zp.a aVarG = g();
        String accountId = (aVarG == null || (tCAccountBeanE = aVarG.e()) == null) ? "" : tCAccountBeanE.getAccountId();
        return accountId == null ? "" : accountId;
    }

    public static String e() {
        TCAccountBean tCAccountBeanE;
        zp.a aVarG = g();
        String appServerUrl = (aVarG == null || (tCAccountBeanE = aVarG.e()) == null) ? null : tCAccountBeanE.getAppServerUrl();
        return appServerUrl == null ? "" : appServerUrl;
    }

    public static String f() {
        TCAccountBean tCAccountBeanE;
        zp.a aVarG = g();
        String cloudUserName = (aVarG == null || (tCAccountBeanE = aVarG.e()) == null) ? "" : tCAccountBeanE.getCloudUserName();
        return cloudUserName == null ? "" : cloudUserName;
    }

    public static zp.a g() {
        a aVar = f90401h;
        return aVar.b() != null ? aVar.b() : aVar.f90407f;
    }

    public static zp.a h() {
        return f90401h.f90408g;
    }

    public static String i() {
        TCAccountBean tCAccountBeanE;
        zp.a aVarG = g();
        String email = (aVarG == null || (tCAccountBeanE = aVarG.e()) == null) ? null : tCAccountBeanE.getEmail();
        return email == null ? "" : email;
    }

    public static String j() {
        TCAccountBean tCAccountBeanE;
        zp.a aVarG = g();
        String password = (aVarG == null || (tCAccountBeanE = aVarG.e()) == null) ? null : tCAccountBeanE.getPassword();
        return password == null ? "" : password;
    }

    public static String k() {
        TCAccountBean tCAccountBeanE;
        zp.a aVarG = g();
        String countryCode = (aVarG == null || (tCAccountBeanE = aVarG.e()) == null) ? null : tCAccountBeanE.getCountryCode();
        return countryCode == null ? "" : countryCode;
    }

    public static String l() {
        TCAccountBean tCAccountBeanE;
        zp.a aVarG = g();
        String token = (aVarG == null || (tCAccountBeanE = aVarG.e()) == null) ? null : tCAccountBeanE.getToken();
        return token == null ? "" : token;
    }

    public static String m() {
        TCAccountBean tCAccountBeanE;
        zp.a aVarG = g();
        String email = (aVarG == null || (tCAccountBeanE = aVarG.e()) == null) ? "" : tCAccountBeanE.getEmail();
        String strH = !TextUtils.isEmpty(email) ? ac0.a.h(email) : "";
        return strH == null ? "" : strH;
    }

    public static void n(n7.a aVar, String str, IoTWebServiceIdParams ioTWebServiceIdParams) {
        a aVar2 = f90401h;
        aVar2.f90404c = aVar;
        aVar2.f90405d = str;
        aVar2.f90406e = ioTWebServiceIdParams;
        TCAccountBean tCAccountBeanH0 = d.H0().h0();
        if (tCAccountBeanH0 != null) {
            c(tCAccountBeanH0);
        } else {
            aVar2.f90407f = new zp.a(new TCAccountBean(), aVar, str, ioTWebServiceIdParams);
        }
        aVar2.f90408g = new zp.a(new TCAccountBean("test@tp-link.net", PlaySelectAudioParams.TYPE_TEST), aVar, str, ioTWebServiceIdParams);
    }

    public static void o(String str) {
        f90401h.f90402a.remove(str);
    }
}

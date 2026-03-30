package kt;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.tplink.cloud.bean.webservice.params.ServiceStatusInfo;
import com.tplink.cloud.bean.webservice.params.ServiceStatusInfoParams;
import com.tplink.libbaseui.base.core.h;
import com.tplink.libcloud.repository.TCAppUpdateRepository;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import s30.e;

/* JADX INFO: compiled from: AboutUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class c {
    public static void b() {
        int i11 = h.f64144f;
        String strB = a.b();
        int iD = r10.d.H0().d(strB, 0);
        if (iD == 0 || iD < i11) {
            r10.d.H0().i(strB, i11);
            n();
        }
    }

    @SuppressLint({"CheckResult"})
    public static void c() {
        String strF = r10.d.H0().f(a.c(), "");
        boolean zG = g();
        if (TextUtils.isEmpty(strF) || OptionSwitch.isOn(strF) != zG) {
            o(zG).C();
        }
    }

    public static void d() {
        qb0.a.d("TPA", "关闭");
        e.p().b();
    }

    public static void e() {
        qb0.a.d("TPA", "开启");
        e.p().c();
    }

    public static boolean f() {
        return r10.d.H0().c("sp_has_agree_privacy_policy", false);
    }

    public static boolean g() {
        return r10.d.H0().c("is_enable_user_experience_improvement", false);
    }

    public static boolean h() {
        return r10.d.H0().c("has_remind_user_experience_improvement", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i(String str, boolean z11) throws Exception {
        r10.d.H0().k(str, OptionSwitch.fromBoolean(z11).getRaw());
    }

    public static void j(boolean z11) {
        r10.d.H0().h("sp_has_agree_privacy_policy", z11);
    }

    public static void k(boolean z11) {
        r10.d.H0().h("is_enable_user_experience_improvement", z11);
    }

    public static void l(boolean z11) {
        r10.d.H0().h("has_remind_user_experience_improvement", z11);
    }

    public static void m() {
        if (g()) {
            qb0.a.d("TPA", "开启");
            e.p().c();
        } else {
            qb0.a.d("TPA", "关闭");
            e.p().b();
        }
    }

    private static void n() {
        boolean zG = g();
        TCAppUpdateRepository tCAppUpdateRepository = (TCAppUpdateRepository) s7.b.a(u10.a.g(), TCAppUpdateRepository.class);
        ServiceStatusInfo serviceStatusInfo = new ServiceStatusInfo(ServiceStatusInfo.ServiceName.USER_EXPERIENCE_IMPROVE, ServiceStatusInfo.UploadType.AUTOMATIC, zG);
        com.google.gson.e eVar = new com.google.gson.e();
        eVar.o(xc0.b.j(serviceStatusInfo));
        tCAppUpdateRepository.e(new ServiceStatusInfoParams(h.f64139a, "ANDROID", h.f64140b, eVar)).C();
    }

    public static ze0.a o(final boolean z11) {
        TCAppUpdateRepository tCAppUpdateRepository = (TCAppUpdateRepository) s7.b.a(u10.a.g(), TCAppUpdateRepository.class);
        ServiceStatusInfo serviceStatusInfo = new ServiceStatusInfo(ServiceStatusInfo.ServiceName.USER_EXPERIENCE_IMPROVE, "manual", z11);
        com.google.gson.e eVar = new com.google.gson.e();
        eVar.o(xc0.b.j(serviceStatusInfo));
        ServiceStatusInfoParams serviceStatusInfoParams = new ServiceStatusInfoParams(h.f64139a, "ANDROID", h.f64140b, eVar);
        final String strC = a.c();
        return tCAppUpdateRepository.e(serviceStatusInfoParams).u(bf0.a.a()).l(new df0.a() { // from class: kt.b
            @Override // df0.a
            public final void run() throws Exception {
                c.i(strC, z11);
            }
        });
    }
}

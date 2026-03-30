package uo;

import android.util.Log;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libtapocameranetwork.model.Wifi;
import com.tplink.libtdp.bean.TDPCameraDevice;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import f00.EventValuePair;

/* JADX INFO: compiled from: CameraOnBoardingFireBaseUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f90944a = "g";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f90945b = false;

    public static void A(TDPCameraDevice tDPCameraDevice, Wifi wifi) {
        e("softap_connect_assert_succeed", tDPCameraDevice, wifi, f90945b);
    }

    public static void B(TDPCameraDevice tDPCameraDevice, Wifi wifi) {
        e("softap_connect_comm_failed", tDPCameraDevice, wifi, f90945b);
    }

    public static void C(TDPCameraDevice tDPCameraDevice, Wifi wifi) {
        e("softap_connect_no_ip", tDPCameraDevice, wifi, f90945b);
    }

    public static void D(TDPCameraDevice tDPCameraDevice, Wifi wifi) {
        e("softap_connect_succeed", tDPCameraDevice, wifi, f90945b);
    }

    public static void E(TDPCameraDevice tDPCameraDevice, boolean z11, Wifi wifi) {
        if (wifi == null) {
            qb0.a.f(f90944a, Log.getStackTraceString(new Throwable("wifi is null!")));
        } else {
            f00.c.d(ResetParams.ON_BOARDING, "softap_connect_to_ap", tDPCameraDevice, new EventValuePair("is_save_password", Boolean.valueOf(z11)), new EventValuePair("ssid_info", f00.c.a(new EventValuePair("rssi", Integer.valueOf(wifi.getRssi())), new EventValuePair("encrypt_type", wifi.getEncryption()), new EventValuePair("is_manual", Boolean.valueOf(f90945b)))));
        }
    }

    public static void F(TDPCameraDevice tDPCameraDevice, Wifi wifi) {
        e("softap_connect_wrong_pwd", tDPCameraDevice, wifi, f90945b);
    }

    public static void G(TDPCameraDevice tDPCameraDevice) {
        f00.c.d(ResetParams.ON_BOARDING, "softap_expected_ssid_unfound", tDPCameraDevice, new EventValuePair[0]);
    }

    public static void H(TDPCameraDevice tDPCameraDevice, Wifi wifi) {
        f90945b = true;
        e("softap_manual_ssid", tDPCameraDevice, wifi, true);
    }

    public static void I(TDPCameraDevice tDPCameraDevice) {
        f00.c.d(ResetParams.ON_BOARDING, "softap_multi_request_failed", tDPCameraDevice, new EventValuePair[0]);
    }

    public static void J(TDPCameraDevice tDPCameraDevice) {
        f00.c.d(ResetParams.ON_BOARDING, "softap_multi_request_succeed", tDPCameraDevice, new EventValuePair[0]);
    }

    public static void K() {
        f00.c.i(ResetParams.ON_BOARDING, "softap_scan_disconnected", new EventValuePair[0]);
    }

    public static void L(TDPCameraDevice tDPCameraDevice) {
        if (tDPCameraDevice == null) {
            qb0.a.f(f90944a, Log.getStackTraceString(new Throwable("cameraDevice is null!")));
        } else {
            f00.c.d(ResetParams.ON_BOARDING, "softap_scan_not_factory_succeed", tDPCameraDevice, new EventValuePair("mac", tDPCameraDevice.getMac()), new EventValuePair("owner", tDPCameraDevice.getOwner()), new EventValuePair("connectSSID", tDPCameraDevice.getConnectSsid()));
        }
    }

    public static void M(TDPCameraDevice tDPCameraDevice) {
        f00.c.d(ResetParams.ON_BOARDING, "softap_scan_succeed", tDPCameraDevice, new EventValuePair[0]);
    }

    public static void N() {
        f00.c.i(ResetParams.ON_BOARDING, "softap_scan_timeout", new EventValuePair[0]);
    }

    public static void O(TDPCameraDevice tDPCameraDevice, Wifi wifi) {
        f90945b = false;
        e("softap_select_ssid", tDPCameraDevice, wifi, false);
    }

    public static void P(TDPCameraDevice tDPCameraDevice) {
        f00.c.d(ResetParams.ON_BOARDING, "ap_user_confirm_and_ssid_not_same_connect_succeed", tDPCameraDevice, new EventValuePair[0]);
    }

    public static void Q(TDPCameraDevice tDPCameraDevice) {
        f00.c.d(ResetParams.ON_BOARDING, "softap_wifilist_failed", tDPCameraDevice, new EventValuePair[0]);
    }

    public static void R(TDPCameraDevice tDPCameraDevice) {
        f00.c.d(ResetParams.ON_BOARDING, "softap_wifilist_manual_failed", tDPCameraDevice, new EventValuePair[0]);
    }

    public static void S(TDPCameraDevice tDPCameraDevice) {
        f00.c.d(ResetParams.ON_BOARDING, "softap_wifilist_manual_succeed", tDPCameraDevice, new EventValuePair[0]);
    }

    public static void T(TDPCameraDevice tDPCameraDevice, boolean z11) {
        f00.c.d(ResetParams.ON_BOARDING, "softap_wifilist_succeed", tDPCameraDevice, new EventValuePair("ssid_used", Boolean.valueOf(z11)));
    }

    public static void U(String str) {
        f00.c.e(ResetParams.ON_BOARDING, "stop_physical_install_and_goto_charge", str, new EventValuePair[0]);
    }

    public static void V(String str, int i11) {
        f00.c.e(ResetParams.ON_BOARDING, "test_wifi_signal", str, new EventValuePair("wifi_signal", Integer.valueOf(i11)));
    }

    public static void a(TDPCameraDevice tDPCameraDevice, Wifi wifi) {
        String strM = u10.a.m();
        com.google.gson.e eVar = new com.google.gson.e();
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.r("type", "SMART.IPCAMERA");
        String deviceModel = tDPCameraDevice != null ? tDPCameraDevice.getDeviceModel() : "";
        if (deviceModel == null) {
            deviceModel = "";
        }
        jVar.r("model", deviceModel);
        String ssid = wifi != null ? wifi.getSsid() : "";
        if (ac0.b.d(ssid)) {
            ssid = "";
        }
        jVar.r("WIFI", ac0.a.h(ssid));
        String deviceId = tDPCameraDevice != null ? tDPCameraDevice.getDeviceId() : "";
        jVar.r("device_id", ac0.a.h(deviceId != null ? deviceId : ""));
        eVar.o(jVar);
        com.google.gson.j jVar2 = new com.google.gson.j();
        jVar2.o("device_list", eVar);
        jVar2.r("user_email", strM);
        f00.e.a().e("user_assets", "add_device", xc0.b.g(jVar2));
    }

    public static void b(TDPCameraDevice tDPCameraDevice) {
        f00.c.d(ResetParams.ON_BOARDING, "ap_cloud_save_device_name_failed", tDPCameraDevice, new EventValuePair[0]);
    }

    public static void c(TDPCameraDevice tDPCameraDevice) {
        f00.c.d(ResetParams.ON_BOARDING, "ap_cloud_save_device_name_succeeded", tDPCameraDevice, new EventValuePair[0]);
    }

    public static void d(TDPCameraDevice tDPCameraDevice) {
        f00.c.d(ResetParams.ON_BOARDING, "ap_cloud_discovery_succeed", tDPCameraDevice, new EventValuePair[0]);
    }

    private static void e(String str, TDPCameraDevice tDPCameraDevice, Wifi wifi, boolean z11) {
        com.google.gson.j jVarA;
        if (wifi == null) {
            qb0.a.f(f90944a, Log.getStackTraceString(new Throwable("wifi is null!")));
            jVarA = null;
        } else {
            jVarA = f00.c.a(new EventValuePair("rssi", Integer.valueOf(wifi.getRssi())), new EventValuePair("encrypt_type", wifi.getEncryption()), new EventValuePair("is_manual", Boolean.valueOf(z11)));
        }
        f00.c.d(ResetParams.ON_BOARDING, str, tDPCameraDevice, new EventValuePair("ssid_info", jVarA));
    }

    public static void f(TDPCameraDevice tDPCameraDevice) {
        f00.c.d(ResetParams.ON_BOARDING, "ap_local_save_device_name_failed", tDPCameraDevice, new EventValuePair[0]);
    }

    public static void g(TDPCameraDevice tDPCameraDevice) {
        f00.c.d(ResetParams.ON_BOARDING, "ap_local_save_device_name_succeed", tDPCameraDevice, new EventValuePair[0]);
    }

    public static void h(TDPCameraDevice tDPCameraDevice, Wifi wifi) {
        e("ap_scan_succeed", tDPCameraDevice, wifi, f90945b);
    }

    public static void i() {
        f00.c.i(ResetParams.ON_BOARDING, "location_denied", new EventValuePair[0]);
    }

    public static void j() {
        f00.c.i(ResetParams.ON_BOARDING, "location_granted", new EventValuePair[0]);
    }

    public static void k(TDPCameraDevice tDPCameraDevice, String str) {
        f00.c.d(ResetParams.ON_BOARDING, "onboarding_break", tDPCameraDevice, new EventValuePair("break_page", str));
    }

    public static void l(TDPCameraDevice tDPCameraDevice, Wifi wifi, String str, String str2) {
        x("onboarding_failed", tDPCameraDevice, str, str2, wifi, f90945b);
    }

    public static void m(TDPCameraDevice tDPCameraDevice) {
        f00.c.d(ResetParams.ON_BOARDING, "onboarding_retry", tDPCameraDevice, new EventValuePair[0]);
    }

    public static void n(TDPCameraDevice tDPCameraDevice, String str, String str2, boolean z11, boolean z12) {
        com.google.gson.j jVarB = f00.b.b(tDPCameraDevice);
        if (jVarB != null) {
            if (str != null) {
                jVarB.r(FirebaseAnalytics.Param.LOCATION, str);
            }
            if (str2 != null) {
                jVarB.r("device_name", str2);
            }
        }
        f00.c.f(ResetParams.ON_BOARDING, "onboarding_succeed", new EventValuePair("device_info", jVarB), new EventValuePair("onboarding_type", (z11 && z12) ? "wired,wireless" : z12 ? "wired" : "wireless"));
    }

    public static void o(TDPCameraDevice tDPCameraDevice) {
        f00.c.d(ResetParams.ON_BOARDING, "watch_video_click", tDPCameraDevice, new EventValuePair[0]);
    }

    public static void p() {
        f00.c.i(ResetParams.ON_BOARDING, "onboarding_entrance_hub", new EventValuePair("entrance_type", "home_add"));
    }

    public static void q() {
        f00.c.i(ResetParams.ON_BOARDING, "onboarding_entrance_hub", new EventValuePair("entrance_type", "subdevice_onboarding"));
    }

    public static void r() {
        f00.c.i(ResetParams.ON_BOARDING, "onboarding_entrance_subdevice", new EventValuePair("entrance_type", "home_add"));
    }

    public static void s() {
        f00.c.i(ResetParams.ON_BOARDING, "onboarding_entrance_subdevice", new EventValuePair("entrance_type", "hub_onboarding"));
    }

    public static void t() {
        f00.c.i(ResetParams.ON_BOARDING, "onboarding_entrance_subdevice", new EventValuePair("entrance_type", "hub_setting"));
    }

    public static void u(String str, String str2) {
        f00.c.e(ResetParams.ON_BOARDING, "choose_physical_install_type", str, new EventValuePair("physical_installation_mode", str2));
    }

    public static void v(String str, boolean z11) {
        f00.c.e(ResetParams.ON_BOARDING, "physical_install", str, new EventValuePair("skip_physical_installation", Integer.valueOf(z11 ? 1 : 0)));
    }

    public static void w(TDPCameraDevice tDPCameraDevice, Wifi wifi, String str, String str2) {
        x("quicksetup_save_click", tDPCameraDevice, str, str2, wifi, f90945b);
    }

    private static void x(String str, TDPCameraDevice tDPCameraDevice, String str2, String str3, Wifi wifi, boolean z11) {
        com.google.gson.j jVarA;
        if (wifi == null) {
            qb0.a.f(f90944a, Log.getStackTraceString(new Throwable("wifi is null!")));
            jVarA = null;
        } else {
            jVarA = f00.c.a(new EventValuePair("rssi", Integer.valueOf(wifi.getRssi())), new EventValuePair("encrypt_type", wifi.getEncryption()), new EventValuePair("is_manual", Boolean.valueOf(z11)));
        }
        com.google.gson.j jVarB = f00.b.b(tDPCameraDevice);
        if (jVarB != null) {
            if (str2 != null) {
                jVarB.r(FirebaseAnalytics.Param.LOCATION, str2);
            }
            if (str3 != null) {
                jVarB.r("device_name", str3);
            }
        }
        f00.c.f(ResetParams.ON_BOARDING, str, new EventValuePair("device_info", jVarB), new EventValuePair("ssid_info", jVarA));
    }

    public static void y(String str) {
        f00.c.i(ResetParams.ON_BOARDING, "softap_succeed", new EventValuePair("softap_name", str));
    }

    public static void z(TDPCameraDevice tDPCameraDevice) {
        f00.c.d(ResetParams.ON_BOARDING, "ap_user_confirm_and_ssid_unknown_connect_succeed", tDPCameraDevice, new EventValuePair[0]);
    }
}

package uo;

import android.text.TextUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.model.home.HomeGroupBean;
import com.tplink.iot.model.home.LocalDeviceBean;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libiotcloud.bean.DeviceManagerInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupBean;
import f00.EventValuePair;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: HomeFireBaseUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class n {
    public static void A(List<nt.g> list) {
        u("relocate", list);
    }

    public static void B(List<nt.g> list) {
        u("remove", list);
    }

    public static void C(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(baseALIoTDevice);
            D(arrayList);
        }
    }

    private static void D(List<BaseALIoTDevice> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        com.google.gson.j jVar = new com.google.gson.j();
        com.google.gson.e eVar = new com.google.gson.e();
        for (int i11 = 0; i11 < list.size(); i11++) {
            BaseALIoTDevice baseALIoTDevice = list.get(i11);
            if (baseALIoTDevice != null) {
                String deviceType = baseALIoTDevice.getDeviceType();
                String deviceModel = baseALIoTDevice.getDeviceModel();
                String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
                com.google.gson.j jVar2 = new com.google.gson.j();
                jVar2.r("type", deviceType);
                jVar2.r("model", deviceModel);
                jVar2.r("device_id", deviceIdMD5);
                eVar.o(jVar2);
            }
        }
        jVar.o("device_list", eVar);
        jVar.r("user_email", !TextUtils.isEmpty(u10.a.m()) ? u10.a.m() : "");
        f00.e.a().e("core_function", "remove_plug", xc0.b.g(jVar));
    }

    public static void E() {
        f00.c.i("home", "reorder_room_save_click", new EventValuePair[0]);
    }

    public static void F(int i11) {
        f00.c.i("home", "room_tab_click", new EventValuePair("room_type", i11 == 0 ? "all" : i11 == 1 ? "favorite" : "other"));
    }

    public static void G(List<nt.g> list) {
        u(FirebaseAnalytics.Event.SHARE, list);
    }

    public static void H() {
        f00.c.i("home", "home_shortcut_click", new EventValuePair[0]);
    }

    public static void I(List<nt.g> list) {
        u("unfavorite", list);
    }

    public static void J(List<nt.g> list) {
        com.google.gson.e eVar = new com.google.gson.e();
        com.google.gson.e eVar2 = new com.google.gson.e();
        for (int i11 = 0; i11 < list.size(); i11++) {
            nt.g gVar = list.get(i11);
            if (gVar instanceof LocalDeviceBean) {
                eVar.o(a((LocalDeviceBean) gVar));
            } else if (gVar instanceof HomeGroupBean) {
                eVar2.o(b((HomeGroupBean) gVar));
            }
        }
        f00.c.i("user_assets", "get_devices", new EventValuePair("device_list", eVar));
        f00.c.i("user_assets", "get_groups", new EventValuePair("group_number", Integer.valueOf(eVar2.size())), new EventValuePair("group_list", eVar2));
    }

    private static com.google.gson.j a(LocalDeviceBean localDeviceBean) {
        String deviceType;
        String deviceModel;
        BaseALIoTDevice baseALIoTDeviceG = localDeviceBean.g();
        boolean z11 = false;
        if (baseALIoTDeviceG != null) {
            deviceType = baseALIoTDeviceG.getDeviceType();
            deviceModel = baseALIoTDeviceG.getDeviceModel();
            DeviceManagerInfoBean deviceManagerInfo = baseALIoTDeviceG.getDeviceManagerInfo();
            if (deviceManagerInfo != null && deviceManagerInfo.getUserInfo() != null && deviceManagerInfo.getUserInfo().size() > 1) {
                z11 = true;
            }
        } else {
            deviceType = "";
            deviceModel = "";
        }
        boolean zU = localDeviceBean.u();
        boolean zIsOnline = localDeviceBean.g().isOnline();
        boolean zN = localDeviceBean.n();
        String strL = localDeviceBean.l();
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.r("type", deviceType);
        jVar.r("model", deviceModel);
        jVar.r("isOwner", zU ? "true" : "false");
        jVar.r("isFavorite", zN ? "true" : "false");
        jVar.r("isShared", z11 ? "true" : "false");
        jVar.r("isOnline", zIsOnline ? "true" : "false");
        jVar.r("device_id", strL);
        return jVar;
    }

    private static com.google.gson.j b(HomeGroupBean homeGroupBean) {
        String name;
        GroupBean groupBeanH = homeGroupBean.h();
        int size = 0;
        if (groupBeanH != null) {
            name = groupBeanH.getName();
            List<String> thingNames = groupBeanH.getThingNames();
            if (thingNames != null) {
                size = thingNames.size();
            }
        } else {
            name = "";
        }
        String str = name != null ? name : "";
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.r("group_name", str);
        jVar.q("device_number", Integer.valueOf(size));
        return jVar;
    }

    private static com.google.gson.j c(BaseALIoTDevice baseALIoTDevice) {
        String deviceType = baseALIoTDevice.getDeviceType();
        String deviceModel = baseALIoTDevice.getDeviceModel();
        String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.r("type", deviceType);
        jVar.r("model", deviceModel);
        jVar.r("device_id", deviceIdMD5);
        return jVar;
    }

    public static void d(boolean z11, String str) {
        if (r10.d.H0().H()) {
            return;
        }
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.r("has_device", z11 ? "true" : "false");
        jVar.r("user_email", str);
        f00.e.a().e("app_data", "active_login_user", xc0.b.g(jVar));
        r10.d.H0().p1(true);
    }

    public static void e() {
        f00.c.i("home", "add_click", new EventValuePair[0]);
    }

    public static void f() {
        f00.c.i("home", "add_device_button_click", new EventValuePair[0]);
    }

    public static void g() {
        f00.c.i("home", "add_group_button_click", new EventValuePair[0]);
    }

    public static void h() {
        f00.c.i("home", "add_home_click", new EventValuePair[0]);
    }

    public static void i() {
        f00.c.i("home", "add_room_success", new EventValuePair[0]);
    }

    public static void j() {
        f00.c.i("home", "all_click", new EventValuePair[0]);
    }

    public static void k(String str, boolean z11) {
        f00.c.h("home", "bulb_on_off", str, new EventValuePair("device_status", f00.c.c(z11)));
    }

    public static void l() {
        f00.c.i("home", "card_long_press_to_edit", new EventValuePair[0]);
    }

    public static void m() {
        f00.c.i("home", "classify_edit_click", new EventValuePair[0]);
    }

    public static void n() {
        f00.c.i("home", "classify_reorder_save_click", new EventValuePair[0]);
    }

    public static void o() {
        f00.c.i("home", "delete_home_click", new EventValuePair[0]);
    }

    public static void p(String str) {
        f00.c.g("home", "device_click", str, new EventValuePair[0]);
    }

    public static void q() {
        f00.c.i("home", "drag_to_sort", new EventValuePair[0]);
    }

    public static void r() {
        f00.c.i("home", "enter_home", new EventValuePair[0]);
    }

    public static void s(boolean z11, boolean z12) {
        f00.c.i("system", "google_service_check", new EventValuePair("google_play", Boolean.valueOf(z11)), new EventValuePair("google_service", Boolean.valueOf(z12)));
    }

    public static void t() {
        f00.c.i("home", "home_setting_click", new EventValuePair[0]);
    }

    private static void u(String str, List<nt.g> list) {
        BaseALIoTDevice baseALIoTDeviceG;
        if (list == null || list.size() == 0) {
            return;
        }
        com.google.gson.e eVar = new com.google.gson.e();
        for (nt.g gVar : list) {
            if ((gVar instanceof LocalDeviceBean) && (baseALIoTDeviceG = ((LocalDeviceBean) gVar).g()) != null) {
                eVar.o(c(baseALIoTDeviceG));
            }
        }
        f00.c.i("home", "long_press", new EventValuePair("click", str), new EventValuePair("device_list", eVar));
    }

    public static void v() {
        f00.c.i("home", "next_event_click", new EventValuePair[0]);
    }

    public static void w() {
        f00.c.i("home", "notification_center_click", new EventValuePair[0]);
    }

    public static void x(String str) {
        f00.c.h("home", "offline_device_click", str, new EventValuePair[0]);
    }

    public static void y(String str, boolean z11) {
        f00.c.h("home", "plug_on_off", str, new EventValuePair("device_status", f00.c.c(z11)));
    }

    public static void z() {
        f00.c.i("home", "preview_click", new EventValuePair[0]);
    }
}

package uo;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.model.home.LocalDeviceBean;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import f00.EventValuePair;
import java.util.List;

/* JADX INFO: compiled from: AllFireBaseUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static void a(String str, boolean z11) {
        f00.c.h("all", "bulb_on_off", str, new EventValuePair("device_status", f00.c.c(z11)));
    }

    public static void b(List<nt.g> list) {
        c("favorite", list);
    }

    private static void c(String str, List<nt.g> list) {
        BaseALIoTDevice baseALIoTDeviceG;
        if (list == null || list.size() == 0) {
            return;
        }
        com.google.gson.e eVar = new com.google.gson.e();
        for (nt.g gVar : list) {
            if ((gVar instanceof LocalDeviceBean) && (baseALIoTDeviceG = ((LocalDeviceBean) gVar).g()) != null) {
                String deviceType = baseALIoTDeviceG.getDeviceType();
                String deviceModel = baseALIoTDeviceG.getDeviceModel();
                String deviceIdMD5 = baseALIoTDeviceG.getDeviceIdMD5();
                com.google.gson.j jVar = new com.google.gson.j();
                jVar.r("type", deviceType);
                jVar.r("model", deviceModel);
                jVar.r("device_id", deviceIdMD5);
                eVar.o(jVar);
            }
        }
        f00.c.i("all", "long_press", new EventValuePair("click", str), new EventValuePair("device_list", eVar));
    }

    public static void d(String str) {
        f00.c.g("all", "offline_device_click", str, new EventValuePair[0]);
    }

    public static void e(String str, boolean z11) {
        f00.c.h("all", "plug_on_off", str, new EventValuePair("device_status", f00.c.c(z11)));
    }

    public static void f(List<nt.g> list) {
        c("relocate", list);
    }

    public static void g(List<nt.g> list) {
        c("remove", list);
    }

    public static void h(List<nt.g> list) {
        c(FirebaseAnalytics.Event.SHARE, list);
    }

    public static void i(List<nt.g> list) {
        c("unfavorite", list);
    }
}

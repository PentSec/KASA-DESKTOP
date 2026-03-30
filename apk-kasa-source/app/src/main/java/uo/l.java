package uo;

import com.tplink.iot.model.firmware.IotSeriesBean;
import f00.EventValuePair;
import lt.i0;

/* JADX INFO: compiled from: FirmwareUpdateFireBaseUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class l {
    public static void a() {
        f00.c.i("batch_firmware_update", "firmware_update_click", new EventValuePair[0]);
    }

    public static void b(IotSeriesBean iotSeriesBean) {
        com.google.gson.e eVar = new com.google.gson.e();
        com.google.gson.e eVar2 = new com.google.gson.e();
        if (iotSeriesBean != null && iotSeriesBean.getIoTDeviceStateList() != null) {
            for (i0 i0Var : iotSeriesBean.getIoTDeviceStateList()) {
                com.google.gson.j jVarB = f00.c.b(i0Var.a());
                if (jVarB != null) {
                    eVar.o(jVarB);
                    if (i0Var.b() == 3) {
                        eVar2.o(jVarB);
                    }
                }
            }
        }
        f00.c.i("batch_firmware_update", "firmware_update_complete", new EventValuePair("upgrade_device_list", eVar), new EventValuePair("success_upgrade_device_list", eVar2));
    }

    public static void c(String str) {
        f00.c.i("batch_firmware_update", "enter_firmware_update_page", new EventValuePair("entry", str));
    }

    public static void d() {
        f00.c.i("firmware_update", "enter_firmware_update_page", new EventValuePair[0]);
    }

    public static void e() {
        f00.c.i("firmware_update", "firmware_update_click", new EventValuePair[0]);
    }

    public static void f(String str, boolean z11) {
        com.google.gson.e eVar = new com.google.gson.e();
        com.google.gson.e eVar2 = new com.google.gson.e();
        com.google.gson.j jVarB = f00.c.b(str);
        if (jVarB != null) {
            eVar.o(jVarB);
            if (z11) {
                eVar2.o(jVarB);
            }
        }
        f00.c.i("batch_firmware_update", "firmware_update_complete", new EventValuePair("upgrade_device_list", eVar), new EventValuePair("success_upgrade_device_list", eVar2));
        f00.c.i("firmware_update", "firmware_update_complete", new EventValuePair[0]);
    }
}

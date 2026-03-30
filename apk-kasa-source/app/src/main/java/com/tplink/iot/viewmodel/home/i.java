package com.tplink.iot.viewmodel.home;

import android.content.Context;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import kotlin.Metadata;

/* JADX INFO: compiled from: HomeDeviceCategorySortUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0007¨\u0006\r"}, d2 = {"Lcom/tplink/iot/viewmodel/home/i;", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "", "b", "Landroid/content/Context;", "context", "deviceType", "", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f58494a = new i();

    private i() {
    }

    public static final String a(Context context, int deviceType) {
        kotlin.jvm.internal.j.h(context, "context");
        switch (deviceType) {
            case 1:
                String string = context.getString(R.string.iot_bulbs);
                kotlin.jvm.internal.j.g(string, "context.getString(R.string.iot_bulbs)");
                return string;
            case 2:
                String string2 = context.getString(R.string.iot_plugs);
                kotlin.jvm.internal.j.g(string2, "context.getString(R.string.iot_plugs)");
                return string2;
            case 3:
                String string3 = context.getString(R.string.iot_cameras);
                kotlin.jvm.internal.j.g(string3, "context.getString(R.string.iot_cameras)");
                return string3;
            case 4:
                String string4 = context.getString(R.string.iot_doorbells);
                kotlin.jvm.internal.j.g(string4, "context.getString(R.string.iot_doorbells)");
                return string4;
            case 5:
                String string5 = context.getString(R.string.iot_hubs);
                kotlin.jvm.internal.j.g(string5, "context.getString(R.string.iot_hubs)");
                return string5;
            case 6:
                String string6 = context.getString(R.string.iot_sensors);
                kotlin.jvm.internal.j.g(string6, "context.getString(R.string.iot_sensors)");
                return string6;
            case 7:
                String string7 = context.getString(R.string.iot_switches);
                kotlin.jvm.internal.j.g(string7, "context.getString(R.string.iot_switches)");
                return string7;
            case 8:
                String string8 = context.getString(R.string.iot_thermostats);
                kotlin.jvm.internal.j.g(string8, "context.getString(R.string.iot_thermostats)");
                return string8;
            case 9:
                String string9 = context.getString(R.string.iot_robot_vacuums);
                kotlin.jvm.internal.j.g(string9, "context.getString(R.string.iot_robot_vacuums)");
                return string9;
            default:
                String string10 = context.getString(R.string.iot_plugs);
                kotlin.jvm.internal.j.g(string10, "context.getString(R.string.iot_plugs)");
                return string10;
        }
    }

    public static final int b(BaseALIoTDevice baseALIoTDevice) {
        kotlin.jvm.internal.j.h(baseALIoTDevice, "baseALIoTDevice");
        if (baseALIoTDevice.isBulb()) {
            return 1;
        }
        if (baseALIoTDevice.isPlug()) {
            return 2;
        }
        int i11 = 4;
        if (!baseALIoTDevice.isDoorbell()) {
            if (!baseALIoTDevice.isCamera()) {
                i11 = 7;
                if (!baseALIoTDevice.isTapoProtocolSwitch()) {
                    if (baseALIoTDevice.isHub()) {
                        return 5;
                    }
                    if (!baseALIoTDevice.isTapoSensor()) {
                        if (baseALIoTDevice.isTapoEnergy()) {
                            return 8;
                        }
                        return baseALIoTDevice.isRobot() ? 9 : Integer.MAX_VALUE;
                    }
                    if (!com.tplink.iot.Utils.iot.a0.s(baseALIoTDevice)) {
                        return 6;
                    }
                }
            } else if (!baseALIoTDevice.isDoorbell()) {
                return 3;
            }
        }
        return i11;
    }
}

package uo;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import f00.EventValuePair;

/* JADX INFO: compiled from: DeviceFireBaseUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class j {
    public static void a(String str, long j11, boolean z11) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        boolean z12 = baseALIoTDeviceW0 == null || baseALIoTDeviceW0.getTDPDevice() == null;
        EventValuePair[] eventValuePairArr = new EventValuePair[3];
        eventValuePairArr[0] = new EventValuePair("loading_time", Long.valueOf(j11));
        eventValuePairArr[1] = new EventValuePair("final_status", z11 ? IoTSubDevice.STATUS_ONLINE : "offline");
        eventValuePairArr[2] = new EventValuePair("connect_type", z12 ? "remote" : ImagesContract.LOCAL);
        f00.c.g("device", "device_loading_time", str, eventValuePairArr);
    }

    public static void b(String str, boolean z11) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        boolean z12 = baseALIoTDeviceW0 == null || baseALIoTDeviceW0.getTDPDevice() == null;
        EventValuePair[] eventValuePairArr = new EventValuePair[2];
        eventValuePairArr[0] = new EventValuePair("final_status", z11 ? IoTSubDevice.STATUS_ONLINE : "offline");
        eventValuePairArr[1] = new EventValuePair("connect_type", z12 ? "remote" : ImagesContract.LOCAL);
        f00.c.g("device", "device_status_change", str, eventValuePairArr);
    }

    public static void c(String str, long j11, boolean z11) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        boolean z12 = baseALIoTDeviceW0 == null || baseALIoTDeviceW0.getTDPDevice() == null;
        EventValuePair[] eventValuePairArr = new EventValuePair[4];
        eventValuePairArr[0] = new EventValuePair("request_time", Long.valueOf(j11));
        eventValuePairArr[1] = new EventValuePair("request_method", "on_off");
        eventValuePairArr[2] = new EventValuePair("result", z11 ? FirebaseAnalytics.Param.SUCCESS : "failed");
        eventValuePairArr[3] = new EventValuePair("connect_type", z12 ? "remote" : ImagesContract.LOCAL);
        f00.c.g("device", "device_request_time", str, eventValuePairArr);
    }
}

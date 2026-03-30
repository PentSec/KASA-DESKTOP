package com.tplink.iot.view.ipcamera.preview;

import android.content.Context;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import java.util.Calendar;
import java.util.TimeZone;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraPreviewUtil.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bJ\u0016\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bJ\u0016\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\b¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/view/ipcamera/preview/g0;", "", "", "utcTime", "Ljava/util/TimeZone;", "timeZone", "Ljava/util/Calendar;", "c", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "", "a", "Landroid/content/Context;", "context", "b", "cameraDevice", "d", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0 f52922a = new g0();

    private g0() {
    }

    private final Calendar c(long utcTime, TimeZone timeZone) {
        Calendar calendar = Calendar.getInstance();
        kotlin.jvm.internal.j.g(calendar, "getInstance()");
        calendar.setTimeZone(timeZone);
        calendar.setTimeInMillis(utcTime * ((long) 1000));
        return calendar;
    }

    public final String a(BaseALIoTDevice device) {
        kotlin.jvm.internal.j.h(device, "device");
        if (device instanceof ALCameraDevice) {
            String deviceAlias = ((ALCameraDevice) device).getDeviceAlias();
            kotlin.jvm.internal.j.g(deviceAlias, "device.deviceAlias");
            return deviceAlias;
        }
        if (!(device instanceof ALKasaDevice)) {
            return "";
        }
        String deviceName = ((ALKasaDevice) device).getDeviceName();
        kotlin.jvm.internal.j.g(deviceName, "device.deviceName");
        return deviceName;
    }

    public final String b(Context context, BaseALIoTDevice device) {
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(device, "device");
        String strE = com.tplink.iot.Utils.iot.q.e(context, device);
        kotlin.jvm.internal.j.g(strE, "getDeviceLocation(context, device)");
        return strE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
    
        if (kotlin.jvm.internal.j.c(r2.getLocalIoTDevice().isRemote(), r4) == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007a, code lost:
    
        if (((com.tplinkra.iot.devices.camera.impl.CameraDeviceState) r4).getLastActivityTimeStamp() != null) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String d(android.content.Context r9, com.tplink.libbasenetwork.base.BaseALIoTDevice r10) {
        /*
            Method dump skipped, instruction units count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.ipcamera.preview.g0.d(android.content.Context, com.tplink.libbasenetwork.base.BaseALIoTDevice):java.lang.String");
    }
}

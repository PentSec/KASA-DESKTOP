package com.tplink.iot.viewmodel.home;

import android.content.Context;
import com.tplink.kasa_android.R;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.CameraSwitchState;
import com.tplinkra.iot.devices.hub.impl.HubDeviceState;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: HomeItemUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class n {
    public static String a(Context context, DeviceContext deviceContext) {
        HubDeviceState hubDeviceState;
        Integer childNum;
        if (deviceContext == null || (hubDeviceState = (HubDeviceState) td0.b.e(deviceContext, HubDeviceState.class)) == null || (childNum = hubDeviceState.getChildNum()) == null) {
            return "";
        }
        if (childNum.intValue() == 1) {
            return String.valueOf(childNum) + SSLClient.WHITE_SPACE + context.getString(R.string.ip_camera);
        }
        return String.valueOf(childNum) + SSLClient.WHITE_SPACE + context.getString(R.string.iot_cameras);
    }

    public static String b(Context context, DeviceContext deviceContext) {
        Long lastActivityTimeStamp;
        if (deviceContext == null || deviceContext.getDeviceState() == null || !(deviceContext.getDeviceState() instanceof CameraDeviceState) || (lastActivityTimeStamp = ((CameraDeviceState) deviceContext.getDeviceState()).getLastActivityTimeStamp()) == null) {
            return null;
        }
        return com.tplink.libbaseui.base.utils.y.m(context, Long.valueOf(TimeUnit.SECONDS.toMillis(lastActivityTimeStamp.longValue())).longValue());
    }

    public static boolean c(DeviceContext deviceContext) {
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(deviceContext, CameraDeviceState.class);
        return (cameraDeviceState == null || cameraDeviceState.getSwitchState() == null || cameraDeviceState.getSwitchState() != CameraSwitchState.ON) ? false : true;
    }
}

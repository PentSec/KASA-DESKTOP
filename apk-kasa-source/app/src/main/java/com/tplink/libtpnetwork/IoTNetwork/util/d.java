package com.tplink.libtpnetwork.IoTNetwork.util;

import android.text.TextUtils;
import com.tplink.iot.cloud.bean.thing.common.ThingFeature;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;

/* JADX INFO: compiled from: QuickDiscoveryUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {
    public static boolean a(DeviceContext deviceContext) {
        if (deviceContext == null || DeviceRegistry.IOT_CAMERA.equalsIgnoreCase(deviceContext.getDeviceType()) || DeviceRegistry.IOT_HUB.equalsIgnoreCase(deviceContext.getDeviceType())) {
            return false;
        }
        if ("IOT.SMARTBULB".equalsIgnoreCase(deviceContext.getDeviceType())) {
            return (DeviceRegistry.Light.KL430.equalsIgnoreCase(deviceContext.getModel()) || DeviceRegistry.Light.KL400L5.equalsIgnoreCase(deviceContext.getModel()) || DeviceRegistry.Light.KL400L10.equalsIgnoreCase(deviceContext.getModel()) || DeviceRegistry.Light.KL420L5.equalsIgnoreCase(deviceContext.getModel())) ? false : true;
        }
        return true;
    }

    public static boolean b(TPDiscoverDevice tPDiscoverDevice) {
        return ThingFeature.Namespace.GOOGLE.equals(tPDiscoverDevice.getObdSrc()) && (TextUtils.isEmpty(tPDiscoverDevice.getDeviceIdMd5()) ^ true) && TextUtils.isEmpty(tPDiscoverDevice.getOwner()) && (tPDiscoverDevice.isFactoryDefault() ^ true);
    }

    public static boolean c(TPDiscoverDevice tPDiscoverDevice) {
        return (tPDiscoverDevice == null || tPDiscoverDevice.getKasaUdpDevice() == null || !e20.a.f(tPDiscoverDevice.getKasaUdpDevice())) ? false : true;
    }

    public static boolean d(TPDiscoverDevice tPDiscoverDevice) {
        return "matter".equals(tPDiscoverDevice.getObdSrc()) && (TextUtils.isEmpty(tPDiscoverDevice.getDeviceIdMd5()) ^ true) && TextUtils.isEmpty(tPDiscoverDevice.getOwner()) && (tPDiscoverDevice.isFactoryDefault() ^ true);
    }

    public static boolean e(TPDiscoverDevice tPDiscoverDevice) {
        return ("apple".equals(tPDiscoverDevice.getObdSrc()) || "matter".equals(tPDiscoverDevice.getObdSrc()) || "amazon".equals(tPDiscoverDevice.getObdSrc()) || ThingFeature.Namespace.GOOGLE.equals(tPDiscoverDevice.getObdSrc()) || "matter".equals(tPDiscoverDevice.getObdSrc())) && (TextUtils.isEmpty(tPDiscoverDevice.getDeviceIdMd5()) ^ true) && TextUtils.isEmpty(tPDiscoverDevice.getOwner()) && (tPDiscoverDevice.isFactoryDefault() ^ true);
    }
}

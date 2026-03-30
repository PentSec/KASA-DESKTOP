package com.tplink.libbaseui.base.utils;

import com.tplink.libtapocameranetwork.bean.DeviceModel;

/* JADX INFO: compiled from: FTTManageUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class h {
    public static boolean a(DeviceModel deviceModel) {
        return deviceModel.getId().intValue() >= 500;
    }

    public static boolean b(DeviceModel deviceModel) {
        return deviceModel == DeviceModel.CAMERA_KC100 || deviceModel == DeviceModel.CAMERA_KC105 || deviceModel == DeviceModel.CAMERA_KC400 || deviceModel == DeviceModel.CAMERA_KC401 || deviceModel == DeviceModel.CAMERA_EC60;
    }

    public static boolean c(DeviceModel deviceModel) {
        return deviceModel == DeviceModel.CAMERA_KC110 || deviceModel == DeviceModel.CAMERA_KC115 || deviceModel == DeviceModel.CAMERA_KC410S || deviceModel == DeviceModel.CAMERA_KC411S || deviceModel == DeviceModel.CAMERA_EC70;
    }

    public static boolean d(DeviceModel deviceModel) {
        return deviceModel == DeviceModel.CAMERA_KC120;
    }

    public static boolean e(DeviceModel deviceModel) {
        return deviceModel == DeviceModel.CAMERA_KC200;
    }

    public static boolean f(DeviceModel deviceModel) {
        return deviceModel == DeviceModel.CAMERA_KC300;
    }

    public static boolean g(DeviceModel deviceModel) {
        return deviceModel == DeviceModel.CAMERA_KC310;
    }

    public static boolean h(DeviceModel deviceModel) {
        return deviceModel == DeviceModel.CAMERA_KC420WS;
    }

    public static boolean i(DeviceModel deviceModel) {
        return deviceModel == DeviceModel.CAMERA_KD110;
    }
}

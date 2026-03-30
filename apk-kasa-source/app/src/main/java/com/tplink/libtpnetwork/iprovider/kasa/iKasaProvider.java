package com.tplink.libtpnetwork.iprovider.kasa;

import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtpnetwork.iprovider.base.iDeviceProvider;
import com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect;
import ze0.a;

/* JADX INFO: loaded from: classes6.dex */
public interface iKasaProvider extends iDeviceProvider {
    a F(BaseALIoTDevice baseALIoTDevice, DeviceLightingEffect deviceLightingEffect);

    a H(BaseALIoTDevice baseALIoTDevice, LightStateBean lightStateBean);

    a a(BaseALIoTDevice baseALIoTDevice, int i11);
}

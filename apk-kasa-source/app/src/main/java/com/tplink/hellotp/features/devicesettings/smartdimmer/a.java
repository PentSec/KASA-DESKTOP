package com.tplink.hellotp.features.devicesettings.smartdimmer;

import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetDefaultBehaviorResponse;

/* JADX INFO: compiled from: DimmerBehaviorSettings.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LightState f17221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LightState f17222b;

    public static a a(GetDefaultBehaviorResponse getDefaultBehaviorResponse) {
        a aVar = new a();
        aVar.d(getDefaultBehaviorResponse.getDoubleClick());
        aVar.e(getDefaultBehaviorResponse.getLongPress());
        return aVar;
    }

    public LightState b() {
        return this.f17221a;
    }

    public LightState c() {
        return this.f17222b;
    }

    public void d(LightState lightState) {
        this.f17221a = lightState;
    }

    public void e(LightState lightState) {
        this.f17222b = lightState;
    }
}

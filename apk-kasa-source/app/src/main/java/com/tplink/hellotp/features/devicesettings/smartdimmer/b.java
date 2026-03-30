package com.tplink.hellotp.features.devicesettings.smartdimmer;

import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetDimmerParameterResponse;

/* JADX INFO: compiled from: DimmerParameterSettings.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f17223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f17224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f17225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f17226d;

    public static b a(GetDimmerParameterResponse getDimmerParameterResponse) {
        b bVar = new b();
        bVar.i(getDimmerParameterResponse.getGentleOnTime());
        bVar.h(getDimmerParameterResponse.getGentleOffTime());
        bVar.g(getDimmerParameterResponse.getFadeOnTime());
        bVar.f(getDimmerParameterResponse.getFadeOffTime());
        return bVar;
    }

    public Integer b() {
        return this.f17226d;
    }

    public Integer c() {
        return this.f17225c;
    }

    public Integer d() {
        return this.f17224b;
    }

    public Integer e() {
        return this.f17223a;
    }

    public void f(Integer num) {
        this.f17226d = num;
    }

    public void g(Integer num) {
        this.f17225c = num;
    }

    public void h(Integer num) {
        this.f17224b = num;
    }

    public void i(Integer num) {
        this.f17223a = num;
    }
}

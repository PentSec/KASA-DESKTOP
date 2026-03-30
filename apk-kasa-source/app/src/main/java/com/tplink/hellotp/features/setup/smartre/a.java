package com.tplink.hellotp.features.setup.smartre;

import com.tplink.hellotp.model.WirelessBand;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.common.AccessPoint;

/* JADX INFO: compiled from: SmartREQuickSetupContract.java */
/* JADX INFO: loaded from: classes3.dex */
interface a extends com.tplink.hellotp.ui.mvp.b<b> {
    boolean B0();

    AccessPoint E1();

    boolean H5();

    void N2(boolean z11);

    void Q1(boolean z11);

    boolean V2();

    void d5(boolean z11);

    void f0(AccessPoint accessPoint);

    DeviceContextImpl getDeviceContext();

    boolean i6();

    void j1(Boolean bool);

    void j7(AccessPoint accessPoint);

    void k(WirelessBand wirelessBand);

    void l8(boolean z11);

    void n3();

    AccessPoint n8();

    void o0(AccessPoint accessPoint, AccessPoint accessPoint2);
}

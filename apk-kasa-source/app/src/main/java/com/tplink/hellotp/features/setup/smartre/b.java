package com.tplink.hellotp.features.setup.smartre;

import com.tplink.hellotp.features.setup.smartre.SmartREQuickSetupPresenter;
import com.tplink.hellotp.model.HostAP;
import com.tplink.hellotp.model.WirelessBand;
import com.tplink.hellotp.ui.mvp.c;
import com.tplinkra.iot.devices.common.AccessPoint;
import java.util.List;

/* JADX INFO: compiled from: SmartREQuickSetupContract.java */
/* JADX INFO: loaded from: classes3.dex */
interface b extends c {
    void H();

    void M1(List<HostAP> list, WirelessBand wirelessBand);

    void R9();

    void U(String str);

    void V3(AccessPoint accessPoint, AccessPoint accessPoint2, boolean z11, boolean z12, boolean z13);

    void V4(SmartREQuickSetupPresenter.SuccessType successType, String str, String str2);

    void c1(String str);

    void i7(String str);

    void z();
}

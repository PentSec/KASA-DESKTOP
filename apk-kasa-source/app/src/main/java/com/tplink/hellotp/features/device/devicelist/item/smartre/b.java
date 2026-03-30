package com.tplink.hellotp.features.device.devicelist.item.smartre;

import com.tplink.hellotp.features.device.authentication.smartre.SmartREAuthenticationDialogFragment;
import com.tplinkra.iot.IOTResponse;

/* JADX INFO: compiled from: SmartREListItemContract.java */
/* JADX INFO: loaded from: classes3.dex */
public interface b extends com.tplink.hellotp.ui.mvp.c {
    void X1();

    void q(IOTResponse iOTResponse);

    void rb(SmartREAuthenticationDialogFragment.d dVar);

    void setNextActionView(com.tplink.hellotp.features.device.devicelist.b bVar);

    void setPowerButtonView(boolean z11, boolean z12);
}

package com.tplink.hellotp.features.cvrsetting;

import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: SDCardSettingContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/features/cvrsetting/a;", "Lcom/tplink/hellotp/ui/mvp/b;", "Lcom/tplink/hellotp/features/cvrsetting/b;", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "i1", "Q", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a extends com.tplink.hellotp.ui.mvp.b<b> {
    void Q(DeviceContext deviceContext);

    void i1(boolean z11, DeviceContext deviceContext);
}

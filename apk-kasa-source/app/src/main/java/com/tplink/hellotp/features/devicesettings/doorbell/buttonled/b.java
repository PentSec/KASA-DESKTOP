package com.tplink.hellotp.features.devicesettings.doorbell.buttonled;

import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: ButtonLEDContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&J\u001a\u0010\t\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0007H&¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/doorbell/buttonled/b;", "Lcom/tplink/hellotp/ui/mvp/b;", "Lcom/tplink/hellotp/features/devicesettings/doorbell/buttonled/c;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "a1", "", "turnOn", "s", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface b extends com.tplink.hellotp.ui.mvp.b<c> {
    void a1(DeviceContext deviceContext);

    void s(DeviceContext deviceContext, boolean z11);
}

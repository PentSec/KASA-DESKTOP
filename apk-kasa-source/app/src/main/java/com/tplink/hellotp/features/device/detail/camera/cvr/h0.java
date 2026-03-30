package com.tplink.hellotp.features.device.detail.camera.cvr;

import com.tplinkra.iot.devices.DeviceContext;
import java.util.Date;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraCVRContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&J(\u0010\f\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH&J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/cvr/h0;", "Lcom/tplink/hellotp/ui/mvp/b;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/i0;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "startTime", "endTime", "Lpf0/j;", "m0", "Ljava/util/Date;", "date", "t8", "W7", "c8", "z3", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface h0 extends com.tplink.hellotp.ui.mvp.b<i0> {
    void W7(DeviceContext deviceContext);

    void c8(DeviceContext deviceContext);

    void m0(DeviceContext deviceContext, long j11, long j12);

    void t8(DeviceContext deviceContext, long j11, long j12, Date date);

    void z3(DeviceContext deviceContext);
}

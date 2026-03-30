package com.tplink.hellotp.features.device.detail.camera.cvr.eventlist;

import com.tplinkra.iot.devices.DeviceContext;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: CVREventListComponentContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH&J\u001e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&¨\u0006\u0011"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/b;", "Lcom/tplink/hellotp/ui/mvp/b;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/c;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Ljava/util/Date;", "queryDate", "Lpf0/j;", "V3", "", "timestamp", "Q2", "currentPlayTime", "", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/a;", "currentViewModels", "C4", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface b extends com.tplink.hellotp.ui.mvp.b<c> {
    void C4(long j11, List<CVREventItemViewModel> list);

    void Q2(DeviceContext deviceContext, long j11);

    void V3(DeviceContext deviceContext, Date date);
}

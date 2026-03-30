package com.tplink.hellotp.features.device.schedule.list;

import androidx.exifinterface.media.ExifInterface;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceScheduleListContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&J(\u0010\r\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH&J(\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH&¨\u0006\u0011"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/list/b;", "Lcom/tplink/hellotp/ui/mvp/b;", "Lcom/tplink/hellotp/features/device/schedule/list/c;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "q", "Lcom/tplinkra/iot/devices/common/Schedule;", "schedule", "", "position", "", "action", "I5", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, ExifInterface.GPS_DIRECTION_TRUE, "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface b extends com.tplink.hellotp.ui.mvp.b<c> {
    void I5(DeviceContext deviceContext, Schedule schedule, int i11, String str);

    void T(DeviceContext deviceContext, Schedule schedule, int i11, boolean z11);

    void q(DeviceContext deviceContext);
}

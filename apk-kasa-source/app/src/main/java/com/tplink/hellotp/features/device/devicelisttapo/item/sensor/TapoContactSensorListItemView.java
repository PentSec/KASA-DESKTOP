package com.tplink.hellotp.features.device.devicelisttapo.item.sensor;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.common.TriggerLog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import qb0.a;
import vd.b;

/* JADX INFO: compiled from: TapoContactSensorListItemView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016B\u001b\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0015\u0010\u0019B#\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u0015\u0010\u001cJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J \u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0016\u0010\u000f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/tplink/hellotp/features/device/devicelisttapo/item/sensor/TapoContactSensorListItemView;", "Lcom/tplink/hellotp/features/device/devicelisttapo/item/sensor/TapoSensorListItemView;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "Lpf0/j;", "Z", "", NotificationCompat.CATEGORY_EVENT, "", "timestamp", "e0", "a0", "Y", ExifInterface.LONGITUDE_WEST, "Ljava/lang/String;", "mTriggerLogEvent", "p0", "J", "mTriggerLogTimestamp", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TapoContactSensorListItemView extends TapoSensorListItemView {

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private String mTriggerLogEvent;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public Map<Integer, View> f15218b1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private long mTriggerLogTimestamp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TapoContactSensorListItemView(Context context) {
        super(context);
        j.h(context, "context");
        this.f15218b1 = new LinkedHashMap();
        this.mTriggerLogEvent = "";
        this.mTriggerLogTimestamp = -1L;
    }

    private final void Z(BaseALIoTDevice baseALIoTDevice) {
        TriggerLog triggerLogP = P(baseALIoTDevice);
        String event = triggerLogP != null ? triggerLogP.getEvent() : null;
        Long lValueOf = triggerLogP != null ? Long.valueOf(triggerLogP.getTimestamp()) : null;
        if (triggerLogP == null || event == null || lValueOf == null) {
            return;
        }
        long jLongValue = lValueOf.longValue();
        if (jLongValue <= 0) {
            return;
        }
        a.k("TapoContactSensorListItemView", "updateLatestTriggerLogEventByDevice " + event);
        e0(baseALIoTDevice, event, jLongValue);
        if (j.c(this.mTriggerLogEvent, event) || this.mTriggerLogTimestamp == jLongValue) {
            return;
        }
        a.f("TapoContactSensorListItemView", "saveLatestTriggerLogToLocalCache  oldTriggerLogEvent +  " + this.mTriggerLogEvent + " +  newTriggerLogEvent + " + event);
        a0(event, jLongValue);
        if (baseALIoTDevice.getLocalIoTDevice() instanceof IoTSubDevice) {
            Object localIoTDevice = baseALIoTDevice.getLocalIoTDevice();
            j.f(localIoTDevice, "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice");
            IoTSubDevice ioTSubDevice = (IoTSubDevice) localIoTDevice;
            ioTSubDevice.setTriggerEvent(event);
            ioTSubDevice.setTriggerTimestamp(Long.valueOf(jLongValue));
        }
    }

    private final void a0(String str, long j11) {
        this.mTriggerLogEvent = str;
        this.mTriggerLogTimestamp = j11;
    }

    private final void e0(BaseALIoTDevice baseALIoTDevice, String str, long j11) {
        TapoSensorListItemView.setCurrentTempAndHumidityState$default(this, vd.a.a(getContext(), str), vd.a.b(getContext(), baseALIoTDevice, Long.valueOf(j11)), false, false, 12, null);
    }

    @Override // com.tplink.hellotp.features.device.devicelisttapo.item.sensor.TapoSensorListItemView
    public void Y(BaseALIoTDevice baseALIoTDevice) {
        j.h(baseALIoTDevice, "baseALIoTDevice");
        boolean z11 = true;
        boolean z12 = (baseALIoTDevice instanceof ALIoTDevice) && ((ALIoTDevice) baseALIoTDevice).isSupportIoTComponent(EnumIoTComponent.TRIGGER_LOG);
        if (!baseALIoTDevice.isTapoSwitch() && !vd.a.f(baseALIoTDevice) && !b.b(baseALIoTDevice)) {
            z11 = false;
        }
        if (!z12 || z11) {
            return;
        }
        Z(baseALIoTDevice);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TapoContactSensorListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.f15218b1 = new LinkedHashMap();
        this.mTriggerLogEvent = "";
        this.mTriggerLogTimestamp = -1L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TapoContactSensorListItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f15218b1 = new LinkedHashMap();
        this.mTriggerLogEvent = "";
        this.mTriggerLogTimestamp = -1L;
    }
}

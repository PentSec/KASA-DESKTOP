package com.tplink.iot.devices.sensor.viewmodel;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.SensorPlayAlarmParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.SensorAlarmConfig;
import kotlin.Metadata;

/* JADX INFO: compiled from: SensorAlarmVolumeViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/devices/sensor/viewmodel/SensorAlarmVolumeViewModel;", "Lcom/tplink/iot/devices/sensor/viewmodel/SensorSettingBaseViewModel;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/SensorPlayAlarmParams;", "alarmParams", "Lpf0/j;", "s", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/result/SensorAlarmConfig;", "alarmConfig", "t", "Landroidx/lifecycle/LiveData;", "e", "Landroidx/lifecycle/LiveData;", "r", "()Landroidx/lifecycle/LiveData;", "sensorAlarmConfigLiveData", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SensorAlarmVolumeViewModel extends SensorSettingBaseViewModel {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final LiveData<SensorAlarmConfig> sensorAlarmConfigLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SensorAlarmVolumeViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.sensorAlarmConfigLiveData = o().x5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(SensorAlarmVolumeViewModel this$0, SensorAlarmConfig alarmConfig) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(alarmConfig, "$alarmConfig");
        BaseALIoTDevice baseALIoTDevice = this$0.getBaseALIoTDevice();
        uo.x.b(baseALIoTDevice != null ? baseALIoTDevice.getDeviceIdMD5() : null, alarmConfig.getVolume());
    }

    public final LiveData<SensorAlarmConfig> r() {
        return this.sensorAlarmConfigLiveData;
    }

    public final void s(SensorPlayAlarmParams alarmParams) {
        kotlin.jvm.internal.j.h(alarmParams, "alarmParams");
        o().E5(alarmParams).C();
    }

    public final void t(final SensorAlarmConfig alarmConfig) {
        kotlin.jvm.internal.j.h(alarmConfig, "alarmConfig");
        o().T5(alarmConfig).l(new df0.a() { // from class: com.tplink.iot.devices.sensor.viewmodel.a
            @Override // df0.a
            public final void run() {
                SensorAlarmVolumeViewModel.u(this.f41114a, alarmConfig);
            }
        }).C();
    }
}

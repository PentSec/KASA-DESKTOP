package com.tplink.iot.devices.sensor.viewmodel;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iab.SingleLiveEvent;
import com.tplink.iot.cloud.bean.thing.common.MsgPushSetting;
import com.tplink.libtapoiotnetwork.ThingContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: SensorNotificationsViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R%\u0010\u000e\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00040\u00040\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001c"}, d2 = {"Lcom/tplink/iot/devices/sensor/viewmodel/SensorNotificationsViewModel;", "Lcom/tplink/iot/devices/sensor/viewmodel/SensorSettingBaseViewModel;", "", "isCustomSchedule", "Lcom/tplink/iot/cloud/bean/thing/common/MsgPushSetting;", "msgPushSetting", "Lpf0/j;", "u", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "e", "Landroidx/lifecycle/MutableLiveData;", "t", "()Landroidx/lifecycle/MutableLiveData;", "notificationMsgPushSettingLiveData", "Lcom/tplink/iab/SingleLiveEvent;", "", "f", "Lcom/tplink/iab/SingleLiveEvent;", "s", "()Lcom/tplink/iab/SingleLiveEvent;", "mSetMsgPushSettingSingleLiveEvent", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SensorNotificationsViewModel extends SensorSettingBaseViewModel {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<MsgPushSetting> notificationMsgPushSettingLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<Integer> mSetMsgPushSettingSingleLiveEvent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SensorNotificationsViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.notificationMsgPushSettingLiveData = o().k5();
        this.mSetMsgPushSettingSingleLiveEvent = new SingleLiveEvent<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(SensorNotificationsViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mSetMsgPushSettingSingleLiveEvent.postValue(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final SingleLiveEvent<Integer> s() {
        return this.mSetMsgPushSettingSingleLiveEvent;
    }

    public final MutableLiveData<MsgPushSetting> t() {
        return this.notificationMsgPushSettingLiveData;
    }

    public final void u(boolean z11, MsgPushSetting msgPushSetting) {
        kotlin.jvm.internal.j.h(msgPushSetting, "msgPushSetting");
        ze0.a aVarL = o().j6(z11, msgPushSetting).l(new df0.a() { // from class: com.tplink.iot.devices.sensor.viewmodel.h0
            @Override // df0.a
            public final void run() {
                SensorNotificationsViewModel.v(this.f41128a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.sensor.viewmodel.SensorNotificationsViewModel$updateMsgPushSettings$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                this.this$0.s().postValue(-1);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.devices.sensor.viewmodel.i0
            @Override // df0.g
            public final void accept(Object obj) {
                SensorNotificationsViewModel.w(lVar, obj);
            }
        }).C();
    }
}

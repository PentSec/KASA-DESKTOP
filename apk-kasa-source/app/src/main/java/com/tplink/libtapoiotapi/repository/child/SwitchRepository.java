package com.tplink.libtapoiotapi.repository.child;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.bean.sub.result.SubDeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DelayActionInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DelayActionInfoBeanV1;
import com.tplink.libtpnetwork.IoTNetwork.util.DeviceControlFailCounter;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: SwitchRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\rH\u0016J\u0006\u0010\u000f\u001a\u00020\u0003J\u000e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0003R\u0016\u0010\u0014\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\u00198\u0006¢\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b%\u0010\u001dR\u001c\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u001d¨\u0006."}, d2 = {"Lcom/tplink/libtapoiotapi/repository/child/SwitchRepository;", "Lcom/tplink/libtapoiotapi/repository/child/AbstractSubThingRepository;", "Le80/a;", "", "N3", "Lpf0/j;", "M3", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "T3", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionInfoBean;", "info", "Lze0/a;", "d", "Lze0/q;", "j", "L3", "deviceOn", "Q3", "r", "Z", "mEnableHomeLoseControlDialog", "Landroidx/lifecycle/MutableLiveData;", "s", "Landroidx/lifecycle/MutableLiveData;", "mDelayOffInfoLiveData", "Landroidx/lifecycle/LiveData;", "t", "Landroidx/lifecycle/LiveData;", "a", "()Landroidx/lifecycle/LiveData;", "delayOffInfoLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/util/DeviceControlFailCounter;", "u", "Lcom/tplink/libtpnetwork/IoTNetwork/util/DeviceControlFailCounter;", "mControlFailCounter", "", "v", "I3", "controlFailCountLiveData", "Lcom/tplink/iot/cloud/bean/thing/common/FirmwareDownloadState;", "f", "subgCheckedFwDownloadStateLiveData", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "<init>", "(Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchRepository extends AbstractSubThingRepository implements e80.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean mEnableHomeLoseControlDialog;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<DelayActionInfoBean> mDelayOffInfoLiveData;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final LiveData<DelayActionInfoBean> delayOffInfoLiveData;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final DeviceControlFailCounter mControlFailCounter;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Integer> controlFailCountLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchRepository(ThingContext thingContext) {
        super(thingContext, IoTSubDevice.class, SubDeviceRunningInfoResult.class);
        kotlin.jvm.internal.j.h(thingContext, "thingContext");
        this.mEnableHomeLoseControlDialog = true;
        MutableLiveData<DelayActionInfoBean> mutableLiveData = new MutableLiveData<>();
        this.mDelayOffInfoLiveData = mutableLiveData;
        this.delayOffInfoLiveData = mutableLiveData;
        DeviceControlFailCounter deviceControlFailCounter = new DeviceControlFailCounter();
        this.mControlFailCounter = deviceControlFailCounter;
        this.controlFailCountLiveData = deviceControlFailCounter.i();
        ALIoTDevice ioTDevice = thingContext.getIoTDevice();
        LocalIoTBaseDevice localIoTDevice = ioTDevice != null ? ioTDevice.getLocalIoTDevice() : null;
        if (localIoTDevice instanceof IoTSubDevice) {
            this.mDeviceInfoLiveData.postValue(localIoTDevice);
        } else {
            this.mDeviceInfoLiveData.postValue(new IoTSubDevice());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t J3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void M3() {
        if (this.mEnableHomeLoseControlDialog && this.mControlFailCounter.getMControlFailCount() >= 3) {
            this.mClientManager.Z2(((ThingContext) this.mThingContext).getIoTDevice());
        } else {
            this.mClientManager.v0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean N3() {
        return c30.a.a((ThingContext) this.mThingContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t O3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P3(SwitchRepository this$0, DelayActionInfoBean info) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(info, "$info");
        this$0.mDelayOffInfoLiveData.postValue(info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R3(long j11) {
        qb0.a.q("H200ChildControl", "Switch setDeviceOn cost time: " + (System.currentTimeMillis() - j11) + "ms.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S3(SwitchRepository this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.M3();
    }

    public final LiveData<Integer> I3() {
        return this.controlFailCountLiveData;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean L3() {
        /*
            r4 = this;
            androidx.lifecycle.MutableLiveData<com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice> r0 = r4.mDeviceInfoLiveData
            java.lang.Object r0 = r0.getValue()
            boolean r1 = r0 instanceof com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice
            if (r1 == 0) goto Ld
            com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice r0 = (com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice) r0
            goto Le
        Ld:
            r0 = 0
        Le:
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L1a
            boolean r0 = r0.isAtLowBattery()
            if (r0 != r1) goto L1a
            r0 = r1
            goto L1b
        L1a:
            r0 = r2
        L1b:
            if (r0 != 0) goto L37
            androidx.lifecycle.LiveData r0 = r4.z1()
            java.lang.Object r0 = r0.getValue()
            com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.BatteryDetectInfoResult r0 = (com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.BatteryDetectInfoResult) r0
            if (r0 == 0) goto L31
            boolean r0 = r0.isLow()
            if (r0 != r1) goto L31
            r0 = r1
            goto L32
        L31:
            r0 = r2
        L32:
            if (r0 == 0) goto L35
            goto L37
        L35:
            r0 = r2
            goto L38
        L37:
            r0 = r1
        L38:
            androidx.lifecycle.LiveData r3 = r4.J1()
            java.lang.Object r3 = r3.getValue()
            com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.RealTimeBatteryInfoResult r3 = (com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.RealTimeBatteryInfoResult) r3
            if (r3 == 0) goto L4c
            boolean r3 = r3.getAllowUpgrade()
            if (r3 != 0) goto L4c
            r3 = r1
            goto L4d
        L4c:
            r3 = r2
        L4d:
            if (r0 != 0) goto L53
            if (r3 == 0) goto L52
            goto L53
        L52:
            r1 = r2
        L53:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtapoiotapi.repository.child.SwitchRepository.L3():boolean");
    }

    public final ze0.a Q3(boolean deviceOn) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        DeviceInfoParams deviceInfoParams = new DeviceInfoParams();
        deviceInfoParams.setDeviceOn(Boolean.valueOf(deviceOn));
        ze0.a aVarK = setDeviceShadow(deviceInfoParams).f(this.mControlFailCounter.e()).l(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.child.g5
            @Override // df0.a
            public final void run() {
                SwitchRepository.R3(jCurrentTimeMillis);
            }
        }).k(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.child.h5
            @Override // df0.a
            public final void run() {
                SwitchRepository.S3(this.f67210a);
            }
        });
        kotlin.jvm.internal.j.g(aVarK, "setDeviceShadow(DeviceIn…FailCount()\n            }");
        return aVarK;
    }

    public final void T3(boolean z11) {
        this.mEnableHomeLoseControlDialog = z11;
    }

    @Override // e80.a
    public LiveData<DelayActionInfoBean> a() {
        return this.delayOffInfoLiveData;
    }

    @Override // e80.a
    public ze0.a d(final DelayActionInfoBean info) {
        kotlin.jvm.internal.j.h(info, "info");
        DelayActionInfoBeanV1 delayActionInfoBeanV1 = new DelayActionInfoBeanV1(info.getState(), info.getEnabled(), info.getTime());
        ze0.q qVarPostRequest = postRequest("set_delay_action_info", N3() ? info : delayActionInfoBeanV1, Boolean.class);
        final SwitchRepository$setDelayOffInfo$1 switchRepository$setDelayOffInfo$1 = new SwitchRepository$setDelayOffInfo$1(this, info, delayActionInfoBeanV1);
        ze0.a aVarL = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.i5
            @Override // df0.l
            public final Object apply(Object obj) {
                return SwitchRepository.O3(switchRepository$setDelayOffInfo$1, obj);
            }
        }).b0().l(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.child.j5
            @Override // df0.a
            public final void run() {
                SwitchRepository.P3(this.f67236a, info);
            }
        });
        kotlin.jvm.internal.j.g(aVarL, "override fun setDelayOff…info)\n            }\n    }");
        return aVarL;
    }

    @Override // e80.a
    public LiveData<FirmwareDownloadState> f() {
        MutableLiveData<FirmwareDownloadState> checkedFirmwareDownloadStateLiveData = A1();
        kotlin.jvm.internal.j.g(checkedFirmwareDownloadStateLiveData, "checkedFirmwareDownloadStateLiveData");
        return checkedFirmwareDownloadStateLiveData;
    }

    @Override // e80.a
    public ze0.q<DelayActionInfoBean> j() {
        ze0.q qVarPostRequest = postRequest("get_delay_action_info", DelayActionInfoBean.class);
        final SwitchRepository$getDelayOffInfo$1 switchRepository$getDelayOffInfo$1 = new SwitchRepository$getDelayOffInfo$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.e5
            @Override // df0.l
            public final Object apply(Object obj) {
                return SwitchRepository.J3(switchRepository$getDelayOffInfo$1, obj);
            }
        });
        final yf0.l<DelayActionInfoBean, pf0.j> lVar = new yf0.l<DelayActionInfoBean, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.SwitchRepository$getDelayOffInfo$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DelayActionInfoBean delayActionInfoBean) {
                invoke2(delayActionInfoBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DelayActionInfoBean delayActionInfoBean) {
                this.this$0.mDelayOffInfoLiveData.postValue(delayActionInfoBean);
            }
        };
        ze0.q<DelayActionInfoBean> qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.f5
            @Override // df0.g
            public final void accept(Object obj) {
                SwitchRepository.K3(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "override fun getDelayOff…e(it)\n            }\n    }");
        return qVarG;
    }
}

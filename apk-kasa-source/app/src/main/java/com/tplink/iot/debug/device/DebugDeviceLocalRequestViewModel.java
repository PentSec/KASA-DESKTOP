package com.tplink.iot.debug.device;

import android.app.Application;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.devicecommon.utils.RxJavaTransformersKt;
import com.tplink.libtapoiotnetwork.ThingContext;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: DebugDeviceLocalRequestViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 &2\u00020\u0001:\u0001&B\u0017\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0006\u0010\u0003\u001a\u00020\u0002J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0005J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0004R\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R'\u0010\u0015\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u00130\u00128\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u001e\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001d¨\u0006'"}, d2 = {"Lcom/tplink/iot/debug/device/DebugDeviceLocalRequestViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", "setTempDetectTest", "Lze0/q;", "Lcom/tplink/iot/debug/device/TSSInfo;", "getTSSInfo", "tssInfo", "Lze0/a;", "setTSSInfo", "Lcom/tplink/iot/debug/device/TSSQueryResult;", "getTSSOnboardingQueryInfo", "Lcom/tplink/iot/debug/device/DeviceDebugRepository;", "mDebugRepository$delegate", "Lbg0/d;", "getMDebugRepository", "()Lcom/tplink/iot/debug/device/DeviceDebugRepository;", "mDebugRepository", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "", "requestEvent", "Landroidx/lifecycle/MutableLiveData;", "getRequestEvent", "()Landroidx/lifecycle/MutableLiveData;", "Landroidx/databinding/ObservableInt;", "overheatStatusPos", "Landroidx/databinding/ObservableInt;", "getOverheatStatusPos", "()Landroidx/databinding/ObservableInt;", "slotIdPos", "getSlotIdPos", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Companion", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DebugDeviceLocalRequestViewModel extends AndroidViewModel {
    static final /* synthetic */ fg0.j<Object>[] $$delegatedProperties = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(DebugDeviceLocalRequestViewModel.class, "mDebugRepository", "getMDebugRepository()Lcom/tplink/iot/debug/device/DeviceDebugRepository;", 0))};
    public static final List<String> OverheatStatus = kotlin.collections.r.l("overheat", "recover");
    public static final List<Integer> SlotIds = kotlin.collections.r.l(1, 2, 3, 4, 5, 6);

    /* JADX INFO: renamed from: mDebugRepository$delegate, reason: from kotlin metadata */
    private final bg0.d mDebugRepository;
    private final ObservableInt overheatStatusPos;
    private final MutableLiveData<p20.a<Integer>> requestEvent;
    private final ObservableInt slotIdPos;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebugDeviceLocalRequestViewModel(Application application, final ThingContext iotDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mDebugRepository = new bg0.d<Object, DeviceDebugRepository>(iotDeviceContext) { // from class: com.tplink.iot.debug.device.DebugDeviceLocalRequestViewModel$special$$inlined$deviceRepository$1
            private final DeviceDebugRepository mRepoValue;

            /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.iot.debug.device.DeviceDebugRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
            {
                ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(iotDeviceContext, DeviceDebugRepository.class);
                kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
                this.mRepoValue = C;
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [com.tplink.iot.debug.device.DeviceDebugRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b] */
            @Override // bg0.d
            public /* bridge */ /* synthetic */ DeviceDebugRepository getValue(Object obj, fg0.j jVar) {
                return getValue(obj, (fg0.j<?>) jVar);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // bg0.d
            public DeviceDebugRepository getValue(Object thisRef, fg0.j<?> property) {
                kotlin.jvm.internal.j.h(thisRef, "thisRef");
                kotlin.jvm.internal.j.h(property, "property");
                return this.mRepoValue;
            }
        };
        this.requestEvent = new MutableLiveData<>();
        this.overheatStatusPos = new ObservableInt(0);
        this.slotIdPos = new ObservableInt(0);
    }

    private final DeviceDebugRepository getMDebugRepository() {
        return (DeviceDebugRepository) this.mDebugRepository.getValue(this, $$delegatedProperties[0]);
    }

    public final ObservableInt getOverheatStatusPos() {
        return this.overheatStatusPos;
    }

    public final MutableLiveData<p20.a<Integer>> getRequestEvent() {
        return this.requestEvent;
    }

    public final ObservableInt getSlotIdPos() {
        return this.slotIdPos;
    }

    public final ze0.q<TSSInfo> getTSSInfo() {
        return getMDebugRepository().getTSSInfo();
    }

    public final ze0.q<TSSQueryResult> getTSSOnboardingQueryInfo() {
        return getMDebugRepository().getTSSOnboardingQueryInfo(new TSSOnboardingParams(TSSOnboardingOrderType.QUERY.getType()));
    }

    public final ze0.a setTSSInfo(TSSInfo tssInfo) {
        kotlin.jvm.internal.j.h(tssInfo, "tssInfo");
        return getMDebugRepository().setTSSInfo(tssInfo);
    }

    public final void setTempDetectTest() {
        getMDebugRepository().setTempDetectTest(new TempDetectInfo(SlotIds.get(this.slotIdPos.get()).intValue(), OverheatStatus.get(this.overheatStatusPos.get()))).f(RxJavaTransformersKt.n(this.requestEvent)).C();
    }
}

package com.tplink.iot.devices.switches.viewmodel;

import android.app.Application;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.devicecommon.utils.RxJavaTransformersKt;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusUtils;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.child.SwitchRepository;
import com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DelayActionInfoBean;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import yf0.l;

/* JADX INFO: compiled from: SwitchSetDelayOffViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u00104\u001a\u000203\u0012\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0007R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001f\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010 R$\u0010'\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010$\u0018\u00010#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R'\u0010*\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010$\u0018\u00010#0\u00198\u0006¢\u0006\f\n\u0004\b(\u0010\u001c\u001a\u0004\b)\u0010 R \u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010&R#\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070#0\u00198\u0006¢\u0006\f\n\u0004\b-\u0010\u001c\u001a\u0004\b.\u0010 R\u0017\u00102\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b0\u0010\u0015\u001a\u0004\b1\u0010\u0017¨\u00069"}, d2 = {"Lcom/tplink/iot/devices/switches/viewmodel/SwitchSetDelayOffViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionInfoBean;", "info", "Lpf0/j;", "z", "r", "", "v", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "a", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "getBaseALIoTDevice", "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "Le80/a;", "b", "Le80/a;", "mSwitchRepository", "Landroidx/databinding/ObservableBoolean;", "c", "Landroidx/databinding/ObservableBoolean;", "w", "()Landroidx/databinding/ObservableBoolean;", "isSupportDelayOffV2", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/iot/cloud/bean/thing/common/FirmwareDownloadState;", "d", "Landroidx/lifecycle/LiveData;", "checkedFirmwareDownloadStateLiveData", "e", "s", "()Landroidx/lifecycle/LiveData;", "delayOffInfoLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "", "f", "Landroidx/lifecycle/MutableLiveData;", "mGetInfoEvent", "g", "u", "getInfoEvent", "i", "mDelayInfoSetEvent", "k", "t", "delayOffInfoSetEvent", "o", "y", "isSwitchChecked", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchSetDelayOffViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final BaseALIoTDevice baseALIoTDevice;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final e80.a mSwitchRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportDelayOffV2;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final LiveData<FirmwareDownloadState> checkedFirmwareDownloadStateLiveData;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final LiveData<DelayActionInfoBean> delayOffInfoLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> mGetInfoEvent;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p20.a<Integer>> getInfoEvent;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> mDelayInfoSetEvent;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p20.a<Boolean>> delayOffInfoSetEvent;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSwitchChecked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchSetDelayOffViewModel(Application application, ThingContext iotDeviceContext) {
        e80.a aVar;
        super(application);
        j.h(application, "application");
        j.h(iotDeviceContext, "iotDeviceContext");
        ALIoTDevice ioTDevice = iotDeviceContext.getIoTDevice();
        this.baseALIoTDevice = ioTDevice;
        if (com.tplink.iot.devices.wifiswitch.utils.a.f41855a.k(ioTDevice)) {
            Object objC = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(iotDeviceContext, WiFiSwitchRepository.class);
            j.g(objC, "{\n        IoTDeviceRepos…sitory::class.java)\n    }");
            aVar = (e80.a) objC;
        } else {
            Object objC2 = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(iotDeviceContext, SwitchRepository.class);
            j.g(objC2, "{\n        IoTDeviceRepos…sitory::class.java)\n    }");
            aVar = (e80.a) objC2;
        }
        this.mSwitchRepository = aVar;
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.isSupportDelayOffV2 = observableBoolean;
        String deviceIdMD5 = iotDeviceContext.getDeviceIdMD5();
        observableBoolean.set(so.a.a(deviceIdMD5 == null ? "" : deviceIdMD5, EnumIoTComponent.DELAY_ACTION) >= 2);
        this.checkedFirmwareDownloadStateLiveData = aVar.f();
        this.delayOffInfoLiveData = aVar.a();
        MutableLiveData<p20.a<Integer>> mutableLiveData = new MutableLiveData<>();
        this.mGetInfoEvent = mutableLiveData;
        this.getInfoEvent = mutableLiveData;
        MutableLiveData<p20.a<Boolean>> mutableLiveData2 = new MutableLiveData<>();
        this.mDelayInfoSetEvent = mutableLiveData2;
        this.delayOffInfoSetEvent = mutableLiveData2;
        this.isSwitchChecked = new ObservableBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(SwitchSetDelayOffViewModel this$0) {
        j.h(this$0, "this$0");
        this$0.mDelayInfoSetEvent.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final BaseALIoTDevice getBaseALIoTDevice() {
        return this.baseALIoTDevice;
    }

    public final void r() {
        if (this.delayOffInfoLiveData.getValue() == null) {
            this.mSwitchRepository.j().k(RxJavaTransformersKt.i(this.mGetInfoEvent)).L0();
        }
    }

    public final LiveData<DelayActionInfoBean> s() {
        return this.delayOffInfoLiveData;
    }

    public final LiveData<p20.a<Boolean>> t() {
        return this.delayOffInfoSetEvent;
    }

    public final LiveData<p20.a<Integer>> u() {
        return this.getInfoEvent;
    }

    public final boolean v() {
        return FirmwareErrorStatusUtils.b(this.checkedFirmwareDownloadStateLiveData.getValue());
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final ObservableBoolean getIsSupportDelayOffV2() {
        return this.isSupportDelayOffV2;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final ObservableBoolean getIsSwitchChecked() {
        return this.isSwitchChecked;
    }

    public final void z(DelayActionInfoBean info) {
        j.h(info, "info");
        ze0.a aVarL = this.mSwitchRepository.d(info).l(new df0.a() { // from class: com.tplink.iot.devices.switches.viewmodel.f
            @Override // df0.a
            public final void run() {
                SwitchSetDelayOffViewModel.A(this.f41217a);
            }
        });
        final l<Throwable, pf0.j> lVar = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.switches.viewmodel.SwitchSetDelayOffViewModel$saveDelayOffInfo$2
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
                this.this$0.mDelayInfoSetEvent.postValue(new p20.a(Boolean.FALSE));
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.devices.switches.viewmodel.g
            @Override // df0.g
            public final void accept(Object obj) {
                SwitchSetDelayOffViewModel.B(lVar, obj);
            }
        }).C();
    }
}

package com.tplink.iot.viewmodel.iotplug;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapoiotapi.repository.parent.PlugRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.MaxPowerResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.PowerProtectionConfig;
import kotlin.Metadata;

/* JADX INFO: compiled from: PowerProtectionViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003R#\u0010\u0010\u001a\n \u000b*\u0004\u0018\u00010\n0\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fRA\u0010\u0018\u001a,\u0012(\u0012&\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00130\u0013 \u000b*\u0012\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00130\u0013\u0018\u00010\u00120\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/tplink/iot/viewmodel/iotplug/PowerProtectionViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/PowerProtectionConfig;", "s", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/MaxPowerResult;", "r", "params", "Lpf0/j;", "u", "Lcom/tplink/libtapoiotapi/repository/parent/PlugRepository;", "kotlin.jvm.PlatformType", "a", "Lpf0/f;", "q", "()Lcom/tplink/libtapoiotapi/repository/parent/PlugRepository;", "mPlugRepository", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "", "b", "Landroidx/lifecycle/MutableLiveData;", "t", "()Landroidx/lifecycle/MutableLiveData;", "updateFinishEventLiveData", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PowerProtectionViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mPlugRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> updateFinishEventLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PowerProtectionViewModel(Application application, final ThingContext iotDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mPlugRepository = kotlin.b.b(new yf0.a<PlugRepository>() { // from class: com.tplink.iot.viewmodel.iotplug.PowerProtectionViewModel$mPlugRepository$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final PlugRepository invoke() {
                return (PlugRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(iotDeviceContext, PlugRepository.class);
            }
        });
        this.updateFinishEventLiveData = new MutableLiveData<>(new p20.a(Boolean.TRUE));
    }

    private final PlugRepository q() {
        return (PlugRepository) this.mPlugRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(PowerProtectionViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.updateFinishEventLiveData.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final LiveData<MaxPowerResult> r() {
        MutableLiveData<MaxPowerResult> mutableLiveDataH2 = q().H2();
        kotlin.jvm.internal.j.g(mutableLiveDataH2, "mPlugRepository.maxPowerLiveData");
        return mutableLiveDataH2;
    }

    public final LiveData<PowerProtectionConfig> s() {
        MutableLiveData<PowerProtectionConfig> mutableLiveDataJ2 = q().J2();
        kotlin.jvm.internal.j.g(mutableLiveDataJ2, "mPlugRepository.powerProtectionConfigLiveData");
        return mutableLiveDataJ2;
    }

    public final MutableLiveData<p20.a<Boolean>> t() {
        return this.updateFinishEventLiveData;
    }

    public final void u(PowerProtectionConfig params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.a aVarL = q().K3(params).l(new df0.a() { // from class: com.tplink.iot.viewmodel.iotplug.v
            @Override // df0.a
            public final void run() {
                PowerProtectionViewModel.v(this.f58888a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.iotplug.PowerProtectionViewModel$updatePowerProtectionConfig$2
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
                this.this$0.t().postValue(new p20.a<>(Boolean.FALSE));
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.viewmodel.iotplug.w
            @Override // df0.g
            public final void accept(Object obj) {
                PowerProtectionViewModel.w(lVar, obj);
            }
        }).C();
    }
}

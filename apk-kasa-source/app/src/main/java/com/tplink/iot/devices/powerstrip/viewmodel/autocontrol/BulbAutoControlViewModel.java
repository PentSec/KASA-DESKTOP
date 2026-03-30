package com.tplink.iot.devices.powerstrip.viewmodel.autocontrol;

import android.app.Application;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.Utils.extension.DelegateUtilsKt;
import com.tplink.libtapoiotapi.repository.IoTComponentProxyRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoLightControlCapability;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoLightControlConfig;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.BrightnessBean;
import df0.g;
import fg0.j;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: BulbAutoControlViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010<\u001a\u00020;\u0012\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@J\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002J\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\u0007J\u0006\u0010\n\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0003R\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001c\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001c\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u001c\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\"R#\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0(8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R#\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0(8\u0006¢\u0006\f\n\u0004\b0\u0010,\u001a\u0004\b1\u0010.R$\u0010:\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006A"}, d2 = {"Lcom/tplink/iot/devices/powerstrip/viewmodel/autocontrol/BulbAutoControlViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoLightControlConfig;", "y", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/BrightnessBean;", "C", "Lpf0/j;", "u", "G", "I", "configLight", "D", "Lcom/tplink/libtapoiotapi/repository/IoTComponentProxyRepository;", "a", "Lbg0/d;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Lcom/tplink/libtapoiotapi/repository/IoTComponentProxyRepository;", "mComponentProxyRepository", "Lcom/tplink/libtapoiotapi/iotcomponent/lightautocontrol/a;", "b", "Lcom/tplink/libtapoiotapi/iotcomponent/lightautocontrol/a;", "mAutoLightControlComponentProxy", "c", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoLightControlConfig;", "mAutoLightControlConfig", "d", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/BrightnessBean;", "mSurroundingBrightness", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoLightControlCapability;", "e", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoLightControlCapability;", "mAutoLightControlCapability", "f", "Landroidx/lifecycle/LiveData;", "mAutoLightControlConfigLiveData", "g", "mSurroundingBrightnessLiveData", "i", "mAutoLightControlCapabilityLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "", "k", "Landroidx/lifecycle/MutableLiveData;", "z", "()Landroidx/lifecycle/MutableLiveData;", "loadConfigFinishEventLiveData", "o", "B", "setAutoLightControlConfigEventLiveData", "Lio/reactivex/disposables/b;", "p", "Lio/reactivex/disposables/b;", "getSurroundingBrightnessDisposable", "()Lio/reactivex/disposables/b;", "setSurroundingBrightnessDisposable", "(Lio/reactivex/disposables/b;)V", "surroundingBrightnessDisposable", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BulbAutoControlViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final /* synthetic */ j<Object>[] f40803q = {m.h(new PropertyReference1Impl(BulbAutoControlViewModel.class, "mComponentProxyRepository", "getMComponentProxyRepository()Lcom/tplink/libtapoiotapi/repository/IoTComponentProxyRepository;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mComponentProxyRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.a mAutoLightControlComponentProxy;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final AutoLightControlConfig mAutoLightControlConfig;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final BrightnessBean mSurroundingBrightness;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final AutoLightControlCapability mAutoLightControlCapability;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final LiveData<AutoLightControlConfig> mAutoLightControlConfigLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final LiveData<BrightnessBean> mSurroundingBrightnessLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<AutoLightControlCapability> mAutoLightControlCapabilityLiveData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> loadConfigFinishEventLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> setAutoLightControlConfigEventLiveData;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b surroundingBrightnessDisposable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BulbAutoControlViewModel(Application application, ThingContext iotDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mComponentProxyRepository = DelegateUtilsKt.c(iotDeviceContext);
        com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.a aVarS = A().s();
        this.mAutoLightControlComponentProxy = aVarS;
        this.mAutoLightControlConfig = aVarS.getMAutoLightControlConfig();
        this.mSurroundingBrightness = aVarS.getMSurroundingBrightness();
        this.mAutoLightControlCapability = aVarS.getMAutoLightControlCapability();
        this.mAutoLightControlConfigLiveData = aVarS.q();
        this.mSurroundingBrightnessLiveData = aVarS.u();
        this.mAutoLightControlCapabilityLiveData = aVarS.j();
        this.loadConfigFinishEventLiveData = new MutableLiveData<>();
        this.setAutoLightControlConfigEventLiveData = new MutableLiveData<>();
    }

    private final IoTComponentProxyRepository A() {
        return (IoTComponentProxyRepository) this.mComponentProxyRepository.getValue(this, f40803q[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(BulbAutoControlViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.setAutoLightControlConfigEventLiveData.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(BulbAutoControlViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.loadConfigFinishEventLiveData.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<p20.a<Boolean>> B() {
        return this.setAutoLightControlConfigEventLiveData;
    }

    public final LiveData<BrightnessBean> C() {
        return this.mSurroundingBrightnessLiveData;
    }

    public final void D(AutoLightControlConfig configLight) {
        kotlin.jvm.internal.j.h(configLight, "configLight");
        ze0.a aVarL = this.mAutoLightControlComponentProxy.h(configLight).G(jf0.a.c()).u(bf0.a.a()).l(new df0.a() { // from class: com.tplink.iot.devices.powerstrip.viewmodel.autocontrol.d
            @Override // df0.a
            public final void run() {
                BulbAutoControlViewModel.E(this.f40818a);
            }
        });
        final l<Throwable, pf0.j> lVar = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.powerstrip.viewmodel.autocontrol.BulbAutoControlViewModel$setAutoLightControlConfig$2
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
                this.this$0.B().postValue(new p20.a<>(Boolean.FALSE));
            }
        };
        aVarL.m(new g() { // from class: com.tplink.iot.devices.powerstrip.viewmodel.autocontrol.e
            @Override // df0.g
            public final void accept(Object obj) {
                BulbAutoControlViewModel.F(lVar, obj);
            }
        }).C();
    }

    public final void G() {
        I();
        q<Long> qVarC0 = q.c0(0L, 1L, TimeUnit.SECONDS);
        final l<Long, pf0.j> lVar = new l<Long, pf0.j>() { // from class: com.tplink.iot.devices.powerstrip.viewmodel.autocontrol.BulbAutoControlViewModel$startGetSurroundingBrightnessTimer$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
                invoke2(l11);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Long l11) {
                this.this$0.mAutoLightControlComponentProxy.mo98b().R0(jf0.a.c()).o0(bf0.a.a()).L0();
            }
        };
        this.surroundingBrightnessDisposable = qVarC0.M0(new g() { // from class: com.tplink.iot.devices.powerstrip.viewmodel.autocontrol.c
            @Override // df0.g
            public final void accept(Object obj) {
                BulbAutoControlViewModel.H(lVar, obj);
            }
        });
    }

    public final void I() {
        io.reactivex.disposables.b bVar = this.surroundingBrightnessDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    public final void u() {
        q<AutoLightControlConfig> qVarB = this.mAutoLightControlComponentProxy.mo99e().R0(jf0.a.c()).o0(bf0.a.a()).B(new df0.a() { // from class: com.tplink.iot.devices.powerstrip.viewmodel.autocontrol.a
            @Override // df0.a
            public final void run() {
                BulbAutoControlViewModel.v(this.f40815a);
            }
        });
        final l<Throwable, pf0.j> lVar = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.powerstrip.viewmodel.autocontrol.BulbAutoControlViewModel$getAutoLightControlConfig$2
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
                this.this$0.z().postValue(new p20.a<>(Boolean.FALSE));
            }
        };
        qVarB.E(new g() { // from class: com.tplink.iot.devices.powerstrip.viewmodel.autocontrol.b
            @Override // df0.g
            public final void accept(Object obj) {
                BulbAutoControlViewModel.w(lVar, obj);
            }
        }).L0();
    }

    public final LiveData<AutoLightControlConfig> y() {
        return this.mAutoLightControlConfigLiveData;
    }

    public final MutableLiveData<p20.a<Boolean>> z() {
        return this.loadConfigFinishEventLiveData;
    }
}

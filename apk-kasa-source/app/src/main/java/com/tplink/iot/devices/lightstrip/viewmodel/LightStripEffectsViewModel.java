package com.tplink.iot.devices.lightstrip.viewmodel;

import android.app.Application;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libkasanetwork.bean.KasaDeviceContext;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffect;
import com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository;
import com.tplinkra.db.android.model.lightingeffects.LocalDBCustomizedLightingEffect;
import com.tplinkra.iot.context.DeviceContextImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: LightStripEffectsViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109B\u0019\b\u0016\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b8\u0010<J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bJ\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\u0006\u0010\r\u001a\u00020\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\bJ\u000e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000bJ\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000eR\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0006\u0012\u0002\b\u00030 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\"\u0010)\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020&\u0018\u00010%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R%\u0010/\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020&\u0018\u00010%0*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0011\u00103\u001a\u0002008F¢\u0006\u0006\u001a\u0004\b1\u00102¨\u0006="}, d2 = {"Lcom/tplink/iot/devices/lightstrip/viewmodel/LightStripEffectsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lze0/f;", "t", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "lightState", "Lpf0/j;", "F", "", "effectId", "Lze0/q;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/CustomizedEffect;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, LocalDBCustomizedLightingEffect.PREDEFINEDEFFECTID, "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/PredefinedEffect;", "C", "D", "customizedEffect", "Lze0/a;", "G", "predefinedEffect", "H", "Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", "a", "Lbg0/d;", "B", "()Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", "mLightingEffectRepository", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "b", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "mBaseALIoTDevice", "Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;", "c", "Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;", "mBaseDeviceContext", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "", "d", "Landroidx/lifecycle/MutableLiveData;", "mApplyLightingEffectEvent", "Landroidx/lifecycle/LiveData;", "e", "Landroidx/lifecycle/LiveData;", "z", "()Landroidx/lifecycle/LiveData;", "applyLightingEffectEvent", "", ExifInterface.LONGITUDE_EAST, "()Z", "isSupportSegment", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Lcom/tplink/libkasanetwork/bean/KasaDeviceContext;", "kasaDeviceContext", "(Landroid/app/Application;Lcom/tplink/libkasanetwork/bean/KasaDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightStripEffectsViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f40496f = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(LightStripEffectsViewModel.class, "mLightingEffectRepository", "getMLightingEffectRepository()Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mLightingEffectRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mBaseALIoTDevice;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final TPBaseDeviceContext<?> mBaseDeviceContext;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> mApplyLightingEffectEvent;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p20.a<Integer>> applyLightingEffectEvent;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/lightstrip/viewmodel/LightStripEffectsViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements bg0.d<Object, LightingEffectRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LightingEffectRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository, java.lang.Object, s7.a] */
        public a(n7.b bVar) {
            ?? A = s7.b.a(bVar, LightingEffectRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(this@cloudR…sitory, REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LightingEffectRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/lightstrip/viewmodel/LightStripEffectsViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements bg0.d<Object, LightingEffectRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LightingEffectRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository, java.lang.Object, s7.a] */
        public b(n7.b bVar) {
            ?? A = s7.b.a(bVar, LightingEffectRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(this@cloudR…sitory, REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LightingEffectRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightStripEffectsViewModel(Application application, ThingContext iotDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        zp.a aVarG = u10.a.g();
        kotlin.jvm.internal.j.g(aVarG, "getCurrentAccountContext()");
        this.mLightingEffectRepository = new a(aVarG);
        MutableLiveData<p20.a<Integer>> mutableLiveData = new MutableLiveData<>();
        this.mApplyLightingEffectEvent = mutableLiveData;
        this.applyLightingEffectEvent = mutableLiveData;
        this.mBaseALIoTDevice = iotDeviceContext.getIoTDevice();
        this.mBaseDeviceContext = iotDeviceContext;
    }

    private final LightingEffectRepository B() {
        return (LightingEffectRepository) this.mLightingEffectRepository.getValue(this, f40496f[0]);
    }

    private final ze0.f t() {
        return new ze0.f() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.m
            @Override // ze0.f
            public final ze0.e a(ze0.a aVar) {
                return LightStripEffectsViewModel.u(this.f40580a, aVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e u(final LightStripEffectsViewModel this$0, ze0.a source) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(source, "source");
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.LightStripEffectsViewModel$buildApplyLightingEffectEventTransformer$1$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.mApplyLightingEffectEvent.postValue(new p20.a(100));
            }
        };
        ze0.a aVarL = source.o(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.n
            @Override // df0.g
            public final void accept(Object obj) {
                LightStripEffectsViewModel.v(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.o
            @Override // df0.a
            public final void run() {
                LightStripEffectsViewModel.w(this.f40582a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.LightStripEffectsViewModel$buildApplyLightingEffectEventTransformer$1$3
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
                this.this$0.mApplyLightingEffectEvent.postValue(new p20.a(300));
            }
        };
        return aVarL.m(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.p
            @Override // df0.g
            public final void accept(Object obj) {
                LightStripEffectsViewModel.y(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(LightStripEffectsViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mApplyLightingEffectEvent.postValue(new p20.a<>(200));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final ze0.q<CustomizedEffect> A(String effectId) {
        kotlin.jvm.internal.j.h(effectId, "effectId");
        return B().j0(effectId);
    }

    public final ze0.q<PredefinedEffect> C(String predefinedEffectId) {
        kotlin.jvm.internal.j.h(predefinedEffectId, "predefinedEffectId");
        return B().r0(predefinedEffectId);
    }

    public final PredefinedEffect D(String predefinedEffectId) {
        kotlin.jvm.internal.j.h(predefinedEffectId, "predefinedEffectId");
        return B().v0(predefinedEffectId);
    }

    public final boolean E() {
        TPBaseDeviceContext<?> tPBaseDeviceContext = this.mBaseDeviceContext;
        if (tPBaseDeviceContext instanceof ThingContext) {
            return so.a.g((ThingContext) tPBaseDeviceContext, EnumIoTComponent.SEGMENT);
        }
        if (tPBaseDeviceContext instanceof KasaDeviceContext) {
            ALKasaDevice ioTDevice = ((KasaDeviceContext) tPBaseDeviceContext).getIoTDevice();
            DeviceContextImpl deviceContext = ioTDevice != null ? ioTDevice.getDeviceContext() : null;
            if (td0.b.m(deviceContext, "traits.devices.LightStripLightingEffects") && !td0.b.O(deviceContext)) {
                return true;
            }
        }
        return false;
    }

    public final void F(LightStateBean lightState) {
        ze0.a aVarP;
        kotlin.jvm.internal.j.h(lightState, "lightState");
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        if (baseALIoTDevice instanceof ALKasaDevice) {
            aVarP = k80.a.f80692a.H(baseALIoTDevice, lightState);
            kotlin.jvm.internal.j.g(aVarP, "{\n                Device…lightState)\n            }");
        } else if (baseALIoTDevice instanceof ALIoTDevice) {
            aVarP = k80.a.f80697f.s(baseALIoTDevice, lightState);
            kotlin.jvm.internal.j.g(aVarP, "{\n                Device…lightState)\n            }");
        } else {
            aVarP = ze0.a.p(new Throwable("Wrong BaseALIoTDevice"));
            kotlin.jvm.internal.j.g(aVarP, "{\n                Comple…oTDevice\"))\n            }");
        }
        aVarP.f(t()).C();
    }

    public final ze0.a G(CustomizedEffect customizedEffect) {
        ze0.a aVarP;
        kotlin.jvm.internal.j.h(customizedEffect, "customizedEffect");
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        if (baseALIoTDevice instanceof ALKasaDevice) {
            aVarP = k80.a.f80692a.F(baseALIoTDevice, cr.d.I(customizedEffect));
            kotlin.jvm.internal.j.g(aVarP, "{\n                Device…ngEffect())\n            }");
        } else if (baseALIoTDevice instanceof ALIoTDevice) {
            aVarP = k80.a.f80697f.q(baseALIoTDevice, cr.d.F(customizedEffect));
            kotlin.jvm.internal.j.g(aVarP, "{\n                Device…IntoData())\n            }");
        } else {
            aVarP = ze0.a.p(new Throwable("Wrong BaseALIoTDevice"));
            kotlin.jvm.internal.j.g(aVarP, "{\n                Comple…oTDevice\"))\n            }");
        }
        ze0.a aVarF = aVarP.f(t());
        kotlin.jvm.internal.j.g(aVarF, "completable\n            …EffectEventTransformer())");
        return aVarF;
    }

    public final ze0.a H(PredefinedEffect predefinedEffect) {
        ze0.a aVarP;
        kotlin.jvm.internal.j.h(predefinedEffect, "predefinedEffect");
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        if (baseALIoTDevice instanceof ALKasaDevice) {
            aVarP = k80.a.f80692a.F(baseALIoTDevice, cr.d.J(predefinedEffect));
            kotlin.jvm.internal.j.g(aVarP, "{\n                Device…ngEffect())\n            }");
        } else if (baseALIoTDevice instanceof ALIoTDevice) {
            aVarP = k80.a.f80697f.q(baseALIoTDevice, cr.d.G(predefinedEffect));
            kotlin.jvm.internal.j.g(aVarP, "{\n                Device…IntoData())\n            }");
        } else {
            aVarP = ze0.a.p(new Throwable("Wrong BaseALIoTDevice"));
            kotlin.jvm.internal.j.g(aVarP, "{\n                Comple…oTDevice\"))\n            }");
        }
        ze0.a aVarF = aVarP.f(t());
        kotlin.jvm.internal.j.g(aVarF, "completable\n            …EffectEventTransformer())");
        return aVarF;
    }

    public final LiveData<p20.a<Integer>> z() {
        return this.applyLightingEffectEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightStripEffectsViewModel(Application application, KasaDeviceContext kasaDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(kasaDeviceContext, "kasaDeviceContext");
        zp.a aVarG = u10.a.g();
        kotlin.jvm.internal.j.g(aVarG, "getCurrentAccountContext()");
        this.mLightingEffectRepository = new b(aVarG);
        MutableLiveData<p20.a<Integer>> mutableLiveData = new MutableLiveData<>();
        this.mApplyLightingEffectEvent = mutableLiveData;
        this.applyLightingEffectEvent = mutableLiveData;
        this.mBaseALIoTDevice = kasaDeviceContext.getIoTDevice();
        this.mBaseDeviceContext = kasaDeviceContext;
    }
}

package com.tplink.iot.devices.lightstrip.viewmodel.effects;

import android.app.Application;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libtapoiotapi.repository.parent.LightStripRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffectTemplate;
import com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository;
import com.tplinkra.db.android.model.lightingeffects.LocalDBCustomizedLightingEffect;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.PropertyReference1Impl;
import ze0.q;

/* JADX INFO: compiled from: CustomizedEffectsMakeViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010J\u001a\u00020I\u0012\u0006\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\bK\u0010LJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0005\u001a\u00020\u0004J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006J\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\u0006\u0010\u000b\u001a\u00020\u0006J\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\u0006\u0010\u000b\u001a\u00020\u0006J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0012\u001a\u00020\tJ\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0012\u001a\u00020\tJ\u000e\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010#R\"\u0010)\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R%\u0010/\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010&0*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\"\u00101\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010(R%\u00104\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010&0*8\u0006¢\u0006\f\n\u0004\b2\u0010,\u001a\u0004\b3\u0010.R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00060%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010(R\u001d\u00109\u001a\b\u0012\u0004\u0012\u00020\u00060*8\u0006¢\u0006\f\n\u0004\b7\u0010,\u001a\u0004\b8\u0010.R*\u0010A\u001a\u00020\u00062\u0006\u0010:\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001f\u0010D\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010B0*8F¢\u0006\u0006\u001a\u0004\bC\u0010.R\u0011\u0010H\u001a\u00020E8F¢\u0006\u0006\u001a\u0004\bF\u0010G¨\u0006M"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/viewmodel/effects/CustomizedEffectsMakeViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lze0/f;", "B", "Lpf0/j;", "P", "", "effectId", "Lze0/q;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/CustomizedEffect;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, LocalDBCustomizedLightingEffect.PREDEFINEDEFFECTID, "", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/PredefinedEffect;", "L", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/PredefinedEffectTemplate;", "N", "effect", "y", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "z", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "a", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "Lcom/tplink/libtapoiotapi/repository/parent/LightStripRepository;", "b", "Lbg0/d;", "getMLightStripRepository", "()Lcom/tplink/libtapoiotapi/repository/parent/LightStripRepository;", "mLightStripRepository", "Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", "c", "K", "()Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", "mLightingEffectRepository", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "d", "Landroidx/lifecycle/MutableLiveData;", "mListPredefinedEffectsEvent", "Landroidx/lifecycle/LiveData;", "e", "Landroidx/lifecycle/LiveData;", "J", "()Landroidx/lifecycle/LiveData;", "listPreDefinedEffectsEvent", "f", "mDeleteRequestEvent", "g", "G", "deleteRequestEvent", "i", "mEffectNameLiveData", "k", "I", "effectNameLiveData", "value", "o", "Ljava/lang/String;", "H", "()Ljava/lang/String;", "U", "(Ljava/lang/String;)V", "effectName", "", "M", "predefinedEffectListLiveData", "", "O", "()Z", "isSupportLightingEffectV2", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CustomizedEffectsMakeViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f40534p = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(CustomizedEffectsMakeViewModel.class, "mLightStripRepository", "getMLightStripRepository()Lcom/tplink/libtapoiotapi/repository/parent/LightStripRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(CustomizedEffectsMakeViewModel.class, "mLightingEffectRepository", "getMLightingEffectRepository()Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ThingContext iotDeviceContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mLightStripRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mLightingEffectRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> mListPredefinedEffectsEvent;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p20.a<Integer>> listPreDefinedEffectsEvent;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> mDeleteRequestEvent;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p20.a<Integer>> deleteRequestEvent;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<String> mEffectNameLiveData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> effectNameLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private String effectName;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/lightstrip/viewmodel/effects/CustomizedEffectsMakeViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements bg0.d<Object, LightingEffectRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LightingEffectRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v2, types: [com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository, java.lang.Object, s7.a] */
        public a(TPBaseDeviceContext tPBaseDeviceContext) {
            ?? A = s7.b.a(tPBaseDeviceContext.getAccountContext(), LightingEffectRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(accountContext, REPO::class.java)");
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
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/lightstrip/viewmodel/effects/CustomizedEffectsMakeViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements bg0.d<Object, LightStripRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LightStripRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.parent.LightStripRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public b(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, LightStripRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LightStripRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomizedEffectsMakeViewModel(Application application, ThingContext iotDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.iotDeviceContext = iotDeviceContext;
        this.mLightStripRepository = new b(iotDeviceContext);
        this.mLightingEffectRepository = new a(iotDeviceContext);
        MutableLiveData<p20.a<Integer>> mutableLiveData = new MutableLiveData<>();
        this.mListPredefinedEffectsEvent = mutableLiveData;
        this.listPreDefinedEffectsEvent = mutableLiveData;
        MutableLiveData<p20.a<Integer>> mutableLiveData2 = new MutableLiveData<>();
        this.mDeleteRequestEvent = mutableLiveData2;
        this.deleteRequestEvent = mutableLiveData2;
        MutableLiveData<String> mutableLiveData3 = new MutableLiveData<>();
        this.mEffectNameLiveData = mutableLiveData3;
        this.effectNameLiveData = mutableLiveData3;
        this.effectName = "";
    }

    private final ze0.f B() {
        return new ze0.f() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.effects.l
            @Override // ze0.f
            public final ze0.e a(ze0.a aVar) {
                return CustomizedEffectsMakeViewModel.C(this.f40568a, aVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e C(final CustomizedEffectsMakeViewModel this$0, ze0.a source) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(source, "source");
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.effects.CustomizedEffectsMakeViewModel$getDeleteCompletableTransformer$1$1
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
                this.this$0.mDeleteRequestEvent.postValue(new p20.a(100));
            }
        };
        ze0.a aVarL = source.o(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.effects.m
            @Override // df0.g
            public final void accept(Object obj) {
                CustomizedEffectsMakeViewModel.D(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.effects.n
            @Override // df0.a
            public final void run() {
                CustomizedEffectsMakeViewModel.E(this.f40570a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.effects.CustomizedEffectsMakeViewModel$getDeleteCompletableTransformer$1$3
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
                this.this$0.mDeleteRequestEvent.postValue(new p20.a(300));
            }
        };
        return aVarL.m(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.effects.o
            @Override // df0.g
            public final void accept(Object obj) {
                CustomizedEffectsMakeViewModel.F(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(CustomizedEffectsMakeViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mDeleteRequestEvent.postValue(new p20.a<>(200));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final LightingEffectRepository K() {
        return (LightingEffectRepository) this.mLightingEffectRepository.getValue(this, f40534p[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(CustomizedEffectsMakeViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mListPredefinedEffectsEvent.postValue(new p20.a<>(200));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final q<CustomizedEffect> A(String effectId) {
        kotlin.jvm.internal.j.h(effectId, "effectId");
        return K().j0(effectId);
    }

    public final LiveData<p20.a<Integer>> G() {
        return this.deleteRequestEvent;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final String getEffectName() {
        return this.effectName;
    }

    public final LiveData<String> I() {
        return this.effectNameLiveData;
    }

    public final LiveData<p20.a<Integer>> J() {
        return this.listPreDefinedEffectsEvent;
    }

    public final q<PredefinedEffect> L(String predefinedEffectId) {
        kotlin.jvm.internal.j.h(predefinedEffectId, "predefinedEffectId");
        return K().r0(predefinedEffectId);
    }

    public final LiveData<List<PredefinedEffect>> M() {
        return K().z0();
    }

    public final q<PredefinedEffectTemplate> N(String predefinedEffectId) {
        kotlin.jvm.internal.j.h(predefinedEffectId, "predefinedEffectId");
        return K().A0(predefinedEffectId);
    }

    public final boolean O() {
        return so.a.a(this.iotDeviceContext.getDeviceIdMD5(), EnumIoTComponent.LIGHT_STRIP_LIGHTING_EFFECT) >= 2;
    }

    public final void P() {
        q<List<PredefinedEffect>> qVarX0 = K().x0();
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.effects.CustomizedEffectsMakeViewModel$listPredefinedEffects$1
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
                this.this$0.mListPredefinedEffectsEvent.postValue(new p20.a(100));
            }
        };
        q<List<PredefinedEffect>> qVarB = qVarX0.H(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.effects.i
            @Override // df0.g
            public final void accept(Object obj) {
                CustomizedEffectsMakeViewModel.Q(lVar, obj);
            }
        }).B(new df0.a() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.effects.j
            @Override // df0.a
            public final void run() {
                CustomizedEffectsMakeViewModel.R(this.f40566a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.effects.CustomizedEffectsMakeViewModel$listPredefinedEffects$3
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
                this.this$0.mListPredefinedEffectsEvent.postValue(new p20.a(300));
            }
        };
        qVarB.E(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.effects.k
            @Override // df0.g
            public final void accept(Object obj) {
                CustomizedEffectsMakeViewModel.S(lVar2, obj);
            }
        }).L0();
    }

    public final int T(String predefinedEffectId) {
        kotlin.jvm.internal.j.h(predefinedEffectId, "predefinedEffectId");
        List<CustomizedEffect> value = K().q0().getValue();
        int i11 = 0;
        if (value != null) {
            List<CustomizedEffect> list = value;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (kotlin.jvm.internal.j.c(((CustomizedEffect) it.next()).getPredefinedEffectId(), predefinedEffectId) && (i11 = i11 + 1) < 0) {
                        r.q();
                    }
                }
            }
        }
        return i11 + 1;
    }

    public final void U(String value) {
        kotlin.jvm.internal.j.h(value, "value");
        this.effectName = value;
        this.mEffectNameLiveData.setValue(value);
    }

    public final q<CustomizedEffect> V(CustomizedEffect effect) {
        kotlin.jvm.internal.j.h(effect, "effect");
        return K().M0(effect);
    }

    public final q<CustomizedEffect> y(CustomizedEffect effect) {
        kotlin.jvm.internal.j.h(effect, "effect");
        return K().U(effect);
    }

    public final void z(String effectId) {
        kotlin.jvm.internal.j.h(effectId, "effectId");
        K().a0(effectId).f(B()).C();
    }
}

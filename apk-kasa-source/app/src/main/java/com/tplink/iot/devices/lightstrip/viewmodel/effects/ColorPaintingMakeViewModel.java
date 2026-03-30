package com.tplink.iot.devices.lightstrip.viewmodel.effects;

import android.app.Application;
import androidx.annotation.ColorInt;
import androidx.databinding.ObservableInt;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libtapoiotapi.repository.parent.LightStripRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect;
import com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.PropertyReference1Impl;
import ze0.q;
import ze0.t;
import ze0.u;

/* JADX INFO: compiled from: ColorPaintingMakeViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010I\u001a\u00020H\u0012\u0006\u0010K\u001a\u00020J¢\u0006\u0004\bL\u0010MJ\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\u000e\u001a\u00020\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\fJ\u000e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\fJ\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nR\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u001eR\"\u0010$\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R%\u0010*\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010!0%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\n0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010#R\u001d\u00103\u001a\b\u0012\u0004\u0012\u00020\n0%8\u0006¢\u0006\f\n\u0004\b1\u0010'\u001a\u0004\b2\u0010)R*\u0010:\u001a\u00020\n2\u0006\u00104\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b\u0002\u00109R*\u0010A\u001a\u00020\b2\u0006\u00104\u001a\u00020\b8\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0017\u0010G\u001a\u00020B8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F¨\u0006N"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/viewmodel/effects/ColorPaintingMakeViewModel;", "Landroidx/lifecycle/AndroidViewModel;", ExifInterface.GPS_DIRECTION_TRUE, "Lze0/u;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lze0/f;", "H", "Lze0/q;", "", "O", "", "effectId", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/CustomizedEffect;", "G", ExifInterface.LATITUDE_SOUTH, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "effect", "Lpf0/j;", "y", ExifInterface.LONGITUDE_WEST, "z", "Lcom/tplink/libtapoiotapi/repository/parent/LightStripRepository;", "a", "Lbg0/d;", "getMLightStripRepository", "()Lcom/tplink/libtapoiotapi/repository/parent/LightStripRepository;", "mLightStripRepository", "Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", "b", "P", "()Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", "mLightingEffectRepository", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "c", "Landroidx/lifecycle/MutableLiveData;", "mCUDRequestStateLiveData", "Landroidx/lifecycle/LiveData;", "d", "Landroidx/lifecycle/LiveData;", "F", "()Landroidx/lifecycle/LiveData;", "cudRequestStateLiveData", "", "e", "Z", "mSupportSegment", "f", "mEffectNameLiveData", "g", "N", "effectNameLiveData", "value", "i", "Ljava/lang/String;", "M", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "effectName", "k", "I", "Q", "()I", "U", "(I)V", "paintColor", "Landroidx/databinding/ObservableInt;", "o", "Landroidx/databinding/ObservableInt;", "R", "()Landroidx/databinding/ObservableInt;", "paintColorInt", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ColorPaintingMakeViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f40521p = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(ColorPaintingMakeViewModel.class, "mLightStripRepository", "getMLightStripRepository()Lcom/tplink/libtapoiotapi/repository/parent/LightStripRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(ColorPaintingMakeViewModel.class, "mLightingEffectRepository", "getMLightingEffectRepository()Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mLightStripRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mLightingEffectRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> mCUDRequestStateLiveData;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p20.a<Integer>> cudRequestStateLiveData;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean mSupportSegment;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<String> mEffectNameLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> effectNameLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String effectName;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @ColorInt
    private int paintColor;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final ObservableInt paintColorInt;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/lightstrip/viewmodel/effects/ColorPaintingMakeViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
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
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/lightstrip/viewmodel/effects/ColorPaintingMakeViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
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
    public ColorPaintingMakeViewModel(Application application, ThingContext iotDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mLightStripRepository = new b(iotDeviceContext);
        this.mLightingEffectRepository = new a(iotDeviceContext);
        MutableLiveData<p20.a<Integer>> mutableLiveData = new MutableLiveData<>();
        this.mCUDRequestStateLiveData = mutableLiveData;
        this.cudRequestStateLiveData = mutableLiveData;
        ALIoTDevice ioTDevice = iotDeviceContext.getIoTDevice();
        this.mSupportSegment = ioTDevice != null ? ioTDevice.isSupportIoTComponent(EnumIoTComponent.SEGMENT) : false;
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>();
        this.mEffectNameLiveData = mutableLiveData2;
        this.effectNameLiveData = mutableLiveData2;
        this.effectName = "";
        this.paintColor = -1;
        this.paintColorInt = new ObservableInt(this.paintColor);
    }

    private final <T> u<T, T> A() {
        return new u() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.effects.b
            @Override // ze0.u
            public final t a(q qVar) {
                return ColorPaintingMakeViewModel.B(this.f40558a, qVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t B(final ColorPaintingMakeViewModel this$0, q source) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(source, "source");
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.effects.ColorPaintingMakeViewModel$getCreateEditObservableTransformer$1$1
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
                this.this$0.mCUDRequestStateLiveData.postValue(new p20.a(100));
            }
        };
        q qVarB = source.H(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.effects.c
            @Override // df0.g
            public final void accept(Object obj) {
                ColorPaintingMakeViewModel.C(lVar, obj);
            }
        }).B(new df0.a() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.effects.d
            @Override // df0.a
            public final void run() {
                ColorPaintingMakeViewModel.D(this.f40560a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.effects.ColorPaintingMakeViewModel$getCreateEditObservableTransformer$1$3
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
                int iA = g80.u.a(th2);
                if (iA == 15019) {
                    this.this$0.mCUDRequestStateLiveData.postValue(new p20.a(400));
                } else if (iA != 15020) {
                    this.this$0.mCUDRequestStateLiveData.postValue(new p20.a(300));
                } else {
                    this.this$0.mCUDRequestStateLiveData.postValue(new p20.a(500));
                }
            }
        };
        return qVarB.E(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.effects.e
            @Override // df0.g
            public final void accept(Object obj) {
                ColorPaintingMakeViewModel.E(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(ColorPaintingMakeViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mCUDRequestStateLiveData.postValue(new p20.a<>(200));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final ze0.f H() {
        return new ze0.f() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.effects.a
            @Override // ze0.f
            public final ze0.e a(ze0.a aVar) {
                return ColorPaintingMakeViewModel.I(this.f40557a, aVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e I(final ColorPaintingMakeViewModel this$0, ze0.a source) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(source, "source");
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.effects.ColorPaintingMakeViewModel$getDeleteCompletableTransformer$1$1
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
                this.this$0.mCUDRequestStateLiveData.postValue(new p20.a(100));
            }
        };
        ze0.a aVarL = source.o(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.effects.f
            @Override // df0.g
            public final void accept(Object obj) {
                ColorPaintingMakeViewModel.J(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.effects.g
            @Override // df0.a
            public final void run() {
                ColorPaintingMakeViewModel.K(this.f40563a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.effects.ColorPaintingMakeViewModel$getDeleteCompletableTransformer$1$3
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
                this.this$0.mCUDRequestStateLiveData.postValue(new p20.a(300));
            }
        };
        return aVarL.m(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.effects.h
            @Override // df0.g
            public final void accept(Object obj) {
                ColorPaintingMakeViewModel.L(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(ColorPaintingMakeViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mCUDRequestStateLiveData.postValue(new p20.a<>(200));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final LightingEffectRepository P() {
        return (LightingEffectRepository) this.mLightingEffectRepository.getValue(this, f40521p[1]);
    }

    public final LiveData<p20.a<Integer>> F() {
        return this.cudRequestStateLiveData;
    }

    public final q<CustomizedEffect> G(String effectId) {
        kotlin.jvm.internal.j.h(effectId, "effectId");
        return P().j0(effectId);
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final String getEffectName() {
        return this.effectName;
    }

    public final LiveData<String> N() {
        return this.effectNameLiveData;
    }

    public final q<Integer> O() {
        q<Integer> qVarH0 = q.h0(50);
        kotlin.jvm.internal.j.g(qVarH0, "just(LightStripUtils.DEFAULT_SEGMENTS)");
        return qVarH0;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public final int getPaintColor() {
        return this.paintColor;
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public final ObservableInt getPaintColorInt() {
        return this.paintColorInt;
    }

    public final int S() {
        List<CustomizedEffect> value = P().q0().getValue();
        int i11 = 0;
        if (value != null) {
            List<CustomizedEffect> list = value;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (cr.d.s((CustomizedEffect) it.next()) && (i11 = i11 + 1) < 0) {
                        r.q();
                    }
                }
            }
        }
        return i11 + 1;
    }

    public final void T(String value) {
        kotlin.jvm.internal.j.h(value, "value");
        this.effectName = value;
        this.mEffectNameLiveData.setValue(value);
    }

    public final void U(int i11) {
        this.paintColor = i11;
        this.paintColorInt.set(i11);
    }

    public final CustomizedEffect V(String effectId) {
        kotlin.jvm.internal.j.h(effectId, "effectId");
        return P().n0(effectId);
    }

    public final void W(CustomizedEffect effect) {
        kotlin.jvm.internal.j.h(effect, "effect");
        P().M0(effect).k(A()).L0();
    }

    public final void y(CustomizedEffect effect) {
        kotlin.jvm.internal.j.h(effect, "effect");
        P().U(effect).k(A()).L0();
    }

    public final void z(String effectId) {
        kotlin.jvm.internal.j.h(effectId, "effectId");
        P().a0(effectId).f(H()).C();
    }
}

package com.tplink.libtapoiotapi.repository.parent;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesStateBean;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice;
import com.tplink.libtapoiotnetwork.bean.plug.params.PlugDeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.plug.result.PlugDeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.params.CalibrateBrightnessParams;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.params.TestDimmerCalibrationParams;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.result.OnOffGraduallyInfoResult;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.BrightnessPresetsBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DelayActionInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DelayActionInfoBeanV1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: DimmerPlugRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010AJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003J\u0010\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000eJ\u0006\u0010\u0010\u001a\u00020\u0006J\u000e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0011J\u0006\u0010\u0013\u001a\u00020\u0006J\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014J\u0014\u0010\u001a\u001a\u00020\u00192\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0017J\u0010\u0010\u001d\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bJ\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0014H\u0016J\u0010\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001eH\u0016R\u001c\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001f\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010$R\u001f\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110&8\u0006¢\u0006\f\n\u0004\b!\u0010(\u001a\u0004\b.\u0010*R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u00150\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010$R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u00150&8\u0006¢\u0006\f\n\u0004\b2\u0010(\u001a\u0004\b3\u0010*R#\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00170&8\u0006¢\u0006\f\n\u0004\b5\u0010(\u001a\u0004\b6\u0010*R\u001c\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010$R\"\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0&8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010(\u001a\u0004\b#\u0010*R\u001c\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<0&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010*¨\u0006B"}, d2 = {"Lcom/tplink/libtapoiotapi/repository/parent/DimmerPlugRepository;", "Lcom/tplink/libtapoiotapi/repository/parent/AbstractThingRepository;", "Le80/a;", "", "r2", "deviceOn", "Lze0/a;", "B2", "", DefaultStatesBean.KEY_BRIGHTNESS, "s2", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/params/TestDimmerCalibrationParams;", "params", "I2", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/params/CalibrateBrightnessParams;", "w2", "g2", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/result/OnOffGraduallyInfoResult;", "E2", "m2", "Lze0/q;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/bulb/BrightnessPresetsBean;", "d2", "", "brightnessList", "Lpf0/j;", "t2", "Lcom/tplink/libtapoiotnetwork/bean/bulb/DefaultStatesBean;", "defaultStates", "y2", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionInfoBean;", "j", "info", "d", "Landroidx/lifecycle/MutableLiveData;", "a", "Landroidx/lifecycle/MutableLiveData;", "mCalibrateBrightnessParamsLiveData", "Landroidx/lifecycle/LiveData;", "b", "Landroidx/lifecycle/LiveData;", "j2", "()Landroidx/lifecycle/LiveData;", "calibrateBrightnessParamsLiveData", "c", "mOnOffGraduallyInfoResult", "p2", "onOffGraduallyInfoResult", "e", "mPresetsLiveData", "f", "q2", "presetsLiveData", "g", "c2", "brightnessPresetLiveData", "h", "mDelayOffInfoLiveData", "i", "delayOffInfoLiveData", "Lcom/tplink/iot/cloud/bean/thing/common/FirmwareDownloadState;", "subgCheckedFwDownloadStateLiveData", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "<init>", "(Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DimmerPlugRepository extends AbstractThingRepository implements e80.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<CalibrateBrightnessParams> mCalibrateBrightnessParamsLiveData;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final LiveData<CalibrateBrightnessParams> calibrateBrightnessParamsLiveData;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<OnOffGraduallyInfoResult> mOnOffGraduallyInfoResult;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final LiveData<OnOffGraduallyInfoResult> onOffGraduallyInfoResult;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<BrightnessPresetsBean> mPresetsLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final LiveData<BrightnessPresetsBean> presetsLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<Integer>> brightnessPresetLiveData;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<DelayActionInfoBean> mDelayOffInfoLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<DelayActionInfoBean> delayOffInfoLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DimmerPlugRepository(ThingContext thingContext) {
        super(thingContext, IoTPlugDevice.class, PlugDeviceRunningInfoResult.class);
        kotlin.jvm.internal.j.h(thingContext, "thingContext");
        MutableLiveData<CalibrateBrightnessParams> mutableLiveData = new MutableLiveData<>();
        this.mCalibrateBrightnessParamsLiveData = mutableLiveData;
        this.calibrateBrightnessParamsLiveData = mutableLiveData;
        MutableLiveData<OnOffGraduallyInfoResult> mutableLiveData2 = new MutableLiveData<>();
        this.mOnOffGraduallyInfoResult = mutableLiveData2;
        this.onOffGraduallyInfoResult = mutableLiveData2;
        MutableLiveData<BrightnessPresetsBean> mutableLiveData3 = new MutableLiveData<>();
        this.mPresetsLiveData = mutableLiveData3;
        this.presetsLiveData = mutableLiveData3;
        LiveData<List<Integer>> map = Transformations.map(mutableLiveData3, new j2());
        kotlin.jvm.internal.j.g(map, "map(presetsLiveData, Bul…:getBrightnessPresetList)");
        this.brightnessPresetLiveData = map;
        MutableLiveData<DelayActionInfoBean> mutableLiveData4 = new MutableLiveData<>();
        this.mDelayOffInfoLiveData = mutableLiveData4;
        this.delayOffInfoLiveData = mutableLiveData4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A2(DimmerPlugRepository this$0, DelayActionInfoBean info) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(info, "$info");
        this$0.mDelayOffInfoLiveData.postValue(info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t G2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t J2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BrightnessPresetsBean e2(com.google.gson.h jsonElement) {
        kotlin.jvm.internal.j.h(jsonElement, "jsonElement");
        return (BrightnessPresetsBean) xc0.b.a(jsonElement, BrightnessPresetsBean.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t h2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t k2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t n2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean r2() {
        return c30.a.a((ThingContext) this.mThingContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t u2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v2(DimmerPlugRepository this$0, BrightnessPresetsBean.PresetBean presetBean) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(presetBean, "$presetBean");
        BrightnessPresetsBean value = this$0.mPresetsLiveData.getValue();
        if (value == null) {
            return;
        }
        value.setSet(true);
        value.setPresets(presetBean);
        this$0.mPresetsLiveData.postValue(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t x2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t z2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    public final ze0.a B2(boolean deviceOn) {
        DefaultStatesStateBean state;
        ALIoTDevice ioTDevice;
        final PlugDeviceInfoParams plugDeviceInfoParams = new PlugDeviceInfoParams(Boolean.valueOf(deviceOn));
        if (deviceOn) {
            ThingContext thingContext = (ThingContext) this.mThingContext;
            Integer numValueOf = null;
            if (((thingContext == null || (ioTDevice = thingContext.getIoTDevice()) == null) ? null : ioTDevice.getLocalIoTDevice()) instanceof IoTPlugDevice) {
                LocalIoTBaseDevice localIoTDevice = ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice();
                kotlin.jvm.internal.j.f(localIoTDevice, "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice");
                IoTPlugDevice ioTPlugDevice = (IoTPlugDevice) localIoTDevice;
                DefaultStatesBean defaultStates = ioTPlugDevice.getDefaultStates();
                if (defaultStates != null && (state = defaultStates.getState()) != null) {
                    numValueOf = Integer.valueOf(state.getBrightness());
                }
                if (numValueOf != null && kotlin.jvm.internal.j.c(ioTPlugDevice.getModel(), "P135") && kotlin.jvm.internal.j.c("custom", ioTPlugDevice.getDefaultStates().getType())) {
                    plugDeviceInfoParams.setBrightness(numValueOf);
                }
            }
        }
        ze0.a deviceShadow = setDeviceShadow(plugDeviceInfoParams, false);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.DimmerPlugRepository$setDeviceOn$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                IoTPlugDevice ioTPlugDevice2;
                if (!(((ThingBaseRepository) this.this$0).mDeviceInfoLiveData.getValue() instanceof IoTPlugDevice) || (ioTPlugDevice2 = (IoTPlugDevice) ((ThingBaseRepository) this.this$0).mDeviceInfoLiveData.getValue()) == null) {
                    return;
                }
                DimmerPlugRepository dimmerPlugRepository = this.this$0;
                PlugDeviceInfoParams plugDeviceInfoParams2 = plugDeviceInfoParams;
                ((ThingBaseRepository) dimmerPlugRepository).mCacheDeviceInfoParams = ioTPlugDevice2.getDeviceInfoParams();
                ioTPlugDevice2.updateDeviceInfoParam(plugDeviceInfoParams2);
                ((ThingBaseRepository) dimmerPlugRepository).mDeviceInfoLiveData.postValue(ioTPlugDevice2);
                ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) dimmerPlugRepository).mClientManager.b3();
            }
        };
        ze0.a aVarO = deviceShadow.o(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.l3
            @Override // df0.g
            public final void accept(Object obj) {
                DimmerPlugRepository.C2(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.DimmerPlugRepository$setDeviceOn$2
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
                this.this$0.rollbackDeviceInfoData(th2);
            }
        };
        ze0.a aVarM = aVarO.m(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.m3
            @Override // df0.g
            public final void accept(Object obj) {
                DimmerPlugRepository.D2(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "fun setDeviceOn(deviceOn…able)\n            }\n    }");
        return aVarM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
    public final ze0.a E2(OnOffGraduallyInfoResult params) {
        OnOffGraduallyInfoResult onOffGraduallyInfoResult;
        OnOffGraduallyInfoResult onOffGraduallyInfoResult2;
        kotlin.jvm.internal.j.h(params, "params");
        OnOffGraduallyInfoResult value = this.mOnOffGraduallyInfoResult.getValue();
        final OnOffGraduallyInfoResult onOffGraduallyInfoResultCopy$default = value != null ? OnOffGraduallyInfoResult.copy$default(value, null, null, 3, null) : null;
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = this.mOnOffGraduallyInfoResult.getValue();
        if (params.getOn_state() != null && (onOffGraduallyInfoResult2 = (OnOffGraduallyInfoResult) ref$ObjectRef.element) != null) {
            onOffGraduallyInfoResult2.setOn_state(params.getOn_state());
        }
        if (params.getOff_state() != null && (onOffGraduallyInfoResult = (OnOffGraduallyInfoResult) ref$ObjectRef.element) != null) {
            onOffGraduallyInfoResult.setOff_state(params.getOff_state());
        }
        ze0.q qVarPostRequest = postRequest("set_on_off_gradually_info", params, Boolean.class);
        final DimmerPlugRepository$setOnOffGraduallyInfo$1 dimmerPlugRepository$setOnOffGraduallyInfo$1 = new DimmerPlugRepository$setOnOffGraduallyInfo$1(this, params);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.f3
            @Override // df0.l
            public final Object apply(Object obj) {
                return DimmerPlugRepository.G2(dimmerPlugRepository$setOnOffGraduallyInfo$1, obj);
            }
        });
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.DimmerPlugRepository$setOnOffGraduallyInfo$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                this.this$0.mOnOffGraduallyInfoResult.postValue(ref$ObjectRef.element);
            }
        };
        ze0.q qVarH = qVarQ0.H(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.g3
            @Override // df0.g
            public final void accept(Object obj) {
                DimmerPlugRepository.H2(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.DimmerPlugRepository$setOnOffGraduallyInfo$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                this.this$0.mOnOffGraduallyInfoResult.postValue(onOffGraduallyInfoResultCopy$default);
            }
        };
        ze0.a aVarB0 = qVarH.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.h3
            @Override // df0.g
            public final void accept(Object obj) {
                DimmerPlugRepository.F2(lVar2, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setOnOffGraduallyInf…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.a I2(TestDimmerCalibrationParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.q qVarPostRequest = postRequest("test_dimmer_calibration", params, Boolean.class);
        final DimmerPlugRepository$testDimmerCalibration$1 dimmerPlugRepository$testDimmerCalibration$1 = new DimmerPlugRepository$testDimmerCalibration$1(this, params);
        ze0.a aVarB0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.c3
            @Override // df0.l
            public final Object apply(Object obj) {
                return DimmerPlugRepository.J2(dimmerPlugRepository$testDimmerCalibration$1, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun testDimmerCalibratio…  .ignoreElements()\n    }");
        return aVarB0;
    }

    @Override // e80.a
    public LiveData<DelayActionInfoBean> a() {
        return this.delayOffInfoLiveData;
    }

    public final LiveData<List<Integer>> c2() {
        return this.brightnessPresetLiveData;
    }

    @Override // e80.a
    public ze0.a d(final DelayActionInfoBean info) {
        kotlin.jvm.internal.j.h(info, "info");
        DelayActionInfoBeanV1 delayActionInfoBeanV1 = new DelayActionInfoBeanV1(info.getState(), info.getEnabled(), info.getTime());
        ze0.q qVarPostRequest = postRequest("set_delay_action_info", r2() ? info : delayActionInfoBeanV1, Boolean.class);
        final DimmerPlugRepository$setDelayOffInfo$1 dimmerPlugRepository$setDelayOffInfo$1 = new DimmerPlugRepository$setDelayOffInfo$1(this, info, delayActionInfoBeanV1);
        ze0.a aVarL = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.d3
            @Override // df0.l
            public final Object apply(Object obj) {
                return DimmerPlugRepository.z2(dimmerPlugRepository$setDelayOffInfo$1, obj);
            }
        }).b0().l(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.parent.e3
            @Override // df0.a
            public final void run() {
                DimmerPlugRepository.A2(this.f67661a, info);
            }
        });
        kotlin.jvm.internal.j.g(aVarL, "override fun setDelayOff…info)\n            }\n    }");
        return aVarL;
    }

    public final ze0.q<BrightnessPresetsBean> d2() {
        ze0.q<R> qVarI0 = getPresets().i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.p3
            @Override // df0.l
            public final Object apply(Object obj) {
                return DimmerPlugRepository.e2((com.google.gson.h) obj);
            }
        });
        final yf0.l<BrightnessPresetsBean, pf0.j> lVar = new yf0.l<BrightnessPresetsBean, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.DimmerPlugRepository$getBrightnessPresets$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BrightnessPresetsBean brightnessPresetsBean) {
                invoke2(brightnessPresetsBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BrightnessPresetsBean brightnessPresetsBean) {
                this.this$0.mPresetsLiveData.postValue(brightnessPresetsBean);
            }
        };
        ze0.q<BrightnessPresetsBean> qVarG = qVarI0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.q3
            @Override // df0.g
            public final void accept(Object obj) {
                DimmerPlugRepository.f2(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getBrightnessPresets…ata.postValue(it) }\n    }");
        return qVarG;
    }

    @Override // e80.a
    public LiveData<FirmwareDownloadState> f() {
        return new MutableLiveData();
    }

    public final ze0.a g2() {
        ze0.q qVarPostRequest = postRequest("get_calibrate_brightness", CalibrateBrightnessParams.class);
        final DimmerPlugRepository$getCalibrateBrightness$1 dimmerPlugRepository$getCalibrateBrightness$1 = new DimmerPlugRepository$getCalibrateBrightness$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.z2
            @Override // df0.l
            public final Object apply(Object obj) {
                return DimmerPlugRepository.h2(dimmerPlugRepository$getCalibrateBrightness$1, obj);
            }
        });
        final yf0.l<CalibrateBrightnessParams, pf0.j> lVar = new yf0.l<CalibrateBrightnessParams, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.DimmerPlugRepository$getCalibrateBrightness$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CalibrateBrightnessParams calibrateBrightnessParams) {
                invoke2(calibrateBrightnessParams);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CalibrateBrightnessParams calibrateBrightnessParams) {
                this.this$0.mCalibrateBrightnessParamsLiveData.postValue(calibrateBrightnessParams);
            }
        };
        ze0.a aVarB0 = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.a3
            @Override // df0.g
            public final void accept(Object obj) {
                DimmerPlugRepository.i2(lVar, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun getCalibrateBrightne…  .ignoreElements()\n    }");
        return aVarB0;
    }

    @Override // e80.a
    public ze0.q<DelayActionInfoBean> j() {
        ze0.q qVarPostRequest = postRequest("get_delay_action_info", DelayActionInfoBean.class);
        final DimmerPlugRepository$getDelayOffInfo$1 dimmerPlugRepository$getDelayOffInfo$1 = new DimmerPlugRepository$getDelayOffInfo$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.j3
            @Override // df0.l
            public final Object apply(Object obj) {
                return DimmerPlugRepository.k2(dimmerPlugRepository$getDelayOffInfo$1, obj);
            }
        });
        final yf0.l<DelayActionInfoBean, pf0.j> lVar = new yf0.l<DelayActionInfoBean, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.DimmerPlugRepository$getDelayOffInfo$2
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
        ze0.q<DelayActionInfoBean> qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.k3
            @Override // df0.g
            public final void accept(Object obj) {
                DimmerPlugRepository.l2(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "override fun getDelayOff…e(it)\n            }\n    }");
        return qVarG;
    }

    public final LiveData<CalibrateBrightnessParams> j2() {
        return this.calibrateBrightnessParamsLiveData;
    }

    public final ze0.a m2() {
        ze0.q qVarPostRequest = postRequest("get_on_off_gradually_info", OnOffGraduallyInfoResult.class);
        final DimmerPlugRepository$getOnOffGraduallyInfo$1 dimmerPlugRepository$getOnOffGraduallyInfo$1 = new DimmerPlugRepository$getOnOffGraduallyInfo$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.y2
            @Override // df0.l
            public final Object apply(Object obj) {
                return DimmerPlugRepository.n2(dimmerPlugRepository$getOnOffGraduallyInfo$1, obj);
            }
        });
        final yf0.l<OnOffGraduallyInfoResult, pf0.j> lVar = new yf0.l<OnOffGraduallyInfoResult, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.DimmerPlugRepository$getOnOffGraduallyInfo$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(OnOffGraduallyInfoResult onOffGraduallyInfoResult) {
                invoke2(onOffGraduallyInfoResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(OnOffGraduallyInfoResult onOffGraduallyInfoResult) {
                this.this$0.mOnOffGraduallyInfoResult.postValue(onOffGraduallyInfoResult);
            }
        };
        ze0.a aVarB0 = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.i3
            @Override // df0.g
            public final void accept(Object obj) {
                DimmerPlugRepository.o2(lVar, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun getOnOffGraduallyInf…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final LiveData<OnOffGraduallyInfoResult> p2() {
        return this.onOffGraduallyInfoResult;
    }

    public final LiveData<BrightnessPresetsBean> q2() {
        return this.presetsLiveData;
    }

    public final ze0.a s2(int brightness) {
        PlugDeviceInfoParams plugDeviceInfoParams = new PlugDeviceInfoParams();
        plugDeviceInfoParams.setBrightness(Integer.valueOf(brightness));
        return setDeviceShadow(plugDeviceInfoParams);
    }

    public final void t2(List<Integer> brightnessList) {
        kotlin.jvm.internal.j.h(brightnessList, "brightnessList");
        final BrightnessPresetsBean.PresetBean presetBean = new BrightnessPresetsBean.PresetBean();
        presetBean.setBrightness(brightnessList);
        ze0.q qVarPostRequest = postRequest("set_preset_rules", presetBean, Boolean.class);
        final DimmerPlugRepository$setBrightnessPresets$1 dimmerPlugRepository$setBrightnessPresets$1 = new DimmerPlugRepository$setBrightnessPresets$1(this, presetBean);
        qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.n3
            @Override // df0.l
            public final Object apply(Object obj) {
                return DimmerPlugRepository.u2(dimmerPlugRepository$setBrightnessPresets$1, obj);
            }
        }).B(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.parent.o3
            @Override // df0.a
            public final void run() {
                DimmerPlugRepository.v2(this.f67806a, presetBean);
            }
        }).L0();
    }

    public final ze0.a w2(CalibrateBrightnessParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.q qVarPostRequest = postRequest("set_calibrate_brightness", params, Boolean.class);
        final DimmerPlugRepository$setCalibrateBrightness$1 dimmerPlugRepository$setCalibrateBrightness$1 = new DimmerPlugRepository$setCalibrateBrightness$1(this, params);
        ze0.a aVarB0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.b3
            @Override // df0.l
            public final Object apply(Object obj) {
                return DimmerPlugRepository.x2(dimmerPlugRepository$setCalibrateBrightness$1, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setCalibrateBrightne…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.a y2(DefaultStatesBean defaultStates) {
        ze0.a deviceInfo = setDeviceInfo(new PlugDeviceInfoParams(defaultStates));
        kotlin.jvm.internal.j.g(deviceInfo, "setDeviceInfo(PlugDeviceInfoParams(defaultStates))");
        return deviceInfo;
    }
}

package com.tplink.libtapoiotapi.repository.parent;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.tplink.iot.cloud.bean.thing.common.ThingShadow;
import com.tplink.iot.cloud.bean.thing.common.ThingShadowState;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.AutoLightBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.lightstrip.IoTLightStripDevice;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightStripDeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplink.libtapoiotnetwork.bean.lightstrip.result.LightStripDeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.BrightnessPresetsBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.colorbulb.EditPresetRule;
import com.tplink.libtpnetwork.IoTNetwork.bean.colorbulb.OnOffGraduallyBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.DeviceSegmentBean;
import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import com.tplinkra.iot.events.EventConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: LightStripRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ]2\u00020\u0001:\u0001>B\u000f\u0012\u0006\u0010Z\u001a\u00020Y¢\u0006\u0004\b[\u0010\\J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eJ\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0012J\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0011J\u000e\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018J\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0011J\u000e\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001bJ\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u0011J\u000e\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u001fJ\u000e\u0010#\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u001fJ\u0016\u0010$\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002J\u000e\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%J\f\u0010(\u001a\b\u0012\u0004\u0012\u00020%0\u0011J\b\u0010*\u001a\u0004\u0018\u00010)J\u0010\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020\u0006H\u0002J\u001c\u00101\u001a\u00020,2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020,0.H\u0002J\u0010\u00102\u001a\u00020,2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u0018\u00105\u001a\u00020,2\u000e\u00104\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u000103H\u0002J\u0010\u00107\u001a\u00020,2\u0006\u00106\u001a\u00020\u0006H\u0002J\n\u00108\u001a\u0004\u0018\u00010/H\u0002J\u0010\u00109\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u001fH\u0002J\u0012\u0010:\u001a\u00020,2\b\u0010!\u001a\u0004\u0018\u00010\u001fH\u0002J\u001a\u0010<\u001a\u00020,2\b\u0010!\u001a\u0004\u0018\u00010\u001f2\u0006\u0010;\u001a\u00020\u0002H\u0002R\u001c\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u001f\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120A8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u001c\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010?R\u001f\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060A8\u0006¢\u0006\f\n\u0004\bI\u0010C\u001a\u0004\bJ\u0010ER\u001c\u0010O\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001c\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010?R\u001f\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160A8\u0006¢\u0006\f\n\u0004\bR\u0010C\u001a\u0004\bS\u0010ER%\u0010X\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010U0A8\u0006¢\u0006\f\n\u0004\bV\u0010C\u001a\u0004\bW\u0010E¨\u0006^"}, d2 = {"Lcom/tplink/libtapoiotapi/repository/parent/LightStripRepository;", "Lcom/tplink/libtapoiotapi/repository/parent/AbstractThingRepository;", "", "deviceOn", "Lze0/a;", "Z2", "", DefaultStatesBean.KEY_BRIGHTNESS, "isDataRollback", "X2", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "lightState", "m3", "T2", "Lcom/tplink/libtapoiotnetwork/bean/bulb/DefaultStatesBean;", "defaultStates", "Y2", "Lze0/q;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/colorbulb/OnOffGraduallyBean;", "L2", "onOffGraduallyBean", "D3", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/bulb/BrightnessPresetsBean;", "I2", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/colorbulb/EditPresetRule;", "editPresetRule", "w2", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/DeviceSegmentBean;", "A2", "segmentBean", "j3", "Lcom/tplink/libtapoiotnetwork/bean/lightstrip/params/LightingEffectData;", "G2", "effectData", "u3", "x3", "q3", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/AutoLightBean;", "autoLight", "U2", "x2", "", "z2", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Lpf0/j;", "C3", "Lkotlin/Function1;", "Lcom/tplink/libtapoiotnetwork/bean/lightstrip/IoTLightStripDevice;", "action", "v2", "G3", "", "states", "I3", LocalDBAbstractLightingEffect.SEGMENTS, "Q2", "E2", "A3", "R2", "on", "S2", "Landroidx/lifecycle/MutableLiveData;", "a", "Landroidx/lifecycle/MutableLiveData;", "mOnOffGraduallyLiveData", "Landroidx/lifecycle/LiveData;", "b", "Landroidx/lifecycle/LiveData;", "N2", "()Landroidx/lifecycle/LiveData;", "onOffGraduallyLiveData", "c", "mDeviceSegmentsLiveData", "d", "D2", "deviceSegmentsLiveData", "Landroidx/lifecycle/MediatorLiveData;", "e", "Landroidx/lifecycle/MediatorLiveData;", "mLightingEffectDataLiveData", "f", "mPresetsLiveData", "g", "O2", "presetsLiveData", "", "h", "F2", "lightStripPresetsLiveData", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "<init>", "(Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "i", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightStripRepository extends AbstractThingRepository {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<OnOffGraduallyBean> mOnOffGraduallyLiveData;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final LiveData<OnOffGraduallyBean> onOffGraduallyLiveData;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> mDeviceSegmentsLiveData;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Integer> deviceSegmentsLiveData;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<LightingEffectData> mLightingEffectDataLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<BrightnessPresetsBean> mPresetsLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final LiveData<BrightnessPresetsBean> presetsLiveData;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<LightStateBean>> lightStripPresetsLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightStripRepository(ThingContext thingContext) {
        super(thingContext, IoTLightStripDevice.class, LightStripDeviceRunningInfoResult.class);
        kotlin.jvm.internal.j.h(thingContext, "thingContext");
        MutableLiveData<OnOffGraduallyBean> mutableLiveData = new MutableLiveData<>();
        this.mOnOffGraduallyLiveData = mutableLiveData;
        this.onOffGraduallyLiveData = mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>();
        this.mDeviceSegmentsLiveData = mutableLiveData2;
        this.deviceSegmentsLiveData = mutableLiveData2;
        MediatorLiveData<LightingEffectData> mediatorLiveData = new MediatorLiveData<>();
        this.mLightingEffectDataLiveData = mediatorLiveData;
        MutableLiveData<BrightnessPresetsBean> mutableLiveData3 = new MutableLiveData<>();
        this.mPresetsLiveData = mutableLiveData3;
        this.presetsLiveData = mutableLiveData3;
        LiveData<List<LightStateBean>> map = Transformations.map(mutableLiveData3, new Function() { // from class: com.tplink.libtapoiotapi.repository.parent.n6
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return LightStripRepository.P2((BrightnessPresetsBean) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(mPresetsLiveData) {\n…it).toMutableList()\n    }");
        this.lightStripPresetsLiveData = map;
        ALIoTDevice ioTDevice = ((ThingContext) this.mThingContext).getIoTDevice();
        LocalIoTBaseDevice localIoTDevice = ioTDevice != null ? ioTDevice.getLocalIoTDevice() : null;
        IoTLightStripDevice ioTLightStripDevice = localIoTDevice instanceof IoTLightStripDevice ? (IoTLightStripDevice) localIoTDevice : null;
        if (ioTLightStripDevice != null) {
            this.mDeviceInfoLiveData.postValue(ioTLightStripDevice);
        } else {
            this.mDeviceInfoLiveData.postValue(new IoTLightStripDevice());
        }
        MutableLiveData<LocalIoTBaseDevice> mutableLiveData4 = this.mDeviceInfoLiveData;
        final yf0.l<LocalIoTBaseDevice, pf0.j> lVar = new yf0.l<LocalIoTBaseDevice, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(LocalIoTBaseDevice localIoTBaseDevice) {
                invoke2(localIoTBaseDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LocalIoTBaseDevice localIoTBaseDevice) {
                IoTLightStripDevice ioTLightStripDevice2 = localIoTBaseDevice instanceof IoTLightStripDevice ? (IoTLightStripDevice) localIoTBaseDevice : null;
                LightStripRepository.this.mLightingEffectDataLiveData.postValue(ioTLightStripDevice2 != null ? ioTLightStripDevice2.getLightingEffectData() : null);
            }
        };
        mediatorLiveData.addSource(mutableLiveData4, new Observer() { // from class: com.tplink.libtapoiotapi.repository.parent.o6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LightStripRepository.h2(lVar, obj);
            }
        });
    }

    private final ze0.a A3(final LightingEffectData effectData) {
        ze0.a aVarB0 = postRequest("set_lighting_effect", effectData, Boolean.class).b0();
        final yf0.l<Throwable, ze0.e> lVar = new yf0.l<Throwable, ze0.e>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$setLightingEffectDataInternal$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(Throwable throwable) {
                kotlin.jvm.internal.j.h(throwable, "throwable");
                return this.this$0.tryRemote(throwable) ? this.this$0.setDeviceShadowRemotely(new LightStripDeviceInfoParams(effectData), false) : ze0.a.p(throwable);
            }
        };
        ze0.a aVarX = aVarB0.x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.h6
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightStripRepository.B3(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarX, "private fun setLightingE…    }\n            }\n    }");
        return aVarX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t B2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e B3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C3(final int i11) {
        v2(new yf0.l<IoTLightStripDevice, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$setLightingEffectEnabled$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(IoTLightStripDevice ioTLightStripDevice) {
                invoke2(ioTLightStripDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(IoTLightStripDevice applyLightStripDeviceChange) {
                ThingShadowState state;
                Map<String, Object> desired;
                kotlin.jvm.internal.j.h(applyLightStripDeviceChange, "$this$applyLightStripDeviceChange");
                LightingEffectData lightingEffectData = applyLightStripDeviceChange.getLightingEffectData();
                if (lightingEffectData != null) {
                    lightingEffectData.enable = Integer.valueOf(i11);
                }
                ThingShadow thingShadow = ((ThingContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this).mThingContext).getThingShadow();
                if (thingShadow == null || (state = thingShadow.getState()) == null || (desired = state.getDesired()) == null) {
                    return;
                }
                desired.put("lighting_effect", applyLightStripDeviceChange.getLightingEffectData());
            }
        });
    }

    private final IoTLightStripDevice E2() {
        ALIoTDevice ioTDevice = ((ThingContext) this.mThingContext).getIoTDevice();
        LocalIoTBaseDevice localIoTDevice = ioTDevice != null ? ioTDevice.getLocalIoTDevice() : null;
        if (localIoTDevice instanceof IoTLightStripDevice) {
            return (IoTLightStripDevice) localIoTDevice;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E3(LightStripRepository this$0, OnOffGraduallyBean onOffGraduallyBean) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(onOffGraduallyBean, "$onOffGraduallyBean");
        this$0.mOnOffGraduallyLiveData.postValue(onOffGraduallyBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void G3(final EditPresetRule editPresetRule) {
        ze0.q qVarPostRequest = postRequest("edit_preset_rules", editPresetRule, Boolean.class);
        final yf0.l<Throwable, ze0.t<? extends Boolean>> lVar = new yf0.l<Throwable, ze0.t<? extends Boolean>>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$updateSinglePreset$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends Boolean> invoke(Throwable throwable) {
                kotlin.jvm.internal.j.h(throwable, "throwable");
                if (!this.this$0.tryRemote(throwable)) {
                    return ze0.q.L(throwable);
                }
                BrightnessPresetsBean.PresetBean presetBean = new BrightnessPresetsBean.PresetBean();
                presetBean.setStates(kotlin.collections.q.d(editPresetRule.getState()));
                this.this$0.updatePresets(Integer.valueOf(editPresetRule.getIndex()), presetBean).C();
                return ze0.q.h0(Boolean.TRUE);
            }
        };
        qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.m6
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightStripRepository.H3(lVar, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t H3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    private final void I3(List<? extends LightStateBean> list) {
        BrightnessPresetsBean.PresetBean presetBean = new BrightnessPresetsBean.PresetBean();
        presetBean.setStates(list);
        updatePresets(presetBean).l(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.parent.l6
            @Override // df0.a
            public final void run() {
                LightStripRepository.J3(this.f67762a);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BrightnessPresetsBean J2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (BrightnessPresetsBean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J3(LightStripRepository this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        BrightnessPresetsBean value = this$0.mPresetsLiveData.getValue();
        if (value == null) {
            return;
        }
        value.setSet(true);
        this$0.mPresetsLiveData.postValue(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List P2(BrightnessPresetsBean brightnessPresetsBean) {
        List<LightStateBean> listB = g80.b.b(brightnessPresetsBean);
        kotlin.jvm.internal.j.g(listB, "getColorPresetList(it)");
        return CollectionsKt___CollectionsKt.q0(listB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q2(int i11) {
        this.mDeviceSegmentsLiveData.postValue(Integer.valueOf(i11));
        IoTLightStripDevice ioTLightStripDeviceE2 = E2();
        if (ioTLightStripDeviceE2 == null) {
            return;
        }
        ioTLightStripDeviceE2.setSegments(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R2(final LightingEffectData lightingEffectData) {
        v2(new yf0.l<IoTLightStripDevice, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$postLightingEffectData$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(IoTLightStripDevice ioTLightStripDevice) {
                invoke2(ioTLightStripDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(IoTLightStripDevice applyLightStripDeviceChange) {
                kotlin.jvm.internal.j.h(applyLightStripDeviceChange, "$this$applyLightStripDeviceChange");
                applyLightStripDeviceChange.setLightingEffectData(lightingEffectData);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S2(final LightingEffectData lightingEffectData, final boolean z11) {
        v2(new yf0.l<IoTLightStripDevice, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$postLightingEffectDataAndOn$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(IoTLightStripDevice ioTLightStripDevice) {
                invoke2(ioTLightStripDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(IoTLightStripDevice applyLightStripDeviceChange) {
                kotlin.jvm.internal.j.h(applyLightStripDeviceChange, "$this$applyLightStripDeviceChange");
                applyLightStripDeviceChange.setLightingEffectData(lightingEffectData);
                applyLightStripDeviceChange.setDeviceOn(z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e V2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a3(LightStripRepository this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        IoTLightStripDevice ioTLightStripDeviceE2 = this$0.E2();
        if (ioTLightStripDeviceE2 == null) {
            return;
        }
        ioTLightStripDeviceE2.setMusicRhythmEnable(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b3(LightStripRepository this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        IoTLightStripDevice ioTLightStripDeviceE2 = this$0.E2();
        if (ioTLightStripDeviceE2 == null) {
            return;
        }
        ioTLightStripDeviceE2.setMusicRhythmEnable(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e c3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f3(LightStripRepository this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        IoTLightStripDevice ioTLightStripDeviceE2 = this$0.E2();
        if (ioTLightStripDeviceE2 == null) {
            return;
        }
        ioTLightStripDeviceE2.setMusicRhythmEnable(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h3(LightStripRepository this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        IoTLightStripDevice ioTLightStripDeviceE2 = this$0.E2();
        if (ioTLightStripDeviceE2 == null) {
            return;
        }
        ioTLightStripDeviceE2.setMusicRhythmEnable(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t k3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l3(LightStripRepository this$0, DeviceSegmentBean segmentBean) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(segmentBean, "$segmentBean");
        this$0.Q2(segmentBean.getSegment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o3(LightStripRepository this$0) {
        DefaultStatesBean defaultStates;
        LightStateBean lightState;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        IoTLightStripDevice ioTLightStripDeviceE2 = this$0.E2();
        LightingEffectData lightingEffectData = (ioTLightStripDeviceE2 == null || (defaultStates = ioTLightStripDeviceE2.getDefaultStates()) == null || (lightState = defaultStates.getLightState()) == null) ? null : lightState.getLightingEffectData();
        if (lightingEffectData == null) {
            return;
        }
        lightingEffectData.enable = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e r3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v2(yf0.l<? super IoTLightStripDevice, pf0.j> lVar) {
        ALIoTDevice ioTDevice = ((ThingContext) this.mThingContext).getIoTDevice();
        LocalIoTBaseDevice localIoTDevice = ioTDevice != null ? ioTDevice.getLocalIoTDevice() : null;
        IoTLightStripDevice ioTLightStripDevice = localIoTDevice instanceof IoTLightStripDevice ? (IoTLightStripDevice) localIoTDevice : null;
        if (ioTLightStripDevice != null) {
            lVar.invoke(ioTLightStripDevice);
            this.mDeviceInfoLiveData.postValue(ioTLightStripDevice);
        }
        this.mClientManager.b3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final ze0.q<DeviceSegmentBean> A2() {
        ze0.q qVarPostRequest = postRequest("get_device_segment", DeviceSegmentBean.class);
        final LightStripRepository$getDeviceSegments$1 lightStripRepository$getDeviceSegments$1 = new LightStripRepository$getDeviceSegments$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.n5
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightStripRepository.B2(lightStripRepository$getDeviceSegments$1, obj);
            }
        });
        final yf0.l<DeviceSegmentBean, pf0.j> lVar = new yf0.l<DeviceSegmentBean, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$getDeviceSegments$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DeviceSegmentBean deviceSegmentBean) {
                invoke2(deviceSegmentBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DeviceSegmentBean deviceSegmentBean) {
                this.this$0.Q2(deviceSegmentBean.getSegment());
            }
        };
        ze0.q<DeviceSegmentBean> qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.o5
            @Override // df0.g
            public final void accept(Object obj) {
                LightStripRepository.C2(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getDeviceSegments():…ment)\n            }\n    }");
        return qVarG;
    }

    public final LiveData<Integer> D2() {
        return this.deviceSegmentsLiveData;
    }

    public final ze0.q<Boolean> D3(final OnOffGraduallyBean onOffGraduallyBean) {
        kotlin.jvm.internal.j.h(onOffGraduallyBean, "onOffGraduallyBean");
        ze0.q<Boolean> qVarB = setOnOffGradually(onOffGraduallyBean).B(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.parent.c6
            @Override // df0.a
            public final void run() {
                LightStripRepository.E3(this.f67636a, onOffGraduallyBean);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$setOnOffGraduallyInfo$2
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
                this.mOnOffGraduallyLiveData.postValue(new OnOffGraduallyBean(!onOffGraduallyBean.isEnable()));
            }
        };
        ze0.q<Boolean> qVarE = qVarB.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.d6
            @Override // df0.g
            public final void accept(Object obj) {
                LightStripRepository.F3(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun setOnOffGraduallyInf…tus))\n            }\n    }");
        return qVarE;
    }

    public final LiveData<List<LightStateBean>> F2() {
        return this.lightStripPresetsLiveData;
    }

    public final ze0.q<LightingEffectData> G2() {
        ze0.q qVarPostRequest = postRequest("get_lighting_effect", LightingEffectData.class);
        final yf0.l<LightingEffectData, pf0.j> lVar = new yf0.l<LightingEffectData, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$getLightingEffectData$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(LightingEffectData lightingEffectData) {
                invoke2(lightingEffectData);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LightingEffectData lightingEffectData) {
                this.this$0.R2(lightingEffectData);
            }
        };
        ze0.q<LightingEffectData> qVarG = qVarPostRequest.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.i6
            @Override // df0.g
            public final void accept(Object obj) {
                LightStripRepository.H2(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getLightingEffectDat…a(it)\n            }\n    }");
        return qVarG;
    }

    public final ze0.q<BrightnessPresetsBean> I2() {
        ze0.q<com.google.gson.h> presets = getPresets();
        final LightStripRepository$getLightingEffectPresets$1 lightStripRepository$getLightingEffectPresets$1 = new yf0.l<com.google.gson.h, BrightnessPresetsBean>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$getLightingEffectPresets$1
            @Override // yf0.l
            public final BrightnessPresetsBean invoke(com.google.gson.h it) {
                kotlin.jvm.internal.j.h(it, "it");
                return (BrightnessPresetsBean) xc0.b.a(it, BrightnessPresetsBean.class);
            }
        };
        ze0.q<R> qVarI0 = presets.i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.l5
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightStripRepository.J2(lightStripRepository$getLightingEffectPresets$1, obj);
            }
        });
        final yf0.l<BrightnessPresetsBean, pf0.j> lVar = new yf0.l<BrightnessPresetsBean, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$getLightingEffectPresets$2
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
        ze0.q<BrightnessPresetsBean> qVarG = qVarI0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.m5
            @Override // df0.g
            public final void accept(Object obj) {
                LightStripRepository.K2(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getLightingEffectPre…e(it)\n            }\n    }");
        return qVarG;
    }

    public final ze0.q<OnOffGraduallyBean> L2() {
        ze0.q<OnOffGraduallyBean> onOffGradually = getOnOffGradually();
        final yf0.l<OnOffGraduallyBean, pf0.j> lVar = new yf0.l<OnOffGraduallyBean, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$getOnOffGraduallyInfo$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(OnOffGraduallyBean onOffGraduallyBean) {
                invoke2(onOffGraduallyBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(OnOffGraduallyBean onOffGraduallyBean) {
                this.this$0.mOnOffGraduallyLiveData.postValue(onOffGraduallyBean);
            }
        };
        ze0.q<OnOffGraduallyBean> qVarG = onOffGradually.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.b6
            @Override // df0.g
            public final void accept(Object obj) {
                LightStripRepository.M2(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getOnOffGraduallyInf…Value(it)\n        }\n    }");
        return qVarG;
    }

    public final LiveData<OnOffGraduallyBean> N2() {
        return this.onOffGraduallyLiveData;
    }

    public final LiveData<BrightnessPresetsBean> O2() {
        return this.presetsLiveData;
    }

    public final ze0.a T2(LightStateBean lightState) {
        kotlin.jvm.internal.j.h(lightState, "lightState");
        ze0.a deviceShadow = setDeviceShadow(new LightStripDeviceInfoParams(lightState));
        kotlin.jvm.internal.j.g(deviceShadow, "setDeviceShadow(LightStr…ceInfoParams(lightState))");
        return deviceShadow;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [T, java.lang.String] */
    public final ze0.a U2(final AutoLightBean autoLight) {
        kotlin.jvm.internal.j.h(autoLight, "autoLight");
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        LocalIoTBaseDevice value = this.mDeviceInfoLiveData.getValue();
        IoTLightStripDevice ioTLightStripDevice = value instanceof IoTLightStripDevice ? (IoTLightStripDevice) value : null;
        if (ioTLightStripDevice != null) {
            ref$ObjectRef.element = ioTLightStripDevice.getAutoMode();
            ioTLightStripDevice.setAutoMode(autoLight.getMode());
        }
        ze0.a aVarB0 = postRequest("set_auto_light_info", autoLight, Boolean.class).b0();
        final yf0.l<Throwable, ze0.e> lVar = new yf0.l<Throwable, ze0.e>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$setAutoLightInfo$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(Throwable it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.tryRemote(it) ? this.this$0.setDeviceShadow(new LightStripDeviceInfoParams(autoLight)) : ze0.a.p(it);
            }
        };
        ze0.a aVarX = aVarB0.x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.z5
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightStripRepository.V2(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$setAutoLightInfo$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                T value2 = ((ThingBaseRepository) this.this$0).mDeviceInfoLiveData.getValue();
                IoTLightStripDevice ioTLightStripDevice2 = value2 instanceof IoTLightStripDevice ? (IoTLightStripDevice) value2 : null;
                if (ioTLightStripDevice2 == null) {
                    return;
                }
                ioTLightStripDevice2.setAutoMode(ref$ObjectRef.element);
            }
        };
        ze0.a aVarM = aVarX.m(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.a6
            @Override // df0.g
            public final void accept(Object obj) {
                LightStripRepository.W2(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "fun setAutoLightInfo(aut…oMode\n            }\n    }");
        return aVarM;
    }

    public final ze0.a X2(int brightness, boolean isDataRollback) {
        ze0.a deviceShadow = setDeviceShadow(new LightStripDeviceInfoParams(Integer.valueOf(brightness)), isDataRollback);
        kotlin.jvm.internal.j.g(deviceShadow, "setDeviceShadow(LightStr…ghtness), isDataRollback)");
        return deviceShadow;
    }

    public final ze0.a Y2(DefaultStatesBean defaultStates) {
        kotlin.jvm.internal.j.h(defaultStates, "defaultStates");
        ze0.a deviceInfo = setDeviceInfo(new LightStripDeviceInfoParams(defaultStates));
        kotlin.jvm.internal.j.g(deviceInfo, "setDeviceInfo(LightStrip…nfoParams(defaultStates))");
        return deviceInfo;
    }

    public final ze0.a Z2(boolean deviceOn) {
        DefaultStatesBean defaultStates;
        LightStateBean lightState;
        DefaultStatesBean defaultStates2;
        LightStateBean lightState2;
        DefaultStatesBean defaultStates3;
        final LightStripDeviceInfoParams lightStripDeviceInfoParams = new LightStripDeviceInfoParams(Boolean.valueOf(deviceOn));
        ALIoTDevice ioTDevice = ((ThingContext) this.mThingContext).getIoTDevice();
        final LightingEffectData lightingEffectData = null;
        LocalIoTBaseDevice localIoTDevice = ioTDevice != null ? ioTDevice.getLocalIoTDevice() : null;
        IoTLightStripDevice ioTLightStripDevice = localIoTDevice instanceof IoTLightStripDevice ? (IoTLightStripDevice) localIoTDevice : null;
        boolean zC = kotlin.jvm.internal.j.c((ioTLightStripDevice == null || (defaultStates3 = ioTLightStripDevice.getDefaultStates()) == null) ? null : defaultStates3.getType(), "custom");
        if (ioTLightStripDevice != null && (defaultStates2 = ioTLightStripDevice.getDefaultStates()) != null && (lightState2 = defaultStates2.getLightState()) != null) {
            lightingEffectData = lightState2.getLightingEffectData();
        }
        if (deviceOn && zC && ioTLightStripDevice != null && (defaultStates = ioTLightStripDevice.getDefaultStates()) != null && (lightState = defaultStates.getLightState()) != null) {
            lightStripDeviceInfoParams.setHue(Integer.valueOf(lightState.getHue()));
            lightStripDeviceInfoParams.setSaturation(Integer.valueOf(lightState.getSaturation()));
            lightStripDeviceInfoParams.setColorTemp(Integer.valueOf(lightState.getColorTemp()));
            lightStripDeviceInfoParams.setBrightness(Integer.valueOf(lightState.getBrightness()));
            lightStripDeviceInfoParams.setLightingEffect(lightState.getLightingEffectData());
        }
        if (!deviceOn) {
            ze0.a aVarL = setDeviceShadow(lightStripDeviceInfoParams).l(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.parent.y5
                @Override // df0.a
                public final void run() {
                    LightStripRepository.b3(this.f67933a);
                }
            });
            kotlin.jvm.internal.j.g(aVarL, "setDeviceShadow(params)\n…= false\n                }");
            return aVarL;
        }
        if (!zC) {
            ze0.a deviceShadow = setDeviceShadow(lightStripDeviceInfoParams);
            final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$setDeviceOn$8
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
                    Integer num;
                    LightingEffectData lightingEffectData2 = lightingEffectData;
                    boolean z11 = false;
                    if (lightingEffectData2 != null && (num = lightingEffectData2.enable) != null && num.intValue() == 1) {
                        z11 = true;
                    }
                    if (z11) {
                        this.R2(lightingEffectData);
                    }
                }
            };
            ze0.a aVarL2 = deviceShadow.o(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.w5
                @Override // df0.g
                public final void accept(Object obj) {
                    LightStripRepository.i3(lVar, obj);
                }
            }).l(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.parent.x5
                @Override // df0.a
                public final void run() {
                    LightStripRepository.a3(this.f67917a);
                }
            });
            kotlin.jvm.internal.j.g(aVarL2, "fun setDeviceOn(deviceOn…        }\n        }\n    }");
            return aVarL2;
        }
        if (lightingEffectData == null) {
            ze0.a deviceShadow2 = setDeviceShadow(lightStripDeviceInfoParams);
            final yf0.l<io.reactivex.disposables.b, pf0.j> lVar2 = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$setDeviceOn$6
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
                    this.this$0.C3(0);
                }
            };
            ze0.a aVarL3 = deviceShadow2.o(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.t5
                @Override // df0.g
                public final void accept(Object obj) {
                    LightStripRepository.g3(lVar2, obj);
                }
            }).l(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.parent.v5
                @Override // df0.a
                public final void run() {
                    LightStripRepository.h3(this.f67894a);
                }
            });
            kotlin.jvm.internal.j.g(aVarL3, "fun setDeviceOn(deviceOn…        }\n        }\n    }");
            return aVarL3;
        }
        lightingEffectData.enable = 1;
        ze0.a aVarB0 = postRequest("set_lighting_effect", lightingEffectData, Boolean.class).b0();
        final yf0.l<Throwable, ze0.e> lVar3 = new yf0.l<Throwable, ze0.e>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$setDeviceOn$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(Throwable it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.setDeviceShadowRemotely(lightStripDeviceInfoParams, false);
            }
        };
        ze0.a aVarX = aVarB0.x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.p5
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightStripRepository.c3(lVar3, obj);
            }
        });
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar4 = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$setDeviceOn$3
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
                this.this$0.postDeviceInfoData(lightStripDeviceInfoParams);
            }
        };
        ze0.a aVarO = aVarX.o(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.q5
            @Override // df0.g
            public final void accept(Object obj) {
                LightStripRepository.d3(lVar4, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar5 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$setDeviceOn$4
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
        ze0.a aVarL4 = aVarO.m(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.r5
            @Override // df0.g
            public final void accept(Object obj) {
                LightStripRepository.e3(lVar5, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.parent.s5
            @Override // df0.a
            public final void run() {
                LightStripRepository.f3(this.f67856a);
            }
        });
        kotlin.jvm.internal.j.g(aVarL4, "fun setDeviceOn(deviceOn…        }\n        }\n    }");
        return aVarL4;
    }

    public final ze0.a j3(final DeviceSegmentBean segmentBean) {
        kotlin.jvm.internal.j.h(segmentBean, "segmentBean");
        ze0.q qVarPostRequest = postRequest("set_device_segment", segmentBean, Boolean.class);
        final LightStripRepository$setDeviceSegments$1 lightStripRepository$setDeviceSegments$1 = new LightStripRepository$setDeviceSegments$1(this, segmentBean);
        ze0.a aVarL = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.j6
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightStripRepository.k3(lightStripRepository$setDeviceSegments$1, obj);
            }
        }).b0().l(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.parent.k6
            @Override // df0.a
            public final void run() {
                LightStripRepository.l3(this.f67746a, segmentBean);
            }
        });
        kotlin.jvm.internal.j.g(aVarL, "fun setDeviceSegments(se…ment)\n            }\n    }");
        return aVarL;
    }

    public final ze0.a m3(LightStateBean lightState) {
        LightingEffectData lightingEffectData;
        kotlin.jvm.internal.j.h(lightState, "lightState");
        LightStripDeviceInfoParams lightStripDeviceInfoParams = new LightStripDeviceInfoParams(lightState);
        lightStripDeviceInfoParams.setDeviceOn(Boolean.TRUE);
        IoTLightStripDevice ioTLightStripDeviceE2 = E2();
        final Integer num = (ioTLightStripDeviceE2 == null || (lightingEffectData = ioTLightStripDeviceE2.getLightingEffectData()) == null) ? null : lightingEffectData.enable;
        ze0.a deviceShadow = setDeviceShadow(lightStripDeviceInfoParams);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$setLightStateInfo$1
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
                this.this$0.C3(0);
            }
        };
        ze0.a aVarL = deviceShadow.o(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.j5
            @Override // df0.g
            public final void accept(Object obj) {
                LightStripRepository.n3(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.parent.u5
            @Override // df0.a
            public final void run() {
                LightStripRepository.o3(this.f67880a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$setLightStateInfo$3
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
                Integer num2 = num;
                if (num2 != null) {
                    this.C3(num2.intValue());
                }
            }
        };
        ze0.a aVarM = aVarL.m(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.f6
            @Override // df0.g
            public final void accept(Object obj) {
                LightStripRepository.p3(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "fun setLightStateInfo(li…bled)\n            }\n    }");
        return aVarM;
    }

    public final ze0.a q3(final int brightness, final boolean isDataRollback) {
        LightingEffectData lightingEffectData;
        final LightingEffectData lightingEffectData2 = new LightingEffectData();
        lightingEffectData2.brightness = Integer.valueOf(brightness);
        lightingEffectData2.bAdjusted = 1;
        lightingEffectData2.enable = 1;
        IoTLightStripDevice ioTLightStripDeviceE2 = E2();
        final Integer num = (ioTLightStripDeviceE2 == null || (lightingEffectData = ioTLightStripDeviceE2.getLightingEffectData()) == null) ? null : lightingEffectData.brightness;
        ze0.a aVarB0 = postRequest("set_lighting_effect", lightingEffectData2, Boolean.class).b0();
        final yf0.l<Throwable, ze0.e> lVar = new yf0.l<Throwable, ze0.e>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$setLightingEffectBrightness$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(Throwable throwable) {
                kotlin.jvm.internal.j.h(throwable, "throwable");
                return this.this$0.tryRemote(throwable) ? this.this$0.setDeviceShadowRemotely(new LightStripDeviceInfoParams(lightingEffectData2), false) : ze0.a.p(throwable);
            }
        };
        ze0.a aVarX = aVarB0.x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.q6
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightStripRepository.r3(lVar, obj);
            }
        });
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar2 = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$setLightingEffectBrightness$2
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
                if (isDataRollback) {
                    LightStripRepository lightStripRepository = this;
                    final int i11 = brightness;
                    lightStripRepository.v2(new yf0.l<IoTLightStripDevice, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$setLightingEffectBrightness$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // yf0.l
                        public /* bridge */ /* synthetic */ pf0.j invoke(IoTLightStripDevice ioTLightStripDevice) {
                            invoke2(ioTLightStripDevice);
                            return pf0.j.f86523a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(IoTLightStripDevice applyLightStripDeviceChange) {
                            kotlin.jvm.internal.j.h(applyLightStripDeviceChange, "$this$applyLightStripDeviceChange");
                            LightingEffectData lightingEffectData3 = applyLightStripDeviceChange.getLightingEffectData();
                            if (lightingEffectData3 == null) {
                                return;
                            }
                            lightingEffectData3.brightness = Integer.valueOf(i11);
                        }
                    });
                }
            }
        };
        ze0.a aVarO = aVarX.o(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.r6
            @Override // df0.g
            public final void accept(Object obj) {
                LightStripRepository.s3(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$setLightingEffectBrightness$3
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
                final Integer num2;
                if (!isDataRollback || (num2 = num) == null) {
                    return;
                }
                this.v2(new yf0.l<IoTLightStripDevice, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$setLightingEffectBrightness$3.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(IoTLightStripDevice ioTLightStripDevice) {
                        invoke2(ioTLightStripDevice);
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(IoTLightStripDevice applyLightStripDeviceChange) {
                        kotlin.jvm.internal.j.h(applyLightStripDeviceChange, "$this$applyLightStripDeviceChange");
                        LightingEffectData lightingEffectData3 = applyLightStripDeviceChange.getLightingEffectData();
                        if (lightingEffectData3 == null) {
                            return;
                        }
                        lightingEffectData3.brightness = num2;
                    }
                });
            }
        };
        ze0.a aVarM = aVarO.m(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.s6
            @Override // df0.g
            public final void accept(Object obj) {
                LightStripRepository.t3(lVar3, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "fun setLightingEffectBri…    }\n            }\n    }");
        return aVarM;
    }

    public final ze0.a u3(final LightingEffectData effectData) {
        kotlin.jvm.internal.j.h(effectData, "effectData");
        IoTLightStripDevice ioTLightStripDeviceE2 = E2();
        final LightingEffectData lightingEffectData = ioTLightStripDeviceE2 != null ? ioTLightStripDeviceE2.getLightingEffectData() : null;
        ze0.a aVarA3 = A3(effectData);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$setLightingEffectData$1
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
                this.this$0.R2(effectData);
            }
        };
        ze0.a aVarO = aVarA3.o(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.t6
            @Override // df0.g
            public final void accept(Object obj) {
                LightStripRepository.v3(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$setLightingEffectData$2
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
                this.this$0.R2(lightingEffectData);
            }
        };
        ze0.a aVarM = aVarO.m(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.k5
            @Override // df0.g
            public final void accept(Object obj) {
                LightStripRepository.w3(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "fun setLightingEffectDat…Data)\n            }\n    }");
        return aVarM;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ze0.a w2(com.tplink.libtpnetwork.IoTNetwork.bean.colorbulb.EditPresetRule r9) {
        /*
            r8 = this;
            java.lang.String r0 = "editPresetRule"
            kotlin.jvm.internal.j.h(r9, r0)
            androidx.lifecycle.MutableLiveData<com.tplink.libtpnetwork.IoTNetwork.bean.bulb.BrightnessPresetsBean> r0 = r8.mPresetsLiveData
            java.lang.Object r0 = r0.getValue()
            com.tplink.libtpnetwork.IoTNetwork.bean.bulb.BrightnessPresetsBean r0 = (com.tplink.libtpnetwork.IoTNetwork.bean.bulb.BrightnessPresetsBean) r0
            r1 = 0
            if (r0 == 0) goto L15
            boolean r2 = r0.isSet()
            goto L16
        L15:
            r2 = r1
        L16:
            androidx.lifecycle.LiveData<java.util.List<com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean>> r3 = r8.lightStripPresetsLiveData
            java.lang.Object r3 = r3.getValue()
            java.util.List r3 = (java.util.List) r3
            r4 = 1
            if (r3 == 0) goto L42
            int r5 = r3.size()
            int r6 = r9.getIndex()
            if (r6 < 0) goto L2f
            if (r6 >= r5) goto L2f
            r5 = r4
            goto L30
        L2f:
            r5 = r1
        L30:
            if (r5 == 0) goto L42
            int r5 = r9.getIndex()
            com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean r6 = r9.getState()
            java.lang.String r7 = "editPresetRule.state"
            kotlin.jvm.internal.j.g(r6, r7)
            r3.set(r5, r6)
        L42:
            if (r0 != 0) goto L49
            com.tplink.libtpnetwork.IoTNetwork.bean.bulb.BrightnessPresetsBean r0 = new com.tplink.libtpnetwork.IoTNetwork.bean.bulb.BrightnessPresetsBean
            r0.<init>()
        L49:
            com.tplink.libtpnetwork.IoTNetwork.bean.bulb.BrightnessPresetsBean$PresetBean r5 = new com.tplink.libtpnetwork.IoTNetwork.bean.bulb.BrightnessPresetsBean$PresetBean
            r5.<init>()
            r5.setStates(r3)
            r0.setPresets(r5)
            androidx.lifecycle.MutableLiveData<com.tplink.libtpnetwork.IoTNetwork.bean.bulb.BrightnessPresetsBean> r5 = r8.mPresetsLiveData
            r5.postValue(r0)
            if (r2 == 0) goto L70
            if (r3 == 0) goto L70
            int r0 = r3.size()
            int r2 = r9.getIndex()
            if (r2 < 0) goto L6a
            if (r2 >= r0) goto L6a
            r1 = r4
        L6a:
            if (r1 == 0) goto L70
            r8.G3(r9)
            goto L73
        L70:
            r8.I3(r3)
        L73:
            ze0.a r9 = ze0.a.e()
            java.lang.String r0 = "complete()"
            kotlin.jvm.internal.j.g(r9, r0)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtapoiotapi.repository.parent.LightStripRepository.w2(com.tplink.libtpnetwork.IoTNetwork.bean.colorbulb.EditPresetRule):ze0.a");
    }

    public final ze0.q<AutoLightBean> x2() {
        ze0.q qVarPostRequest = postRequest("get_auto_light_info", AutoLightBean.class);
        final yf0.l<AutoLightBean, pf0.j> lVar = new yf0.l<AutoLightBean, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$getAutoLightInfo$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(AutoLightBean autoLightBean) {
                invoke2(autoLightBean);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AutoLightBean autoLightBean) {
                T value = ((ThingBaseRepository) this.this$0).mDeviceInfoLiveData.getValue();
                IoTLightStripDevice ioTLightStripDevice = value instanceof IoTLightStripDevice ? (IoTLightStripDevice) value : null;
                if (ioTLightStripDevice != null) {
                    ioTLightStripDevice.setAutoMode(autoLightBean.getMode());
                    ioTLightStripDevice.setAutoEnable(autoLightBean.isEnable());
                }
            }
        };
        ze0.q<AutoLightBean> qVarG = qVarPostRequest.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.p6
            @Override // df0.g
            public final void accept(Object obj) {
                LightStripRepository.y2(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getAutoLightInfo(): …    }\n            }\n    }");
        return qVarG;
    }

    public final ze0.a x3(final LightingEffectData effectData) {
        kotlin.jvm.internal.j.h(effectData, "effectData");
        IoTLightStripDevice ioTLightStripDeviceE2 = E2();
        final LightingEffectData lightingEffectData = ioTLightStripDeviceE2 != null ? ioTLightStripDeviceE2.getLightingEffectData() : null;
        final boolean zIsDeviceOn = ioTLightStripDeviceE2 != null ? ioTLightStripDeviceE2.isDeviceOn() : false;
        ze0.a aVarA3 = A3(effectData);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$setLightingEffectDataAndOn$1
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
                this.this$0.S2(effectData, true);
            }
        };
        ze0.a aVarO = aVarA3.o(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.e6
            @Override // df0.g
            public final void accept(Object obj) {
                LightStripRepository.y3(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.LightStripRepository$setLightingEffectDataAndOn$2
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
                this.this$0.S2(lightingEffectData, zIsDeviceOn);
            }
        };
        ze0.a aVarM = aVarO.m(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.g6
            @Override // df0.g
            public final void accept(Object obj) {
                LightStripRepository.z3(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "fun setLightingEffectDat…ldOn)\n            }\n    }");
        return aVarM;
    }

    public final String z2() {
        LocalIoTBaseDevice value = this.mDeviceInfoLiveData.getValue();
        IoTLightStripDevice ioTLightStripDevice = value instanceof IoTLightStripDevice ? (IoTLightStripDevice) value : null;
        if (ioTLightStripDevice != null) {
            return ioTLightStripDevice.getAutoMode();
        }
        return null;
    }
}

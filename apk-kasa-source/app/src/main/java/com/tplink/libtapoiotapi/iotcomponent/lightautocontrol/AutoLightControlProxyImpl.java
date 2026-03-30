package com.tplink.libtapoiotapi.iotcomponent.lightautocontrol;

import androidx.core.app.FrameMetricsAggregator;
import androidx.databinding.library.baseAdapters.BR;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.bean.smart.common.SmartTimeSetting;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoLightControlCapability;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoLightControlConfig;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.BrightnessBean;
import com.tplink.libtpnetwork.enumerate.EnumAutoLightControlType;
import kotlin.Metadata;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: AutoLightControlProxyImpl.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\nH\u0016R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016R\u001e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u001c\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0016\u0010$\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010#R\u0016\u0010&\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010%R\u001c\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010!R\u0016\u0010*\u001a\u0004\u0018\u00010\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010)R\u001c\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010!¨\u00061"}, d2 = {"Lcom/tplink/libtapoiotapi/iotcomponent/lightautocontrol/AutoLightControlProxyImpl;", "Ld30/a;", "Lcom/tplink/libtapoiotapi/iotcomponent/lightautocontrol/a;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoLightControlConfig;", "configLight", "Lpf0/j;", "R", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/BrightnessBean;", "brightnessBean", ExifInterface.LATITUDE_SOUTH, "Lze0/q;", "e", "Lze0/a;", "h", "b", "c", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoLightControlConfig;", "mAutoLightControlConfig", "Landroidx/lifecycle/MutableLiveData;", "d", "Landroidx/lifecycle/MutableLiveData;", "mAutoLightControlConfigLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/BrightnessBean;", "mSurroundingBrightness", "f", "mSurroundingBrightnessLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoLightControlCapability;", "g", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoLightControlCapability;", "mAutoLightControlCapability", "mAutoLightControlCapabilityLiveData", "Landroidx/lifecycle/LiveData;", "q", "()Landroidx/lifecycle/LiveData;", "autoLightControlConfigLiveData", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoLightControlConfig;", "autoLightControlConfig", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/BrightnessBean;", "surroundingBrightness", "u", "surroundingBrightnessLiveData", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoLightControlCapability;", "autoLightControlCapability", "j", "autoLightControlCapabilityLiveData", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "<init>", "(Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AutoLightControlProxyImpl extends d30.a implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private AutoLightControlConfig mAutoLightControlConfig;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<AutoLightControlConfig> mAutoLightControlConfigLiveData;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private BrightnessBean mSurroundingBrightness;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<BrightnessBean> mSurroundingBrightnessLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private AutoLightControlCapability mAutoLightControlCapability;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<AutoLightControlCapability> mAutoLightControlCapabilityLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoLightControlProxyImpl(ThingContext thingContext) {
        super(thingContext);
        kotlin.jvm.internal.j.h(thingContext, "thingContext");
        this.mAutoLightControlConfigLiveData = new MutableLiveData<>();
        this.mSurroundingBrightnessLiveData = new MutableLiveData<>();
        this.mAutoLightControlCapabilityLiveData = new MutableLiveData<>();
        if (thingContext.getIoTDevice().isTapoPowerStrip()) {
            AutoLightControlConfig autoLightControlConfig = new AutoLightControlConfig(true, 50, 50, EnumAutoLightControlType.TYPE_PRESET, "ALL_DAY", 0, 0, new SmartTimeSetting(1320, 420), BR.liveTagVisible);
            this.mAutoLightControlConfig = autoLightControlConfig;
            this.mAutoLightControlConfigLiveData.setValue(autoLightControlConfig);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t N(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t P(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R(AutoLightControlConfig autoLightControlConfig) {
        this.mAutoLightControlConfig = autoLightControlConfig;
        this.mAutoLightControlConfigLiveData.postValue(autoLightControlConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S(BrightnessBean brightnessBean) {
        this.mSurroundingBrightness = brightnessBean;
        this.mSurroundingBrightnessLiveData.postValue(brightnessBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t T(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.a
    /* JADX INFO: renamed from: b, reason: from getter */
    public BrightnessBean getMSurroundingBrightness() {
        return this.mSurroundingBrightness;
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.a
    /* JADX INFO: renamed from: e, reason: from getter */
    public AutoLightControlConfig getMAutoLightControlConfig() {
        return this.mAutoLightControlConfig;
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.a
    /* JADX INFO: renamed from: g, reason: from getter */
    public AutoLightControlCapability getMAutoLightControlCapability() {
        return this.mAutoLightControlCapability;
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.a
    public ze0.a h(final AutoLightControlConfig configLight) {
        kotlin.jvm.internal.j.h(configLight, "configLight");
        AutoLightControlConfig autoLightControlConfig = this.mAutoLightControlConfig;
        final AutoLightControlConfig autoLightControlConfigCopy = autoLightControlConfig != null ? autoLightControlConfig.copy((FrameMetricsAggregator.EVERY_DURATION & 1) != 0 ? autoLightControlConfig.enable : false, (FrameMetricsAggregator.EVERY_DURATION & 2) != 0 ? autoLightControlConfig.presetBrightness : null, (FrameMetricsAggregator.EVERY_DURATION & 4) != 0 ? autoLightControlConfig.customBrightness : 0, (FrameMetricsAggregator.EVERY_DURATION & 8) != 0 ? autoLightControlConfig.type : null, (FrameMetricsAggregator.EVERY_DURATION & 16) != 0 ? autoLightControlConfig.periodType : null, (FrameMetricsAggregator.EVERY_DURATION & 32) != 0 ? autoLightControlConfig.startType : 0, (FrameMetricsAggregator.EVERY_DURATION & 64) != 0 ? autoLightControlConfig.endType : 0, (FrameMetricsAggregator.EVERY_DURATION & 128) != 0 ? autoLightControlConfig.customTime : null, (FrameMetricsAggregator.EVERY_DURATION & 256) != 0 ? autoLightControlConfig.daysOfWeek : 0) : null;
        q qVarB = B("set_auto_light_control_config", configLight, Boolean.class);
        final AutoLightControlProxyImpl$setAutoLightControlConfig$1 autoLightControlProxyImpl$setAutoLightControlConfig$1 = new AutoLightControlProxyImpl$setAutoLightControlConfig$1(this, configLight);
        q qVarQ0 = qVarB.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return AutoLightControlProxyImpl.T(autoLightControlProxyImpl$setAutoLightControlConfig$1, obj);
            }
        });
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.AutoLightControlProxyImpl$setAutoLightControlConfig$2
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
                this.this$0.R(configLight);
            }
        };
        q qVarH = qVarQ0.H(new df0.g() { // from class: com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.h
            @Override // df0.g
            public final void accept(Object obj) {
                AutoLightControlProxyImpl.U(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.AutoLightControlProxyImpl$setAutoLightControlConfig$3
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
                AutoLightControlConfig autoLightControlConfig2 = autoLightControlConfigCopy;
                if (autoLightControlConfig2 != null) {
                    this.R(autoLightControlConfig2);
                }
            }
        };
        ze0.a aVarB0 = qVarH.E(new df0.g() { // from class: com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.i
            @Override // df0.g
            public final void accept(Object obj) {
                AutoLightControlProxyImpl.V(lVar2, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "override fun setAutoLigh…  .ignoreElements()\n    }");
        return aVarB0;
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.a
    public LiveData<AutoLightControlCapability> j() {
        return this.mAutoLightControlCapabilityLiveData;
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.a
    public LiveData<AutoLightControlConfig> q() {
        return this.mAutoLightControlConfigLiveData;
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.a
    public LiveData<BrightnessBean> u() {
        return this.mSurroundingBrightnessLiveData;
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.a
    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public q<BrightnessBean> mo98b() {
        q qVarB = B("get_surrounding_brightness", null, BrightnessBean.class);
        final AutoLightControlProxyImpl$getSurroundingBrightness$1 autoLightControlProxyImpl$getSurroundingBrightness$1 = new AutoLightControlProxyImpl$getSurroundingBrightness$1(this);
        q qVarQ0 = qVarB.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.e
            @Override // df0.l
            public final Object apply(Object obj) {
                return AutoLightControlProxyImpl.P(autoLightControlProxyImpl$getSurroundingBrightness$1, obj);
            }
        });
        final yf0.l<BrightnessBean, pf0.j> lVar = new yf0.l<BrightnessBean, pf0.j>() { // from class: com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.AutoLightControlProxyImpl$getSurroundingBrightness$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BrightnessBean brightnessBean) {
                invoke2(brightnessBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BrightnessBean it) {
                AutoLightControlProxyImpl autoLightControlProxyImpl = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                autoLightControlProxyImpl.S(it);
            }
        };
        q<BrightnessBean> qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.f
            @Override // df0.g
            public final void accept(Object obj) {
                AutoLightControlProxyImpl.Q(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "override fun getSurround…ingBrightness(it) }\n    }");
        return qVarG;
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.a
    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public q<AutoLightControlConfig> mo99e() {
        q qVarB = B("get_auto_light_control_config", null, AutoLightControlConfig.class);
        final AutoLightControlProxyImpl$getAutoLightControlConfig$1 autoLightControlProxyImpl$getAutoLightControlConfig$1 = new AutoLightControlProxyImpl$getAutoLightControlConfig$1(this);
        q qVarQ0 = qVarB.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return AutoLightControlProxyImpl.N(autoLightControlProxyImpl$getAutoLightControlConfig$1, obj);
            }
        });
        final yf0.l<AutoLightControlConfig, pf0.j> lVar = new yf0.l<AutoLightControlConfig, pf0.j>() { // from class: com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.AutoLightControlProxyImpl$getAutoLightControlConfig$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(AutoLightControlConfig autoLightControlConfig) {
                invoke2(autoLightControlConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AutoLightControlConfig it) {
                AutoLightControlProxyImpl autoLightControlProxyImpl = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                autoLightControlProxyImpl.R(it);
            }
        };
        q<AutoLightControlConfig> qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.d
            @Override // df0.g
            public final void accept(Object obj) {
                AutoLightControlProxyImpl.O(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "override fun getAutoLigh… { postConfig(it) }\n    }");
        return qVarG;
    }
}

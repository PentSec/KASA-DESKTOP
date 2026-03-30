package com.tplink.iot.devices.wifiswitch.viewmodel;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.z;
import com.tplink.libtapoiotapi.repository.base.IoTCommonFeatureRepository;
import com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.params.CalibrateBrightnessParams;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.params.TestDimmerCalibrationParams;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.result.OnOffGraduallyInfoResult;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DelayActionInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.switches.DimmerActionBean;
import com.tplink.libtpnetwork.enumerate.EnumSwitchAvatarType;
import com.tplinkra.iot.events.EventConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;
import yf0.l;

/* JADX INFO: compiled from: WiFiSwitchSettingsViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0094\u0001\u001a\u00030\u0093\u0001\u0012\b\u0010\u0096\u0001\u001a\u00030\u0095\u0001¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nH\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\u0006\u0010\u0010\u001a\u00020\u000fJ\u0010\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J\u000e\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014J\u000e\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0017J\u0006\u0010\u0019\u001a\u00020\u000fJ\u000e\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u001aJ\u0006\u0010\u001c\u001a\u00020\u000fJ\u0012\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u001d0\nJ\u0014\u0010 \u001a\u00020\u00042\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u001dJ\u000e\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020\bJ\u0006\u0010#\u001a\u00020\u0004J\u000e\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\bJ\u000e\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&J\u000e\u0010*\u001a\u00020\u00042\u0006\u0010)\u001a\u00020&R\u001b\u00100\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001b\u00104\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b2\u00103R\u0014\u00107\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u00109R\u0016\u0010=\u001a\u0004\u0018\u00010;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010<R\u001f\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010>0\n8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001f\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010D0\n8\u0006¢\u0006\f\n\u0004\bE\u0010@\u001a\u0004\bF\u0010BR\u001f\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\n8\u0006¢\u0006\f\n\u0004\bH\u0010@\u001a\u0004\bI\u0010BR\u001f\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\n8\u0006¢\u0006\f\n\u0004\b6\u0010@\u001a\u0004\bK\u0010BR\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020N0M8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u001d\u0010V\u001a\b\u0012\u0004\u0012\u00020\b0\n8\u0006¢\u0006\f\n\u0004\bT\u0010@\u001a\u0004\bU\u0010BR\u001f\u0010Y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\n8\u0006¢\u0006\f\n\u0004\bW\u0010@\u001a\u0004\bX\u0010BR\u001f\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110M8\u0006¢\u0006\f\n\u0004\bZ\u0010P\u001a\u0004\b[\u0010RR\"\u0010a\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020&\u0018\u00010^0]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R%\u0010d\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020&\u0018\u00010^0\n8\u0006¢\u0006\f\n\u0004\bb\u0010@\u001a\u0004\bc\u0010BR\u0017\u0010f\u001a\u00020&8\u0006¢\u0006\f\n\u0004\be\u00106\u001a\u0004\bf\u0010gR\u0017\u0010m\u001a\u00020h8\u0006¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR\u0017\u0010s\u001a\u00020n8\u0006¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010rR\u0017\u0010v\u001a\u00020n8\u0006¢\u0006\f\n\u0004\bt\u0010p\u001a\u0004\bu\u0010rR\u0017\u0010y\u001a\u00020n8\u0006¢\u0006\f\n\u0004\bw\u0010p\u001a\u0004\bx\u0010rR\u0017\u0010|\u001a\u00020n8\u0006¢\u0006\f\n\u0004\bz\u0010p\u001a\u0004\b{\u0010rR\u0017\u0010\u007f\u001a\u00020n8\u0006¢\u0006\f\n\u0004\b}\u0010p\u001a\u0004\b~\u0010rR\u0019\u0010\u0081\u0001\u001a\u00020n8\u0006¢\u0006\r\n\u0005\b\u0080\u0001\u0010p\u001a\u0004\bT\u0010rR\u001a\u0010\u0084\u0001\u001a\u00020n8\u0006¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010p\u001a\u0005\b\u0083\u0001\u0010rR\u001a\u0010\u0087\u0001\u001a\u00020n8\u0006¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010p\u001a\u0005\b\u0086\u0001\u0010rR\u001a\u0010\u0089\u0001\u001a\u00020n8\u0006¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010p\u001a\u0005\b\u0089\u0001\u0010rR\u001a\u0010\u008b\u0001\u001a\u00020n8\u0006¢\u0006\u000e\n\u0005\b\u008a\u0001\u0010p\u001a\u0005\b\u008b\u0001\u0010rR\u001a\u0010\u008d\u0001\u001a\u00020n8\u0006¢\u0006\u000e\n\u0005\b\u008c\u0001\u0010p\u001a\u0005\b\u008d\u0001\u0010rR\u001a\u0010\u008f\u0001\u001a\u00020n8\u0006¢\u0006\u000e\n\u0005\b\u008e\u0001\u0010p\u001a\u0005\b\u008f\u0001\u0010rR\u001a\u0010\u0092\u0001\u001a\u00020n8\u0006¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010p\u001a\u0005\b\u0091\u0001\u0010r¨\u0006\u0099\u0001"}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "Lcom/tplink/iot/devicecommon/viewmodel/IoTSettingsBaseViewModel;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "Lpf0/j;", "n0", "F0", "M0", "", "L", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;", "Q", "P", "O", "Lze0/a;", "K0", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/switches/DimmerActionBean;", "info", "h1", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/params/TestDimmerCalibrationParams;", "params", "n1", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/params/CalibrateBrightnessParams;", "f1", "C0", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/result/OnOffGraduallyInfoResult;", "k1", "Q0", "", "B0", "brightnessList", "e1", "minutes", "I0", "T0", "interval", "l1", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "m1", "on", "g1", "Lcom/tplink/libtapoiotapi/repository/parent/WiFiSwitchRepository;", "I", "Lbg0/d;", "P0", "()Lcom/tplink/libtapoiotapi/repository/parent/WiFiSwitchRepository;", "mSwitchRepository", "Lcom/tplink/libtapoiotapi/repository/base/IoTCommonFeatureRepository;", "N0", "()Lcom/tplink/libtapoiotapi/repository/base/IoTCommonFeatureRepository;", "mFeatureRepository", "M", "Z", "isSupportDeviceLocalTime", "Lcom/tplink/libtapoiotnetwork/bean/common/LocalIoTBaseDevice;", "Lcom/tplink/libtapoiotnetwork/bean/common/LocalIoTBaseDevice;", "localIoTBaseDevice", "", "Ljava/lang/String;", "deviceRegion", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/IoTWiFiSwitchDevice;", ExifInterface.LONGITUDE_WEST, "Landroidx/lifecycle/LiveData;", "H0", "()Landroidx/lifecycle/LiveData;", "deviceInfoLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionInfoBean;", "X", "G0", "delayOffInfoLiveData", "Y", "D0", "calibrateBrightnessParamsLiveData", "R0", "onOffGraduallyInfoResult", "Landroidx/lifecycle/MediatorLiveData;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/LedInfoBean;", "p0", "Landroidx/lifecycle/MediatorLiveData;", "O0", "()Landroidx/lifecycle/MediatorLiveData;", "mLedInfoLiveData", "b1", "S0", "sleepModeIntervalLiveData", "i1", "L0", "dimmerCustomActionLiveData", "p1", "U0", "tempDimmerActionLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "v1", "Landroidx/lifecycle/MutableLiveData;", "mDimmerActionInfoSetEvent", "x1", "J0", "dimmerActionInfoSetEvent", "y1", "isSupportAuto", "()Z", "Lcom/tplink/iot/devicefeature/defaultstates/a;", "M1", "Lcom/tplink/iot/devicefeature/defaultstates/a;", "E0", "()Lcom/tplink/iot/devicefeature/defaultstates/a;", "defaultStatesTextHelper", "Landroidx/databinding/ObservableBoolean;", "V1", "Landroidx/databinding/ObservableBoolean;", "V0", "()Landroidx/databinding/ObservableBoolean;", "isSupportBrightness", "b2", "d1", "isSupportPreset", "i2", "W0", "isSupportDefaultState", "p2", "c1", "isSupportOnOffGradually", "v2", "a1", "isSupportLedControl", "x2", "isSupportLedControlV3", "y2", "Y0", "isSupportDimmerCalibration", "V2", "X0", "isSupportDelayAction", "p3", "isSupportFanControl", "v3", "isSupportAutoOff", "m4", "isSupportAutoOffV2", "n4", "isSupportSmartSwitch", "o4", "Z0", "isSupportDimmerCustomAction", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchSettingsViewModel extends IoTSettingsBaseViewModel {

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f41997p4 = {m.h(new PropertyReference1Impl(WiFiSwitchSettingsViewModel.class, "mSwitchRepository", "getMSwitchRepository()Lcom/tplink/libtapoiotapi/repository/parent/WiFiSwitchRepository;", 0)), m.h(new PropertyReference1Impl(WiFiSwitchSettingsViewModel.class, "mFeatureRepository", "getMFeatureRepository()Lcom/tplink/libtapoiotapi/repository/base/IoTCommonFeatureRepository;", 0))};

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final bg0.d mSwitchRepository;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final bg0.d mFeatureRepository;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final boolean isSupportDeviceLocalTime;

    /* JADX INFO: renamed from: M1, reason: from kotlin metadata */
    private final com.tplink.iot.devicefeature.defaultstates.a defaultStatesTextHelper;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private LocalIoTBaseDevice localIoTBaseDevice;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final String deviceRegion;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    private final ObservableBoolean isSupportBrightness;

    /* JADX INFO: renamed from: V2, reason: from kotlin metadata */
    private final ObservableBoolean isSupportDelayAction;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final LiveData<IoTWiFiSwitchDevice> deviceInfoLiveData;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final LiveData<DelayActionInfoBean> delayOffInfoLiveData;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final LiveData<CalibrateBrightnessParams> calibrateBrightnessParamsLiveData;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final LiveData<OnOffGraduallyInfoResult> onOffGraduallyInfoResult;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Integer> sleepModeIntervalLiveData;

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportPreset;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<DimmerActionBean> dimmerCustomActionLiveData;

    /* JADX INFO: renamed from: i2, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportDefaultState;

    /* JADX INFO: renamed from: m4, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportAutoOffV2;

    /* JADX INFO: renamed from: n4, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportSmartSwitch;

    /* JADX INFO: renamed from: o4, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportDimmerCustomAction;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<LedInfoBean> mLedInfoLiveData;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<DimmerActionBean> tempDimmerActionLiveData;

    /* JADX INFO: renamed from: p2, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportOnOffGradually;

    /* JADX INFO: renamed from: p3, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportFanControl;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> mDimmerActionInfoSetEvent;

    /* JADX INFO: renamed from: v2, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportLedControl;

    /* JADX INFO: renamed from: v3, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportAutoOff;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p20.a<Boolean>> dimmerActionInfoSetEvent;

    /* JADX INFO: renamed from: x2, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportLedControlV3;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private final boolean isSupportAuto;

    /* JADX INFO: renamed from: y2, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportDimmerCalibration;

    /* JADX INFO: compiled from: WiFiSwitchSettingsViewModel.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel$a", "Lcom/tplink/iot/devicefeature/defaultstates/a;", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements com.tplink.iot.devicefeature.defaultstates.a {
        a() {
        }

        @Override // com.tplink.iot.devicefeature.defaultstates.a
        public boolean a() {
            return WiFiSwitchSettingsViewModel.this.getIsSupportBrightness().get();
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements bg0.d<Object, WiFiSwitchRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final WiFiSwitchRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public b(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, WiFiSwitchRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public WiFiSwitchRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel$c", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements bg0.d<Object, IoTCommonFeatureRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final IoTCommonFeatureRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.base.IoTCommonFeatureRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public c(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, IoTCommonFeatureRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public IoTCommonFeatureRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WiFiSwitchSettingsViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mSwitchRepository = new b(iotDeviceContext);
        this.mFeatureRepository = new c(iotDeviceContext);
        this.isSupportDeviceLocalTime = iotDeviceContext.getIoTDevice().isSupportDeviceLocalTime();
        LocalIoTBaseDevice localIoTDevice = iotDeviceContext.getIoTDevice().getLocalIoTDevice();
        this.localIoTBaseDevice = localIoTDevice;
        this.deviceRegion = localIoTDevice != null ? localIoTDevice.getRegion() : null;
        LiveData<IoTWiFiSwitchDevice> map = Transformations.map(P0().getDeviceInfoLiveData(), new Function() { // from class: com.tplink.iot.devices.wifiswitch.viewmodel.f
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return WiFiSwitchSettingsViewModel.A0((LocalIoTBaseDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(mSwitchRepository.de…iFiSwitchDevice\n        }");
        this.deviceInfoLiveData = map;
        this.delayOffInfoLiveData = P0().a();
        this.calibrateBrightnessParamsLiveData = P0().X2();
        this.onOffGraduallyInfoResult = P0().u3();
        MediatorLiveData<LedInfoBean> mediatorLiveData = new MediatorLiveData<>();
        this.mLedInfoLiveData = mediatorLiveData;
        this.sleepModeIntervalLiveData = P0().x3();
        this.dimmerCustomActionLiveData = P0().l3();
        MediatorLiveData<DimmerActionBean> mediatorLiveData2 = new MediatorLiveData<>();
        this.tempDimmerActionLiveData = mediatorLiveData2;
        MutableLiveData<p20.a<Boolean>> mutableLiveData = new MutableLiveData<>();
        this.mDimmerActionInfoSetEvent = mutableLiveData;
        this.dimmerActionInfoSetEvent = mutableLiveData;
        this.isSupportAuto = iotDeviceContext.getIoTDevice().isSupportIoTComponent(EnumIoTComponent.AUTO_OFF);
        LiveData<LedInfoBean> liveDataO0 = N0().O0();
        final l<LedInfoBean, pf0.j> lVar = new l<LedInfoBean, pf0.j>() { // from class: com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(LedInfoBean ledInfoBean) {
                invoke2(ledInfoBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LedInfoBean ledInfoBean) {
                WiFiSwitchSettingsViewModel.this.O0().postValue(ledInfoBean);
            }
        };
        mediatorLiveData.addSource(liveDataO0, new Observer() { // from class: com.tplink.iot.devices.wifiswitch.viewmodel.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WiFiSwitchSettingsViewModel.x0(lVar, obj);
            }
        });
        MutableLiveData<DimmerActionBean> mutableLiveDataL3 = P0().l3();
        final l<DimmerActionBean, pf0.j> lVar2 = new l<DimmerActionBean, pf0.j>() { // from class: com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DimmerActionBean dimmerActionBean) {
                invoke2(dimmerActionBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DimmerActionBean dimmerActionBean) {
                WiFiSwitchSettingsViewModel.this.U0().postValue(dimmerActionBean != null ? DimmerActionBean.copy$default(dimmerActionBean, null, null, null, null, 15, null) : null);
            }
        };
        mediatorLiveData2.addSource(mutableLiveDataL3, new Observer() { // from class: com.tplink.iot.devices.wifiswitch.viewmodel.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WiFiSwitchSettingsViewModel.y0(lVar2, obj);
            }
        });
        this.defaultStatesTextHelper = new a();
        this.isSupportBrightness = new ObservableBoolean(false);
        this.isSupportPreset = new ObservableBoolean(false);
        this.isSupportDefaultState = new ObservableBoolean(false);
        this.isSupportOnOffGradually = new ObservableBoolean(false);
        this.isSupportLedControl = new ObservableBoolean(false);
        this.isSupportLedControlV3 = new ObservableBoolean(false);
        this.isSupportDimmerCalibration = new ObservableBoolean(false);
        this.isSupportDelayAction = new ObservableBoolean(false);
        this.isSupportFanControl = new ObservableBoolean(false);
        this.isSupportAutoOff = new ObservableBoolean(false);
        this.isSupportAutoOffV2 = new ObservableBoolean(false);
        this.isSupportSmartSwitch = new ObservableBoolean(false);
        this.isSupportDimmerCustomAction = new ObservableBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IoTWiFiSwitchDevice A0(LocalIoTBaseDevice localIoTBaseDevice) {
        if (localIoTBaseDevice instanceof IoTWiFiSwitchDevice) {
            return (IoTWiFiSwitchDevice) localIoTBaseDevice;
        }
        return null;
    }

    private final IoTCommonFeatureRepository N0() {
        return (IoTCommonFeatureRepository) this.mFeatureRepository.getValue(this, f41997p4[1]);
    }

    private final WiFiSwitchRepository P0() {
        return (WiFiSwitchRepository) this.mSwitchRepository.getValue(this, f41997p4[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i1(WiFiSwitchSettingsViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mDimmerActionInfoSetEvent.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j1(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x0(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y0(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final LiveData<List<Integer>> B0() {
        return P0().Q2();
    }

    public final ze0.a C0() {
        return P0().U2();
    }

    public final LiveData<CalibrateBrightnessParams> D0() {
        return this.calibrateBrightnessParamsLiveData;
    }

    /* JADX INFO: renamed from: E0, reason: from getter */
    public final com.tplink.iot.devicefeature.defaultstates.a getDefaultStatesTextHelper() {
        return this.defaultStatesTextHelper;
    }

    public final void F0() {
        if (this.isSupportDelayAction.get()) {
            P0().j().L0();
        }
    }

    public final LiveData<DelayActionInfoBean> G0() {
        return this.delayOffInfoLiveData;
    }

    public final LiveData<IoTWiFiSwitchDevice> H0() {
        return this.deviceInfoLiveData;
    }

    public final int I0(int minutes) {
        return z.c(minutes, this.isSupportDeviceLocalTime, this.deviceRegion);
    }

    public final LiveData<p20.a<Boolean>> J0() {
        return this.dimmerActionInfoSetEvent;
    }

    public final ze0.a K0() {
        return P0().i3();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public int L(BaseALIoTDevice baseALIoTDevice) {
        if (com.tplink.libbaseui.base.core.m.i()) {
            return pr.a.d(EnumSwitchAvatarType.INSTANCE.a(baseALIoTDevice != null ? baseALIoTDevice.getDeviceIcon() : null), baseALIoTDevice != null ? baseALIoTDevice.getDeviceModel() : null);
        }
        return pr.a.e(EnumSwitchAvatarType.INSTANCE.a(baseALIoTDevice != null ? baseALIoTDevice.getDeviceIcon() : null), baseALIoTDevice != null ? baseALIoTDevice.getDeviceModel() : null);
    }

    public final LiveData<DimmerActionBean> L0() {
        return this.dimmerCustomActionLiveData;
    }

    public final void M0() {
        N0().M0().L0();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void O() {
        P0().getDeviceRunningInfoWithRealTimeInfo().L0();
    }

    public final MediatorLiveData<LedInfoBean> O0() {
        return this.mLedInfoLiveData;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void P() {
        P0().getFirmwareLatestInfo().L0();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public LiveData<ThingFirmware> Q() {
        LiveData<ThingFirmware> firmwareLatestInfoData = P0().getFirmwareLatestInfoData();
        kotlin.jvm.internal.j.g(firmwareLatestInfoData, "mSwitchRepository.firmwareLatestInfoData");
        return firmwareLatestInfoData;
    }

    public final ze0.a Q0() {
        return P0().r3();
    }

    public final LiveData<OnOffGraduallyInfoResult> R0() {
        return this.onOffGraduallyInfoResult;
    }

    public final LiveData<Integer> S0() {
        return this.sleepModeIntervalLiveData;
    }

    public final void T0() {
        P0().m3().C();
    }

    public final MediatorLiveData<DimmerActionBean> U0() {
        return this.tempDimmerActionLiveData;
    }

    /* JADX INFO: renamed from: V0, reason: from getter */
    public final ObservableBoolean getIsSupportBrightness() {
        return this.isSupportBrightness;
    }

    /* JADX INFO: renamed from: W0, reason: from getter */
    public final ObservableBoolean getIsSupportDefaultState() {
        return this.isSupportDefaultState;
    }

    /* JADX INFO: renamed from: X0, reason: from getter */
    public final ObservableBoolean getIsSupportDelayAction() {
        return this.isSupportDelayAction;
    }

    /* JADX INFO: renamed from: Y0, reason: from getter */
    public final ObservableBoolean getIsSupportDimmerCalibration() {
        return this.isSupportDimmerCalibration;
    }

    /* JADX INFO: renamed from: Z0, reason: from getter */
    public final ObservableBoolean getIsSupportDimmerCustomAction() {
        return this.isSupportDimmerCustomAction;
    }

    /* JADX INFO: renamed from: a1, reason: from getter */
    public final ObservableBoolean getIsSupportLedControl() {
        return this.isSupportLedControl;
    }

    /* JADX INFO: renamed from: b1, reason: from getter */
    public final ObservableBoolean getIsSupportLedControlV3() {
        return this.isSupportLedControlV3;
    }

    /* JADX INFO: renamed from: c1, reason: from getter */
    public final ObservableBoolean getIsSupportOnOffGradually() {
        return this.isSupportOnOffGradually;
    }

    /* JADX INFO: renamed from: d1, reason: from getter */
    public final ObservableBoolean getIsSupportPreset() {
        return this.isSupportPreset;
    }

    public final void e1(List<Integer> brightnessList) {
        kotlin.jvm.internal.j.h(brightnessList, "brightnessList");
        WiFiSwitchRepository.G3(P0(), brightnessList, false, 2, null);
    }

    public final ze0.a f1(CalibrateBrightnessParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        return P0().K3(params);
    }

    public final void g1(boolean z11) {
        P0().P3(z11).C();
    }

    public final void h1(DimmerActionBean dimmerActionBean) {
        if (dimmerActionBean != null) {
            ze0.a aVarL = P0().T3(dimmerActionBean).l(new df0.a() { // from class: com.tplink.iot.devices.wifiswitch.viewmodel.i
                @Override // df0.a
                public final void run() {
                    WiFiSwitchSettingsViewModel.i1(this.f42025a);
                }
            });
            final l<Throwable, pf0.j> lVar = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel$setDimmerCustomActionInfo$2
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
                    this.this$0.mDimmerActionInfoSetEvent.postValue(new p20.a(Boolean.FALSE));
                }
            };
            aVarL.m(new df0.g() { // from class: com.tplink.iot.devices.wifiswitch.viewmodel.j
                @Override // df0.g
                public final void accept(Object obj) {
                    WiFiSwitchSettingsViewModel.j1(lVar, obj);
                }
            }).C();
        }
    }

    public final ze0.a k1(OnOffGraduallyInfoResult params) {
        kotlin.jvm.internal.j.h(params, "params");
        return P0().i4(params);
    }

    public final void l1(int i11) {
        P0().Y3(i11).C();
    }

    public final void m1(boolean z11) {
        P0().R3(z11).C();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void n0(BaseALIoTDevice baseALIoTDevice) {
        kotlin.jvm.internal.j.h(baseALIoTDevice, "baseALIoTDevice");
        ObservableBoolean observableBoolean = this.isSupportBrightness;
        EnumIoTComponent enumIoTComponent = EnumIoTComponent.BRIGHTNESS;
        observableBoolean.set(so.b.a(baseALIoTDevice, enumIoTComponent));
        this.isSupportPreset.set(so.b.a(baseALIoTDevice, EnumIoTComponent.PRESET));
        this.isSupportDefaultState.set(so.b.a(baseALIoTDevice, EnumIoTComponent.DEFAULT_STATES));
        this.isSupportOnOffGradually.set(so.b.a(baseALIoTDevice, enumIoTComponent));
        ObservableBoolean observableBoolean2 = this.isSupportLedControl;
        EnumIoTComponent enumIoTComponent2 = EnumIoTComponent.LED;
        observableBoolean2.set(so.b.a(baseALIoTDevice, enumIoTComponent2));
        this.isSupportLedControlV3.set(so.a.a(baseALIoTDevice.getDeviceIdMD5(), enumIoTComponent2) == 3);
        this.isSupportDimmerCalibration.set(so.b.a(baseALIoTDevice, EnumIoTComponent.DIMMER_CALIBRATION));
        this.isSupportDelayAction.set(so.b.a(baseALIoTDevice, EnumIoTComponent.DELAY_ACTION));
        this.isSupportFanControl.set(so.b.a(baseALIoTDevice, EnumIoTComponent.FAN_CONTROL));
        ObservableBoolean observableBoolean3 = this.isSupportAutoOff;
        EnumIoTComponent enumIoTComponent3 = EnumIoTComponent.AUTO_OFF;
        observableBoolean3.set(so.b.a(baseALIoTDevice, enumIoTComponent3));
        this.isSupportAutoOffV2.set(so.a.a(baseALIoTDevice.getDeviceIdMD5(), enumIoTComponent3) >= 2);
        this.isSupportSmartSwitch.set(so.b.a(baseALIoTDevice, EnumIoTComponent.SMART_SWITCH));
        this.isSupportDimmerCustomAction.set(so.b.a(baseALIoTDevice, EnumIoTComponent.DIMMER_CUSTOM_ACTION));
    }

    public final ze0.a n1(TestDimmerCalibrationParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        return P0().m4(params);
    }
}

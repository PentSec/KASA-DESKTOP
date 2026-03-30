package com.tplink.libtapoiotapi.repository.parent;

import androidx.arch.core.util.Function;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.cloud.bean.thing.result.ControlledDeviceResult;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapoiotapi.repository.IoTComponentProxyRepository;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesStateBean;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.params.CalibrateBrightnessParams;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.params.TestDimmerCalibrationParams;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.params.WiFiSwitchDeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.result.OnOffGraduallyInfoResult;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.result.WiFiSwitchDeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.BrightnessPresetsBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffConfig;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DelayActionInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DelayActionInfoBeanV1;
import com.tplink.libtpnetwork.IoTNetwork.bean.switches.DimmerActionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.switches.SleepModeBean;
import com.tplinkra.iot.device.AbstractDevice;
import com.tplinkra.iot.events.EventConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: WiFiSwitchRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\b\u0010\u0095\u0001\u001a\u00030\u0094\u0001¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\u0005H\u0002J\b\u0010\u000b\u001a\u00020\u0005H\u0002J\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\fJ\u000e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0003J\u0006\u0010\u0012\u001a\u00020\u0003J\u0006\u0010\u0013\u001a\u00020\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0014J\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0003J\u000e\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019J\u000e\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001cJ\u0006\u0010\u001e\u001a\u00020\u0010J\u000e\u0010 \u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001fJ\u0006\u0010!\u001a\u00020\u0010J\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"J\u001e\u0010(\u001a\u00020\u00052\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00140%2\b\b\u0002\u0010'\u001a\u00020\u0003J\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00030)J\u0010\u0010-\u001a\u00020\u00102\b\u0010,\u001a\u0004\u0018\u00010+J\u000e\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\"H\u0016J\u0010\u00101\u001a\u00020\u00102\u0006\u00100\u001a\u00020.H\u0016J\u000e\u00103\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u0014J\u000e\u00105\u001a\u00020\u00102\u0006\u00104\u001a\u00020\u0003J\u0006\u00106\u001a\u00020\u0010J\u000e\u00108\u001a\u00020\u00102\u0006\u00107\u001a\u00020\u0014J\u0006\u00109\u001a\u00020\u0010J\u000e\u0010;\u001a\u00020\u00102\u0006\u00100\u001a\u00020:J6\u0010B\u001a\b\u0012\u0004\u0012\u00028\u00000\"\"\b\b\u0000\u0010=*\u00020<2\f\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000>2\u0006\u0010@\u001a\u00020\u00032\u0006\u0010A\u001a\u00020\u0003H\u0014J&\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000\"\"\b\b\u0000\u0010=*\u00020C2\f\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000>H\u0014J\u000f\u0010E\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\bE\u0010FJ\f\u0010H\u001a\b\u0012\u0004\u0012\u00020G0\"J\u0006\u0010I\u001a\u00020\u0010J\u000e\u0010K\u001a\u00020\u00102\u0006\u0010J\u001a\u00020\u0003J\u0012\u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0%0\"J\u000e\u0010O\u001a\u00020\u00102\u0006\u0010N\u001a\u00020\u0003J\u001e\u0010Q\u001a\u00020\u00102\u000e\u0010P\u001a\n\u0012\u0004\u0012\u00020L\u0018\u00010%2\u0006\u0010N\u001a\u00020\u0003J\u0006\u0010R\u001a\u00020\u0010J\u0006\u0010S\u001a\u00020\u0005J\u000e\u0010T\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0003R\u0014\u0010W\u001a\u00020L8\u0002X\u0082D¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010Y\u001a\u00020L8\u0002X\u0082D¢\u0006\u0006\n\u0004\bX\u0010VR\u001c\u0010]\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u001f\u0010a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\f8\u0006¢\u0006\f\n\u0004\b1\u0010^\u001a\u0004\b_\u0010`R\u001c\u0010c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010\\R\u001f\u0010f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\f8\u0006¢\u0006\f\n\u0004\bd\u0010^\u001a\u0004\be\u0010`R\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020#0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010\\R\u001d\u0010k\u001a\b\u0012\u0004\u0012\u00020#0\f8\u0006¢\u0006\f\n\u0004\bi\u0010^\u001a\u0004\bj\u0010`R#\u0010n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140%0\f8\u0006¢\u0006\f\n\u0004\bl\u0010^\u001a\u0004\bm\u0010`R\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00030)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010oR\u001c\u0010r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010\\R\"\u0010t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bs\u0010^\u001a\u0004\bU\u0010`R\u001a\u0010v\u001a\b\u0012\u0004\u0012\u00020\u00140Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010\\R\u001d\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00140\f8\u0006¢\u0006\f\n\u0004\bw\u0010^\u001a\u0004\bx\u0010`R\u001c\u0010{\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010\\R\u0019\u0010\u0081\u0001\u001a\u00020|8\u0006¢\u0006\r\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R\u001d\u0010\u0087\u0001\u001a\u00030\u0082\u00018\u0006¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\"\u0010\u0089\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0%0Z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010\\R!\u0010\u008c\u0001\u001a\n\u0012\u0004\u0012\u00020L\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001c\u0010\u008f\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:0Z8F¢\u0006\b\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001e\u0010\u0091\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0090\u00010\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bd\u0010`R\u001f\u0010\u0093\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0%0\f8F¢\u0006\u0007\u001a\u0005\b\u0092\u0001\u0010`¨\u0006\u0098\u0001"}, d2 = {"Lcom/tplink/libtapoiotapi/repository/parent/WiFiSwitchRepository;", "Lcom/tplink/libtapoiotapi/repository/parent/AbstractThingRepository;", "Le80/a;", "", "A3", "Lpf0/j;", "O2", "Lcom/tplink/libtapoiotapi/iotcomponent/autooff/a;", "L2", "J2", "K2", "C3", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/IoTWiFiSwitchDevice;", "f3", "deviceOn", "Lze0/a;", "P3", "y3", "z3", "", DefaultStatesBean.KEY_BRIGHTNESS, "D3", "isDataRollback", "E3", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/params/TestDimmerCalibrationParams;", "params", "m4", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/params/CalibrateBrightnessParams;", "K3", "U2", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/result/OnOffGraduallyInfoResult;", "i4", "r3", "Lze0/q;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/bulb/BrightnessPresetsBean;", "R2", "", "brightnessList", "fromDetailPage", "F3", "Lcom/tplink/libcloud/utils/SingleLiveEvent;", "w3", "Lcom/tplink/libtapoiotnetwork/bean/bulb/DefaultStatesBean;", "defaultStates", "M3", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionInfoBean;", "j", "info", "d", FirebaseAnalytics.Param.LEVEL, "X3", "fanSleepMode", "c4", "m3", "interval", "Y3", "i3", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/switches/DimmerActionBean;", "T3", "Lcom/tplink/libtapoiotnetwork/bean/common/result/DeviceRunningInfoResult;", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/lang/Class;", "tClass", "isGetRealTimeInfo", "isLoadSubDevice", "getDeviceRunningInfo", "Lcom/tplink/libtapoiotnetwork/bean/common/LocalIoTBaseDevice;", AbstractDevice.getDeviceInfo, "N2", "()Ljava/lang/Integer;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoOffConfig;", "M2", "F2", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "R3", "", "Z2", "workStatus", "e4", "deviceIds", "d4", "p3", "B3", "S3", "a", "Ljava/lang/String;", "TAG", "b", "DEVICE_CONTROLLED_DEVICE_ID_LIST", "Landroidx/lifecycle/MutableLiveData;", "c", "Landroidx/lifecycle/MutableLiveData;", "mCalibrateBrightnessParamsLiveData", "Landroidx/lifecycle/LiveData;", "X2", "()Landroidx/lifecycle/LiveData;", "calibrateBrightnessParamsLiveData", "e", "mOnOffGraduallyInfoResult", "f", "u3", "onOffGraduallyInfoResult", "g", "mPresetsLiveData", "h", "v3", "presetsLiveData", "i", "Q2", "brightnessPresetLiveData", "Lcom/tplink/libcloud/utils/SingleLiveEvent;", "mSavePresetListLiveData", "k", "mDelayOffInfoLiveData", "l", "delayOffInfoLiveData", "m", "mSleepModeIntervalInfoLiveData", "n", "x3", "sleepModeIntervalLiveData", "o", "mDimmerCustomActionInfoLivedata", "Lcom/tplink/libtapoiotapi/repository/IoTComponentProxyRepository;", "p", "Lcom/tplink/libtapoiotapi/repository/IoTComponentProxyRepository;", "getMComponentProxyRepository", "()Lcom/tplink/libtapoiotapi/repository/IoTComponentProxyRepository;", "mComponentProxyRepository", "Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", "q", "Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", "getMThingCloudRepository", "()Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", "mThingCloudRepository", "r", "mControlledDeviceResultLiveData", "s", "Ljava/util/List;", "preControlledDeviceResult", "l3", "()Landroidx/lifecycle/MutableLiveData;", "dimmerCustomActionInfoLivedata", "Lcom/tplink/iot/cloud/bean/thing/common/FirmwareDownloadState;", "subgCheckedFwDownloadStateLiveData", "Y2", "controlledDeviceResultLiveData", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "<init>", "(Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchRepository extends AbstractThingRepository implements e80.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String TAG;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String DEVICE_CONTROLLED_DEVICE_ID_LIST;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<CalibrateBrightnessParams> mCalibrateBrightnessParamsLiveData;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final LiveData<CalibrateBrightnessParams> calibrateBrightnessParamsLiveData;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<OnOffGraduallyInfoResult> mOnOffGraduallyInfoResult;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final LiveData<OnOffGraduallyInfoResult> onOffGraduallyInfoResult;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<BrightnessPresetsBean> mPresetsLiveData;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final LiveData<BrightnessPresetsBean> presetsLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<Integer>> brightnessPresetLiveData;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<Boolean> mSavePresetListLiveData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<DelayActionInfoBean> mDelayOffInfoLiveData;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final LiveData<DelayActionInfoBean> delayOffInfoLiveData;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> mSleepModeIntervalInfoLiveData;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Integer> sleepModeIntervalLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<DimmerActionBean> mDimmerCustomActionInfoLivedata;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final IoTComponentProxyRepository mComponentProxyRepository;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final ThingCloudRepository mThingCloudRepository;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<String>> mControlledDeviceResultLiveData;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private List<String> preControlledDeviceResult;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WiFiSwitchRepository(ThingContext thingContext) {
        super(thingContext, IoTWiFiSwitchDevice.class, WiFiSwitchDeviceRunningInfoResult.class);
        kotlin.jvm.internal.j.h(thingContext, "thingContext");
        this.TAG = "WiFiSwitchRepository";
        this.DEVICE_CONTROLLED_DEVICE_ID_LIST = "DEVICE_CONTROLLED_DEVICE_ID_LIST";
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
        this.mSavePresetListLiveData = new SingleLiveEvent<>();
        MutableLiveData<DelayActionInfoBean> mutableLiveData4 = new MutableLiveData<>();
        this.mDelayOffInfoLiveData = mutableLiveData4;
        this.delayOffInfoLiveData = mutableLiveData4;
        MutableLiveData<Integer> mutableLiveData5 = new MutableLiveData<>();
        this.mSleepModeIntervalInfoLiveData = mutableLiveData5;
        this.sleepModeIntervalLiveData = mutableLiveData5;
        this.mDimmerCustomActionInfoLivedata = new MutableLiveData<>();
        this.mComponentProxyRepository = d30.b.d(thingContext);
        p7.a aVarA = s7.b.c(thingContext.getAccountContext()).a(ThingCloudRepository.class);
        kotlin.jvm.internal.j.g(aVarA, "of(thingContext.accountC…udRepository::class.java)");
        this.mThingCloudRepository = (ThingCloudRepository) aVarA;
        MutableLiveData<List<String>> mutableLiveData6 = new MutableLiveData<>();
        this.mControlledDeviceResultLiveData = mutableLiveData6;
        B3();
        this.preControlledDeviceResult = mutableLiveData6.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean A3() {
        return c30.a.a((ThingContext) this.mThingContext);
    }

    private final void C3() throws Throwable {
        List<String> value = Y2().getValue();
        if (value == null) {
            return;
        }
        String strH = ac0.a.h(((ThingContext) this.mThingContext).getAccountContext().e().getCloudUserName() + '_' + ((ThingContext) this.mThingContext).getDeviceId());
        kotlin.jvm.internal.j.g(strH, "getMD5String(\"${mThingCo…mThingContext.deviceId}\")");
        String str = this.DEVICE_CONTROLLED_DEVICE_ID_LIST;
        w10.d.m(strH, value, str, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static /* synthetic */ void G3(WiFiSwitchRepository wiFiSwitchRepository, List list, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        wiFiSwitchRepository.F3(list, z11);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I2(WiFiSwitchRepository this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.isHttpTMPAvailable()) {
            this$0.getDeviceRunningInfo().L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I3(WiFiSwitchRepository this$0, BrightnessPresetsBean.PresetBean presetBean, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(presetBean, "$presetBean");
        BrightnessPresetsBean value = this$0.mPresetsLiveData.getValue();
        if (value == null) {
            return;
        }
        value.setSet(true);
        value.setPresets(presetBean);
        this$0.mPresetsLiveData.postValue(value);
        if (z11) {
            this$0.mSavePresetListLiveData.postValue(Boolean.TRUE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void J2() {
        /*
            r7 = this;
            com.tplink.libtapoiotapi.iotcomponent.autooff.a r0 = r7.L2()
            com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffConfig r1 = r0.getMAutoOffConfig()
            if (r1 == 0) goto L19
            com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffConfig r0 = r0.getMAutoOffConfig()
            kotlin.jvm.internal.j.e(r0)
            boolean r0 = r0.getEnable()
            if (r0 == 0) goto L19
            r0 = 1
            goto L1a
        L19:
            r0 = 0
        L1a:
            if (r0 == 0) goto L5e
            java.lang.Integer r0 = r7.N2()
            if (r0 == 0) goto L5e
            long r1 = java.lang.System.currentTimeMillis()
            int r3 = r0.intValue()
            long r3 = (long) r3
            r5 = 60000(0xea60, double:2.9644E-319)
            long r3 = r3 * r5
            long r1 = r1 + r3
            r3 = 1000(0x3e8, double:4.94E-321)
            long r1 = r1 / r3
            int r1 = (int) r1
            int r0 = r0.intValue()
            int r0 = r0 * 60
            androidx.lifecycle.MutableLiveData<com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice> r2 = r7.mDeviceInfoLiveData
            java.lang.Object r2 = r2.getValue()
            com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice r2 = (com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice) r2
            boolean r3 = r2 instanceof com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice
            if (r3 == 0) goto L5e
            r3 = r2
            com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice r3 = (com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice) r3
            java.lang.String r4 = "on"
            r3.setAutoOffStatus(r4)
            r3.setAutoOffEndTime(r1)
            r3.setAutoOffRemainTime(r0)
            androidx.lifecycle.MutableLiveData<com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice> r0 = r7.mDeviceInfoLiveData
            r0.postValue(r2)
            com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager r0 = r7.mClientManager
            r0.b3()
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository.J2():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void K2() {
        /*
            r3 = this;
            com.tplink.libtapoiotapi.iotcomponent.autooff.a r0 = r3.L2()
            com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffConfig r1 = r0.getMAutoOffConfig()
            if (r1 == 0) goto L19
            com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffConfig r0 = r0.getMAutoOffConfig()
            kotlin.jvm.internal.j.e(r0)
            boolean r0 = r0.getEnable()
            if (r0 == 0) goto L19
            r0 = 1
            goto L1a
        L19:
            r0 = 0
        L1a:
            if (r0 == 0) goto L3a
            androidx.lifecycle.MutableLiveData<com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice> r0 = r3.mDeviceInfoLiveData
            java.lang.Object r0 = r0.getValue()
            com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice r0 = (com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice) r0
            boolean r1 = r0 instanceof com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice
            if (r1 == 0) goto L3a
            r1 = r0
            com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice r1 = (com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice) r1
            java.lang.String r2 = "off"
            r1.setAutoOffStatus(r2)
            androidx.lifecycle.MutableLiveData<com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice> r1 = r3.mDeviceInfoLiveData
            r1.postValue(r0)
            com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager r0 = r3.mClientManager
            r0.b3()
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository.K2():void");
    }

    private final com.tplink.libtapoiotapi.iotcomponent.autooff.a L2() {
        return this.mComponentProxyRepository.t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t L3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t N3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O2() {
        /*
            r4 = this;
            T extends com.tplink.libbasenetwork.base.TPBaseDeviceContext r0 = r4.mThingContext
            com.tplink.libtapoiotnetwork.ThingContext r0 = (com.tplink.libtapoiotnetwork.ThingContext) r0
            com.tplink.libbasenetwork.base.BaseALIoTDevice r0 = r0.getIoTDevice()
            if (r0 == 0) goto L22
            T extends com.tplink.libbasenetwork.base.TPBaseDeviceContext r0 = r4.mThingContext
            com.tplink.libtapoiotnetwork.ThingContext r0 = (com.tplink.libtapoiotnetwork.ThingContext) r0
            com.tplink.libbasenetwork.base.BaseALIoTDevice r0 = r0.getIoTDevice()
            com.tplink.libtapoiotnetwork.common.ALIoTDevice r0 = (com.tplink.libtapoiotnetwork.common.ALIoTDevice) r0
            com.tplink.libbasenetwork.bean.TPDiscoverDevice r0 = r0.getTDPDevice()
            if (r0 == 0) goto L22
            java.lang.String r0 = r4.TAG
            java.lang.String r1 = "getAutoOffRemainTimeFromCloud local passs."
            qb0.a.d(r0, r1)
            return
        L22:
            boolean r0 = r4.z3()
            if (r0 == 0) goto La5
            T extends com.tplink.libbasenetwork.base.TPBaseDeviceContext r0 = r4.mThingContext
            com.tplink.libtapoiotnetwork.ThingContext r0 = (com.tplink.libtapoiotnetwork.ThingContext) r0
            com.tplink.libbasenetwork.base.BaseALIoTDevice r0 = r0.getIoTDevice()
            if (r0 == 0) goto L51
            T extends com.tplink.libbasenetwork.base.TPBaseDeviceContext r0 = r4.mThingContext
            com.tplink.libtapoiotnetwork.ThingContext r0 = (com.tplink.libtapoiotnetwork.ThingContext) r0
            com.tplink.libbasenetwork.base.BaseALIoTDevice r0 = r0.getIoTDevice()
            com.tplink.libtapoiotnetwork.common.ALIoTDevice r0 = (com.tplink.libtapoiotnetwork.common.ALIoTDevice) r0
            com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice r0 = r0.getLocalIoTDevice()
            boolean r1 = r0 instanceof com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice
            if (r1 == 0) goto L51
            com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffStatus$Companion r1 = com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffStatus.INSTANCE
            com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice r0 = (com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice) r0
            java.lang.String r0 = r0.getAutoOffStatus()
            boolean r0 = r1.isOn(r0)
            goto L52
        L51:
            r0 = 0
        L52:
            java.lang.String r1 = r4.TAG
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "getAutoOffRemainTimeFromCloud isAutoOffStatusOn: "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            qb0.a.d(r1, r2)
            if (r0 == 0) goto La5
            java.lang.String r0 = r4.TAG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "getAutoOffRemainTimeFromCloud component proxy: "
            r1.append(r2)
            com.tplink.libtapoiotapi.iotcomponent.autooff.a r2 = r4.L2()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            qb0.a.d(r0, r1)
            com.tplink.libtapoiotapi.iotcomponent.autooff.a r0 = r4.L2()
            ze0.q r0 = r0.r()
            ze0.w r1 = jf0.a.c()
            ze0.q r0 = r0.R0(r1)
            com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository$getAutoOffRemainTimeFromCloudIfNeeded$1 r1 = new com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository$getAutoOffRemainTimeFromCloudIfNeeded$1
            r1.<init>()
            com.tplink.libtapoiotapi.repository.parent.s9 r2 = new com.tplink.libtapoiotapi.repository.parent.s9
            r2.<init>()
            ze0.q r0 = r0.G(r2)
            r0.L0()
        La5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository.O2():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O3(WiFiSwitchRepository this$0, DelayActionInfoBean info) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(info, "$info");
        this$0.mDelayOffInfoLiveData.postValue(info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q3(boolean z11, WiFiSwitchRepository this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (!z11) {
            if (this$0.y3()) {
                this$0.K2();
            }
        } else if (this$0.y3() && this$0.isHttpTMPAvailable()) {
            this$0.J2();
            this$0.getDeviceRunningInfo().L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BrightnessPresetsBean S2(com.google.gson.h jsonElement) {
        kotlin.jvm.internal.j.h(jsonElement, "jsonElement");
        return (BrightnessPresetsBean) xc0.b.a(jsonElement, BrightnessPresetsBean.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t U3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t V2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V3(WiFiSwitchRepository this$0, DimmerActionBean info) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(info, "$info");
        this$0.mDimmerCustomActionInfoLivedata.postValue(info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t Z3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List a3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (List) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b3(WiFiSwitchRepository this$0) throws Throwable {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.C3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t c3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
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
    public static final ze0.t f4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IoTWiFiSwitchDevice g3(LocalIoTBaseDevice localIoTBaseDevice) {
        if (localIoTBaseDevice instanceof IoTWiFiSwitchDevice) {
            return (IoTWiFiSwitchDevice) localIoTBaseDevice;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e g4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t h4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t j3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t k4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t n3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t n4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t s3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void B3() {
        List<String> arrayList;
        String strH = ac0.a.h(((ThingContext) this.mThingContext).getAccountContext().e().getCloudUserName() + '_' + ((ThingContext) this.mThingContext).getDeviceId());
        kotlin.jvm.internal.j.g(strH, "getMD5String(\"${mThingCo…mThingContext.deviceId}\")");
        try {
            String str = this.DEVICE_CONTROLLED_DEVICE_ID_LIST;
            arrayList = w10.d.e(strH, str, str, String.class);
        } catch (Exception unused) {
            arrayList = new ArrayList<>();
        }
        if (arrayList == null || !(!arrayList.isEmpty())) {
            return;
        }
        this.mControlledDeviceResultLiveData.postValue(arrayList);
    }

    public final ze0.a D3(int brightness) {
        WiFiSwitchDeviceInfoParams wiFiSwitchDeviceInfoParams = new WiFiSwitchDeviceInfoParams();
        wiFiSwitchDeviceInfoParams.setBrightness(Integer.valueOf(brightness));
        wiFiSwitchDeviceInfoParams.setDeviceOn(Boolean.TRUE);
        return setDeviceShadow(wiFiSwitchDeviceInfoParams);
    }

    public final ze0.a E3(int brightness, boolean isDataRollback) {
        WiFiSwitchDeviceInfoParams wiFiSwitchDeviceInfoParams = new WiFiSwitchDeviceInfoParams();
        wiFiSwitchDeviceInfoParams.setBrightness(Integer.valueOf(brightness));
        wiFiSwitchDeviceInfoParams.setDeviceOn(Boolean.TRUE);
        return setDeviceShadow(wiFiSwitchDeviceInfoParams, isDataRollback);
    }

    public final ze0.a F2() {
        String autoOffStatus;
        final int i11;
        final int autoOffRemainTime;
        final LocalIoTBaseDevice value = this.mDeviceInfoLiveData.getValue();
        if (value instanceof IoTWiFiSwitchDevice) {
            IoTWiFiSwitchDevice ioTWiFiSwitchDevice = (IoTWiFiSwitchDevice) value;
            autoOffStatus = ioTWiFiSwitchDevice.getAutoOffStatus();
            int autoOffEndTime = ioTWiFiSwitchDevice.getAutoOffEndTime();
            autoOffRemainTime = ioTWiFiSwitchDevice.getAutoOffRemainTime();
            i11 = autoOffEndTime;
        } else {
            autoOffStatus = null;
            i11 = 0;
            autoOffRemainTime = 0;
        }
        final String str = autoOffStatus;
        ze0.a aVarK = L2().k();
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository$cancelAutoOff$1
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
                LocalIoTBaseDevice localIoTBaseDevice = value;
                if (localIoTBaseDevice instanceof IoTWiFiSwitchDevice) {
                    ((IoTWiFiSwitchDevice) localIoTBaseDevice).setAutoOffStatus("off");
                    ((ThingBaseRepository) this).mDeviceInfoLiveData.postValue(value);
                    ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this).mClientManager.b3();
                }
            }
        };
        ze0.a aVarO = aVarK.o(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.x9
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchRepository.G2(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository$cancelAutoOff$2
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
                LocalIoTBaseDevice localIoTBaseDevice = value;
                if (localIoTBaseDevice instanceof IoTWiFiSwitchDevice) {
                    ((IoTWiFiSwitchDevice) localIoTBaseDevice).setAutoOffStatus(str);
                    ((IoTWiFiSwitchDevice) value).setAutoOffEndTime(i11);
                    ((IoTWiFiSwitchDevice) value).setAutoOffRemainTime(autoOffRemainTime);
                    ((ThingBaseRepository) this).mDeviceInfoLiveData.postValue(value);
                    ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this).mClientManager.b3();
                }
                this.getDeviceRunningInfo().L0();
            }
        };
        ze0.a aVarK2 = aVarO.m(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.y9
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchRepository.H2(lVar2, obj);
            }
        }).k(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.parent.z9
            @Override // df0.a
            public final void run() {
                WiFiSwitchRepository.I2(this.f67947a);
            }
        });
        kotlin.jvm.internal.j.g(aVarK2, "fun cancelAutoOff(): Com…}\n                }\n    }");
        return aVarK2;
    }

    public final void F3(List<Integer> brightnessList, final boolean z11) {
        kotlin.jvm.internal.j.h(brightnessList, "brightnessList");
        final BrightnessPresetsBean.PresetBean presetBean = new BrightnessPresetsBean.PresetBean();
        presetBean.setBrightness(brightnessList);
        ze0.q qVarPostRequest = postRequest("set_preset_rules", presetBean, Boolean.class);
        final yf0.l<Throwable, ze0.t<? extends Boolean>> lVar = new yf0.l<Throwable, ze0.t<? extends Boolean>>() { // from class: com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository$setBrightnessPresets$1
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
                this.this$0.updatePresets(presetBean).C();
                return ze0.q.h0(Boolean.TRUE);
            }
        };
        ze0.q qVarB = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.ba
            @Override // df0.l
            public final Object apply(Object obj) {
                return WiFiSwitchRepository.H3(lVar, obj);
            }
        }).B(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.parent.ma
            @Override // df0.a
            public final void run() {
                WiFiSwitchRepository.I3(this.f67784a, presetBean, z11);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository$setBrightnessPresets$3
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
                if (z11) {
                    this.mSavePresetListLiveData.postValue(Boolean.FALSE);
                }
            }
        };
        qVarB.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.pa
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchRepository.J3(lVar2, obj);
            }
        }).L0();
    }

    public final ze0.a K3(CalibrateBrightnessParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.q qVarPostRequest = postRequest("set_calibrate_brightness", params, Boolean.class);
        final WiFiSwitchRepository$setCalibrateBrightness$1 wiFiSwitchRepository$setCalibrateBrightness$1 = new WiFiSwitchRepository$setCalibrateBrightness$1(this, params);
        ze0.a aVarB0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.w9
            @Override // df0.l
            public final Object apply(Object obj) {
                return WiFiSwitchRepository.L3(wiFiSwitchRepository$setCalibrateBrightness$1, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setCalibrateBrightne…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.q<AutoOffConfig> M2() {
        return L2().v();
    }

    public final ze0.a M3(DefaultStatesBean defaultStates) {
        ze0.a deviceInfo = setDeviceInfo(new WiFiSwitchDeviceInfoParams(defaultStates));
        kotlin.jvm.internal.j.g(deviceInfo, "setDeviceInfo(WiFiSwitch…nfoParams(defaultStates))");
        return deviceInfo;
    }

    public final Integer N2() {
        AutoOffConfig autoOffConfigI = L2().getMAutoOffConfig();
        if (autoOffConfigI != null) {
            return Integer.valueOf(autoOffConfigI.getDelayMin());
        }
        return null;
    }

    public final ze0.a P3(final boolean deviceOn) {
        DefaultStatesStateBean state;
        ALIoTDevice ioTDevice;
        WiFiSwitchDeviceInfoParams wiFiSwitchDeviceInfoParams = new WiFiSwitchDeviceInfoParams(Boolean.valueOf(deviceOn));
        ThingContext thingContext = (ThingContext) this.mThingContext;
        Integer numValueOf = null;
        if (((thingContext == null || (ioTDevice = thingContext.getIoTDevice()) == null) ? null : ioTDevice.getLocalIoTDevice()) instanceof IoTWiFiSwitchDevice) {
            LocalIoTBaseDevice localIoTDevice = ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice();
            kotlin.jvm.internal.j.f(localIoTDevice, "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice");
            IoTWiFiSwitchDevice ioTWiFiSwitchDevice = (IoTWiFiSwitchDevice) localIoTDevice;
            if (deviceOn) {
                DefaultStatesBean defaultStates = ioTWiFiSwitchDevice.getDefaultStates();
                if (defaultStates != null && (state = defaultStates.getState()) != null) {
                    numValueOf = Integer.valueOf(state.getBrightness());
                }
                if (numValueOf != null && ioTWiFiSwitchDevice.isSupportDimmer() && kotlin.jvm.internal.j.c("custom", ioTWiFiSwitchDevice.getDefaultStates().getType())) {
                    wiFiSwitchDeviceInfoParams.setBrightness(numValueOf);
                }
            }
            if (ioTWiFiSwitchDevice.isSupportFan()) {
                wiFiSwitchDeviceInfoParams.setFanSleepModeOn(Boolean.FALSE);
            }
        }
        ze0.a aVarL = setDeviceShadow(wiFiSwitchDeviceInfoParams).l(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.parent.p9
            @Override // df0.a
            public final void run() {
                WiFiSwitchRepository.Q3(deviceOn, this);
            }
        });
        kotlin.jvm.internal.j.g(aVarL, "setDeviceShadow(params)\n…      }\n                }");
        return aVarL;
    }

    public final LiveData<List<Integer>> Q2() {
        return this.brightnessPresetLiveData;
    }

    public final ze0.q<BrightnessPresetsBean> R2() {
        ze0.q<R> qVarI0 = getPresets().i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.n9
            @Override // df0.l
            public final Object apply(Object obj) {
                return WiFiSwitchRepository.S2((com.google.gson.h) obj);
            }
        });
        final yf0.l<BrightnessPresetsBean, pf0.j> lVar = new yf0.l<BrightnessPresetsBean, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository$getBrightnessPresets$2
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
        ze0.q<BrightnessPresetsBean> qVarG = qVarI0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.o9
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchRepository.T2(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getBrightnessPresets…ata.postValue(it) }\n    }");
        return qVarG;
    }

    public final ze0.a R3(boolean enabled) {
        WiFiSwitchDeviceInfoParams wiFiSwitchDeviceInfoParams = new WiFiSwitchDeviceInfoParams();
        wiFiSwitchDeviceInfoParams.setSmartSwitchState(Boolean.valueOf(enabled));
        ze0.a deviceShadow = setDeviceShadow(wiFiSwitchDeviceInfoParams);
        kotlin.jvm.internal.j.g(deviceShadow, "setDeviceShadow(params)");
        return deviceShadow;
    }

    public final void S3(boolean z11) {
        postDeviceInfoData(new WiFiSwitchDeviceInfoParams(Boolean.valueOf(z11)));
    }

    public final ze0.a T3(final DimmerActionBean info) {
        kotlin.jvm.internal.j.h(info, "info");
        final DimmerActionBean value = this.mDimmerCustomActionInfoLivedata.getValue();
        ze0.q qVarPostRequest = postRequest("set_dimmer_custom_action_info", info, Boolean.class);
        final WiFiSwitchRepository$setDimmerCustomActionInfo$1 wiFiSwitchRepository$setDimmerCustomActionInfo$1 = new WiFiSwitchRepository$setDimmerCustomActionInfo$1(this, info);
        ze0.q qVarB = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.t9
            @Override // df0.l
            public final Object apply(Object obj) {
                return WiFiSwitchRepository.U3(wiFiSwitchRepository$setDimmerCustomActionInfo$1, obj);
            }
        }).B(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.parent.u9
            @Override // df0.a
            public final void run() {
                WiFiSwitchRepository.V3(this.f67884a, info);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository$setDimmerCustomActionInfo$3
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
                this.this$0.mDimmerCustomActionInfoLivedata.postValue(value);
            }
        };
        ze0.a aVarB0 = qVarB.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.v9
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchRepository.W3(lVar, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setDimmerCustomActio…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.a U2() {
        ze0.q qVarPostRequest = postRequest("get_calibrate_brightness", CalibrateBrightnessParams.class);
        final WiFiSwitchRepository$getCalibrateBrightness$1 wiFiSwitchRepository$getCalibrateBrightness$1 = new WiFiSwitchRepository$getCalibrateBrightness$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.ha
            @Override // df0.l
            public final Object apply(Object obj) {
                return WiFiSwitchRepository.V2(wiFiSwitchRepository$getCalibrateBrightness$1, obj);
            }
        });
        final yf0.l<CalibrateBrightnessParams, pf0.j> lVar = new yf0.l<CalibrateBrightnessParams, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository$getCalibrateBrightness$2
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
        ze0.a aVarB0 = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.ia
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchRepository.W2(lVar, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun getCalibrateBrightne…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final LiveData<CalibrateBrightnessParams> X2() {
        return this.calibrateBrightnessParamsLiveData;
    }

    public final ze0.a X3(int level) {
        WiFiSwitchDeviceInfoParams wiFiSwitchDeviceInfoParams = new WiFiSwitchDeviceInfoParams();
        wiFiSwitchDeviceInfoParams.setFanSpeedLevel(Integer.valueOf(level));
        wiFiSwitchDeviceInfoParams.setDeviceOn(Boolean.TRUE);
        wiFiSwitchDeviceInfoParams.setFanSleepModeOn(Boolean.FALSE);
        ze0.a deviceShadow = setDeviceShadow(wiFiSwitchDeviceInfoParams, true);
        kotlin.jvm.internal.j.g(deviceShadow, "setDeviceShadow(params, true)");
        return deviceShadow;
    }

    public final LiveData<List<String>> Y2() {
        return this.mControlledDeviceResultLiveData;
    }

    public final ze0.a Y3(final int interval) {
        final Integer value = this.mSleepModeIntervalInfoLiveData.getValue();
        ze0.q qVarPostRequest = postRequest("set_sleep_mode_interval", new SleepModeBean(interval), Boolean.class);
        final WiFiSwitchRepository$setFanSleepModeInterval$1 wiFiSwitchRepository$setFanSleepModeInterval$1 = new WiFiSwitchRepository$setFanSleepModeInterval$1(this, interval);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.sa
            @Override // df0.l
            public final Object apply(Object obj) {
                return WiFiSwitchRepository.Z3(wiFiSwitchRepository$setFanSleepModeInterval$1, obj);
            }
        });
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository$setFanSleepModeInterval$2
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
                this.this$0.mSleepModeIntervalInfoLiveData.postValue(Integer.valueOf(interval));
            }
        };
        ze0.q qVarH = qVarQ0.H(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.ta
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchRepository.a4(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository$setFanSleepModeInterval$3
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
                this.this$0.mSleepModeIntervalInfoLiveData.postValue(value);
            }
        };
        ze0.a aVarB0 = qVarH.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.ua
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchRepository.b4(lVar2, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setFanSleepModeInter… .ignoreElements()\n\n    }");
        return aVarB0;
    }

    public final ze0.q<List<String>> Z2() {
        ze0.q<ControlledDeviceResult> qVarW = this.mThingCloudRepository.W(((ThingContext) this.mThingContext).getThingName());
        final yf0.l<ControlledDeviceResult, List<? extends String>> lVar = new yf0.l<ControlledDeviceResult, List<? extends String>>() { // from class: com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository$getControlledDeviceStatus$1
            {
                super(1);
            }

            @Override // yf0.l
            public final List<String> invoke(ControlledDeviceResult controlledDeviceStatus) {
                kotlin.jvm.internal.j.h(controlledDeviceStatus, "controlledDeviceStatus");
                List<String> thingNameList = controlledDeviceStatus.getThingNameList();
                if (thingNameList == null) {
                    thingNameList = kotlin.collections.r.i();
                }
                this.this$0.mControlledDeviceResultLiveData.postValue(thingNameList);
                return thingNameList;
            }
        };
        ze0.q<List<String>> qVarB = qVarW.i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.i9
            @Override // df0.l
            public final Object apply(Object obj) {
                return WiFiSwitchRepository.a3(lVar, obj);
            }
        }).o0(bf0.a.a()).B(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.parent.j9
            @Override // df0.a
            public final void run() throws Throwable {
                WiFiSwitchRepository.b3(this.f67736a);
            }
        });
        kotlin.jvm.internal.j.g(qVarB, "fun getControlledDeviceS…                }\n\n\n    }");
        return qVarB;
    }

    @Override // e80.a
    public LiveData<DelayActionInfoBean> a() {
        return this.delayOffInfoLiveData;
    }

    public final ze0.a c4(boolean fanSleepMode) {
        WiFiSwitchDeviceInfoParams wiFiSwitchDeviceInfoParams = new WiFiSwitchDeviceInfoParams();
        wiFiSwitchDeviceInfoParams.setFanSleepModeOn(Boolean.valueOf(fanSleepMode));
        wiFiSwitchDeviceInfoParams.setDeviceOn(Boolean.TRUE);
        ze0.a deviceShadow = setDeviceShadow(wiFiSwitchDeviceInfoParams, true);
        kotlin.jvm.internal.j.g(deviceShadow, "setDeviceShadow(params, true)");
        return deviceShadow;
    }

    @Override // e80.a
    public ze0.a d(final DelayActionInfoBean info) {
        kotlin.jvm.internal.j.h(info, "info");
        DelayActionInfoBeanV1 delayActionInfoBeanV1 = new DelayActionInfoBeanV1(info.getState(), info.getEnabled(), info.getTime());
        ze0.q qVarPostRequest = postRequest("set_delay_action_info", A3() ? info : delayActionInfoBeanV1, Boolean.class);
        final WiFiSwitchRepository$setDelayOffInfo$1 wiFiSwitchRepository$setDelayOffInfo$1 = new WiFiSwitchRepository$setDelayOffInfo$1(this, info, delayActionInfoBeanV1);
        ze0.a aVarL = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.aa
            @Override // df0.l
            public final Object apply(Object obj) {
                return WiFiSwitchRepository.N3(wiFiSwitchRepository$setDelayOffInfo$1, obj);
            }
        }).b0().l(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.parent.ca
            @Override // df0.a
            public final void run() {
                WiFiSwitchRepository.O3(this.f67640a, info);
            }
        });
        kotlin.jvm.internal.j.g(aVarL, "override fun setDelayOff…info)\n            }\n    }");
        return aVarL;
    }

    public final ze0.a d4(List<String> deviceIds, final boolean workStatus) {
        ze0.q qVarA0 = ze0.q.a0(deviceIds);
        final yf0.l<String, ze0.t<? extends String>> lVar = new yf0.l<String, ze0.t<? extends String>>() { // from class: com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository$setGroupDeviceOnOff$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends String> invoke(String deviceId) {
                kotlin.jvm.internal.j.h(deviceId, "deviceId");
                BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(deviceId));
                if (baseALIoTDeviceW0 == null || !baseALIoTDeviceW0.isOnline()) {
                    return ze0.q.h0(deviceId);
                }
                return (baseALIoTDeviceW0 instanceof ALKasaDevice ? k80.a.f80692a.P(baseALIoTDeviceW0, workStatus) : k80.a.f80693b.P(baseALIoTDeviceW0, workStatus)).d(ze0.q.h0("")).t0(deviceId);
            }
        };
        ze0.a aVarB0 = qVarA0.P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.ga
            @Override // df0.l
            public final Object apply(Object obj) {
                return WiFiSwitchRepository.h4(lVar, obj);
            }
        }).i1().q().b0();
        kotlin.jvm.internal.j.g(aVarB0, "workStatus: Boolean): Co…        .ignoreElements()");
        return aVarB0;
    }

    public final ze0.a e4(final boolean workStatus) {
        ze0.q qVarH0 = ze0.q.h0(this.mControlledDeviceResultLiveData);
        final yf0.l<MutableLiveData<List<? extends String>>, ze0.t<? extends List<? extends String>>> lVar = new yf0.l<MutableLiveData<List<? extends String>>, ze0.t<? extends List<? extends String>>>() { // from class: com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository$setGroupDeviceOnOff$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ ze0.t<? extends List<? extends String>> invoke(MutableLiveData<List<? extends String>> mutableLiveData) {
                return invoke2((MutableLiveData<List<String>>) mutableLiveData);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final ze0.t<? extends List<String>> invoke2(MutableLiveData<List<String>> controlledDeviceResultLiveData) {
                kotlin.jvm.internal.j.h(controlledDeviceResultLiveData, "controlledDeviceResultLiveData");
                if (controlledDeviceResultLiveData.getValue() == null) {
                    return this.this$0.Z2();
                }
                this.this$0.preControlledDeviceResult = controlledDeviceResultLiveData.getValue();
                ze0.q qVarH02 = ze0.q.h0(controlledDeviceResultLiveData.getValue());
                kotlin.jvm.internal.j.g(qVarH02, "{\n                      …ue)\n                    }");
                return qVarH02;
            }
        };
        ze0.q qVarP = qVarH0.P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.g9
            @Override // df0.l
            public final Object apply(Object obj) {
                return WiFiSwitchRepository.f4(lVar, obj);
            }
        });
        final yf0.l<List<? extends String>, ze0.e> lVar2 = new yf0.l<List<? extends String>, ze0.e>() { // from class: com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository$setGroupDeviceOnOff$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ ze0.e invoke(List<? extends String> list) {
                return invoke2((List<String>) list);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final ze0.e invoke2(List<String> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.d4(it, workStatus);
            }
        };
        ze0.a aVarT = qVarP.T(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.h9
            @Override // df0.l
            public final Object apply(Object obj) {
                return WiFiSwitchRepository.g4(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarT, "fun setGroupDeviceOnOff(…\n                }\n\n    }");
        return aVarT;
    }

    @Override // e80.a
    public LiveData<FirmwareDownloadState> f() {
        return new MutableLiveData();
    }

    public final LiveData<IoTWiFiSwitchDevice> f3() {
        LiveData<IoTWiFiSwitchDevice> map = Transformations.map(super.getDeviceInfoLiveData(), new Function() { // from class: com.tplink.libtapoiotapi.repository.parent.oa
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return WiFiSwitchRepository.g3((LocalIoTBaseDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(\n            super.g…    } else null\n        }");
        return map;
    }

    @Override // com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository
    protected <T extends LocalIoTBaseDevice> ze0.q<T> getDeviceInfo(Class<T> tClass) {
        kotlin.jvm.internal.j.h(tClass, "tClass");
        ze0.q<T> deviceInfo = super.getDeviceInfo(tClass);
        final yf0.l<T, pf0.j> lVar = new yf0.l<T, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository.getDeviceInfo.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Object obj) {
                invoke((LocalIoTBaseDevice) obj);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void invoke(LocalIoTBaseDevice result) {
                kotlin.jvm.internal.j.h(result, "result");
                WiFiSwitchRepository.this.O2();
            }
        };
        ze0.q<T> qVarG = deviceInfo.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.k9
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchRepository.e3(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "override fun <T : LocalI…omCloudIfNeeded() }\n    }");
        return qVarG;
    }

    @Override // com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository
    protected <T extends DeviceRunningInfoResult> ze0.q<T> getDeviceRunningInfo(Class<T> tClass, boolean isGetRealTimeInfo, boolean isLoadSubDevice) {
        kotlin.jvm.internal.j.h(tClass, "tClass");
        ze0.q<T> deviceRunningInfo = super.getDeviceRunningInfo(tClass, isGetRealTimeInfo, isLoadSubDevice);
        final yf0.l<T, pf0.j> lVar = new yf0.l<T, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository.getDeviceRunningInfo.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Object obj) {
                invoke((DeviceRunningInfoResult) obj);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void invoke(DeviceRunningInfoResult result) {
                kotlin.jvm.internal.j.h(result, "result");
                WiFiSwitchRepository.this.O2();
            }
        };
        ze0.q<T> qVarG = deviceRunningInfo.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.r9
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchRepository.h3(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "override fun <T : Device…omCloudIfNeeded() }\n    }");
        return qVarG;
    }

    public final ze0.a i3() {
        ze0.q qVarPostRequest = postRequest("get_dimmer_custom_action_info", DimmerActionBean.class);
        final WiFiSwitchRepository$getDimmerCustomActionInfo$1 wiFiSwitchRepository$getDimmerCustomActionInfo$1 = new WiFiSwitchRepository$getDimmerCustomActionInfo$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.ka
            @Override // df0.l
            public final Object apply(Object obj) {
                return WiFiSwitchRepository.j3(wiFiSwitchRepository$getDimmerCustomActionInfo$1, obj);
            }
        });
        final yf0.l<DimmerActionBean, pf0.j> lVar = new yf0.l<DimmerActionBean, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository$getDimmerCustomActionInfo$2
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
                this.this$0.mDimmerCustomActionInfoLivedata.postValue(dimmerActionBean);
            }
        };
        ze0.a aVarB0 = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.la
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchRepository.k3(lVar, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun getDimmerCustomActio…  .ignoreElements()\n    }");
        return aVarB0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
    public final ze0.a i4(OnOffGraduallyInfoResult params) {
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
        final WiFiSwitchRepository$setOnOffGraduallyInfo$1 wiFiSwitchRepository$setOnOffGraduallyInfo$1 = new WiFiSwitchRepository$setOnOffGraduallyInfo$1(this, params);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.da
            @Override // df0.l
            public final Object apply(Object obj) {
                return WiFiSwitchRepository.k4(wiFiSwitchRepository$setOnOffGraduallyInfo$1, obj);
            }
        });
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository$setOnOffGraduallyInfo$2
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
        ze0.q qVarH = qVarQ0.H(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.ea
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchRepository.l4(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository$setOnOffGraduallyInfo$3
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
        ze0.a aVarB0 = qVarH.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.fa
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchRepository.j4(lVar2, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setOnOffGraduallyInf…  .ignoreElements()\n    }");
        return aVarB0;
    }

    @Override // e80.a
    public ze0.q<DelayActionInfoBean> j() {
        ze0.q qVarPostRequest = postRequest("get_delay_action_info", DelayActionInfoBean.class);
        final WiFiSwitchRepository$getDelayOffInfo$1 wiFiSwitchRepository$getDelayOffInfo$1 = new WiFiSwitchRepository$getDelayOffInfo$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.qa
            @Override // df0.l
            public final Object apply(Object obj) {
                return WiFiSwitchRepository.c3(wiFiSwitchRepository$getDelayOffInfo$1, obj);
            }
        });
        final yf0.l<DelayActionInfoBean, pf0.j> lVar = new yf0.l<DelayActionInfoBean, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository$getDelayOffInfo$2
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
        ze0.q<DelayActionInfoBean> qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.ra
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchRepository.d3(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "override fun getDelayOff…e(it)\n            }\n    }");
        return qVarG;
    }

    public final MutableLiveData<DimmerActionBean> l3() {
        return this.mDimmerCustomActionInfoLivedata;
    }

    public final ze0.a m3() {
        ze0.q qVarPostRequest = postRequest("get_sleep_mode_interval", SleepModeBean.class);
        final WiFiSwitchRepository$getFanSleepModeInterval$1 wiFiSwitchRepository$getFanSleepModeInterval$1 = new WiFiSwitchRepository$getFanSleepModeInterval$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.l9
            @Override // df0.l
            public final Object apply(Object obj) {
                return WiFiSwitchRepository.n3(wiFiSwitchRepository$getFanSleepModeInterval$1, obj);
            }
        });
        final yf0.l<SleepModeBean, pf0.j> lVar = new yf0.l<SleepModeBean, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository$getFanSleepModeInterval$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SleepModeBean sleepModeBean) {
                invoke2(sleepModeBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SleepModeBean sleepModeBean) {
                this.this$0.mSleepModeIntervalInfoLiveData.postValue(Integer.valueOf(sleepModeBean.getInterval()));
            }
        };
        ze0.a aVarB0 = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.m9
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchRepository.o3(lVar, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun getFanSleepModeInter…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.a m4(TestDimmerCalibrationParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.q qVarPostRequest = postRequest("test_dimmer_calibration", params, Boolean.class);
        final WiFiSwitchRepository$testDimmerCalibration$1 wiFiSwitchRepository$testDimmerCalibration$1 = new WiFiSwitchRepository$testDimmerCalibration$1(this, params);
        ze0.a aVarB0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.na
            @Override // df0.l
            public final Object apply(Object obj) {
                return WiFiSwitchRepository.n4(wiFiSwitchRepository$testDimmerCalibration$1, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun testDimmerCalibratio…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.a p3() {
        if (Y2().getValue() == null) {
            ze0.a aVarE = ze0.a.e();
            kotlin.jvm.internal.j.g(aVarE, "complete()");
            return aVarE;
        }
        ze0.q qVarA0 = ze0.q.a0(Y2().getValue());
        final WiFiSwitchRepository$getGroupDeviceState$1 wiFiSwitchRepository$getGroupDeviceState$1 = new yf0.l<String, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository$getGroupDeviceState$1
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(str));
                if (baseALIoTDeviceW0 instanceof ALKasaDevice) {
                    k80.a.f80692a.a0(baseALIoTDeviceW0);
                } else {
                    k80.a.f80693b.a0(baseALIoTDeviceW0);
                }
            }
        };
        ze0.a aVarB0 = qVarA0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.ja
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchRepository.q3(wiFiSwitchRepository$getGroupDeviceState$1, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fromIterable(controlledD…        .ignoreElements()");
        return aVarB0;
    }

    public final ze0.a r3() {
        ze0.q qVarPostRequest = postRequest("get_on_off_gradually_info", OnOffGraduallyInfoResult.class);
        final WiFiSwitchRepository$getOnOffGraduallyInfo$1 wiFiSwitchRepository$getOnOffGraduallyInfo$1 = new WiFiSwitchRepository$getOnOffGraduallyInfo$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.f9
            @Override // df0.l
            public final Object apply(Object obj) {
                return WiFiSwitchRepository.s3(wiFiSwitchRepository$getOnOffGraduallyInfo$1, obj);
            }
        });
        final yf0.l<OnOffGraduallyInfoResult, pf0.j> lVar = new yf0.l<OnOffGraduallyInfoResult, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository$getOnOffGraduallyInfo$2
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
        ze0.a aVarB0 = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.q9
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchRepository.t3(lVar, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun getOnOffGraduallyInf…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final LiveData<OnOffGraduallyInfoResult> u3() {
        return this.onOffGraduallyInfoResult;
    }

    public final LiveData<BrightnessPresetsBean> v3() {
        return this.presetsLiveData;
    }

    public final SingleLiveEvent<Boolean> w3() {
        return this.mSavePresetListLiveData;
    }

    public final LiveData<Integer> x3() {
        return this.sleepModeIntervalLiveData;
    }

    public final boolean y3() {
        ALIoTDevice ioTDevice = ((ThingContext) this.mThingContext).getIoTDevice();
        if (ioTDevice != null) {
            return ioTDevice.isSupportIoTComponent(EnumIoTComponent.AUTO_OFF);
        }
        return false;
    }

    public final boolean z3() {
        return com.tplink.libtapoiotapi.iotcomponent.autooff.b.d((ThingContext) this.mThingContext);
    }
}

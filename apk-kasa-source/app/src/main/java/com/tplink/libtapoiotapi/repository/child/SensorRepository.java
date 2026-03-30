package com.tplink.libtapoiotapi.repository.child;

import android.text.TextUtils;
import androidx.arch.core.util.Function;
import androidx.core.app.NotificationManagerCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.google.gson.Gson;
import com.tplink.iot.cloud.bean.smart.common.SmartPeriodSetting;
import com.tplink.iot.cloud.bean.smart.common.SmartTimeSetting;
import com.tplink.iot.cloud.bean.thing.common.MsgPushSetting;
import com.tplink.iot.cloud.bean.thing.common.ThingMsgPushSettings;
import com.tplink.iot.cloud.bean.thing.params.ThingHistoryDataReportParams;
import com.tplink.iot.cloud.bean.thing.params.ThingServiceParams;
import com.tplink.iot.cloud.bean.thing.result.ThingHistoryDataReportResult;
import com.tplink.iot.cloud.bean.thing.result.ThingHistoryDataResult;
import com.tplink.libiotcloud.bean.common.result.ThingServiceExecResult;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.child.SensorRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.bean.sub.params.SubDeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.sub.result.SubDeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtapoiotnetwork.enumerate.EnumWaterLeakStatus;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.ComfortHumidityConfigParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.ComfortTempConfigParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.SensitivityInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.SensorPlayAlarmParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.THSReportMode;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.SensorAlarmConfig;
import com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryData;
import com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryDataDayBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryDataMonthYearBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryDataResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSLocalHistoryData;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.params.TemperatureUnitParams;
import com.tplink.libtpnetwork.IoTNetwork.repository.TCMessagePushRepository;
import com.tplink.libtpnetwork.enumerate.EnumTHSReportMode;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.TimeZone;
import kotlin.Metadata;

/* JADX INFO: compiled from: SensorRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u0094\u00012\u00020\u0001:\u0002\u0095\u0001B\u0013\u0012\b\u0010\u0091\u0001\u001a\u00030\u0090\u0001¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0018\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bH\u0002J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bH\u0002J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000eH\u0002J<\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u00172\u001a\u0010\u0018\u001a\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015j\n\u0012\u0004\u0012\u00020\u0016\u0018\u0001`\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000bJ\u000e\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fJ\u000e\u0010%\u001a\u00020!2\u0006\u0010$\u001a\u00020#J\u0006\u0010&\u001a\u00020\u0005J\u000e\u0010(\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u001fJ\u0016\u0010*\u001a\u00020!2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u0002J\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u000bJ\u000e\u0010.\u001a\u00020!2\u0006\u0010-\u001a\u00020+J\u000e\u0010/\u001a\u00020!2\u0006\u0010-\u001a\u00020\tJ\u0006\u00100\u001a\u00020!J\u0006\u00101\u001a\u00020!J\u000e\u00104\u001a\u00020!2\u0006\u00103\u001a\u000202J\u000e\u00106\u001a\u00020!2\u0006\u00103\u001a\u000205J\f\u00107\u001a\b\u0012\u0004\u0012\u0002050\u000bJ\u000e\u00109\u001a\u00020!2\u0006\u00103\u001a\u000208J\f\u0010:\u001a\b\u0012\u0004\u0012\u0002080\u000bJ\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bJ\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00130\u000bJ\u001e\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u000b2\u0006\u00103\u001a\u00020=2\b\b\u0002\u0010>\u001a\u00020\u001fJ\u0018\u0010C\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010\u001a\u001a\u00020\u0019J\u0006\u0010D\u001a\u00020!J\u000e\u0010G\u001a\u00020!2\u0006\u0010F\u001a\u00020EJ\u0006\u0010H\u001a\u00020!J\u000e\u0010I\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u000205R\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\u001f0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020\u001f0N8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020#0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010LR\u001d\u0010X\u001a\b\u0012\u0004\u0012\u00020#0N8\u0006¢\u0006\f\n\u0004\bV\u0010P\u001a\u0004\bW\u0010RR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020+0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010LR\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020+0N8\u0006¢\u0006\f\n\u0004\b[\u0010P\u001a\u0004\b\\\u0010RR\u001a\u0010_\u001a\b\u0012\u0004\u0012\u0002050J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010LR\u001d\u0010b\u001a\b\u0012\u0004\u0012\u0002050N8\u0006¢\u0006\f\n\u0004\b`\u0010P\u001a\u0004\ba\u0010RR\"\u0010e\u001a\u0010\u0012\f\u0012\n c*\u0004\u0018\u000108080J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010LR\u001d\u0010h\u001a\b\u0012\u0004\u0012\u0002080N8\u0006¢\u0006\f\n\u0004\bf\u0010P\u001a\u0004\bg\u0010RR%\u0010l\u001a\u0010\u0012\f\u0012\n c*\u0004\u0018\u00010\u00020\u00020J8\u0006¢\u0006\f\n\u0004\bi\u0010L\u001a\u0004\bj\u0010kR\"\u0010t\u001a\u00020m8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\u0014\u0010x\u001a\u00020u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u001a\u0010z\u001a\b\u0012\u0004\u0012\u00020\u00130J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010LR\u001d\u0010}\u001a\b\u0012\u0004\u0012\u00020\u00130J8\u0006¢\u0006\f\n\u0004\b{\u0010L\u001a\u0004\b|\u0010kR(\u0010\u0085\u0001\u001a\u00020~8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001f\u0010\u0088\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0086\u00010J8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010LR#\u0010\u008b\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0086\u00010J8\u0006¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010L\u001a\u0005\b\u008a\u0001\u0010kR#\u0010\u008f\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u008c\u00010N8\u0006¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010P\u001a\u0005\b\u008e\u0001\u0010R¨\u0006\u0096\u0001"}, d2 = {"Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;", "Lcom/tplink/libtapoiotapi/repository/child/AbstractSubThingRepository;", "Lcom/tplink/iot/cloud/bean/thing/common/MsgPushSetting;", "config", "G4", "", "isCustomSchedule", "Lpf0/j;", "D5", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/SensorPlayAlarmParams;", "playAlarmParams", "Lze0/q;", "Lcom/tplink/libiotcloud/bean/common/result/ThingServiceExecResult;", "A5", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/ths/result/THSLocalHistoryData;", "F4", "X4", "Z4", "localData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/ths/result/THSHistoryDataResult;", "l6", "Ljava/util/ArrayList;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/ths/result/THSHistoryDataDayBean;", "Lkotlin/collections/ArrayList;", "dayData", "", "currentTimestampInMillis", "B5", "I5", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/SensitivityInfoBean;", "q5", "", "sensitivity", "Lze0/a;", "Q5", "", "interval", "J5", "c5", "eventIds", "h5", "msgPushSetting", "j6", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/result/SensorAlarmConfig;", "u5", "alarmParams", "T5", "E5", "c6", "b6", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/params/TemperatureUnitParams;", "params", "X5", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/ComfortTempConfigParams;", "g6", "O4", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/ComfortHumidityConfigParams;", "d6", "J4", "T4", "d5", "Lcom/tplink/iot/cloud/bean/thing/params/ThingHistoryDataReportParams;", "dataType", "Lcom/tplink/iot/cloud/bean/thing/result/ThingHistoryDataReportResult;", "I4", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/ths/result/THSHistoryData;", "data", "C5", "G5", "Lcom/tplink/libtpnetwork/enumerate/EnumTHSReportMode;", "reportMode", "M5", "m5", "z5", "Landroidx/lifecycle/MutableLiveData;", "r", "Landroidx/lifecycle/MutableLiveData;", "mSensitivityLiveData", "Landroidx/lifecycle/LiveData;", "s", "Landroidx/lifecycle/LiveData;", "t5", "()Landroidx/lifecycle/LiveData;", "sensitivityLiveData", "t", "mReportIntervalLiveData", "u", "l5", "reportIntervalLiveData", "v", "mSensorAlarmConfigLiveData", "w", "x5", "sensorAlarmConfigLiveData", "x", "mComfortTempConfigLiveData", "y", "S4", "comfortTempConfigLiveData", "kotlin.jvm.PlatformType", "z", "mComfortHumidityConfigLiveData", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "N4", "comfortHumidityConfigLiveData", "B", "k5", "()Landroidx/lifecycle/MutableLiveData;", "notificationMsgPushSettingLiveData", "Ln7/b;", "C", "Ln7/b;", "getAccountContext", "()Ln7/b;", "setAccountContext", "(Ln7/b;)V", "accountContext", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/TCMessagePushRepository;", "D", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/TCMessagePushRepository;", "mMessagePushRepository", ExifInterface.LONGITUDE_EAST, "mThsHistoryDataLiveData", "F", "y5", "thsHistoryDataLiveData", "Ljava/util/TimeZone;", "G", "Ljava/util/TimeZone;", AbstractSmartDevice.getTimeZone, "()Ljava/util/TimeZone;", AbstractSmartDevice.setTimeZone, "(Ljava/util/TimeZone;)V", "timeZone", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/THSReportMode;", "H", "mReportModeLiveData", "I", "p5", "reportModeLiveData", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "J", "b5", "deviceInfoData", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "<init>", "(Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "K", "a", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SensorRepository extends AbstractSubThingRepository {

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final LiveData<ComfortHumidityConfigParams> comfortHumidityConfigLiveData;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final MutableLiveData<MsgPushSetting> notificationMsgPushSettingLiveData;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private n7.b accountContext;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final TCMessagePushRepository mMessagePushRepository;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final MutableLiveData<THSHistoryDataResult> mThsHistoryDataLiveData;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final MutableLiveData<THSHistoryDataResult> thsHistoryDataLiveData;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private TimeZone timeZone;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final MutableLiveData<THSReportMode> mReportModeLiveData;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final MutableLiveData<THSReportMode> reportModeLiveData;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final LiveData<IoTSubDevice> deviceInfoData;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<String> mSensitivityLiveData;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> sensitivityLiveData;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> mReportIntervalLiveData;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Integer> reportIntervalLiveData;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<SensorAlarmConfig> mSensorAlarmConfigLiveData;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final LiveData<SensorAlarmConfig> sensorAlarmConfigLiveData;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<ComfortTempConfigParams> mComfortTempConfigLiveData;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final LiveData<ComfortTempConfigParams> comfortTempConfigLiveData;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<ComfortHumidityConfigParams> mComfortHumidityConfigLiveData;

    /* JADX INFO: renamed from: com.tplink.libtapoiotapi.repository.child.SensorRepository$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SensorRepository.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\bR\u0014\u0010\r\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtapoiotapi/repository/child/SensorRepository$a;", "", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/ths/result/THSLocalHistoryData;", "dayRecord", "", "a", "", "DEFAULT_REPORT_INTERVAL", "I", "NUMBER_OF_DAY_DATA", "NUMBER_OF_MONTN_DATA", "NUMBER_OF_YEAR_DATA", "", "SENSOR_NOTIFICATION_CUSTOM_CACHE_MAP_KEY", "Ljava/lang/String;", "THS_INVALID_DATA", "<init>", "()V", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {

        /* JADX INFO: renamed from: com.tplink.libtapoiotapi.repository.child.SensorRepository$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SensorRepository.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B+\u0012\"\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0004\b\n\u0010\u000bR3\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/libtapoiotapi/repository/child/SensorRepository$a$a;", "", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "a", "Ljava/util/HashMap;", "()Ljava/util/HashMap;", "map", "<init>", "(Ljava/util/HashMap;)V", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class C0411a {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
            private final HashMap<String, Boolean> map;

            public C0411a(HashMap<String, Boolean> map) {
                kotlin.jvm.internal.j.h(map, "map");
                this.map = map;
            }

            public final HashMap<String, Boolean> a() {
                return this.map;
            }
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final boolean a(THSLocalHistoryData dayRecord) {
            kotlin.jvm.internal.j.h(dayRecord, "dayRecord");
            return dayRecord.getLocalTime() == -1 && kotlin.jvm.internal.j.c(dayRecord.getTempUnit(), "");
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SensorRepository(ThingContext thingContext) {
        TimeZone timeZone;
        super(thingContext, IoTSubDevice.class, SubDeviceRunningInfoResult.class);
        kotlin.jvm.internal.j.h(thingContext, "thingContext");
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        this.mSensitivityLiveData = mutableLiveData;
        this.sensitivityLiveData = mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>();
        this.mReportIntervalLiveData = mutableLiveData2;
        this.reportIntervalLiveData = mutableLiveData2;
        MutableLiveData<SensorAlarmConfig> mutableLiveData3 = new MutableLiveData<>();
        this.mSensorAlarmConfigLiveData = mutableLiveData3;
        this.sensorAlarmConfigLiveData = mutableLiveData3;
        MutableLiveData<ComfortTempConfigParams> mutableLiveData4 = new MutableLiveData<>();
        this.mComfortTempConfigLiveData = mutableLiveData4;
        this.comfortTempConfigLiveData = mutableLiveData4;
        MutableLiveData<ComfortHumidityConfigParams> mutableLiveData5 = new MutableLiveData<>(new ComfortHumidityConfigParams(30, 60, false));
        this.mComfortHumidityConfigLiveData = mutableLiveData5;
        this.comfortHumidityConfigLiveData = mutableLiveData5;
        this.notificationMsgPushSettingLiveData = new MutableLiveData<>(new MsgPushSetting("motion", false, new SmartPeriodSetting("ALWAYS", (byte) 62, new SmartTimeSetting(540, 1080))));
        zp.a aVarG = u10.a.g();
        kotlin.jvm.internal.j.g(aVarG, "getCurrentAccountContext()");
        this.accountContext = aVarG;
        s7.a aVarA = s7.b.a(aVarG, TCMessagePushRepository.class);
        kotlin.jvm.internal.j.g(aVarA, "create(accountContext,\n …shRepository::class.java)");
        this.mMessagePushRepository = (TCMessagePushRepository) aVarA;
        MutableLiveData<THSHistoryDataResult> mutableLiveData6 = new MutableLiveData<>();
        this.mThsHistoryDataLiveData = mutableLiveData6;
        this.thsHistoryDataLiveData = mutableLiveData6;
        TimeZone timeZone2 = TimeZone.getDefault();
        kotlin.jvm.internal.j.g(timeZone2, "getDefault()");
        this.timeZone = timeZone2;
        MutableLiveData<THSReportMode> mutableLiveData7 = new MutableLiveData<>();
        this.mReportModeLiveData = mutableLiveData7;
        this.reportModeLiveData = mutableLiveData7;
        ALIoTDevice ioTDevice = thingContext.getIoTDevice();
        String region = null;
        LocalIoTBaseDevice localIoTDevice = ioTDevice != null ? ioTDevice.getLocalIoTDevice() : null;
        if (TextUtils.isEmpty(localIoTDevice != null ? localIoTDevice.getRegion() : null)) {
            timeZone = TimeZone.getDefault();
            kotlin.jvm.internal.j.g(timeZone, "{\n            TimeZone.getDefault()\n        }");
        } else {
            if (localIoTDevice != null) {
                try {
                    region = localIoTDevice.getRegion();
                } catch (Exception unused) {
                    timeZone = TimeZone.getDefault();
                }
            }
            timeZone = TimeZone.getTimeZone(region);
            kotlin.jvm.internal.j.g(timeZone, "{\n            try {\n    …)\n            }\n        }");
        }
        this.timeZone = timeZone;
        if (localIoTDevice instanceof IoTSubDevice) {
            this.mDeviceInfoLiveData.postValue(localIoTDevice);
        } else {
            this.mDeviceInfoLiveData.postValue(new IoTSubDevice());
        }
        LiveData<IoTSubDevice> map = Transformations.map(this.mDeviceInfoLiveData, new Function() { // from class: com.tplink.libtapoiotapi.repository.child.s3
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return SensorRepository.H4((LocalIoTBaseDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(super.mDeviceInfoLiv…it as? IoTSubDevice\n    }");
        this.deviceInfoData = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ze0.q<ThingServiceExecResult> A5(SensorPlayAlarmParams playAlarmParams) {
        if (playAlarmParams == null) {
            ze0.q<ThingServiceExecResult> qVarL = ze0.q.L(new Throwable("PlayAlarmParams is null"));
            kotlin.jvm.internal.j.g(qVarL, "error(Throwable(\"PlayAlarmParams is null\"))");
            return qVarL;
        }
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.r("volume", playAlarmParams.getVolume());
        ze0.q<ThingServiceExecResult> qVarM = this.mThingCloudRepository.M(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), ((ThingContext) this.mThingContext).getThingGatewayUrlV2(), new ThingServiceParams("ring", jVar));
        kotlin.jvm.internal.j.g(qVarM, "mThingCloudRepository.ex…           serviceParams)");
        return qVarM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final ArrayList<THSHistoryDataDayBean> B5(ArrayList<THSHistoryDataDayBean> dayData, long currentTimestampInMillis) {
        int i11 = 95;
        if (dayData == null) {
            ArrayList<THSHistoryDataDayBean> arrayList = new ArrayList<>();
            Calendar calendar = Calendar.getInstance(this.timeZone);
            calendar.setTimeInMillis(currentTimestampInMillis);
            calendar.set(12, (calendar.get(12) / 15) * 15);
            calendar.set(13, 0);
            long timeInMillis = calendar.getTimeInMillis() / ((long) 1000);
            while (-1 < i11) {
                arrayList.add(new THSHistoryDataDayBean(-1000.0f, -1000.0f, NotificationManagerCompat.IMPORTANCE_UNSPECIFIED, NotificationManagerCompat.IMPORTANCE_UNSPECIFIED, timeInMillis - ((long) (i11 * TDPDefine.TDP_BROADCAST_DEFAULT_END_WAIT_TIMEOUT_MILLIS))));
                i11--;
            }
            return arrayList;
        }
        HashMap map = new HashMap();
        Calendar calendar2 = Calendar.getInstance(this.timeZone);
        for (THSHistoryDataDayBean data : dayData) {
            long j11 = 1000;
            calendar2.setTimeInMillis(data.getTimeStamp() * j11);
            calendar2.set(12, (calendar2.get(12) / 15) * 15);
            calendar2.set(13, 0);
            Long lValueOf = Long.valueOf(calendar2.getTimeInMillis() / j11);
            kotlin.jvm.internal.j.g(data, "data");
            map.put(lValueOf, data);
        }
        calendar2.setTimeInMillis(currentTimestampInMillis);
        calendar2.set(12, (calendar2.get(12) / 15) * 15);
        calendar2.set(13, 0);
        long timeInMillis2 = calendar2.getTimeInMillis() / ((long) 1000);
        ArrayList<THSHistoryDataDayBean> arrayList2 = new ArrayList<>();
        for (int i12 = -1; i12 < i11; i12 = -1) {
            long j12 = timeInMillis2 - ((long) (i11 * TDPDefine.TDP_BROADCAST_DEFAULT_END_WAIT_TIMEOUT_MILLIS));
            if (map.get(Long.valueOf(j12)) == null) {
                map.put(Long.valueOf(j12), new THSHistoryDataDayBean(-1000.0f, 0.0f, NotificationManagerCompat.IMPORTANCE_UNSPECIFIED, 0, j12));
            }
            Object obj = map.get(Long.valueOf(j12));
            kotlin.jvm.internal.j.e(obj);
            arrayList2.add(obj);
            i11--;
        }
        return arrayList2;
    }

    private final void D5(boolean z11) {
        String strH = ac0.a.h(u10.a.g().e().getCloudUserName());
        Companion.C0411a c0411a = (Companion.C0411a) yb0.a.b(strH, "sensor_notification_custom_cache_map", "sensor_notification_custom_cache_map", Companion.C0411a.class);
        if (c0411a == null) {
            c0411a = new Companion.C0411a(new HashMap());
        }
        HashMap<String, Boolean> mapA = c0411a.a();
        String deviceIdMD5 = ((ThingContext) this.mThingContext).getDeviceIdMD5();
        kotlin.jvm.internal.j.g(deviceIdMD5, "mThingContext.deviceIdMD5");
        mapA.put(deviceIdMD5, Boolean.valueOf(z11));
        yb0.a.j(strH, c0411a, "sensor_notification_custom_cache_map", "sensor_notification_custom_cache_map");
    }

    private final THSLocalHistoryData F4() {
        return new THSLocalHistoryData(-1L, "", new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t F5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    private final MsgPushSetting G4(MsgPushSetting config) {
        return new MsgPushSetting(config.getEventId(), config.isEnabled(), new SmartPeriodSetting(config.getEffectivePeriod().getPeriodType(), config.getEffectivePeriod().getDaysOfWeek(), new SmartTimeSetting(config.getEffectivePeriod().getCustomTime().getStartTime(), config.getEffectivePeriod().getCustomTime().getEndTime())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IoTSubDevice H4(LocalIoTBaseDevice localIoTBaseDevice) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Sensor deviceInfoData: ");
        sb2.append(localIoTBaseDevice != null ? g80.l.m(localIoTBaseDevice) : null);
        qb0.a.b(sb2.toString());
        if (localIoTBaseDevice instanceof IoTSubDevice) {
            return (IoTSubDevice) localIoTBaseDevice;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t H5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ze0.q<ThingServiceExecResult> I5() {
        ze0.q<ThingServiceExecResult> qVarM = this.mThingCloudRepository.M(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), ((ThingContext) this.mThingContext).getThingGatewayUrlV2(), new ThingServiceParams("setReportGranularity", new com.google.gson.j()));
        kotlin.jvm.internal.j.g(qVarM, "mThingCloudRepository.ex…           serviceParams)");
        return qVarM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t K4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t K5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L5(SensorRepository this$0, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mReportIntervalLiveData.postValue(Integer.valueOf(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t N5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O5(SensorRepository this$0, THSReportMode reportModeParam) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(reportModeParam, "$reportModeParam");
        this$0.mReportModeLiveData.postValue(reportModeParam);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t P4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t R5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S5(SensorRepository this$0, String sensitivity) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(sensitivity, "$sensitivity");
        this$0.mSensitivityLiveData.postValue(sensitivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final THSLocalHistoryData U4(THSLocalHistoryData localData, THSLocalHistoryData remoteData) throws Throwable {
        kotlin.jvm.internal.j.h(localData, "localData");
        kotlin.jvm.internal.j.h(remoteData, "remoteData");
        Companion companion = INSTANCE;
        if (companion.a(localData) && companion.a(remoteData)) {
            throw new Throwable("no local and remote day record");
        }
        if (companion.a(localData)) {
            return remoteData;
        }
        if (companion.a(remoteData)) {
            return localData;
        }
        for (int size = localData.getPast24hTemp().size() - 1; -1 < size; size--) {
            if (!(localData.getPast24hTemp().get(size).floatValue() == -1000.0f)) {
                if (remoteData.getPast24hTemp().get(size).floatValue() == -1000.0f) {
                    remoteData.getPast24hTemp().set(size, localData.getPast24hTemp().get(size));
                    remoteData.getPast24hTempException().set(size, localData.getPast24hTemp().get(size));
                    remoteData.getPast24hHumidity().set(size, localData.getPast24hHumidity().get(size));
                    remoteData.getPast24hHumidityException().set(size, localData.getPast24hHumidityException().get(size));
                }
            }
        }
        qb0.a.b("THS combine day data");
        return remoteData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t U5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final ze0.q<THSLocalHistoryData> X4() {
        ze0.q qVarPostRequest = postRequest("get_temp_humidity_records", null, THSLocalHistoryData.class);
        final SensorRepository$getDayRecordsLocally$1 sensorRepository$getDayRecordsLocally$1 = new yf0.l<THSLocalHistoryData, THSLocalHistoryData>() { // from class: com.tplink.libtapoiotapi.repository.child.SensorRepository$getDayRecordsLocally$1
            @Override // yf0.l
            public final THSLocalHistoryData invoke(THSLocalHistoryData localHistoryData) {
                kotlin.jvm.internal.j.h(localHistoryData, "localHistoryData");
                boolean zC = kotlin.jvm.internal.j.c(localHistoryData.getTempUnit(), EnumTemperatureUnit.CELSIUS.getValue());
                Float fValueOf = Float.valueOf(-1000.0f);
                if (zC) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (Float f11 : localHistoryData.getPast24hTemp()) {
                        if (f11.floatValue() == -1000.0f) {
                            arrayList.add(fValueOf);
                        } else {
                            arrayList.add(Float.valueOf(f11.floatValue() / 10.0f));
                        }
                    }
                    for (Float f12 : localHistoryData.getPast24hTempException()) {
                        if (f12.floatValue() == -1000.0f) {
                            arrayList2.add(fValueOf);
                        } else {
                            arrayList2.add(Float.valueOf(f12.floatValue() / 10.0f));
                        }
                    }
                    localHistoryData.getPast24hTemp().clear();
                    localHistoryData.getPast24hTemp().addAll(arrayList);
                    localHistoryData.getPast24hTempException().clear();
                    localHistoryData.getPast24hTempException().addAll(arrayList2);
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    for (Float f13 : localHistoryData.getPast24hTemp()) {
                        if (f13.floatValue() == -1000.0f) {
                            arrayList3.add(fValueOf);
                        } else {
                            kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
                            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf((f13.floatValue() - 320) / 18.0f)}, 1));
                            kotlin.jvm.internal.j.g(str, "format(format, *args)");
                            arrayList3.add(Float.valueOf(Float.parseFloat(str)));
                        }
                    }
                    for (Float f14 : localHistoryData.getPast24hTempException()) {
                        if (f14.floatValue() == -1000.0f) {
                            arrayList4.add(fValueOf);
                        } else if (f14.floatValue() == 0.0f) {
                            arrayList4.add(Float.valueOf(0.0f));
                        } else {
                            kotlin.jvm.internal.p pVar2 = kotlin.jvm.internal.p.f81172a;
                            String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf((f14.floatValue() - 320) / 18.0f)}, 1));
                            kotlin.jvm.internal.j.g(str2, "format(format, *args)");
                            arrayList4.add(Float.valueOf(Float.parseFloat(str2)));
                        }
                    }
                    localHistoryData.getPast24hTemp().clear();
                    localHistoryData.getPast24hTemp().addAll(arrayList3);
                    localHistoryData.getPast24hTempException().clear();
                    localHistoryData.getPast24hTempException().addAll(arrayList4);
                }
                return localHistoryData;
            }
        };
        ze0.q<THSLocalHistoryData> qVarI0 = qVarPostRequest.i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.v3
            @Override // df0.l
            public final Object apply(Object obj) {
                return SensorRepository.Y4(sensorRepository$getDayRecordsLocally$1, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "postRequest(IoTNetworkDe…          }\n            }");
        return qVarI0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final THSLocalHistoryData Y4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (THSLocalHistoryData) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e Y5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    private final ze0.q<THSLocalHistoryData> Z4() {
        ze0.q<ThingHistoryDataResult> qVarY = this.mThingCloudRepository.Y(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), "temp-hmdt", "DAY", -1L);
        final yf0.l<ThingHistoryDataResult, THSLocalHistoryData> lVar = new yf0.l<ThingHistoryDataResult, THSLocalHistoryData>() { // from class: com.tplink.libtapoiotapi.repository.child.SensorRepository$getDayRecordsRemotely$1
            {
                super(1);
            }

            @Override // yf0.l
            public final THSLocalHistoryData invoke(ThingHistoryDataResult it) {
                kotlin.jvm.internal.j.h(it, "it");
                long jCurrentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (THSHistoryDataDayBean tHSHistoryDataDayBean : this.this$0.B5(((THSHistoryData) new Gson().g(it.getData(), THSHistoryData.class)).getDay(), jCurrentTimeMillis)) {
                    if (tHSHistoryDataDayBean.getTemperature() == -1000.0f) {
                        arrayList.add(Float.valueOf(-1000.0f));
                        arrayList2.add(Float.valueOf(-1000.0f));
                    } else {
                        arrayList.add(Float.valueOf(tHSHistoryDataDayBean.getTemperature() / 10.0f));
                        arrayList2.add(Float.valueOf(tHSHistoryDataDayBean.getTempException() / 10.0f));
                    }
                    arrayList3.add(Integer.valueOf(tHSHistoryDataDayBean.getHumidity()));
                    arrayList4.add(Integer.valueOf(tHSHistoryDataDayBean.getHmdtException()));
                }
                long timestamp = it.getTimestamp();
                LocalIoTBaseDevice localIoTDevice = ((ThingContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mThingContext).getIoTDevice().getLocalIoTDevice();
                kotlin.jvm.internal.j.f(localIoTDevice, "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice");
                String tempUnit = ((IoTSubDevice) localIoTDevice).getTempUnit();
                kotlin.jvm.internal.j.g(tempUnit, "mThingContext.ioTDevice.…as IoTSubDevice).tempUnit");
                return new THSLocalHistoryData(timestamp, tempUnit, arrayList, arrayList2, arrayList3, arrayList4);
            }
        };
        ze0.q qVarI0 = qVarY.i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.g3
            @Override // df0.l
            public final Object apply(Object obj) {
                return SensorRepository.a5(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "private fun getDayRecord…xception)\n        }\n    }");
        return qVarI0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final THSLocalHistoryData a5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (THSLocalHistoryData) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a6(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final THSHistoryDataResult e5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (THSHistoryDataResult) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t e6(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f6(SensorRepository this$0, ComfortHumidityConfigParams params) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(params, "$params");
        this$0.mComfortHumidityConfigLiveData.postValue(params);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t h6(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i6(SensorRepository this$0, ComfortTempConfigParams params) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(params, "$params");
        this$0.mComfortTempConfigLiveData.postValue(params);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k6(SensorRepository this$0, MsgPushSetting msgPushSetting, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(msgPushSetting, "$msgPushSetting");
        this$0.notificationMsgPushSettingLiveData.postValue(msgPushSetting);
        this$0.D5(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final THSHistoryDataResult l6(THSLocalHistoryData localData) {
        Integer num;
        THSHistoryDataResult value = this.mThsHistoryDataLiveData.getValue();
        if (value == null) {
            value = new THSHistoryDataResult(-1L, new THSHistoryData(new ArrayList(), null, null));
        }
        if (localData.getPast24hTemp().isEmpty() || localData.getPast24hHumidity().isEmpty() || kotlin.jvm.internal.j.b((Float) Collections.max(localData.getPast24hTemp()), -1000.0f) || ((num = (Integer) Collections.max(localData.getPast24hHumidity())) != null && num.intValue() == -1000)) {
            return value;
        }
        Calendar calendar = Calendar.getInstance(this.timeZone);
        long j11 = 1000;
        calendar.setTimeInMillis(localData.getLocalTime() * j11);
        calendar.set(12, (calendar.get(12) / 15) * 15);
        calendar.set(13, 0);
        long timeInMillis = calendar.getTimeInMillis() / j11;
        ArrayList arrayList = new ArrayList();
        int size = localData.getPast24hTemp().size();
        for (int i11 = 0; i11 < size; i11++) {
            Float f11 = localData.getPast24hTemp().get(i11);
            kotlin.jvm.internal.j.g(f11, "localData.past24hTemp[i]");
            float fFloatValue = f11.floatValue();
            Float f12 = localData.getPast24hTempException().get(i11);
            kotlin.jvm.internal.j.g(f12, "localData.past24hTempException[i]");
            float fFloatValue2 = f12.floatValue();
            Integer num2 = localData.getPast24hHumidity().get(i11);
            kotlin.jvm.internal.j.g(num2, "localData.past24hHumidity[i]");
            int iIntValue = num2.intValue();
            Integer num3 = localData.getPast24hHumidityException().get(i11);
            kotlin.jvm.internal.j.g(num3, "localData.past24hHumidityException[i]");
            arrayList.add(new THSHistoryDataDayBean(fFloatValue, fFloatValue2, iIntValue, num3.intValue(), timeInMillis - ((long) (((95 - i11) * 15) * 60))));
        }
        return new THSHistoryDataResult(value.getTimeStamp(), new THSHistoryData(arrayList, value.getData().getMonth(), value.getData().getYear()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t n5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t r5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t v5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final THSHistoryData C5(THSHistoryData data, long currentTimestampInMillis) {
        THSHistoryData data2;
        ArrayList<THSHistoryDataDayBean> day;
        if (data == null) {
            return new THSHistoryData(null, null, null);
        }
        ArrayList arrayList = new ArrayList();
        THSHistoryDataResult value = this.mThsHistoryDataLiveData.getValue();
        if (value != null && (data2 = value.getData()) != null && (day = data2.getDay()) != null) {
            arrayList.addAll(day);
        }
        ArrayList arrayList2 = new ArrayList();
        int i11 = 1000;
        int i12 = 0;
        if (data.getMonth() != null) {
            kotlin.jvm.internal.j.e(data.getMonth());
            if (!r5.isEmpty()) {
                HashMap map = new HashMap();
                Calendar calendar = Calendar.getInstance(this.timeZone);
                ArrayList<THSHistoryDataMonthYearBean> month = data.getMonth();
                kotlin.jvm.internal.j.e(month);
                for (THSHistoryDataMonthYearBean monthDataBean : month) {
                    long j11 = i11;
                    calendar.setTimeInMillis(monthDataBean.getTimeStamp() * j11);
                    calendar.set(11, 0);
                    calendar.set(12, 0);
                    calendar.set(13, 0);
                    Long lValueOf = Long.valueOf(calendar.getTimeInMillis() / j11);
                    kotlin.jvm.internal.j.g(monthDataBean, "monthDataBean");
                    map.put(lValueOf, monthDataBean);
                    i11 = 1000;
                }
                calendar.setTimeInMillis(currentTimestampInMillis);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                long timeInMillis = calendar.getTimeInMillis() / ((long) 1000);
                for (int i13 = 30; -1 < i13; i13--) {
                    long j12 = timeInMillis - ((((long) i13) * 24) * ((long) 3600));
                    if (map.get(Long.valueOf(j12)) == null) {
                        map.put(Long.valueOf(j12), new THSHistoryDataMonthYearBean(-1000.0f, -1000.0f, NotificationManagerCompat.IMPORTANCE_UNSPECIFIED, NotificationManagerCompat.IMPORTANCE_UNSPECIFIED, j12, -1000.0f, -1000.0f, NotificationManagerCompat.IMPORTANCE_UNSPECIFIED, NotificationManagerCompat.IMPORTANCE_UNSPECIFIED));
                    } else {
                        THSHistoryDataMonthYearBean tHSHistoryDataMonthYearBean = (THSHistoryDataMonthYearBean) map.get(Long.valueOf(j12));
                        if (tHSHistoryDataMonthYearBean != null) {
                            if (!(tHSHistoryDataMonthYearBean.getTempMin() == -1000.0f)) {
                                tHSHistoryDataMonthYearBean.setTempMin(tHSHistoryDataMonthYearBean.getTempMin() / 10);
                            }
                            if (!(tHSHistoryDataMonthYearBean.getTempMax() == -1000.0f)) {
                                tHSHistoryDataMonthYearBean.setTempMax(tHSHistoryDataMonthYearBean.getTempMax() / 10);
                            }
                            if (!(tHSHistoryDataMonthYearBean.getTempMaxException() == -1000.0f)) {
                                tHSHistoryDataMonthYearBean.setTempMaxException(tHSHistoryDataMonthYearBean.getTempMaxException() / 10);
                            }
                            if (!(tHSHistoryDataMonthYearBean.getTempMinException() == -1000.0f)) {
                                tHSHistoryDataMonthYearBean.setTempMinException(tHSHistoryDataMonthYearBean.getTempMinException() / 10);
                            }
                        }
                    }
                    Object obj = map.get(Long.valueOf(j12));
                    kotlin.jvm.internal.j.e(obj);
                    arrayList2.add(obj);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        if (data.getYear() != null) {
            kotlin.jvm.internal.j.e(data.getYear());
            if (!r6.isEmpty()) {
                HashMap map2 = new HashMap();
                Calendar calendar2 = Calendar.getInstance(this.timeZone);
                ArrayList<THSHistoryDataMonthYearBean> year = data.getYear();
                kotlin.jvm.internal.j.e(year);
                for (THSHistoryDataMonthYearBean yearDataBean : year) {
                    long j13 = 1000;
                    calendar2.setTimeInMillis(yearDataBean.getTimeStamp() * j13);
                    calendar2.set(5, 1);
                    calendar2.set(11, 0);
                    calendar2.set(12, 0);
                    calendar2.set(13, 0);
                    Long lValueOf2 = Long.valueOf(calendar2.getTimeInMillis() / j13);
                    kotlin.jvm.internal.j.g(yearDataBean, "yearDataBean");
                    map2.put(lValueOf2, yearDataBean);
                    i12 = 0;
                }
                int i14 = i12;
                calendar2.setTimeInMillis(currentTimestampInMillis);
                int i15 = 1;
                calendar2.set(5, 1);
                calendar2.set(11, i14);
                calendar2.set(12, i14);
                calendar2.set(13, i14);
                int i16 = 11;
                while (-1 < i16) {
                    Object objClone = calendar2.clone();
                    kotlin.jvm.internal.j.f(objClone, "null cannot be cast to non-null type java.util.Calendar");
                    Calendar calendar3 = (Calendar) objClone;
                    calendar3.add(2, -i16);
                    long timeInMillis2 = calendar3.getTimeInMillis() / ((long) 1000);
                    if (map2.get(Long.valueOf(timeInMillis2)) == null) {
                        map2.put(Long.valueOf(timeInMillis2), new THSHistoryDataMonthYearBean(-1000.0f, -1000.0f, NotificationManagerCompat.IMPORTANCE_UNSPECIFIED, NotificationManagerCompat.IMPORTANCE_UNSPECIFIED, timeInMillis2, -1000.0f, -1000.0f, NotificationManagerCompat.IMPORTANCE_UNSPECIFIED, NotificationManagerCompat.IMPORTANCE_UNSPECIFIED));
                    } else {
                        THSHistoryDataMonthYearBean tHSHistoryDataMonthYearBean2 = (THSHistoryDataMonthYearBean) map2.get(Long.valueOf(timeInMillis2));
                        if (tHSHistoryDataMonthYearBean2 != null) {
                            if ((tHSHistoryDataMonthYearBean2.getTempMin() == -1000.0f ? i15 : i14) == 0) {
                                tHSHistoryDataMonthYearBean2.setTempMin(tHSHistoryDataMonthYearBean2.getTempMin() / 10);
                            }
                            if ((tHSHistoryDataMonthYearBean2.getTempMax() == -1000.0f ? 1 : i14) == 0) {
                                tHSHistoryDataMonthYearBean2.setTempMax(tHSHistoryDataMonthYearBean2.getTempMax() / 10);
                            }
                            if ((tHSHistoryDataMonthYearBean2.getTempMaxException() == -1000.0f ? 1 : i14) == 0) {
                                tHSHistoryDataMonthYearBean2.setTempMaxException(tHSHistoryDataMonthYearBean2.getTempMaxException() / 10);
                            }
                            if ((tHSHistoryDataMonthYearBean2.getTempMinException() == -1000.0f ? 1 : i14) == 0) {
                                tHSHistoryDataMonthYearBean2.setTempMinException(tHSHistoryDataMonthYearBean2.getTempMinException() / 10);
                            }
                            Object obj2 = map2.get(Long.valueOf(timeInMillis2));
                            kotlin.jvm.internal.j.e(obj2);
                            arrayList3.add(obj2);
                            i16--;
                            i15 = 1;
                        }
                        Object obj22 = map2.get(Long.valueOf(timeInMillis2));
                        kotlin.jvm.internal.j.e(obj22);
                        arrayList3.add(obj22);
                        i16--;
                        i15 = 1;
                    }
                    Object obj222 = map2.get(Long.valueOf(timeInMillis2));
                    kotlin.jvm.internal.j.e(obj222);
                    arrayList3.add(obj222);
                    i16--;
                    i15 = 1;
                }
            }
        }
        return new THSHistoryData(arrayList, arrayList2, arrayList3);
    }

    public final ze0.a E5(SensorPlayAlarmParams alarmParams) {
        kotlin.jvm.internal.j.h(alarmParams, "alarmParams");
        ze0.q qVarPostRequest = postRequest("play_alarm", alarmParams, Boolean.class);
        final SensorRepository$sensorPlayAlarm$1 sensorRepository$sensorPlayAlarm$1 = new SensorRepository$sensorPlayAlarm$1(this, alarmParams);
        ze0.a aVarB0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.b3
            @Override // df0.l
            public final Object apply(Object obj) {
                return SensorRepository.F5(sensorRepository$sensorPlayAlarm$1, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun sensorPlayAlarm(alar…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.a G5() {
        ze0.q qVarPostRequest = postRequest("set_report_granularity", Boolean.class);
        final SensorRepository$setReportGranularity$1 sensorRepository$setReportGranularity$1 = new SensorRepository$setReportGranularity$1(this);
        ze0.a aVarB0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.a3
            @Override // df0.l
            public final Object apply(Object obj) {
                return SensorRepository.H5(sensorRepository$setReportGranularity$1, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setReportGranularity…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.q<ThingHistoryDataReportResult> I4(ThingHistoryDataReportParams params, String dataType) {
        kotlin.jvm.internal.j.h(params, "params");
        kotlin.jvm.internal.j.h(dataType, "dataType");
        ze0.q<ThingHistoryDataReportResult> qVarO = this.mThingCloudRepository.O(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), dataType, params);
        kotlin.jvm.internal.j.g(qVarO, "mThingCloudRepository.ex…         params\n        )");
        return qVarO;
    }

    public final ze0.q<ComfortHumidityConfigParams> J4() {
        ze0.q qVarPostRequest = postRequest("get_comfort_humidity_config", null, ComfortHumidityConfigParams.class);
        final SensorRepository$getComfortHumidityConfig$1 sensorRepository$getComfortHumidityConfig$1 = new SensorRepository$getComfortHumidityConfig$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.p2
            @Override // df0.l
            public final Object apply(Object obj) {
                return SensorRepository.K4(sensorRepository$getComfortHumidityConfig$1, obj);
            }
        });
        final yf0.l<ComfortHumidityConfigParams, pf0.j> lVar = new yf0.l<ComfortHumidityConfigParams, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.SensorRepository$getComfortHumidityConfig$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ComfortHumidityConfigParams comfortHumidityConfigParams) {
                invoke2(comfortHumidityConfigParams);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ComfortHumidityConfigParams comfortHumidityConfigParams) {
                this.this$0.mComfortHumidityConfigLiveData.postValue(comfortHumidityConfigParams);
            }
        };
        ze0.q qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.q2
            @Override // df0.g
            public final void accept(Object obj) {
                SensorRepository.L4(lVar, obj);
            }
        });
        final SensorRepository$getComfortHumidityConfig$3 sensorRepository$getComfortHumidityConfig$3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.SensorRepository$getComfortHumidityConfig$3
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.e("getComfortHumidity failed " + th2.getMessage());
            }
        };
        ze0.q<ComfortHumidityConfigParams> qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.r2
            @Override // df0.g
            public final void accept(Object obj) {
                SensorRepository.M4(sensorRepository$getComfortHumidityConfig$3, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun getComfortHumidityCo…d ${it.message}\") }\n    }");
        return qVarE;
    }

    public final ze0.a J5(final int interval) {
        String value = this.mSensitivityLiveData.getValue();
        if (value == null) {
            value = "";
        }
        SensitivityInfoBean sensitivityInfoBean = new SensitivityInfoBean(value, Integer.valueOf(interval));
        ze0.q qVarPostRequest = postRequest("set_sensitivity_info", sensitivityInfoBean, Boolean.class);
        final SensorRepository$setReportInterval$1 sensorRepository$setReportInterval$1 = new SensorRepository$setReportInterval$1(this, sensitivityInfoBean);
        ze0.a aVarB0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.u2
            @Override // df0.l
            public final Object apply(Object obj) {
                return SensorRepository.K5(sensorRepository$setReportInterval$1, obj);
            }
        }).B(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.child.v2
            @Override // df0.a
            public final void run() {
                SensorRepository.L5(this.f67396a, interval);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setReportInterval(in…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.a M5(EnumTHSReportMode reportMode) {
        kotlin.jvm.internal.j.h(reportMode, "reportMode");
        final THSReportMode tHSReportMode = new THSReportMode(reportMode.getValue());
        final THSReportMode value = this.mReportModeLiveData.getValue();
        ze0.q qVarO0 = postRequest("set_report_mode", tHSReportMode, Boolean.class).R0(jf0.a.c()).o0(bf0.a.a());
        final SensorRepository$setReportMode$1 sensorRepository$setReportMode$1 = new SensorRepository$setReportMode$1(this, tHSReportMode);
        ze0.q qVarB = qVarO0.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.l2
            @Override // df0.l
            public final Object apply(Object obj) {
                return SensorRepository.N5(sensorRepository$setReportMode$1, obj);
            }
        }).B(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.child.w2
            @Override // df0.a
            public final void run() {
                SensorRepository.O5(this.f67410a, tHSReportMode);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.SensorRepository$setReportMode$3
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
                THSReportMode tHSReportMode2 = value;
                if (tHSReportMode2 != null) {
                    this.mReportModeLiveData.postValue(tHSReportMode2);
                }
            }
        };
        ze0.a aVarB0 = qVarB.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.h3
            @Override // df0.g
            public final void accept(Object obj) {
                SensorRepository.P5(lVar, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setReportMode(report…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final LiveData<ComfortHumidityConfigParams> N4() {
        return this.comfortHumidityConfigLiveData;
    }

    public final ze0.q<ComfortTempConfigParams> O4() {
        ze0.q qVarPostRequest = postRequest("get_comfort_temp_config", null, ComfortTempConfigParams.class);
        final SensorRepository$getComfortTempConfig$1 sensorRepository$getComfortTempConfig$1 = new SensorRepository$getComfortTempConfig$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.w3
            @Override // df0.l
            public final Object apply(Object obj) {
                return SensorRepository.P4(sensorRepository$getComfortTempConfig$1, obj);
            }
        });
        final yf0.l<ComfortTempConfigParams, pf0.j> lVar = new yf0.l<ComfortTempConfigParams, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.SensorRepository$getComfortTempConfig$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ComfortTempConfigParams comfortTempConfigParams) {
                invoke2(comfortTempConfigParams);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ComfortTempConfigParams comfortTempConfigParams) {
                this.this$0.mComfortTempConfigLiveData.postValue(comfortTempConfigParams);
            }
        };
        ze0.q qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.x3
            @Override // df0.g
            public final void accept(Object obj) {
                SensorRepository.Q4(lVar, obj);
            }
        });
        final SensorRepository$getComfortTempConfig$3 sensorRepository$getComfortTempConfig$3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.SensorRepository$getComfortTempConfig$3
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.e("getComfortTemp failed " + th2.getMessage());
            }
        };
        ze0.q<ComfortTempConfigParams> qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.y3
            @Override // df0.g
            public final void accept(Object obj) {
                SensorRepository.R4(sensorRepository$getComfortTempConfig$3, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun getComfortTempConfig…d ${it.message}\") }\n    }");
        return qVarE;
    }

    public final ze0.a Q5(final String sensitivity) {
        kotlin.jvm.internal.j.h(sensitivity, "sensitivity");
        SensitivityInfoBean sensitivityInfoBean = new SensitivityInfoBean(sensitivity, this.mReportIntervalLiveData.getValue());
        ze0.q qVarPostRequest = postRequest("set_sensitivity_info", sensitivityInfoBean, Boolean.class);
        final SensorRepository$setSensitivity$1 sensorRepository$setSensitivity$1 = new SensorRepository$setSensitivity$1(this, sensitivityInfoBean);
        ze0.a aVarB0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.i3
            @Override // df0.l
            public final Object apply(Object obj) {
                return SensorRepository.R5(sensorRepository$setSensitivity$1, obj);
            }
        }).B(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.child.j3
            @Override // df0.a
            public final void run() {
                SensorRepository.S5(this.f67233a, sensitivity);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setSensitivity(@Sens…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final LiveData<ComfortTempConfigParams> S4() {
        return this.comfortTempConfigLiveData;
    }

    public final ze0.q<THSLocalHistoryData> T4() {
        ze0.q qVarM1 = ze0.q.m1(X4().t0(F4()), Z4().t0(F4()), new df0.c() { // from class: com.tplink.libtapoiotapi.repository.child.x2
            @Override // df0.c
            public final Object apply(Object obj, Object obj2) {
                return SensorRepository.U4((THSLocalHistoryData) obj, (THSLocalHistoryData) obj2);
            }
        });
        final yf0.l<THSLocalHistoryData, pf0.j> lVar = new yf0.l<THSLocalHistoryData, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.SensorRepository$getDayRecords$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(THSLocalHistoryData tHSLocalHistoryData) {
                invoke2(tHSLocalHistoryData);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(THSLocalHistoryData it) {
                SensorRepository.Companion companion = SensorRepository.INSTANCE;
                kotlin.jvm.internal.j.g(it, "it");
                if (companion.a(it)) {
                    return;
                }
                this.this$0.mThsHistoryDataLiveData.postValue(this.this$0.l6(it));
            }
        };
        ze0.q qVarG = qVarM1.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.y2
            @Override // df0.g
            public final void accept(Object obj) {
                SensorRepository.V4(lVar, obj);
            }
        });
        final SensorRepository$getDayRecords$3 sensorRepository$getDayRecords$3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.SensorRepository$getDayRecords$3
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.e("getDayRecords failed " + th2.getMessage());
            }
        };
        ze0.q<THSLocalHistoryData> qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.z2
            @Override // df0.g
            public final void accept(Object obj) {
                SensorRepository.W4(sensorRepository$getDayRecords$3, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun getDayRecords(): Obs…d ${it.message}\") }\n    }");
        return qVarE;
    }

    public final ze0.a T5(final SensorAlarmConfig alarmParams) {
        kotlin.jvm.internal.j.h(alarmParams, "alarmParams");
        final SensorAlarmConfig value = this.mSensorAlarmConfigLiveData.getValue();
        ze0.q qVarPostRequest = postRequest("set_alarm_config", alarmParams, Boolean.class);
        final SensorRepository$setSensorAlarmConfig$1 sensorRepository$setSensorAlarmConfig$1 = new SensorRepository$setSensorAlarmConfig$1(this, alarmParams);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.o3
            @Override // df0.l
            public final Object apply(Object obj) {
                return SensorRepository.U5(sensorRepository$setSensorAlarmConfig$1, obj);
            }
        });
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.SensorRepository$setSensorAlarmConfig$2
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
                this.this$0.mSensorAlarmConfigLiveData.postValue(alarmParams);
            }
        };
        ze0.q qVarH = qVarQ0.H(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.p3
            @Override // df0.g
            public final void accept(Object obj) {
                SensorRepository.V5(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.SensorRepository$setSensorAlarmConfig$3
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
                this.this$0.mSensorAlarmConfigLiveData.postValue(value);
            }
        };
        ze0.a aVarB0 = qVarH.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.q3
            @Override // df0.g
            public final void accept(Object obj) {
                SensorRepository.W5(lVar2, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setSensorAlarmConfig…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.a X5(TemperatureUnitParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        final SubDeviceInfoParams subDeviceInfoParams = new SubDeviceInfoParams();
        subDeviceInfoParams.setTempUnit(params.getTempUnit());
        ze0.a aVarB0 = postRequest("set_temperature_unit", params, Boolean.class).b0();
        final yf0.l<Throwable, ze0.e> lVar = new yf0.l<Throwable, ze0.e>() { // from class: com.tplink.libtapoiotapi.repository.child.SensorRepository$setTemperatureUnit$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(Throwable throwable) {
                kotlin.jvm.internal.j.h(throwable, "throwable");
                return this.this$0.tryRemote(throwable) ? ((ThingBaseRepository) this.this$0).mThingShadowQueue.B(this.this$0.buildThingShadowUpdateParams(subDeviceInfoParams)) : ze0.a.p(throwable);
            }
        };
        ze0.a aVarX = aVarB0.x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.d3
            @Override // df0.l
            public final Object apply(Object obj) {
                return SensorRepository.Y5(lVar, obj);
            }
        });
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar2 = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.SensorRepository$setTemperatureUnit$2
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
                this.this$0.postDeviceInfoData(subDeviceInfoParams);
            }
        };
        ze0.a aVarO = aVarX.o(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.e3
            @Override // df0.g
            public final void accept(Object obj) {
                SensorRepository.Z5(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.SensorRepository$setTemperatureUnit$3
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
        ze0.a aVarM = aVarO.m(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.f3
            @Override // df0.g
            public final void accept(Object obj) {
                SensorRepository.a6(lVar3, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "fun setTemperatureUnit(p…eviceInfoData(it) }\n    }");
        return aVarM;
    }

    public final LiveData<IoTSubDevice> b5() {
        return this.deviceInfoData;
    }

    public final ze0.a b6() {
        SubDeviceInfoParams subDeviceInfoParams = new SubDeviceInfoParams();
        subDeviceInfoParams.setWaterLeakStatus(EnumWaterLeakStatus.NORMAL.getValue());
        ze0.a deviceShadow = setDeviceShadow(subDeviceInfoParams, true);
        kotlin.jvm.internal.j.g(deviceShadow, "setDeviceShadow(SubDevic…AL.value\n        }, true)");
        return deviceShadow;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c5() {
        /*
            r4 = this;
            androidx.lifecycle.LiveData<com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice> r0 = r4.deviceInfoData
            java.lang.Object r0 = r0.getValue()
            com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice r0 = (com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice) r0
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L14
            boolean r0 = r0.isAtLowBattery()
            if (r0 != r1) goto L14
            r0 = r1
            goto L15
        L14:
            r0 = r2
        L15:
            if (r0 != 0) goto L31
            androidx.lifecycle.LiveData r0 = r4.z1()
            java.lang.Object r0 = r0.getValue()
            com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.BatteryDetectInfoResult r0 = (com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.BatteryDetectInfoResult) r0
            if (r0 == 0) goto L2b
            boolean r0 = r0.isLow()
            if (r0 != r1) goto L2b
            r0 = r1
            goto L2c
        L2b:
            r0 = r2
        L2c:
            if (r0 == 0) goto L2f
            goto L31
        L2f:
            r0 = r2
            goto L32
        L31:
            r0 = r1
        L32:
            androidx.lifecycle.LiveData r3 = r4.J1()
            java.lang.Object r3 = r3.getValue()
            com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.RealTimeBatteryInfoResult r3 = (com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.RealTimeBatteryInfoResult) r3
            if (r3 == 0) goto L46
            boolean r3 = r3.getAllowUpgrade()
            if (r3 != 0) goto L46
            r3 = r1
            goto L47
        L46:
            r3 = r2
        L47:
            if (r0 != 0) goto L4d
            if (r3 == 0) goto L4c
            goto L4d
        L4c:
            r1 = r2
        L4d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtapoiotapi.repository.child.SensorRepository.c5():boolean");
    }

    public final ze0.a c6() {
        SubDeviceInfoParams subDeviceInfoParams = new SubDeviceInfoParams();
        subDeviceInfoParams.setInAlarm(Boolean.FALSE);
        ze0.a deviceShadow = setDeviceShadow(subDeviceInfoParams, true);
        kotlin.jvm.internal.j.g(deviceShadow, "setDeviceShadow(SubDevic….inAlarm = false }, true)");
        return deviceShadow;
    }

    public final ze0.q<THSHistoryDataResult> d5() {
        ze0.q<ThingHistoryDataResult> qVarY = this.mThingCloudRepository.Y(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), "temp-hmdt", "MONTH,YEAR", -1L);
        final yf0.l<ThingHistoryDataResult, THSHistoryDataResult> lVar = new yf0.l<ThingHistoryDataResult, THSHistoryDataResult>() { // from class: com.tplink.libtapoiotapi.repository.child.SensorRepository$getMonthAndYearHistoryData$1
            {
                super(1);
            }

            @Override // yf0.l
            public final THSHistoryDataResult invoke(ThingHistoryDataResult it) {
                kotlin.jvm.internal.j.h(it, "it");
                return new THSHistoryDataResult(it.getTimestamp(), this.this$0.C5((THSHistoryData) new Gson().g(it.getData(), THSHistoryData.class), System.currentTimeMillis()));
            }
        };
        ze0.q<R> qVarI0 = qVarY.i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.r3
            @Override // df0.l
            public final Object apply(Object obj) {
                return SensorRepository.e5(lVar, obj);
            }
        });
        final yf0.l<THSHistoryDataResult, pf0.j> lVar2 = new yf0.l<THSHistoryDataResult, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.SensorRepository$getMonthAndYearHistoryData$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(THSHistoryDataResult tHSHistoryDataResult) {
                invoke2(tHSHistoryDataResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(THSHistoryDataResult tHSHistoryDataResult) {
                this.this$0.mThsHistoryDataLiveData.postValue(tHSHistoryDataResult);
            }
        };
        ze0.q qVarG = qVarI0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.t3
            @Override // df0.g
            public final void accept(Object obj) {
                SensorRepository.f5(lVar2, obj);
            }
        });
        final SensorRepository$getMonthAndYearHistoryData$3 sensorRepository$getMonthAndYearHistoryData$3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.SensorRepository$getMonthAndYearHistoryData$3
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.e("getDayRecords failed " + th2.getMessage());
            }
        };
        ze0.q<THSHistoryDataResult> qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.u3
            @Override // df0.g
            public final void accept(Object obj) {
                SensorRepository.g5(sensorRepository$getMonthAndYearHistoryData$3, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun getMonthAndYearHisto…d ${it.message}\") }\n    }");
        return qVarE;
    }

    public final ze0.a d6(final ComfortHumidityConfigParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.q qVarPostRequest = postRequest("set_comfort_humidity_config", params, Boolean.class);
        final SensorRepository$updateComfortHumidityConfig$1 sensorRepository$updateComfortHumidityConfig$1 = new SensorRepository$updateComfortHumidityConfig$1(this, params);
        ze0.a aVarB0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.m3
            @Override // df0.l
            public final Object apply(Object obj) {
                return SensorRepository.e6(sensorRepository$updateComfortHumidityConfig$1, obj);
            }
        }).B(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.child.n3
            @Override // df0.a
            public final void run() {
                SensorRepository.f6(this.f67289a, params);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun updateComfortHumidit…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.a g6(final ComfortTempConfigParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.q qVarPostRequest = postRequest("set_comfort_temp_config", params, Boolean.class);
        final SensorRepository$updateComfortTempConfig$1 sensorRepository$updateComfortTempConfig$1 = new SensorRepository$updateComfortTempConfig$1(this, params);
        ze0.a aVarB0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.k3
            @Override // df0.l
            public final Object apply(Object obj) {
                return SensorRepository.h6(sensorRepository$updateComfortTempConfig$1, obj);
            }
        }).B(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.child.l3
            @Override // df0.a
            public final void run() {
                SensorRepository.i6(this.f67261a, params);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun updateComfortTempCon…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final void h5(String eventIds) {
        kotlin.jvm.internal.j.h(eventIds, "eventIds");
        final MsgPushSetting value = this.notificationMsgPushSettingLiveData.getValue();
        ze0.q<ThingMsgPushSettings> qVarC0 = this.mThingCloudRepository.c0(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), eventIds);
        final yf0.l<ThingMsgPushSettings, pf0.j> lVar = new yf0.l<ThingMsgPushSettings, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.SensorRepository$getMsgPushSettings$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ThingMsgPushSettings thingMsgPushSettings) {
                invoke2(thingMsgPushSettings);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ThingMsgPushSettings thingMsgPushSettings) {
                for (MsgPushSetting msgPushSetting : thingMsgPushSettings.getMsgPushSettings()) {
                    if (kotlin.jvm.internal.j.c(msgPushSetting.getEventId(), "motion") || kotlin.jvm.internal.j.c(msgPushSetting.getEventId(), "open") || kotlin.jvm.internal.j.c(msgPushSetting.getEventId(), "waterLeak")) {
                        if (msgPushSetting.getEffectivePeriod() == null) {
                            msgPushSetting.setEffectivePeriod(new SmartPeriodSetting("ALWAYS", (byte) 62, new SmartTimeSetting(540, 1080)));
                        }
                        this.this$0.k5().postValue(msgPushSetting);
                        return;
                    }
                }
            }
        };
        ze0.q<ThingMsgPushSettings> qVarG = qVarC0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.z3
            @Override // df0.g
            public final void accept(Object obj) {
                SensorRepository.i5(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.SensorRepository$getMsgPushSettings$2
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
                this.this$0.k5().postValue(value);
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.a4
            @Override // df0.g
            public final void accept(Object obj) {
                SensorRepository.j5(lVar2, obj);
            }
        }).L0();
    }

    public final ze0.a j6(final boolean isCustomSchedule, final MsgPushSetting msgPushSetting) {
        kotlin.jvm.internal.j.h(msgPushSetting, "msgPushSetting");
        ThingMsgPushSettings thingMsgPushSettings = new ThingMsgPushSettings(kotlin.collections.r.n(msgPushSetting));
        if (kotlin.jvm.internal.j.c(msgPushSetting.getEventId(), "open")) {
            MsgPushSetting msgPushSettingG4 = G4(msgPushSetting);
            msgPushSettingG4.setEventId("close");
            thingMsgPushSettings.getMsgPushSettings().add(msgPushSettingG4);
            MsgPushSetting msgPushSettingG42 = G4(msgPushSetting);
            msgPushSettingG42.setEventId("keepOpen");
            thingMsgPushSettings.getMsgPushSettings().add(msgPushSettingG42);
        } else if (kotlin.jvm.internal.j.c(msgPushSetting.getEventId(), "waterLeak")) {
            MsgPushSetting msgPushSettingG43 = G4(msgPushSetting);
            msgPushSettingG43.setEventId("waterDry");
            thingMsgPushSettings.getMsgPushSettings().add(msgPushSettingG43);
        }
        ze0.a aVarL = this.mThingCloudRepository.o1(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), thingMsgPushSettings).l(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.child.c3
            @Override // df0.a
            public final void run() {
                SensorRepository.k6(this.f67140a, msgPushSetting, isCustomSchedule);
            }
        });
        kotlin.jvm.internal.j.g(aVarL, "mThingCloudRepository.up…omSchedule)\n            }");
        return aVarL;
    }

    public final MutableLiveData<MsgPushSetting> k5() {
        return this.notificationMsgPushSettingLiveData;
    }

    public final LiveData<Integer> l5() {
        return this.reportIntervalLiveData;
    }

    public final ze0.a m5() {
        ze0.q qVarO0 = postRequest("get_report_mode", THSReportMode.class).R0(jf0.a.c()).o0(bf0.a.a());
        final SensorRepository$getReportMode$1 sensorRepository$getReportMode$1 = new SensorRepository$getReportMode$1(this);
        ze0.q qVarQ0 = qVarO0.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.n2
            @Override // df0.l
            public final Object apply(Object obj) {
                return SensorRepository.n5(sensorRepository$getReportMode$1, obj);
            }
        });
        final yf0.l<THSReportMode, pf0.j> lVar = new yf0.l<THSReportMode, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.SensorRepository$getReportMode$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(THSReportMode tHSReportMode) {
                invoke2(tHSReportMode);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(THSReportMode tHSReportMode) {
                this.this$0.mReportModeLiveData.postValue(tHSReportMode);
            }
        };
        ze0.a aVarB0 = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.o2
            @Override // df0.g
            public final void accept(Object obj) {
                SensorRepository.o5(lVar, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun getReportMode(): Com…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final MutableLiveData<THSReportMode> p5() {
        return this.reportModeLiveData;
    }

    public final ze0.q<SensitivityInfoBean> q5() {
        ze0.q qVarPostRequest = postRequest("get_sensitivity_info", null, SensitivityInfoBean.class);
        final SensorRepository$getSensitivityInfo$1 sensorRepository$getSensitivityInfo$1 = new SensorRepository$getSensitivityInfo$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.s2
            @Override // df0.l
            public final Object apply(Object obj) {
                return SensorRepository.r5(sensorRepository$getSensitivityInfo$1, obj);
            }
        });
        final yf0.l<SensitivityInfoBean, pf0.j> lVar = new yf0.l<SensitivityInfoBean, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.SensorRepository$getSensitivityInfo$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SensitivityInfoBean sensitivityInfoBean) {
                invoke2(sensitivityInfoBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SensitivityInfoBean sensitivityInfoBean) {
                String sensitivity;
                Integer reportInterval;
                MutableLiveData mutableLiveData = this.this$0.mSensitivityLiveData;
                if (sensitivityInfoBean == null || (sensitivity = sensitivityInfoBean.getSensitivity()) == null) {
                    sensitivity = "";
                }
                mutableLiveData.postValue(sensitivity);
                this.this$0.mReportIntervalLiveData.postValue(Integer.valueOf((sensitivityInfoBean == null || (reportInterval = sensitivityInfoBean.getReportInterval()) == null) ? 8 : reportInterval.intValue()));
            }
        };
        ze0.q<SensitivityInfoBean> qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.t2
            @Override // df0.g
            public final void accept(Object obj) {
                SensorRepository.s5(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getSensitivityInfo()…RVAL)\n            }\n    }");
        return qVarG;
    }

    public final LiveData<String> t5() {
        return this.sensitivityLiveData;
    }

    public final ze0.q<SensorAlarmConfig> u5() {
        ze0.q qVarPostRequest = postRequest("get_alarm_config", SensorAlarmConfig.class);
        final SensorRepository$getSensorAlarmConfig$1 sensorRepository$getSensorAlarmConfig$1 = new SensorRepository$getSensorAlarmConfig$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.b4
            @Override // df0.l
            public final Object apply(Object obj) {
                return SensorRepository.v5(sensorRepository$getSensorAlarmConfig$1, obj);
            }
        });
        final yf0.l<SensorAlarmConfig, pf0.j> lVar = new yf0.l<SensorAlarmConfig, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.SensorRepository$getSensorAlarmConfig$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SensorAlarmConfig sensorAlarmConfig) {
                invoke2(sensorAlarmConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SensorAlarmConfig alarmConfigure) {
                kotlin.jvm.internal.j.h(alarmConfigure, "alarmConfigure");
                this.this$0.mSensorAlarmConfigLiveData.postValue(alarmConfigure);
            }
        };
        ze0.q<SensorAlarmConfig> qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.m2
            @Override // df0.g
            public final void accept(Object obj) {
                SensorRepository.w5(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getSensorAlarmConfig…gure)\n            }\n    }");
        return qVarG;
    }

    public final LiveData<SensorAlarmConfig> x5() {
        return this.sensorAlarmConfigLiveData;
    }

    public final MutableLiveData<THSHistoryDataResult> y5() {
        return this.thsHistoryDataLiveData;
    }

    public final void z5(ComfortTempConfigParams config) {
        kotlin.jvm.internal.j.h(config, "config");
        this.mComfortTempConfigLiveData.setValue(config);
    }
}

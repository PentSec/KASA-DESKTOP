package com.tplink.libtapoiotapi.repository.child;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.cloud.define.CloudException;
import com.tplink.iot.cloud.bean.thing.common.ThingShadowState;
import com.tplink.iot.cloud.bean.thing.result.DetailReportsResult;
import com.tplink.iot.cloud.bean.thing.result.EditSchedule;
import com.tplink.iot.cloud.bean.thing.result.GetScheduleRulesRequestParams;
import com.tplink.iot.cloud.bean.thing.result.OverallReportsResult;
import com.tplink.iot.cloud.bean.thing.result.RequestParams;
import com.tplink.iot.cloud.bean.thing.result.Schedule;
import com.tplink.iot.cloud.bean.thing.result.SmartControlSchedule;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleInfo;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules;
import com.tplink.iot.cloud.bean.thing.result.ThingHistoryDataResult;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowResult;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.bean.sub.params.SubDeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.sub.result.SubDeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.BoostGetBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.BoostSetBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.BoundTRVInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ChildProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.DefaultBoostTimeBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.DefaultHoldOnTimeBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.FrostProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.HiddenStatusBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.HoldOnGetBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.HoldOnSetBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.LocalPast24hTempAndHumidityData;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.NightModeInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.RemoveScaleInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ScreenSettingBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ShutdownInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TRVCacheDataBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TRVEarlyStartBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TempHumidityAlertMainSwitchBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TemperatureCorrectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.WindowOpenDetectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.params.TemperatureOffsetParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.params.TemperatureRangeParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.params.TemperatureUnitParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.result.ProgressCalibrationInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.result.RemoveScaleStatusResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.result.TRVTemperatureRecordsResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: TRVRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Ð\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 æ\u00012\u00020\u0001:\u0002ç\u0001B\u0013\u0012\b\u0010ã\u0001\u001a\u00030â\u0001¢\u0006\u0006\bä\u0001\u0010å\u0001J2\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0002J\u0012\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e*\u00020\rH\u0002J\u000e\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011J\u000e\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011J\u001a\u0010\u0019\u001a\u00020\t2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015J\u0006\u0010\u001a\u001a\u00020\tJ\u000e\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\bJ\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dJ\u0006\u0010 \u001a\u00020\u000bJ\u000e\u0010!\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001eJ\u000e\u0010\"\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001eJ\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001dJ\u000e\u0010%\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020#J\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u001dJ\u000e\u0010(\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020&J\u000e\u0010+\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020)J\u000e\u0010-\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020,J\f\u0010.\u001a\b\u0012\u0004\u0012\u00020,0\u001dJ\u000e\u00100\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020/J\u000e\u00102\u001a\u00020\t2\u0006\u0010\u001b\u001a\u000201J\u000e\u00103\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\bJ\f\u00104\u001a\b\u0012\u0004\u0012\u0002010\u001dJ\u0006\u00105\u001a\u00020\u000bJ\f\u00107\u001a\b\u0012\u0004\u0012\u0002060\u001dJ\u000e\u00108\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u000206J\f\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u001dJ\f\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\u001dJ\u0006\u0010=\u001a\u00020\u000bJ\u000e\u0010>\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020;J\u0006\u0010?\u001a\u00020\u000bJ\u000e\u0010A\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020@J\u000e\u0010C\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020BJ\u000e\u0010E\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020DJ\u000e\u0010G\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020FJ\u000e\u0010I\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020HJ\u0006\u0010J\u001a\u00020\u000bJ\f\u0010L\u001a\b\u0012\u0004\u0012\u00020K0\u001dJ\f\u0010N\u001a\b\u0012\u0004\u0012\u00020M0\u001dJ\u0006\u0010O\u001a\u00020\u000bJ\u000e\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010P0\u001dJ\u000e\u0010R\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020PJ\u000e\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010S0\u001dJ\u000e\u0010U\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020SJ\u000e\u0010V\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020SJ\u000e\u0010X\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010W0\u001dJ\u000e\u0010Y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010W0\u001dJ\u0016\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010[0\u001d2\u0006\u0010\u001b\u001a\u00020ZJ\u000e\u0010^\u001a\u00020\u000b2\u0006\u0010]\u001a\u00020WJ\u000e\u0010`\u001a\u00020\u000b2\u0006\u0010_\u001a\u00020[J\u0006\u0010a\u001a\u00020\u000bJ\u000e\u0010c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020bJ\u000e\u0010d\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020ZJ\u000e\u0010f\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020eJ\u000e\u0010g\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020eJ\u000e\u0010i\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020hJ\f\u0010k\u001a\b\u0012\u0004\u0012\u00020j0\u001dJ\u0006\u0010m\u001a\u00020lJ\u000e\u0010o\u001a\u00020\u000b2\u0006\u0010n\u001a\u00020lJ\u0006\u0010p\u001a\u00020lJ\u0006\u0010q\u001a\u00020lJ\u000e\u0010r\u001a\u00020\u000b2\u0006\u0010n\u001a\u00020lJ\u0014\u0010u\u001a\b\u0012\u0004\u0012\u00020t0\u001d2\u0006\u0010s\u001a\u00020\u0011J\f\u0010v\u001a\b\u0012\u0004\u0012\u00020t0\u001dR\u001c\u0010z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u001c\u0010|\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010yR\u001c\u0010~\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010yR\u001d\u0010\u0080\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001060w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010yR\u001e\u0010\u0082\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001090w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010yR\u001e\u0010\u0084\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010@0w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010yR\u001e\u0010\u0086\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010;0w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010yR\u001e\u0010\u0088\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010yR%\u0010\u008e\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010H0\u0089\u00018\u0006¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001e\u0010\u0090\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010K0w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010yR%\u0010\u0093\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010K0\u0089\u00018\u0006¢\u0006\u0010\n\u0006\b\u0091\u0001\u0010\u008b\u0001\u001a\u0006\b\u0092\u0001\u0010\u008d\u0001R\u001e\u0010\u0095\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010M0w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010yR%\u0010\u0098\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010M0\u0089\u00018\u0006¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u008b\u0001\u001a\u0006\b\u0097\u0001\u0010\u008d\u0001R\u001e\u0010\u009a\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010P0w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0099\u0001\u0010yR\u001e\u0010\u009c\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010S0w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009b\u0001\u0010yR\u001e\u0010\u009e\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010S0w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009d\u0001\u0010yR\u001e\u0010 \u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010b0w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009f\u0001\u0010yR\u001e\u0010¢\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010[0w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¡\u0001\u0010yR\u001e\u0010¤\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b£\u0001\u0010yR\u001f\u0010§\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010¥\u00010w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¦\u0001\u0010yR%\u0010ª\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030¨\u0001\u0018\u00010\u000e0w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b©\u0001\u0010yR\u001c\u0010¬\u0001\u001a\b\u0012\u0004\u0012\u00020,0w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b«\u0001\u0010yR!\u0010°\u0001\u001a\b\u0012\u0004\u0012\u00020,0w8\u0006¢\u0006\u000f\n\u0005\b\u00ad\u0001\u0010y\u001a\u0006\b®\u0001\u0010¯\u0001R\u001c\u0010²\u0001\u001a\b\u0012\u0004\u0012\u0002010w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b±\u0001\u0010yR!\u0010µ\u0001\u001a\b\u0012\u0004\u0012\u0002010w8\u0006¢\u0006\u000f\n\u0005\b³\u0001\u0010y\u001a\u0006\b´\u0001\u0010¯\u0001R\u001d\u0010¸\u0001\u001a\t\u0012\u0005\u0012\u00030¶\u00010w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b·\u0001\u0010yR\"\u0010»\u0001\u001a\t\u0012\u0005\u0012\u00030¶\u00010w8\u0006¢\u0006\u000f\n\u0005\b¹\u0001\u0010y\u001a\u0006\bº\u0001\u0010¯\u0001R\u001e\u0010½\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010j0w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¼\u0001\u0010yR\u001c\u0010¿\u0001\u001a\b\u0012\u0004\u0012\u00020l0w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¾\u0001\u0010yR\u001d\u0010Á\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u0089\u00018F¢\u0006\b\u001a\u0006\bÀ\u0001\u0010\u008d\u0001R\u001d\u0010Ã\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010#0\u0089\u00018F¢\u0006\b\u001a\u0006\bÂ\u0001\u0010\u008d\u0001R\u001d\u0010Å\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010&0\u0089\u00018F¢\u0006\b\u001a\u0006\bÄ\u0001\u0010\u008d\u0001R\u001d\u0010Ç\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u0001060\u0089\u00018F¢\u0006\b\u001a\u0006\bÆ\u0001\u0010\u008d\u0001R\u001d\u0010É\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u0001090\u0089\u00018F¢\u0006\b\u001a\u0006\bÈ\u0001\u0010\u008d\u0001R\u001d\u0010Ë\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010@0\u0089\u00018F¢\u0006\b\u001a\u0006\bÊ\u0001\u0010\u008d\u0001R\u001d\u0010Í\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010;0\u0089\u00018F¢\u0006\b\u001a\u0006\bÌ\u0001\u0010\u008d\u0001R\u001d\u0010Ï\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010P0\u0089\u00018F¢\u0006\b\u001a\u0006\bÎ\u0001\u0010\u008d\u0001R\u001d\u0010Ñ\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010S0\u0089\u00018F¢\u0006\b\u001a\u0006\bÐ\u0001\u0010\u008d\u0001R\u001d\u0010Ó\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010S0\u0089\u00018F¢\u0006\b\u001a\u0006\bÒ\u0001\u0010\u008d\u0001R\u001d\u0010Õ\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010b0\u0089\u00018F¢\u0006\b\u001a\u0006\bÔ\u0001\u0010\u008d\u0001R\u001d\u0010×\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010[0\u0089\u00018F¢\u0006\b\u001a\u0006\bÖ\u0001\u0010\u008d\u0001R\u001c\u0010Ù\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170w8F¢\u0006\b\u001a\u0006\bØ\u0001\u0010¯\u0001R\u001e\u0010Û\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¥\u00010\u0089\u00018F¢\u0006\b\u001a\u0006\bÚ\u0001\u0010\u008d\u0001R#\u0010Ý\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030¨\u0001\u0018\u00010\u000e0w8F¢\u0006\b\u001a\u0006\bÜ\u0001\u0010¯\u0001R\u001c\u0010ß\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010j0w8F¢\u0006\b\u001a\u0006\bÞ\u0001\u0010¯\u0001R\u001a\u0010á\u0001\u001a\b\u0012\u0004\u0012\u00020l0w8F¢\u0006\b\u001a\u0006\bà\u0001\u0010¯\u0001¨\u0006è\u0001"}, d2 = {"Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", "Lcom/tplink/libtapoiotapi/repository/child/AbstractSubThingRepository;", "", FirebaseAnalytics.Param.METHOD, "Lkotlin/Function0;", "", "paramBuilder", "Lkotlin/Function1;", "Lcom/tplink/libtapoiotnetwork/bean/sub/params/SubDeviceInfoParams;", "Lpf0/j;", "deviceInfoParamsBuilder", "Lze0/a;", "b9", "Lcom/tplink/iot/cloud/bean/thing/result/ThingShadowResult;", "", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTRVState;", "L8", "", "value", "v9", "S8", "Ljava/util/HashMap;", "", "Lcom/tplink/iot/cloud/bean/thing/result/DetailReportsResult;", "mLocalCacheReport", "O8", "M8", "params", "f9", "Lze0/q;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/TRVEarlyStartBean;", "W6", "Z6", "g9", "k9", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ChildProtectionBean;", "M6", "X8", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/FrostProtectionBean;", "d7", "p9", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/BoostSetBean;", "boostParams", "Q8", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/BoostGetBean;", "w9", "C6", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/HoldOnSetBean;", "t9", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/HoldOnGetBean;", "y9", "x9", "h7", "m8", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ShutdownInfoBean;", "S7", "L9", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/result/TRVTemperatureRecordsResult;", "A8", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/TemperatureCorrectionBean;", "v8", "q8", "Z9", "E8", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/WindowOpenDetectionBean;", "qa", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/params/TemperatureOffsetParams;", "ga", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/params/TemperatureUnitParams;", "ma", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/params/TemperatureRangeParams;", "ja", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/RemoveScaleInfoBean;", "D9", "I8", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/result/RemoveScaleStatusResult;", "E7", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/result/ProgressCalibrationInfoResult;", "x7", "ua", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ScreenSettingBean;", "O7", "H9", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/NightModeInfo;", "n7", "z9", "o9", "Lcom/tplink/iot/cloud/bean/thing/result/SmartControlSchedule;", "W7", "a8", "Lcom/tplink/iot/cloud/bean/thing/result/GetScheduleRulesRequestParams;", "Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleRules;", "i8", "smartControlSchedule", "S9", "scheduleRules", "Q9", "e8", "Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleInfo;", "V9", "J7", "Lcom/tplink/iot/cloud/bean/thing/result/RequestParams;", "S6", "s7", "Lcom/tplink/iot/cloud/bean/thing/result/EditSchedule;", "w6", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/BoundTRVInfo;", "H6", "", "L6", PreviewAudio.AUDIO_ENABLE, "T8", "m7", "z8", "da", FirebaseAnalytics.Param.INDEX, "Lcom/tplink/iot/cloud/bean/thing/result/ThingHistoryDataResult;", "Q6", "A6", "Landroidx/lifecycle/MutableLiveData;", "r", "Landroidx/lifecycle/MutableLiveData;", "mEarlyStartLiveData", "s", "mChildProtectionLiveData", "t", "mFrostProtectionLiveData", "u", "mShutdownInfoLiveData", "v", "mTemperatureRecordsLiveData", "w", "mWindowOpenDetectionInfoLiveData", "x", "mTempCorrectionInfoLiveData", "y", "mRemoveScaleInfoLiveData", "Landroidx/lifecycle/LiveData;", "z", "Landroidx/lifecycle/LiveData;", "D7", "()Landroidx/lifecycle/LiveData;", "removeScaleInfoLiveData", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "mRemoveScaleStatusLiveData", "B", "I7", "removeScaleStatusLiveData", "C", "mProgressCalibrationInfoLiveData", "D", "C7", "progressCalibrationInfoLiveData", ExifInterface.LONGITUDE_EAST, "mScreenSettingLiveData", "F", "mNightModeInfoLiveData", "G", "mNightModeInfoEditLiveData", "H", "mSmartControlScheduleModeLiveData", "I", "mScheduleRulesLiveData", "J", "mDetailReportsLiveData", "Lcom/tplink/iot/cloud/bean/thing/result/OverallReportsResult;", "K", "mOverallReportsLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/TRVCacheDataBean;", "L", "mLocalCacheDetailReportLiveData", "M", "_boostInfoLiveData", "N", "F6", "()Landroidx/lifecycle/MutableLiveData;", "boostInfoLiveData", "O", "_holdOnInfoLiveData", "P", "k7", "holdOnInfoLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/LocalPast24hTempAndHumidityData;", "Q", "_past24HourReportLiveData", "R", "w7", "past24HourReportLiveData", ExifInterface.LATITUDE_SOUTH, "mBoundTRVDeviceInfoLiveData", ExifInterface.GPS_DIRECTION_TRUE, "mBoundDevicesHiddenStatusLiveData", "c7", "earlyStartLiveData", "P6", "childProtectionLiveData", "g7", "frostProtectionLiveData", "V7", "shutdownInfoLiveData", "D8", "temperatureRecordsLiveData", "H8", "windowOpenDetectionInfoLiveData", "u8", "tempCorrectionInfoLivedata", "R7", "screenSettingLiveData", "r7", "nightModeInfoLiveData", "q7", "nightModeInfoEditLiveData", "h8", "smartControlScheduleInfoLiveData", "N7", "scheduleRulesLiveData", "V6", "detailReportsLiveData", "v7", "overallReportsLiveData", "l7", "localCacheDetailReportLiveData", "K6", "boundTRVDeviceInfoLiveData", "G6", "boundDevicesHiddenStatusLiveData", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "<init>", "(Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "U", "a", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TRVRepository extends AbstractSubThingRepository {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final MutableLiveData<RemoveScaleStatusResult> mRemoveScaleStatusLiveData;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final LiveData<RemoveScaleStatusResult> removeScaleStatusLiveData;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final MutableLiveData<ProgressCalibrationInfoResult> mProgressCalibrationInfoLiveData;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final LiveData<ProgressCalibrationInfoResult> progressCalibrationInfoLiveData;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final MutableLiveData<ScreenSettingBean> mScreenSettingLiveData;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final MutableLiveData<NightModeInfo> mNightModeInfoLiveData;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final MutableLiveData<NightModeInfo> mNightModeInfoEditLiveData;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final MutableLiveData<SmartControlScheduleInfo> mSmartControlScheduleModeLiveData;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final MutableLiveData<SmartControlScheduleRules> mScheduleRulesLiveData;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final MutableLiveData<DetailReportsResult> mDetailReportsLiveData;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private final MutableLiveData<OverallReportsResult> mOverallReportsLiveData;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final MutableLiveData<List<TRVCacheDataBean>> mLocalCacheDetailReportLiveData;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final MutableLiveData<BoostGetBean> _boostInfoLiveData;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final MutableLiveData<BoostGetBean> boostInfoLiveData;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private final MutableLiveData<HoldOnGetBean> _holdOnInfoLiveData;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final MutableLiveData<HoldOnGetBean> holdOnInfoLiveData;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final MutableLiveData<LocalPast24hTempAndHumidityData> _past24HourReportLiveData;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private final MutableLiveData<LocalPast24hTempAndHumidityData> past24HourReportLiveData;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private final MutableLiveData<BoundTRVInfo> mBoundTRVDeviceInfoLiveData;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> mBoundDevicesHiddenStatusLiveData;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<TRVEarlyStartBean> mEarlyStartLiveData;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<ChildProtectionBean> mChildProtectionLiveData;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<FrostProtectionBean> mFrostProtectionLiveData;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<ShutdownInfoBean> mShutdownInfoLiveData;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<TRVTemperatureRecordsResult> mTemperatureRecordsLiveData;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<WindowOpenDetectionBean> mWindowOpenDetectionInfoLiveData;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<TemperatureCorrectionBean> mTempCorrectionInfoLiveData;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<RemoveScaleInfoBean> mRemoveScaleInfoLiveData;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final LiveData<RemoveScaleInfoBean> removeScaleInfoLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TRVRepository(ThingContext thingContext) {
        super(thingContext, IoTSubDevice.class, SubDeviceRunningInfoResult.class);
        kotlin.jvm.internal.j.h(thingContext, "thingContext");
        this.mEarlyStartLiveData = new MutableLiveData<>();
        this.mChildProtectionLiveData = new MutableLiveData<>();
        this.mFrostProtectionLiveData = new MutableLiveData<>();
        this.mShutdownInfoLiveData = new MutableLiveData<>();
        this.mTemperatureRecordsLiveData = new MutableLiveData<>();
        this.mWindowOpenDetectionInfoLiveData = new MutableLiveData<>();
        this.mTempCorrectionInfoLiveData = new MutableLiveData<>();
        MutableLiveData<RemoveScaleInfoBean> mutableLiveData = new MutableLiveData<>();
        this.mRemoveScaleInfoLiveData = mutableLiveData;
        this.removeScaleInfoLiveData = mutableLiveData;
        MutableLiveData<RemoveScaleStatusResult> mutableLiveData2 = new MutableLiveData<>();
        this.mRemoveScaleStatusLiveData = mutableLiveData2;
        this.removeScaleStatusLiveData = mutableLiveData2;
        MutableLiveData<ProgressCalibrationInfoResult> mutableLiveData3 = new MutableLiveData<>();
        this.mProgressCalibrationInfoLiveData = mutableLiveData3;
        this.progressCalibrationInfoLiveData = mutableLiveData3;
        this.mScreenSettingLiveData = new MutableLiveData<>();
        this.mNightModeInfoLiveData = new MutableLiveData<>();
        this.mNightModeInfoEditLiveData = new MutableLiveData<>();
        this.mSmartControlScheduleModeLiveData = new MutableLiveData<>();
        this.mScheduleRulesLiveData = new MutableLiveData<>();
        this.mDetailReportsLiveData = new MutableLiveData<>();
        this.mOverallReportsLiveData = new MutableLiveData<>();
        this.mLocalCacheDetailReportLiveData = new MutableLiveData<>();
        MutableLiveData<BoostGetBean> mutableLiveData4 = new MutableLiveData<>();
        this._boostInfoLiveData = mutableLiveData4;
        this.boostInfoLiveData = mutableLiveData4;
        MutableLiveData<HoldOnGetBean> mutableLiveData5 = new MutableLiveData<>();
        this._holdOnInfoLiveData = mutableLiveData5;
        this.holdOnInfoLiveData = mutableLiveData5;
        MutableLiveData<LocalPast24hTempAndHumidityData> mutableLiveData6 = new MutableLiveData<>();
        this._past24HourReportLiveData = mutableLiveData6;
        this.past24HourReportLiveData = mutableLiveData6;
        this.mBoundTRVDeviceInfoLiveData = new MutableLiveData<>();
        this.mBoundDevicesHiddenStatusLiveData = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t A9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B6(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t B8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t D6(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E6(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t E9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t F7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t F8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t I6(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t I9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J6(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t J8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t K7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<EnumTRVState> L8(ThingShadowResult thingShadowResult) {
        EnumTRVState enumTRVStateA;
        Map<String, Object> reported;
        ThingShadowState state = thingShadowResult.getState();
        Object obj = (state == null || (reported = state.getReported()) == null) ? null : reported.get("trv_states");
        ArrayList arrayList = obj instanceof ArrayList ? (ArrayList) obj : null;
        if (arrayList == null) {
            return kotlin.collections.r.i();
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if ((obj2 instanceof String) && (enumTRVStateA = EnumTRVState.INSTANCE.a((String) obj2)) != null) {
                arrayList2.add(enumTRVStateA);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean M7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t M9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t N6(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O6(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O9(TRVRepository this$0, ShutdownInfoBean params) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(params, "$params");
        this$0.mShutdownInfoLiveData.postValue(params);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t P7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R6(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t R8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e R9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T6(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t T7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t T9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U6(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t U8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e U9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V8(TRVRepository this$0, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mBoundDevicesHiddenStatusLiveData.postValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t W9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t X6(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t X7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y6(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t Y8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t Z7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t a7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t aa(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t b8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    private final ze0.a b9(String str, yf0.a<? extends Object> aVar, yf0.l<? super SubDeviceInfoParams, pf0.j> lVar) {
        final SubDeviceInfoParams subDeviceInfoParams = new SubDeviceInfoParams();
        lVar.invoke(subDeviceInfoParams);
        ze0.a aVarB0 = postRequest(str, aVar.invoke(), Boolean.class).b0();
        final yf0.l<Throwable, ze0.e> lVar2 = new yf0.l<Throwable, ze0.e>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setDeviceInfo$1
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
        ze0.a aVarX = aVarB0.x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.i6
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.c9(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setDeviceInfo$2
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
        ze0.a aVarL = aVarX.m(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.m6
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.d9(lVar3, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.child.n6
            @Override // df0.a
            public final void run() {
                TRVRepository.e9(this.f67293a, subDeviceInfoParams);
            }
        });
        kotlin.jvm.internal.j.g(aVarL, "private fun setDeviceInf…rams)\n            }\n    }");
        return aVarL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ba(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e c9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ca(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t d8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t e7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e9(TRVRepository this$0, SubDeviceInfoParams deviceInfoParams) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(deviceInfoParams, "$deviceInfoParams");
        this$0.postDeviceInfoData(deviceInfoParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t ea(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t f8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fa(TRVRepository this$0, TempHumidityAlertMainSwitchBean params) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(params, "$params");
        this$0.f67060o.postValue(params);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e ha(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t i7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ia(TRVRepository this$0, SubDeviceInfoParams deviceInfoParams) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(deviceInfoParams, "$deviceInfoParams");
        this$0.postDeviceInfoData(deviceInfoParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t j9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t k8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e ka(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t l9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void la(TRVRepository this$0, SubDeviceInfoParams deviceInfoParams) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(deviceInfoParams, "$deviceInfoParams");
        this$0.postDeviceInfoData(deviceInfoParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t n8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e na(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t o7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oa(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pa(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t q9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t r8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t ra(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sa(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ta(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t u9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t va(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t w8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wa(TRVRepository this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mProgressCalibrationInfoLiveData.postValue(new ProgressCalibrationInfoResult(1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t x6(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y6(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t y7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z6(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t z7(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    public final ze0.q<ThingHistoryDataResult> A6() {
        ze0.q<ThingHistoryDataResult> qVarZ = this.mThingCloudRepository.Z(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), "temp-hmdt-heat", "DAY,MONTH,YEAR", -1L, 0);
        final TRVRepository$getAllHistoryData$1 tRVRepository$getAllHistoryData$1 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getAllHistoryData$1
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.b("getAllHistoryData Fail: " + th2);
            }
        };
        ze0.q<ThingHistoryDataResult> qVarE = qVarZ.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.t7
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.B6(tRVRepository$getAllHistoryData$1, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "mThingCloudRepository.ge…Fail: $it\")\n            }");
        return qVarE;
    }

    public final ze0.q<TRVTemperatureRecordsResult> A8() {
        ze0.q qVarPostRequest = postRequest("get_temperature_records", TRVTemperatureRecordsResult.class);
        final TRVRepository$getTemperatureRecords$1 tRVRepository$getTemperatureRecords$1 = new TRVRepository$getTemperatureRecords$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.o6
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.B8(tRVRepository$getTemperatureRecords$1, obj);
            }
        });
        final yf0.l<TRVTemperatureRecordsResult, pf0.j> lVar = new yf0.l<TRVTemperatureRecordsResult, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getTemperatureRecords$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(TRVTemperatureRecordsResult tRVTemperatureRecordsResult) {
                invoke2(tRVTemperatureRecordsResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(TRVTemperatureRecordsResult tRVTemperatureRecordsResult) {
                this.this$0.mTemperatureRecordsLiveData.postValue(tRVTemperatureRecordsResult);
            }
        };
        ze0.q<TRVTemperatureRecordsResult> qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.p6
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.C8(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getTemperatureRecord…ata.postValue(it) }\n    }");
        return qVarG;
    }

    public final ze0.q<BoostGetBean> C6() {
        ze0.q qVarPostRequest = postRequest("get_boost_info", BoostGetBean.class);
        final TRVRepository$getBoostInfo$1 tRVRepository$getBoostInfo$1 = new TRVRepository$getBoostInfo$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.m8
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.D6(tRVRepository$getBoostInfo$1, obj);
            }
        });
        final yf0.l<BoostGetBean, pf0.j> lVar = new yf0.l<BoostGetBean, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getBoostInfo$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BoostGetBean boostGetBean) {
                invoke2(boostGetBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BoostGetBean boostGetBean) {
                this.this$0._boostInfoLiveData.postValue(boostGetBean);
            }
        };
        ze0.q<BoostGetBean> qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.x8
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.E6(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getBoostInfo(): Obse…ata.postValue(it) }\n    }");
        return qVarG;
    }

    public final LiveData<ProgressCalibrationInfoResult> C7() {
        return this.progressCalibrationInfoLiveData;
    }

    public final LiveData<RemoveScaleInfoBean> D7() {
        return this.removeScaleInfoLiveData;
    }

    public final LiveData<TRVTemperatureRecordsResult> D8() {
        return this.mTemperatureRecordsLiveData;
    }

    public final ze0.a D9(final RemoveScaleInfoBean params) {
        kotlin.jvm.internal.j.h(params, "params");
        final RemoveScaleInfoBean value = this.mRemoveScaleInfoLiveData.getValue();
        ze0.q qVarPostRequest = postRequest("set_remove_scale_info", params, Boolean.class);
        final TRVRepository$setRemoveScaleInfo$1 tRVRepository$setRemoveScaleInfo$1 = new TRVRepository$setRemoveScaleInfo$1(this, params);
        ze0.a aVarB0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.d8
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.E9(tRVRepository$setRemoveScaleInfo$1, obj);
            }
        }).b0();
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setRemoveScaleInfo$2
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
                this.this$0.mRemoveScaleInfoLiveData.postValue(params);
            }
        };
        ze0.a aVarO = aVarB0.o(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.e8
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.F9(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setRemoveScaleInfo$3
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
                RemoveScaleInfoBean removeScaleInfoBean = value;
                if (removeScaleInfoBean != null) {
                    this.mRemoveScaleInfoLiveData.postValue(removeScaleInfoBean);
                }
            }
        };
        ze0.a aVarM = aVarO.m(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.f8
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.G9(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "fun setRemoveScaleInfo(p…eData::postValue) }\n    }");
        return aVarM;
    }

    public final ze0.q<RemoveScaleStatusResult> E7() {
        ze0.q qVarPostRequest = postRequest("get_remove_scale_status", RemoveScaleStatusResult.class);
        final TRVRepository$getRemoveScaleStatus$1 tRVRepository$getRemoveScaleStatus$1 = new TRVRepository$getRemoveScaleStatus$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.q8
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.F7(tRVRepository$getRemoveScaleStatus$1, obj);
            }
        });
        final yf0.l<RemoveScaleStatusResult, pf0.j> lVar = new yf0.l<RemoveScaleStatusResult, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getRemoveScaleStatus$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RemoveScaleStatusResult removeScaleStatusResult) {
                invoke2(removeScaleStatusResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RemoveScaleStatusResult removeScaleStatusResult) {
                this.this$0.mRemoveScaleStatusLiveData.postValue(removeScaleStatusResult);
            }
        };
        ze0.q qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.r8
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.G7(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getRemoveScaleStatus$3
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
                this.this$0.mRemoveScaleStatusLiveData.postValue(new RemoveScaleStatusResult(0));
            }
        };
        ze0.q<RemoveScaleStatusResult> qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.s8
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.H7(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun getRemoveScaleStatus…    )\n            }\n    }");
        return qVarE;
    }

    public final ze0.a E8() {
        ze0.q qVarPostRequest = postRequest("get_window_open_detection", WindowOpenDetectionBean.class);
        final TRVRepository$getWindowOpenDetectionInfo$1 tRVRepository$getWindowOpenDetectionInfo$1 = new TRVRepository$getWindowOpenDetectionInfo$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.n7
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.F8(tRVRepository$getWindowOpenDetectionInfo$1, obj);
            }
        });
        final yf0.l<WindowOpenDetectionBean, pf0.j> lVar = new yf0.l<WindowOpenDetectionBean, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getWindowOpenDetectionInfo$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(WindowOpenDetectionBean windowOpenDetectionBean) {
                invoke2(windowOpenDetectionBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(WindowOpenDetectionBean windowOpenDetectionBean) {
                this.this$0.mWindowOpenDetectionInfoLiveData.postValue(windowOpenDetectionBean);
            }
        };
        ze0.a aVarB0 = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.o7
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.G8(lVar, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun getWindowOpenDetecti…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final MutableLiveData<BoostGetBean> F6() {
        return this.boostInfoLiveData;
    }

    public final MutableLiveData<Boolean> G6() {
        return this.mBoundDevicesHiddenStatusLiveData;
    }

    public final ze0.q<BoundTRVInfo> H6() {
        ze0.q qVarPostRequest = postRequest("get_bound_device_info", BoundTRVInfo.class);
        final TRVRepository$getBoundTRVDeviceInfo$1 tRVRepository$getBoundTRVDeviceInfo$1 = new TRVRepository$getBoundTRVDeviceInfo$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.q6
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.I6(tRVRepository$getBoundTRVDeviceInfo$1, obj);
            }
        });
        final yf0.l<BoundTRVInfo, pf0.j> lVar = new yf0.l<BoundTRVInfo, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getBoundTRVDeviceInfo$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BoundTRVInfo boundTRVInfo) {
                invoke2(boundTRVInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BoundTRVInfo boundTRVInfo) {
                this.this$0.mBoundTRVDeviceInfoLiveData.postValue(boundTRVInfo);
                this.this$0.mBoundDevicesHiddenStatusLiveData.postValue(boundTRVInfo.getHidden());
            }
        };
        ze0.q<BoundTRVInfo> qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.r6
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.J6(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getBoundTRVDeviceInf…dden)\n            }\n    }");
        return qVarG;
    }

    public final LiveData<WindowOpenDetectionBean> H8() {
        return this.mWindowOpenDetectionInfoLiveData;
    }

    public final ze0.a H9(final ScreenSettingBean params) {
        kotlin.jvm.internal.j.h(params, "params");
        final ScreenSettingBean value = this.mScreenSettingLiveData.getValue();
        ze0.q qVarPostRequest = postRequest("set_screen_setting_info", params, Boolean.class);
        final TRVRepository$setScreenSettingInfo$1 tRVRepository$setScreenSettingInfo$1 = new TRVRepository$setScreenSettingInfo$1(this, params);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.x7
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.I9(tRVRepository$setScreenSettingInfo$1, obj);
            }
        });
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setScreenSettingInfo$2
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
                this.this$0.mScreenSettingLiveData.postValue(params);
            }
        };
        ze0.q qVarH = qVarQ0.H(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.y7
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.J9(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setScreenSettingInfo$3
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
                ScreenSettingBean screenSettingBean = value;
                if (screenSettingBean != null) {
                    this.mScreenSettingLiveData.postValue(screenSettingBean);
                }
            }
        };
        ze0.a aVarB0 = qVarH.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.z7
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.K9(lVar2, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setScreenSettingInfo…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final LiveData<RemoveScaleStatusResult> I7() {
        return this.removeScaleStatusLiveData;
    }

    public final ze0.a I8() {
        ze0.q qVarPostRequest = postRequest("remove_scale", null, Boolean.class);
        final TRVRepository$removeScaleImmediately$1 tRVRepository$removeScaleImmediately$1 = new TRVRepository$removeScaleImmediately$1(this);
        ze0.a aVarB0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.v5
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.J8(tRVRepository$removeScaleImmediately$1, obj);
            }
        }).b0();
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$removeScaleImmediately$2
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
                RemoveScaleStatusResult removeScaleStatusResultCopy;
                RemoveScaleStatusResult removeScaleStatusResult = (RemoveScaleStatusResult) this.this$0.mRemoveScaleStatusLiveData.getValue();
                if (removeScaleStatusResult == null || (removeScaleStatusResultCopy = removeScaleStatusResult.copy(0)) == null) {
                    return;
                }
                this.this$0.mRemoveScaleStatusLiveData.postValue(removeScaleStatusResultCopy);
            }
        };
        ze0.a aVarM = aVarB0.m(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.w5
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.K8(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "fun removeScaleImmediate…alue)\n            }\n    }");
        return aVarM;
    }

    public final ze0.a J7(final GetScheduleRulesRequestParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ze0.q qVarPostRequest = postRequest("get_sc_schedule_rules", params, SmartControlScheduleRules.class);
        final TRVRepository$getScheduleRules$1 tRVRepository$getScheduleRules$1 = new TRVRepository$getScheduleRules$1(this, params);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.da
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.K7(tRVRepository$getScheduleRules$1, obj);
            }
        });
        final yf0.l<SmartControlScheduleRules, pf0.j> lVar = new yf0.l<SmartControlScheduleRules, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getScheduleRules$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SmartControlScheduleRules smartControlScheduleRules) throws CloudException {
                invoke2(smartControlScheduleRules);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void invoke2(com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules r3) throws com.tplink.cloud.define.CloudException {
                /*
                    r2 = this;
                    kotlin.jvm.internal.Ref$ObjectRef<com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules> r0 = r1
                    T r0 = r0.element
                    if (r0 == 0) goto L35
                    com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules r0 = (com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules) r0
                    if (r0 == 0) goto Lf
                    java.lang.String r0 = r0.getScheduleMode()
                    goto L10
                Lf:
                    r0 = 0
                L10:
                    java.lang.String r1 = r3.getScheduleMode()
                    boolean r0 = kotlin.jvm.internal.j.c(r0, r1)
                    if (r0 != 0) goto L1b
                    goto L35
                L1b:
                    java.util.List r3 = r3.getScheduleList()
                    if (r3 == 0) goto L39
                    kotlin.jvm.internal.Ref$ObjectRef<com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules> r0 = r1
                    T r0 = r0.element
                    com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules r0 = (com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules) r0
                    if (r0 == 0) goto L39
                    java.util.List r0 = r0.getScheduleList()
                    if (r0 == 0) goto L39
                    java.util.Collection r3 = (java.util.Collection) r3
                    r0.addAll(r3)
                    goto L39
                L35:
                    kotlin.jvm.internal.Ref$ObjectRef<com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules> r0 = r1
                    r0.element = r3
                L39:
                    kotlin.jvm.internal.Ref$ObjectRef<com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules> r3 = r1
                    T r3 = r3.element
                    com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules r3 = (com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules) r3
                    r0 = 0
                    if (r3 == 0) goto L4d
                    java.util.List r3 = r3.getScheduleList()
                    if (r3 == 0) goto L4d
                    int r3 = r3.size()
                    goto L4e
                L4d:
                    r3 = r0
                L4e:
                    kotlin.jvm.internal.Ref$ObjectRef<com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules> r1 = r1
                    T r1 = r1.element
                    com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules r1 = (com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules) r1
                    if (r1 == 0) goto L60
                    java.lang.Integer r1 = r1.getSum()
                    if (r1 == 0) goto L60
                    int r0 = r1.intValue()
                L60:
                    if (r3 < r0) goto L70
                    com.tplink.libtapoiotapi.repository.child.TRVRepository r3 = r3
                    androidx.lifecycle.MutableLiveData r3 = com.tplink.libtapoiotapi.repository.child.TRVRepository.e6(r3)
                    kotlin.jvm.internal.Ref$ObjectRef<com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules> r0 = r1
                    T r0 = r0.element
                    r3.postValue(r0)
                    return
                L70:
                    com.tplink.iot.cloud.bean.thing.result.GetScheduleRulesRequestParams r0 = r2
                    java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                    r0.setStart_index(r3)
                    com.tplink.cloud.define.CloudException r3 = new com.tplink.cloud.define.CloudException
                    r0 = -2
                    java.lang.String r1 = ""
                    r3.<init>(r0, r1)
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtapoiotapi.repository.child.TRVRepository$getScheduleRules$2.invoke2(com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules):void");
            }
        };
        ze0.q qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.n5
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.L7(lVar, obj);
            }
        });
        final TRVRepository$getScheduleRules$3 tRVRepository$getScheduleRules$3 = new yf0.l<Throwable, Boolean>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getScheduleRules$3
            @Override // yf0.l
            public final Boolean invoke(Throwable t11) {
                kotlin.jvm.internal.j.h(t11, "t");
                return Boolean.valueOf((t11 instanceof CloudException) && ((CloudException) t11).getErrCode() == -2);
            }
        };
        ze0.a aVarB0 = qVarG.A0(10L, new df0.n() { // from class: com.tplink.libtapoiotapi.repository.child.o5
            @Override // df0.n
            public final boolean test(Object obj) {
                return TRVRepository.M7(tRVRepository$getScheduleRules$3, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun getScheduleRules(par…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final MutableLiveData<BoundTRVInfo> K6() {
        return this.mBoundTRVDeviceInfoLiveData;
    }

    public final boolean L6() {
        LocalIoTBaseDevice value = getDeviceInfoLiveData().getValue();
        IoTSubDevice ioTSubDevice = value instanceof IoTSubDevice ? (IoTSubDevice) value : null;
        if (ioTSubDevice != null && ioTSubDevice.getHidden()) {
            return true;
        }
        HiddenStatusBean value2 = P1().getValue();
        return (value2 != null && value2.getHidden()) && ((ThingContext) this.mThingContext).getIoTDevice().isDataFromThing();
    }

    public final ze0.a L9(final ShutdownInfoBean params) {
        kotlin.jvm.internal.j.h(params, "params");
        final ShutdownInfoBean value = this.mShutdownInfoLiveData.getValue();
        ze0.q qVarPostRequest = postRequest("set_shutdown_info", params, Boolean.class);
        final TRVRepository$setShutdownInfo$1 tRVRepository$setShutdownInfo$1 = new TRVRepository$setShutdownInfo$1(this, params);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.h9
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.M9(tRVRepository$setShutdownInfo$1, obj);
            }
        });
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setShutdownInfo$2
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
                this.this$0.mShutdownInfoLiveData.postValue(params);
            }
        };
        ze0.q qVarB = qVarQ0.H(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.j9
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.N9(lVar, obj);
            }
        }).B(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.child.k9
            @Override // df0.a
            public final void run() {
                TRVRepository.O9(this.f67255a, params);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setShutdownInfo$4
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
                ShutdownInfoBean shutdownInfoBean = value;
                if (shutdownInfoBean != null) {
                    this.mShutdownInfoLiveData.postValue(shutdownInfoBean);
                }
            }
        };
        ze0.a aVarB0 = qVarB.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.l9
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.P9(lVar2, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setShutdownInfo(para…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.q<ChildProtectionBean> M6() {
        ze0.q qVarPostRequest = postRequest("get_child_protection", ChildProtectionBean.class);
        final TRVRepository$getChildProtectionInfo$1 tRVRepository$getChildProtectionInfo$1 = new TRVRepository$getChildProtectionInfo$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.c7
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.N6(tRVRepository$getChildProtectionInfo$1, obj);
            }
        });
        final yf0.l<ChildProtectionBean, pf0.j> lVar = new yf0.l<ChildProtectionBean, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getChildProtectionInfo$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ChildProtectionBean childProtectionBean) {
                invoke2(childProtectionBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ChildProtectionBean childProtectionBean) {
                this.this$0.mChildProtectionLiveData.postValue(childProtectionBean);
            }
        };
        ze0.q<ChildProtectionBean> qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.d7
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.O6(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getChildProtectionIn…ata.postValue(it) }\n    }");
        return qVarG;
    }

    public final void M8() {
        ze0.q qVarR0 = ze0.q.h0(Boolean.TRUE).R0(jf0.a.c());
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$restoreLocalCacheReportDetail$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                Collection collectionE = w10.d.e(ac0.a.h(u10.a.g().e().getCloudUserName()), "kasa_trv_device_report_detail_cache_list", ((ThingContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mThingContext).getDeviceIdMD5(), TRVCacheDataBean.class);
                if (collectionE == null) {
                    collectionE = new ArrayList();
                }
                this.this$0.mLocalCacheDetailReportLiveData.postValue(collectionE);
            }
        };
        qVarR0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.p7
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.N8(lVar, obj);
            }
        }).L0();
    }

    public final LiveData<SmartControlScheduleRules> N7() {
        return this.mScheduleRulesLiveData;
    }

    public final ze0.q<ScreenSettingBean> O7() {
        ze0.q qVarPostRequest = postRequest("get_screen_setting_info", ScreenSettingBean.class);
        final TRVRepository$getScreenSettingInfo$1 tRVRepository$getScreenSettingInfo$1 = new TRVRepository$getScreenSettingInfo$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.i9
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.P7(tRVRepository$getScreenSettingInfo$1, obj);
            }
        });
        final yf0.l<ScreenSettingBean, pf0.j> lVar = new yf0.l<ScreenSettingBean, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getScreenSettingInfo$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ScreenSettingBean screenSettingBean) {
                invoke2(screenSettingBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ScreenSettingBean screenSettingBean) {
                this.this$0.mScreenSettingLiveData.postValue(screenSettingBean);
            }
        };
        ze0.q<ScreenSettingBean> qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.t9
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.Q7(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getScreenSettingInfo…ata.postValue(it) }\n    }");
        return qVarG;
    }

    public final void O8(final HashMap<Long, DetailReportsResult> mLocalCacheReport) {
        kotlin.jvm.internal.j.h(mLocalCacheReport, "mLocalCacheReport");
        ze0.q qVarR0 = ze0.q.h0(Boolean.TRUE).R0(jf0.a.c());
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$saveReportDetailToCache$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) throws Throwable {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) throws Throwable {
                String strH = ac0.a.h(u10.a.g().e().getCloudUserName());
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<Long, DetailReportsResult> entry : mLocalCacheReport.entrySet()) {
                    arrayList.add(new TRVCacheDataBean(entry.getKey().longValue(), entry.getValue()));
                }
                w10.d.m(strH, arrayList, "kasa_trv_device_report_detail_cache_list", ((ThingContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this).mThingContext).getDeviceIdMD5());
            }
        };
        qVarR0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.k7
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.P8(lVar, obj);
            }
        }).L0();
    }

    public final LiveData<ChildProtectionBean> P6() {
        return this.mChildProtectionLiveData;
    }

    public final ze0.q<ThingHistoryDataResult> Q6(int index) {
        ze0.q<ThingHistoryDataResult> qVarZ = this.mThingCloudRepository.Z(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), "temp-hmdt-heat", "DAY", -1L, Integer.valueOf(index));
        final TRVRepository$getDayHistoryData$1 tRVRepository$getDayHistoryData$1 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getDayHistoryData$1
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.b("getDayHistoryData Fail: " + th2);
            }
        };
        ze0.q<ThingHistoryDataResult> qVarE = qVarZ.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.e6
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.R6(tRVRepository$getDayHistoryData$1, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "mThingCloudRepository.ge…Fail: $it\")\n            }");
        return qVarE;
    }

    public final ze0.a Q8(BoostSetBean boostParams) {
        kotlin.jvm.internal.j.h(boostParams, "boostParams");
        ze0.q qVarPostRequest = postRequest("set_boost_info", boostParams, Boolean.class);
        final TRVRepository$setBoostInfo$1 tRVRepository$setBoostInfo$1 = new TRVRepository$setBoostInfo$1(this, boostParams);
        ze0.a aVarB0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.s9
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.R8(tRVRepository$setBoostInfo$1, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setBoostInfo(boostPa…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.a Q9(final SmartControlScheduleRules scheduleRules) {
        kotlin.jvm.internal.j.h(scheduleRules, "scheduleRules");
        if (scheduleRules.getScheduleList() == null) {
            ze0.a aVarE = ze0.a.e();
            kotlin.jvm.internal.j.g(aVarE, "complete()");
            return aVarE;
        }
        ze0.q qVarA0 = ze0.q.a0(scheduleRules.getScheduleList());
        final yf0.l<Schedule, ze0.e> lVar = new yf0.l<Schedule, ze0.e>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setSmartControlRules$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(Schedule it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.w6(new EditSchedule(scheduleRules.getScheduleMode(), it.getId(), it.getRuleList()));
            }
        };
        ze0.a aVarT = qVarA0.T(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.r5
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.R9(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarT, "fun setSmartControlRules…\n                }\n\n    }");
        return aVarT;
    }

    public final LiveData<ScreenSettingBean> R7() {
        return this.mScreenSettingLiveData;
    }

    public final ze0.a S6(RequestParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        ThingCloudRepository thingCloudRepository = this.mThingCloudRepository;
        String thingUrl = ((ThingContext) this.mThingContext).getThingUrl();
        String thingName = ((ThingContext) this.mThingContext).getThingName();
        Integer startIndex = params.getStartIndex();
        int iIntValue = startIndex != null ? startIndex.intValue() : 0;
        Long lastRefreshTime = params.getLastRefreshTime();
        ze0.q<DetailReportsResult> qVarM0 = thingCloudRepository.m0(thingUrl, thingName, iIntValue, lastRefreshTime != null ? lastRefreshTime.longValue() : -1L);
        final yf0.l<DetailReportsResult, pf0.j> lVar = new yf0.l<DetailReportsResult, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getDetailReports$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DetailReportsResult detailReportsResult) {
                invoke2(detailReportsResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DetailReportsResult detailReportsResult) {
                this.this$0.mDetailReportsLiveData.postValue(detailReportsResult);
            }
        };
        ze0.q<DetailReportsResult> qVarG = qVarM0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.p5
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.T6(lVar, obj);
            }
        });
        final TRVRepository$getDetailReports$2 tRVRepository$getDetailReports$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getDetailReports$2
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }
        };
        ze0.a aVarB0 = qVarG.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.q5
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.U6(tRVRepository$getDetailReports$2, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun getDetailReports(par…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.q<ShutdownInfoBean> S7() {
        ze0.q qVarPostRequest = postRequest("get_shutdown_info", ShutdownInfoBean.class);
        final TRVRepository$getShutdownInfo$1 tRVRepository$getShutdownInfo$1 = new TRVRepository$getShutdownInfo$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.r7
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.T7(tRVRepository$getShutdownInfo$1, obj);
            }
        });
        final yf0.l<ShutdownInfoBean, pf0.j> lVar = new yf0.l<ShutdownInfoBean, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getShutdownInfo$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ShutdownInfoBean shutdownInfoBean) {
                invoke2(shutdownInfoBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ShutdownInfoBean shutdownInfoBean) {
                this.this$0.mShutdownInfoLiveData.postValue(shutdownInfoBean);
            }
        };
        ze0.q<ShutdownInfoBean> qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.s7
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.U7(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getShutdownInfo(): O…ata.postValue(it) }\n    }");
        return qVarG;
    }

    public final ze0.a S8(final int value) {
        return b9("set_default_boost_info", new yf0.a<Object>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setBoostTimeDefaultSetting$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // yf0.a
            public final Object invoke() {
                return new DefaultBoostTimeBean(value);
            }
        }, new yf0.l<SubDeviceInfoParams, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setBoostTimeDefaultSetting$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SubDeviceInfoParams subDeviceInfoParams) {
                invoke2(subDeviceInfoParams);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SubDeviceInfoParams setDeviceInfo) {
                kotlin.jvm.internal.j.h(setDeviceInfo, "$this$setDeviceInfo");
                setDeviceInfo.setDefaultBoostTime(Integer.valueOf(value));
            }
        });
    }

    public final ze0.a S9(final SmartControlSchedule smartControlSchedule) {
        kotlin.jvm.internal.j.h(smartControlSchedule, "smartControlSchedule");
        ze0.q qVarH0 = ze0.q.h0(smartControlSchedule);
        final yf0.l<SmartControlSchedule, ze0.t<? extends SmartControlSchedule>> lVar = new yf0.l<SmartControlSchedule, ze0.t<? extends SmartControlSchedule>>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setSmartControlSchedule$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends SmartControlSchedule> invoke(SmartControlSchedule it) {
                kotlin.jvm.internal.j.h(it, "it");
                TRVRepository tRVRepository = this.this$0;
                SmartControlScheduleInfo info = it.getInfo();
                Boolean enable = info != null ? info.getEnable() : null;
                SmartControlScheduleInfo info2 = it.getInfo();
                return tRVRepository.V9(new SmartControlScheduleInfo(enable, info2 != null ? info2.getMode() : null)).d(ze0.q.h0(smartControlSchedule));
            }
        };
        ze0.q qVarP = qVarH0.P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.l8
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.T9(lVar, obj);
            }
        });
        final yf0.l<SmartControlSchedule, ze0.e> lVar2 = new yf0.l<SmartControlSchedule, ze0.e>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setSmartControlSchedule$2
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(SmartControlSchedule it) {
                kotlin.jvm.internal.j.h(it, "it");
                SmartControlScheduleInfo info = it.getInfo();
                if (!(info != null ? kotlin.jvm.internal.j.c(info.getEnable(), Boolean.TRUE) : false) || it.getRules() == null) {
                    return ze0.a.e();
                }
                TRVRepository tRVRepository = this.this$0;
                SmartControlScheduleRules rules = it.getRules();
                kotlin.jvm.internal.j.e(rules);
                return tRVRepository.Q9(rules);
            }
        };
        ze0.a aVarT = qVarP.T(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.n8
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.U9(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarT, "fun setSmartControlSched…}\n                }\n    }");
        return aVarT;
    }

    public final ze0.a T8(final boolean enable) {
        HiddenStatusBean hiddenStatusBean = new HiddenStatusBean(enable);
        final boolean z11 = !enable;
        ze0.q qVarPostRequest = postRequest("set_hidden_status_info", hiddenStatusBean, Boolean.class);
        final TRVRepository$setBoundDevicesHiddenStatus$1 tRVRepository$setBoundDevicesHiddenStatus$1 = new TRVRepository$setBoundDevicesHiddenStatus$1(this, hiddenStatusBean);
        ze0.q qVarB = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.m9
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.U8(tRVRepository$setBoundDevicesHiddenStatus$1, obj);
            }
        }).B(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.child.n9
            @Override // df0.a
            public final void run() {
                TRVRepository.V8(this.f67297a, enable);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setBoundDevicesHiddenStatus$3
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
                this.this$0.mBoundDevicesHiddenStatusLiveData.postValue(Boolean.valueOf(z11));
            }
        };
        ze0.a aVarB0 = qVarB.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.o9
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.W8(lVar, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setBoundDevicesHidde…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final MutableLiveData<DetailReportsResult> V6() {
        return this.mDetailReportsLiveData;
    }

    public final LiveData<ShutdownInfoBean> V7() {
        return this.mShutdownInfoLiveData;
    }

    public final ze0.a V9(final SmartControlScheduleInfo params) {
        kotlin.jvm.internal.j.h(params, "params");
        final SmartControlScheduleInfo value = this.mSmartControlScheduleModeLiveData.getValue();
        ze0.q qVarPostRequest = postRequest("set_sc_schedule_info", params, Boolean.class);
        final TRVRepository$setSmartControlScheduleInfo$1 tRVRepository$setSmartControlScheduleInfo$1 = new TRVRepository$setSmartControlScheduleInfo$1(this, params);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.b6
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.W9(tRVRepository$setSmartControlScheduleInfo$1, obj);
            }
        });
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setSmartControlScheduleInfo$2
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
                this.this$0.mSmartControlScheduleModeLiveData.postValue(params);
            }
        };
        ze0.q qVarH = qVarQ0.H(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.c6
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.X9(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setSmartControlScheduleInfo$3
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
                SmartControlScheduleInfo smartControlScheduleInfo = value;
                if (smartControlScheduleInfo != null) {
                    this.mSmartControlScheduleModeLiveData.postValue(smartControlScheduleInfo);
                }
            }
        };
        ze0.a aVarB0 = qVarH.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.d6
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.Y9(lVar2, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setSmartControlSched…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.q<TRVEarlyStartBean> W6() {
        ze0.q qVarPostRequest = postRequest("get_early_start", TRVEarlyStartBean.class);
        final TRVRepository$getEarlyStart$1 tRVRepository$getEarlyStart$1 = new TRVRepository$getEarlyStart$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.l7
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.X6(tRVRepository$getEarlyStart$1, obj);
            }
        });
        final yf0.l<TRVEarlyStartBean, pf0.j> lVar = new yf0.l<TRVEarlyStartBean, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getEarlyStart$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(TRVEarlyStartBean tRVEarlyStartBean) {
                invoke2(tRVEarlyStartBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(TRVEarlyStartBean tRVEarlyStartBean) {
                this.this$0.mEarlyStartLiveData.postValue(tRVEarlyStartBean);
            }
        };
        ze0.q<TRVEarlyStartBean> qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.m7
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.Y6(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getEarlyStart(): Obs…ata.postValue(it) }\n    }");
        return qVarG;
    }

    public final ze0.q<SmartControlSchedule> W7() {
        ze0.q qVarPostRequest = postRequest("get_sc_schedule_info", SmartControlScheduleInfo.class);
        final TRVRepository$getSmartControlSchedule$1 tRVRepository$getSmartControlSchedule$1 = new TRVRepository$getSmartControlSchedule$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.e7
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.X7(tRVRepository$getSmartControlSchedule$1, obj);
            }
        });
        final yf0.l<SmartControlScheduleInfo, pf0.j> lVar = new yf0.l<SmartControlScheduleInfo, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getSmartControlSchedule$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SmartControlScheduleInfo smartControlScheduleInfo) {
                invoke2(smartControlScheduleInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SmartControlScheduleInfo smartControlScheduleInfo) {
                this.this$0.mSmartControlScheduleModeLiveData.postValue(smartControlScheduleInfo);
            }
        };
        ze0.q qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.g7
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.Y7(lVar, obj);
            }
        });
        final TRVRepository$getSmartControlSchedule$3 tRVRepository$getSmartControlSchedule$3 = new TRVRepository$getSmartControlSchedule$3(this);
        ze0.q<SmartControlSchedule> qVarP = qVarG.P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.h7
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.Z7(tRVRepository$getSmartControlSchedule$3, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarP, "fun getSmartControlSched…                }\n\n\n    }");
        return qVarP;
    }

    public final ze0.a X8(final ChildProtectionBean params) {
        kotlin.jvm.internal.j.h(params, "params");
        final ChildProtectionBean value = this.mChildProtectionLiveData.getValue();
        ze0.q qVarPostRequest = postRequest("set_child_protection", params, Boolean.class);
        final TRVRepository$setChildProtectionInfo$1 tRVRepository$setChildProtectionInfo$1 = new TRVRepository$setChildProtectionInfo$1(this, params);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.p9
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.Y8(tRVRepository$setChildProtectionInfo$1, obj);
            }
        });
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setChildProtectionInfo$2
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
                this.this$0.mChildProtectionLiveData.postValue(params);
            }
        };
        ze0.q qVarH = qVarQ0.H(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.q9
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.Z8(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setChildProtectionInfo$3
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
                ChildProtectionBean childProtectionBean = value;
                if (childProtectionBean != null) {
                    this.mChildProtectionLiveData.postValue(childProtectionBean);
                }
            }
        };
        ze0.a aVarB0 = qVarH.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.r9
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.a9(lVar2, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setChildProtectionIn…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.a Z6() {
        ze0.q qVarPostRequest = postRequest("get_early_start", TRVEarlyStartBean.class);
        final TRVRepository$getEarlyStartCompletable$1 tRVRepository$getEarlyStartCompletable$1 = new TRVRepository$getEarlyStartCompletable$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.a8
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.a7(tRVRepository$getEarlyStartCompletable$1, obj);
            }
        });
        final yf0.l<TRVEarlyStartBean, pf0.j> lVar = new yf0.l<TRVEarlyStartBean, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getEarlyStartCompletable$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(TRVEarlyStartBean tRVEarlyStartBean) {
                invoke2(tRVEarlyStartBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(TRVEarlyStartBean tRVEarlyStartBean) {
                this.this$0.mEarlyStartLiveData.postValue(tRVEarlyStartBean);
            }
        };
        ze0.a aVarB0 = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.c8
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.b7(lVar, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun getEarlyStartComplet…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.a Z9(final TemperatureCorrectionBean params) {
        kotlin.jvm.internal.j.h(params, "params");
        final TemperatureCorrectionBean value = this.mTempCorrectionInfoLiveData.getValue();
        ze0.q qVarPostRequest = postRequest("set_temperature_correction", params, Boolean.class);
        final TRVRepository$setTempCorrectionInfo$1 tRVRepository$setTempCorrectionInfo$1 = new TRVRepository$setTempCorrectionInfo$1(this, params);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.w8
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.aa(tRVRepository$setTempCorrectionInfo$1, obj);
            }
        });
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setTempCorrectionInfo$2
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
                this.this$0.mTempCorrectionInfoLiveData.postValue(params);
            }
        };
        ze0.q qVarH = qVarQ0.H(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.y8
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.ba(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setTempCorrectionInfo$3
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
                if (value != null) {
                    new TRVRepository$setTempCorrectionInfo$3$1$1(this.mTempCorrectionInfoLiveData);
                }
            }
        };
        ze0.a aVarB0 = qVarH.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.z8
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.ca(lVar2, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setTempCorrectionInf…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.q<SmartControlSchedule> a8() {
        ze0.q qVarPostRequest = postRequest("get_sc_schedule_info", SmartControlScheduleInfo.class);
        final TRVRepository$getSmartControlScheduleIgnoreEnable$1 tRVRepository$getSmartControlScheduleIgnoreEnable$1 = new TRVRepository$getSmartControlScheduleIgnoreEnable$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.g8
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.b8(tRVRepository$getSmartControlScheduleIgnoreEnable$1, obj);
            }
        });
        final yf0.l<SmartControlScheduleInfo, pf0.j> lVar = new yf0.l<SmartControlScheduleInfo, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getSmartControlScheduleIgnoreEnable$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SmartControlScheduleInfo smartControlScheduleInfo) {
                invoke2(smartControlScheduleInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SmartControlScheduleInfo smartControlScheduleInfo) {
                this.this$0.mSmartControlScheduleModeLiveData.postValue(smartControlScheduleInfo);
            }
        };
        ze0.q qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.h8
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.c8(lVar, obj);
            }
        });
        final TRVRepository$getSmartControlScheduleIgnoreEnable$3 tRVRepository$getSmartControlScheduleIgnoreEnable$3 = new TRVRepository$getSmartControlScheduleIgnoreEnable$3(this);
        ze0.q<SmartControlSchedule> qVarP = qVarG.P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.i8
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.d8(tRVRepository$getSmartControlScheduleIgnoreEnable$3, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarP, "fun getSmartControlSched…    }\n            }\n    }");
        return qVarP;
    }

    public final LiveData<TRVEarlyStartBean> c7() {
        return this.mEarlyStartLiveData;
    }

    public final ze0.q<FrostProtectionBean> d7() {
        ze0.q qVarPostRequest = postRequest("get_frost_protection", FrostProtectionBean.class);
        final TRVRepository$getFrostProtectionInfo$1 tRVRepository$getFrostProtectionInfo$1 = new TRVRepository$getFrostProtectionInfo$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.i7
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.e7(tRVRepository$getFrostProtectionInfo$1, obj);
            }
        });
        final yf0.l<FrostProtectionBean, pf0.j> lVar = new yf0.l<FrostProtectionBean, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getFrostProtectionInfo$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(FrostProtectionBean frostProtectionBean) {
                invoke2(frostProtectionBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FrostProtectionBean frostProtectionBean) {
                this.this$0.mFrostProtectionLiveData.postValue(frostProtectionBean);
            }
        };
        ze0.q<FrostProtectionBean> qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.j7
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.f7(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getFrostProtectionIn…ata.postValue(it) }\n    }");
        return qVarG;
    }

    public final ze0.a da(boolean enable) {
        final TempHumidityAlertMainSwitchBean tempHumidityAlertMainSwitchBean = new TempHumidityAlertMainSwitchBean(enable);
        ze0.q qVarPostRequest = postRequest("set_temp_humidity_notification", tempHumidityAlertMainSwitchBean, Boolean.class);
        final TRVRepository$setTempHumidityAlertMainSwitch$1 tRVRepository$setTempHumidityAlertMainSwitch$1 = new TRVRepository$setTempHumidityAlertMainSwitch$1(this, tempHumidityAlertMainSwitchBean);
        ze0.a aVarB0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.u7
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.ea(tRVRepository$setTempHumidityAlertMainSwitch$1, obj);
            }
        }).B(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.child.v7
            @Override // df0.a
            public final void run() {
                TRVRepository.fa(this.f67402a, tempHumidityAlertMainSwitchBean);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setTempHumidityAlert…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.a e8() {
        ze0.q qVarPostRequest = postRequest("get_sc_schedule_info", SmartControlScheduleInfo.class);
        final TRVRepository$getSmartControlScheduleInfo$1 tRVRepository$getSmartControlScheduleInfo$1 = new TRVRepository$getSmartControlScheduleInfo$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.ea
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.f8(tRVRepository$getSmartControlScheduleInfo$1, obj);
            }
        });
        final yf0.l<SmartControlScheduleInfo, pf0.j> lVar = new yf0.l<SmartControlScheduleInfo, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getSmartControlScheduleInfo$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SmartControlScheduleInfo smartControlScheduleInfo) {
                invoke2(smartControlScheduleInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SmartControlScheduleInfo smartControlScheduleInfo) {
                this.this$0.mSmartControlScheduleModeLiveData.postValue(smartControlScheduleInfo);
            }
        };
        ze0.a aVarB0 = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.x5
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.g8(lVar, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun getSmartControlSched…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.a f9(SubDeviceInfoParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.a deviceShadow = setDeviceShadow(params);
        kotlin.jvm.internal.j.g(deviceShadow, "setDeviceShadow(params)");
        return deviceShadow;
    }

    public final LiveData<FrostProtectionBean> g7() {
        return this.mFrostProtectionLiveData;
    }

    public final ze0.a g9(final TRVEarlyStartBean params) {
        kotlin.jvm.internal.j.h(params, "params");
        final TRVEarlyStartBean value = this.mEarlyStartLiveData.getValue();
        ze0.q qVarPostRequest = postRequest("set_early_start", params, Boolean.class);
        final TRVRepository$setEarlyStart$1 tRVRepository$setEarlyStart$1 = new TRVRepository$setEarlyStart$1(this, params);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.x9
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.j9(tRVRepository$setEarlyStart$1, obj);
            }
        });
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setEarlyStart$2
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
                this.this$0.mEarlyStartLiveData.postValue(params);
            }
        };
        ze0.q qVarH = qVarQ0.H(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.y9
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.h9(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setEarlyStart$3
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
                TRVEarlyStartBean tRVEarlyStartBean = value;
                if (tRVEarlyStartBean != null) {
                    this.mEarlyStartLiveData.postValue(tRVEarlyStartBean);
                }
            }
        };
        ze0.a aVarB0 = qVarH.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.z9
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.i9(lVar2, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setEarlyStart(params…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.a ga(TemperatureOffsetParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        final SubDeviceInfoParams subDeviceInfoParams = new SubDeviceInfoParams();
        subDeviceInfoParams.setTempUnit(params.getTempUnit());
        subDeviceInfoParams.setTempOffset(Integer.valueOf(params.getOffset()));
        ze0.a aVarB0 = postRequest("set_temperature_offset", params, Boolean.class).b0();
        final yf0.l<Throwable, ze0.e> lVar = new yf0.l<Throwable, ze0.e>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setTemperatureOffset$1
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
        ze0.a aVarL = aVarB0.x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.j8
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.ha(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.child.k8
            @Override // df0.a
            public final void run() {
                TRVRepository.ia(this.f67253a, subDeviceInfoParams);
            }
        });
        kotlin.jvm.internal.j.g(aVarL, "fun setTemperatureOffset…rams)\n            }\n    }");
        return aVarL;
    }

    public final ze0.q<HoldOnGetBean> h7() {
        ze0.q qVarPostRequest = postRequest("get_holdon_info", HoldOnGetBean.class);
        final TRVRepository$getHoldOnInfo$1 tRVRepository$getHoldOnInfo$1 = new TRVRepository$getHoldOnInfo$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.m5
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.i7(tRVRepository$getHoldOnInfo$1, obj);
            }
        });
        final yf0.l<HoldOnGetBean, pf0.j> lVar = new yf0.l<HoldOnGetBean, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getHoldOnInfo$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(HoldOnGetBean holdOnGetBean) {
                invoke2(holdOnGetBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(HoldOnGetBean holdOnGetBean) {
                this.this$0._holdOnInfoLiveData.postValue(holdOnGetBean);
            }
        };
        ze0.q<HoldOnGetBean> qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.u6
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.j7(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getHoldOnInfo(): Obs…ata.postValue(it) }\n    }");
        return qVarG;
    }

    public final LiveData<SmartControlScheduleInfo> h8() {
        return this.mSmartControlScheduleModeLiveData;
    }

    public final ze0.q<SmartControlScheduleRules> i8(final GetScheduleRulesRequestParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ze0.q qVarPostRequest = postRequest("get_sc_schedule_rules", params, SmartControlScheduleRules.class);
        final TRVRepository$getSmartControlScheduleRules$1 tRVRepository$getSmartControlScheduleRules$1 = new TRVRepository$getSmartControlScheduleRules$1(this, params);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.y5
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.k8(tRVRepository$getSmartControlScheduleRules$1, obj);
            }
        });
        final yf0.l<SmartControlScheduleRules, pf0.j> lVar = new yf0.l<SmartControlScheduleRules, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getSmartControlScheduleRules$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SmartControlScheduleRules smartControlScheduleRules) throws CloudException {
                invoke2(smartControlScheduleRules);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void invoke2(com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules r3) throws com.tplink.cloud.define.CloudException {
                /*
                    r2 = this;
                    kotlin.jvm.internal.Ref$ObjectRef<com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules> r0 = r1
                    T r0 = r0.element
                    if (r0 == 0) goto L35
                    com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules r0 = (com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules) r0
                    if (r0 == 0) goto Lf
                    java.lang.String r0 = r0.getScheduleMode()
                    goto L10
                Lf:
                    r0 = 0
                L10:
                    java.lang.String r1 = r3.getScheduleMode()
                    boolean r0 = kotlin.jvm.internal.j.c(r0, r1)
                    if (r0 != 0) goto L1b
                    goto L35
                L1b:
                    java.util.List r3 = r3.getScheduleList()
                    if (r3 == 0) goto L39
                    kotlin.jvm.internal.Ref$ObjectRef<com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules> r0 = r1
                    T r0 = r0.element
                    com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules r0 = (com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules) r0
                    if (r0 == 0) goto L39
                    java.util.List r0 = r0.getScheduleList()
                    if (r0 == 0) goto L39
                    java.util.Collection r3 = (java.util.Collection) r3
                    r0.addAll(r3)
                    goto L39
                L35:
                    kotlin.jvm.internal.Ref$ObjectRef<com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules> r0 = r1
                    r0.element = r3
                L39:
                    kotlin.jvm.internal.Ref$ObjectRef<com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules> r3 = r1
                    T r3 = r3.element
                    com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules r3 = (com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules) r3
                    r0 = 0
                    if (r3 == 0) goto L4d
                    java.util.List r3 = r3.getScheduleList()
                    if (r3 == 0) goto L4d
                    int r3 = r3.size()
                    goto L4e
                L4d:
                    r3 = r0
                L4e:
                    kotlin.jvm.internal.Ref$ObjectRef<com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules> r1 = r1
                    T r1 = r1.element
                    com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules r1 = (com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules) r1
                    if (r1 == 0) goto L60
                    java.lang.Integer r1 = r1.getSum()
                    if (r1 == 0) goto L60
                    int r0 = r1.intValue()
                L60:
                    if (r3 < r0) goto L70
                    com.tplink.libtapoiotapi.repository.child.TRVRepository r3 = r3
                    androidx.lifecycle.MutableLiveData r3 = com.tplink.libtapoiotapi.repository.child.TRVRepository.e6(r3)
                    kotlin.jvm.internal.Ref$ObjectRef<com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules> r0 = r1
                    T r0 = r0.element
                    r3.postValue(r0)
                    return
                L70:
                    com.tplink.iot.cloud.bean.thing.result.GetScheduleRulesRequestParams r0 = r2
                    java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                    r0.setStart_index(r3)
                    com.tplink.cloud.define.CloudException r3 = new com.tplink.cloud.define.CloudException
                    r0 = -2
                    java.lang.String r1 = ""
                    r3.<init>(r0, r1)
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtapoiotapi.repository.child.TRVRepository$getSmartControlScheduleRules$2.invoke2(com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules):void");
            }
        };
        ze0.q qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.z5
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.l8(lVar, obj);
            }
        });
        final TRVRepository$getSmartControlScheduleRules$3 tRVRepository$getSmartControlScheduleRules$3 = new yf0.l<Throwable, Boolean>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getSmartControlScheduleRules$3
            @Override // yf0.l
            public final Boolean invoke(Throwable t11) {
                kotlin.jvm.internal.j.h(t11, "t");
                return Boolean.valueOf((t11 instanceof CloudException) && ((CloudException) t11).getErrCode() == -2);
            }
        };
        ze0.q<SmartControlScheduleRules> qVarA0 = qVarG.A0(10L, new df0.n() { // from class: com.tplink.libtapoiotapi.repository.child.a6
            @Override // df0.n
            public final boolean test(Object obj) {
                return TRVRepository.j8(tRVRepository$getSmartControlScheduleRules$3, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarA0, "fun getSmartControlSched…G\n                }\n    }");
        return qVarA0;
    }

    public final ze0.a ja(TemperatureRangeParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        final SubDeviceInfoParams subDeviceInfoParams = new SubDeviceInfoParams();
        subDeviceInfoParams.setTempUnit(params.getTempUnit());
        subDeviceInfoParams.setMinControlTemp(Integer.valueOf(params.getMinControlTemp()));
        subDeviceInfoParams.setMaxControlTemp(Integer.valueOf(params.getMaxControlTemp()));
        ze0.a aVarB0 = postRequest("set_temperature_range", params, Boolean.class).b0();
        final yf0.l<Throwable, ze0.e> lVar = new yf0.l<Throwable, ze0.e>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setTemperatureRange$1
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
        ze0.a aVarL = aVarB0.x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.o8
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.ka(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.child.p8
            @Override // df0.a
            public final void run() {
                TRVRepository.la(this.f67323a, subDeviceInfoParams);
            }
        });
        kotlin.jvm.internal.j.g(aVarL, "fun setTemperatureRange(…rams)\n            }\n    }");
        return aVarL;
    }

    public final MutableLiveData<HoldOnGetBean> k7() {
        return this.holdOnInfoLiveData;
    }

    public final ze0.a k9(final TRVEarlyStartBean params) {
        kotlin.jvm.internal.j.h(params, "params");
        final TRVEarlyStartBean value = this.mEarlyStartLiveData.getValue();
        ze0.q qVarPostRequest = postRequest("set_early_start", params, Boolean.class);
        final TRVRepository$setEarlyStartCompletable$1 tRVRepository$setEarlyStartCompletable$1 = new TRVRepository$setEarlyStartCompletable$1(this, params);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.aa
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.l9(tRVRepository$setEarlyStartCompletable$1, obj);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setEarlyStartCompletable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0.mEarlyStartLiveData.postValue(params);
            }
        };
        ze0.q qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.ba
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.m9(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setEarlyStartCompletable$3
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
                TRVEarlyStartBean tRVEarlyStartBean = value;
                if (tRVEarlyStartBean != null) {
                    this.mEarlyStartLiveData.postValue(tRVEarlyStartBean);
                }
            }
        };
        ze0.a aVarB0 = qVarG.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.ca
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.n9(lVar2, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setEarlyStartComplet…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final MutableLiveData<List<TRVCacheDataBean>> l7() {
        return this.mLocalCacheDetailReportLiveData;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m7() {
        /*
            r4 = this;
            androidx.lifecycle.LiveData r0 = r4.getDeviceInfoLiveData()
            java.lang.Object r0 = r0.getValue()
            boolean r1 = r0 instanceof com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice
            if (r1 == 0) goto Lf
            com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice r0 = (com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice) r0
            goto L10
        Lf:
            r0 = 0
        L10:
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L1c
            boolean r0 = r0.isAtLowBattery()
            if (r0 != r1) goto L1c
            r0 = r1
            goto L1d
        L1c:
            r0 = r2
        L1d:
            if (r0 != 0) goto L39
            androidx.lifecycle.LiveData r0 = r4.z1()
            java.lang.Object r0 = r0.getValue()
            com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.BatteryDetectInfoResult r0 = (com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.BatteryDetectInfoResult) r0
            if (r0 == 0) goto L33
            boolean r0 = r0.isLow()
            if (r0 != r1) goto L33
            r0 = r1
            goto L34
        L33:
            r0 = r2
        L34:
            if (r0 == 0) goto L37
            goto L39
        L37:
            r0 = r2
            goto L3a
        L39:
            r0 = r1
        L3a:
            androidx.lifecycle.LiveData r3 = r4.J1()
            java.lang.Object r3 = r3.getValue()
            com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.RealTimeBatteryInfoResult r3 = (com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.RealTimeBatteryInfoResult) r3
            if (r3 == 0) goto L4e
            boolean r3 = r3.getAllowUpgrade()
            if (r3 != 0) goto L4e
            r3 = r1
            goto L4f
        L4e:
            r3 = r2
        L4f:
            if (r0 != 0) goto L55
            if (r3 == 0) goto L54
            goto L55
        L54:
            r1 = r2
        L55:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtapoiotapi.repository.child.TRVRepository.m7():boolean");
    }

    public final ze0.a m8() {
        ze0.q qVarPostRequest = postRequest("get_temp_humidity_records", LocalPast24hTempAndHumidityData.class);
        final TRVRepository$getTempAndHumidityReport$1 tRVRepository$getTempAndHumidityReport$1 = new TRVRepository$getTempAndHumidityReport$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.f7
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.n8(tRVRepository$getTempAndHumidityReport$1, obj);
            }
        });
        final yf0.l<LocalPast24hTempAndHumidityData, pf0.j> lVar = new yf0.l<LocalPast24hTempAndHumidityData, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getTempAndHumidityReport$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(LocalPast24hTempAndHumidityData localPast24hTempAndHumidityData) {
                invoke2(localPast24hTempAndHumidityData);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LocalPast24hTempAndHumidityData localPast24hTempAndHumidityData) {
                this.this$0._past24HourReportLiveData.postValue(localPast24hTempAndHumidityData);
            }
        };
        ze0.q qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.q7
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.o8(lVar, obj);
            }
        });
        final TRVRepository$getTempAndHumidityReport$3 tRVRepository$getTempAndHumidityReport$3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getTempAndHumidityReport$3
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.b("getTempAndHumidityReport error:" + th2.getMessage());
            }
        };
        ze0.a aVarB0 = qVarG.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.b8
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.p8(tRVRepository$getTempAndHumidityReport$3, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun getTempAndHumidityRe…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.a ma(TemperatureUnitParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        final SubDeviceInfoParams subDeviceInfoParams = new SubDeviceInfoParams();
        subDeviceInfoParams.setTempUnit(params.getTempUnit());
        ze0.a aVarB0 = postRequest("set_temperature_unit", params, Boolean.class).b0();
        final yf0.l<Throwable, ze0.e> lVar = new yf0.l<Throwable, ze0.e>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setTemperatureUnit$1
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
        ze0.a aVarX = aVarB0.x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.f6
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.na(lVar, obj);
            }
        });
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar2 = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setTemperatureUnit$2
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
        ze0.a aVarO = aVarX.o(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.g6
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.oa(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setTemperatureUnit$3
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
        ze0.a aVarM = aVarO.m(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.h6
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.pa(lVar3, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "fun setTemperatureUnit(p…eviceInfoData(it) }\n    }");
        return aVarM;
    }

    public final ze0.q<NightModeInfo> n7() {
        ze0.q qVarPostRequest = postRequest("get_night_mode_info", NightModeInfo.class);
        final TRVRepository$getNightModeInfo$1 tRVRepository$getNightModeInfo$1 = new TRVRepository$getNightModeInfo$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.s6
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.o7(tRVRepository$getNightModeInfo$1, obj);
            }
        });
        final yf0.l<NightModeInfo, pf0.j> lVar = new yf0.l<NightModeInfo, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getNightModeInfo$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(NightModeInfo nightModeInfo) {
                invoke2(nightModeInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(NightModeInfo nightModeInfo) {
                this.this$0.mNightModeInfoLiveData.postValue(nightModeInfo);
                this.this$0.mNightModeInfoEditLiveData.postValue(nightModeInfo);
            }
        };
        ze0.q<NightModeInfo> qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.t6
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.p7(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getNightModeInfo(): …e(it)\n            }\n    }");
        return qVarG;
    }

    public final void o9(NightModeInfo params) {
        kotlin.jvm.internal.j.h(params, "params");
        this.mNightModeInfoEditLiveData.postValue(params);
    }

    public final ze0.a p9(final FrostProtectionBean params) {
        kotlin.jvm.internal.j.h(params, "params");
        final FrostProtectionBean value = this.mFrostProtectionLiveData.getValue();
        ze0.q qVarPostRequest = postRequest("set_frost_protection", params, Boolean.class);
        final TRVRepository$setFrostProtectionInfo$1 tRVRepository$setFrostProtectionInfo$1 = new TRVRepository$setFrostProtectionInfo$1(this, params);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.c9
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.q9(tRVRepository$setFrostProtectionInfo$1, obj);
            }
        });
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setFrostProtectionInfo$2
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
                this.this$0.mFrostProtectionLiveData.postValue(params);
            }
        };
        ze0.q qVarH = qVarQ0.H(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.d9
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.r9(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setFrostProtectionInfo$3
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
                FrostProtectionBean frostProtectionBean = value;
                if (frostProtectionBean != null) {
                    this.mFrostProtectionLiveData.postValue(frostProtectionBean);
                }
            }
        };
        ze0.a aVarB0 = qVarH.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.e9
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.s9(lVar2, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setFrostProtectionIn…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final LiveData<NightModeInfo> q7() {
        return this.mNightModeInfoEditLiveData;
    }

    public final ze0.a q8() {
        ze0.q qVarPostRequest = postRequest("get_temperature_correction", TemperatureCorrectionBean.class);
        final TRVRepository$getTempCorrectionInfo$1 tRVRepository$getTempCorrectionInfo$1 = new TRVRepository$getTempCorrectionInfo$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.z6
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.r8(tRVRepository$getTempCorrectionInfo$1, obj);
            }
        });
        final yf0.l<TemperatureCorrectionBean, pf0.j> lVar = new yf0.l<TemperatureCorrectionBean, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getTempCorrectionInfo$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(TemperatureCorrectionBean temperatureCorrectionBean) {
                invoke2(temperatureCorrectionBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(TemperatureCorrectionBean temperatureCorrectionBean) {
                this.this$0.mTempCorrectionInfoLiveData.postValue(temperatureCorrectionBean);
            }
        };
        ze0.q qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.a7
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.s8(lVar, obj);
            }
        });
        final TRVRepository$getTempCorrectionInfo$3 tRVRepository$getTempCorrectionInfo$3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getTempCorrectionInfo$3
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                th2.printStackTrace();
            }
        };
        ze0.a aVarB0 = qVarG.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.b7
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.t8(tRVRepository$getTempCorrectionInfo$3, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun getTempCorrectionInf…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.a qa(final WindowOpenDetectionBean params) {
        kotlin.jvm.internal.j.h(params, "params");
        final WindowOpenDetectionBean value = this.mWindowOpenDetectionInfoLiveData.getValue();
        ze0.q qVarPostRequest = postRequest("set_window_open_detection", params, Boolean.class);
        final TRVRepository$setWindowOpenDetectionInfo$1 tRVRepository$setWindowOpenDetectionInfo$1 = new TRVRepository$setWindowOpenDetectionInfo$1(this, params);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.u9
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.ra(tRVRepository$setWindowOpenDetectionInfo$1, obj);
            }
        });
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setWindowOpenDetectionInfo$2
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
                this.this$0.mWindowOpenDetectionInfoLiveData.postValue(params);
            }
        };
        ze0.q qVarH = qVarQ0.H(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.v9
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.sa(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setWindowOpenDetectionInfo$3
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
                WindowOpenDetectionBean windowOpenDetectionBean = value;
                if (windowOpenDetectionBean != null) {
                    this.mWindowOpenDetectionInfoLiveData.postValue(windowOpenDetectionBean);
                }
            }
        };
        ze0.a aVarB0 = qVarH.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.w9
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.ta(lVar2, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setWindowOpenDetecti…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final LiveData<NightModeInfo> r7() {
        return this.mNightModeInfoLiveData;
    }

    public final ze0.a s7(RequestParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        ThingCloudRepository thingCloudRepository = this.mThingCloudRepository;
        String thingUrl = ((ThingContext) this.mThingContext).getThingUrl();
        String thingName = ((ThingContext) this.mThingContext).getThingName();
        Integer startIndex = params.getStartIndex();
        int iIntValue = startIndex != null ? startIndex.intValue() : 0;
        Long lastRefreshTime = params.getLastRefreshTime();
        ze0.q<OverallReportsResult> qVarN0 = thingCloudRepository.n0(thingUrl, thingName, iIntValue, lastRefreshTime != null ? lastRefreshTime.longValue() : -1L);
        final yf0.l<OverallReportsResult, pf0.j> lVar = new yf0.l<OverallReportsResult, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getOverallReports$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(OverallReportsResult overallReportsResult) {
                invoke2(overallReportsResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(OverallReportsResult overallReportsResult) {
                this.this$0.mOverallReportsLiveData.postValue(overallReportsResult);
            }
        };
        ze0.q<OverallReportsResult> qVarG = qVarN0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.a9
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.t7(lVar, obj);
            }
        });
        final TRVRepository$getOverallReports$2 tRVRepository$getOverallReports$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getOverallReports$2
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }
        };
        ze0.a aVarB0 = qVarG.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.b9
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.u7(tRVRepository$getOverallReports$2, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun getOverallReports(pa…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.a t9(HoldOnSetBean params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.q qVarPostRequest = postRequest("set_holdon_info", params, Boolean.class);
        final TRVRepository$setHoldOnInfo$1 tRVRepository$setHoldOnInfo$1 = new TRVRepository$setHoldOnInfo$1(this, params);
        ze0.a aVarB0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.w7
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.u9(tRVRepository$setHoldOnInfo$1, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setHoldOnInfo(params…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final LiveData<TemperatureCorrectionBean> u8() {
        return this.mTempCorrectionInfoLiveData;
    }

    public final ze0.a ua() {
        ze0.q qVarPostRequest = postRequest(EnumTRVState.TRV_PROGRESS_CALIBRATION, null, Boolean.class);
        final TRVRepository$startProgressCalibration$1 tRVRepository$startProgressCalibration$1 = new TRVRepository$startProgressCalibration$1(this);
        ze0.a aVarB0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.f9
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.va(tRVRepository$startProgressCalibration$1, obj);
            }
        }).B(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.child.g9
            @Override // df0.a
            public final void run() {
                TRVRepository.wa(this.f67200a);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun startProgressCalibra…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final LiveData<OverallReportsResult> v7() {
        return this.mOverallReportsLiveData;
    }

    public final ze0.q<TemperatureCorrectionBean> v8() {
        ze0.q qVarPostRequest = postRequest("get_temperature_correction", TemperatureCorrectionBean.class);
        final TRVRepository$getTempCorrectionInfoObservable$1 tRVRepository$getTempCorrectionInfoObservable$1 = new TRVRepository$getTempCorrectionInfoObservable$1(this);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.j6
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.w8(tRVRepository$getTempCorrectionInfoObservable$1, obj);
            }
        });
        final yf0.l<TemperatureCorrectionBean, pf0.j> lVar = new yf0.l<TemperatureCorrectionBean, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getTempCorrectionInfoObservable$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(TemperatureCorrectionBean temperatureCorrectionBean) {
                invoke2(temperatureCorrectionBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(TemperatureCorrectionBean temperatureCorrectionBean) {
                this.this$0.mTempCorrectionInfoLiveData.postValue(temperatureCorrectionBean);
            }
        };
        ze0.q qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.k6
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.x8(lVar, obj);
            }
        });
        final TRVRepository$getTempCorrectionInfoObservable$3 tRVRepository$getTempCorrectionInfoObservable$3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getTempCorrectionInfoObservable$3
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                th2.printStackTrace();
            }
        };
        ze0.q<TemperatureCorrectionBean> qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.l6
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.y8(tRVRepository$getTempCorrectionInfoObservable$3, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun getTempCorrectionInf…ace()\n            }\n    }");
        return qVarE;
    }

    public final ze0.a v9(final int value) {
        return b9("set_default_holdon_info", new yf0.a<Object>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setHoldOnTimeDefaultSetting$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // yf0.a
            public final Object invoke() {
                return new DefaultHoldOnTimeBean(value);
            }
        }, new yf0.l<SubDeviceInfoParams, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setHoldOnTimeDefaultSetting$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SubDeviceInfoParams subDeviceInfoParams) {
                invoke2(subDeviceInfoParams);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SubDeviceInfoParams setDeviceInfo) {
                kotlin.jvm.internal.j.h(setDeviceInfo, "$this$setDeviceInfo");
                setDeviceInfo.setDefaultHoldOnTime(Integer.valueOf(value));
            }
        });
    }

    public final ze0.a w6(final EditSchedule params) {
        kotlin.jvm.internal.j.h(params, "params");
        final SmartControlScheduleRules value = this.mScheduleRulesLiveData.getValue();
        ze0.q qVarPostRequest = postRequest("edit_sc_schedule_rule", params, Boolean.class);
        final TRVRepository$editScheduleRule$1 tRVRepository$editScheduleRule$1 = new TRVRepository$editScheduleRule$1(this, params);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.s5
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.x6(tRVRepository$editScheduleRule$1, obj);
            }
        });
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$editScheduleRule$2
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
                SmartControlScheduleRules smartControlScheduleRules = (SmartControlScheduleRules) this.this$0.mScheduleRulesLiveData.getValue();
                SmartControlScheduleRules smartControlScheduleRulesCopy$default = smartControlScheduleRules != null ? SmartControlScheduleRules.copy$default(smartControlScheduleRules, null, null, null, null, null, 31, null) : null;
                if (smartControlScheduleRulesCopy$default != null) {
                    final EditSchedule editSchedule = params;
                    if (kotlin.jvm.internal.j.c(smartControlScheduleRulesCopy$default.getScheduleMode(), editSchedule.getScheduleMode())) {
                        List<Schedule> scheduleList = smartControlScheduleRulesCopy$default.getScheduleList();
                        if (scheduleList != null) {
                            kotlin.collections.w.B(scheduleList, new yf0.l<Schedule, Boolean>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$editScheduleRule$2$1$1
                                {
                                    super(1);
                                }

                                @Override // yf0.l
                                public final Boolean invoke(Schedule schedule) {
                                    return Boolean.valueOf(kotlin.jvm.internal.j.c(schedule != null ? schedule.getId() : null, editSchedule.getId()));
                                }
                            });
                        }
                        List<Schedule> scheduleList2 = smartControlScheduleRulesCopy$default.getScheduleList();
                        if (scheduleList2 != null) {
                            scheduleList2.add(new Schedule(editSchedule.getId(), editSchedule.getRuleList()));
                        }
                    }
                }
                this.this$0.mScheduleRulesLiveData.postValue(smartControlScheduleRulesCopy$default);
            }
        };
        ze0.q qVarH = qVarQ0.H(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.t5
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.y6(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$editScheduleRule$3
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
                SmartControlScheduleRules smartControlScheduleRules = value;
                if (smartControlScheduleRules != null) {
                    this.mScheduleRulesLiveData.postValue(smartControlScheduleRules);
                }
            }
        };
        ze0.a aVarB0 = qVarH.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.u5
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.z6(lVar2, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun editScheduleRule(par…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final MutableLiveData<LocalPast24hTempAndHumidityData> w7() {
        return this.past24HourReportLiveData;
    }

    public final void w9(BoostGetBean params) {
        kotlin.jvm.internal.j.h(params, "params");
        this._boostInfoLiveData.postValue(params);
    }

    public final ze0.q<ProgressCalibrationInfoResult> x7() {
        ze0.q qVarPostRequest = postRequest("get_progress_calibration_info", ProgressCalibrationInfoResult.class);
        final TRVRepository$getProgressCalibrationInfo$1 tRVRepository$getProgressCalibrationInfo$1 = new TRVRepository$getProgressCalibrationInfo$1(this);
        ze0.q qVarP = qVarPostRequest.P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.v6
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.y7(tRVRepository$getProgressCalibrationInfo$1, obj);
            }
        });
        final TRVRepository$getProgressCalibrationInfo$2 tRVRepository$getProgressCalibrationInfo$2 = new TRVRepository$getProgressCalibrationInfo$2(this);
        ze0.q qVarQ0 = qVarP.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.w6
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.z7(tRVRepository$getProgressCalibrationInfo$2, obj);
            }
        });
        final yf0.l<ProgressCalibrationInfoResult, pf0.j> lVar = new yf0.l<ProgressCalibrationInfoResult, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getProgressCalibrationInfo$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ProgressCalibrationInfoResult progressCalibrationInfoResult) {
                invoke2(progressCalibrationInfoResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ProgressCalibrationInfoResult progressCalibrationInfoResult) {
                this.this$0.mProgressCalibrationInfoLiveData.postValue(progressCalibrationInfoResult);
            }
        };
        ze0.q qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.x6
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.A7(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getProgressCalibrationInfo$4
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
                this.this$0.mProgressCalibrationInfoLiveData.postValue(new ProgressCalibrationInfoResult(0));
            }
        };
        ze0.q<ProgressCalibrationInfoResult> qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.y6
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.B7(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun getProgressCalibrati…    )\n            }\n    }");
        return qVarE;
    }

    public final void x9(SubDeviceInfoParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        postDeviceInfoData(params);
    }

    public final void y9(HoldOnGetBean params) {
        kotlin.jvm.internal.j.h(params, "params");
        this._holdOnInfoLiveData.postValue(params);
    }

    public final boolean z8() {
        LocalIoTBaseDevice value = getDeviceInfoLiveData().getValue();
        IoTSubDevice ioTSubDevice = value instanceof IoTSubDevice ? (IoTSubDevice) value : null;
        if (ioTSubDevice != null && ioTSubDevice.getTempHumNotification()) {
            return true;
        }
        TempHumidityAlertMainSwitchBean value2 = S1().getValue();
        return (value2 != null && value2.getEnable()) && ((ThingContext) this.mThingContext).getIoTDevice().isDataFromThing();
    }

    public final ze0.a z9(final NightModeInfo params) {
        kotlin.jvm.internal.j.h(params, "params");
        final NightModeInfo value = this.mNightModeInfoLiveData.getValue();
        ze0.q qVarPostRequest = postRequest("set_night_mode_info", params, Boolean.class);
        final TRVRepository$setNightModeInfo$1 tRVRepository$setNightModeInfo$1 = new TRVRepository$setNightModeInfo$1(this, params);
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.t8
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository.A9(tRVRepository$setNightModeInfo$1, obj);
            }
        });
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setNightModeInfo$2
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
                this.this$0.mNightModeInfoLiveData.postValue(params);
                this.this$0.mNightModeInfoEditLiveData.postValue(params);
            }
        };
        ze0.q qVarH = qVarQ0.H(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.u8
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.B9(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$setNightModeInfo$3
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
                NightModeInfo nightModeInfo = value;
                if (nightModeInfo != null) {
                    this.mNightModeInfoLiveData.postValue(nightModeInfo);
                }
            }
        };
        ze0.a aVarB0 = qVarH.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.v8
            @Override // df0.g
            public final void accept(Object obj) {
                TRVRepository.C9(lVar2, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setNightModeInfo(par…  .ignoreElements()\n    }");
        return aVarB0;
    }
}

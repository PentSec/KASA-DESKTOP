package com.tplink.libtpnetwork.robotnetwork.net.repo;

import androidx.core.app.FrameMetricsAggregator;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowResult;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.bean.ALRobotDevice;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotRunningInfo;
import com.tplink.libtpnetwork.robotnetwork.common.EnumRobotTransportType;
import com.tplink.libtpnetwork.robotnetwork.datamodel.AreaUnit;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanRecords;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ConsumableResult;
import com.tplink.libtpnetwork.robotnetwork.datamodel.DoNotDisturb;
import com.tplink.libtpnetwork.robotnetwork.datamodel.GetCustomCleanRuleInfoResult;
import com.tplink.libtpnetwork.robotnetwork.datamodel.GetRobotCleanConfigParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Method;
import com.tplink.libtpnetwork.robotnetwork.datamodel.MultipleRequest;
import com.tplink.libtpnetwork.robotnetwork.datamodel.MultipleResponse;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Request;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Response;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotBatteryInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfigParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanMode;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCollectDustStatus;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotErrorStatus;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotGotoChargeStatus;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotMopState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotPause;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotPromptStatus;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotStatus;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotSwitchCleanParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.SwitchFastMappingParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotCleanModeType;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotDetailRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 Â\u00012\u00020\u0001:\u0002Ã\u0001B\u0011\u0012\u0006\u0010E\u001a\u00020B¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\u0016\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000eH\u0002J\u001e\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\u0016\u0010\u001b\u001a\u00020\u00042\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018J\u0006\u0010\u001c\u001a\u00020\u0004J\b\u0010\u001d\u001a\u00020\u0004H\u0014J\u0006\u0010\u001e\u001a\u00020\u0004J\u000e\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fJ\u0006\u0010\"\u001a\u00020\u0004J\u000e\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#J\u001c\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010'\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u0002J\u000e\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u0002J\u0006\u0010,\u001a\u00020\u0002J\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00160\bJ\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010.\u001a\u00020\u0002J\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u00101\u001a\u000200J\u0014\u00104\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u00103\u001a\u00020\u0002J\u0014\u00106\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u00105\u001a\u00020\u0002J\u0014\u00108\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u00107\u001a\u00020\u0002J\u000e\u00109\u001a\u00020%2\u0006\u0010\u0012\u001a\u00020\u0002J\u001c\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0002J\u000e\u0010<\u001a\u00020\u00042\u0006\u0010;\u001a\u00020\u0002J\u001a\u0010?\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010>\u001a\u0004\u0018\u00010=J\b\u0010@\u001a\u0004\u0018\u00010\u001fJ\b\u0010A\u001a\u0004\u0018\u00010=R\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010H\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010K\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010Q\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010JR\u0018\u0010T\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010W\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR)\u0010^\u001a\u0010\u0012\f\u0012\n Y*\u0004\u0018\u00010\u00130\u00130X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R!\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00130_8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b`\u0010[\u001a\u0004\ba\u0010bR#\u0010f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010[\u001a\u0004\be\u0010]R#\u0010i\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130_8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bg\u0010[\u001a\u0004\bh\u0010bR#\u0010l\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160_8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bj\u0010[\u001a\u0004\bk\u0010bR)\u0010q\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020n\u0018\u00010m0_8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bo\u0010[\u001a\u0004\bp\u0010bR)\u0010t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010m0_8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\br\u0010[\u001a\u0004\bs\u0010bR!\u0010x\u001a\b\u0012\u0004\u0012\u00020u0X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bv\u0010[\u001a\u0004\bw\u0010]R!\u0010{\u001a\b\u0012\u0004\u0012\u00020u0_8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\by\u0010[\u001a\u0004\bz\u0010bR!\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020|0X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b}\u0010[\u001a\u0004\b~\u0010]R$\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020|0X8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010[\u001a\u0005\b\u0081\u0001\u0010]R$\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020X8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010[\u001a\u0005\b\u0084\u0001\u0010]R&\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00020\u00020\u0086\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0087\u0001\u0010[\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R&\u0010\u008f\u0001\u001a\t\u0012\u0004\u0012\u00020\u00020\u008b\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u008c\u0001\u0010[\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R&\u0010\u0092\u0001\u001a\t\u0012\u0004\u0012\u00020\u00020\u008b\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0090\u0001\u0010[\u001a\u0006\b\u0091\u0001\u0010\u008e\u0001R,\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0093\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R,\u0010¢\u0001\u001a\u0005\u0018\u00010\u009b\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R+\u0010©\u0001\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R\u0018\u0010\u00ad\u0001\u001a\u00030ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R \u0010²\u0001\u001a\u00030®\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b¯\u0001\u0010[\u001a\u0006\b°\u0001\u0010±\u0001R+\u0010¶\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030³\u00010m0X8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b´\u0001\u0010[\u001a\u0005\bµ\u0001\u0010]R+\u0010¹\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030³\u00010m0_8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b·\u0001\u0010[\u001a\u0005\b¸\u0001\u0010bR$\u0010¼\u0001\u001a\b\u0012\u0004\u0012\u00020\u00160X8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\bº\u0001\u0010[\u001a\u0005\b»\u0001\u0010]R$\u0010¿\u0001\u001a\b\u0012\u0004\u0012\u00020\u00160_8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b½\u0001\u0010[\u001a\u0005\b¾\u0001\u0010b¨\u0006Ä\u0001"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotDetailRepository;", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotRepository;", "", "restart", "Lpf0/j;", "X2", "W2", "T2", "Lze0/q;", "Lcom/tplink/iot/cloud/bean/thing/result/ThingShadowResult;", "Q3", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/Response;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/MultipleResponse;", "responses", "Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotRunningInfo;", "C3", "info", "s4", "isInCleanTask", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "cleanConfig", "o4", "", "V2", "", "Lcom/tplink/iot/cloud/bean/thing/common/ThingEventData;", "eventDataList", "t4", "u4", "unsubscribeTopic", "P3", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType;", "cleanMode", "r4", "S2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotComponent;", "component", "Lze0/a;", "u3", "needRefreshShadow", "requestBySerial", "x3", "changing", "T3", "Z2", "H3", "mappingOn", "f4", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotSwitchCleanParams;", "cleanParams", "Z3", "gotoCharge", "i4", "collectDust", "c4", "pause", "l4", "q3", "W3", "show", "q4", "", "mapId", "O3", "a3", "b3", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "o", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "mDeviceContext", "p", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "mRobotDefaultCleanConfig", "q", "Z", "mIsChangingRobotStatus", "Lio/reactivex/disposables/b;", "r", "Lio/reactivex/disposables/b;", "mStartAutoRefreshShadowTimerDisposable", "s", "mAutoRefreshShadowTimerEnable", "t", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType;", "mCleanModeRecord", "u", "Ljava/lang/String;", "mCleanModeRecordMapId", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "v", "Lpf0/f;", "j3", "()Landroidx/lifecycle/MutableLiveData;", "mRobotGlobalCleanConfigLiveData", "Landroidx/lifecycle/LiveData;", "w", "E3", "()Landroidx/lifecycle/LiveData;", "robotGlobalCleanConfigLiveData", "x", "l3", "mRobotRunningCleanConfigLiveData", "y", "G3", "robotRunningCleanConfigLiveData", "z", "e3", "curCustomRuleIdLiveData", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanItemParams;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "p3", "robotCleanAreaListLiveData", "B", "t3", "robotCleanRoomListLiveData", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/DoNotDisturb;", "C", "i3", "mRobotDoNotDisturbLiveData", "D", "D3", "robotDoNotDisturbLiveData", "", ExifInterface.LONGITUDE_EAST, "g3", "mConsumableLiveData", "F", "d3", "consumableLiveData", "G", "o3", "mShowRobotDoNotDisturbLiveData", "Landroidx/lifecycle/MediatorLiveData;", "H", "N3", "()Landroidx/lifecycle/MediatorLiveData;", "showRobotDoNotDisturbLiveData", "Lcom/tplink/libcloud/utils/SingleLiveEvent;", "I", "n3", "()Lcom/tplink/libcloud/utils/SingleLiveEvent;", "mShowMaintenanceLiveData", "J", "M3", "showMaintenanceLiveData", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/GetCustomCleanRuleInfoResult;", "K", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/GetCustomCleanRuleInfoResult;", "f3", "()Lcom/tplink/libtpnetwork/robotnetwork/datamodel/GetCustomCleanRuleInfoResult;", "V3", "(Lcom/tplink/libtpnetwork/robotnetwork/datamodel/GetCustomCleanRuleInfoResult;)V", "customCleanRuleInfoResultCache", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecords;", "L", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecords;", "c3", "()Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecords;", "U3", "(Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecords;)V", "cleanRecordsCache", "M", "Ljava/lang/Integer;", "Y2", "()Ljava/lang/Integer;", "S3", "(Ljava/lang/Integer;)V", "areaUnitCache", "Ljava/util/concurrent/atomic/AtomicBoolean;", "N", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mIsGettingDetailInstantInfo", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/MultipleRequest;", "O", "h3", "()Lcom/tplink/libtpnetwork/robotnetwork/datamodel/MultipleRequest;", "mDetailInstantInfoRequest", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotPromptStatus;", "P", "k3", "mRobotPromptStatusListLiveData", "Q", "F3", "robotPromptStatusListLiveData", "R", "m3", "mRobotVacStatusLiveData", ExifInterface.LATITUDE_SOUTH, "L3", "robotVacStatusLiveData", "<init>", "(Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", ExifInterface.GPS_DIRECTION_TRUE, "a", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotDetailRepository extends RobotRepository {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final pf0.f robotCleanAreaListLiveData;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final pf0.f robotCleanRoomListLiveData;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final pf0.f mRobotDoNotDisturbLiveData;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final pf0.f robotDoNotDisturbLiveData;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final pf0.f mConsumableLiveData;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final pf0.f consumableLiveData;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final pf0.f mShowRobotDoNotDisturbLiveData;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final pf0.f showRobotDoNotDisturbLiveData;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final pf0.f mShowMaintenanceLiveData;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final pf0.f showMaintenanceLiveData;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private GetCustomCleanRuleInfoResult customCleanRuleInfoResultCache;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private CleanRecords cleanRecordsCache;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private Integer areaUnitCache;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final AtomicBoolean mIsGettingDetailInstantInfo;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private final pf0.f mDetailInstantInfoRequest;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final pf0.f mRobotPromptStatusListLiveData;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final pf0.f robotPromptStatusListLiveData;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private final pf0.f mRobotVacStatusLiveData;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private final pf0.f robotVacStatusLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final TPRobotDeviceContext mDeviceContext;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final RobotCleanConfig mRobotDefaultCleanConfig;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean mIsChangingRobotStatus;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mStartAutoRefreshShadowTimerDisposable;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean mAutoRefreshShadowTimerEnable;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private RobotCleanModeType mCleanModeRecord;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private String mCleanModeRecordMapId;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mRobotGlobalCleanConfigLiveData;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final pf0.f robotGlobalCleanConfigLiveData;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mRobotRunningCleanConfigLiveData;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final pf0.f robotRunningCleanConfigLiveData;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final pf0.f curCustomRuleIdLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotDetailRepository(TPRobotDeviceContext mDeviceContext) {
        super(mDeviceContext);
        kotlin.jvm.internal.j.h(mDeviceContext, "mDeviceContext");
        this.mDeviceContext = mDeviceContext;
        this.mRobotDefaultCleanConfig = new RobotCleanConfig(0, 0, 0, null, 15, null);
        this.mRobotGlobalCleanConfigLiveData = kotlin.b.b(new yf0.a<MutableLiveData<RobotCleanConfig>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$mRobotGlobalCleanConfigLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<RobotCleanConfig> invoke() {
                return new MutableLiveData<>(this.this$0.mRobotDefaultCleanConfig);
            }
        });
        this.robotGlobalCleanConfigLiveData = kotlin.b.b(new yf0.a<MutableLiveData<RobotCleanConfig>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$robotGlobalCleanConfigLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<RobotCleanConfig> invoke() {
                return this.this$0.j3();
            }
        });
        this.mRobotRunningCleanConfigLiveData = kotlin.b.b(new yf0.a<MutableLiveData<RobotCleanConfig>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$mRobotRunningCleanConfigLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<RobotCleanConfig> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.robotRunningCleanConfigLiveData = kotlin.b.b(new yf0.a<MutableLiveData<RobotCleanConfig>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$robotRunningCleanConfigLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<RobotCleanConfig> invoke() {
                return this.this$0.l3();
            }
        });
        this.curCustomRuleIdLiveData = kotlin.b.b(new RobotDetailRepository$curCustomRuleIdLiveData$2(this));
        this.robotCleanAreaListLiveData = kotlin.b.b(new RobotDetailRepository$robotCleanAreaListLiveData$2(this));
        this.robotCleanRoomListLiveData = kotlin.b.b(new RobotDetailRepository$robotCleanRoomListLiveData$2(this));
        this.mRobotDoNotDisturbLiveData = kotlin.b.b(new yf0.a<MutableLiveData<DoNotDisturb>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$mRobotDoNotDisturbLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<DoNotDisturb> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.robotDoNotDisturbLiveData = kotlin.b.b(new yf0.a<MutableLiveData<DoNotDisturb>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$robotDoNotDisturbLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<DoNotDisturb> invoke() {
                return this.this$0.i3();
            }
        });
        this.mConsumableLiveData = kotlin.b.b(new yf0.a<MutableLiveData<int[]>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$mConsumableLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<int[]> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.consumableLiveData = kotlin.b.b(new yf0.a<MutableLiveData<int[]>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$consumableLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<int[]> invoke() {
                return this.this$0.g3();
            }
        });
        this.mShowRobotDoNotDisturbLiveData = kotlin.b.b(new RobotDetailRepository$mShowRobotDoNotDisturbLiveData$2(this));
        this.showRobotDoNotDisturbLiveData = kotlin.b.b(new RobotDetailRepository$showRobotDoNotDisturbLiveData$2(this));
        this.mShowMaintenanceLiveData = kotlin.b.b(new yf0.a<SingleLiveEvent<Boolean>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$mShowMaintenanceLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final SingleLiveEvent<Boolean> invoke() {
                return new SingleLiveEvent<>();
            }
        });
        this.showMaintenanceLiveData = kotlin.b.b(new yf0.a<SingleLiveEvent<Boolean>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$showMaintenanceLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final SingleLiveEvent<Boolean> invoke() {
                return this.this$0.n3();
            }
        });
        this.mIsGettingDetailInstantInfo = new AtomicBoolean(false);
        this.mDetailInstantInfoRequest = kotlin.b.b(new yf0.a<MultipleRequest>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$mDetailInstantInfoRequest$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MultipleRequest invoke() {
                return new MultipleRequest(kotlin.collections.r.n(new Request(Method.GET_VAC_STATUS, (Object) null), new Request(Method.GET_CLEAN_STATUS, (Object) null), new Request(Method.GET_BATTERY_INFO, (Object) null), new Request(Method.GET_MOP_STATE, (Object) null), new Request(Method.GET_CLEAN_INFO, (Object) null)));
            }
        });
        this.mRobotPromptStatusListLiveData = kotlin.b.b(new yf0.a<MutableLiveData<List<? extends RobotPromptStatus>>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$mRobotPromptStatusListLiveData$2
            @Override // yf0.a
            public final MutableLiveData<List<? extends RobotPromptStatus>> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.robotPromptStatusListLiveData = kotlin.b.b(new yf0.a<MutableLiveData<List<? extends RobotPromptStatus>>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$robotPromptStatusListLiveData$2
            {
                super(0);
            }

            @Override // yf0.a
            public final MutableLiveData<List<? extends RobotPromptStatus>> invoke() {
                return this.this$0.k3();
            }
        });
        this.mRobotVacStatusLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Integer>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$mRobotVacStatusLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Integer> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.robotVacStatusLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Integer>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$robotVacStatusLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Integer> invoke() {
                return this.this$0.m3();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean A3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t B3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RobotRunningInfo C3(Response<MultipleResponse> responses) {
        List<Response<?>> responses2;
        RobotCleanInfo robotCleanInfo;
        RobotRunningInfo robotRunningInfo = new RobotRunningInfo(null, null, null, null, null, null, null, null, null, FrameMetricsAggregator.EVERY_DURATION, null);
        MultipleResponse result = responses.getResult();
        if (result != null) {
            if (!responses.isSuccess()) {
                result = null;
            }
            if (result != null && (responses2 = result.getResponses()) != null) {
                Iterator<T> it = responses2.iterator();
                while (it.hasNext()) {
                    Response response = (Response) it.next();
                    String method = response.getMethod();
                    if (kotlin.jvm.internal.j.c(method, Method.GET_VAC_STATUS.getValue())) {
                        RobotStatus robotStatus = (RobotStatus) e90.g.p(response.getResult(), RobotStatus.class);
                        if (robotStatus != null) {
                            robotRunningInfo.setStatus(Integer.valueOf(robotStatus.getStatus()));
                            robotRunningInfo.setErrStatus(g90.a.d(robotStatus.getErrCodeList(), robotStatus.getErrIdList()));
                            List<RobotPromptStatus> listH = g90.a.h(robotStatus.getPromptCodeList(), robotStatus.getPromptIdList());
                            if (listH != null) {
                                k3().postValue(listH);
                            }
                            m3().postValue(Integer.valueOf(robotStatus.getStatus()));
                        }
                    } else if (kotlin.jvm.internal.j.c(method, Method.GET_CLEAN_STATUS.getValue())) {
                        RobotCleanMode robotCleanMode = (RobotCleanMode) e90.g.p(response.getResult(), RobotCleanMode.class);
                        if (robotCleanMode != null) {
                            robotRunningInfo.setCleanMode(Integer.valueOf(robotCleanMode.getCleanMode()));
                            robotRunningInfo.setWorkStatus(robotCleanMode.getWorkStatus());
                        }
                    } else if (kotlin.jvm.internal.j.c(method, Method.GET_BATTERY_INFO.getValue())) {
                        RobotBatteryInfo robotBatteryInfo = (RobotBatteryInfo) e90.g.p(response.getResult(), RobotBatteryInfo.class);
                        if (robotBatteryInfo != null) {
                            robotRunningInfo.setBattery(Integer.valueOf(robotBatteryInfo.getBattery()));
                        }
                    } else if (kotlin.jvm.internal.j.c(method, Method.GET_MOP_STATE.getValue())) {
                        RobotMopState robotMopState = (RobotMopState) e90.g.p(response.getResult(), RobotMopState.class);
                        if (robotMopState != null) {
                            robotRunningInfo.setMopEquipped(Boolean.valueOf(robotMopState.getMopEquipped()));
                        }
                    } else if (kotlin.jvm.internal.j.c(method, Method.GET_CLEAN_INFO.getValue()) && (robotCleanInfo = (RobotCleanInfo) e90.g.p(response.getResult(), RobotCleanInfo.class)) != null) {
                        robotRunningInfo.setCleanTime(Integer.valueOf(robotCleanInfo.getCleanTime()));
                        robotRunningInfo.setCleanArea(Integer.valueOf(robotCleanInfo.getCleanArea()));
                        robotRunningInfo.setUnCleanArea(Integer.valueOf(robotCleanInfo.getUnCleanArea()));
                    }
                }
            }
        }
        return robotRunningInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer I3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Integer) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t J3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ze0.q<ThingShadowResult> Q3() {
        ze0.q<ThingShadowResult> thingShadow = getThingShadow(this.mDeviceContext.getThingUrl(), this.mDeviceContext.getThingName());
        final yf0.l<ThingShadowResult, ThingShadowResult> lVar = new yf0.l<ThingShadowResult, ThingShadowResult>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$refreshThingShadow$1
            {
                super(1);
            }

            @Override // yf0.l
            public final ThingShadowResult invoke(ThingShadowResult it) {
                kotlin.jvm.internal.j.h(it, "it");
                ((TPRobotDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mThingContext).setThingShadow(it);
                ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mClientManager.b3();
                return it;
            }
        };
        ze0.q qVarI0 = thingShadow.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.w
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotDetailRepository.R3(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "private fun refreshThing…   it\n            }\n    }");
        return qVarI0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ThingShadowResult R3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ThingShadowResult) tmp0.invoke(obj);
    }

    private final void T2() {
        io.reactivex.disposables.b bVar = this.mStartAutoRefreshShadowTimerDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        ze0.q<Long> qVarF1 = ze0.q.f1(8L, TimeUnit.SECONDS);
        final yf0.l<Long, pf0.j> lVar = new yf0.l<Long, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$createAutoRefreshShadowTimer$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
                invoke2(l11);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Long l11) {
                qb0.a.d("RobotDetailRepository", "createAutoRefreshShadowTimer() -> doOnNext() \n mStartAutoRefreshShadowTimerDisposable = " + this.this$0.mStartAutoRefreshShadowTimerDisposable);
                this.this$0.Q3().L0();
            }
        };
        this.mStartAutoRefreshShadowTimerDisposable = qVarF1.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.r
            @Override // df0.g
            public final void accept(Object obj) {
                RobotDetailRepository.U2(lVar, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int V2() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        return (calendar.get(11) * 60) + calendar.get(12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W2() {
        qb0.a.d("RobotDetailRepository", "disableAutoRefreshShadowTimer() \n mStartAutoRefreshShadowTimerDisposable = " + this.mStartAutoRefreshShadowTimerDisposable);
        this.mAutoRefreshShadowTimerEnable = false;
        io.reactivex.disposables.b bVar = this.mStartAutoRefreshShadowTimerDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X2(boolean z11) {
        this.mAutoRefreshShadowTimerEnable = true;
        if (!z11) {
            io.reactivex.disposables.b bVar = this.mStartAutoRefreshShadowTimerDisposable;
            if ((bVar == null || bVar.isDisposed()) ? false : true) {
                return;
            }
        }
        T2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean X3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean a4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean d4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<int[]> g3() {
        return (MutableLiveData) this.mConsumableLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean g4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    private final MultipleRequest h3() {
        return (MultipleRequest) this.mDetailInstantInfoRequest.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<DoNotDisturb> i3() {
        return (MutableLiveData) this.mRobotDoNotDisturbLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<RobotCleanConfig> j3() {
        return (MutableLiveData) this.mRobotGlobalCleanConfigLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean j4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<List<RobotPromptStatus>> k3() {
        return (MutableLiveData) this.mRobotPromptStatusListLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<RobotCleanConfig> l3() {
        return (MutableLiveData) this.mRobotRunningCleanConfigLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Integer> m3() {
        return (MutableLiveData) this.mRobotVacStatusLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean m4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SingleLiveEvent<Boolean> n3() {
        return (SingleLiveEvent) this.mShowMaintenanceLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Boolean> o3() {
        return (MutableLiveData) this.mShowRobotDoNotDisturbLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o4(boolean z11, RobotCleanConfig robotCleanConfig) {
        if (z11) {
            if (robotCleanConfig == null) {
                robotCleanConfig = G3().getValue();
            }
            RobotCleanConfig robotCleanConfig2 = robotCleanConfig;
            if (robotCleanConfig2 != null) {
                l3().postValue(RobotCleanConfig.copy$default(robotCleanConfig2, 0, 0, 0, null, 15, null));
                return;
            }
            return;
        }
        if (robotCleanConfig == null) {
            robotCleanConfig = E3().getValue();
        }
        RobotCleanConfig robotCleanConfig3 = robotCleanConfig;
        if (robotCleanConfig3 != null) {
            j3().postValue(RobotCleanConfig.copy$default(robotCleanConfig3, 0, 0, 0, null, 15, null));
        }
    }

    static /* synthetic */ void p4(RobotDetailRepository robotDetailRepository, boolean z11, RobotCleanConfig robotCleanConfig, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        if ((i11 & 2) != 0) {
            robotCleanConfig = null;
        }
        robotDetailRepository.o4(z11, robotCleanConfig);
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
    public final void s4(RobotRunningInfo robotRunningInfo) {
        RobotBaseDeviceInfo robotBaseDeviceInfo;
        ALRobotDevice ioTDevice = this.mDeviceContext.getIoTDevice();
        if (ioTDevice == null || (robotBaseDeviceInfo = ioTDevice.getRobotBaseDeviceInfo()) == null) {
            return;
        }
        Integer status = robotRunningInfo.getStatus();
        if (status != null) {
            status.intValue();
            if (!(!this.mIsChangingRobotStatus)) {
                status = null;
            }
            if (status != null) {
                robotBaseDeviceInfo.setVacStatus(status.intValue());
            }
        }
        Integer battery = robotRunningInfo.getBattery();
        if (battery != null) {
            robotBaseDeviceInfo.setBatteryPercentage(battery.intValue());
        }
        Integer cleanArea = robotRunningInfo.getCleanArea();
        if (cleanArea != null) {
            robotBaseDeviceInfo.setCleanArea(cleanArea.intValue());
        }
        Integer cleanTime = robotRunningInfo.getCleanTime();
        if (cleanTime != null) {
            robotBaseDeviceInfo.setCleanTime(cleanTime.intValue());
        }
        Integer cleanMode = robotRunningInfo.getCleanMode();
        if (cleanMode != null) {
            robotBaseDeviceInfo.setCleanStatus(cleanMode.intValue());
        }
        List<RobotErrorStatus> errStatus = robotRunningInfo.getErrStatus();
        if (errStatus != null) {
            robotBaseDeviceInfo.setErrorStatusList(errStatus);
        }
        Boolean mopEquipped = robotRunningInfo.getMopEquipped();
        if (mopEquipped != null) {
            robotBaseDeviceInfo.setMopEquipped(mopEquipped.booleanValue());
        }
        Boolean workStatus = robotRunningInfo.getWorkStatus();
        if (workStatus != null) {
            robotBaseDeviceInfo.setWorkStatus(workStatus.booleanValue());
        }
        this.mClientManager.b3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e v3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean y3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t z3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    public final LiveData<DoNotDisturb> D3() {
        return (LiveData) this.robotDoNotDisturbLiveData.getValue();
    }

    public final LiveData<RobotCleanConfig> E3() {
        return (LiveData) this.robotGlobalCleanConfigLiveData.getValue();
    }

    public final LiveData<List<RobotPromptStatus>> F3() {
        return (LiveData) this.robotPromptStatusListLiveData.getValue();
    }

    public final LiveData<RobotCleanConfig> G3() {
        return (LiveData) this.robotRunningCleanConfigLiveData.getValue();
    }

    public final ze0.q<Integer> H3() {
        ze0.q qVarK = q0(new Request(Method.GET_VAC_STATUS, (Object) null), RobotStatus.class, EnumRobotTransportType.LOCAL).k(e90.g.g());
        final yf0.l<RobotStatus, Integer> lVar = new yf0.l<RobotStatus, Integer>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$getRobotStatus$1
            {
                super(1);
            }

            @Override // yf0.l
            public final Integer invoke(RobotStatus it) {
                RobotBaseDeviceInfo robotBaseDeviceInfo;
                kotlin.jvm.internal.j.h(it, "it");
                ALRobotDevice ioTDevice = this.this$0.mDeviceContext.getIoTDevice();
                if (ioTDevice != null && (robotBaseDeviceInfo = ioTDevice.getRobotBaseDeviceInfo()) != null) {
                    RobotDetailRepository robotDetailRepository = this.this$0;
                    robotBaseDeviceInfo.setVacStatus(it.getStatus());
                    robotBaseDeviceInfo.setErrorStatusList(g90.a.d(it.getErrCodeList(), it.getErrIdList()));
                    ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) robotDetailRepository).mClientManager.b3();
                }
                this.this$0.m3().postValue(Integer.valueOf(it.getStatus()));
                return Integer.valueOf(it.getStatus());
            }
        };
        ze0.q qVarI0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.c0
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotDetailRepository.I3(lVar, obj);
            }
        });
        final yf0.l<Throwable, ze0.t<? extends Integer>> lVar2 = new yf0.l<Throwable, ze0.t<? extends Integer>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$getRobotStatus$2
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends Integer> invoke(Throwable throwable) {
                ALRobotDevice ioTDevice;
                RobotBaseDeviceInfo robotBaseDeviceInfo;
                kotlin.jvm.internal.j.h(throwable, "throwable");
                return (!this.this$0.tryRemote(throwable) || (ioTDevice = this.this$0.mDeviceContext.getIoTDevice()) == null || (robotBaseDeviceInfo = ioTDevice.getRobotBaseDeviceInfo()) == null) ? ze0.q.L(throwable) : ze0.q.h0(Integer.valueOf(robotBaseDeviceInfo.getVacStatus()));
            }
        };
        ze0.q qVarQ0 = qVarI0.q0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.i0
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotDetailRepository.J3(lVar2, obj);
            }
        });
        final RobotDetailRepository$getRobotStatus$3 robotDetailRepository$getRobotStatus$3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$getRobotStatus$3
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.g("RobotDetailRepository", th2, "getRobotStatus() failed", new Object[0]);
            }
        };
        ze0.q<Integer> qVarE = qVarQ0.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.j0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotDetailRepository.K3(robotDetailRepository$getRobotStatus$3, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun getRobotStatus(): Ob…led\")\n            }\n    }");
        return qVarE;
    }

    public final LiveData<Integer> L3() {
        return (LiveData) this.robotVacStatusLiveData.getValue();
    }

    public final SingleLiveEvent<Boolean> M3() {
        return (SingleLiveEvent) this.showMaintenanceLiveData.getValue();
    }

    public final MediatorLiveData<Boolean> N3() {
        return (MediatorLiveData) this.showRobotDoNotDisturbLiveData.getValue();
    }

    public final void O3(RobotCleanModeType robotCleanModeType, String str) {
        this.mCleanModeRecord = robotCleanModeType;
        this.mCleanModeRecordMapId = str;
    }

    public final void P3() {
        this.mIsGettingDetailInstantInfo.set(false);
        T3(false);
    }

    public final void S2() {
        RobotBaseDeviceInfo robotBaseDeviceInfo;
        ALRobotDevice ioTDevice = this.mDeviceContext.getIoTDevice();
        if (ioTDevice == null || (robotBaseDeviceInfo = ioTDevice.getRobotBaseDeviceInfo()) == null) {
            return;
        }
        robotBaseDeviceInfo.setCleanArea(0);
        robotBaseDeviceInfo.setCleanTime(0);
        this.mClientManager.b3();
    }

    public final void S3(Integer num) {
        this.areaUnitCache = num;
    }

    public final void T3(boolean z11) {
        this.mIsChangingRobotStatus = z11;
    }

    public final void U3(CleanRecords cleanRecords) {
        this.cleanRecordsCache = cleanRecords;
    }

    public final void V3(GetCustomCleanRuleInfoResult getCustomCleanRuleInfoResult) {
        this.customCleanRuleInfoResultCache = getCustomCleanRuleInfoResult;
    }

    public final ze0.q<Boolean> W3(final RobotCleanConfig cleanConfig, final boolean isInCleanTask) {
        kotlin.jvm.internal.j.h(cleanConfig, "cleanConfig");
        ze0.q qVarK = q0(new Request(Method.SET_CLEAN_ATTR, new RobotCleanConfigParams(isInCleanTask ? RobotCleanConfigParams.TYPE_RUNNING : RobotCleanConfigParams.TYPE_GLOBAL, cleanConfig)), Void.class, null).k(e90.g.j());
        final yf0.l<Response<Void>, Boolean> lVar = new yf0.l<Response<Void>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$setRobotCleanConfig$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final Boolean invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                this.this$0.o4(isInCleanTask, cleanConfig);
                return Boolean.TRUE;
            }
        };
        ze0.q qVarI0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.e0
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotDetailRepository.X3(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$setRobotCleanConfig$2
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
                RobotDetailRepository.p4(this.this$0, isInCleanTask, null, 2, null);
                qb0.a.g("RobotDetailRepository", th2, "setRobotCleanConfig() failed", new Object[0]);
            }
        };
        ze0.q<Boolean> qVarE = qVarI0.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.f0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotDetailRepository.Y3(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun setRobotCleanConfig(…led\")\n            }\n    }");
        return qVarE;
    }

    /* JADX INFO: renamed from: Y2, reason: from getter */
    public final Integer getAreaUnitCache() {
        return this.areaUnitCache;
    }

    /* JADX INFO: renamed from: Z2, reason: from getter */
    public final boolean getMIsChangingRobotStatus() {
        return this.mIsChangingRobotStatus;
    }

    public final ze0.q<Boolean> Z3(final RobotSwitchCleanParams cleanParams) {
        kotlin.jvm.internal.j.h(cleanParams, "cleanParams");
        ze0.q qVarK = q0(new Request(Method.SET_SWITCH_CLEAN, cleanParams), Void.class, null).k(e90.g.j());
        final yf0.l<Response<Void>, Boolean> lVar = new yf0.l<Response<Void>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$switchCleanState$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final Boolean invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                Integer numValueOf = Integer.valueOf(cleanParams.getCleanMode());
                RobotSwitchCleanParams robotSwitchCleanParams = cleanParams;
                numValueOf.intValue();
                if (!robotSwitchCleanParams.getCleanOn()) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    RobotCleanModeType robotCleanModeTypeFromValue$default = RobotCleanModeType.Companion.fromValue$default(RobotCleanModeType.INSTANCE, Integer.valueOf(numValueOf.intValue()), null, null, 6, null);
                    if (robotCleanModeTypeFromValue$default != null) {
                        this.r4(robotCleanModeTypeFromValue$default);
                    }
                }
                return Boolean.TRUE;
            }
        };
        ze0.q qVarI0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.s
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotDetailRepository.a4(lVar, obj);
            }
        });
        final RobotDetailRepository$switchCleanState$2 robotDetailRepository$switchCleanState$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$switchCleanState$2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.g("RobotDetailRepository", th2, "switchCleanState() failed", new Object[0]);
            }
        };
        ze0.q<Boolean> qVarE = qVarI0.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.t
            @Override // df0.g
            public final void accept(Object obj) {
                RobotDetailRepository.b4(robotDetailRepository$switchCleanState$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun switchCleanState(cle…nState() failed\") }\n    }");
        return qVarE;
    }

    /* JADX INFO: renamed from: a3, reason: from getter */
    public final RobotCleanModeType getMCleanModeRecord() {
        return this.mCleanModeRecord;
    }

    /* JADX INFO: renamed from: b3, reason: from getter */
    public final String getMCleanModeRecordMapId() {
        return this.mCleanModeRecordMapId;
    }

    /* JADX INFO: renamed from: c3, reason: from getter */
    public final CleanRecords getCleanRecordsCache() {
        return this.cleanRecordsCache;
    }

    public final ze0.q<Boolean> c4(boolean collectDust) {
        ze0.q qVarK = q0(new Request(Method.SET_SWITCH_DUST_COLLECTION, new RobotCollectDustStatus(collectDust)), Void.class, null).k(e90.g.j());
        final RobotDetailRepository$switchCollectDustState$1 robotDetailRepository$switchCollectDustState$1 = new yf0.l<Response<Void>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$switchCollectDustState$1
            @Override // yf0.l
            public final Boolean invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q qVarI0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.o0
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotDetailRepository.d4(robotDetailRepository$switchCollectDustState$1, obj);
            }
        });
        final RobotDetailRepository$switchCollectDustState$2 robotDetailRepository$switchCollectDustState$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$switchCollectDustState$2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.g("RobotDetailRepository", th2, "switchCollectDustState() failed", new Object[0]);
            }
        };
        ze0.q<Boolean> qVarE = qVarI0.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.p0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotDetailRepository.e4(robotDetailRepository$switchCollectDustState$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "postSingle(request, Void…ectDustState() failed\") }");
        return qVarE;
    }

    public final MutableLiveData<int[]> d3() {
        return (MutableLiveData) this.consumableLiveData.getValue();
    }

    public final LiveData<Integer> e3() {
        Object value = this.curCustomRuleIdLiveData.getValue();
        kotlin.jvm.internal.j.g(value, "<get-curCustomRuleIdLiveData>(...)");
        return (LiveData) value;
    }

    /* JADX INFO: renamed from: f3, reason: from getter */
    public final GetCustomCleanRuleInfoResult getCustomCleanRuleInfoResultCache() {
        return this.customCleanRuleInfoResultCache;
    }

    public final ze0.q<Boolean> f4(boolean mappingOn) {
        ze0.q qVarK = q0(new Request(Method.SWITCH_FAST_MAPPING, new SwitchFastMappingParams(mappingOn)), Void.class, null).k(e90.g.j());
        final RobotDetailRepository$switchFastMapping$1 robotDetailRepository$switchFastMapping$1 = new yf0.l<Response<Void>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$switchFastMapping$1
            @Override // yf0.l
            public final Boolean invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q qVarI0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.k0
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotDetailRepository.g4(robotDetailRepository$switchFastMapping$1, obj);
            }
        });
        final RobotDetailRepository$switchFastMapping$2 robotDetailRepository$switchFastMapping$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$switchFastMapping$2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.g("RobotDetailRepository", th2, "switchFastMapping() failed", new Object[0]);
            }
        };
        ze0.q<Boolean> qVarE = qVarI0.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.l0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotDetailRepository.h4(robotDetailRepository$switchFastMapping$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "postSingle(request, Void…hFastMapping() failed\") }");
        return qVarE;
    }

    public final ze0.q<Boolean> i4(boolean gotoCharge) {
        ze0.q qVarK = q0(new Request(Method.SET_SWITCH_CHARGE, new RobotGotoChargeStatus(gotoCharge)), Void.class, null).k(e90.g.j());
        final RobotDetailRepository$switchGotoChargeState$1 robotDetailRepository$switchGotoChargeState$1 = new yf0.l<Response<Void>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$switchGotoChargeState$1
            @Override // yf0.l
            public final Boolean invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q qVarI0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.u
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotDetailRepository.j4(robotDetailRepository$switchGotoChargeState$1, obj);
            }
        });
        final RobotDetailRepository$switchGotoChargeState$2 robotDetailRepository$switchGotoChargeState$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$switchGotoChargeState$2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.g("RobotDetailRepository", th2, "switchGotoChargeState() failed", new Object[0]);
            }
        };
        ze0.q<Boolean> qVarE = qVarI0.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.v
            @Override // df0.g
            public final void accept(Object obj) {
                RobotDetailRepository.k4(robotDetailRepository$switchGotoChargeState$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "postSingle(request, Void…oChargeState() failed\") }");
        return qVarE;
    }

    public final ze0.q<Boolean> l4(boolean pause) {
        ze0.q qVarK = q0(new Request(Method.SET_ROBOT_PAUSE, new RobotPause(pause)), Void.class, null).k(e90.g.j());
        final RobotDetailRepository$switchPauseState$1 robotDetailRepository$switchPauseState$1 = new yf0.l<Response<Void>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$switchPauseState$1
            @Override // yf0.l
            public final Boolean invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q qVarI0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.x
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotDetailRepository.m4(robotDetailRepository$switchPauseState$1, obj);
            }
        });
        final RobotDetailRepository$switchPauseState$2 robotDetailRepository$switchPauseState$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$switchPauseState$2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.g("RobotDetailRepository", th2, "switchPauseState() failed", new Object[0]);
            }
        };
        ze0.q<Boolean> qVarE = qVarI0.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.y
            @Override // df0.g
            public final void accept(Object obj) {
                RobotDetailRepository.n4(robotDetailRepository$switchPauseState$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "postSingle(request, Void…chPauseState() failed\") }");
        return qVarE;
    }

    public final LiveData<List<RobotCleanItemParams>> p3() {
        Object value = this.robotCleanAreaListLiveData.getValue();
        kotlin.jvm.internal.j.g(value, "<get-robotCleanAreaListLiveData>(...)");
        return (LiveData) value;
    }

    public final ze0.a q3(final boolean isInCleanTask) {
        ze0.q qVarK = q0(new Request(Method.GET_CLEAN_ATTR, new GetRobotCleanConfigParams(isInCleanTask ? RobotCleanConfigParams.TYPE_RUNNING : RobotCleanConfigParams.TYPE_GLOBAL)), RobotCleanConfig.class, null).k(e90.g.g());
        final yf0.l<RobotCleanConfig, ze0.e> lVar = new yf0.l<RobotCleanConfig, ze0.e>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$getRobotCleanConfig$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(RobotCleanConfig it) {
                kotlin.jvm.internal.j.h(it, "it");
                this.this$0.o4(isInCleanTask, it);
                return ze0.a.e();
            }
        };
        ze0.a aVarT = qVarK.T(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.m0
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotDetailRepository.r3(lVar, obj);
            }
        });
        final RobotDetailRepository$getRobotCleanConfig$2 robotDetailRepository$getRobotCleanConfig$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$getRobotCleanConfig$2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.g("RobotDetailRepository", th2, "getRobotCleanConfig() failed", new Object[0]);
            }
        };
        ze0.a aVarM = aVarT.m(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.n0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotDetailRepository.s3(robotDetailRepository$getRobotCleanConfig$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "fun getRobotCleanConfig(…led\")\n            }\n    }");
        return aVarM;
    }

    public final void q4(boolean z11) {
        n3().postValue(Boolean.valueOf(z11));
    }

    public final void r4(RobotCleanModeType cleanMode) {
        RobotBaseDeviceInfo robotBaseDeviceInfo;
        kotlin.jvm.internal.j.h(cleanMode, "cleanMode");
        ALRobotDevice ioTDevice = this.mDeviceContext.getIoTDevice();
        if (ioTDevice == null || (robotBaseDeviceInfo = ioTDevice.getRobotBaseDeviceInfo()) == null) {
            return;
        }
        robotBaseDeviceInfo.setCleanStatus(cleanMode.getValue());
        this.mClientManager.b3();
    }

    public final LiveData<List<Integer>> t3() {
        Object value = this.robotCleanRoomListLiveData.getValue();
        kotlin.jvm.internal.j.g(value, "<get-robotCleanRoomListLiveData>(...)");
        return (LiveData) value;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t4(java.util.List<com.tplink.iot.cloud.bean.thing.common.ThingEventData> r9) {
        /*
            Method dump skipped, instruction units count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository.t4(java.util.List):void");
    }

    public final ze0.a u3(RobotComponent component) {
        kotlin.jvm.internal.j.h(component, "component");
        List listN = kotlin.collections.r.n(new Request(Method.GET_CLEAN_ATTR, new GetRobotCleanConfigParams(null, 1, null)), new Request(Method.GET_AREA_UNIT, (Object) null), new Request(Method.GET_CLEAN_RECORDS, (Object) null), new Request(Method.GET_DO_NOT_DISTURB, (Object) null), new Request(Method.GET_CONSUMABLES_INFO, (Object) null), new Request(Method.GET_MOP_STATE, (Object) null));
        if (component.isSupportMapManagement()) {
            listN.add(new Request(Method.GET_CUSTOMIZATION_RULES_INFO, (Object) null));
        }
        Request<MultipleRequest> request = new Request<>(Method.MULTIPLE_REQUEST, new MultipleRequest(listN));
        ze0.q<R> qVarK = m0(request).k(e90.g.i(request));
        final yf0.l<Response<MultipleResponse>, ze0.e> lVar = new yf0.l<Response<MultipleResponse>, ze0.e>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$getRobotDetailCommonInfo$1
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(Response<MultipleResponse> responses) {
                List<Response<?>> responses2;
                RobotMopState robotMopState;
                RobotBaseDeviceInfo robotBaseDeviceInfo;
                kotlin.jvm.internal.j.h(responses, "responses");
                MultipleResponse result = responses.getResult();
                if (result != null) {
                    if (!responses.isSuccess()) {
                        result = null;
                    }
                    if (result != null && (responses2 = result.getResponses()) != null) {
                        RobotDetailRepository robotDetailRepository = this.this$0;
                        Iterator<T> it = responses2.iterator();
                        while (it.hasNext()) {
                            Response response = (Response) it.next();
                            String method = response.getMethod();
                            if (kotlin.jvm.internal.j.c(method, Method.GET_CLEAN_ATTR.getValue())) {
                                RobotCleanConfig robotCleanConfig = (RobotCleanConfig) e90.g.p(response.getResult(), RobotCleanConfig.class);
                                if (robotCleanConfig != null) {
                                    robotDetailRepository.o4(true, robotCleanConfig);
                                }
                            } else if (kotlin.jvm.internal.j.c(method, Method.GET_AREA_UNIT.getValue())) {
                                AreaUnit areaUnit = (AreaUnit) e90.g.p(response.getResult(), AreaUnit.class);
                                if (areaUnit != null) {
                                    robotDetailRepository.S3(Integer.valueOf(areaUnit.getAreaUnit()));
                                }
                            } else if (kotlin.jvm.internal.j.c(method, Method.GET_CUSTOMIZATION_RULES_INFO.getValue())) {
                                GetCustomCleanRuleInfoResult getCustomCleanRuleInfoResult = (GetCustomCleanRuleInfoResult) e90.g.p(response.getResult(), GetCustomCleanRuleInfoResult.class);
                                if (getCustomCleanRuleInfoResult != null) {
                                    robotDetailRepository.V3(getCustomCleanRuleInfoResult);
                                }
                            } else if (kotlin.jvm.internal.j.c(method, Method.GET_CLEAN_RECORDS.getValue())) {
                                CleanRecords cleanRecords = (CleanRecords) e90.g.p(response.getResult(), CleanRecords.class);
                                if (cleanRecords != null) {
                                    robotDetailRepository.U3(cleanRecords);
                                }
                            } else if (kotlin.jvm.internal.j.c(method, Method.GET_DO_NOT_DISTURB.getValue())) {
                                DoNotDisturb doNotDisturb = (DoNotDisturb) e90.g.p(response.getResult(), DoNotDisturb.class);
                                if (doNotDisturb != null) {
                                    robotDetailRepository.i3().postValue(doNotDisturb);
                                }
                            } else if (kotlin.jvm.internal.j.c(method, Method.GET_CONSUMABLES_INFO.getValue())) {
                                ConsumableResult consumableResult = (ConsumableResult) e90.g.p(response.getResult(), ConsumableResult.class);
                                if (consumableResult != null) {
                                    robotDetailRepository.g3().postValue(new int[]{consumableResult.getRollBrushLife(), consumableResult.getEdgeBrushLife(), consumableResult.getFilterLife(), consumableResult.getSensorLife()});
                                }
                            } else if (kotlin.jvm.internal.j.c(method, Method.GET_MOP_STATE.getValue()) && (robotMopState = (RobotMopState) e90.g.p(response.getResult(), RobotMopState.class)) != null) {
                                boolean mopEquipped = robotMopState.getMopEquipped();
                                ALRobotDevice robotDevice = robotDetailRepository.mDeviceContext.getRobotDevice();
                                if (robotDevice != null && (robotBaseDeviceInfo = robotDevice.getRobotBaseDeviceInfo()) != null) {
                                    kotlin.jvm.internal.j.g(robotBaseDeviceInfo, "robotBaseDeviceInfo");
                                    if (robotBaseDeviceInfo.isMopEquipped() != mopEquipped) {
                                        robotBaseDeviceInfo.setMopEquipped(mopEquipped);
                                        ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) robotDetailRepository).mClientManager.b3();
                                    }
                                }
                            }
                        }
                    }
                }
                return ze0.a.e();
            }
        };
        ze0.a aVarT = qVarK.T(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.g0
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotDetailRepository.v3(lVar, obj);
            }
        });
        final RobotDetailRepository$getRobotDetailCommonInfo$2 robotDetailRepository$getRobotDetailCommonInfo$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$getRobotDetailCommonInfo$2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.g("RobotDetailRepository", th2, "getRobotDetailCommonInfo() failed", new Object[0]);
            }
        };
        ze0.a aVarM = aVarT.m(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.h0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotDetailRepository.w3(robotDetailRepository$getRobotDetailCommonInfo$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "fun getRobotDetailCommon…led\")\n            }\n    }");
        return aVarM;
    }

    public final void u4() {
        qb0.a.d("RobotDetailRepository", "updatedThingShadow()");
        if (this.mAutoRefreshShadowTimerEnable) {
            X2(true);
        }
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.net.repo.RobotThingBaseRepository
    protected void unsubscribeTopic() {
        super.unsubscribeTopic();
        W2();
    }

    public final ze0.q<Boolean> x3(boolean needRefreshShadow, final boolean requestBySerial) {
        final Request request = new Request(Method.MULTIPLE_REQUEST, h3());
        ze0.q qVarH0 = ze0.q.h0(Boolean.TRUE);
        final yf0.l<Boolean, Boolean> lVar = new yf0.l<Boolean, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$getRobotDetailInstantInfo$1
            {
                super(1);
            }

            @Override // yf0.l
            public final Boolean invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                boolean z11 = (this.this$0.mIsGettingDetailInstantInfo.get() || this.this$0.mIsChangingRobotStatus) ? false : true;
                if (!z11) {
                    qb0.a.d("RobotDetailRepository", "getRobotDetailInstantInfo filter -> \n isGettingDetailInstantInfo = " + this.this$0.mIsGettingDetailInstantInfo.get() + " isChangingRobotStatus = " + this.this$0.mIsChangingRobotStatus);
                }
                return Boolean.valueOf(z11);
            }
        };
        ze0.q qVarN = qVarH0.N(new df0.n() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.z
            @Override // df0.n
            public final boolean test(Object obj) {
                return RobotDetailRepository.y3(lVar, obj);
            }
        });
        final yf0.l<Boolean, ze0.t<? extends Response<MultipleResponse>>> lVar2 = new yf0.l<Boolean, ze0.t<? extends Response<MultipleResponse>>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$getRobotDetailInstantInfo$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends Response<MultipleResponse>> invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                this.this$0.mIsGettingDetailInstantInfo.set(true);
                return this.this$0.o0(request, EnumRobotTransportType.LOCAL, requestBySerial);
            }
        };
        ze0.q qVarK = qVarN.P(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.a0
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotDetailRepository.z3(lVar2, obj);
            }
        }).k(e90.g.i(request));
        final yf0.l<Response<MultipleResponse>, Boolean> lVar3 = new yf0.l<Response<MultipleResponse>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$getRobotDetailInstantInfo$3
            {
                super(1);
            }

            @Override // yf0.l
            public final Boolean invoke(Response<MultipleResponse> responses) {
                kotlin.jvm.internal.j.h(responses, "responses");
                this.this$0.mIsGettingDetailInstantInfo.set(false);
                RobotDetailRepository robotDetailRepository = this.this$0;
                robotDetailRepository.s4(robotDetailRepository.C3(responses));
                return Boolean.TRUE;
            }
        };
        ze0.q qVarI0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.b0
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotDetailRepository.A3(lVar3, obj);
            }
        });
        final RobotDetailRepository$getRobotDetailInstantInfo$4 robotDetailRepository$getRobotDetailInstantInfo$4 = new RobotDetailRepository$getRobotDetailInstantInfo$4(this, needRefreshShadow);
        ze0.q<Boolean> qVarQ0 = qVarI0.q0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.d0
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotDetailRepository.B3(robotDetailRepository$getRobotDetailInstantInfo$4, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarQ0, "fun getRobotDetailInstan…    }\n            }\n    }");
        return qVarQ0;
    }
}

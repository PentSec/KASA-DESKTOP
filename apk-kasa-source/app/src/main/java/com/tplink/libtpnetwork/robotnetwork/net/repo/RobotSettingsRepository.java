package com.tplink.libtpnetwork.robotnetwork.net.repo;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.bean.ALRobotDevice;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import com.tplink.libtpnetwork.robotnetwork.common.EnumRobotTransportType;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CarpetClean;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ChildLockParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ChildLockResult;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanRecords;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanWhileMoving;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ConsumableResult;
import com.tplink.libtpnetwork.robotnetwork.datamodel.DeleteCleanRecordParam;
import com.tplink.libtpnetwork.robotnetwork.datamodel.DeviceInfoParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.DirectionAwayStationTimeParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.DirectionControlParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.DoNotDisturb;
import com.tplink.libtpnetwork.robotnetwork.datamodel.EmptyingSettings;
import com.tplink.libtpnetwork.robotnetwork.datamodel.GetRobotCleanConfigParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Method;
import com.tplink.libtpnetwork.robotnetwork.datamodel.MultipleRequest;
import com.tplink.libtpnetwork.robotnetwork.datamodel.MultipleResponse;
import com.tplink.libtpnetwork.robotnetwork.datamodel.PlaySelectAudioParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Request;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetConsumablesTimeParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Response;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfigParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import com.tplink.libtpnetwork.robotnetwork.datamodel.WirelessConnectedStatus;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.device.AbstractDevice;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotSettingsRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010I\u001a\u00020F¢\u0006\u0004\bp\u0010qJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0006J\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006J\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0006J\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006J\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006J\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0006J\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015J\u000e\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017J\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\u0006\u0010\u001b\u001a\u00020\u0017J\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\u0006\u0010\u001d\u001a\u00020\u000eJ\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u0015J$\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 J\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\u0006\u0010$\u001a\u00020\u0017J)\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\b\u0010&\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b'\u0010(J\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\u0006\u0010)\u001a\u00020 J\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u00152\u0006\u0010+\u001a\u00020\u000eJ\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u0015J\u0014\u00101\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\u0006\u00100\u001a\u00020\u0017J\u0014\u00104\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\u0006\u00103\u001a\u000202J\f\u00106\u001a\b\u0012\u0004\u0012\u0002050\u0015J\u000e\u00108\u001a\u00020\u00042\u0006\u00107\u001a\u000205J\u0014\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\u0006\u00109\u001a\u00020 J\u0016\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00100\u00152\b\b\u0002\u0010;\u001a\u00020\u0017J.\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\u0006\u0010=\u001a\u00020 2\u0006\u0010>\u001a\u00020 2\u0006\u0010?\u001a\u00020 2\b\b\u0002\u0010;\u001a\u00020\u0017J\f\u0010B\u001a\b\u0012\u0004\u0012\u00020A0\u0015J\u0014\u0010C\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\u0006\u0010&\u001a\u00020\u000eJ\u0014\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\u0006\u0010D\u001a\u00020\u0017R\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001c\u0010N\u001a\n K*\u0004\u0018\u00010J0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001c\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020\n0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010QR\u001c\u0010V\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010QR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020\u000e0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010QR\u001c\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010QR\u001c\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010QR\u001c\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010]0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010QR\u001a\u0010a\u001a\b\u0012\u0004\u0012\u0002050O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010QR)\u0010f\u001a\u0010\u0012\f\u0012\n K*\u0004\u0018\u000105050\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR)\u0010i\u001a\u0010\u0012\f\u0012\n K*\u0004\u0018\u000105050\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bg\u0010c\u001a\u0004\bh\u0010eR\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00100O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010QR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00100O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010QR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00130O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010Q¨\u0006r"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotSettingsRepository;", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotRepository;", "Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotBaseDeviceInfo;", "info", "Lpf0/j;", "Z3", "Landroidx/lifecycle/LiveData;", "q3", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/DoNotDisturb;", "j3", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/EmptyingSettings;", "T2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CarpetClean;", "U2", "", "V2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "t3", "p3", "", "d3", "Lze0/q;", AbstractDevice.getDeviceInfo, "", Device.DEVICE_NAME, "Lze0/a;", "N3", FirebaseAnalytics.Param.LOCATION, "K3", "status", "C3", "k3", "", "startTime", "endTime", "S3", RtspHeaders.Values.MODE, "z3", DefaultStatesBean.KEY_STATE, "V3", "(Ljava/lang/Boolean;Ljava/lang/Integer;)Lze0/q;", "direction", "R2", "inControlMode", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/DirectionAwayStationTimeParams;", "Q3", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/ConsumableResult;", "e3", "param", "x3", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotComponent;", "component", "m3", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecords;", "Y2", "cleanRecords", "Y3", "recordIndex", "P2", "type", "W2", "sweepLevel", "mopLevel", "cleanTimes", "F3", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanWhileMoving;", "b3", "I3", "audioType", "v3", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "o", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "deviceContext", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "kotlin.jvm.PlatformType", "p", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "tPIoTClientManager", "Landroidx/lifecycle/MutableLiveData;", "q", "Landroidx/lifecycle/MutableLiveData;", "doNotDisturbLiveData", "r", "autoEmptyingLiveData", "s", "carpetCleaningLiveData", "t", "childLockLiveData", "u", "robotTimeZoneLiveData", "v", "robotInfoLiveData", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/WirelessConnectedStatus;", "w", "robotWirelessLiveData", "x", "_cleaningReportLiveData", "y", "Lpf0/f;", "u3", "()Landroidx/lifecycle/LiveData;", "sortedCleaningReportLiveData", "z", "c3", "cleaningReportLiveData", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "robotPoseCleanConfigLiveData", "B", "robotGlobalCleanConfigLiveData", "C", "consumableLiveData", "<init>", "(Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotSettingsRepository extends RobotRepository {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final MutableLiveData<RobotCleanConfig> robotPoseCleanConfigLiveData;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final MutableLiveData<RobotCleanConfig> robotGlobalCleanConfigLiveData;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final MutableLiveData<int[]> consumableLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final TPRobotDeviceContext deviceContext;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final TPIoTClientManager tPIoTClientManager;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<DoNotDisturb> doNotDisturbLiveData;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<EmptyingSettings> autoEmptyingLiveData;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<CarpetClean> carpetCleaningLiveData;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> childLockLiveData;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<String> robotTimeZoneLiveData;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<RobotBaseDeviceInfo> robotInfoLiveData;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<WirelessConnectedStatus> robotWirelessLiveData;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<CleanRecords> _cleaningReportLiveData;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final pf0.f sortedCleaningReportLiveData;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final pf0.f cleaningReportLiveData;

    /* JADX INFO: compiled from: RobotSettingsRepository.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u000e\u0012\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u00030\u0001J\u001a\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/libtpnetwork/robotnetwork/net/repo/RobotSettingsRepository$a", "Ldf0/l;", "", "Lze0/t;", "Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotBaseDeviceInfo;", "throwable", "a", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements df0.l<Throwable, ze0.t<? extends RobotBaseDeviceInfo>> {
        a() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<? extends RobotBaseDeviceInfo> apply(Throwable throwable) {
            kotlin.jvm.internal.j.h(throwable, "throwable");
            if (!RobotSettingsRepository.this.tryRemote(throwable)) {
                return ze0.q.L(throwable);
            }
            RobotSettingsRepository robotSettingsRepository = RobotSettingsRepository.this;
            return robotSettingsRepository.p1(((TPRobotDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) robotSettingsRepository).mThingContext).getThingUrl(), ((TPRobotDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) RobotSettingsRepository.this).mThingContext).getThingName());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotSettingsRepository(TPRobotDeviceContext deviceContext) {
        super(deviceContext);
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        this.deviceContext = deviceContext;
        this.tPIoTClientManager = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        this.doNotDisturbLiveData = new MutableLiveData<>();
        this.autoEmptyingLiveData = new MutableLiveData<>();
        this.carpetCleaningLiveData = new MutableLiveData<>();
        this.childLockLiveData = new MutableLiveData<>();
        this.robotTimeZoneLiveData = new MutableLiveData<>();
        this.robotInfoLiveData = new MutableLiveData<>();
        this.robotWirelessLiveData = new MutableLiveData<>();
        this._cleaningReportLiveData = new MutableLiveData<>();
        this.sortedCleaningReportLiveData = kotlin.b.b(new RobotSettingsRepository$sortedCleaningReportLiveData$2(this));
        this.cleaningReportLiveData = kotlin.b.b(new RobotSettingsRepository$cleaningReportLiveData$2(this));
        this.robotPoseCleanConfigLiveData = new MutableLiveData<>();
        this.robotGlobalCleanConfigLiveData = new MutableLiveData<>();
        this.consumableLiveData = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean A3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean D3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean G3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean J3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean L3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e O3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P3(RobotSettingsRepository this$0, String deviceName) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(deviceName, "$deviceName");
        RobotBaseDeviceInfo value = this$0.robotInfoLiveData.getValue();
        if (value != null) {
            value.setNickname(deviceName);
        }
        this$0.Z3(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean Q2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DirectionAwayStationTimeParams R3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (DirectionAwayStationTimeParams) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean S2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean T3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean W3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z3(RobotBaseDeviceInfo robotBaseDeviceInfo) {
        this.robotInfoLiveData.postValue(robotBaseDeviceInfo);
        this.deviceContext.getIoTDevice().updateLocalIoTDevice(robotBaseDeviceInfo);
        this.tPIoTClientManager.Q0().postValue(this.tPIoTClientManager.Q0().getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean o3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean w3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean y3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    public final ze0.q<Boolean> C3(final boolean status) {
        Request request = new Request(Method.SET_CHILD_LOCK_INFO, new ChildLockParams(status));
        ze0.q qVarK = q0(request, Void.class, null).k(e90.g.k(request));
        final RobotSettingsRepository$setChildLockInfo$1 robotSettingsRepository$setChildLockInfo$1 = new yf0.l<Response<Void>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$setChildLockInfo$1
            @Override // yf0.l
            public final Boolean invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q qVarO0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.v5
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotSettingsRepository.D3(robotSettingsRepository$setChildLockInfo$1, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$setChildLockInfo$2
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
                this.this$0.childLockLiveData.setValue(Boolean.valueOf(status));
            }
        };
        ze0.q<Boolean> qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.x5
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingsRepository.E3(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun setChildLockInfo(sta…tatus\n            }\n    }");
        return qVarG;
    }

    public final ze0.q<Boolean> F3(final int sweepLevel, final int mopLevel, final int cleanTimes, final String type) {
        kotlin.jvm.internal.j.h(type, "type");
        ze0.q qVarK = q0(new Request(Method.SET_CLEAN_ATTR, new RobotCleanConfigParams(type, Integer.valueOf(cleanTimes), Integer.valueOf(sweepLevel), Integer.valueOf(mopLevel))), Void.class, null).k(e90.g.j());
        final RobotSettingsRepository$setCleanAttr$1 robotSettingsRepository$setCleanAttr$1 = new yf0.l<Response<Void>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$setCleanAttr$1
            @Override // yf0.l
            public final Boolean invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q qVarR0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.y5
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotSettingsRepository.G3(robotSettingsRepository$setCleanAttr$1, obj);
            }
        }).R0(jf0.a.c());
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$setCleanAttr$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                RobotCleanConfig robotCleanConfig;
                if (kotlin.jvm.internal.j.c(type, RobotCleanConfigParams.TYPE_POSE)) {
                    RobotCleanConfig robotCleanConfig2 = (RobotCleanConfig) this.robotPoseCleanConfigLiveData.getValue();
                    if (robotCleanConfig2 == null) {
                        return;
                    }
                    robotCleanConfig2.setCleanTimes(cleanTimes);
                    robotCleanConfig2.setSweepLevel(sweepLevel);
                    robotCleanConfig2.setMopLevel(mopLevel);
                    this.robotPoseCleanConfigLiveData.postValue(robotCleanConfig2);
                    return;
                }
                if (!kotlin.jvm.internal.j.c(type, RobotCleanConfigParams.TYPE_GLOBAL) || (robotCleanConfig = (RobotCleanConfig) this.robotGlobalCleanConfigLiveData.getValue()) == null) {
                    return;
                }
                robotCleanConfig.setCleanTimes(cleanTimes);
                robotCleanConfig.setSweepLevel(sweepLevel);
                robotCleanConfig.setMopLevel(mopLevel);
                this.robotGlobalCleanConfigLiveData.postValue(robotCleanConfig);
            }
        };
        ze0.q<Boolean> qVarO0 = qVarR0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.z5
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingsRepository.H3(lVar, obj);
            }
        }).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "fun setCleanAttr(\n      …ulers.mainThread())\n    }");
        return qVarO0;
    }

    public final ze0.q<Boolean> I3(boolean state) {
        ze0.q qVarK = q0(new Request(Method.SET_SWEEP_WALK, new CleanWhileMoving(state)), Void.class, null).k(e90.g.j());
        final RobotSettingsRepository$setCleanWhileMoving$1 robotSettingsRepository$setCleanWhileMoving$1 = new yf0.l<Response<Void>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$setCleanWhileMoving$1
            @Override // yf0.l
            public final Boolean invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarO0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.q6
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotSettingsRepository.J3(robotSettingsRepository$setCleanWhileMoving$1, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "postSingle(request, Void…dSchedulers.mainThread())");
        return qVarO0;
    }

    public final ze0.q<Boolean> K3(final String location) {
        kotlin.jvm.internal.j.h(location, "location");
        RobotBaseDeviceInfo value = this.robotInfoLiveData.getValue();
        String nickname = value != null ? value.getNickname() : null;
        RobotBaseDeviceInfo value2 = this.robotInfoLiveData.getValue();
        String avatar = value2 != null ? value2.getAvatar() : null;
        RobotBaseDeviceInfo value3 = this.robotInfoLiveData.getValue();
        Request request = new Request(Method.SET_DEVICE_INFO, new DeviceInfoParams(nickname, location, avatar, value3 != null ? value3.getLang() : null));
        ze0.q qVarK = q0(request, Void.class, null).k(e90.g.k(request));
        final RobotSettingsRepository$setDeviceLocation$1 robotSettingsRepository$setDeviceLocation$1 = new yf0.l<Response<Void>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$setDeviceLocation$1
            @Override // yf0.l
            public final Boolean invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q qVarO0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.i6
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotSettingsRepository.L3(robotSettingsRepository$setDeviceLocation$1, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$setDeviceLocation$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                RobotBaseDeviceInfo robotBaseDeviceInfo = (RobotBaseDeviceInfo) this.this$0.robotInfoLiveData.getValue();
                if (robotBaseDeviceInfo != null) {
                    robotBaseDeviceInfo.setLocation(location);
                }
                this.this$0.Z3(robotBaseDeviceInfo);
            }
        };
        ze0.q<Boolean> qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.j6
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingsRepository.M3(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun setDeviceLocation(lo…info)\n            }\n    }");
        return qVarG;
    }

    public final ze0.a N3(final String deviceName) {
        kotlin.jvm.internal.j.h(deviceName, "deviceName");
        RobotBaseDeviceInfo value = this.robotInfoLiveData.getValue();
        String location = value != null ? value.getLocation() : null;
        RobotBaseDeviceInfo value2 = this.robotInfoLiveData.getValue();
        String avatar = value2 != null ? value2.getAvatar() : null;
        RobotBaseDeviceInfo value3 = this.robotInfoLiveData.getValue();
        Request request = new Request(Method.SET_DEVICE_INFO, new DeviceInfoParams(deviceName, location, avatar, value3 != null ? value3.getLang() : null));
        ze0.a aVarB0 = q0(request, Void.class, EnumRobotTransportType.LOCAL).k(e90.g.k(request)).b0();
        final yf0.l<Throwable, ze0.e> lVar = new yf0.l<Throwable, ze0.e>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$setDeviceName$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(Throwable throwable) {
                kotlin.jvm.internal.j.h(throwable, "throwable");
                if (!this.this$0.tryRemote(throwable)) {
                    return ze0.a.p(throwable);
                }
                ThingSetting thingSetting = new ThingSetting();
                thingSetting.setNickname(deviceName);
                RobotSettingsRepository robotSettingsRepository = this.this$0;
                return robotSettingsRepository.f70843b.v1(((TPRobotDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) robotSettingsRepository).mThingContext).getThingUrl(), ((TPRobotDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mThingContext).getThingName(), thingSetting);
            }
        };
        ze0.a aVarL = aVarB0.x(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.f6
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotSettingsRepository.O3(lVar, obj);
            }
        }).G(jf0.a.c()).u(bf0.a.a()).l(new df0.a() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.g6
            @Override // df0.a
            public final void run() {
                RobotSettingsRepository.P3(this.f70924a, deviceName);
            }
        });
        kotlin.jvm.internal.j.g(aVarL, "fun setDeviceName(device…info)\n            }\n    }");
        return aVarL;
    }

    public final ze0.q<Boolean> P2(int recordIndex) {
        ze0.q qVarK = q0(new Request(Method.DELETE_CLEAN_RECORDS, new DeleteCleanRecordParam(recordIndex)), Void.class, null).k(e90.g.j());
        final RobotSettingsRepository$deleteCleanRecord$1 robotSettingsRepository$deleteCleanRecord$1 = new yf0.l<Response<Void>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$deleteCleanRecord$1
            @Override // yf0.l
            public final Boolean invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarO0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.m5
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotSettingsRepository.Q2(robotSettingsRepository$deleteCleanRecord$1, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "postSingle(request, Void…dSchedulers.mainThread())");
        return qVarO0;
    }

    public final ze0.q<DirectionAwayStationTimeParams> Q3(boolean inControlMode) {
        ze0.q qVarK = q0(new Request(Method.DIRECTION_CONTROL, new DirectionControlParams(inControlMode ? 0 : 4, Boolean.valueOf(inControlMode))), DirectionAwayStationTimeParams.class, null).k(e90.g.g());
        final RobotSettingsRepository$setDirectionControlMode$1 robotSettingsRepository$setDirectionControlMode$1 = new yf0.l<DirectionAwayStationTimeParams, DirectionAwayStationTimeParams>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$setDirectionControlMode$1
            @Override // yf0.l
            public final DirectionAwayStationTimeParams invoke(DirectionAwayStationTimeParams it) {
                kotlin.jvm.internal.j.h(it, "it");
                return it;
            }
        };
        ze0.q<DirectionAwayStationTimeParams> qVarO0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.h6
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotSettingsRepository.R3(robotSettingsRepository$setDirectionControlMode$1, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "postSingle(request, Dire…dSchedulers.mainThread())");
        return qVarO0;
    }

    public final ze0.q<Boolean> R2(int direction) {
        ze0.q qVarK = q0(new Request(Method.DIRECTION_CONTROL, new DirectionControlParams(direction, null, 2, null)), Void.class, null).k(e90.g.j());
        final RobotSettingsRepository$directionControl$1 robotSettingsRepository$directionControl$1 = new yf0.l<Response<Void>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$directionControl$1
            @Override // yf0.l
            public final Boolean invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarO0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.l6
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotSettingsRepository.S2(robotSettingsRepository$directionControl$1, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "postSingle(request, Void…dSchedulers.mainThread())");
        return qVarO0;
    }

    public final ze0.q<Boolean> S3(final boolean status, final int startTime, final int endTime) {
        Request request = new Request(Method.SET_DO_NOT_DISTURB, new DoNotDisturb(status, startTime, endTime));
        ze0.q qVarK = q0(request, Void.class, null).k(e90.g.k(request));
        final RobotSettingsRepository$setDoNotDisturbModeInfo$1 robotSettingsRepository$setDoNotDisturbModeInfo$1 = new yf0.l<Response<Void>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$setDoNotDisturbModeInfo$1
            @Override // yf0.l
            public final Boolean invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q qVarO0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.t5
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotSettingsRepository.T3(robotSettingsRepository$setDoNotDisturbModeInfo$1, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$setDoNotDisturbModeInfo$2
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
                this.this$0.doNotDisturbLiveData.setValue(new DoNotDisturb(status, startTime, endTime));
            }
        };
        ze0.q<Boolean> qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.u5
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingsRepository.U3(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun setDoNotDisturbModeI…Time)\n            }\n    }");
        return qVarG;
    }

    public final LiveData<EmptyingSettings> T2() {
        return this.autoEmptyingLiveData;
    }

    public final LiveData<CarpetClean> U2() {
        return this.carpetCleaningLiveData;
    }

    public final LiveData<Boolean> V2() {
        return this.childLockLiveData;
    }

    public final ze0.q<Boolean> V3(final Boolean state, final Integer mode) {
        ze0.q qVarK = q0(new Request(Method.SET_DUST_COLLECTION_INFO, new EmptyingSettings(state, mode)), Void.class, null).k(e90.g.j());
        final RobotSettingsRepository$setEmptyingSettings$1 robotSettingsRepository$setEmptyingSettings$1 = new yf0.l<Response<Void>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$setEmptyingSettings$1
            @Override // yf0.l
            public final Boolean invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q qVarO0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.a6
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotSettingsRepository.W3(robotSettingsRepository$setEmptyingSettings$1, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$setEmptyingSettings$2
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
                this.this$0.autoEmptyingLiveData.setValue(new EmptyingSettings(state, mode));
            }
        };
        ze0.q<Boolean> qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.b6
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingsRepository.X3(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun setEmptyingSettings(…mode)\n            }\n    }");
        return qVarG;
    }

    public final ze0.q<RobotCleanConfig> W2(final String type) {
        kotlin.jvm.internal.j.h(type, "type");
        ze0.q qVarO0 = q0(new Request(Method.GET_CLEAN_ATTR, new GetRobotCleanConfigParams(type)), RobotCleanConfig.class, null).k(e90.g.g()).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<RobotCleanConfig, pf0.j> lVar = new yf0.l<RobotCleanConfig, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$getCleanAttr$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotCleanConfig robotCleanConfig) {
                invoke2(robotCleanConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotCleanConfig robotCleanConfig) {
                if (kotlin.jvm.internal.j.c(type, RobotCleanConfigParams.TYPE_POSE)) {
                    this.robotPoseCleanConfigLiveData.setValue(robotCleanConfig);
                } else if (kotlin.jvm.internal.j.c(type, RobotCleanConfigParams.TYPE_GLOBAL)) {
                    this.robotGlobalCleanConfigLiveData.setValue(robotCleanConfig);
                }
            }
        };
        ze0.q<RobotCleanConfig> qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.k6
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingsRepository.X2(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getCleanAttr(type: S…    }\n            }\n    }");
        return qVarG;
    }

    public final ze0.q<CleanRecords> Y2() {
        ze0.q qVarO0 = q0(new Request(Method.GET_CLEAN_RECORDS, (Object) null), CleanRecords.class, null).k(e90.g.g()).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<CleanRecords, pf0.j> lVar = new yf0.l<CleanRecords, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$getCleanRecords$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CleanRecords cleanRecords) {
                invoke2(cleanRecords);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CleanRecords it) {
                RobotSettingsRepository robotSettingsRepository = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                robotSettingsRepository.Y3(it);
            }
        };
        ze0.q qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.p5
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingsRepository.Z2(lVar, obj);
            }
        });
        final RobotSettingsRepository$getCleanRecords$2 robotSettingsRepository$getCleanRecords$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$getCleanRecords$2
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
        ze0.q<CleanRecords> qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.q5
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingsRepository.a3(robotSettingsRepository$getCleanRecords$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun getCleanRecords(): O…ace()\n            }\n    }");
        return qVarE;
    }

    public final void Y3(CleanRecords cleanRecords) {
        kotlin.jvm.internal.j.h(cleanRecords, "cleanRecords");
        this._cleaningReportLiveData.postValue(cleanRecords);
    }

    public final ze0.q<CleanWhileMoving> b3() {
        ze0.q<CleanWhileMoving> qVarO0 = q0(new Request(Method.GET_SWEEP_WALK, (Object) null), CleanWhileMoving.class, null).k(e90.g.g()).R0(jf0.a.c()).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "postSingle(request, Clea…dSchedulers.mainThread())");
        return qVarO0;
    }

    public final LiveData<CleanRecords> c3() {
        return (LiveData) this.cleaningReportLiveData.getValue();
    }

    public final LiveData<int[]> d3() {
        return this.consumableLiveData;
    }

    public final ze0.q<ConsumableResult> e3() {
        ze0.q qVarO0 = q0(new Request(Method.GET_CONSUMABLES_INFO, (Object) null), ConsumableResult.class, null).k(e90.g.g()).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<ConsumableResult, pf0.j> lVar = new yf0.l<ConsumableResult, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$getConsumablesInfo$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ConsumableResult consumableResult) {
                invoke2(consumableResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ConsumableResult consumableResult) {
                this.this$0.consumableLiveData.setValue(new int[]{consumableResult.getRollBrushLife(), consumableResult.getEdgeBrushLife(), consumableResult.getFilterLife(), consumableResult.getSensorLife()});
            }
        };
        ze0.q qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.n5
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingsRepository.f3(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$getConsumablesInfo$2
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
                this.this$0.consumableLiveData.setValue(new int[0]);
            }
        };
        ze0.q<ConsumableResult> qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.o5
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingsRepository.g3(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun getConsumablesInfo()…yOf()\n            }\n    }");
        return qVarE;
    }

    public final ze0.q<RobotBaseDeviceInfo> getDeviceInfo() {
        ze0.q<RobotBaseDeviceInfo> qVarO0 = U1().q0(new a()).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<RobotBaseDeviceInfo, pf0.j> lVar = new yf0.l<RobotBaseDeviceInfo, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository.getDeviceInfo.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotBaseDeviceInfo robotBaseDeviceInfo) {
                invoke2(robotBaseDeviceInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotBaseDeviceInfo robotBaseDeviceInfo) {
                RobotSettingsRepository.this.Z3(robotBaseDeviceInfo);
            }
        };
        ze0.q<RobotBaseDeviceInfo> qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.l5
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingsRepository.h3(lVar, obj);
            }
        });
        final AnonymousClass3 anonymousClass3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository.getDeviceInfo.3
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
        ze0.q<RobotBaseDeviceInfo> qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.w5
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingsRepository.i3(anonymousClass3, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun getDeviceInfo(): Obs…ace()\n            }\n    }");
        return qVarE;
    }

    public final LiveData<DoNotDisturb> j3() {
        return this.doNotDisturbLiveData;
    }

    public final ze0.q<DoNotDisturb> k3() {
        ze0.q qVarO0 = q0(new Request(Method.GET_DO_NOT_DISTURB, (Object) null), DoNotDisturb.class, null).k(e90.g.g()).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<DoNotDisturb, pf0.j> lVar = new yf0.l<DoNotDisturb, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$getDoNotDisturbModeInfo$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DoNotDisturb doNotDisturb) {
                invoke2(doNotDisturb);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DoNotDisturb doNotDisturb) {
                this.this$0.doNotDisturbLiveData.setValue(doNotDisturb);
            }
        };
        ze0.q<DoNotDisturb> qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.m6
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingsRepository.l3(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getDoNotDisturbModeI… = it\n            }\n    }");
        return qVarG;
    }

    public final ze0.q<Boolean> m3(RobotComponent component) {
        kotlin.jvm.internal.j.h(component, "component");
        List listN = kotlin.collections.r.n(new Request(Method.GET_CARPET_CLEAN, (Object) null), new Request(Method.GET_CHILD_LOCK_INFO, (Object) null), new Request(Method.GET_DO_NOT_DISTURB, (Object) null), new Request(Method.GET_CLEAN_ATTR, new GetRobotCleanConfigParams(RobotCleanConfigParams.TYPE_POSE)), new Request(Method.GET_CONSUMABLES_INFO, (Object) null));
        if (component.isSupportDustCollection()) {
            listN.add(new Request(Method.GET_DUST_COLLECTION_INFO, (Object) null));
        }
        Request<MultipleRequest> request = new Request<>(Method.MULTIPLE_REQUEST, new MultipleRequest(listN));
        ze0.q qVarR0 = m0(request).k(e90.g.i(request)).R0(jf0.a.c());
        final yf0.l<Response<MultipleResponse>, pf0.j> lVar = new yf0.l<Response<MultipleResponse>, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$getMultipleData$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Response<MultipleResponse> response) {
                invoke2(response);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Response<MultipleResponse> response) {
                List<Response<?>> responses;
                ConsumableResult consumableResult;
                MultipleResponse result = response.getResult();
                if (result != null) {
                    if (!response.isSuccess()) {
                        result = null;
                    }
                    if (result == null || (responses = result.getResponses()) == null) {
                        return;
                    }
                    RobotSettingsRepository robotSettingsRepository = this.this$0;
                    Iterator<T> it = responses.iterator();
                    while (it.hasNext()) {
                        Response response2 = (Response) it.next();
                        String method = response2.getMethod();
                        if (kotlin.jvm.internal.j.c(method, Method.GET_CARPET_CLEAN.getValue())) {
                            robotSettingsRepository.carpetCleaningLiveData.postValue((CarpetClean) e90.g.p(response2.getResult(), CarpetClean.class));
                        } else if (kotlin.jvm.internal.j.c(method, Method.GET_DUST_COLLECTION_INFO.getValue())) {
                            EmptyingSettings emptyingSettings = (EmptyingSettings) e90.g.p(response2.getResult(), EmptyingSettings.class);
                            if (emptyingSettings != null) {
                                robotSettingsRepository.autoEmptyingLiveData.postValue(emptyingSettings);
                            }
                        } else if (kotlin.jvm.internal.j.c(method, Method.GET_CHILD_LOCK_INFO.getValue())) {
                            ChildLockResult childLockResult = (ChildLockResult) e90.g.p(response2.getResult(), ChildLockResult.class);
                            if (childLockResult != null) {
                                robotSettingsRepository.childLockLiveData.postValue(Boolean.valueOf(childLockResult.getChildLockStatus()));
                            }
                        } else if (kotlin.jvm.internal.j.c(method, Method.GET_DO_NOT_DISTURB.getValue())) {
                            robotSettingsRepository.doNotDisturbLiveData.postValue((DoNotDisturb) e90.g.p(response2.getResult(), DoNotDisturb.class));
                        } else if (kotlin.jvm.internal.j.c(method, Method.GET_CLEAN_ATTR.getValue())) {
                            RobotCleanConfig robotCleanConfig = (RobotCleanConfig) e90.g.p(response2.getResult(), RobotCleanConfig.class);
                            if (robotCleanConfig != null) {
                                robotSettingsRepository.robotPoseCleanConfigLiveData.postValue(robotCleanConfig);
                            }
                        } else if (kotlin.jvm.internal.j.c(method, Method.GET_CONSUMABLES_INFO.getValue()) && (consumableResult = (ConsumableResult) e90.g.p(response2.getResult(), ConsumableResult.class)) != null) {
                            robotSettingsRepository.consumableLiveData.postValue(new int[]{consumableResult.getRollBrushLife(), consumableResult.getEdgeBrushLife(), consumableResult.getFilterLife(), consumableResult.getSensorLife()});
                        }
                    }
                }
            }
        };
        ze0.q qVarG = qVarR0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.r5
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingsRepository.n3(lVar, obj);
            }
        });
        final RobotSettingsRepository$getMultipleData$2 robotSettingsRepository$getMultipleData$2 = new yf0.l<Response<MultipleResponse>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$getMultipleData$2
            @Override // yf0.l
            public final Boolean invoke(Response<MultipleResponse> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarI0 = qVarG.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.s5
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotSettingsRepository.o3(robotSettingsRepository$getMultipleData$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "fun getMultipleData(comp…      .map { true }\n    }");
        return qVarI0;
    }

    public final LiveData<RobotCleanConfig> p3() {
        return this.robotGlobalCleanConfigLiveData;
    }

    public final LiveData<RobotBaseDeviceInfo> q3() {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        MutableLiveData<List<BaseALIoTDevice>> mutableLiveDataO1 = this.tPIoTClientManager.o1();
        final yf0.l<List<BaseALIoTDevice>, pf0.j> lVar = new yf0.l<List<BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$getRobotInfoLiveData$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<BaseALIoTDevice> list) {
                List<BaseALIoTDevice> list2 = list;
                if (list2 == null || list2.isEmpty()) {
                    return;
                }
                for (BaseALIoTDevice baseALIoTDevice : list) {
                    if (baseALIoTDevice instanceof ALRobotDevice) {
                        ALRobotDevice aLRobotDevice = (ALRobotDevice) baseALIoTDevice;
                        if (kotlin.jvm.internal.j.c(aLRobotDevice.getDeviceIdMD5(), this.this$0.deviceContext.getDeviceIdMD5())) {
                            mediatorLiveData.postValue(aLRobotDevice.getRobotBaseDeviceInfo());
                        }
                    }
                }
            }
        };
        mediatorLiveData.addSource(mutableLiveDataO1, new Observer() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.o6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotSettingsRepository.r3(lVar, obj);
            }
        });
        MutableLiveData<RobotBaseDeviceInfo> mutableLiveData = this.robotInfoLiveData;
        final yf0.l<RobotBaseDeviceInfo, pf0.j> lVar2 = new yf0.l<RobotBaseDeviceInfo, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$getRobotInfoLiveData$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotBaseDeviceInfo robotBaseDeviceInfo) {
                invoke2(robotBaseDeviceInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotBaseDeviceInfo robotBaseDeviceInfo) {
                if (robotBaseDeviceInfo != null) {
                    RobotBaseDeviceInfo value = mediatorLiveData.getValue();
                    robotBaseDeviceInfo.setLocation(value != null ? value.getLocation() : null);
                }
                mediatorLiveData.postValue(robotBaseDeviceInfo);
            }
        };
        mediatorLiveData.addSource(mutableLiveData, new Observer() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.p6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotSettingsRepository.s3(lVar2, obj);
            }
        });
        return mediatorLiveData;
    }

    public final LiveData<RobotCleanConfig> t3() {
        return this.robotPoseCleanConfigLiveData;
    }

    public final LiveData<CleanRecords> u3() {
        return (LiveData) this.sortedCleaningReportLiveData.getValue();
    }

    public final ze0.q<Boolean> v3(String audioType) {
        kotlin.jvm.internal.j.h(audioType, "audioType");
        ze0.q qVarK = q0(new Request(Method.PLAY_SELECT_AUDIO, new PlaySelectAudioParams(audioType)), Void.class, null).k(e90.g.j());
        final RobotSettingsRepository$playSelectAudio$1 robotSettingsRepository$playSelectAudio$1 = new yf0.l<Response<Void>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$playSelectAudio$1
            @Override // yf0.l
            public final Boolean invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarO0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.n6
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotSettingsRepository.w3(robotSettingsRepository$playSelectAudio$1, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "postSingle(request, Void…dSchedulers.mainThread())");
        return qVarO0;
    }

    public final ze0.q<Boolean> x3(String param) {
        kotlin.jvm.internal.j.h(param, "param");
        ze0.q qVarR0 = q0(new Request(Method.RESET_CONSUMABLES_TIME, new ResetConsumablesTimeParams(kotlin.collections.q.d(param))), Void.class, null).k(e90.g.j()).R0(jf0.a.c());
        final RobotSettingsRepository$resetConsumablesTime$1 robotSettingsRepository$resetConsumablesTime$1 = new yf0.l<Response<Void>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$resetConsumablesTime$1
            @Override // yf0.l
            public final Boolean invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarO0 = qVarR0.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.c6
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotSettingsRepository.y3(robotSettingsRepository$resetConsumablesTime$1, obj);
            }
        }).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "postSingle(request, Void…dSchedulers.mainThread())");
        return qVarO0;
    }

    public final ze0.q<Boolean> z3(final String mode) {
        kotlin.jvm.internal.j.h(mode, "mode");
        Request request = new Request(Method.SET_CARPET_CLEAN, new CarpetClean(mode));
        ze0.q qVarK = q0(request, Void.class, null).k(e90.g.k(request));
        final RobotSettingsRepository$setCarpetClean$1 robotSettingsRepository$setCarpetClean$1 = new yf0.l<Response<Void>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$setCarpetClean$1
            @Override // yf0.l
            public final Boolean invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q qVarO0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.d6
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotSettingsRepository.A3(robotSettingsRepository$setCarpetClean$1, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository$setCarpetClean$2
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
                this.this$0.carpetCleaningLiveData.setValue(new CarpetClean(mode));
            }
        };
        ze0.q<Boolean> qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.e6
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingsRepository.B3(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun setCarpetClean(mode:…mode)\n            }\n    }");
        return qVarG;
    }
}

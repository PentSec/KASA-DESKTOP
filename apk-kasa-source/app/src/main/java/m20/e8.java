package m20;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libcloud.bean.TCDeviceBean;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.common.EnumCameraTransportType;
import com.tplink.libtapocameranetwork.model.ACTION;
import com.tplink.libtapocameranetwork.model.AESEncryptKey;
import com.tplink.libtapocameranetwork.model.AbsoluteMoveInfo;
import com.tplink.libtapocameranetwork.model.Account;
import com.tplink.libtapocameranetwork.model.AccountInfo;
import com.tplink.libtapocameranetwork.model.AdvanceSetting;
import com.tplink.libtapocameranetwork.model.AlarmEventTypeInfo;
import com.tplink.libtapocameranetwork.model.AlarmInfo;
import com.tplink.libtapocameranetwork.model.AlarmMultiInfo;
import com.tplink.libtapocameranetwork.model.AlarmPlanInfo;
import com.tplink.libtapocameranetwork.model.AlarmType;
import com.tplink.libtapocameranetwork.model.AlarmTypeList;
import com.tplink.libtapocameranetwork.model.AlarmVolumeType;
import com.tplink.libtapocameranetwork.model.AllDetectionsSetting;
import com.tplink.libtapocameranetwork.model.AllPatrolInfo;
import com.tplink.libtapocameranetwork.model.AntiTheftStatus;
import com.tplink.libtapocameranetwork.model.ArmScheduleInfo;
import com.tplink.libtapocameranetwork.model.AudioAlgoInfo;
import com.tplink.libtapocameranetwork.model.AudioInfo;
import com.tplink.libtapocameranetwork.model.AutoUpdateInfo;
import com.tplink.libtapocameranetwork.model.BabyCryingDetectionInfo;
import com.tplink.libtapocameranetwork.model.BatCamAlarmConfig;
import com.tplink.libtapocameranetwork.model.BatCamAlarmPlan;
import com.tplink.libtapocameranetwork.model.BindStatus;
import com.tplink.libtapocameranetwork.model.CalibratedParam;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.CameraInfo;
import com.tplink.libtapocameranetwork.model.ClockTimezoneDstStatus;
import com.tplink.libtapocameranetwork.model.ClockTimezoneInfo;
import com.tplink.libtapocameranetwork.model.CloudTerraceMoveInfo;
import com.tplink.libtapocameranetwork.model.CloudTerracePoint;
import com.tplink.libtapocameranetwork.model.CloudTerraceResetInfo;
import com.tplink.libtapocameranetwork.model.CommonSoundConfig;
import com.tplink.libtapocameranetwork.model.CommonStatus;
import com.tplink.libtapocameranetwork.model.ConnectResult;
import com.tplink.libtapocameranetwork.model.ConnectStatus;
import com.tplink.libtapocameranetwork.model.CoverConfigInfo;
import com.tplink.libtapocameranetwork.model.CoverConfigRegion;
import com.tplink.libtapocameranetwork.model.DailyPlaybackItem;
import com.tplink.libtapocameranetwork.model.DailyPlaybackList;
import com.tplink.libtapocameranetwork.model.DetectEventState;
import com.tplink.libtapocameranetwork.model.DetectionBean;
import com.tplink.libtapocameranetwork.model.DetectionInfo;
import com.tplink.libtapocameranetwork.model.DetectionList;
import com.tplink.libtapocameranetwork.model.DetectionSetting;
import com.tplink.libtapocameranetwork.model.DiagnoseStatus;
import com.tplink.libtapocameranetwork.model.DnSwitchCapability;
import com.tplink.libtapocameranetwork.model.DnSwitchMode;
import com.tplink.libtapocameranetwork.model.DnSwitchModeConfig;
import com.tplink.libtapocameranetwork.model.DoorbellHubRingConfig;
import com.tplink.libtapocameranetwork.model.DoorbellHubStatusAndPlan;
import com.tplink.libtapocameranetwork.model.DoorbellRingConfig;
import com.tplink.libtapocameranetwork.model.FieldOfViewInfo;
import com.tplink.libtapocameranetwork.model.FirmwareUpdateStatus;
import com.tplink.libtapocameranetwork.model.FloodLightCapability;
import com.tplink.libtapocameranetwork.model.FloodLightConfig;
import com.tplink.libtapocameranetwork.model.FloodLightStatus;
import com.tplink.libtapocameranetwork.model.FrameRate;
import com.tplink.libtapocameranetwork.model.HomePageDeviceInfo;
import com.tplink.libtapocameranetwork.model.HubRingPlan;
import com.tplink.libtapocameranetwork.model.HumanRecognitionInfo;
import com.tplink.libtapocameranetwork.model.ImageFlip;
import com.tplink.libtapocameranetwork.model.InfLampType;
import com.tplink.libtapocameranetwork.model.InfLampTypeBean;
import com.tplink.libtapocameranetwork.model.IntrusionDetectionInfo;
import com.tplink.libtapocameranetwork.model.IntrusionDetectionRegion;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;
import com.tplink.libtapocameranetwork.model.LensMaskInfo;
import com.tplink.libtapocameranetwork.model.Light;
import com.tplink.libtapocameranetwork.model.LineCrossingDetectionInfo;
import com.tplink.libtapocameranetwork.model.LineCrossingDetectionRegion;
import com.tplink.libtapocameranetwork.model.LiveViewConfig;
import com.tplink.libtapocameranetwork.model.LocationInfo;
import com.tplink.libtapocameranetwork.model.ManualFloodOpTimer;
import com.tplink.libtapocameranetwork.model.MarkPointInfo;
import com.tplink.libtapocameranetwork.model.MarkPositionConfirmInfo;
import com.tplink.libtapocameranetwork.model.MarkedPositionListInfo;
import com.tplink.libtapocameranetwork.model.MicroPhoneInfo;
import com.tplink.libtapocameranetwork.model.MotionDetectConfig;
import com.tplink.libtapocameranetwork.model.MotionDetectRegion;
import com.tplink.libtapocameranetwork.model.MotionDetectionInfo;
import com.tplink.libtapocameranetwork.model.MotorAngleRange;
import com.tplink.libtapocameranetwork.model.MsgAlarmConfigV2;
import com.tplink.libtapocameranetwork.model.MsgPushEvent;
import com.tplink.libtapocameranetwork.model.MsgPushInfo;
import com.tplink.libtapocameranetwork.model.MsgPushPlanInfo;
import com.tplink.libtapocameranetwork.model.NetworkConnectInfo;
import com.tplink.libtapocameranetwork.model.NightMode;
import com.tplink.libtapocameranetwork.model.NightVisionCapability;
import com.tplink.libtapocameranetwork.model.NightVisionMode;
import com.tplink.libtapocameranetwork.model.OsdConfig;
import com.tplink.libtapocameranetwork.model.P2PSharePwd;
import com.tplink.libtapocameranetwork.model.PanoramaInfo;
import com.tplink.libtapocameranetwork.model.PatrolInfoResponseBean;
import com.tplink.libtapocameranetwork.model.PatrolScheduleBean;
import com.tplink.libtapocameranetwork.model.PirDetCapability;
import com.tplink.libtapocameranetwork.model.PirDetectionConfig;
import com.tplink.libtapocameranetwork.model.PushEventItem;
import com.tplink.libtapocameranetwork.model.QuickRespItem;
import com.tplink.libtapocameranetwork.model.QuickResponseConfig;
import com.tplink.libtapocameranetwork.model.RebootInfo;
import com.tplink.libtapocameranetwork.model.RecordPlanInfo;
import com.tplink.libtapocameranetwork.model.ResetSupportInfo;
import com.tplink.libtapocameranetwork.model.ResolutionType;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.RingStatus;
import com.tplink.libtapocameranetwork.model.RingUpdateStatus;
import com.tplink.libtapocameranetwork.model.SdCardFormatProgress;
import com.tplink.libtapocameranetwork.model.ServiceList;
import com.tplink.libtapocameranetwork.model.SetMsgAlarmInfo;
import com.tplink.libtapocameranetwork.model.SettingComposite;
import com.tplink.libtapocameranetwork.model.SettingCompositeV2;
import com.tplink.libtapocameranetwork.model.SpeakerInfo;
import com.tplink.libtapocameranetwork.model.StartUpdateFirmwareInfo;
import com.tplink.libtapocameranetwork.model.SystemInfo;
import com.tplink.libtapocameranetwork.model.TamperDetectConfig;
import com.tplink.libtapocameranetwork.model.TargetTrackInfo;
import com.tplink.libtapocameranetwork.model.Timezone;
import com.tplink.libtapocameranetwork.model.UpnpCommStatus;
import com.tplink.libtapocameranetwork.model.UpnpInfo;
import com.tplink.libtapocameranetwork.model.UpnpMultiInfo;
import com.tplink.libtapocameranetwork.model.UpnpPsk;
import com.tplink.libtapocameranetwork.model.UsrDefAudioFiles;
import com.tplink.libtapocameranetwork.model.VideoCapabilities;
import com.tplink.libtapocameranetwork.model.VideoQuality;
import com.tplink.libtapocameranetwork.model.VodUserId;
import com.tplink.libtapocameranetwork.model.WakeUpConfig;
import com.tplink.libtapocameranetwork.model.WhiteLampConfig;
import com.tplink.libtapocameranetwork.model.WhiteLampConfigV3;
import com.tplink.libtapocameranetwork.model.WhiteLampStatus;
import com.tplink.libtapocameranetwork.model.WhitelampCapability;
import com.tplink.libtapocameranetwork.model.WhitelampState;
import com.tplink.libtapocameranetwork.model.Wifi;
import com.tplink.libtapocameranetwork.model.WifiList;
import com.tplink.libtapocameranetwork.model.YearlyPlaybackItem;
import com.tplink.libtapocameranetwork.model.camerahub.EmptyMap;
import com.tplink.libtapocameranetwork.net.CameraTransportException;
import com.tplink.libtdp.bean.TDPCameraDevice;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: TPCameraClient.java */
/* JADX INFO: loaded from: classes6.dex */
public class e8 implements q20.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private y20.q f82279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private z20.b f82280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private x20.a f82281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private y20.w f82282d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private e8 f82283e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private io.reactivex.subjects.c<Boolean> f82284f = io.reactivex.subjects.a.x1().v1();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TPCameraDeviceContext f82285g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private io.reactivex.disposables.b f82286h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final s20.a f82287i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    private final r20.a f82288j;

    /* JADX INFO: compiled from: TPCameraClient.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f82289a;

        static {
            int[] iArr = new int[EnumCameraTransportType.values().length];
            f82289a = iArr;
            try {
                iArr[EnumCameraTransportType.LOCAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f82289a[EnumCameraTransportType.REMOTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f82289a[EnumCameraTransportType.IOT_REMOTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public e8() {
        qb0.a.g("CameraClientDifferent", new Throwable("TPCameraClient#init throwable tot see stacktrace"), "TPCameraClient#init constructor no param.", new Object[0]);
        this.f82287i = new s20.e0(this);
        this.f82288j = new r20.g0(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t A4(List list, u20.z7 z7Var) throws Exception {
        return z7Var.A3(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t A5(String str, boolean z11, u20.z7 z7Var) throws Exception {
        return z7Var.Ba(str, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t A6(NightVisionMode nightVisionMode, u20.z7 z7Var) throws Exception {
        return z7Var.Lb(nightVisionMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t B4(Map map, u20.z7 z7Var) throws Exception {
        return z7Var.B3(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t B5(CloudTerraceResetInfo cloudTerraceResetInfo, u20.z7 z7Var) throws Exception {
        return z7Var.Ga(cloudTerraceResetInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t B6(boolean z11, boolean z12, String str, boolean z13, u20.z7 z7Var) throws Exception {
        return z7Var.Mb(z11, z12, str, z13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t C4(Map map, u20.z7 z7Var) throws Exception {
        return z7Var.C3(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t C5(SetMsgAlarmInfo setMsgAlarmInfo, u20.z7 z7Var) throws Exception {
        return z7Var.Ma(setMsgAlarmInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t C6(boolean z11, u20.z7 z7Var) throws Exception {
        return z7Var.Nb(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t D4(List list, u20.z7 z7Var) throws Exception {
        return z7Var.D3(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t D5(boolean z11, int i11, u20.z7 z7Var) throws Exception {
        return z7Var.Na(z11, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t D6(boolean z11, u20.z7 z7Var) throws Exception {
        return z7Var.Ob(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t E4(int i11, String str, Long l11, u20.z7 z7Var) throws Exception {
        return z7Var.E3(i11, str, l11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t E5(RingUpdateStatus ringUpdateStatus, u20.z7 z7Var) throws Exception {
        return z7Var.Oa(ringUpdateStatus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t E6(PanoramaInfo panoramaInfo, u20.z7 z7Var) throws Exception {
        return z7Var.Pb(panoramaInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t F4(MotionDetectConfig motionDetectConfig, Object obj, BatCamAlarmConfig batCamAlarmConfig, MsgPushInfo msgPushInfo, DetectionInfo detectionInfo, DetectionInfo detectionInfo2, TamperDetectConfig tamperDetectConfig, HumanRecognitionInfo humanRecognitionInfo, BabyCryingDetectionInfo babyCryingDetectionInfo, TargetTrackInfo targetTrackInfo, DetectionBean detectionBean, DetectionBean detectionBean2, DetectionBean detectionBean3, DetectionBean detectionBean4, DetectionBean detectionBean5, DetectionBean detectionBean6, DetectionBean detectionBean7, DetectionBean detectionBean8, List list, ArrayList arrayList, DetectionBean detectionBean9, u20.z7 z7Var) throws Exception {
        return z7Var.G3(motionDetectConfig, obj, batCamAlarmConfig, msgPushInfo, detectionInfo, detectionInfo2, tamperDetectConfig, humanRecognitionInfo, babyCryingDetectionInfo, targetTrackInfo, detectionBean, detectionBean2, detectionBean3, detectionBean4, detectionBean5, detectionBean6, detectionBean7, detectionBean8, list, arrayList, detectionBean9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t F5(AlarmInfo alarmInfo, u20.z7 z7Var) throws Exception {
        return z7Var.Pa(alarmInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t F6(PatrolScheduleBean patrolScheduleBean, u20.z7 z7Var) throws Exception {
        return z7Var.Qb(patrolScheduleBean);
    }

    @NonNull
    private y20.w G3() {
        y20.w wVar = this.f82282d;
        if (wVar == null) {
            this.f82282d = new y20.w(T2(), this.f82283e);
        } else {
            wVar.Ic(this.f82283e);
        }
        return this.f82282d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t G4(AlarmPlanInfo alarmPlanInfo, BatCamAlarmPlan batCamAlarmPlan, MsgPushPlanInfo msgPushPlanInfo, ArmScheduleInfo armScheduleInfo, ArmScheduleInfo armScheduleInfo2, u20.z7 z7Var) throws Exception {
        return z7Var.H3(alarmPlanInfo, batCamAlarmPlan, msgPushPlanInfo, armScheduleInfo, armScheduleInfo2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t G5(List list, u20.z7 z7Var) throws Exception {
        return z7Var.Qa(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t G6(AllPatrolInfo allPatrolInfo, u20.z7 z7Var) throws Exception {
        return z7Var.Rb(allPatrolInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t H4(List list, Map map, HashMap map2, u20.z7 z7Var) throws Exception {
        return z7Var.I3(list, map, map2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t H5(AlarmPlanInfo alarmPlanInfo, u20.z7 z7Var) throws Exception {
        return z7Var.Ra(alarmPlanInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t H6(boolean z11, u20.z7 z7Var) throws Exception {
        return z7Var.Sb(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t I4(MotionDetectConfig motionDetectConfig, u20.z7 z7Var) throws Exception {
        return z7Var.J3(motionDetectConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t I5(AlarmVolumeType alarmVolumeType, u20.z7 z7Var) throws Exception {
        return z7Var.Sa(alarmVolumeType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t I6(boolean z11, int i11, u20.z7 z7Var) throws Exception {
        return z7Var.Tb(z11, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t J4(String str, String str2, u20.z7 z7Var) throws Exception {
        return z7Var.K3(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t J5(CommonStatus commonStatus, u20.z7 z7Var) throws Exception {
        return z7Var.Ta(commonStatus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t J6(PirDetectionConfig pirDetectionConfig, u20.z7 z7Var) throws Exception {
        return z7Var.Ub(pirDetectionConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t K4(long j11, u20.z7 z7Var) throws Exception {
        return z7Var.L3(j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t K5(AutoUpdateInfo autoUpdateInfo, u20.z7 z7Var) throws Exception {
        return z7Var.Ua(autoUpdateInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t K6(DetectionBean detectionBean, u20.z7 z7Var) throws Exception {
        return z7Var.Vb(detectionBean);
    }

    @NonNull
    private ze0.q<u20.z7> L3(@Nullable EnumCameraTransportType enumCameraTransportType) {
        e8 e8Var = this.f82283e;
        if (e8Var == null) {
            qb0.a.q("TPCameraClient", "getParentTransport parentClient null");
            return b4(enumCameraTransportType);
        }
        if (enumCameraTransportType == null) {
            y20.w wVarG3 = G3();
            if (wVarG3.X5()) {
                qb0.a.q("TPCameraClient", "getParentTransport LocalChildCameraTransport");
                return ze0.q.h0(wVarG3);
            }
            x20.a aVar = this.f82281c;
            if (aVar != null && aVar.X5()) {
                qb0.a.q("TPCameraClient", "getParentTransport self iotRemoteTransport");
                return ze0.q.h0(this.f82281c);
            }
            x20.a aVar2 = this.f82281c;
            if (aVar2 != null) {
                aVar2.Va(true);
            }
        } else if (enumCameraTransportType == EnumCameraTransportType.LOCAL) {
            y20.w wVarG32 = G3();
            if (wVarG32.X5()) {
                return ze0.q.h0(wVarG32);
            }
        } else if (enumCameraTransportType == EnumCameraTransportType.REMOTE) {
            z20.b bVar = e8Var.f82280b;
            if (bVar != null && bVar.X5()) {
                return ze0.q.h0(bVar);
            }
        } else if (enumCameraTransportType == EnumCameraTransportType.IOT_REMOTE) {
            x20.a aVar3 = this.f82281c;
            if (aVar3 != null && aVar3.X5()) {
                return ze0.q.h0(this.f82281c);
            }
            x20.a aVar4 = this.f82281c;
            if (aVar4 != null) {
                aVar4.Va(true);
            }
        }
        qb0.a.d("TPCameraClient", "getTransport fail");
        return ze0.q.L(new CameraTransportException(-1, "Null Camera Transport"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t L4(boolean z11, u20.z7 z7Var) throws Exception {
        return z7Var.N3(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t L5(boolean z11, String str, u20.z7 z7Var) throws Exception {
        return z7Var.Wa(z11, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t L6(ArrayList arrayList, u20.z7 z7Var) throws Exception {
        return z7Var.Wb(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t M4(CloudTerraceMoveInfo cloudTerraceMoveInfo, u20.z7 z7Var) throws Exception {
        return z7Var.P3(cloudTerraceMoveInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t M5(boolean z11, int i11, u20.z7 z7Var) throws Exception {
        return z7Var.Xa(z11, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t M6(RebootInfo rebootInfo, u20.z7 z7Var) throws Exception {
        return z7Var.Xb(rebootInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t N4(String str, u20.z7 z7Var) throws Exception {
        return z7Var.Q3(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t N5(String str, u20.z7 z7Var) throws Exception {
        return z7Var.Ya(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t N6(boolean z11, u20.z7 z7Var) throws Exception {
        return z7Var.Yb(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t O4(Wifi wifi, u20.z7 z7Var) throws Exception {
        return z7Var.R3(wifi);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t O5(boolean z11, u20.z7 z7Var) throws Exception {
        return z7Var.Za(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t O6(RecordPlanInfo recordPlanInfo, u20.z7 z7Var) throws Exception {
        return z7Var.Zb(recordPlanInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t P4(List list, u20.z7 z7Var) throws Exception {
        return z7Var.S3(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t P5(String str, u20.z7 z7Var) throws Exception {
        return z7Var.ab(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t P6(ResolutionType resolutionType, u20.z7 z7Var) throws Exception {
        return z7Var.ac(resolutionType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t Q4(List list, u20.z7 z7Var) throws Exception {
        return z7Var.T3(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t Q5(String str, String str2, u20.z7 z7Var) throws Exception {
        return z7Var.bb(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t Q6(RingStatus ringStatus, u20.z7 z7Var) throws Exception {
        return z7Var.bc(ringStatus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t R4(int i11, u20.z7 z7Var) throws Exception {
        return z7Var.U3(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t R5(String str, u20.z7 z7Var) throws Exception {
        return z7Var.cb(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t R6(CommonSoundConfig commonSoundConfig, u20.z7 z7Var) throws Exception {
        return z7Var.cc(commonSoundConfig);
    }

    private String S1() {
        return T1(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t S4(u20.z7 z7Var) throws Exception {
        return z7Var instanceof y20.q ? ((y20.q) z7Var).Tc() : ze0.q.L(new UnsupportedOperationException("Unsupported in remote"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t S5(boolean z11, u20.z7 z7Var) throws Exception {
        return z7Var.db(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t S6(CommonStatus commonStatus, u20.z7 z7Var) throws Exception {
        return z7Var.dc(commonStatus);
    }

    private String T1(@Nullable ALCameraDevice aLCameraDevice) {
        TPCameraDeviceContext tPCameraDeviceContext;
        if (aLCameraDevice == null && (tPCameraDeviceContext = this.f82285g) != null && tPCameraDeviceContext.getIoTDevice() != null) {
            aLCameraDevice = this.f82285g.getIoTDevice();
        }
        if (aLCameraDevice == null) {
            return "Null ALCameraDevice";
        }
        return "id: " + aLCameraDevice.getDeviceId() + " name: " + aLCameraDevice.getDeviceName() + " mac: " + aLCameraDevice.getDeviceMac();
    }

    @Nullable
    private String T2() {
        TPCameraDeviceContext tPCameraDeviceContext = this.f82285g;
        if (tPCameraDeviceContext == null || tPCameraDeviceContext.getIoTDevice() == null) {
            return null;
        }
        return this.f82285g.getIoTDevice().getDeviceId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t T4(int i11, String str, Long l11, u20.z7 z7Var) throws Exception {
        return z7Var.W3(i11, str, l11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t T5(DnSwitchMode dnSwitchMode, u20.z7 z7Var) throws Exception {
        return z7Var.eb(dnSwitchMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t T6(String str, u20.z7 z7Var) throws Exception {
        return z7Var.ec(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t U4(CameraComponent cameraComponent, u20.z7 z7Var) throws Exception {
        return z7Var.Z3(cameraComponent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t U5(boolean z11, u20.z7 z7Var) throws Exception {
        return z7Var.fb(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t U6(SpeakerInfo speakerInfo, u20.z7 z7Var) throws Exception {
        return z7Var.fc(speakerInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t V5(FloodLightConfig floodLightConfig, u20.z7 z7Var) throws Exception {
        return z7Var.gb(floodLightConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t V6(TamperDetectConfig tamperDetectConfig, u20.z7 z7Var) throws Exception {
        return z7Var.gc(tamperDetectConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t W4(CameraComponent cameraComponent, u20.z7 z7Var) throws Exception {
        return z7Var.g4(cameraComponent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t W5(WhitelampState whitelampState, u20.z7 z7Var) throws Exception {
        return z7Var.hb(whitelampState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t W6(boolean z11, u20.z7 z7Var) throws Exception {
        return z7Var.hc(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t X4(int i11, String str, int i12, int i13, u20.z7 z7Var) throws Exception {
        return z7Var.v4(i11, str, i12, i13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t X5(FrameRate frameRate, u20.z7 z7Var) throws Exception {
        return z7Var.ib(frameRate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t X6(String str, String str2, u20.z7 z7Var) throws Exception {
        return z7Var.ic(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t Y4(int i11, long j11, long j12, int i12, int i13, u20.z7 z7Var) throws Exception {
        return z7Var.w4(i11, j11, j12, i12, i13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t Y5(boolean z11, int i11, u20.z7 z7Var) throws Exception {
        return z7Var.jb(z11, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t Y6(UpnpCommStatus upnpCommStatus, u20.z7 z7Var) throws Exception {
        return z7Var.jc(upnpCommStatus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t Z5(String str, boolean z11, u20.z7 z7Var) throws Exception {
        return z7Var.kb(str, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t Z6(UpnpInfo upnpInfo, u20.z7 z7Var) throws Exception {
        return z7Var.kc(upnpInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t a5(CameraComponent cameraComponent, u20.z7 z7Var) throws Exception {
        return z7Var.y4(cameraComponent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t a6(boolean z11, u20.z7 z7Var) throws Exception {
        return z7Var.lb(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t a7(boolean z11, int i11, u20.z7 z7Var) throws Exception {
        return z7Var.lc(z11, i11);
    }

    @NonNull
    private ze0.q<u20.z7> b4(@Nullable final EnumCameraTransportType enumCameraTransportType) {
        qb0.a.d("TPCameraClient", "getSelfTransport CameraClient: " + this + ". DeviceContext: " + this.f82285g + ". " + S1());
        return this.f82284f.W0(1L).P(new df0.l() { // from class: m20.r5
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.j5((Boolean) obj);
            }
        }).o0(jf0.a.c()).i0(new df0.l() { // from class: m20.s5
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f82397a.k5(enumCameraTransportType, (Boolean) obj);
            }
        }).c1(30L, TimeUnit.SECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t b6(HubRingPlan hubRingPlan, u20.z7 z7Var) throws Exception {
        return z7Var.mb(hubRingPlan);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t b7(WakeUpConfig wakeUpConfig, u20.z7 z7Var) throws Exception {
        return z7Var.mc(wakeUpConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t c6(RingStatus ringStatus, u20.z7 z7Var) throws Exception {
        return z7Var.nb(ringStatus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t c7(WhiteLampConfig whiteLampConfig, u20.z7 z7Var) throws Exception {
        return z7Var.nc(whiteLampConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t d5(String str, u20.z7 z7Var) throws Exception {
        return z7Var.O4(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t d6(CommonSoundConfig commonSoundConfig, u20.z7 z7Var) throws Exception {
        return z7Var.ob(commonSoundConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t d7(WhiteLampConfigV3 whiteLampConfigV3, u20.z7 z7Var) throws Exception {
        return z7Var.oc(whiteLampConfigV3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t e5(CameraComponent cameraComponent, u20.z7 z7Var) throws Exception {
        return z7Var.W4(cameraComponent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t e6(CommonStatus commonStatus, u20.z7 z7Var) throws Exception {
        return z7Var.pb(commonStatus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t e7(Account account, String str, String str2, String str3, RecordPlanInfo recordPlanInfo, u20.z7 z7Var) throws Exception {
        return z7Var.pc(account, str, str2, str3, recordPlanInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t f6(boolean z11, Integer num, u20.z7 z7Var) throws Exception {
        return z7Var.qb(z11, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t f7(Account account, String str, String str2, RecordPlanInfo recordPlanInfo, LocationInfo locationInfo, u20.z7 z7Var) throws Exception {
        return z7Var.qc(account, str, str2, recordPlanInfo, locationInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t g5(boolean z11, u20.z7 z7Var) throws Exception {
        return z7Var.k5(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t g6(boolean z11, u20.z7 z7Var) throws Exception {
        return z7Var.rb(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t g7(CameraComponent cameraComponent, u20.z7 z7Var) throws Exception {
        return z7Var.rc(cameraComponent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t h6(InfLampType infLampType, u20.z7 z7Var) throws Exception {
        return z7Var.sb(infLampType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t i5(CameraComponent cameraComponent, u20.z7 z7Var) throws Exception {
        return z7Var.C5(cameraComponent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t i6(DetectionInfo detectionInfo, u20.z7 z7Var) throws Exception {
        return z7Var.tb(detectionInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t i7(String str, boolean z11, u20.z7 z7Var) throws Exception {
        return z7Var.xc(str, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t j5(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            return ze0.q.h0(Boolean.TRUE);
        }
        throw new CameraTransportException(-2, "No Available Camera Transport");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t j6(ArmScheduleInfo armScheduleInfo, u20.z7 z7Var) throws Exception {
        return z7Var.ub(armScheduleInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t j7(String str, String str2, u20.z7 z7Var) throws Exception {
        return z7Var.yc(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ u20.z7 k5(EnumCameraTransportType enumCameraTransportType, Boolean bool) throws Exception {
        u20.z7 z7VarY7 = y7(enumCameraTransportType);
        if (z7VarY7 != null) {
            return z7VarY7;
        }
        throw new CameraTransportException(-1, "Null Camera Transport");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t k6(boolean z11, u20.z7 z7Var) throws Exception {
        return z7Var.vb(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t l5(CameraComponent cameraComponent, u20.z7 z7Var) throws Exception {
        return z7Var.E5(cameraComponent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t l6(String str, u20.z7 z7Var) throws Exception {
        return z7Var.wb(str);
    }

    private void l7() {
        if (this.f82279a == null) {
            qb0.a.d("TPCameraClient", "logTransportInfo local null. " + S1());
        } else {
            qb0.a.d("TPCameraClient", "logTransportInfo local available: " + this.f82279a.X5() + ". needSyncPassword: " + this.f82279a.od() + ". " + S1());
        }
        if (this.f82280b == null) {
            qb0.a.d("TPCameraClient", "logTransportInfo remote null. " + S1());
        } else {
            qb0.a.d("TPCameraClient", "logTransportInfo remote available: " + this.f82280b.X5() + SSLClient.WHITE_SPACE + S1());
        }
        if (this.f82281c == null) {
            qb0.a.d("TPCameraClient", "logTransportInfo iot remote null. " + S1());
            return;
        }
        qb0.a.d("TPCameraClient", "logTransportInfo iot remote available: " + this.f82281c.X5() + SSLClient.WHITE_SPACE + S1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t m5(CameraComponent cameraComponent, u20.z7 z7Var) throws Exception {
        return z7Var.F5(cameraComponent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t m6(String str, u20.z7 z7Var) throws Exception {
        return z7Var.xb(str);
    }

    private void m9() {
        y20.q qVar = this.f82279a;
        if (qVar != null && qVar.X5()) {
            this.f82284f.onNext(Boolean.TRUE);
            return;
        }
        x20.a aVar = this.f82281c;
        if (aVar != null && aVar.X5()) {
            this.f82284f.onNext(Boolean.TRUE);
            return;
        }
        z20.b bVar = this.f82280b;
        if (bVar == null || !bVar.X5()) {
            this.f82284f.onNext(Boolean.FALSE);
        } else {
            this.f82284f.onNext(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t n5(long j11, long j12, int i11, int i12, u20.z7 z7Var) throws Exception {
        return z7Var.G5(j11, j12, i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t n6(LensMaskInfo lensMaskInfo, u20.z7 z7Var) throws Exception {
        return z7Var.yb(lensMaskInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t o5(Date date, Date date2, u20.z7 z7Var) throws Exception {
        return z7Var.a(date, date2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t o6(LensMaskInfo lensMaskInfo, u20.z7 z7Var) throws Exception {
        return z7Var.zb(lensMaskInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t p5(int i11, u20.z7 z7Var) throws Exception {
        return z7Var.V5(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t p6(String str, u20.z7 z7Var) throws Exception {
        return z7Var.Ab(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t q5(AbsoluteMoveInfo absoluteMoveInfo, u20.z7 z7Var) throws Exception {
        return z7Var.W5(absoluteMoveInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t q6(DetectionInfo detectionInfo, u20.z7 z7Var) throws Exception {
        return z7Var.Bb(detectionInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t r5(CameraComponent cameraComponent, u20.z7 z7Var) throws Exception {
        return z7Var.wa(cameraComponent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t r6(ArmScheduleInfo armScheduleInfo, u20.z7 z7Var) throws Exception {
        return z7Var.Cb(armScheduleInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t s5(Account account, u20.z7 z7Var) throws Exception {
        return z7Var instanceof y20.q ? ((y20.q) z7Var).nd(account) : ze0.q.L(new UnsupportedOperationException("Unsupported in remote"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t s6(LocationInfo locationInfo, u20.z7 z7Var) throws Exception {
        return z7Var.Db(locationInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t t5(ACTION action, u20.z7 z7Var) throws Exception {
        return z7Var.xa(action);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t t6(boolean z11, u20.z7 z7Var) throws Exception {
        return z7Var.Eb(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t u5(ACTION action, u20.z7 z7Var) throws Exception {
        return z7Var.ya(action);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t u6(boolean z11, int i11, u20.z7 z7Var) throws Exception {
        return z7Var.Fb(z11, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t v5(String str, String str2, u20.z7 z7Var) throws Exception {
        return z7Var.za(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t v6(MicroPhoneInfo microPhoneInfo, u20.z7 z7Var) throws Exception {
        return z7Var.Gb(microPhoneInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w5(TCAccountBean tCAccountBean, Response response) throws Exception {
        y20.q qVar;
        if (response.getErrorCode() == 0 && (qVar = this.f82279a) != null && qVar.Uc() != null) {
            y20.z zVarUc = this.f82279a.Uc();
            zVarUc.e(tCAccountBean.getPassword());
            this.f82279a.rd(zVarUc);
            this.f82279a.pd();
        }
        qb0.a.f("CameraSyncPassword", "iotRemote response " + response);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t w6(MsgPushInfo msgPushInfo, u20.z7 z7Var) throws Exception {
        return z7Var.Hb(msgPushInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void x5(Throwable th2) throws Exception {
        qb0.a.f("CameraSyncPassword", "iotRemote throwable " + th2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t x6(ArrayList arrayList, u20.z7 z7Var) throws Exception {
        return z7Var.Ib(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y5(TCAccountBean tCAccountBean, Response response) throws Exception {
        y20.q qVar;
        if (response.getErrorCode() == 0 && (qVar = this.f82279a) != null && qVar.Uc() != null) {
            y20.z zVarUc = this.f82279a.Uc();
            zVarUc.e(tCAccountBean.getPassword());
            this.f82279a.rd(zVarUc);
            this.f82279a.pd();
        }
        qb0.a.f("CameraSyncPassword", "remote response " + response);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t y6(MsgPushPlanInfo msgPushPlanInfo, u20.z7 z7Var) throws Exception {
        return z7Var.Jb(msgPushPlanInfo);
    }

    private u20.z7 y7(EnumCameraTransportType enumCameraTransportType) {
        qb0.a.d("TPCameraClient", "Camera routingTransport transportType: " + enumCameraTransportType + ". " + S1());
        if (enumCameraTransportType == null) {
            y20.q qVar = this.f82279a;
            if (qVar != null && qVar.X5() && !this.f82279a.od()) {
                return this.f82279a;
            }
            z20.b bVar = this.f82280b;
            if (bVar != null && bVar.X5()) {
                y20.q qVar2 = this.f82279a;
                if (qVar2 != null && qVar2.od()) {
                    q7();
                }
                return this.f82280b;
            }
            x20.a aVar = this.f82281c;
            if (aVar != null && aVar.X5()) {
                y20.q qVar3 = this.f82279a;
                if (qVar3 != null && qVar3.od()) {
                    q7();
                }
                return this.f82281c;
            }
        } else if (enumCameraTransportType == EnumCameraTransportType.LOCAL) {
            y20.q qVar4 = this.f82279a;
            if (qVar4 != null && qVar4.X5()) {
                return this.f82279a;
            }
        } else if (enumCameraTransportType == EnumCameraTransportType.REMOTE) {
            z20.b bVar2 = this.f82280b;
            if (bVar2 != null && bVar2.X5()) {
                return this.f82280b;
            }
        } else if (enumCameraTransportType == EnumCameraTransportType.IOT_REMOTE) {
            x20.a aVar2 = this.f82281c;
            if (aVar2 != null && aVar2.X5()) {
                return this.f82281c;
            }
            x20.a aVar3 = this.f82281c;
            if (aVar3 != null) {
                aVar3.Va(true);
            }
        }
        l7();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t z4(CloudTerracePoint cloudTerracePoint, u20.z7 z7Var) throws Exception {
        return z7Var.z3(cloudTerracePoint);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void z5(Throwable th2) throws Exception {
        qb0.a.f("CameraSyncPassword", "remote throwable " + th2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t z6(NightMode nightMode, u20.z7 z7Var) throws Exception {
        return z7Var.Kb(nightMode);
    }

    public ze0.q<Response<AntiTheftStatus>> A2() {
        return k4(null).P(new df0.l() { // from class: m20.q4
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).i4();
            }
        });
    }

    public ze0.q<Response<MsgPushInfo>> A3() {
        return k4(null).P(new df0.l() { // from class: m20.p7
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).e5();
            }
        });
    }

    public ze0.q<Response> A7(final SetMsgAlarmInfo setMsgAlarmInfo) {
        return k4(null).P(new df0.l() { // from class: m20.a7
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.C5(setMsgAlarmInfo, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> A8(final boolean z11) {
        return k4(null).P(new df0.l() { // from class: m20.w1
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.C6(z11, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<AudioAlgoInfo>> B2() {
        return k4(null).P(new df0.l() { // from class: m20.v
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).j4();
            }
        });
    }

    public ze0.q<Response<MsgPushEvent>> B3() {
        return k4(null).P(new df0.l() { // from class: m20.a1
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).f5();
            }
        });
    }

    public ze0.q<Response> B7(final boolean z11, final int i11) {
        return k4(null).P(new df0.l() { // from class: m20.g6
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.D5(z11, i11, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> B8(final boolean z11) {
        return k4(null).P(new df0.l() { // from class: m20.n7
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.D6(z11, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<AudioInfo>> C2() {
        return k4(null).P(new df0.l() { // from class: m20.j6
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).k4();
            }
        });
    }

    public ze0.q<Response<MsgPushPlanInfo>> C3() {
        return k4(null).P(new df0.l() { // from class: m20.z5
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).g5();
            }
        });
    }

    public ze0.q<Response> C7(final RingUpdateStatus ringUpdateStatus) {
        return k4(null).P(new df0.l() { // from class: m20.h7
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.E5(ringUpdateStatus, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> C8(final PanoramaInfo panoramaInfo) {
        return k4(null).P(new df0.l() { // from class: m20.r3
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.E6(panoramaInfo, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<AutoUpdateInfo>> D2() {
        return k4(null).P(new df0.l() { // from class: m20.l
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).l4();
            }
        });
    }

    public ze0.q<Response<NetworkConnectInfo>> D3() {
        return k4(null).P(new df0.l() { // from class: m20.t6
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).h5();
            }
        });
    }

    public ze0.q<Response> D7(final AlarmInfo alarmInfo) {
        return k4(null).P(new df0.l() { // from class: m20.u7
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.F5(alarmInfo, (u20.z7) obj);
            }
        });
    }

    public void D8(@Nullable e8 e8Var) {
        this.f82283e = e8Var;
    }

    public ze0.q<Response<DetectionBean>> E2() {
        return k4(null).P(new df0.l() { // from class: m20.p6
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).m4();
            }
        });
    }

    public ze0.q<Response<NightVisionCapability>> E3() {
        return k4(null).P(new df0.l() { // from class: m20.v0
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).i5();
            }
        });
    }

    public ze0.q<Response> E7(final List<AlarmType> list) {
        return k4(null).P(new df0.l() { // from class: m20.v5
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.G5(list, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> E8(final PatrolScheduleBean patrolScheduleBean) {
        return k4(null).P(new df0.l() { // from class: m20.m
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.F6(patrolScheduleBean, (u20.z7) obj);
            }
        });
    }

    @NonNull
    public r20.a F2() {
        return this.f82288j;
    }

    public ze0.q<Response<ImageFlip>> F3() {
        return k4(null).P(new df0.l() { // from class: m20.r6
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).j5();
            }
        });
    }

    public ze0.q<Response> F7(final AlarmPlanInfo alarmPlanInfo) {
        return k4(null).P(new df0.l() { // from class: m20.c5
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.H5(alarmPlanInfo, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<List<MarkPointInfo>>> F8(final AllPatrolInfo allPatrolInfo) {
        return k4(null).P(new df0.l() { // from class: m20.u
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.G6(allPatrolInfo, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<CalibratedParam>> G2() {
        return k4(null).P(new df0.l() { // from class: m20.i2
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).n4();
            }
        });
    }

    public ze0.q<Response> G7(final AlarmVolumeType alarmVolumeType) {
        return k4(null).P(new df0.l() { // from class: m20.w0
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.I5(alarmVolumeType, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> G8(final boolean z11) {
        return k4(null).P(new df0.l() { // from class: m20.j
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.H6(z11, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<FieldOfViewInfo>> H2() {
        return k4(null).P(new df0.l() { // from class: m20.f3
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).o4();
            }
        });
    }

    public ze0.q<Response<OsdConfig>> H3(final boolean z11) {
        return k4(null).P(new df0.l() { // from class: m20.a4
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.g5(z11, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> H7(final CommonStatus commonStatus) {
        return k4(null).P(new df0.l() { // from class: m20.x0
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.J5(commonStatus, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> H8(final boolean z11, final int i11) {
        return k4(null).P(new df0.l() { // from class: m20.o7
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.I6(z11, i11, (u20.z7) obj);
            }
        });
    }

    public s20.a I2() {
        return this.f82287i;
    }

    public ze0.q<Response<P2PSharePwd>> I3() {
        return k4(null).P(new df0.l() { // from class: m20.k5
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).l5();
            }
        });
    }

    public ze0.q<Response> I7(final AutoUpdateInfo autoUpdateInfo) {
        return k4(null).P(new df0.l() { // from class: m20.f1
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.K5(autoUpdateInfo, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> I8(final PirDetectionConfig pirDetectionConfig) {
        return k4(null).P(new df0.l() { // from class: m20.h
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.J6(pirDetectionConfig, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<ClockTimezoneDstStatus>> J2() {
        return k4(null).P(new df0.l() { // from class: m20.j3
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).p4();
            }
        });
    }

    public ze0.q<Response<DetectionBean>> J3() {
        return k4(null).P(new df0.l() { // from class: m20.b0
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).m5();
            }
        });
    }

    public ze0.q<Response> J7(final boolean z11, final String str) {
        return k4(null).P(new df0.l() { // from class: m20.r
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.L5(z11, str, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> J8(final DetectionBean detectionBean) {
        return k4(null).P(new df0.l() { // from class: m20.u6
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.K6(detectionBean, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<ClockTimezoneInfo>> K2() {
        return k4(null).P(new df0.l() { // from class: m20.y3
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).q4();
            }
        });
    }

    public ze0.q<Response<PanoramaInfo>> K3() {
        return k4(null).P(new df0.l() { // from class: m20.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).n5();
            }
        });
    }

    public ze0.q<Response> K7(final boolean z11, final int i11) {
        return k4(null).P(new df0.l() { // from class: m20.y7
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.M5(z11, i11, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> K8(final ArrayList<QuickRespItem> arrayList) {
        return k4(null).P(new df0.l() { // from class: m20.v6
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.L6(arrayList, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<MarkedPositionListInfo>> L2() {
        return k4(null).P(new df0.l() { // from class: m20.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).r4();
            }
        });
    }

    public ze0.q<Response> L7(final String str) {
        return k4(EnumCameraTransportType.LOCAL).P(new df0.l() { // from class: m20.u3
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.N5(str, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> L8(final RebootInfo rebootInfo) {
        return k4(null).P(new df0.l() { // from class: m20.z
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.M6(rebootInfo, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<MarkPositionConfirmInfo>> M1(final CloudTerracePoint cloudTerracePoint) {
        return k4(null).P(new df0.l() { // from class: m20.r4
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.z4(cloudTerracePoint, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<CameraComponent>> M2() {
        return k4(null).P(new df0.l() { // from class: m20.g5
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).s4();
            }
        });
    }

    public ze0.q<Response<List<MarkPointInfo>>> M3() {
        return k4(null).P(new df0.l() { // from class: m20.x2
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).o5();
            }
        });
    }

    public ze0.q<Response> M7(final boolean z11) {
        return k4(null).P(new df0.l() { // from class: m20.p2
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.O5(z11, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> M8(final boolean z11) {
        return k4(null).P(new df0.l() { // from class: m20.z2
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.N6(z11, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> N1(final List<CoverConfigRegion> list) {
        return k4(null).P(new df0.l() { // from class: m20.i
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.A4(list, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<ConnectStatus>> N2() {
        return k4(EnumCameraTransportType.LOCAL).P(new df0.l() { // from class: m20.q2
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).t4();
            }
        });
    }

    public ze0.q<Response<PatrolScheduleBean>> N3() {
        return k4(null).P(new df0.l() { // from class: m20.e7
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).p5();
            }
        });
    }

    public ze0.q<Response> N7(final String str) {
        return k4(null).P(new df0.l() { // from class: m20.z1
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.P5(str, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> N8(final RecordPlanInfo recordPlanInfo) {
        return k4(null).P(new df0.l() { // from class: m20.x
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.O6(recordPlanInfo, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> O1(final Map<String, List<IntrusionDetectionRegion>> map) {
        return k4(null).P(new df0.l() { // from class: m20.b2
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.B4(map, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<CoverConfigInfo>> O2() {
        return k4(null).P(new df0.l() { // from class: m20.m5
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).u4();
            }
        });
    }

    public ze0.q<Response<Boolean>> O3() {
        return k4(null).P(new df0.l() { // from class: m20.c2
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).q5();
            }
        });
    }

    public ze0.q<Response> O7(final String str, final String str2) {
        return k4(null).P(new df0.l() { // from class: m20.k
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.Q5(str, str2, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> O8(final ResolutionType resolutionType) {
        return k4(null).P(new df0.l() { // from class: m20.a2
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.P6(resolutionType, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> P1(final Map<String, List<LineCrossingDetectionRegion>> map) {
        return k4(null).P(new df0.l() { // from class: m20.r7
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.C4(map, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<List<DailyPlaybackItem>>> P2(final int i11, final String str, final int i12, final int i13) {
        return k4(null).P(new df0.l() { // from class: m20.v4
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.X4(i11, str, i12, i13, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<DetectionBean>> P3() {
        return k4(null).P(new df0.l() { // from class: m20.s
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).r5();
            }
        });
    }

    public ze0.q<Response> P7(final String str) {
        return k4(null).P(new df0.l() { // from class: m20.w
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.R5(str, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<RingStatus>> P8(final RingStatus ringStatus) {
        return k4(null).P(new df0.l() { // from class: m20.j5
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.Q6(ringStatus, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> Q1(final List<MotionDetectRegion> list) {
        return k4(null).P(new df0.l() { // from class: m20.m2
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.D4(list, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<DailyPlaybackList>> Q2(final int i11, final long j11, final long j12, final int i12, final int i13) {
        return k4(null).P(new df0.l() { // from class: m20.u4
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.Y4(i11, j11, j12, i12, i13, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<PirDetCapability>> Q3() {
        return k4(null).P(new df0.l() { // from class: m20.y6
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).s5();
            }
        });
    }

    public ze0.q<Response> Q7(final boolean z11) {
        return k4(null).P(new df0.l() { // from class: m20.o
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.S5(z11, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> Q8(final CommonSoundConfig commonSoundConfig) {
        return k4(null).P(new df0.l() { // from class: m20.b7
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.R6(commonSoundConfig, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<PatrolInfoResponseBean>> R1(final int i11, final String str, final Long l11) {
        return k4(null).P(new df0.l() { // from class: m20.l7
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.E4(i11, str, l11, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<Light>> R2() {
        return k4(null).P(new df0.l() { // from class: m20.c1
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).x4();
            }
        });
    }

    public ze0.q<Response<PirDetectionConfig>> R3() {
        return k4(null).P(new df0.l() { // from class: m20.f
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).t5();
            }
        });
    }

    public ze0.q<Response> R7(final DnSwitchMode dnSwitchMode) {
        return k4(null).P(new df0.l() { // from class: m20.x3
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.T5(dnSwitchMode, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> R8(final CommonStatus commonStatus) {
        return k4(null).P(new df0.l() { // from class: m20.p1
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.S6(commonStatus, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<DetectionSetting>> S2(final CameraComponent cameraComponent) {
        return k4(null).P(new df0.l() { // from class: m20.o3
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.a5(cameraComponent, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<DetectionBean>> S3() {
        return k4(null).P(new df0.l() { // from class: m20.k3
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).u5();
            }
        });
    }

    public ze0.q<Response> S7(final boolean z11) {
        return k4(null).P(new df0.l() { // from class: m20.s1
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.U5(z11, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<EmptyMap>> S8(@NonNull final String str) {
        return k4(null).P(new df0.l() { // from class: m20.t5
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.T6(str, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<List<QuickRespItem>>> T3() {
        return k4(null).P(new df0.l() { // from class: m20.p4
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).v5();
            }
        });
    }

    public ze0.q<Response> T7(final FloodLightConfig floodLightConfig) {
        return k4(null).P(new df0.l() { // from class: m20.s6
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.V5(floodLightConfig, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> T8(final SpeakerInfo speakerInfo) {
        return k4(null).P(new df0.l() { // from class: m20.u1
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.U6(speakerInfo, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> U1(final MotionDetectConfig motionDetectConfig, final Object obj, final BatCamAlarmConfig batCamAlarmConfig, final MsgPushInfo msgPushInfo, final DetectionInfo detectionInfo, final DetectionInfo detectionInfo2, final TamperDetectConfig tamperDetectConfig, final HumanRecognitionInfo humanRecognitionInfo, final BabyCryingDetectionInfo babyCryingDetectionInfo, final TargetTrackInfo targetTrackInfo, final DetectionBean detectionBean, final DetectionBean detectionBean2, final DetectionBean detectionBean3, final DetectionBean detectionBean4, final DetectionBean detectionBean5, final DetectionBean detectionBean6, final DetectionBean detectionBean7, final DetectionBean detectionBean8, final List<PushEventItem> list, final ArrayList<AlarmType> arrayList, final DetectionBean detectionBean9) {
        return k4(null).P(new df0.l() { // from class: m20.i4
            @Override // df0.l
            public final Object apply(Object obj2) {
                return e8.F4(motionDetectConfig, obj, batCamAlarmConfig, msgPushInfo, detectionInfo, detectionInfo2, tamperDetectConfig, humanRecognitionInfo, babyCryingDetectionInfo, targetTrackInfo, detectionBean, detectionBean2, detectionBean3, detectionBean4, detectionBean5, detectionBean6, detectionBean7, detectionBean8, list, arrayList, detectionBean9, (u20.z7) obj2);
            }
        });
    }

    public ze0.q<Response<CameraInfo>> U2() {
        return k4(null).P(new df0.l() { // from class: m20.u5
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).z4();
            }
        });
    }

    public ze0.q<Response<QuickResponseConfig>> U3() {
        return k4(null).P(new df0.l() { // from class: m20.p
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).w5();
            }
        });
    }

    public ze0.q<Response> U7(final WhitelampState whitelampState) {
        return k4(null).P(new df0.l() { // from class: m20.c0
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.W5(whitelampState, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> U8(final TamperDetectConfig tamperDetectConfig) {
        return k4(null).P(new df0.l() { // from class: m20.t3
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.V6(tamperDetectConfig, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> V1(final AlarmPlanInfo alarmPlanInfo, final BatCamAlarmPlan batCamAlarmPlan, final MsgPushPlanInfo msgPushPlanInfo, final ArmScheduleInfo armScheduleInfo, final ArmScheduleInfo armScheduleInfo2) {
        return k4(null).P(new df0.l() { // from class: m20.t4
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.G4(alarmPlanInfo, batCamAlarmPlan, msgPushPlanInfo, armScheduleInfo, armScheduleInfo2, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<SystemInfo>> V2() {
        return k4(null).P(new df0.l() { // from class: m20.d0
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).A4();
            }
        });
    }

    public ze0.q<Response<RebootInfo>> V3() {
        return k4(null).P(new df0.l() { // from class: m20.y1
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).x5();
            }
        });
    }

    public ze0.q<Response> V7(final FrameRate frameRate) {
        return k4(null).P(new df0.l() { // from class: m20.t2
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.X5(frameRate, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> V8(final boolean z11) {
        return k4(null).P(new df0.l() { // from class: m20.w3
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.W6(z11, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> W1(final List<MotionDetectRegion> list, final Map<String, List<IntrusionDetectionRegion>> map, final HashMap<String, List<LineCrossingDetectionRegion>> map2) {
        return k4(null).P(new df0.l() { // from class: m20.s4
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.H4(list, map, map2, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<DiagnoseStatus>> W2() {
        return k4(null).P(new df0.l() { // from class: m20.u0
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).B4();
            }
        });
    }

    public ze0.q<Response<RecordPlanInfo>> W3() {
        return k4(null).P(new df0.l() { // from class: m20.b6
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).y5();
            }
        });
    }

    public ze0.q<Response> W7(final boolean z11, final int i11) {
        return k4(null).P(new df0.l() { // from class: m20.c8
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.Y5(z11, i11, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> W8(final String str, final String str2) {
        return k4(null).P(new df0.l() { // from class: m20.c3
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.X6(str, str2, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> X1(final MotionDetectConfig motionDetectConfig) {
        return k4(null).P(new df0.l() { // from class: m20.c6
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.I4(motionDetectConfig, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<DnSwitchCapability>> X2() {
        return k4(null).P(new df0.l() { // from class: m20.g2
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).C4();
            }
        });
    }

    public ze0.q<Response<RingStatus>> X3() {
        return k4(null).P(new df0.l() { // from class: m20.e4
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).z5();
            }
        });
    }

    public ze0.q<Response> X7(final String str, final boolean z11) {
        return k4(null).P(new df0.l() { // from class: m20.t
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.Z5(str, z11, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> X8(final UpnpCommStatus upnpCommStatus) {
        return k4(null).P(new df0.l() { // from class: m20.m1
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.Y6(upnpCommStatus, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> Y1(final String str, final String str2) {
        return k4(null).P(new df0.l() { // from class: m20.b1
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.J4(str, str2, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<DnSwitchModeConfig>> Y2() {
        return k4(null).P(new df0.l() { // from class: m20.n3
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).D4();
            }
        });
    }

    public ze0.q<Response<SettingComposite>> Y3() {
        return k4(null).P(new df0.l() { // from class: m20.o4
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).A5();
            }
        });
    }

    public ze0.q<Response> Y7(final boolean z11) {
        return k4(null).P(new df0.l() { // from class: m20.k0
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.a6(z11, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> Y8(final UpnpInfo upnpInfo) {
        return k4(null).P(new df0.l() { // from class: m20.p3
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.Z6(upnpInfo, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<DetectEventState>> Z1(final long j11) {
        return k4(null).P(new df0.l() { // from class: m20.q7
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.K4(j11, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<DoorbellHubRingConfig>> Z2() {
        return k4(null).P(new df0.l() { // from class: m20.b5
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).E4();
            }
        });
    }

    public ze0.q<Response<SdCardFormatProgress>> Z3() {
        return k4(null).P(new df0.l() { // from class: m20.g3
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).B5();
            }
        });
    }

    public ze0.q<Response> Z7(final HubRingPlan hubRingPlan) {
        return k4(null).P(new df0.l() { // from class: m20.i0
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.b6(hubRingPlan, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> Z8(final boolean z11, final int i11) {
        return k4(null).P(new df0.l() { // from class: m20.b8
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.a7(z11, i11, (u20.z7) obj);
            }
        });
    }

    @Override // q20.a
    public ze0.q<Response<List<YearlyPlaybackItem>>> a(final Date date, final Date date2) {
        return k4(null).P(new df0.l() { // from class: m20.v3
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.o5(date, date2, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<ResetSupportInfo>> a2() {
        return k4(EnumCameraTransportType.LOCAL).P(new df0.l() { // from class: m20.e3
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).M3();
            }
        });
    }

    public ze0.q<Response<DoorbellRingConfig>> a3() {
        return k4(null).P(new df0.l() { // from class: m20.s3
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).F4();
            }
        });
    }

    public ze0.q<Response<SettingComposite>> a4(final CameraComponent cameraComponent) {
        return k4(null).P(new df0.l() { // from class: m20.f5
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.i5(cameraComponent, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<RingStatus>> a8(final RingStatus ringStatus) {
        return k4(null).P(new df0.l() { // from class: m20.x4
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.c6(ringStatus, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> a9(final WakeUpConfig wakeUpConfig) {
        return k4(null).P(new df0.l() { // from class: m20.q6
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.b7(wakeUpConfig, (u20.z7) obj);
            }
        });
    }

    public void b2() {
        y20.q qVar = this.f82279a;
        if (qVar != null) {
            qVar.Aa();
        }
        z20.b bVar = this.f82280b;
        if (bVar != null) {
            bVar.Aa();
        }
        x20.a aVar = this.f82281c;
        if (aVar != null) {
            aVar.Aa();
        }
        y20.w wVar = this.f82282d;
        if (wVar != null) {
            wVar.Aa();
        }
        io.reactivex.disposables.b bVar2 = this.f82286h;
        if (bVar2 != null) {
            bVar2.dispose();
        }
    }

    public ze0.q<Response<DetectionBean>> b3() {
        return k4(null).P(new df0.l() { // from class: m20.x7
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).G4();
            }
        });
    }

    public ze0.q<Response> b8(final CommonSoundConfig commonSoundConfig) {
        return k4(null).P(new df0.l() { // from class: m20.g0
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.d6(commonSoundConfig, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> b9(final WhiteLampConfig whiteLampConfig) {
        return k4(null).P(new df0.l() { // from class: m20.d2
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.c7(whiteLampConfig, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> c2(final boolean z11) {
        return k4(null).P(new df0.l() { // from class: m20.l1
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.L4(z11, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<LatestFirmwareInfo>> c3() {
        return k4(null).P(new df0.l() { // from class: m20.d4
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).H4();
            }
        });
    }

    public ze0.q<Response<ServiceList>> c4() {
        return k4(null).P(new df0.l() { // from class: m20.e5
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).D5();
            }
        });
    }

    public ze0.q<Response> c8(final CommonStatus commonStatus) {
        return k4(null).P(new df0.l() { // from class: m20.j1
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.e6(commonStatus, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> c9(final WhiteLampConfigV3 whiteLampConfigV3) {
        return k4(null).P(new df0.l() { // from class: m20.v2
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.d7(whiteLampConfigV3, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> d2() {
        return k4(null).P(new df0.l() { // from class: m20.f7
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).O3();
            }
        });
    }

    public ze0.q<Response<FirmwareUpdateStatus>> d3() {
        return k4(null).P(new df0.l() { // from class: m20.v1
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).I4();
            }
        });
    }

    public ze0.q<Response<SettingComposite>> d4(final CameraComponent cameraComponent) {
        return k4(null).P(new df0.l() { // from class: m20.j2
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.l5(cameraComponent, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> d8(final boolean z11, final Integer num) {
        return k4(null).P(new df0.l() { // from class: m20.q1
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.f6(z11, num, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<BindStatus>> d9(final Account account, final String str, final String str2, final String str3, final RecordPlanInfo recordPlanInfo) {
        return k4(null).P(new df0.l() { // from class: m20.z4
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.e7(account, str, str2, str3, recordPlanInfo, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> e2(final CloudTerraceMoveInfo cloudTerraceMoveInfo) {
        return k4(null).P(new df0.l() { // from class: m20.b3
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.M4(cloudTerraceMoveInfo, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<FloodLightCapability>> e3() {
        return k4(null).P(new df0.l() { // from class: m20.i6
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).J4();
            }
        });
    }

    public ze0.q<Response<SettingCompositeV2>> e4(final CameraComponent cameraComponent) {
        return k4(null).P(new df0.l() { // from class: m20.t7
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.m5(cameraComponent, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> e8(final boolean z11) {
        return k4(null).P(new df0.l() { // from class: m20.i3
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.g6(z11, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<BindStatus>> e9(final Account account, final String str, final String str2, final RecordPlanInfo recordPlanInfo, final LocationInfo locationInfo) {
        return k4(EnumCameraTransportType.LOCAL).P(new df0.l() { // from class: m20.k1
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.f7(account, str, str2, recordPlanInfo, locationInfo, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> f2(final String str) {
        return k4(null).P(new df0.l() { // from class: m20.g1
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.N4(str, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<FloodLightConfig>> f3() {
        return k4(null).P(new df0.l() { // from class: m20.o6
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).K4();
            }
        });
    }

    public ze0.q<Response<DetectionList>> f4(final long j11, final long j12, final int i11, final int i12) {
        return k4(null).P(new df0.l() { // from class: m20.w4
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.n5(j11, j12, i11, i12, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> f8(final InfLampType infLampType) {
        return k4(null).P(new df0.l() { // from class: m20.s2
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.h6(infLampType, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> f9(@Nullable final CameraComponent cameraComponent) {
        return k4(EnumCameraTransportType.LOCAL).P(new df0.l() { // from class: m20.s7
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.g7(cameraComponent, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<ConnectResult>> g2(final Wifi wifi) {
        return k4(EnumCameraTransportType.LOCAL).P(new df0.l() { // from class: m20.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.O4(wifi, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<FloodLightStatus>> g3() {
        return k4(null).P(new df0.l() { // from class: m20.l0
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).L4();
            }
        });
    }

    public ze0.q<Response<TamperDetectConfig>> g4() {
        return k4(null).P(new df0.l() { // from class: m20.v7
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).H5();
            }
        });
    }

    public ze0.q<Response> g8(final DetectionInfo detectionInfo) {
        return k4(null).P(new df0.l() { // from class: m20.q3
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.i6(detectionInfo, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> g9() {
        return k4(null).P(new df0.l() { // from class: m20.i7
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).sc();
            }
        });
    }

    public ze0.q<Response> h2(final List<String> list) {
        return k4(null).P(new df0.l() { // from class: m20.j4
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.P4(list, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<ImageFlip>> h3() {
        return k4(null).P(new df0.l() { // from class: m20.h1
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).M4();
            }
        });
    }

    public ze0.q<Response<TargetTrackInfo>> h4() {
        return k4(null).P(new df0.l() { // from class: m20.i5
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).I5();
            }
        });
    }

    public ze0.q<Response> h8(final ArmScheduleInfo armScheduleInfo) {
        return k4(null).P(new df0.l() { // from class: m20.e0
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.j6(armScheduleInfo, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> h9() {
        return k4(null).P(new df0.l() { // from class: m20.y
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).tc();
            }
        });
    }

    public ze0.q<Response> i2(final List<String> list) {
        return k4(null).P(new df0.l() { // from class: m20.b4
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.Q4(list, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<DetectionBean>> i3() {
        return k4(null).P(new df0.l() { // from class: m20.q
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).N4();
            }
        });
    }

    public ze0.q<Response<AccountInfo>> i4() {
        return k4(null).P(new df0.l() { // from class: m20.a5
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).J5();
            }
        });
    }

    public ze0.q<Response> i8(final boolean z11) {
        return k4(null).P(new df0.l() { // from class: m20.n1
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.k6(z11, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> i9() {
        return k4(null).P(new df0.l() { // from class: m20.h0
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).uc();
            }
        });
    }

    public ze0.q<Response> j2(final int i11) {
        return k4(null).P(new df0.l() { // from class: m20.o2
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.R4(i11, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<HomePageDeviceInfo>> j3(@Nullable final String str) {
        return k4(null).P(new df0.l() { // from class: m20.o5
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.d5(str, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<Timezone>> j4() {
        return k4(null).P(new df0.l() { // from class: m20.z3
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).K5();
            }
        });
    }

    public ze0.q<Response> j8(final String str) {
        return k4(EnumCameraTransportType.LOCAL).P(new df0.l() { // from class: m20.k6
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.l6(str, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> j9() {
        return k4(null).P(new df0.l() { // from class: m20.j7
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).vc();
            }
        });
    }

    public void k2(EnumCameraTransportType enumCameraTransportType) {
        x20.a aVar;
        if (enumCameraTransportType == null) {
            return;
        }
        int i11 = a.f82289a[enumCameraTransportType.ordinal()];
        if (i11 == 1) {
            y20.q qVar = this.f82279a;
            if (qVar != null) {
                qVar.Va(false);
            }
        } else if (i11 == 2) {
            z20.b bVar = this.f82280b;
            if (bVar != null) {
                bVar.Va(false);
            }
        } else if (i11 == 3 && (aVar = this.f82281c) != null) {
            aVar.Va(false);
        }
        m9();
    }

    public ze0.q<Response<DetectionBean>> k3() {
        return k4(null).P(new df0.l() { // from class: m20.a8
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).P4();
            }
        });
    }

    @NonNull
    public ze0.q<u20.z7> k4(EnumCameraTransportType enumCameraTransportType) {
        if (y4()) {
            qb0.a.q("TPCameraClient", "getTransport isSubDevice-getParentTransport deviceId: " + T2());
            return L3(enumCameraTransportType);
        }
        qb0.a.q("TPCameraClient", "getTransport getSelfTransport deviceId: " + T2());
        return b4(enumCameraTransportType);
    }

    public ze0.q<Response<LiveViewConfig>> k7(final CameraComponent cameraComponent) {
        return k4(null).P(new df0.l() { // from class: m20.n4
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.r5(cameraComponent, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> k8(final String str) {
        return k4(null).P(new df0.l() { // from class: m20.z0
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.m6(str, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> k9() {
        return k4(null).P(new df0.l() { // from class: m20.k2
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).wc();
            }
        });
    }

    public ze0.q<Response<StartUpdateFirmwareInfo>> l2() {
        return k4(null).P(new df0.l() { // from class: m20.y4
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).V3();
            }
        });
    }

    public ze0.q<Response<RingStatus>> l3() {
        return k4(null).P(new df0.l() { // from class: m20.h4
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).Q4();
            }
        });
    }

    public ze0.q<Response<UpnpMultiInfo>> l4() {
        return k4(null).P(new df0.l() { // from class: m20.m3
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).L5();
            }
        });
    }

    public ze0.q<Response> l8(final LensMaskInfo lensMaskInfo) {
        return k4(null).P(new df0.l() { // from class: m20.h2
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.n6(lensMaskInfo, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> l9(final String str, final boolean z11) {
        return k4(null).P(new df0.l() { // from class: m20.n
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.i7(str, z11, (u20.z7) obj);
            }
        });
    }

    public ze0.q<ResponseBody> m2() {
        return k4(EnumCameraTransportType.LOCAL).P(new df0.l() { // from class: m20.c4
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.S4((u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<DoorbellHubStatusAndPlan>> m3() {
        return k4(null).P(new df0.l() { // from class: m20.q5
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).R4();
            }
        });
    }

    public ze0.q<Response<UpnpPsk>> m4() {
        return k4(null).P(new df0.l() { // from class: m20.s0
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).M5();
            }
        });
    }

    public ze0.q<String> m7(final Account account) {
        return k4(EnumCameraTransportType.LOCAL).P(new df0.l() { // from class: m20.a0
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.s5(account, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> m8(final LensMaskInfo lensMaskInfo) {
        return k4(null).P(new df0.l() { // from class: m20.r2
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.o6(lensMaskInfo, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<PatrolInfoResponseBean>> n2(final int i11, final String str, final Long l11) {
        return k4(null).P(new df0.l() { // from class: m20.f0
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.T4(i11, str, l11, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<InfLampTypeBean>> n3() {
        return k4(null).P(new df0.l() { // from class: m20.l3
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).S4();
            }
        });
    }

    public ze0.q<Response<UsrDefAudioFiles>> n4() {
        return k4(null).P(new df0.l() { // from class: m20.o1
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).N5();
            }
        });
    }

    public ze0.q<Response> n7(final ACTION action) {
        return k4(null).P(new df0.l() { // from class: m20.d7
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.t5(action, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> n8(final String str) {
        return k4(null).P(new df0.l() { // from class: m20.l4
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.p6(str, (u20.z7) obj);
            }
        });
    }

    public void n9(@NonNull n7.b bVar, @NonNull String str, @NonNull String str2) {
        o2(new z20.g(str2, str, bVar.j(), bVar.e().getToken()));
    }

    public void o2(u20.a8 a8Var) {
        if (a8Var == null) {
            return;
        }
        if (a8Var instanceof y20.z) {
            y20.q qVar = this.f82279a;
            if (qVar == null) {
                this.f82279a = new y20.q((y20.z) a8Var);
            } else {
                qVar.rd((y20.z) a8Var);
            }
            this.f82279a.Va(true);
        } else if (a8Var instanceof z20.g) {
            z20.b bVar = this.f82280b;
            if (bVar == null) {
                this.f82280b = new z20.b((z20.g) a8Var);
            } else {
                bVar.Cc((z20.g) a8Var);
            }
            this.f82280b.Va(true);
        } else if (a8Var instanceof x20.d) {
            x20.a aVar = this.f82281c;
            if (aVar == null) {
                this.f82281c = new x20.a((x20.d) a8Var);
            } else {
                aVar.zc((x20.d) a8Var);
            }
            this.f82281c.Va(true);
        }
        m9();
    }

    public ze0.q<Response<IntrusionDetectionInfo>> o3() {
        return k4(null).P(new df0.l() { // from class: m20.q0
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).T4();
            }
        });
    }

    public ze0.q<Response<DetectionBean>> o4() {
        return k4(null).P(new df0.l() { // from class: m20.f6
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).O5();
            }
        });
    }

    public ze0.q<Response<ManualFloodOpTimer>> o7(final ACTION action) {
        return k4(null).P(new df0.l() { // from class: m20.z7
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.u5(action, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> o8(final DetectionInfo detectionInfo) {
        return k4(null).P(new df0.l() { // from class: m20.x1
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.q6(detectionInfo, (u20.z7) obj);
            }
        });
    }

    public void o9(@NonNull TPCameraDeviceContext tPCameraDeviceContext) {
        this.f82285g = tPCameraDeviceContext;
        ALCameraDevice cameraDevice = tPCameraDeviceContext.getCameraDevice();
        n7.b tcAccountContext = tPCameraDeviceContext.getTcAccountContext();
        if (cameraDevice != null) {
            qb0.a.f("TPCameraClient", "TPCameraClient updateTransport - CameraClient: " + this + ". DeviceContext: " + this.f82285g + ". " + T1(cameraDevice));
            TDPCameraDevice tdpCameraDevice = cameraDevice.getTdpCameraDevice();
            String strH = ac0.a.h(tcAccountContext.e().getCloudUserName());
            if (tdpCameraDevice == null || !strH.equalsIgnoreCase(tdpCameraDevice.getOwner())) {
                qb0.a.d("TPCameraClient", "Camera disable local transport. " + T1(cameraDevice));
                k2(EnumCameraTransportType.LOCAL);
            } else {
                qb0.a.f("TPCameraClient", "Camera enable local transport: " + T1(cameraDevice));
                if (tdpCameraDevice.getHttpPort() <= 0) {
                    tdpCameraDevice.setHttpPort(443);
                }
                o2(new y20.z(tdpCameraDevice.getIp(), tdpCameraDevice.getHttpPort(), tcAccountContext.e().getCloudUserName(), tcAccountContext.e().getPassword(), ac0.a.h(tdpCameraDevice.getDeviceId()), tcAccountContext.e().getCloudUserName() + "_" + qz.e.a(tdpCameraDevice.getMac())));
            }
            TCDeviceBean cloudCameraDevice = cameraDevice.getCloudCameraDevice();
            if (cloudCameraDevice == null || cloudCameraDevice.getAppServerUrl() == null || cameraDevice.getThingDevice() != null) {
                qb0.a.d("TPCameraClient", "Camera disable remote transport. " + T1(cameraDevice));
                k2(EnumCameraTransportType.REMOTE);
            } else {
                qb0.a.f("TPCameraClient", "Camera enable remote transport: " + T1(cameraDevice));
                o2(new z20.g(cloudCameraDevice.getAppServerUrl(), cloudCameraDevice.getDeviceId(), tcAccountContext.j(), tcAccountContext.e().getToken()));
            }
            if (cameraDevice.getThingDevice() == null || cameraDevice.getThingDevice().getThingUrl() == null) {
                qb0.a.d("TPCameraClient", "Camera disable iot remote transport. " + T1(cameraDevice));
                k2(EnumCameraTransportType.IOT_REMOTE);
                return;
            }
            qb0.a.f("TPCameraClient", "Camera enable iot remote transport: " + T1(cameraDevice));
            o2(new x20.d(cameraDevice.getDeviceId(), tPCameraDeviceContext));
        }
    }

    public ze0.q<Response> p2() {
        return k4(null).P(new df0.l() { // from class: m20.d3
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).X3();
            }
        });
    }

    public ze0.q<Response<List<Map<String, IntrusionDetectionRegion>>>> p3() {
        return k4(null).P(new df0.l() { // from class: m20.u2
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).U4();
            }
        });
    }

    public ze0.q<Response<VideoCapabilities>> p4() {
        return k4(null).P(new df0.l() { // from class: m20.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).P5();
            }
        });
    }

    public ze0.q<Response> p7(final String str, final String str2) {
        return k4(null).P(new df0.l() { // from class: m20.y0
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.v5(str, str2, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> p8(final ArmScheduleInfo armScheduleInfo) {
        return k4(null).P(new df0.l() { // from class: m20.j0
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.r6(armScheduleInfo, (u20.z7) obj);
            }
        });
    }

    public void p9(@NonNull TPCameraDeviceContext tPCameraDeviceContext) {
        ALCameraDevice cameraDevice = tPCameraDeviceContext.getCameraDevice();
        n7.b tcAccountContext = tPCameraDeviceContext.getTcAccountContext();
        if (cameraDevice == null || cameraDevice.getTdpCameraDevice() == null) {
            return;
        }
        TDPCameraDevice tdpCameraDevice = cameraDevice.getTdpCameraDevice();
        if (tdpCameraDevice.getHttpPort() <= 0) {
            tdpCameraDevice.setHttpPort(443);
        }
        o2(new y20.z(tdpCameraDevice.getIp(), tdpCameraDevice.getHttpPort(), tcAccountContext.e().getCloudUserName(), tcAccountContext.e().getPassword(), ac0.a.h(tdpCameraDevice.getDeviceId()), tcAccountContext.e().getCloudUserName() + "_" + qz.e.a(tdpCameraDevice.getMac())));
    }

    public ze0.q<Response<AESEncryptKey>> q2() {
        return k4(null).P(new df0.l() { // from class: m20.l5
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).Y3();
            }
        });
    }

    public ze0.q<Response<ImageFlip>> q3() {
        return k4(null).P(new df0.l() { // from class: m20.m0
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).V4();
            }
        });
    }

    public ze0.q<Response<VodUserId>> q4() {
        return k4(null).P(new df0.l() { // from class: m20.f4
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).Q5();
            }
        });
    }

    public void q7() {
        if (!this.f82285g.isOwner() || this.f82285g.getTcAccountContext() == null || this.f82285g.getTcAccountContext().e() == null) {
            return;
        }
        final TCAccountBean tCAccountBeanE = this.f82285g.getTcAccountContext().e();
        x20.a aVar = this.f82281c;
        if (aVar != null && aVar.X5()) {
            this.f82286h = this.f82281c.F3("empty", tCAccountBeanE.getPassword()).R0(jf0.a.c()).N0(new df0.g() { // from class: m20.p5
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f82378a.w5(tCAccountBeanE, (Response) obj);
                }
            }, new df0.g() { // from class: m20.a6
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    e8.x5((Throwable) obj);
                }
            });
            return;
        }
        z20.b bVar = this.f82280b;
        if (bVar == null || !bVar.X5()) {
            return;
        }
        z20.g gVarAc = this.f82280b.Ac();
        if (gVarAc != null) {
            gVarAc.f(tCAccountBeanE.getToken());
            gVarAc.e(this.f82285g.getTcAccountContext().j());
            this.f82280b.Cc(gVarAc);
        }
        this.f82286h = this.f82280b.F3("empty", tCAccountBeanE.getPassword()).R0(jf0.a.c()).N0(new df0.g() { // from class: m20.l6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f82351a.y5(tCAccountBeanE, (Response) obj);
            }
        }, new df0.g() { // from class: m20.w6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                e8.z5((Throwable) obj);
            }
        });
    }

    public ze0.q<Response> q8(final LocationInfo locationInfo) {
        return k4(null).P(new df0.l() { // from class: m20.h3
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.s6(locationInfo, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> q9(final String str, final String str2) {
        return k4(null).P(new df0.l() { // from class: m20.h6
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.j7(str, str2, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<AdvanceSetting>> r2(final CameraComponent cameraComponent) {
        return k4(null).P(new df0.l() { // from class: m20.m4
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.U4(cameraComponent, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<AlarmMultiInfo>> r3(final CameraComponent cameraComponent) {
        return k4(null).P(new df0.l() { // from class: m20.d8
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.e5(cameraComponent, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<WakeUpConfig>> r4() {
        return k4(null).P(new df0.l() { // from class: m20.y2
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).R5();
            }
        });
    }

    public ze0.q<Response> r7(final String str, final boolean z11) {
        return k4(null).P(new df0.l() { // from class: m20.d6
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.A5(str, z11, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> r8(final boolean z11) {
        return k4(null).P(new df0.l() { // from class: m20.k4
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.t6(z11, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<MsgAlarmConfigV2>> s2() {
        return k4(null).P(new df0.l() { // from class: m20.h5
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).a4();
            }
        });
    }

    public ze0.q<Response<LensMaskInfo>> s3() {
        return k4(null).P(new df0.l() { // from class: m20.y5
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).X4();
            }
        });
    }

    public ze0.q<Response<ImageFlip>> s4() {
        return k4(null).P(new df0.l() { // from class: m20.c7
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).S5();
            }
        });
    }

    public ze0.q<Response> s7() {
        return k4(null).P(new df0.l() { // from class: m20.e
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).Fa();
            }
        });
    }

    public ze0.q<Response> s8(final boolean z11, final int i11) {
        return k4(null).P(new df0.l() { // from class: m20.i1
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.u6(z11, i11, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<DetectionBean>> t2() {
        return k4(null).P(new df0.l() { // from class: m20.e6
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).b4();
            }
        });
    }

    public ze0.q<Response<LineCrossingDetectionInfo>> t3() {
        return k4(null).P(new df0.l() { // from class: m20.w7
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).Y4();
            }
        });
    }

    public ze0.q<Response<WhitelampCapability>> t4() {
        return k4(null).P(new df0.l() { // from class: m20.x5
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).T5();
            }
        });
    }

    public ze0.q<Response> t7(final CloudTerraceResetInfo cloudTerraceResetInfo) {
        return k4(null).P(new df0.l() { // from class: m20.m7
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.B5(cloudTerraceResetInfo, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> t8(final MicroPhoneInfo microPhoneInfo) {
        return k4(null).P(new df0.l() { // from class: m20.t0
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.v6(microPhoneInfo, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<AlarmTypeList>> u2() {
        return k4(null).P(new df0.l() { // from class: m20.n5
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).c4();
            }
        });
    }

    public ze0.q<Response<List<Map<String, LineCrossingDetectionRegion>>>> u3() {
        return k4(null).P(new df0.l() { // from class: m20.e2
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).Z4();
            }
        });
    }

    public ze0.q<Response<WhiteLampStatus>> u4() {
        return k4(null).P(new df0.l() { // from class: m20.k7
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).U5();
            }
        });
    }

    public ze0.q<Response> u7() {
        return k4(null).P(new df0.l() { // from class: m20.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).Ha();
            }
        });
    }

    public ze0.q<Response> u8(final MsgPushInfo msgPushInfo) {
        return k4(null).P(new df0.l() { // from class: m20.r0
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.w6(msgPushInfo, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<AlarmInfo>> v2() {
        return k4(null).P(new df0.l() { // from class: m20.w5
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).d4();
            }
        });
    }

    public y20.q v3() {
        return this.f82279a;
    }

    public ze0.q<Response> v4(final int i11) {
        return k4(null).P(new df0.l() { // from class: m20.n2
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.p5(i11, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> v7() {
        return k4(null).P(new df0.l() { // from class: m20.f2
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).Ia();
            }
        });
    }

    public ze0.q<Response> v8(final ArrayList<PushEventItem> arrayList) {
        return k4(null).P(new df0.l() { // from class: m20.n6
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.x6(arrayList, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<AlarmEventTypeInfo>> w2() {
        return k4(null).P(new df0.l() { // from class: m20.r1
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).e4();
            }
        });
    }

    public ze0.q<Response<VideoQuality>> w3() {
        return k4(null).P(new df0.l() { // from class: m20.g7
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).a5();
            }
        });
    }

    public ze0.q<Response> w4(final AbsoluteMoveInfo absoluteMoveInfo) {
        return k4(null).P(new df0.l() { // from class: m20.d1
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.q5(absoluteMoveInfo, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response> w7() {
        return k4(EnumCameraTransportType.LOCAL).P(new df0.l() { // from class: m20.w2
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).Ja();
            }
        });
    }

    public ze0.q<Response> w8(final MsgPushPlanInfo msgPushPlanInfo) {
        return k4(null).P(new df0.l() { // from class: m20.z6
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.y6(msgPushPlanInfo, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<AlarmPlanInfo>> x2() {
        return k4(null).P(new df0.l() { // from class: m20.d5
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).f4();
            }
        });
    }

    public ze0.q<Response<DetectionBean>> x3() {
        return k4(null).P(new df0.l() { // from class: m20.m6
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).b5();
            }
        });
    }

    public boolean x4() {
        if (y4()) {
            e8 e8Var = this.f82283e;
            return e8Var != null && e8Var.x4();
        }
        y20.q qVar = this.f82279a;
        return qVar != null && qVar.X5();
    }

    public ze0.q<Response<WhiteLampStatus>> x7() {
        return k4(null).P(new df0.l() { // from class: m20.e1
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).Ka();
            }
        });
    }

    public ze0.q<Response> x8(final NightMode nightMode) {
        return k4(null).P(new df0.l() { // from class: m20.x6
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.z6(nightMode, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<AllDetectionsSetting>> y2(final CameraComponent cameraComponent) {
        return k4(null).P(new df0.l() { // from class: m20.p0
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.W4(cameraComponent, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<MotionDetectionInfo>> y3() {
        return k4(null).P(new df0.l() { // from class: m20.t1
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).c5();
            }
        });
    }

    public boolean y4() {
        TPCameraDeviceContext tPCameraDeviceContext = this.f82285g;
        return (tPCameraDeviceContext == null || tPCameraDeviceContext.getIoTDevice() == null || !this.f82285g.getIoTDevice().isSubDevice()) ? false : true;
    }

    public ze0.q<Response> y8(final NightVisionMode nightVisionMode) {
        return k4(null).P(new df0.l() { // from class: m20.a3
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.A6(nightVisionMode, (u20.z7) obj);
            }
        });
    }

    public ze0.q<Response<CommonStatus>> z2() {
        return k4(null).P(new df0.l() { // from class: m20.o0
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).h4();
            }
        });
    }

    public ze0.q<Response<MotorAngleRange>> z3() {
        return k4(null).P(new df0.l() { // from class: m20.g4
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).d5();
            }
        });
    }

    public ze0.q<Response<WifiList>> z7() {
        return k4(EnumCameraTransportType.LOCAL).P(new df0.l() { // from class: m20.n0
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((u20.z7) obj).La();
            }
        });
    }

    public ze0.q<Response> z8(final boolean z11, final boolean z12, final String str, final boolean z13) {
        return k4(null).P(new df0.l() { // from class: m20.l2
            @Override // df0.l
            public final Object apply(Object obj) {
                return e8.B6(z11, z12, str, z13, (u20.z7) obj);
            }
        });
    }

    public e8(@NonNull TPCameraDeviceContext tPCameraDeviceContext) {
        qb0.a.g("CameraClientDifferent", new Throwable("TPCameraClient#init throwable tot see stacktrace"), "TPCameraClient#init constructor context. deviceId: " + tPCameraDeviceContext.getDeviceId(), new Object[0]);
        o9(tPCameraDeviceContext);
        this.f82285g = tPCameraDeviceContext;
        this.f82287i = new s20.e0(this);
        this.f82288j = new r20.g0(this);
    }
}

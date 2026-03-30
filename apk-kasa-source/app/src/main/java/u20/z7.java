package u20;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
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
import com.tplink.libtapocameranetwork.model.ClockStatus;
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
import com.tplink.libtapocameranetwork.model.DstInfo;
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
import com.tplink.libtapocameranetwork.model.Method;
import com.tplink.libtapocameranetwork.model.MicroPhoneInfo;
import com.tplink.libtapocameranetwork.model.Model;
import com.tplink.libtapocameranetwork.model.Module;
import com.tplink.libtapocameranetwork.model.MotionDetectConfig;
import com.tplink.libtapocameranetwork.model.MotionDetectRegion;
import com.tplink.libtapocameranetwork.model.MotionDetectionInfo;
import com.tplink.libtapocameranetwork.model.MotorAngleRange;
import com.tplink.libtapocameranetwork.model.MsgAlarmConfigV2;
import com.tplink.libtapocameranetwork.model.MsgPushEvent;
import com.tplink.libtapocameranetwork.model.MsgPushInfo;
import com.tplink.libtapocameranetwork.model.MsgPushPlanInfo;
import com.tplink.libtapocameranetwork.model.MultipleRequest;
import com.tplink.libtapocameranetwork.model.MultipleResponse;
import com.tplink.libtapocameranetwork.model.NetworkConnectInfo;
import com.tplink.libtapocameranetwork.model.NightMode;
import com.tplink.libtapocameranetwork.model.NightVisionCapability;
import com.tplink.libtapocameranetwork.model.NightVisionMode;
import com.tplink.libtapocameranetwork.model.OsdConfig;
import com.tplink.libtapocameranetwork.model.P2PSharePwd;
import com.tplink.libtapocameranetwork.model.PanoramaInfo;
import com.tplink.libtapocameranetwork.model.PatrolInfoContent;
import com.tplink.libtapocameranetwork.model.PatrolInfoResponseBean;
import com.tplink.libtapocameranetwork.model.PatrolScheduleBean;
import com.tplink.libtapocameranetwork.model.PirDetCapability;
import com.tplink.libtapocameranetwork.model.PirDetectionConfig;
import com.tplink.libtapocameranetwork.model.PushEventItem;
import com.tplink.libtapocameranetwork.model.QuickRespItem;
import com.tplink.libtapocameranetwork.model.QuickResponseConfig;
import com.tplink.libtapocameranetwork.model.RebootInfo;
import com.tplink.libtapocameranetwork.model.RecordPlanInfo;
import com.tplink.libtapocameranetwork.model.Request;
import com.tplink.libtapocameranetwork.model.ResetSupportInfo;
import com.tplink.libtapocameranetwork.model.ResolutionType;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.RingStatus;
import com.tplink.libtapocameranetwork.model.RingUpdateStatus;
import com.tplink.libtapocameranetwork.model.SdCardFormatProgress;
import com.tplink.libtapocameranetwork.model.Section;
import com.tplink.libtapocameranetwork.model.ServiceList;
import com.tplink.libtapocameranetwork.model.SetMsgAlarmInfo;
import com.tplink.libtapocameranetwork.model.SettingComposite;
import com.tplink.libtapocameranetwork.model.SettingCompositeV2;
import com.tplink.libtapocameranetwork.model.SpeakerInfo;
import com.tplink.libtapocameranetwork.model.StartUpdateFirmwareInfo;
import com.tplink.libtapocameranetwork.model.Switch;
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
import com.tplink.libtapocameranetwork.model.Wrappers;
import com.tplink.libtapocameranetwork.model.YearlyPlaybackItem;
import com.tplink.libtapocameranetwork.model.camerahub.EmptyMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: AbstractTransport.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class z7 implements q20.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f90460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    protected final h8 f90461b = new h8();

    /* JADX INFO: compiled from: AbstractTransport.java */
    class b implements df0.l<Response<Wrappers>, Response<UpnpPsk>> {
        b() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Response<UpnpPsk> apply(@NonNull Response<Wrappers> response) throws Exception {
            if (response.getResult() == null || response.getResult().getWrapperList().size() <= 0 || response.getResult().getWrapperList().get(0).getData() == null) {
                return null;
            }
            return new Response<>(response.getErrorCode(), response.getMethod(), (UpnpPsk) xc0.b.b(response.getResult().getWrapperList().get(0).getData().toString(), UpnpPsk.class));
        }
    }

    /* JADX INFO: compiled from: AbstractTransport.java */
    class c implements df0.l<Response<Wrappers>, Response<InfLampTypeBean>> {
        c() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Response<InfLampTypeBean> apply(Response<Wrappers> response) throws Exception {
            return (response.getResult() == null || response.getResult().getWrapperList().size() <= 0 || response.getResult().getWrapperList().get(0).getData() == null) ? response.repack(null) : response.repack((InfLampTypeBean) xc0.b.b(response.getResult().getWrapperList().get(0).getData().toString(), InfLampTypeBean.class));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response A6(Response response) throws Exception {
        return response.repack(AdvanceSetting.INSTANCE.fromMultipleResponse((MultipleResponse) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response A7(Response response) throws Exception {
        return response.repack(LineCrossingDetectionRegion.INSTANCE.fromResponse2((Response<Wrappers>) response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response A8(Response response) throws Exception {
        return (response.getResult() == null || ((Wrappers) response.getResult()).getWrapperList().size() <= 0 || ((Wrappers) response.getResult()).getWrapperList().get(0).getData() == null) ? new Response(response.getErrorCode(), response.getMethod(), new ManualFloodOpTimer(0)) : new Response(response.getErrorCode(), response.getMethod(), (ManualFloodOpTimer) xc0.b.b(((Wrappers) response.getResult()).getWrapperList().get(0).getData().toString(), ManualFloodOpTimer.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response A9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response B6(Response response) throws Exception {
        return response.repack(MsgAlarmConfigV2.INSTANCE.fromResponse((Response<Wrappers>) response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response B7(Response response) throws Exception {
        return response.repack((VideoQuality) Model.typeCastJson((Wrappers) response.getResult(), VideoQuality.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response B8(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response B9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response C6(Response response) throws Exception {
        return response.repack((DetectionBean) Model.typeCast((Wrappers) response.getResult(), DetectionBean.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response C7(Response response) throws Exception {
        return response.repack((DetectionBean) Model.typeCast((Wrappers) response.getResult(), DetectionBean.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response C8(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response C9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response D6(Response response) throws Exception {
        return response.repack((AlarmTypeList) Model.typeCast((Wrappers) response.getResult(), AlarmTypeList.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response D7(Response response) throws Exception {
        return response.repack(new MotionDetectionInfo((Wrappers) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response D8(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response D9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response E6(Response response) throws Exception {
        return response.repack(AlarmInfo.INSTANCE.fromResponse((Response<Wrappers>) response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response E7(Response response) throws Exception {
        return response.repack(MotorAngleRange.INSTANCE.fromResponse((Response<Wrappers>) response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response E8(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response E9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response F6(Response response) throws Exception {
        return response.repack((AlarmEventTypeInfo) Model.typeCast((Wrappers) response.getResult(), AlarmEventTypeInfo.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response F7(Response response) throws Exception {
        return response.repack((MsgPushInfo) Model.typeCast((Wrappers) response.getResult(), MsgPushInfo.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response F8(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response F9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response G6(Response response) throws Exception {
        return response.repack((AlarmPlanInfo) Model.typeCast((Wrappers) response.getResult(), AlarmPlanInfo.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response G7(Response response) throws Exception {
        return response.repack(MsgPushEvent.INSTANCE.fromResponse((Response<Wrappers>) response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response G8(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response G9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response H6(Response response) throws Exception {
        return response.repack(AllDetectionsSetting.INSTANCE.fromMultipleResponse((MultipleResponse) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response H7(Response response) throws Exception {
        return response.repack((MsgPushPlanInfo) Model.typeCast((Wrappers) response.getResult(), MsgPushPlanInfo.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response H8(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response H9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response I6(Response response) throws Exception {
        return response.repack((CommonStatus) Model.typeCast((Wrappers) response.getResult(), CommonStatus.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response I7(Response response) throws Exception {
        return response.repack(NetworkConnectInfo.INSTANCE.fromMultipleResponse((MultipleResponse) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response I8(Response response) throws Exception {
        return response.repack((WhiteLampStatus) Model.typeCastJson((Wrappers) response.getResult(), WhiteLampStatus.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response I9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response J6(Response response) throws Exception {
        return response.repack((AntiTheftStatus) Model.typeCastFromWrappers((Wrappers) response.getResult(), AntiTheftStatus.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response J7(Response response) throws Exception {
        return response.repack((NightVisionCapability) Model.typeCast((Wrappers) response.getResult(), NightVisionCapability.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response J8(Response response) throws Exception {
        WifiList wifiList = (WifiList) Model.typeCast((Wrappers) response.getResult(), WifiList.class);
        if (wifiList == null) {
            wifiList = new WifiList(false, Collections.emptyList());
        }
        return response.repack(wifiList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response K6(Response response) throws Exception {
        return response.repack(AudioAlgoInfo.INSTANCE.fromResponse((Response<Wrappers>) response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response K7(Response response) throws Exception {
        return response.repack((ImageFlip) Model.typeCastJson((Wrappers) response.getResult(), ImageFlip.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response K8(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response L6(Response response) throws Exception {
        return response.repack(AudioInfo.INSTANCE.fromResponse((Response<Wrappers>) response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response L7(Response response) throws Exception {
        return response.repack(OsdConfig.INSTANCE.fromResponse((Response<Wrappers>) response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response L8(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response L9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response M6(Response response) throws Exception {
        return response.repack((AutoUpdateInfo) Model.typeCast((Wrappers) response.getResult(), AutoUpdateInfo.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response M7(Response response) throws Exception {
        return response.repack(Model.getP2PSharePasswordFromWrapper((Wrappers) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response M8(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response M9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response N6(Response response) throws Exception {
        return response.repack((DetectionBean) Model.typeCast((Wrappers) response.getResult(), DetectionBean.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response N7(Response response) throws Exception {
        return response.repack((DetectionBean) Model.typeCast((Wrappers) response.getResult(), DetectionBean.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response N8(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response N9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response O6(Response response) throws Exception {
        return response.repack(CalibratedParam.INSTANCE.fromResponse((Response<Wrappers>) response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response O7(Response response) throws Exception {
        return response.repack(PanoramaInfo.INSTANCE.fromResponse((Response<Wrappers>) response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response O8(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response O9(Response response) throws Exception {
        PatrolInfoContent patrolInfoContent = (PatrolInfoContent) xc0.b.b(xc0.b.g(response), PatrolInfoContent.class);
        if (patrolInfoContent.getResult() != null && patrolInfoContent.getResult().getWrapperList() != null) {
            if (patrolInfoContent.getResult().getWrapperList().get(0) != null) {
                AllPatrolInfo data = patrolInfoContent.getResult().getWrapperList().get(0).getData();
                List<String> index = data.getIndex();
                List<String> id2 = data.getId();
                List<String> enabled = data.getEnabled();
                List<String> name = data.getName();
                List<String> wait_time = data.getWait_time();
                ArrayList arrayList = new ArrayList();
                int size = index != null ? index.size() : 0;
                for (int i11 = 0; i11 < size; i11++) {
                    String str = index.get(i11);
                    String str2 = "";
                    String str3 = id2 != null ? id2.get(i11) : "";
                    String str4 = enabled != null ? enabled.get(i11) : "";
                    String str5 = name != null ? name.get(i11) : "";
                    if (wait_time != null) {
                        str2 = wait_time.get(i11);
                    }
                    arrayList.add(new MarkPointInfo(str, str3, str4, str5, str2));
                }
                return response.repack(arrayList);
            }
        }
        return response.repack(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response P6(Response response) throws Exception {
        return response.repack(FieldOfViewInfo.INSTANCE.fromResponse((Response<Wrappers>) response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response P7(Response response) throws Exception {
        PatrolInfoContent patrolInfoContent = (PatrolInfoContent) xc0.b.b(xc0.b.g(response), PatrolInfoContent.class);
        if (patrolInfoContent.getResult() != null && patrolInfoContent.getResult().getWrapperList() != null) {
            if (patrolInfoContent.getResult().getWrapperList().get(0) != null) {
                AllPatrolInfo data = patrolInfoContent.getResult().getWrapperList().get(0).getData();
                List<String> index = data.getIndex();
                List<String> id2 = data.getId();
                List<String> enabled = data.getEnabled();
                List<String> name = data.getName();
                List<String> wait_time = data.getWait_time();
                ArrayList arrayList = new ArrayList();
                int size = index != null ? index.size() : 0;
                for (int i11 = 0; i11 < size; i11++) {
                    String str = index.get(i11);
                    String str2 = "";
                    String str3 = id2 != null ? id2.get(i11) : "";
                    String str4 = enabled != null ? enabled.get(i11) : "";
                    String str5 = name != null ? name.get(i11) : "";
                    if (wait_time != null) {
                        str2 = wait_time.get(i11);
                    }
                    arrayList.add(new MarkPointInfo(str, str3, str4, str5, str2));
                }
                return response.repack(arrayList);
            }
        }
        return response.repack(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response P8(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response P9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response Q6(List list) throws Exception {
        Iterator it = list.iterator();
        ClockStatus clockStatus = null;
        Timezone timezone = null;
        DstInfo dstInfo = null;
        while (it.hasNext()) {
            Response response = (Response) it.next();
            if (Method.GET_CLOCK_STATUS.getValue().equals(response.getMethod())) {
                clockStatus = (ClockStatus) Model.typeCast((Wrappers) response.getResult(), ClockStatus.class);
            } else if (Method.GET_TIMEZONE.getValue().equals(response.getMethod())) {
                timezone = (Timezone) Model.typeCast((Wrappers) response.getResult(), Timezone.class);
            } else if (Method.GET_DST_RULE.getValue().equals(response.getMethod())) {
                dstInfo = (DstInfo) Model.typeCast((Wrappers) response.getResult(), DstInfo.class);
            }
        }
        return new Response(0, Method.GET_CLOCK_STATUS.getValue(), new ClockTimezoneDstStatus(clockStatus, timezone, dstInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response Q7(Response response) throws Exception {
        return response.repack((PatrolScheduleBean) Model.typeCastFromWrappers((Wrappers) response.getResult(), PatrolScheduleBean.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response Q8(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response Q9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response R6(List list) throws Exception {
        Iterator it = list.iterator();
        ClockStatus clockStatus = null;
        Timezone timezone = null;
        while (it.hasNext()) {
            Response response = (Response) it.next();
            if (Method.GET_CLOCK_STATUS.getValue().equals(response.getMethod())) {
                clockStatus = (ClockStatus) Model.typeCast((Wrappers) response.getResult(), ClockStatus.class);
            } else if (Method.GET_TIMEZONE.getValue().equals(response.getMethod())) {
                timezone = (Timezone) Model.typeCast((Wrappers) response.getResult(), Timezone.class);
            }
        }
        return new Response(0, Method.GET_CLOCK_STATUS.getValue(), new ClockTimezoneInfo(clockStatus, timezone));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response R7(Response response) throws Exception {
        return (response.getResult() == null || ((Wrappers) response.getResult()).getWrapperList().size() <= 0 || ((Wrappers) response.getResult()).getWrapperList().get(0).getData() == null) ? response.repack(Boolean.FALSE) : response.repack(Boolean.valueOf(((Wrappers) response.getResult()).getWrapperList().get(0).getData().toString().contains(Switch.ON.getValue())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response R8(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response R9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response S6(Response response) throws Exception {
        return response.repack((MarkedPositionListInfo) Model.typeCast((Wrappers) response.getResult(), MarkedPositionListInfo.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response S7(Response response) throws Exception {
        return response.repack((DetectionBean) Model.typeCast((Wrappers) response.getResult(), DetectionBean.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response S8(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response S9(Response response) throws Exception {
        return response.repack(EmptyMap.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response T6(Response response) throws Exception {
        return response.repack((CameraComponent) Model.typeCast((Wrappers) response.getResult(), CameraComponent.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response T7(Response response) throws Exception {
        return response.repack(PirDetCapability.INSTANCE.fromResponse((Response<Wrappers>) response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response T8(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response T9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response U6(Response response) throws Exception {
        return response.repack((ConnectStatus) Model.typeCast((Wrappers) response.getResult(), ConnectStatus.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response U7(Response response) throws Exception {
        return response.repack(PirDetectionConfig.INSTANCE.fromResponse((Response<Wrappers>) response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response U8(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response U9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response V6(Response response) throws Exception {
        return response.repack(CoverConfigInfo.INSTANCE.fromMultipleResponse((MultipleResponse) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response V7(Response response) throws Exception {
        return response.repack((DetectionBean) Model.typeCastJson((Wrappers) response.getResult(), DetectionBean.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response V8(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response V9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response W6(Response response) throws Exception {
        return response.repack(Model.extractMapList((List) Model.typeCast((Wrappers) response.getResult(), Module.PLAYBACK, Section.PLAYBACK_DAILY)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response W7(Response response) throws Exception {
        return response.repack(Model.extractMapList((List) Model.typeCast((Wrappers) response.getResult(), Module.QUICK_RESP, Section.QUICK_RESP_AUDIO)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response W8(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response W9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response X6(Response response) throws Exception {
        return response.repack(new DailyPlaybackList((Wrappers) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response X7(Response response) throws Exception {
        return response.repack(QuickResponseConfig.INSTANCE.fromMultipleResponse((MultipleResponse) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response X8(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response X9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response Y5(Response response) throws Exception {
        return response.repack(Model.getMarkPositionConfirmInfoFromWrapper((Wrappers) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response Y6(Response response) throws Exception {
        return response.repack((Light) Model.typeCast((Wrappers) response.getResult(), Light.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response Y7(Response response) throws Exception {
        return response.repack((RebootInfo) Model.typeCast((Wrappers) response.getResult(), RebootInfo.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response Y8(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response Y9(Response response) throws Exception {
        return response.repack((RingStatus) Model.typeCastFromWrappers((Wrappers) response.getResult(), RingStatus.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response Z5(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response Z6(Response response) throws Exception {
        return response.repack(DetectionSetting.INSTANCE.fromMultipleResponse((MultipleResponse) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response Z7(Response response) throws Exception {
        return response.repack((RecordPlanInfo) Model.typeCast((Wrappers) response.getResult(), RecordPlanInfo.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response Z8(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response Z9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response a6(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response a7(Response response) throws Exception {
        return response.repack(new CameraInfo((Wrappers) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response a8(Response response) throws Exception {
        return response.repack((RingStatus) Model.typeCastFromWrappers((Wrappers) response.getResult(), RingStatus.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response a9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response aa(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response b6(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response b7(Response response) throws Exception {
        return response.repack((SystemInfo) Model.typeCast((Wrappers) response.getResult(), SystemInfo.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response b8(Response response) throws Exception {
        return response.repack(SettingComposite.INSTANCE.fromMultipleResponse((MultipleResponse) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response b9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response ba(Response response) throws Exception {
        return response.repack(EmptyMap.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response c6(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response c7(Response response) throws Exception {
        return response.repack(Model.getDiagnoseStateFromWrapper((Wrappers) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response c8(Response response) throws Exception {
        return response.repack(Model.getSdCardFormatProgressFromWrapper((Wrappers) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response c9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response ca(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response d6(Response response) throws Exception {
        return (response.getResult() == null || ((Wrappers) response.getResult()).getWrapperList().size() <= 0 || ((Wrappers) response.getResult()).getWrapperList().get(0).getData() == null) ? response.repack(null) : response.repack((PatrolInfoResponseBean) xc0.b.b(((Wrappers) response.getResult()).getWrapperList().get(0).getData().toString(), PatrolInfoResponseBean.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response d7(Response response) throws Exception {
        return response.repack((DnSwitchCapability) Model.typeCast((Wrappers) response.getResult(), DnSwitchCapability.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response d8(Response response) throws Exception {
        return response.repack(SettingComposite.INSTANCE.fromMultipleResponse((MultipleResponse) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response d9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response da(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response e7(Response response) throws Exception {
        return response.repack((DnSwitchModeConfig) Model.typeCast((Wrappers) response.getResult(), DnSwitchModeConfig.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response e8(Response response) throws Exception {
        return response.repack((ServiceList) Model.typeCast((Wrappers) response.getResult(), ServiceList.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response e9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response ea(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response f6(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response f7(Response response) throws Exception {
        return response.repack(DoorbellHubRingConfig.INSTANCE.fromMultipleResponse((MultipleResponse) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response f8(Response response) throws Exception {
        return response.repack(SettingComposite.INSTANCE.fromMultipleResponse((MultipleResponse) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response f9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response fa(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response g6(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response g7(Response response) throws Exception {
        return response.repack(DoorbellRingConfig.INSTANCE.fromMultipleResponse((MultipleResponse) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response g8(Response response) throws Exception {
        return response.repack(SettingCompositeV2.INSTANCE.fromMultipleResponse((MultipleResponse) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response g9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response ga(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response h6(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response h7(Response response) throws Exception {
        return response.repack((DetectionBean) Model.typeCast((Wrappers) response.getResult(), DetectionBean.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response h8(Response response) throws Exception {
        return response.repack(new DetectionList((Wrappers) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response h9(Response response) throws Exception {
        return response.repack(EmptyMap.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response ha(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response i6(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response i7(Response response) throws Exception {
        return response.repack((LatestFirmwareInfo) Model.typeCast((Wrappers) response.getResult(), LatestFirmwareInfo.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response i8(Response response) throws Exception {
        return response.repack((TamperDetectConfig) Model.typeCast((Wrappers) response.getResult(), TamperDetectConfig.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response i9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response ia(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response j6(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean j7(Response response) throws Exception {
        return response.getResult() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response j8(Response response) throws Exception {
        return response.repack((TargetTrackInfo) Model.typeCast((Wrappers) response.getResult(), TargetTrackInfo.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response j9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response ja(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response k6(Response response) throws Exception {
        return response.repack(new MotionDetectionInfo((Wrappers) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response k7(Response response) throws Exception {
        return response.repack((FirmwareUpdateStatus) Model.typeCast((Wrappers) response.getResult(), FirmwareUpdateStatus.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response k8(Response response) throws Exception {
        return response.repack((AccountInfo) Model.typeCast((Wrappers) response.getResult(), AccountInfo.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response k9(Response response) throws Exception {
        return response.repack((RingStatus) Model.typeCastFromWrappers((Wrappers) response.getResult(), RingStatus.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response ka(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response l6(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response l7(Response response) throws Exception {
        return response.repack(FloodLightCapability.INSTANCE.fromResponse((Response<Wrappers>) response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response l8(Response response) throws Exception {
        return response.repack((Timezone) Model.typeCast((Wrappers) response.getResult(), Timezone.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response l9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response la(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response m6(Response response) throws Exception {
        return response.repack((DetectEventState) Model.typeCast((Wrappers) response.getResult(), DetectEventState.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response m7(Response response) throws Exception {
        return response.repack(FloodLightConfig.INSTANCE.fromResponse((Response<Wrappers>) response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response m8(Response response) throws Exception {
        return response.repack(UpnpMultiInfo.INSTANCE.fromMultipleResponse((MultipleResponse) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response m9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response ma(Response response) throws Exception {
        return response.repack((BindStatus) Model.typeCast((Wrappers) response.getResult(), BindStatus.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response n6(Response response) throws Exception {
        return response.repack(Model.getResetSupportInfoFromWrapper((Wrappers) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response n7(Response response) throws Exception {
        return response.repack(FloodLightStatus.INSTANCE.fromResponse((Response<Wrappers>) response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response n8(Response response) throws Exception {
        return response.repack(UsrDefAudioFiles.INSTANCE.fromResponse((Response<Wrappers>) response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response n9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response na(Response response) throws Exception {
        return response.repack((BindStatus) Model.typeCast((Wrappers) response.getResult(), BindStatus.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response o6(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response o7(Response response) throws Exception {
        return response.repack((ImageFlip) Model.typeCastJson((Wrappers) response.getResult(), ImageFlip.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response o8(Response response) throws Exception {
        return response.repack((DetectionBean) Model.typeCast((Wrappers) response.getResult(), DetectionBean.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response o9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response oa(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response p6(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response p7(Response response) throws Exception {
        return response.repack((DetectionBean) Model.typeCast((Wrappers) response.getResult(), DetectionBean.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response p8(Response response) throws Exception {
        return response.repack(new VideoCapabilities((Wrappers) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response p9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response pa(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response q6(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response q7(Response response) throws Exception {
        return response.repack(HomePageDeviceInfo.INSTANCE.fromMultipleResponse((MultipleResponse) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response q8(Response response) throws Exception {
        return response.repack(Model.getVodUserIdFromWrapper((Wrappers) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response q9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response qa(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response r6(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response r7(Response response) throws Exception {
        return response.repack((DetectionBean) Model.typeCast((Wrappers) response.getResult(), DetectionBean.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response r8(Response response) throws Exception {
        return response.repack((WakeUpConfig) Model.typeCast((Wrappers) response.getResult(), WakeUpConfig.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response r9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response ra(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response s6(Response response) throws Exception {
        return response.repack((ConnectResult) Model.typeCast((Wrappers) response.getResult(), ConnectResult.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response s7(Response response) throws Exception {
        return response.repack((RingStatus) Model.typeCastFromWrappers((Wrappers) response.getResult(), RingStatus.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response s8(Response response) throws Exception {
        return response.repack((ImageFlip) Model.typeCastJson((Wrappers) response.getResult(), ImageFlip.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response s9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response sa(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response t6(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response t7(Response response) throws Exception {
        return response.repack(DoorbellHubStatusAndPlan.INSTANCE.fromMultipleResponse((MultipleResponse) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response t8(Response response) throws Exception {
        return response.repack((WhitelampCapability) Model.typeCast((Wrappers) response.getResult(), WhitelampCapability.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response t9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response ta(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response u6(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response u7(Response response) throws Exception {
        return response.repack(new IntrusionDetectionInfo((Wrappers) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response u8(Response response) throws Exception {
        return response.repack((WhiteLampStatus) Model.typeCastJson((Wrappers) response.getResult(), WhiteLampStatus.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response u9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response ua(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response v6(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response v7(Response response) throws Exception {
        return response.repack(IntrusionDetectionRegion.INSTANCE.fromResponse2((Response<Wrappers>) response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response v8(Response response) throws Exception {
        return response.repack(Model.extractMapList((List) Model.typeCast((Wrappers) response.getResult(), Module.PLAYBACK, Section.PLAYBACK_MONTHLY)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response v9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response va(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response w6(Response response) throws Exception {
        return response.repack(Model.getStartFirmUpdateInfoFromWrapper((Wrappers) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response w7(Response response) throws Exception {
        return response.repack((ImageFlip) Model.typeCastJson((Wrappers) response.getResult(), ImageFlip.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response w8(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response w9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response x6(Response response) throws Exception {
        return (response.getResult() == null || ((Wrappers) response.getResult()).getWrapperList().size() <= 0 || ((Wrappers) response.getResult()).getWrapperList().get(0).getData() == null) ? response.repack(null) : response.repack((PatrolInfoResponseBean) xc0.b.b(((Wrappers) response.getResult()).getWrapperList().get(0).getData().toString(), PatrolInfoResponseBean.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response x7(Response response) throws Exception {
        return response.repack(AlarmMultiInfo.INSTANCE.fromMultipleResponse((MultipleResponse) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response x8(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response x9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response y6(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response y7(Response response) throws Exception {
        return response.repack((LensMaskInfo) Model.typeCast((Wrappers) response.getResult(), LensMaskInfo.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response y8(Response response) throws Exception {
        return response.repack(LiveViewConfig.INSTANCE.fromMultipleResponse((MultipleResponse) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response y9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response z6(Response response) throws Exception {
        return response.repack(Model.getAESEncryptKeyFromWrapper((Wrappers) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response z7(Response response) throws Exception {
        return response.repack(new LineCrossingDetectionInfo((Wrappers) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response z8(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response z9(Response response) throws Exception {
        return response.repack((Wrappers) response.getResult());
    }

    public ze0.q<Response> A3(List<CoverConfigRegion> list) {
        return Ca(this.f90461b.n(list)).W0(1L).i0(new df0.l() { // from class: u20.y0
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.Z5((Response) obj);
            }
        });
    }

    public ze0.q<Response<SystemInfo>> A4() {
        return Ca(this.f90461b.q0()).W0(1L).i0(new df0.l() { // from class: u20.q1
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.b7((Response) obj);
            }
        });
    }

    public ze0.q<Response<SettingComposite>> A5() {
        return Da(this.f90461b.s1()).i0(new df0.l() { // from class: u20.d5
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.b8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Ab(String str) {
        return Ca(this.f90461b.R2(str)).W0(1L).i0(new df0.l() { // from class: u20.k4
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.x9((Response) obj);
            }
        });
    }

    public ze0.q<Response> B3(Map<String, List<IntrusionDetectionRegion>> map) {
        return Ca(this.f90461b.o(map)).W0(1L).i0(new df0.l() { // from class: u20.n3
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.a6((Response) obj);
            }
        });
    }

    public ze0.q<Response<DiagnoseStatus>> B4() {
        return Ca(this.f90461b.w()).W0(1L).i0(new df0.l() { // from class: u20.c1
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.c7((Response) obj);
            }
        });
    }

    public ze0.q<Response<SdCardFormatProgress>> B5() {
        return Ca(this.f90461b.t1()).W0(1L).i0(new df0.l() { // from class: u20.i0
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.c8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Ba(String str, boolean z11) {
        return Ca(this.f90461b.X1(str, z11)).W0(1L).i0(new df0.l() { // from class: u20.e0
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.C8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Bb(DetectionInfo detectionInfo) {
        return Ca(this.f90461b.S2(detectionInfo)).W0(1L).i0(new df0.l() { // from class: u20.p2
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.y9((Response) obj);
            }
        });
    }

    public ze0.q<Response> C3(Map<String, List<LineCrossingDetectionRegion>> map) {
        return Ca(this.f90461b.p(map)).W0(1L).i0(new df0.l() { // from class: u20.h0
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.b6((Response) obj);
            }
        });
    }

    public ze0.q<Response<DnSwitchCapability>> C4() {
        return Ca(this.f90461b.r0()).W0(1L).i0(new df0.l() { // from class: u20.c2
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.d7((Response) obj);
            }
        });
    }

    public ze0.q<Response<SettingComposite>> C5(CameraComponent cameraComponent) {
        return Da(this.f90461b.u1(cameraComponent)).i0(new df0.l() { // from class: u20.i5
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.d8((Response) obj);
            }
        });
    }

    public abstract ze0.q<Response<Wrappers>> Ca(Request<MultipleRequest> request);

    public ze0.q<Response> Cb(ArmScheduleInfo armScheduleInfo) {
        return Ca(this.f90461b.T2(armScheduleInfo)).W0(1L).i0(new df0.l() { // from class: u20.b7
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.z9((Response) obj);
            }
        });
    }

    public ze0.q<Response> D3(List<MotionDetectRegion> list) {
        return Ca(this.f90461b.q(list)).W0(1L).i0(new df0.l() { // from class: u20.l3
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.c6((Response) obj);
            }
        });
    }

    public ze0.q<Response<DnSwitchModeConfig>> D4() {
        return Ca(this.f90461b.s0()).W0(1L).i0(new df0.l() { // from class: u20.j2
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.e7((Response) obj);
            }
        });
    }

    public ze0.q<Response<ServiceList>> D5() {
        return Ca(this.f90461b.v1()).W0(1L).i0(new df0.l() { // from class: u20.g6
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.e8((Response) obj);
            }
        });
    }

    public abstract ze0.q<Response<MultipleResponse>> Da(Request<MultipleRequest> request);

    public ze0.q<Response> Db(LocationInfo locationInfo) {
        return Ca(this.f90461b.U2(locationInfo)).W0(1L).i0(new df0.l() { // from class: u20.k5
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.A9((Response) obj);
            }
        });
    }

    public ze0.q<Response<PatrolInfoResponseBean>> E3(int i11, String str, Long l11) {
        return Ca(this.f90461b.r(i11, str, l11)).W0(1L).i0(new df0.l() { // from class: u20.m0
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.d6((Response) obj);
            }
        });
    }

    public ze0.q<Response<DoorbellHubRingConfig>> E4() {
        return Da(this.f90461b.E0()).i0(new df0.l() { // from class: u20.p5
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.f7((Response) obj);
            }
        });
    }

    public ze0.q<Response<SettingComposite>> E5(CameraComponent cameraComponent) {
        return Da(this.f90461b.w1(cameraComponent)).i0(new df0.l() { // from class: u20.w1
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.f8((Response) obj);
            }
        });
    }

    protected abstract ze0.q<Response<Wrappers>> Ea(Request request);

    public ze0.q<Response> Eb(boolean z11) {
        return Ca(this.f90461b.V2(z11)).W0(1L).i0(new df0.l() { // from class: u20.b4
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.B9((Response) obj);
            }
        });
    }

    public ze0.q<Response<?>> F3(String str, String str2) {
        return Ca(this.f90461b.s(str, str2)).W0(1L).i0(new df0.l() { // from class: u20.r6
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.e6((Response) obj);
            }
        });
    }

    public ze0.q<Response<DoorbellRingConfig>> F4() {
        return Da(this.f90461b.r1()).i0(new df0.l() { // from class: u20.m
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.g7((Response) obj);
            }
        });
    }

    public ze0.q<Response<SettingCompositeV2>> F5(CameraComponent cameraComponent) {
        return Da(this.f90461b.x1(cameraComponent)).i0(new df0.l() { // from class: u20.t5
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.g8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Fa() {
        return Ca(this.f90461b.Y1()).W0(1L).i0(new df0.l() { // from class: u20.r7
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.D8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Fb(boolean z11, int i11) {
        return Ca(this.f90461b.W2(z11, i11)).W0(1L).i0(new df0.l() { // from class: u20.j7
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.C9((Response) obj);
            }
        });
    }

    @SuppressLint({"CheckResult"})
    public ze0.q<Response> G3(MotionDetectConfig motionDetectConfig, Object obj, BatCamAlarmConfig batCamAlarmConfig, MsgPushInfo msgPushInfo, DetectionInfo detectionInfo, DetectionInfo detectionInfo2, TamperDetectConfig tamperDetectConfig, HumanRecognitionInfo humanRecognitionInfo, BabyCryingDetectionInfo babyCryingDetectionInfo, TargetTrackInfo targetTrackInfo, DetectionBean detectionBean, DetectionBean detectionBean2, DetectionBean detectionBean3, DetectionBean detectionBean4, DetectionBean detectionBean5, DetectionBean detectionBean6, DetectionBean detectionBean7, DetectionBean detectionBean8, List<PushEventItem> list, ArrayList<AlarmType> arrayList, DetectionBean detectionBean9) {
        List<Request<Wrappers>> listN1 = this.f90461b.n1(motionDetectConfig, obj, batCamAlarmConfig, msgPushInfo, detectionInfo, detectionInfo2, tamperDetectConfig, humanRecognitionInfo, babyCryingDetectionInfo, targetTrackInfo, detectionBean, detectionBean2, detectionBean3, detectionBean4, detectionBean5, detectionBean6, detectionBean7, detectionBean8, list, arrayList, detectionBean9);
        int size = listN1.size();
        if (size <= 5) {
            return Ca(this.f90461b.W1(listN1)).i0(new df0.l() { // from class: u20.h4
                @Override // df0.l
                public final Object apply(Object obj2) {
                    return z7.f6((Response) obj2);
                }
            });
        }
        return ze0.q.m1(Ca(this.f90461b.W1(listN1.subList(0, 5))).i0(new df0.l() { // from class: u20.i4
            @Override // df0.l
            public final Object apply(Object obj2) {
                return z7.g6((Response) obj2);
            }
        }), Ca(this.f90461b.W1(listN1.subList(5, size))).i0(new df0.l() { // from class: u20.j4
            @Override // df0.l
            public final Object apply(Object obj2) {
                return z7.h6((Response) obj2);
            }
        }), new a());
    }

    public ze0.q<Response<DetectionBean>> G4() {
        return Ca(this.f90461b.t0()).W0(1L).i0(new df0.l() { // from class: u20.g0
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.h7((Response) obj);
            }
        });
    }

    public ze0.q<Response<DetectionList>> G5(long j11, long j12, int i11, int i12) {
        return Ca(this.f90461b.y1(j11, j12, i11, i12)).W0(1L).i0(new df0.l() { // from class: u20.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.h8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Ga(CloudTerraceResetInfo cloudTerraceResetInfo) {
        return Ca(this.f90461b.J(cloudTerraceResetInfo)).W0(1L).i0(new df0.l() { // from class: u20.n
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.E8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Gb(MicroPhoneInfo microPhoneInfo) {
        return Ca(this.f90461b.X2(microPhoneInfo)).W0(1L).i0(new df0.l() { // from class: u20.l6
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.D9((Response) obj);
            }
        });
    }

    public ze0.q<Response> H3(AlarmPlanInfo alarmPlanInfo, BatCamAlarmPlan batCamAlarmPlan, MsgPushPlanInfo msgPushPlanInfo, ArmScheduleInfo armScheduleInfo, ArmScheduleInfo armScheduleInfo2) {
        return Ca(this.f90461b.o1(alarmPlanInfo, batCamAlarmPlan, msgPushPlanInfo, armScheduleInfo, armScheduleInfo2)).i0(new df0.l() { // from class: u20.o4
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.i6((Response) obj);
            }
        });
    }

    public ze0.q<Response<LatestFirmwareInfo>> H4() {
        return Ca(this.f90461b.u0()).i0(new df0.l() { // from class: u20.h3
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.i7((Response) obj);
            }
        }).N(new df0.n() { // from class: u20.t3
            @Override // df0.n
            public final boolean test(Object obj) {
                return z7.j7((Response) obj);
            }
        });
    }

    public ze0.q<Response<TamperDetectConfig>> H5() {
        return Ca(this.f90461b.z1()).W0(1L).i0(new df0.l() { // from class: u20.q0
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.i8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Ha() {
        return Ca(this.f90461b.Z1()).W0(1L).i0(new df0.l() { // from class: u20.i3
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.F8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Hb(MsgPushInfo msgPushInfo) {
        return Ca(this.f90461b.Y2(msgPushInfo)).W0(1L).i0(new df0.l() { // from class: u20.y
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.E9((Response) obj);
            }
        });
    }

    public ze0.q<Response> I3(List<MotionDetectRegion> list, Map<String, List<IntrusionDetectionRegion>> map, HashMap<String, List<LineCrossingDetectionRegion>> map2) {
        return Ca(this.f90461b.p1(list, map, map2)).i0(new df0.l() { // from class: u20.m4
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.j6((Response) obj);
            }
        });
    }

    public ze0.q<Response<FirmwareUpdateStatus>> I4() {
        return Ca(this.f90461b.v0()).W0(1L).i0(new df0.l() { // from class: u20.b1
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.k7((Response) obj);
            }
        });
    }

    public ze0.q<Response<TargetTrackInfo>> I5() {
        return Ca(this.f90461b.A1()).W0(1L).i0(new df0.l() { // from class: u20.b5
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.j8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Ia() {
        return Ca(this.f90461b.I()).W0(1L).i0(new df0.l() { // from class: u20.t2
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.G8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Ib(ArrayList<PushEventItem> arrayList) {
        return Ca(this.f90461b.Z2(arrayList)).W0(1L).i0(new df0.l() { // from class: u20.x7
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.F9((Response) obj);
            }
        });
    }

    public ze0.q<Response> J3(MotionDetectConfig motionDetectConfig) {
        return Ca(this.f90461b.t(motionDetectConfig)).W0(1L).i0(new df0.l() { // from class: u20.p0
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.k6((Response) obj);
            }
        });
    }

    public ze0.q<Response<FloodLightCapability>> J4() {
        return Ca(this.f90461b.w0()).W0(1L).i0(new df0.l() { // from class: u20.h1
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.l7((Response) obj);
            }
        });
    }

    public ze0.q<Response<AccountInfo>> J5() {
        return Ca(this.f90461b.B1()).W0(1L).i0(new df0.l() { // from class: u20.m5
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.k8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Ja() {
        return Ca(this.f90461b.a2()).W0(1L).i0(new df0.l() { // from class: u20.o3
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.H8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Jb(MsgPushPlanInfo msgPushPlanInfo) {
        return Ca(this.f90461b.a3(msgPushPlanInfo)).W0(1L).i0(new df0.l() { // from class: u20.i6
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.G9((Response) obj);
            }
        });
    }

    public ze0.q<Response> K3(String str, String str2) {
        return Ca(this.f90461b.u(str, str2)).W0(1L).i0(new df0.l() { // from class: u20.w6
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.l6((Response) obj);
            }
        });
    }

    public ze0.q<Response<FloodLightConfig>> K4() {
        return Ca(this.f90461b.x0()).W0(1L).i0(new df0.l() { // from class: u20.x5
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.m7((Response) obj);
            }
        });
    }

    public ze0.q<Response<Timezone>> K5() {
        return Ca(this.f90461b.C1()).W0(1L).i0(new df0.l() { // from class: u20.g2
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.l8((Response) obj);
            }
        });
    }

    public ze0.q<Response<WhiteLampStatus>> Ka() {
        return Ca(this.f90461b.b2()).W0(1L).i0(new df0.l() { // from class: u20.w5
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.I8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Kb(NightMode nightMode) {
        return Ca(this.f90461b.b3(nightMode)).W0(1L).i0(new df0.l() { // from class: u20.f
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.H9((Response) obj);
            }
        });
    }

    public ze0.q<Response<DetectEventState>> L3(long j11) {
        return Ca(this.f90461b.v(j11)).W0(1L).i0(new df0.l() { // from class: u20.g1
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.m6((Response) obj);
            }
        });
    }

    public ze0.q<Response<FloodLightStatus>> L4() {
        return Ca(this.f90461b.y0()).W0(1L).i0(new df0.l() { // from class: u20.a7
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.n7((Response) obj);
            }
        });
    }

    public ze0.q<Response<UpnpMultiInfo>> L5() {
        return Da(this.f90461b.D1()).i0(new df0.l() { // from class: u20.x2
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.m8((Response) obj);
            }
        });
    }

    public ze0.q<Response<WifiList>> La() {
        return Ea(this.f90461b.c2()).i0(new df0.l() { // from class: u20.f1
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.J8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Lb(NightVisionMode nightVisionMode) {
        return Ca(this.f90461b.c3(nightVisionMode)).W0(1L).i0(new df0.l() { // from class: u20.k2
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.I9((Response) obj);
            }
        });
    }

    public ze0.q<Response<ResetSupportInfo>> M3() {
        return Ca(this.f90461b.x()).W0(1L).i0(new df0.l() { // from class: u20.e3
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.n6((Response) obj);
            }
        });
    }

    public ze0.q<Response<ImageFlip>> M4() {
        return Ca(this.f90461b.z0()).W0(1L).i0(new df0.l() { // from class: u20.o0
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.o7((Response) obj);
            }
        });
    }

    public ze0.q<Response<UpnpPsk>> M5() {
        return Ca(this.f90461b.E1()).W0(1L).i0(new b());
    }

    public ze0.q<Response> Ma(SetMsgAlarmInfo setMsgAlarmInfo) {
        return Ca(this.f90461b.d2(setMsgAlarmInfo)).W0(1L).i0(new df0.l() { // from class: u20.s5
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.K8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Mb(boolean z11, boolean z12, String str, boolean z13) {
        return Ca(this.f90461b.d3(z11, z12, str, z13)).W0(1L).i0(new df0.l() { // from class: u20.s3
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.J9((Response) obj);
            }
        });
    }

    public ze0.q<Response> N3(boolean z11) {
        return Ca(this.f90461b.E(z11)).W0(1L).i0(new df0.l() { // from class: u20.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.o6((Response) obj);
            }
        });
    }

    public ze0.q<Response<DetectionBean>> N4() {
        return Ca(this.f90461b.A0()).W0(1L).i0(new df0.l() { // from class: u20.e7
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.p7((Response) obj);
            }
        });
    }

    public ze0.q<Response<UsrDefAudioFiles>> N5() {
        return Ca(this.f90461b.F1()).W0(1L).i0(new df0.l() { // from class: u20.w4
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.n8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Na(boolean z11, int i11) {
        return Ca(this.f90461b.e2(z11, i11)).W0(1L).i0(new df0.l() { // from class: u20.l7
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.L8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Nb(boolean z11) {
        return Ca(this.f90461b.e3(z11)).W0(1L).i0(new df0.l() { // from class: u20.b2
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.K9((Response) obj);
            }
        });
    }

    public ze0.q<Response> O3() {
        return Ca(this.f90461b.N3()).W0(1L).i0(new df0.l() { // from class: u20.s6
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.p6((Response) obj);
            }
        });
    }

    public ze0.q<Response<HomePageDeviceInfo>> O4(@Nullable String str) {
        return Da(this.f90461b.B0(str)).i0(new df0.l() { // from class: u20.h5
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.q7((Response) obj);
            }
        });
    }

    public ze0.q<Response<DetectionBean>> O5() {
        return Ca(this.f90461b.G1()).W0(1L).i0(new df0.l() { // from class: u20.r
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.o8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Oa(RingUpdateStatus ringUpdateStatus) {
        return Ca(this.f90461b.f2(ringUpdateStatus)).W0(1L).i0(new df0.l() { // from class: u20.v5
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.M8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Ob(boolean z11) {
        return Ca(this.f90461b.f3(z11)).W0(1L).i0(new df0.l() { // from class: u20.w0
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.L9((Response) obj);
            }
        });
    }

    public ze0.q<Response> P3(CloudTerraceMoveInfo cloudTerraceMoveInfo) {
        return Ca(this.f90461b.F(cloudTerraceMoveInfo)).W0(1L).i0(new df0.l() { // from class: u20.h2
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.q6((Response) obj);
            }
        });
    }

    public ze0.q<Response<DetectionBean>> P4() {
        return Ca(this.f90461b.C0()).W0(1L).i0(new df0.l() { // from class: u20.z0
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.r7((Response) obj);
            }
        });
    }

    public ze0.q<Response<VideoCapabilities>> P5() {
        return Ca(this.f90461b.H1()).W0(1L).i0(new df0.l() { // from class: u20.x0
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.p8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Pa(AlarmInfo alarmInfo) {
        return Ca(this.f90461b.g2(alarmInfo)).W0(1L).i0(new df0.l() { // from class: u20.a1
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.N8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Pb(PanoramaInfo panoramaInfo) {
        return Ca(this.f90461b.g3(panoramaInfo)).W0(1L).i0(new df0.l() { // from class: u20.p3
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.M9((Response) obj);
            }
        });
    }

    public ze0.q<Response> Q3(String str) {
        return Ca(this.f90461b.G(str)).W0(1L).i0(new df0.l() { // from class: u20.q5
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.r6((Response) obj);
            }
        });
    }

    public ze0.q<Response<RingStatus>> Q4() {
        return Ca(this.f90461b.D0()).W0(1L).i0(new df0.l() { // from class: u20.a4
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.s7((Response) obj);
            }
        });
    }

    public ze0.q<Response<VodUserId>> Q5() {
        return Ca(this.f90461b.I1()).W0(1L).i0(new df0.l() { // from class: u20.f4
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.q8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Qa(List<AlarmType> list) {
        return Ca(this.f90461b.h2(list)).W0(1L).i0(new df0.l() { // from class: u20.n7
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.O8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Qb(PatrolScheduleBean patrolScheduleBean) {
        return Ca(this.f90461b.h3(patrolScheduleBean)).W0(1L).i0(new df0.l() { // from class: u20.j0
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.N9((Response) obj);
            }
        });
    }

    public ze0.q<Response<ConnectResult>> R3(Wifi wifi) {
        return Ea(this.f90461b.z(wifi)).i0(new df0.l() { // from class: u20.f0
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.s6((Response) obj);
            }
        });
    }

    public ze0.q<Response<DoorbellHubStatusAndPlan>> R4() {
        return Da(this.f90461b.F0()).i0(new df0.l() { // from class: u20.t0
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.t7((Response) obj);
            }
        });
    }

    public ze0.q<Response<WakeUpConfig>> R5() {
        return Ca(this.f90461b.J1()).W0(1L).i0(new df0.l() { // from class: u20.f3
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.r8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Ra(AlarmPlanInfo alarmPlanInfo) {
        return Ca(this.f90461b.i2(alarmPlanInfo)).W0(1L).i0(new df0.l() { // from class: u20.e5
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.P8((Response) obj);
            }
        });
    }

    public ze0.q<Response<List<MarkPointInfo>>> Rb(AllPatrolInfo allPatrolInfo) {
        return Ca(this.f90461b.i3(allPatrolInfo)).W0(1L).i0(new df0.l() { // from class: u20.e6
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.O9((Response) obj);
            }
        });
    }

    public ze0.q<Response> S3(List<String> list) {
        return Ca(this.f90461b.A(list)).W0(1L).i0(new df0.l() { // from class: u20.z3
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.t6((Response) obj);
            }
        });
    }

    public ze0.q<Response<InfLampTypeBean>> S4() {
        return Ca(this.f90461b.G0()).W0(1L).i0(new c());
    }

    public ze0.q<Response<ImageFlip>> S5() {
        return Ca(this.f90461b.K1()).W0(1L).i0(new df0.l() { // from class: u20.w
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.s8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Sa(AlarmVolumeType alarmVolumeType) {
        return Ca(this.f90461b.j2(alarmVolumeType)).W0(1L).i0(new df0.l() { // from class: u20.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.Q8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Sb(boolean z11) {
        return Ca(this.f90461b.j3(z11)).W0(1L).i0(new df0.l() { // from class: u20.r5
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.P9((Response) obj);
            }
        });
    }

    public ze0.q<Response> T3(List<String> list) {
        return Ca(this.f90461b.B(list)).W0(1L).i0(new df0.l() { // from class: u20.y3
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.u6((Response) obj);
            }
        });
    }

    public ze0.q<Response<IntrusionDetectionInfo>> T4() {
        return Ca(this.f90461b.H0()).W0(1L).i0(new df0.l() { // from class: u20.d0
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.u7((Response) obj);
            }
        });
    }

    public ze0.q<Response<WhitelampCapability>> T5() {
        return Ca(this.f90461b.L1()).W0(1L).i0(new df0.l() { // from class: u20.t4
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.t8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Ta(CommonStatus commonStatus) {
        return Ca(this.f90461b.k2(commonStatus)).W0(1L).i0(new df0.l() { // from class: u20.r0
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.R8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Tb(boolean z11, int i11) {
        return Ca(this.f90461b.k3(z11, i11)).W0(1L).i0(new df0.l() { // from class: u20.d1
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.Q9((Response) obj);
            }
        });
    }

    public ze0.q<Response> U3(int i11) {
        return Ca(this.f90461b.C(i11)).W0(1L).i0(new df0.l() { // from class: u20.y1
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.v6((Response) obj);
            }
        });
    }

    public ze0.q<Response<List<Map<String, IntrusionDetectionRegion>>>> U4() {
        return Ca(this.f90461b.I0()).W0(1L).i0(new df0.l() { // from class: u20.x1
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.v7((Response) obj);
            }
        });
    }

    public ze0.q<Response<WhiteLampStatus>> U5() {
        return Ca(this.f90461b.M1()).W0(1L).i0(new df0.l() { // from class: u20.k6
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.u8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Ua(AutoUpdateInfo autoUpdateInfo) {
        return Ca(this.f90461b.l2(autoUpdateInfo)).W0(1L).i0(new df0.l() { // from class: u20.i7
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.S8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Ub(PirDetectionConfig pirDetectionConfig) {
        return Ca(this.f90461b.l3(pirDetectionConfig)).W0(1L).i0(new df0.l() { // from class: u20.q7
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.R9((Response) obj);
            }
        });
    }

    public ze0.q<Response<StartUpdateFirmwareInfo>> V3() {
        return Ca(this.f90461b.L3()).W0(1L).i0(new df0.l() { // from class: u20.g5
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.w6((Response) obj);
            }
        });
    }

    public ze0.q<Response<ImageFlip>> V4() {
        return Ca(this.f90461b.K0()).W0(1L).i0(new df0.l() { // from class: u20.h6
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.w7((Response) obj);
            }
        });
    }

    public ze0.q<Response> V5(int i11) {
        return Ca(this.f90461b.H(i11)).W0(1L).i0(new df0.l() { // from class: u20.u1
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.w8((Response) obj);
            }
        });
    }

    public void Va(boolean z11) {
        this.f90460a = z11;
    }

    public ze0.q<Response> Vb(DetectionBean detectionBean) {
        return Ca(this.f90461b.m3(detectionBean)).W0(1L).i0(new df0.l() { // from class: u20.c0
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.S9((Response) obj);
            }
        });
    }

    public ze0.q<Response<PatrolInfoResponseBean>> W3(int i11, String str, Long l11) {
        return Ca(this.f90461b.K(i11, str, l11)).W0(1L).i0(new df0.l() { // from class: u20.b6
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.x6((Response) obj);
            }
        });
    }

    public ze0.q<Response<AlarmMultiInfo>> W4(CameraComponent cameraComponent) {
        return Da(this.f90461b.J0(cameraComponent)).i0(new df0.l() { // from class: u20.y4
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.x7((Response) obj);
            }
        });
    }

    public ze0.q<Response> W5(AbsoluteMoveInfo absoluteMoveInfo) {
        return Ca(this.f90461b.O1(absoluteMoveInfo)).W0(1L).i0(new df0.l() { // from class: u20.l2
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.x8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Wa(boolean z11, String str) {
        return Ca(this.f90461b.m2(z11, str)).i0(new df0.l() { // from class: u20.z5
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.T8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Wb(ArrayList<QuickRespItem> arrayList) {
        return Ca(this.f90461b.o3(arrayList)).W0(1L).i0(new df0.l() { // from class: u20.u7
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.T9((Response) obj);
            }
        });
    }

    public ze0.q<Response> X3() {
        return Ca(this.f90461b.L()).W0(1L).i0(new df0.l() { // from class: u20.o2
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.y6((Response) obj);
            }
        });
    }

    public ze0.q<Response<LensMaskInfo>> X4() {
        return Ca(this.f90461b.L0()).W0(1L).i0(new df0.l() { // from class: u20.l5
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.y7((Response) obj);
            }
        });
    }

    public boolean X5() {
        return this.f90460a;
    }

    public ze0.q<Response> Xa(boolean z11, int i11) {
        return Ca(this.f90461b.n2(z11, i11)).W0(1L).i0(new df0.l() { // from class: u20.u
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.U8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Xb(RebootInfo rebootInfo) {
        return Ca(this.f90461b.p3(rebootInfo)).W0(1L).i0(new df0.l() { // from class: u20.z6
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.U9((Response) obj);
            }
        });
    }

    public ze0.q<Response<AESEncryptKey>> Y3() {
        return Ca(this.f90461b.P()).W0(1L).i0(new df0.l() { // from class: u20.y7
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.z6((Response) obj);
            }
        });
    }

    public ze0.q<Response<LineCrossingDetectionInfo>> Y4() {
        return Ca(this.f90461b.M0()).W0(1L).i0(new df0.l() { // from class: u20.o6
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.z7((Response) obj);
            }
        });
    }

    public ze0.q<Response> Ya(String str) {
        return Ea(this.f90461b.o2(str)).i0(new df0.l() { // from class: u20.n2
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.V8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Yb(boolean z11) {
        return Ca(this.f90461b.q3(z11)).W0(1L).i0(new df0.l() { // from class: u20.v2
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.V9((Response) obj);
            }
        });
    }

    public ze0.q<Response<AdvanceSetting>> Z3(CameraComponent cameraComponent) {
        return Da(this.f90461b.O(cameraComponent)).i0(new df0.l() { // from class: u20.l4
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.A6((Response) obj);
            }
        });
    }

    public ze0.q<Response<List<Map<String, LineCrossingDetectionRegion>>>> Z4() {
        return Ca(this.f90461b.N0()).W0(1L).i0(new df0.l() { // from class: u20.g3
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.A7((Response) obj);
            }
        });
    }

    public ze0.q<Response> Za(boolean z11) {
        return Ca(this.f90461b.q2(z11)).W0(1L).i0(new df0.l() { // from class: u20.a3
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.W8((Response) obj);
            }
        });
    }

    public ze0.q<Response> Zb(RecordPlanInfo recordPlanInfo) {
        return Ca(this.f90461b.r3(recordPlanInfo)).W0(1L).i0(new df0.l() { // from class: u20.x6
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.W9((Response) obj);
            }
        });
    }

    @Override // q20.a
    public ze0.q<Response<List<YearlyPlaybackItem>>> a(Date date, Date date2) {
        return Ca(this.f90461b.N1(date, date2)).W0(1L).i0(new df0.l() { // from class: u20.d7
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.v8((Response) obj);
            }
        });
    }

    public ze0.q<Response<MsgAlarmConfigV2>> a4() {
        return Ca(this.f90461b.Q()).W0(1L).i0(new df0.l() { // from class: u20.p1
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.B6((Response) obj);
            }
        });
    }

    public ze0.q<Response<VideoQuality>> a5() {
        return Ca(this.f90461b.O0()).W0(1L).i0(new df0.l() { // from class: u20.n1
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.B7((Response) obj);
            }
        });
    }

    public ze0.q<Response> ab(String str) {
        return Ca(this.f90461b.r2(str)).W0(1L).i0(new df0.l() { // from class: u20.e4
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.X8((Response) obj);
            }
        });
    }

    public ze0.q<Response> ac(ResolutionType resolutionType) {
        return Ca(this.f90461b.s3(resolutionType)).W0(1L).i0(new df0.l() { // from class: u20.q3
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.X9((Response) obj);
            }
        });
    }

    public ze0.q<Response<DetectionBean>> b4() {
        return Ca(this.f90461b.R()).W0(1L).i0(new df0.l() { // from class: u20.u6
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.C6((Response) obj);
            }
        });
    }

    public ze0.q<Response<DetectionBean>> b5() {
        return Ca(this.f90461b.P0()).W0(1L).i0(new df0.l() { // from class: u20.h
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.C7((Response) obj);
            }
        });
    }

    public ze0.q<Response> bb(String str, String str2) {
        return Ca(this.f90461b.s2(str, str2)).i0(new df0.l() { // from class: u20.j1
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.Y8((Response) obj);
            }
        });
    }

    public ze0.q<Response<RingStatus>> bc(RingStatus ringStatus) {
        return Ca(this.f90461b.t3(ringStatus)).W0(1L).i0(new df0.l() { // from class: u20.n5
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.Y9((Response) obj);
            }
        });
    }

    public ze0.q<Response<AlarmTypeList>> c4() {
        return Ca(this.f90461b.V()).W0(1L).i0(new df0.l() { // from class: u20.x4
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.D6((Response) obj);
            }
        });
    }

    public ze0.q<Response<MotionDetectionInfo>> c5() {
        return Ca(this.f90461b.Q0()).W0(1L).i0(new df0.l() { // from class: u20.l1
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.D7((Response) obj);
            }
        });
    }

    public ze0.q<Response> cb(String str) {
        return Ca(this.f90461b.t2(str)).W0(1L).i0(new df0.l() { // from class: u20.u4
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.Z8((Response) obj);
            }
        });
    }

    public ze0.q<Response> cc(CommonSoundConfig commonSoundConfig) {
        return Ca(this.f90461b.u3(commonSoundConfig)).W0(1L).i0(new df0.l() { // from class: u20.k0
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.Z9((Response) obj);
            }
        });
    }

    public ze0.q<Response<AlarmInfo>> d4() {
        return Ca(this.f90461b.T()).W0(1L).i0(new df0.l() { // from class: u20.o5
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.E6((Response) obj);
            }
        });
    }

    public ze0.q<Response<MotorAngleRange>> d5() {
        return Ca(this.f90461b.R0()).W0(1L).i0(new df0.l() { // from class: u20.w3
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.E7((Response) obj);
            }
        });
    }

    public ze0.q<Response> db(boolean z11) {
        return Ca(this.f90461b.u2(z11)).W0(1L).i0(new df0.l() { // from class: u20.v6
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.a9((Response) obj);
            }
        });
    }

    public ze0.q<Response> dc(CommonStatus commonStatus) {
        return Ca(this.f90461b.v3(commonStatus)).W0(1L).i0(new df0.l() { // from class: u20.m1
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.aa((Response) obj);
            }
        });
    }

    public ze0.q<Response<AlarmEventTypeInfo>> e4() {
        return Ca(this.f90461b.U()).W0(1L).i0(new df0.l() { // from class: u20.r1
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.F6((Response) obj);
            }
        });
    }

    public ze0.q<Response<MsgPushInfo>> e5() {
        return Ca(this.f90461b.S0()).W0(1L).i0(new df0.l() { // from class: u20.i
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.F7((Response) obj);
            }
        });
    }

    public ze0.q<Response> eb(DnSwitchMode dnSwitchMode) {
        return Ca(this.f90461b.v2(dnSwitchMode)).W0(1L).i0(new df0.l() { // from class: u20.z2
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.b9((Response) obj);
            }
        });
    }

    public ze0.q<Response<EmptyMap>> ec(@NonNull String str) {
        return Ca(this.f90461b.w3(str)).W0(1L).i0(new df0.l() { // from class: u20.c5
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.ba((Response) obj);
            }
        });
    }

    public ze0.q<Response<AlarmPlanInfo>> f4() {
        return Ca(this.f90461b.S()).W0(1L).i0(new df0.l() { // from class: u20.j5
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.G6((Response) obj);
            }
        });
    }

    public ze0.q<Response<MsgPushEvent>> f5() {
        return Ca(this.f90461b.T0()).W0(1L).i0(new df0.l() { // from class: u20.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.G7((Response) obj);
            }
        });
    }

    public ze0.q<Response> fb(boolean z11) {
        return Ca(this.f90461b.w2(z11)).W0(1L).i0(new df0.l() { // from class: u20.d6
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.c9((Response) obj);
            }
        });
    }

    public ze0.q<Response> fc(SpeakerInfo speakerInfo) {
        return Ca(this.f90461b.x3(speakerInfo)).W0(1L).i0(new df0.l() { // from class: u20.a6
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.ca((Response) obj);
            }
        });
    }

    public ze0.q<Response<AllDetectionsSetting>> g4(CameraComponent cameraComponent) {
        return Da(this.f90461b.W(cameraComponent)).i0(new df0.l() { // from class: u20.s7
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.H6((Response) obj);
            }
        });
    }

    public ze0.q<Response<MsgPushPlanInfo>> g5() {
        return Ca(this.f90461b.U0()).W0(1L).i0(new df0.l() { // from class: u20.b0
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.H7((Response) obj);
            }
        });
    }

    public ze0.q<Response> gb(FloodLightConfig floodLightConfig) {
        return Ca(this.f90461b.x2(floodLightConfig)).W0(1L).i0(new df0.l() { // from class: u20.i1
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.d9((Response) obj);
            }
        });
    }

    public ze0.q<Response> gc(TamperDetectConfig tamperDetectConfig) {
        return Ca(this.f90461b.y3(tamperDetectConfig)).W0(1L).i0(new df0.l() { // from class: u20.j3
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.da((Response) obj);
            }
        });
    }

    public ze0.q<Response<CommonStatus>> h4() {
        return Ca(this.f90461b.X()).W0(1L).i0(new df0.l() { // from class: u20.s1
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.I6((Response) obj);
            }
        });
    }

    public ze0.q<Response<NetworkConnectInfo>> h5() {
        return Da(this.f90461b.V0()).i0(new df0.l() { // from class: u20.k1
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.I7((Response) obj);
            }
        });
    }

    public ze0.q<Response> hb(WhitelampState whitelampState) {
        return Ca(this.f90461b.y2(whitelampState)).W0(1L).i0(new df0.l() { // from class: u20.n6
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.e9((Response) obj);
            }
        });
    }

    public ze0.q<Response> hc(boolean z11) {
        return Ca(this.f90461b.z3(z11)).i0(new df0.l() { // from class: u20.z1
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.ea((Response) obj);
            }
        });
    }

    public ze0.q<Response<AntiTheftStatus>> i4() {
        return Ca(this.f90461b.Y()).W0(1L).i0(new df0.l() { // from class: u20.x3
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.J6((Response) obj);
            }
        });
    }

    public ze0.q<Response<NightVisionCapability>> i5() {
        return Ca(this.f90461b.W0()).W0(1L).i0(new df0.l() { // from class: u20.f7
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.J7((Response) obj);
            }
        });
    }

    public ze0.q<Response> ib(FrameRate frameRate) {
        return Ca(this.f90461b.z2(frameRate)).W0(1L).i0(new df0.l() { // from class: u20.s2
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.f9((Response) obj);
            }
        });
    }

    public ze0.q<Response> ic(String str, String str2) {
        return Ca(this.f90461b.A3(str, str2)).W0(1L).i0(new df0.l() { // from class: u20.u2
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.fa((Response) obj);
            }
        });
    }

    public ze0.q<Response<AudioAlgoInfo>> j4() {
        return Ca(this.f90461b.Z()).W0(1L).i0(new df0.l() { // from class: u20.j
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.K6((Response) obj);
            }
        });
    }

    public ze0.q<Response<ImageFlip>> j5() {
        return Ca(this.f90461b.X0()).W0(1L).i0(new df0.l() { // from class: u20.m7
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.K7((Response) obj);
            }
        });
    }

    public ze0.q<Response> jb(boolean z11, int i11) {
        return Ca(this.f90461b.A2(z11, i11)).W0(1L).i0(new df0.l() { // from class: u20.h7
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.g9((Response) obj);
            }
        });
    }

    public ze0.q<Response> jc(UpnpCommStatus upnpCommStatus) {
        return Ca(this.f90461b.B3(upnpCommStatus)).W0(1L).i0(new df0.l() { // from class: u20.v7
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.ga((Response) obj);
            }
        });
    }

    public ze0.q<Response<AudioInfo>> k4() {
        return Ca(this.f90461b.a0()).W0(1L).i0(new df0.l() { // from class: u20.q
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.L6((Response) obj);
            }
        });
    }

    public ze0.q<Response<OsdConfig>> k5(boolean z11) {
        return Ca(this.f90461b.Y0(z11)).W0(1L).i0(new df0.l() { // from class: u20.d4
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.L7((Response) obj);
            }
        });
    }

    public ze0.q<Response> kb(String str, boolean z11) {
        return Ca(this.f90461b.B2(str, z11)).W0(1L).i0(new df0.l() { // from class: u20.o7
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.h9((Response) obj);
            }
        });
    }

    public ze0.q<Response> kc(UpnpInfo upnpInfo) {
        return Ca(this.f90461b.C3(upnpInfo)).W0(1L).i0(new df0.l() { // from class: u20.d2
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.ha((Response) obj);
            }
        });
    }

    public ze0.q<Response<AutoUpdateInfo>> l4() {
        return Ca(this.f90461b.b0()).W0(1L).i0(new df0.l() { // from class: u20.x
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.M6((Response) obj);
            }
        });
    }

    public ze0.q<Response<P2PSharePwd>> l5() {
        return Ca(this.f90461b.Z0()).W0(1L).i0(new df0.l() { // from class: u20.p4
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.M7((Response) obj);
            }
        });
    }

    public ze0.q<Response> lb(boolean z11) {
        return Ca(this.f90461b.C2(z11)).W0(1L).i0(new df0.l() { // from class: u20.a0
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.i9((Response) obj);
            }
        });
    }

    public ze0.q<Response> lc(boolean z11, int i11) {
        return Ca(this.f90461b.D3(z11, i11)).W0(1L).i0(new df0.l() { // from class: u20.z
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.ia((Response) obj);
            }
        });
    }

    public ze0.q<Response<DetectionBean>> m4() {
        return Ca(this.f90461b.c0()).W0(1L).i0(new df0.l() { // from class: u20.t7
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.N6((Response) obj);
            }
        });
    }

    public ze0.q<Response<DetectionBean>> m5() {
        return Ca(this.f90461b.a1()).W0(1L).i0(new df0.l() { // from class: u20.y5
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.N7((Response) obj);
            }
        });
    }

    public ze0.q<Response> mb(HubRingPlan hubRingPlan) {
        return Ca(this.f90461b.D2(hubRingPlan)).W0(1L).i0(new df0.l() { // from class: u20.e
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.j9((Response) obj);
            }
        });
    }

    public ze0.q<Response> mc(WakeUpConfig wakeUpConfig) {
        return Ca(this.f90461b.E3(wakeUpConfig)).W0(1L).i0(new df0.l() { // from class: u20.p7
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.ja((Response) obj);
            }
        });
    }

    public ze0.q<Response<CalibratedParam>> n4() {
        return Ca(this.f90461b.d0()).W0(1L).i0(new df0.l() { // from class: u20.f2
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.O6((Response) obj);
            }
        });
    }

    public ze0.q<Response<PanoramaInfo>> n5() {
        return Ca(this.f90461b.b1()).W0(1L).i0(new df0.l() { // from class: u20.t
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.O7((Response) obj);
            }
        });
    }

    public ze0.q<Response<RingStatus>> nb(RingStatus ringStatus) {
        return Ca(this.f90461b.E2(ringStatus)).W0(1L).i0(new df0.l() { // from class: u20.c7
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.k9((Response) obj);
            }
        });
    }

    public ze0.q<Response> nc(WhiteLampConfig whiteLampConfig) {
        return Ca(this.f90461b.F3(whiteLampConfig)).W0(1L).i0(new df0.l() { // from class: u20.b3
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.ka((Response) obj);
            }
        });
    }

    public ze0.q<Response<FieldOfViewInfo>> o4() {
        return Ca(this.f90461b.e0()).W0(1L).i0(new df0.l() { // from class: u20.c3
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.P6((Response) obj);
            }
        });
    }

    public ze0.q<Response<List<MarkPointInfo>>> o5() {
        return Ca(this.f90461b.c1()).W0(1L).i0(new df0.l() { // from class: u20.r3
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.P7((Response) obj);
            }
        });
    }

    public ze0.q<Response> ob(CommonSoundConfig commonSoundConfig) {
        return Ca(this.f90461b.F2(commonSoundConfig)).W0(1L).i0(new df0.l() { // from class: u20.o
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.l9((Response) obj);
            }
        });
    }

    public ze0.q<Response> oc(WhiteLampConfigV3 whiteLampConfigV3) {
        return Ca(this.f90461b.G3(whiteLampConfigV3)).W0(1L).i0(new df0.l() { // from class: u20.f5
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.la((Response) obj);
            }
        });
    }

    public ze0.q<Response<ClockTimezoneDstStatus>> p4() {
        return Ca(this.f90461b.f0()).i1().q().i0(new df0.l() { // from class: u20.y2
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.Q6((List) obj);
            }
        });
    }

    public ze0.q<Response<PatrolScheduleBean>> p5() {
        return Ca(this.f90461b.d1()).W0(1L).i0(new df0.l() { // from class: u20.l
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.Q7((Response) obj);
            }
        });
    }

    public ze0.q<Response> pb(CommonStatus commonStatus) {
        return Ca(this.f90461b.G2(commonStatus)).W0(1L).i0(new df0.l() { // from class: u20.m6
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.m9((Response) obj);
            }
        });
    }

    public ze0.q<Response<BindStatus>> pc(Account account, String str, String str2, String str3, RecordPlanInfo recordPlanInfo) {
        return Ca(this.f90461b.H3(account, str, str2, str3, recordPlanInfo)).i0(new df0.l() { // from class: u20.e1
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.ma((Response) obj);
            }
        });
    }

    public ze0.q<Response<ClockTimezoneInfo>> q4() {
        return Ca(this.f90461b.g0()).i1().q().i0(new df0.l() { // from class: u20.v1
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.R6((List) obj);
            }
        });
    }

    public ze0.q<Response<Boolean>> q5() {
        return Ca(this.f90461b.e1()).W0(1L).i0(new df0.l() { // from class: u20.m2
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.R7((Response) obj);
            }
        });
    }

    public ze0.q<Response> qb(boolean z11, Integer num) {
        return Ca(this.f90461b.H2(z11, num)).i0(new df0.l() { // from class: u20.c6
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.n9((Response) obj);
            }
        });
    }

    public ze0.q<Response<BindStatus>> qc(Account account, String str, String str2, RecordPlanInfo recordPlanInfo, LocationInfo locationInfo) {
        return Ca(this.f90461b.I3(account, str, str2, recordPlanInfo, locationInfo)).i0(new df0.l() { // from class: u20.n0
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.na((Response) obj);
            }
        });
    }

    public ze0.q<Response<MarkedPositionListInfo>> r4() {
        return Ca(this.f90461b.h0()).W0(1L).i0(new df0.l() { // from class: u20.k7
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.S6((Response) obj);
            }
        });
    }

    public ze0.q<Response<DetectionBean>> r5() {
        return Ca(this.f90461b.f1()).W0(1L).i0(new df0.l() { // from class: u20.f6
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.S7((Response) obj);
            }
        });
    }

    public ze0.q<Response> rb(boolean z11) {
        return Ca(this.f90461b.I2(z11)).W0(1L).i0(new df0.l() { // from class: u20.q2
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.o9((Response) obj);
            }
        });
    }

    public ze0.q<Response> rc(@Nullable CameraComponent cameraComponent) {
        return Ca(this.f90461b.J3(cameraComponent)).W0(1L).i0(new df0.l() { // from class: u20.z4
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.oa((Response) obj);
            }
        });
    }

    public ze0.q<Response<CameraComponent>> s4() {
        return Ca(this.f90461b.i0()).W0(1L).i0(new df0.l() { // from class: u20.a5
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.T6((Response) obj);
            }
        });
    }

    public ze0.q<Response<PirDetCapability>> s5() {
        return Ca(this.f90461b.g1()).W0(1L).i0(new df0.l() { // from class: u20.o1
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.T7((Response) obj);
            }
        });
    }

    public ze0.q<Response> sb(InfLampType infLampType) {
        return Ca(this.f90461b.J2(infLampType)).W0(1L).i0(new df0.l() { // from class: u20.d3
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.p9((Response) obj);
            }
        });
    }

    public ze0.q<Response> sc() {
        return Ca(this.f90461b.M3()).W0(1L).i0(new df0.l() { // from class: u20.l0
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.pa((Response) obj);
            }
        });
    }

    public ze0.q<Response<ConnectStatus>> t4() {
        return Ea(this.f90461b.j0()).i0(new df0.l() { // from class: u20.m3
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.U6((Response) obj);
            }
        });
    }

    public ze0.q<Response<PirDetectionConfig>> t5() {
        return Ca(this.f90461b.h1()).W0(1L).i0(new df0.l() { // from class: u20.y6
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.U7((Response) obj);
            }
        });
    }

    public ze0.q<Response> tb(DetectionInfo detectionInfo) {
        return Ca(this.f90461b.K2(detectionInfo)).W0(1L).i0(new df0.l() { // from class: u20.u3
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.q9((Response) obj);
            }
        });
    }

    public ze0.q<Response> tc() {
        return Ca(this.f90461b.O3()).W0(1L).i0(new df0.l() { // from class: u20.j6
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.qa((Response) obj);
            }
        });
    }

    public ze0.q<Response<CoverConfigInfo>> u4() {
        return Da(this.f90461b.k0()).i0(new df0.l() { // from class: u20.w2
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.V6((Response) obj);
            }
        });
    }

    public ze0.q<Response<DetectionBean>> u5() {
        return Ca(this.f90461b.i1()).W0(1L).i0(new df0.l() { // from class: u20.r2
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.V7((Response) obj);
            }
        });
    }

    public ze0.q<Response> ub(ArmScheduleInfo armScheduleInfo) {
        return Ca(this.f90461b.L2(armScheduleInfo)).W0(1L).i0(new df0.l() { // from class: u20.s0
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.r9((Response) obj);
            }
        });
    }

    public ze0.q<Response> uc() {
        return Ca(this.f90461b.P3()).W0(1L).i0(new df0.l() { // from class: u20.s4
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.ra((Response) obj);
            }
        });
    }

    public ze0.q<Response<List<DailyPlaybackItem>>> v4(int i11, String str, int i12, int i13) {
        return Ca(this.f90461b.l0(i11, str, i12, i13)).W0(1L).i0(new df0.l() { // from class: u20.q4
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.W6((Response) obj);
            }
        });
    }

    public ze0.q<Response<List<QuickRespItem>>> v5() {
        return Ca(this.f90461b.k1()).W0(1L).i0(new df0.l() { // from class: u20.c4
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.W7((Response) obj);
            }
        });
    }

    public ze0.q<Response> vb(boolean z11) {
        return Ca(this.f90461b.N2(z11)).W0(1L).i0(new df0.l() { // from class: u20.p
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.s9((Response) obj);
            }
        });
    }

    public ze0.q<Response> vc() {
        return Ca(this.f90461b.Q3()).W0(1L).i0(new df0.l() { // from class: u20.s
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.sa((Response) obj);
            }
        });
    }

    public ze0.q<Response<DailyPlaybackList>> w4(int i11, long j11, long j12, int i12, int i13) {
        return Ca(this.f90461b.m0(i11, j11, j12, i12, i13)).W0(1L).i0(new df0.l() { // from class: u20.r4
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.X6((Response) obj);
            }
        });
    }

    public ze0.q<Response<QuickResponseConfig>> w5() {
        return Da(this.f90461b.j1()).i0(new df0.l() { // from class: u20.v0
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.X7((Response) obj);
            }
        });
    }

    public ze0.q<Response<LiveViewConfig>> wa(CameraComponent cameraComponent) {
        return Da(this.f90461b.P1(cameraComponent)).i0(new df0.l() { // from class: u20.v3
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.y8((Response) obj);
            }
        });
    }

    public ze0.q<Response> wb(String str) {
        return Ea(this.f90461b.M2(str)).i0(new df0.l() { // from class: u20.q6
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.t9((Response) obj);
            }
        });
    }

    public ze0.q<Response> wc() {
        return Ca(this.f90461b.R3()).W0(1L).i0(new df0.l() { // from class: u20.a2
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.ta((Response) obj);
            }
        });
    }

    public ze0.q<Response<Light>> x4() {
        return Ca(this.f90461b.n0()).W0(1L).i0(new df0.l() { // from class: u20.u0
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.Y6((Response) obj);
            }
        });
    }

    public ze0.q<Response<RebootInfo>> x5() {
        return Ca(this.f90461b.l1()).W0(1L).i0(new df0.l() { // from class: u20.i2
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.Y7((Response) obj);
            }
        });
    }

    public ze0.q<Response> xa(ACTION action) {
        return Ca(this.f90461b.R1(action)).W0(1L).i0(new df0.l() { // from class: u20.t6
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.z8((Response) obj);
            }
        });
    }

    public ze0.q<Response> xb(String str) {
        return Ca(this.f90461b.O2(str)).W0(1L).i0(new df0.l() { // from class: u20.p6
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.u9((Response) obj);
            }
        });
    }

    public ze0.q<Response> xc(String str, boolean z11) {
        return Ca(this.f90461b.S3(str, z11)).W0(1L).i0(new df0.l() { // from class: u20.v
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.ua((Response) obj);
            }
        });
    }

    public ze0.q<Response<DetectionSetting>> y4(CameraComponent cameraComponent) {
        return Da(this.f90461b.o0(cameraComponent)).i0(new df0.l() { // from class: u20.k3
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.Z6((Response) obj);
            }
        });
    }

    public ze0.q<Response<RecordPlanInfo>> y5() {
        return Ca(this.f90461b.m1()).W0(1L).i0(new df0.l() { // from class: u20.u5
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.Z7((Response) obj);
            }
        });
    }

    public ze0.q<Response<ManualFloodOpTimer>> ya(ACTION action) {
        return Ca(this.f90461b.S1(action)).W0(1L).i0(new df0.l() { // from class: u20.w7
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.A8((Response) obj);
            }
        });
    }

    public ze0.q<Response> yb(LensMaskInfo lensMaskInfo) {
        return Ca(this.f90461b.P2(lensMaskInfo)).W0(1L).i0(new df0.l() { // from class: u20.e2
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.v9((Response) obj);
            }
        });
    }

    public ze0.q<Response> yc(String str, String str2) {
        return Ca(this.f90461b.T3(str, str2)).W0(1L).i0(new df0.l() { // from class: u20.g7
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.va((Response) obj);
            }
        });
    }

    public ze0.q<Response<MarkPositionConfirmInfo>> z3(CloudTerracePoint cloudTerracePoint) {
        return Ca(this.f90461b.D(cloudTerracePoint)).W0(1L).i0(new df0.l() { // from class: u20.n4
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.Y5((Response) obj);
            }
        });
    }

    public ze0.q<Response<CameraInfo>> z4() {
        return Ca(this.f90461b.p0()).W0(1L).i0(new df0.l() { // from class: u20.v4
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.a7((Response) obj);
            }
        });
    }

    public ze0.q<Response<RingStatus>> z5() {
        return Ca(this.f90461b.q1()).W0(1L).i0(new df0.l() { // from class: u20.g4
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.a8((Response) obj);
            }
        });
    }

    public ze0.q<Response> za(String str, String str2) {
        return Ca(this.f90461b.T1(str, str2)).W0(1L).i0(new df0.l() { // from class: u20.k
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.B8((Response) obj);
            }
        });
    }

    public ze0.q<Response> zb(LensMaskInfo lensMaskInfo) {
        return Ca(this.f90461b.Q2(lensMaskInfo)).W0(1L).i0(new df0.l() { // from class: u20.t1
            @Override // df0.l
            public final Object apply(Object obj) {
                return z7.w9((Response) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response J9(Response response) throws Exception {
        return response;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response K9(Response response) throws Exception {
        return response;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response e6(Response response) throws Exception {
        return response;
    }

    public void Aa() {
    }

    /* JADX INFO: compiled from: AbstractTransport.java */
    class a implements df0.c<Response, Response, Response> {
        a() {
        }

        @Override // df0.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Response apply(Response response, Response response2) throws Exception {
            return response2;
        }
    }
}

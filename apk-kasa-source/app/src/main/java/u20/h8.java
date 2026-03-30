package u20;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.libtapocameranetwork.model.ACTION;
import com.tplink.libtapocameranetwork.model.AbsoluteMoveInfo;
import com.tplink.libtapocameranetwork.model.Account;
import com.tplink.libtapocameranetwork.model.AccountInfo;
import com.tplink.libtapocameranetwork.model.AlarmConfigRequest;
import com.tplink.libtapocameranetwork.model.AlarmInfo;
import com.tplink.libtapocameranetwork.model.AlarmPlanInfo;
import com.tplink.libtapocameranetwork.model.AlarmType;
import com.tplink.libtapocameranetwork.model.AlarmVolumeInfo;
import com.tplink.libtapocameranetwork.model.AlarmVolumeType;
import com.tplink.libtapocameranetwork.model.AllPatrolInfo;
import com.tplink.libtapocameranetwork.model.ArmScheduleInfo;
import com.tplink.libtapocameranetwork.model.AutoUpdateInfo;
import com.tplink.libtapocameranetwork.model.BabyCryingDetectionInfo;
import com.tplink.libtapocameranetwork.model.BatCamAlarmConfig;
import com.tplink.libtapocameranetwork.model.BatCamAlarmPlan;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.CloudTerraceCruiseInfo;
import com.tplink.libtapocameranetwork.model.CloudTerraceId;
import com.tplink.libtapocameranetwork.model.CloudTerraceMoveInfo;
import com.tplink.libtapocameranetwork.model.CloudTerraceMoveStepInfo;
import com.tplink.libtapocameranetwork.model.CloudTerracePoint;
import com.tplink.libtapocameranetwork.model.CloudTerraceResetInfo;
import com.tplink.libtapocameranetwork.model.CommonSoundConfig;
import com.tplink.libtapocameranetwork.model.CommonStatus;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.CoverConfig;
import com.tplink.libtapocameranetwork.model.CoverConfigRegion;
import com.tplink.libtapocameranetwork.model.DailyPlaybackFilter;
import com.tplink.libtapocameranetwork.model.DailyPlaybackUtcFilter;
import com.tplink.libtapocameranetwork.model.DelUsrDefAudio;
import com.tplink.libtapocameranetwork.model.DetectEventRequestParam;
import com.tplink.libtapocameranetwork.model.DetectionBean;
import com.tplink.libtapocameranetwork.model.DetectionInfo;
import com.tplink.libtapocameranetwork.model.DiskInfo;
import com.tplink.libtapocameranetwork.model.DnSwitchMode;
import com.tplink.libtapocameranetwork.model.DnSwitchModeConfig;
import com.tplink.libtapocameranetwork.model.EmptyModel;
import com.tplink.libtapocameranetwork.model.FloodLightConfig;
import com.tplink.libtapocameranetwork.model.FloodLightOpBean;
import com.tplink.libtapocameranetwork.model.FrameRate;
import com.tplink.libtapocameranetwork.model.HDRInfo;
import com.tplink.libtapocameranetwork.model.HardDiskLoop;
import com.tplink.libtapocameranetwork.model.HubRingPlan;
import com.tplink.libtapocameranetwork.model.HubRingPlayModel;
import com.tplink.libtapocameranetwork.model.HumanRecognitionInfo;
import com.tplink.libtapocameranetwork.model.ImageFlip;
import com.tplink.libtapocameranetwork.model.InfLampType;
import com.tplink.libtapocameranetwork.model.InfLampTypeBean;
import com.tplink.libtapocameranetwork.model.IntrusionDetectionRegion;
import com.tplink.libtapocameranetwork.model.LedStatus;
import com.tplink.libtapocameranetwork.model.LensMaskInfo;
import com.tplink.libtapocameranetwork.model.Light;
import com.tplink.libtapocameranetwork.model.LineCrossingDetectionRegion;
import com.tplink.libtapocameranetwork.model.LocationInfo;
import com.tplink.libtapocameranetwork.model.MarkPointInfo;
import com.tplink.libtapocameranetwork.model.MediaEncrypt;
import com.tplink.libtapocameranetwork.model.Method;
import com.tplink.libtapocameranetwork.model.MicroPhoneInfo;
import com.tplink.libtapocameranetwork.model.Model;
import com.tplink.libtapocameranetwork.model.Module;
import com.tplink.libtapocameranetwork.model.MotionDetectConfig;
import com.tplink.libtapocameranetwork.model.MotionDetectRegion;
import com.tplink.libtapocameranetwork.model.MsgPushInfo;
import com.tplink.libtapocameranetwork.model.MsgPushPlanInfo;
import com.tplink.libtapocameranetwork.model.MultipleRequest;
import com.tplink.libtapocameranetwork.model.NightMode;
import com.tplink.libtapocameranetwork.model.NightVisionMode;
import com.tplink.libtapocameranetwork.model.OsdElement;
import com.tplink.libtapocameranetwork.model.OsdFont;
import com.tplink.libtapocameranetwork.model.PanoramaInfo;
import com.tplink.libtapocameranetwork.model.PatrolScheduleBean;
import com.tplink.libtapocameranetwork.model.PatrolStatusBean;
import com.tplink.libtapocameranetwork.model.PirDetectionConfig;
import com.tplink.libtapocameranetwork.model.PlayUsrDefAudio;
import com.tplink.libtapocameranetwork.model.PushEventItem;
import com.tplink.libtapocameranetwork.model.QuickRespItem;
import com.tplink.libtapocameranetwork.model.RebootInfo;
import com.tplink.libtapocameranetwork.model.RecordAudioInfo;
import com.tplink.libtapocameranetwork.model.RecordPlanInfo;
import com.tplink.libtapocameranetwork.model.Request;
import com.tplink.libtapocameranetwork.model.Resolution;
import com.tplink.libtapocameranetwork.model.ResolutionType;
import com.tplink.libtapocameranetwork.model.RingPlayModel;
import com.tplink.libtapocameranetwork.model.RingStatus;
import com.tplink.libtapocameranetwork.model.RingUpdateStatus;
import com.tplink.libtapocameranetwork.model.Section;
import com.tplink.libtapocameranetwork.model.SetMsgAlarmInfo;
import com.tplink.libtapocameranetwork.model.SingleChildCameraDeviceId;
import com.tplink.libtapocameranetwork.model.SnapshotPlaybackFilter;
import com.tplink.libtapocameranetwork.model.SoftResetParams;
import com.tplink.libtapocameranetwork.model.SoftResetType;
import com.tplink.libtapocameranetwork.model.SpeakerInfo;
import com.tplink.libtapocameranetwork.model.Switch;
import com.tplink.libtapocameranetwork.model.SystemInfo;
import com.tplink.libtapocameranetwork.model.TamperDetectConfig;
import com.tplink.libtapocameranetwork.model.TargetTrackInfo;
import com.tplink.libtapocameranetwork.model.TestUsrDefAudio;
import com.tplink.libtapocameranetwork.model.Timezone;
import com.tplink.libtapocameranetwork.model.UpnpCommStatus;
import com.tplink.libtapocameranetwork.model.UpnpInfo;
import com.tplink.libtapocameranetwork.model.UsrDefAudioRequest;
import com.tplink.libtapocameranetwork.model.UsrDefFile;
import com.tplink.libtapocameranetwork.model.WakeUpConfig;
import com.tplink.libtapocameranetwork.model.WhiteLampConfig;
import com.tplink.libtapocameranetwork.model.WhiteLampConfigV3;
import com.tplink.libtapocameranetwork.model.WhitelampState;
import com.tplink.libtapocameranetwork.model.Wifi;
import com.tplink.libtapocameranetwork.model.Wrapper;
import com.tplink.libtapocameranetwork.model.Wrappers;
import com.tplink.libtapocameranetwork.model.YearlyPlaybackFilter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: RequestGenerator.java */
/* JADX INFO: loaded from: classes6.dex */
public class h8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SimpleDateFormat f90459a = new SimpleDateFormat("yyyyMMdd", Locale.US);

    private Request<Wrappers> a(List<MotionDetectRegion> list) {
        return new Request<>(Method.ADD_DETECTION_REGION, N(Model.wrapper(list, Module.MOTION_DETECTION, Section.MOTION_DETECTION_ADD_REGION, "region_info")));
    }

    private Request<Wrappers> b() {
        return M(Method.GET_BCD_CONFIG, Module.SOUND_DETECTION, Section.NAME, Section.BABY_CRYING_DETECTION.getValue());
    }

    private Request<Wrappers> d() {
        return M(Method.GET_PERSON_DETECTION_CONFIG, Module.PEOPLE_DETECTION, Section.NAME, Collections.singletonList(Section.DETECTION.getValue()));
    }

    private Request<Wrappers> f(AlarmInfo alarmInfo) {
        return M(Method.SET_ALERT_CONFIG, Module.MSG_ALARM, Section.ALERT_INFO, alarmInfo);
    }

    private Request<Wrappers> g(SetMsgAlarmInfo setMsgAlarmInfo) {
        return M(Method.SET_ALERT_CONFIG, Module.MSG_ALARM, Section.ALERT_INFO, setMsgAlarmInfo);
    }

    private Request<Wrappers> h(AlarmPlanInfo alarmPlanInfo) {
        return M(Method.SET_ALERT_PLAN, Module.MSG_ALARM_PLAN, Section.MSG_ALARM_PLAN, alarmPlanInfo);
    }

    private Request<Wrappers> i(ArrayList<AlarmType> arrayList) {
        return M(Method.SET_ALERT_EVENT_TYPE, Module.MSG_ALARM, Section.MSG_ALARM_TYPE, arrayList);
    }

    private Request<Wrappers> j(boolean z11, String str) {
        return M(Method.SET_BCD_CONFIG, Module.SOUND_DETECTION, Section.BABY_CRYING_DETECTION, new BabyCryingDetectionInfo(z11, str));
    }

    private Request<Wrappers> k(boolean z11, Integer num) {
        return M(Method.SET_PERSON_DETECTION_CONFIG, Module.PEOPLE_DETECTION, Section.DETECTION, new HumanRecognitionInfo(z11, num));
    }

    private Request<Wrappers> l(MotionDetectConfig motionDetectConfig) {
        return M(Method.SET_DETECTION_CONFIG, Module.MOTION_DETECTION, Section.MOTION_DET, motionDetectConfig);
    }

    private Request<Wrappers> m(List<CoverConfigRegion> list) {
        return new Request<>(Method.ADD_COVER_REGION, N(Model.wrapper(list, Module.COVER, Section.COVER_CONFIG_ADD_REGION, Section.REGION_INFO.getValue())));
    }

    private Request<Wrappers> p2(CoverConfig coverConfig) {
        return M(Method.SET_COVER_CONFIG, Module.COVER, Section.COVER, coverConfig);
    }

    @SafeVarargs
    private final Request<MultipleRequest> y(Request<Wrappers>... requestArr) {
        return W1(Arrays.asList(requestArr));
    }

    public Request<MultipleRequest> A(List<String> list) {
        return U1(new Request<>(Method.DEL_QUICK_RESP, new Wrapper(Module.QUICK_RESP, Section.DEL_QUICK_RESP_AUDIO, new DelUsrDefAudio((String[]) list.toArray(new String[list.size()])))));
    }

    public Request<MultipleRequest> A0() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Section.DETECTION.getValue());
        arrayList.add(M(Method.GET_GLASS_DETECTION_CONFIG, Module.GLASS_DETECTION, Section.NAME, arrayList2));
        return W1(arrayList);
    }

    public Request<MultipleRequest> A1() {
        return U1(new Request<>(Method.GET_TARGET_TRACK_CONFIG, new Wrapper(Module.TARGET_TRACK, Section.NAME, Section.TARGET_TRACK_INFO.getValue())));
    }

    public Request<MultipleRequest> A2(boolean z11, int i11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_GLASS_DETECTION_CONFIG, Module.GLASS_DETECTION, Section.DETECTION, new DetectionBean(z11, String.valueOf(i11))));
        return W1(arrayList);
    }

    public Request<MultipleRequest> A3(String str, String str2) {
        return U1(new Request<>(Method.SET_TIMEZONE, new Wrapper(Module.SYSTEM, Section.BASIC, new Timezone(str, str2))));
    }

    public Request<MultipleRequest> B(List<String> list) {
        return U1(new Request<>(Method.DEL_USR_DEF_AUDIO, new Wrapper(Module.MSG_ALARM, Section.DEL_USR_DEF_AUDIO, new DelUsrDefAudio((String[]) list.toArray(new String[list.size()])))));
    }

    public Request<MultipleRequest> B0(@Nullable String str) {
        ArrayList arrayList = new ArrayList();
        Module module = Module.DEVICE_INFO;
        Section section = Section.NAME;
        arrayList.add(new Request<>(Method.GET_DEVICE_INFO, N(new Wrapper(module, section, Collections.singletonList(Section.BASIC_INFO.getValue())))));
        if (TextUtils.isEmpty(str) || yc0.c.j(str)) {
            arrayList.add(new Request<>(Method.GET_LAST_ALARM_INFO, N(new Wrapper(Module.SYSTEM, section, Collections.singletonList(Section.LAST_ALARM_INFO.getValue())))));
        }
        arrayList.add(new Request<>(Method.GET_APP_COMPONENT_LIST, N(new Wrapper(Module.APP_COMPONENT, section, Collections.singletonList(Section.APP_COMPONENT_LIST.getValue())))));
        if (yc0.c.s(str)) {
            arrayList.add(M(Method.GET_SIREN_STATUS, Module.SIREN, Section.EMPTY, Collections.emptyMap()));
        }
        return W1(arrayList);
    }

    public Request<MultipleRequest> B1() {
        return U1(new Request<>(Method.GET_THIRD_ACCOUNT, new Wrapper(Module.USER_MANAGEMENT, Section.NAME, Collections.singletonList(Section.THIRD_ACCOUNT.getValue()))));
    }

    public Request<MultipleRequest> B2(String str, boolean z11) {
        ArrayList arrayList = new ArrayList();
        Method method = Method.SET_HDR;
        Module module = Module.VIDEO;
        Section section = Section.SET_HDR;
        if (str == null) {
            str = "main";
        }
        arrayList.add(M(method, module, section, new HDRInfo(str, z11 ? 1 : 0)));
        return W1(arrayList);
    }

    public Request<MultipleRequest> B3(UpnpCommStatus upnpCommStatus) {
        return U1(new Request<>(Method.SET_UPNP_COMM_STATUS, new Wrapper(Module.UPNPC, Section.COMMUNICATE, upnpCommStatus)));
    }

    public Request<MultipleRequest> C(int i11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.DELETE_PATROL, Module.PATROL, Section.DELETE_PATROL, new MarkPointInfo(String.valueOf(i11), null, null, null, null)));
        return W1(arrayList);
    }

    public Request<MultipleRequest> C0() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Section.DETECTION.getValue());
        arrayList.add(M(Method.GET_HPR_DETECTION_CONFIG, Module.HPR_DETECTION, Section.NAME, arrayList2));
        return W1(arrayList);
    }

    public Request<MultipleRequest> C1() {
        return U1(new Request<>(Method.GET_TIMEZONE, new Wrapper(Module.SYSTEM, Section.NAME, Collections.singletonList(Section.BASIC.getValue()))));
    }

    public Request<MultipleRequest> C2(boolean z11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_HPR_DETECTION_CONFIG, Module.HPR_DETECTION, Section.DETECTION, new DetectionBean((z11 ? Switch.ON : Switch.OFF).getValue(), (String) null)));
        return W1(arrayList);
    }

    public Request<MultipleRequest> C3(UpnpInfo upnpInfo) {
        return U1(new Request<>(Method.SET_UPNP_INFO, new Wrapper(Module.UPNPC, Section.UPNPC_INFO, upnpInfo)));
    }

    public Request<MultipleRequest> D(CloudTerracePoint cloudTerracePoint) {
        return U1(new Request<>(Method.ADD_MOTOR_POSITION, new Wrapper(Module.PRESET, Section.SET_PRESET, cloudTerracePoint)));
    }

    public Request<MultipleRequest> D0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_HUB_RING_PLAY, Module.HUB_RING, Section.EMPTY, Collections.emptyMap()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> D1() {
        Module module = Module.UPNPC;
        Section section = Section.NAME;
        Wrapper wrapper = new Wrapper(module, section, Collections.singletonList(Section.UPNPC_INFO.getValue()));
        Wrapper wrapper2 = new Wrapper(module, Section.TABLE, Collections.singletonList(Section.UPNP_STATUS.getValue()));
        Wrapper wrapper3 = new Wrapper(module, section, Collections.singletonList(Section.PUB_IP.getValue()));
        Wrapper wrapper4 = new Wrapper(module, section, Collections.singletonList(Section.COMMUNICATE.getValue()));
        Wrapper wrapper5 = new Wrapper(Module.CERT, Section.GET_HTTPS_PSK, Collections.singletonList(Section.EMPTY.getValue()));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Request<>(Method.GET_UPNP_INFO, N(wrapper)));
        arrayList.add(new Request<>(Method.GET_UPNP_STATUS, N(wrapper2)));
        arrayList.add(new Request<>(Method.GET_PUB_IP, N(wrapper3)));
        arrayList.add(new Request<>(Method.GET_UPNP_COMM_STATUS, N(wrapper4)));
        arrayList.add(new Request<>(Method.GET_UPNP_PSK, N(wrapper5)));
        return W1(arrayList);
    }

    public Request<MultipleRequest> D2(HubRingPlan hubRingPlan) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_HUB_RING_PLAN, Module.HUB_RING_PLAN, Section.CHNL_HUB_RING_PLAN, hubRingPlan));
        return W1(arrayList);
    }

    public Request<MultipleRequest> D3(boolean z11, int i11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_VEHICLE_DETECTION_CONFIG, Module.VEHICLE_DETECTION, Section.DETECTION, new DetectionBean(z11, String.valueOf(i11))));
        return W1(arrayList);
    }

    public Request<MultipleRequest> E(boolean z11) {
        return U1(new Request<>(Method.CRUISE_MOVE, new Wrapper(Module.MOTOR, Section.CRUISE, new CloudTerraceCruiseInfo(z11 ? "y" : "x"))));
    }

    public Request<MultipleRequest> E0() {
        ArrayList arrayList = new ArrayList();
        Method method = Method.GET_HUB_RING_TYPE_LIST;
        Module module = Module.HUB_RING;
        Section section = Section.EMPTY;
        arrayList.add(M(method, module, section, Collections.emptyMap()));
        arrayList.add(M(Method.GET_HUB_RING_SOUND_CONFIG, module, section, Collections.emptyMap()));
        arrayList.add(M(Method.GET_HUB_RING_PLAY, module, section, Collections.emptyMap()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> E1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_UPNP_PSK, Module.CERT, Section.GET_HTTPS_PSK, Section.EMPTY.getValue()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> E2(RingStatus ringStatus) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Request(Method.SET_HUB_RING_PLAY.getValue(), new HubRingPlayModel(ringStatus)));
        return new Request<>(Method.MULTIPLE_REQUEST, new MultipleRequest((List<? extends Request<?>>) arrayList, true));
    }

    public Request<MultipleRequest> E3(WakeUpConfig wakeUpConfig) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_WAKEUP_CONFIG, Module.WAKE_UP, Section.CONFIG, wakeUpConfig));
        return W1(arrayList);
    }

    public Request<MultipleRequest> F(CloudTerraceMoveInfo cloudTerraceMoveInfo) {
        return U1(new Request<>(Method.MOTOR_MOVE, new Wrapper(Module.MOTOR, Section.MOVE, cloudTerraceMoveInfo)));
    }

    public Request<MultipleRequest> F0() {
        ArrayList arrayList = new ArrayList();
        Method method = Method.GET_HUB_RING_STATUS;
        Module module = Module.HUB_RING;
        Section section = Section.EMPTY;
        arrayList.add(M(method, module, section, Collections.emptyMap()));
        arrayList.add(M(Method.GET_HUB_RING_PLAN, Module.HUB_RING_PLAN, section, Collections.emptyMap()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> F1() {
        return U1(new Request<>(Method.GET_ALERT_CONFIG, new Wrapper(Module.MSG_ALARM, Section.EMPTY, new UsrDefAudioRequest())));
    }

    public Request<MultipleRequest> F2(CommonSoundConfig commonSoundConfig) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_HUB_RING_SOUND_CONFIG, Module.HUB_RING, Section.CONFIG, commonSoundConfig));
        return W1(arrayList);
    }

    public Request<MultipleRequest> F3(WhiteLampConfig whiteLampConfig) {
        return U1(new Request<>(Method.SET_WHITE_LAMP_CONFIG, new Wrapper(Module.IMAGE, Section.SWITCH, whiteLampConfig)));
    }

    public Request<MultipleRequest> G(String str) {
        return U1(new Request<>(Method.SIGNAL_MOVE, new Wrapper(Module.MOTOR, Section.MOVE_STEP, new CloudTerraceMoveStepInfo(str))));
    }

    public Request<MultipleRequest> G0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_INF_LAMP_TYPE, Module.IMAGE, Section.NAME, Section.INF_LAMP.getValue()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> G1() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Section.DETECTION.getValue());
        arrayList.add(M(Method.GET_VEHICLE_DETECTION_CONFIG, Module.VEHICLE_DETECTION, Section.NAME, arrayList2));
        return W1(arrayList);
    }

    public Request<MultipleRequest> G2(CommonStatus commonStatus) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_HUB_RING_STATUS, Module.HUB_RING, Section.CONFIG, commonStatus));
        return W1(arrayList);
    }

    public Request<MultipleRequest> G3(WhiteLampConfigV3 whiteLampConfigV3) {
        return U1(new Request<>(Method.SET_WHITE_LAMP_CONFIG, new Wrapper(Module.IMAGE, Section.SWITCH, whiteLampConfigV3)));
    }

    public Request<MultipleRequest> H(int i11) {
        return U1(new Request<>(Method.MOTOR_MOVE_TO_PRESET, new Wrapper(Module.PRESET, Section.GOTO_PRESET, new CloudTerraceId(String.valueOf(i11)))));
    }

    public Request<MultipleRequest> H0() {
        return U1(new Request<>(Method.GET_INTRUSION_DETECTION_CONFIG, new Wrapper(Module.INTRUSION_DETECTION, Section.NAME, Arrays.asList(Section.DETECTION.getValue(), Section.ARMING_SCHEDULE.getValue()))));
    }

    public Request<MultipleRequest> H1() {
        return U1(new Request<>(Method.GET_VIDEO_CAPABILITY, new Wrapper(Module.VIDEO_CAPABILITY, Section.NAME, Arrays.asList(Section.VIDEO_MAIN.getValue(), Section.VIDEO_MINOR.getValue()))));
    }

    public Request<MultipleRequest> H2(boolean z11, Integer num) {
        return y(k(z11, num));
    }

    public Request<MultipleRequest> H3(Account account, String str, String str2, String str3, RecordPlanInfo recordPlanInfo) {
        return W1(Arrays.asList(new Request(Method.CHANGE_ADMIN_PASSWORD, N(new Wrapper(Module.USER_MANAGEMENT, Section.CHANGE_ADMIN_PASSWORD, new AccountInfo(new Account("admin", a30.g.a(str), false), account.copy(account.getUsername(), account.getPassword(), false).getPassword())))), new Request(Method.SET_OSD, N(new Wrapper(Module.CERT, Section.CERT_MEDIA_ENCRYPT, new MediaEncrypt("on")))), new Request(Method.SET_TIMEZONE, N(new Wrapper(Module.SYSTEM, Section.BASIC, new Timezone(str2, str3)))), new Request(Method.SET_RECORD_PLAN, N(new Wrapper(Module.RECORD_PLAN, Section.CHN1_CHANNEL, recordPlanInfo)))));
    }

    public Request<MultipleRequest> I() {
        return U1(new Request<>(Method.MANUAL_CALIBRATE, new Wrapper(Module.MOTOR, Section.MANUAL_CALI, Section.EMPTY.getValue())));
    }

    public Request<MultipleRequest> I0() {
        return U1(new Request<>(Method.GET_INTRUSION_DETECTION_REGION, new Wrapper(Module.INTRUSION_DETECTION, Section.TABLE, Collections.singletonList(Section.REGION_INFO.getValue()))));
    }

    public Request<MultipleRequest> I1() {
        return U1(new Request<>(Method.GET_USER_ID, new Wrapper(Module.SYSTEM, Section.USER_ID, Section.EMPTY.getValue())));
    }

    public Request<MultipleRequest> I2(boolean z11) {
        return U1(new Request<>(Method.SET_ROTATION_STATUS, new Wrapper(Module.IMAGE, Section.SWITCH, new ImageFlip(z11))));
    }

    public Request<MultipleRequest> I3(Account account, String str, String str2, RecordPlanInfo recordPlanInfo, LocationInfo locationInfo) {
        Account accountCopy = account.copy(account.getUsername(), account.getPassword(), false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Request<>(Method.BIND_TO_CLOUD, new Wrappers(Collections.singletonList(new Wrapper(Module.CLOUD_CONFIG, Section.CLOUD_BIND, accountCopy)))));
        arrayList.add(new Request<>(Method.CHANGE_ADMIN_PASSWORD, N(new Wrapper(Module.USER_MANAGEMENT, Section.CHANGE_ADMIN_PASSWORD, new AccountInfo(new Account("admin", "admin", false), accountCopy.getPassword())))));
        arrayList.add(new Request<>(Method.SET_MEDIA_ENCRYPT, N(new Wrapper(Module.CERT, Section.CERT_MEDIA_ENCRYPT, new MediaEncrypt("on")))));
        if (str != null && str2 != null) {
            arrayList.add(new Request<>(Method.SET_TIMEZONE, N(new Wrapper(Module.SYSTEM, Section.BASIC, new Timezone(str, str2)))));
        }
        if (recordPlanInfo != null) {
            arrayList.add(new Request<>(Method.SET_RECORD_PLAN, N(new Wrapper(Module.RECORD_PLAN, Section.CHN1_CHANNEL, recordPlanInfo))));
        }
        if (locationInfo != null && locationInfo.getLatitude() != 0 && locationInfo.getLongitude() != 0) {
            arrayList.add(new Request<>(Method.SET_DEVICE_LOCATION, N(new Wrapper(Module.SYSTEM, Section.SYS, locationInfo))));
        }
        return W1(arrayList);
    }

    public Request<MultipleRequest> J(CloudTerraceResetInfo cloudTerraceResetInfo) {
        return U1(new Request<>(Method.DELETE_PRESET, new Wrapper(Module.PRESET, Section.REMOVE_PRESET, cloudTerraceResetInfo)));
    }

    public Request<MultipleRequest> J0(@Nullable CameraComponent cameraComponent) {
        ArrayList arrayList = new ArrayList();
        Module module = Module.DEVICE_INFO;
        Section section = Section.NAME;
        arrayList.add(new Request<>(Method.GET_DEVICE_INFO, N(new Wrapper(module, section, Collections.singletonList(Section.BASIC_INFO.getValue())))));
        if (cameraComponent != null && cameraComponent.hasComponent(ComponentType.DETECTION)) {
            arrayList.add(new Request<>(Method.GET_LAST_ALARM_INFO, N(new Wrapper(Module.SYSTEM, section, Collections.singletonList(Section.LAST_ALARM_INFO.getValue())))));
        }
        if (cameraComponent != null && cameraComponent.isSupportUpnp()) {
            Module module2 = Module.UPNPC;
            Wrapper wrapper = new Wrapper(module2, section, Collections.singletonList(Section.UPNPC_INFO.getValue()));
            Wrapper wrapper2 = new Wrapper(module2, Section.TABLE, Collections.singletonList(Section.UPNP_STATUS.getValue()));
            Wrapper wrapper3 = new Wrapper(module2, section, Collections.singletonList(Section.PUB_IP.getValue()));
            Wrapper wrapper4 = new Wrapper(module2, section, Collections.singletonList(Section.COMMUNICATE.getValue()));
            Wrapper wrapper5 = new Wrapper(Module.CERT, Section.GET_HTTPS_PSK, Collections.singletonList(Section.EMPTY.getValue()));
            arrayList.add(new Request<>(Method.GET_UPNP_INFO, N(wrapper)));
            arrayList.add(new Request<>(Method.GET_UPNP_STATUS, N(wrapper2)));
            arrayList.add(new Request<>(Method.GET_PUB_IP, N(wrapper3)));
            arrayList.add(new Request<>(Method.GET_UPNP_COMM_STATUS, N(wrapper4)));
            arrayList.add(new Request<>(Method.GET_UPNP_PSK, N(wrapper5)));
        }
        if (cameraComponent != null && cameraComponent.hasComponent(ComponentType.SIREN)) {
            arrayList.add(M(Method.GET_SIREN_STATUS, Module.SIREN, Section.EMPTY, Collections.emptyMap()));
        }
        return W1(arrayList);
    }

    public Request<MultipleRequest> J1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_WAKEUP_CONFIG, Module.WAKE_UP, Section.EMPTY, Collections.emptyMap()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> J2(InfLampType infLampType) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_INF_LAMP_TYPE, Module.IMAGE, Section.INF_LAMP, new InfLampTypeBean(infLampType.getValue())));
        return W1(arrayList);
    }

    public Request<MultipleRequest> J3(@Nullable CameraComponent cameraComponent) {
        return K3(cameraComponent, SoftResetType.FACTORY);
    }

    public Request<MultipleRequest> K(int i11, String str, Long l11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.EDIT_PATROL, Module.PATROL, Section.EDIT_PATROL, new MarkPointInfo(String.valueOf(i11), null, null, str, String.valueOf(l11))));
        return W1(arrayList);
    }

    public Request<MultipleRequest> K0() {
        return U1(new Request<>(Method.GET_LDC, new Wrapper(Module.IMAGE, Section.NAME, Section.SWITCH.getValue())));
    }

    public Request<MultipleRequest> K1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_WHITE_LAMP_CONFIG, Module.IMAGE, Section.NAME, Section.SWITCH.getValue()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> K2(DetectionInfo detectionInfo) {
        return U1(new Request<>(Method.SET_INTRUSION_DETECTION_CONFIG, new Wrapper(Module.INTRUSION_DETECTION, Section.DETECTION, detectionInfo)));
    }

    public Request<MultipleRequest> K3(@Nullable CameraComponent cameraComponent, @NonNull SoftResetType softResetType) {
        if (cameraComponent == null) {
            cameraComponent = new CameraComponent(new ArrayList());
        }
        return U1(new Request<>(Method.SOFT_RESET, (cameraComponent.isBatCamera() || (cameraComponent.getComponent(ComponentType.SYSTEM) >= 4)) ? new Wrapper(Module.SYSTEM, Section.SOFT_RESET, new SoftResetParams(softResetType.getValue())) : new Wrapper(Module.SYSTEM, Section.SOFT_RESET, Collections.emptyMap())));
    }

    public Request<MultipleRequest> L() {
        return U1(new Request<>(Method.FORMAT_SD_CARD, new Wrapper(Module.HARD_DISK_MANAGE, Section.HARD_DISK_FORMAT, "1")));
    }

    public Request<MultipleRequest> L0() {
        return U1(new Request<>(Method.GET_LENS_MASK_CONFIG, new Wrapper(Module.LENS_MASK, Section.NAME, Collections.singletonList(Section.LENS_MASK_INFO.getValue()))));
    }

    public Request<MultipleRequest> L1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_WHITELAMP_CAPABILITY, Module.IMAGE_CAPABILITY, Section.NAME, Section.WHITE_LAMP.getValue()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> L2(ArmScheduleInfo armScheduleInfo) {
        return U1(new Request<>(Method.SET_INTRUSION_DETECTION_SCHEDULE, new Wrapper(Module.INTRUSION_DETECTION, Section.ARMING_SCHEDULE, armScheduleInfo)));
    }

    public Request<MultipleRequest> L3() {
        return U1(new Request<>(Method.START_FIRMWARE_UPGRADE, new Wrapper(Module.CLOUD_CONFIG, Section.FIRMWARE_DOWNLOAD, Section.EMPTY.getValue())));
    }

    protected <T> Request<Wrappers> M(Method method, Module module, Section section, T t11) {
        return new Request<>(method, N(new Wrapper<>(module, section, t11)));
    }

    public Request<MultipleRequest> M0() {
        return U1(new Request<>(Method.GET_LINE_CROSSING_DETECTION_CONFIG, new Wrapper(Module.LINE_CROSSING_DETECTION, Section.NAME, Arrays.asList(Section.DETECTION.getValue(), Section.ARMING_SCHEDULE.getValue()))));
    }

    public Request<MultipleRequest> M1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_WHITELAMP_STATUS, Module.IMAGE, Section.GET_WTL_STATUS, Collections.singletonList(Section.EMPTY.getValue())));
        return W1(arrayList);
    }

    public Request<Wrapper> M2(String str) {
        return new Request<>(Method.SET_LANGUAGE, new Wrapper(Module.LANGUAGE, Section.EMPTY, str));
    }

    public Request<MultipleRequest> M3() {
        return U1(new Request<>(Method.START_PANORAMA_VIEW, new Wrapper(Module.PANORAMA_VIEW, Section.MOVE_START, Collections.emptyMap())));
    }

    protected <T> Wrappers N(Wrapper<T> wrapper) {
        return new Wrappers(Collections.singletonList(wrapper));
    }

    public Request<MultipleRequest> N0() {
        return U1(new Request<>(Method.GET_LINE_CROSSING_DETECTION_REGION, new Wrapper(Module.LINE_CROSSING_DETECTION, Section.TABLE, Collections.singletonList(Section.REGION_INFO.getValue()))));
    }

    public Request<MultipleRequest> N1(Date date, Date date2) {
        return U1(new Request<>(Method.SEARCH_DATE_WITH_VIDEO, new Wrapper(Module.PLAYBACK, Section.PLAYBACK_DATE_FILTER, new YearlyPlaybackFilter(this.f90459a.format(date), this.f90459a.format(date2)))));
    }

    public Request<MultipleRequest> N2(boolean z11) {
        return U1(new Request<>(Method.SET_LDC, new Wrapper(Module.IMAGE, Section.SWITCH, new ImageFlip(z11 ? "on" : "off"))));
    }

    public Request<MultipleRequest> N3() {
        return U1(new Request<>(Method.CRUISE_STOP, new Wrapper(Module.MOTOR, Section.CRUISE_STOP, Section.EMPTY.getValue())));
    }

    public Request<MultipleRequest> O(CameraComponent cameraComponent) {
        ArrayList arrayList = new ArrayList();
        if (cameraComponent.isSupportLightFrequency()) {
            Method method = Method.GET_LIGHT_FREQUENCY_INFO;
            Module module = Module.IMAGE;
            arrayList.add(M(method, module, Section.NAME, Section.COMMON.getValue()));
            if (cameraComponent.isSupportLightFrequencyCapability()) {
                arrayList.add(M(Method.GET_LIGHT_FREQUENCY_CAPABILITY, module, Section.EMPTY, Collections.emptyMap()));
            }
        }
        if (cameraComponent.hasComponent(ComponentType.ACCOUNT)) {
            arrayList.add(new Request<>(Method.GET_THIRD_ACCOUNT, N(new Wrapper(Module.USER_MANAGEMENT, Section.NAME, Collections.singletonList(Section.THIRD_ACCOUNT.getValue())))));
        }
        if (cameraComponent.isSupportUpnp()) {
            arrayList.add(M(Method.GET_UPNP_INFO, Module.UPNPC, Section.NAME, Section.UPNPC_INFO.getValue()));
        }
        if (cameraComponent.getComponent(ComponentType.AUDIO) >= 2) {
            Module module2 = Module.AUDIO_CONFIG;
            Section section = Section.NAME;
            arrayList.add(new Request<>(Method.GET_AUDIO_CONFIG, N(new Wrapper(module2, section, new String[]{Section.RECORD_AUDIO.getValue()}))));
            Method method2 = Method.GET_VIDEO_CAPABILITY;
            Module module3 = Module.VIDEO_CAPABILITY;
            Section section2 = Section.VIDEO_MAIN;
            arrayList.add(M(method2, module3, section, section2.getValue()));
            arrayList.add(M(Method.GET_VIDEO_QUALITIES, Module.VIDEO, section, Collections.singletonList(section2.getValue())));
        }
        return W1(arrayList);
    }

    public Request<MultipleRequest> O0() {
        return U1(new Request<>(Method.GET_VIDEO_QUALITIES, new Wrapper(Module.VIDEO, Section.NAME, Collections.singletonList(Section.VIDEO_MAIN.getValue()))));
    }

    public Request<MultipleRequest> O1(AbsoluteMoveInfo absoluteMoveInfo) {
        return U1(new Request<>(Method.PANORAMIC_POSITION, new Wrapper(Module.PANORAMA_VIEW, Section.GOTO_POSITION, absoluteMoveInfo)));
    }

    public Request<MultipleRequest> O2(String str) {
        return U1(new Request<>(Method.SET_LED_STATUS, new Wrapper(Module.LED, Section.CONFIG, new LedStatus(str))));
    }

    public Request<MultipleRequest> O3() {
        return U1(new Request<>(Method.STOP_MOVE, new Wrapper(Module.MOTOR, Section.STOP, Section.EMPTY.getValue())));
    }

    public Request<MultipleRequest> P() {
        return U1(new Request<>(Method.GET_AES_ENCRYPT_KEY, new Wrapper(Module.CERT, Section.GET_AES_KEY, Collections.emptyMap())));
    }

    public Request<MultipleRequest> P0() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Section.DETECTION.getValue());
        arrayList.add(M(Method.GET_MEOW_DETECTION_CONFIG, Module.MEOW_DETECTION, Section.NAME, arrayList2));
        return W1(arrayList);
    }

    public Request<MultipleRequest> P1(CameraComponent cameraComponent) {
        ArrayList arrayList = new ArrayList();
        if (cameraComponent.isSupportPatrol()) {
            Module module = Module.PATROL;
            Wrapper wrapper = new Wrapper(module, Section.GET_PATROL_INFO, new MarkPointInfo());
            Wrapper wrapper2 = new Wrapper(module, Section.GET_PATROL_STATUS, new EmptyModel());
            Wrapper wrapper3 = new Wrapper(module, Section.GET_PATROL_ACTION, new EmptyModel());
            arrayList.add(new Request<>(Method.GET_PATROL_INFO, N(wrapper)));
            arrayList.add(new Request<>(Method.GET_PATROL_STATUS, N(wrapper2)));
            arrayList.add(new Request<>(Method.GET_PATROL_ACTION, N(wrapper3)));
        }
        if (cameraComponent.isSupportQuickResponse()) {
            Method method = Method.GET_QUICK_RESP_CAPABILITY;
            Module module2 = Module.QUICK_RESP;
            arrayList.add(M(method, module2, Section.NAME, Collections.singletonList(Section.CAPABILITY.getValue())));
            arrayList.add(M(Method.GET_QUICK_RESP_LIST, module2, Section.TABLE, Collections.singletonList(Section.QUICK_RESP_AUDIO.getValue())));
        }
        return W1(arrayList);
    }

    public Request<MultipleRequest> P2(LensMaskInfo lensMaskInfo) {
        return W1(Collections.singletonList(new Request(Method.SET_LENS_MASK_CONFIG, N(new Wrapper(Module.LENS_MASK, Section.LENS_MASK_INFO, lensMaskInfo)))));
    }

    public Request<MultipleRequest> P3() {
        return U1(new Request<>(Method.STOP_PANORAMA_VIEW, new Wrapper(Module.PANORAMA_VIEW, Section.MOVE_STOP, Collections.emptyMap())));
    }

    public Request<MultipleRequest> Q() {
        return U1(new Request<>(Method.GET_ALERT_CONFIG, new Wrapper(Module.MSG_ALARM, Section.EMPTY, new AlarmConfigRequest())));
    }

    public Request<MultipleRequest> Q0() {
        Module module = Module.MOTION_DETECTION;
        return V1(new Request<>(Method.GET_DETECTION_CONFIG, new Wrappers(Arrays.asList(new Wrapper(module, Section.NAME, Collections.singletonList(Section.MOTION_DET.getValue())), new Wrapper(module, Section.TABLE, Collections.singletonList(Section.REGION_INFO.getValue()))))));
    }

    public Request<Account> Q1(Account account) {
        if (!account.getHashed()) {
            account = Model.passwordDigest(account);
        }
        return new Request<>(Method.LOGIN, account);
    }

    public Request<MultipleRequest> Q2(LensMaskInfo lensMaskInfo) {
        return W1(Arrays.asList(new Request(Method.SET_LENS_MASK_CONFIG, N(new Wrapper(Module.LENS_MASK, Section.LENS_MASK_INFO, lensMaskInfo))), new Request(Method.SET_LED_STATUS, N(new Wrapper(Module.LED, Section.CONFIG, new LedStatus(lensMaskInfo.getEnabled().equals("on") ? "off" : "on"))))));
    }

    public Request<MultipleRequest> Q3() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.STOP_QUICK_RESP, Module.QUICK_RESP, Section.STOP_QUICK_RESP_AUDIO, EmptyModel.INSTANCE.getInstance()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> R() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Section.DETECTION.getValue());
        arrayList.add(M(Method.GET_ALARM_DETECTION_CONFIG, Module.ALARM_DETECTION, Section.NAME, arrayList2));
        return W1(arrayList);
    }

    public Request<MultipleRequest> R0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_MOTOR_ANGLE_RANGE, Module.PANORAMA_VIEW, Section.GET_ANGLE_RANGE, Collections.emptyMap()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> R1(ACTION action) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.MANUAL_FLOOD_LIGHT_OP, Module.FLOODLIGHT, Section.MANUAL_FLOOD_OP, new FloodLightOpBean(action.getValue())));
        return W1(arrayList);
    }

    public Request<MultipleRequest> R2(String str) {
        return U1(new Request<>(Method.SET_LIGHT_FREQUENCY_INFO, new Wrapper(Module.IMAGE, Section.COMMON, new Light(str, null))));
    }

    public Request<MultipleRequest> R3() {
        return U1(new Request<>(Method.TEST_USR_DEF_AUDIO, new Wrapper(Module.MSG_ALARM, Section.TEST_USR_DEF_AUDIO, new TestUsrDefAudio("stop"))));
    }

    public Request<MultipleRequest> S() {
        return U1(new Request<>(Method.GET_ALERT_PLAN, new Wrapper(Module.MSG_ALARM_PLAN, Section.NAME, Collections.singletonList(Section.MSG_ALARM_PLAN.getValue()))));
    }

    public Request<MultipleRequest> S0() {
        return U1(new Request<>(Method.GET_MSG_PUSH_CONFIG, new Wrapper(Module.MSG_PUSH, Section.NAME, Collections.singletonList(Section.MSG_PUSH_INFO.getValue()))));
    }

    public Request<MultipleRequest> S1(ACTION action) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.MANUAL_FLOOD_LIGHT_OP, Module.FLOODLIGHT, Section.MANUAL_FLOOD_OP, new FloodLightOpBean(action.getValue())));
        return W1(arrayList);
    }

    public Request<MultipleRequest> S2(DetectionInfo detectionInfo) {
        return U1(new Request<>(Method.SET_LINE_CROSSING_DETECTION_CONFIG, new Wrapper(Module.LINE_CROSSING_DETECTION, Section.DETECTION, detectionInfo)));
    }

    public Request<MultipleRequest> S3(String str, boolean z11) {
        return U1(new Request<>(Method.TEST_USR_DEF_AUDIO, new Wrapper(Module.MSG_ALARM, Section.TEST_USR_DEF_AUDIO, new TestUsrDefAudio(str, z11 ? "1" : "0"))));
    }

    public Request<MultipleRequest> T() {
        return U1(new Request<>(Method.GET_ALERT_CONFIG, new Wrapper(Module.MSG_ALARM, Section.NAME, Collections.singletonList(Section.MSG_ALARM_INFO.getValue()))));
    }

    public Request<MultipleRequest> T0() {
        return U1(new Request<>(Method.GET_MSG_PUSH_EVENT_LIST, new Wrapper(Module.MSG_PUSH, Section.TABLE, Section.MSG_PUSH_EVENT.getValue())));
    }

    public Request<MultipleRequest> T1(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        map.put("file_1", new UsrDefFile(str, str2));
        arrayList.add(map);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(M(Method.MODIFY_USR_DEF_AUDIO, Module.MSG_ALARM, Section.MODIFY_USR_AUDIO, arrayList));
        return W1(arrayList2);
    }

    public Request<MultipleRequest> T2(ArmScheduleInfo armScheduleInfo) {
        return U1(new Request<>(Method.SET_LINE_CROSSING_DETECTION_SCHEDULE, new Wrapper(Module.LINE_CROSSING_DETECTION, Section.ARMING_SCHEDULE, armScheduleInfo)));
    }

    public Request<MultipleRequest> T3(String str, String str2) {
        return U1(new Request<>(Method.VERIFY_THIRD_ACCOUNT, new Wrapper(Module.USER_MANAGEMENT, Section.VERIFY_THIRD_ACCOUNT, new AccountInfo(str, str2))));
    }

    public Request<MultipleRequest> U() {
        return U1(new Request<>(Method.GET_ALERT_EVENT_TYPE, new Wrapper(Module.MSG_ALARM, Section.TABLE, Section.MSG_ALARM_TYPE.getValue())));
    }

    public Request<MultipleRequest> U0() {
        return U1(new Request<>(Method.GET_MSG_PUSH_PLAN, new Wrapper(Module.MSG_PUSH_PLAN, Section.NAME, Collections.singletonList(Section.MSG_PUSH_PLAN.getValue()))));
    }

    protected Request<MultipleRequest> U1(Request<Wrapper> request) {
        return V1(new Request<>(request.getMethod(), new Wrappers(Collections.singletonList(request.getParams()))));
    }

    public Request<MultipleRequest> U2(LocationInfo locationInfo) {
        return V1(new Request<>(Method.SET_DEVICE_LOCATION, N(new Wrapper(Module.SYSTEM, Section.SYS, locationInfo))));
    }

    public Request<MultipleRequest> V() {
        return U1(new Request<>(Method.GET_ALERT_TYPE_LIST, new Wrapper(Module.MSG_ALARM, Section.NAME, Section.ALERT_TYPE.getValue())));
    }

    public Request<MultipleRequest> V0() {
        ArrayList arrayList = new ArrayList();
        Module module = Module.NETWORK;
        arrayList.add(new Request<>(Method.GET_CONNECTION_TYPE, N(new Wrapper(module, Section.GET_NETWORK_INFO, Collections.singletonList(Section.EMPTY.getValue())))));
        arrayList.add(new Request<>(Method.GET_DEVICE_IP_ADDRESS, N(new Wrapper(module, Section.NAME, Collections.singletonList(Section.WAN.getValue())))));
        return W1(arrayList);
    }

    protected Request<MultipleRequest> V1(Request<Wrappers> request) {
        return W1(Collections.singletonList(request));
    }

    public Request<MultipleRequest> V2(boolean z11) {
        return U1(new Request<>(Method.SET_CIRCULAR_RECORDING_CONFIG, new Wrapper(Module.HARD_DISK_MANAGE, Section.HARD_DISK_LOOP, new HardDiskLoop(z11 ? "on" : "off"))));
    }

    public Request<MultipleRequest> W(CameraComponent cameraComponent) {
        ArrayList arrayList = new ArrayList();
        Module module = Module.MOTION_DETECTION;
        Section section = Section.NAME;
        arrayList.add(new Request<>(Method.GET_DETECTION_CONFIG, N(new Wrapper(module, section, Collections.singletonList(Section.MOTION_DET.getValue())))));
        if (cameraComponent.isSupportLineCrossingDetection()) {
            arrayList.add(new Request<>(Method.GET_LINE_CROSSING_DETECTION_CONFIG, N(new Wrapper(Module.LINE_CROSSING_DETECTION, section, Arrays.asList(Section.DETECTION.getValue(), Section.ARMING_SCHEDULE.getValue())))));
        }
        if (cameraComponent.isSupportIntrusionDetection()) {
            arrayList.add(new Request<>(Method.GET_INTRUSION_DETECTION_CONFIG, N(new Wrapper(Module.INTRUSION_DETECTION, section, Arrays.asList(Section.DETECTION.getValue(), Section.ARMING_SCHEDULE.getValue())))));
        }
        if (cameraComponent.isSupportTamperDetection()) {
            arrayList.add(new Request<>(Method.GET_TAMPER_DETECTION_CONFIG, N(new Wrapper(Module.TAMPER_DETECTION, section, Collections.singletonList(Section.TAMPER_DET.getValue())))));
        }
        if (cameraComponent.isSupportBabyCry()) {
            arrayList.add(b());
        }
        if (cameraComponent.isSupportPersonDetection()) {
            arrayList.add(d());
        }
        if (cameraComponent.isSupportPetDetection()) {
            arrayList.add(new Request<>(Method.GET_PET_DETECTION_CONFIG, N(new Wrapper(Module.PET_DETECTION, section, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        if (cameraComponent.isSupportVehicleDetection()) {
            arrayList.add(new Request<>(Method.GET_VEHICLE_DETECTION_CONFIG, N(new Wrapper(Module.VEHICLE_DETECTION, section, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        if (cameraComponent.isSupportAlarmDetection()) {
            arrayList.add(new Request<>(Method.GET_ALARM_DETECTION_CONFIG, N(new Wrapper(Module.ALARM_DETECTION, section, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        if (cameraComponent.isSupportBarkDetection()) {
            arrayList.add(new Request<>(Method.GET_BARK_DETECTION_CONFIG, N(new Wrapper(Module.BARK_DETECTION, section, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        if (cameraComponent.isSupportMeowDetection()) {
            arrayList.add(new Request<>(Method.GET_MEOW_DETECTION_CONFIG, N(new Wrapper(Module.MEOW_DETECTION, section, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        if (cameraComponent.isSupportGlassDetection()) {
            arrayList.add(new Request<>(Method.GET_GLASS_DETECTION_CONFIG, N(new Wrapper(Module.GLASS_DETECTION, section, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        if (cameraComponent.isSupportExpressDetection()) {
            arrayList.add(new Request<>(Method.GET_EXPRESSION_DETECTION_CONFIG, N(new Wrapper(Module.EXPRESSION_DETECTION, section, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        if (cameraComponent.isSupportHprDetection()) {
            arrayList.add(new Request<>(Method.GET_HPR_DETECTION_CONFIG, N(new Wrapper(Module.HPR_DETECTION, section, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        if (cameraComponent.isSupportPackageDetection()) {
            arrayList.add(new Request<>(Method.GET_PACKAGE_DETECTION_CONFIG, N(new Wrapper(Module.PACKAGE_DETECTION, section, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        return W1(arrayList);
    }

    public Request<MultipleRequest> W0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_NIGHT_VISION_CAPABILITY, Module.IMAGE_CAPABILITY, Section.NAME, Section.SUPPLEMENT_LAMP.getValue()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> W1(List<Request<Wrappers>> list) {
        return new Request<>(Method.MULTIPLE_REQUEST, new MultipleRequest(list));
    }

    public Request<MultipleRequest> W2(boolean z11, int i11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_MEOW_DETECTION_CONFIG, Module.MEOW_DETECTION, Section.DETECTION, new DetectionBean(z11, String.valueOf(i11))));
        return W1(arrayList);
    }

    public Request<MultipleRequest> X() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_ANTI_THEFT_ENABLE, Module.ANTI_THEFT, Section.EMPTY, Collections.emptyMap()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> X0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_NIGHT_VISION_MODE_CONFIG, Module.IMAGE, Section.NAME, Section.SWITCH.getValue()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> X1(String str, boolean z11) {
        return U1(new Request<>(Method.PLAY_QUICK_RESP, new Wrapper(Module.QUICK_RESP, Section.PLAY_QUICK_RESP_AUDIO, new PlayUsrDefAudio(str, z11 ? "1" : "0"))));
    }

    public Request<MultipleRequest> X2(MicroPhoneInfo microPhoneInfo) {
        return U1(new Request<>(Method.SET_MICROPHONE_VOLUME, new Wrapper(Module.AUDIO_CONFIG, Section.MICROPHONE, microPhoneInfo)));
    }

    public Request<MultipleRequest> Y() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_ANTI_THEFT_STATUS, Module.ANTI_THEFT, Section.GET_ANTI_THEFT_STATUS, Section.EMPTY));
        return W1(arrayList);
    }

    public Request<MultipleRequest> Y0(boolean z11) {
        ArrayList arrayList = new ArrayList();
        if (z11) {
            arrayList.add(Section.OSD_LOGO.getValue());
        }
        arrayList.add(Section.OSD_DATE.getValue());
        arrayList.add(Section.OSD_WEEK.getValue());
        arrayList.add(Section.OSD_FONT.getValue());
        List listSingletonList = Collections.singletonList(Section.OSD_LABEL_INFO.getValue());
        Module module = Module.OSD;
        return V1(new Request<>(Method.GET_OSD, new Wrappers(Arrays.asList(new Wrapper(module, Section.NAME, arrayList), new Wrapper(module, Section.TABLE, listSingletonList)))));
    }

    public Request<MultipleRequest> Y1() {
        return U1(new Request<>(Method.REBOOT_DEVICE, new Wrapper(Module.SYSTEM, Section.REBOOT, Collections.emptyMap())));
    }

    public Request<MultipleRequest> Y2(MsgPushInfo msgPushInfo) {
        return U1(new Request<>(Method.SET_MSG_PUSH_CONFIG, new Wrapper(Module.MSG_PUSH, Section.MSG_PUSH_INFO, msgPushInfo)));
    }

    public Request<MultipleRequest> Z() {
        return U1(new Request<>(Method.GET_AUDIO_CONFIG, new Wrapper(Module.AUDIO_CONFIG, Section.NAME, new String[]{Section.SPEAKER_ALGO.getValue(), Section.MICROPHONE_ALGO.getValue()})));
    }

    public Request<MultipleRequest> Z0() {
        return U1(new Request<>(Method.GET_P2P_SHARE_PWD, new Wrapper(Module.USER_MANAGEMENT, Section.GET_P2P_SHARE_PWD, Collections.emptyMap())));
    }

    public Request<MultipleRequest> Z1() {
        return U1(new Request<>(Method.RESET, new Wrapper(Module.SYSTEM, Section.RESET, Collections.emptyMap())));
    }

    public Request<MultipleRequest> Z2(ArrayList<PushEventItem> arrayList) {
        return U1(new Request<>(Method.SET_MSG_PUSH_EVENT_LIST, new Wrapper(Module.MSG_PUSH, Section.MSG_PUSH_EVENT, arrayList)));
    }

    public Request<MultipleRequest> a0() {
        return U1(new Request<>(Method.GET_AUDIO_CONFIG, new Wrapper(Module.AUDIO_CONFIG, Section.NAME, new String[]{Section.SPEAKER.getValue(), Section.MICROPHONE.getValue()})));
    }

    public Request<MultipleRequest> a1() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Section.DETECTION.getValue());
        arrayList.add(M(Method.GET_PACKAGE_DETECTION_CONFIG, Module.PACKAGE_DETECTION, Section.NAME, arrayList2));
        return W1(arrayList);
    }

    public Request<MultipleRequest> a2() {
        return U1(new Request<>(Method.RESET_CONFIG_ONLY, new Wrapper(Module.SYSTEM, Section.RESET_CONFIG_ONLY, Collections.emptyMap())));
    }

    public Request<MultipleRequest> a3(MsgPushPlanInfo msgPushPlanInfo) {
        return U1(new Request<>(Method.SET_MSG_PUSH_PLAN, new Wrapper(Module.MSG_PUSH_PLAN, Section.MSG_PUSH_PLAN, msgPushPlanInfo)));
    }

    public Request<MultipleRequest> b0() {
        return U1(new Request<>(Method.GET_FIRMWARE_AUTO_UPGRADE_CONFIG, new Wrapper(Module.AUTO_UPDATE, Section.NAME, Collections.singletonList(Section.COMMON.getValue()))));
    }

    public Request<MultipleRequest> b1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_PANORAMA_VIEW, Module.PANORAMA_VIEW, Section.GET_PANORAMA_VIEW, Collections.emptyMap()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> b2() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.REVERSE_WHITELAMP_STATUS, Module.IMAGE, Section.REVERSE_WTL_STATUS, Collections.singletonList(Section.EMPTY.getValue())));
        return W1(arrayList);
    }

    public Request<MultipleRequest> b3(NightMode nightMode) {
        return U1(new Request<>(Method.SET_DAY_NIGHT_MODE_CONFIG, new Wrapper(Module.IMAGE, Section.COMMON, new Light(null, nightMode.getRaw()))));
    }

    public Request<Wrappers> c() {
        return M(Method.GET_CLOUD_CONFIG, Module.CLOUD_CONFIG, Section.NAME, Collections.singletonList(Section.UPGRADE_INFO.getValue()));
    }

    public Request<MultipleRequest> c0() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Section.DETECTION.getValue());
        arrayList.add(M(Method.GET_BARK_DETECTION_CONFIG, Module.BARK_DETECTION, Section.NAME, arrayList2));
        return W1(arrayList);
    }

    public Request<MultipleRequest> c1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_PATROL_INFO, Module.PATROL, Section.GET_PATROL_INFO, new MarkPointInfo()));
        return W1(arrayList);
    }

    public Request<Wrapper> c2() {
        return new Request<>(Method.SCAN_WIFI_LIST, new Wrapper(Module.ON_BOARDING, Section.SCAN, Collections.emptyMap()));
    }

    public Request<MultipleRequest> c3(NightVisionMode nightVisionMode) {
        return U1(new Request<>(Method.SET_NIGHT_VISION_MODE_CONFIG, new Wrapper(Module.IMAGE, Section.SWITCH, nightVisionMode)));
    }

    public Request<MultipleRequest> d0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_CALIBRATED_PARAM, Module.PANORAMA_VIEW, Section.GET_CALIBRATED_PARAMS, Collections.emptyMap()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> d1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_PATROL_SCHEDULE, Module.PATROL, Section.GET_PATROL_SCHEDULE, new MarkPointInfo()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> d2(SetMsgAlarmInfo setMsgAlarmInfo) {
        return U1(new Request<>(Method.SET_ALERT_CONFIG, new Wrapper(Module.MSG_ALARM, Section.MSG_ALARM_INFO, setMsgAlarmInfo)));
    }

    public Request<MultipleRequest> d3(boolean z11, boolean z12, String str, boolean z13) {
        String str2 = z11 ? "on" : "off";
        String str3 = z12 ? "on" : "off";
        OsdElement osdElement = new OsdElement("0", "0", null, str2);
        OsdElement osdElement2 = new OsdElement("0", "0", null, "off");
        OsdElement osdElement3 = new OsdElement("0", (!z13 || z11) ? "500" : "0", str, str3);
        OsdFont osdFont = new OsdFont();
        Module module = Module.OSD;
        return V1(new Request<>(Method.SET_OSD, new Wrappers(Arrays.asList(new Wrapper(module, Section.OSD_DATE, osdElement), new Wrapper(module, Section.OSD_WEEK, osdElement2), new Wrapper(module, Section.OSD_FONT, osdFont), new Wrapper(module, Section.OSD_LABEL_INFO_FIRST, osdElement3)))));
    }

    public Request<Wrappers> e() {
        return M(Method.CHECK_FIRMWARE_VERSION_BY_CLOUD, Module.CLOUD_CONFIG, Section.FIRMWARE_NOTIFY, Section.EMPTY.getValue());
    }

    public Request<MultipleRequest> e0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_MOTOR_FOV, Module.PANORAMA_VIEW, Section.GET_FOV, Collections.emptyMap()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> e1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_PATROL_STATUS, Module.PATROL, Section.GET_PATROL_STATUS, new EmptyModel()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> e2(boolean z11, int i11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_ALARM_DETECTION_CONFIG, Module.ALARM_DETECTION, Section.DETECTION, new DetectionBean(z11, String.valueOf(i11))));
        return W1(arrayList);
    }

    public Request<MultipleRequest> e3(boolean z11) {
        return V1(new Request<>(Method.SET_OSD, new Wrappers(Collections.singletonList(new Wrapper(Module.OSD, Section.OSD_LOGO, new OsdElement("0", "9150", null, z11 ? "on" : "off"))))));
    }

    public Request<MultipleRequest> f0() {
        ArrayList arrayList = new ArrayList();
        Method method = Method.GET_CLOCK_STATUS;
        Module module = Module.SYSTEM;
        Section section = Section.NAME;
        arrayList.add(M(method, module, section, Section.CLOCK_STATUS.getValue()));
        arrayList.add(M(Method.GET_TIMEZONE, module, section, Section.BASIC.getValue()));
        arrayList.add(M(Method.GET_DST_RULE, module, section, Section.DST.getValue()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> f1() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Section.DETECTION.getValue());
        arrayList.add(M(Method.GET_PET_DETECTION_CONFIG, Module.PET_DETECTION, Section.NAME, arrayList2));
        return W1(arrayList);
    }

    public Request<MultipleRequest> f2(RingUpdateStatus ringUpdateStatus) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_ALARM_RING_STATUS, Module.RING, Section.EMPTY, ringUpdateStatus));
        return W1(arrayList);
    }

    public Request<MultipleRequest> f3(boolean z11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_PACKAGE_DETECTION_CONFIG, Module.PACKAGE_DETECTION, Section.DETECTION, new DetectionBean(z11, (String) null)));
        return W1(arrayList);
    }

    public Request<MultipleRequest> g0() {
        ArrayList arrayList = new ArrayList();
        Method method = Method.GET_CLOCK_STATUS;
        Module module = Module.SYSTEM;
        Section section = Section.NAME;
        arrayList.add(M(method, module, section, Section.CLOCK_STATUS.getValue()));
        arrayList.add(M(Method.GET_TIMEZONE, module, section, Section.BASIC.getValue()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> g1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_PIRDET_CAPABILITY, Module.PRI_DETECTION, Section.NAME, Section.PIR_CAPABILITY.getValue()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> g2(AlarmInfo alarmInfo) {
        return U1(new Request<>(Method.SET_ALERT_CONFIG, new Wrapper(Module.MSG_ALARM, Section.ALERT_INFO, alarmInfo)));
    }

    public Request<MultipleRequest> g3(PanoramaInfo panoramaInfo) {
        return U1(new Request<>(Method.SET_PANORAMA_VIEW, new Wrapper(Module.PANORAMA_VIEW, Section.SET_PANORAMA_VIEW, panoramaInfo)));
    }

    public Request<MultipleRequest> h0() {
        return U1(new Request<>(Method.GET_PRESET_CONFIG, new Wrapper(Module.PRESET, Section.NAME, new String[]{Section.PRESET.getValue()})));
    }

    public Request<MultipleRequest> h1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_PIRDET_CONFIG, Module.PRI_DETECTION, Section.NAME, Section.PIR_DET.getValue()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> h2(List<AlarmType> list) {
        return U1(new Request<>(Method.SET_ALERT_EVENT_TYPE, new Wrapper(Module.MSG_ALARM, Section.MSG_ALARM_TYPE, list)));
    }

    public Request<MultipleRequest> h3(PatrolScheduleBean patrolScheduleBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_PATROL_SCHEDULE, Module.PATROL, Section.SET_PATROL_SCHEDULE, patrolScheduleBean));
        return W1(arrayList);
    }

    public Request<MultipleRequest> i0() {
        return U1(new Request<>(Method.GET_APP_COMPONENT_LIST, new Wrapper(Module.APP_COMPONENT, Section.NAME, Section.APP_COMPONENT_LIST.getValue())));
    }

    public Request<MultipleRequest> i1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_PIR_SENSITIVITY, Module.PIR_VERIFY, Section.EMPTY, Collections.emptyMap()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> i2(AlarmPlanInfo alarmPlanInfo) {
        return U1(new Request<>(Method.SET_ALERT_PLAN, new Wrapper(Module.MSG_ALARM_PLAN, Section.MSG_ALARM_PLAN, alarmPlanInfo)));
    }

    public Request<MultipleRequest> i3(AllPatrolInfo allPatrolInfo) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_PATROL_SEQUENCE, Module.PATROL, Section.SET_PATROL_SEQUENCE, allPatrolInfo));
        return W1(arrayList);
    }

    public Request<Wrapper> j0() {
        return new Request<>(Method.GET_CONNECT_STATUS, new Wrapper(Module.ON_BOARDING, Section.GET_CONNECT_STATUS, Collections.emptyMap()));
    }

    public Request<MultipleRequest> j1() {
        ArrayList arrayList = new ArrayList();
        Method method = Method.GET_QUICK_RESP_CAPABILITY;
        Module module = Module.QUICK_RESP;
        arrayList.add(M(method, module, Section.NAME, Collections.singletonList(Section.CAPABILITY.getValue())));
        arrayList.add(M(Method.GET_QUICK_RESP_LIST, module, Section.TABLE, Collections.singletonList(Section.QUICK_RESP_AUDIO.getValue())));
        return W1(arrayList);
    }

    public Request<MultipleRequest> j2(@NonNull AlarmVolumeType alarmVolumeType) {
        return U1(new Request<>(Method.SET_ALERT_CONFIG, new Wrapper(Module.MSG_ALARM, Section.ALERT_INFO, new AlarmVolumeInfo(alarmVolumeType.getRaw(), null))));
    }

    public Request<MultipleRequest> j3(boolean z11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_PATROL_STATUS, Module.PATROL, Section.SET_PATROL_STATUS, new PatrolStatusBean((z11 ? Switch.ON : Switch.OFF).getValue())));
        return W1(arrayList);
    }

    public Request<MultipleRequest> k0() {
        ArrayList arrayList = new ArrayList();
        Module module = Module.COVER;
        Wrapper wrapper = new Wrapper(module, Section.NAME, Collections.singletonList(Section.COVER.getValue()));
        Wrapper wrapper2 = new Wrapper(module, Section.TABLE, Collections.singletonList(Section.REGION_INFO.getValue()));
        arrayList.add(new Request<>(Method.GET_COVER_CONFIG, N(wrapper)));
        arrayList.add(new Request<>(Method.GET_COVER_REGION, N(wrapper2)));
        return W1(arrayList);
    }

    public Request<MultipleRequest> k1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_QUICK_RESP_LIST, Module.QUICK_RESP, Section.TABLE, Collections.singletonList(Section.QUICK_RESP_AUDIO.getValue())));
        return W1(arrayList);
    }

    public Request<MultipleRequest> k2(CommonStatus commonStatus) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_ANTI_THEFT_ENABLE, Module.ANTI_THEFT, Section.CONFIG, commonStatus));
        return W1(arrayList);
    }

    public Request<MultipleRequest> k3(boolean z11, int i11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_PET_DETECTION_CONFIG, Module.PET_DETECTION, Section.DETECTION, new DetectionBean(z11, String.valueOf(i11))));
        return W1(arrayList);
    }

    public Request<MultipleRequest> l0(int i11, String str, int i12, int i13) {
        return U1(new Request<>(Method.SEARCH_VIDEO_OF_DAY, new Wrapper(Module.PLAYBACK, Section.PLAYBACK_TIME_FILTER, new DailyPlaybackFilter(i11, str, i12, i13))));
    }

    public Request<MultipleRequest> l1() {
        return U1(new Request<>(Method.GET_REBOOT, new Wrapper(Module.TIMING_REBOOT, Section.NAME, Collections.singletonList(Section.REBOOT.getValue()))));
    }

    public Request<MultipleRequest> l2(AutoUpdateInfo autoUpdateInfo) {
        return U1(new Request<>(Method.SET_FIRMWARE_AUTO_UPGRADE_CONFIG, new Wrapper(Module.AUTO_UPDATE, Section.COMMON, autoUpdateInfo)));
    }

    public Request<MultipleRequest> l3(PirDetectionConfig pirDetectionConfig) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_PIRDET_CONFIG, Module.PRI_DETECTION, Section.PIR_DET, pirDetectionConfig));
        return W1(arrayList);
    }

    public Request<MultipleRequest> m0(int i11, long j11, long j12, int i12, int i13) {
        return U1(new Request<>(Method.SEARCH_VIDEO_WITH_UTC, new Wrapper(Module.PLAYBACK, Section.PLAYBACK_TIME_FILTER_UTC, new DailyPlaybackUtcFilter(i11, j11, j12, i12, i13))));
    }

    public Request<MultipleRequest> m1() {
        return U1(new Request<>(Method.GET_RECORD_PLAN, new Wrapper(Module.RECORD_PLAN, Section.NAME, Collections.singletonList(Section.CHN1_CHANNEL.getValue()))));
    }

    public Request<MultipleRequest> m2(boolean z11, String str) {
        return y(j(z11, str));
    }

    public Request<MultipleRequest> m3(DetectionBean detectionBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_PIR_SENSITIVITY, Module.PIR_VERIFY, Section.EMPTY, detectionBean));
        return W1(arrayList);
    }

    public Request<MultipleRequest> n(List<CoverConfigRegion> list) {
        return y(m(list));
    }

    public Request<MultipleRequest> n0() {
        return U1(new Request<>(Method.GET_DAY_NIGHT_MODE_CONFIG, new Wrapper(Module.IMAGE, Section.NAME, Section.COMMON.getValue())));
    }

    public List<Request<Wrappers>> n1(MotionDetectConfig motionDetectConfig, Object obj, BatCamAlarmConfig batCamAlarmConfig, MsgPushInfo msgPushInfo, DetectionInfo detectionInfo, DetectionInfo detectionInfo2, TamperDetectConfig tamperDetectConfig, HumanRecognitionInfo humanRecognitionInfo, BabyCryingDetectionInfo babyCryingDetectionInfo, TargetTrackInfo targetTrackInfo, DetectionBean detectionBean, DetectionBean detectionBean2, DetectionBean detectionBean3, DetectionBean detectionBean4, DetectionBean detectionBean5, DetectionBean detectionBean6, DetectionBean detectionBean7, DetectionBean detectionBean8, List<PushEventItem> list, ArrayList<AlarmType> arrayList, DetectionBean detectionBean9) {
        ArrayList arrayList2 = new ArrayList();
        if (motionDetectConfig != null) {
            arrayList2.add(l(motionDetectConfig));
        }
        if (obj != null) {
            if (obj instanceof AlarmInfo) {
                arrayList2.add(f((AlarmInfo) obj));
            } else {
                arrayList2.add(g((SetMsgAlarmInfo) obj));
            }
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            arrayList2.add(i(arrayList));
        }
        if (batCamAlarmConfig != null) {
            arrayList2.add(M(Method.SET_ALARM_CONFIG, Module.MSG_ALARM, Section.EMPTY, batCamAlarmConfig));
        }
        if (msgPushInfo != null) {
            arrayList2.add(M(Method.SET_MSG_PUSH_CONFIG, Module.MSG_PUSH, Section.MSG_PUSH_INFO, msgPushInfo));
        }
        if (detectionInfo != null) {
            arrayList2.add(M(Method.SET_INTRUSION_DETECTION_CONFIG, Module.INTRUSION_DETECTION, Section.DETECTION, detectionInfo));
        }
        if (detectionInfo2 != null) {
            arrayList2.add(M(Method.SET_LINE_CROSSING_DETECTION_CONFIG, Module.LINE_CROSSING_DETECTION, Section.DETECTION, detectionInfo2));
        }
        if (tamperDetectConfig != null) {
            arrayList2.add(M(Method.SET_TAMPER_DETECTION_CONFIG, Module.TAMPER_DETECTION, Section.TAMPER_DET, tamperDetectConfig));
        }
        if (humanRecognitionInfo != null) {
            arrayList2.add(M(Method.SET_PERSON_DETECTION_CONFIG, Module.PEOPLE_DETECTION, Section.DETECTION, humanRecognitionInfo));
        }
        if (babyCryingDetectionInfo != null) {
            arrayList2.add(M(Method.SET_BCD_CONFIG, Module.SOUND_DETECTION, Section.BABY_CRYING_DETECTION, babyCryingDetectionInfo));
        }
        if (targetTrackInfo != null) {
            arrayList2.add(M(Method.SET_TARGET_TRACK_CONFIG, Module.TARGET_TRACK, Section.TARGET_TRACK_INFO, targetTrackInfo));
        }
        if (detectionBean != null) {
            arrayList2.add(M(Method.SET_PET_DETECTION_CONFIG, Module.PET_DETECTION, Section.DETECTION, detectionBean));
        }
        if (detectionBean3 != null) {
            arrayList2.add(M(Method.SET_MEOW_DETECTION_CONFIG, Module.MEOW_DETECTION, Section.DETECTION, detectionBean3));
        }
        if (detectionBean2 != null) {
            arrayList2.add(M(Method.SET_BARK_DETECTION_CONFIG, Module.BARK_DETECTION, Section.DETECTION, detectionBean2));
        }
        if (detectionBean4 != null) {
            arrayList2.add(M(Method.SET_GLASS_DETECTION_CONFIG, Module.GLASS_DETECTION, Section.DETECTION, detectionBean4));
        }
        if (detectionBean5 != null) {
            arrayList2.add(M(Method.SET_ALARM_DETECTION_CONFIG, Module.ALARM_DETECTION, Section.DETECTION, detectionBean5));
        }
        if (detectionBean6 != null) {
            arrayList2.add(M(Method.SET_VEHICLE_DETECTION_CONFIG, Module.VEHICLE_DETECTION, Section.DETECTION, detectionBean6));
        }
        if (detectionBean7 != null) {
            arrayList2.add(M(Method.SET_EXPRESSION_DETECTION_CONFIG, Module.EXPRESSION_DETECTION, Section.DETECTION, detectionBean7));
        }
        if (detectionBean8 != null) {
            arrayList2.add(M(Method.SET_HPR_DETECTION_CONFIG, Module.HPR_DETECTION, Section.DETECTION, detectionBean8));
        }
        if (detectionBean9 != null) {
            arrayList2.add(M(Method.SET_PACKAGE_DETECTION_CONFIG, Module.PACKAGE_DETECTION, Section.DETECTION, detectionBean9));
        }
        if (list != null && !list.isEmpty()) {
            arrayList2.add(M(Method.SET_MSG_PUSH_EVENT_LIST, Module.MSG_PUSH, Section.MSG_PUSH_EVENT, list));
        }
        return arrayList2;
    }

    public Request<MultipleRequest> n2(boolean z11, int i11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_BARK_DETECTION_CONFIG, Module.BARK_DETECTION, Section.DETECTION, new DetectionBean(z11, String.valueOf(i11))));
        return W1(arrayList);
    }

    public Request<MultipleRequest> n3(List<String> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(new SingleChildCameraDeviceId(it.next()));
        }
        arrayList.add(M(Method.SET_PRE_WAKEUP, Module.PRE_WAKEUP, Section.CHILD_DEVICE_LIST, arrayList2));
        return W1(arrayList);
    }

    public Request<MultipleRequest> o(Map<String, List<IntrusionDetectionRegion>> map) {
        return U1(new Request<>(Method.ADD_INTRUSION_DETECTION_REGION, new Wrapper(Module.INTRUSION_DETECTION, Section.ADD_REGIONS, map)));
    }

    public Request<MultipleRequest> o0(CameraComponent cameraComponent) {
        ArrayList arrayList = new ArrayList();
        if (cameraComponent.hasComponent(ComponentType.DETECTION)) {
            arrayList.add(new Request<>(Method.GET_DETECTION_CONFIG, N(new Wrapper(Module.MOTION_DETECTION, Section.NAME, Collections.singletonList(Section.MOTION_DET.getValue())))));
        }
        if (cameraComponent.hasComponent(ComponentType.ALERT)) {
            arrayList.add(new Request<>(Method.GET_ALERT_CONFIG, N(new Wrapper(Module.MSG_ALARM, Section.NAME, Collections.singletonList(Section.MSG_ALARM_INFO.getValue())))));
        }
        if (cameraComponent.isSupportMsgPush()) {
            arrayList.add(new Request<>(Method.GET_MSG_PUSH_CONFIG, N(new Wrapper(Module.MSG_PUSH, Section.NAME, Collections.singletonList(Section.MSG_PUSH_INFO.getValue())))));
        }
        if (cameraComponent.isSupportPersonDetection()) {
            arrayList.add(d());
        }
        if (cameraComponent.isSupportBabyCry()) {
            arrayList.add(b());
        }
        if (cameraComponent.hasComponent(ComponentType.TARGET_TRACK)) {
            arrayList.add(new Request<>(Method.GET_TARGET_TRACK_CONFIG, N(new Wrapper(Module.TARGET_TRACK, Section.NAME, Collections.singletonList(Section.TARGET_TRACK_INFO.getValue())))));
        }
        if (cameraComponent.isSupportPetDetection()) {
            arrayList.add(new Request<>(Method.GET_PET_DETECTION_CONFIG, N(new Wrapper(Module.PET_DETECTION, Section.NAME, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        if (cameraComponent.isSupportVehicleDetection()) {
            arrayList.add(new Request<>(Method.GET_VEHICLE_DETECTION_CONFIG, N(new Wrapper(Module.VEHICLE_DETECTION, Section.NAME, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        if (cameraComponent.isSupportAlarmDetection()) {
            arrayList.add(new Request<>(Method.GET_ALARM_DETECTION_CONFIG, N(new Wrapper(Module.ALARM_DETECTION, Section.NAME, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        if (cameraComponent.isSupportBarkDetection()) {
            arrayList.add(new Request<>(Method.GET_BARK_DETECTION_CONFIG, N(new Wrapper(Module.BARK_DETECTION, Section.NAME, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        if (cameraComponent.isSupportMeowDetection()) {
            arrayList.add(new Request<>(Method.GET_MEOW_DETECTION_CONFIG, N(new Wrapper(Module.MEOW_DETECTION, Section.NAME, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        if (cameraComponent.isSupportGlassDetection()) {
            arrayList.add(new Request<>(Method.GET_GLASS_DETECTION_CONFIG, N(new Wrapper(Module.GLASS_DETECTION, Section.NAME, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        if (cameraComponent.isSupportExpressDetection()) {
            arrayList.add(new Request<>(Method.GET_EXPRESSION_DETECTION_CONFIG, N(new Wrapper(Module.EXPRESSION_DETECTION, Section.NAME, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        if (cameraComponent.isSupportHprDetection()) {
            arrayList.add(new Request<>(Method.GET_HPR_DETECTION_CONFIG, N(new Wrapper(Module.HPR_DETECTION, Section.NAME, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        if (cameraComponent.isSupportPackageDetection()) {
            arrayList.add(new Request<>(Method.GET_PACKAGE_DETECTION_CONFIG, N(new Wrapper(Module.PACKAGE_DETECTION, Section.NAME, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        return W1(arrayList);
    }

    public Request<MultipleRequest> o1(AlarmPlanInfo alarmPlanInfo, BatCamAlarmPlan batCamAlarmPlan, MsgPushPlanInfo msgPushPlanInfo, ArmScheduleInfo armScheduleInfo, ArmScheduleInfo armScheduleInfo2) {
        ArrayList arrayList = new ArrayList();
        if (alarmPlanInfo != null) {
            arrayList.add(h(alarmPlanInfo));
        }
        if (batCamAlarmPlan != null) {
            arrayList.add(M(Method.SET_ALARM_PLAN, Module.MSG_ALARM_PLAN, Section.EMPTY, batCamAlarmPlan));
        }
        if (msgPushPlanInfo != null) {
            arrayList.add(M(Method.SET_MSG_PUSH_PLAN, Module.MSG_PUSH_PLAN, Section.MSG_PUSH_PLAN, msgPushPlanInfo));
        }
        if (armScheduleInfo != null) {
            arrayList.add(M(Method.SET_INTRUSION_DETECTION_SCHEDULE, Module.INTRUSION_DETECTION, Section.ARMING_SCHEDULE, armScheduleInfo));
        }
        if (armScheduleInfo2 != null) {
            arrayList.add(M(Method.SET_LINE_CROSSING_DETECTION_SCHEDULE, Module.LINE_CROSSING_DETECTION, Section.ARMING_SCHEDULE, armScheduleInfo2));
        }
        return W1(arrayList);
    }

    public Request<Wrapper> o2(String str) {
        return new Request<>(Method.SET_CLOUD_SERVER_TYPE, new Wrapper(Module.SERVER_TYPE, Section.EMPTY, str));
    }

    public Request<MultipleRequest> o3(ArrayList<QuickRespItem> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int i11 = 1;
        for (QuickRespItem quickRespItem : arrayList) {
            QuickRespItem quickRespItem2 = new QuickRespItem(quickRespItem.getId(), quickRespItem.getIndex(), quickRespItem.readOnly() ? null : quickRespItem.getName(), null, null);
            HashMap map = new HashMap();
            map.put("file_" + i11, quickRespItem2);
            arrayList2.add(map);
            i11++;
        }
        return U1(new Request<>(Method.SET_QUICK_RESP_LIST, new Wrapper(Module.QUICK_RESP, Section.QUICK_RESP_AUDIO, arrayList2)));
    }

    public Request<MultipleRequest> p(Map<String, List<LineCrossingDetectionRegion>> map) {
        return U1(new Request<>(Method.ADD_LINE_CROSSING_DETECTION_REGION, new Wrapper(Module.LINE_CROSSING_DETECTION, Section.ADD_REGIONS, map)));
    }

    public Request<MultipleRequest> p0() {
        return U1(new Request<>(Method.GET_DEVICE_INFO, new Wrapper(Module.DEVICE_INFO, Section.NAME, Collections.singletonList(Section.BASIC_INFO.getValue()))));
    }

    public Request<MultipleRequest> p1(List<MotionDetectRegion> list, Map<String, List<IntrusionDetectionRegion>> map, HashMap<String, List<LineCrossingDetectionRegion>> map2) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.add(a(list));
        }
        if (map != null) {
            arrayList.add(M(Method.ADD_INTRUSION_DETECTION_REGION, Module.INTRUSION_DETECTION, Section.ADD_REGIONS, map));
        }
        if (map2 != null) {
            arrayList.add(M(Method.ADD_LINE_CROSSING_DETECTION_REGION, Module.LINE_CROSSING_DETECTION, Section.ADD_REGIONS, map2));
        }
        return W1(arrayList);
    }

    public Request<MultipleRequest> p3(RebootInfo rebootInfo) {
        return U1(new Request<>(Method.SET_REBOOT, new Wrapper(Module.TIMING_REBOOT, Section.REBOOT, rebootInfo)));
    }

    public Request<MultipleRequest> q(List<MotionDetectRegion> list) {
        return U1(new Request<>(Method.ADD_DETECTION_REGION, Model.wrapper(list, Module.MOTION_DETECTION, Section.MOTION_DETECTION_ADD_REGION, Section.REGION_INFO.getValue())));
    }

    public Request<MultipleRequest> q0() {
        return U1(new Request<>(Method.GET_DIAGNOSE_MODE, new Wrapper(Module.SYSTEM, Section.NAME, Section.SYS.getValue())));
    }

    public Request<MultipleRequest> q1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_RING_PLAY, Module.RING, Section.EMPTY, Collections.emptyMap()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> q2(boolean z11) {
        return y(p2(new CoverConfig(z11)));
    }

    public Request<MultipleRequest> q3(boolean z11) {
        return U1(new Request<>(Method.SET_RECORD_AUDIO, new Wrapper(Module.AUDIO_CONFIG, Section.RECORD_AUDIO, new RecordAudioInfo(z11 ? "on" : "off"))));
    }

    public Request<MultipleRequest> r(int i11, String str, Long l11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.ADD_PATROL, Module.PATROL, Section.ADD_PATROL, new MarkPointInfo(String.valueOf(i11), null, null, str, String.valueOf(l11))));
        return W1(arrayList);
    }

    public Request<MultipleRequest> r0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_DN_SWITCH_MODE_CAPABILITY, Module.IMAGE_CAPABILITY, Section.NAME, Section.DN_SWITCH_MODE.getValue()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> r1() {
        ArrayList arrayList = new ArrayList();
        Method method = Method.GET_RING_TYPE_LIST;
        Module module = Module.RING;
        Section section = Section.EMPTY;
        arrayList.add(M(method, module, section, Collections.emptyMap()));
        arrayList.add(M(Method.GET_RING_SOUND_CONFIG, module, section, Collections.emptyMap()));
        arrayList.add(M(Method.GET_RING_PLAY, module, section, Collections.emptyMap()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> r2(String str) {
        SystemInfo systemInfo = new SystemInfo();
        systemInfo.setAlias(str);
        return U1(new Request<>(Method.SET_DEVICE_ALIAS, new Wrapper(Module.SYSTEM, Section.SYS, systemInfo)));
    }

    public Request<MultipleRequest> r3(RecordPlanInfo recordPlanInfo) {
        return U1(new Request<>(Method.SET_RECORD_PLAN, new Wrapper(Module.RECORD_PLAN, Section.CHN1_CHANNEL, recordPlanInfo)));
    }

    public Request<MultipleRequest> s(String str, String str2) {
        return U1(new Request<>(Method.CHANGE_ADMIN_PASSWORD, new Wrapper(Module.USER_MANAGEMENT, Section.CHANGE_ADMIN_PASSWORD, new AccountInfo(new Account("admin", a30.g.a(str), false), str2))));
    }

    public Request<MultipleRequest> s0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_DN_SWITCH_MODE_CONFIG, Module.IMAGE, Section.NAME, Section.DN_SWITCH_MODE.getValue()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> s1() {
        return V1(new Request<>(Method.GET_SD_CARD_STATUS, new Wrappers(Arrays.asList(new Wrapper(Module.HARD_DISK_MANAGE, Section.TABLE, Collections.singletonList(Section.HARD_DISK_INFO.getValue()))))));
    }

    public Request<MultipleRequest> s2(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            SystemInfo systemInfo = new SystemInfo();
            systemInfo.setAlias(str);
            arrayList.add(M(Method.SET_DEVICE_ALIAS, Module.SYSTEM, Section.SYS, systemInfo));
        }
        if (str2 != null) {
            SystemInfo systemInfo2 = new SystemInfo();
            systemInfo2.setAvatar(str2);
            arrayList.add(M(Method.SET_DEVICE_AVATAR, Module.SYSTEM, Section.SYS, systemInfo2));
        }
        return W1(arrayList);
    }

    public Request<MultipleRequest> s3(ResolutionType resolutionType) {
        return U1(new Request<>(Method.SET_RESOLUTION, new Wrapper(Module.VIDEO, Section.SET_RESOLUTION, new Resolution(resolutionType))));
    }

    public Request<MultipleRequest> t(MotionDetectConfig motionDetectConfig) {
        return y(l(motionDetectConfig));
    }

    public Request<MultipleRequest> t0() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Section.DETECTION.getValue());
        arrayList.add(M(Method.GET_EXPRESSION_DETECTION_CONFIG, Module.EXPRESSION_DETECTION, Section.NAME, arrayList2));
        return W1(arrayList);
    }

    public Request<MultipleRequest> t1() {
        return U1(new Request<>(Method.GET_SD_CARD_FORMAT_STATUS, new Wrapper(Module.HARD_DISK_MANAGE, Section.HARD_DISK_FORMAT_STATUS, DiskInfo.getSingletonDisk())));
    }

    public Request<MultipleRequest> t2(String str) {
        SystemInfo systemInfo = new SystemInfo();
        systemInfo.setAvatar(str);
        return U1(new Request<>(Method.SET_DEVICE_AVATAR, new Wrapper(Module.SYSTEM, Section.SYS, systemInfo)));
    }

    public Request<MultipleRequest> t3(RingStatus ringStatus) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Request(Method.SET_RING_PLAY.getValue(), new RingPlayModel(ringStatus)));
        return new Request<>(Method.MULTIPLE_REQUEST, new MultipleRequest((List<? extends Request<?>>) arrayList, true));
    }

    public Request<MultipleRequest> u(String str, String str2) {
        return U1(new Request<>(Method.CHANGE_THIRD_ACCOUNT, new Wrapper(Module.USER_MANAGEMENT, Section.CHANGE_THIRD_ACCOUNT, new AccountInfo(str, str2))));
    }

    public Request<MultipleRequest> u0() {
        return y(e(), c());
    }

    public Request<MultipleRequest> u1(CameraComponent cameraComponent) {
        ArrayList arrayList = new ArrayList();
        Module module = Module.HARD_DISK_MANAGE;
        arrayList.add(new Request<>(Method.GET_SD_CARD_STATUS, N(new Wrapper(module, Section.TABLE, Collections.singletonList(Section.HARD_DISK_INFO.getValue())))));
        if (cameraComponent.hasComponent(ComponentType.RECORD)) {
            arrayList.add(new Request<>(Method.GET_CIRCULAR_RECORDING_CONFIG, N(new Wrapper(module, Section.NAME, Collections.singletonList(Section.HARD_DISK_LOOP.getValue())))));
        }
        return W1(arrayList);
    }

    public Request<MultipleRequest> u2(boolean z11) {
        SystemInfo systemInfo = new SystemInfo();
        systemInfo.setDiagnoseMode(z11 ? "on" : "off");
        return U1(new Request<>(Method.SET_DIAGNOSE_MODE, new Wrapper(Module.SYSTEM, Section.SYS, systemInfo)));
    }

    public Request<MultipleRequest> u3(CommonSoundConfig commonSoundConfig) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_RING_SOUND_CONFIG, Module.RING, Section.CONFIG, commonSoundConfig));
        return W1(arrayList);
    }

    public Request<MultipleRequest> v(long j11) {
        return U1(new Request<>(Method.CHECK_DETECT_EVENT_STATE, new Wrapper(Module.PLAYBACK, Section.CHECK_DETECT_EVENT_STATE, new DetectEventRequestParam(j11))));
    }

    public Request<MultipleRequest> v0() {
        return U1(new Request<>(Method.GET_FIRMWARE_UPDATE_STATUS, new Wrapper(Module.CLOUD_CONFIG, Section.NAME, Section.UPGRADE_STATUS.getValue())));
    }

    public Request<MultipleRequest> v1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_TAPO_CARE_SERVICE_LIST, Module.TAPO_CARE, Section.NAME, Section.SERVICE_LIST.getValue()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> v2(DnSwitchMode dnSwitchMode) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_DN_SWITCH_MODE_CONFIG, Module.IMAGE, Section.DN_SWITCH_MODE, new DnSwitchModeConfig(dnSwitchMode.getValue())));
        return W1(arrayList);
    }

    public Request<MultipleRequest> v3(CommonStatus commonStatus) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_RING_STATUS, Module.RING, Section.CONFIG, commonStatus));
        return W1(arrayList);
    }

    public Request<MultipleRequest> w() {
        return U1(new Request<>(Method.CHECK_DIAGNOSE_STATUS, new Wrapper(Module.SYSTEM, Section.CHECK_DIAGNOSE_STATUS, "")));
    }

    public Request<MultipleRequest> w0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_FLOODLIGHT_CAPABILITY, Module.FLOODLIGHT, Section.NAME, Section.CAPABILITY.getValue()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> w1(CameraComponent cameraComponent) {
        ArrayList arrayList = new ArrayList();
        if (cameraComponent.hasComponent(ComponentType.SD_CARD)) {
            arrayList.add(new Request<>(Method.GET_SD_CARD_STATUS, N(new Wrapper(Module.HARD_DISK_MANAGE, Section.TABLE, Collections.singletonList(Section.HARD_DISK_INFO.getValue())))));
        }
        if (cameraComponent.hasComponent(ComponentType.RECORD)) {
            arrayList.add(new Request<>(Method.GET_CIRCULAR_RECORDING_CONFIG, N(new Wrapper(Module.HARD_DISK_MANAGE, Section.NAME, Collections.singletonList(Section.HARD_DISK_LOOP.getValue())))));
        }
        if (cameraComponent.hasComponent(ComponentType.LED)) {
            arrayList.add(new Request<>(Method.GET_LED_STATUS, N(new Wrapper(Module.LED, Section.NAME, Collections.singletonList(Section.CONFIG.getValue())))));
        }
        if (cameraComponent.hasComponent(ComponentType.TIME_ZONE)) {
            arrayList.add(new Request<>(Method.GET_TIMEZONE, N(new Wrapper(Module.SYSTEM, Section.NAME, Collections.singletonList(Section.BASIC.getValue())))));
        }
        ComponentType componentType = ComponentType.SYSTEM;
        if (cameraComponent.hasComponent(componentType) || cameraComponent.isSupportNightVision()) {
            arrayList.add(new Request<>(Method.GET_ROTATION_STATUS, N(new Wrapper(Module.IMAGE, Section.NAME, Collections.singletonList(Section.SWITCH.getValue())))));
        }
        if (cameraComponent.hasComponent(componentType) || cameraComponent.hasComponent(ComponentType.BAT_CAM_SYSTEM)) {
            Module module = Module.TIMING_REBOOT;
            Section section = Section.NAME;
            Wrapper wrapper = new Wrapper(module, section, Collections.singletonList(Section.REBOOT.getValue()));
            Wrapper wrapper2 = new Wrapper(Module.DEVICE_INFO, section, Collections.singletonList(Section.BASIC_INFO.getValue()));
            if (cameraComponent.hasComponent(componentType)) {
                arrayList.add(new Request<>(Method.GET_REBOOT, N(wrapper)));
            }
            arrayList.add(new Request<>(Method.GET_DEVICE_INFO, N(wrapper2)));
        }
        ComponentType componentType2 = ComponentType.VIDEO;
        if (cameraComponent.hasComponent(componentType2) && cameraComponent.getComponent(componentType2) >= 2) {
            Module module2 = Module.VIDEO;
            Section section2 = Section.NAME;
            Section section3 = Section.VIDEO_MAIN;
            arrayList.add(new Request<>(Method.GET_VIDEO_QUALITIES, N(new Wrapper(module2, section2, Collections.singletonList(section3.getValue())))));
            arrayList.add(new Request<>(Method.GET_VIDEO_CAPABILITY, N(new Wrapper(Module.VIDEO_CAPABILITY, section2, section3.getValue()))));
        }
        if (cameraComponent.isSupportSubscriptionService()) {
            arrayList.add(new Request<>(Method.GET_TAPO_CARE_SERVICE_LIST, N(new Wrapper(Module.TAPO_CARE, Section.NAME, Collections.singletonList(Section.SERVICE_LIST.getValue())))));
        }
        if (cameraComponent.isSupportWhitelampStatusV3()) {
            arrayList.add(M(Method.GET_WHITE_LAMP_CONFIG, Module.IMAGE, Section.SWITCH, Collections.emptyMap()));
        }
        if (cameraComponent.isSupportInfLamp()) {
            arrayList.add(M(Method.GET_INF_LAMP_CAPABILITY, Module.IMAGE_CAPABILITY, Section.NAME, Section.INFRARED_LAMP.getValue()));
        }
        cameraComponent.isSupportInfLampType();
        if (cameraComponent.isSupportDnSwitchMode()) {
            Method method = Method.GET_DN_SWITCH_MODE_CAPABILITY;
            Module module3 = Module.IMAGE_CAPABILITY;
            Section section4 = Section.NAME;
            Section section5 = Section.DN_SWITCH_MODE;
            arrayList.add(M(method, module3, section4, section5.getValue()));
            arrayList.add(M(Method.GET_DN_SWITCH_MODE_CONFIG, Module.IMAGE, section4, section5.getValue()));
        }
        if (cameraComponent.isSupportPatrol()) {
            Module module4 = Module.PATROL;
            Wrapper wrapper3 = new Wrapper(module4, Section.GET_PATROL_INFO, new MarkPointInfo());
            Wrapper wrapper4 = new Wrapper(module4, Section.GET_PATROL_STATUS, new EmptyModel());
            Wrapper wrapper5 = new Wrapper(module4, Section.GET_PATROL_ACTION, new EmptyModel());
            arrayList.add(new Request<>(Method.GET_PATROL_INFO, N(wrapper3)));
            arrayList.add(new Request<>(Method.GET_PATROL_STATUS, N(wrapper4)));
            arrayList.add(new Request<>(Method.GET_PATROL_ACTION, N(wrapper5)));
        }
        if (cameraComponent.isSupportAntiTheft()) {
            arrayList.add(M(Method.GET_ANTI_THEFT_ENABLE, Module.ANTI_THEFT, Section.EMPTY, Collections.emptyMap()));
        }
        if (cameraComponent.isSupportRing()) {
            Method method2 = Method.GET_RING_STATUS;
            Module module5 = Module.RING;
            Section section6 = Section.EMPTY;
            arrayList.add(M(method2, module5, section6, Collections.emptyMap()));
            arrayList.add(M(Method.GET_HUB_RING_STATUS, Module.HUB_RING, section6, Collections.emptyMap()));
        }
        return W1(arrayList);
    }

    public Request<MultipleRequest> w2(boolean z11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_EXPRESSION_DETECTION_CONFIG, Module.EXPRESSION_DETECTION, Section.DETECTION, new DetectionBean((z11 ? Switch.ON : Switch.OFF).getValue(), (String) null)));
        return W1(arrayList);
    }

    public Request<MultipleRequest> w3(@NonNull String str) {
        return V1(M(Method.SET_SHA1_PASSWORD, Module.SYSTEM, Section.SHA1_PASSWORD, str));
    }

    public Request<MultipleRequest> x() {
        return U1(new Request<>(Method.CHECK_RESET_WIFI, new Wrapper(Module.SYSTEM, Section.RESET_WIFI_SUPPORTED, Collections.emptyMap())));
    }

    public Request<MultipleRequest> x0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_FLOODLIGHT_CONFIG, Module.FLOODLIGHT, Section.NAME, Section.CONFIG.getValue()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> x1(CameraComponent cameraComponent) {
        ArrayList arrayList = new ArrayList();
        Module module = Module.LENS_MASK;
        Section section = Section.NAME;
        arrayList.add(new Request<>(Method.GET_LENS_MASK_CONFIG, N(new Wrapper(module, section, Collections.singletonList(Section.LENS_MASK_INFO.getValue())))));
        Module module2 = Module.MOTION_DETECTION;
        arrayList.add(new Request<>(Method.GET_DETECTION_CONFIG, new Wrappers(Arrays.asList(new Wrapper(module2, section, Collections.singletonList(Section.MOTION_DET.getValue())), new Wrapper(module2, Section.TABLE, Collections.singletonList(Section.REGION_INFO.getValue()))))));
        if (cameraComponent.isSupportCameraAlarm()) {
            arrayList.add(new Request<>(Method.GET_ALERT_CONFIG, N(new Wrapper(Module.MSG_ALARM, section, Collections.singletonList(Section.MSG_ALARM_INFO.getValue())))));
        }
        if (cameraComponent.isSupportBatCamAlarm()) {
            arrayList.add(M(Method.GET_ALARM_CONFIG, Module.MSG_ALARM, Section.EMPTY, Collections.emptyMap()));
        }
        if (cameraComponent.isSupportBatCamAlarmConnectHub()) {
            arrayList.add(M(Method.GET_HUB_ALARM_STATUS, Module.MSG_ALARM, Section.EMPTY, Collections.emptyMap()));
        }
        if (cameraComponent.isSupportLineCrossingDetection()) {
            arrayList.add(new Request<>(Method.GET_LINE_CROSSING_DETECTION_CONFIG, N(new Wrapper(Module.LINE_CROSSING_DETECTION, section, Arrays.asList(Section.DETECTION.getValue(), Section.ARMING_SCHEDULE.getValue())))));
        }
        if (cameraComponent.isSupportIntrusionDetection()) {
            arrayList.add(new Request<>(Method.GET_INTRUSION_DETECTION_CONFIG, N(new Wrapper(Module.INTRUSION_DETECTION, section, Arrays.asList(Section.DETECTION.getValue(), Section.ARMING_SCHEDULE.getValue())))));
        }
        if (cameraComponent.isSupportTamperDetection()) {
            arrayList.add(new Request<>(Method.GET_TAMPER_DETECTION_CONFIG, N(new Wrapper(Module.TAMPER_DETECTION, section, Collections.singletonList(Section.TAMPER_DET.getValue())))));
        }
        if (cameraComponent.isSupportNightVision()) {
            arrayList.add(new Request<>(Method.GET_NIGHT_VISION_CAPABILITY, N(new Wrapper(Module.IMAGE_CAPABILITY, section, Collections.singletonList(Section.SUPPLEMENT_LAMP.getValue())))));
            arrayList.add(M(Method.GET_NIGHT_VISION_MODE_CONFIG, Module.IMAGE, section, Section.SWITCH.getValue()));
        }
        if (cameraComponent.isSupportWhiteLampConfig()) {
            arrayList.add(M(Method.GET_WHITE_LAMP_CONFIG, Module.IMAGE, section, Section.SWITCH.getValue()));
        }
        arrayList.add(new Request<>(Method.GET_RECORD_PLAN, N(new Wrapper(Module.RECORD_PLAN, section, Collections.singletonList(Section.CHN1_CHANNEL.getValue())))));
        if (cameraComponent.isSupportBabyCry()) {
            arrayList.add(b());
        }
        if (cameraComponent.isSupportPersonDetection()) {
            arrayList.add(d());
        }
        if (cameraComponent.isSupportPetDetection()) {
            arrayList.add(new Request<>(Method.GET_PET_DETECTION_CONFIG, N(new Wrapper(Module.PET_DETECTION, section, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        if (cameraComponent.isSupportVehicleDetection()) {
            arrayList.add(new Request<>(Method.GET_VEHICLE_DETECTION_CONFIG, N(new Wrapper(Module.VEHICLE_DETECTION, section, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        if (cameraComponent.isSupportAlarmDetection()) {
            arrayList.add(new Request<>(Method.GET_ALARM_DETECTION_CONFIG, N(new Wrapper(Module.ALARM_DETECTION, section, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        if (cameraComponent.isSupportBarkDetection()) {
            arrayList.add(new Request<>(Method.GET_BARK_DETECTION_CONFIG, N(new Wrapper(Module.BARK_DETECTION, section, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        if (cameraComponent.isSupportMeowDetection()) {
            arrayList.add(new Request<>(Method.GET_MEOW_DETECTION_CONFIG, N(new Wrapper(Module.MEOW_DETECTION, section, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        if (cameraComponent.isSupportGlassDetection()) {
            arrayList.add(new Request<>(Method.GET_GLASS_DETECTION_CONFIG, N(new Wrapper(Module.GLASS_DETECTION, section, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        if (cameraComponent.isSupportExpressDetection()) {
            arrayList.add(new Request<>(Method.GET_EXPRESSION_DETECTION_CONFIG, N(new Wrapper(Module.EXPRESSION_DETECTION, section, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        if (cameraComponent.isSupportHprDetection()) {
            arrayList.add(new Request<>(Method.GET_HPR_DETECTION_CONFIG, N(new Wrapper(Module.HPR_DETECTION, section, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        if (cameraComponent.isSupportPackageDetection()) {
            arrayList.add(new Request<>(Method.GET_PACKAGE_DETECTION_CONFIG, N(new Wrapper(Module.PACKAGE_DETECTION, section, Collections.singletonList(Section.DETECTION.getValue())))));
        }
        if (cameraComponent.hasBatteryComponent()) {
            if (cameraComponent.isBatteryV1() || cameraComponent.getSupportUseBatteryWhileCharging()) {
                arrayList.add(M(Method.GET_CHARGING_PRIVACY_MODE, Module.BATTERY, Section.EMPTY, Collections.emptyMap()));
            }
            if (cameraComponent.isSupportBatteryV2()) {
                arrayList.add(M(Method.GET_BATTERY_CAPABILITY, Module.BATTERY, Section.EMPTY, Collections.emptyMap()));
            }
            arrayList.add(M(Method.GET_BATTERY_POWER_SAVE, Module.BATTERY, Section.EMPTY, Collections.emptyMap()));
        }
        return W1(arrayList);
    }

    public Request<MultipleRequest> x2(FloodLightConfig floodLightConfig) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_FLOODLIGHT_CONFIG, Module.FLOODLIGHT, Section.CONFIG, floodLightConfig));
        return W1(arrayList);
    }

    public Request<MultipleRequest> x3(SpeakerInfo speakerInfo) {
        return U1(new Request<>(Method.SET_SPEAKER_VOLUME, new Wrapper(Module.AUDIO_CONFIG, Section.SPEAKER, speakerInfo)));
    }

    public Request<MultipleRequest> y0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_FLOODLIGHT_STATUS, Module.FLOODLIGHT, Section.GET_FLOODLIGHT_STATUS, ""));
        return W1(arrayList);
    }

    public Request<MultipleRequest> y1(long j11, long j12, int i11, int i12) {
        return U1(new Request<>(Method.SEARCH_SEARCH_SNAPSHOT, new Wrapper(Module.PLAYBACK, Section.PLAYBACK_SNAPSHOT_LIST, new SnapshotPlaybackFilter(j11, j12, i11, i12))));
    }

    public Request<MultipleRequest> y2(WhitelampState whitelampState) {
        return U1(new Request<>(Method.SET_FORCE_WHITELAMP_STATE, new Wrapper(Module.IMAGE, Section.SWITCH, whitelampState)));
    }

    public Request<MultipleRequest> y3(TamperDetectConfig tamperDetectConfig) {
        return U1(new Request<>(Method.SET_TAMPER_DETECTION_CONFIG, new Wrapper(Module.TAMPER_DETECTION, Section.TAMPER_DET, tamperDetectConfig)));
    }

    public Request<Wrapper<Wifi>> z(Wifi wifi) {
        return new Request<>(Method.CONNECT_AP, new Wrapper(Module.ON_BOARDING, Section.CONNECT, wifi));
    }

    public Request<MultipleRequest> z0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_FORCE_WHITELAMP_STATE, Module.IMAGE, Section.NAME, Section.SWITCH.getValue()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> z1() {
        return U1(new Request<>(Method.GET_TAMPER_DETECTION_CONFIG, new Wrapper(Module.TAMPER_DETECTION, Section.NAME, Collections.singletonList(Section.TAMPER_DET.getValue()))));
    }

    public Request<MultipleRequest> z2(FrameRate frameRate) {
        return U1(new Request<>(Method.SET_FRAME_RATE, new Wrapper(Module.VIDEO, Section.SET_FRAME_RATE, frameRate)));
    }

    public Request<MultipleRequest> z3(boolean z11) {
        return U1(new Request<>(Method.SET_TARGET_TRACK_CONFIG, new Wrapper(Module.TARGET_TRACK, Section.TARGET_TRACK_INFO, new TargetTrackInfo(z11))));
    }
}

package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.ClientType;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpmediaother.database.model.DeviceInfoDao;
import com.tplink.libtpnetwork.enumerate.EnumAutoLightControlType;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import com.tplink.libtpstreampreconnect.bean.UsrAudioType;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import com.tplinkra.iot.devices.siren.AbstractSiren;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.f;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v65 com.tplink.libtapocameranetwork.model.Module, still in use, count: 1, list:
  (r0v65 com.tplink.libtapocameranetwork.model.Module) from 0x0414: IGET (r0v65 com.tplink.libtapocameranetwork.model.Module) A[WRAPPED] (LINE:1045) com.tplink.libtapocameranetwork.model.Module.value java.lang.String
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: Constants.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\bU\b\u0086\u0001\u0018\u0000 W2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001WB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bV¨\u0006X"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/Module;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "DATA", "ON_BOARDING", "SYSTEM", DeviceInfoDao.TABLENAME, "LED", "OSD", "USER_MANAGEMENT", "HARD_DISK_MANAGE", "VIDEO", "VIDEO_CAPABILITY", "WLAN", "NETWORK", "MSG_ALARM", "MSG_ALARM_PLAN", "CERT", "CLOUD_STATUS", "CLOUD_CONFIG", "PLAYBACK", "LENS_MASK", "TIMING_REBOOT", "IMAGE", "RECORD_PLAN", "MOTION_DETECTION", "MOTOR", "PRESET", "AUDIO_CONFIG", "LANGUAGE", "APP_COMPONENT", "COVER", "TARGET_TRACK", "SOUND_DETECTION", "PEOPLE_DETECTION", "EMPTY", "MSG_PUSH", "MSG_PUSH_PLAN", "TAMPER_DETECTION", "INTRUSION_DETECTION", "LINE_CROSSING_DETECTION", "IMAGE_CAPABILITY", "AUTO_UPDATE", "SERVER_TYPE", "UPNPC", "TAPO_CARE", "PATROL", "SET_PATROL_STATUS", "GET_PATROL_ATTR", "SET_PATROL_ATTR", "PATROL_SCHEDULE", "BARK_DETECTION", "MEOW_DETECTION", "GLASS_DETECTION", "ALARM_DETECTION", "EXPRESSION_DETECTION", "HPR_DETECTION", "VEHICLE_DETECTION", "PET_DETECTION", "PERSON_DETECTION", "PACKAGE_DETECTION", "PANORAMA_VIEW", "PTZ", "CHILD_CONTROL", "RESPONSE_DATA", "SIREN", "DEVICE_LOAD", EventConstants.Device.NAME_BATTERY, "CLIPS", "PIR_VERIFY", "WAKE_UP", "FLOODLIGHT", "PRI_DETECTION", "QUICK_RESP", EventConstants.Device.NAME_RING, "HUB_RING", "HUB_RING_CONFIG", "HUB_RING_PLAN", "RING_TYPE_LIST", "HUB_RING_TYPE_LIST", "ANTI_THEFT", "PRE_WAKEUP", "CHILD_DEVICE_LIST", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class Module {
    DATA("data"),
    ON_BOARDING(ResetParams.ON_BOARDING),
    SYSTEM("system"),
    DEVICE_INFO("device_info"),
    LED("led"),
    OSD("OSD"),
    USER_MANAGEMENT("user_management"),
    HARD_DISK_MANAGE("harddisk_manage"),
    VIDEO("video"),
    VIDEO_CAPABILITY("video_capability"),
    WLAN("wlan"),
    NETWORK(AuthenticationConstants.FACET_NETWORK),
    MSG_ALARM("msg_alarm"),
    MSG_ALARM_PLAN("msg_alarm_plan"),
    CERT("cet"),
    CLOUD_STATUS("cloud_status"),
    CLOUD_CONFIG("cloud_config"),
    PLAYBACK("playback"),
    LENS_MASK("lens_mask"),
    TIMING_REBOOT("timing_reboot"),
    IMAGE(ClientType.IMAGE),
    RECORD_PLAN("record_plan"),
    MOTION_DETECTION("motion_detection"),
    MOTOR("motor"),
    PRESET(EnumAutoLightControlType.TYPE_PRESET),
    AUDIO_CONFIG("audio_config"),
    LANGUAGE(FFmpegMediaMetadataRetriever.METADATA_KEY_LANGUAGE),
    APP_COMPONENT("app_component"),
    COVER("cover"),
    TARGET_TRACK("target_track"),
    SOUND_DETECTION("sound_detection"),
    PEOPLE_DETECTION("people_detection"),
    EMPTY("null"),
    MSG_PUSH("msg_push"),
    MSG_PUSH_PLAN("msg_push_plan"),
    TAMPER_DETECTION("tamper_detection"),
    INTRUSION_DETECTION("intrusion_detection"),
    LINE_CROSSING_DETECTION("linecrossing_detection"),
    IMAGE_CAPABILITY("image_capability"),
    AUTO_UPDATE("auto_upgrade"),
    SERVER_TYPE("server_type"),
    UPNPC("upnpc"),
    TAPO_CARE("tapo_care"),
    PATROL("patrol"),
    SET_PATROL_STATUS("set_patrol_status"),
    GET_PATROL_ATTR("get_patrol_attr"),
    SET_PATROL_ATTR("set_patrol_attr"),
    PATROL_SCHEDULE("patrolSchedule"),
    BARK_DETECTION("bark_detection"),
    MEOW_DETECTION("meow_detection"),
    GLASS_DETECTION("glass_detection"),
    ALARM_DETECTION("alarm_detection"),
    EXPRESSION_DETECTION("expression_detection"),
    HPR_DETECTION("hpr_detection"),
    VEHICLE_DETECTION("vehicle_detection"),
    PET_DETECTION("pet_detection"),
    PERSON_DETECTION("people_detection"),
    PACKAGE_DETECTION("package_detection"),
    PANORAMA_VIEW("panoramic_view"),
    PTZ("ptz"),
    CHILD_CONTROL("childControl"),
    RESPONSE_DATA("response_data"),
    SIREN(AbstractSiren.MODULE),
    DEVICE_LOAD("deviceLoad"),
    BATTERY("battery"),
    CLIPS("clips"),
    PIR_VERIFY("pir_verify"),
    WAKE_UP("wake_up"),
    FLOODLIGHT("floodlight"),
    PRI_DETECTION("pir_detection"),
    QUICK_RESP(UsrAudioType.QUICK_RESP),
    RING("ring"),
    HUB_RING("hub_ring"),
    HUB_RING_CONFIG("hub_ring_config"),
    HUB_RING_PLAN("hub_ring_plan"),
    RING_TYPE_LIST("ring_type_list"),
    HUB_RING_TYPE_LIST("hub_ring_type_list"),
    ANTI_THEFT("anti_theft"),
    PRE_WAKEUP("preWakeUp"),
    CHILD_DEVICE_LIST("child_device_list");

    private static final String[] Singles = {new Module("clips").value, new Module("pir_verify").value};
    private final String value;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Constants.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/Module$Companion;", "", "()V", "Singles", "", "", "getSingles", "()[Ljava/lang/String;", "[Ljava/lang/String;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String[] getSingles() {
            return Module.Singles;
        }

        private Companion() {
        }
    }

    static {
    }

    private Module(String str) {
        this.value = str;
    }

    public static Module valueOf(String str) {
        return (Module) Enum.valueOf(Module.class, str);
    }

    public static Module[] values() {
        return (Module[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

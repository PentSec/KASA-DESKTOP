package com.tplink.libtapocameranetwork.model;

import androidx.exifinterface.media.ExifInterface;
import com.google.gson.Gson;
import com.google.gson.h;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TypeAdapters.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b$\u0010%J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0016\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\nJ\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\nJ)\u0010\u0013\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0013\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u0015\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u0013\u0010\u0016J#\u0010\u0013\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001J)\u0010\u001b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u001b\u0010\u0014J#\u0010\u001b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u0018R,\u0010\u001d\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u001c0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010#\u001a\n \"*\u0004\u0018\u00010\u001f0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!¨\u0006&"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/TypeDispatcher;", "", "Lcom/tplink/libtapocameranetwork/model/Module;", "module", "Lcom/tplink/libtapocameranetwork/model/Section;", "section", "Ljava/lang/reflect/Type;", "type", "Lpf0/j;", "registerType", "", "getRawType", "", "isValidModuleName", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/google/gson/h;", "jsonElement", "Ljava/lang/Class;", "clazz", "fromJson", "(Lcom/google/gson/h;Ljava/lang/Class;)Ljava/lang/Object;", "json", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "typeOfT", "(Lcom/google/gson/h;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "any", "toJson", "fromJsonByWrapperGson", "", "typeMap", "Ljava/util/Map;", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "wrapperGson", "<init>", "()V", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TypeDispatcher {
    public static final TypeDispatcher INSTANCE;
    private static final Gson gson;
    private static final Map<String, Map<String, Type>> typeMap;
    private static final Gson wrapperGson;

    static {
        TypeDispatcher typeDispatcher = new TypeDispatcher();
        INSTANCE = typeDispatcher;
        typeMap = new LinkedHashMap();
        gson = new Gson();
        wrapperGson = new com.google.gson.c().d(Wrapper.class, TypeAdapter.getWrapperSerializer()).d(Wrapper.class, TypeAdapter.getWrapperDeserializer()).d(Wrappers.class, TypeAdapter.getWrapperListSerializer()).d(Wrappers.class, TypeAdapter.getWrapperListDeserializer()).b();
        typeDispatcher.registerType(Module.DEVICE_INFO, Section.BASIC_INFO, BasicInfo.class);
        Module module = Module.SYSTEM;
        typeDispatcher.registerType(module, Section.SYS, SystemInfo.class);
        typeDispatcher.registerType(module, Section.BASIC, Timezone.class);
        typeDispatcher.registerType(module, Section.USER_ID, VodUserId.class);
        Module module2 = Module.ON_BOARDING;
        typeDispatcher.registerType(module2, Section.SCAN, WifiList.class);
        typeDispatcher.registerType(module2, Section.CONNECT, ConnectResult.class);
        typeDispatcher.registerType(module2, Section.GET_CONNECT_STATUS, ConnectStatus.class);
        Module module3 = Module.LED;
        Section section = Section.CONFIG;
        typeDispatcher.registerType(module3, section, LedStatus.class);
        Module module4 = Module.OSD;
        typeDispatcher.registerType(module4, Section.OSD_LOGO, OsdElement.class);
        typeDispatcher.registerType(module4, Section.OSD_DATE, OsdElement.class);
        typeDispatcher.registerType(module4, Section.OSD_WEEK, OsdElement.class);
        typeDispatcher.registerType(module4, Section.OSD_FONT, OsdFont.class);
        Section section2 = Section.OSD_LABEL_INFO;
        Type type = new com.google.gson.reflect.a<List<? extends Map<String, ? extends OsdElement>>>() { // from class: com.tplink.libtapocameranetwork.model.TypeDispatcher.1
        }.getType();
        j.g(type, "object : TypeToken<List<…, OsdElement>>>() {}.type");
        typeDispatcher.registerType(module4, section2, type);
        typeDispatcher.registerType(module4, Section.OSD_LABEL, OsdElement.class);
        Module module5 = Module.HARD_DISK_MANAGE;
        typeDispatcher.registerType(module5, Section.HARD_DISK_LOOP, HardDiskLoop.class);
        Section section3 = Section.HARD_DISK_INFO;
        Type type2 = new com.google.gson.reflect.a<List<? extends Map<String, ? extends HardDiskInfo>>>() { // from class: com.tplink.libtapocameranetwork.model.TypeDispatcher.2
        }.getType();
        j.g(type2, "object : TypeToken<List<…HardDiskInfo>>>() {}.type");
        typeDispatcher.registerType(module5, section3, type2);
        Section section4 = Section.SHUTDOWN;
        typeDispatcher.registerType(module5, section4, Shutdown.class);
        typeDispatcher.registerType(module5, Section.DEVICE_LIST, MultiChildCameraSDCardInfos.class);
        typeDispatcher.registerType(Module.WLAN, Section.WLAN_DEFAULT_AP, DefaultAp.class);
        Module module6 = Module.MSG_PUSH;
        typeDispatcher.registerType(module6, Section.MSG_PUSH_INFO, MsgPushInfo.class);
        typeDispatcher.registerType(Module.MSG_PUSH_PLAN, Section.MSG_PUSH_PLAN, MsgPushPlanInfo.class);
        Module module7 = Module.CERT;
        typeDispatcher.registerType(module7, Section.CERT_MEDIA_ENCRYPT, MediaEncrypt.class);
        typeDispatcher.registerType(module7, Section.CERT_SERVER_PORT, StreamService.class);
        Module module8 = Module.CLOUD_STATUS;
        typeDispatcher.registerType(module8, Section.CLOUD_BIND, BindStatus.class);
        typeDispatcher.registerType(module8, Section.CLOUD_UNBIND, BindStatus.class);
        typeDispatcher.registerType(Module.LENS_MASK, Section.LENS_MASK_INFO, LensMaskInfo.class);
        Module module9 = Module.CLOUD_CONFIG;
        typeDispatcher.registerType(module9, Section.UPGRADE_STATUS, FirmwareUpdateStatus.class);
        Module module10 = Module.PLAYBACK;
        Section section5 = Section.PLAYBACK_MONTHLY;
        Type type3 = new com.google.gson.reflect.a<List<? extends Map<String, ? extends YearlyPlaybackItem>>>() { // from class: com.tplink.libtapocameranetwork.model.TypeDispatcher.3
        }.getType();
        j.g(type3, "object : TypeToken<List<…PlaybackItem>>>() {}.type");
        typeDispatcher.registerType(module10, section5, type3);
        Section section6 = Section.PLAYBACK_DAILY;
        Type type4 = new com.google.gson.reflect.a<List<? extends Map<String, ? extends DailyPlaybackItem>>>() { // from class: com.tplink.libtapocameranetwork.model.TypeDispatcher.4
        }.getType();
        j.g(type4, "object : TypeToken<List<…PlaybackItem>>>() {}.type");
        typeDispatcher.registerType(module10, section6, type4);
        Section section7 = Section.PLAYBACK_SNAPSHOT_LIST;
        Type type5 = new com.google.gson.reflect.a<List<? extends SnapshotPlaybackItem>>() { // from class: com.tplink.libtapocameranetwork.model.TypeDispatcher.5
        }.getType();
        j.g(type5, "object : TypeToken<List<…tPlaybackItem>>() {}.type");
        typeDispatcher.registerType(module10, section7, type5);
        Module module11 = Module.IMAGE;
        Section section8 = Section.COMMON;
        typeDispatcher.registerType(module11, section8, Light.class);
        typeDispatcher.registerType(module11, Section.SWITCH, h.class);
        typeDispatcher.registerType(module11, Section.LIGHT_FREQUENCY_CAPABILITY, LightFrequencyCapability.class);
        Module module12 = Module.IMAGE_CAPABILITY;
        typeDispatcher.registerType(module12, Section.WHITE_LAMP, WhitelampCapability.class);
        typeDispatcher.registerType(Module.TIMING_REBOOT, Section.REBOOT, RebootInfo.class);
        typeDispatcher.registerType(Module.NETWORK, Section.WAN, Wan.class);
        typeDispatcher.registerType(Module.RECORD_PLAN, Section.CHN1_CHANNEL, RecordPlanInfo.class);
        typeDispatcher.registerType(module9, Section.NEW_FIRMWARE, NewFirmware.class);
        Module module13 = Module.MOTION_DETECTION;
        typeDispatcher.registerType(module13, Section.MOTION_DET, MotionDetectConfig.class);
        Section section9 = Section.REGION_INFO;
        Type type6 = new com.google.gson.reflect.a<List<? extends Map<String, ? extends MotionDetectRegion>>>() { // from class: com.tplink.libtapocameranetwork.model.TypeDispatcher.6
        }.getType();
        j.g(type6, "object : TypeToken<List<…DetectRegion>>>() {}.type");
        typeDispatcher.registerType(module13, section9, type6);
        Module module14 = Module.MOTOR;
        typeDispatcher.registerType(module14, Section.MOVE, CloudTerraceMoveInfo.class);
        Module module15 = Module.PRESET;
        typeDispatcher.registerType(module15, Section.SET_PRESET, CloudTerracePoint.class);
        typeDispatcher.registerType(module15, Section.GOTO_PRESET, CloudTerraceResetInfo.class);
        typeDispatcher.registerType(Module.USER_MANAGEMENT, Section.THIRD_ACCOUNT, AccountInfo.class);
        Module module16 = Module.VIDEO;
        Section section10 = Section.VIDEO_MAIN;
        typeDispatcher.registerType(module16, section10, h.class);
        Section section11 = Section.VIDEO_MINOR;
        typeDispatcher.registerType(module16, section11, h.class);
        typeDispatcher.registerType(module16, Section.SET_RESOLUTION, Resolution.class);
        Module module17 = Module.VIDEO_CAPABILITY;
        typeDispatcher.registerType(module17, section10, VideoCapability.class);
        typeDispatcher.registerType(module17, section11, VideoCapability.class);
        typeDispatcher.registerType(module14, Section.MANUAL_CALI, String.class);
        typeDispatcher.registerType(module15, Section.PRESET, MarkedPositionListInfo.class);
        typeDispatcher.registerType(module8, Section.CLIENT_INFO, FirmwareUpdateInfo.class);
        Module module18 = Module.AUDIO_CONFIG;
        typeDispatcher.registerType(module18, Section.MICROPHONE, MicroPhoneInfo.class);
        typeDispatcher.registerType(module18, Section.SPEAKER, SpeakerInfo.class);
        typeDispatcher.registerType(module18, Section.RECORD_AUDIO, RecordAudioInfo.class);
        typeDispatcher.registerType(module18, Section.SPEAKER_ALGO, SpeakerAlgo.class);
        typeDispatcher.registerType(module18, Section.MICROPHONE_ALGO, MicrophoneAlgo.class);
        typeDispatcher.registerType(module10, Section.CHECK_DETECT_EVENT_STATE, DetectEventState.class);
        typeDispatcher.registerType(module, Section.CLOCK_STATUS, ClockStatus.class);
        typeDispatcher.registerType(module9, Section.UPGRADE_INFO, LatestFirmwareInfo.class);
        typeDispatcher.registerType(module, Section.LAST_ALARM_INFO, LastAlarmInfo.class);
        typeDispatcher.registerType(module14, Section.CRUISE_STOP, String.class);
        typeDispatcher.registerType(Module.APP_COMPONENT, Section.APP_COMPONENT_LIST, CameraComponent.class);
        Module module19 = Module.COVER;
        typeDispatcher.registerType(module19, Section.COVER, CoverConfig.class);
        Type type7 = new com.google.gson.reflect.a<List<? extends Map<String, ? extends CoverConfigRegion>>>() { // from class: com.tplink.libtapocameranetwork.model.TypeDispatcher.7
        }.getType();
        j.g(type7, "object : TypeToken<List<…ConfigRegion>>>() {}.type");
        typeDispatcher.registerType(module19, section9, type7);
        typeDispatcher.registerType(Module.TARGET_TRACK, Section.TARGET_TRACK_INFO, TargetTrackInfo.class);
        Module module20 = Module.SOUND_DETECTION;
        typeDispatcher.registerType(module20, Section.BABY_CRYING_DETECTION, BabyCryingDetectionInfo.class);
        Section section12 = Section.CAPABILITY;
        typeDispatcher.registerType(module20, section12, DetectionCapabilityBean.class);
        Module module21 = Module.PEOPLE_DETECTION;
        Section section13 = Section.DETECTION;
        typeDispatcher.registerType(module21, section13, HumanRecognitionInfo.class);
        typeDispatcher.registerType(module21, section12, DetectionCapabilityBean.class);
        typeDispatcher.registerType(Module.TAMPER_DETECTION, Section.TAMPER_DET, TamperDetectConfig.class);
        Module module22 = Module.INTRUSION_DETECTION;
        typeDispatcher.registerType(module22, section13, DetectionInfo.class);
        Section section14 = Section.ARMING_SCHEDULE;
        typeDispatcher.registerType(module22, section14, ArmScheduleInfo.class);
        Type type8 = new com.google.gson.reflect.a<List<? extends Map<String, ? extends IntrusionDetectionRegion>>>() { // from class: com.tplink.libtapocameranetwork.model.TypeDispatcher.8
        }.getType();
        j.g(type8, "object : TypeToken<List<…ectionRegion>>>() {}.type");
        typeDispatcher.registerType(module22, section9, type8);
        Module module23 = Module.LINE_CROSSING_DETECTION;
        typeDispatcher.registerType(module23, section13, DetectionInfo.class);
        typeDispatcher.registerType(module23, section14, ArmScheduleInfo.class);
        Type type9 = new com.google.gson.reflect.a<List<? extends Map<String, ? extends LineCrossingDetectionRegion>>>() { // from class: com.tplink.libtapocameranetwork.model.TypeDispatcher.9
        }.getType();
        j.g(type9, "object : TypeToken<List<…ectionRegion>>>() {}.type");
        typeDispatcher.registerType(module23, section9, type9);
        typeDispatcher.registerType(module, Section.DST, DstInfo.class);
        Section section15 = Section.PLAYBACK_SNAPSHOT_ENABLE;
        Class cls = Boolean.TYPE;
        typeDispatcher.registerType(module10, section15, cls);
        typeDispatcher.registerType(module10, Section.PLAYBACK_FILTER_ENABLE, cls);
        typeDispatcher.registerType(module12, Section.SUPPLEMENT_LAMP, NightVisionCapability.class);
        typeDispatcher.registerType(module, Section.RESET_WIFI_SUPPORTED, ResetSupportInfo.class);
        typeDispatcher.registerType(Module.AUTO_UPDATE, section8, AutoUpdateInfo.class);
        Module module24 = Module.UPNPC;
        typeDispatcher.registerType(module24, Section.UPNPC_INFO, UpnpInfo.class);
        Section section16 = Section.UPNP_STATUS;
        Type type10 = new com.google.gson.reflect.a<List<? extends UpnpStatus>>() { // from class: com.tplink.libtapocameranetwork.model.TypeDispatcher.10
        }.getType();
        j.g(type10, "object : TypeToken<List<UpnpStatus>>() {}.type");
        typeDispatcher.registerType(module24, section16, type10);
        typeDispatcher.registerType(module24, Section.PUB_IP, PubIp.class);
        typeDispatcher.registerType(module24, Section.COMMUNICATE, UpnpCommStatus.class);
        typeDispatcher.registerType(Module.TAPO_CARE, Section.SERVICE_LIST, ServiceList.class);
        Module module25 = Module.BARK_DETECTION;
        typeDispatcher.registerType(module25, section13, DetectionBean.class);
        typeDispatcher.registerType(module25, section12, DetectionCapabilityBean.class);
        Module module26 = Module.MEOW_DETECTION;
        typeDispatcher.registerType(module26, section13, DetectionBean.class);
        typeDispatcher.registerType(module26, section12, DetectionCapabilityBean.class);
        Module module27 = Module.GLASS_DETECTION;
        typeDispatcher.registerType(module27, section13, DetectionBean.class);
        typeDispatcher.registerType(module27, section12, DetectionCapabilityBean.class);
        Module module28 = Module.ALARM_DETECTION;
        typeDispatcher.registerType(module28, section13, DetectionBean.class);
        typeDispatcher.registerType(module28, section12, DetectionCapabilityBean.class);
        typeDispatcher.registerType(Module.EXPRESSION_DETECTION, section13, DetectionBean.class);
        typeDispatcher.registerType(Module.HPR_DETECTION, section13, DetectionBean.class);
        Module module29 = Module.VEHICLE_DETECTION;
        typeDispatcher.registerType(module29, section13, DetectionBean.class);
        typeDispatcher.registerType(module29, section12, DetectionCapabilityBean.class);
        Module module30 = Module.PET_DETECTION;
        typeDispatcher.registerType(module30, section13, DetectionBean.class);
        typeDispatcher.registerType(module30, section12, DetectionCapabilityBean.class);
        typeDispatcher.registerType(module12, Section.INFRARED_LAMP, InfLampTypeCapability.class);
        typeDispatcher.registerType(module30, section13, DetectionBean.class);
        typeDispatcher.registerType(module29, section13, DetectionBean.class);
        Module module31 = Module.BATTERY;
        typeDispatcher.registerType(module31, Section.STATUS, BatteryStatus.class);
        typeDispatcher.registerType(module31, section, BatteryConfig.class);
        typeDispatcher.registerType(module31, Section.POWER_SAVE, BatteryPowerSave.class);
        typeDispatcher.registerType(module31, section4, Shutdown.class);
        typeDispatcher.registerType(module31, Section.CHARGING_PRIVACY_MODE, CommonStatus.class);
        Section section17 = Section.DN_SWITCH_MODE;
        typeDispatcher.registerType(module12, section17, DnSwitchCapability.class);
        typeDispatcher.registerType(module11, section17, DnSwitchModeConfig.class);
        Module module32 = Module.MSG_ALARM;
        typeDispatcher.registerType(module32, Section.ALERT_TYPE, AlarmTypeList.class);
        typeDispatcher.registerType(module32, Section.MSG_ALARM_TYPE, AlarmEventTypeInfo.class);
        typeDispatcher.registerType(module32, Section.EMPTY, AlarmEventTypeInfo.class);
        typeDispatcher.registerType(module32, Section.MSG_ALARM_INFO, Chn1MsgAlarmInfo.class);
        typeDispatcher.registerType(module32, Section.ALARM_CAPABILITY, AlarmCapability.class);
        Section section18 = Section.USR_DEF_AUDIO;
        Type type11 = new com.google.gson.reflect.a<List<? extends Map<String, ? extends UsrDefAudioFile>>>() { // from class: com.tplink.libtapocameranetwork.model.TypeDispatcher.11
        }.getType();
        j.g(type11, "object : TypeToken<List<…DefAudioFile>>>() {}.type");
        typeDispatcher.registerType(module32, section18, type11);
        typeDispatcher.registerType(Module.MSG_ALARM_PLAN, Section.MSG_ALARM_PLAN, AlarmPlanInfo.class);
        typeDispatcher.registerType(module6, Section.MSG_PUSH_EVENT, MsgPushEvent.class);
        Module module33 = Module.QUICK_RESP;
        typeDispatcher.registerType(module33, section12, QuickRespCapability.class);
        Section section19 = Section.QUICK_RESP_AUDIO;
        Type type12 = new com.google.gson.reflect.a<List<? extends Map<String, ? extends QuickRespItem>>>() { // from class: com.tplink.libtapocameranetwork.model.TypeDispatcher.12
        }.getType();
        j.g(type12, "object : TypeToken<List<…uickRespItem>>>() {}.type");
        typeDispatcher.registerType(module33, section19, type12);
        typeDispatcher.registerType(Module.WAKE_UP, section, WakeUpConfig.class);
        typeDispatcher.registerType(Module.HUB_RING_PLAN, Section.CHNL_HUB_RING_PLAN, HubRingPlan.class);
        typeDispatcher.registerType(Module.ANTI_THEFT, section, CommonStatus.class);
        typeDispatcher.registerType(Module.PACKAGE_DETECTION, section13, DetectionBean.class);
        typeDispatcher.registerType(module31, Section.BATTERY_USE_TIME, BatteryUseTime.class);
        typeDispatcher.registerType(module31, Section.CHARGING_MODE, ChargingMode.class);
    }

    private TypeDispatcher() {
    }

    private final void registerType(Module module, Section section, Type type) {
        registerType(module.getValue(), section.getValue(), type);
    }

    public final <T> T fromJson(h jsonElement, Class<T> clazz) {
        j.h(jsonElement, "jsonElement");
        j.h(clazz, "clazz");
        return (T) gson.g(jsonElement, clazz);
    }

    public final <T> T fromJsonByWrapperGson(h jsonElement, Class<T> clazz) {
        j.h(jsonElement, "jsonElement");
        j.h(clazz, "clazz");
        return (T) wrapperGson.g(jsonElement, clazz);
    }

    public final Type getRawType(String module, String section) {
        Type type;
        j.h(module, "module");
        j.h(section, "section");
        Map<String, Type> map = typeMap.get(module);
        if (map != null && (type = map.get(section)) != null) {
            return type;
        }
        Type type2 = new com.google.gson.reflect.a<Map<String, ? extends Object>>() { // from class: com.tplink.libtapocameranetwork.model.TypeDispatcher.getRawType.2
        }.getType();
        j.g(type2, "object : TypeToken<Map<String, Any>>() {}.type");
        return type2;
    }

    public final boolean isValidModuleName(String module) {
        j.h(module, "module");
        return typeMap.containsKey(module);
    }

    public final String toJson(Object any) {
        String strU = gson.u(any);
        j.g(strU, "gson.toJson(any)");
        return strU;
    }

    private final void registerType(String str, String str2, Type type) {
        Map<String, Map<String, Type>> map = typeMap;
        Map<String, Type> mapJ = map.get(str);
        if (mapJ == null) {
            mapJ = i0.j(pf0.h.a(str2, type));
            map.put(str, mapJ);
        }
        mapJ.put(str2, type);
    }

    public final <T> T fromJson(String json, Class<T> clazz) {
        j.h(json, "json");
        j.h(clazz, "clazz");
        return (T) gson.l(json, clazz);
    }

    public final <T> T fromJsonByWrapperGson(h jsonElement, Type type) {
        j.h(jsonElement, "jsonElement");
        j.h(type, "type");
        return (T) wrapperGson.h(jsonElement, type);
    }

    public final <T> T fromJson(h jsonElement, Type typeOfT) {
        j.h(jsonElement, "jsonElement");
        j.h(typeOfT, "typeOfT");
        return (T) gson.h(jsonElement, typeOfT);
    }
}

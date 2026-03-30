package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bI\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 c2\u00020\u0001:\u0001cB¥\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u001aJ\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u000fHÆ\u0003JÉ\u0001\u0010[\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010\\\u001a\u00020]2\b\u0010^\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010_\u001a\u00020`HÖ\u0001J\t\u0010a\u001a\u00020bHÖ\u0001R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001c\"\u0004\b(\u0010\u001eR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010\u001eR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001c\"\u0004\b0\u0010\u001eR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001c\"\u0004\b2\u0010\u001eR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u001c\"\u0004\b8\u0010\u001eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u001c\"\u0004\bB\u0010\u001eR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u001c\"\u0004\bD\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010\u001c\"\u0004\bJ\u0010\u001e¨\u0006d"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/DetectionSetting;", "", "alarmInfo", "Lcom/tplink/libtapocameranetwork/model/AlarmInfo;", "msgPushInfo", "Lcom/tplink/libtapocameranetwork/model/MsgPushInfo;", "motionDetectionConfig", "Lcom/tplink/libtapocameranetwork/model/MotionDetectConfig;", "humanRecognitionInfo", "Lcom/tplink/libtapocameranetwork/model/HumanRecognitionInfo;", "babyCryDetectionInfo", "Lcom/tplink/libtapocameranetwork/model/BabyCryingDetectionInfo;", "targetTrackInfo", "Lcom/tplink/libtapocameranetwork/model/TargetTrackInfo;", "alarmDetectionConfig", "Lcom/tplink/libtapocameranetwork/model/DetectionBean;", "petDetectionInfo", "vehicleDetectionInfo", "batCamAlarmConfig", "Lcom/tplink/libtapocameranetwork/model/BatCamAlarmConfig;", "barkDetectionConfig", "meowDetectionConfig", "glassDetectionConfig", "hprDetectionConfig", "expressionDetectionConfig", "packageDetectionConfig", "(Lcom/tplink/libtapocameranetwork/model/AlarmInfo;Lcom/tplink/libtapocameranetwork/model/MsgPushInfo;Lcom/tplink/libtapocameranetwork/model/MotionDetectConfig;Lcom/tplink/libtapocameranetwork/model/HumanRecognitionInfo;Lcom/tplink/libtapocameranetwork/model/BabyCryingDetectionInfo;Lcom/tplink/libtapocameranetwork/model/TargetTrackInfo;Lcom/tplink/libtapocameranetwork/model/DetectionBean;Lcom/tplink/libtapocameranetwork/model/DetectionBean;Lcom/tplink/libtapocameranetwork/model/DetectionBean;Lcom/tplink/libtapocameranetwork/model/BatCamAlarmConfig;Lcom/tplink/libtapocameranetwork/model/DetectionBean;Lcom/tplink/libtapocameranetwork/model/DetectionBean;Lcom/tplink/libtapocameranetwork/model/DetectionBean;Lcom/tplink/libtapocameranetwork/model/DetectionBean;Lcom/tplink/libtapocameranetwork/model/DetectionBean;Lcom/tplink/libtapocameranetwork/model/DetectionBean;)V", "getAlarmDetectionConfig", "()Lcom/tplink/libtapocameranetwork/model/DetectionBean;", "setAlarmDetectionConfig", "(Lcom/tplink/libtapocameranetwork/model/DetectionBean;)V", "getAlarmInfo", "()Lcom/tplink/libtapocameranetwork/model/AlarmInfo;", "setAlarmInfo", "(Lcom/tplink/libtapocameranetwork/model/AlarmInfo;)V", "getBabyCryDetectionInfo", "()Lcom/tplink/libtapocameranetwork/model/BabyCryingDetectionInfo;", "setBabyCryDetectionInfo", "(Lcom/tplink/libtapocameranetwork/model/BabyCryingDetectionInfo;)V", "getBarkDetectionConfig", "setBarkDetectionConfig", "getBatCamAlarmConfig", "()Lcom/tplink/libtapocameranetwork/model/BatCamAlarmConfig;", "setBatCamAlarmConfig", "(Lcom/tplink/libtapocameranetwork/model/BatCamAlarmConfig;)V", "getExpressionDetectionConfig", "setExpressionDetectionConfig", "getGlassDetectionConfig", "setGlassDetectionConfig", "getHprDetectionConfig", "setHprDetectionConfig", "getHumanRecognitionInfo", "()Lcom/tplink/libtapocameranetwork/model/HumanRecognitionInfo;", "setHumanRecognitionInfo", "(Lcom/tplink/libtapocameranetwork/model/HumanRecognitionInfo;)V", "getMeowDetectionConfig", "setMeowDetectionConfig", "getMotionDetectionConfig", "()Lcom/tplink/libtapocameranetwork/model/MotionDetectConfig;", "setMotionDetectionConfig", "(Lcom/tplink/libtapocameranetwork/model/MotionDetectConfig;)V", "getMsgPushInfo", "()Lcom/tplink/libtapocameranetwork/model/MsgPushInfo;", "setMsgPushInfo", "(Lcom/tplink/libtapocameranetwork/model/MsgPushInfo;)V", "getPackageDetectionConfig", "setPackageDetectionConfig", "getPetDetectionInfo", "setPetDetectionInfo", "getTargetTrackInfo", "()Lcom/tplink/libtapocameranetwork/model/TargetTrackInfo;", "setTargetTrackInfo", "(Lcom/tplink/libtapocameranetwork/model/TargetTrackInfo;)V", "getVehicleDetectionInfo", "setVehicleDetectionInfo", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DetectionSetting {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private DetectionBean alarmDetectionConfig;
    private AlarmInfo alarmInfo;
    private BabyCryingDetectionInfo babyCryDetectionInfo;
    private DetectionBean barkDetectionConfig;
    private BatCamAlarmConfig batCamAlarmConfig;
    private DetectionBean expressionDetectionConfig;
    private DetectionBean glassDetectionConfig;
    private DetectionBean hprDetectionConfig;
    private HumanRecognitionInfo humanRecognitionInfo;
    private DetectionBean meowDetectionConfig;
    private MotionDetectConfig motionDetectionConfig;
    private MsgPushInfo msgPushInfo;
    private DetectionBean packageDetectionConfig;
    private DetectionBean petDetectionInfo;
    private TargetTrackInfo targetTrackInfo;
    private DetectionBean vehicleDetectionInfo;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/DetectionSetting$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromMultipleResponse;", "Lcom/tplink/libtapocameranetwork/model/DetectionSetting;", "()V", "fromMultipleResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/MultipleResponse;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromMultipleResponse<DetectionSetting> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromMultipleResponse
        public DetectionSetting fromMultipleResponse(MultipleResponse response) {
            j.h(response, "response");
            DetectionSetting detectionSetting = new DetectionSetting(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
            List<Response<Wrappers>> responses = response.getResponses();
            if (responses != null) {
                for (Response<Wrappers> response2 : responses) {
                    Wrappers result = response2.getResult();
                    String method = response2.getMethod();
                    if (j.c(method, Method.GET_ALERT_CONFIG.getValue())) {
                        detectionSetting.setAlarmInfo((AlarmInfo) Model.typeCast(result, AlarmInfo.class));
                    } else if (j.c(method, Method.GET_MSG_PUSH_CONFIG.getValue())) {
                        detectionSetting.setMsgPushInfo((MsgPushInfo) Model.typeCast(result, Module.MSG_PUSH, Section.MSG_PUSH_INFO));
                    } else if (j.c(method, Method.GET_DETECTION_CONFIG.getValue())) {
                        detectionSetting.setMotionDetectionConfig((MotionDetectConfig) Model.typeCast(result, MotionDetectConfig.class));
                    } else if (j.c(method, Method.GET_PERSON_DETECTION_CONFIG.getValue())) {
                        detectionSetting.setHumanRecognitionInfo((HumanRecognitionInfo) Model.typeCast(result, Module.PEOPLE_DETECTION, Section.DETECTION));
                    } else if (j.c(method, Method.GET_BCD_CONFIG.getValue())) {
                        detectionSetting.setBabyCryDetectionInfo((BabyCryingDetectionInfo) Model.typeCast(result, Module.SOUND_DETECTION, Section.BABY_CRYING_DETECTION));
                    } else if (j.c(method, Method.GET_TARGET_TRACK_CONFIG.getValue())) {
                        detectionSetting.setTargetTrackInfo((TargetTrackInfo) Model.typeCast(result, Module.TARGET_TRACK, Section.TARGET_TRACK_INFO));
                    } else if (j.c(method, Method.GET_ALARM_CONFIG.getValue())) {
                        detectionSetting.setBatCamAlarmConfig((BatCamAlarmConfig) Model.typeCastJson(result, BatCamAlarmConfig.class));
                    } else if (j.c(method, Method.GET_PET_DETECTION_CONFIG.getValue())) {
                        detectionSetting.setPetDetectionInfo((DetectionBean) Model.typeCast(result, Module.PET_DETECTION, Section.DETECTION));
                    } else if (j.c(method, Method.GET_VEHICLE_DETECTION_CONFIG.getValue())) {
                        detectionSetting.setVehicleDetectionInfo((DetectionBean) Model.typeCast(result, Module.VEHICLE_DETECTION, Section.DETECTION));
                    } else if (j.c(method, Method.GET_ALARM_DETECTION_CONFIG.getValue())) {
                        detectionSetting.setAlarmDetectionConfig((DetectionBean) Model.typeCast(result, Module.ALARM_DETECTION, Section.DETECTION));
                    } else if (j.c(method, Method.GET_BARK_DETECTION_CONFIG.getValue())) {
                        detectionSetting.setBarkDetectionConfig((DetectionBean) Model.typeCast(result, Module.BARK_DETECTION, Section.DETECTION));
                    } else if (j.c(method, Method.GET_MEOW_DETECTION_CONFIG.getValue())) {
                        detectionSetting.setMeowDetectionConfig((DetectionBean) Model.typeCast(result, Module.MEOW_DETECTION, Section.DETECTION));
                    } else if (j.c(method, Method.GET_GLASS_DETECTION_CONFIG.getValue())) {
                        detectionSetting.setGlassDetectionConfig((DetectionBean) Model.typeCast(result, Module.GLASS_DETECTION, Section.DETECTION));
                    } else if (j.c(method, Method.GET_HPR_DETECTION_CONFIG.getValue())) {
                        detectionSetting.setHprDetectionConfig((DetectionBean) Model.typeCast(result, Module.HPR_DETECTION, Section.DETECTION));
                    } else if (j.c(method, Method.GET_EXPRESSION_DETECTION_CONFIG.getValue())) {
                        detectionSetting.setExpressionDetectionConfig((DetectionBean) Model.typeCast(result, Module.EXPRESSION_DETECTION, Section.DETECTION));
                    } else if (j.c(method, Method.GET_PACKAGE_DETECTION_CONFIG.getValue())) {
                        detectionSetting.setPackageDetectionConfig((DetectionBean) Model.typeCast(result, Module.PACKAGE_DETECTION, Section.DETECTION));
                    }
                }
            }
            return detectionSetting;
        }
    }

    public DetectionSetting(AlarmInfo alarmInfo, MsgPushInfo msgPushInfo, MotionDetectConfig motionDetectConfig, HumanRecognitionInfo humanRecognitionInfo, BabyCryingDetectionInfo babyCryingDetectionInfo, TargetTrackInfo targetTrackInfo, DetectionBean detectionBean, DetectionBean detectionBean2, DetectionBean detectionBean3, BatCamAlarmConfig batCamAlarmConfig, DetectionBean detectionBean4, DetectionBean detectionBean5, DetectionBean detectionBean6, DetectionBean detectionBean7, DetectionBean detectionBean8, DetectionBean detectionBean9) {
        this.alarmInfo = alarmInfo;
        this.msgPushInfo = msgPushInfo;
        this.motionDetectionConfig = motionDetectConfig;
        this.humanRecognitionInfo = humanRecognitionInfo;
        this.babyCryDetectionInfo = babyCryingDetectionInfo;
        this.targetTrackInfo = targetTrackInfo;
        this.alarmDetectionConfig = detectionBean;
        this.petDetectionInfo = detectionBean2;
        this.vehicleDetectionInfo = detectionBean3;
        this.batCamAlarmConfig = batCamAlarmConfig;
        this.barkDetectionConfig = detectionBean4;
        this.meowDetectionConfig = detectionBean5;
        this.glassDetectionConfig = detectionBean6;
        this.hprDetectionConfig = detectionBean7;
        this.expressionDetectionConfig = detectionBean8;
        this.packageDetectionConfig = detectionBean9;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AlarmInfo getAlarmInfo() {
        return this.alarmInfo;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final BatCamAlarmConfig getBatCamAlarmConfig() {
        return this.batCamAlarmConfig;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final DetectionBean getBarkDetectionConfig() {
        return this.barkDetectionConfig;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final DetectionBean getMeowDetectionConfig() {
        return this.meowDetectionConfig;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final DetectionBean getGlassDetectionConfig() {
        return this.glassDetectionConfig;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final DetectionBean getHprDetectionConfig() {
        return this.hprDetectionConfig;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final DetectionBean getExpressionDetectionConfig() {
        return this.expressionDetectionConfig;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final DetectionBean getPackageDetectionConfig() {
        return this.packageDetectionConfig;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MsgPushInfo getMsgPushInfo() {
        return this.msgPushInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MotionDetectConfig getMotionDetectionConfig() {
        return this.motionDetectionConfig;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final HumanRecognitionInfo getHumanRecognitionInfo() {
        return this.humanRecognitionInfo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BabyCryingDetectionInfo getBabyCryDetectionInfo() {
        return this.babyCryDetectionInfo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TargetTrackInfo getTargetTrackInfo() {
        return this.targetTrackInfo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final DetectionBean getAlarmDetectionConfig() {
        return this.alarmDetectionConfig;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final DetectionBean getPetDetectionInfo() {
        return this.petDetectionInfo;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final DetectionBean getVehicleDetectionInfo() {
        return this.vehicleDetectionInfo;
    }

    public final DetectionSetting copy(AlarmInfo alarmInfo, MsgPushInfo msgPushInfo, MotionDetectConfig motionDetectionConfig, HumanRecognitionInfo humanRecognitionInfo, BabyCryingDetectionInfo babyCryDetectionInfo, TargetTrackInfo targetTrackInfo, DetectionBean alarmDetectionConfig, DetectionBean petDetectionInfo, DetectionBean vehicleDetectionInfo, BatCamAlarmConfig batCamAlarmConfig, DetectionBean barkDetectionConfig, DetectionBean meowDetectionConfig, DetectionBean glassDetectionConfig, DetectionBean hprDetectionConfig, DetectionBean expressionDetectionConfig, DetectionBean packageDetectionConfig) {
        return new DetectionSetting(alarmInfo, msgPushInfo, motionDetectionConfig, humanRecognitionInfo, babyCryDetectionInfo, targetTrackInfo, alarmDetectionConfig, petDetectionInfo, vehicleDetectionInfo, batCamAlarmConfig, barkDetectionConfig, meowDetectionConfig, glassDetectionConfig, hprDetectionConfig, expressionDetectionConfig, packageDetectionConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetectionSetting)) {
            return false;
        }
        DetectionSetting detectionSetting = (DetectionSetting) other;
        return j.c(this.alarmInfo, detectionSetting.alarmInfo) && j.c(this.msgPushInfo, detectionSetting.msgPushInfo) && j.c(this.motionDetectionConfig, detectionSetting.motionDetectionConfig) && j.c(this.humanRecognitionInfo, detectionSetting.humanRecognitionInfo) && j.c(this.babyCryDetectionInfo, detectionSetting.babyCryDetectionInfo) && j.c(this.targetTrackInfo, detectionSetting.targetTrackInfo) && j.c(this.alarmDetectionConfig, detectionSetting.alarmDetectionConfig) && j.c(this.petDetectionInfo, detectionSetting.petDetectionInfo) && j.c(this.vehicleDetectionInfo, detectionSetting.vehicleDetectionInfo) && j.c(this.batCamAlarmConfig, detectionSetting.batCamAlarmConfig) && j.c(this.barkDetectionConfig, detectionSetting.barkDetectionConfig) && j.c(this.meowDetectionConfig, detectionSetting.meowDetectionConfig) && j.c(this.glassDetectionConfig, detectionSetting.glassDetectionConfig) && j.c(this.hprDetectionConfig, detectionSetting.hprDetectionConfig) && j.c(this.expressionDetectionConfig, detectionSetting.expressionDetectionConfig) && j.c(this.packageDetectionConfig, detectionSetting.packageDetectionConfig);
    }

    public final DetectionBean getAlarmDetectionConfig() {
        return this.alarmDetectionConfig;
    }

    public final AlarmInfo getAlarmInfo() {
        return this.alarmInfo;
    }

    public final BabyCryingDetectionInfo getBabyCryDetectionInfo() {
        return this.babyCryDetectionInfo;
    }

    public final DetectionBean getBarkDetectionConfig() {
        return this.barkDetectionConfig;
    }

    public final BatCamAlarmConfig getBatCamAlarmConfig() {
        return this.batCamAlarmConfig;
    }

    public final DetectionBean getExpressionDetectionConfig() {
        return this.expressionDetectionConfig;
    }

    public final DetectionBean getGlassDetectionConfig() {
        return this.glassDetectionConfig;
    }

    public final DetectionBean getHprDetectionConfig() {
        return this.hprDetectionConfig;
    }

    public final HumanRecognitionInfo getHumanRecognitionInfo() {
        return this.humanRecognitionInfo;
    }

    public final DetectionBean getMeowDetectionConfig() {
        return this.meowDetectionConfig;
    }

    public final MotionDetectConfig getMotionDetectionConfig() {
        return this.motionDetectionConfig;
    }

    public final MsgPushInfo getMsgPushInfo() {
        return this.msgPushInfo;
    }

    public final DetectionBean getPackageDetectionConfig() {
        return this.packageDetectionConfig;
    }

    public final DetectionBean getPetDetectionInfo() {
        return this.petDetectionInfo;
    }

    public final TargetTrackInfo getTargetTrackInfo() {
        return this.targetTrackInfo;
    }

    public final DetectionBean getVehicleDetectionInfo() {
        return this.vehicleDetectionInfo;
    }

    public int hashCode() {
        AlarmInfo alarmInfo = this.alarmInfo;
        int iHashCode = (alarmInfo == null ? 0 : alarmInfo.hashCode()) * 31;
        MsgPushInfo msgPushInfo = this.msgPushInfo;
        int iHashCode2 = (iHashCode + (msgPushInfo == null ? 0 : msgPushInfo.hashCode())) * 31;
        MotionDetectConfig motionDetectConfig = this.motionDetectionConfig;
        int iHashCode3 = (iHashCode2 + (motionDetectConfig == null ? 0 : motionDetectConfig.hashCode())) * 31;
        HumanRecognitionInfo humanRecognitionInfo = this.humanRecognitionInfo;
        int iHashCode4 = (iHashCode3 + (humanRecognitionInfo == null ? 0 : humanRecognitionInfo.hashCode())) * 31;
        BabyCryingDetectionInfo babyCryingDetectionInfo = this.babyCryDetectionInfo;
        int iHashCode5 = (iHashCode4 + (babyCryingDetectionInfo == null ? 0 : babyCryingDetectionInfo.hashCode())) * 31;
        TargetTrackInfo targetTrackInfo = this.targetTrackInfo;
        int iHashCode6 = (iHashCode5 + (targetTrackInfo == null ? 0 : targetTrackInfo.hashCode())) * 31;
        DetectionBean detectionBean = this.alarmDetectionConfig;
        int iHashCode7 = (iHashCode6 + (detectionBean == null ? 0 : detectionBean.hashCode())) * 31;
        DetectionBean detectionBean2 = this.petDetectionInfo;
        int iHashCode8 = (iHashCode7 + (detectionBean2 == null ? 0 : detectionBean2.hashCode())) * 31;
        DetectionBean detectionBean3 = this.vehicleDetectionInfo;
        int iHashCode9 = (iHashCode8 + (detectionBean3 == null ? 0 : detectionBean3.hashCode())) * 31;
        BatCamAlarmConfig batCamAlarmConfig = this.batCamAlarmConfig;
        int iHashCode10 = (iHashCode9 + (batCamAlarmConfig == null ? 0 : batCamAlarmConfig.hashCode())) * 31;
        DetectionBean detectionBean4 = this.barkDetectionConfig;
        int iHashCode11 = (iHashCode10 + (detectionBean4 == null ? 0 : detectionBean4.hashCode())) * 31;
        DetectionBean detectionBean5 = this.meowDetectionConfig;
        int iHashCode12 = (iHashCode11 + (detectionBean5 == null ? 0 : detectionBean5.hashCode())) * 31;
        DetectionBean detectionBean6 = this.glassDetectionConfig;
        int iHashCode13 = (iHashCode12 + (detectionBean6 == null ? 0 : detectionBean6.hashCode())) * 31;
        DetectionBean detectionBean7 = this.hprDetectionConfig;
        int iHashCode14 = (iHashCode13 + (detectionBean7 == null ? 0 : detectionBean7.hashCode())) * 31;
        DetectionBean detectionBean8 = this.expressionDetectionConfig;
        int iHashCode15 = (iHashCode14 + (detectionBean8 == null ? 0 : detectionBean8.hashCode())) * 31;
        DetectionBean detectionBean9 = this.packageDetectionConfig;
        return iHashCode15 + (detectionBean9 != null ? detectionBean9.hashCode() : 0);
    }

    public final void setAlarmDetectionConfig(DetectionBean detectionBean) {
        this.alarmDetectionConfig = detectionBean;
    }

    public final void setAlarmInfo(AlarmInfo alarmInfo) {
        this.alarmInfo = alarmInfo;
    }

    public final void setBabyCryDetectionInfo(BabyCryingDetectionInfo babyCryingDetectionInfo) {
        this.babyCryDetectionInfo = babyCryingDetectionInfo;
    }

    public final void setBarkDetectionConfig(DetectionBean detectionBean) {
        this.barkDetectionConfig = detectionBean;
    }

    public final void setBatCamAlarmConfig(BatCamAlarmConfig batCamAlarmConfig) {
        this.batCamAlarmConfig = batCamAlarmConfig;
    }

    public final void setExpressionDetectionConfig(DetectionBean detectionBean) {
        this.expressionDetectionConfig = detectionBean;
    }

    public final void setGlassDetectionConfig(DetectionBean detectionBean) {
        this.glassDetectionConfig = detectionBean;
    }

    public final void setHprDetectionConfig(DetectionBean detectionBean) {
        this.hprDetectionConfig = detectionBean;
    }

    public final void setHumanRecognitionInfo(HumanRecognitionInfo humanRecognitionInfo) {
        this.humanRecognitionInfo = humanRecognitionInfo;
    }

    public final void setMeowDetectionConfig(DetectionBean detectionBean) {
        this.meowDetectionConfig = detectionBean;
    }

    public final void setMotionDetectionConfig(MotionDetectConfig motionDetectConfig) {
        this.motionDetectionConfig = motionDetectConfig;
    }

    public final void setMsgPushInfo(MsgPushInfo msgPushInfo) {
        this.msgPushInfo = msgPushInfo;
    }

    public final void setPackageDetectionConfig(DetectionBean detectionBean) {
        this.packageDetectionConfig = detectionBean;
    }

    public final void setPetDetectionInfo(DetectionBean detectionBean) {
        this.petDetectionInfo = detectionBean;
    }

    public final void setTargetTrackInfo(TargetTrackInfo targetTrackInfo) {
        this.targetTrackInfo = targetTrackInfo;
    }

    public final void setVehicleDetectionInfo(DetectionBean detectionBean) {
        this.vehicleDetectionInfo = detectionBean;
    }

    public String toString() {
        return "DetectionSetting(alarmInfo=" + this.alarmInfo + ", msgPushInfo=" + this.msgPushInfo + ", motionDetectionConfig=" + this.motionDetectionConfig + ", humanRecognitionInfo=" + this.humanRecognitionInfo + ", babyCryDetectionInfo=" + this.babyCryDetectionInfo + ", targetTrackInfo=" + this.targetTrackInfo + ", alarmDetectionConfig=" + this.alarmDetectionConfig + ", petDetectionInfo=" + this.petDetectionInfo + ", vehicleDetectionInfo=" + this.vehicleDetectionInfo + ", batCamAlarmConfig=" + this.batCamAlarmConfig + ", barkDetectionConfig=" + this.barkDetectionConfig + ", meowDetectionConfig=" + this.meowDetectionConfig + ", glassDetectionConfig=" + this.glassDetectionConfig + ", hprDetectionConfig=" + this.hprDetectionConfig + ", expressionDetectionConfig=" + this.expressionDetectionConfig + ", packageDetectionConfig=" + this.packageDetectionConfig + ')';
    }
}

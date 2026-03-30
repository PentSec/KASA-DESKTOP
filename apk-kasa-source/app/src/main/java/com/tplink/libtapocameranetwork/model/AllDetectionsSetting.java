package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bF\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \\2\u00020\u0001:\u0001\\B\u009b\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0018J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u000fHÆ\u0003J½\u0001\u0010T\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010U\u001a\u00020V2\b\u0010W\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010X\u001a\u00020YHÖ\u0001J\t\u0010Z\u001a\u00020[HÖ\u0001R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001cR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001a\"\u0004\b&\u0010\u001cR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001a\"\u0004\b(\u0010\u001cR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001a\"\u0004\b6\u0010\u001cR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u001a\"\u0004\b<\u0010\u001cR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u001a\"\u0004\b>\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u001a\"\u0004\bD\u0010\u001c¨\u0006]"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/AllDetectionsSetting;", "", "motionDetectionInfo", "Lcom/tplink/libtapocameranetwork/model/MotionDetectionInfo;", "lineCrossingDetectionInfo", "Lcom/tplink/libtapocameranetwork/model/LineCrossingDetectionInfo;", "intrusionDetectionInfo", "Lcom/tplink/libtapocameranetwork/model/IntrusionDetectionInfo;", "tamperDetectConfig", "Lcom/tplink/libtapocameranetwork/model/TamperDetectConfig;", "humanRecognitionInfo", "Lcom/tplink/libtapocameranetwork/model/HumanRecognitionInfo;", "babyCryDetectionInfo", "Lcom/tplink/libtapocameranetwork/model/BabyCryingDetectionInfo;", "petDetectionInfo", "Lcom/tplink/libtapocameranetwork/model/DetectionBean;", "vehicleDetectionInfo", "barkDetectionConfig", "meowDetectionConfig", "glassDetectionConfig", "alarmDetectionConfig", "hprDetectionConfig", "expressionDetectionConfig", "packageDetectionConfig", "(Lcom/tplink/libtapocameranetwork/model/MotionDetectionInfo;Lcom/tplink/libtapocameranetwork/model/LineCrossingDetectionInfo;Lcom/tplink/libtapocameranetwork/model/IntrusionDetectionInfo;Lcom/tplink/libtapocameranetwork/model/TamperDetectConfig;Lcom/tplink/libtapocameranetwork/model/HumanRecognitionInfo;Lcom/tplink/libtapocameranetwork/model/BabyCryingDetectionInfo;Lcom/tplink/libtapocameranetwork/model/DetectionBean;Lcom/tplink/libtapocameranetwork/model/DetectionBean;Lcom/tplink/libtapocameranetwork/model/DetectionBean;Lcom/tplink/libtapocameranetwork/model/DetectionBean;Lcom/tplink/libtapocameranetwork/model/DetectionBean;Lcom/tplink/libtapocameranetwork/model/DetectionBean;Lcom/tplink/libtapocameranetwork/model/DetectionBean;Lcom/tplink/libtapocameranetwork/model/DetectionBean;Lcom/tplink/libtapocameranetwork/model/DetectionBean;)V", "getAlarmDetectionConfig", "()Lcom/tplink/libtapocameranetwork/model/DetectionBean;", "setAlarmDetectionConfig", "(Lcom/tplink/libtapocameranetwork/model/DetectionBean;)V", "getBabyCryDetectionInfo", "()Lcom/tplink/libtapocameranetwork/model/BabyCryingDetectionInfo;", "setBabyCryDetectionInfo", "(Lcom/tplink/libtapocameranetwork/model/BabyCryingDetectionInfo;)V", "getBarkDetectionConfig", "setBarkDetectionConfig", "getExpressionDetectionConfig", "setExpressionDetectionConfig", "getGlassDetectionConfig", "setGlassDetectionConfig", "getHprDetectionConfig", "setHprDetectionConfig", "getHumanRecognitionInfo", "()Lcom/tplink/libtapocameranetwork/model/HumanRecognitionInfo;", "setHumanRecognitionInfo", "(Lcom/tplink/libtapocameranetwork/model/HumanRecognitionInfo;)V", "getIntrusionDetectionInfo", "()Lcom/tplink/libtapocameranetwork/model/IntrusionDetectionInfo;", "setIntrusionDetectionInfo", "(Lcom/tplink/libtapocameranetwork/model/IntrusionDetectionInfo;)V", "getLineCrossingDetectionInfo", "()Lcom/tplink/libtapocameranetwork/model/LineCrossingDetectionInfo;", "setLineCrossingDetectionInfo", "(Lcom/tplink/libtapocameranetwork/model/LineCrossingDetectionInfo;)V", "getMeowDetectionConfig", "setMeowDetectionConfig", "getMotionDetectionInfo", "()Lcom/tplink/libtapocameranetwork/model/MotionDetectionInfo;", "setMotionDetectionInfo", "(Lcom/tplink/libtapocameranetwork/model/MotionDetectionInfo;)V", "getPackageDetectionConfig", "setPackageDetectionConfig", "getPetDetectionInfo", "setPetDetectionInfo", "getTamperDetectConfig", "()Lcom/tplink/libtapocameranetwork/model/TamperDetectConfig;", "setTamperDetectConfig", "(Lcom/tplink/libtapocameranetwork/model/TamperDetectConfig;)V", "getVehicleDetectionInfo", "setVehicleDetectionInfo", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AllDetectionsSetting {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private DetectionBean alarmDetectionConfig;
    private BabyCryingDetectionInfo babyCryDetectionInfo;
    private DetectionBean barkDetectionConfig;
    private DetectionBean expressionDetectionConfig;
    private DetectionBean glassDetectionConfig;
    private DetectionBean hprDetectionConfig;
    private HumanRecognitionInfo humanRecognitionInfo;
    private IntrusionDetectionInfo intrusionDetectionInfo;
    private LineCrossingDetectionInfo lineCrossingDetectionInfo;
    private DetectionBean meowDetectionConfig;
    private MotionDetectionInfo motionDetectionInfo;
    private DetectionBean packageDetectionConfig;
    private DetectionBean petDetectionInfo;
    private TamperDetectConfig tamperDetectConfig;
    private DetectionBean vehicleDetectionInfo;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/AllDetectionsSetting$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromMultipleResponse;", "Lcom/tplink/libtapocameranetwork/model/AllDetectionsSetting;", "()V", "fromMultipleResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/MultipleResponse;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromMultipleResponse<AllDetectionsSetting> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromMultipleResponse
        public AllDetectionsSetting fromMultipleResponse(MultipleResponse response) {
            j.h(response, "response");
            AllDetectionsSetting allDetectionsSetting = new AllDetectionsSetting(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
            List<Response<Wrappers>> responses = response.getResponses();
            if (responses != null) {
                for (Response<Wrappers> response2 : responses) {
                    Wrappers result = response2.getResult();
                    String method = response2.getMethod();
                    if (j.c(method, Method.GET_DETECTION_CONFIG.getValue())) {
                        allDetectionsSetting.setMotionDetectionInfo(new MotionDetectionInfo(result));
                    } else if (j.c(method, Method.GET_LINE_CROSSING_DETECTION_CONFIG.getValue())) {
                        allDetectionsSetting.setLineCrossingDetectionInfo(new LineCrossingDetectionInfo(result));
                    } else if (j.c(method, Method.GET_INTRUSION_DETECTION_CONFIG.getValue())) {
                        allDetectionsSetting.setIntrusionDetectionInfo(new IntrusionDetectionInfo(result));
                    } else if (j.c(method, Method.GET_TAMPER_DETECTION_CONFIG.getValue())) {
                        allDetectionsSetting.setTamperDetectConfig((TamperDetectConfig) Model.typeCast(result, Module.TAMPER_DETECTION, Section.TAMPER_DET));
                    } else if (j.c(method, Method.GET_PERSON_DETECTION_CONFIG.getValue())) {
                        allDetectionsSetting.setHumanRecognitionInfo((HumanRecognitionInfo) Model.typeCast(result, Module.PEOPLE_DETECTION, Section.DETECTION));
                    } else if (j.c(method, Method.GET_BCD_CONFIG.getValue())) {
                        allDetectionsSetting.setBabyCryDetectionInfo((BabyCryingDetectionInfo) Model.typeCast(result, Module.SOUND_DETECTION, Section.BABY_CRYING_DETECTION));
                    } else if (j.c(method, Method.GET_PET_DETECTION_CONFIG.getValue())) {
                        allDetectionsSetting.setPetDetectionInfo((DetectionBean) Model.typeCast(result, Module.PET_DETECTION, Section.DETECTION));
                    } else if (j.c(method, Method.GET_VEHICLE_DETECTION_CONFIG.getValue())) {
                        allDetectionsSetting.setVehicleDetectionInfo((DetectionBean) Model.typeCast(result, Module.VEHICLE_DETECTION, Section.DETECTION));
                    } else if (j.c(method, Method.GET_ALARM_DETECTION_CONFIG.getValue())) {
                        allDetectionsSetting.setAlarmDetectionConfig((DetectionBean) Model.typeCast(result, Module.ALARM_DETECTION, Section.DETECTION));
                    } else if (j.c(method, Method.GET_BARK_DETECTION_CONFIG.getValue())) {
                        allDetectionsSetting.setBarkDetectionConfig((DetectionBean) Model.typeCast(result, Module.BARK_DETECTION, Section.DETECTION));
                    } else if (j.c(method, Method.GET_MEOW_DETECTION_CONFIG.getValue())) {
                        allDetectionsSetting.setMeowDetectionConfig((DetectionBean) Model.typeCast(result, Module.MEOW_DETECTION, Section.DETECTION));
                    } else if (j.c(method, Method.GET_GLASS_DETECTION_CONFIG.getValue())) {
                        allDetectionsSetting.setGlassDetectionConfig((DetectionBean) Model.typeCast(result, Module.GLASS_DETECTION, Section.DETECTION));
                    } else if (j.c(method, Method.GET_HPR_DETECTION_CONFIG.getValue())) {
                        allDetectionsSetting.setHprDetectionConfig((DetectionBean) Model.typeCast(result, Module.HPR_DETECTION, Section.DETECTION));
                    } else if (j.c(method, Method.GET_EXPRESSION_DETECTION_CONFIG.getValue())) {
                        allDetectionsSetting.setExpressionDetectionConfig((DetectionBean) Model.typeCast(result, Module.EXPRESSION_DETECTION, Section.DETECTION));
                    } else if (j.c(method, Method.GET_PACKAGE_DETECTION_CONFIG.getValue())) {
                        allDetectionsSetting.setPackageDetectionConfig((DetectionBean) Model.typeCast(result, Module.PACKAGE_DETECTION, Section.DETECTION));
                    }
                }
            }
            return allDetectionsSetting;
        }
    }

    public AllDetectionsSetting(MotionDetectionInfo motionDetectionInfo, LineCrossingDetectionInfo lineCrossingDetectionInfo, IntrusionDetectionInfo intrusionDetectionInfo, TamperDetectConfig tamperDetectConfig, HumanRecognitionInfo humanRecognitionInfo, BabyCryingDetectionInfo babyCryingDetectionInfo, DetectionBean detectionBean, DetectionBean detectionBean2, DetectionBean detectionBean3, DetectionBean detectionBean4, DetectionBean detectionBean5, DetectionBean detectionBean6, DetectionBean detectionBean7, DetectionBean detectionBean8, DetectionBean detectionBean9) {
        this.motionDetectionInfo = motionDetectionInfo;
        this.lineCrossingDetectionInfo = lineCrossingDetectionInfo;
        this.intrusionDetectionInfo = intrusionDetectionInfo;
        this.tamperDetectConfig = tamperDetectConfig;
        this.humanRecognitionInfo = humanRecognitionInfo;
        this.babyCryDetectionInfo = babyCryingDetectionInfo;
        this.petDetectionInfo = detectionBean;
        this.vehicleDetectionInfo = detectionBean2;
        this.barkDetectionConfig = detectionBean3;
        this.meowDetectionConfig = detectionBean4;
        this.glassDetectionConfig = detectionBean5;
        this.alarmDetectionConfig = detectionBean6;
        this.hprDetectionConfig = detectionBean7;
        this.expressionDetectionConfig = detectionBean8;
        this.packageDetectionConfig = detectionBean9;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MotionDetectionInfo getMotionDetectionInfo() {
        return this.motionDetectionInfo;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final DetectionBean getMeowDetectionConfig() {
        return this.meowDetectionConfig;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final DetectionBean getGlassDetectionConfig() {
        return this.glassDetectionConfig;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final DetectionBean getAlarmDetectionConfig() {
        return this.alarmDetectionConfig;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final DetectionBean getHprDetectionConfig() {
        return this.hprDetectionConfig;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final DetectionBean getExpressionDetectionConfig() {
        return this.expressionDetectionConfig;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final DetectionBean getPackageDetectionConfig() {
        return this.packageDetectionConfig;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LineCrossingDetectionInfo getLineCrossingDetectionInfo() {
        return this.lineCrossingDetectionInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final IntrusionDetectionInfo getIntrusionDetectionInfo() {
        return this.intrusionDetectionInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TamperDetectConfig getTamperDetectConfig() {
        return this.tamperDetectConfig;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final HumanRecognitionInfo getHumanRecognitionInfo() {
        return this.humanRecognitionInfo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final BabyCryingDetectionInfo getBabyCryDetectionInfo() {
        return this.babyCryDetectionInfo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final DetectionBean getPetDetectionInfo() {
        return this.petDetectionInfo;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final DetectionBean getVehicleDetectionInfo() {
        return this.vehicleDetectionInfo;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final DetectionBean getBarkDetectionConfig() {
        return this.barkDetectionConfig;
    }

    public final AllDetectionsSetting copy(MotionDetectionInfo motionDetectionInfo, LineCrossingDetectionInfo lineCrossingDetectionInfo, IntrusionDetectionInfo intrusionDetectionInfo, TamperDetectConfig tamperDetectConfig, HumanRecognitionInfo humanRecognitionInfo, BabyCryingDetectionInfo babyCryDetectionInfo, DetectionBean petDetectionInfo, DetectionBean vehicleDetectionInfo, DetectionBean barkDetectionConfig, DetectionBean meowDetectionConfig, DetectionBean glassDetectionConfig, DetectionBean alarmDetectionConfig, DetectionBean hprDetectionConfig, DetectionBean expressionDetectionConfig, DetectionBean packageDetectionConfig) {
        return new AllDetectionsSetting(motionDetectionInfo, lineCrossingDetectionInfo, intrusionDetectionInfo, tamperDetectConfig, humanRecognitionInfo, babyCryDetectionInfo, petDetectionInfo, vehicleDetectionInfo, barkDetectionConfig, meowDetectionConfig, glassDetectionConfig, alarmDetectionConfig, hprDetectionConfig, expressionDetectionConfig, packageDetectionConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AllDetectionsSetting)) {
            return false;
        }
        AllDetectionsSetting allDetectionsSetting = (AllDetectionsSetting) other;
        return j.c(this.motionDetectionInfo, allDetectionsSetting.motionDetectionInfo) && j.c(this.lineCrossingDetectionInfo, allDetectionsSetting.lineCrossingDetectionInfo) && j.c(this.intrusionDetectionInfo, allDetectionsSetting.intrusionDetectionInfo) && j.c(this.tamperDetectConfig, allDetectionsSetting.tamperDetectConfig) && j.c(this.humanRecognitionInfo, allDetectionsSetting.humanRecognitionInfo) && j.c(this.babyCryDetectionInfo, allDetectionsSetting.babyCryDetectionInfo) && j.c(this.petDetectionInfo, allDetectionsSetting.petDetectionInfo) && j.c(this.vehicleDetectionInfo, allDetectionsSetting.vehicleDetectionInfo) && j.c(this.barkDetectionConfig, allDetectionsSetting.barkDetectionConfig) && j.c(this.meowDetectionConfig, allDetectionsSetting.meowDetectionConfig) && j.c(this.glassDetectionConfig, allDetectionsSetting.glassDetectionConfig) && j.c(this.alarmDetectionConfig, allDetectionsSetting.alarmDetectionConfig) && j.c(this.hprDetectionConfig, allDetectionsSetting.hprDetectionConfig) && j.c(this.expressionDetectionConfig, allDetectionsSetting.expressionDetectionConfig) && j.c(this.packageDetectionConfig, allDetectionsSetting.packageDetectionConfig);
    }

    public final DetectionBean getAlarmDetectionConfig() {
        return this.alarmDetectionConfig;
    }

    public final BabyCryingDetectionInfo getBabyCryDetectionInfo() {
        return this.babyCryDetectionInfo;
    }

    public final DetectionBean getBarkDetectionConfig() {
        return this.barkDetectionConfig;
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

    public final IntrusionDetectionInfo getIntrusionDetectionInfo() {
        return this.intrusionDetectionInfo;
    }

    public final LineCrossingDetectionInfo getLineCrossingDetectionInfo() {
        return this.lineCrossingDetectionInfo;
    }

    public final DetectionBean getMeowDetectionConfig() {
        return this.meowDetectionConfig;
    }

    public final MotionDetectionInfo getMotionDetectionInfo() {
        return this.motionDetectionInfo;
    }

    public final DetectionBean getPackageDetectionConfig() {
        return this.packageDetectionConfig;
    }

    public final DetectionBean getPetDetectionInfo() {
        return this.petDetectionInfo;
    }

    public final TamperDetectConfig getTamperDetectConfig() {
        return this.tamperDetectConfig;
    }

    public final DetectionBean getVehicleDetectionInfo() {
        return this.vehicleDetectionInfo;
    }

    public int hashCode() {
        MotionDetectionInfo motionDetectionInfo = this.motionDetectionInfo;
        int iHashCode = (motionDetectionInfo == null ? 0 : motionDetectionInfo.hashCode()) * 31;
        LineCrossingDetectionInfo lineCrossingDetectionInfo = this.lineCrossingDetectionInfo;
        int iHashCode2 = (iHashCode + (lineCrossingDetectionInfo == null ? 0 : lineCrossingDetectionInfo.hashCode())) * 31;
        IntrusionDetectionInfo intrusionDetectionInfo = this.intrusionDetectionInfo;
        int iHashCode3 = (iHashCode2 + (intrusionDetectionInfo == null ? 0 : intrusionDetectionInfo.hashCode())) * 31;
        TamperDetectConfig tamperDetectConfig = this.tamperDetectConfig;
        int iHashCode4 = (iHashCode3 + (tamperDetectConfig == null ? 0 : tamperDetectConfig.hashCode())) * 31;
        HumanRecognitionInfo humanRecognitionInfo = this.humanRecognitionInfo;
        int iHashCode5 = (iHashCode4 + (humanRecognitionInfo == null ? 0 : humanRecognitionInfo.hashCode())) * 31;
        BabyCryingDetectionInfo babyCryingDetectionInfo = this.babyCryDetectionInfo;
        int iHashCode6 = (iHashCode5 + (babyCryingDetectionInfo == null ? 0 : babyCryingDetectionInfo.hashCode())) * 31;
        DetectionBean detectionBean = this.petDetectionInfo;
        int iHashCode7 = (iHashCode6 + (detectionBean == null ? 0 : detectionBean.hashCode())) * 31;
        DetectionBean detectionBean2 = this.vehicleDetectionInfo;
        int iHashCode8 = (iHashCode7 + (detectionBean2 == null ? 0 : detectionBean2.hashCode())) * 31;
        DetectionBean detectionBean3 = this.barkDetectionConfig;
        int iHashCode9 = (iHashCode8 + (detectionBean3 == null ? 0 : detectionBean3.hashCode())) * 31;
        DetectionBean detectionBean4 = this.meowDetectionConfig;
        int iHashCode10 = (iHashCode9 + (detectionBean4 == null ? 0 : detectionBean4.hashCode())) * 31;
        DetectionBean detectionBean5 = this.glassDetectionConfig;
        int iHashCode11 = (iHashCode10 + (detectionBean5 == null ? 0 : detectionBean5.hashCode())) * 31;
        DetectionBean detectionBean6 = this.alarmDetectionConfig;
        int iHashCode12 = (iHashCode11 + (detectionBean6 == null ? 0 : detectionBean6.hashCode())) * 31;
        DetectionBean detectionBean7 = this.hprDetectionConfig;
        int iHashCode13 = (iHashCode12 + (detectionBean7 == null ? 0 : detectionBean7.hashCode())) * 31;
        DetectionBean detectionBean8 = this.expressionDetectionConfig;
        int iHashCode14 = (iHashCode13 + (detectionBean8 == null ? 0 : detectionBean8.hashCode())) * 31;
        DetectionBean detectionBean9 = this.packageDetectionConfig;
        return iHashCode14 + (detectionBean9 != null ? detectionBean9.hashCode() : 0);
    }

    public final void setAlarmDetectionConfig(DetectionBean detectionBean) {
        this.alarmDetectionConfig = detectionBean;
    }

    public final void setBabyCryDetectionInfo(BabyCryingDetectionInfo babyCryingDetectionInfo) {
        this.babyCryDetectionInfo = babyCryingDetectionInfo;
    }

    public final void setBarkDetectionConfig(DetectionBean detectionBean) {
        this.barkDetectionConfig = detectionBean;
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

    public final void setIntrusionDetectionInfo(IntrusionDetectionInfo intrusionDetectionInfo) {
        this.intrusionDetectionInfo = intrusionDetectionInfo;
    }

    public final void setLineCrossingDetectionInfo(LineCrossingDetectionInfo lineCrossingDetectionInfo) {
        this.lineCrossingDetectionInfo = lineCrossingDetectionInfo;
    }

    public final void setMeowDetectionConfig(DetectionBean detectionBean) {
        this.meowDetectionConfig = detectionBean;
    }

    public final void setMotionDetectionInfo(MotionDetectionInfo motionDetectionInfo) {
        this.motionDetectionInfo = motionDetectionInfo;
    }

    public final void setPackageDetectionConfig(DetectionBean detectionBean) {
        this.packageDetectionConfig = detectionBean;
    }

    public final void setPetDetectionInfo(DetectionBean detectionBean) {
        this.petDetectionInfo = detectionBean;
    }

    public final void setTamperDetectConfig(TamperDetectConfig tamperDetectConfig) {
        this.tamperDetectConfig = tamperDetectConfig;
    }

    public final void setVehicleDetectionInfo(DetectionBean detectionBean) {
        this.vehicleDetectionInfo = detectionBean;
    }

    public String toString() {
        return "AllDetectionsSetting(motionDetectionInfo=" + this.motionDetectionInfo + ", lineCrossingDetectionInfo=" + this.lineCrossingDetectionInfo + ", intrusionDetectionInfo=" + this.intrusionDetectionInfo + ", tamperDetectConfig=" + this.tamperDetectConfig + ", humanRecognitionInfo=" + this.humanRecognitionInfo + ", babyCryDetectionInfo=" + this.babyCryDetectionInfo + ", petDetectionInfo=" + this.petDetectionInfo + ", vehicleDetectionInfo=" + this.vehicleDetectionInfo + ", barkDetectionConfig=" + this.barkDetectionConfig + ", meowDetectionConfig=" + this.meowDetectionConfig + ", glassDetectionConfig=" + this.glassDetectionConfig + ", alarmDetectionConfig=" + this.alarmDetectionConfig + ", hprDetectionConfig=" + this.hprDetectionConfig + ", expressionDetectionConfig=" + this.expressionDetectionConfig + ", packageDetectionConfig=" + this.packageDetectionConfig + ')';
    }
}

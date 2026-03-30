package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bs\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 ¥\u00012\u00020\u0001:\u0002¥\u0001B\u0089\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001d\u0012\b\u0010!\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010#\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010$\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010%\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010&\u001a\u0004\u0018\u00010'\u0012\b\u0010(\u001a\u0004\u0018\u00010)\u0012\b\u0010*\u001a\u0004\u0018\u00010'\u0012\b\u0010+\u001a\u0004\u0018\u00010,¢\u0006\u0002\u0010-J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\f\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\f\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\f\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\f\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\f\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\f\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\f\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\f\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\f\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\f\u0010\u0093\u0001\u001a\u0004\u0018\u00010'HÆ\u0003J\f\u0010\u0094\u0001\u001a\u0004\u0018\u00010)HÆ\u0003J\f\u0010\u0095\u0001\u001a\u0004\u0018\u00010'HÆ\u0003J\f\u0010\u0096\u0001\u001a\u0004\u0018\u00010,HÆ\u0003J\f\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\f\u0010\u0098\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\f\u0010\u009a\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003J\f\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\f\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\f\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u0013HÆ\u0003JÂ\u0002\u0010\u009e\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,HÆ\u0001J\u0016\u0010\u009f\u0001\u001a\u00030 \u00012\t\u0010¡\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u000b\u0010¢\u0001\u001a\u00030£\u0001HÖ\u0001J\n\u0010¤\u0001\u001a\u00020\u0013HÖ\u0001R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001c\u0010 \u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010/\"\u0004\b;\u00101R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001c\u0010+\u001a\u0004\u0018\u00010,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001c\u0010(\u001a\u0004\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001c\u0010&\u001a\u0004\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001c\u0010%\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010/\"\u0004\bM\u00101R\u001c\u0010\"\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010/\"\u0004\bO\u00101R\u001c\u0010#\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010/\"\u0004\bQ\u00101R\u001c\u0010*\u001a\u0004\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010I\"\u0004\bS\u0010KR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u001c\u0010!\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010/\"\u0004\be\u00101R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\u001c\u0010$\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010/\"\u0004\bs\u00101R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010/\"\u0004\bu\u00101R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u0010/\"\u0004\b\u007f\u00101R \u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001¨\u0006¦\u0001"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/SettingCompositeV2;", "", "lensMaskInfo", "Lcom/tplink/libtapocameranetwork/model/LensMaskInfo;", "motionDetectionInfo", "Lcom/tplink/libtapocameranetwork/model/MotionDetectionInfo;", "alarmInfo", "Lcom/tplink/libtapocameranetwork/model/AlarmInfo;", "batCamAlarmConfig", "Lcom/tplink/libtapocameranetwork/model/BatCamAlarmConfig;", "lineCrossingDetectionInfo", "Lcom/tplink/libtapocameranetwork/model/LineCrossingDetectionInfo;", "intrusionDetectionInfo", "Lcom/tplink/libtapocameranetwork/model/IntrusionDetectionInfo;", "tamperDetectConfig", "Lcom/tplink/libtapocameranetwork/model/TamperDetectConfig;", "recordPlanInfo", "Lcom/tplink/libtapocameranetwork/model/RecordPlanInfo;", "nightVisionMode", "", "nightVisionCapability", "Lcom/tplink/libtapocameranetwork/model/NightVisionCapability;", "whiteLampConfig", "Lcom/tplink/libtapocameranetwork/model/ImageFlip;", "babyCryDetectionInfo", "Lcom/tplink/libtapocameranetwork/model/BabyCryingDetectionInfo;", "humanRecognitionInfo", "Lcom/tplink/libtapocameranetwork/model/HumanRecognitionInfo;", "petDetectionInfo", "Lcom/tplink/libtapocameranetwork/model/DetectionBean;", "vehicleDetectionInfo", "alarmDetectionInfo", "barkDetectionConfig", "meowDetectionConfig", "glassDetectionConfig", "hprDetectionConfig", "packageDetectionConfig", "expressionDetectionConfig", "chargingPrivacyModeStatus", "Lcom/tplink/libtapocameranetwork/model/CommonStatus;", "batteryPowerSave", "Lcom/tplink/libtapocameranetwork/model/BatteryPowerSave;", "hubSirenEnable", "batteryCapability", "Lcom/tplink/libtapocameranetwork/model/BatteryCapability;", "(Lcom/tplink/libtapocameranetwork/model/LensMaskInfo;Lcom/tplink/libtapocameranetwork/model/MotionDetectionInfo;Lcom/tplink/libtapocameranetwork/model/AlarmInfo;Lcom/tplink/libtapocameranetwork/model/BatCamAlarmConfig;Lcom/tplink/libtapocameranetwork/model/LineCrossingDetectionInfo;Lcom/tplink/libtapocameranetwork/model/IntrusionDetectionInfo;Lcom/tplink/libtapocameranetwork/model/TamperDetectConfig;Lcom/tplink/libtapocameranetwork/model/RecordPlanInfo;Ljava/lang/String;Lcom/tplink/libtapocameranetwork/model/NightVisionCapability;Lcom/tplink/libtapocameranetwork/model/ImageFlip;Lcom/tplink/libtapocameranetwork/model/BabyCryingDetectionInfo;Lcom/tplink/libtapocameranetwork/model/HumanRecognitionInfo;Lcom/tplink/libtapocameranetwork/model/DetectionBean;Lcom/tplink/libtapocameranetwork/model/DetectionBean;Lcom/tplink/libtapocameranetwork/model/DetectionBean;Lcom/tplink/libtapocameranetwork/model/DetectionBean;Lcom/tplink/libtapocameranetwork/model/DetectionBean;Lcom/tplink/libtapocameranetwork/model/DetectionBean;Lcom/tplink/libtapocameranetwork/model/DetectionBean;Lcom/tplink/libtapocameranetwork/model/DetectionBean;Lcom/tplink/libtapocameranetwork/model/DetectionBean;Lcom/tplink/libtapocameranetwork/model/CommonStatus;Lcom/tplink/libtapocameranetwork/model/BatteryPowerSave;Lcom/tplink/libtapocameranetwork/model/CommonStatus;Lcom/tplink/libtapocameranetwork/model/BatteryCapability;)V", "getAlarmDetectionInfo", "()Lcom/tplink/libtapocameranetwork/model/DetectionBean;", "setAlarmDetectionInfo", "(Lcom/tplink/libtapocameranetwork/model/DetectionBean;)V", "getAlarmInfo", "()Lcom/tplink/libtapocameranetwork/model/AlarmInfo;", "setAlarmInfo", "(Lcom/tplink/libtapocameranetwork/model/AlarmInfo;)V", "getBabyCryDetectionInfo", "()Lcom/tplink/libtapocameranetwork/model/BabyCryingDetectionInfo;", "setBabyCryDetectionInfo", "(Lcom/tplink/libtapocameranetwork/model/BabyCryingDetectionInfo;)V", "getBarkDetectionConfig", "setBarkDetectionConfig", "getBatCamAlarmConfig", "()Lcom/tplink/libtapocameranetwork/model/BatCamAlarmConfig;", "setBatCamAlarmConfig", "(Lcom/tplink/libtapocameranetwork/model/BatCamAlarmConfig;)V", "getBatteryCapability", "()Lcom/tplink/libtapocameranetwork/model/BatteryCapability;", "setBatteryCapability", "(Lcom/tplink/libtapocameranetwork/model/BatteryCapability;)V", "getBatteryPowerSave", "()Lcom/tplink/libtapocameranetwork/model/BatteryPowerSave;", "setBatteryPowerSave", "(Lcom/tplink/libtapocameranetwork/model/BatteryPowerSave;)V", "getChargingPrivacyModeStatus", "()Lcom/tplink/libtapocameranetwork/model/CommonStatus;", "setChargingPrivacyModeStatus", "(Lcom/tplink/libtapocameranetwork/model/CommonStatus;)V", "getExpressionDetectionConfig", "setExpressionDetectionConfig", "getGlassDetectionConfig", "setGlassDetectionConfig", "getHprDetectionConfig", "setHprDetectionConfig", "getHubSirenEnable", "setHubSirenEnable", "getHumanRecognitionInfo", "()Lcom/tplink/libtapocameranetwork/model/HumanRecognitionInfo;", "setHumanRecognitionInfo", "(Lcom/tplink/libtapocameranetwork/model/HumanRecognitionInfo;)V", "getIntrusionDetectionInfo", "()Lcom/tplink/libtapocameranetwork/model/IntrusionDetectionInfo;", "setIntrusionDetectionInfo", "(Lcom/tplink/libtapocameranetwork/model/IntrusionDetectionInfo;)V", "getLensMaskInfo", "()Lcom/tplink/libtapocameranetwork/model/LensMaskInfo;", "setLensMaskInfo", "(Lcom/tplink/libtapocameranetwork/model/LensMaskInfo;)V", "getLineCrossingDetectionInfo", "()Lcom/tplink/libtapocameranetwork/model/LineCrossingDetectionInfo;", "setLineCrossingDetectionInfo", "(Lcom/tplink/libtapocameranetwork/model/LineCrossingDetectionInfo;)V", "getMeowDetectionConfig", "setMeowDetectionConfig", "getMotionDetectionInfo", "()Lcom/tplink/libtapocameranetwork/model/MotionDetectionInfo;", "setMotionDetectionInfo", "(Lcom/tplink/libtapocameranetwork/model/MotionDetectionInfo;)V", "getNightVisionCapability", "()Lcom/tplink/libtapocameranetwork/model/NightVisionCapability;", "setNightVisionCapability", "(Lcom/tplink/libtapocameranetwork/model/NightVisionCapability;)V", AbstractCamera.getNightVisionMode, "()Ljava/lang/String;", AbstractCamera.setNightVisionMode, "(Ljava/lang/String;)V", "getPackageDetectionConfig", "setPackageDetectionConfig", "getPetDetectionInfo", "setPetDetectionInfo", "getRecordPlanInfo", "()Lcom/tplink/libtapocameranetwork/model/RecordPlanInfo;", "setRecordPlanInfo", "(Lcom/tplink/libtapocameranetwork/model/RecordPlanInfo;)V", "getTamperDetectConfig", "()Lcom/tplink/libtapocameranetwork/model/TamperDetectConfig;", "setTamperDetectConfig", "(Lcom/tplink/libtapocameranetwork/model/TamperDetectConfig;)V", "getVehicleDetectionInfo", "setVehicleDetectionInfo", "getWhiteLampConfig", "()Lcom/tplink/libtapocameranetwork/model/ImageFlip;", "setWhiteLampConfig", "(Lcom/tplink/libtapocameranetwork/model/ImageFlip;)V", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SettingCompositeV2 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private DetectionBean alarmDetectionInfo;
    private AlarmInfo alarmInfo;
    private BabyCryingDetectionInfo babyCryDetectionInfo;
    private DetectionBean barkDetectionConfig;
    private BatCamAlarmConfig batCamAlarmConfig;
    private BatteryCapability batteryCapability;
    private BatteryPowerSave batteryPowerSave;
    private CommonStatus chargingPrivacyModeStatus;
    private DetectionBean expressionDetectionConfig;
    private DetectionBean glassDetectionConfig;
    private DetectionBean hprDetectionConfig;
    private CommonStatus hubSirenEnable;
    private HumanRecognitionInfo humanRecognitionInfo;
    private IntrusionDetectionInfo intrusionDetectionInfo;
    private LensMaskInfo lensMaskInfo;
    private LineCrossingDetectionInfo lineCrossingDetectionInfo;
    private DetectionBean meowDetectionConfig;
    private MotionDetectionInfo motionDetectionInfo;
    private NightVisionCapability nightVisionCapability;
    private String nightVisionMode;
    private DetectionBean packageDetectionConfig;
    private DetectionBean petDetectionInfo;
    private RecordPlanInfo recordPlanInfo;
    private TamperDetectConfig tamperDetectConfig;
    private DetectionBean vehicleDetectionInfo;
    private ImageFlip whiteLampConfig;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/SettingCompositeV2$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromMultipleResponse;", "Lcom/tplink/libtapocameranetwork/model/SettingCompositeV2;", "()V", "fromMultipleResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/MultipleResponse;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromMultipleResponse<SettingCompositeV2> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromMultipleResponse
        public SettingCompositeV2 fromMultipleResponse(MultipleResponse response) {
            j.h(response, "response");
            SettingCompositeV2 settingCompositeV2 = new SettingCompositeV2(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
            for (Response<Wrappers> response2 : response.getResponses()) {
                Wrappers result = response2.getResult();
                String method = response2.getMethod();
                if (j.c(method, Method.GET_LENS_MASK_CONFIG.getValue())) {
                    settingCompositeV2.setLensMaskInfo((LensMaskInfo) Model.typeCast(result, Module.LENS_MASK, Section.LENS_MASK_INFO));
                } else if (j.c(method, Method.GET_DETECTION_CONFIG.getValue())) {
                    settingCompositeV2.setMotionDetectionInfo(new MotionDetectionInfo(result));
                } else if (j.c(method, Method.GET_ALERT_CONFIG.getValue())) {
                    settingCompositeV2.setAlarmInfo((AlarmInfo) Model.typeCast(result, AlarmInfo.class));
                } else if (j.c(method, Method.GET_ALARM_CONFIG.getValue())) {
                    settingCompositeV2.setBatCamAlarmConfig((BatCamAlarmConfig) Model.typeCastJson(result, BatCamAlarmConfig.class));
                } else if (j.c(method, Method.GET_LINE_CROSSING_DETECTION_CONFIG.getValue())) {
                    settingCompositeV2.setLineCrossingDetectionInfo(new LineCrossingDetectionInfo(result));
                } else if (j.c(method, Method.GET_INTRUSION_DETECTION_CONFIG.getValue())) {
                    settingCompositeV2.setIntrusionDetectionInfo(new IntrusionDetectionInfo(result));
                } else if (j.c(method, Method.GET_TAMPER_DETECTION_CONFIG.getValue())) {
                    settingCompositeV2.setTamperDetectConfig((TamperDetectConfig) Model.typeCast(result, Module.TAMPER_DETECTION, Section.TAMPER_DET));
                } else if (j.c(method, Method.GET_RECORD_PLAN.getValue())) {
                    settingCompositeV2.setRecordPlanInfo((RecordPlanInfo) Model.typeCast(result, Module.RECORD_PLAN, Section.CHN1_CHANNEL));
                } else if (j.c(method, Method.GET_NIGHT_VISION_CAPABILITY.getValue())) {
                    settingCompositeV2.setNightVisionCapability((NightVisionCapability) Model.typeCast(result, Module.IMAGE_CAPABILITY, Section.SUPPLEMENT_LAMP));
                } else if (j.c(method, Method.GET_NIGHT_VISION_MODE_CONFIG.getValue())) {
                    ImageFlip imageFlip = (ImageFlip) Model.typeCastJson(result, Module.IMAGE, Section.SWITCH, ImageFlip.class);
                    settingCompositeV2.setNightVisionMode(imageFlip != null ? imageFlip.getNightVisionMode() : null);
                } else if (j.c(method, Method.GET_WHITE_LAMP_CONFIG.getValue())) {
                    settingCompositeV2.setWhiteLampConfig((ImageFlip) Model.typeCastJson(result, Module.IMAGE, Section.SWITCH, ImageFlip.class));
                } else if (j.c(method, Method.GET_BCD_CONFIG.getValue())) {
                    settingCompositeV2.setBabyCryDetectionInfo((BabyCryingDetectionInfo) Model.typeCast(result, Module.SOUND_DETECTION, Section.BABY_CRYING_DETECTION));
                } else if (j.c(method, Method.GET_PERSON_DETECTION_CONFIG.getValue())) {
                    settingCompositeV2.setHumanRecognitionInfo((HumanRecognitionInfo) Model.typeCast(result, Module.PEOPLE_DETECTION, Section.DETECTION));
                } else if (j.c(method, Method.GET_PET_DETECTION_CONFIG.getValue())) {
                    settingCompositeV2.setPetDetectionInfo((DetectionBean) Model.typeCast(result, Module.PET_DETECTION, Section.DETECTION));
                } else if (j.c(method, Method.GET_VEHICLE_DETECTION_CONFIG.getValue())) {
                    settingCompositeV2.setVehicleDetectionInfo((DetectionBean) Model.typeCast(result, Module.VEHICLE_DETECTION, Section.DETECTION));
                } else if (j.c(method, Method.GET_ALARM_DETECTION_CONFIG.getValue())) {
                    settingCompositeV2.setAlarmDetectionInfo((DetectionBean) Model.typeCast(result, Module.ALARM_DETECTION, Section.DETECTION));
                } else if (j.c(method, Method.GET_BARK_DETECTION_CONFIG.getValue())) {
                    settingCompositeV2.setBarkDetectionConfig((DetectionBean) Model.typeCast(result, Module.BARK_DETECTION, Section.DETECTION));
                } else if (j.c(method, Method.GET_MEOW_DETECTION_CONFIG.getValue())) {
                    settingCompositeV2.setMeowDetectionConfig((DetectionBean) Model.typeCast(result, Module.MEOW_DETECTION, Section.DETECTION));
                } else if (j.c(method, Method.GET_GLASS_DETECTION_CONFIG.getValue())) {
                    settingCompositeV2.setGlassDetectionConfig((DetectionBean) Model.typeCast(result, Module.GLASS_DETECTION, Section.DETECTION));
                } else if (j.c(method, Method.GET_HPR_DETECTION_CONFIG.getValue())) {
                    settingCompositeV2.setHprDetectionConfig((DetectionBean) Model.typeCast(result, Module.HPR_DETECTION, Section.DETECTION));
                } else if (j.c(method, Method.GET_EXPRESSION_DETECTION_CONFIG.getValue())) {
                    settingCompositeV2.setExpressionDetectionConfig((DetectionBean) Model.typeCast(result, Module.EXPRESSION_DETECTION, Section.DETECTION));
                } else if (j.c(method, Method.GET_PACKAGE_DETECTION_CONFIG.getValue())) {
                    settingCompositeV2.setPackageDetectionConfig((DetectionBean) Model.typeCast(result, Module.PACKAGE_DETECTION, Section.DETECTION));
                } else if (j.c(method, Method.GET_CHARGING_PRIVACY_MODE.getValue())) {
                    settingCompositeV2.setChargingPrivacyModeStatus((CommonStatus) Model.typeCast(result, Module.BATTERY, Section.CHARGING_PRIVACY_MODE));
                } else if (j.c(method, Method.GET_BATTERY_POWER_SAVE.getValue())) {
                    settingCompositeV2.setBatteryPowerSave((BatteryPowerSave) Model.typeCast(result, Module.BATTERY, Section.POWER_SAVE));
                } else if (j.c(method, Method.GET_HUB_ALARM_STATUS.getValue())) {
                    settingCompositeV2.setHubSirenEnable((CommonStatus) Model.typeCastFromWrappers(result, CommonStatus.class));
                } else if (j.c(method, Method.GET_BATTERY_CAPABILITY.getValue())) {
                    settingCompositeV2.setBatteryCapability((BatteryCapability) Model.typeCastFromWrappers(result, BatteryCapability.class));
                }
            }
            return settingCompositeV2;
        }
    }

    public SettingCompositeV2(LensMaskInfo lensMaskInfo, MotionDetectionInfo motionDetectionInfo, AlarmInfo alarmInfo, BatCamAlarmConfig batCamAlarmConfig, LineCrossingDetectionInfo lineCrossingDetectionInfo, IntrusionDetectionInfo intrusionDetectionInfo, TamperDetectConfig tamperDetectConfig, RecordPlanInfo recordPlanInfo, String str, NightVisionCapability nightVisionCapability, ImageFlip imageFlip, BabyCryingDetectionInfo babyCryingDetectionInfo, HumanRecognitionInfo humanRecognitionInfo, DetectionBean detectionBean, DetectionBean detectionBean2, DetectionBean detectionBean3, DetectionBean detectionBean4, DetectionBean detectionBean5, DetectionBean detectionBean6, DetectionBean detectionBean7, DetectionBean detectionBean8, DetectionBean detectionBean9, CommonStatus commonStatus, BatteryPowerSave batteryPowerSave, CommonStatus commonStatus2, BatteryCapability batteryCapability) {
        this.lensMaskInfo = lensMaskInfo;
        this.motionDetectionInfo = motionDetectionInfo;
        this.alarmInfo = alarmInfo;
        this.batCamAlarmConfig = batCamAlarmConfig;
        this.lineCrossingDetectionInfo = lineCrossingDetectionInfo;
        this.intrusionDetectionInfo = intrusionDetectionInfo;
        this.tamperDetectConfig = tamperDetectConfig;
        this.recordPlanInfo = recordPlanInfo;
        this.nightVisionMode = str;
        this.nightVisionCapability = nightVisionCapability;
        this.whiteLampConfig = imageFlip;
        this.babyCryDetectionInfo = babyCryingDetectionInfo;
        this.humanRecognitionInfo = humanRecognitionInfo;
        this.petDetectionInfo = detectionBean;
        this.vehicleDetectionInfo = detectionBean2;
        this.alarmDetectionInfo = detectionBean3;
        this.barkDetectionConfig = detectionBean4;
        this.meowDetectionConfig = detectionBean5;
        this.glassDetectionConfig = detectionBean6;
        this.hprDetectionConfig = detectionBean7;
        this.packageDetectionConfig = detectionBean8;
        this.expressionDetectionConfig = detectionBean9;
        this.chargingPrivacyModeStatus = commonStatus;
        this.batteryPowerSave = batteryPowerSave;
        this.hubSirenEnable = commonStatus2;
        this.batteryCapability = batteryCapability;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LensMaskInfo getLensMaskInfo() {
        return this.lensMaskInfo;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final NightVisionCapability getNightVisionCapability() {
        return this.nightVisionCapability;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final ImageFlip getWhiteLampConfig() {
        return this.whiteLampConfig;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final BabyCryingDetectionInfo getBabyCryDetectionInfo() {
        return this.babyCryDetectionInfo;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final HumanRecognitionInfo getHumanRecognitionInfo() {
        return this.humanRecognitionInfo;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final DetectionBean getPetDetectionInfo() {
        return this.petDetectionInfo;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final DetectionBean getVehicleDetectionInfo() {
        return this.vehicleDetectionInfo;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final DetectionBean getAlarmDetectionInfo() {
        return this.alarmDetectionInfo;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final DetectionBean getBarkDetectionConfig() {
        return this.barkDetectionConfig;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final DetectionBean getMeowDetectionConfig() {
        return this.meowDetectionConfig;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final DetectionBean getGlassDetectionConfig() {
        return this.glassDetectionConfig;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MotionDetectionInfo getMotionDetectionInfo() {
        return this.motionDetectionInfo;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final DetectionBean getHprDetectionConfig() {
        return this.hprDetectionConfig;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final DetectionBean getPackageDetectionConfig() {
        return this.packageDetectionConfig;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final DetectionBean getExpressionDetectionConfig() {
        return this.expressionDetectionConfig;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final CommonStatus getChargingPrivacyModeStatus() {
        return this.chargingPrivacyModeStatus;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final BatteryPowerSave getBatteryPowerSave() {
        return this.batteryPowerSave;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final CommonStatus getHubSirenEnable() {
        return this.hubSirenEnable;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final BatteryCapability getBatteryCapability() {
        return this.batteryCapability;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AlarmInfo getAlarmInfo() {
        return this.alarmInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final BatCamAlarmConfig getBatCamAlarmConfig() {
        return this.batCamAlarmConfig;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LineCrossingDetectionInfo getLineCrossingDetectionInfo() {
        return this.lineCrossingDetectionInfo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final IntrusionDetectionInfo getIntrusionDetectionInfo() {
        return this.intrusionDetectionInfo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TamperDetectConfig getTamperDetectConfig() {
        return this.tamperDetectConfig;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final RecordPlanInfo getRecordPlanInfo() {
        return this.recordPlanInfo;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getNightVisionMode() {
        return this.nightVisionMode;
    }

    public final SettingCompositeV2 copy(LensMaskInfo lensMaskInfo, MotionDetectionInfo motionDetectionInfo, AlarmInfo alarmInfo, BatCamAlarmConfig batCamAlarmConfig, LineCrossingDetectionInfo lineCrossingDetectionInfo, IntrusionDetectionInfo intrusionDetectionInfo, TamperDetectConfig tamperDetectConfig, RecordPlanInfo recordPlanInfo, String nightVisionMode, NightVisionCapability nightVisionCapability, ImageFlip whiteLampConfig, BabyCryingDetectionInfo babyCryDetectionInfo, HumanRecognitionInfo humanRecognitionInfo, DetectionBean petDetectionInfo, DetectionBean vehicleDetectionInfo, DetectionBean alarmDetectionInfo, DetectionBean barkDetectionConfig, DetectionBean meowDetectionConfig, DetectionBean glassDetectionConfig, DetectionBean hprDetectionConfig, DetectionBean packageDetectionConfig, DetectionBean expressionDetectionConfig, CommonStatus chargingPrivacyModeStatus, BatteryPowerSave batteryPowerSave, CommonStatus hubSirenEnable, BatteryCapability batteryCapability) {
        return new SettingCompositeV2(lensMaskInfo, motionDetectionInfo, alarmInfo, batCamAlarmConfig, lineCrossingDetectionInfo, intrusionDetectionInfo, tamperDetectConfig, recordPlanInfo, nightVisionMode, nightVisionCapability, whiteLampConfig, babyCryDetectionInfo, humanRecognitionInfo, petDetectionInfo, vehicleDetectionInfo, alarmDetectionInfo, barkDetectionConfig, meowDetectionConfig, glassDetectionConfig, hprDetectionConfig, packageDetectionConfig, expressionDetectionConfig, chargingPrivacyModeStatus, batteryPowerSave, hubSirenEnable, batteryCapability);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SettingCompositeV2)) {
            return false;
        }
        SettingCompositeV2 settingCompositeV2 = (SettingCompositeV2) other;
        return j.c(this.lensMaskInfo, settingCompositeV2.lensMaskInfo) && j.c(this.motionDetectionInfo, settingCompositeV2.motionDetectionInfo) && j.c(this.alarmInfo, settingCompositeV2.alarmInfo) && j.c(this.batCamAlarmConfig, settingCompositeV2.batCamAlarmConfig) && j.c(this.lineCrossingDetectionInfo, settingCompositeV2.lineCrossingDetectionInfo) && j.c(this.intrusionDetectionInfo, settingCompositeV2.intrusionDetectionInfo) && j.c(this.tamperDetectConfig, settingCompositeV2.tamperDetectConfig) && j.c(this.recordPlanInfo, settingCompositeV2.recordPlanInfo) && j.c(this.nightVisionMode, settingCompositeV2.nightVisionMode) && j.c(this.nightVisionCapability, settingCompositeV2.nightVisionCapability) && j.c(this.whiteLampConfig, settingCompositeV2.whiteLampConfig) && j.c(this.babyCryDetectionInfo, settingCompositeV2.babyCryDetectionInfo) && j.c(this.humanRecognitionInfo, settingCompositeV2.humanRecognitionInfo) && j.c(this.petDetectionInfo, settingCompositeV2.petDetectionInfo) && j.c(this.vehicleDetectionInfo, settingCompositeV2.vehicleDetectionInfo) && j.c(this.alarmDetectionInfo, settingCompositeV2.alarmDetectionInfo) && j.c(this.barkDetectionConfig, settingCompositeV2.barkDetectionConfig) && j.c(this.meowDetectionConfig, settingCompositeV2.meowDetectionConfig) && j.c(this.glassDetectionConfig, settingCompositeV2.glassDetectionConfig) && j.c(this.hprDetectionConfig, settingCompositeV2.hprDetectionConfig) && j.c(this.packageDetectionConfig, settingCompositeV2.packageDetectionConfig) && j.c(this.expressionDetectionConfig, settingCompositeV2.expressionDetectionConfig) && j.c(this.chargingPrivacyModeStatus, settingCompositeV2.chargingPrivacyModeStatus) && j.c(this.batteryPowerSave, settingCompositeV2.batteryPowerSave) && j.c(this.hubSirenEnable, settingCompositeV2.hubSirenEnable) && j.c(this.batteryCapability, settingCompositeV2.batteryCapability);
    }

    public final DetectionBean getAlarmDetectionInfo() {
        return this.alarmDetectionInfo;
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

    public final BatteryCapability getBatteryCapability() {
        return this.batteryCapability;
    }

    public final BatteryPowerSave getBatteryPowerSave() {
        return this.batteryPowerSave;
    }

    public final CommonStatus getChargingPrivacyModeStatus() {
        return this.chargingPrivacyModeStatus;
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

    public final CommonStatus getHubSirenEnable() {
        return this.hubSirenEnable;
    }

    public final HumanRecognitionInfo getHumanRecognitionInfo() {
        return this.humanRecognitionInfo;
    }

    public final IntrusionDetectionInfo getIntrusionDetectionInfo() {
        return this.intrusionDetectionInfo;
    }

    public final LensMaskInfo getLensMaskInfo() {
        return this.lensMaskInfo;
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

    public final NightVisionCapability getNightVisionCapability() {
        return this.nightVisionCapability;
    }

    public final String getNightVisionMode() {
        return this.nightVisionMode;
    }

    public final DetectionBean getPackageDetectionConfig() {
        return this.packageDetectionConfig;
    }

    public final DetectionBean getPetDetectionInfo() {
        return this.petDetectionInfo;
    }

    public final RecordPlanInfo getRecordPlanInfo() {
        return this.recordPlanInfo;
    }

    public final TamperDetectConfig getTamperDetectConfig() {
        return this.tamperDetectConfig;
    }

    public final DetectionBean getVehicleDetectionInfo() {
        return this.vehicleDetectionInfo;
    }

    public final ImageFlip getWhiteLampConfig() {
        return this.whiteLampConfig;
    }

    public int hashCode() {
        LensMaskInfo lensMaskInfo = this.lensMaskInfo;
        int iHashCode = (lensMaskInfo == null ? 0 : lensMaskInfo.hashCode()) * 31;
        MotionDetectionInfo motionDetectionInfo = this.motionDetectionInfo;
        int iHashCode2 = (iHashCode + (motionDetectionInfo == null ? 0 : motionDetectionInfo.hashCode())) * 31;
        AlarmInfo alarmInfo = this.alarmInfo;
        int iHashCode3 = (iHashCode2 + (alarmInfo == null ? 0 : alarmInfo.hashCode())) * 31;
        BatCamAlarmConfig batCamAlarmConfig = this.batCamAlarmConfig;
        int iHashCode4 = (iHashCode3 + (batCamAlarmConfig == null ? 0 : batCamAlarmConfig.hashCode())) * 31;
        LineCrossingDetectionInfo lineCrossingDetectionInfo = this.lineCrossingDetectionInfo;
        int iHashCode5 = (iHashCode4 + (lineCrossingDetectionInfo == null ? 0 : lineCrossingDetectionInfo.hashCode())) * 31;
        IntrusionDetectionInfo intrusionDetectionInfo = this.intrusionDetectionInfo;
        int iHashCode6 = (iHashCode5 + (intrusionDetectionInfo == null ? 0 : intrusionDetectionInfo.hashCode())) * 31;
        TamperDetectConfig tamperDetectConfig = this.tamperDetectConfig;
        int iHashCode7 = (iHashCode6 + (tamperDetectConfig == null ? 0 : tamperDetectConfig.hashCode())) * 31;
        RecordPlanInfo recordPlanInfo = this.recordPlanInfo;
        int iHashCode8 = (iHashCode7 + (recordPlanInfo == null ? 0 : recordPlanInfo.hashCode())) * 31;
        String str = this.nightVisionMode;
        int iHashCode9 = (iHashCode8 + (str == null ? 0 : str.hashCode())) * 31;
        NightVisionCapability nightVisionCapability = this.nightVisionCapability;
        int iHashCode10 = (iHashCode9 + (nightVisionCapability == null ? 0 : nightVisionCapability.hashCode())) * 31;
        ImageFlip imageFlip = this.whiteLampConfig;
        int iHashCode11 = (iHashCode10 + (imageFlip == null ? 0 : imageFlip.hashCode())) * 31;
        BabyCryingDetectionInfo babyCryingDetectionInfo = this.babyCryDetectionInfo;
        int iHashCode12 = (iHashCode11 + (babyCryingDetectionInfo == null ? 0 : babyCryingDetectionInfo.hashCode())) * 31;
        HumanRecognitionInfo humanRecognitionInfo = this.humanRecognitionInfo;
        int iHashCode13 = (iHashCode12 + (humanRecognitionInfo == null ? 0 : humanRecognitionInfo.hashCode())) * 31;
        DetectionBean detectionBean = this.petDetectionInfo;
        int iHashCode14 = (iHashCode13 + (detectionBean == null ? 0 : detectionBean.hashCode())) * 31;
        DetectionBean detectionBean2 = this.vehicleDetectionInfo;
        int iHashCode15 = (iHashCode14 + (detectionBean2 == null ? 0 : detectionBean2.hashCode())) * 31;
        DetectionBean detectionBean3 = this.alarmDetectionInfo;
        int iHashCode16 = (iHashCode15 + (detectionBean3 == null ? 0 : detectionBean3.hashCode())) * 31;
        DetectionBean detectionBean4 = this.barkDetectionConfig;
        int iHashCode17 = (iHashCode16 + (detectionBean4 == null ? 0 : detectionBean4.hashCode())) * 31;
        DetectionBean detectionBean5 = this.meowDetectionConfig;
        int iHashCode18 = (iHashCode17 + (detectionBean5 == null ? 0 : detectionBean5.hashCode())) * 31;
        DetectionBean detectionBean6 = this.glassDetectionConfig;
        int iHashCode19 = (iHashCode18 + (detectionBean6 == null ? 0 : detectionBean6.hashCode())) * 31;
        DetectionBean detectionBean7 = this.hprDetectionConfig;
        int iHashCode20 = (iHashCode19 + (detectionBean7 == null ? 0 : detectionBean7.hashCode())) * 31;
        DetectionBean detectionBean8 = this.packageDetectionConfig;
        int iHashCode21 = (iHashCode20 + (detectionBean8 == null ? 0 : detectionBean8.hashCode())) * 31;
        DetectionBean detectionBean9 = this.expressionDetectionConfig;
        int iHashCode22 = (iHashCode21 + (detectionBean9 == null ? 0 : detectionBean9.hashCode())) * 31;
        CommonStatus commonStatus = this.chargingPrivacyModeStatus;
        int iHashCode23 = (iHashCode22 + (commonStatus == null ? 0 : commonStatus.hashCode())) * 31;
        BatteryPowerSave batteryPowerSave = this.batteryPowerSave;
        int iHashCode24 = (iHashCode23 + (batteryPowerSave == null ? 0 : batteryPowerSave.hashCode())) * 31;
        CommonStatus commonStatus2 = this.hubSirenEnable;
        int iHashCode25 = (iHashCode24 + (commonStatus2 == null ? 0 : commonStatus2.hashCode())) * 31;
        BatteryCapability batteryCapability = this.batteryCapability;
        return iHashCode25 + (batteryCapability != null ? batteryCapability.hashCode() : 0);
    }

    public final void setAlarmDetectionInfo(DetectionBean detectionBean) {
        this.alarmDetectionInfo = detectionBean;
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

    public final void setBatteryCapability(BatteryCapability batteryCapability) {
        this.batteryCapability = batteryCapability;
    }

    public final void setBatteryPowerSave(BatteryPowerSave batteryPowerSave) {
        this.batteryPowerSave = batteryPowerSave;
    }

    public final void setChargingPrivacyModeStatus(CommonStatus commonStatus) {
        this.chargingPrivacyModeStatus = commonStatus;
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

    public final void setHubSirenEnable(CommonStatus commonStatus) {
        this.hubSirenEnable = commonStatus;
    }

    public final void setHumanRecognitionInfo(HumanRecognitionInfo humanRecognitionInfo) {
        this.humanRecognitionInfo = humanRecognitionInfo;
    }

    public final void setIntrusionDetectionInfo(IntrusionDetectionInfo intrusionDetectionInfo) {
        this.intrusionDetectionInfo = intrusionDetectionInfo;
    }

    public final void setLensMaskInfo(LensMaskInfo lensMaskInfo) {
        this.lensMaskInfo = lensMaskInfo;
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

    public final void setNightVisionCapability(NightVisionCapability nightVisionCapability) {
        this.nightVisionCapability = nightVisionCapability;
    }

    public final void setNightVisionMode(String str) {
        this.nightVisionMode = str;
    }

    public final void setPackageDetectionConfig(DetectionBean detectionBean) {
        this.packageDetectionConfig = detectionBean;
    }

    public final void setPetDetectionInfo(DetectionBean detectionBean) {
        this.petDetectionInfo = detectionBean;
    }

    public final void setRecordPlanInfo(RecordPlanInfo recordPlanInfo) {
        this.recordPlanInfo = recordPlanInfo;
    }

    public final void setTamperDetectConfig(TamperDetectConfig tamperDetectConfig) {
        this.tamperDetectConfig = tamperDetectConfig;
    }

    public final void setVehicleDetectionInfo(DetectionBean detectionBean) {
        this.vehicleDetectionInfo = detectionBean;
    }

    public final void setWhiteLampConfig(ImageFlip imageFlip) {
        this.whiteLampConfig = imageFlip;
    }

    public String toString() {
        return "SettingCompositeV2(lensMaskInfo=" + this.lensMaskInfo + ", motionDetectionInfo=" + this.motionDetectionInfo + ", alarmInfo=" + this.alarmInfo + ", batCamAlarmConfig=" + this.batCamAlarmConfig + ", lineCrossingDetectionInfo=" + this.lineCrossingDetectionInfo + ", intrusionDetectionInfo=" + this.intrusionDetectionInfo + ", tamperDetectConfig=" + this.tamperDetectConfig + ", recordPlanInfo=" + this.recordPlanInfo + ", nightVisionMode=" + this.nightVisionMode + ", nightVisionCapability=" + this.nightVisionCapability + ", whiteLampConfig=" + this.whiteLampConfig + ", babyCryDetectionInfo=" + this.babyCryDetectionInfo + ", humanRecognitionInfo=" + this.humanRecognitionInfo + ", petDetectionInfo=" + this.petDetectionInfo + ", vehicleDetectionInfo=" + this.vehicleDetectionInfo + ", alarmDetectionInfo=" + this.alarmDetectionInfo + ", barkDetectionConfig=" + this.barkDetectionConfig + ", meowDetectionConfig=" + this.meowDetectionConfig + ", glassDetectionConfig=" + this.glassDetectionConfig + ", hprDetectionConfig=" + this.hprDetectionConfig + ", packageDetectionConfig=" + this.packageDetectionConfig + ", expressionDetectionConfig=" + this.expressionDetectionConfig + ", chargingPrivacyModeStatus=" + this.chargingPrivacyModeStatus + ", batteryPowerSave=" + this.batteryPowerSave + ", hubSirenEnable=" + this.hubSirenEnable + ", batteryCapability=" + this.batteryCapability + ')';
    }
}

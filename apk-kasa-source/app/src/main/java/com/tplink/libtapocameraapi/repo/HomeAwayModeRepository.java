package com.tplink.libtapocameraapi.repo;

import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.AlarmPlanInfo;
import com.tplink.libtapocameranetwork.model.AlarmType;
import com.tplink.libtapocameranetwork.model.ArmScheduleInfo;
import com.tplink.libtapocameranetwork.model.BabyCryingDetectionInfo;
import com.tplink.libtapocameranetwork.model.BatCamAlarmConfig;
import com.tplink.libtapocameranetwork.model.BatCamAlarmPlan;
import com.tplink.libtapocameranetwork.model.DetectionBean;
import com.tplink.libtapocameranetwork.model.DetectionInfo;
import com.tplink.libtapocameranetwork.model.HumanRecognitionInfo;
import com.tplink.libtapocameranetwork.model.IntrusionDetectionRegion;
import com.tplink.libtapocameranetwork.model.LineCrossingDetectionRegion;
import com.tplink.libtapocameranetwork.model.MotionDetectConfig;
import com.tplink.libtapocameranetwork.model.MotionDetectRegion;
import com.tplink.libtapocameranetwork.model.MsgPushInfo;
import com.tplink.libtapocameranetwork.model.MsgPushPlanInfo;
import com.tplink.libtapocameranetwork.model.PushEventItem;
import com.tplink.libtapocameranetwork.model.TamperDetectConfig;
import com.tplink.libtapocameranetwork.model.TargetTrackInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class HomeAwayModeRepository extends CameraRepository {

    class a implements df0.l<Boolean, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BabyCryingDetectionInfo f66047a;

        a(BabyCryingDetectionInfo babyCryingDetectionInfo) {
            this.f66047a = babyCryingDetectionInfo;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(Boolean bool) throws Exception {
            HomeAwayModeRepository.this.H(this.f66047a);
            return Boolean.TRUE;
        }
    }

    public HomeAwayModeRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean F(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean G(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(BabyCryingDetectionInfo babyCryingDetectionInfo) {
        if (babyCryingDetectionInfo == null || babyCryingDetectionInfo.getEnabled() == null || getIoTDeviceContext() == null || getIoTDeviceContext().getDeviceIdMD5() == null || w10.e.a(getIoTDeviceContext().getDeviceIdMD5()).booleanValue() || !babyCryingDetectionInfo.getEnabled().equals("on")) {
            return;
        }
        w10.e.n(getIoTDeviceContext().getDeviceIdMD5(), true);
    }

    public ze0.q<Boolean> C(MotionDetectConfig motionDetectConfig, Object obj, BatCamAlarmConfig batCamAlarmConfig, MsgPushInfo msgPushInfo, DetectionInfo detectionInfo, DetectionInfo detectionInfo2, TamperDetectConfig tamperDetectConfig, HumanRecognitionInfo humanRecognitionInfo, BabyCryingDetectionInfo babyCryingDetectionInfo, TargetTrackInfo targetTrackInfo, DetectionBean detectionBean, DetectionBean detectionBean2, DetectionBean detectionBean3, DetectionBean detectionBean4, DetectionBean detectionBean5, DetectionBean detectionBean6, DetectionBean detectionBean7, DetectionBean detectionBean8, List<PushEventItem> list, ArrayList<AlarmType> arrayList, DetectionBean detectionBean9) {
        return t().U1(motionDetectConfig, obj, batCamAlarmConfig, msgPushInfo, detectionInfo, detectionInfo2, tamperDetectConfig, humanRecognitionInfo, babyCryingDetectionInfo, targetTrackInfo, detectionBean, detectionBean2, detectionBean3, detectionBean4, detectionBean5, detectionBean6, detectionBean7, detectionBean8, list, arrayList, detectionBean9).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).i0(new a(babyCryingDetectionInfo));
    }

    public ze0.q<Boolean> D(AlarmPlanInfo alarmPlanInfo, BatCamAlarmPlan batCamAlarmPlan, MsgPushPlanInfo msgPushPlanInfo, ArmScheduleInfo armScheduleInfo, ArmScheduleInfo armScheduleInfo2) {
        return t().V1(alarmPlanInfo, batCamAlarmPlan, msgPushPlanInfo, armScheduleInfo, armScheduleInfo2).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.a7
            @Override // df0.l
            public final Object apply(Object obj) {
                return HomeAwayModeRepository.F((Boolean) obj);
            }
        });
    }

    public ze0.q<Boolean> E(List<MotionDetectRegion> list, Map<String, List<IntrusionDetectionRegion>> map, HashMap<String, List<LineCrossingDetectionRegion>> map2) {
        return t().W1(list, map, map2).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.z6
            @Override // df0.l
            public final Object apply(Object obj) {
                return HomeAwayModeRepository.G((Boolean) obj);
            }
        });
    }
}

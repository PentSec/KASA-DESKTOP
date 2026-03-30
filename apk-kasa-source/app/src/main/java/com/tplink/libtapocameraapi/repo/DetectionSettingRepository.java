package com.tplink.libtapocameraapi.repo;

import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.AllDetectionsSetting;
import com.tplink.libtapocameranetwork.model.BabyCryingDetectionInfo;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.DetectionBean;
import com.tplink.libtapocameranetwork.model.DetectionSetting;
import com.tplink.libtapocameranetwork.model.HumanRecognitionInfo;
import com.tplink.libtapocameranetwork.model.IntrusionDetectionInfo;
import com.tplink.libtapocameranetwork.model.LineCrossingDetectionInfo;
import com.tplink.libtapocameranetwork.model.MotionDetectionInfo;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.TamperDetectConfig;
import kotlin.Metadata;

/* JADX INFO: compiled from: DetectionSettingRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u0002J\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0003\u001a\u00020\u0002R\u001c\u0010\u000f\u001a\n \f*\u0004\u0018\u00010\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/tplink/libtapocameraapi/repo/DetectionSettingRepository;", "Lcom/tplink/libtapocameraapi/repo/CameraSettingRepository;", "Lcom/tplink/libtapocameranetwork/model/CameraComponent;", "component", "Lcom/tplink/libtapocameranetwork/model/AllDetectionsSetting;", "settingCompositeV2", "Lpf0/j;", "d2", "Lze0/q;", "Lcom/tplink/libtapocameranetwork/model/DetectionSetting;", "b2", "X1", "kotlin.jvm.PlatformType", "g", "Lcom/tplink/libtapocameraapi/repo/CameraSettingRepository;", "cameraSettingRepository", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "tpCameraDeviceContext", "<init>", "(Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "libtapocameraapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DetectionSettingRepository extends CameraSettingRepository {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final CameraSettingRepository cameraSettingRepository;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetectionSettingRepository(TPCameraDeviceContext tpCameraDeviceContext) {
        super(tpCameraDeviceContext);
        kotlin.jvm.internal.j.h(tpCameraDeviceContext, "tpCameraDeviceContext");
        this.cameraSettingRepository = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tpCameraDeviceContext, CameraSettingRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AllDetectionsSetting Z1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (AllDetectionsSetting) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DetectionSetting c2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (DetectionSetting) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d2(CameraComponent cameraComponent, AllDetectionsSetting allDetectionsSetting) {
        if (allDetectionsSetting.getMotionDetectionInfo() != null) {
            MotionDetectionInfo motionDetectionInfo = allDetectionsSetting.getMotionDetectionInfo();
            kotlin.jvm.internal.j.e(motionDetectionInfo);
            if (motionDetectionInfo.getConfig() != null) {
                MotionDetectionRepository motionDetectionRepository = (MotionDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, MotionDetectionRepository.class);
                MotionDetectionInfo motionDetectionInfo2 = allDetectionsSetting.getMotionDetectionInfo();
                kotlin.jvm.internal.j.e(motionDetectionInfo2);
                motionDetectionRepository.h0(motionDetectionInfo2.getConfig());
            }
        }
        if (cameraComponent.isSupportLineCrossingDetection() && allDetectionsSetting.getLineCrossingDetectionInfo() != null) {
            LineCrossingDetectionRepository lineCrossingDetectionRepository = (LineCrossingDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, LineCrossingDetectionRepository.class);
            LineCrossingDetectionInfo lineCrossingDetectionInfo = allDetectionsSetting.getLineCrossingDetectionInfo();
            kotlin.jvm.internal.j.e(lineCrossingDetectionInfo);
            lineCrossingDetectionRepository.a0(lineCrossingDetectionInfo);
        }
        if (cameraComponent.isSupportIntrusionDetection() && allDetectionsSetting.getIntrusionDetectionInfo() != null) {
            AreaIntrusionRepository areaIntrusionRepository = (AreaIntrusionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, AreaIntrusionRepository.class);
            IntrusionDetectionInfo intrusionDetectionInfo = allDetectionsSetting.getIntrusionDetectionInfo();
            kotlin.jvm.internal.j.e(intrusionDetectionInfo);
            areaIntrusionRepository.h0(intrusionDetectionInfo);
        }
        if (cameraComponent.isSupportTamperDetection() && allDetectionsSetting.getTamperDetectConfig() != null) {
            TamperDetectionRepository tamperDetectionRepository = (TamperDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, TamperDetectionRepository.class);
            TamperDetectConfig tamperDetectConfig = allDetectionsSetting.getTamperDetectConfig();
            kotlin.jvm.internal.j.e(tamperDetectConfig);
            tamperDetectionRepository.I(tamperDetectConfig);
        }
        if (cameraComponent.isSupportPersonDetection() && allDetectionsSetting.getHumanRecognitionInfo() != null) {
            AIDetectionRepository aIDetectionRepository = (AIDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, AIDetectionRepository.class);
            HumanRecognitionInfo humanRecognitionInfo = allDetectionsSetting.getHumanRecognitionInfo();
            kotlin.jvm.internal.j.e(humanRecognitionInfo);
            aIDetectionRepository.U(humanRecognitionInfo);
        }
        if (cameraComponent.isSupportBabyCry() && allDetectionsSetting.getBabyCryDetectionInfo() != null) {
            AIDetectionRepository aIDetectionRepository2 = (AIDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, AIDetectionRepository.class);
            BabyCryingDetectionInfo babyCryDetectionInfo = allDetectionsSetting.getBabyCryDetectionInfo();
            kotlin.jvm.internal.j.e(babyCryDetectionInfo);
            aIDetectionRepository2.T(babyCryDetectionInfo);
        }
        if (cameraComponent.isSupportPetDetection() && allDetectionsSetting.getPetDetectionInfo() != null) {
            PetDetectionRepository petDetectionRepository = (PetDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, PetDetectionRepository.class);
            DetectionBean petDetectionInfo = allDetectionsSetting.getPetDetectionInfo();
            kotlin.jvm.internal.j.e(petDetectionInfo);
            petDetectionRepository.J(petDetectionInfo);
        }
        if (cameraComponent.isSupportVehicleDetection() && allDetectionsSetting.getVehicleDetectionInfo() != null) {
            VehicleDetectionRepository vehicleDetectionRepository = (VehicleDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, VehicleDetectionRepository.class);
            DetectionBean vehicleDetectionInfo = allDetectionsSetting.getVehicleDetectionInfo();
            kotlin.jvm.internal.j.e(vehicleDetectionInfo);
            vehicleDetectionRepository.J(vehicleDetectionInfo);
        }
        if (cameraComponent.isSupportMeowDetection() && allDetectionsSetting.getMeowDetectionConfig() != null) {
            MeowDetectionRepository meowDetectionRepository = (MeowDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, MeowDetectionRepository.class);
            DetectionBean meowDetectionConfig = allDetectionsSetting.getMeowDetectionConfig();
            kotlin.jvm.internal.j.e(meowDetectionConfig);
            meowDetectionRepository.J(meowDetectionConfig);
        }
        if (cameraComponent.isSupportBarkDetection() && allDetectionsSetting.getBarkDetectionConfig() != null) {
            BarkDetectionRepository barkDetectionRepository = (BarkDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, BarkDetectionRepository.class);
            DetectionBean barkDetectionConfig = allDetectionsSetting.getBarkDetectionConfig();
            kotlin.jvm.internal.j.e(barkDetectionConfig);
            barkDetectionRepository.J(barkDetectionConfig);
        }
        if (cameraComponent.isSupportGlassDetection() && allDetectionsSetting.getGlassDetectionConfig() != null) {
            GlassDetectionRepository glassDetectionRepository = (GlassDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, GlassDetectionRepository.class);
            DetectionBean glassDetectionConfig = allDetectionsSetting.getGlassDetectionConfig();
            kotlin.jvm.internal.j.e(glassDetectionConfig);
            glassDetectionRepository.J(glassDetectionConfig);
        }
        if (cameraComponent.isSupportAlarmDetection() && allDetectionsSetting.getAlarmDetectionConfig() != null) {
            AlarmDetectionRepository alarmDetectionRepository = (AlarmDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, AlarmDetectionRepository.class);
            DetectionBean alarmDetectionConfig = allDetectionsSetting.getAlarmDetectionConfig();
            kotlin.jvm.internal.j.e(alarmDetectionConfig);
            alarmDetectionRepository.J(alarmDetectionConfig);
        }
        if (cameraComponent.isSupportExpressDetection() && allDetectionsSetting.getExpressionDetectionConfig() != null) {
            ExpressionDetectionRepository expressionDetectionRepository = (ExpressionDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, ExpressionDetectionRepository.class);
            DetectionBean expressionDetectionConfig = allDetectionsSetting.getExpressionDetectionConfig();
            kotlin.jvm.internal.j.e(expressionDetectionConfig);
            expressionDetectionRepository.H(expressionDetectionConfig);
        }
        if (cameraComponent.isSupportHprDetection() && allDetectionsSetting.getHprDetectionConfig() != null) {
            HprDetectionRepository hprDetectionRepository = (HprDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, HprDetectionRepository.class);
            DetectionBean hprDetectionConfig = allDetectionsSetting.getHprDetectionConfig();
            kotlin.jvm.internal.j.e(hprDetectionConfig);
            hprDetectionRepository.H(hprDetectionConfig);
        }
        if (!cameraComponent.isSupportPackageDetection() || allDetectionsSetting.getPackageDetectionConfig() == null) {
            return;
        }
        PackageDetectionRepository packageDetectionRepository = (PackageDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, PackageDetectionRepository.class);
        DetectionBean packageDetectionConfig = allDetectionsSetting.getPackageDetectionConfig();
        kotlin.jvm.internal.j.e(packageDetectionConfig);
        packageDetectionRepository.a2(packageDetectionConfig);
    }

    public final ze0.q<AllDetectionsSetting> X1(final CameraComponent component) {
        kotlin.jvm.internal.j.h(component, "component");
        this.cameraSettingRepository.I1(false);
        ze0.q<Response<AllDetectionsSetting>> qVarR0 = t().y2(component).R0(jf0.a.c());
        final DetectionSettingRepository$getAllDetectionsSetting$1 detectionSettingRepository$getAllDetectionsSetting$1 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.DetectionSettingRepository$getAllDetectionsSetting$1
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.d("DetectionSettingRepository getAllDetectionsSetting", th2.getLocalizedMessage());
            }
        };
        ze0.q<Response<AllDetectionsSetting>> qVarE = qVarR0.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.s5
            @Override // df0.g
            public final void accept(Object obj) {
                DetectionSettingRepository.Y1(detectionSettingRepository$getAllDetectionsSetting$1, obj);
            }
        });
        final DetectionSettingRepository$getAllDetectionsSetting$2 detectionSettingRepository$getAllDetectionsSetting$2 = new yf0.l<Response<AllDetectionsSetting>, AllDetectionsSetting>() { // from class: com.tplink.libtapocameraapi.repo.DetectionSettingRepository$getAllDetectionsSetting$2
            @Override // yf0.l
            public final AllDetectionsSetting invoke(Response<AllDetectionsSetting> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return it.getResult();
            }
        };
        ze0.q<R> qVarI0 = qVarE.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.t5
            @Override // df0.l
            public final Object apply(Object obj) {
                return DetectionSettingRepository.Z1(detectionSettingRepository$getAllDetectionsSetting$2, obj);
            }
        });
        final yf0.l<AllDetectionsSetting, pf0.j> lVar = new yf0.l<AllDetectionsSetting, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.DetectionSettingRepository$getAllDetectionsSetting$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(AllDetectionsSetting allDetectionsSetting) {
                invoke2(allDetectionsSetting);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AllDetectionsSetting it) {
                DetectionSettingRepository detectionSettingRepository = this.this$0;
                CameraComponent cameraComponent = component;
                kotlin.jvm.internal.j.g(it, "it");
                detectionSettingRepository.d2(cameraComponent, it);
            }
        };
        ze0.q<AllDetectionsSetting> qVarG = qVarI0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.u5
            @Override // df0.g
            public final void accept(Object obj) {
                DetectionSettingRepository.a2(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getAllDetectionsSett…)\n                }\n    }");
        return qVarG;
    }

    public final ze0.q<DetectionSetting> b2(CameraComponent component) {
        kotlin.jvm.internal.j.h(component, "component");
        ze0.q<Response<DetectionSetting>> qVarR0 = t().S2(component).R0(jf0.a.c());
        final DetectionSettingRepository$getDetectionSetting$1 detectionSettingRepository$getDetectionSetting$1 = new yf0.l<Response<DetectionSetting>, DetectionSetting>() { // from class: com.tplink.libtapocameraapi.repo.DetectionSettingRepository$getDetectionSetting$1
            @Override // yf0.l
            public final DetectionSetting invoke(Response<DetectionSetting> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return it.getResult();
            }
        };
        ze0.q qVarI0 = qVarR0.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.v5
            @Override // df0.l
            public final Object apply(Object obj) {
                return DetectionSettingRepository.c2(detectionSettingRepository$getDetectionSetting$1, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "cameraClient.getDetectio…       .map { it.result }");
        return qVarI0;
    }
}

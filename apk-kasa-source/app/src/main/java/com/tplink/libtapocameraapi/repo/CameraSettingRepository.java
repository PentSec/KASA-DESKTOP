package com.tplink.libtapocameraapi.repo;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.firmware.DoorbellRingRepository;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.business.model.DayOfWeek;
import com.tplink.libtapocameranetwork.model.AccountInfo;
import com.tplink.libtapocameranetwork.model.AccountInfoCache;
import com.tplink.libtapocameranetwork.model.BasicInfo;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.CameraInfo;
import com.tplink.libtapocameranetwork.model.CameraInfoCache;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.DetectEventState;
import com.tplink.libtapocameranetwork.model.HardDiskInfo;
import com.tplink.libtapocameranetwork.model.HardDiskLoop;
import com.tplink.libtapocameranetwork.model.InfLampType;
import com.tplink.libtapocameranetwork.model.LocationInfo;
import com.tplink.libtapocameranetwork.model.NetworkConnectInfo;
import com.tplink.libtapocameranetwork.model.NetworkInfoCache;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.RebootInfo;
import com.tplink.libtapocameranetwork.model.RebootInfoCache;
import com.tplink.libtapocameranetwork.model.RecordPlanInfo;
import com.tplink.libtapocameranetwork.model.ResolutionType;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.Schedule;
import com.tplink.libtapocameranetwork.model.ScheduleParser;
import com.tplink.libtapocameranetwork.model.SdCardInfoCache;
import com.tplink.libtapocameranetwork.model.SdCardStatus;
import com.tplink.libtapocameranetwork.model.ServiceList;
import com.tplink.libtapocameranetwork.model.SettingComposite;
import com.tplink.libtapocameranetwork.model.SettingCompositeV2;
import com.tplink.libtapocameranetwork.model.SettingsData;
import com.tplink.libtapocameranetwork.model.Timezone;
import com.tplink.libtapocameranetwork.net.CameraException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class CameraSettingRepository extends CameraRepository implements ih {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SettingsData f65971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private n20.w f65972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MutableLiveData<p20.a<CameraException>> f65973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TPCameraDeviceContext f65974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f65975f;

    class a implements df0.g<RebootInfo> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(RebootInfo rebootInfo) throws Exception {
            if (rebootInfo != null) {
                CameraSettingRepository.this.f65971b.setRebootConfig(new RebootInfoCache(OptionSwitch.fromString(rebootInfo.getEnabled()), rebootInfo.getTime()));
            }
        }
    }

    class b implements df0.g<ServiceList> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(ServiceList serviceList) throws Exception {
            if (serviceList != null) {
                r10.d.H0().s1(CameraSettingRepository.this.f65974e.getDeviceIdMD5(), xc0.b.g(serviceList));
                CameraSettingRepository.this.f65971b.setTapoCareNeedPayFunctionList(serviceList);
            }
        }
    }

    public CameraSettingRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f65971b = new SettingsData();
        this.f65972c = new n20.w();
        this.f65973d = new MutableLiveData<>();
        this.f65975f = false;
        this.f65974e = tPCameraDeviceContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean A1(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean B1(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    public static n20.w C1(RecordPlanInfo recordPlanInfo) {
        n20.w wVar = new n20.w();
        wVar.d(OptionSwitch.fromString(recordPlanInfo.getEnabled()) == OptionSwitch.ON);
        wVar.e(DayOfWeek.SUNDAY, ScheduleParser.parseSchedules(recordPlanInfo.getSunday()));
        wVar.e(DayOfWeek.MONDAY, ScheduleParser.parseSchedules(recordPlanInfo.getMonday()));
        wVar.e(DayOfWeek.TUESDAY, ScheduleParser.parseSchedules(recordPlanInfo.getTuesday()));
        wVar.e(DayOfWeek.WEDNESDAY, ScheduleParser.parseSchedules(recordPlanInfo.getWednesday()));
        wVar.e(DayOfWeek.THURSDAY, ScheduleParser.parseSchedules(recordPlanInfo.getThursday()));
        wVar.e(DayOfWeek.FRIDAY, ScheduleParser.parseSchedules(recordPlanInfo.getFriday()));
        wVar.e(DayOfWeek.SATURDAY, ScheduleParser.parseSchedules(recordPlanInfo.getSaturday()));
        return wVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void x1(Throwable th2) {
        if (th2 instanceof CameraException) {
            this.f65973d.postValue(new p20.a<>((CameraException) th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
    public void Y0(CameraComponent cameraComponent, SettingCompositeV2 settingCompositeV2) {
        if (settingCompositeV2.getMotionDetectionInfo() != null && settingCompositeV2.getMotionDetectionInfo().getConfig() != null) {
            ((MotionDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, MotionDetectionRepository.class)).h0(settingCompositeV2.getMotionDetectionInfo().getConfig());
        }
        if (cameraComponent.isSupportLineCrossingDetection() && settingCompositeV2.getLineCrossingDetectionInfo() != null) {
            ((LineCrossingDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, LineCrossingDetectionRepository.class)).a0(settingCompositeV2.getLineCrossingDetectionInfo());
        }
        if (cameraComponent.isSupportNightVision() && settingCompositeV2.getNightVisionCapability() != null) {
            ((NightVisionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, NightVisionRepository.class)).d2(settingCompositeV2.getNightVisionCapability());
        }
        if (cameraComponent.isSupportIntrusionDetection() && settingCompositeV2.getIntrusionDetectionInfo() != null) {
            ((AreaIntrusionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, AreaIntrusionRepository.class)).h0(settingCompositeV2.getIntrusionDetectionInfo());
        }
        if (cameraComponent.isSupportTamperDetection() && settingCompositeV2.getTamperDetectConfig() != null) {
            ((TamperDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, TamperDetectionRepository.class)).I(settingCompositeV2.getTamperDetectConfig());
        }
        if (cameraComponent.isSupportBabyCry() && settingCompositeV2.getBabyCryDetectionInfo() != null) {
            ((AIDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, AIDetectionRepository.class)).T(settingCompositeV2.getBabyCryDetectionInfo());
        }
        if (cameraComponent.isSupportPersonDetection() && settingCompositeV2.getHumanRecognitionInfo() != null) {
            ((AIDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, AIDetectionRepository.class)).U(settingCompositeV2.getHumanRecognitionInfo());
        }
        if (cameraComponent.isSupportPetDetection() && settingCompositeV2.getPetDetectionInfo() != null) {
            ((PetDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, PetDetectionRepository.class)).J(settingCompositeV2.getPetDetectionInfo());
        }
        if (cameraComponent.isSupportVehicleDetection() && settingCompositeV2.getVehicleDetectionInfo() != null) {
            ((VehicleDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, VehicleDetectionRepository.class)).J(settingCompositeV2.getVehicleDetectionInfo());
        }
        if (cameraComponent.isSupportMeowDetection() && settingCompositeV2.getMeowDetectionConfig() != null) {
            ((MeowDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, MeowDetectionRepository.class)).J(settingCompositeV2.getMeowDetectionConfig());
        }
        if (cameraComponent.isSupportBarkDetection() && settingCompositeV2.getBarkDetectionConfig() != null) {
            ((BarkDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, BarkDetectionRepository.class)).J(settingCompositeV2.getBarkDetectionConfig());
        }
        if (cameraComponent.isSupportGlassDetection() && settingCompositeV2.getGlassDetectionConfig() != null) {
            ((GlassDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, GlassDetectionRepository.class)).J(settingCompositeV2.getGlassDetectionConfig());
        }
        if (cameraComponent.isSupportAlarmDetection() && settingCompositeV2.getAlarmDetectionInfo() != null) {
            ((AlarmDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, AlarmDetectionRepository.class)).J(settingCompositeV2.getAlarmDetectionInfo());
        }
        if (cameraComponent.isSupportExpressDetection() && settingCompositeV2.getExpressionDetectionConfig() != null) {
            ((ExpressionDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, ExpressionDetectionRepository.class)).H(settingCompositeV2.getExpressionDetectionConfig());
        }
        if (cameraComponent.isSupportHprDetection() && settingCompositeV2.getHprDetectionConfig() != null) {
            ((HprDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, HprDetectionRepository.class)).H(settingCompositeV2.getHprDetectionConfig());
        }
        if (!cameraComponent.isSupportPackageDetection() || settingCompositeV2.getPackageDetectionConfig() == null) {
            return;
        }
        ((PackageDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, PackageDetectionRepository.class)).a2(settingCompositeV2.getPackageDetectionConfig());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N0(String str, Boolean bool) throws Exception {
        if (this.f65971b.getAccountInfo() != null) {
            this.f65971b.getAccountInfo().setUsername(str);
        } else {
            this.f65971b.setAccountInfo(new AccountInfoCache(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean O0(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P0(CameraInfo cameraInfo) throws Exception {
        BasicInfo basicInfo = cameraInfo.getBasicInfo();
        if (basicInfo != null) {
            this.f65971b.setCameraInfo(new CameraInfoCache(basicInfo.getDeviceAlias(), basicInfo.getHardwareVer(), basicInfo.getSoftwareVer(), basicInfo.getModel(), basicInfo.getMac()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean Q0(CameraInfo cameraInfo) throws Exception {
        return Boolean.TRUE;
    }

    private void Q1(Map<DayOfWeek, List<Schedule>> map) {
        n20.w wVar = this.f65972c;
        if (wVar != null) {
            wVar.d(true);
            for (DayOfWeek dayOfWeek : DayOfWeek.values()) {
                this.f65972c.e(dayOfWeek, map.get(dayOfWeek));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R0(Response response) throws Exception {
        NetworkConnectInfo networkConnectInfo = (NetworkConnectInfo) response.getResult();
        if (networkConnectInfo.getNetworkInfo() != null) {
            this.f65971b.setNetworkInfo(new NetworkInfoCache(networkConnectInfo.getNetworkInfo().getSsid(), networkConnectInfo.getNetworkInfo().getLinkType(), networkConnectInfo.getNetworkInfo().getRssi(), networkConnectInfo.getNetworkInfo().getRssiValue()));
        }
        if (networkConnectInfo.getWan() != null) {
            this.f65971b.setIpAddress(networkConnectInfo.getWan().getIpAddress());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean T0(Response response) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean U0(RebootInfo rebootInfo) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ SdCardStatus V0(Response response) throws Exception {
        SettingComposite settingComposite = (SettingComposite) response.getResult();
        HardDiskInfo hardDiskInfo = settingComposite.getHardDiskInfo();
        HardDiskLoop hardDiskLoop = settingComposite.getHardDiskLoop();
        boolean z11 = hardDiskLoop != null && "on".equals(hardDiskLoop.getLoop());
        if (hardDiskInfo == null) {
            throw new Exception("hardDiskInfo is null");
        }
        SdCardInfoCache sdCardInfoCache = new SdCardInfoCache(SdCardStatus.fromString(hardDiskInfo.getStatus()), hardDiskInfo.getDetectStatus(), hardDiskInfo.getTotalVideoSpace(), SdCardRepository.K(hardDiskInfo.getTotalVideoSpace(), hardDiskInfo.getFreeVideoSpace()), hardDiskInfo.getFreeVideoSpace(), z11, hardDiskInfo.getTotalSpace());
        this.f65971b.setSdCardInfoCache(sdCardInfoCache);
        String realTotalSpace = sdCardInfoCache.getRealTotalSpace();
        if (realTotalSpace != null && g80.n.b(realTotalSpace, "2GB") <= 0 && g80.n.b(realTotalSpace, "0B") > 0) {
            sdCardInfoCache.setStatus(SdCardStatus.ABNORMAL);
        }
        return sdCardInfoCache.getStatus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean W0(CameraComponent cameraComponent, SettingComposite settingComposite) throws Exception {
        BasicInfo basicInfo;
        if (settingComposite.getCameraInfo() != null && settingComposite.getCameraInfo().getBasicInfo() != null) {
            BasicInfo basicInfo2 = settingComposite.getCameraInfo().getBasicInfo();
            this.f65971b.setCameraInfo(new CameraInfoCache(basicInfo2.getDeviceAlias(), basicInfo2.getHardwareVer(), basicInfo2.getSoftwareVer(), basicInfo2.getModel(), basicInfo2.getMac()));
            if (this.f65974e.getCameraDevice() != null) {
                this.f65974e.getCameraDevice().setBasicInfo(basicInfo2);
            }
        }
        if (cameraComponent.hasComponent(ComponentType.LED) && settingComposite.getLedStatus() != null) {
            this.f65971b.setLedEnable(settingComposite.getLedStatus().getEnabled());
        }
        if (cameraComponent.hasComponent(ComponentType.TIME_ZONE) && settingComposite.getTimezone() != null) {
            this.f65971b.setTimezone(settingComposite.getTimezone().getTimezone(), settingComposite.getTimezone().getZoneId());
        }
        if (cameraComponent.hasComponent(ComponentType.SYSTEM) || cameraComponent.hasComponent(ComponentType.BAT_CAM_SYSTEM)) {
            if (settingComposite.getCameraInfo() != null && (basicInfo = settingComposite.getCameraInfo().getBasicInfo()) != null) {
                this.f65971b.setCameraInfo(new CameraInfoCache(basicInfo.getDeviceAlias(), basicInfo.getHardwareVer(), basicInfo.getSoftwareVer(), basicInfo.getModel(), basicInfo.getMac()));
            }
            if (settingComposite.getRebootInfo() != null) {
                this.f65971b.setRebootConfig(new RebootInfoCache(OptionSwitch.fromString(settingComposite.getRebootInfo().getEnabled()), settingComposite.getRebootInfo().getTime()));
            }
            if (settingComposite.getImageFlip() != null) {
                this.f65971b.setImageFlipEnable(settingComposite.getImageFlip().getFlipType());
                this.f65971b.setImageFlip(settingComposite.getImageFlip());
            }
        }
        if (cameraComponent.isSupportNightVision() && settingComposite.getImageFlip() != null) {
            this.f65971b.setImageFlipEnable(settingComposite.getImageFlip().getFlipType());
            this.f65971b.setImageFlip(settingComposite.getImageFlip());
        }
        if (cameraComponent.hasComponent(ComponentType.SD_CARD)) {
            HardDiskInfo hardDiskInfo = settingComposite.getHardDiskInfo();
            HardDiskLoop hardDiskLoop = settingComposite.getHardDiskLoop();
            boolean z11 = hardDiskLoop != null && "on".equals(hardDiskLoop.getLoop());
            if (hardDiskInfo != null) {
                this.f65971b.setSdCardInfoCache(new SdCardInfoCache(SdCardStatus.fromString(hardDiskInfo.getStatus()), hardDiskInfo.getDetectStatus(), hardDiskInfo.getTotalVideoSpace(), SdCardRepository.K(hardDiskInfo.getTotalVideoSpace(), hardDiskInfo.getFreeVideoSpace()), hardDiskInfo.getFreeVideoSpace(), z11, hardDiskInfo.getTotalSpace()));
                String realTotalSpace = this.f65971b.getSdCardInfoCache().getRealTotalSpace();
                if (realTotalSpace != null && g80.n.b(realTotalSpace, "2GB") <= 0 && g80.n.b(realTotalSpace, "0B") > 0) {
                    this.f65971b.getSdCardInfoCache().setStatus(SdCardStatus.ABNORMAL);
                }
            }
        }
        ComponentType componentType = ComponentType.VIDEO;
        if (cameraComponent.hasComponent(componentType) && cameraComponent.getComponent(componentType) >= 2) {
            this.f65971b.setResolutionType(settingComposite.getVideoQuality() != null ? settingComposite.getVideoQuality().getResolutionType() : null);
            if (settingComposite.getVideoCapability() != null) {
                ((LiveVideoRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, LiveVideoRepository.class)).p0(settingComposite.getVideoCapability());
            }
            if (settingComposite.getVideoCapability() != null && settingComposite.getVideoCapability().getResolutions() != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<String> it = settingComposite.getVideoCapability().getResolutions().iterator();
                while (it.hasNext()) {
                    ResolutionType resolutionTypeFromString = ResolutionType.fromString(it.next());
                    if (resolutionTypeFromString != null) {
                        arrayList.add(resolutionTypeFromString);
                    }
                }
                this.f65971b.setResolutionTypes(arrayList);
            }
        }
        if (cameraComponent.isSupportSubscriptionService()) {
            r10.d.H0().s1(this.f65974e.getDeviceIdMD5(), xc0.b.g(settingComposite.getNeedPayServiceList()));
            this.f65971b.setTapoCareNeedPayFunctionList(settingComposite.getNeedPayServiceList() != null ? settingComposite.getNeedPayServiceList() : null);
        }
        if (cameraComponent.isSupportWhitelampStatusV3() && settingComposite.getBatWhiteLampConfig() != null) {
            this.f65971b.setBatCamWhiteLampConfig(settingComposite.getBatWhiteLampConfig());
        }
        if (cameraComponent.isSupportPatrol()) {
            PatrolModeRepository patrolModeRepository = (PatrolModeRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, PatrolModeRepository.class);
            if (settingComposite.getPatrolInfo() != null && settingComposite.getPatrolStatus() != null) {
                patrolModeRepository.i0(settingComposite.getPatrolInfo(), settingComposite.getPatrolStatus().booleanValue(), settingComposite.getPatrolAction());
            }
        }
        if (cameraComponent.isSupportInfLamp()) {
            NightVisionRepository nightVisionRepository = (NightVisionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, NightVisionRepository.class);
            if (settingComposite.getInfLampTypeCapability() != null) {
                nightVisionRepository.b2(settingComposite.getInfLampTypeCapability());
                cameraComponent.setSupportInfLampType("1".equals(settingComposite.getInfLampTypeCapability().getInfLampTypeSupport()));
            }
        }
        if (cameraComponent.isSupportInfLampType()) {
            NightVisionRepository nightVisionRepository2 = (NightVisionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, NightVisionRepository.class);
            if (settingComposite.getInfLampTypeBean() != null) {
                InfLampType infLampType = InfLampType.FAR;
                if (!infLampType.getValue().equals(settingComposite.getInfLampTypeBean().getType())) {
                    infLampType = InfLampType.NEAR;
                }
                nightVisionRepository2.a2(infLampType);
            }
        }
        if (cameraComponent.isSupportDnSwitchMode()) {
            NightVisionRepository nightVisionRepository3 = (NightVisionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, NightVisionRepository.class);
            if (settingComposite.getDnSwitchModeConfig() != null) {
                nightVisionRepository3.Z1(settingComposite.getDnSwitchModeConfig());
            }
            if (settingComposite.getDnSwitchCapability() != null) {
                nightVisionRepository3.Y1(settingComposite.getDnSwitchCapability());
            }
        }
        if (cameraComponent.isSupportAntiTheft()) {
            AntiTheftRepository antiTheftRepository = (AntiTheftRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, AntiTheftRepository.class);
            if (settingComposite.getAntiTheftEnable() != null) {
                antiTheftRepository.P(settingComposite.getAntiTheftEnable());
            }
        }
        if (cameraComponent.isSupportRing()) {
            DoorbellRingRepository doorbellRingRepository = (DoorbellRingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, DoorbellRingRepository.class);
            if (settingComposite.getRingStatus() != null) {
                doorbellRingRepository.C0(settingComposite.getRingStatus());
            }
            if (settingComposite.getHubRingStatus() != null) {
                doorbellRingRepository.y0(settingComposite.getHubRingStatus());
            }
        }
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z0(Response response) throws Exception {
        if (response == null || response.getResult() == null) {
            return;
        }
        this.f65971b.setAccountInfo(new AccountInfoCache(((AccountInfo) response.getResult()).getUsername()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a1(Response response) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b1(Timezone timezone) throws Exception {
        this.f65971b.setTimezone(timezone.getTimezone(), timezone.getZoneId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean c1(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean d1(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t e1(boolean z11, m20.e8 e8Var) throws Exception {
        RecordPlanInfo recordPlanInfoT0 = t0(this.f65972c.a());
        recordPlanInfoT0.setEnabled(z11 ? "on" : "off");
        return e8Var.N8(recordPlanInfoT0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f1(boolean z11, Throwable th2) throws Exception {
        this.f65972c.d(!z11);
        x1(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g1(Map map, Response response) throws Exception {
        Q1(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean h1(Response response) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j1(String str, Response response) throws Exception {
        ALCameraDevice cameraDevice;
        if (!response.isSuccess() || (cameraDevice = this.f65974e.getCameraDevice()) == null || cameraDevice.getCameraBasicInfo() == null) {
            return;
        }
        cameraDevice.getBasicInfo().setAvatar(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean k1(Response response) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l1(String str, Response response) throws Exception {
        if (response.isSuccess()) {
            if (this.f65971b.getCameraInfo() != null) {
                this.f65971b.getCameraInfo().setName(str);
            }
            ALCameraDevice cameraDevice = this.f65974e.getCameraDevice();
            if (cameraDevice == null || cameraDevice.getCameraBasicInfo() == null) {
                return;
            }
            cameraDevice.getBasicInfo().setDeviceAlias(str);
            this.mClientManager.b3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean m1(Response response) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n1(boolean z11, Boolean bool) throws Exception {
        this.f65971b.setImageFlipEnable(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o1(boolean z11, Throwable th2) throws Exception {
        this.f65971b.setImageFlipEnable(!z11);
        x1(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean p1(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q1(boolean z11, Boolean bool) throws Exception {
        this.f65971b.setLedEnable(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r1(boolean z11, Throwable th2) throws Exception {
        this.f65971b.setLedEnable(!z11);
        x1(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean s1(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    public static RecordPlanInfo t0(Map<DayOfWeek, List<Schedule>> map) {
        return new RecordPlanInfo(OptionSwitch.fromBoolean(!map.isEmpty()).getRaw(), ScheduleParser.formatRecordSchedules(map.get(DayOfWeek.MONDAY)), ScheduleParser.formatRecordSchedules(map.get(DayOfWeek.TUESDAY)), ScheduleParser.formatRecordSchedules(map.get(DayOfWeek.WEDNESDAY)), ScheduleParser.formatRecordSchedules(map.get(DayOfWeek.THURSDAY)), ScheduleParser.formatRecordSchedules(map.get(DayOfWeek.FRIDAY)), ScheduleParser.formatRecordSchedules(map.get(DayOfWeek.SATURDAY)), ScheduleParser.formatRecordSchedules(map.get(DayOfWeek.SUNDAY)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean t1(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void v1(Throwable th2) throws Exception {
        qb0.a.f("CameraSettingRepository", "setLocationInfo error:" + th2.getStackTrace());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w1(RebootInfo rebootInfo, Boolean bool) throws Exception {
        this.f65971b.setRebootConfig(new RebootInfoCache(OptionSwitch.fromString(rebootInfo.getEnabled()), rebootInfo.getTime()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean y1(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean z1(Response response) throws Exception {
        return Boolean.TRUE;
    }

    public ze0.q<ServiceList> A0() {
        return t().c4().k(t20.m.i()).R0(jf0.a.c()).G(new b());
    }

    public ze0.q<Boolean> B0(final CameraComponent cameraComponent) {
        return t().d4(cameraComponent).z0(1L).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.k3
            @Override // df0.l
            public final Object apply(Object obj) {
                return (SettingComposite) ((Response) obj).getResult();
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.l3
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66489a.W0(cameraComponent, (SettingComposite) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public ze0.q<SettingCompositeV2> C0(final CameraComponent cameraComponent) {
        this.f65975f = false;
        return t().e4(cameraComponent).R0(jf0.a.c()).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.r2
            @Override // df0.g
            public final void accept(Object obj) {
                ((Throwable) obj).printStackTrace();
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.s2
            @Override // df0.l
            public final Object apply(Object obj) {
                return (SettingCompositeV2) ((Response) obj).getResult();
            }
        }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.t2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66630a.Y0(cameraComponent, (SettingCompositeV2) obj);
            }
        });
    }

    public ze0.q<Boolean> D0() {
        return t().i4().G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.z3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66746a.Z0((Response) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.a4
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraSettingRepository.a1((Response) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public ze0.q<Boolean> D1() {
        return t().s7().k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).E(new g3(this)).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.v3
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraSettingRepository.c1((Boolean) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public ze0.q<Boolean> E1(final Map<DayOfWeek, List<Schedule>> map) {
        return t().N8(t0(map)).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.o3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66544a.g1(map, (Response) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.p3
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraSettingRepository.h1((Response) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.q3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66576a.i1((Throwable) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public ze0.q<Boolean> F1(final boolean z11) {
        return ze0.q.h0(t()).P(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.d3
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66323a.e1(z11, (m20.e8) obj);
            }
        }).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.e3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66341a.f1(z11, (Throwable) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public boolean G0() {
        n20.w wVar = this.f65972c;
        if (wVar != null && wVar.a() != null) {
            Iterator<List<Schedule>> it = this.f65972c.a().values().iterator();
            while (it.hasNext()) {
                Iterator<Schedule> it2 = it.next().iterator();
                while (it2.hasNext()) {
                    if (it2.next().getType() == 2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public ze0.q<Boolean> G1(final String str) {
        return t().P7(str).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.v2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66671a.j1(str, (Response) obj);
            }
        }).E(new g3(this)).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.r3
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraSettingRepository.k1((Response) obj);
            }
        });
    }

    public boolean H0(n20.w wVar) {
        if (wVar != null && wVar.a() != null) {
            Iterator<List<Schedule>> it = wVar.a().values().iterator();
            while (it.hasNext()) {
                Iterator<Schedule> it2 = it.next().iterator();
                while (it2.hasNext()) {
                    if (it2.next().getType() == 2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public ze0.q<Boolean> H1(final String str) {
        return t().N7(str).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.b4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66212a.l1(str, (Response) obj);
            }
        }).E(new g3(this)).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.c4
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraSettingRepository.m1((Response) obj);
            }
        });
    }

    public boolean I0() {
        MotionDetectionRepository motionDetectionRepository = (MotionDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, MotionDetectionRepository.class);
        LineCrossingDetectionRepository lineCrossingDetectionRepository = (LineCrossingDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, LineCrossingDetectionRepository.class);
        AreaIntrusionRepository areaIntrusionRepository = (AreaIntrusionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, AreaIntrusionRepository.class);
        TamperDetectionRepository tamperDetectionRepository = (TamperDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, TamperDetectionRepository.class);
        AIDetectionRepository aIDetectionRepository = (AIDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, AIDetectionRepository.class);
        PetDetectionRepository petDetectionRepository = (PetDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, PetDetectionRepository.class);
        VehicleDetectionRepository vehicleDetectionRepository = (VehicleDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, VehicleDetectionRepository.class);
        MeowDetectionRepository meowDetectionRepository = (MeowDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, MeowDetectionRepository.class);
        BarkDetectionRepository barkDetectionRepository = (BarkDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, BarkDetectionRepository.class);
        GlassDetectionRepository glassDetectionRepository = (GlassDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, GlassDetectionRepository.class);
        ExpressionDetectionRepository expressionDetectionRepository = (ExpressionDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, ExpressionDetectionRepository.class);
        HprDetectionRepository hprDetectionRepository = (HprDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, HprDetectionRepository.class);
        AlarmDetectionRepository alarmDetectionRepository = (AlarmDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, AlarmDetectionRepository.class);
        PackageDetectionRepository packageDetectionRepository = (PackageDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f65974e, PackageDetectionRepository.class);
        if (motionDetectionRepository.N() == null || !motionDetectionRepository.N().e()) {
            return lineCrossingDetectionRepository.getLineCrossingSetting().c() || areaIntrusionRepository.getAreaIntrusionSetting().c() || tamperDetectionRepository.getTamperSetting().c() || (motionDetectionRepository.N() != null && org.apache.commons.lang.b.d(motionDetectionRepository.N().b())) || g80.i.j(aIDetectionRepository.G()) || g80.i.j(aIDetectionRepository.I()) || g80.i.j(vehicleDetectionRepository.D()) || g80.i.j(petDetectionRepository.C()) || g80.i.j(meowDetectionRepository.C()) || g80.i.j(barkDetectionRepository.B()) || g80.i.j(glassDetectionRepository.C()) || g80.i.j(expressionDetectionRepository.C()) || g80.i.j(hprDetectionRepository.C()) || g80.i.j(alarmDetectionRepository.B()) || g80.i.j(packageDetectionRepository.V1());
        }
        return true;
    }

    public void I1(boolean z11) {
        this.f65975f = z11;
    }

    public boolean J0() {
        n20.w wVar = this.f65972c;
        if (wVar != null && wVar.a() != null) {
            Iterator<List<Schedule>> it = this.f65972c.a().values().iterator();
            while (it.hasNext()) {
                Iterator<Schedule> it2 = it.next().iterator();
                while (it2.hasNext()) {
                    if (it2.next().getType() == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public ze0.q<Boolean> J1(final boolean z11) {
        return t().e8(z11).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.f3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66367a.n1(z11, (Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.h3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66410a.o1(z11, (Throwable) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.i3
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraSettingRepository.p1((Boolean) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public boolean K0(n20.w wVar) {
        if (wVar != null && wVar.a() != null) {
            Iterator<List<Schedule>> it = wVar.a().values().iterator();
            while (it.hasNext()) {
                Iterator<Schedule> it2 = it.next().iterator();
                while (it2.hasNext()) {
                    if (it2.next().getType() == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public ze0.q<Boolean> K1(final boolean z11) {
        return t().k8((z11 ? OptionSwitch.ON : OptionSwitch.OFF).toString()).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.s3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66612a.q1(z11, (Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.t3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66632a.r1(z11, (Throwable) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.u3
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraSettingRepository.s1((Boolean) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public boolean L0() {
        return this.f65975f;
    }

    public ze0.q<Boolean> L1(String str) {
        return t().n8(str).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).E(new g3(this)).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.m3
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraSettingRepository.t1((Boolean) obj);
            }
        });
    }

    public boolean M0() {
        n20.w wVar = this.f65972c;
        if (wVar != null) {
            return wVar.c();
        }
        return false;
    }

    public ze0.a M1(LocationInfo locationInfo) {
        return t().q8(locationInfo).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.x3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                CameraSettingRepository.u1((Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.y3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                CameraSettingRepository.v1((Throwable) obj);
            }
        }).b0();
    }

    public ze0.q<Boolean> N1(final RebootInfo rebootInfo) {
        return t().L8(rebootInfo).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.n2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66529a.w1(rebootInfo, (Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.o2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66543a.x1((Throwable) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.p2
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraSettingRepository.y1((Boolean) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public void O1(RecordPlanInfo recordPlanInfo) {
        this.f65972c = C1(recordPlanInfo);
    }

    public ze0.q<Boolean> P1() {
        return t().f9(this.f65974e.getCameraDevice() != null ? this.f65974e.getCameraDevice().getCameraComponent() : null).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).E(new g3(this)).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.w3
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraSettingRepository.A1((Boolean) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public ze0.q<Boolean> R1(String str, String str2) {
        return t().q9(str, str2).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).E(new g3(this)).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.q2
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraSettingRepository.B1((Boolean) obj);
            }
        });
    }

    @Override // com.tplink.libtapocameraapi.repo.ih
    @NonNull
    public ze0.q<Boolean> e(@Nullable String str, @Nullable String str2) {
        return t().W8(str, str2).R0(jf0.a.c()).o0(bf0.a.a()).E(new g3(this)).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.c3
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraSettingRepository.z1((Response) obj);
            }
        });
    }

    public ze0.q<Boolean> getDeviceInfo() {
        return t().U2().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.a3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66197a.P0((CameraInfo) obj);
            }
        }).E(new g3(this)).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.b3
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraSettingRepository.Q0((CameraInfo) obj);
            }
        });
    }

    @Override // com.tplink.libtapocameraapi.repo.ih
    @NonNull
    public ze0.q<Timezone> getTimeZone() {
        return t().j4().R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.u2
            @Override // df0.l
            public final Object apply(Object obj) {
                return (Timezone) ((Response) obj).getResult();
            }
        }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.w2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66688a.b1((Timezone) obj);
            }
        });
    }

    @Override // com.tplink.libtapocameraapi.repo.ih
    public void i(@Nullable String str, @Nullable String str2) {
        u0().setTimezone(str, str2);
    }

    @Override // com.tplink.libtapocameraapi.repo.ih
    @Nullable
    public String m() {
        return u0().getZoneId();
    }

    public ze0.q<Boolean> r0(final String str, String str2) {
        return t().Y1(str, str2).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.l2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66487a.N0(str, (Boolean) obj);
            }
        }).E(new g3(this)).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.m2
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraSettingRepository.O0((Boolean) obj);
            }
        });
    }

    public ze0.q<Boolean> reset() {
        return t().u7().k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).E(new g3(this)).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.n3
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraSettingRepository.d1((Boolean) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public ze0.q<Response<DetectEventState>> s0(long j11) {
        return t().Z1(j11);
    }

    public SettingsData u0() {
        return this.f65971b;
    }

    public ze0.q<CameraInfo> v0() {
        return t().U2().k(t20.m.i()).R0(jf0.a.c());
    }

    public ze0.q<Boolean> w0() {
        return t().D3().G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.x2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66709a.R0((Response) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.y2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66730a.S0((Throwable) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.z2
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraSettingRepository.T0((Response) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public ze0.q<Boolean> x0() {
        return t().V3().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).G(new a()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.j3
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraSettingRepository.U0((RebootInfo) obj);
            }
        });
    }

    public ze0.q<SdCardStatus> y0(CameraComponent cameraComponent) {
        return t().a4(cameraComponent).R0(jf0.a.c()).o0(bf0.a.a()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.k2
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66473a.V0((Response) obj);
            }
        });
    }

    public Map<DayOfWeek, List<Schedule>> z0(int i11) {
        if (i11 != 1 && i11 != 2) {
            return null;
        }
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Schedule(0, 0, 24, 0, i11));
        map.put(DayOfWeek.MONDAY, arrayList);
        map.put(DayOfWeek.TUESDAY, arrayList);
        map.put(DayOfWeek.WEDNESDAY, arrayList);
        map.put(DayOfWeek.THURSDAY, arrayList);
        map.put(DayOfWeek.FRIDAY, arrayList);
        map.put(DayOfWeek.SATURDAY, arrayList);
        map.put(DayOfWeek.SUNDAY, arrayList);
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void u1(Boolean bool) throws Exception {
    }
}

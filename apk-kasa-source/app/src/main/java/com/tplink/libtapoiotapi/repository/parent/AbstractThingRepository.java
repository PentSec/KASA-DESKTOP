package com.tplink.libtapoiotapi.repository.parent;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.cloud.define.CloudException;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.cloud.bean.thing.common.NextEvent;
import com.tplink.iot.cloud.bean.thing.common.ThingComponent;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.cloud.bean.thing.params.ThingServiceParams;
import com.tplink.iot.cloud.bean.thing.result.ThingComponentResult;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.bean.sub.common.ChildRequestData;
import com.tplink.libbasenetwork.bean.sub.common.IoTSubRequest;
import com.tplink.libbasenetwork.bean.sub.common.IoTSubResponse;
import com.tplink.libbasenetwork.bean.sub.common.SubMultipleRequest;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libbasenetwork.utils.DeviceOfflineReasonException;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libiotcloud.bean.common.result.ThingServiceExecResult;
import com.tplink.libiotcloud.exception.IoTException;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtapoiotnetwork.bean.common.IoTResult;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceAccountBean;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceAccountParams;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.common.result.ComponentBean;
import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTTransportType;
import com.tplink.libtapoiotnetwork.exception.IoTTransportException;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.BrightnessPresetsBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.colorbulb.OnOffGraduallyBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.DeviceTimeInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.IoTDeviceFeatureCache;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.params.DeviceResetParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.params.RulePageParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.params.SyncEnvParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.AutoUpdateBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.PresetRuleResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.ThirdPartSetupInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.result.ChildComponentBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.result.ChildComponentListBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.result.ChildDeviceListBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.HomekitServiceRequest;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.HomekitServiceResponse;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterServiceRequest;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterServiceResponse;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.DeviceTimeParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupDeviceInfoBean;
import com.tplink.libtpnetwork.enumerate.EnumFeatureType;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractThingRepository extends ThingBaseRepository {
    protected static final int CLOUD_ERROR_CODE_RETRY = -2;
    protected static final String CLOUD_ERROR_MSG_RETRY = "retry_get_data";
    private MutableLiveData<AutoUpdateBean> mAutoUpdateInfoData;
    private Class<? extends LocalIoTBaseDevice> mDeviceClass;
    private MutableLiveData<DeviceTimeInfo> mDeviceTimeInfoLiveData;
    private MutableLiveData<ThingUsage> mDeviceUsageLiveData;
    private MutableLiveData<ThingFirmware> mFirmwareLatestInfoData;
    private io.reactivex.subjects.c<IoTDataWrapper<LocalIoTBaseDevice>> mGetDeviceInfoSubject;
    private io.reactivex.subjects.c<IoTDataWrapper<DeviceRunningInfoResult>> mGetDeviceRunningInfoSubject;
    private MutableLiveData<ThirdPartSetupInfo> mHomeKitSetupInfoData;
    private boolean mIsGettingDeviceInfo;
    private boolean mIsGettingDeviceRunningInfo;
    private MutableLiveData<ThirdPartSetupInfo> mMatterSetupInfoData;
    private MutableLiveData<NextEvent> mNextEventLiveData;
    private Class<? extends DeviceRunningInfoResult> mRunningInfoClass;
    private r10.d mSP;

    class a implements df0.g<DeviceTimeInfo> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DeviceTimeInfo deviceTimeInfo) throws Exception {
            AbstractThingRepository.this.mDeviceTimeInfoLiveData.postValue(deviceTimeInfo);
        }
    }

    class b implements df0.l<Throwable, ze0.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AutoUpdateBean f67465a;

        b(AutoUpdateBean autoUpdateBean) {
            this.f67465a = autoUpdateBean;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(Throwable th2) throws Exception {
            return AbstractThingRepository.this.updateThingFeature(EnumFeatureType.AUTO_UPDATE_MODE.getName(), this.f67465a).b0();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    class c<R> implements df0.l<IoTSubResponse<R>, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f67467a;

        c(Class cls) {
            this.f67467a = cls;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(IoTSubResponse<R> ioTSubResponse) throws Exception {
            return (ioTSubResponse.getResult() == null && this.f67467a == Boolean.class) ? (R) Boolean.TRUE : ioTSubResponse.getResult() == null ? (R) this.f67467a.newInstance() : ioTSubResponse.getResult();
        }
    }

    class d implements df0.g<Throwable> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            AbstractThingRepository.this.mHomeKitSetupInfoData.postValue(null);
        }
    }

    class e implements df0.l<ThirdPartSetupInfo, ze0.e> {
        e() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(ThirdPartSetupInfo thirdPartSetupInfo) throws Exception {
            AbstractThingRepository.this.mHomeKitSetupInfoData.postValue(thirdPartSetupInfo);
            AbstractThingRepository.this.saveSetupInfo(true, thirdPartSetupInfo);
            return ze0.a.e();
        }
    }

    class f implements df0.g<Throwable> {
        f() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            AbstractThingRepository.this.mMatterSetupInfoData.postValue(null);
        }
    }

    class g implements df0.l<ThirdPartSetupInfo, ze0.e> {
        g() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(ThirdPartSetupInfo thirdPartSetupInfo) throws Exception {
            AbstractThingRepository.this.mMatterSetupInfoData.postValue(thirdPartSetupInfo);
            AbstractThingRepository.this.saveSetupInfo(false, thirdPartSetupInfo);
            return ze0.a.e();
        }
    }

    class h implements df0.a {
        h() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // df0.a
        public void run() throws Exception {
            LocalIoTBaseDevice localIoTBaseDevice;
            String strE = g80.t.e(Locale.getDefault());
            if (TextUtils.isEmpty(strE) || (localIoTBaseDevice = (LocalIoTBaseDevice) ((ThingBaseRepository) AbstractThingRepository.this).mDeviceInfoLiveData.getValue()) == null) {
                return;
            }
            localIoTBaseDevice.setLang(strE);
            ((ThingBaseRepository) AbstractThingRepository.this).mDeviceInfoLiveData.postValue(localIoTBaseDevice);
            ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) AbstractThingRepository.this).mClientManager.b3();
        }
    }

    class i implements df0.l<com.google.gson.h, com.google.gson.h> {
        i() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.gson.h apply(com.google.gson.h hVar) throws Exception {
            BrightnessPresetsBean.PresetBean presetBean = (BrightnessPresetsBean.PresetBean) xc0.b.a(hVar, BrightnessPresetsBean.PresetBean.class);
            BrightnessPresetsBean brightnessPresetsBean = new BrightnessPresetsBean();
            brightnessPresetsBean.setSet(true);
            brightnessPresetsBean.setPresets(presetBean);
            return xc0.b.j(brightnessPresetsBean);
        }
    }

    class j implements df0.l<Throwable, ze0.q<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f67475a;

        class a implements df0.l<com.google.gson.h, Boolean> {
            a() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean apply(com.google.gson.h hVar) throws Exception {
                return Boolean.TRUE;
            }
        }

        j(Object obj) {
            this.f67475a = obj;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.q<Boolean> apply(Throwable th2) throws Exception {
            return AbstractThingRepository.this.tryRemote(th2) ? AbstractThingRepository.this.updateThingFeature(EnumFeatureType.ON_OFF_GRADUALLY.getName(), this.f67475a).i0(new a()) : ze0.q.L(th2);
        }
    }

    class k implements df0.l<Throwable, ze0.t<OnOffGraduallyBean>> {

        class a implements df0.l<com.google.gson.h, OnOffGraduallyBean> {
            a() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public OnOffGraduallyBean apply(com.google.gson.h hVar) throws Exception {
                return (OnOffGraduallyBean) xc0.b.a(hVar, OnOffGraduallyBean.class);
            }
        }

        k() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<OnOffGraduallyBean> apply(Throwable th2) throws Exception {
            return AbstractThingRepository.this.tryRemote(th2) ? AbstractThingRepository.this.getThingFeature(EnumFeatureType.ON_OFF_GRADUALLY.getName()).i0(new a()) : ze0.q.L(th2);
        }
    }

    class l implements df0.g<Boolean> {
        l() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (org.apache.commons.lang.b.d(bool)) {
                AbstractThingRepository.this.syncChildDeviceInfoAndComponentListByLocal();
                AbstractThingRepository.this.getDeviceFeatureForHomeIfNeeded();
            }
        }
    }

    class m implements df0.g<Throwable> {
        m() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.f("FFS", "set time fail");
        }
    }

    class n implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceTimeParams f67482a;

        n(DeviceTimeParams deviceTimeParams) {
            this.f67482a = deviceTimeParams;
        }

        @Override // df0.a
        public void run() throws Exception {
            LocalIoTBaseDevice localIoTDevice;
            qb0.a.f("FFS", "set time success");
            ALIoTDevice ioTDevice = ((ThingContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) AbstractThingRepository.this).mThingContext).getIoTDevice();
            if (!(ioTDevice instanceof ALIoTDevice) || (localIoTDevice = ioTDevice.getLocalIoTDevice()) == null) {
                return;
            }
            localIoTDevice.setRegion(this.f67482a.getRegion());
            localIoTDevice.setTimeDiff(this.f67482a.getTimeDiff());
        }
    }

    class o implements df0.g<Throwable> {
        o() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.f("FFS", "set time fail");
        }
    }

    class p implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceTimeParams f67485a;

        p(DeviceTimeParams deviceTimeParams) {
            this.f67485a = deviceTimeParams;
        }

        @Override // df0.a
        public void run() throws Exception {
            LocalIoTBaseDevice localIoTDevice;
            qb0.a.f("FFS", "set time success");
            ALIoTDevice ioTDevice = ((ThingContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) AbstractThingRepository.this).mThingContext).getIoTDevice();
            if (!(ioTDevice instanceof ALIoTDevice) || (localIoTDevice = ioTDevice.getLocalIoTDevice()) == null) {
                return;
            }
            localIoTDevice.setRegion(this.f67485a.getRegion());
            localIoTDevice.setTimeDiff(this.f67485a.getTimeDiff());
        }
    }

    public AbstractThingRepository(ThingContext thingContext, Class<? extends LocalIoTBaseDevice> cls, Class<? extends DeviceRunningInfoResult> cls2) {
        super(thingContext);
        this.mNextEventLiveData = new MutableLiveData<>();
        this.mDeviceUsageLiveData = new MutableLiveData<>();
        this.mFirmwareLatestInfoData = new MutableLiveData<>();
        this.mDeviceTimeInfoLiveData = new MutableLiveData<>();
        this.mAutoUpdateInfoData = new MutableLiveData<>();
        this.mHomeKitSetupInfoData = new MutableLiveData<>();
        this.mMatterSetupInfoData = new MutableLiveData<>();
        this.mSP = r10.d.H0();
        this.mIsGettingDeviceInfo = false;
        this.mIsGettingDeviceRunningInfo = false;
        this.mGetDeviceInfoSubject = PublishSubject.x1();
        this.mGetDeviceRunningInfoSubject = PublishSubject.x1();
        this.mDeviceClass = cls;
        this.mRunningInfoClass = cls2;
        String strC = w10.c.C(thingContext.getDeviceIdMD5());
        String strB = w10.c.B(thingContext.getDeviceIdMD5());
        if (!TextUtils.isEmpty(strC) && !TextUtils.isEmpty(strB)) {
            this.mMatterSetupInfoData.postValue(new ThirdPartSetupInfo(strB, strC));
        }
        String strW = w10.c.w(thingContext.getDeviceIdMD5());
        String strV = w10.c.v(thingContext.getDeviceIdMD5());
        if (TextUtils.isEmpty(strW) || TextUtils.isEmpty(strV)) {
            return;
        }
        this.mHomeKitSetupInfoData.postValue(new ThirdPartSetupInfo(strV, strW));
    }

    private List<ComponentBean> buildComponentList(List<ThingComponent> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<ThingComponent> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new ComponentBean(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<BaseALIoTDevice> combineChildDeviceList(List<IoTSubDevice> list, List<ChildComponentBean> list2) {
        HashMap map = new HashMap();
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        for (IoTSubDevice ioTSubDevice : list) {
            map.put(ioTSubDevice.getDeviceId(), new ALIoTDevice(ioTSubDevice));
        }
        if (list2 != null) {
            for (ChildComponentBean childComponentBean : list2) {
                BaseALIoTDevice baseALIoTDevice = (BaseALIoTDevice) map.get(childComponentBean.getDeviceId());
                if ((baseALIoTDevice instanceof ALIoTDevice) && baseALIoTDevice.getLocalIoTDevice() != null) {
                    ((ALIoTDevice) baseALIoTDevice).getLocalIoTDevice().setComponents(childComponentBean.getComponentList());
                }
            }
        }
        return new ArrayList(map.values());
    }

    @SuppressLint({"CheckResult"})
    private void doGetDeviceInfo() {
        ze0.q.h0(1).R0(jf0.a.e()).N(new df0.n() { // from class: com.tplink.libtapoiotapi.repository.parent.h1
            @Override // df0.n
            public final boolean test(Object obj) {
                return this.f67706a.lambda$doGetDeviceInfo$2((Integer) obj);
            }
        }).P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.i1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67720a.lambda$doGetDeviceInfo$3((Integer) obj);
            }
        }).o0(jf0.a.e()).N0(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.j1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67731a.lambda$doGetDeviceInfo$4((LocalIoTBaseDevice) obj);
            }
        }, new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.k1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67740a.lambda$doGetDeviceInfo$5((Throwable) obj);
            }
        });
    }

    @SuppressLint({"CheckResult"})
    private void doGetDeviceRunningInfo() {
        ze0.q.h0(1).R0(jf0.a.e()).N(new df0.n() { // from class: com.tplink.libtapoiotapi.repository.parent.p0
            @Override // df0.n
            public final boolean test(Object obj) {
                return this.f67813a.lambda$doGetDeviceRunningInfo$8((Integer) obj);
            }
        }).P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.q0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67829a.lambda$doGetDeviceRunningInfo$9((Integer) obj);
            }
        }).o0(jf0.a.e()).N0(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.r0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67840a.lambda$doGetDeviceRunningInfo$10((DeviceRunningInfoResult) obj);
            }
        }, new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.t0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67862a.lambda$doGetDeviceRunningInfo$11((Throwable) obj);
            }
        });
    }

    private ze0.q<? extends DeviceRunningInfoResult> getDeviceRunningInfoWithLoadSubDevice() {
        return getDeviceRunningInfo(this.mRunningInfoClass, false, true);
    }

    private ze0.q<FirmwareDownloadState> getFirmwareDownloadStateByCloud() {
        return this.mThingCloudRepository.X(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName());
    }

    private ze0.q<List<com.google.gson.h>> getPresetsFromLocalByPage(final RulePageParams rulePageParams) {
        final ArrayList arrayList = new ArrayList();
        return postRequest("get_preset_rules", rulePageParams, PresetRuleResult.class).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.s0
            @Override // df0.l
            public final Object apply(Object obj) {
                return AbstractThingRepository.lambda$getPresetsFromLocalByPage$18(arrayList, rulePageParams, (PresetRuleResult) obj);
            }
        }).B0(new df0.n() { // from class: com.tplink.libtapoiotapi.repository.parent.d1
            @Override // df0.n
            public final boolean test(Object obj) {
                return AbstractThingRepository.lambda$getPresetsFromLocalByPage$19((Throwable) obj);
            }
        });
    }

    private ze0.q<com.google.gson.h> getPresetsUnderV3() {
        return postRequest("get_preset_rules", com.google.gson.h.class).i0(new i()).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.y1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67929a.lambda$getPresetsUnderV3$17((Throwable) obj);
            }
        });
    }

    private ze0.q<com.google.gson.h> getPresetsV3() {
        return getPresetsFromLocalByPage(new RulePageParams(0)).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.u0
            @Override // df0.l
            public final Object apply(Object obj) {
                return AbstractThingRepository.lambda$getPresetsV3$15((List) obj);
            }
        }).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.v0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67889a.lambda$getPresetsV3$16((Throwable) obj);
            }
        });
    }

    private boolean isChildDevice(ALIoTDevice aLIoTDevice) {
        if (aLIoTDevice != null) {
            return aLIoTDevice.isTapoSwitchChildDevice() || aLIoTDevice.isTapoPowerStripChildDevice();
        }
        return false;
    }

    private boolean isLangDifferent() {
        String lang = ((ThingContext) this.mThingContext).getLang();
        return lang == null || !lang.equals(g80.t.e(Locale.getDefault()));
    }

    private <T extends DeviceInfoParams> boolean isMatchThingModel(T t11) {
        ThingModel thingModel = ((ThingContext) this.mThingContext).getThingModel();
        return thingModel == null || t11.isMatchThingModel(thingModel);
    }

    private boolean isPresetComponentV3() {
        return ((((ThingContext) this.mThingContext).getIoTDevice() == null || ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice() == null) ? 1 : ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice().getComponentVersion(EnumIoTComponent.PRESET)) == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t lambda$checkFirmwareDownloadState$50(ThingServiceExecResult thingServiceExecResult) throws Exception {
        FirmwareDownloadState firmwareDownloadState;
        if (thingServiceExecResult.getData() != null) {
            try {
                firmwareDownloadState = (FirmwareDownloadState) xc0.b.c(thingServiceExecResult.getData().f().s("result"), FirmwareDownloadState.class);
            } catch (Exception unused) {
                firmwareDownloadState = null;
            }
        } else {
            firmwareDownloadState = null;
        }
        if (firmwareDownloadState == null) {
            return getFirmwareDownloadStateByCloud();
        }
        qb0.a.q("Firmware", "Exec getFwDownloadState service result: " + xc0.b.g(firmwareDownloadState));
        return ze0.q.h0(firmwareDownloadState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t lambda$checkFirmwareDownloadState$51(Throwable th2) throws Exception {
        return getFirmwareDownloadStateByCloud();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t lambda$checkFirmwareDownloadState$52(Throwable th2) throws Exception {
        if (!tryRemote(th2)) {
            return ze0.q.L(th2);
        }
        if (((ThingContext) this.mThingContext).getThingModel().getThingService("getFwDownloadState") != null) {
            return this.mThingCloudRepository.M(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), ((ThingContext) this.mThingContext).getThingGatewayUrlV2(), new ThingServiceParams("getFwDownloadState")).P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.f2
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f67677a.lambda$checkFirmwareDownloadState$50((ThingServiceExecResult) obj);
                }
            }).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.g2
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f67691a.lambda$checkFirmwareDownloadState$51((Throwable) obj);
                }
            });
        }
        return getFirmwareDownloadStateByCloud();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$doGetDeviceInfo$2(Integer num) throws Exception {
        return !this.mIsGettingDeviceInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t lambda$doGetDeviceInfo$3(Integer num) throws Exception {
        this.mIsGettingDeviceInfo = true;
        return getDeviceInfo(this.mDeviceClass).f(LocalIoTBaseDevice.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doGetDeviceInfo$4(LocalIoTBaseDevice localIoTBaseDevice) throws Exception {
        this.mIsGettingDeviceInfo = false;
        this.mGetDeviceInfoSubject.onNext(new IoTDataWrapper<>(localIoTBaseDevice));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doGetDeviceInfo$5(Throwable th2) throws Exception {
        this.mIsGettingDeviceInfo = false;
        this.mGetDeviceInfoSubject.onNext(new IoTDataWrapper<>(th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doGetDeviceRunningInfo$10(DeviceRunningInfoResult deviceRunningInfoResult) throws Exception {
        this.mIsGettingDeviceRunningInfo = false;
        this.mGetDeviceRunningInfoSubject.onNext(new IoTDataWrapper<>(deviceRunningInfoResult));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doGetDeviceRunningInfo$11(Throwable th2) throws Exception {
        this.mIsGettingDeviceRunningInfo = false;
        this.mGetDeviceRunningInfoSubject.onNext(new IoTDataWrapper<>(th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$doGetDeviceRunningInfo$8(Integer num) throws Exception {
        return !this.mIsGettingDeviceRunningInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t lambda$doGetDeviceRunningInfo$9(Integer num) throws Exception {
        this.mIsGettingDeviceRunningInfo = true;
        return getDeviceRunningInfoWithLoadSubDevice().f(DeviceRunningInfoResult.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getAllChildComponentList$77(List list, RulePageParams rulePageParams, ChildComponentListBean childComponentListBean) throws Exception {
        if (childComponentListBean == null) {
            throw new IoTException(-1, "ChildDeviceListBean is null");
        }
        int sum = childComponentListBean.getSum();
        if (sum == 0) {
            return childComponentListBean.getChildComponentList() != null ? childComponentListBean.getChildComponentList() : new ArrayList();
        }
        if (list.size() >= sum) {
            return list;
        }
        List<ChildComponentBean> childComponentList = childComponentListBean.getChildComponentList();
        if (childComponentList != null && !childComponentList.isEmpty()) {
            list.addAll(childComponentListBean.getChildComponentList());
        }
        if (list.size() >= sum) {
            return list;
        }
        rulePageParams.setStartIndex(list.size());
        throw new CloudException(-2, CLOUD_ERROR_MSG_RETRY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getAllChildComponentList$78(Throwable th2) throws Exception {
        if (!(th2 instanceof CloudException)) {
            return false;
        }
        CloudException cloudException = (CloudException) th2;
        return cloudException.getErrCode() == -2 && CLOUD_ERROR_MSG_RETRY.equals(cloudException.getMsg());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getAllChildDeviceList$75(List list, RulePageParams rulePageParams, ChildDeviceListBean childDeviceListBean) throws Exception {
        if (childDeviceListBean == null) {
            throw new IoTException(-1, "ChildDeviceListBean is null");
        }
        int sum = childDeviceListBean.getSum();
        if (sum == 0) {
            return childDeviceListBean.getChildDeviceList() != null ? childDeviceListBean.getChildDeviceList() : new ArrayList();
        }
        if (list.size() >= sum) {
            return list;
        }
        List<IoTSubDevice> childDeviceList = childDeviceListBean.getChildDeviceList();
        if (childDeviceList != null && !childDeviceList.isEmpty()) {
            list.addAll(childDeviceListBean.getChildDeviceList());
        }
        if (list.size() >= sum) {
            return list;
        }
        rulePageParams.setStartIndex(list.size());
        throw new CloudException(-2, CLOUD_ERROR_MSG_RETRY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getAllChildDeviceList$76(Throwable th2) throws Exception {
        if (!(th2 instanceof CloudException)) {
            return false;
        }
        CloudException cloudException = (CloudException) th2;
        return cloudException.getErrCode() == -2 && CLOUD_ERROR_MSG_RETRY.equals(cloudException.getMsg());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t lambda$getComponentNegotiation$47(Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.o0(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName()) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getComponentNegotiation$48(ThingComponentResult thingComponentResult) throws Exception {
        return buildComponentList(thingComponentResult.getComponentList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getDeviceInfo$20(LocalIoTBaseDevice localIoTBaseDevice) throws Exception {
        ((ThingContext) this.mThingContext).setDataFromThing(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t lambda$getDeviceInfo$21(Class cls, Throwable th2) throws Exception {
        return tryRemote(th2) ? getThingInfo(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), cls) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getDeviceInfo$22(LocalIoTBaseDevice localIoTBaseDevice) throws Exception {
        this.mDeviceInfoLiveData.postValue(localIoTBaseDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getDeviceRunningInfo$23(DeviceRunningInfoResult deviceRunningInfoResult) throws Exception {
        ((ThingContext) this.mThingContext).setDataFromThing(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t lambda$getDeviceRunningInfo$24(Class cls, boolean z11, Throwable th2) throws Exception {
        return tryRemote(th2) ? getThingRunningInfo(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), cls, z11) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getDeviceRunningInfo$25(boolean z11, DeviceRunningInfoResult deviceRunningInfoResult) throws Exception {
        ((ThingContext) this.mThingContext).getIoTDevice().updateIoTDeviceStateOnline();
        LocalIoTBaseDevice localIoTDevice = ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice();
        if (localIoTDevice != null) {
            localIoTDevice.updateDeviceRunningInfo(deviceRunningInfoResult, ((ThingContext) this.mThingContext).isDataFromThing());
            this.mDeviceInfoLiveData.postValue(localIoTDevice);
        }
        this.mClientManager.b3();
        if (z11) {
            syncChildDeviceInfoAndComponentListByLocal();
        }
        qz.d.e("AbstractThingRepository#getDeviceRunningInfo", this.mThingContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getDeviceRunningInfo$26(Throwable th2) throws Exception {
        if (!IoTTransportException.isCancelException(th2)) {
            ((ThingContext) this.mThingContext).getIoTDevice().setDeviceState(EnumIoTDeviceState.OFFLINE);
            this.mClientManager.I3(((ThingContext) this.mThingContext).getDeviceIdMD5());
            this.mClientManager.b3();
        }
        qz.d.d("AbstractThingRepository#getDeviceRunningInfo", th2, this.mThingContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t lambda$getDeviceUsage$45(Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.G0(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName()) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getDeviceUsage$46(ThingUsage thingUsage) throws Exception {
        this.mDeviceUsageLiveData.postValue(thingUsage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t lambda$getFirmwareDownloadState$55(Throwable th2) throws Exception {
        return tryRemote(th2) ? getFirmwareDownloadStateByCloud() : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t lambda$getFirmwareLatestInfo$53(Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.u0(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName()) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getFirmwareLatestInfo$54(ThingFirmware thingFirmware) throws Exception {
        this.mFirmwareLatestInfoData.postValue(thingFirmware);
        this.mClientManager.t0(((ThingContext) this.mThingContext).getDeviceIdMD5(), thingFirmware);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e lambda$getHomeKitSetupCode$79(ThingServiceExecResult thingServiceExecResult) throws Exception {
        if (thingServiceExecResult.getData() != null) {
            try {
                ThirdPartSetupInfo thirdPartSetupInfo = (ThirdPartSetupInfo) ((HomekitServiceResponse) xc0.b.c(thingServiceExecResult.getData(), new g80.f(HomekitServiceResponse.class, new Class[]{ThirdPartSetupInfo.class}, null))).getResponse().getResult();
                this.mHomeKitSetupInfoData.postValue(thirdPartSetupInfo);
                saveSetupInfo(true, thirdPartSetupInfo);
            } catch (Exception unused) {
                this.mHomeKitSetupInfoData.postValue(null);
            }
        }
        return ze0.a.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.a lambda$getHomeKitSetupCode$80(Throwable th2) throws Exception {
        if (!tryRemote(th2)) {
            return ze0.a.e();
        }
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.o(StreamControlType.REQUEST, xc0.b.j(new HomekitServiceRequest("get_homekit_setup_info", null)));
        return this.mThingCloudRepository.M(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), ((ThingContext) this.mThingContext).getThingGatewayUrlV2(), new ThingServiceParams("homekit", jVar)).T(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.o
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67801a.lambda$getHomeKitSetupCode$79((ThingServiceExecResult) obj);
            }
        }).m(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e lambda$getMatterSetupCode$81(ThingServiceExecResult thingServiceExecResult) throws Exception {
        if (thingServiceExecResult.getData() != null) {
            try {
                ThirdPartSetupInfo thirdPartSetupInfo = (ThirdPartSetupInfo) ((MatterServiceResponse) xc0.b.c(thingServiceExecResult.getData(), new g80.f(MatterServiceResponse.class, new Class[]{ThirdPartSetupInfo.class}, null))).getResponse().getResult();
                this.mMatterSetupInfoData.postValue(thirdPartSetupInfo);
                saveSetupInfo(false, thirdPartSetupInfo);
            } catch (Exception unused) {
                this.mMatterSetupInfoData.postValue(null);
            }
        }
        return ze0.a.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.a lambda$getMatterSetupCode$82(Throwable th2) throws Exception {
        if (!tryRemote(th2)) {
            return ze0.a.e();
        }
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.o(StreamControlType.REQUEST, xc0.b.j(new MatterServiceRequest("get_matter_setup_info", null)));
        return this.mThingCloudRepository.M(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), ((ThingContext) this.mThingContext).getThingGatewayUrlV2(), new ThingServiceParams("matter", jVar)).T(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.p
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67812a.lambda$getMatterSetupCode$81((ThingServiceExecResult) obj);
            }
        }).m(new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t lambda$getNextEvent$35(Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.d0(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName()) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getNextEvent$36(NextEvent nextEvent) throws Exception {
        this.mNextEventLiveData.postValue(nextEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getNextEvent$37(Throwable th2) throws Exception {
        this.mNextEventLiveData.postValue(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getPresetsFromLocalByPage$18(List list, RulePageParams rulePageParams, PresetRuleResult presetRuleResult) throws Exception {
        if (presetRuleResult == null) {
            throw new IoTException(-1, "");
        }
        int sum = presetRuleResult.getSum();
        if (sum == 0) {
            return new ArrayList();
        }
        if (list.size() >= sum) {
            return list;
        }
        List<com.google.gson.h> states = presetRuleResult.getStates();
        if (states != null && !states.isEmpty()) {
            list.addAll(states);
        }
        if (list.size() >= sum) {
            return list;
        }
        rulePageParams.setStartIndex(list.size());
        throw new CloudException(-2, CLOUD_ERROR_MSG_RETRY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getPresetsFromLocalByPage$19(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            CloudException cloudException = (CloudException) th2;
            if (-2 == cloudException.getErrCode() && CLOUD_ERROR_MSG_RETRY.equals(cloudException.getMsg())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t lambda$getPresetsUnderV3$17(Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.z0(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName()) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.gson.h lambda$getPresetsV3$15(List list) throws Exception {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LightStateBean lightStateBean = (LightStateBean) xc0.b.c((com.google.gson.h) it.next(), LightStateBean.class);
            if (lightStateBean != null) {
                arrayList.add(lightStateBean);
            }
        }
        BrightnessPresetsBean.PresetBean presetBean = new BrightnessPresetsBean.PresetBean();
        presetBean.setStates(arrayList);
        BrightnessPresetsBean brightnessPresetsBean = new BrightnessPresetsBean();
        brightnessPresetsBean.setSet(true);
        brightnessPresetsBean.setPresets(presetBean);
        return xc0.b.j(brightnessPresetsBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t lambda$getPresetsV3$16(Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.z0(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName()) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t lambda$getThingAutoUpdateInfo$68(Throwable th2) throws Exception {
        return tryRemote(th2) ? getThingFeature(EnumFeatureType.AUTO_UPDATE_MODE.getName()) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AutoUpdateBean lambda$getThingAutoUpdateInfo$69(com.google.gson.h hVar) throws Exception {
        return (AutoUpdateBean) xc0.b.a(hVar, AutoUpdateBean.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getThingAutoUpdateInfo$70(AutoUpdateBean autoUpdateBean) throws Exception {
        this.mAutoUpdateInfoData.postValue(autoUpdateBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$loginDevice$44(IoTResult ioTResult) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$multiplexingDeviceInfo$0(io.reactivex.disposables.b bVar) throws Exception {
        doGetDeviceInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t lambda$multiplexingDeviceInfo$1(IoTDataWrapper ioTDataWrapper) throws Exception {
        return ioTDataWrapper.getData() == null ? ze0.q.L(ioTDataWrapper.getThrowable()) : ze0.q.h0((LocalIoTBaseDevice) ioTDataWrapper.getData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$multiplexingDeviceRunningInfo$6(io.reactivex.disposables.b bVar) throws Exception {
        doGetDeviceRunningInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t lambda$multiplexingDeviceRunningInfo$7(IoTDataWrapper ioTDataWrapper) throws Exception {
        return ioTDataWrapper.getData() == null ? ze0.q.L(ioTDataWrapper.getThrowable()) : ze0.q.h0((DeviceRunningInfoResult) ioTDataWrapper.getData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$refreshChildDeviceList$72(List list) throws Exception {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new ALIoTDevice((IoTSubDevice) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$refreshComponentInfoAndDeviceInfo$60(DeviceRunningInfoResult deviceRunningInfoResult) throws Exception {
        updateComponentNegotiation(deviceRunningInfoResult);
        getDeviceFeatureForHomeIfNeeded();
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refreshComponentInfoAndDeviceInfo$61(Boolean bool) throws Exception {
        this.mClientManager.b3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t lambda$refreshComponentInfoAndDeviceInfo$62(Boolean bool) throws Exception {
        return bool.booleanValue() ? multiplexingDeviceRunningInfo().i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.a0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67605a.lambda$refreshComponentInfoAndDeviceInfo$60((DeviceRunningInfoResult) obj);
            }
        }) : syncComponentInfoAndDeviceInfo().G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.b0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67616a.lambda$refreshComponentInfoAndDeviceInfo$61((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$refreshDeviceInfo$65(DeviceRunningInfoResult deviceRunningInfoResult) throws Exception {
        updateComponentNegotiation(deviceRunningInfoResult);
        getDeviceFeatureForHomeIfNeeded();
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t lambda$refreshDeviceInfo$66(Boolean bool) throws Exception {
        return bool.booleanValue() ? (isThingCloudSupported() && !getIoTClient().s() && isMQTTConnectedAndThingTopicSubscribed()) ? ze0.q.h0(Boolean.TRUE) : multiplexingDeviceRunningInfo().i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.o1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67803a.lambda$refreshDeviceInfo$65((DeviceRunningInfoResult) obj);
            }
        }) : ze0.q.h0(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e lambda$resetDevice$43(Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.j1(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName()) : ze0.a.p(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setAvatar$40() throws Exception {
        this.mNicknameAvatarIsSetting.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setAvatar$41() throws Exception {
        this.mNicknameAvatarIsSetting.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e lambda$setDeviceInfo$28(DeviceInfoParams deviceInfoParams, Throwable th2) throws Exception {
        return tryRemote(th2) ? updateThingSetting(deviceInfoParams.toThingSetting()) : ze0.a.p(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDeviceInfo$29(DeviceInfoParams deviceInfoParams, io.reactivex.disposables.b bVar) throws Exception {
        postDeviceInfoData(deviceInfoParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDeviceInfoRemotely$27(DeviceInfoParams deviceInfoParams, io.reactivex.disposables.b bVar) throws Exception {
        postDeviceInfoData(deviceInfoParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e lambda$setDeviceShadow$30(DeviceInfoParams deviceInfoParams, Throwable th2) throws Exception {
        return (tryRemote(th2) && isMatchThingModel(deviceInfoParams)) ? this.mThingShadowQueue.B(buildThingShadowUpdateParams(deviceInfoParams)) : ze0.a.p(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDeviceShadow$31(boolean z11, DeviceInfoParams deviceInfoParams, io.reactivex.disposables.b bVar) throws Exception {
        if (z11) {
            postDeviceInfoData(deviceInfoParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDeviceShadow$32(boolean z11, Throwable th2) throws Exception {
        if (z11) {
            rollbackDeviceInfoData(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDeviceShadowRemotely$33(boolean z11, DeviceInfoParams deviceInfoParams, io.reactivex.disposables.b bVar) throws Exception {
        if (z11) {
            postDeviceInfoData(deviceInfoParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDeviceShadowRemotely$34(boolean z11, Throwable th2) throws Exception {
        if (z11) {
            rollbackDeviceInfoData(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e lambda$setDeviceTime$63(DeviceTimeParams deviceTimeParams, Throwable th2) throws Exception {
        if (!tryRemote(th2)) {
            return ze0.a.p(th2);
        }
        ThingSetting thingSetting = new ThingSetting();
        thingSetting.setRegion(deviceTimeParams.getRegion());
        thingSetting.setTimeDiff(Integer.valueOf(deviceTimeParams.getTimeDiff()));
        return this.mThingCloudRepository.v1(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), thingSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e lambda$setDeviceTime$64(DeviceTimeParams deviceTimeParams, Throwable th2) throws Exception {
        if (!tryRemote(th2)) {
            return ze0.a.p(th2);
        }
        ThingSetting thingSetting = new ThingSetting();
        thingSetting.setRegion(deviceTimeParams.getRegion());
        thingSetting.setTimeDiff(Integer.valueOf(deviceTimeParams.getTimeDiff()));
        return this.mThingCloudRepository.v1(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), thingSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setGeographicLocation$42() throws Exception {
        LocalIoTBaseDevice value = this.mDeviceInfoLiveData.getValue();
        if (value != null) {
            value.setHasSetLocationInfo(true);
            this.mDeviceInfoLiveData.postValue(value);
            this.mClientManager.b3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setNickname$38() throws Exception {
        this.mNicknameAvatarIsSetting.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setNickname$39() throws Exception {
        this.mNicknameAvatarIsSetting.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e lambda$setQsDeviceInfo$67(QuickSetupDeviceInfoBean quickSetupDeviceInfoBean, Throwable th2) throws Exception {
        if (!tryRemote(th2)) {
            return ze0.a.p(th2);
        }
        ThingSetting thingSetting = new ThingSetting();
        thingSetting.setNickname(quickSetupDeviceInfoBean.getNickname());
        thingSetting.setAvatarUrl(quickSetupDeviceInfoBean.getAvatar());
        return this.mThingCloudRepository.v1(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), thingSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setThingAutoUpdateInfo$71(AutoUpdateBean autoUpdateBean) throws Exception {
        this.mAutoUpdateInfoData.postValue(autoUpdateBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$syncChildDeviceInfoAndComponentListByLocal$73(List list) throws Exception {
        this.mClientManager.V3(((ThingContext) this.mThingContext).getDeviceIdMD5(), list, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$syncChildDeviceInfoAndComponentListByLocal$74(Throwable th2) throws Exception {
        this.mClientManager.V3(((ThingContext) this.mThingContext).getDeviceIdMD5(), null, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$syncComponentInfoAndDeviceInfo$56(LocalIoTBaseDevice localIoTBaseDevice, List list) throws Exception {
        localIoTBaseDevice.setComponents(list);
        if (((ThingContext) this.mThingContext).getIoTDevice() != null) {
            ((ThingContext) this.mThingContext).getIoTDevice().updateLocalIoTDevice(localIoTBaseDevice);
        }
        updateLatestIoTDeviceCache(localIoTBaseDevice.getFwVer(), list);
        if (((ThingContext) this.mThingContext).isOwner() && localIoTBaseDevice.getRegion() != null && TextUtils.isEmpty(localIoTBaseDevice.getRegion())) {
            setDeviceTime().C();
        }
        qz.d.e("AbstractThingRepository#syncComponentInfoAndDeviceInfo", this.mThingContext);
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$syncComponentInfoAndDeviceInfo$57(Throwable th2) throws Exception {
        return th2 instanceof IoTTransportException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$syncComponentInfoAndDeviceInfo$58(Boolean bool) throws Exception {
        if (((ThingContext) this.mThingContext).isOwner()) {
            syncDeviceEnvAndAccount(((ThingContext) this.mThingContext).getAccountContext().e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$syncComponentInfoAndDeviceInfo$59(Throwable th2) throws Exception {
        if (((ThingContext) this.mThingContext).getIoTDevice() != null) {
            ((ThingContext) this.mThingContext).getIoTDevice().setDeviceState(EnumIoTDeviceState.OFFLINE);
            this.mClientManager.I3(((ThingContext) this.mThingContext).getDeviceIdMD5());
        }
        qz.d.d("AbstractThingRepository#syncComponentInfoAndDeviceInfo", th2, this.mThingContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e lambda$syncDeviceEnv$14(Throwable th2) throws Exception {
        if (!tryRemote(th2)) {
            return ze0.a.p(th2);
        }
        ThingSetting thingSetting = new ThingSetting();
        thingSetting.setLang(g80.t.e(Locale.getDefault()));
        return updateThingSetting(thingSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateComponentNegotiation$12(List list) throws Exception {
        LocalIoTBaseDevice localIoTDevice = ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice();
        if (localIoTDevice != null) {
            localIoTDevice.setComponents(list);
            updateLatestIoTDeviceCache(((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice().getFwVer(), list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateComponentNegotiationAfterUpdated$13(List list) throws Exception {
        LocalIoTBaseDevice localIoTDevice = ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice();
        if (localIoTDevice != null) {
            localIoTDevice.setComponents(list);
            updateLatestIoTDeviceCache(((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice().getFwVer(), list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e lambda$upgradeThingFirmware$49(Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.y1(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName()) : ze0.a.p(th2);
    }

    private ze0.q<LocalIoTBaseDevice> multiplexingDeviceInfo() {
        return this.mGetDeviceInfoSubject.W0(1L).H(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.z0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67939a.lambda$multiplexingDeviceInfo$0((io.reactivex.disposables.b) obj);
            }
        }).o0(jf0.a.c()).P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.a1
            @Override // df0.l
            public final Object apply(Object obj) {
                return AbstractThingRepository.lambda$multiplexingDeviceInfo$1((IoTDataWrapper) obj);
            }
        });
    }

    private ze0.q<DeviceRunningInfoResult> multiplexingDeviceRunningInfo() {
        return this.mGetDeviceRunningInfoSubject.W0(1L).H(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.k0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67739a.lambda$multiplexingDeviceRunningInfo$6((io.reactivex.disposables.b) obj);
            }
        }).o0(jf0.a.c()).P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.l0
            @Override // df0.l
            public final Object apply(Object obj) {
                return AbstractThingRepository.lambda$multiplexingDeviceRunningInfo$7((IoTDataWrapper) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveSetupInfo(boolean z11, ThirdPartSetupInfo thirdPartSetupInfo) {
        if (thirdPartSetupInfo == null) {
            return;
        }
        if (z11) {
            w10.c.N0(((ThingContext) this.mThingContext).getDeviceIdMD5(), thirdPartSetupInfo.getSetupCode());
            w10.c.O0(((ThingContext) this.mThingContext).getDeviceIdMD5(), thirdPartSetupInfo.getSetupPayload());
        } else {
            w10.c.W0(((ThingContext) this.mThingContext).getDeviceIdMD5(), thirdPartSetupInfo.getSetupCode());
            w10.c.X0(((ThingContext) this.mThingContext).getDeviceIdMD5(), thirdPartSetupInfo.getSetupPayload());
        }
    }

    private ze0.a setDeviceTime() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        TimeZone timeZone = TimeZone.getDefault();
        final DeviceTimeParams deviceTimeParams = new DeviceTimeParams(jCurrentTimeMillis, (timeZone.getRawOffset() / 1000) / 60, timeZone.getID());
        return postRequest("set_device_time", deviceTimeParams, Boolean.class).b0().x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.d0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67644a.lambda$setDeviceTime$63(deviceTimeParams, (Throwable) obj);
            }
        }).l(new n(deviceTimeParams)).m(new m());
    }

    private ze0.a setQsExtraDeviceInfoLocally(QuickSetupDeviceInfoBean quickSetupDeviceInfoBean) {
        return postRequest("set_qs_extra_info", quickSetupDeviceInfoBean, Boolean.class).b0();
    }

    private void syncDeviceEnvAndAccount(TCAccountBean tCAccountBean) {
        ArrayList arrayList = new ArrayList();
        if (isLangDifferent()) {
            arrayList.add(syncDeviceEnv());
        }
        if (!isThingCloudSupported()) {
            arrayList.add(syncDeviceAccount(tCAccountBean.getCloudUserName(), tCAccountBean.getPassword()));
        }
        ze0.a.t((ze0.e[]) arrayList.toArray(new ze0.e[0])).G(jf0.a.c()).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public void updateComponentNegotiation(DeviceRunningInfoResult deviceRunningInfoResult) {
        if (deviceRunningInfoResult == null || TextUtils.isEmpty(deviceRunningInfoResult.getFwVer())) {
            return;
        }
        String strM0 = this.mSP.m0(((ThingContext) this.mThingContext).getDeviceIdMD5());
        IoTDeviceFeatureCache ioTDeviceFeatureCache = strM0 != null ? (IoTDeviceFeatureCache) xc0.b.b(strM0, IoTDeviceFeatureCache.class) : null;
        if (ioTDeviceFeatureCache == null || !deviceRunningInfoResult.getFwVer().equals(ioTDeviceFeatureCache.getFirmwareVersion())) {
            getComponentNegotiation().R0(jf0.a.c()).M0(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.b
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f67615a.lambda$updateComponentNegotiation$12((List) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public void updateComponentNegotiationAfterUpdated(DeviceRunningInfoResult deviceRunningInfoResult) {
        if (deviceRunningInfoResult == null || TextUtils.isEmpty(deviceRunningInfoResult.getFwVer())) {
            return;
        }
        getComponentNegotiation().R0(jf0.a.c()).M0(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.d
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67643a.lambda$updateComponentNegotiationAfterUpdated$13((List) obj);
            }
        });
    }

    private void updateLatestIoTDeviceCache(String str, List<ComponentBean> list) {
        this.mSP.P1(((ThingContext) this.mThingContext).getDeviceIdMD5(), xc0.b.i(new IoTDeviceFeatureCache(str, list)));
    }

    public ze0.q<FirmwareDownloadState> checkFirmwareDownloadState() {
        return (((ThingContext) this.mThingContext).getIoTDevice() == null || !((ThingContext) this.mThingContext).getIoTDevice().isUserRoleTypeDevice()) ? postRequest("get_fw_download_state", FirmwareDownloadState.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67628a.lambda$checkFirmwareDownloadState$52((Throwable) obj);
            }
        }) : ze0.q.h0(new FirmwareDownloadState());
    }

    public ze0.a closeDeviceBLE() {
        return postRequest("close_device_ble", Boolean.class).b0();
    }

    protected ze0.q<List<ChildComponentBean>> getAllChildComponentList() {
        final RulePageParams rulePageParams = new RulePageParams(0);
        final ArrayList arrayList = new ArrayList();
        return postRequest("get_child_device_component_list", rulePageParams, ChildComponentListBean.class).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.v
            @Override // df0.l
            public final Object apply(Object obj) {
                return AbstractThingRepository.lambda$getAllChildComponentList$77(arrayList, rulePageParams, (ChildComponentListBean) obj);
            }
        }).B0(new df0.n() { // from class: com.tplink.libtapoiotapi.repository.parent.x
            @Override // df0.n
            public final boolean test(Object obj) {
                return AbstractThingRepository.lambda$getAllChildComponentList$78((Throwable) obj);
            }
        });
    }

    public ze0.q<List<IoTSubDevice>> getAllChildDeviceList() {
        final RulePageParams rulePageParams = new RulePageParams(0);
        final ArrayList arrayList = new ArrayList();
        return postRequest("get_child_device_list", rulePageParams, ChildDeviceListBean.class).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.q1
            @Override // df0.l
            public final Object apply(Object obj) {
                return AbstractThingRepository.lambda$getAllChildDeviceList$75(arrayList, rulePageParams, (ChildDeviceListBean) obj);
            }
        }).B0(new df0.n() { // from class: com.tplink.libtapoiotapi.repository.parent.r1
            @Override // df0.n
            public final boolean test(Object obj) {
                return AbstractThingRepository.lambda$getAllChildDeviceList$76((Throwable) obj);
            }
        });
    }

    public LiveData<AutoUpdateBean> getAutoUpdateInfoLiveData() {
        return this.mAutoUpdateInfoData;
    }

    public ze0.q<ChildDeviceListBean> getChildDeviceListByPage(RulePageParams rulePageParams) {
        return postRequest("get_child_device_list", rulePageParams, ChildDeviceListBean.class);
    }

    public ze0.q<List<ComponentBean>> getComponentNegotiation() {
        return postRequest("component_nego", ThingComponentResult.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.w1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67902a.lambda$getComponentNegotiation$47((Throwable) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.x1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67914a.lambda$getComponentNegotiation$48((ThingComponentResult) obj);
            }
        });
    }

    protected <T extends LocalIoTBaseDevice> ze0.q<T> getDeviceInfo(final Class<T> cls) {
        return postRequest("get_device_info", cls).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.z1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67940a.lambda$getDeviceInfo$20((LocalIoTBaseDevice) obj);
            }
        }).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.h2
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67707a.lambda$getDeviceInfo$21(cls, (Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.i2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67721a.lambda$getDeviceInfo$22((LocalIoTBaseDevice) obj);
            }
        }).R0(jf0.a.c());
    }

    public LiveData<LocalIoTBaseDevice> getDeviceInfoLiveData() {
        if (((ThingContext) this.mThingContext).getIoTDevice() != null && ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice() != null) {
            this.mDeviceInfoLiveData.postValue(((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice());
        }
        return this.mDeviceInfoLiveData;
    }

    @SuppressLint({"CheckResult"})
    protected <T extends DeviceRunningInfoResult> ze0.q<T> getDeviceRunningInfo(final Class<T> cls, final boolean z11, final boolean z12) {
        return postRequest("get_device_running_info", cls).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.s1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67852a.lambda$getDeviceRunningInfo$23((DeviceRunningInfoResult) obj);
            }
        }).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.t1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67863a.lambda$getDeviceRunningInfo$24(cls, z11, (Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.u1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67876a.lambda$getDeviceRunningInfo$25(z12, (DeviceRunningInfoResult) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.v1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67890a.lambda$getDeviceRunningInfo$26((Throwable) obj);
            }
        });
    }

    public ze0.q<? extends DeviceRunningInfoResult> getDeviceRunningInfoAfterUpdated() {
        return this.mNicknameAvatarIsSetting.get() ? ze0.q.K() : getDeviceRunningInfo(this.mRunningInfoClass, false, false).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.n
            @Override // df0.g
            public final void accept(Object obj) {
                this.f67787a.updateComponentNegotiationAfterUpdated((DeviceRunningInfoResult) obj);
            }
        });
    }

    public ze0.q<DeviceRunningInfoResult> getDeviceRunningInfoMultiplexing() {
        return multiplexingDeviceRunningInfo();
    }

    public ze0.q<? extends DeviceRunningInfoResult> getDeviceRunningInfoWithRealTimeInfo() {
        return this.mNicknameAvatarIsSetting.get() ? ze0.q.K() : getDeviceRunningInfo(this.mRunningInfoClass, true, false).G(new o0(this));
    }

    public ze0.q<DeviceTimeInfo> getDeviceTime() {
        return postRequest("get_device_time", DeviceTimeInfo.class).G(new a());
    }

    public LiveData<DeviceTimeInfo> getDeviceTimeInfoLiveData() {
        return this.mDeviceTimeInfoLiveData;
    }

    public ze0.q<ThingUsage> getDeviceUsage() {
        return postRequest("get_device_usage", ThingUsage.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.b1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67617a.lambda$getDeviceUsage$45((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.c1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67631a.lambda$getDeviceUsage$46((ThingUsage) obj);
            }
        });
    }

    public LiveData<ThingUsage> getDeviceUsageLiveData() {
        return this.mDeviceUsageLiveData;
    }

    public ze0.q<FirmwareDownloadState> getFirmwareDownloadState() {
        return postRequest("get_fw_download_state", FirmwareDownloadState.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.c2
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67632a.lambda$getFirmwareDownloadState$55((Throwable) obj);
            }
        });
    }

    public ze0.q<ThingFirmware> getFirmwareLatestInfo() {
        T t11 = this.mThingContext;
        if (t11 == 0) {
            return ze0.q.h0(new ThingFirmware());
        }
        ALIoTDevice ioTDevice = ((ThingContext) t11).getIoTDevice();
        return (ioTDevice == null || ioTDevice.isUserRoleTypeDevice()) ? ze0.q.h0(new ThingFirmware()) : postRequest("get_latest_fw", ThingFirmware.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.a2
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67606a.lambda$getFirmwareLatestInfo$53((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.b2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67618a.lambda$getFirmwareLatestInfo$54((ThingFirmware) obj);
            }
        });
    }

    public LiveData<ThingFirmware> getFirmwareLatestInfoData() {
        return this.mFirmwareLatestInfoData;
    }

    public ze0.a getHomeKitSetupCode() {
        return postRequest("get_homekit_setup_info", ThirdPartSetupInfo.class).T(new e()).x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.d2
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67646a.lambda$getHomeKitSetupCode$80((Throwable) obj);
            }
        });
    }

    public LiveData<ThirdPartSetupInfo> getHomeKitSetupInfoData() {
        return this.mHomeKitSetupInfoData;
    }

    public ze0.a getMatterSetupCode() {
        return postRequest("get_matter_setup_info", ThirdPartSetupInfo.class).T(new g()).x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.k
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67738a.lambda$getMatterSetupCode$82((Throwable) obj);
            }
        });
    }

    public LiveData<ThirdPartSetupInfo> getMatterSetupInfoData() {
        return this.mMatterSetupInfoData;
    }

    public ze0.q<NextEvent> getNextEvent() {
        return postRequest("get_next_event", NextEvent.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.e1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67658a.lambda$getNextEvent$35((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.f1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67676a.lambda$getNextEvent$36((NextEvent) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.g1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67690a.lambda$getNextEvent$37((Throwable) obj);
            }
        });
    }

    public LiveData<NextEvent> getNextEventLiveData() {
        return this.mNextEventLiveData;
    }

    protected ze0.q<OnOffGraduallyBean> getOnOffGradually() {
        return postRequest("get_on_off_gradually_info", null, OnOffGraduallyBean.class).q0(new k());
    }

    protected ze0.q<com.google.gson.h> getPresets() {
        return isPresetComponentV3() ? getPresetsV3() : getPresetsUnderV3();
    }

    public ze0.q<AutoUpdateBean> getThingAutoUpdateInfo() {
        return postRequest("get_auto_update_info", com.google.gson.h.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.s
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67849a.lambda$getThingAutoUpdateInfo$68((Throwable) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.t
            @Override // df0.l
            public final Object apply(Object obj) {
                return AbstractThingRepository.lambda$getThingAutoUpdateInfo$69((com.google.gson.h) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.u
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67875a.lambda$getThingAutoUpdateInfo$70((AutoUpdateBean) obj);
            }
        });
    }

    public ze0.a hearBeat() {
        return postRequest("heart_beat", Boolean.class).b0();
    }

    public ze0.q<Boolean> loginDevice() {
        return getIoTClient().w("login_device_test", null, Object.class, com.tplink.libtapoiotnetwork.transport.klap.n.h(this.mThingContext) ? EnumIoTTransportType.KLAP : EnumIoTTransportType.HTTP).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.y0
            @Override // df0.l
            public final Object apply(Object obj) {
                return AbstractThingRepository.lambda$loginDevice$44((IoTResult) obj);
            }
        });
    }

    public void modifyFirmwareLatestInfo(boolean z11) {
        ThingFirmware value = this.mFirmwareLatestInfoData.getValue();
        if (value != null) {
            value.setNeedToUpgrade(z11);
        }
        this.mFirmwareLatestInfoData.postValue(value);
        this.mClientManager.t0(((ThingContext) this.mThingContext).getDeviceIdMD5(), value);
    }

    @Override // com.tplink.libtapoiotapi.repository.base.ThingBaseRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.IoTBaseRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b
    protected void onCleared() {
        super.onCleared();
    }

    protected <T extends DeviceInfoParams> void postDeviceInfoData(T t11) {
        LocalIoTBaseDevice value = (((ThingContext) this.mThingContext).getIoTDevice() == null || ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice() == null) ? this.mDeviceInfoLiveData.getValue() : ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice();
        if (value != null) {
            this.mCacheDeviceInfoParams = value.getDeviceInfoParams();
            value.updateDeviceInfoParam(t11);
            this.mDeviceInfoLiveData.postValue(value);
            this.mClientManager.b3();
        }
    }

    public <T, R> ze0.q<R> postRequestChild(String str, T t11, Class<R> cls, String str2) {
        return postRequest("control_child", new ChildRequestData(new IoTSubRequest("multipleRequest", new SubMultipleRequest(Arrays.asList(new IoTSubRequest(str, t11)))), str2), com.google.gson.h.class, null).k(q30.b.d(str, cls)).i0(new c<>(cls));
    }

    public ze0.q<List<BaseALIoTDevice>> refreshChildDeviceList() {
        return getAllChildDeviceList().R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.m
            @Override // df0.l
            public final Object apply(Object obj) {
                return AbstractThingRepository.lambda$refreshChildDeviceList$72((List) obj);
            }
        });
    }

    public ze0.q<Boolean> refreshComponentInfoAndDeviceInfo() {
        ThingDevice thingDevice;
        ThingInfo thingInfo;
        ALIoTDevice ioTDevice = ((ThingContext) this.mThingContext).getIoTDevice();
        if (ioTDevice == null || ioTDevice.getTDPDevice() != null || isChildDevice(ioTDevice) || (thingDevice = ioTDevice.getThingDevice()) == null || (thingInfo = thingDevice.getThingInfo()) == null || thingInfo.getStatus() != 0) {
            return ze0.q.h0(Boolean.valueOf(((ThingContext) this.mThingContext).getIoTDevice() != null && ((ThingContext) this.mThingContext).getIoTDevice().isOnline())).P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.r
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f67839a.lambda$refreshComponentInfoAndDeviceInfo$62((Boolean) obj);
                }
            }).t0(Boolean.FALSE);
        }
        ioTDevice.setDeviceState(EnumIoTDeviceState.OFFLINE);
        if (ioTDevice.isTapoProtocolHub()) {
            this.mClientManager.I3(ioTDevice.getDeviceIdMD5());
            this.mClientManager.b3();
        }
        qz.d.d("AbstractThingRepository#refreshComponentInfoAndDeviceInfo", new DeviceOfflineReasonException("非本地设备，ThingInfo.status=0，直接判为离线。"), this.mThingContext);
        return ze0.q.h0(Boolean.FALSE);
    }

    public ze0.q<Boolean> refreshDeviceInfo() {
        return ze0.q.h0(Boolean.valueOf(((ThingContext) this.mThingContext).getIoTDevice() != null && ((ThingContext) this.mThingContext).getIoTDevice().isOnline())).P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.z
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67938a.lambda$refreshDeviceInfo$66((Boolean) obj);
            }
        }).t0(Boolean.FALSE);
    }

    public ze0.a resetDevice(int i11) {
        return postRequest("device_reset", new DeviceResetParams(i11), Boolean.class).b0().x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.e0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67657a.lambda$resetDevice$43((Throwable) obj);
            }
        });
    }

    public ze0.q<Boolean> resetRemote() {
        String thingUrl = ((ThingContext) this.mThingContext).getThingUrl();
        String thingName = ((ThingContext) this.mThingContext).getThingName();
        return (TextUtils.isEmpty(thingUrl) || TextUtils.isEmpty(thingName)) ? ze0.q.h0(Boolean.FALSE) : this.mThingCloudRepository.j1(thingUrl, thingName).N();
    }

    protected void rollbackDeviceInfoData(Throwable th2) {
        if (IoTTransportException.isCancelException(th2)) {
            return;
        }
        LocalIoTBaseDevice value = (((ThingContext) this.mThingContext).getIoTDevice() == null || ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice() == null) ? this.mDeviceInfoLiveData.getValue() : ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice();
        if (value != null) {
            value.updateDeviceInfoParam(this.mCacheDeviceInfoParams);
            this.mDeviceInfoLiveData.postValue(value);
            this.mClientManager.b3();
        }
    }

    public ze0.a setAvatar(String str) {
        this.mNicknameAvatarIsSetting.set(true);
        return ((ThingContext) this.mThingContext).getThingDevice() != null ? setDeviceInfoRemotely(new DeviceInfoParams((String) null, str)).k(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.parent.w0
            @Override // df0.a
            public final void run() throws Exception {
                this.f67901a.lambda$setAvatar$40();
            }
        }) : setDeviceInfo(new DeviceInfoParams((String) null, str)).k(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.parent.x0
            @Override // df0.a
            public final void run() throws Exception {
                this.f67913a.lambda$setAvatar$41();
            }
        });
    }

    protected <T extends DeviceInfoParams> ze0.a setDeviceInfo(final T t11) {
        return setDeviceInfoLocally(t11).x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.h
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67703a.lambda$setDeviceInfo$28(t11, (Throwable) obj);
            }
        }).o(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.i
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67717a.lambda$setDeviceInfo$29(t11, (io.reactivex.disposables.b) obj);
            }
        }).m(new com.tplink.libtapoiotapi.repository.parent.j(this));
    }

    protected <T extends DeviceInfoParams> ze0.a setDeviceInfoLocally(T t11) {
        return postRequest("set_device_info", t11, Boolean.class).b0();
    }

    protected <T extends DeviceInfoParams> ze0.a setDeviceInfoRemotely(final T t11) {
        return updateThingSetting(t11.toThingSetting()).o(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.p1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67814a.lambda$setDeviceInfoRemotely$27(t11, (io.reactivex.disposables.b) obj);
            }
        }).m(new com.tplink.libtapoiotapi.repository.parent.j(this));
    }

    protected <T extends DeviceInfoParams> ze0.a setDeviceShadow(T t11) {
        return setDeviceShadow(t11, true);
    }

    protected <T extends DeviceInfoParams> ze0.a setDeviceShadowRemotely(final T t11, final boolean z11) {
        return this.mThingShadowQueue.B(buildThingShadowUpdateParams(t11)).o(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.m1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67771a.lambda$setDeviceShadowRemotely$33(z11, t11, (io.reactivex.disposables.b) obj);
            }
        }).m(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.n1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67789a.lambda$setDeviceShadowRemotely$34(z11, (Throwable) obj);
            }
        });
    }

    public ze0.a setGeographicLocation(int i11, int i12) {
        return setDeviceInfo(new DeviceInfoParams(Integer.valueOf(i11), Integer.valueOf(i12))).l(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.parent.q
            @Override // df0.a
            public final void run() throws Exception {
                this.f67828a.lambda$setGeographicLocation$42();
            }
        });
    }

    public ze0.a setNickname(String str) {
        this.mNicknameAvatarIsSetting.set(true);
        return ((ThingContext) this.mThingContext).getThingDevice() != null ? setDeviceInfoRemotely(new DeviceInfoParams(str, (String) null)).k(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.parent.m0
            @Override // df0.a
            public final void run() throws Exception {
                this.f67770a.lambda$setNickname$38();
            }
        }) : setDeviceInfo(new DeviceInfoParams(str, (String) null)).k(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.parent.n0
            @Override // df0.a
            public final void run() throws Exception {
                this.f67788a.lambda$setNickname$39();
            }
        });
    }

    protected <T> ze0.q<Boolean> setOnOffGradually(T t11) {
        return postRequest("set_on_off_gradually_info", t11, Boolean.class).q0(new j(t11));
    }

    protected ze0.a setQsDeviceInfo(final QuickSetupDeviceInfoBean quickSetupDeviceInfoBean, int i11) {
        ze0.a deviceInfoLocally;
        if (i11 >= 2) {
            deviceInfoLocally = setQsExtraDeviceInfoLocally(quickSetupDeviceInfoBean);
        } else {
            DeviceInfoParams deviceInfoParams = new DeviceInfoParams();
            deviceInfoParams.setNickname(quickSetupDeviceInfoBean.getNickname());
            deviceInfoParams.setAvatar(quickSetupDeviceInfoBean.getAvatar());
            deviceInfoLocally = setDeviceInfoLocally(deviceInfoParams);
        }
        return deviceInfoLocally.x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.y
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67927a.lambda$setQsDeviceInfo$67(quickSetupDeviceInfoBean, (Throwable) obj);
            }
        });
    }

    public ze0.a setThingAutoUpdateInfo(final AutoUpdateBean autoUpdateBean) {
        return postRequest("set_auto_update_info", autoUpdateBean, Boolean.class).b0().x(new b(autoUpdateBean)).l(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.parent.c0
            @Override // df0.a
            public final void run() throws Exception {
                this.f67629a.lambda$setThingAutoUpdateInfo$71(autoUpdateBean);
            }
        });
    }

    @SuppressLint({"CheckResult"})
    protected void syncChildDeviceInfoAndComponentListByLocal() {
        if (((ThingContext) this.mThingContext).getIoTDevice().isTapoProtocolHub()) {
            if (((ThingContext) this.mThingContext).getIoTDevice().isOnline() && ((ThingContext) this.mThingContext).getIoTDevice().getTDPDevice() != null) {
                ze0.q.m1(getAllChildDeviceList().R0(jf0.a.c()), getAllChildComponentList().R0(jf0.a.c()), new df0.c() { // from class: com.tplink.libtapoiotapi.repository.parent.f0
                    @Override // df0.c
                    public final Object apply(Object obj, Object obj2) {
                        return this.f67675a.combineChildDeviceList((List) obj, (List) obj2);
                    }
                }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.g0
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f67689a.lambda$syncChildDeviceInfoAndComponentListByLocal$73((List) obj);
                    }
                }).E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.i0
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f67719a.lambda$syncChildDeviceInfoAndComponentListByLocal$74((Throwable) obj);
                    }
                }).L0();
                return;
            }
            if (!((ThingContext) this.mThingContext).getIoTDevice().isUserRoleTypeDevice() && ((ThingContext) this.mThingContext).getIoTDevice().isDeviceOffLine()) {
                this.mClientManager.I3(((ThingContext) this.mThingContext).getDeviceIdMD5());
            } else {
                this.mClientManager.V3(((ThingContext) this.mThingContext).getDeviceIdMD5(), null, false);
            }
        }
    }

    public ze0.q<Boolean> syncComponentInfoAndDeviceInfo() {
        return ze0.q.m1(multiplexingDeviceInfo().R0(jf0.a.c()), getComponentNegotiation().R0(jf0.a.c()), new df0.c() { // from class: com.tplink.libtapoiotapi.repository.parent.a
            @Override // df0.c
            public final Object apply(Object obj, Object obj2) {
                return this.f67604a.lambda$syncComponentInfoAndDeviceInfo$56((LocalIoTBaseDevice) obj, (List) obj2);
            }
        }).A0(1L, new df0.n() { // from class: com.tplink.libtapoiotapi.repository.parent.l
            @Override // df0.n
            public final boolean test(Object obj) {
                return AbstractThingRepository.lambda$syncComponentInfoAndDeviceInfo$57((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.w
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67900a.lambda$syncComponentInfoAndDeviceInfo$58((Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.h0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67705a.lambda$syncComponentInfoAndDeviceInfo$59((Throwable) obj);
            }
        }).t0(Boolean.FALSE).G(new l());
    }

    public ze0.a syncDeviceAccount() {
        if (!((ThingContext) this.mThingContext).isOwner()) {
            return ze0.a.e();
        }
        TCAccountBean tCAccountBeanE = ((ThingContext) this.mThingContext).getAccountContext().e();
        return syncDeviceAccount(tCAccountBeanE.getCloudUserName(), tCAccountBeanE.getPassword());
    }

    protected ze0.a syncDeviceEnv() {
        return postRequest("sync_env", new SyncEnvParams(Locale.getDefault()), Boolean.class).b0().x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.j0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67730a.lambda$syncDeviceEnv$14((Throwable) obj);
            }
        }).l(new h());
    }

    protected <T> ze0.a updatePresets(Integer num, T t11) {
        return this.mThingCloudRepository.u1(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), num, xc0.b.j(t11));
    }

    public ze0.a upgradeThingFirmware() {
        return postRequest("fw_download", Boolean.class).b0().x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.l1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67755a.lambda$upgradeThingFirmware$49((Throwable) obj);
            }
        });
    }

    protected <T extends DeviceInfoParams> ze0.a setDeviceShadow(final T t11, final boolean z11) {
        return setDeviceInfoLocally(t11).x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.e
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67655a.lambda$setDeviceShadow$30(t11, (Throwable) obj);
            }
        }).o(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67672a.lambda$setDeviceShadow$31(z11, t11, (io.reactivex.disposables.b) obj);
            }
        }).m(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.g
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67687a.lambda$setDeviceShadow$32(z11, (Throwable) obj);
            }
        });
    }

    protected <T> ze0.a updatePresets(T t11) {
        return this.mThingCloudRepository.t1(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), xc0.b.j(t11));
    }

    protected ze0.a syncDeviceAccount(String str, String str2) {
        return postRequest(AbstractSmartDevice.accountSync, new DeviceAccountParams(new DeviceAccountBean(str, str2)), Boolean.class, EnumIoTTransportType.PASS_THROUGH).b0();
    }

    public ze0.q<? extends LocalIoTBaseDevice> getDeviceInfo() {
        return getDeviceInfo(this.mDeviceClass);
    }

    public ze0.q<? extends DeviceRunningInfoResult> getDeviceRunningInfo() {
        if (this.mNicknameAvatarIsSetting.get()) {
            return ze0.q.K();
        }
        return getDeviceRunningInfo(this.mRunningInfoClass, false, false).G(new o0(this));
    }

    public ze0.a setDeviceTime(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        TimeZone timeZone = TimeZone.getTimeZone(str);
        final DeviceTimeParams deviceTimeParams = new DeviceTimeParams(jCurrentTimeMillis, (timeZone.getRawOffset() / 1000) / 60, timeZone.getID());
        return postRequest("set_device_time", deviceTimeParams, Boolean.class).b0().x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.e2
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67659a.lambda$setDeviceTime$64(deviceTimeParams, (Throwable) obj);
            }
        }).l(new p(deviceTimeParams)).m(new o());
    }

    protected void getDeviceFeatureForHomeIfNeeded() {
    }
}

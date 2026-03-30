package com.tplink.libtpnetwork.robotnetwork.net.repo;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.cloud.bean.thing.common.ThingEventData;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingRealTimeInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingShadow;
import com.tplink.iot.cloud.bean.thing.common.ThingShadowState;
import com.tplink.iot.cloud.bean.thing.result.ThingFailResult;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowListResult;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowResult;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.iot.cloud.mqtt.MqttRepository;
import com.tplink.libiotcloud.bean.ThingModelShadowResult;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtapoiotnetwork.exception.IoTTransportException;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.AutoUpdateBean;
import com.tplink.libtpnetwork.enumerate.EnumFeatureType;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.bean.ALRobotDevice;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import com.tplink.libtpnetwork.robotnetwork.common.EnumRobotTransportType;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Method;
import com.tplink.libtpnetwork.robotnetwork.datamodel.MultipleRequest;
import com.tplink.libtpnetwork.robotnetwork.datamodel.MultipleResponse;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Request;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Response;
import com.tplink.libtpnetwork.robotnetwork.exception.RobotException;
import com.tplink.libtpnetwork.robotnetwork.thingcloud.bean.ThingMapData;
import f90.a;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class RobotThingBaseRepository extends RobotBaseRepository implements a.InterfaceC0481a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ThingCloudRepository f70843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected MqttRepository f70844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f70845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected io.reactivex.subjects.c<IoTDataWrapper<ThingShadowResult>> f70846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected f90.a f70847f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected MutableLiveData<ThingRealTimeInfo> f70848g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected AtomicInteger f70849h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MutableLiveData<ThingFirmware> f70850i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final MutableLiveData<AutoUpdateBean> f70851j;

    class a implements df0.g<ThingRealTimeInfo> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(ThingRealTimeInfo thingRealTimeInfo) throws Exception {
            RobotBaseDeviceInfo robotBaseDeviceInfo;
            RobotThingBaseRepository.this.f70848g.postValue(thingRealTimeInfo);
            ALRobotDevice ioTDevice = ((TPRobotDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) RobotThingBaseRepository.this).mThingContext).getIoTDevice();
            if (ioTDevice != null && (robotBaseDeviceInfo = ioTDevice.getRobotBaseDeviceInfo()) != null) {
                robotBaseDeviceInfo.updateThingRealTimeInfo(thingRealTimeInfo);
            }
            ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) RobotThingBaseRepository.this).mClientManager.b3();
        }
    }

    public RobotThingBaseRepository(TPRobotDeviceContext tPRobotDeviceContext) {
        super(tPRobotDeviceContext);
        this.f70845d = false;
        this.f70846e = PublishSubject.x1();
        this.f70848g = new MutableLiveData<>();
        this.f70849h = new AtomicInteger(0);
        this.f70850i = new MutableLiveData<>();
        this.f70851j = new MutableLiveData<>();
        p7.b bVarC = s7.b.c(tPRobotDeviceContext.getAccountContext());
        this.f70843b = (ThingCloudRepository) bVarC.a(ThingCloudRepository.class);
        this.f70844c = (MqttRepository) bVarC.a(MqttRepository.class);
        this.f70847f = new f90.a(tPRobotDeviceContext, this.f70843b, this, this);
    }

    private ze0.a Q() {
        String thingGatewayUrlV2 = getThingGatewayUrlV2();
        String thingName = getThingName();
        return (TextUtils.isEmpty(thingGatewayUrlV2) || TextUtils.isEmpty(thingName)) ? ze0.a.e() : this.f70844c.L0(thingGatewayUrlV2, thingName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean R(Response response) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean S(Integer num) throws Exception {
        return !this.f70845d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t T(String str, String str2, Integer num) throws Exception {
        this.f70845d = true;
        return getThingShadow(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(ThingShadowResult thingShadowResult) throws Exception {
        this.f70845d = false;
        this.f70846e.onNext(new IoTDataWrapper<>(thingShadowResult));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(Throwable th2) throws Exception {
        this.f70845d = false;
        this.f70846e.onNext(new IoTDataWrapper<>(th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t W(Throwable th2) throws Exception {
        return tryRemote(th2) ? getFirmwareDownloadStateByCloud() : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t X(Throwable th2) throws Exception {
        return tryRemote(th2) ? this.f70843b.u0(((TPRobotDeviceContext) this.mThingContext).getThingUrl(), ((TPRobotDeviceContext) this.mThingContext).getThingName()) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y(ThingFirmware thingFirmware) throws Exception {
        this.f70850i.postValue(thingFirmware);
        this.mClientManager.t0(((TPRobotDeviceContext) this.mThingContext).getDeviceIdMD5(), thingFirmware);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AutoUpdateBean Z(com.google.gson.h hVar) throws Exception {
        return (AutoUpdateBean) xc0.b.a(hVar, AutoUpdateBean.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t a0(Throwable th2) throws Exception {
        return tryRemote(th2) ? getThingFeature(EnumFeatureType.AUTO_UPDATE_MODE.getName()).i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.u7
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotThingBaseRepository.Z((com.google.gson.h) obj);
            }
        }) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0(AutoUpdateBean autoUpdateBean) throws Exception {
        if (autoUpdateBean != null) {
            this.f70851j.postValue(autoUpdateBean);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ThingModelShadowResult c0(ThingModelShadowResult thingModelShadowResult, ThingShadowResult thingShadowResult) throws Exception {
        thingModelShadowResult.setShadowResult(thingShadowResult);
        return thingModelShadowResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t d0(ThingModelShadowResult thingModelShadowResult, String str, String str2, ThingModel thingModel) throws Exception {
        thingModelShadowResult.setThingModel(thingModel);
        return (thingModel == null || thingModel.getProperties() == null || thingModel.getProperties().isEmpty()) ? ze0.q.h0(new ThingShadowResult()) : multiplexingThingShadow(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean e0() throws Exception {
        return Boolean.valueOf(this.f70847f.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ThingShadowResult f0(String str, ThingShadowListResult thingShadowListResult) throws Exception {
        ThingShadowResult thingShadowResult = thingShadowListResult.getThingShadowResult(((TPRobotDeviceContext) this.mThingContext).getThingName());
        List<ThingFailResult> failThingList = thingShadowListResult.getFailThingList();
        if (failThingList != null && !failThingList.isEmpty()) {
            throw new IoTCloudException(-1, "get shadow failed");
        }
        if (thingShadowResult == null) {
            thingShadowResult = new ThingShadowResult();
            thingShadowResult.setThingName(str);
        }
        this.f70847f.b(thingShadowResult);
        return checkThingShadowResult(thingShadowResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t g0(String str, final String str2, Boolean bool) throws Exception {
        return bool.booleanValue() ? this.f70843b.E0(str, str2).i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.h7
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f70934a.f0(str2, (ThingShadowListResult) obj);
            }
        }) : ze0.q.h0(getCurrentThingShadowResult());
    }

    private ze0.q<FirmwareDownloadState> getFirmwareDownloadStateByCloud() {
        return this.f70843b.X(((TPRobotDeviceContext) this.mThingContext).getThingUrl(), ((TPRobotDeviceContext) this.mThingContext).getThingName());
    }

    private String getThingGatewayUrlV2() {
        T t11 = this.mThingContext;
        if (t11 != 0) {
            return ((TPRobotDeviceContext) t11).getThingGatewayUrlV2();
        }
        return null;
    }

    private ze0.q<ThingModel> getThingModel() {
        return this.f70843b.y0(((TPRobotDeviceContext) this.mThingContext).getThingUrl(), ((TPRobotDeviceContext) this.mThingContext).getThingModelId());
    }

    private String getThingName() {
        T t11 = this.mThingContext;
        if (t11 != 0) {
            return ((TPRobotDeviceContext) t11).getThingName();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h0(String str, String str2, io.reactivex.disposables.b bVar) throws Exception {
        doGetThingShadow(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t i0(IoTDataWrapper ioTDataWrapper) throws Exception {
        return ioTDataWrapper.getData() == null ? ze0.q.L(ioTDataWrapper.getThrowable()) : ze0.q.h0((ThingShadowResult) ioTDataWrapper.getData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e j0(AutoUpdateBean autoUpdateBean, Throwable th2) throws Exception {
        return tryRemote(th2) ? updateThingFeature(EnumFeatureType.AUTO_UPDATE_MODE.getName(), autoUpdateBean).b0() : ze0.a.p(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k0(AutoUpdateBean autoUpdateBean) throws Exception {
        this.f70851j.postValue(autoUpdateBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e l0(Throwable th2) throws Exception {
        return tryRemote(th2) ? this.f70843b.y1(((TPRobotDeviceContext) this.mThingContext).getThingUrl(), ((TPRobotDeviceContext) this.mThingContext).getThingName()) : ze0.a.p(th2);
    }

    private ThingShadowState mergeThingShadowState(ThingShadowState thingShadowState, ThingShadowState thingShadowState2) {
        if (thingShadowState == null || thingShadowState.getDesired() == null) {
            return new ThingShadowState(thingShadowState2.getDesired(), thingShadowState2.getDesired());
        }
        thingShadowState2.getDesired();
        thingShadowState.getReported();
        return thingShadowState;
    }

    private ze0.a s0() {
        String thingGatewayUrlV2 = getThingGatewayUrlV2();
        String thingName = getThingName();
        if (!TextUtils.isEmpty(thingGatewayUrlV2) && !TextUtils.isEmpty(thingName)) {
            return this.f70844c.C0(thingGatewayUrlV2, thingName, this.f70847f);
        }
        qb0.a.e("subscribeThingEventTopic failed: \n thingGatewayUrl = " + thingGatewayUrlV2 + "\nthingName = " + thingName);
        return ze0.a.e();
    }

    private ze0.a subscribeThingTopic() {
        String thingGatewayUrlV2 = getThingGatewayUrlV2();
        String thingName = getThingName();
        if (!TextUtils.isEmpty(thingGatewayUrlV2) && !TextUtils.isEmpty(thingName)) {
            return this.f70844c.J0(thingGatewayUrlV2, thingName, this.f70847f);
        }
        qb0.a.e("subscribeThingTopic failed: \n thingGatewayUrl = " + thingGatewayUrlV2 + "\nthingName = " + thingName);
        return ze0.a.e();
    }

    private ze0.a t0() {
        String thingGatewayUrlV2 = getThingGatewayUrlV2();
        String thingName = getThingName();
        if (!TextUtils.isEmpty(thingGatewayUrlV2) && !TextUtils.isEmpty(thingName)) {
            g80.j.e();
            return this.f70844c.F0(thingGatewayUrlV2, thingName, this.f70847f);
        }
        qb0.a.e("subscribeThingMapTopic failed: \n thingGatewayUrl = " + thingGatewayUrlV2 + "\nthingName = " + thingName);
        return ze0.a.e();
    }

    private ze0.a u0() {
        String thingGatewayUrlV2 = getThingGatewayUrlV2();
        String thingName = getThingName();
        return (TextUtils.isEmpty(thingGatewayUrlV2) || TextUtils.isEmpty(thingName)) ? ze0.a.e() : this.f70844c.K0(thingGatewayUrlV2, thingName);
    }

    private ze0.a unsubscribeThingTopic() {
        String thingGatewayUrlV2 = getThingGatewayUrlV2();
        String thingName = getThingName();
        return (TextUtils.isEmpty(thingGatewayUrlV2) || TextUtils.isEmpty(thingName)) ? ze0.a.e() : this.f70844c.M0(thingGatewayUrlV2, thingName);
    }

    protected void O() {
        boolean zR = this.f70844c.R(((TPRobotDeviceContext) this.mThingContext).getThingGatewayUrlV2(), ((TPRobotDeviceContext) this.mThingContext).getThingName());
        qb0.a.f("mapTopicSubscribe", "checkAndSubscribeMapTopic \n isThingMapTopicSubscribe = " + zR);
        g80.j.b(zR);
        t0().G(jf0.a.c()).C();
    }

    public ze0.q<Boolean> P() {
        return q0(new Request(Method.DEVICE_RESET, new ResetParams("system")), Void.class, null).k(e90.g.j()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.n7
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotThingBaseRepository.R((Response) obj);
            }
        }).t0(Boolean.FALSE);
    }

    protected void checkAndSubscribeTopic() {
        boolean zS = this.f70844c.S(((TPRobotDeviceContext) this.mThingContext).getThingGatewayUrlV2(), ((TPRobotDeviceContext) this.mThingContext).getThingName());
        boolean zQ = this.f70844c.Q(((TPRobotDeviceContext) this.mThingContext).getThingGatewayUrlV2(), ((TPRobotDeviceContext) this.mThingContext).getThingName());
        qb0.a.f("thingTopicSubscribe", "checkAndSubscribeTopic \n isThingTopicSubscribe = " + zS + " \n isThingEventTopicSubscribe = " + zQ);
        g80.j.c(zS);
        g80.j.a(zQ);
        subscribeThingTopic().G(jf0.a.c()).C();
        s0().G(jf0.a.c()).C();
    }

    protected ThingShadowResult checkThingShadowResult(ThingShadowResult thingShadowResult) {
        if (this.f70847f.a()) {
            if (thingShadowResult.getVersion() >= ((TPRobotDeviceContext) this.mThingContext).getThingShadowVersion()) {
                ((TPRobotDeviceContext) this.mThingContext).setThingShadow(thingShadowResult);
            }
        } else if (thingShadowResult.getVersion() > ((TPRobotDeviceContext) this.mThingContext).getThingShadowVersion()) {
            ThingShadowResult thingShadowResultUpdateResultShadow = updateResultShadow(thingShadowResult);
            ((TPRobotDeviceContext) this.mThingContext).setThingShadow(thingShadowResultUpdateResultShadow);
            return thingShadowResultUpdateResultShadow;
        }
        return thingShadowResult;
    }

    @SuppressLint({"CheckResult"})
    protected void doGetThingShadow(final String str, final String str2) {
        ze0.q.h0(1).R0(jf0.a.e()).N(new df0.n() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.i7
            @Override // df0.n
            public final boolean test(Object obj) {
                return this.f70944a.S((Integer) obj);
            }
        }).P(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.j7
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f70954a.T(str, str2, (Integer) obj);
            }
        }).o0(jf0.a.e()).N0(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.k7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f70965a.U((ThingShadowResult) obj);
            }
        }, new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.m7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f70982a.V((Throwable) obj);
            }
        });
    }

    public LiveData<AutoUpdateBean> getAutoUpdateInfoLiveData() {
        return this.f70851j;
    }

    protected ThingShadowResult getCurrentThingShadowResult() {
        ThingShadowResult thingShadowResult = new ThingShadowResult();
        thingShadowResult.setThingName(((TPRobotDeviceContext) this.mThingContext).getThingName());
        ThingShadow thingShadow = ((TPRobotDeviceContext) this.mThingContext).getThingShadow();
        if (thingShadow != null) {
            thingShadowResult.setVersion(thingShadow.getVersion());
            ThingShadowState state = thingShadow.getState();
            if (state != null) {
                HashMap map = new HashMap();
                if (state.getReported() != null) {
                    map.putAll(state.getReported());
                }
                if (state.getDesired() != null) {
                    map.putAll(state.getDesired());
                }
                thingShadowResult.setState(new ThingShadowState(state.getDesired(), map));
            }
        }
        return thingShadowResult;
    }

    public ze0.q<FirmwareDownloadState> getFirmwareDownloadState() {
        return q0(new Request(Method.GET_FIRMWARE_UPGRADE_STATE, (Object) null), FirmwareDownloadState.class, EnumRobotTransportType.LOCAL).k(e90.g.g()).q0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.t7
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f71042a.W((Throwable) obj);
            }
        });
    }

    public ze0.q<ThingFirmware> getFirmwareLatestInfo() {
        T t11 = this.mThingContext;
        if (t11 == 0) {
            return ze0.q.h0(new ThingFirmware());
        }
        ALRobotDevice ioTDevice = ((TPRobotDeviceContext) t11).getIoTDevice();
        return (ioTDevice == null || ioTDevice.isUserRoleTypeDevice()) ? ze0.q.h0(new ThingFirmware()) : q0(new Request(Method.GET_LATEST_FIRMWARE, (Object) null), ThingFirmware.class, EnumRobotTransportType.LOCAL).k(e90.g.g()).q0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.o7
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f70998a.X((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.p7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f71008a.Y((ThingFirmware) obj);
            }
        });
    }

    public LiveData<ThingFirmware> getFirmwareLatestInfoData() {
        return this.f70850i;
    }

    public ze0.q<AutoUpdateBean> getThingAutoUpdateInfo() {
        return q0(new Request(Method.GET_AUTO_UPDATE_INFO, (Object) null), AutoUpdateBean.class, EnumRobotTransportType.LOCAL).k(e90.g.g()).q0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.a7
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f70861a.a0((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.l7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f70973a.b0((AutoUpdateBean) obj);
            }
        });
    }

    protected ze0.q<com.google.gson.h> getThingFeature(String str) {
        return this.f70843b.t0(((TPRobotDeviceContext) this.mThingContext).getThingUrl(), ((TPRobotDeviceContext) this.mThingContext).getThingName(), str);
    }

    protected ze0.q<ThingModelShadowResult> getThingModelAndShadow(final String str, final String str2) {
        final ThingModelShadowResult thingModelShadowResult = new ThingModelShadowResult();
        return getThingModel().P(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.d7
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f70891a.d0(thingModelShadowResult, str, str2, (ThingModel) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.e7
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotThingBaseRepository.c0(thingModelShadowResult, (ThingShadowResult) obj);
            }
        });
    }

    protected ze0.q<ThingRealTimeInfo> getThingRealTimeInfo(String str, String str2) {
        return this.f70843b.A0(str, str2).G(new a());
    }

    protected ze0.q<ThingShadowResult> getThingShadow(final String str, final String str2) {
        return (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) ? ze0.q.h0(getCurrentThingShadowResult()) : ze0.q.Z(new Callable() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.b7
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f70870a.e0();
            }
        }).P(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.c7
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f70880a.g0(str, str2, (Boolean) obj);
            }
        }).R0(jf0.a.c());
    }

    protected boolean isThingCloudSupported() {
        return ((TPRobotDeviceContext) this.mThingContext).getThingDevice() != null;
    }

    public ze0.q<Response<MultipleResponse>> m0(Request<MultipleRequest> request) {
        return n0(request, null);
    }

    public void modifyFirmwareLatestInfo(boolean z11) {
        ThingFirmware value = this.f70850i.getValue();
        if (value != null) {
            value.setNeedToUpgrade(z11);
        }
        this.f70850i.postValue(value);
        this.mClientManager.t0(((TPRobotDeviceContext) this.mThingContext).getDeviceIdMD5(), value);
    }

    public ze0.q<ThingShadowResult> multiplexingThingShadow(final String str, final String str2) {
        return this.f70846e.W0(1L).H(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.f7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f70913a.h0(str, str2, (io.reactivex.disposables.b) obj);
            }
        }).o0(jf0.a.c()).P(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.g7
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotThingBaseRepository.i0((IoTDataWrapper) obj);
            }
        });
    }

    @Override // f90.a.InterfaceC0481a
    public void n(@Nullable List<ThingEventData> list) {
        ((RobotDetailRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.d(getIoTDeviceContext(), RobotDetailRepository.class)).t4(list);
    }

    public ze0.q<Response<MultipleResponse>> n0(Request<MultipleRequest> request, EnumRobotTransportType enumRobotTransportType) {
        return o0(request, enumRobotTransportType, false);
    }

    public ze0.q<Response<MultipleResponse>> o0(Request<MultipleRequest> request, EnumRobotTransportType enumRobotTransportType, boolean z11) {
        x80.e eVar = this.f70751a;
        return eVar != null ? eVar.v(request, enumRobotTransportType, z11) : ze0.q.L(new RobotException(-1101, "client is null"));
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.net.repo.RobotBaseRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b
    protected void onCleared() {
        this.f70751a.i();
        unsubscribeTopic();
        super.onCleared();
    }

    @Override // f90.a.InterfaceC0481a
    @CallSuper
    public void onThingShadowUpdated() {
        this.mClientManager.b3();
        ((RobotDetailRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.d(getIoTDeviceContext(), RobotDetailRepository.class)).u4();
    }

    public <R, T> ze0.q<Response<R>> p0(Request<T> request, Class<R> cls) {
        return this.f70751a.w(request, cls, null);
    }

    @Override // f90.a.InterfaceC0481a
    public void q(ThingMapData thingMapData) {
        ((RobotMapRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.d(getIoTDeviceContext(), RobotMapRepository.class)).I3(thingMapData);
    }

    public <R, T> ze0.q<Response<R>> q0(Request<T> request, Class<R> cls, EnumRobotTransportType enumRobotTransportType) {
        return r0(request, cls, enumRobotTransportType, false);
    }

    public <R, T> ze0.q<Response<R>> r0(Request<T> request, Class<R> cls, EnumRobotTransportType enumRobotTransportType, boolean z11) {
        x80.e eVar = this.f70751a;
        return eVar != null ? eVar.x(request, cls, enumRobotTransportType, z11) : ze0.q.L(new RobotException(-1101, "client is null"));
    }

    public ze0.q<Boolean> reset() {
        return P();
    }

    public ze0.a setThingAutoUpdateInfo(final AutoUpdateBean autoUpdateBean) {
        Request request = new Request(Method.SET_AUTO_UPDATE_INFO, autoUpdateBean);
        return q0(request, Void.class, EnumRobotTransportType.LOCAL).k(e90.g.k(request)).b0().x(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.r7
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f71023a.j0(autoUpdateBean, (Throwable) obj);
            }
        }).l(new df0.a() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.s7
            @Override // df0.a
            public final void run() throws Exception {
                this.f71033a.k0(autoUpdateBean);
            }
        });
    }

    protected boolean tryRemote(Throwable th2) {
        boolean z11 = isThingCloudSupported() && (IoTTransportException.isTransportNotAvailableException(th2) || RobotException.isSpecifiedTransportNull(th2) || RobotException.isRobotClientTransportNull(th2) || RobotException.isLocalLoginFail(th2));
        if (z11) {
            checkAndSubscribeTopic();
        }
        return z11;
    }

    @CallSuper
    protected void unsubscribeTopic() {
        unsubscribeThingTopic().G(jf0.a.c()).C();
        u0().G(jf0.a.c()).C();
    }

    protected ThingShadowResult updateResultShadow(ThingShadowResult thingShadowResult) {
        ThingShadowState state;
        ThingShadowResult thingShadowResult2 = new ThingShadowResult();
        thingShadowResult2.setThingName(thingShadowResult.getThingName());
        thingShadowResult2.setVersion(thingShadowResult.getVersion());
        thingShadowResult2.setState(thingShadowResult.getState());
        ThingShadow thingShadow = ((TPRobotDeviceContext) this.mThingContext).getThingShadow();
        if (thingShadow != null && (state = thingShadow.getState()) != null) {
            thingShadowResult2.setState(mergeThingShadowState(thingShadowResult.getState(), state));
        }
        return thingShadowResult2;
    }

    protected <T> ze0.q<com.google.gson.h> updateThingFeature(String str, T t11) {
        return this.f70843b.s1(((TPRobotDeviceContext) this.mThingContext).getThingUrl(), ((TPRobotDeviceContext) this.mThingContext).getThingName(), str, xc0.b.j(t11));
    }

    public ze0.a upgradeThingFirmware() {
        return q0(new Request(Method.FIRMWARE_UPGRADE, (Object) null), Void.class, EnumRobotTransportType.LOCAL).b0().x(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.q7
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f71016a.l0((Throwable) obj);
            }
        });
    }

    protected void v0() {
        Q().G(jf0.a.c()).C();
    }
}

package com.tplink.libtpnetwork.robotnetwork.net.repo;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.cloud.bean.thing.common.ThingComponent;
import com.tplink.iot.cloud.bean.thing.common.ThingDetail;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.iot.cloud.bean.thing.result.ThingComponentResult;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowResult;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libiotcloud.bean.ThingModelShadowResult;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceAccountBean;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceAccountParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.IoTDeviceFeatureCache;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.bean.ALRobotDevice;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import com.tplink.libtpnetwork.robotnetwork.common.EnumRobotTransportType;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Method;
import com.tplink.libtpnetwork.robotnetwork.datamodel.MultipleRequest;
import com.tplink.libtpnetwork.robotnetwork.datamodel.MultipleResponse;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Request;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Response;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponentBean;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotHomePageInfo;
import com.tplink.libtpnetwork.robotnetwork.exception.RobotException;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class RobotRepository extends RobotThingBaseRepository {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private io.reactivex.subjects.c<IoTDataWrapper<RobotBaseDeviceInfo>> f70800k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f70801l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected AtomicInteger f70802m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private r10.d f70803n;

    class a implements df0.l<RobotHomePageInfo, Boolean> {
        a() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(RobotHomePageInfo robotHomePageInfo) throws Exception {
            RobotBaseDeviceInfo deviceInfo = robotHomePageInfo.getDeviceInfo();
            RobotComponent component = robotHomePageInfo.getComponent();
            if (deviceInfo == null) {
                throw new Exception("get device info null");
            }
            if (component != null) {
                deviceInfo.setRobotComponent(component);
                RobotRepository.this.updateLatestIoTDeviceCache(deviceInfo.getFwVer(), component.getComponentList());
            }
            if (((TPRobotDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) RobotRepository.this).mThingContext).getRobotDevice() != null) {
                ((TPRobotDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) RobotRepository.this).mThingContext).getRobotDevice().updateLocalIoTDevice(deviceInfo);
            }
            qz.d.e("RobotRepository#syncComponentInfoAndDeviceInfo", ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) RobotRepository.this).mThingContext);
            return Boolean.TRUE;
        }
    }

    class b implements df0.l<Throwable, ze0.t<? extends RobotHomePageInfo>> {
        b() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<? extends RobotHomePageInfo> apply(Throwable th2) throws Exception {
            if (!RobotRepository.this.tryRemote(th2)) {
                return ze0.q.L(th2);
            }
            RobotRepository robotRepository = RobotRepository.this;
            ze0.q<RobotBaseDeviceInfo> qVarO1 = robotRepository.o1(((TPRobotDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) robotRepository).mThingContext).getThingUrl(), ((TPRobotDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) RobotRepository.this).mThingContext).getThingName());
            RobotRepository robotRepository2 = RobotRepository.this;
            return ze0.q.m1(qVarO1, robotRepository2.n1(((TPRobotDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) robotRepository2).mThingContext).getThingUrl(), ((TPRobotDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) RobotRepository.this).mThingContext).getThingName()), new df0.c() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.r4
                @Override // df0.c
                public final Object apply(Object obj, Object obj2) {
                    return new RobotHomePageInfo((RobotBaseDeviceInfo) obj, (RobotComponent) obj2);
                }
            });
        }
    }

    class c implements df0.l<Throwable, ze0.t<? extends RobotBaseDeviceInfo>> {
        c() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<? extends RobotBaseDeviceInfo> apply(@NonNull Throwable th2) throws Exception {
            if (!RobotRepository.this.tryRemote(th2)) {
                return ze0.q.L(th2);
            }
            RobotRepository robotRepository = RobotRepository.this;
            return robotRepository.o1(((TPRobotDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) robotRepository).mThingContext).getThingUrl(), ((TPRobotDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) RobotRepository.this).mThingContext).getThingName());
        }
    }

    public RobotRepository(TPRobotDeviceContext tPRobotDeviceContext) {
        super(tPRobotDeviceContext);
        this.f70800k = PublishSubject.x1();
        this.f70801l = false;
        this.f70802m = new AtomicInteger(0);
        this.f70803n = r10.d.H0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ RobotComponent A1(ThingComponentResult thingComponentResult) throws Exception {
        return j1(thingComponentResult.getComponentList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ RobotBaseDeviceInfo B1(ThingDetail thingDetail, ThingSetting thingSetting, ThingModelShadowResult thingModelShadowResult) throws Exception {
        ((TPRobotDeviceContext) this.mThingContext).setDataFromThing(true);
        return k1(thingDetail, thingSetting, thingModelShadowResult.getShadowResult(), thingModelShadowResult.getThingModel());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ RobotBaseDeviceInfo C1(ThingDetail thingDetail, ThingSetting thingSetting, ThingModelShadowResult thingModelShadowResult) throws Exception {
        ((TPRobotDeviceContext) this.mThingContext).setDataFromThing(true);
        return k1(thingDetail, thingSetting, thingModelShadowResult.getShadowResult(), thingModelShadowResult.getThingModel());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D1(String str, String str2, RobotBaseDeviceInfo robotBaseDeviceInfo) throws Exception {
        if (((TPRobotDeviceContext) this.mThingContext).isThingOnline()) {
            getThingRealTimeInfo(str, str2).L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean E1() throws Exception {
        return Boolean.valueOf(this.f70802m.get() == 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F1(ThingSetting thingSetting) throws Exception {
        ((TPRobotDeviceContext) this.mThingContext).setThingSetting(thingSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t G1(String str, String str2, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            return this.f70843b.B0(str, str2).G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.f4
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f70910a.F1((ThingSetting) obj);
                }
            });
        }
        ThingSetting thingSetting = ((TPRobotDeviceContext) this.mThingContext).getThingSetting();
        if (thingSetting == null) {
            thingSetting = new ThingSetting();
        }
        return ze0.q.h0(thingSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean H1(Response response) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I1(io.reactivex.disposables.b bVar) throws Exception {
        doGetDeviceInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t J1(IoTDataWrapper ioTDataWrapper) throws Exception {
        return ioTDataWrapper.getData() == null ? ze0.q.L(ioTDataWrapper.getThrowable()) : ze0.q.h0((RobotBaseDeviceInfo) ioTDataWrapper.getData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean K1(RobotBaseDeviceInfo robotBaseDeviceInfo) throws Exception {
        if (((TPRobotDeviceContext) this.mThingContext).getRobotDevice() != null) {
            ((TPRobotDeviceContext) this.mThingContext).getRobotDevice().updateLocalIoTDevice(robotBaseDeviceInfo);
        }
        W1(robotBaseDeviceInfo);
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L1(Boolean bool) throws Exception {
        this.mClientManager.b3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t M1(Boolean bool) throws Exception {
        return bool.booleanValue() ? multiplexingDeviceInfo().i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.m4
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f70979a.K1((RobotBaseDeviceInfo) obj);
            }
        }) : syncComponentInfoAndDeviceInfo().G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.n4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f70988a.L1((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ RobotBaseDeviceInfo N1(RobotBaseDeviceInfo robotBaseDeviceInfo) throws Exception {
        if (robotBaseDeviceInfo.getBatteryPercentage() == -1 && ((TPRobotDeviceContext) this.mThingContext).getRobotDevice() != null && ((TPRobotDeviceContext) this.mThingContext).getRobotDevice().getRobotBaseDeviceInfo() != null) {
            robotBaseDeviceInfo.setBatteryPercentage(((TPRobotDeviceContext) this.mThingContext).getRobotDevice().getRobotBaseDeviceInfo().getBatteryPercentage());
        }
        return robotBaseDeviceInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean O1(Throwable th2) throws Exception {
        return th2 instanceof RobotException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P1(Boolean bool) throws Exception {
        if (((TPRobotDeviceContext) this.mThingContext).isOwner()) {
            syncDeviceAccount().C();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q1(Throwable th2) throws Exception {
        qb0.a.f("testRobotRepo", "offline error:" + th2.getMessage());
        if (((TPRobotDeviceContext) this.mThingContext).getIoTDevice() != null) {
            ((TPRobotDeviceContext) this.mThingContext).getIoTDevice().setDeviceState(EnumIoTDeviceState.OFFLINE);
        }
        qz.d.d("RobotRepository#syncComponentInfoAndDeviceInfo", th2, this.mThingContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean R1(Response response) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S1(RobotComponent robotComponent) throws Exception {
        RobotBaseDeviceInfo robotBaseDeviceInfo = ((TPRobotDeviceContext) this.mThingContext).getIoTDevice().getRobotBaseDeviceInfo();
        if (robotBaseDeviceInfo != null) {
            robotBaseDeviceInfo.setRobotComponent(robotComponent);
            updateLatestIoTDeviceCache(((TPRobotDeviceContext) this.mThingContext).getIoTDevice().getRobotBaseDeviceInfo().getFwVer(), robotComponent.getComponentList());
        }
    }

    @SuppressLint({"CheckResult"})
    private void W1(RobotBaseDeviceInfo robotBaseDeviceInfo) {
        if (robotBaseDeviceInfo == null || TextUtils.isEmpty(robotBaseDeviceInfo.getFwVer())) {
            return;
        }
        String strM0 = this.f70803n.m0(((TPRobotDeviceContext) this.mThingContext).getDeviceIdMD5());
        IoTDeviceFeatureCache ioTDeviceFeatureCache = strM0 != null ? (IoTDeviceFeatureCache) xc0.b.b(strM0, IoTDeviceFeatureCache.class) : null;
        if (ioTDeviceFeatureCache == null || !robotBaseDeviceInfo.getFwVer().equals(ioTDeviceFeatureCache.getFirmwareVersion())) {
            getComponentNegotiation().R0(jf0.a.c()).M0(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.s3
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f71029a.S1((RobotComponent) obj);
                }
            });
        }
    }

    @SuppressLint({"CheckResult"})
    private void doGetDeviceInfo() {
        ze0.q.h0(1).R0(jf0.a.e()).N(new df0.n() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.y3
            @Override // df0.n
            public final boolean test(Object obj) {
                return this.f71082a.q1((Integer) obj);
            }
        }).P(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.a4
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f70858a.r1((Integer) obj);
            }
        }).o0(jf0.a.e()).N0(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.b4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f70867a.s1((RobotBaseDeviceInfo) obj);
            }
        }, new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.c4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f70876a.t1((Throwable) obj);
            }
        });
    }

    private RobotComponent j1(List<ThingComponent> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<ThingComponent> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new RobotComponentBean(it.next()));
        }
        return new RobotComponent(arrayList);
    }

    private RobotBaseDeviceInfo k1(ThingDetail thingDetail, ThingSetting thingSetting, ThingShadowResult thingShadowResult, ThingModel thingModel) {
        if (thingModel != null) {
            ((TPRobotDeviceContext) this.mThingContext).setThingModel(thingModel);
        }
        RobotBaseDeviceInfo robotBaseDeviceInfo = new RobotBaseDeviceInfo(thingDetail, thingSetting, thingShadowResult, thingModel);
        if (robotBaseDeviceInfo.getBatteryPercentage() == -1 && ((TPRobotDeviceContext) this.mThingContext).getRobotDevice() != null && ((TPRobotDeviceContext) this.mThingContext).getRobotDevice().getRobotBaseDeviceInfo() != null) {
            robotBaseDeviceInfo.setBatteryPercentage(((TPRobotDeviceContext) this.mThingContext).getRobotDevice().getRobotBaseDeviceInfo().getBatteryPercentage());
        }
        return robotBaseDeviceInfo;
    }

    private ze0.q<RobotHomePageInfo> l1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Request(Method.GET_DEVICE_INFO, (Object) null));
        arrayList.add(new Request(Method.GET_COMPONENT_LIST, (Object) null));
        Request<MultipleRequest> request = new Request<>(Method.MULTIPLE_REQUEST, new MultipleRequest(arrayList));
        return o0(request, EnumRobotTransportType.LOCAL, true).k(e90.g.i(request)).i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.l4
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotRepository.w1((Response) obj);
            }
        }).q0(new b());
    }

    private ze0.q<RobotBaseDeviceInfo> multiplexingDeviceInfo() {
        return this.f70800k.W0(1L).H(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.v3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f71060a.I1((io.reactivex.disposables.b) obj);
            }
        }).o0(jf0.a.c()).P(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.w3
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotRepository.J1((IoTDataWrapper) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean q1(Integer num) throws Exception {
        return !this.f70801l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t r1(Integer num) throws Exception {
        this.f70801l = true;
        return m1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s1(RobotBaseDeviceInfo robotBaseDeviceInfo) throws Exception {
        this.f70801l = false;
        this.f70800k.onNext(new IoTDataWrapper<>(robotBaseDeviceInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t1(Throwable th2) throws Exception {
        this.f70801l = false;
        this.f70800k.onNext(new IoTDataWrapper<>(th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t u1(Throwable th2) throws Exception {
        return tryRemote(th2) ? this.f70843b.o0(((TPRobotDeviceContext) this.mThingContext).getThingUrl(), ((TPRobotDeviceContext) this.mThingContext).getThingName()) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateLatestIoTDeviceCache(String str, List<RobotComponentBean> list) {
        this.f70803n.P1(((TPRobotDeviceContext) this.mThingContext).getDeviceIdMD5(), xc0.b.i(new w80.b(str, list)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ RobotComponent v1(ThingComponentResult thingComponentResult) throws Exception {
        return j1(thingComponentResult.getComponentList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ RobotHomePageInfo w1(Response response) throws Exception {
        return RobotHomePageInfo.INSTANCE.fromMultipleResponse((MultipleResponse) response.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x1(RobotBaseDeviceInfo robotBaseDeviceInfo) throws Exception {
        ((TPRobotDeviceContext) this.mThingContext).setDataFromThing(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y1(RobotBaseDeviceInfo robotBaseDeviceInfo) throws Exception {
        ALRobotDevice robotDevice = ((TPRobotDeviceContext) this.mThingContext).getRobotDevice();
        if (robotDevice != null) {
            robotDevice.updateIoTDeviceStateOnline();
            if (robotDevice.getLocalIoTDevice() != null) {
                robotDevice.getLocalIoTDevice().updateDeviceRunningInfo(robotBaseDeviceInfo, ((TPRobotDeviceContext) this.mThingContext).isDataFromThing());
            }
        }
        this.mClientManager.b3();
        qz.d.e("RobotRepository#getRobotDeviceInfo", this.mThingContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z1(Throwable th2) throws Exception {
        if (((TPRobotDeviceContext) this.mThingContext).getIoTDevice() != null) {
            ((TPRobotDeviceContext) this.mThingContext).getIoTDevice().setDeviceState(EnumIoTDeviceState.OFFLINE);
            this.mClientManager.b3();
        }
        qz.d.d("RobotRepository#getRobotDeviceInfo", th2, this.mThingContext);
    }

    public void T1() {
        this.mClientManager.b3();
    }

    protected ze0.q<RobotBaseDeviceInfo> U1() {
        return q0(new Request(Method.GET_DEVICE_INFO, (Object) null), RobotBaseDeviceInfo.class, EnumRobotTransportType.LOCAL).k(e90.g.g()).i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.q4
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f71013a.N1((RobotBaseDeviceInfo) obj);
            }
        }).R0(jf0.a.c());
    }

    public ze0.a V1(boolean z11) {
        return ze0.a.e();
    }

    public ze0.q<RobotComponent> getComponentNegotiation() {
        return q0(new Request(Method.GET_COMPONENT_LIST, (Object) null), ThingComponentResult.class, EnumRobotTransportType.LOCAL).k(e90.g.g()).q0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.q3
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f71012a.u1((Throwable) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.r3
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f71021a.v1((ThingComponentResult) obj);
            }
        });
    }

    protected ze0.q<ThingSetting> getThingSetting(final String str, final String str2) {
        return ze0.q.Z(new Callable() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.t3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f71039a.E1();
            }
        }).P(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.u3
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f71047a.G1(str, str2, (Boolean) obj);
            }
        }).R0(jf0.a.c());
    }

    public ze0.q<Boolean> loginDevice() {
        Request request = new Request(Method.GET_DEVICE_INFO, (Object) null);
        return this.f70751a.x(request, com.google.gson.h.class, EnumRobotTransportType.LOCAL, true).k(e90.g.k(request)).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.x3
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotRepository.H1((Response) obj);
            }
        });
    }

    public ze0.q<RobotBaseDeviceInfo> m1() {
        return U1().G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.g4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f70921a.x1((RobotBaseDeviceInfo) obj);
            }
        }).q0(new c()).R0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.h4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f70931a.y1((RobotBaseDeviceInfo) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.i4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f70941a.z1((Throwable) obj);
            }
        });
    }

    protected ze0.q<RobotComponent> n1(String str, String str2) {
        return this.f70843b.o0(((TPRobotDeviceContext) this.mThingContext).getThingUrl(), ((TPRobotDeviceContext) this.mThingContext).getThingName()).i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.e4
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f70901a.A1((ThingComponentResult) obj);
            }
        });
    }

    protected ze0.q<RobotBaseDeviceInfo> o1(String str, String str2) {
        return ze0.q.n1(this.f70843b.p0(str, str2), getThingSetting(str, str2), getThingModelAndShadow(str, str2), new df0.h() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.d4
            @Override // df0.h
            public final Object a(Object obj, Object obj2, Object obj3) {
                return this.f70888a.B1((ThingDetail) obj, (ThingSetting) obj2, (ThingModelShadowResult) obj3);
            }
        });
    }

    protected ze0.q<RobotBaseDeviceInfo> p1(final String str, final String str2) {
        return ze0.q.n1(this.f70843b.p0(str, str2), getThingSetting(str, str2), getThingModelAndShadow(str, str2), new df0.h() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.o4
            @Override // df0.h
            public final Object a(Object obj, Object obj2, Object obj3) {
                return this.f70995a.C1((ThingDetail) obj, (ThingSetting) obj2, (ThingModelShadowResult) obj3);
            }
        }).G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.p4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f71003a.D1(str, str2, (RobotBaseDeviceInfo) obj);
            }
        });
    }

    public ze0.q<Boolean> refreshComponentInfoAndDeviceInfo() {
        ThingDevice thingDevice;
        ThingInfo thingInfo;
        ALRobotDevice ioTDevice = ((TPRobotDeviceContext) this.mThingContext).getIoTDevice();
        if (ioTDevice == null || ioTDevice.getTdpRobotDevice() != null || (thingDevice = ioTDevice.getThingDevice()) == null || (thingInfo = thingDevice.getThingInfo()) == null || thingInfo.getStatus() != 0) {
            return ze0.q.h0(Boolean.valueOf(((TPRobotDeviceContext) this.mThingContext).getIoTDevice() != null && ((TPRobotDeviceContext) this.mThingContext).getIoTDevice().isOnline())).P(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.k4
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f70962a.M1((Boolean) obj);
                }
            }).t0(Boolean.FALSE);
        }
        qb0.a.f("testRobotRepo", "offline error: status=" + thingInfo.getStatus());
        ioTDevice.setDeviceState(EnumIoTDeviceState.OFFLINE);
        qz.d.d("RobotRepository#refreshComponentInfoAndDeviceInfo", new Throwable("非本地设备，ThingInfo.status=0，直接判为离线。"), this.mThingContext);
        return ze0.q.h0(Boolean.FALSE);
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.net.repo.RobotThingBaseRepository
    public ze0.q<Boolean> reset() {
        return super.reset();
    }

    public ze0.q<Boolean> syncComponentInfoAndDeviceInfo() {
        qb0.a.q("RobotRepository", "syncComponentInfoAndDeviceInfo");
        return l1().i0(new a()).A0(1L, new df0.n() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.o3
            @Override // df0.n
            public final boolean test(Object obj) {
                return RobotRepository.O1((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.z3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f71089a.P1((Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.j4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f70950a.Q1((Throwable) obj);
            }
        }).t0(Boolean.FALSE);
    }

    public ze0.a syncDeviceAccount() {
        if (!((TPRobotDeviceContext) this.mThingContext).isOwner()) {
            return ze0.a.e();
        }
        TCAccountBean tCAccountBeanE = ((TPRobotDeviceContext) this.mThingContext).getAccountContext().e();
        return syncDeviceAccount(tCAccountBeanE.getCloudUserName(), tCAccountBeanE.getPassword());
    }

    protected ze0.a syncDeviceAccount(String str, String str2) {
        Request request = new Request(Method.METHOD_ACCOUNT_SYNC, new DeviceAccountParams(new DeviceAccountBean(str, str2)));
        return this.f70751a.w(request, Void.class, EnumRobotTransportType.IOT_REMOTE).k(e90.g.k(request)).i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.p3
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotRepository.R1((Response) obj);
            }
        }).b0();
    }
}

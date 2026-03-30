package com.tplink.iot.viewmodel.home;

import android.annotation.SuppressLint;
import android.app.Application;
import android.net.NetworkInfo;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.cloud.bean.account.result.TopicSubscriptionResult;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.hellotp.features.accountmanagement.electiveconsent.ElectiveConsentType;
import com.tplink.iot.cloud.bean.cloudvideo.result.DowngradeInfoResult;
import com.tplink.iot.cloud.bean.common.AsyncResult;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.regioncode.result.ModifyRegionResult;
import com.tplink.iot.cloud.bean.share.EnumDeviceShareRole;
import com.tplink.iot.cloud.bean.share.EnumDeviceShareStatus;
import com.tplink.iot.cloud.bean.share.result.ShareDeviceResult;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.thing.common.NextEvent;
import com.tplink.iot.cloud.bean.thing.common.ThingNextEvent;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.iot.kasaapprating.tracking.Event;
import com.tplink.iot.model.home.HomeGroupBean;
import com.tplink.iot.model.home.LocalDeviceBean;
import com.tplink.iot.model.notification.NotificationCenterManager;
import com.tplink.iot.privacypolicy.repository.TapoCarePrivacyPolicyRepository;
import com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager;
import com.tplink.iot.weeklyreport.WeeklyReportRepository;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libcloud.bean.CloudConfigMFA;
import com.tplink.libcloud.repository.TCAccountRepository;
import com.tplink.libcloud.repository.TCDeviceRepository;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libiotcloud.bean.cloudvideo.CloudVideoV2;
import com.tplink.libiotcloud.repository.CloudVideoRepository;
import com.tplink.libkasaapi.repository.KasaCloudRepository;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import com.tplink.libtapocameraapi.firmware.FirmwareManager;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentBean;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtpgoogleassistant.repository.OAuthCloudRepository;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.RunShortCutResultBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupBean;
import com.tplink.libtpnetwork.IoTNetwork.repository.DeviceShareRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.GeofencingRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.QuickDiscoveryRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.RegionCodeRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository;
import com.tplink.libtpnetwork.enumerate.EnumHomeState;
import com.tplink.libtpnetwork.enumerate.EnumLoginResult;
import com.tplink.libtpnetwork.enumerate.PrivacyType;
import com.tplink.libtpnetwork.libwss.GoogleAssistantRepository;
import com.tplink.libtpnetwork.libwss.TapoAlexaCloudRepository;
import com.tplink.libtpnetwork.libwss.enumerate.WssAccountBindState;
import com.tplink.libtpnetwork.robotnetwork.bean.ALRobotDevice;
import com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.legalese.impl.LogUserConsentRequest;
import com.tplinkra.legalese.impl.LogUserConsentResponse;
import com.tplinkra.legalese.model.UserConsent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class HomeMainViewModel extends HomeBaseViewModel implements FamilyManagerRepository.s {
    private static int R4 = 8;
    private com.tplink.iot.view.home.dialog.a A;
    private MediatorLiveData<Boolean> A4;
    private QuickDiscoveryRepository B;
    private MediatorLiveData<Boolean> B4;
    private MediatorLiveData<Boolean> C4;
    private MediatorLiveData<Boolean> D4;
    private MediatorLiveData<Boolean> E4;
    private MediatorLiveData<Boolean> F4;
    private MediatorLiveData<Boolean> G4;
    private TapoCarePrivacyPolicyRepository H;
    private final MutableLiveData<p20.a<String>> H4;
    private WeeklyReportRepository I;
    private MutableLiveData<String> I4;
    private MediatorLiveData<Boolean> J4;
    private MutableLiveData<Boolean> K4;
    private GroupRepository L;
    private MutableLiveData<Boolean> L4;
    private RegionCodeRepository M;
    private boolean M1;
    private MutableLiveData<Boolean> M4;
    private MediatorLiveData<Boolean> N4;
    private MutableLiveData<Boolean> O4;
    private com.tplink.hellotp.features.device.deviceportrait.b P;
    private MediatorLiveData<List<String>> P4;
    private GeofenceTriggerManager Q;
    private MutableLiveData<Boolean> Q4;
    private boolean V1;
    private boolean V2;
    private Map<String, LocalDeviceBean> W;
    private List<LocalDeviceBean> X;
    private List<LocalDeviceBean> Y;
    private List<String> Z;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private List<HomeGroupBean> f58335b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private o1.a f58336b2;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private List<HomeGroupBean> f58337i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private io.reactivex.disposables.b f58338i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TCAccountRepository f58339k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private MediatorLiveData<EnumHomeState> f58340m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private MediatorLiveData<List<nt.g>> f58341n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TCDeviceRepository f58342o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private MediatorLiveData<FamilyInfo> f58343o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private DeviceShareRepository f58344p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private Map<String, HomeGroupBean> f58345p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private boolean f58346p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private io.reactivex.disposables.b f58347p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private boolean f58348p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private MediatorLiveData<Boolean> f58349p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private OAuthCloudRepository f58350q;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private MediatorLiveData<List<nt.g>> f58351q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private SmartRepository f58352r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private MediatorLiveData<Boolean> f58353r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private GeofencingRepository f58354s;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private MutableLiveData<Boolean> f58355s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private MediatorLiveData<Boolean> f58356t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private MediatorLiveData<List<SmartInfo>> f58357u4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private CloudVideoRepository f58358v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private boolean f58359v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private io.reactivex.disposables.b f58360v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private boolean f58361v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private MediatorLiveData<ThingNextEvent> f58362v4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private KasaCloudRepository f58363w;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    private SingleLiveEvent<RunShortCutResultBean> f58364w4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TapoAlexaCloudRepository f58365x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private EnumHomeState f58366x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private io.reactivex.disposables.b f58367x2;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private MutableLiveData<Boolean> f58368x4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private GoogleAssistantRepository f58369y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private int f58370y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private io.reactivex.disposables.b f58371y2;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private MediatorLiveData<Boolean> f58372y4;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private NotificationCenterManager f58373z;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    private MediatorLiveData<Boolean> f58374z4;

    class a implements Observer<Boolean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            HomeMainViewModel.this.B4.postValue(bool);
        }
    }

    class a0 implements df0.g<Boolean> {
        a0() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                HomeMainViewModel.this.L4.setValue(Boolean.FALSE);
                return;
            }
            if (HomeMainViewModel.this.W2()) {
                HomeMainViewModel.this.r3();
                HomeMainViewModel.this.L4.postValue(Boolean.TRUE);
            } else {
                HomeMainViewModel.this.L4.setValue(Boolean.TRUE);
                if (HomeMainViewModel.this.f58346p1) {
                    HomeMainViewModel.this.f58361v3 = true;
                }
            }
        }
    }

    class b implements Observer<Boolean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            if (bool != null) {
                xc0.c.b("Home getIoTListFinishEvent", "getIoTListFinishEvent---" + bool);
                HomeMainViewModel.this.C4.postValue(bool);
            }
        }
    }

    class b0 implements df0.l<Boolean, ze0.t<Boolean>> {
        b0() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(@NonNull Boolean bool) throws Exception {
            return bool.booleanValue() ? HomeMainViewModel.this.f58339k.j0() : ze0.q.h0(Boolean.TRUE);
        }
    }

    class c implements Observer<Boolean> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            if (bool != null) {
                xc0.c.b("getAllDeviceInfo", "getDeviceListErrorLiveData---" + bool);
                HomeMainViewModel.this.f58353r4.postValue(bool);
            }
        }
    }

    class c0 implements Observer<FamilyInfo> {
        c0() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable FamilyInfo familyInfo) {
            if (familyInfo != null) {
                HomeMainViewModel.this.x1();
                HomeMainViewModel.this.u();
            }
        }
    }

    class d implements Observer<Boolean> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            if (bool != null) {
                xc0.c.b("getAllDeviceInfo", "mInitIoTDeviceListInfoDoneEvent---" + bool);
                HomeMainViewModel.this.f58359v1 = org.apache.commons.lang.b.d(bool);
                HomeMainViewModel.this.J4.postValue(bool);
                if (HomeMainViewModel.this.M1 && HomeMainViewModel.this.f58346p1) {
                    HomeMainViewModel.this.f58346p1 = false;
                    qb0.a.f("homeLoading", "finish and isHomeVisible");
                    HomeMainViewModel.this.y3(HomeMainViewModel.R4);
                    if (HomeMainViewModel.this.f58361v3) {
                        HomeMainViewModel.this.f58361v3 = false;
                        if (HomeMainViewModel.this.W2()) {
                            HomeMainViewModel.this.r3();
                            HomeMainViewModel.this.L4.postValue(Boolean.TRUE);
                        }
                    }
                }
            }
        }
    }

    class d0 implements df0.g<o1.a> {
        d0() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(o1.a aVar) throws Exception {
            if (aVar == null) {
                return;
            }
            if (HomeMainViewModel.this.f58336b2 == null || ((HomeMainViewModel.this.f58336b2.i() == 0 && aVar.i() == 0) || (HomeMainViewModel.this.f58336b2.i() == 1 && aVar.i() == 1))) {
                HomeMainViewModel.this.f58336b2 = aVar;
                qb0.a.b("initNetworkStateListener connectType = " + aVar.i());
                return;
            }
            HomeMainViewModel.this.f58336b2 = aVar;
            qb0.a.b("initNetworkStateListener connectType = " + HomeMainViewModel.this.f58336b2.i());
            if (aVar.i() == 0) {
                HomeMainViewModel.this.F3(false);
            } else {
                HomeMainViewModel.this.F3(true);
            }
            HomeMainViewModel.this.y3(HomeMainViewModel.R4);
        }
    }

    class e implements Observer<List<TPDiscoverDevice>> {
        e() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<TPDiscoverDevice> list) {
            HomeMainViewModel.this.A.s(list);
        }
    }

    static /* synthetic */ class e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f58384a;

        static {
            int[] iArr = new int[EnumLoginResult.values().length];
            f58384a = iArr;
            try {
                iArr[EnumLoginResult.CLOUD_SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f58384a[EnumLoginResult.LOCAL_SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f58384a[EnumLoginResult.FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    class f implements Observer<List<TPDiscoverDevice>> {
        f() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<TPDiscoverDevice> list) {
            if (list == null || list.isEmpty()) {
                HomeMainViewModel.this.D4.postValue(Boolean.FALSE);
            } else {
                HomeMainViewModel.this.D4.postValue(Boolean.TRUE);
            }
        }
    }

    class f0 implements Observer<List<String>> {
        f0() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<String> list) {
            if (list != null) {
                HomeMainViewModel.this.u();
            }
        }
    }

    class g implements Observer<List<String>> {
        g() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<String> list) {
            HomeMainViewModel.this.P4.postValue(list);
        }
    }

    class g0 implements Observer<List<BaseALIoTDevice>> {
        g0() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<BaseALIoTDevice> list) {
            HomeMainViewModel.this.M3(list);
        }
    }

    class h implements df0.g<Throwable> {
        h() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            HomeMainViewModel.this.f58353r4.postValue(Boolean.TRUE);
            if (HomeMainViewModel.this.f58322b.U1(th2)) {
                xc0.c.c("log out !!! Back to login activity!!!");
                HomeMainViewModel.this.f58322b.k3(EnumLoginResult.FAIL);
                HomeMainViewModel.this.T2();
            }
        }
    }

    class h0 implements Observer<List<GroupInfo>> {
        h0() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<GroupInfo> list) {
            HomeMainViewModel.this.N3(list);
        }
    }

    class i implements df0.l<ze0.q<Object>, ze0.t<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f58391a;

        i(long j11) {
            this.f58391a = j11;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<?> apply(ze0.q<Object> qVar) throws Exception {
            return qVar.q(((long) HomeMainViewModel.R4) - this.f58391a, TimeUnit.SECONDS);
        }
    }

    class i0 implements Observer<Boolean> {
        i0() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            HomeMainViewModel.this.f58374z4.postValue(bool);
            HomeMainViewModel homeMainViewModel = HomeMainViewModel.this;
            homeMainViewModel.R3(bool, (Boolean) homeMainViewModel.f58372y4.getValue());
        }
    }

    class j implements df0.l<ze0.q<Throwable>, ze0.t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f58394a;

        class a implements df0.l<Throwable, ze0.t<Boolean>> {
            a() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ze0.t<Boolean> apply(Throwable th2) throws Exception {
                if (!HomeMainViewModel.this.f58322b.U1(th2)) {
                    return ze0.q.h0(Boolean.TRUE).q(((long) HomeMainViewModel.R4) - j.this.f58394a, TimeUnit.SECONDS);
                }
                xc0.c.c("refresh got cloud exception, stop retry!");
                return ze0.q.L(th2);
            }
        }

        j(long j11) {
            this.f58394a = j11;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(ze0.q<Throwable> qVar) throws Exception {
            return qVar.P(new a());
        }
    }

    class j0 implements Observer<List<SmartInfo>> {
        j0() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<SmartInfo> list) {
            HomeMainViewModel.this.a3(list);
            if (HomeMainViewModel.this.f58354s.L().getValue() != null) {
                if (HomeMainViewModel.this.f58354s.L().getValue().booleanValue() && com.tplink.iot.view.smart.actionsetup.conditionterminal.f.b(AppContext.f64084c) && com.tplink.iot.view.smart.actionsetup.conditionterminal.f.i()) {
                    HomeMainViewModel.this.Q.u(list);
                } else {
                    HomeMainViewModel.this.Q.A();
                }
            }
        }
    }

    class k implements Observer<nt.h> {
        k() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable nt.h hVar) {
            HomeMainViewModel.this.L3(hVar);
        }
    }

    class k0 implements Observer<Boolean> {
        k0() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            HomeMainViewModel.this.f58372y4.postValue(bool);
            HomeMainViewModel homeMainViewModel = HomeMainViewModel.this;
            homeMainViewModel.R3((Boolean) homeMainViewModel.f58374z4.getValue(), bool);
        }
    }

    class l implements df0.l<Long, ze0.t<Boolean>> {
        l() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(Long l11) throws Exception {
            if (HomeMainViewModel.this.f58366x1 == EnumHomeState.ONLINE) {
                xc0.c.c("startHomeListRefreshTimer refreshIoTDeviceListOnlineAll... isWifiConnected=" + HomeMainViewModel.this.t());
                return HomeMainViewModel.this.f58322b.F2(com.tplink.libbaseui.base.core.h.b(), HomeMainViewModel.this.t());
            }
            xc0.c.c("startHomeListRefreshTimer refreshIoTDeviceListOffline... isWifiConnected=" + HomeMainViewModel.this.t());
            return HomeMainViewModel.this.f58322b.E2(com.tplink.libbaseui.base.core.h.b(), HomeMainViewModel.this.t());
        }
    }

    class m implements df0.g<Throwable> {
        m() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            HomeMainViewModel.this.f58362v4.postValue(new ThingNextEvent());
            HomeMainViewModel.this.B3();
        }
    }

    class n implements df0.g<ThingNextEvent> {
        n() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(ThingNextEvent thingNextEvent) throws Exception {
            HomeMainViewModel.this.f58362v4.postValue(thingNextEvent);
            HomeMainViewModel.this.z3(thingNextEvent);
        }
    }

    class o implements df0.g<Throwable> {
        o() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            com.tplink.iot.viewmodel.home.g.g().p(null);
        }
    }

    class p implements df0.g<List<ShareDeviceResult>> {
        p() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<ShareDeviceResult> list) throws Exception {
            com.tplink.iot.viewmodel.home.g.g().p(list);
        }
    }

    class q implements df0.g<Throwable> {
        q() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            HomeMainViewModel.this.u();
            HomeMainViewModel.this.f58356t4.postValue(Boolean.FALSE);
        }
    }

    class r implements df0.a {
        r() {
        }

        @Override // df0.a
        public void run() throws Exception {
            HomeMainViewModel.this.f58355s4.postValue(Boolean.TRUE);
        }
    }

    class s implements Observer<EnumHomeState> {
        s() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable EnumHomeState enumHomeState) {
            qb0.a.d("currentHomeState", "currentHomeState=" + HomeMainViewModel.this.f58366x1 + ", mTPIoTClientManager.getHomeStatusEvent()=" + enumHomeState);
            if (!wb0.b.g(HomeMainViewModel.this.getApplication())) {
                enumHomeState = EnumHomeState.NO_INTERNET;
                qb0.a.f("currentHomeState", "network is unavailable,show tips");
            }
            if (HomeMainViewModel.this.f58366x1 == enumHomeState && HomeMainViewModel.this.f58340m4.getValue() == enumHomeState) {
                return;
            }
            HomeMainViewModel.this.f58366x1 = enumHomeState;
            HomeMainViewModel.this.f58340m4.postValue(enumHomeState);
            qb0.a.d("currentHomeState", "change=" + enumHomeState);
            HomeMainViewModel.this.u();
        }
    }

    class t implements df0.g<io.reactivex.disposables.b> {
        t() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            HomeMainViewModel.this.f58355s4.postValue(null);
        }
    }

    class u implements df0.g<TopicSubscriptionResult> {
        u() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(TopicSubscriptionResult topicSubscriptionResult) {
            if (topicSubscriptionResult == null || topicSubscriptionResult.getTopicSubscription() == null) {
                return;
            }
            Boolean bool = topicSubscriptionResult.getTopicSubscription().get("GlobalMarketing");
            if (bool != null) {
                HomeMainViewModel.this.f58368x4.setValue(bool);
            } else {
                HomeMainViewModel.this.f58368x4.setValue(Boolean.FALSE);
            }
        }
    }

    class v implements df0.l<Boolean, ze0.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f58410a;

        v(boolean z11) {
            this.f58410a = z11;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(@NonNull Boolean bool) throws Exception {
            UserConsent userConsentBuild = UserConsent.builder().consentEntry(f9.a.b(ElectiveConsentType.MARKETING_COMMUNICATIONS, this.f58410a, zd0.a.r())).build();
            LogUserConsentRequest logUserConsentRequest = new LogUserConsentRequest();
            logUserConsentRequest.setUserConsent(userConsentBuild);
            IOTResponse iOTResponseInvoke = ClientFactory.getLegaleseClient().invoke(IOTRequest.builder().withUserContext(td0.c.o(zd0.a.r())).withRequest(logUserConsentRequest).build());
            if (td0.c.q(iOTResponseInvoke)) {
                rh.b.f(AppContext.f64084c).g(((LogUserConsentResponse) iOTResponseInvoke.getData()).getUserConsent());
            }
            return ze0.a.e();
        }
    }

    class w implements df0.g<Long> {
        w() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            HomeMainViewModel.this.x1();
            if (HomeMainViewModel.this.f58360v2 != null) {
                HomeMainViewModel.this.f58360v2.dispose();
            }
        }
    }

    class x implements df0.g<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f58413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ NextEvent f58414b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ThingNextEvent f58415c;

        x(long j11, NextEvent nextEvent, ThingNextEvent thingNextEvent) {
            this.f58413a = j11;
            this.f58414b = nextEvent;
            this.f58415c = thingNextEvent;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            long j11 = this.f58413a;
            if (jCurrentTimeMillis <= j11) {
                this.f58414b.setEndTime((int) (j11 - (System.currentTimeMillis() / 1000)));
                HomeMainViewModel.this.f58362v4.postValue(this.f58415c);
            } else {
                HomeMainViewModel.this.f58362v4.postValue(new ThingNextEvent());
                if (HomeMainViewModel.this.f58367x2 != null) {
                    HomeMainViewModel.this.f58367x2.dispose();
                }
            }
        }
    }

    class y implements df0.g<ModifyRegionResult> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f58417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f58418b;

        y(String str, String str2) {
            this.f58417a = str;
            this.f58418b = str2;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(ModifyRegionResult modifyRegionResult) throws Exception {
            if (modifyRegionResult == null || modifyRegionResult.getCode() == null) {
                return;
            }
            if (modifyRegionResult.getCode().intValue() == 0) {
                r10.d.H0().n1(this.f58417a, this.f58418b);
                r10.d.H0().m1(this.f58417a, false);
                return;
            }
            qb0.a.b("error code: " + modifyRegionResult.getCode() + " error message: " + modifyRegionResult.getMessage());
        }
    }

    class z implements df0.g<Throwable> {
        z() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            HomeMainViewModel.this.L4.postValue(Boolean.FALSE);
        }
    }

    public HomeMainViewModel(@NonNull Application application) {
        super(application);
        this.W = new HashMap();
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.Z = new ArrayList();
        this.f58345p0 = new LinkedHashMap();
        this.f58335b1 = new ArrayList();
        this.f58337i1 = new ArrayList();
        this.f58346p1 = true;
        this.f58359v1 = false;
        this.f58370y1 = 0;
        this.f58338i2 = null;
        this.f58347p2 = null;
        this.f58360v2 = null;
        this.f58367x2 = null;
        this.f58371y2 = null;
        this.V2 = false;
        this.f58348p3 = false;
        this.f58361v3 = false;
        this.f58340m4 = new MediatorLiveData<>();
        this.f58341n4 = new MediatorLiveData<>();
        this.f58343o4 = new MediatorLiveData<>();
        this.f58349p4 = new MediatorLiveData<>();
        this.f58351q4 = new MediatorLiveData<>();
        this.f58353r4 = new MediatorLiveData<>();
        this.f58355s4 = new MutableLiveData<>();
        this.f58356t4 = new MediatorLiveData<>();
        this.f58357u4 = new MediatorLiveData<>();
        this.f58362v4 = new MediatorLiveData<>();
        this.f58364w4 = new SingleLiveEvent<>();
        this.f58368x4 = new MutableLiveData<>();
        this.f58372y4 = new MediatorLiveData<>();
        this.f58374z4 = new MediatorLiveData<>();
        this.A4 = new MediatorLiveData<>();
        this.B4 = new MediatorLiveData<>();
        this.C4 = new MediatorLiveData<>();
        this.D4 = new MediatorLiveData<>();
        this.E4 = new MediatorLiveData<>();
        this.F4 = new MediatorLiveData<>();
        this.G4 = new MediatorLiveData<>();
        this.H4 = new MutableLiveData<>();
        this.I4 = new MutableLiveData<>();
        this.J4 = new MediatorLiveData<>();
        this.K4 = new MutableLiveData<>();
        this.L4 = new MutableLiveData<>();
        this.M4 = new MutableLiveData<>();
        this.N4 = new MediatorLiveData<>();
        this.O4 = new MutableLiveData<>();
        this.P4 = new MediatorLiveData<>();
        this.Q4 = new MutableLiveData<>();
        zp.a aVarG = u10.a.g();
        this.f58339k = (TCAccountRepository) s7.b.a(aVarG, TCAccountRepository.class);
        this.f58352r = (SmartRepository) s7.b.a(aVarG, SmartRepository.class);
        this.f58354s = (GeofencingRepository) s7.b.a(aVarG, GeofencingRepository.class);
        this.f58342o = (TCDeviceRepository) s7.b.a(aVarG, TCDeviceRepository.class);
        this.f58344p = (DeviceShareRepository) s7.b.a(aVarG, DeviceShareRepository.class);
        this.f58358v = (CloudVideoRepository) s7.b.a(aVarG, CloudVideoRepository.class);
        this.f58373z = (NotificationCenterManager) s7.b.a(aVarG, NotificationCenterManager.class);
        this.f58350q = (OAuthCloudRepository) s7.b.a(aVarG, OAuthCloudRepository.class);
        this.f58363w = (KasaCloudRepository) s7.b.a(aVarG, KasaCloudRepository.class);
        this.f58365x = (TapoAlexaCloudRepository) s7.b.c(aVarG).a(TapoAlexaCloudRepository.class);
        this.f58369y = (GoogleAssistantRepository) s7.b.c(aVarG).a(GoogleAssistantRepository.class);
        this.B = (QuickDiscoveryRepository) s7.b.a(aVarG, QuickDiscoveryRepository.class);
        this.H = (TapoCarePrivacyPolicyRepository) s7.b.a(aVarG, TapoCarePrivacyPolicyRepository.class);
        this.I = (WeeklyReportRepository) s7.b.a(aVarG, WeeklyReportRepository.class);
        this.L = (GroupRepository) s7.b.a(aVarG, GroupRepository.class);
        this.M = (RegionCodeRepository) s7.b.a(aVarG, RegionCodeRepository.class);
        this.P = new com.tplink.hellotp.features.device.deviceportrait.b(application);
        this.A = com.tplink.iot.view.home.dialog.a.g();
        this.Q = GeofenceTriggerManager.INSTANCE.a(application);
        k2();
        EnumHomeState enumHomeStateJ2 = j2();
        this.f58366x1 = enumHomeStateJ2;
        this.f58340m4.postValue(enumHomeStateJ2);
        qb0.a.d("currentHomeState", "initCurrentHomeState=" + this.f58366x1);
        this.f58351q4.addSource(this.f58326f.d(), new k());
        this.f58340m4.addSource(this.f58322b.q1(), new s());
        this.f58343o4.addSource(this.f58323c.i0(), new c0());
        this.f58343o4.addSource(this.f58323c.g0(), new f0());
        this.f58341n4.addSource(this.f58322b.Q0(), new g0());
        this.f58341n4.addSource(this.L.J(), new h0());
        this.f58341n4.addSource(this.f58322b.D1(), new Observer() { // from class: com.tplink.iot.viewmodel.home.d0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f58476a.X0((List) obj);
            }
        });
        this.A4.addSource(this.f58322b.O1(), new i0());
        this.f58357u4.addSource(this.f58352r.l0(), new j0());
        this.A4.addSource(this.f58326f.e(), new k0());
        this.B4.addSource(this.f58373z.F(), new a());
        this.C4.addSource(this.f58321a.w(), new b());
        this.f58353r4.addSource(this.f58321a.u(), new c());
        this.J4.addSource(this.f58321a.v(), new d());
        this.F4.removeSource(this.f58321a.x());
        this.F4.addSource(this.f58321a.x(), new Observer() { // from class: com.tplink.iot.viewmodel.home.e0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f58478a.J2((Boolean) obj);
            }
        });
        this.E4.removeSource(this.f58322b.G1());
        this.E4.addSource(this.f58322b.G1(), new Observer() { // from class: com.tplink.iot.viewmodel.home.f0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f58479a.K2((Boolean) obj);
            }
        });
        P1().removeSource(this.B.q());
        P1().addSource(this.B.q(), new e());
        this.D4.addSource(this.B.o(), new f());
        if (!com.tplink.libbaseui.base.core.m.i()) {
            M1().removeSource(this.f58358v.v0());
            M1().addSource(this.f58358v.v0(), new Observer() { // from class: com.tplink.iot.viewmodel.home.p
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f58532a.L2((DowngradeInfoResult) obj);
                }
            });
        }
        this.f58326f.f();
        this.f58323c.i1(this);
        this.N4.addSource(this.f58339k.m0(), new Observer() { // from class: com.tplink.iot.viewmodel.home.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f58533a.M2((r10.b) obj);
            }
        });
        this.N4.addSource(this.f58339k.X(), new Observer() { // from class: com.tplink.iot.viewmodel.home.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f58534a.N2((Integer) obj);
            }
        });
        this.P4.addSource(this.f58322b.F1(), new g());
        S0(aVarG);
    }

    private void A3() {
        io.reactivex.disposables.b bVar = this.f58338i2;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        this.f58338i2.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C2(FamilyInfo familyInfo) throws Exception {
        u();
        this.f58356t4.postValue(Boolean.TRUE);
    }

    private void C3() {
        io.reactivex.disposables.b bVar = this.f58347p2;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        this.f58347p2.dispose();
    }

    private void D1() {
        this.f58373z.z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D2(io.reactivex.disposables.b bVar) throws Exception {
        this.K4.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E2(Boolean bool) throws Exception {
        Integer numP = this.H.p(PrivacyType.WEEKLY_REPORT);
        if (numP == null) {
            numP = 0;
        }
        this.I4.postValue(numP.intValue() == 1 ? "privacy_for_coming_later" : "privacy_for_weekly_report");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F2(Throwable th2) throws Exception {
        this.I4.postValue("");
        qb0.a.e("getAgreementStatus failed: " + th2.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F3(boolean z11) {
        if (z11) {
            R4 = 8;
        } else {
            R4 = 30;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ CloudVideoV2 G2(CloudVideoV2 cloudVideoV2) throws Exception {
        if (cloudVideoV2 == null) {
            return null;
        }
        return cloudVideoV2;
    }

    private ze0.a G3(String str, List<String> list) {
        return this.f58323c.u1(str, list).G(jf0.a.c());
    }

    private void H1() {
        List<BaseALIoTDevice> value = this.f58322b.Q0().getValue();
        if (value == null || value.isEmpty()) {
            return;
        }
        for (BaseALIoTDevice baseALIoTDevice : value) {
            if (baseALIoTDevice instanceof ALRobotDevice) {
                ((RobotDetailRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.d(TPIoTClientManager.I1(baseALIoTDevice.getDeviceIdMD5()), RobotDetailRepository.class)).H3();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H2() throws Exception {
        this.f58323c.f0();
        this.f58323c.Y();
    }

    private void H3() {
        this.Z.clear();
        List<String> listH0 = this.f58323c.h0();
        if (listH0 != null) {
            this.Z.addAll(listH0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t I2(CameraSettingRepository cameraSettingRepository, CameraComponent cameraComponent) throws Exception {
        ArrayList arrayList = new ArrayList();
        Iterator<ComponentBean> it = cameraComponent.getComponentList().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ComponentBean next = it.next();
            if (ComponentType.SD_CARD.getComponentName().equals(next.getName())) {
                arrayList.add(next);
                break;
            }
        }
        return cameraSettingRepository.B0(new CameraComponent(arrayList));
    }

    private void I3(@NonNull final List<String> list) {
        if (p() == null || p().getId() == null || list.isEmpty()) {
            return;
        }
        G3(p().getId(), list).l(new df0.a() { // from class: com.tplink.iot.viewmodel.home.o
            @Override // df0.a
            public final void run() throws Exception {
                this.f58529a.S2(list);
            }
        }).m(new df0.g() { // from class: com.tplink.iot.viewmodel.home.x
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58540a.R2((Throwable) obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J2(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        T2();
    }

    private void J3(@Nullable List<String> list) {
        String str;
        if (v2()) {
            ArrayList arrayList = new ArrayList();
            if (list != null && !list.isEmpty()) {
                arrayList.addAll(list);
            }
            ArrayList<String> arrayList2 = new ArrayList(this.Z);
            if (arrayList2.isEmpty()) {
                i2();
                for (nt.g gVar : X1()) {
                    if (gVar instanceof LocalDeviceBean) {
                        str = "Device-" + ((LocalDeviceBean) gVar).d();
                    } else if (gVar instanceof HomeGroupBean) {
                        str = "Group-" + ((HomeGroupBean) gVar).d();
                    } else {
                        str = null;
                    }
                    if ((TextUtils.isEmpty(str) || arrayList.contains(str)) ? false : true) {
                        arrayList.add(str);
                    }
                }
            } else {
                for (String str2 : arrayList2) {
                    if ((TextUtils.isEmpty(str2) || arrayList.contains(str2)) ? false : true) {
                        arrayList.add(str2);
                    }
                }
            }
            qb0.a.q("HomeSort", "updateDeviceGroupCommonSortList commonSortIds: " + xc0.b.k(arrayList));
            I3(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K2(Boolean bool) {
        this.E4.postValue(bool);
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        y00.b.f92962a.W();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L2(DowngradeInfoResult downgradeInfoResult) {
        if (downgradeInfoResult != null) {
            if (downgradeInfoResult.getDowngradeToHandle() == null) {
                w10.c.y0(0);
                qb0.a.j("set downgrade showed times 0");
            } else if (downgradeInfoResult.getDowngradeToHandle().getDowngradeTimestamp() != w10.c.n()) {
                w10.c.y0(0);
                w10.c.x0(downgradeInfoResult.getDowngradeToHandle().getDowngradeTimestamp());
                qb0.a.j("set downgrade showed times 0 && update local timestamp");
            }
            if (downgradeInfoResult.getDowngradeHandled() == null && downgradeInfoResult.getDowngradeToHandle() == null) {
                return;
            }
            qb0.a.j("post downgrade showTip");
            this.A.q(nt.f.a(downgradeInfoResult));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L3(nt.h hVar) {
        if (hVar == null) {
            return;
        }
        com.tplink.iot.viewmodel.home.h.c(this.W, hVar.a());
        i2();
        if (hVar.b()) {
            this.f58351q4.postValue(X1());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M2(r10.b bVar) {
        V0();
        g3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M3(List<BaseALIoTDevice> list) {
        EnumHomeState value = this.f58322b.q1().getValue();
        if (this.W.isEmpty()) {
            this.f58326f.h();
        }
        com.tplink.iot.viewmodel.home.h.a(this.W, list);
        P3();
        if (value == EnumHomeState.ONLINE) {
            this.f58326f.n(new ArrayList(this.W.values()));
        }
        u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N2(Integer num) {
        V0();
        g3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N3(List<GroupInfo> list) {
        com.tplink.iot.viewmodel.home.h.b(this.f58345p0, list);
        P3();
        u();
    }

    private void P3() {
        Iterator<HomeGroupBean> it = this.f58345p0.values().iterator();
        while (it.hasNext()) {
            GroupBean groupBeanH = it.next().h();
            if (groupBeanH != null) {
                groupBeanH.setGroupState(g80.e.l(groupBeanH));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R2(Throwable th2) throws Exception {
        H3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R3(Boolean bool, Boolean bool2) {
        this.A4.postValue(Boolean.valueOf((bool != null && bool.booleanValue()) || (bool2 != null && bool2.booleanValue())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S2(List list) throws Exception {
        this.Z.clear();
        this.Z.addAll(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean W2() {
        CloudConfigMFA cloudConfigMFA = (CloudConfigMFA) xc0.b.b(r10.d.H0().z(this.f58339k.d0().getCloudUserName()), CloudConfigMFA.class);
        long jLongValue = (cloudConfigMFA == null || cloudConfigMFA.getDetail() == null || cloudConfigMFA.getDetail().get2faGuideInterval() == null) ? 0L : cloudConfigMFA.getDetail().get2faGuideInterval().longValue();
        return !r10.d.H0().y() || (jLongValue > 0 && System.currentTimeMillis() - r10.d.H0().o0() > jLongValue * 1000 && h2());
    }

    private List<nt.g> X1() {
        return this.Z.isEmpty() ? Z1() : Y1();
    }

    private List<nt.g> Y1() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f58337i1);
        arrayList.addAll(this.Y);
        com.tplink.iot.viewmodel.home.j.l(arrayList, this.Z);
        return arrayList;
    }

    private List<nt.g> Z1() {
        ArrayList arrayList = new ArrayList(this.Y);
        com.tplink.iot.viewmodel.home.j.m(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f58337i1);
        com.tplink.iot.viewmodel.home.j.i(arrayList2);
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList3.addAll(arrayList);
        return arrayList3;
    }

    private void Z2() {
        if (this.f58359v1) {
            this.f58327g.R();
        }
    }

    private void a1() {
        Boolean value = com.tplink.iot.viewmodel.home.g.g().e().getValue();
        if (value == null || !value.booleanValue()) {
            this.f58344p.r(EnumDeviceShareStatus.READY.name(), EnumDeviceShareRole.SHARER.getName(), null).G(new p()).E(new o()).L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a3(List<SmartInfo> list) {
        if (list == null || list.isEmpty()) {
            this.f58357u4.postValue(new ArrayList());
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (SmartInfo smartInfo : list) {
            if (smartInfo != null && smartInfo.getTriggerSetting() != null && smartInfo.getTriggerSetting().isManual()) {
                arrayList.add(smartInfo);
            }
        }
        this.f58357u4.postValue(arrayList);
    }

    private void b3() {
        List<ALCameraDevice> value = this.f58322b.a1().getValue();
        if (value == null || value.isEmpty()) {
            return;
        }
        Iterator<ALCameraDevice> it = value.iterator();
        while (it.hasNext()) {
            ((CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(it.next().getDeviceIdMD5(), CommonCameraRepository.class)).b2();
        }
    }

    private void e3() {
        if (this.f58359v1 && v2()) {
            this.f58352r.p0().L0();
            x1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f2, reason: merged with bridge method [inline-methods] */
    public void O2(AsyncResult asyncResult, String str) {
        RunShortCutResultBean runShortCutResultBeanA = com.tplink.iot.view.smart.utils.h.A(asyncResult, str);
        SmartInfo smartInfoH0 = this.f58352r.h0(str);
        if (smartInfoH0 != null) {
            runShortCutResultBeanA.setSmartName(smartInfoH0.getName());
        }
        this.f58364w4.postValue(runShortCutResultBeanA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g2, reason: merged with bridge method [inline-methods] */
    public void P2(Throwable th2, String str) {
        if (th2 instanceof IoTCloudException) {
            this.f58364w4.postValue(new RunShortCutResultBean(str, ((IoTCloudException) th2).getCode()));
        } else {
            this.f58364w4.postValue(new RunShortCutResultBean(str, -1));
        }
    }

    private boolean h2() {
        List<BaseALIoTDevice> value = this.f58322b.Q0().getValue();
        if (value != null && value.size() != 0) {
            for (BaseALIoTDevice baseALIoTDevice : value) {
                if ((baseALIoTDevice instanceof ALKasaDevice) && ((ALKasaDevice) baseALIoTDevice).isKasaCamera()) {
                    return true;
                }
            }
        }
        return false;
    }

    private void i2() {
        H3();
        this.f58370y1 = 0;
        this.X.clear();
        this.f58335b1.clear();
        this.Y.clear();
        this.f58337i1.clear();
        for (LocalDeviceBean localDeviceBean : this.W.values()) {
            if (localDeviceBean != null && localDeviceBean.g() != null) {
                if (r(localDeviceBean)) {
                    this.X.add(localDeviceBean);
                }
                if (p2(localDeviceBean)) {
                    this.Y.add(localDeviceBean);
                }
                if (o2(localDeviceBean)) {
                    this.f58370y1++;
                }
            }
        }
        for (HomeGroupBean homeGroupBean : this.f58345p0.values()) {
            if (homeGroupBean != null && homeGroupBean.h() != null) {
                if (s(homeGroupBean)) {
                    this.f58335b1.add(homeGroupBean);
                }
                if (q2(homeGroupBean)) {
                    this.f58337i1.add(homeGroupBean);
                }
            }
        }
    }

    private EnumHomeState j2() {
        EnumLoginResult enumLoginResultP1 = this.f58322b.p1();
        qb0.a.d("initCurrentHomeState", "HomeMainViewModel=" + enumLoginResultP1);
        if (enumLoginResultP1 == null) {
            return EnumHomeState.ONLINE;
        }
        int i11 = e0.f58384a[enumLoginResultP1.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? EnumHomeState.NO_INTERNET : EnumHomeState.NO_INTERNET : EnumHomeState.LOCAL_OFFLINE : EnumHomeState.ONLINE;
    }

    @SuppressLint({"CheckResult"})
    private void k2() {
        F3(t());
        o1.d.a(AppContext.f64084c).R0(jf0.a.c()).N(o1.b.b(NetworkInfo.State.CONNECTED)).N(o1.b.c(0, 1)).o0(bf0.a.a()).M0(new d0());
    }

    private boolean m2(LocalDeviceBean localDeviceBean) {
        BaseALIoTDevice baseALIoTDeviceG = localDeviceBean.g();
        if ((baseALIoTDeviceG instanceof ALCameraDevice) && baseALIoTDeviceG.isTapoCamera()) {
            return true;
        }
        if (baseALIoTDeviceG instanceof ALKasaDevice) {
            return ((ALKasaDevice) baseALIoTDeviceG).isKasaCamera();
        }
        return false;
    }

    private void n3() {
        if (this.f58359v1) {
            y3(0L);
        } else {
            this.f58353r4.postValue(Boolean.TRUE);
        }
    }

    private boolean o2(LocalDeviceBean localDeviceBean) {
        return m2(localDeviceBean) && r(localDeviceBean);
    }

    private boolean p2(LocalDeviceBean localDeviceBean) {
        return this.f58323c.s0(localDeviceBean.u(), localDeviceBean.r(), localDeviceBean.n(), localDeviceBean.i());
    }

    private boolean q2(HomeGroupBean homeGroupBean) {
        return this.f58323c.t0(homeGroupBean.j(), homeGroupBean.g());
    }

    private void v1() {
        if (this.f58359v1 && v2()) {
            this.f58323c.a0().B(new df0.a() { // from class: com.tplink.iot.viewmodel.home.c0
                @Override // df0.a
                public final void run() throws Exception {
                    this.f58470a.H2();
                }
            }).L0();
            this.L.F().L0();
            this.f58352r.p0().L0();
            this.f58354s.K(com.tplink.libbaseui.base.core.h.f64140b).C();
            if (com.tplink.libbaseui.base.core.m.i()) {
                return;
            }
            this.f58358v.g0().L0();
            this.f58358v.B0().L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x1() {
        if (!v2() || p() == null || p().getId() == null) {
            return;
        }
        this.f58324d.a0(p().getId()).o0(bf0.a.a()).G(new n()).E(new m()).L0();
    }

    private boolean x2(List list) {
        return list == null || list.isEmpty();
    }

    private void x3(ThingNextEvent thingNextEvent, long j11) {
        io.reactivex.disposables.b bVar = this.f58367x2;
        if (bVar != null) {
            bVar.dispose();
        }
        this.f58367x2 = ze0.q.c0(0L, 1L, TimeUnit.SECONDS).G(new x(j11, thingNextEvent.getNextEvent(), thingNextEvent)).L0();
    }

    private boolean y2() {
        return (this.f58339k.X().getValue() != null && this.f58339k.X().getValue().intValue() == 1) && !(this.f58339k.m0().getValue() != null ? org.apache.commons.lang.b.d(this.f58339k.m0().getValue().c()) : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y3(long j11) {
        A3();
        this.f58338i2 = ze0.q.f1(j11, TimeUnit.SECONDS).P(new l()).D0(new j(j11)).x0(new i(j11)).E(new h()).L0();
    }

    private boolean z2() {
        return w10.c.a() && !this.f58348p3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z3(com.tplink.iot.cloud.bean.thing.common.ThingNextEvent r10) {
        /*
            r9 = this;
            r9.B3()
            if (r10 == 0) goto L6f
            com.tplink.iot.cloud.bean.thing.common.NextEvent r0 = r10.getNextEvent()
            if (r0 != 0) goto Lc
            goto L6f
        Lc:
            com.tplink.iot.cloud.bean.thing.common.NextEvent r0 = r10.getNextEvent()
            int r1 = r0.getType()
            r2 = 1
            r3 = 0
            if (r1 != r2) goto L1f
            int r10 = r0.getStartTime()
        L1d:
            long r0 = (long) r10
            goto L47
        L1f:
            int r1 = r0.getType()
            r2 = 3
            if (r1 != r2) goto L36
            int r10 = r0.getEndTime()
            if (r10 == 0) goto L31
            int r10 = r0.getEndTime()
            goto L1d
        L31:
            int r10 = r0.getStartTime()
            goto L1d
        L36:
            int r1 = r0.getType()
            r2 = 2
            if (r1 != r2) goto L46
            int r0 = r0.getStartTime()
            long r0 = (long) r0
            r9.x3(r10, r0)
            goto L47
        L46:
            r0 = r3
        L47:
            long r5 = java.lang.System.currentTimeMillis()
            r7 = 1000(0x3e8, double:4.94E-321)
            long r5 = r5 / r7
            long r0 = r0 - r5
            int r10 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r10 <= 0) goto L65
            java.util.concurrent.TimeUnit r10 = java.util.concurrent.TimeUnit.SECONDS
            ze0.q r10 = ze0.q.f1(r0, r10)
            com.tplink.iot.viewmodel.home.HomeMainViewModel$w r0 = new com.tplink.iot.viewmodel.home.HomeMainViewModel$w
            r0.<init>()
            io.reactivex.disposables.b r10 = r10.M0(r0)
            r9.f58360v2 = r10
            goto L6f
        L65:
            androidx.lifecycle.MediatorLiveData<com.tplink.iot.cloud.bean.thing.common.ThingNextEvent> r10 = r9.f58362v4
            com.tplink.iot.cloud.bean.thing.common.ThingNextEvent r0 = new com.tplink.iot.cloud.bean.thing.common.ThingNextEvent
            r0.<init>()
            r10.postValue(r0)
        L6f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.viewmodel.home.HomeMainViewModel.z3(com.tplink.iot.cloud.bean.thing.common.ThingNextEvent):void");
    }

    @Override // com.tplink.iot.viewmodel.home.HomeBaseViewModel
    public void A(List<nt.g> list) {
        super.A(list);
        if (x2(list)) {
            return;
        }
        e3();
    }

    public MediatorLiveData<Boolean> A1() {
        return this.A4;
    }

    public boolean A2(String str) {
        return this.f58352r.R0(str);
    }

    public MutableLiveData<Boolean> B1() {
        return this.L4;
    }

    public boolean B2() {
        return this.A.b();
    }

    public void B3() {
        io.reactivex.disposables.b bVar = this.f58360v2;
        if (bVar != null) {
            bVar.dispose();
        }
        io.reactivex.disposables.b bVar2 = this.f58367x2;
        if (bVar2 != null) {
            bVar2.dispose();
        }
    }

    public MutableLiveData<Boolean> C1() {
        return this.M4;
    }

    public void D3() {
        this.A.f();
    }

    public MediatorLiveData<Boolean> E1() {
        return this.B4;
    }

    public void E3(String str, String str2, String str3) {
        this.f58339k.i1(str, str2, str3).G(jf0.a.c()).u(bf0.a.a()).C();
    }

    public MediatorLiveData<List<String>> F1() {
        return this.P4;
    }

    public LiveData<Boolean> G1() {
        return this.E4;
    }

    @Override // com.tplink.iot.viewmodel.home.HomeBaseViewModel
    protected void I() {
        this.f58326f.o(new ArrayList(this.W.values()), true);
    }

    public MediatorLiveData<Boolean> I1() {
        return this.G4;
    }

    public SingleLiveEvent<RunShortCutResultBean> J1() {
        return this.f58364w4;
    }

    public ze0.q<Boolean> K1(String str) {
        final CameraSettingRepository cameraSettingRepository = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, CameraSettingRepository.class);
        return ze0.q.h0((CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, CommonCameraRepository.class)).P(new lp.n()).P(new df0.l() { // from class: com.tplink.iot.viewmodel.home.w
            @Override // df0.l
            public final Object apply(Object obj) {
                return HomeMainViewModel.I2(cameraSettingRepository, (CameraComponent) obj);
            }
        });
    }

    @SuppressLint({"CheckResult"})
    public void K3(List<nt.g> list) {
        qb0.a.q("HomeSort", "updateDeviceGroupOrder");
        ArrayList arrayList = new ArrayList();
        for (nt.g gVar : list) {
            if (gVar instanceof LocalDeviceBean) {
                LocalDeviceBean localDeviceBean = (LocalDeviceBean) gVar;
                if (p2(localDeviceBean)) {
                    arrayList.add("Device-" + localDeviceBean.d());
                }
            } else if (gVar instanceof HomeGroupBean) {
                HomeGroupBean homeGroupBean = (HomeGroupBean) gVar;
                if (q2(homeGroupBean)) {
                    arrayList.add("Group-" + homeGroupBean.d());
                }
            }
        }
        I3(arrayList);
    }

    public MediatorLiveData<List<SmartInfo>> L1() {
        return this.f58357u4;
    }

    public MediatorLiveData<nt.f> M1() {
        return this.A.i();
    }

    public MutableLiveData<Boolean> N1() {
        return this.K4;
    }

    public LiveData<Boolean> O1() {
        return this.A.j();
    }

    public void O3(String str, boolean z11) {
        HashMap map = new HashMap();
        map.put("GlobalMarketing", Boolean.valueOf(z11));
        this.f58339k.t1(str, "NBU", map).G(jf0.a.c()).u(bf0.a.a()).C();
    }

    public MediatorLiveData<List<TPDiscoverDevice>> P1() {
        return this.A.k();
    }

    public void Q0() {
        this.A.a();
    }

    public MediatorLiveData<Boolean> Q1() {
        return this.A.l();
    }

    public void Q3(boolean z11) {
        ze0.q.h0(Boolean.valueOf(z11)).T(new v(z11)).G(jf0.a.c()).C();
    }

    @SuppressLint({"CheckResult"})
    public void R0(String str) {
        this.f58323c.R(str).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.iot.viewmodel.home.b0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58465a.C2((FamilyInfo) obj);
            }
        }).E(new q()).L0();
    }

    public MediatorLiveData<Boolean> R1() {
        return this.f58374z4;
    }

    public MutableLiveData<Boolean> S1() {
        return this.O4;
    }

    public boolean T0() {
        String cloudUserName = u10.a.g().e().getCloudUserName();
        if (TextUtils.isEmpty(cloudUserName)) {
            return false;
        }
        boolean zM = r10.d.H0().M(cloudUserName);
        if (!zM) {
            if (!com.tplink.iot.Utils.o.b(this.f58322b.D1().getValue())) {
                zM = true;
            }
            r10.d.H0().u1(cloudUserName, zM);
        }
        return zM;
    }

    public MutableLiveData<Boolean> T1() {
        return this.N4;
    }

    public void T2() {
        this.f58322b.r2().G(jf0.a.c()).o(new t()).k(new r()).C();
    }

    public void U0() {
        TapoCarePrivacyPolicyRepository tapoCarePrivacyPolicyRepository = this.H;
        if (tapoCarePrivacyPolicyRepository == null) {
            return;
        }
        tapoCarePrivacyPolicyRepository.l(PrivacyType.WEEKLY_REPORT).H(new df0.g() { // from class: com.tplink.iot.viewmodel.home.y
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58541a.D2((io.reactivex.disposables.b) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.home.z
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58542a.E2((Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.home.a0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58460a.F2((Throwable) obj);
            }
        }).L0();
    }

    public LiveData<Boolean> U1() {
        return this.A.m();
    }

    public void U2() {
        List<BaseALIoTDevice> value;
        if (g80.q.a() || (value = this.f58322b.Q0().getValue()) == null) {
            return;
        }
        g80.q.c(value);
    }

    public void V0() {
        if (r10.d.H0().y() && !w10.c.a()) {
            if (y2()) {
                this.O4.postValue(Boolean.TRUE);
            } else {
                this.O4.postValue(Boolean.FALSE);
            }
        }
    }

    public LiveData<Integer> V1() {
        return this.A.n();
    }

    public void V2(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        this.M.g(str2).R0(jf0.a.c()).o0(bf0.a.a()).G(new y(str, str2)).L0();
    }

    public void W0() {
        this.f58339k.n0(com.tplink.libbaseui.base.core.h.f64139a, "cloudUserName", "MFAStatus").R0(jf0.a.c()).P(new b0()).G(new a0()).E(new z()).L0();
    }

    public LiveData<TCAccountBean> W1() {
        return this.f58339k.s0();
    }

    public void X2() {
        this.M1 = false;
        A3();
        C3();
        LiveMediaAPI.onDetectPipePause();
    }

    public void Y0() {
        this.V1 = true;
    }

    public void Y2() {
        List<BaseALIoTDevice> value;
        this.M1 = true;
        this.V1 = false;
        n3();
        v1();
        if (!com.tplink.libbaseui.base.core.m.i()) {
            a1();
        }
        D1();
        LiveMediaAPI.onDetectPipeResume();
        V0();
        g3();
        if (!com.tplink.libbaseui.base.core.m.i() || (value = this.f58322b.Q0().getValue()) == null || value.isEmpty()) {
            return;
        }
        xr.a.a().g(Event.DEVICE_INSTALL_DATE_EVENT, Long.valueOf(System.currentTimeMillis()));
    }

    public LiveData<Boolean> Z0() {
        return this.A.h();
    }

    public LiveData<TCAccountBean> a2() {
        return this.f58339k.V();
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository.s
    public void b(@NonNull List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add("Device-" + it.next());
        }
        J3(arrayList);
    }

    public List<FamilyInfo> b1() {
        return this.f58323c.X();
    }

    public MutableLiveData<Boolean> b2() {
        return this.f58352r.M0();
    }

    public BaseALIoTDevice c1(String str) {
        return this.f58322b.s1(str);
    }

    public MediatorLiveData<ThingNextEvent> c2() {
        return this.f58362v4;
    }

    public void c3() {
        if (this.f58359v1) {
            this.f58322b.B2(t()).L0();
        }
    }

    public MediatorLiveData<Boolean> d1() {
        return this.f58356t4;
    }

    public MutableLiveData<Boolean> d2() {
        return this.f58368x4;
    }

    public void d3() {
        if (this.f58359v1) {
            y3(0L);
        }
    }

    public MutableLiveData<Boolean> e1() {
        return this.Q4;
    }

    public void e2(int i11, List<nt.g> list) {
        nt.g gVar = list.get(i11);
        if (gVar instanceof LocalDeviceBean) {
            LocalDeviceBean localDeviceBean = (LocalDeviceBean) gVar;
            localDeviceBean.z(false);
            D(false, localDeviceBean.l());
        }
    }

    public ze0.q<CloudVideoV2> f1(String str, String str2) {
        return this.f58358v.q0(str, str2).i0(new df0.l() { // from class: com.tplink.iot.viewmodel.home.s
            @Override // df0.l
            public final Object apply(Object obj) {
                return HomeMainViewModel.G2((CloudVideoV2) obj);
            }
        }).E(new bb.d());
    }

    public void f3() {
        b3();
        n3();
        v1();
        Z2();
        qz.d.k("HomeMainViewModel#refreshHomeList");
    }

    public g20.m g1(String str) {
        FirmwareManager firmwareManager = this.f58327g;
        if (firmwareManager != null) {
            return firmwareManager.y(str);
        }
        return null;
    }

    public void g3() {
        if (this.V2 || !z2()) {
            this.N4.postValue(Boolean.FALSE);
        } else {
            this.N4.postValue(Boolean.valueOf(y2()));
        }
    }

    public LiveData<Boolean> h1() {
        return this.f58353r4;
    }

    public void h3() {
        n3();
        v1();
        H1();
        qz.d.k("HomeMainViewModel#refreshRobotInfo");
    }

    public LiveData<p20.a<BaseALIoTDevice>> i1() {
        return this.f58322b.l1();
    }

    public void i3() {
        this.f58352r.p0().L0();
    }

    public MediatorLiveData<List<nt.g>> j1() {
        return this.f58351q4;
    }

    public void j3() {
        if (this.f58359v1) {
            this.f58322b.H2().L0();
        }
    }

    public LiveData<Boolean> k1() {
        return this.D4;
    }

    public void k3(List<nt.g> list) {
        this.f58326f.i(list, true);
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository.s
    public void l(@NonNull List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add("Group-" + it.next());
        }
        J3(arrayList);
    }

    public void l1() {
        this.f58358v.u0().L0();
    }

    public boolean l2() {
        if (!v2()) {
            List<LocalDeviceBean> list = this.X;
            return list == null || list.isEmpty();
        }
        List<LocalDeviceBean> list2 = this.X;
        boolean z11 = list2 == null || list2.isEmpty();
        List<HomeGroupBean> list3 = this.f58335b1;
        return z11 && (list3 == null || list3.isEmpty());
    }

    public void l3() {
        this.f58326f.j();
    }

    public void m1(String str) {
        this.f58339k.u0(str, "NBU").R0(jf0.a.c()).o0(bf0.a.a()).G(new u()).L0();
    }

    @SuppressLint({"CheckResult"})
    public void m3(final String str) {
        this.f58352r.d0(str).O0(new df0.g() { // from class: com.tplink.iot.viewmodel.home.t
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58535a.O2(str, (AsyncResult) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.home.u
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58537a.P2(str, (Throwable) obj);
            }
        }, new df0.a() { // from class: com.tplink.iot.viewmodel.home.v
            @Override // df0.a
            public final void run() throws Exception {
                HomeMainViewModel.Q2();
            }
        });
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository.s
    public void n() {
        qb0.a.q("HomeSort", "onDeviceOrGroupRemoved");
        J3(null);
    }

    public MediatorLiveData<Boolean> n1() {
        return this.f58349p4;
    }

    public boolean n2(FamilyInfo familyInfo) {
        return this.f58323c.q0(familyInfo);
    }

    public MediatorLiveData<FamilyInfo> o1() {
        return this.f58343o4;
    }

    public void o3(List<String> list) {
        this.f58322b.l3(list);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        A3();
        com.tplink.iot.viewmodel.home.g gVar = this.f58326f;
        if (gVar != null) {
            gVar.c();
            this.f58326f = null;
        }
        io.reactivex.disposables.b bVar = this.f58371y2;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        this.f58371y2.dispose();
    }

    public MutableLiveData<String> p1() {
        return this.I4;
    }

    public void p3(boolean z11) {
        this.f58348p3 = z11;
    }

    @Override // com.tplink.iot.viewmodel.home.HomeBaseViewModel
    @Nullable
    public nt.g q(boolean z11, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strH = ac0.a.h(str);
        return z11 ? this.f58345p0.get(strH) : this.W.get(strH);
    }

    public MutableLiveData<p20.a<Boolean>> q1() {
        return this.L.N();
    }

    public void q3(boolean z11) {
        this.V2 = z11;
        this.N4.postValue(Boolean.FALSE);
    }

    public LiveData<List<nt.g>> r1() {
        return this.f58341n4;
    }

    public boolean r2() {
        if (!v2()) {
            List<LocalDeviceBean> list = this.X;
            return list == null || list.isEmpty();
        }
        List<LocalDeviceBean> list2 = this.Y;
        boolean z11 = list2 == null || list2.isEmpty();
        List<HomeGroupBean> list3 = this.f58337i1;
        return z11 && (list3 == null || list3.isEmpty());
    }

    public void r3() {
        this.A.p();
    }

    public MediatorLiveData<EnumHomeState> s1() {
        return this.f58340m4;
    }

    public boolean s2() {
        return this.V1;
    }

    public void s3() {
        this.A.r();
    }

    public LiveData<Boolean> t1() {
        return this.J4;
    }

    public boolean t2() {
        return this.f58323c.w0();
    }

    public void t3() {
        this.A.o();
    }

    @Override // com.tplink.iot.viewmodel.home.HomeBaseViewModel
    public void u() {
        i2();
        this.f58343o4.postValue(p());
        this.f58349p4.postValue(Boolean.valueOf(t2()));
        this.f58341n4.postValue(X1());
    }

    public MediatorLiveData<Boolean> u1() {
        return this.C4;
    }

    public Boolean u2() {
        WssAccountBindState value = this.f58365x.s().getValue();
        WssAccountBindState wssAccountBindState = WssAccountBindState.BIND;
        return Boolean.valueOf(value == wssAccountBindState || this.f58369y.k().getValue() == wssAccountBindState || org.apache.commons.lang.b.d(this.f58363w.g()));
    }

    public void u3() {
        this.A.c();
    }

    @Override // com.tplink.iot.viewmodel.home.HomeBaseViewModel
    protected void v(String str) {
        super.v(str);
        this.W.remove(str);
    }

    public boolean v2() {
        return this.f58366x1 == EnumHomeState.ONLINE;
    }

    public void v3() {
        this.A.t();
    }

    @Override // com.tplink.iot.viewmodel.home.HomeBaseViewModel
    protected void w(List<BaseALIoTDevice> list) {
        if (list == null) {
            return;
        }
        for (BaseALIoTDevice baseALIoTDevice : list) {
            if (baseALIoTDevice.isKasa()) {
                this.P.d(baseALIoTDevice.getDeviceId());
            }
        }
    }

    public List<ALKasaDevice> w1() {
        List<ALKasaDevice> value = this.f58322b.D1().getValue();
        return com.tplink.iot.Utils.o.b(value) ? new ArrayList() : value;
    }

    public boolean w2() {
        return this.M1;
    }

    public void w3(int i11) {
        this.A.u(i11);
    }

    public MutableLiveData<Boolean> y1() {
        return this.f58355s4;
    }

    @Override // com.tplink.iot.viewmodel.home.HomeBaseViewModel
    protected void z(String str) {
        this.f58345p0.remove(str);
    }

    public LiveData<Boolean> z1() {
        return this.F4;
    }

    private void S0(n7.b bVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X0(List<ALKasaDevice> list) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Q2() throws Exception {
    }
}

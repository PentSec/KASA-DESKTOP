package com.tplink.libtpnetwork.IoTNetwork;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.cloud.bean.account.result.LoginV2Result;
import com.tplink.cloud.bean.firmware.params.FirmwareInfoParams;
import com.tplink.cloud.bean.firmware.result.FirmwareListResult;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.cloud.define.CloudException;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.iot.cloud.repository.AbstractIoTCloudRepository;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libbasenetwork.utils.DeviceOfflineReasonException;
import com.tplink.libcloud.bean.TCDeviceBean;
import com.tplink.libcloud.exception.CloudAccountV2Exception;
import com.tplink.libcloud.repository.TCAccountRepository;
import com.tplink.libcloud.repository.TCDeviceRepository;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libiotcloud.repository.CloudVideoRepository;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libkasanetwork.bean.KasaDeviceContext;
import com.tplink.libmediaapi.device.MediaDeviceAPI;
import com.tplink.libmediaapi.device.apibean.MediaDevice;
import com.tplink.libmediaapi.device.apicallback.MediaDeviceListCallBack;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.CameraDeviceCache;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.util.JsonUtils;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.IoTDeviceCache;
import com.tplink.libtapoiotnetwork.bean.common.IoTResult;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtdp.bean.TDPCameraDevice;
import com.tplink.libtdp.bean.TDPIoTDevice;
import com.tplink.libtdp.bean.TDPKasaDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.devicemanager.CloudAndTDPBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.devicemanager.LoginAndTDPBean;
import com.tplink.libtpnetwork.IoTNetwork.repository.DeviceShareRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.GeofencingRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.QuickDiscoveryRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.TCMessagePushRepository;
import com.tplink.libtpnetwork.enumerate.EnumHomeState;
import com.tplink.libtpnetwork.enumerate.EnumLoginResult;
import com.tplink.libtpnetwork.iprovider.base.iDeviceProvider;
import com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.bean.ALRobotDevice;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotDeviceCache;
import com.tplink.libtpnetwork.serialize.KasaSerializeUtils;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceRegistry;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.ReplaySubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import m20.e8;
import xc0.c;

/* JADX INFO: loaded from: classes6.dex */
public class TPIoTClientManager extends AbstractIoTCloudRepository {
    private final GroupRepository A;
    private final TCMessagePushRepository B;
    private final CloudVideoRepository C;
    private final r10.d D;
    private final i80.e E;
    private QuickDiscoveryRepository F;
    private final MediatorLiveData<List<BaseALIoTDevice>> G;
    private final MutableLiveData<List<BaseALIoTDevice>> H;
    private final MediatorLiveData<List<ALCameraDevice>> I;
    private final MutableLiveData<List<ALCameraDevice>> J;
    private final MediatorLiveData<List<ALKasaDevice>> K;
    private final MediatorLiveData<Map<String, List<BaseALIoTDevice>>> L;
    private final Map<String, ThingFirmware> M;
    private final MutableLiveData<Boolean> N;
    private final MutableLiveData<EnumHomeState> O;
    private final MutableLiveData<Boolean> P;
    private final MutableLiveData<p20.a<BaseALIoTDevice>> Q;
    private final MutableLiveData<Boolean> R;
    private List<String> S;
    private List<String> T;
    private List<String> U;
    private final MutableLiveData<List<String>> V;
    private io.reactivex.subjects.c<Map<String, TPDiscoverDevice>> W;
    private io.reactivex.subjects.c<Boolean> X;
    private final List<String> Y;
    private final List<String> Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private Boolean f70127a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final io.reactivex.subjects.c<Integer> f70128b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f70129c0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f70130j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Object f70131k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private EnumLoginResult f70132l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Map<String, TPBaseDeviceContext> f70133m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Map<String, BaseALIoTDevice> f70134n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Map<String, ALKasaDevice> f70135o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Map<String, g30.b> f70136p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Map<String, e8> f70137q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Map<String, x80.e> f70138r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Map<String, b20.a> f70139s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final TCAccountRepository f70140t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final TCDeviceRepository f70141u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final DeviceShareRepository f70142v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final ThingCloudRepository f70143w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final SmartRepository f70144x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final GeofencingRepository f70145y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final FamilyManagerRepository f70146z;

    class a implements df0.l<Boolean, Boolean> {
        a() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(Boolean bool) throws Exception {
            TPIoTClientManager.this.f70132l = bool.booleanValue() ? EnumLoginResult.CLOUD_SUCCESS : EnumLoginResult.FAIL;
            return bool;
        }
    }

    class a0 implements df0.l<List<BaseALIoTDevice>, ze0.t<Boolean>> {
        a0() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(List<BaseALIoTDevice> list) throws Exception {
            return ze0.q.h0(Boolean.TRUE);
        }
    }

    class b implements df0.g<io.reactivex.disposables.b> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            TPIoTClientManager.this.B.M();
        }
    }

    class b0 implements df0.g<List<BaseALIoTDevice>> {
        b0() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<BaseALIoTDevice> list) throws Exception {
            TPIoTClientManager.this.S1(list);
        }
    }

    class b1 implements df0.l<Throwable, ze0.t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Boolean f70152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f70153b;

        b1(Boolean bool, boolean z11) {
            this.f70152a = bool;
            this.f70153b = z11;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(Throwable th2) throws Exception {
            qb0.a.d("tryToCloudLoginAndWaitTdpLogin", "login error:" + th2.getMessage() + ", isAutoLogin=" + this.f70152a);
            if (!TPIoTClientManager.this.U1(th2)) {
                return this.f70153b ? TPIoTClientManager.this.L1() : ze0.q.h0(Boolean.FALSE);
            }
            TPIoTClientManager.this.f70132l = EnumLoginResult.FAIL;
            return ze0.q.L(th2);
        }
    }

    class c implements df0.g<Boolean> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            TPIoTClientManager.this.f70132l = bool.booleanValue() ? EnumLoginResult.LOCAL_SUCCESS : EnumLoginResult.FAIL;
        }
    }

    class c0 implements df0.l<CloudAndTDPBean, List<BaseALIoTDevice>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m10.a f70156a;

        c0(m10.a aVar) {
            this.f70156a = aVar;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<BaseALIoTDevice> apply(CloudAndTDPBean cloudAndTDPBean) throws Exception {
            IoTResult<List<TCDeviceBean>> tCDeviceListResult = cloudAndTDPBean.getTCDeviceListResult();
            IoTResult<List<ThingDevice>> thingDeviceListResult = cloudAndTDPBean.getThingDeviceListResult();
            Map<String, TPDiscoverDevice> discoverDeviceMap = cloudAndTDPBean.getDiscoverDeviceMap();
            if (thingDeviceListResult.getErrCode() == 0) {
                TPIoTClientManager.this.O.postValue(EnumHomeState.ONLINE);
                TPIoTClientManager.this.n3(this.f70156a, tCDeviceListResult.getResult(), thingDeviceListResult.getResult());
                TPIoTClientManager tPIoTClientManager = TPIoTClientManager.this;
                return tPIoTClientManager.j1(tPIoTClientManager.E0(tCDeviceListResult.getResult(), discoverDeviceMap, TPIoTClientManager.this.N3(thingDeviceListResult.getResult()), true));
            }
            if (discoverDeviceMap.isEmpty()) {
                qb0.a.f(TPIoTClientManager.this.f70130j, "refreshIoTDeviceListOnline 基础云获取失败 TDP没有扫描到,无网络状态");
                TPIoTClientManager.this.O.postValue(EnumHomeState.ONLINE);
                return TPIoTClientManager.this.E0(new ArrayList(), new HashMap(), new HashMap(), false);
            }
            qb0.a.f(TPIoTClientManager.this.f70130j, "refreshIoTDeviceListOnline 基础云获取失败 本地离线状态");
            TPIoTClientManager.this.O.postValue(EnumHomeState.LOCAL_OFFLINE);
            return TPIoTClientManager.this.E0(new ArrayList(), discoverDeviceMap, new HashMap(), false);
        }
    }

    class c1 implements df0.l<Boolean, ze0.t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m10.a f70158a;

        c1(m10.a aVar) {
            this.f70158a = aVar;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(Boolean bool) throws Exception {
            return TPIoTClientManager.this.B0(this.f70158a);
        }
    }

    class d implements df0.a {
        d() {
        }

        @Override // df0.a
        public void run() throws Exception {
            TPIoTClientManager.this.D.v();
            TPIoTClientManager.this.D.w();
            if (TPIoTClientManager.this.M != null) {
                TPIoTClientManager.this.M.clear();
            }
            TPIoTClientManager.this.f70145y.D();
        }
    }

    class d0 implements df0.l<Throwable, ze0.t<? extends CloudAndTDPBean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m10.a f70161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f70162b;

        d0(m10.a aVar, boolean z11) {
            this.f70161a = aVar;
            this.f70162b = z11;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<? extends CloudAndTDPBean> apply(@NonNull Throwable th2) throws Exception {
            if (th2 instanceof CloudAccountV2Exception) {
                int iD = r10.a.d(((CloudAccountV2Exception) th2).getLoginV2Result().getErrorCode());
                if (r10.a.b(iD)) {
                    TPIoTClientManager.this.f70140t.S();
                    return TPIoTClientManager.this.q2(this.f70161a, this.f70162b);
                }
                if (r10.a.a(iD)) {
                    return TPIoTClientManager.this.d1(this.f70161a, this.f70162b);
                }
            }
            return ze0.q.L(th2);
        }
    }

    class d1 implements Callable<Boolean> {
        d1() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            if (TPIoTClientManager.this.f70140t.F0()) {
                return Boolean.TRUE;
            }
            throw new CloudException(ErrorConstants.APP_INVAID_USERNAME, "");
        }
    }

    class e implements df0.g<io.reactivex.disposables.b> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            Iterator it = TPIoTClientManager.this.f70133m.values().iterator();
            while (it.hasNext()) {
                com.tplink.libtpnetwork.IoTNetwork.repository.base.d.i((TPBaseDeviceContext) it.next());
            }
            TPIoTClientManager.this.f70136p.clear();
            TPIoTClientManager.this.f70137q.clear();
            TPIoTClientManager.this.f70133m.clear();
            TPIoTClientManager.this.f70134n.clear();
            TPIoTClientManager.this.f70132l = EnumLoginResult.FAIL;
        }
    }

    class e0 implements df0.g<Throwable> {
        e0() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            TPIoTClientManager.this.b3();
        }
    }

    class e1 implements df0.a {
        e1() {
        }

        @Override // df0.a
        public void run() throws Exception {
            TPIoTClientManager.this.F.m();
            TPIoTClientManager.this.R1();
            TPIoTClientManager.this.W.onComplete();
            xc0.c.J();
        }
    }

    class f implements df0.a {
        f() {
        }

        @Override // df0.a
        public void run() throws Exception {
            TPIoTClientManager.this.V2();
            TPIoTClientManager.this.f70142v.q().L0();
            xc0.c.G();
        }
    }

    class f0 implements df0.a {
        f0() {
        }

        @Override // df0.a
        public void run() throws Exception {
            TPIoTClientManager.this.b3();
            TPIoTClientManager.this.V2();
            TPIoTClientManager.this.a3();
        }
    }

    class f1 implements df0.g<Map<String, TPDiscoverDevice>> {
        f1() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Map<String, TPDiscoverDevice> map) throws Exception {
            TPIoTClientManager.this.W.onNext(map);
            xc0.c.K(map != null ? map.size() : -1);
        }
    }

    class g implements df0.g<Boolean> {
        g() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            TPIoTClientManager.this.b3();
            xc0.c.H();
        }
    }

    class g0 implements df0.l<Throwable, ze0.t<Boolean>> {
        g0() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(Throwable th2) throws Exception {
            if (!TPIoTClientManager.this.U1(th2)) {
                return ze0.q.h0(Boolean.FALSE);
            }
            xc0.c.c("Home offline，retry Login failed, throw cloudException: " + JsonUtils.h(th2));
            return ze0.q.L(th2);
        }
    }

    class g1 implements df0.l<Map<String, TPDiscoverDevice>, Map<String, TPDiscoverDevice>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f70173a;

        g1(List list) {
            this.f70173a = list;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<String, TPDiscoverDevice> apply(Map<String, TPDiscoverDevice> map) throws Exception {
            TPIoTClientManager.this.F.B(map);
            return TPIoTClientManager.this.L0(map, this.f70173a);
        }
    }

    class h implements df0.l<List<BaseALIoTDevice>, ze0.t<Boolean>> {
        h() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(List<BaseALIoTDevice> list) throws Exception {
            xc0.c.z(list == null ? -1 : list.size());
            return TPIoTClientManager.this.z1(list);
        }
    }

    class h0 implements df0.l<LoginAndTDPBean, ze0.t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m10.a f70176a;

        h0(m10.a aVar) {
            this.f70176a = aVar;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(LoginAndTDPBean loginAndTDPBean) throws Exception {
            Boolean loginResult = loginAndTDPBean.getLoginResult();
            Map<String, TPDiscoverDevice> tDPIoTDeviceMap = loginAndTDPBean.getTDPIoTDeviceMap();
            if (loginResult != null && loginResult.booleanValue()) {
                if (TPIoTClientManager.this.W == null || TPIoTClientManager.this.W.t1()) {
                    TPIoTClientManager.this.W = ReplaySubject.x1().v1();
                }
                TPIoTClientManager.this.W.onNext(tDPIoTDeviceMap);
                TPIoTClientManager.this.W.onComplete();
                return TPIoTClientManager.this.x1(this.f70176a);
            }
            if (tDPIoTDeviceMap.isEmpty()) {
                TPIoTClientManager.this.O.postValue(EnumHomeState.LOCAL_OFFLINE);
                qb0.a.f(TPIoTClientManager.this.f70130j, "refreshIoTDeviceListOffline TDP没有扫描到, 显示离线状态，没有设备");
                TPIoTClientManager tPIoTClientManager = TPIoTClientManager.this;
                tPIoTClientManager.S1(tPIoTClientManager.E0(new ArrayList(), new HashMap(), new HashMap(), false));
                return ze0.q.h0(Boolean.TRUE);
            }
            TPIoTClientManager.this.O.postValue(EnumHomeState.LOCAL_OFFLINE);
            qb0.a.f(TPIoTClientManager.this.f70130j, "refreshIoTDeviceListOffline 本地离线状态");
            TPIoTClientManager tPIoTClientManager2 = TPIoTClientManager.this;
            tPIoTClientManager2.S1(tPIoTClientManager2.E0(new ArrayList(), tDPIoTDeviceMap, new HashMap(), false));
            return ze0.q.h0(Boolean.TRUE);
        }
    }

    class h1 implements df0.a {
        h1() {
        }

        @Override // df0.a
        public void run() throws Exception {
            if (TPIoTClientManager.this.X == null || TPIoTClientManager.this.X.t1()) {
                return;
            }
            TPIoTClientManager.this.X.onNext(Boolean.FALSE);
            TPIoTClientManager.this.X.onComplete();
        }
    }

    class i implements df0.a {
        i() {
        }

        @Override // df0.a
        public void run() throws Exception {
            if (TPIoTClientManager.this.O.getValue() == EnumHomeState.ONLINE) {
                TPIoTClientManager.this.L2();
            }
            TPIoTClientManager.this.P.postValue(Boolean.TRUE);
            xc0.c.F();
        }
    }

    class i0 implements df0.c<Boolean, Map<String, TPDiscoverDevice>, LoginAndTDPBean> {
        i0() {
        }

        @Override // df0.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LoginAndTDPBean apply(Boolean bool, Map<String, TPDiscoverDevice> map) throws Exception {
            return new LoginAndTDPBean(bool, map);
        }
    }

    class i1 implements df0.g<Boolean> {
        i1() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (!bool.booleanValue() || TPIoTClientManager.this.X == null || TPIoTClientManager.this.X.t1()) {
                return;
            }
            TPIoTClientManager.this.X.onNext(Boolean.TRUE);
            TPIoTClientManager.this.X.onComplete();
        }
    }

    class j implements df0.c<IoTResult<Map<String, BaseALIoTDevice>>, Map<String, TPDiscoverDevice>, List<BaseALIoTDevice>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map f70182a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f70183b;

        j(Map map, List list) {
            this.f70182a = map;
            this.f70183b = list;
        }

        @Override // df0.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<BaseALIoTDevice> apply(IoTResult<Map<String, BaseALIoTDevice>> ioTResult, Map<String, TPDiscoverDevice> map) throws Exception {
            Map<String, BaseALIoTDevice> map2;
            if (ioTResult.getErrCode() == 0) {
                TPIoTClientManager.this.O.postValue(EnumHomeState.ONLINE);
                xc0.c.e("combineLatest getIoTDeviceListFirstHomeOnline", "设备列表获取成功");
                map2 = ioTResult.getResult();
            } else {
                TPIoTClientManager.this.O.postValue(EnumHomeState.LOCAL_OFFLINE);
                xc0.c.e("combineLatest getIoTDeviceListFirstHomeOnline", "设备列表获取失败");
                map2 = new HashMap<>();
            }
            if (!map2.isEmpty()) {
                this.f70182a.putAll(map2);
            }
            xc0.c.w(this.f70182a.size());
            return TPIoTClientManager.this.F0(this.f70182a, map2, map, this.f70183b);
        }
    }

    class j0 implements df0.l<Map<String, TPDiscoverDevice>, ze0.t<Boolean>> {
        j0() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(Map<String, TPDiscoverDevice> map) throws Exception {
            if (map.isEmpty()) {
                TPIoTClientManager tPIoTClientManager = TPIoTClientManager.this;
                return tPIoTClientManager.C2(tPIoTClientManager.C0(new HashMap()));
            }
            TPIoTClientManager tPIoTClientManager2 = TPIoTClientManager.this;
            return tPIoTClientManager2.C2(tPIoTClientManager2.C0(map));
        }
    }

    class j1 implements df0.l<Boolean, ze0.t<Boolean>> {
        j1() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(Boolean bool) throws Exception {
            return bool.booleanValue() ? TPIoTClientManager.this.y2() : ze0.q.h0(Boolean.FALSE);
        }
    }

    class k implements Observer<List<TCDeviceBean>> {
        k() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<TCDeviceBean> list) {
            TPIoTClientManager.this.W3(list);
        }
    }

    class k0 implements df0.l<BaseALIoTDevice, ze0.t<Boolean>> {
        k0() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(BaseALIoTDevice baseALIoTDevice) throws Exception {
            qb0.a.d(TPIoTClientManager.this.f70130j, "refreshAllIoTDeviceList" + baseALIoTDevice.getDeviceId() + " threadId = " + Thread.currentThread().getId());
            return TPIoTClientManager.this.m1(baseALIoTDevice).a0(baseALIoTDevice);
        }
    }

    class k1 implements df0.l<BaseALIoTDevice, ze0.t<Boolean>> {
        k1() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(BaseALIoTDevice baseALIoTDevice) throws Exception {
            return TPIoTClientManager.this.m1(baseALIoTDevice).w(baseALIoTDevice).c1(30L, TimeUnit.SECONDS).t0(Boolean.FALSE).G(new df0.g() { // from class: com.tplink.libtpnetwork.IoTNetwork.a
                @Override // df0.g
                public final void accept(Object obj) {
                    c.k();
                }
            });
        }
    }

    class l implements df0.l<Map<String, TPDiscoverDevice>, List<BaseALIoTDevice>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map f70190a;

        l(Map map) {
            this.f70190a = map;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<BaseALIoTDevice> apply(Map<String, TPDiscoverDevice> map) throws Exception {
            xc0.c.I(this.f70190a.size());
            return TPIoTClientManager.this.L3(this.f70190a);
        }
    }

    class l0 implements df0.l<BaseALIoTDevice, ze0.t<Boolean>> {
        l0() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(BaseALIoTDevice baseALIoTDevice) throws Exception {
            return TPIoTClientManager.this.m1(baseALIoTDevice).a0(baseALIoTDevice);
        }
    }

    class l1 implements df0.l<List<BaseALIoTDevice>, ze0.t<BaseALIoTDevice>> {
        l1() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<BaseALIoTDevice> apply(List<BaseALIoTDevice> list) throws Exception {
            return TPIoTClientManager.this.A1(list);
        }
    }

    class m implements df0.a {
        m() {
        }

        @Override // df0.a
        public void run() throws Exception {
            TPIoTClientManager.this.V2();
        }
    }

    class m0 implements df0.l<BaseALIoTDevice, ze0.t<Boolean>> {
        m0() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(BaseALIoTDevice baseALIoTDevice) throws Exception {
            return TPIoTClientManager.this.m1(baseALIoTDevice).a0(baseALIoTDevice);
        }
    }

    class m1 implements df0.l<Boolean, Boolean> {
        m1() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(Boolean bool) throws Exception {
            TPIoTClientManager.this.f70132l = bool.booleanValue() ? EnumLoginResult.CLOUD_SUCCESS : EnumLoginResult.FAIL;
            xc0.c.j();
            return bool;
        }
    }

    class n implements df0.g<Boolean> {
        n() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            TPIoTClientManager.this.b3();
        }
    }

    class n0 implements df0.l<List<TCDeviceBean>, ze0.t<IoTResult<List<TCDeviceBean>>>> {
        n0() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<IoTResult<List<TCDeviceBean>>> apply(List<TCDeviceBean> list) throws Exception {
            return ze0.q.h0(new IoTResult(0, list));
        }
    }

    class n1 implements df0.l<Map<String, TPDiscoverDevice>, List<BaseALIoTDevice>> {
        n1() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<BaseALIoTDevice> apply(Map<String, TPDiscoverDevice> map) throws Exception {
            return TPIoTClientManager.this.K3(map);
        }
    }

    class o implements df0.l<List<BaseALIoTDevice>, ze0.t<Boolean>> {
        o() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(List<BaseALIoTDevice> list) throws Exception {
            return TPIoTClientManager.this.z1(list);
        }
    }

    class o0 implements df0.n<Throwable> {
        o0() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Throwable th2) throws Exception {
            return th2 instanceof CloudException;
        }
    }

    class o1 implements df0.l<Boolean, ze0.t<Map<String, TPDiscoverDevice>>> {
        o1() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Map<String, TPDiscoverDevice>> apply(Boolean bool) throws Exception {
            return bool.booleanValue() ? TPIoTClientManager.this.x2() : ze0.q.h0(new HashMap());
        }
    }

    class p implements df0.g<Throwable> {
        p() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            TPIoTClientManager.this.u2();
            TPIoTClientManager.this.P.postValue(Boolean.TRUE);
        }
    }

    class p0 implements df0.l<Boolean, ze0.t<CloudAndTDPBean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m10.a f70204a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f70205b;

        p0(m10.a aVar, boolean z11) {
            this.f70204a = aVar;
            this.f70205b = z11;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<CloudAndTDPBean> apply(@NonNull Boolean bool) throws Exception {
            return TPIoTClientManager.this.d1(this.f70204a, this.f70205b);
        }
    }

    class p1 implements df0.l<Map<String, TPDiscoverDevice>, Map<String, TPDiscoverDevice>> {
        p1() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<String, TPDiscoverDevice> apply(Map<String, TPDiscoverDevice> map) throws Exception {
            TPIoTClientManager.this.F.B(map);
            return TPIoTClientManager.this.K0(map);
        }
    }

    class q implements df0.a {
        q() {
        }

        @Override // df0.a
        public void run() throws Exception {
            TPIoTClientManager.this.P.postValue(Boolean.TRUE);
        }
    }

    class q0 implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f70209a;

        q0(boolean z11) {
            this.f70209a = z11;
        }

        @Override // df0.a
        public void run() throws Exception {
            if (this.f70209a) {
                TPIoTClientManager.this.S2();
            }
        }
    }

    class q1 implements df0.l<Map<String, TPDiscoverDevice>, Map<String, TPDiscoverDevice>> {
        q1() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<String, TPDiscoverDevice> apply(Map<String, TPDiscoverDevice> map) throws Exception {
            return TPIoTClientManager.this.K0(map);
        }
    }

    class r implements df0.l<Map<String, TPDiscoverDevice>, List<BaseALIoTDevice>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f70212a;

        r(List list) {
            this.f70212a = list;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<BaseALIoTDevice> apply(Map<String, TPDiscoverDevice> map) throws Exception {
            return TPIoTClientManager.this.M3(map, this.f70212a);
        }
    }

    class r0 implements df0.h<IoTResult<List<TCDeviceBean>>, IoTResult<List<ThingDevice>>, Map<String, TPDiscoverDevice>, CloudAndTDPBean> {
        r0() {
        }

        @Override // df0.h
        @NonNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CloudAndTDPBean a(@NonNull IoTResult<List<TCDeviceBean>> ioTResult, @NonNull IoTResult<List<ThingDevice>> ioTResult2, @NonNull Map<String, TPDiscoverDevice> map) throws Exception {
            return new CloudAndTDPBean(ioTResult, ioTResult2, map);
        }
    }

    class r1 implements df0.g<BaseALIoTDevice> {
        r1() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(BaseALIoTDevice baseALIoTDevice) throws Exception {
            iDeviceProvider ideviceproviderM1 = TPIoTClientManager.this.m1(baseALIoTDevice);
            if (ideviceproviderM1 instanceof iTapoIoTProvider) {
                ((iTapoIoTProvider) ideviceproviderM1).m(baseALIoTDevice).b0().G(jf0.a.c()).C();
            }
        }
    }

    class s implements df0.l<BaseALIoTDevice, ze0.t<Boolean>> {
        s() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(BaseALIoTDevice baseALIoTDevice) throws Exception {
            return TPIoTClientManager.this.m1(baseALIoTDevice).J(baseALIoTDevice);
        }
    }

    class s0 implements df0.l<Throwable, ze0.t<IoTResult<List<ThingDevice>>>> {
        s0() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<IoTResult<List<ThingDevice>>> apply(@NonNull Throwable th2) throws Exception {
            if (th2 instanceof CloudException) {
                int errCode = ((CloudException) th2).getErrCode();
                if (r10.a.b(errCode)) {
                    LoginV2Result loginV2Result = new LoginV2Result();
                    loginV2Result.setErrorCode(String.valueOf(errCode));
                    return ze0.q.L(new CloudAccountV2Exception(loginV2Result));
                }
            }
            if (th2 instanceof IoTCloudException) {
                IoTCloudException ioTCloudException = (IoTCloudException) th2;
                if (cq.a.b(ioTCloudException.getCode(), ioTCloudException.getData())) {
                    LoginV2Result loginV2Result2 = new LoginV2Result();
                    loginV2Result2.setErrorCode(String.valueOf(-20651));
                    return ze0.q.L(new CloudAccountV2Exception(loginV2Result2));
                }
            }
            return ze0.q.h0(new IoTResult(1));
        }
    }

    class s1 implements df0.g<io.reactivex.disposables.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TCAccountBean f70218a;

        s1(TCAccountBean tCAccountBean) {
            this.f70218a = tCAccountBean;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            TPIoTClientManager.this.T3(this.f70218a);
            TPIoTClientManager.this.B.M();
        }
    }

    class t implements df0.l<Throwable, ze0.t<? extends IoTResult<Map<String, BaseALIoTDevice>>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m10.a f70220a;

        t(m10.a aVar) {
            this.f70220a = aVar;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<? extends IoTResult<Map<String, BaseALIoTDevice>>> apply(@NonNull Throwable th2) throws Exception {
            if (th2 instanceof CloudAccountV2Exception) {
                xc0.c.c("Catch Things Interface Exception");
                int iD = r10.a.d(((CloudAccountV2Exception) th2).getLoginV2Result().getErrorCode());
                if (r10.a.b(iD)) {
                    xc0.c.c("Token Expired, reTry Login");
                    TPIoTClientManager.this.f70140t.S();
                    return TPIoTClientManager.this.p2(this.f70220a);
                }
                if (r10.a.a(iD)) {
                    return TPIoTClientManager.this.e1(this.f70220a);
                }
            }
            return ze0.q.h0(new IoTResult(1));
        }
    }

    class t0 implements df0.l<List<ThingDevice>, ze0.t<IoTResult<List<ThingDevice>>>> {
        t0() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<IoTResult<List<ThingDevice>>> apply(List<ThingDevice> list) throws Exception {
            return ze0.q.h0(new IoTResult(0, list));
        }
    }

    class t1 implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f70223a;

        t1(boolean z11) {
            this.f70223a = z11;
        }

        @Override // df0.a
        public void run() throws Exception {
            if (this.f70223a) {
                TPIoTClientManager.this.f70146z.Z0();
                TPIoTClientManager.this.f70146z.Y0();
                TPIoTClientManager.this.f70146z.X0();
                TPIoTClientManager.this.f70146z.W0();
                if (!TPIoTClientManager.this.Y1()) {
                    TPIoTClientManager.this.C.A1();
                }
                TPIoTClientManager.this.f70143w.d1();
                TPIoTClientManager.this.A.Y();
            }
        }
    }

    class u implements df0.g<Throwable> {
        u() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.e(Log.getStackTraceString(th2));
            xc0.c.y(th2 == null ? "empty" : th2.getMessage());
        }
    }

    class u0 implements df0.n<Throwable> {
        u0() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Throwable th2) throws Exception {
            return th2 instanceof IoTCloudException;
        }
    }

    class u1 implements df0.l<Throwable, ze0.t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f70227a;

        u1(boolean z11) {
            this.f70227a = z11;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(Throwable th2) throws Exception {
            if (!TPIoTClientManager.this.U1(th2)) {
                return this.f70227a ? TPIoTClientManager.this.L1() : ze0.q.h0(Boolean.FALSE);
            }
            TPIoTClientManager.this.f70132l = EnumLoginResult.FAIL;
            return ze0.q.L(th2);
        }
    }

    class v implements Observer<List<ThingDevice>> {
        v() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ThingDevice> list) {
            TPIoTClientManager.this.a4(list);
        }
    }

    class v0 implements df0.g<i80.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Application f70230a;

        v0(Application application) {
            this.f70230a = application;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(i80.a aVar) throws Exception {
            if (!aVar.d() || aVar.c() == null) {
                return;
            }
            TPIoTClientManager.this.J0(aVar.a());
            g80.y.b(this.f70230a, r30.a.q().r());
        }
    }

    class w implements df0.l<Boolean, ze0.t<IoTResult<Map<String, BaseALIoTDevice>>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m10.a f70232a;

        w(m10.a aVar) {
            this.f70232a = aVar;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<IoTResult<Map<String, BaseALIoTDevice>>> apply(@NonNull Boolean bool) throws Exception {
            return TPIoTClientManager.this.e1(this.f70232a);
        }
    }

    class w0 implements df0.g<i80.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Application f70234a;

        w0(Application application) {
            this.f70234a = application;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(i80.a aVar) throws Exception {
            if (!aVar.d() || aVar.c() == null) {
                return;
            }
            TPIoTClientManager.this.J0(aVar.a());
            g80.y.b(this.f70234a, r30.a.q().r());
        }
    }

    class x implements df0.c<List<TCDeviceBean>, List<ThingDevice>, IoTResult<Map<String, BaseALIoTDevice>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m10.a f70236a;

        x(m10.a aVar) {
            this.f70236a = aVar;
        }

        @Override // df0.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IoTResult<Map<String, BaseALIoTDevice>> apply(List<TCDeviceBean> list, List<ThingDevice> list2) throws Exception {
            TPIoTClientManager.this.n3(this.f70236a, list, list2);
            return new IoTResult<>(0, TPIoTClientManager.this.D0(list, list2));
        }
    }

    class x0 implements df0.l<TDPIoTDevice, i80.a> {
        x0() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public i80.a apply(TDPIoTDevice tDPIoTDevice) throws Exception {
            return new i80.a(true, TPIoTClientManager.this.u3((ALIoTDevice) TPIoTClientManager.this.N1(new ALIoTDevice(tDPIoTDevice), true)));
        }
    }

    class y implements df0.l<Throwable, ze0.t<? extends List<ThingDevice>>> {
        y() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<? extends List<ThingDevice>> apply(Throwable th2) throws Exception {
            if (th2 instanceof CloudException) {
                int errCode = ((CloudException) th2).getErrCode();
                xc0.c.c("get Iot Things List Failed, errorCode: " + errCode);
                if (r10.a.b(errCode)) {
                    xc0.c.c("get Iot Things List Failed, ThrowCloudAccountV2Exception");
                    LoginV2Result loginV2Result = new LoginV2Result();
                    loginV2Result.setErrorCode(String.valueOf(errCode));
                    return ze0.q.L(new CloudAccountV2Exception(loginV2Result));
                }
            }
            if (th2 instanceof IoTCloudException) {
                IoTCloudException ioTCloudException = (IoTCloudException) th2;
                int code = ioTCloudException.getCode();
                xc0.c.c("get Iot Things  List Failed, errorCode: " + code);
                if (cq.a.b(code, ioTCloudException.getData())) {
                    xc0.c.c("get Iot Things List Failed, ThrowCloudAccountV2Exception");
                    LoginV2Result loginV2Result2 = new LoginV2Result();
                    loginV2Result2.setErrorCode(String.valueOf(-20651));
                    return ze0.q.L(new CloudAccountV2Exception(loginV2Result2));
                }
            }
            return ze0.q.L(th2);
        }
    }

    class y0 implements df0.l<TDPIoTDevice, i80.a> {
        y0() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public i80.a apply(TDPIoTDevice tDPIoTDevice) throws Exception {
            return new i80.a(true, TPIoTClientManager.this.t3(tDPIoTDevice));
        }
    }

    class z implements df0.g<Throwable> {
        z() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            xc0.c.x(th2 == null ? "empty" : th2.getMessage());
        }
    }

    class z0 implements df0.l<TDPIoTDevice, i80.b> {
        z0() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public i80.b apply(TDPIoTDevice tDPIoTDevice) throws Exception {
            TPIoTClientManager tPIoTClientManager = TPIoTClientManager.this;
            return new i80.b(true, tPIoTClientManager.o3(tPIoTClientManager.N1(new ALRobotDevice(tDPIoTDevice), true)));
        }
    }

    public TPIoTClientManager(zp.a aVar) {
        super(aVar);
        this.f70130j = TPIoTClientManager.class.getSimpleName();
        this.f70131k = new Object();
        this.f70133m = new ConcurrentHashMap();
        this.f70134n = new ConcurrentHashMap();
        this.f70135o = new ConcurrentHashMap();
        this.f70136p = new ConcurrentHashMap();
        this.f70137q = new ConcurrentHashMap();
        this.f70138r = new ConcurrentHashMap();
        this.f70139s = new ConcurrentHashMap();
        this.D = r10.d.H0();
        this.E = i80.e.b();
        MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveData = new MediatorLiveData<>();
        this.G = mediatorLiveData;
        this.H = new MutableLiveData<>();
        this.I = new MediatorLiveData<>();
        this.J = new MutableLiveData<>();
        this.K = new MediatorLiveData<>();
        this.L = new MediatorLiveData<>();
        this.M = new HashMap();
        this.N = new MutableLiveData<>();
        this.O = new MutableLiveData<>();
        this.P = new MutableLiveData<>();
        this.Q = new MutableLiveData<>();
        this.R = new MutableLiveData<>();
        this.S = new ArrayList();
        this.T = new ArrayList();
        this.U = new ArrayList();
        this.V = new MutableLiveData<>();
        this.Y = new ArrayList();
        this.Z = new ArrayList();
        this.f70127a0 = Boolean.FALSE;
        this.f70128b0 = PublishSubject.x1();
        this.f70129c0 = 0;
        p7.b bVarC = s7.b.c(aVar);
        this.f70140t = (TCAccountRepository) bVarC.a(TCAccountRepository.class);
        TCDeviceRepository tCDeviceRepository = (TCDeviceRepository) bVarC.a(TCDeviceRepository.class);
        this.f70141u = tCDeviceRepository;
        ThingCloudRepository thingCloudRepository = (ThingCloudRepository) bVarC.a(ThingCloudRepository.class);
        this.f70143w = thingCloudRepository;
        this.f70144x = (SmartRepository) bVarC.a(SmartRepository.class);
        this.f70146z = (FamilyManagerRepository) bVarC.a(FamilyManagerRepository.class);
        this.A = (GroupRepository) bVarC.a(GroupRepository.class);
        this.f70145y = (GeofencingRepository) bVarC.a(GeofencingRepository.class);
        this.B = (TCMessagePushRepository) bVarC.a(TCMessagePushRepository.class);
        this.C = (CloudVideoRepository) bVarC.a(CloudVideoRepository.class);
        this.f70142v = (DeviceShareRepository) bVarC.a(DeviceShareRepository.class);
        this.F = (QuickDiscoveryRepository) bVarC.a(QuickDiscoveryRepository.class);
        mediatorLiveData.addSource(tCDeviceRepository.G(), new k());
        mediatorLiveData.addSource(thingCloudRepository.r0(), new v());
        G3();
    }

    private void A0() {
        if (this.W == null) {
            io.reactivex.subjects.c cVarV1 = ReplaySubject.x1().v1();
            this.W = cVarV1;
            cVarV1.onNext(new HashMap());
            this.W.onComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<BaseALIoTDevice> A1(List<BaseALIoTDevice> list) {
        return ze0.q.a0(list);
    }

    private KasaDeviceContext A3(ALKasaDevice aLKasaDevice, n7.b bVar) {
        TPBaseDeviceContext kasaDeviceContext = this.f70133m.get(aLKasaDevice.getDeviceIdMD5());
        if (kasaDeviceContext instanceof KasaDeviceContext) {
            kasaDeviceContext.setIoTDevice(aLKasaDevice);
        } else {
            kasaDeviceContext = new KasaDeviceContext(bVar, aLKasaDevice);
            this.f70133m.put(kasaDeviceContext.getDeviceIdMD5(), kasaDeviceContext);
        }
        KasaDeviceContext kasaDeviceContext2 = (KasaDeviceContext) kasaDeviceContext;
        Y3(kasaDeviceContext2);
        return kasaDeviceContext2;
    }

    private KasaDeviceContext B3(String str) {
        TPBaseDeviceContext kasaDeviceContext = this.f70133m.get(str);
        if (kasaDeviceContext instanceof KasaDeviceContext) {
            BaseALIoTDevice baseALIoTDevice = this.f70134n.get(str);
            if (baseALIoTDevice instanceof ALKasaDevice) {
                ((KasaDeviceContext) kasaDeviceContext).setIoTDevice((ALKasaDevice) baseALIoTDevice);
            }
        } else {
            BaseALIoTDevice baseALIoTDevice2 = this.f70134n.get(str);
            kasaDeviceContext = baseALIoTDevice2 instanceof ALKasaDevice ? new KasaDeviceContext(this.f88749b, (ALKasaDevice) baseALIoTDevice2) : new KasaDeviceContext(str, this.f88749b);
            this.f70133m.put(str, kasaDeviceContext);
        }
        return (KasaDeviceContext) kasaDeviceContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<BaseALIoTDevice> C0(Map<String, TPDiscoverDevice> map) {
        ArrayList arrayList = new ArrayList();
        for (String str : new HashSet(this.f70134n.keySet())) {
            BaseALIoTDevice baseALIoTDevice = this.f70134n.get(str);
            if (baseALIoTDevice instanceof ALCameraDevice) {
                ALCameraDevice aLCameraDevice = (ALCameraDevice) baseALIoTDevice;
                TPDiscoverDevice tPDiscoverDevice = map.get(str);
                TDPIoTDevice tdpIoTDevice = tPDiscoverDevice != null ? tPDiscoverDevice.getTdpIoTDevice() : null;
                if (aLCameraDevice.isHasThingOrCloudDevice()) {
                    if (tdpIoTDevice instanceof TDPCameraDevice) {
                        aLCameraDevice.setTDPDevice((TDPCameraDevice) tdpIoTDevice);
                    } else {
                        aLCameraDevice.setTDPDevice((TDPCameraDevice) null);
                    }
                } else if (tdpIoTDevice instanceof TDPCameraDevice) {
                    aLCameraDevice.setTDPDevice((TDPCameraDevice) tdpIoTDevice);
                }
                arrayList.add(baseALIoTDevice);
            }
        }
        return arrayList;
    }

    public static KasaDeviceContext C1(@NonNull String str) {
        return ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).B3(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<Boolean> C2(List<BaseALIoTDevice> list) {
        return A1(list).P(new m0());
    }

    private TPRobotDeviceContext C3(BaseALIoTDevice baseALIoTDevice) {
        return D3(baseALIoTDevice, this.f88749b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, BaseALIoTDevice> D0(List<TCDeviceBean> list, List<ThingDevice> list2) {
        HashMap map = new HashMap();
        if (list != null && !list.isEmpty()) {
            Iterator<TCDeviceBean> it = list.iterator();
            while (it.hasNext()) {
                BaseALIoTDevice baseALIoTDeviceS2 = s2(it.next());
                map.put(baseALIoTDeviceS2.getDeviceIdMD5(), baseALIoTDeviceS2);
            }
        }
        if (list2 != null && !list2.isEmpty()) {
            for (ThingDevice thingDevice : list2) {
                String strH = ac0.a.h(thingDevice.getThingName());
                BaseALIoTDevice baseALIoTDevice = (BaseALIoTDevice) map.get(strH);
                if (baseALIoTDevice != null) {
                    baseALIoTDevice.setThingDevice(thingDevice);
                } else {
                    map.put(strH, t2(thingDevice));
                }
            }
        }
        j80.g.a(map);
        return j80.e.a(map);
    }

    private void D2(m10.a aVar) {
        N0(aVar);
        this.R.postValue(Boolean.TRUE);
    }

    private TPRobotDeviceContext D3(BaseALIoTDevice baseALIoTDevice, n7.b bVar) {
        TPBaseDeviceContext tPRobotDeviceContext = this.f70133m.get(baseALIoTDevice.getDeviceIdMD5());
        if (tPRobotDeviceContext instanceof TPRobotDeviceContext) {
            tPRobotDeviceContext.setIoTDevice(baseALIoTDevice);
        } else {
            tPRobotDeviceContext = new TPRobotDeviceContext(bVar, baseALIoTDevice);
            this.f70133m.put(tPRobotDeviceContext.getDeviceIdMD5(), tPRobotDeviceContext);
        }
        TPRobotDeviceContext tPRobotDeviceContext2 = (TPRobotDeviceContext) tPRobotDeviceContext;
        Z3(tPRobotDeviceContext2);
        return tPRobotDeviceContext2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<BaseALIoTDevice> E0(List<TCDeviceBean> list, Map<String, TPDiscoverDevice> map, Map<String, ThingDevice> map2, boolean z11) {
        P1(list, map, map2, new HashSet(this.f70134n.keySet()), !Y1() || z11);
        return new ArrayList(this.f70134n.values());
    }

    private TPRobotDeviceContext E3(String str) {
        TPBaseDeviceContext tPRobotDeviceContext = this.f70133m.get(str);
        if (tPRobotDeviceContext instanceof TPRobotDeviceContext) {
            BaseALIoTDevice baseALIoTDevice = this.f70134n.get(str);
            if (baseALIoTDevice instanceof ALRobotDevice) {
                ((TPRobotDeviceContext) tPRobotDeviceContext).setIoTDevice((ALRobotDevice) baseALIoTDevice);
            }
        } else {
            BaseALIoTDevice baseALIoTDevice2 = this.f70134n.get(str);
            tPRobotDeviceContext = baseALIoTDevice2 instanceof ALRobotDevice ? new TPRobotDeviceContext(this.f88749b, baseALIoTDevice2) : new TPRobotDeviceContext(str, this.f88749b);
            this.f70133m.put(str, tPRobotDeviceContext);
        }
        TPRobotDeviceContext tPRobotDeviceContext2 = (TPRobotDeviceContext) tPRobotDeviceContext;
        Z3(tPRobotDeviceContext2);
        return tPRobotDeviceContext2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<BaseALIoTDevice> F0(Map<String, BaseALIoTDevice> map, Map<String, BaseALIoTDevice> map2, Map<String, TPDiscoverDevice> map3, List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (TPDiscoverDevice tPDiscoverDevice : map3.values()) {
            if (b2(tPDiscoverDevice)) {
                String deviceIdMd5 = tPDiscoverDevice.getDeviceIdMd5();
                if (!list.contains(deviceIdMd5)) {
                    BaseALIoTDevice baseALIoTDeviceN1 = N1(V0(tPDiscoverDevice), true);
                    BaseALIoTDevice baseALIoTDeviceRemove = map.remove(deviceIdMd5);
                    map2.remove(deviceIdMd5);
                    if (baseALIoTDeviceRemove != null) {
                        baseALIoTDeviceN1.setCloudIoTDevice(baseALIoTDeviceRemove.getCloudIoTDevice());
                        baseALIoTDeviceN1.setThingDevice(baseALIoTDeviceRemove.getThingDevice());
                    }
                    list.add(deviceIdMd5);
                    arrayList.add(baseALIoTDeviceN1);
                } else {
                    BaseALIoTDevice baseALIoTDeviceRemove2 = map.remove(deviceIdMd5);
                    map2.remove(deviceIdMd5);
                    if (baseALIoTDeviceRemove2 != null) {
                        N1(baseALIoTDeviceRemove2, false);
                    }
                }
            }
        }
        Iterator<Map.Entry<String, BaseALIoTDevice>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, BaseALIoTDevice> next = it.next();
            String key = next.getKey();
            BaseALIoTDevice value = next.getValue();
            if (!TextUtils.isEmpty(key) && value != null && !TextUtils.isEmpty(key) && list.contains(key)) {
                N1(value, false);
                it.remove();
                map2.remove(key);
            }
        }
        Map<String, ALKasaDevice> map4 = this.f70135o;
        if (map4 != null && !map4.isEmpty()) {
            Iterator<Map.Entry<String, ALKasaDevice>> it2 = this.f70135o.entrySet().iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next().getValue());
            }
        }
        if (!arrayList.isEmpty()) {
            b3();
        }
        xc0.c.t(arrayList.size());
        G0();
        return arrayList;
    }

    private void G0() {
        for (BaseALIoTDevice baseALIoTDevice : this.f70134n.values()) {
            if ((baseALIoTDevice instanceof ALKasaDevice) && !TextUtils.isEmpty(baseALIoTDevice.getParentDeviceId())) {
                ALKasaDevice aLKasaDevice = (ALKasaDevice) baseALIoTDevice;
                BaseALIoTDevice baseALIoTDevice2 = this.f70134n.get(baseALIoTDevice.getParentDeviceIDMD5());
                if (baseALIoTDevice2 instanceof ALKasaDevice) {
                    DeviceContextImpl deviceContext = ((ALKasaDevice) baseALIoTDevice2).getDeviceContext();
                    DeviceContextImpl localIoTDevice = aLKasaDevice.getLocalIoTDevice();
                    if (localIoTDevice != null) {
                        localIoTDevice.setParentDeviceContext(deviceContext);
                    }
                }
            }
        }
    }

    private ze0.q<Map<String, TPDiscoverDevice>> G2(final boolean z11) {
        return ze0.q.h0(Boolean.valueOf(z11)).P(new df0.l() { // from class: d80.k
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f74510a.k2(z11, (Boolean) obj);
            }
        });
    }

    private void G3() {
        this.f70129c0 = 0;
        this.f70128b0.R0(jf0.a.a()).a1(120L, TimeUnit.MILLISECONDS).G(new df0.g() { // from class: d80.s
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f74517a.m2((Integer) obj);
            }
        }).L0();
    }

    private List<BaseALIoTDevice> H0() {
        ArrayList arrayList = new ArrayList();
        Iterator it = new HashSet(this.f70134n.keySet()).iterator();
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDevice = this.f70134n.get((String) it.next());
            if (baseALIoTDevice instanceof ALIoTDevice) {
                ALIoTDevice aLIoTDevice = (ALIoTDevice) baseALIoTDevice;
                if (aLIoTDevice.getTDPDevice() != null) {
                    aLIoTDevice.setTDPDevice(null);
                    aLIoTDevice.setBackupFromCache(false);
                    arrayList.add(baseALIoTDevice);
                }
            } else if (baseALIoTDevice instanceof ALKasaDevice) {
                ALKasaDevice aLKasaDevice = (ALKasaDevice) baseALIoTDevice;
                if (aLKasaDevice.getTDPDevice() != null) {
                    aLKasaDevice.setTDPDevice(null);
                    aLKasaDevice.setBackupFromCache(false);
                    arrayList.add(baseALIoTDevice);
                }
            }
        }
        return arrayList;
    }

    private boolean H3(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null || !(baseALIoTDevice instanceof ALCameraDevice)) {
            return false;
        }
        ALCameraDevice aLCameraDevice = (ALCameraDevice) baseALIoTDevice;
        return aLCameraDevice.getCameraComponent() != null && aLCameraDevice.getCameraComponent().isSupportBatCamPreRelay();
    }

    public static TPRobotDeviceContext I1(@NonNull String str) {
        return ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).E3(str);
    }

    private ze0.q<Map<String, TPDiscoverDevice>> I2(boolean z11) {
        return ze0.q.h0(Boolean.valueOf(z11)).P(new o1());
    }

    private ze0.q<Boolean> J2(List<BaseALIoTDevice> list) {
        return A1(list).P(new l0());
    }

    private ze0.q<Boolean> J3(boolean z11) {
        return ze0.q.h0(Boolean.valueOf(z11)).P(new j1()).G(new i1()).A(new h1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, TPDiscoverDevice> K0(Map<String, TPDiscoverDevice> map) {
        Iterator<Map.Entry<String, TPDiscoverDevice>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            TPDiscoverDevice value = it.next().getValue();
            if (!b2(value) || Z1(value)) {
                it.remove();
            }
        }
        return map;
    }

    @SuppressLint({"CheckResult"})
    private ze0.q<Map<String, TPDiscoverDevice>> K1() {
        return this.E.d(w10.c.x()).H(new df0.g() { // from class: d80.n
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f74513a.d2((io.reactivex.disposables.b) obj);
            }
        }).i0(new g1(new ArrayList())).G(new f1()).B(new e1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<BaseALIoTDevice> K3(Map<String, TPDiscoverDevice> map) {
        ArrayList arrayList = new ArrayList();
        Iterator<TPDiscoverDevice> it = map.values().iterator();
        while (it.hasNext()) {
            arrayList.add(N1(V0(it.next()), false));
        }
        b3();
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, TPDiscoverDevice> L0(Map<String, TPDiscoverDevice> map, List<String> list) {
        Iterator<Map.Entry<String, TPDiscoverDevice>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            TPDiscoverDevice value = it.next().getValue();
            if (!b2(value) || list.contains(value.getDeviceIdMd5()) || Z1(value)) {
                it.remove();
            } else {
                list.add(value.getDeviceIdMd5());
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<Boolean> L1() {
        io.reactivex.subjects.c<Boolean> cVar = this.X;
        if (cVar != null && !cVar.u1()) {
            return this.X.p(Boolean.FALSE).G(new c());
        }
        this.f70132l = EnumLoginResult.FAIL;
        return ze0.q.h0(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L2() {
        Iterator<Map.Entry<String, BaseALIoTDevice>> it = this.f70134n.entrySet().iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            BaseALIoTDevice value = it.next().getValue();
            if (value.isBackupFromCache()) {
                P2(value.getDeviceIdMD5());
                it.remove();
                z11 = true;
            }
        }
        if (z11) {
            b3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<BaseALIoTDevice> L3(Map<String, BaseALIoTDevice> map) {
        ArrayList arrayList = new ArrayList();
        Iterator<BaseALIoTDevice> it = map.values().iterator();
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDeviceN1 = N1(it.next(), true);
            if (baseALIoTDeviceN1.isTapoPowerStrip() || baseALIoTDeviceN1.isTapoSwitchStrip()) {
                String originalDeviceIdMD5 = baseALIoTDeviceN1.getOriginalDeviceIdMD5();
                BaseALIoTDevice baseALIoTDevice = !TextUtils.isEmpty(originalDeviceIdMD5) ? map.get(originalDeviceIdMD5) : null;
                if (baseALIoTDevice == null || baseALIoTDevice.getTDPDevice() == null) {
                }
            }
            arrayList.add(baseALIoTDeviceN1);
        }
        xc0.c.L();
        return arrayList;
    }

    private TCAccountBean M0() {
        return this.f70140t.d0();
    }

    public static ThingContext M1(@NonNull String str) {
        return ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).w3(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<BaseALIoTDevice> M3(Map<String, TPDiscoverDevice> map, List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (TPDiscoverDevice tPDiscoverDevice : map.values()) {
            if (b2(tPDiscoverDevice)) {
                boolean z11 = !list.contains(tPDiscoverDevice.getDeviceIdMd5());
                BaseALIoTDevice baseALIoTDeviceN1 = N1(V0(tPDiscoverDevice), z11);
                if (z11) {
                    list.add(tPDiscoverDevice.getDeviceIdMd5());
                    arrayList.add(baseALIoTDeviceN1);
                }
            }
        }
        b3();
        return arrayList;
    }

    private void N0(m10.a aVar) {
        this.f70146z.a0().B(new df0.a() { // from class: d80.v
            @Override // df0.a
            public final void run() throws Exception {
                this.f74522a.c2();
            }
        }).L0();
        this.A.F().L0();
        this.f70144x.p0().L0();
        this.f70145y.K(aVar.i()).C();
        if (!Y1()) {
            this.f70141u.t().C();
            this.C.F0().L0();
            this.C.g0().L0();
            this.C.B0().L0();
            this.C.u0().L0();
        }
        k80.a.f80702k.D().L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, ThingDevice> N3(List<ThingDevice> list) {
        if (list == null || list.isEmpty()) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        for (ThingDevice thingDevice : list) {
            if (!TextUtils.isEmpty(thingDevice.getThingName())) {
                map.put(ac0.a.h(thingDevice.getThingName()), thingDevice);
            }
        }
        return j80.e.b(map);
    }

    private ze0.q<IoTResult<List<TCDeviceBean>>> O0(m10.a aVar) {
        return Y1() ? ze0.q.h0(new IoTResult(0, new ArrayList())) : this.f70141u.v().R0(jf0.a.c()).A0(1L, new o0()).P(new n0()).t0(new IoTResult(1));
    }

    private ze0.q<Boolean> O3(TCAccountBean tCAccountBean, m10.a aVar, boolean z11, String str, int i11, String str2) {
        return x0(aVar, str, i11, str2).H(new b()).i0(new a()).q0(new u1(z11)).B(new t1(z11));
    }

    private ze0.q<List<TCDeviceBean>> P0() {
        return Y1() ? ze0.q.h0(new ArrayList()) : this.f70141u.v().R0(jf0.a.c());
    }

    private void P1(List<TCDeviceBean> list, Map<String, TPDiscoverDevice> map, Map<String, ThingDevice> map2, Set<String> set, boolean z11) {
        if (this.f70127a0.booleanValue()) {
            qb0.a.k(this.f70130j, "ignore discovery result");
            return;
        }
        qb0.a.d(this.f70130j, "handleCombineCloudTDPThingData: \ntdpIoTDeviceMap Size: " + map.size() + "\ntdpIoTDeviceMap Details: " + g80.l.k(map.values()));
        if (list != null && !list.isEmpty()) {
            for (TCDeviceBean tCDeviceBean : list) {
                String strH = ac0.a.h(tCDeviceBean.getDeviceId());
                BaseALIoTDevice baseALIoTDeviceS2 = this.f70134n.get(strH);
                if (baseALIoTDeviceS2 != null) {
                    baseALIoTDeviceS2.setCloudIoTDevice(tCDeviceBean);
                    baseALIoTDeviceS2.setBackupFromCache(false);
                } else {
                    baseALIoTDeviceS2 = s2(tCDeviceBean);
                    this.f70134n.put(strH, baseALIoTDeviceS2);
                }
                baseALIoTDeviceS2.setThingDevice(map2.remove(strH));
                TPDiscoverDevice tPDiscoverDeviceRemove = map.remove(strH);
                if (b2(tPDiscoverDeviceRemove)) {
                    baseALIoTDeviceS2.setTDPDevice(tPDiscoverDeviceRemove);
                } else {
                    baseALIoTDeviceS2.setTDPDevice(null);
                }
                set.remove(strH);
            }
        }
        if (!map.isEmpty()) {
            for (TPDiscoverDevice tPDiscoverDevice : map.values()) {
                if (b2(tPDiscoverDevice) && !Z1(tPDiscoverDevice)) {
                    String deviceIdMd5 = tPDiscoverDevice.getDeviceIdMd5();
                    BaseALIoTDevice baseALIoTDevice = this.f70134n.get(deviceIdMd5);
                    if (baseALIoTDevice != null) {
                        baseALIoTDevice.setTDPDevice(tPDiscoverDevice);
                        baseALIoTDevice.setBackupFromCache(false);
                    } else {
                        this.f70134n.put(deviceIdMd5, V0(tPDiscoverDevice));
                    }
                    set.remove(deviceIdMd5);
                }
            }
        }
        for (ThingDevice thingDevice : map2.values()) {
            String strH2 = ac0.a.h(thingDevice.getThingName());
            BaseALIoTDevice baseALIoTDeviceT2 = this.f70134n.get(strH2);
            if (thingDevice.isKasa()) {
                if (baseALIoTDeviceT2 == null) {
                    baseALIoTDeviceT2 = new ALKasaDevice(thingDevice);
                    this.f70134n.put(strH2, baseALIoTDeviceT2);
                } else {
                    baseALIoTDeviceT2.setThingDevice(thingDevice);
                }
            } else if (baseALIoTDeviceT2 != null) {
                baseALIoTDeviceT2.setThingDevice(thingDevice);
                baseALIoTDeviceT2.setBackupFromCache(false);
            } else {
                baseALIoTDeviceT2 = t2(thingDevice);
                this.f70134n.put(strH2, baseALIoTDeviceT2);
            }
            baseALIoTDeviceT2.setTDPDevice(map.remove(strH2));
            set.remove(strH2);
        }
        if (!this.f70135o.isEmpty()) {
            for (ALKasaDevice aLKasaDevice : this.f70135o.values()) {
                aLKasaDevice.setTDPDevice(map.remove(aLKasaDevice.getDeviceIdMD5()));
            }
        }
        if (z11) {
            for (String str : set) {
                BaseALIoTDevice baseALIoTDevice2 = this.f70134n.get(str);
                boolean z12 = baseALIoTDevice2 != null && baseALIoTDevice2.isTapoSubDevice() && baseALIoTDevice2.getThingDevice() == null && a2(baseALIoTDevice2.getParentDeviceIDMD5());
                boolean z13 = baseALIoTDevice2 != null && baseALIoTDevice2.isTapoPowerStripChildDevice() && baseALIoTDevice2.getThingDevice() == null && this.f70134n.get(baseALIoTDevice2.getOriginalDeviceIdMD5()) != null;
                boolean z14 = baseALIoTDevice2 != null && baseALIoTDevice2.isTapoSwitchChildDevice() && baseALIoTDevice2.getThingDevice() == null && this.f70134n.get(baseALIoTDevice2.getOriginalDeviceIdMD5()) != null;
                boolean z15 = (baseALIoTDevice2 == null || !baseALIoTDevice2.isKasaPlug() || this.f70134n.get(ac0.a.h(baseALIoTDevice2.getOriginalDeviceId())) == null) ? false : true;
                if (!z12 && !z13 && !z14 && !z15) {
                    O2(str);
                }
            }
        } else {
            for (String str2 : this.f70134n.keySet()) {
                BaseALIoTDevice baseALIoTDevice3 = this.f70134n.get(str2);
                if (baseALIoTDevice3 != null) {
                    baseALIoTDevice3.setTDPDevice(map.remove(str2));
                }
            }
        }
        j80.g.a(this.f70134n);
        G0();
        b3();
    }

    private void P2(String str) {
        this.M.remove(str);
        a3();
    }

    private List<BaseALIoTDevice> Q1(List<BaseALIoTDevice> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        ArrayList arrayList = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : list) {
            if (baseALIoTDevice instanceof ALKasaDevice) {
                arrayList.add((ALKasaDevice) baseALIoTDevice);
            }
        }
        for (ALKasaDevice aLKasaDevice : new ArrayList(this.f70135o.values())) {
            if (arrayList.contains(aLKasaDevice)) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        ALKasaDevice aLKasaDevice2 = (ALKasaDevice) it.next();
                        if (aLKasaDevice2.getDeviceId().equals(aLKasaDevice.getDeviceId())) {
                            aLKasaDevice2.getDeviceContext().mergeFrom(aLKasaDevice.getDeviceContext());
                            break;
                        }
                    }
                }
            } else {
                list.add(aLKasaDevice);
            }
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R1() {
        ze0.q.h0(Boolean.TRUE).R0(jf0.a.c()).G(new df0.g() { // from class: d80.m
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f74512a.e2((Boolean) obj);
            }
        }).L0();
    }

    private ze0.q<Boolean> R3(TCAccountBean tCAccountBean, m10.a aVar, boolean z11, Boolean bool) {
        return u0(aVar).H(new s1(tCAccountBean)).i0(new m1()).q0(new b1(bool, z11)).B(new q0(z11));
    }

    private ze0.q<IoTResult<List<ThingDevice>>> S0() {
        return U0().A0(1L, new u0()).P(new t0()).q0(new s0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S1(List<BaseALIoTDevice> list) {
        this.P.postValue(Boolean.TRUE);
        z2(Q1(list)).B(new f0()).E(new e0()).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S2() {
        U2();
        this.f70146z.Z0();
        this.f70146z.Y0();
        this.f70146z.X0();
        this.f70146z.W0();
        if (!Y1()) {
            this.C.A1();
        }
        this.f70143w.d1();
        this.A.Y();
    }

    private ze0.q<Boolean> S3(TCAccountBean tCAccountBean, m10.a aVar) {
        xc0.c.c("Home offline，retry Login and get list");
        return R3(tCAccountBean, aVar, false, Boolean.FALSE).c1(5L, TimeUnit.SECONDS).q0(new g0());
    }

    private ze0.q<List<ThingDevice>> T0() {
        return U0().E(new z()).q0(new y());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T3(TCAccountBean tCAccountBean) {
        this.f70140t.f1(tCAccountBean);
        this.D.i1(tCAccountBean);
        this.f70140t.s1();
    }

    private ze0.q<List<ThingDevice>> U0() {
        return this.f70143w.U().R0(jf0.a.c());
    }

    private void U3(TPCameraDeviceContext tPCameraDeviceContext) {
        e8 e8Var = this.f70137q.get(tPCameraDeviceContext.getDeviceIdMD5());
        if (e8Var != null) {
            e8Var.o9(tPCameraDeviceContext);
        } else {
            this.f70137q.put(tPCameraDeviceContext.getDeviceIdMD5(), new e8(tPCameraDeviceContext));
        }
    }

    private BaseALIoTDevice V0(TPDiscoverDevice tPDiscoverDevice) {
        TDPIoTDevice tdpIoTDevice = tPDiscoverDevice.getTdpIoTDevice();
        DeviceContextImpl kasaUdpDevice = tPDiscoverDevice.getKasaUdpDevice();
        return tdpIoTDevice != null ? tdpIoTDevice instanceof TDPCameraDevice ? new ALCameraDevice((TDPCameraDevice) tdpIoTDevice) : tdpIoTDevice instanceof TDPKasaDevice ? new ALKasaDevice((TDPKasaDevice) tdpIoTDevice) : tdpIoTDevice.isRobotType() ? new ALRobotDevice(tdpIoTDevice) : new ALIoTDevice(tdpIoTDevice) : kasaUdpDevice != null ? new ALKasaDevice(kasaUdpDevice) : new ALIoTDevice(tdpIoTDevice);
    }

    private boolean V1(boolean z11, boolean z12, String str) {
        return this.f70146z.u0(z11, z12, str);
    }

    @Nullable
    public static BaseALIoTDevice W0(@NonNull String str) {
        return ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).s1(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W3(List<TCDeviceBean> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (TCDeviceBean tCDeviceBean : list) {
            String strH = ac0.a.h(tCDeviceBean.getDeviceId());
            BaseALIoTDevice baseALIoTDeviceS2 = this.f70134n.get(strH);
            if (baseALIoTDeviceS2 != null) {
                baseALIoTDeviceS2.setCloudIoTDevice(tCDeviceBean);
                baseALIoTDeviceS2.setBackupFromCache(false);
            } else {
                baseALIoTDeviceS2 = s2(tCDeviceBean);
                this.f70134n.put(strH, baseALIoTDeviceS2);
            }
            o3(baseALIoTDeviceS2);
        }
        b3();
        V2();
    }

    private void X2() {
        String strH1 = h1();
        if (TextUtils.isEmpty(strH1)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ALKasaDevice> it = this.f70135o.values().iterator();
        while (it.hasNext()) {
            arrayList.add(new com.tplink.libkasanetwork.bean.b(it.next()));
        }
        KasaSerializeUtils.c(ac0.a.h(strH1), arrayList, "kasa_preconfigured_device_list", "kasa_preconfigured_device_list");
    }

    private void X3(ThingContext thingContext) {
        g30.b bVar = this.f70136p.get(thingContext.getDeviceIdMD5());
        if (bVar != null) {
            bVar.E(thingContext);
        } else {
            this.f70136p.put(thingContext.getDeviceIdMD5(), new g30.b(thingContext));
        }
    }

    public static TPCameraDeviceContext Y0(@NonNull String str) {
        return ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).r3(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Y1() {
        return true;
    }

    private void Y3(KasaDeviceContext kasaDeviceContext) {
        String strV;
        b20.a aVar = this.f70139s.get(kasaDeviceContext.getDeviceIdMD5());
        try {
            strV = k80.a.f80702k.v();
        } catch (Exception unused) {
            qb0.a.f(this.f70130j, "get terminalId error");
            strV = "";
        }
        if (aVar != null) {
            aVar.l(kasaDeviceContext, strV);
        } else {
            this.f70139s.put(kasaDeviceContext.getDeviceIdMD5(), new b20.a(kasaDeviceContext, strV));
        }
    }

    private List<ALCameraDevice> Z0(Collection<BaseALIoTDevice> collection) {
        ArrayList arrayList = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : collection) {
            if (baseALIoTDevice instanceof ALCameraDevice) {
                arrayList.add((ALCameraDevice) baseALIoTDevice);
            }
        }
        return arrayList;
    }

    private boolean Z1(TPDiscoverDevice tPDiscoverDevice) {
        if (tPDiscoverDevice == null) {
            return false;
        }
        TDPIoTDevice tdpIoTDevice = tPDiscoverDevice.getTdpIoTDevice();
        DeviceContextImpl kasaUdpDevice = tPDiscoverDevice.getKasaUdpDevice();
        String deviceIdMd5 = tdpIoTDevice != null ? tdpIoTDevice.getDeviceIdMd5() : kasaUdpDevice != null ? ac0.a.h(kasaUdpDevice.getDeviceId()) : "";
        if (!TextUtils.isEmpty(deviceIdMd5)) {
            if (this.S.contains(deviceIdMd5)) {
                return true;
            }
            if (this.T.contains(deviceIdMd5)) {
                this.U.add(deviceIdMd5);
                return true;
            }
        }
        return false;
    }

    private void Z3(TPRobotDeviceContext tPRobotDeviceContext) {
        x80.e eVar = this.f70138r.get(tPRobotDeviceContext.getDeviceIdMD5());
        if (eVar != null) {
            eVar.A(tPRobotDeviceContext);
        } else {
            this.f70138r.put(tPRobotDeviceContext.getDeviceIdMD5(), new x80.e(tPRobotDeviceContext));
        }
    }

    private boolean a2(String str) {
        BaseALIoTDevice baseALIoTDevice = this.f70134n.get(str);
        return (baseALIoTDevice == null || baseALIoTDevice.getTDPDevice() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a4(List<ThingDevice> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (ThingDevice thingDevice : list) {
            String strH = ac0.a.h(thingDevice.getThingName());
            if (!TextUtils.isEmpty(strH)) {
                BaseALIoTDevice baseALIoTDeviceT2 = this.f70134n.get(strH);
                if (baseALIoTDeviceT2 != null) {
                    baseALIoTDeviceT2.setThingDevice(thingDevice);
                    baseALIoTDeviceT2.setBackupFromCache(false);
                } else {
                    baseALIoTDeviceT2 = t2(thingDevice);
                    this.f70134n.put(strH, baseALIoTDeviceT2);
                }
                o3(baseALIoTDeviceT2);
            }
        }
        b3();
        V2();
    }

    private boolean b2(TPDiscoverDevice tPDiscoverDevice) {
        ThingDevice thingDevice;
        boolean z11;
        boolean z12;
        String strH1 = h1();
        if (TextUtils.isEmpty(strH1)) {
            qb0.a.b("DebugCamera:  isTDPDeviceOwner 0000userName = " + strH1);
            return false;
        }
        String strH = ac0.a.h(strH1);
        if (tPDiscoverDevice == null) {
            return false;
        }
        TDPIoTDevice tdpIoTDevice = tPDiscoverDevice.getTdpIoTDevice();
        DeviceContextImpl kasaUdpDevice = tPDiscoverDevice.getKasaUdpDevice();
        if (tdpIoTDevice != null) {
            return EnumDeviceType.fromType(tdpIoTDevice.getDeviceType()).isKasaIoT() ? strH != null && strH.equalsIgnoreCase(tdpIoTDevice.getOwner()) : (strH == null || tdpIoTDevice.isFactoryDefault() || !strH.equalsIgnoreCase(tdpIoTDevice.getOwner())) ? false : true;
        }
        if (kasaUdpDevice == null) {
            return false;
        }
        boolean z13 = strH1.equalsIgnoreCase(kasaUdpDevice.getUsername()) || strH1.equals(kasaUdpDevice.getBoundEmail());
        if (DeviceRegistry.IOT_CAMERA.equals(kasaUdpDevice.getDeviceType()) || DeviceRegistry.IOT_HUB.equals(kasaUdpDevice.getDeviceType())) {
            if (this.f70143w.q0(kasaUdpDevice.getDeviceId()) != null) {
                kasaUdpDevice.setUsername(u10.a.f());
                kasaUdpDevice.setPassword(u10.a.j());
            } else {
                if (kasaUdpDevice.getDeviceId() != null) {
                    BaseALIoTDevice baseALIoTDevice = this.f70134n.get(ac0.a.h(kasaUdpDevice.getDeviceId()));
                    if (baseALIoTDevice != null && baseALIoTDevice.getThingDevice() != null && (thingDevice = baseALIoTDevice.getThingDevice()) != null && thingDevice.getRole() == 0) {
                        kasaUdpDevice.setUsername(u10.a.f());
                        kasaUdpDevice.setPassword(u10.a.j());
                    }
                }
                z11 = false;
            }
            z11 = true;
        } else {
            z11 = false;
        }
        boolean z14 = TextUtils.isEmpty(kasaUdpDevice.getUsername()) && this.f70134n.get(ac0.a.h(kasaUdpDevice.getDeviceId())) != null;
        ArrayList arrayList = new ArrayList(this.f70135o.values());
        if (arrayList.isEmpty()) {
            z12 = false;
        } else {
            Iterator it = arrayList.iterator();
            z12 = false;
            while (it.hasNext()) {
                if (new ALKasaDevice(kasaUdpDevice).equals((ALKasaDevice) it.next())) {
                    if (TextUtils.isEmpty(kasaUdpDevice.getUsername())) {
                        z12 = true;
                    } else {
                        this.f70135o.remove(ac0.a.h(kasaUdpDevice.getDeviceId()));
                    }
                }
            }
        }
        return z13 || z11 || z14 || z12;
    }

    private void c1(@NonNull BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice instanceof ALCameraDevice) {
            k80.a.f80695d.h(baseALIoTDevice);
        } else {
            k80.a.f80698g.h(baseALIoTDevice);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c2() throws Exception {
        this.f70146z.f0();
        this.f70146z.Y();
    }

    private void c3() {
        ArrayList<BaseALIoTDevice> arrayList = new ArrayList(this.f70134n.values());
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        List<ALKasaDevice> arrayList5 = new ArrayList<>();
        ArrayList arrayList6 = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : arrayList) {
            boolean z11 = baseALIoTDevice instanceof ALCameraDevice;
            if (z11) {
                arrayList3.add((ALCameraDevice) baseALIoTDevice);
            }
            if (z11 && baseALIoTDevice.isCamera()) {
                ALCameraDevice aLCameraDevice = (ALCameraDevice) baseALIoTDevice;
                arrayList2.add(aLCameraDevice);
                MediaDevice mediaDevice = new MediaDevice();
                mediaDevice.setDeviceId(baseALIoTDevice.getDeviceId());
                mediaDevice.setDeviceLocal(g80.d.f(baseALIoTDevice.getDeviceIdMD5()));
                mediaDevice.setDeviceRemoteOnline(g80.d.k(baseALIoTDevice));
                mediaDevice.setLocalIp(g80.d.b(baseALIoTDevice.getDeviceIdMD5()));
                mediaDevice.setDeviceMac(baseALIoTDevice.getDeviceMac());
                mediaDevice.setUserSharePassword(g80.d.c(baseALIoTDevice));
                mediaDevice.setUserShareUsername(g80.d.d(baseALIoTDevice));
                mediaDevice.setP2PAvailable(g80.d.m(baseALIoTDevice));
                mediaDevice.setModel(baseALIoTDevice.getDeviceModel());
                mediaDevice.setUserRoleTypeDevice(baseALIoTDevice.isUserRoleTypeDevice());
                mediaDevice.setSubDevice(baseALIoTDevice.isSubDevice());
                mediaDevice.setParentDeviceId(baseALIoTDevice.getParentDeviceId());
                if (aLCameraDevice.getCameraComponent() != null) {
                    CameraComponent cameraComponent = aLCameraDevice.getCameraComponent();
                    ComponentType componentType = ComponentType.VIDEO;
                    mediaDevice.setForceMainStream(cameraComponent.hasComponent(componentType) && aLCameraDevice.getCameraComponent().getComponent(componentType) >= 2);
                }
                mediaDevice.setAppServerUrl(baseALIoTDevice.getAppServerUrl());
                mediaDevice.setSupportIoTCloud(baseALIoTDevice.isSupportIoTCloud());
                mediaDevice.setIotThingUrl(aLCameraDevice.getThingUrl());
                mediaDevice.setSupportMinorStream(aLCameraDevice.isSupportChangeHLQ());
                mediaDevice.setRelayPreConnectionEnable(H3(baseALIoTDevice));
                arrayList4.add(mediaDevice);
            } else if (baseALIoTDevice instanceof ALKasaDevice) {
                arrayList5.add((ALKasaDevice) baseALIoTDevice);
            }
            if ((g80.g.b(baseALIoTDevice.getDeviceId()) || baseALIoTDevice.isTapoPowerStripParentDevice() || baseALIoTDevice.isTapoSwitchParentDevice()) ? false : true) {
                arrayList6.add(baseALIoTDevice);
            }
        }
        qb0.a.d(this.f70130j, "sendIoDeviceUpdateEventInterval Kasa Preconfigured Devices: " + g80.l.l(new ArrayList(this.f70135o.values()), new yf0.l() { // from class: d80.o
            @Override // yf0.l
            public final Object invoke(Object obj) {
                return ((ALKasaDevice) obj).getDeviceId();
            }
        }));
        for (ALKasaDevice aLKasaDevice : this.f70135o.values()) {
            if (!arrayList5.contains(aLKasaDevice)) {
                arrayList5.add(aLKasaDevice);
                if (!g80.g.b(aLKasaDevice.getDeviceId())) {
                    arrayList6.add(aLKasaDevice);
                }
            }
        }
        this.I.postValue(arrayList2);
        this.J.postValue(arrayList3);
        this.K.postValue(arrayList5);
        this.G.postValue(arrayList6);
        this.H.postValue(arrayList);
        MediaDeviceAPI.refreshDeviceList(arrayList4, new a1());
        qb0.a.d(this.f70130j, "sendIoTDeviceUpdateEventInterval info: \nTapoCameraDeviceList Size: " + arrayList2.size() + "\nTapoCameraProtocolDeviceList Size: " + arrayList3.size() + "\nKasaDeviceList Size: " + arrayList5.size() + " Details: " + g80.l.l(arrayList5, new yf0.l() { // from class: d80.o
            @Override // yf0.l
            public final Object invoke(Object obj) {
                return ((ALKasaDevice) obj).getDeviceId();
            }
        }) + "\nAllDeviceList Size: " + arrayList6.size() + " Details: " + g80.l.l(arrayList6, new lt.a0()) + "\nEntirelyAllDeviceList Size: " + arrayList.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<CloudAndTDPBean> d1(m10.a aVar, boolean z11) {
        qb0.a.b("retryGetCloudDeviceList");
        return ze0.q.n1(O0(aVar), S0(), I2(z11), new r0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d2(io.reactivex.disposables.b bVar) throws Exception {
        this.F.x();
    }

    private ze0.q<i80.a> d3(Application application, String str, int i11, String str2, String str3) {
        return i80.d.f(application, str, i11, str2, str3).i0(new x0()).p(new i80.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<IoTResult<Map<String, BaseALIoTDevice>>> e1(m10.a aVar) {
        qb0.a.d("loginAndRetry", "loginAndGetCloudDeviceListAndThingShadowList");
        return ze0.q.m1(P0(), T0(), new x(aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e2(Boolean bool) throws Exception {
        if (this.U.isEmpty()) {
            return;
        }
        List<BaseALIoTDevice> value = this.G.getValue();
        if (value != null && !value.isEmpty()) {
            String strH = ac0.a.h(h1());
            List<String> listB = j80.f.b(strH);
            ArrayList arrayList = new ArrayList();
            for (BaseALIoTDevice baseALIoTDevice : value) {
                String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
                if (this.U.contains(deviceIdMD5) && !listB.contains(deviceIdMD5)) {
                    arrayList.add(baseALIoTDevice.getDeviceName());
                    listB.add(deviceIdMD5);
                }
            }
            if (!arrayList.isEmpty()) {
                j80.f.c(strH, listB);
                this.V.postValue(arrayList);
            }
        }
        this.U.clear();
    }

    private ze0.q<IoTResult<Map<String, BaseALIoTDevice>>> f1(m10.a aVar) {
        return e1(aVar).E(new u()).q0(new t(aVar)).K0(new IoTResult<>(0, new HashMap()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f2(m10.a aVar, Boolean bool) throws Exception {
        D2(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g2(m10.a aVar, Boolean bool) throws Exception {
        D2(aVar);
    }

    private String h1() {
        return this.f88749b.e().getCloudUserName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h2(io.reactivex.disposables.b bVar) throws Exception {
        this.F.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i2(Map map) throws Exception {
        this.F.m();
        R1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<BaseALIoTDevice> j1(List<BaseALIoTDevice> list) {
        ArrayList arrayList = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : list) {
            if (baseALIoTDevice != null && V1(baseALIoTDevice.isUserRoleTypeDevice(), baseALIoTDevice.isSupportIoTCloud(), baseALIoTDevice.getFamilyId())) {
                arrayList.add(baseALIoTDevice);
            }
        }
        return arrayList;
    }

    private ze0.q<i80.b> j3(Application application, String str, int i11, String str2, String str3) {
        return i80.d.f(application, str, i11, str2, str3).i0(new z0()).p(new i80.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t k2(boolean z11, Boolean bool) throws Exception {
        return z11 ? w2() : ze0.q.h0(new HashMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l2(Boolean bool) throws Exception {
        synchronized (this.f70131k) {
            String strH1 = h1();
            if (TextUtils.isEmpty(strH1)) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (BaseALIoTDevice baseALIoTDevice : this.f70134n.values()) {
                if (baseALIoTDevice instanceof ALCameraDevice) {
                    arrayList2.add(new CameraDeviceCache((ALCameraDevice) baseALIoTDevice));
                } else if (baseALIoTDevice instanceof ALRobotDevice) {
                    arrayList3.add(new RobotDeviceCache((ALRobotDevice) baseALIoTDevice));
                } else if (baseALIoTDevice instanceof ALKasaDevice) {
                    arrayList4.add(new com.tplink.libkasanetwork.bean.b((ALKasaDevice) baseALIoTDevice));
                } else if (baseALIoTDevice instanceof ALIoTDevice) {
                    arrayList.add(new IoTDeviceCache((ALIoTDevice) baseALIoTDevice));
                }
            }
            String strH = ac0.a.h(strH1);
            w10.d.m(strH, arrayList, "iot_device_list_not_camera", "iot_device_list_not_camera");
            w10.d.m(strH, arrayList2, "only_camera_device_list", "only_camera_device_list");
            KasaSerializeUtils.c(strH, arrayList4, "kasa_device_list", "kasa_device_list");
            X2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m2(Integer num) throws Exception {
        c3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n2(Boolean bool) throws Exception {
        b3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n3(m10.a aVar, List<TCDeviceBean> list, List<ThingDevice> list2) {
        this.B.V(aVar, list, list2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o2() throws Exception {
        this.P.postValue(Boolean.TRUE);
        V2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<IoTResult<Map<String, BaseALIoTDevice>>> p2(final m10.a aVar) {
        qb0.a.d("loginAndRetry", "loginAndGetCloudDeviceListAndThingShadowList");
        return B0(aVar).G(new df0.g() { // from class: d80.u
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f74520a.f2(aVar, (Boolean) obj);
            }
        }).P(new w(aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<CloudAndTDPBean> q2(final m10.a aVar, boolean z11) {
        qb0.a.d("loginAndRetry", "loginAndRetryGetCloudDeviceList");
        return B0(aVar).G(new df0.g() { // from class: d80.t
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f74518a.g2(aVar, (Boolean) obj);
            }
        }).P(new p0(aVar, z11));
    }

    private TPCameraDeviceContext q3(ALCameraDevice aLCameraDevice, n7.b bVar) {
        TPBaseDeviceContext tPCameraDeviceContext = this.f70133m.get(aLCameraDevice.getDeviceIdMD5());
        if (tPCameraDeviceContext instanceof TPCameraDeviceContext) {
            tPCameraDeviceContext.setIoTDevice(aLCameraDevice);
        } else {
            tPCameraDeviceContext = new TPCameraDeviceContext(bVar, aLCameraDevice);
            this.f70133m.put(tPCameraDeviceContext.getDeviceIdMD5(), tPCameraDeviceContext);
        }
        TPCameraDeviceContext tPCameraDeviceContext2 = (TPCameraDeviceContext) tPCameraDeviceContext;
        U3(tPCameraDeviceContext2);
        return tPCameraDeviceContext2;
    }

    private TPCameraDeviceContext r3(String str) {
        TPBaseDeviceContext tPCameraDeviceContext = this.f70133m.get(str);
        if (tPCameraDeviceContext instanceof TPCameraDeviceContext) {
            BaseALIoTDevice baseALIoTDevice = this.f70134n.get(str);
            if (baseALIoTDevice instanceof ALCameraDevice) {
                ((TPCameraDeviceContext) tPCameraDeviceContext).setIoTDevice((ALCameraDevice) baseALIoTDevice);
            }
        } else {
            BaseALIoTDevice baseALIoTDevice2 = this.f70134n.get(str);
            tPCameraDeviceContext = baseALIoTDevice2 instanceof ALCameraDevice ? new TPCameraDeviceContext(this.f88749b, (ALCameraDevice) baseALIoTDevice2) : new TPCameraDeviceContext(str, this.f88749b);
            this.f70133m.put(str, tPCameraDeviceContext);
        }
        TPCameraDeviceContext tPCameraDeviceContext2 = (TPCameraDeviceContext) tPCameraDeviceContext;
        U3(tPCameraDeviceContext2);
        return tPCameraDeviceContext2;
    }

    private BaseALIoTDevice t2(@NonNull ThingDevice thingDevice) {
        return thingDevice.isKasa() ? new ALKasaDevice(thingDevice) : thingDevice.isCameraObject() ? new ALCameraDevice(thingDevice) : thingDevice.isRobot() ? new ALRobotDevice(thingDevice) : new ALIoTDevice(thingDevice);
    }

    private ze0.q<Boolean> u0(m10.a aVar) {
        return w0().P(new c1(aVar)).R0(jf0.a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u2() {
        for (BaseALIoTDevice baseALIoTDevice : this.f70134n.values()) {
            baseALIoTDevice.setDeviceState(EnumIoTDeviceState.OFFLINE);
            qz.d.d("TPIoTClientManager#offlineIoTDeviceList", new DeviceOfflineReasonException("App本地离线状态，将所有设备置为离线"), this.f70133m.get(baseALIoTDevice.getDeviceIdMD5()));
        }
        b3();
    }

    private ThingContext v3(ALIoTDevice aLIoTDevice, n7.b bVar) {
        TPBaseDeviceContext thingContext = this.f70133m.get(aLIoTDevice.getDeviceIdMD5());
        if (thingContext instanceof ThingContext) {
            thingContext.setIoTDevice(aLIoTDevice);
        } else {
            thingContext = new ThingContext(bVar, aLIoTDevice);
            this.f70133m.put(thingContext.getDeviceIdMD5(), thingContext);
        }
        ThingContext thingContext2 = (ThingContext) thingContext;
        X3(thingContext2);
        return thingContext2;
    }

    private ze0.q<Boolean> w0() {
        return ze0.q.Z(new d1());
    }

    private ze0.t<Map<String, TPDiscoverDevice>> w2() {
        return this.E.k(2, 500, 1200).i0(new q1());
    }

    private ThingContext w3(String str) {
        TPBaseDeviceContext thingContext = this.f70133m.get(str);
        if (thingContext instanceof ThingContext) {
            BaseALIoTDevice baseALIoTDevice = this.f70134n.get(str);
            if (baseALIoTDevice instanceof ALIoTDevice) {
                ((ThingContext) thingContext).setIoTDevice((ALIoTDevice) baseALIoTDevice);
            }
        } else {
            BaseALIoTDevice baseALIoTDevice2 = this.f70134n.get(str);
            thingContext = baseALIoTDevice2 instanceof ALIoTDevice ? new ThingContext(this.f88749b, (ALIoTDevice) baseALIoTDevice2) : new ThingContext(str, this.f88749b);
            this.f70133m.put(str, thingContext);
        }
        return (ThingContext) thingContext;
    }

    private ze0.q<Boolean> x0(m10.a aVar, String str, int i11, String str2) {
        return this.f70140t.N(M0().getCloudUserName(), M0().getPassword(), aVar.b(), str, i11, str2, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<Map<String, TPDiscoverDevice>> x2() {
        return this.E.c(w10.c.x()).H(new df0.g() { // from class: d80.w
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f74523a.h2((io.reactivex.disposables.b) obj);
            }
        }).i0(new p1()).G(new df0.g() { // from class: d80.x
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f74524a.i2((Map) obj);
            }
        }).B(new df0.a() { // from class: d80.l
            @Override // df0.a
            public final void run() throws Exception {
                TPIoTClientManager.j2();
            }
        });
    }

    private ThingContext x3(String str) {
        TPBaseDeviceContext thingContext = this.f70133m.get(str);
        if (!(thingContext instanceof ThingContext)) {
            thingContext = new ThingContext(str, this.f88749b);
            this.f70133m.put(thingContext.getDeviceIdMD5(), thingContext);
        }
        return (ThingContext) thingContext;
    }

    private TPBaseDeviceContext y0(BaseALIoTDevice baseALIoTDevice, TPBaseDeviceContext tPBaseDeviceContext) {
        boolean z11 = tPBaseDeviceContext instanceof TPCameraDeviceContext;
        if ((baseALIoTDevice instanceof ALCameraDevice) && !z11) {
            TPCameraDeviceContext tPCameraDeviceContext = new TPCameraDeviceContext(this.f88749b, (ALCameraDevice) baseALIoTDevice);
            this.f70133m.put(baseALIoTDevice.getDeviceIdMD5(), tPCameraDeviceContext);
            return tPCameraDeviceContext;
        }
        boolean z12 = tPBaseDeviceContext instanceof KasaDeviceContext;
        if ((baseALIoTDevice instanceof ALKasaDevice) && !z12) {
            KasaDeviceContext kasaDeviceContext = new KasaDeviceContext(this.f88749b, (ALKasaDevice) baseALIoTDevice);
            this.f70133m.put(baseALIoTDevice.getDeviceIdMD5(), kasaDeviceContext);
            return kasaDeviceContext;
        }
        boolean z13 = tPBaseDeviceContext instanceof TPRobotDeviceContext;
        if ((baseALIoTDevice instanceof ALRobotDevice) && !z13) {
            TPRobotDeviceContext tPRobotDeviceContext = new TPRobotDeviceContext(this.f88749b, baseALIoTDevice);
            this.f70133m.put(baseALIoTDevice.getDeviceIdMD5(), tPRobotDeviceContext);
            return tPRobotDeviceContext;
        }
        boolean z14 = tPBaseDeviceContext instanceof ThingContext;
        if (!(baseALIoTDevice instanceof ALIoTDevice) || z14) {
            return tPBaseDeviceContext;
        }
        ThingContext thingContext = new ThingContext(this.f88749b, (ALIoTDevice) baseALIoTDevice);
        this.f70133m.put(baseALIoTDevice.getDeviceIdMD5(), thingContext);
        return thingContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<Boolean> y2() {
        io.reactivex.subjects.c<Map<String, TPDiscoverDevice>> cVar = this.W;
        if (cVar == null || cVar.t1()) {
            this.W = ReplaySubject.x1().v1();
            K1().R0(jf0.a.c()).L0();
        }
        return this.W.i0(new n1()).P(new l1()).P(new k1());
    }

    private TPRobotDeviceContext y3(String str) {
        TPBaseDeviceContext tPRobotDeviceContext = this.f70133m.get(str);
        if (!(tPRobotDeviceContext instanceof TPRobotDeviceContext)) {
            tPRobotDeviceContext = new TPRobotDeviceContext(str, this.f88749b);
            this.f70133m.put(tPRobotDeviceContext.getDeviceIdMD5(), tPRobotDeviceContext);
        }
        return (TPRobotDeviceContext) tPRobotDeviceContext;
    }

    private boolean z0() {
        ThingFirmware thingFirmware;
        Map<String, ThingFirmware> map = this.M;
        if (map != null && !map.isEmpty()) {
            for (String str : this.M.keySet()) {
                BaseALIoTDevice baseALIoTDevice = this.f70134n.get(str);
                if (baseALIoTDevice != null && baseALIoTDevice.getDeviceState() != EnumIoTDeviceState.OFFLINE && (thingFirmware = this.M.get(str)) != null && thingFirmware.isNeedToUpgrade()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<Boolean> z1(List<BaseALIoTDevice> list) {
        return A1(list).P(new s());
    }

    private ze0.q<Boolean> z2(List<BaseALIoTDevice> list) {
        return A1(list).P(new k0());
    }

    public ze0.q<Boolean> A2(m10.a aVar, boolean z11) {
        return X1() ? F2(aVar, z11) : E2(aVar, z11);
    }

    public ze0.q<Boolean> B0(m10.a aVar) {
        return this.f70140t.L0(M0(), aVar.b(), aVar.i(), aVar.h(), aVar.g(), aVar.f(), aVar.c(), false);
    }

    public b20.a B1(String str) {
        if (str == null) {
            return new b20.a();
        }
        b20.a aVar = this.f70139s.get(str);
        if (aVar != null || TextUtils.isEmpty(str)) {
            return aVar;
        }
        b20.a aVar2 = new b20.a();
        this.f70139s.put(str, aVar2);
        return aVar2;
    }

    public ze0.q<Boolean> B2(boolean z11) {
        return G2(z11).P(new j0());
    }

    public MediatorLiveData<List<ALKasaDevice>> D1() {
        return this.K;
    }

    public List<ALKasaDevice> E1() {
        return new ArrayList(this.f70135o.values());
    }

    public ze0.q<Boolean> E2(m10.a aVar, boolean z11) {
        return ze0.q.m1(S3(this.f70140t.d0(), aVar), I2(z11), new i0()).P(new h0(aVar));
    }

    public MutableLiveData<List<String>> F1() {
        return this.V;
    }

    public ze0.q<Boolean> F2(m10.a aVar, boolean z11) {
        return d1(aVar, z11).q0(new d0(aVar, z11)).i0(new c0(aVar)).G(new b0()).P(new a0());
    }

    public void F3(BaseALIoTDevice baseALIoTDevice) {
        o3(N1(baseALIoTDevice, true));
    }

    public MutableLiveData<Boolean> G1() {
        return this.R;
    }

    public x80.e H1(String str) {
        if (str == null) {
            return new x80.e();
        }
        x80.e eVar = this.f70138r.get(str);
        if (eVar != null || TextUtils.isEmpty(str)) {
            return eVar;
        }
        x80.e eVar2 = new x80.e();
        this.f70138r.put(str, eVar2);
        return eVar2;
    }

    public ze0.q<Boolean> H2() {
        return J2(H0());
    }

    public void I0(String str) {
        String strH;
        TPBaseDeviceContext tPBaseDeviceContext = this.f70133m.get(str);
        BaseALIoTDevice ioTDevice = tPBaseDeviceContext != null ? tPBaseDeviceContext.getIoTDevice() : null;
        ALIoTDevice aLIoTDevice = ioTDevice instanceof ALIoTDevice ? (ALIoTDevice) ioTDevice : null;
        if (aLIoTDevice != null) {
            TPDiscoverDevice tDPDevice = aLIoTDevice.getTDPDevice();
            TDPIoTDevice tdpIoTDevice = tDPDevice != null ? tDPDevice.getTdpIoTDevice() : null;
            if (tdpIoTDevice == null || tdpIoTDevice.isFactoryDefault()) {
                return;
            }
            String strH1 = h1();
            if (TextUtils.isEmpty(strH1) || (strH = ac0.a.h(strH1)) == null || !strH.equalsIgnoreCase(tdpIoTDevice.getOwner())) {
                return;
            }
            r1(str).q(q30.d.a(this.f88749b.e(), tdpIoTDevice));
        }
    }

    public void I3(String str) {
        for (BaseALIoTDevice baseALIoTDevice : new ArrayList(this.f70134n.values())) {
            if (baseALIoTDevice.isTapoSubDevice() && TextUtils.equals(baseALIoTDevice.getParentDeviceIDMD5(), str)) {
                baseALIoTDevice.setDeviceState(EnumIoTDeviceState.OFFLINE);
            }
        }
    }

    public void J0(String str) {
        TPBaseDeviceContext tPBaseDeviceContext = this.f70133m.get(str);
        BaseALIoTDevice ioTDevice = tPBaseDeviceContext != null ? tPBaseDeviceContext.getIoTDevice() : null;
        ALIoTDevice aLIoTDevice = ioTDevice instanceof ALIoTDevice ? (ALIoTDevice) ioTDevice : null;
        if (aLIoTDevice != null) {
            TPDiscoverDevice tDPDevice = aLIoTDevice.getTDPDevice();
            TDPIoTDevice tdpIoTDevice = tDPDevice != null ? tDPDevice.getTdpIoTDevice() : null;
            if (tdpIoTDevice == null || !tdpIoTDevice.isFactoryDefault()) {
                return;
            }
            r1(str).q(q30.d.a(u10.a.h().e(), tdpIoTDevice));
        }
    }

    public void J1() {
        io.reactivex.subjects.c<Map<String, TPDiscoverDevice>> cVar = this.W;
        if (cVar == null || cVar.t1()) {
            this.W = ReplaySubject.x1().v1();
            K1().R0(jf0.a.c()).L0();
        }
    }

    public void K2(String str) {
        BaseALIoTDevice baseALIoTDevice = this.f70134n.get(str);
        ALKasaDevice aLKasaDevice = this.f70135o.get(str);
        if (baseALIoTDevice != null) {
            n1(str).g(baseALIoTDevice).R0(jf0.a.c()).L0();
        } else if (aLKasaDevice != null) {
            k80.a.f80692a.g(aLKasaDevice).R0(jf0.a.c()).L0();
        }
        O2(str);
    }

    public void M2(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f70137q.remove(str);
    }

    public BaseALIoTDevice N1(BaseALIoTDevice baseALIoTDevice, boolean z11) {
        BaseALIoTDevice baseALIoTDevice2 = this.f70134n.get(baseALIoTDevice.getDeviceIdMD5());
        if (baseALIoTDevice2 == null) {
            this.f70134n.put(baseALIoTDevice.getDeviceIdMD5(), baseALIoTDevice);
            return baseALIoTDevice;
        }
        if (baseALIoTDevice.getLocalIoTDevice() != null) {
            baseALIoTDevice2.setLocalIoTDevice(baseALIoTDevice.getLocalIoTDevice());
        }
        if (baseALIoTDevice.getTDPDevice() != null) {
            baseALIoTDevice2.setTDPDevice(baseALIoTDevice.getTDPDevice());
        }
        if (baseALIoTDevice.getCloudIoTDevice() != null) {
            baseALIoTDevice2.setCloudIoTDevice(baseALIoTDevice.getCloudIoTDevice());
        }
        if (baseALIoTDevice.getThingDevice() != null) {
            baseALIoTDevice2.setThingDevice(baseALIoTDevice.getThingDevice());
        }
        if (z11) {
            baseALIoTDevice2.setDataFromThing(baseALIoTDevice.isDataFromThing());
        }
        baseALIoTDevice2.setBackupFromCache(baseALIoTDevice.isBackupFromCache());
        return baseALIoTDevice2;
    }

    public void N2() {
        Iterator<Map.Entry<String, BaseALIoTDevice>> it = this.f70134n.entrySet().iterator();
        while (it.hasNext()) {
            BaseALIoTDevice value = it.next().getValue();
            if (value instanceof ALCameraDevice) {
                value.setTDPDevice(null);
            }
        }
        b3();
    }

    public MutableLiveData<Boolean> O1() {
        return this.N;
    }

    public void O2(String str) {
        this.f70134n.remove(str);
        TPBaseDeviceContext tPBaseDeviceContextRemove = this.f70133m.remove(str);
        if (tPBaseDeviceContextRemove != null) {
            com.tplink.libtpnetwork.IoTNetwork.repository.base.d.i(tPBaseDeviceContextRemove);
        }
        this.f70136p.remove(str);
        this.f70137q.remove(str);
        this.f70138r.remove(str);
        this.f70139s.remove(str);
        P2(str);
    }

    public ze0.q<Boolean> P3(TCAccountBean tCAccountBean, m10.a aVar, boolean z11, String str, int i11, String str2) {
        io.reactivex.subjects.c<Boolean> cVar = this.X;
        if (cVar == null || cVar.t1()) {
            this.X = ReplaySubject.x1().v1();
            J3(z11).R0(jf0.a.c()).L0();
        }
        return O3(tCAccountBean, aVar, true, str, i11, str2);
    }

    public MutableLiveData<List<BaseALIoTDevice>> Q0() {
        return this.G;
    }

    public void Q2(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f70135o.remove(str);
        X2();
    }

    public ze0.q<Boolean> Q3(TCAccountBean tCAccountBean, m10.a aVar, boolean z11, Boolean bool) {
        io.reactivex.subjects.c<Boolean> cVar = this.X;
        if (cVar == null || cVar.t1()) {
            this.X = ReplaySubject.x1().v1();
            J3(z11).R0(jf0.a.c()).L0();
        }
        return R3(tCAccountBean, aVar, true, bool);
    }

    public void R0() {
        ArrayList<BaseALIoTDevice> arrayList;
        try {
            arrayList = new ArrayList(this.f70134n.values());
        } catch (Exception unused) {
            arrayList = new ArrayList();
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : arrayList) {
            if (baseALIoTDevice.getDeviceState() == EnumIoTDeviceState.ONLINE && (baseALIoTDevice instanceof ALIoTDevice)) {
                arrayList2.add(baseALIoTDevice);
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        A1(arrayList2).G(new r1()).L0();
    }

    public void R2(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f70143w.b1(str);
    }

    public void T1(m10.a aVar, boolean z11) {
        Trace.beginSection("TPIoTClientManager#initDeviceList");
        U2();
        for (BaseALIoTDevice baseALIoTDevice : new ArrayList(this.f70134n.values())) {
            if (baseALIoTDevice != null) {
                o3(baseALIoTDevice);
            }
        }
        Trace.endSection();
    }

    public void T2(TCAccountBean tCAccountBean) {
        T3(tCAccountBean);
        this.B.M();
        S2();
    }

    public boolean U1(Throwable th2) {
        if (!(th2 instanceof CloudAccountV2Exception)) {
            return false;
        }
        CloudAccountV2Exception cloudAccountV2Exception = (CloudAccountV2Exception) th2;
        if (cloudAccountV2Exception.getLoginV2Result() == null) {
            return false;
        }
        int iD = r10.a.d(cloudAccountV2Exception.getLoginV2Result().getErrorCode());
        if (iD == -23003 || iD == -20681 || iD == -20661 || iD == -20615 || iD == -20607 || iD == -20212 || iD == -20202 || iD == -20200 || iD == -20004 || iD == -20677 || iD == -20676) {
            return true;
        }
        switch (iD) {
            case ErrorConstants.APP_ACCOUNT_INACTIVE /* -20602 */:
            case ErrorConstants.APP_CREDENTIAL_MISMATCH /* -20601 */:
            case -20600:
                return true;
            default:
                return false;
        }
    }

    public void U2() {
        List<IoTDeviceCache> listE;
        List listE2;
        List arrayList;
        List listB;
        List listB2;
        String strH1 = h1();
        if (TextUtils.isEmpty(strH1)) {
            return;
        }
        qb0.a.b("restoreIoTDeviceListLocalCache start restore...");
        String strH = ac0.a.h(strH1);
        try {
            listE = w10.d.e(strH, "iot_device_list_not_camera", "iot_device_list_not_camera", IoTDeviceCache.class);
        } catch (Exception e11) {
            ArrayList arrayList2 = new ArrayList();
            qb0.a.f("restoreIoTDeviceListLocalCache iotDeviceCacheList ", Log.getStackTraceString(e11));
            listE = arrayList2;
        }
        try {
            listE2 = w10.d.e(strH, "only_camera_device_list", "only_camera_device_list", CameraDeviceCache.class);
        } catch (Exception e12) {
            ArrayList arrayList3 = new ArrayList();
            qb0.a.f("restoreIoTDeviceListLocalCache cameraDeviceCacheList ", Log.getStackTraceString(e12));
            listE2 = arrayList3;
        }
        try {
            arrayList = w10.d.e(strH, "robot_device_list", "robot_device_list", RobotDeviceCache.class);
        } catch (Exception unused) {
            arrayList = new ArrayList();
        }
        try {
            listB = KasaSerializeUtils.b(strH, "kasa_device_list", "kasa_device_list", com.tplink.libkasanetwork.bean.b.class);
        } catch (Exception e13) {
            ArrayList arrayList4 = new ArrayList();
            qb0.a.f("restoreIoTDeviceListLocalCache kasaDeviceCacheList ", Log.getStackTraceString(e13));
            listB = arrayList4;
        }
        try {
            listB2 = KasaSerializeUtils.b(strH, "kasa_preconfigured_device_list", "kasa_preconfigured_device_list", com.tplink.libkasanetwork.bean.b.class);
        } catch (Exception e14) {
            ArrayList arrayList5 = new ArrayList();
            qb0.a.f("restoreIoTDeviceListLocalCache kasaPreconfiguredDeviceList ", Log.getStackTraceString(e14));
            listB2 = arrayList5;
        }
        this.S = j80.f.b(strH);
        this.f70134n.clear();
        if (listE != null && !listE.isEmpty()) {
            for (IoTDeviceCache ioTDeviceCache : listE) {
                if (!ioTDeviceCache.isCameraObject() && !ioTDeviceCache.isRobot()) {
                    ALIoTDevice aLIoTDevice = new ALIoTDevice(ioTDeviceCache);
                    String deviceIdMD5 = aLIoTDevice.getDeviceIdMD5();
                    if (!TextUtils.isEmpty(deviceIdMD5)) {
                        this.f70134n.put(deviceIdMD5, aLIoTDevice);
                    }
                }
            }
        }
        if (listE2 != null && !listE2.isEmpty()) {
            Iterator it = listE2.iterator();
            while (it.hasNext()) {
                ALCameraDevice aLCameraDevice = new ALCameraDevice((CameraDeviceCache) it.next());
                String deviceIdMD52 = aLCameraDevice.getDeviceIdMD5();
                if (!TextUtils.isEmpty(deviceIdMD52)) {
                    this.f70134n.put(deviceIdMD52, aLCameraDevice);
                }
            }
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ALRobotDevice aLRobotDevice = new ALRobotDevice((RobotDeviceCache) it2.next());
                String deviceIdMD53 = aLRobotDevice.getDeviceIdMD5();
                if (!TextUtils.isEmpty(deviceIdMD53)) {
                    this.f70134n.put(deviceIdMD53, aLRobotDevice);
                }
            }
        }
        if (listB != null && !listB.isEmpty()) {
            Iterator it3 = listB.iterator();
            while (it3.hasNext()) {
                ALKasaDevice aLKasaDevice = new ALKasaDevice((com.tplink.libkasanetwork.bean.b) it3.next());
                String deviceIdMD54 = aLKasaDevice.getDeviceIdMD5();
                if (!TextUtils.isEmpty(deviceIdMD54)) {
                    this.f70134n.put(deviceIdMD54, aLKasaDevice);
                }
            }
        }
        if (listB2 != null && !listB2.isEmpty()) {
            Iterator it4 = listB2.iterator();
            while (it4.hasNext()) {
                ALKasaDevice aLKasaDevice2 = new ALKasaDevice((com.tplink.libkasanetwork.bean.b) it4.next());
                String deviceIdMD55 = aLKasaDevice2.getDeviceIdMD5();
                if (!TextUtils.isEmpty(deviceIdMD55)) {
                    this.f70134n.put(deviceIdMD55, aLKasaDevice2);
                    this.f70135o.put(deviceIdMD55, aLKasaDevice2);
                }
            }
        }
        qb0.a.b("restoreIoTDeviceListLocalCache end restore...");
        b3();
    }

    public void V2() {
        ze0.q.h0(Boolean.TRUE).R0(jf0.a.c()).G(new df0.g() { // from class: d80.r
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f74516a.l2((Boolean) obj);
            }
        }).L0();
    }

    public void V3(String str, List<BaseALIoTDevice> list, boolean z11) {
        BaseALIoTDevice baseALIoTDevice = this.f70134n.get(str);
        HashMap map = new HashMap();
        for (BaseALIoTDevice baseALIoTDevice2 : new ArrayList(this.f70134n.values())) {
            if (baseALIoTDevice2.isTapoSubDevice() && TextUtils.equals(str, baseALIoTDevice2.getParentDeviceIDMD5())) {
                map.put(baseALIoTDevice2.getDeviceIdMD5(), baseALIoTDevice2);
            } else if (baseALIoTDevice2.isTapoPowerStripChildDevice() && TextUtils.equals(str, baseALIoTDevice2.getOriginalDeviceIdMD5())) {
                map.put(baseALIoTDevice2.getDeviceIdMD5(), baseALIoTDevice2);
            } else if (baseALIoTDevice2.isTapoSwitchChildDevice() && TextUtils.equals(str, baseALIoTDevice2.getOriginalDeviceIdMD5())) {
                map.put(baseALIoTDevice2.getDeviceIdMD5(), baseALIoTDevice2);
            }
        }
        if (!z11) {
            z1(new ArrayList(map.values())).G(new df0.g() { // from class: d80.p
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f74514a.n2((Boolean) obj);
                }
            }).B(new df0.a() { // from class: d80.q
                @Override // df0.a
                public final void run() throws Exception {
                    this.f74515a.o2();
                }
            }).L0();
            return;
        }
        if (baseALIoTDevice != null && list != null) {
            for (BaseALIoTDevice baseALIoTDevice3 : list) {
                BaseALIoTDevice baseALIoTDevice4 = (BaseALIoTDevice) map.get(baseALIoTDevice3.getDeviceIdMD5());
                if (baseALIoTDevice4 == null || baseALIoTDevice3.getBindCount() >= baseALIoTDevice4.getBindCount()) {
                    if (baseALIoTDevice4 == null && this.f70134n.containsKey(baseALIoTDevice3.getDeviceIdMD5())) {
                        qb0.a.f("ChildDevice", "updateChildDevice removeDeviceClientContext");
                        O2(baseALIoTDevice3.getDeviceIdMD5());
                    }
                    BaseALIoTDevice baseALIoTDeviceN1 = N1(baseALIoTDevice3, true);
                    TPBaseDeviceContext tPBaseDeviceContextR3 = baseALIoTDevice3.isCamera() ? r3(baseALIoTDevice3.getDeviceIdMD5()) : w3(baseALIoTDevice3.getDeviceIdMD5());
                    c1(baseALIoTDevice3);
                    if (baseALIoTDeviceN1.getLocalIoTDevice() instanceof IoTSubDevice) {
                        IoTSubDevice ioTSubDevice = (IoTSubDevice) baseALIoTDeviceN1.getLocalIoTDevice();
                        if (ioTSubDevice.getComponents() == null) {
                            baseALIoTDeviceN1.setDeviceState(EnumIoTDeviceState.OFFLINE);
                        } else {
                            baseALIoTDeviceN1.setDeviceState(IoTSubDevice.STATUS_ONLINE.equals(ioTSubDevice.getStatus()) ? EnumIoTDeviceState.ONLINE : EnumIoTDeviceState.OFFLINE);
                        }
                    } else if (baseALIoTDeviceN1 instanceof ALCameraDevice) {
                        ALCameraDevice aLCameraDevice = (ALCameraDevice) baseALIoTDeviceN1;
                        if (aLCameraDevice.getCameraComponent() == null) {
                            baseALIoTDeviceN1.setDeviceState(EnumIoTDeviceState.OFFLINE);
                        } else {
                            baseALIoTDeviceN1.setDeviceState(aLCameraDevice.isChildOnline() ? EnumIoTDeviceState.ONLINE : EnumIoTDeviceState.OFFLINE);
                        }
                    } else {
                        baseALIoTDeviceN1.setDeviceState(baseALIoTDevice.getDeviceState());
                    }
                    qz.d.i("TPIoClientManager#updateChildDevice fromLocalSuccess", baseALIoTDeviceN1);
                    if (baseALIoTDeviceN1.getDeviceState() == EnumIoTDeviceState.ONLINE) {
                        qz.d.e("TPIoClientManager#updateChildDevice(LocalSuccess)", tPBaseDeviceContextR3);
                    } else {
                        qz.d.d("TPIoClientManager#updateChildDevice(LocalSuccess)", new DeviceOfflineReasonException("子设备根据设备信息判定离线"), tPBaseDeviceContextR3);
                    }
                }
                map.remove(baseALIoTDevice3.getDeviceIdMD5());
            }
        }
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            O2((String) it.next());
        }
        b3();
        V2();
        this.P.postValue(Boolean.TRUE);
    }

    public boolean W1() {
        EnumLoginResult enumLoginResult = this.f70132l;
        return enumLoginResult == EnumLoginResult.CLOUD_SUCCESS || enumLoginResult == EnumLoginResult.LOCAL_SUCCESS;
    }

    public void W2(ALKasaDevice aLKasaDevice) {
        this.f70135o.put(aLKasaDevice.getDeviceIdMD5(), aLKasaDevice);
        z3(aLKasaDevice);
        v2(aLKasaDevice.getDeviceIdMD5(), aLKasaDevice);
        b3();
        X2();
    }

    public e8 X0(String str) {
        if (str == null) {
            return new e8();
        }
        e8 e8Var = this.f70137q.get(str);
        if (e8Var != null || TextUtils.isEmpty(str)) {
            return e8Var;
        }
        e8 e8Var2 = new e8();
        this.f70137q.put(str, e8Var2);
        return e8Var2;
    }

    public boolean X1() {
        return this.O.getValue() == EnumHomeState.ONLINE;
    }

    public void Y2() {
        this.I.postValue(Z0(this.f70134n.values()));
    }

    public void Z2(@Nullable BaseALIoTDevice baseALIoTDevice) {
        this.Q.postValue(new p20.a<>(baseALIoTDevice));
    }

    public MediatorLiveData<List<ALCameraDevice>> a1() {
        return this.I;
    }

    public void a3() {
        this.N.postValue(Boolean.valueOf(z0()));
    }

    public MutableLiveData<List<ALCameraDevice>> b1() {
        return this.J;
    }

    public void b3() {
        int i11 = this.f70129c0 + 1;
        this.f70129c0 = i11;
        this.f70128b0.onNext(Integer.valueOf(i11));
    }

    public ze0.q<i80.a> e3(Application application, int i11, String str) {
        return d3(application, null, i11, null, str).G(new w0(application));
    }

    public ze0.q<i80.a> f3(Application application, String str, int i11, String str2) {
        return d3(application, str, i11, null, str2).G(new v0(application));
    }

    public ze0.q<FirmwareListResult> g1(FirmwareInfoParams firmwareInfoParams) {
        return this.f70141u.F(firmwareInfoParams);
    }

    public ze0.q<i80.a> g3(Application application, int i11, String str) {
        return d3(application, null, i11, str, null);
    }

    public ze0.q<i80.a> h3(Application application, int i11, String str) {
        return i80.d.f(application, null, i11, str, null).i0(new y0()).p(new i80.a());
    }

    public FamilyInfo i1() {
        return this.f70146z.d0();
    }

    public ze0.q<i80.b> i3(Application application, int i11, String str) {
        return j3(application, null, i11, str, null);
    }

    public TPBaseDeviceContext k1(String str) {
        return this.f70133m.get(str);
    }

    public void k3(EnumLoginResult enumLoginResult) {
        this.f70132l = enumLoginResult;
    }

    public LiveData<p20.a<BaseALIoTDevice>> l1() {
        return this.Q;
    }

    public void l3(List<String> list) throws Throwable {
        if (list == null || list.isEmpty()) {
            if (this.S.isEmpty()) {
                return;
            }
            j80.f.a(ac0.a.h(h1()));
            return;
        }
        this.T = list;
        Iterator<String> it = this.S.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            if (!this.T.contains(it.next())) {
                it.remove();
                z11 = true;
            }
        }
        if (z11) {
            j80.f.c(ac0.a.h(h1()), this.S);
        }
    }

    public iDeviceProvider m1(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice instanceof ALCameraDevice) {
            p3((ALCameraDevice) baseALIoTDevice);
            return k80.a.f80694c;
        }
        if (baseALIoTDevice instanceof ALRobotDevice) {
            C3((ALRobotDevice) baseALIoTDevice);
            return k80.a.f80696e;
        }
        if (baseALIoTDevice instanceof ALIoTDevice) {
            u3((ALIoTDevice) baseALIoTDevice);
            return k80.a.f80693b;
        }
        if (!(baseALIoTDevice instanceof ALKasaDevice)) {
            return k80.a.f80701j;
        }
        z3((ALKasaDevice) baseALIoTDevice);
        return k80.a.f80692a;
    }

    public void m3(Boolean bool) {
        qb0.a.d(this.f70130j, "ignore setmIgnoreDiscoveryResult: " + bool);
        this.f70127a0 = bool;
    }

    public iDeviceProvider n1(String str) {
        BaseALIoTDevice baseALIoTDevice = this.f70134n.get(str);
        return baseALIoTDevice instanceof ALCameraDevice ? k80.a.f80694c : baseALIoTDevice instanceof ALRobotDevice ? k80.a.f80696e : baseALIoTDevice instanceof ALIoTDevice ? k80.a.f80693b : baseALIoTDevice instanceof ALKasaDevice ? k80.a.f80692a : k80.a.f80701j;
    }

    public MutableLiveData<List<BaseALIoTDevice>> o1() {
        return this.H;
    }

    public TPBaseDeviceContext o3(BaseALIoTDevice baseALIoTDevice) {
        TPBaseDeviceContext tPBaseDeviceContextY0;
        TPBaseDeviceContext tPBaseDeviceContext = this.f70133m.get(baseALIoTDevice.getDeviceIdMD5());
        if (tPBaseDeviceContext == null) {
            tPBaseDeviceContextY0 = baseALIoTDevice instanceof ALCameraDevice ? new TPCameraDeviceContext(this.f88749b, (ALCameraDevice) baseALIoTDevice) : baseALIoTDevice instanceof ALRobotDevice ? new TPRobotDeviceContext(this.f88749b, baseALIoTDevice) : baseALIoTDevice instanceof ALIoTDevice ? new ThingContext(this.f88749b, (ALIoTDevice) baseALIoTDevice) : baseALIoTDevice instanceof ALKasaDevice ? new KasaDeviceContext(this.f88749b, (ALKasaDevice) baseALIoTDevice) : new ThingContext(baseALIoTDevice.getDeviceIdMD5(), this.f88749b);
            this.f70133m.put(tPBaseDeviceContextY0.getDeviceIdMD5(), tPBaseDeviceContextY0);
        } else {
            tPBaseDeviceContextY0 = y0(baseALIoTDevice, tPBaseDeviceContext);
            tPBaseDeviceContextY0.setIoTDevice(baseALIoTDevice);
        }
        if (tPBaseDeviceContextY0 instanceof TPCameraDeviceContext) {
            U3((TPCameraDeviceContext) tPBaseDeviceContextY0);
        } else if (tPBaseDeviceContextY0 instanceof TPRobotDeviceContext) {
            Z3((TPRobotDeviceContext) tPBaseDeviceContextY0);
        } else if (tPBaseDeviceContextY0 instanceof KasaDeviceContext) {
            Y3((KasaDeviceContext) tPBaseDeviceContextY0);
        } else {
            X3((ThingContext) tPBaseDeviceContextY0);
        }
        return tPBaseDeviceContextY0;
    }

    public EnumLoginResult p1() {
        return this.f70132l;
    }

    public TPCameraDeviceContext p3(ALCameraDevice aLCameraDevice) {
        return q3(aLCameraDevice, this.f88749b);
    }

    public MutableLiveData<EnumHomeState> q1() {
        return this.O;
    }

    public g30.b r1(String str) {
        g30.b bVar = this.f70136p.get(str);
        if (bVar != null || ac0.b.d(str)) {
            return bVar;
        }
        g30.b bVar2 = new g30.b();
        this.f70136p.put(str, bVar2);
        return bVar2;
    }

    public ze0.a r2() {
        return this.f70140t.U0().o(new e()).l(new d());
    }

    @Nullable
    public BaseALIoTDevice s1(String str) {
        return this.f70134n.get(str);
    }

    public BaseALIoTDevice s2(TCDeviceBean tCDeviceBean) {
        return tCDeviceBean.isCameraObject() ? new ALCameraDevice(tCDeviceBean) : tCDeviceBean.isRobot() ? new ALRobotDevice(tCDeviceBean) : new ALIoTDevice(tCDeviceBean);
    }

    public void s3(ALCameraDevice aLCameraDevice) {
        this.f70134n.put(aLCameraDevice.getDeviceIdMD5(), aLCameraDevice);
        p3(aLCameraDevice);
        b3();
    }

    public void t0(String str, ThingFirmware thingFirmware) {
        this.M.put(str, thingFirmware);
        a3();
    }

    public ThingContext t1(String str) {
        this.f70136p.remove(str);
        this.f70133m.remove(str);
        g30.b bVar = new g30.b();
        bVar.q(new i30.c(str));
        this.f70136p.put(str, bVar);
        return x3(str);
    }

    public ThingContext t3(TDPIoTDevice tDPIoTDevice) {
        ThingContext thingContextU3 = u3((ALIoTDevice) N1(new ALIoTDevice(tDPIoTDevice), true));
        TPBaseDeviceContext tPBaseDeviceContext = this.f70133m.get(tDPIoTDevice.getDeviceIdMd5());
        BaseALIoTDevice ioTDevice = tPBaseDeviceContext != null ? tPBaseDeviceContext.getIoTDevice() : null;
        if (ioTDevice != null && ioTDevice.getTDPDevice() != null) {
            r1(tDPIoTDevice.getDeviceIdMd5()).q(q30.d.a(u10.a.h().e(), ioTDevice.getTDPDevice().getTdpIoTDevice()));
        }
        return thingContextU3;
    }

    public TPRobotDeviceContext u1(String str) {
        this.f70138r.remove(str);
        this.f70133m.remove(str);
        x80.e eVar = new x80.e();
        eVar.m(new a90.b(str));
        this.f70138r.put(str, eVar);
        return y3(str);
    }

    public ThingContext u3(ALIoTDevice aLIoTDevice) {
        return v3(aLIoTDevice, this.f88749b);
    }

    public void v0() {
        this.Q.postValue(null);
    }

    public List<BaseALIoTDevice> v1() {
        return new ArrayList(this.f70134n.values());
    }

    public BaseALIoTDevice v2(String str, BaseALIoTDevice baseALIoTDevice) {
        return this.f70134n.put(str, baseALIoTDevice);
    }

    public ze0.q<Boolean> w1() {
        this.O.postValue(EnumHomeState.LOCAL_OFFLINE);
        ArrayList arrayList = new ArrayList();
        this.M.clear();
        A0();
        return this.W.i0(new r(arrayList)).B(new q()).E(new p()).P(new o()).G(new n()).B(new m());
    }

    public ze0.q<Boolean> x1(m10.a aVar) {
        N0(aVar);
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        this.M.clear();
        A0();
        xc0.c.l();
        return ze0.q.h(f1(aVar), this.W, new j(map, arrayList)).n(this.W.X0(1).i0(new l(map))).B(new i()).P(new h()).G(new g()).B(new f());
    }

    public MutableLiveData<Boolean> y1() {
        return this.P;
    }

    public KasaDeviceContext z3(ALKasaDevice aLKasaDevice) {
        return A3(aLKasaDevice, this.f88749b);
    }

    class a1 implements MediaDeviceListCallBack {
        a1() {
        }

        @Override // com.tplink.libmediaapi.device.apicallback.MediaDeviceListCallBack
        public void onError(Exception exc) {
        }

        @Override // com.tplink.libmediaapi.device.apicallback.MediaDeviceListCallBack
        public void onResult(Boolean bool) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j2() throws Exception {
    }
}

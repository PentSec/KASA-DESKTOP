package com.tplink.iot.viewmodel.ipcamera.onboardingv2;

import a30.f;
import android.annotation.SuppressLint;
import android.app.Application;
import android.net.wifi.ScanResult;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.ObservableList;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.Utils.y0;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.core.h;
import com.tplink.libbaseui.base.utils.quicksetup.DeviceLocationInfo;
import com.tplink.libcloud.bean.TCDeviceBean;
import com.tplink.libcloud.repository.TCDeviceRepository;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libiotcloud.bean.cloudvideo.DeviceCloudProductV2;
import com.tplink.libiotcloud.repository.CloudVideoRepository;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtapocameraapi.repo.CameraAPIRepository;
import com.tplink.libtapocameraapi.repo.OnBoardingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.CameraAvatarInfo;
import com.tplink.libtapocameranetwork.bean.DeviceAvatarFeatureInfo;
import com.tplink.libtapocameranetwork.bean.DeviceFeatureInfo;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtapocameranetwork.common.CameraErrorCode;
import com.tplink.libtapocameranetwork.model.Account;
import com.tplink.libtapocameranetwork.model.BasicInfo;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.CameraInfo;
import com.tplink.libtapocameranetwork.model.FirmwareUpdateStatus;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;
import com.tplink.libtapocameranetwork.model.LocationInfo;
import com.tplink.libtapocameranetwork.model.Method;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.RecordPlanInfo;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.Schedule;
import com.tplink.libtapocameranetwork.model.ScheduleParser;
import com.tplink.libtapocameranetwork.model.StartUpdateFirmwareInfo;
import com.tplink.libtapocameranetwork.model.Wifi;
import com.tplink.libtapocameranetwork.model.WifiList;
import com.tplink.libtapocameranetwork.net.CameraException;
import com.tplink.libtapocameranetwork.util.JsonUtils;
import com.tplink.libtapoiotnetwork.exception.IoTTransportException;
import com.tplink.libtdp.bean.TDPCameraDevice;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import com.tplink.libutility.enumerate.EnumDeviceType;
import df0.g;
import df0.l;
import g80.y;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import m20.e8;
import t20.m;
import wc0.i;
import ze0.q;
import ze0.t;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class CameraOnBoardingViewModel extends AndroidViewModel {
    private MutableLiveData<p20.a<Boolean>> A;
    private MutableLiveData<p20.a<Boolean>> B;
    private MutableLiveData<p20.a<String>> H;
    private MutableLiveData<p20.a<Boolean>> I;
    private MutableLiveData<p20.a<Boolean>> L;
    private MutableLiveData<p20.a<Boolean>> M;
    private TDPCameraDevice M1;
    private MutableLiveData<p20.a<Integer>> P;
    private MutableLiveData<p20.a<Boolean>> Q;
    private OnBoardingRepository V1;
    private CameraAvatarInfo V2;
    public MutableLiveData<p20.a<Boolean>> W;
    private MutableLiveData<p20.a<Boolean>> X;
    private MutableLiveData<p20.a<Boolean>> Y;
    private final MutableLiveData<p20.a<n<LatestFirmwareInfo>>> Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableField<String> f58954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ObservableField<String> f58955b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f58956b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private TPIoTClientManager f58957b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField<String> f58958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField<String> f58959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f58960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableBoolean f58961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableInt f58962g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableInt f58963i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private Wifi f58964i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private ThingCloudRepository f58965i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableList<ScanResult> f58966k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private ThingDevice f58967m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private BasicInfo f58968n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ObservableList<Wifi> f58969o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private boolean f58970o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ObservableBoolean f58971p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final ObservableBoolean f58972p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private String f58973p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private TCDeviceRepository f58974p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private boolean f58975p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private boolean f58976p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ObservableBoolean f58977q;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private CameraComponent f58978q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ObservableBoolean f58979r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    public String f58980r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ObservableBoolean f58981s;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    public boolean f58982s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private io.reactivex.disposables.b f58983t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private boolean f58984u4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<WirelessInfoParams> f58985v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private String f58986v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private FamilyManagerRepository f58987v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private TCDeviceBean f58988v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private boolean f58989v4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ObservableList<TDPCameraDevice> f58990w;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    private LocationInfo f58991w4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f58992x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private String f58993x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private io.reactivex.disposables.a f58994x2;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    @Nullable
    private LatestFirmwareInfo f58995x4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f58996y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private DeviceModel f58997y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private ALCameraDevice f58998y2;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private Pair<DeviceCloudProductV2, List<OrderInfo>> f58999y4;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f59000z;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    public final ObservableList<TDPCameraDevice> f59001z4;

    class a implements df0.n<Throwable> {
        a() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Throwable th2) throws Exception {
            if (!CameraOnBoardingViewModel.this.A1(th2)) {
                return false;
            }
            qb0.a.e("scanCameraWifi NetInterruptException");
            y.b(AppContext.f64084c, r30.a.q().r());
            return true;
        }
    }

    class b implements df0.n<Throwable> {
        b() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Throwable th2) throws Exception {
            if (!CameraOnBoardingViewModel.this.A1(th2) || CameraOnBoardingViewModel.this.f58970o4) {
                return false;
            }
            y.b(AppContext.f64084c, r30.a.q().r());
            return true;
        }
    }

    class c implements df0.n<Throwable> {
        c() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(@NonNull Throwable th2) throws Exception {
            if (!CameraOnBoardingViewModel.this.A1(th2)) {
                return false;
            }
            y.b(AppContext.f64084c, r30.a.q().r());
            return true;
        }
    }

    class d implements l<List<TCDeviceBean>, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f59005a;

        d(String str) {
            this.f59005a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(@NonNull List<TCDeviceBean> list) throws Exception {
            for (TCDeviceBean tCDeviceBean : list) {
                if (TextUtils.equals(this.f59005a, ac0.a.h(tCDeviceBean.getDeviceId()))) {
                    CameraOnBoardingViewModel.this.f58988v3 = tCDeviceBean;
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        }
    }

    class e implements df0.c<DeviceCloudProductV2, List<OrderInfo>, Pair<DeviceCloudProductV2, List<OrderInfo>>> {
        e() {
        }

        @Override // df0.c
        @NonNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Pair<DeviceCloudProductV2, List<OrderInfo>> apply(@NonNull DeviceCloudProductV2 deviceCloudProductV2, @NonNull List<OrderInfo> list) throws Exception {
            return new Pair<>(deviceCloudProductV2, list);
        }
    }

    class f implements g<DeviceLocationInfo> {
        f() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DeviceLocationInfo deviceLocationInfo) throws Exception {
            if (deviceLocationInfo == null || deviceLocationInfo.getLatitude() == null || deviceLocationInfo.getLongitude() == null) {
                return;
            }
            qb0.a.d("cameraOnBoarding", "location=[" + deviceLocationInfo.getLongitude() + SSLClient.COMMA + deviceLocationInfo.getLatitude() + "]");
            if (CameraOnBoardingViewModel.this.f58991w4 == null) {
                CameraOnBoardingViewModel.this.f58991w4 = new LocationInfo(deviceLocationInfo.getLongitude().intValue(), deviceLocationInfo.getLatitude().intValue());
            } else {
                CameraOnBoardingViewModel.this.f58991w4.setLongitude(deviceLocationInfo.getLongitude().intValue());
                CameraOnBoardingViewModel.this.f58991w4.setLatitude(deviceLocationInfo.getLatitude().intValue());
            }
        }
    }

    public CameraOnBoardingViewModel(@NonNull Application application) {
        super(application);
        this.f58954a = new ObservableField<>("");
        this.f58955b = new ObservableField<>("");
        this.f58958c = new ObservableField<>("");
        this.f58959d = new ObservableField<>();
        this.f58960e = new ObservableBoolean(false);
        this.f58961f = new ObservableBoolean(true);
        this.f58962g = new ObservableInt(0);
        this.f58963i = new ObservableInt(0);
        this.f58966k = new ObservableArrayList();
        this.f58969o = new ObservableArrayList();
        this.f58971p = new ObservableBoolean(false);
        this.f58977q = new ObservableBoolean(false);
        this.f58979r = new ObservableBoolean(false);
        this.f58981s = new ObservableBoolean(false);
        this.f58985v = new ArrayList();
        this.f58990w = new ObservableArrayList();
        this.f58992x = 10002;
        this.f58996y = false;
        this.f59000z = true;
        this.A = new MutableLiveData<>();
        this.B = new MutableLiveData<>();
        this.H = new MutableLiveData<>();
        this.I = new MutableLiveData<>();
        this.L = new MutableLiveData<>();
        this.M = new MutableLiveData<>();
        this.P = new MutableLiveData<>();
        this.Q = new MutableLiveData<>();
        this.W = new MutableLiveData<>();
        this.X = new MutableLiveData<>();
        this.Y = new MutableLiveData<>();
        this.Z = new MutableLiveData<>();
        this.f58972p0 = new ObservableBoolean(false);
        this.f58956b1 = new MutableLiveData<>();
        this.f58997y1 = DeviceModel.CAMERA_C200;
        this.f58994x2 = new io.reactivex.disposables.a();
        this.f58975p3 = false;
        this.f58988v3 = null;
        this.f58967m4 = null;
        this.f58968n4 = null;
        this.f58970o4 = false;
        this.f58976p4 = false;
        this.f58982s4 = true;
        this.f58984u4 = false;
        this.f58989v4 = false;
        this.f58999y4 = null;
        this.f59001z4 = new ObservableArrayList();
        this.f58957b2 = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        this.f58965i2 = (ThingCloudRepository) s7.b.a(u10.a.g(), ThingCloudRepository.class);
        this.f58974p2 = (TCDeviceRepository) s7.b.a(u10.a.g(), TCDeviceRepository.class);
        this.f58987v2 = (FamilyManagerRepository) s7.b.a(u10.a.g(), FamilyManagerRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A1(Throwable th2) {
        return (th2 instanceof ConnectException) || (th2 instanceof IoTTransportException) || (th2 instanceof TimeoutException) || (th2 instanceof InterruptedIOException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A2(String str, String str2, Response response) throws Exception {
        R2(str, str2);
        this.A.postValue(new p20.a<>(Boolean.TRUE));
        uo.g.c(this.M1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B2(Throwable th2) throws Exception {
        this.A.postValue(new p20.a<>(Boolean.FALSE));
        uo.g.b(this.M1);
    }

    private void C0() {
        v1();
        if (this.V1 == null) {
            qb0.a.q("FirmwareUpdate", "checkFirmwareUpdateStatus Null Repository.");
            n3(false);
        } else {
            final io.reactivex.disposables.a aVar = new io.reactivex.disposables.a();
            aVar.c(this.V1.J().q0(new l() { // from class: qy.y
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f87380a.N1((Throwable) obj);
                }
            }).x0(new l() { // from class: qy.z
                @Override // df0.l
                public final Object apply(Object obj) {
                    return CameraOnBoardingViewModel.O1((ze0.q) obj);
                }
            }).D0(new t20.b(t20.b.f89862d)).N0(new g() { // from class: qy.b0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f87318a.P1(aVar, (FirmwareUpdateStatus) obj);
                }
            }, new g() { // from class: qy.c0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f87321a.Q1((Throwable) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void C2(Throwable th2) throws Exception {
        qb0.a.d("test5", th2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int D2(Wifi wifi, Wifi wifi2) {
        return ((wifi.isWEP() || wifi2.isWEP()) && !(wifi.isWEP() && wifi2.isWEP())) ? wifi.isWEP() ? 1 : -1 : wifi2.getRssi() - wifi.getRssi();
    }

    private void E0(final boolean z11) {
        this.V1.F().G(new g() { // from class: qy.h0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87334a.U1(z11, (Boolean) obj);
            }
        }).E(new g() { // from class: qy.i0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87340a.V1((Throwable) obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int E2(Wifi wifi, Wifi wifi2) {
        if ((wifi.isWEP() || wifi.isWPA3()) && wifi2.isCommon()) {
            return 1;
        }
        if (wifi.isCommon() && (wifi2.isWEP() || wifi2.isWPA3())) {
            return -1;
        }
        return wifi2.getRssi() - wifi.getRssi();
    }

    private void F0() {
        ALCameraDevice aLCameraDevice = new ALCameraDevice(this.M1);
        TPCameraDeviceContext tPCameraDeviceContext = new TPCameraDeviceContext(u10.a.g(), aLCameraDevice);
        this.V1.v(tPCameraDeviceContext, new Account("guest", y0.b(aLCameraDevice.getDeviceMac()) + "softReset", false)).D0(new t20.d(3, 3000, true)).N0(new g() { // from class: qy.o0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87359a.W1((e8) obj);
            }
        }, new g() { // from class: qy.p0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87363a.X1((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t F2(Throwable th2) throws Exception {
        return this.f58970o4 ? h1().l2().k(m.i()).o0(bf0.a.a()) : q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G2(StartUpdateFirmwareInfo startUpdateFirmwareInfo) throws Exception {
        C0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H1(Response response) throws Exception {
        if (Method.CHANGE_ADMIN_PASSWORD.getValue().equals(response.getMethod())) {
            if (response.isSuccess()) {
                this.Q.postValue(new p20.a<>(Boolean.TRUE));
            } else {
                this.Q.postValue(new p20.a<>(Boolean.FALSE));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H2(Throwable th2) throws Exception {
        n3(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I1(Throwable th2) throws Exception {
        this.Q.postValue(new p20.a<>(Boolean.FALSE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I2(e8 e8Var) throws Exception {
        this.Q.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.List<com.tplink.libtdp.bean.TDPCameraDevice> J0(java.util.List<com.tplink.libtdp.bean.TDPCameraDevice> r7) {
        /*
            Method dump skipped, instruction units count: 319
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel.J0(java.util.List):java.util.List");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J1(e8 e8Var) throws Exception {
        this.Q.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J2(Throwable th2) throws Exception {
        this.Q.postValue(new p20.a<>(Boolean.FALSE));
    }

    private q<Boolean> K0(String str) {
        return this.f58974p2.A().i0(new d(str)).t0(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K1(Throwable th2) throws Exception {
        this.Q.postValue(new p20.a<>(Boolean.FALSE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean K2(ALCameraDevice aLCameraDevice, boolean z11, String str, Object obj) throws Exception {
        CameraAvatarInfo cameraAvatarInfo = aLCameraDevice.getCameraAvatarInfo();
        if (cameraAvatarInfo == null) {
            cameraAvatarInfo = new CameraAvatarInfo();
            aLCameraDevice.setCameraAvatarInfo(cameraAvatarInfo);
        }
        cameraAvatarInfo.setAvatarDefault(Boolean.valueOf(z11));
        cameraAvatarInfo.setAvatarName(str);
        cameraAvatarInfo.setAvatarNameModified(Boolean.FALSE);
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L1(e8 e8Var) throws Exception {
        z0();
    }

    private q<Boolean> M0(final String str) {
        return this.f58965i2.U().i0(new l() { // from class: qy.n0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f87355a.e2(str, (List) obj);
            }
        }).t0(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M1(TPCameraDeviceContext tPCameraDeviceContext, Throwable th2) throws Exception {
        if ((th2 instanceof CameraException) && CameraErrorCode.SESSION_EXPIRED.isEqual(((CameraException) th2).getErrorCode())) {
            s3(tPCameraDeviceContext);
        } else {
            this.Q.postValue(new p20.a<>(Boolean.FALSE));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t N1(Throwable th2) throws Exception {
        return this.f58970o4 ? h1().d3().k(m.i()).R0(jf0.a.c()).o0(bf0.a.a()) : q.L(th2);
    }

    private void N2() {
        this.V1.R().G(new g() { // from class: qy.d0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87323a.k2((Boolean) obj);
            }
        }).E(new g() { // from class: qy.e0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87326a.l2((Throwable) obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t O1(q qVar) throws Exception {
        return qVar.q(60L, TimeUnit.SECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P1(io.reactivex.disposables.a aVar, FirmwareUpdateStatus firmwareUpdateStatus) throws Exception {
        if (!"normal".equals(firmwareUpdateStatus.getStatus())) {
            qb0.a.d("FirmwareUpdate", "getFirmwareUpdateStatus != NORMAL_STATUS");
            return;
        }
        aVar.dispose();
        qb0.a.d("FirmwareUpdate", "getFirmwareUpdateStatus == NORMAL_STATUS : getLastUpgradingSuccess = " + firmwareUpdateStatus.getLastUpgradingSuccess());
        n3(firmwareUpdateStatus.getLastUpgradingSuccess());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q1(Throwable th2) throws Exception {
        th2.printStackTrace();
        n3(false);
        qb0.a.f("FirmwareUpdate", "getFirmwareUpdateStatus error");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t R1(Throwable th2) throws Exception {
        return this.f58970o4 ? h1().c3().D0(new t20.d(1, 3000)).k(m.i()) : q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S1(LatestFirmwareInfo latestFirmwareInfo) throws Exception {
        this.f58995x4 = latestFirmwareInfo;
        this.Z.postValue(new p20.a<>(new n(0, latestFirmwareInfo)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T1(Throwable th2) throws Exception {
        this.f58995x4 = null;
        this.Z.postValue(new p20.a<>(new n(1, th2.getMessage(), null)));
    }

    @Nullable
    private String U0() {
        TDPCameraDevice tDPCameraDevice = this.M1;
        if (tDPCameraDevice != null && !TextUtils.isEmpty(tDPCameraDevice.getDeviceId())) {
            return this.M1.getDeviceId();
        }
        TCDeviceBean tCDeviceBean = this.f58988v3;
        if (tCDeviceBean != null && !TextUtils.isEmpty(tCDeviceBean.getDeviceId())) {
            return this.f58988v3.getDeviceId();
        }
        ThingDevice thingDevice = this.f58967m4;
        if (thingDevice == null || TextUtils.isEmpty(thingDevice.getThingName())) {
            return null;
        }
        return this.f58967m4.getThingName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U1(boolean z11, Boolean bool) throws Exception {
        if (!bool.booleanValue()) {
            this.L.postValue(new p20.a<>(Boolean.FALSE));
            qb0.a.f("cameraIsFindDevice", "1111--- false");
            return;
        }
        qb0.a.f("tttCam", "支持resetWIFI，accountSame=" + z11);
        if (z11) {
            this.X.postValue(new p20.a<>(Boolean.TRUE));
        } else {
            O2(false);
        }
    }

    private void U2(boolean z11) {
        TDPCameraDevice tDPCameraDevice;
        String deviceIdMd5 = null;
        if (!z11 && (tDPCameraDevice = this.M1) != null) {
            deviceIdMd5 = tDPCameraDevice.getDeviceIdMd5();
        }
        this.f58983t4 = i80.c.e(AppContext.f64084c, null, 60, deviceIdMd5, this.f58971p.get(), X0()).H(new g() { // from class: qy.n
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87354a.q2((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: qy.o
            @Override // df0.a
            public final void run() throws Exception {
                this.f87358a.r2();
            }
        }).p(new TDPCameraDevice()).G(new g() { // from class: qy.q
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87365a.s2((TDPCameraDevice) obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V1(Throwable th2) throws Exception {
        if ((th2 instanceof CameraException) && ((CameraException) th2).getErrorCode() == -40210) {
            this.L.postValue(new p20.a<>(Boolean.FALSE));
            qb0.a.f("cameraIsFindDevice", "1111--- false");
        }
        th2.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W1(e8 e8Var) throws Exception {
        E0(false);
    }

    private void W2(final String str, final String str2) {
        this.f58994x2.c(this.V1.t().O7(this.f58958c.get(), N0()).k(m.o()).R0(jf0.a.c()).o0(bf0.a.a()).i0(new l() { // from class: qy.j0
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraOnBoardingViewModel.t2((Boolean) obj);
            }
        }).D0(new t20.d(3, 3000)).N0(new g() { // from class: qy.k0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87345a.u2(str, str2, (Boolean) obj);
            }
        }, new g() { // from class: qy.m0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87352a.v2((Throwable) obj);
            }
        }));
    }

    private EnumDeviceType X0() {
        return vv.c.E(T0()) ? EnumDeviceType.TAPO_HUB : EnumDeviceType.TAPO_CAMERA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X1(Throwable th2) throws Exception {
        th2.printStackTrace();
        if ((th2 instanceof CameraException) && ((CameraException) th2).getErrorCode() == -40411) {
            this.L.postValue(new p20.a<>(Boolean.FALSE));
            qb0.a.f("cameraIsFindDevice", "1111--- false");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z1(CameraInfo cameraInfo) throws Exception {
        this.f58968n4 = cameraInfo.getBasicInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a2(CameraInfo cameraInfo) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t b2(Boolean bool) throws Exception {
        return org.apache.commons.lang.b.d(bool) ? h1().U2().k(m.i()).G(new g() { // from class: qy.r0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87369a.Z1((CameraInfo) obj);
            }
        }).i0(new l() { // from class: qy.s0
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraOnBoardingViewModel.a2((CameraInfo) obj);
            }
        }) : q.h0(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c2(Throwable th2) throws Exception {
        qb0.a.e("camera findDeviceThroughIoTCloud---error");
        th2.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d2(Boolean bool) throws Exception {
        if (org.apache.commons.lang.b.d(bool)) {
            this.f58970o4 = true;
            uo.g.d(this.M1);
            qb0.a.f("cameraIsSetFindDevice", "findDeviceThroughIoTCloud--- true");
            this.W.postValue(new p20.a<>(Boolean.TRUE));
        }
    }

    private void d3(final String str, final String str2) {
        if (this.V1 != null) {
            this.f58994x2.c(h1().O7(str, str2).N0(new g() { // from class: qy.y0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f87381a.A2(str, str2, (Response) obj);
                }
            }, new g() { // from class: qy.z0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f87384a.B2((Throwable) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean e2(String str, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ThingDevice thingDevice = (ThingDevice) it.next();
            if (TextUtils.equals(str, ac0.a.h(thingDevice.getThingName()))) {
                this.f58967m4 = thingDevice;
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f2(CameraComponent cameraComponent) throws Exception {
        qb0.a.d("CameraComponent", "get component success");
        this.f58978q4 = cameraComponent;
    }

    private e8 h1() {
        if (F1() && this.f58967m4 != null) {
            TPCameraDeviceContext tPCameraDeviceContext = new TPCameraDeviceContext(u10.a.g(), new ALCameraDevice(this.f58967m4));
            e8 e8Var = new e8();
            e8Var.o2(new x20.d(this.f58967m4.getThingName(), tPCameraDeviceContext));
            return e8Var;
        }
        e8 e8Var2 = new e8();
        zp.a aVarG = u10.a.g();
        String strE = h.e();
        TCDeviceBean tCDeviceBean = this.f58988v3;
        if (tCDeviceBean != null && !TextUtils.isEmpty(tCDeviceBean.getAppServerUrl())) {
            strE = this.f58988v3.getAppServerUrl();
        }
        e8Var2.n9(aVarG, this.M1.getDeviceId(), strE);
        return e8Var2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean h2(Long l11) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i2(e8 e8Var) throws Exception {
        N2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j2(TPCameraDeviceContext tPCameraDeviceContext, Throwable th2) throws Exception {
        if ((th2 instanceof CameraException) && CameraErrorCode.SESSION_EXPIRED.isEqual(((CameraException) th2).getErrorCode())) {
            s3(tPCameraDeviceContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k2(Boolean bool) throws Exception {
        this.Y.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l2(Throwable th2) throws Exception {
        th2.printStackTrace();
        this.Y.postValue(new p20.a<>(Boolean.FALSE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t m2(Boolean bool) throws Exception {
        return ((CameraAPIRepository) s7.b.a(u10.a.g(), CameraAPIRepository.class)).q(this.f58998y2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n2() throws Exception {
        this.A.postValue(new p20.a<>(Boolean.TRUE));
    }

    private void n3(boolean z11) {
        this.f58972p0.set(false);
        this.f58956b1.postValue(new p20.a<>(Boolean.valueOf(z11)));
    }

    private String o1(String str) {
        return g80.m.c(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o2(WifiList wifiList) throws Exception {
        if (wifiList != null) {
            qb0.a.b("Camera扫描到WiFi列表，Wpa3Supported为：" + wifiList.getWpa3Supported());
            this.f58979r.set(wifiList.getWpa3Supported());
            boolean zU3 = u3(wifiList.getWifiList());
            this.f58996y = zU3;
            this.B.postValue(new p20.a<>(Boolean.valueOf(zU3)));
        }
    }

    private void p1(Response response, Throwable th2) {
        this.A.postValue(new p20.a<>(Boolean.FALSE));
        if (th2 != null) {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p2(Throwable th2) throws Exception {
        this.f58969o.clear();
        this.B.postValue(new p20.a<>(Boolean.FALSE));
    }

    private void p3(List<Wifi> list) {
        if (this.f58979r.get()) {
            Collections.sort(list, new Comparator() { // from class: qy.f0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return CameraOnBoardingViewModel.D2((Wifi) obj, (Wifi) obj2);
                }
            });
        } else {
            Collections.sort(list, new Comparator() { // from class: qy.g0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return CameraOnBoardingViewModel.E2((Wifi) obj, (Wifi) obj2);
                }
            });
        }
        this.f58969o.clear();
        this.f58969o.addAll(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q2(io.reactivex.disposables.b bVar) throws Exception {
        this.f58984u4 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r2() throws Exception {
        this.f58984u4 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s2(TDPCameraDevice tDPCameraDevice) throws Exception {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(tDPCameraDevice.getDeviceIdMd5())) {
            arrayList.add(tDPCameraDevice);
        }
        J0(arrayList);
    }

    private void s3(TPCameraDeviceContext tPCameraDeviceContext) {
        this.f58994x2.c(this.V1.u(tPCameraDeviceContext).R0(jf0.a.c()).N0(new g() { // from class: qy.v0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87376a.I2((e8) obj);
            }
        }, new g() { // from class: qy.x0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87379a.J2((Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean t2(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    private void t3(TDPCameraDevice tDPCameraDevice) {
        this.M1 = tDPCameraDevice;
        DeviceModel deviceModelFromValue = DeviceModel.fromValue(tDPCameraDevice.getDeviceModel());
        if (deviceModelFromValue == null || deviceModelFromValue == DeviceModel.CAMERA_OTHER) {
            deviceModelFromValue = DeviceModel.CAMERA_C200;
        }
        DeviceModel deviceModel = this.f58997y1;
        if (deviceModel == null || deviceModel == deviceModelFromValue) {
            return;
        }
        b3(deviceModelFromValue);
        qb0.a.f("cameraModelNotMatch", "go on config...");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u2(String str, String str2, Boolean bool) throws Exception {
        if (!bool.booleanValue()) {
            this.A.postValue(new p20.a<>(Boolean.FALSE));
            uo.g.f(this.M1);
        } else {
            R2(str, str2);
            this.A.postValue(new p20.a<>(Boolean.TRUE));
            uo.g.g(this.M1);
        }
    }

    private boolean u3(List<Wifi> list) {
        p3(list);
        ArrayList<Wifi> arrayList = new ArrayList();
        for (Wifi wifi : list) {
            Iterator<WirelessInfoParams> it = this.f58985v.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(wifi.getSsid(), it.next().getSsid())) {
                    arrayList.add(wifi);
                }
            }
        }
        if (arrayList.size() == 0) {
            return false;
        }
        Wifi wifi2 = null;
        int rssi = 0;
        for (Wifi wifi3 : arrayList) {
            if (wifi3.getRssi() > rssi) {
                rssi = wifi3.getRssi();
                wifi2 = wifi3;
            }
        }
        if (wifi2 != null) {
            this.f58960e.set(wifi2.getAuth() != 0);
            this.f58964i1 = wifi2;
            this.f58954a.set(!TextUtils.isEmpty(wifi2.getSsid()) ? wifi2.getSsid() : "");
            String strO1 = o1(wifi2.getSsid());
            if (wifi2.getAuth() == 0 && !TextUtils.isEmpty(strO1)) {
                g80.m.d(new WirelessInfoParams(this.f58954a.get(), "", ""));
                strO1 = "";
            }
            this.f58955b.set(TextUtils.isEmpty(strO1) ? "" : strO1);
            this.f58961f.set(!TextUtils.isEmpty(strO1));
        }
        return true;
    }

    private void v1() {
        if (this.V1 == null) {
            t1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v2(Throwable th2) throws Exception {
        this.A.postValue(new p20.a<>(Boolean.FALSE));
    }

    private q<Boolean> v3(final ALCameraDevice aLCameraDevice, final String str, final boolean z11) {
        zp.a aVarG = u10.a.g();
        TCDeviceRepository tCDeviceRepository = (TCDeviceRepository) s7.b.c(aVarG).a(TCDeviceRepository.class);
        String deviceId = aLCameraDevice.getDeviceId();
        String cloudUserName = aVarG.e().getCloudUserName();
        String token = aVarG.e().getToken();
        this.f58986v1 = str;
        DeviceFeatureInfo deviceFeatureInfo = new DeviceFeatureInfo();
        deviceFeatureInfo.setLastUpdateTimestamp(Long.valueOf(System.currentTimeMillis()));
        deviceFeatureInfo.setDeviceAvatarFeatureInfo(new DeviceAvatarFeatureInfo(Boolean.valueOf(z11), str));
        return tCDeviceRepository.a0(cloudUserName, deviceId, JsonUtils.h(deviceFeatureInfo), token).G(jf0.a.c()).N().i0(new l() { // from class: qy.q0
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraOnBoardingViewModel.K2(aLCameraDevice, z11, str, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void w2(String str) throws Exception {
        qb0.a.d("test6", "" + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void x2(Throwable th2) throws Exception {
        qb0.a.d("test6", "error=" + th2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y2(String str, String str2, e8 e8Var) throws Exception {
        W2(str, str2);
    }

    private void z0() {
        Account account = new Account(z70.a.a(), z70.a.c() != null ? z70.a.c() : "", false);
        f.b bVarD = a30.f.d();
        String recordSchedules = ScheduleParser.formatRecordSchedules(Collections.singletonList(new Schedule(0, 0, 24, 0, 2)));
        RecordPlanInfo recordPlanInfo = new RecordPlanInfo(OptionSwitch.ON.toString(), recordSchedules, recordSchedules, recordSchedules, recordSchedules, recordSchedules, recordSchedules, recordSchedules);
        this.f58994x2.c(this.V1.t().e9(account, this.f58989v4 ? null : bVarD.c(), this.f58989v4 ? null : bVarD.d(), this.f58989v4 ? null : recordPlanInfo, F1() ? this.f58991w4 : null).R0(jf0.a.c()).o0(bf0.a.a()).D0(new t20.d(3, 3000)).N0(new g() { // from class: qy.t0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87372a.H1((Response) obj);
            }
        }, new g() { // from class: qy.u0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87374a.I1((Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z2(Throwable th2) throws Exception {
        p1(null, th2);
    }

    public void A0() {
        TDPCameraDevice tDPCameraDevice = this.M1;
        if (tDPCameraDevice == null) {
            p1(null, new RuntimeException("currentDevice is null"));
            return;
        }
        this.f58998y2 = new ALCameraDevice(tDPCameraDevice);
        final TPCameraDeviceContext tPCameraDeviceContext = new TPCameraDeviceContext(u10.a.g(), this.f58998y2);
        OnBoardingRepository onBoardingRepository = this.V1;
        if (onBoardingRepository == null) {
            p1(null, new RuntimeException("repository is null"));
        } else if (this.f58989v4) {
            this.f58994x2.c(onBoardingRepository.u(tPCameraDeviceContext).D0(new t20.d(3, 3000, true)).N0(new g() { // from class: qy.d1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f87324a.J1((e8) obj);
                }
            }, new g() { // from class: qy.e1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f87327a.K1((Throwable) obj);
                }
            }));
        } else {
            this.f58994x2.c(onBoardingRepository.v(tPCameraDeviceContext, new Account("admin", "admin", false)).D0(new t20.d(3, 3000, true)).N0(new g() { // from class: qy.f1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f87329a.L1((e8) obj);
                }
            }, new g() { // from class: qy.g1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f87331a.M1(tPCameraDeviceContext, (Throwable) obj);
                }
            }));
        }
    }

    public void B0() {
        y.b(AppContext.f64084c, r30.a.q().r());
        this.L.postValue(new p20.a<>(Boolean.TRUE));
        qb0.a.f("cameraIsFindDevice", "2222222222--- true");
    }

    public boolean B1(String str, int i11) {
        if (i11 == 0) {
            return false;
        }
        return !vb0.b.b(str);
    }

    public boolean C1() {
        String strL = i.k().l();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(SSLClient.DOUBLE_QUOTATION);
        sb2.append(this.f58973p1);
        sb2.append(SSLClient.DOUBLE_QUOTATION);
        return TextUtils.equals(strL, sb2.toString()) && vv.e.a(getApplication());
    }

    public void D0() {
        v1();
        OnBoardingRepository onBoardingRepository = this.V1;
        if (onBoardingRepository != null) {
            onBoardingRepository.K().q0(new l() { // from class: qy.a0
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f87316a.R1((Throwable) obj);
                }
            }).G(new g() { // from class: qy.l0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f87350a.S1((LatestFirmwareInfo) obj);
                }
            }).E(new g() { // from class: qy.w0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f87377a.T1((Throwable) obj);
                }
            }).L0();
        } else {
            this.f58995x4 = null;
            this.Z.postValue(new p20.a<>(new n(1, "Null OnboardingRepository", null)));
        }
    }

    public boolean D1(String str) {
        return TextUtils.isEmpty(str) || str.length() > 32 || str.length() == 0;
    }

    public boolean E1() {
        CameraComponent cameraComponent = this.f58978q4;
        return cameraComponent != null && cameraComponent.isSupportFwAutoUpdate();
    }

    public boolean F1() {
        TDPCameraDevice tDPCameraDevice = this.M1;
        boolean z11 = tDPCameraDevice != null && tDPCameraDevice.isSupportIoTCloud();
        CameraComponent cameraComponent = this.f58978q4;
        return z11 || (cameraComponent != null && cameraComponent.isSupportIoTCloud());
    }

    public void G0() {
        zp.a aVarG;
        TDPCameraDevice tDPCameraDevice = this.M1;
        if (tDPCameraDevice == null || tDPCameraDevice.getDeviceIdMd5() == null) {
            qb0.a.q("CameraOnboarding", "checkStoreDeviceToTPIoTManager null TDPCameraDevice or deviceIdMD5");
            return;
        }
        BaseALIoTDevice baseALIoTDeviceS1 = this.f58957b2.s1(this.M1.getDeviceIdMd5());
        if (!(baseALIoTDeviceS1 instanceof ALCameraDevice)) {
            baseALIoTDeviceS1 = new ALCameraDevice();
        }
        ALCameraDevice aLCameraDevice = (ALCameraDevice) baseALIoTDeviceS1;
        if (TextUtils.isEmpty(this.M1.getOwner()) && (aVarG = u10.a.g()) != null && aVarG.e() != null && aVarG.e().getCloudUserName() != null) {
            this.M1.setOwner(ac0.a.h(aVarG.e().getCloudUserName()));
        }
        if (this.f58970o4) {
            if (this.f58976p4) {
                aLCameraDevice.setTDPDevice(this.M1);
            }
            aLCameraDevice.setThingDevice(this.f58967m4);
            aLCameraDevice.setCloudIoTDevice(this.f58988v3);
        } else {
            aLCameraDevice.setTDPDevice(this.M1);
        }
        aLCameraDevice.setDeviceAlias(this.f58958c.get());
        if (F1()) {
            aLCameraDevice.setCameraAvatar(N0());
        } else {
            aLCameraDevice.setCameraAvatarInfo(this.V2);
        }
        aLCameraDevice.setBasicInfo(this.f58968n4);
        aLCameraDevice.setCameraComponent(this.f58978q4);
        aLCameraDevice.setDeviceState(EnumIoTDeviceState.ONLINE);
        this.f58957b2.s3(aLCameraDevice);
        this.f58957b2.m1(aLCameraDevice).J(aLCameraDevice).L0();
    }

    public boolean G1() {
        return this.f58984u4;
    }

    public q<Pair<DeviceCloudProductV2, List<OrderInfo>>> H0() {
        String deviceId;
        if (w1()) {
            return q.L(new Throwable("It is camera hub. Skip checking trial result."));
        }
        TDPCameraDevice tDPCameraDevice = this.M1;
        if (tDPCameraDevice != null) {
            deviceId = tDPCameraDevice.getDeviceId();
        } else {
            ALCameraDevice aLCameraDevice = this.f58998y2;
            deviceId = aLCameraDevice != null ? aLCameraDevice.getDeviceId() : null;
        }
        String deviceType = W0().getDeviceType();
        if (TextUtils.isEmpty(deviceId)) {
            return q.L(new Exception("checkTrialResult: deviceId is null"));
        }
        if (TextUtils.isEmpty(deviceType)) {
            return q.L(new Exception("checkTrialResult: deviceType is null"));
        }
        CloudVideoRepository cloudVideoRepository = (CloudVideoRepository) s7.b.a(u10.a.g(), CloudVideoRepository.class);
        return q.m1(cloudVideoRepository.k0(deviceId, deviceType), cloudVideoRepository.B0(), new e()).G(new g() { // from class: qy.s
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87370a.Y1((Pair) obj);
            }
        });
    }

    public void I0(Wifi wifi) {
        this.f58954a.set(!TextUtils.isEmpty(wifi.getSsid()) ? wifi.getSsid() : "");
        String strO1 = o1(wifi.getSsid());
        if (wifi.getAuth() == 0 && !TextUtils.isEmpty(strO1)) {
            g80.m.d(new WirelessInfoParams(this.f58954a.get(), "", ""));
            strO1 = "";
        }
        if (TextUtils.isEmpty(strO1)) {
            this.f58961f.set(false);
            this.f58955b.set("");
        } else {
            this.f58961f.set(true);
            this.f58955b.set(strO1);
        }
    }

    public void L0() {
        TDPCameraDevice tDPCameraDevice = this.M1;
        if (tDPCameraDevice == null || tDPCameraDevice.getDeviceIdMd5() == null || this.V1 == null || this.f58970o4) {
            return;
        }
        this.f58994x2.c((F1() ? M0(this.M1.getDeviceIdMd5()) : K0(this.M1.getDeviceIdMd5())).P(new l() { // from class: qy.v
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f87375a.b2((Boolean) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a()).E(new g() { // from class: qy.w
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                CameraOnBoardingViewModel.c2((Throwable) obj);
            }
        }).M0(new g() { // from class: qy.x
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87378a.d2((Boolean) obj);
            }
        }));
    }

    public void L2() {
        List<WirelessInfoParams> listB = g80.m.b();
        this.f58985v.clear();
        this.f58985v.addAll(listB);
    }

    public q<Boolean> M2() {
        y.a(AppContext.f64084c);
        return q.f1(5L, TimeUnit.SECONDS).o0(bf0.a.a()).i0(new l() { // from class: qy.c1
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraOnBoardingViewModel.h2((Long) obj);
            }
        });
    }

    public String N0() {
        CameraAvatarInfo cameraAvatarInfo;
        if (!F1() || (cameraAvatarInfo = this.V2) == null) {
            return null;
        }
        return cameraAvatarInfo.getAvatarName();
    }

    public void O0() {
        OnBoardingRepository onBoardingRepository = this.V1;
        if (onBoardingRepository != null) {
            this.f58994x2.c(onBoardingRepository.H().N0(new g() { // from class: qy.l
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f87349a.f2((CameraComponent) obj);
                }
            }, new g() { // from class: qy.m
                @Override // df0.g
                public final void accept(Object obj) {
                    qb0.a.d("CameraComponent", "get component error");
                }
            }));
        }
    }

    @SuppressLint({"CheckResult"})
    public void O2(boolean z11) {
        if (this.V1 == null) {
            t1();
        }
        if (z11) {
            N2();
            return;
        }
        ALCameraDevice aLCameraDevice = new ALCameraDevice(this.M1);
        final TPCameraDeviceContext tPCameraDeviceContext = new TPCameraDeviceContext(u10.a.g(), aLCameraDevice);
        this.V1.v(tPCameraDeviceContext, new Account("guest", y0.b(aLCameraDevice.getDeviceMac()) + "softReset", false)).D0(new t20.d(3, 3000, true)).N0(new g() { // from class: qy.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87325a.i2((e8) obj);
            }
        }, new g() { // from class: qy.p
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87361a.j2(tPCameraDeviceContext, (Throwable) obj);
            }
        });
    }

    public Wifi P0() {
        return this.f58964i1;
    }

    public void P2() {
        String mac;
        int length;
        TDPCameraDevice tDPCameraDevice = this.M1;
        if (tDPCameraDevice == null || (mac = tDPCameraDevice.getMac()) == null || (length = mac.length()) < 4) {
            return;
        }
        String deviceName = this.M1.getDeviceName();
        String strSubstring = mac.substring(length - 4, length);
        if (!TextUtils.isEmpty(deviceName) && deviceName.endsWith(strSubstring)) {
            this.f58958c.set(deviceName);
            return;
        }
        this.f58958c.set(deviceName + "_" + strSubstring);
    }

    public MutableLiveData<p20.a<String>> Q0() {
        return this.H;
    }

    public void Q2() {
        this.f58964i1 = null;
        this.M1 = null;
        this.f58967m4 = null;
        this.f58988v3 = null;
        this.f58968n4 = null;
        this.f58978q4 = null;
        this.f58954a.set("");
        this.f58955b.set("");
        this.f59001z4.clear();
        this.f58958c.set("");
        this.f58959d.set(null);
        this.V1 = null;
        this.f58966k.clear();
        this.f58971p.set(false);
        this.f58977q.set(false);
        this.f58970o4 = false;
        this.f58976p4 = false;
        Boolean bool = Boolean.FALSE;
        this.L = new MutableLiveData<>(new p20.a(bool, true));
        this.W = new MutableLiveData<>(new p20.a(bool, true));
        this.f58989v4 = false;
        this.X = new MutableLiveData<>(new p20.a(bool, true));
        this.f58991w4 = null;
    }

    public TDPCameraDevice R0() {
        return this.M1;
    }

    public void R2(String str, String str2) {
        if (F1()) {
            return;
        }
        this.M1.setOwner(a30.g.a(u10.a.g().e().getCloudUserName()));
        this.f58998y2.setTDPDevice(this.M1);
        this.f58998y2.setCameraAvatarInfo(this.V2);
        v3(this.f58998y2, this.V2.getAvatarName(), true).t0(Boolean.TRUE).P(new l() { // from class: qy.j
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f87342a.m2((Boolean) obj);
            }
        }).A(new df0.a() { // from class: qy.k
            @Override // df0.a
            public final void run() throws Exception {
                this.f87344a.n2();
            }
        }).L0();
    }

    public String S0() {
        return this.f58986v1;
    }

    public void S2() {
        OnBoardingRepository onBoardingRepository = this.V1;
        if (onBoardingRepository == null) {
            this.B.postValue(new p20.a<>(Boolean.FALSE));
        } else {
            this.f58994x2.c(onBoardingRepository.S().A0(1L, new a()).N0(new g() { // from class: qy.t
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f87371a.o2((WifiList) obj);
                }
            }, new g() { // from class: qy.u
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f87373a.p2((Throwable) obj);
                }
            }));
        }
    }

    public DeviceModel T0() {
        return this.f58997y1;
    }

    public void T2() {
        U2(true);
    }

    @Nullable
    public String V0() {
        TDPCameraDevice tDPCameraDevice = this.M1;
        if (tDPCameraDevice != null) {
            return tDPCameraDevice.getDeviceIdMd5();
        }
        return null;
    }

    public void V2() {
        U2(false);
    }

    @NonNull
    public EnumDeviceType W0() {
        TDPCameraDevice tDPCameraDevice = this.M1;
        if (tDPCameraDevice != null) {
            return EnumDeviceType.fromType(tDPCameraDevice.getDeviceType());
        }
        ALCameraDevice aLCameraDevice = this.f58998y2;
        return aLCameraDevice != null ? EnumDeviceType.fromType(aLCameraDevice.getDeviceType()) : EnumDeviceType.TAPO_CAMERA;
    }

    public void X2(CameraAvatarInfo cameraAvatarInfo) {
        this.V2 = cameraAvatarInfo;
    }

    public String Y0() {
        TDPCameraDevice tDPCameraDevice = this.M1;
        return tDPCameraDevice != null ? tDPCameraDevice.getHardwareVer() : "";
    }

    public void Y2(Wifi wifi) {
        this.f58964i1 = wifi;
    }

    public LiveData<p20.a<Boolean>> Z0() {
        return this.A;
    }

    public void Z2() {
        if (this.V1 != null) {
            boolean zF1 = F1();
            if (q10.a.y() && zF1) {
                this.f58994x2.c(this.V1.T(q10.a.b()).B0(new c()).N0(new g() { // from class: qy.a1
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        CameraOnBoardingViewModel.w2((String) obj);
                    }
                }, new g() { // from class: qy.b1
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        CameraOnBoardingViewModel.x2((Throwable) obj);
                    }
                }));
            }
        }
    }

    public LiveData<p20.a<Boolean>> a1() {
        return this.Q;
    }

    public void a3(TDPCameraDevice tDPCameraDevice) {
        this.M1 = tDPCameraDevice;
    }

    public LiveData<p20.a<Boolean>> b1() {
        return this.L;
    }

    public void b3(DeviceModel deviceModel) {
        this.f58997y1 = deviceModel;
    }

    public MutableLiveData<p20.a<Boolean>> c1() {
        return this.Y;
    }

    public void c3() {
        final String str = this.f58958c.get();
        final String strN0 = N0();
        if (this.f58970o4) {
            d3(str, strN0);
        }
        Account account = new Account("admin", z70.a.c() != null ? z70.a.c() : "", false);
        this.f58998y2 = new ALCameraDevice(this.M1);
        this.f58994x2.c(this.V1.v(new TPCameraDeviceContext(u10.a.g(), this.f58998y2), account).D0(new t20.d(3, 3000)).A0(1L, new b()).N0(new g() { // from class: qy.h1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87336a.y2(str, strN0, (e8) obj);
            }
        }, new g() { // from class: qy.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87328a.z2((Throwable) obj);
            }
        }));
    }

    public MutableLiveData<p20.a<Boolean>> d1() {
        return this.X;
    }

    public LiveData<p20.a<Boolean>> e1() {
        return this.B;
    }

    public void e3(boolean z11) {
        this.f58975p3 = z11;
    }

    @Nullable
    public LatestFirmwareInfo f1() {
        return this.f58995x4;
    }

    public void f3(boolean z11) {
        this.f58977q.set(z11);
    }

    public LiveData<p20.a<n<LatestFirmwareInfo>>> g1() {
        return this.Z;
    }

    public void g3(boolean z11) {
        this.f58989v4 = z11;
    }

    public void h3() {
        if (this.V1 != null) {
            this.f58994x2.c(this.V1.U(Locale.getDefault().toString().startsWith("en_") ? "EN" : "other").E(new g() { // from class: qy.r
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    CameraOnBoardingViewModel.C2((Throwable) obj);
                }
            }).L0());
        }
    }

    public OnBoardingRepository i1() {
        return this.V1;
    }

    public void i3(String str) {
        this.f58993x1 = str;
    }

    public MutableLiveData<p20.a<Boolean>> j1() {
        return this.I;
    }

    public void j3(String str) {
        this.f58973p1 = str;
    }

    public String k1() {
        return this.f58993x1;
    }

    /* JADX INFO: renamed from: k3, reason: merged with bridge method [inline-methods] */
    public void Y1(Pair<DeviceCloudProductV2, List<OrderInfo>> pair) {
        this.f58999y4 = pair;
    }

    public String l1() {
        return this.f58973p1;
    }

    public void l3(int i11) {
        this.f58992x = i11;
    }

    public Pair<DeviceCloudProductV2, List<OrderInfo>> m1() {
        return this.f58999y4;
    }

    public void m3(int i11) {
        this.P.setValue(new p20.a<>(Integer.valueOf(i11)));
    }

    public LiveData<p20.a<Integer>> n1() {
        return this.P;
    }

    public boolean o3() {
        if (w1()) {
            return true;
        }
        Pair<DeviceCloudProductV2, List<OrderInfo>> pair = this.f58999y4;
        return yz.b.i(pair != null ? (DeviceCloudProductV2) pair.first : null);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        r3();
    }

    public boolean q1() {
        return this.f58975p3;
    }

    @SuppressLint({"CheckResult"})
    public void q3() {
        v1();
        if (this.V1 == null) {
            qb0.a.q("FirmwareUpdate", "checkFirmwareUpdateStatus Null Repository.");
            n3(false);
        } else {
            this.f58972p0.set(true);
            this.V1.W().q0(new l() { // from class: qy.g
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f87330a.F2((Throwable) obj);
                }
            }).N0(new g() { // from class: qy.h
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f87333a.G2((StartUpdateFirmwareInfo) obj);
                }
            }, new g() { // from class: qy.i
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f87339a.H2((Throwable) obj);
                }
            });
        }
    }

    public void r1() {
        this.f58994x2.c(m00.c.h().g(5000L).G(new f()).L0());
    }

    public void r3() {
        this.f58984u4 = false;
        io.reactivex.disposables.b bVar = this.f58983t4;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    public void s1() {
        if (this.V1 == null) {
            t1();
        }
        h3();
        O0();
    }

    public void t1() {
        TPCameraDeviceContext tPCameraDeviceContext = new TPCameraDeviceContext(u10.a.g(), new ALCameraDevice(this.M1));
        if (this.M1 != null) {
            this.V1 = (OnBoardingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, OnBoardingRepository.class);
        }
    }

    public void u1(boolean z11) {
        TPCameraDeviceContext tPCameraDeviceContext = new TPCameraDeviceContext(u10.a.g(), new ALCameraDevice(this.M1));
        if (this.M1 != null) {
            OnBoardingRepository onBoardingRepository = (OnBoardingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, OnBoardingRepository.class);
            this.V1 = onBoardingRepository;
            onBoardingRepository.V(tPCameraDeviceContext);
        }
    }

    public boolean w1() {
        return W0() == EnumDeviceType.TAPO_HUB || vv.c.E(T0());
    }

    public boolean x1(String str) {
        return TextUtils.equals(SSLClient.DOUBLE_QUOTATION + str + SSLClient.DOUBLE_QUOTATION, i.k().l());
    }

    public void y0() {
        String strU0 = U0();
        qb0.a.q("HomeSort", "addCameraToCurrentFamilyCommonSortList deviceId: " + strU0);
        if (TextUtils.isEmpty(strU0)) {
            return;
        }
        this.f58987v2.U0(Collections.singletonList(strU0));
    }

    public boolean y1() {
        return this.f58978q4 != null;
    }

    public boolean z1() {
        return this.f58989v4;
    }
}

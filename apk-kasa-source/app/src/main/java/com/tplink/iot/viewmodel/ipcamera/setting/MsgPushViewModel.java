package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.view.PointerIconCompat;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libtapocameraapi.repo.AIDetectionRepository;
import com.tplink.libtapocameraapi.repo.AlarmDetectionRepository;
import com.tplink.libtapocameraapi.repo.BarkDetectionRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.ExpressionDetectionRepository;
import com.tplink.libtapocameraapi.repo.GlassDetectionRepository;
import com.tplink.libtapocameraapi.repo.HprDetectionRepository;
import com.tplink.libtapocameraapi.repo.MeowDetectionRepository;
import com.tplink.libtapocameraapi.repo.MotionDetectionRepository;
import com.tplink.libtapocameraapi.repo.MsgPushRepository;
import com.tplink.libtapocameraapi.repo.PackageDetectionRepository;
import com.tplink.libtapocameraapi.repo.PetDetectionRepository;
import com.tplink.libtapocameraapi.repo.VehicleDetectionRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.CommonSchedule;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.Schedule;
import com.tplink.libtpnetwork.IoTNetwork.repository.TCMessagePushRepository;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class MsgPushViewModel extends AndroidViewModel {
    public final MutableLiveData<CommonSchedule> A;
    private String B;
    private String H;
    private MsgPushRepository I;
    private CommonCameraRepository L;
    private TCMessagePushRepository M;
    private com.tplink.libtpmediaother.database.model.e M1;
    private MotionDetectionRepository P;
    private AIDetectionRepository Q;
    private int V1;
    private boolean V2;
    private PetDetectionRepository W;
    private VehicleDetectionRepository X;
    private GlassDetectionRepository Y;
    private MeowDetectionRepository Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60154b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private AlarmDetectionRepository f60155b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private boolean f60156b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObservableBoolean f60157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableBoolean f60158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableBoolean f60159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObservableBoolean f60160f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableBoolean f60161g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObservableInt f60162i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private ExpressionDetectionRepository f60163i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private boolean f60164i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableInt f60165k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private boolean f60166m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private boolean f60167n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ObservableInt f60168o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private boolean f60169o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ObservableField<String> f60170p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private BarkDetectionRepository f60171p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private HprDetectionRepository f60172p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private boolean f60173p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private boolean f60174p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private boolean f60175p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ObservableField<String> f60176q;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private boolean f60177q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ObservableField<String> f60178r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private boolean f60179r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ObservableField<String> f60180s;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private boolean f60181s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private boolean f60182t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private boolean f60183u4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ObservableInt f60184v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private PackageDetectionRepository f60185v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private boolean f60186v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private boolean f60187v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private boolean f60188v4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ObservableBoolean f60189w;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    private boolean f60190w4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f60191x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private int f60192x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private boolean f60193x2;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private boolean f60194x4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f60195y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private io.reactivex.disposables.a f60196y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private boolean f60197y2;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private boolean f60198y4;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f60199z;

    public MsgPushViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        Boolean bool = Boolean.FALSE;
        this.f60153a = new MutableLiveData<>(bool);
        this.f60154b = new MutableLiveData<>(bool);
        this.f60157c = new ObservableBoolean(false);
        this.f60158d = new ObservableBoolean(false);
        this.f60159e = new ObservableBoolean(false);
        this.f60160f = new ObservableBoolean(false);
        this.f60161g = new ObservableBoolean(false);
        this.f60162i = new ObservableInt(540);
        this.f60165k = new ObservableInt(PointerIconCompat.TYPE_GRAB);
        this.f60168o = new ObservableInt(BR.liveTagVisible);
        this.f60170p = new ObservableField<>("09:00");
        this.f60176q = new ObservableField<>("17:00");
        this.f60178r = new ObservableField<>();
        this.f60180s = new ObservableField<>();
        this.f60184v = new ObservableInt(BR.liveTagVisible);
        this.f60189w = new ObservableBoolean(false);
        this.f60191x = new MutableLiveData<>();
        this.f60195y = new MutableLiveData<>();
        this.f60199z = new MutableLiveData<>();
        this.A = new MutableLiveData<>(CommonSchedule.ALWAYS);
        this.f60196y1 = new io.reactivex.disposables.a();
        this.V1 = 0;
        this.f60156b2 = false;
        this.f60164i2 = false;
        this.f60173p2 = false;
        this.f60186v2 = false;
        this.f60193x2 = false;
        this.f60197y2 = false;
        this.V2 = false;
        this.f60174p3 = false;
        this.f60187v3 = false;
        this.f60166m4 = false;
        this.f60167n4 = false;
        this.f60169o4 = false;
        this.f60175p4 = false;
        this.f60177q4 = false;
        this.f60179r4 = false;
        this.f60181s4 = false;
        this.f60182t4 = false;
        this.f60183u4 = false;
        this.f60188v4 = false;
        this.f60190w4 = false;
        this.f60194x4 = false;
        this.f60198y4 = false;
        this.B = tPCameraDeviceContext.getDeviceIdMD5();
        if (tPCameraDeviceContext.getCameraDevice() != null) {
            this.H = tPCameraDeviceContext.getCameraDevice().getDeviceId();
            if (tPCameraDeviceContext.getCameraDevice().getCameraComponent() != null) {
                boolean zIsSupportMsgPushV3 = tPCameraDeviceContext.getCameraDevice().getCameraComponent().isSupportMsgPushV3();
                this.f60198y4 = zIsSupportMsgPushV3;
                this.f60161g.set(zIsSupportMsgPushV3);
            }
        }
        if (tPCameraDeviceContext.getIoTDevice() != null) {
            this.H = tPCameraDeviceContext.getIoTDevice().getDeviceId();
        }
        this.I = (MsgPushRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, MsgPushRepository.class);
        this.L = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, CommonCameraRepository.class);
        this.P = (MotionDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, MotionDetectionRepository.class);
        this.Q = (AIDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, AIDetectionRepository.class);
        this.W = (PetDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, PetDetectionRepository.class);
        this.X = (VehicleDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, VehicleDetectionRepository.class);
        this.Z = (MeowDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, MeowDetectionRepository.class);
        this.f60171p0 = (BarkDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, BarkDetectionRepository.class);
        this.Y = (GlassDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, GlassDetectionRepository.class);
        this.f60155b1 = (AlarmDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, AlarmDetectionRepository.class);
        this.f60163i1 = (ExpressionDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, ExpressionDetectionRepository.class);
        this.f60172p1 = (HprDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, HprDetectionRepository.class);
        this.f60185v1 = (PackageDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, PackageDetectionRepository.class);
        this.M = (TCMessagePushRepository) s7.b.a(u10.a.g(), TCMessagePushRepository.class);
        this.f60157c.set(yz.b.f(this.B));
        this.f60158d.set(com.tplink.iot.Utils.iot.m.g(ComponentType.MSG_PUSH, this.B));
        String strA = com.tplink.libbaseui.base.utils.y.a(application.getApplicationContext(), 480);
        String strA2 = com.tplink.libbaseui.base.utils.y.a(application.getApplicationContext(), 1200);
        this.f60178r.set(getApplication().getResources().getString(R.string.patrol_schedule_time, strA, strA2));
        this.f60180s.set(getApplication().getResources().getString(R.string.patrol_schedule_time, strA2, strA));
    }

    private void A0(final boolean z11, final Schedule schedule) {
        z70.o.H(this.B, this.f60192x1 == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.zb
            @Override // h80.b
            public final void a(Object obj) {
                this.f61674a.i0(z11, schedule, (com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    private void B0(final boolean z11, final boolean z12, final boolean z13) {
        z70.o.H(this.B, this.f60192x1 == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.cc
            @Override // h80.b
            public final void a(Object obj) {
                this.f60872a.j0(z11, z12, z13, (com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    private static <T> void C0(MutableLiveData<p20.a<T>> mutableLiveData, @NonNull T t11) {
        mutableLiveData.setValue(new p20.a<>(t11));
    }

    private void F0(boolean z11, boolean z12, final boolean z13) {
        if (this.f60192x1 == 3) {
            if (z11 || z12) {
                z0();
            }
            this.f60196y1.c(this.I.P(z11, z12).o0(bf0.a.a()).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ic
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61181a.o0((io.reactivex.disposables.b) obj);
                }
            }).P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.jc
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f61200a.l0(z13, (Boolean) obj);
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.kc
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61225a.m0((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.lc
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61245a.n0((Throwable) obj);
                }
            }));
        } else {
            B0(z11, z12, z13);
            this.f60160f.set(z12);
        }
        x0(z11, this.f60192x1 != 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(CameraComponent cameraComponent) {
        if (cameraComponent == null) {
            return;
        }
        boolean z11 = this.f60192x1 != 3;
        if (cameraComponent.isSupportPersonDetection()) {
            this.V1 = 1;
            this.f60156b2 = z11 ? this.M1.G() : g80.i.j(this.Q.I());
        } else if (cameraComponent.isSupportPersonEnhanced()) {
            this.V1 = 2;
            this.f60156b2 = z11 ? this.M1.F() : this.P.N().b().booleanValue();
        } else {
            this.V1 = 0;
            this.f60156b2 = false;
        }
        if (cameraComponent.isSupportPetDetection()) {
            this.f60164i2 = true;
            this.f60173p2 = z11 ? this.M1.Y() : org.apache.commons.lang.b.d(this.W.C().getValue());
        }
        if (cameraComponent.isSupportVehicleDetection()) {
            this.f60186v2 = true;
            this.f60193x2 = z11 ? this.M1.h0() : org.apache.commons.lang.b.d(this.X.D().getValue());
        }
        if (cameraComponent.isSupportBabyCry()) {
            this.f60197y2 = true;
            this.V2 = z11 ? this.M1.u() : org.apache.commons.lang.b.d(this.Q.G().getValue());
        }
        if (cameraComponent.isSupportMeowDetection()) {
            this.f60166m4 = true;
            this.f60167n4 = z11 ? this.M1.L() : org.apache.commons.lang.b.d(this.Z.C().getValue());
        }
        if (cameraComponent.isSupportBarkDetection()) {
            this.f60169o4 = true;
            this.f60175p4 = z11 ? this.M1.w() : org.apache.commons.lang.b.d(this.f60171p0.B().getValue());
        }
        if (cameraComponent.isSupportAlarmDetection()) {
            this.f60177q4 = true;
            this.f60179r4 = z11 ? this.M1.c() : org.apache.commons.lang.b.d(this.f60155b1.B().getValue());
        }
        if (cameraComponent.isSupportGlassDetection()) {
            this.f60174p3 = true;
            this.f60187v3 = z11 ? this.M1.B() : org.apache.commons.lang.b.d(this.Y.C().getValue());
        }
        if (cameraComponent.isSupportExpressDetection()) {
            this.f60181s4 = true;
            this.f60182t4 = z11 ? this.M1.A() : org.apache.commons.lang.b.d(this.f60163i1.C().getValue());
        }
        if (cameraComponent.isSupportHprDetection()) {
            this.f60183u4 = true;
            this.f60188v4 = z11 ? this.M1.D() : org.apache.commons.lang.b.d(this.f60172p1.C().getValue());
        }
        if (cameraComponent.isSupportPackageDetection()) {
            this.f60190w4 = true;
            this.f60194x4 = z11 ? this.M1.X() : org.apache.commons.lang.b.d(this.f60185v1.V1().getValue());
        }
    }

    private void P() {
        String str = this.B;
        final MutableLiveData<Boolean> mutableLiveData = this.f60153a;
        Objects.requireNonNull(mutableLiveData);
        com.tplink.iot.Utils.iot.m.z(str, true, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.tb
            @Override // h80.b
            public final void a(Object obj) {
                mutableLiveData.postValue((Boolean) obj);
            }
        }).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ub
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61547a.Z((io.reactivex.disposables.b) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.vb
            @Override // df0.g
            public final void accept(Object obj) {
                this.f61562a.X(((Integer) obj).intValue());
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.wb
            @Override // df0.g
            public final void accept(Object obj) {
                this.f61626a.W((Throwable) obj);
            }
        }).L0();
    }

    private ze0.q<Boolean> Q() {
        ze0.q<Boolean> qVarH0;
        ze0.q<Boolean> qVarH02;
        ze0.q<Boolean> qVarH03;
        ze0.q<Boolean> qVarH04;
        ze0.q<Boolean> qVarH05;
        ze0.q<Boolean> qVarH06;
        ze0.q<Boolean> qVarH07;
        int i11 = this.V1;
        ze0.q<Boolean> qVarP = i11 == 1 ? this.Q.P(true, null) : i11 == 2 ? this.P.K(Boolean.TRUE, null) : ze0.q.h0(Boolean.TRUE);
        if (this.f60164i2) {
            PetDetectionRepository petDetectionRepository = this.W;
            qVarH0 = petDetectionRepository.I(true, petDetectionRepository.E());
        } else {
            qVarH0 = ze0.q.h0(Boolean.TRUE);
        }
        ze0.q<Boolean> qVar = qVarH0;
        if (this.f60186v2) {
            VehicleDetectionRepository vehicleDetectionRepository = this.X;
            qVarH02 = vehicleDetectionRepository.I(true, vehicleDetectionRepository.C());
        } else {
            qVarH02 = ze0.q.h0(Boolean.TRUE);
        }
        ze0.q<Boolean> qVar2 = qVarH02;
        if (!this.f60197y2 || this.Q.H().getValue() == null) {
            qVarH03 = ze0.q.h0(Boolean.TRUE);
        } else {
            AIDetectionRepository aIDetectionRepository = this.Q;
            qVarH03 = aIDetectionRepository.L(true, aIDetectionRepository.H().getValue().intValue());
        }
        ze0.q<Boolean> qVar3 = qVarH03;
        if (!this.f60166m4 || this.Z.C().getValue() == null) {
            qVarH04 = ze0.q.h0(Boolean.TRUE);
        } else {
            MeowDetectionRepository meowDetectionRepository = this.Z;
            qVarH04 = meowDetectionRepository.I(true, meowDetectionRepository.E());
        }
        ze0.q<Boolean> qVar4 = qVarH04;
        if (!this.f60169o4 || this.f60171p0.B().getValue() == null) {
            qVarH05 = ze0.q.h0(Boolean.TRUE);
        } else {
            BarkDetectionRepository barkDetectionRepository = this.f60171p0;
            qVarH05 = barkDetectionRepository.I(true, barkDetectionRepository.E());
        }
        if (!this.f60174p3 || this.Y.C().getValue() == null) {
            qVarH06 = ze0.q.h0(Boolean.TRUE);
        } else {
            GlassDetectionRepository glassDetectionRepository = this.Y;
            qVarH06 = glassDetectionRepository.I(true, glassDetectionRepository.E());
        }
        ze0.q<Boolean> qVar5 = qVarH06;
        if (!this.f60177q4 || this.f60155b1.B().getValue() == null) {
            qVarH07 = ze0.q.h0(Boolean.TRUE);
        } else {
            AlarmDetectionRepository alarmDetectionRepository = this.f60155b1;
            qVarH07 = alarmDetectionRepository.I(true, alarmDetectionRepository.E());
        }
        return ze0.q.m1(ze0.q.p1(qVarP, qVar, qVar2, qVar3, qVar4, new df0.j() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.dc
            @Override // df0.j
            public final Object a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return MsgPushViewModel.a0((Boolean) obj, (Boolean) obj2, (Boolean) obj3, (Boolean) obj4, (Boolean) obj5);
            }
        }), ze0.q.q1(qVarH05, qVar5, qVarH07, (!this.f60181s4 || this.f60163i1.C().getValue() == null) ? ze0.q.h0(Boolean.TRUE) : this.f60163i1.G(true), (!this.f60183u4 || this.f60172p1.C().getValue() == null) ? ze0.q.h0(Boolean.TRUE) : this.f60172p1.G(true), (!this.f60190w4 || this.f60185v1.V1().getValue() == null) ? ze0.q.h0(Boolean.TRUE) : this.f60185v1.Z1(true), new df0.k() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ec
            @Override // df0.k
            public final Object a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                return MsgPushViewModel.b0((Boolean) obj, (Boolean) obj2, (Boolean) obj3, (Boolean) obj4, (Boolean) obj5, (Boolean) obj6);
            }
        }), new df0.c() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.fc
            @Override // df0.c
            public final Object apply(Object obj, Object obj2) {
                return MsgPushViewModel.c0((Boolean) obj, (Boolean) obj2);
            }
        });
    }

    private static String S(int i11) {
        return com.tplink.libbaseui.base.utils.y.a(AppContext.f64084c, i11);
    }

    private CommonSchedule T(boolean z11, int i11, int i12, int i13, int i14, int i15) {
        return !z11 ? CommonSchedule.ALWAYS : (i11 == 8 && i12 == 0 && i13 == 20 && i14 == 0 && i15 == 127) ? CommonSchedule.DAY : (i11 == 20 && i12 == 0 && i13 == 8 && i14 == 0 && i15 == 127) ? CommonSchedule.NIGHT : CommonSchedule.CUSTOM;
    }

    private void V() {
        this.f60196y1.c(this.L.V1().R0(jf0.a.c()).o0(bf0.a.a()).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.yb
            @Override // df0.g
            public final void accept(Object obj) {
                this.f61662a.O((CameraComponent) obj);
            }
        }, new bb.d()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(Throwable th2) {
        if (!(th2 instanceof IoTCloudException)) {
            this.f60154b.postValue(Boolean.TRUE);
        } else {
            this.I.J().postValue(Boolean.FALSE);
            C0(this.f60195y, Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X(int i11) {
        if (i11 == 1) {
            C0(this.f60199z, Boolean.TRUE);
            uo.z.q(this.B);
            return;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                C0(this.f60195y, Boolean.TRUE);
                return;
            } else {
                C0(this.f60195y, Boolean.TRUE);
                uo.z.p(this.B);
                return;
            }
        }
        int i12 = this.V1;
        boolean z11 = false;
        if ((i12 != 0 || this.f60164i2 || this.f60186v2 || this.f60197y2 || this.f60166m4 || this.f60169o4 || this.f60174p3 || this.f60177q4 || this.f60181s4 || this.f60183u4 || this.f60190w4) && ((i12 == 0 || !this.f60156b2) && ((!this.f60164i2 || !this.f60173p2) && ((!this.f60186v2 || !this.f60193x2) && ((!this.f60181s4 || !this.f60182t4) && ((!this.f60183u4 || !this.f60188v4) && (!this.f60190w4 || !this.f60194x4))))))) {
            z11 = true;
        }
        if (z11) {
            C0(this.f60191x, Boolean.TRUE);
        } else {
            this.f60160f.set(true);
            K0(this.f60160f.get());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(io.reactivex.disposables.b bVar) throws Exception {
        this.f60196y1.c(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a0(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) throws Exception {
        return Boolean.valueOf(bool.booleanValue() && bool2.booleanValue() && bool3.booleanValue() && bool4.booleanValue() && bool5.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean b0(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6) throws Exception {
        return Boolean.valueOf(bool.booleanValue() && bool2.booleanValue() && bool3.booleanValue() && bool4.booleanValue() && bool5.booleanValue() && bool6.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean c0(Boolean bool, Boolean bool2) throws Exception {
        return Boolean.valueOf(bool.booleanValue() && bool2.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0(com.tplink.libtpmediaother.database.model.e eVar) {
        this.M1 = eVar;
        this.f60159e.set(eVar.R());
        this.f60160f.set(this.M1.S());
        if (eVar.T()) {
            this.A.postValue(T(eVar.T(), eVar.U(), eVar.V(), eVar.P(), eVar.Q(), eVar.O()));
            this.f60162i.set((this.M1.U() * 60) + this.M1.V());
            this.f60165k.set((this.M1.P() * 60) + this.M1.Q());
            this.f60168o.set(this.M1.O());
            this.f60184v.set(this.f60168o.get());
            this.f60189w.set(this.f60162i.get() >= this.f60165k.get());
            this.f60170p.set(S(this.f60162i.get()));
            this.f60176q.set(S(this.f60165k.get()));
        } else {
            this.A.postValue(CommonSchedule.ALWAYS);
        }
        V();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e0(io.reactivex.disposables.b bVar) throws Exception {
        this.f60153a.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f0() throws Exception {
        V();
        this.f60153a.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g0(Boolean bool) throws Exception {
        t0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h0(Throwable th2) throws Exception {
        t0();
        th2.printStackTrace();
        this.f60154b.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i0(boolean z11, Schedule schedule, com.tplink.libtpmediaother.database.model.e eVar) {
        eVar.d1(z11);
        eVar.e1(schedule.getStartHour());
        eVar.f1(schedule.getStartMinute());
        eVar.Z0(schedule.getEndHour());
        eVar.a1(schedule.getEndMinute());
        eVar.Y0(schedule.getType());
        this.A.postValue(T(z11, schedule.getStartHour(), schedule.getStartMinute(), schedule.getEndHour(), schedule.getEndMinute(), schedule.getType()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j0(boolean z11, boolean z12, boolean z13, com.tplink.libtpmediaother.database.model.e eVar) {
        eVar.b1(z11);
        eVar.c1(z12);
        if (z13) {
            eVar.R0(true);
            eVar.Q0(true);
            eVar.i1(true);
            eVar.r1(true);
            eVar.W0(true);
            eVar.H0(true);
            eVar.M0(true);
            eVar.n0(true);
            eVar.L0(true);
            eVar.O0(true);
            eVar.h1(true);
            this.f60156b2 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k0(Boolean bool) throws Exception {
        this.f60156b2 = true;
        this.f60173p2 = this.f60164i2;
        this.f60193x2 = this.f60186v2;
        this.f60182t4 = this.f60181s4;
        this.f60188v4 = this.f60183u4;
        this.f60194x4 = this.f60190w4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t l0(boolean z11, Boolean bool) throws Exception {
        return z11 ? Q().G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ac
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60381a.k0((Boolean) obj);
            }
        }) : ze0.q.h0(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(Boolean bool) throws Exception {
        t0();
        this.f60153a.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n0(Throwable th2) throws Exception {
        th2.printStackTrace();
        t0();
        this.f60153a.postValue(Boolean.FALSE);
        this.f60154b.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0(io.reactivex.disposables.b bVar) throws Exception {
        this.f60153a.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0(io.reactivex.disposables.b bVar) throws Exception {
        this.f60153a.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q0() throws Exception {
        this.f60153a.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0(Boolean bool) throws Exception {
        t0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s0(Throwable th2) throws Exception {
        th2.printStackTrace();
        t0();
        this.f60154b.postValue(Boolean.TRUE);
    }

    private void t0() {
        n20.i iVarI = this.I.I();
        this.f60159e.set(iVarI.c());
        this.f60160f.set(iVarI.d());
        if (!iVarI.b()) {
            this.A.postValue(CommonSchedule.ALWAYS);
            return;
        }
        Schedule scheduleA = iVarI.a() != null ? iVarI.a() : new Schedule(9, 0, 17, 0, BR.liveTagVisible);
        CommonSchedule commonScheduleT = T(iVarI.b(), scheduleA.getStartHour(), scheduleA.getStartMinute(), scheduleA.getEndHour(), scheduleA.getEndMinute(), scheduleA.getType());
        this.A.postValue(commonScheduleT);
        if (commonScheduleT == CommonSchedule.CUSTOM) {
            L0((scheduleA.getStartHour() * 60) + scheduleA.getStartMinute(), (scheduleA.getEndHour() * 60) + scheduleA.getEndMinute(), scheduleA.getType());
            r10.d.H0().A1(this.B, xc0.b.g(scheduleA));
        }
    }

    private void u0() {
        z70.o.s(this.B, this.f60192x1 == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.xb
            @Override // h80.b
            public final void a(Object obj) {
                this.f61644a.d0((com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    private void v0() {
        this.f60196y1.c(this.I.O().H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.qb
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61443a.e0((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.bc
            @Override // df0.a
            public final void run() throws Exception {
                this.f60841a.f0();
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.gc
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61139a.g0((Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.hc
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61158a.h0((Throwable) obj);
            }
        }));
    }

    private void w0(boolean z11, Schedule schedule) {
        uo.e.o(this.B, z11, (schedule.getStartHour() * 60) + schedule.getStartMinute(), (schedule.getEndHour() * 60) + schedule.getEndMinute(), schedule.getType(), this.f60192x1 != 3);
    }

    private void x0(boolean z11, boolean z12) {
        uo.e.m(this.B, z11, z12);
    }

    private void y0(boolean z11, boolean z12) {
        uo.e.n(this.B, z11, z12);
    }

    public void D0(boolean z11) {
        F0(z11, this.f60160f.get(), false);
        x0(z11, this.f60192x1 != 3);
    }

    public void E0() {
        J0(false, M(0, 0, BR.liveTagVisible));
    }

    public void G0() {
        int i11 = this.f60192x1;
        String strT = i11 == 3 ? r10.d.H0().T(this.B) : i11 == 1 ? r10.d.H0().d0(this.B) : r10.d.H0().K(this.B);
        Schedule scheduleM = !TextUtils.isEmpty(strT) ? (Schedule) xc0.b.f(strT, Schedule.class) : null;
        if (scheduleM == null) {
            scheduleM = M(540, PointerIconCompat.TYPE_GRAB, BR.liveTagVisible);
        }
        J0(true, scheduleM);
    }

    public void H0() {
        J0(true, M(480, 1200, BR.liveTagVisible));
    }

    public void I0() {
        J0(true, M(1200, 480, BR.liveTagVisible));
    }

    public void J0(boolean z11, Schedule schedule) {
        if (this.f60192x1 == 3) {
            this.f60196y1.c(this.I.R(z11, schedule).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.mc
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61265a.p0((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.nc
                @Override // df0.a
                public final void run() throws Exception {
                    this.f61286a.q0();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.rb
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61464a.r0((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.sb
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61483a.s0((Throwable) obj);
                }
            }));
        } else {
            CommonSchedule commonScheduleT = T(z11, schedule.getStartHour(), schedule.getStartMinute(), schedule.getEndHour(), schedule.getEndMinute(), schedule.getType());
            if (commonScheduleT == CommonSchedule.CUSTOM) {
                if (this.f60192x1 == 1) {
                    r10.d.H0().J1(this.B, xc0.b.g(schedule));
                } else {
                    r10.d.H0().r1(this.B, xc0.b.g(schedule));
                }
                L0((schedule.getStartHour() * 60) + schedule.getStartMinute(), (schedule.getEndHour() * 60) + schedule.getEndMinute(), this.f60168o.get());
            }
            A0(z11, schedule);
            this.A.postValue(commonScheduleT);
        }
        w0(z11, schedule);
    }

    public void K0(boolean z11) {
        F0(this.f60159e.get(), z11, false);
        y0(z11, this.f60192x1 != 3);
    }

    public void L0(int i11, int i12, int i13) {
        this.f60162i.set(i11);
        this.f60165k.set(i12);
        this.f60168o.set(i13);
        this.f60184v.set(this.f60168o.get());
        this.f60189w.set(this.f60162i.get() >= this.f60165k.get());
        this.f60170p.set(S(this.f60162i.get()));
        this.f60176q.set(S(this.f60165k.get()));
    }

    public Schedule M(int i11, int i12, int i13) {
        return new Schedule((i11 / 60) % 24, i11 % 60, (i12 / 60) % 24, i12 % 60, i13);
    }

    public void N() {
        if (!this.f60160f.get()) {
            P();
        } else {
            this.f60160f.set(false);
            K0(false);
        }
    }

    public void R() {
        F0(this.f60159e.get(), true, true);
        y0(true, this.f60192x1 != 3);
    }

    public MutableLiveData<Boolean> U() {
        return this.I.J();
    }

    public void Y(int i11) {
        this.f60192x1 = i11;
        if (i11 == 3) {
            v0();
        } else {
            u0();
        }
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f60196y1.dispose();
    }

    private void z0() {
    }
}

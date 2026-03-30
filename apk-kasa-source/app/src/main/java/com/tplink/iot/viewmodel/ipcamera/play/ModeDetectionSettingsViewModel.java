package com.tplink.iot.viewmodel.ipcamera.play;

import android.app.Application;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.databinding.Observable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.AndroidViewModel;
import com.tplink.iot.view.ipcamera.setting.aidetection.AIDetectionFunctionListAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.CameraAvatarInfo;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.ServiceList;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ModeDetectionSettingsViewModel extends AndroidViewModel {
    public ObservableBoolean A;
    public ObservableBoolean B;
    public ObservableBoolean H;
    public ObservableBoolean I;
    public ObservableBoolean L;
    public ObservableBoolean M;
    public ObservableField<String> M1;
    public ObservableBoolean P;
    public ObservableField<String> Q;
    public final ObservableField<String> V1;
    public ObservableBoolean V2;
    private Boolean W;
    public final ObservableBoolean X;
    public ObservableBoolean Y;
    public final ObservableBoolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f59130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ObservableBoolean f59131b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public ObservableField<String> f59132b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public ObservableField<String> f59133b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f59134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.reactivex.disposables.a f59135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.tplink.libtpmediaother.database.model.e f59136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f59137f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableBoolean f59138g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObservableBoolean f59139i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public ObservableBoolean f59140i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    public ObservableField<String> f59141i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableBoolean f59142k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private boolean f59143m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private boolean f59144n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ObservableBoolean f59145o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private Observable.OnPropertyChangedCallback f59146o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ObservableBoolean f59147p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public ObservableField<String> f59148p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public ObservableField<String> f59149p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public ObservableField<String> f59150p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    public ObservableBoolean f59151p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private vy.a f59152p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ObservableBoolean f59153q;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private boolean f59154q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ObservableBoolean f59155r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private CameraSettingRepository f59156r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ObservableBoolean f59157s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ObservableBoolean f59158v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public final ObservableBoolean f59159v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    public ObservableField<DeviceModel> f59160v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    public ObservableBoolean f59161v3;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ObservableBoolean f59162w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ObservableBoolean f59163x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public final ObservableBoolean f59164x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    public ObservableField<Drawable> f59165x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ObservableBoolean f59166y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public final ObservableField<String> f59167y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    public ObservableBoolean f59168y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ObservableBoolean f59169z;

    class a extends Observable.OnPropertyChangedCallback {
        a() {
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable observable, int i11) {
            ModeDetectionSettingsViewModel modeDetectionSettingsViewModel = ModeDetectionSettingsViewModel.this;
            modeDetectionSettingsViewModel.M(modeDetectionSettingsViewModel.Z.get());
            ModeDetectionSettingsViewModel.this.O();
        }
    }

    class b implements df0.l<ServiceList, Boolean> {
        b() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(ServiceList serviceList) throws Exception {
            ModeDetectionSettingsViewModel modeDetectionSettingsViewModel = ModeDetectionSettingsViewModel.this;
            modeDetectionSettingsViewModel.V2.set(com.tplink.iot.Utils.iot.m.g(ComponentType.DETECTION, modeDetectionSettingsViewModel.f59134c) || com.tplink.iot.Utils.iot.m.g(ComponentType.PERSON_DETECTION, ModeDetectionSettingsViewModel.this.f59134c));
            ModeDetectionSettingsViewModel modeDetectionSettingsViewModel2 = ModeDetectionSettingsViewModel.this;
            modeDetectionSettingsViewModel2.f59151p3.set(com.tplink.iot.Utils.iot.m.g(ComponentType.BABY_CRYING_DETECTION, modeDetectionSettingsViewModel2.f59134c));
            ModeDetectionSettingsViewModel modeDetectionSettingsViewModel3 = ModeDetectionSettingsViewModel.this;
            modeDetectionSettingsViewModel3.f59161v3.set(com.tplink.iot.Utils.iot.m.g(ComponentType.TARGET_TRACK, modeDetectionSettingsViewModel3.f59134c));
            return Boolean.valueOf(serviceList != null);
        }
    }

    public ModeDetectionSettingsViewModel(@NonNull Application application) {
        super(application);
        this.f59130a = ModeDetectionSettingsViewModel.class.getSimpleName();
        this.f59131b = new ObservableBoolean(false);
        this.f59135d = new io.reactivex.disposables.a();
        this.f59138g = new ObservableBoolean(false);
        this.f59139i = new ObservableBoolean(false);
        this.f59142k = new ObservableBoolean(false);
        this.f59145o = new ObservableBoolean(false);
        this.f59147p = new ObservableBoolean(false);
        this.f59153q = new ObservableBoolean(false);
        this.f59155r = new ObservableBoolean(false);
        this.f59157s = new ObservableBoolean(false);
        this.f59158v = new ObservableBoolean(false);
        this.f59162w = new ObservableBoolean(false);
        this.f59163x = new ObservableBoolean(false);
        this.f59166y = new ObservableBoolean(false);
        this.f59169z = new ObservableBoolean(false);
        this.A = new ObservableBoolean(false);
        this.B = new ObservableBoolean(false);
        this.H = new ObservableBoolean(true);
        this.I = new ObservableBoolean(false);
        this.L = new ObservableBoolean(true);
        this.M = new ObservableBoolean(false);
        this.P = new ObservableBoolean(false);
        this.Q = new ObservableField<>();
        this.X = new ObservableBoolean(false);
        this.Y = new ObservableBoolean(false);
        this.Z = new ObservableBoolean(false);
        this.f59148p0 = new ObservableField<>();
        this.f59132b1 = new ObservableField<>();
        this.f59140i1 = new ObservableBoolean(true);
        this.f59149p1 = new ObservableField<>();
        this.f59159v1 = new ObservableBoolean(false);
        this.f59164x1 = new ObservableBoolean(false);
        this.f59167y1 = new ObservableField<>();
        this.M1 = new ObservableField<>();
        this.V1 = new ObservableField<>();
        this.f59133b2 = new ObservableField<>();
        this.f59141i2 = new ObservableField<>();
        this.f59150p2 = new ObservableField<>();
        this.f59160v2 = new ObservableField<>();
        this.f59165x2 = new ObservableField<>();
        this.f59168y2 = new ObservableBoolean(false);
        this.V2 = new ObservableBoolean(false);
        this.f59151p3 = new ObservableBoolean(false);
        this.f59161v3 = new ObservableBoolean(false);
        this.f59143m4 = false;
        this.f59144n4 = false;
        this.f59146o4 = new a();
        this.f59152p4 = new vy.a();
        this.f59154q4 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(CameraComponent cameraComponent) {
        this.P.set(cameraComponent.hasComponent(ComponentType.TARGET_TRACK));
        this.Y.set(cameraComponent.isSupportMsgPush());
        this.f59166y.set(cameraComponent.isSupportPersonEnhanced());
        this.f59139i.set(cameraComponent.isSupportPetDetection());
        this.f59142k.set(cameraComponent.isSupportMeowDetection());
        this.f59145o.set(cameraComponent.isSupportBarkDetection());
        this.f59147p.set(cameraComponent.isSupportGlassDetection());
        this.f59155r.set(cameraComponent.isSupportVehicleDetection());
        this.f59153q.set(cameraComponent.isSupportAlarmDetection());
        this.f59157s.set(cameraComponent.isSupportExpressDetection());
        this.f59158v.set(cameraComponent.isSupportHprDetection());
        this.f59162w.set(cameraComponent.isSupportPackageDetection());
        this.f59163x.set(cameraComponent.isSupportBabyCry());
        ObservableBoolean observableBoolean = this.f59138g;
        ComponentType componentType = ComponentType.PERSON_DETECTION;
        observableBoolean.set(cameraComponent.hasComponent(componentType) || cameraComponent.isSupportPersonEnhanced());
        this.f59169z.set(cameraComponent.isSupportTamperDetection());
        this.A.set(cameraComponent.isSupportIntrusionDetection());
        this.B.set(cameraComponent.isSupportLineCrossingDetection());
        this.f59143m4 = cameraComponent.hasComponent(componentType);
        this.f59144n4 = cameraComponent.isSupportPersonEnhanced();
        this.H.set(cameraComponent.isSupportCameraAlarm());
        this.I.set(cameraComponent.isSupportBatCamAlarm());
        if (this.I.get()) {
            this.L.set(cameraComponent.isSupportWhitelampStatusV3());
        }
        if (this.H.get() || this.I.get()) {
            this.f59148p0.set(getApplication().getString(R.string.setting_detection_and_alerts));
        } else {
            this.f59148p0.set(getApplication().getString(R.string.setting_detection));
        }
        this.f59140i1.set(y(cameraComponent, AIDetectionFunctionListAdapter.s()));
    }

    private void C() {
        vy.a aVar = this.f59152p4;
        aVar.f91842a = true;
        aVar.f91843b = this.Y.get();
        vy.a aVar2 = this.f59152p4;
        if (aVar2.f91843b) {
            aVar2.f91844c = Boolean.valueOf(this.f59136e.W());
        } else {
            aVar2.f91844c = Boolean.valueOf(this.f59136e.R());
        }
        this.f59152p4.f91845d = Boolean.valueOf(this.f59136e.S());
        this.f59152p4.f91846e = Boolean.valueOf(this.f59136e.y());
        this.f59152p4.f91847f = Boolean.valueOf(this.f59136e.s());
        this.f59152p4.f91848g = Boolean.valueOf(this.f59136e.J());
        this.f59152p4.f91849h = Boolean.valueOf(this.f59136e.e0());
        this.f59152p4.f91850i = Boolean.valueOf(this.f59136e.F());
        this.f59152p4.f91851j = Boolean.valueOf(this.f59136e.G());
        this.f59152p4.f91852k = Boolean.valueOf(this.f59136e.u());
        this.f59152p4.f91853l = Boolean.valueOf(this.f59136e.Y());
        this.f59152p4.f91854m = Boolean.valueOf(this.f59136e.h0());
        this.f59152p4.f91855n = Boolean.valueOf(this.f59136e.L());
        this.f59152p4.f91856o = Boolean.valueOf(this.f59136e.w());
        this.f59152p4.f91857p = Boolean.valueOf(this.f59136e.B());
        this.f59152p4.f91858q = Boolean.valueOf(this.f59136e.c());
        this.f59152p4.f91859r = Boolean.valueOf(this.f59136e.A());
        this.f59152p4.f91860s = Boolean.valueOf(this.f59136e.D());
        this.f59152p4.f91861t = Boolean.valueOf(this.f59136e.X());
    }

    private void E() {
        this.f59135d.c(((CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f59134c, CommonCameraRepository.class)).V1().N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.j1
            @Override // df0.g
            public final void accept(Object obj) {
                this.f59551a.B((CameraComponent) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.k1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59558a.G((Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(Throwable th2) throws Exception {
        qb0.a.f(this.f59130a, Log.getStackTraceString(th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(com.tplink.libtpmediaother.database.model.e eVar) {
        if (this.f59154q4) {
            this.f59154q4 = false;
            this.f59136e = eVar;
            C();
        }
        this.f59136e = eVar;
        this.X.set(eVar.N());
        ObservableField<String> observableField = this.f59132b1;
        Application application = getApplication();
        boolean zN = eVar.N();
        int i11 = R.string.setting_on;
        observableField.set(application.getString(zN ? R.string.setting_on : R.string.setting_off));
        this.W = Boolean.valueOf(eVar.F());
        this.M.set(eVar.g0());
        this.Q.set(getApplication().getString(eVar.g0() ? R.string.setting_on : R.string.setting_off));
        this.Z.set(eVar.W());
        this.f59167y1.set(getApplication().getString(eVar.f() ? R.string.setting_on : R.string.setting_off));
        this.M1.set(getApplication().getString(eVar.f() ? R.string.setting_on : R.string.setting_off));
        this.f59133b2.set(getApplication().getString(eVar.l0() ? R.string.setting_on : R.string.setting_off));
        this.f59150p2.set(getApplication().getString(eVar.k0() ? R.string.setting_on : R.string.setting_off));
        ObservableField<String> observableField2 = this.f59141i2;
        Application application2 = getApplication();
        if (!eVar.j0()) {
            i11 = R.string.setting_off;
        }
        observableField2.set(application2.getString(i11));
        P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(com.tplink.libtpmediaother.database.model.e eVar) {
        this.Z.set(true);
        eVar.g1(this.Z.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(com.tplink.libtpmediaother.database.model.e eVar) {
        eVar.g1(this.Z.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(boolean z11) {
        uo.e.f(this.f59134c, z11, true);
    }

    private void P() {
        this.f59149p1.set((this.f59136e.u() || (this.f59143m4 ? this.f59136e.G() : this.f59144n4 ? this.f59136e.F() : false) || (this.f59139i.get() ? this.f59136e.Y() : false) || (this.f59155r.get() ? this.f59136e.h0() : false) || (this.f59142k.get() ? this.f59136e.L() : false) || (this.f59145o.get() ? this.f59136e.w() : false) || (this.f59147p.get() ? this.f59136e.B() : false) || (this.f59153q.get() ? this.f59136e.c() : false) || (this.f59157s.get() ? this.f59136e.B() : false) || (this.f59158v.get() ? this.f59136e.D() : false) || (this.f59162w.get() ? this.f59136e.X() : false)) ? getApplication().getString(R.string.setting_on) : getApplication().getString(R.string.setting_off));
    }

    private void Q() {
        this.f59135d.c(com.tplink.iot.Utils.iot.m.z(this.f59134c, false, null).L0());
    }

    private void w() {
        this.Z.addOnPropertyChangedCallback(this.f59146o4);
    }

    private boolean y(CameraComponent cameraComponent, List<ComponentType> list) {
        if (cameraComponent.isSupportPersonDetection()) {
            if (yz.b.f(this.f59134c) || com.tplink.iot.Utils.iot.m.g(ComponentType.PERSON_DETECTION, this.f59134c)) {
                return true;
            }
        } else if (cameraComponent.isSupportPersonEnhanced() && (yz.b.f(this.f59134c) || com.tplink.iot.Utils.iot.m.g(ComponentType.DETECTION, this.f59134c))) {
            return true;
        }
        for (ComponentType componentType : list) {
            if (cameraComponent.hasComponent(componentType) && (yz.b.f(this.f59134c) || com.tplink.iot.Utils.iot.m.g(componentType, this.f59134c))) {
                return true;
            }
        }
        return false;
    }

    private void z() {
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(this.f59134c).getCameraDevice();
        CameraAvatarInfo cameraAvatarInfo = cameraDevice != null ? cameraDevice.getCameraAvatarInfo() : null;
        this.V1.set((cameraAvatarInfo == null || TextUtils.isEmpty(cameraAvatarInfo.getAvatarName())) ? getApplication().getString(R.string.onBoarding_set_location_home) : com.tplink.iot.view.ipcamera.setting.i3.c(getApplication(), cameraAvatarInfo.getAvatarName(), cameraAvatarInfo.getAvatarDefault().booleanValue()));
    }

    public ze0.q<Boolean> A() {
        return com.tplink.iot.Utils.iot.m.w(this.f59134c) == null ? g80.c.b(this.f59134c).i0(new b()) : ze0.q.h0(Boolean.TRUE);
    }

    public void D(String str, boolean z11) {
        this.f59134c = str;
        this.f59137f = z11;
        this.f59168y2.set(yz.b.f(str));
        this.V2.set(com.tplink.iot.Utils.iot.m.g(ComponentType.DETECTION, str) || com.tplink.iot.Utils.iot.m.g(ComponentType.PERSON_DETECTION, str));
        this.f59151p3.set(com.tplink.iot.Utils.iot.m.g(ComponentType.BABY_CRYING_DETECTION, str));
        this.f59161v3.set(com.tplink.iot.Utils.iot.m.g(ComponentType.TARGET_TRACK, str));
        this.f59159v1.set(g80.d.j(str));
        this.f59156r4 = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, CameraSettingRepository.class);
        E();
        z();
        Q();
        w();
    }

    public boolean F() {
        if (!this.f59159v1.get() || this.f59136e == null) {
            return false;
        }
        if (this.Y.get() ? this.f59136e.R() || this.f59136e.S() : this.Z.get()) {
            return false;
        }
        vy.a aVar = new vy.a();
        Boolean bool = Boolean.FALSE;
        aVar.f91844c = bool;
        aVar.f91845d = bool;
        aVar.f91846e = Boolean.valueOf(this.f59136e.y());
        aVar.f91847f = Boolean.valueOf(this.f59136e.s());
        aVar.f91848g = Boolean.valueOf(this.f59136e.J());
        aVar.f91849h = Boolean.valueOf(this.f59136e.e0());
        aVar.f91850i = Boolean.valueOf(this.f59136e.F());
        aVar.f91851j = Boolean.valueOf(this.f59136e.G());
        aVar.f91852k = Boolean.valueOf(this.f59136e.u());
        aVar.f91853l = Boolean.valueOf(this.f59136e.Y());
        aVar.f91854m = Boolean.valueOf(this.f59136e.h0());
        aVar.f91855n = Boolean.valueOf(this.f59136e.L());
        aVar.f91856o = Boolean.valueOf(this.f59136e.w());
        aVar.f91857p = Boolean.valueOf(this.f59136e.B());
        aVar.f91858q = Boolean.valueOf(this.f59136e.c());
        aVar.f91859r = Boolean.valueOf(this.f59136e.A());
        aVar.f91860s = Boolean.valueOf(this.f59136e.D());
        aVar.f91861t = Boolean.valueOf(this.f59136e.X());
        return this.f59152p4.d(aVar) && aVar.a();
    }

    public void L() {
        z70.o.s(this.f59134c, this.f59137f, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.play.h1
            @Override // h80.b
            public final void a(Object obj) {
                this.f59533a.H((com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    public void N() {
        if (this.Y.get()) {
            z70.o.H(this.f59134c, this.f59137f, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.play.l1
                @Override // h80.b
                public final void a(Object obj) {
                    ((com.tplink.libtpmediaother.database.model.e) obj).b1(true);
                }
            });
        } else if (this.f59159v1.get()) {
            z70.o.H(this.f59134c, this.f59137f, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.play.m1
                @Override // h80.b
                public final void a(Object obj) {
                    this.f59611a.J((com.tplink.libtpmediaother.database.model.e) obj);
                }
            });
        }
    }

    public void O() {
        z70.o.H(this.f59134c, this.f59137f, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.play.i1
            @Override // h80.b
            public final void a(Object obj) {
                this.f59542a.K((com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f59135d.dispose();
    }
}

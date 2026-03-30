package com.tplink.iot.viewmodel.ipcamera.play;

import android.app.Activity;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import androidx.databinding.Observable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import com.tplink.iot.Utils.x0;
import com.tplink.kasa_android.R;
import com.tplink.libmediaapi.common.apicallback.SimpleStreamDisplayCallback;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.FloodLightSettingRepository;
import com.tplink.libtapocameraapi.repo.LiveVideoRepository;
import com.tplink.libtapocameraapi.repo.NightVisionRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.common.CameraErrorCode;
import com.tplink.libtapocameranetwork.model.ACTION;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.FloodLightStatus;
import com.tplink.libtapocameranetwork.model.ManualFloodOpTimer;
import com.tplink.libtapocameranetwork.model.NightMode;
import com.tplink.libtapocameranetwork.net.CameraException;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpappcommonmedia.exception.MediaException;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class MultiLiveVideoViewModel extends AndroidViewModel implements LifecycleObserver {

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private static final String f59184o4 = "MultiLiveVideoViewModel";
    public ObservableBoolean A;
    private MediatorLiveData<NightMode> B;
    private io.reactivex.disposables.b H;
    private NightMode I;
    public final ObservableBoolean L;
    private io.reactivex.disposables.b M;
    private long M1;
    private NightVisionRepository P;
    public final ObservableBoolean Q;
    private long V1;
    private Observer<Boolean> V2;
    public final ObservableBoolean W;
    public final ObservableBoolean X;
    public final ObservableBoolean Y;
    public final MutableLiveData<Boolean> Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f59185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f59186b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public final ObservableBoolean f59187b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public final ObservableBoolean f59188b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private String f59189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f59190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MutableLiveData<Integer> f59191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<String> f59192f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f59193g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59194i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private BitStreamType f59195i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f59196i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final MediatorLiveData<Boolean> f59197k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private FloodLightSettingRepository f59198m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private SimpleStreamDisplayCallback f59199n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f59200o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f59201p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final MutableLiveData<String> f59202p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private Map<String, Integer> f59203p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public MutableLiveData<p20.a<Bitmap>> f59204p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private VideoPlayViewModel f59205p3;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ObservableBoolean f59206q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ObservableBoolean f59207r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private io.reactivex.disposables.b f59208s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f59209v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private boolean f59210v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f59211v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private LiveVideoRepository f59212v3;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private MutableLiveData<Boolean> f59213w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ObservableBoolean f59214x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public final ObservableBoolean f59215x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private io.reactivex.disposables.a f59216x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ObservableBoolean f59217y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public final ObservableField<String> f59218y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private io.reactivex.disposables.b f59219y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ObservableBoolean f59220z;

    class b extends Observable.OnPropertyChangedCallback {
        b() {
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable observable, int i11) {
            if (MultiLiveVideoViewModel.this.f59207r.get()) {
                return;
            }
            MultiLiveVideoViewModel.this.S0(false);
        }
    }

    class c extends Observable.OnPropertyChangedCallback {
        c() {
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable observable, int i11) {
            MultiLiveVideoViewModel.this.d0(((ObservableBoolean) observable).get());
        }
    }

    public MultiLiveVideoViewModel(@NonNull Application application) {
        super(application);
        this.f59185a = "multi_live_debut";
        this.f59186b = false;
        this.f59190d = 1;
        this.f59191e = new MutableLiveData<>();
        this.f59192f = new ArrayList<>(32);
        this.f59193g = new ObservableBoolean(false);
        this.f59194i = new MutableLiveData<>();
        this.f59197k = new MediatorLiveData<>();
        this.f59200o = 0;
        this.f59201p = 0;
        this.f59206q = new ObservableBoolean(false);
        this.f59207r = new ObservableBoolean(false);
        this.f59214x = new ObservableBoolean(true);
        this.f59217y = new ObservableBoolean(false);
        this.f59220z = new ObservableBoolean(false);
        this.A = new ObservableBoolean(false);
        this.B = new MediatorLiveData<>();
        this.I = NightMode.AUTO;
        this.L = new ObservableBoolean(false);
        this.Q = new ObservableBoolean(false);
        this.W = new ObservableBoolean(false);
        this.X = new ObservableBoolean(false);
        this.Y = new ObservableBoolean(false);
        this.Z = new MutableLiveData<>();
        this.f59202p0 = new MutableLiveData<>();
        this.f59187b1 = new ObservableBoolean(false);
        this.f59195i1 = BitStreamType.MINOR_VGA;
        this.f59203p1 = new HashMap();
        this.f59210v1 = r10.d.H0().c("VideoQualityTip", false);
        this.f59215x1 = new ObservableBoolean(false);
        this.f59218y1 = new ObservableField<>();
        this.M1 = 0L;
        this.V1 = 0L;
        this.f59188b2 = new ObservableBoolean(true);
        this.f59196i2 = new MutableLiveData<>();
        this.f59204p2 = new MutableLiveData<>();
        this.f59211v2 = new MutableLiveData<>();
        this.f59216x2 = new io.reactivex.disposables.a();
        this.V2 = new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.play.w1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MultiLiveVideoViewModel.v0((Boolean) obj);
            }
        };
        this.f59199n4 = new a();
        this.f59209v = r10.d.H0().c("multi_live_debut", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A0(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.L.set(this.P.getWhitelampOn());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B0(NightMode nightMode, Boolean bool) throws Exception {
        D0(nightMode);
        this.f59196i2.setValue(new p20.a<>(Boolean.FALSE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C0(Throwable th2) throws Exception {
        this.f59196i2.setValue(new p20.a<>(Boolean.FALSE));
        U0(R.string.general_failed);
        qb0.a.f(f59184o4, Log.getStackTraceString(th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E0(Integer num) {
        if (num != null) {
            String str = num.intValue() == -1 ? null : this.f59192f.get(num.intValue());
            d1(str);
            if (str == null || this.f59201p == num.intValue()) {
                return;
            }
            this.f59200o = this.f59201p;
            this.f59201p = num.intValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F0(io.reactivex.disposables.b bVar) throws Exception {
        this.f59196i2.setValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G0(ManualFloodOpTimer manualFloodOpTimer) throws Exception {
        this.f59196i2.setValue(new p20.a<>(Boolean.FALSE));
        this.Y.set(this.f59198m4.v2().getValue().intValue() == 1);
        if (manualFloodOpTimer.getTimer().intValue() == -1) {
            this.Z.postValue(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H0(Throwable th2) throws Exception {
        this.f59196i2.setValue(new p20.a<>(Boolean.FALSE));
        U0(R.string.general_failed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I0(io.reactivex.disposables.b bVar) throws Exception {
        this.f59196i2.setValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J0() throws Exception {
        this.Y.set(this.f59198m4.v2().getValue().intValue() == 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K0(Throwable th2) throws Exception {
        U0(R.string.general_failed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L0() throws Exception {
        this.f59196i2.setValue(new p20.a<>(Boolean.FALSE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t M0(Activity activity, CameraComponent cameraComponent) throws Exception {
        if (cameraComponent.isSupportForceWhitelampStatus()) {
            return this.P.x1(!this.L.get());
        }
        if (!cameraComponent.isSupportWhitelampStatusV3()) {
            return ze0.q.h0(Boolean.FALSE);
        }
        if (com.tplink.iot.Utils.iot.m.S(this.f59189c) || cameraComponent.isBatCamera()) {
            return this.P.p1();
        }
        if (this.P.getWhitelampOn()) {
            if (w10.e.f(this.f59189c) && this.P.i1().getValue() != null && this.P.i1().getValue().getRestTime() != null && this.P.i1().getValue().getRestTime().intValue() == 0) {
                return com.tplink.iot.Utils.iot.d.h(activity, this.f59189c, false, this.P.getTemporaryTime());
            }
        } else if (w10.e.h(this.f59189c) && this.P.i1().getValue() != null && this.P.i1().getValue().getRestTime() != null && this.P.i1().getValue().getRestTime().intValue() == 0) {
            return com.tplink.iot.Utils.iot.d.h(activity, this.f59189c, true, this.P.getTemporaryTime());
        }
        return this.P.p1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N0(io.reactivex.disposables.b bVar) throws Exception {
        this.f59196i2.setValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O0(Boolean bool) throws Exception {
        this.f59196i2.setValue(new p20.a<>(Boolean.FALSE));
        if (bool.booleanValue()) {
            this.L.set(this.P.getWhitelampOn());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P0(Throwable th2) throws Exception {
        this.f59196i2.setValue(new p20.a<>(Boolean.FALSE));
        if ((th2 instanceof CameraException) && ((CameraException) th2).getErrorCode() == CameraErrorCode.ONE_SECOND_REPEAT_REQUEST.getRawCode()) {
            U0(R.string.camera_whitelamp_frequently);
        } else {
            U0(R.string.general_failed);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean Q0() {
        final h80.a aVar = new h80.a(Boolean.FALSE);
        z70.o.p(this.f59189c, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.play.e2
            @Override // h80.b
            public final void a(Object obj) {
                MultiLiveVideoViewModel.u0(aVar, (com.tplink.libtpmediaother.database.model.c) obj);
            }
        });
        return ((Boolean) aVar.f77100a).booleanValue();
    }

    private void R0() {
        String str = this.f59189c;
        if (str == null) {
            return;
        }
        LiveVideoRepository liveVideoRepository = (LiveVideoRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, LiveVideoRepository.class);
        this.f59212v3 = liveVideoRepository;
        MutableLiveData<NightMode> mutableLiveDataO = liveVideoRepository.O();
        this.B.removeSource(mutableLiveDataO);
        final MediatorLiveData<NightMode> mediatorLiveData = this.B;
        Objects.requireNonNull(mediatorLiveData);
        mediatorLiveData.addSource(mutableLiveDataO, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.play.d2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                mediatorLiveData.setValue((NightMode) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U0(@StringRes int i11) {
        this.f59205p3.a0(getApplication().getString(i11));
    }

    private void W0() {
        TPCameraDeviceContext tPCameraDeviceContextY0;
        io.reactivex.disposables.b bVar = this.H;
        if (bVar != null && !bVar.isDisposed()) {
            this.H.dispose();
        }
        String str = this.f59189c;
        if (str == null || (tPCameraDeviceContextY0 = TPIoTClientManager.Y0(str)) == null || tPCameraDeviceContextY0.getCameraDevice() == null) {
            return;
        }
        R0();
        io.reactivex.disposables.b bVarM0 = this.f59212v3.j0().o0(bf0.a.a()).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.t1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                MultiLiveVideoViewModel.x0((Boolean) obj);
            }
        });
        this.H = bVarM0;
        this.f59216x2.c(bVarM0);
        if (TextUtils.isEmpty(this.f59212v3.S())) {
            this.f59216x2.c(this.f59212v3.k0().G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.u1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59673a.y0((Boolean) obj);
                }
            }).L0());
        } else {
            this.f59202p0.setValue(this.f59212v3.S());
        }
    }

    private void a1(BitStreamType bitStreamType) {
        n40.a.e(this.f59189c, bitStreamType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(boolean z11) {
        if (this.f59205p3.f59439p4.get()) {
            this.f59207r.set(z11);
            io.reactivex.disposables.b bVar = this.f59208s;
            if (bVar != null && !bVar.isDisposed()) {
                this.f59208s.dispose();
            }
            if (z11) {
                i0();
            } else {
                this.A.set(false);
                this.f59187b1.set(false);
            }
        }
    }

    private void d1(String str) {
        if (g80.x.a(this.f59189c, str)) {
            return;
        }
        boolean z11 = false;
        if (str == null) {
            this.f59206q.set(false);
        }
        if (this.f59189c != null) {
            s1();
        }
        this.f59189c = str;
        this.f59205p3.f59431n4.set(str != null && LiveMediaAPI.isPlayingProperly(str));
        ObservableBoolean observableBoolean = this.f59205p3.f59433o4;
        if (str != null && LiveMediaAPI.isPlayingProperly(str)) {
            z11 = true;
        }
        observableBoolean.set(z11);
        Y0();
        this.f59205p3.f59444s.setValue(this.f59189c);
        o0();
        q0();
        W0();
        X0();
        if (com.tplink.iot.Utils.iot.m.K(this.f59189c)) {
            V0();
        }
    }

    private void f1(final NightMode nightMode) {
        this.f59196i2.setValue(new p20.a<>(Boolean.TRUE));
        this.f59216x2.c(this.f59212v3.o0(nightMode).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.z1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59712a.B0(nightMode, (Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.a2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59473a.C0((Throwable) obj);
            }
        }));
    }

    private void j1() {
        if (LiveMediaAPI.isPlayingProperly(this.f59189c)) {
            LiveMediaAPI.startRecord(this.f59189c);
            this.f59215x1.set(true);
            this.f59218y1.set(z70.p.a(0L));
        }
    }

    private void k1() {
        this.f59215x1.set(false);
        LiveMediaAPI.stopRecord(this.f59189c);
    }

    private void m1() {
        ObservableBoolean observableBoolean = this.f59215x1;
        String str = this.f59189c;
        observableBoolean.set(str != null && LiveMediaAPI.isRecording(str));
        if (this.f59215x1.get()) {
            return;
        }
        this.f59218y1.set("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p1, reason: merged with bridge method [inline-methods] */
    public void D0(NightMode nightMode) {
        this.I = nightMode;
        if (NightMode.DAY == nightMode) {
            this.f59214x.set(false);
            this.f59220z.set(true);
            this.f59217y.set(false);
        } else if (NightMode.NIGHT == nightMode) {
            this.f59214x.set(false);
            this.f59220z.set(false);
            this.f59217y.set(true);
        } else {
            this.f59214x.set(true);
            this.f59220z.set(false);
            this.f59217y.set(false);
        }
    }

    private void q0() {
        m1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q1(BitStreamType bitStreamType) {
        this.f59195i1 = bitStreamType;
        if (BitStreamType.MAIN_HD.equals(bitStreamType)) {
            this.Q.set(true);
            this.W.set(false);
        } else {
            this.W.set(true);
            this.Q.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s0(Boolean bool) throws Exception {
        qb0.a.d(f59184o4, "Trigger latent func timeout");
        this.f59207r.set(false);
        this.A.set(false);
        this.f59187b1.set(false);
        this.f59211v2.setValue(new p20.a<>(Boolean.TRUE));
    }

    private void s1() {
        if (this.f59189c != null) {
            qb0.a.d(f59184o4, "deviceIdMD5: " + this.f59189c + " unRegisterStreamDisplayCallback");
            LiveMediaAPI.removeSteamDisplayCommonCallback(this.f59189c, this.f59199n4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t0(BitStreamType bitStreamType) {
        qb0.a.d("SmartVideoQualitySupport", " first load bitstreamtype = " + bitStreamType.getResolution());
        this.f59195i1 = bitStreamType;
        if (BitStreamType.MAIN_HD.equals(bitStreamType)) {
            this.f59203p1.put(this.f59189c, 0);
            this.f59205p3.f59440q.postValue(new p20.a<>(Boolean.TRUE));
        }
        if (this.f59205p3.f59462y4.get() && n40.a.c(this.f59189c)) {
            this.f59195i1 = n40.a.b(this.f59189c);
        }
        q1(this.f59195i1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, java.lang.Boolean] */
    public static /* synthetic */ void u0(h80.a aVar, com.tplink.libtpmediaother.database.model.c cVar) {
        aVar.f77100a = Boolean.valueOf((cVar == null || cVar.d() == null) ? false : cVar.d().booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w0(FloodLightStatus floodLightStatus) throws Exception {
        this.Y.set(floodLightStatus.getStatus().intValue() == 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y0(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f59202p0.setValue(this.f59212v3.S());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t z0(CameraComponent cameraComponent) throws Exception {
        if (cameraComponent.isSupportForceWhitelampStatus()) {
            NightVisionRepository nightVisionRepository = (NightVisionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f59189c, NightVisionRepository.class);
            this.P = nightVisionRepository;
            return nightVisionRepository.x0();
        }
        if (!cameraComponent.isSupportWhitelampStatusV3()) {
            return ze0.q.h0(Boolean.FALSE);
        }
        NightVisionRepository nightVisionRepository2 = (NightVisionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f59189c, NightVisionRepository.class);
        this.P = nightVisionRepository2;
        return nightVisionRepository2.l1();
    }

    public void S0(boolean z11) {
        this.A.set(z11);
        this.f59187b1.set(false);
    }

    public void T0(boolean z11) {
        this.f59187b1.set(z11);
        this.A.set(false);
    }

    public void V0() {
        TPCameraDeviceContext tPCameraDeviceContextY0;
        String str = this.f59189c;
        if (str == null || (tPCameraDeviceContextY0 = TPIoTClientManager.Y0(str)) == null || tPCameraDeviceContextY0.getCameraDevice() == null) {
            return;
        }
        FloodLightSettingRepository floodLightSettingRepository = (FloodLightSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f59189c, FloodLightSettingRepository.class);
        this.f59198m4 = floodLightSettingRepository;
        floodLightSettingRepository.p2().G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.v1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59682a.w0((FloodLightStatus) obj);
            }
        }).L0();
    }

    public void X0() {
        TPCameraDeviceContext tPCameraDeviceContextY0;
        io.reactivex.disposables.b bVar = this.M;
        if (bVar != null && !bVar.isDisposed()) {
            this.M.dispose();
        }
        String str = this.f59189c;
        if (str == null || (tPCameraDeviceContextY0 = TPIoTClientManager.Y0(str)) == null || tPCameraDeviceContextY0.getCameraDevice() == null) {
            return;
        }
        this.M = ((CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f59189c, CommonCameraRepository.class)).V1().R0(jf0.a.c()).P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.play.n1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f59620a.z0((CameraComponent) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.y1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59703a.A0((Boolean) obj);
            }
        }).o0(bf0.a.a()).L0();
    }

    public void Y0() {
        if (this.f59189c != null) {
            qb0.a.d(f59184o4, "deviceIdMD5: " + this.f59189c + " registerStreamDisplayCallback");
            LiveMediaAPI.addSteamDisplayCommonCallback(this.f59189c, this.f59199n4);
        }
    }

    public void Z0(MutableLiveData<Boolean> mutableLiveData) {
        this.f59197k.removeSource(mutableLiveData);
    }

    public void b0(MutableLiveData<Boolean> mutableLiveData) {
        this.f59197k.removeSource(mutableLiveData);
        MediatorLiveData<Boolean> mediatorLiveData = this.f59197k;
        MutableLiveData<Boolean> mutableLiveData2 = this.f59194i;
        Objects.requireNonNull(mutableLiveData2);
        mediatorLiveData.addSource(mutableLiveData, new x1(mutableLiveData2));
    }

    public void b1() {
        LiveMediaAPI.snapshot(this.f59189c);
    }

    public void c0() {
        d0(!this.f59207r.get());
    }

    public void c1(ArrayList<String> arrayList) {
        this.f59192f.clear();
        this.f59192f.addAll(arrayList);
    }

    public void e0(BitStreamType bitStreamType) {
        if (this.f59195i1.equals(bitStreamType) || this.f59189c == null) {
            return;
        }
        if (this.f59215x1.get()) {
            k1();
        }
        q1(bitStreamType);
    }

    void e1(MutableLiveData<Boolean> mutableLiveData) {
        this.f59213w = mutableLiveData;
    }

    public boolean f0() {
        if (!this.f59209v) {
            return false;
        }
        r10.d.H0().h("multi_live_debut", false);
        this.f59209v = false;
        return true;
    }

    public void g0() {
        this.A.set(false);
        this.f59187b1.set(false);
    }

    public void g1(VideoPlayViewModel videoPlayViewModel) {
        this.f59205p3 = videoPlayViewModel;
        d1(videoPlayViewModel.f59442r);
    }

    public void h0() {
        io.reactivex.disposables.b bVar;
        VideoPlayViewModel videoPlayViewModel = this.f59205p3;
        if (videoPlayViewModel == null || !videoPlayViewModel.f59439p4.get() || (bVar = this.f59208s) == null || bVar.isDisposed()) {
            return;
        }
        this.f59208s.dispose();
        qb0.a.d(f59184o4, "Disable latent func timer");
    }

    public void h1(NightMode nightMode) {
        if (nightMode.equals(this.I)) {
            return;
        }
        f1(nightMode);
    }

    public void i0() {
        VideoPlayViewModel videoPlayViewModel = this.f59205p3;
        if (videoPlayViewModel != null && videoPlayViewModel.f59439p4.get() && this.f59207r.get()) {
            io.reactivex.disposables.b bVar = this.f59208s;
            if (bVar == null || bVar.isDisposed()) {
                qb0.a.d(f59184o4, "Enable latent func timer");
                io.reactivex.disposables.b bVarM0 = ze0.q.h0(Boolean.FALSE).q(5L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a()).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.o1
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f59628a.s0((Boolean) obj);
                    }
                });
                this.f59208s = bVarM0;
                this.f59216x2.c(bVarM0);
            }
        }
    }

    public void i1(BitStreamType bitStreamType) {
        if (this.f59195i1.equals(bitStreamType) || this.f59189c == null) {
            return;
        }
        if (this.f59215x1.get()) {
            k1();
        }
        q1(bitStreamType);
        qb0.a.d("viewModel", "setupVideoQuality(),change device " + this.f59189c + " resolution to " + bitStreamType);
        LiveMediaAPI.changePreviewResolutions(this.f59189c, bitStreamType, null);
        a1(bitStreamType);
        this.f59203p1.put(this.f59189c, -1);
        this.f59205p3.G();
    }

    @Nullable
    public String j0() {
        return this.f59189c;
    }

    public int k0() {
        FloodLightSettingRepository floodLightSettingRepository = this.f59198m4;
        if (floodLightSettingRepository == null || floodLightSettingRepository.v2().getValue() == null) {
            return 0;
        }
        return this.f59198m4.v2().getValue().intValue();
    }

    public Rect l0(int i11, boolean z11) {
        Rect rect = new Rect(0, 0, 0, 0);
        int i12 = i11 & 3;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 == 3 && TextUtils.isEmpty(this.f59192f.get(i11))) {
                        if (TextUtils.isEmpty(this.f59192f.get(i11 - 1))) {
                            rect.left = 1;
                        }
                        if (TextUtils.isEmpty(this.f59192f.get(i11 - 2))) {
                            rect.top = 1;
                        }
                        if (z11 && i11 != 31) {
                            rect.right = 1;
                        }
                    }
                } else if (TextUtils.isEmpty(this.f59192f.get(i11))) {
                    if (TextUtils.isEmpty(this.f59192f.get(i11 - 2))) {
                        rect.left = 1;
                    }
                    if (TextUtils.isEmpty(this.f59192f.get(i11 + 1))) {
                        rect.bottom = 1;
                    }
                    if (z11 && i11 != 30) {
                        rect.right = 1;
                    }
                }
            } else if (TextUtils.isEmpty(this.f59192f.get(i11))) {
                if (TextUtils.isEmpty(this.f59192f.get(i11 - 1))) {
                    rect.top = 1;
                }
                if (TextUtils.isEmpty(this.f59192f.get(i11 + 2))) {
                    rect.right = 1;
                }
                if (z11 && i11 != 1) {
                    rect.left = 1;
                }
            }
        } else if (TextUtils.isEmpty(this.f59192f.get(i11))) {
            if (TextUtils.isEmpty(this.f59192f.get(i11 + 1))) {
                rect.right = 1;
            }
            if (TextUtils.isEmpty(this.f59192f.get(i11 + 2))) {
                rect.bottom = 1;
            }
            if (z11 && i11 != 0) {
                rect.left = 1;
            }
        }
        return rect;
    }

    public void l1(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getLifecycle().addObserver(this);
        this.B.observe(lifecycleOwner, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.play.b2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f59483a.D0((NightMode) obj);
            }
        });
        this.f59191e.observe(lifecycleOwner, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.play.c2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f59494a.E0((Integer) obj);
            }
        });
        this.f59207r.addOnPropertyChangedCallback(new b());
        this.f59197k.removeObserver(this.V2);
        this.f59197k.observe(lifecycleOwner, this.V2);
        this.f59205p3.f59439p4.addOnPropertyChangedCallback(new c());
    }

    public int m0(int i11) {
        int i12 = this.f59190d;
        return i12 == 1 ? i11 : (i11 / i12) * i12;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n0(android.graphics.Rect[] r8, int r9, int r10, int r11) {
        /*
            r7 = this;
            int r11 = r11 % 4
            com.tplink.libbaseui.base.core.AppContext r0 = com.tplink.libbaseui.base.core.AppContext.f64084c
            boolean r0 = n00.a.d(r0)
            r1 = 2
            r2 = 1
            r3 = 0
            r4 = 3
            if (r0 == 0) goto L31
            if (r11 == r2) goto L24
            if (r11 == r1) goto L15
            if (r11 == r4) goto L15
            goto L53
        L15:
            r5 = r8[r3]
            int r6 = r5.left
            int r6 = r6 + r9
            r5.left = r6
            int r6 = r5.right
            int r6 = r6 + r9
            r5.right = r6
            if (r11 == r4) goto L24
            goto L53
        L24:
            r11 = r8[r3]
            int r5 = r11.top
            int r5 = r5 - r10
            r11.top = r5
            int r5 = r11.bottom
            int r5 = r5 - r10
            r11.bottom = r5
            goto L53
        L31:
            if (r11 == r2) goto L47
            if (r11 == r1) goto L38
            if (r11 == r4) goto L38
            goto L53
        L38:
            r5 = r8[r3]
            int r6 = r5.left
            int r6 = r6 - r9
            r5.left = r6
            int r6 = r5.right
            int r6 = r6 - r9
            r5.right = r6
            if (r11 == r4) goto L47
            goto L53
        L47:
            r11 = r8[r3]
            int r5 = r11.top
            int r5 = r5 - r10
            r11.top = r5
            int r5 = r11.bottom
            int r5 = r5 - r10
            r11.bottom = r5
        L53:
            android.graphics.Rect r11 = new android.graphics.Rect
            r5 = r8[r3]
            r11.<init>(r5)
            r8[r2] = r11
            int r5 = r11.top
            int r5 = r5 + r10
            r11.top = r5
            int r5 = r11.bottom
            int r5 = r5 + r10
            r11.bottom = r5
            android.graphics.Rect r10 = new android.graphics.Rect
            r11 = r8[r3]
            r10.<init>(r11)
            r8[r1] = r10
            if (r0 == 0) goto L8f
            int r11 = r10.left
            int r11 = r11 - r9
            r10.left = r11
            int r11 = r10.right
            int r11 = r11 - r9
            r10.right = r11
            android.graphics.Rect r10 = new android.graphics.Rect
            r11 = r8[r2]
            r10.<init>(r11)
            r8[r4] = r10
            int r8 = r10.left
            int r8 = r8 - r9
            r10.left = r8
            int r8 = r10.right
            int r8 = r8 - r9
            r10.right = r8
            goto Lac
        L8f:
            int r11 = r10.left
            int r11 = r11 + r9
            r10.left = r11
            int r11 = r10.right
            int r11 = r11 + r9
            r10.right = r11
            android.graphics.Rect r10 = new android.graphics.Rect
            r11 = r8[r2]
            r10.<init>(r11)
            r8[r4] = r10
            int r8 = r10.left
            int r8 = r8 + r9
            r10.left = r8
            int r8 = r10.right
            int r8 = r8 + r9
            r10.right = r8
        Lac:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.viewmodel.ipcamera.play.MultiLiveVideoViewModel.n0(android.graphics.Rect[], int, int, int):void");
    }

    public void n1() {
        int iIntValue = ((Integer) g80.i.f(this.f59191e, 0)).intValue();
        int i11 = iIntValue & 3;
        if (i11 <= 0 || i11 >= 3) {
            return;
        }
        this.f59191e.setValue(Integer.valueOf((iIntValue + 3) - (i11 << 1)));
    }

    public void o0() {
        p0(false);
    }

    public void o1(ACTION action) {
        TPCameraDeviceContext tPCameraDeviceContextY0;
        String str = this.f59189c;
        if (str == null || (tPCameraDeviceContextY0 = TPIoTClientManager.Y0(str)) == null || tPCameraDeviceContextY0.getCameraDevice() == null) {
            return;
        }
        FloodLightSettingRepository floodLightSettingRepository = (FloodLightSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f59189c, FloodLightSettingRepository.class);
        this.f59198m4 = floodLightSettingRepository;
        if (action == ACTION.START) {
            floodLightSettingRepository.B2().H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.f2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59517a.F0((io.reactivex.disposables.b) obj);
                }
            }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.g2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59524a.G0((ManualFloodOpTimer) obj);
                }
            }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.h2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59534a.H0((Throwable) obj);
                }
            }).L0();
        } else {
            floodLightSettingRepository.y2().o(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.i2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59543a.I0((io.reactivex.disposables.b) obj);
                }
            }).l(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.play.j2
                @Override // df0.a
                public final void run() throws Exception {
                    this.f59552a.J0();
                }
            }).m(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.k2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59559a.K0((Throwable) obj);
                }
            }).k(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.play.l2
                @Override // df0.a
                public final void run() throws Exception {
                    this.f59605a.L0();
                }
            }).C();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onActivityStart() {
        Y0();
        if (this.f59186b) {
            W0();
            X0();
        }
        this.f59186b = true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onActivityStop() {
        io.reactivex.disposables.b bVar = this.H;
        if (bVar != null) {
            bVar.dispose();
        }
        io.reactivex.disposables.b bVar2 = this.M;
        if (bVar2 != null) {
            bVar2.dispose();
        }
        s1();
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f59216x2.e();
    }

    public void p0(boolean z11) {
        String str = this.f59189c;
        if (str == null) {
            return;
        }
        this.X.set(n40.a.c(str));
        n40.a.a(this.f59189c, new w70.a() { // from class: com.tplink.iot.viewmodel.ipcamera.play.m2
            @Override // w70.a
            public final void a(Object obj) {
                this.f59612a.t0((BitStreamType) obj);
            }
        });
    }

    public boolean r0() {
        return TextUtils.isEmpty(this.f59189c) || !LiveMediaAPI.isPlayingProperly(this.f59189c);
    }

    public void r1(final Activity activity) {
        TPCameraDeviceContext tPCameraDeviceContextY0;
        String str = this.f59189c;
        if (str == null || (tPCameraDeviceContextY0 = TPIoTClientManager.Y0(str)) == null || tPCameraDeviceContextY0.getCameraDevice() == null) {
            return;
        }
        CommonCameraRepository commonCameraRepository = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f59189c, CommonCameraRepository.class);
        this.P = (NightVisionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f59189c, NightVisionRepository.class);
        this.M = commonCameraRepository.V1().R0(bf0.a.a()).P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.play.p1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f59636a.M0(activity, (CameraComponent) obj);
            }
        }).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.q1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59643a.N0((io.reactivex.disposables.b) obj);
            }
        }).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.r1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59650a.O0((Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.s1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59657a.P0((Throwable) obj);
            }
        }).L0();
    }

    public void t1(ArrayList<String> arrayList, ArrayList<String> arrayList2, int i11) {
        Iterator<String> it = arrayList2.iterator();
        while (it.hasNext()) {
            int iIndexOf = this.f59192f.indexOf(it.next());
            if (iIndexOf >= 0) {
                this.f59192f.set(iIndexOf, null);
            }
        }
        for (String str : arrayList) {
            if (!this.f59192f.contains(str)) {
                while (!TextUtils.isEmpty(this.f59192f.get(i11))) {
                    i11++;
                    if (i11 >= 32) {
                        i11 = 0;
                    }
                }
                this.f59192f.set(i11, str);
                i11++;
                if (i11 >= 32) {
                    i11 = 0;
                }
            }
        }
    }

    public void u1() {
        if (this.f59215x1.get()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.M1 = jCurrentTimeMillis;
            if (jCurrentTimeMillis - this.V1 < 1500) {
                return;
            }
            k1();
            return;
        }
        if (!a80.d.y()) {
            U0(R.string.live_video_record_insufficient_space);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        this.V1 = jCurrentTimeMillis2;
        if (jCurrentTimeMillis2 - this.M1 < 1500) {
            return;
        }
        j1();
    }

    class a extends SimpleStreamDisplayCallback {
        a() {
        }

        private void f(boolean z11) {
            MultiLiveVideoViewModel.this.f59205p3.f59431n4.set(z11);
            if (z11) {
                return;
            }
            MultiLiveVideoViewModel.this.f59205p3.g0("VideoPlay.VideoControlPanelFragment");
            MultiLiveVideoViewModel.this.f59187b1.set(false);
            MultiLiveVideoViewModel.this.A.set(false);
            MultiLiveVideoViewModel.this.f59211v2.setValue(new p20.a<>(Boolean.TRUE));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g(Long l11) throws Exception {
            MultiLiveVideoViewModel.this.f59203p1.put(MultiLiveVideoViewModel.this.f59189c, 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h(BitStreamType bitStreamType) {
            MultiLiveVideoViewModel.this.q1(bitStreamType);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i(Bitmap bitmap) throws Exception {
            MultiLiveVideoViewModel.this.f59204p2.postValue(new p20.a<>(bitmap));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Boolean j(Bitmap bitmap) throws Exception {
            MultiLiveVideoViewModel.this.f59204p2.postValue(new p20.a<>(bitmap));
            return Boolean.TRUE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k(Long l11) throws Exception {
            LiveMediaAPI.muteVolume(MultiLiveVideoViewModel.this.f59189c, false);
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamDisplayCallback, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void changeVideoBitStreamType(String str, BitStreamType bitStreamType, boolean z11, int i11) {
            qb0.a.d(MultiLiveVideoViewModel.f59184o4, "changeVideoBitStreamType " + str + " bitStreamType " + bitStreamType + " result " + z11 + " errorCode " + i11);
            if (!z11 || !str.equals(MultiLiveVideoViewModel.this.f59189c)) {
                if (z11) {
                    return;
                }
                MultiLiveVideoViewModel.this.U0(R.string.general_failed);
                n40.a.a(str, new w70.a() { // from class: com.tplink.iot.viewmodel.ipcamera.play.p2
                    @Override // w70.a
                    public final void a(Object obj) {
                        this.f59638a.h((BitStreamType) obj);
                    }
                });
                return;
            }
            if (BitStreamType.MAIN_HD.equals(bitStreamType)) {
                MultiLiveVideoViewModel.this.f59203p1.put(MultiLiveVideoViewModel.this.f59189c, 0);
                MultiLiveVideoViewModel.this.f59205p3.f59440q.postValue(new p20.a<>(Boolean.TRUE));
            } else if (BitStreamType.MINOR_VGA.equals(bitStreamType)) {
                MultiLiveVideoViewModel.this.f59216x2.c(ze0.q.f1(5L, TimeUnit.SECONDS).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.o2
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f59629a.g((Long) obj);
                    }
                }).L0());
            }
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamDisplayCallback, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void framePerSecond(String str, int i11) {
            if (LiveMediaAPI.isPlayingProperly(MultiLiveVideoViewModel.this.f59189c)) {
                if (g80.i.j(MultiLiveVideoViewModel.this.f59213w)) {
                    qb0.a.d(MultiLiveVideoViewModel.f59184o4, "lens mask altering");
                    return;
                }
                if (i11 >= 5 || !str.equals(MultiLiveVideoViewModel.this.f59189c)) {
                    return;
                }
                Integer num = (Integer) MultiLiveVideoViewModel.this.f59203p1.get(MultiLiveVideoViewModel.this.f59189c);
                if (num == null) {
                    num = -1;
                }
                if (MultiLiveVideoViewModel.this.f59205p3.f59429k.get() && MultiLiveVideoViewModel.this.f59205p3.I(str)) {
                    return;
                }
                if (num.intValue() == 0) {
                    MultiLiveVideoViewModel.this.f59205p3.f59434p.postValue(new p20.a<>(com.tplink.iot.Utils.x0.d().a(MultiLiveVideoViewModel.this.getApplication(), R.string.live_video_network_unstable_suggest, MultiLiveVideoViewModel.this.getApplication().getString(R.string.onBoarding_change), "sans-serif-medium", true, ContextCompat.getColor(MultiLiveVideoViewModel.this.getApplication(), R.color.color_3742FA), ContextCompat.getColor(MultiLiveVideoViewModel.this.getApplication(), R.color.gradient_color_lighter_blue), new C0398a())));
                } else if (num.intValue() == 1 && LiveMediaAPI.isPlayingProperly(MultiLiveVideoViewModel.this.f59189c)) {
                    MultiLiveVideoViewModel.this.f59205p3.f59434p.postValue(new p20.a<>(new SpannableString(MultiLiveVideoViewModel.this.getApplication().getString(R.string.live_video_network_is_unstable))));
                    MultiLiveVideoViewModel.this.f59203p1.put(MultiLiveVideoViewModel.this.f59189c, 2);
                }
            }
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamDisplayCallback, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void hideLoadingView() {
            if (!MultiLiveVideoViewModel.this.f59210v1) {
                MultiLiveVideoViewModel.this.f59210v1 = true;
                r10.d.H0().h("VideoQualityTip", true);
                MultiLiveVideoViewModel.this.f59205p3.f59424f.postValue(new p20.a<>(MultiLiveVideoViewModel.this.getApplication().getString(R.string.live_video_change_resolutions_tips)));
            }
            f(true);
            MultiLiveVideoViewModel.this.f59205p3.f59433o4.set(true);
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamDisplayCallback, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void onSnapshotComplete(String str) {
            super.onSnapshotComplete(str);
            MultiLiveVideoViewModel.this.f59216x2.c(vo.d.c(MultiLiveVideoViewModel.this.getApplication(), str).o0(bf0.a.a()).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.q2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59644a.i((Bitmap) obj);
                }
            }));
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamDisplayCallback, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void playFatalException(Exception exc) {
            if (MultiLiveVideoViewModel.this.f59205p3.W != null) {
                MultiLiveVideoViewModel.this.f59194i.setValue(Boolean.FALSE);
            }
            f(false);
            MultiLiveVideoViewModel.this.f59205p3.f59433o4.set(false);
            if ((exc instanceof MediaException) && ((MediaException) exc).getErrorCode() == -52405 && MultiLiveVideoViewModel.this.f59189c != null) {
                String str = MultiLiveVideoViewModel.this.f59189c;
                BitStreamType bitStreamType = BitStreamType.MINOR_VGA;
                n40.a.e(str, bitStreamType);
                MultiLiveVideoViewModel.this.q1(bitStreamType);
            }
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamDisplayCallback, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void recordFailed(int i11) {
            MultiLiveVideoViewModel.this.f59215x1.set(false);
            MultiLiveVideoViewModel.this.f59218y1.set("");
            switch (i11) {
                case -3200004:
                case -3200003:
                    MultiLiveVideoViewModel.this.U0(R.string.live_video_record_insufficient_space_saved);
                    break;
                case -3200002:
                    MultiLiveVideoViewModel.this.U0(R.string.live_video_record_insufficient_space);
                    break;
                case -3200001:
                    MultiLiveVideoViewModel.this.U0(R.string.live_video_record_too_short);
                    break;
                default:
                    MultiLiveVideoViewModel.this.U0(R.string.record_error_video_damaged);
                    break;
            }
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamDisplayCallback, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void recordProgress(long j11) {
            MultiLiveVideoViewModel.this.f59218y1.set(z70.p.a(j11 / 1000));
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamDisplayCallback, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void recordStop() {
            MultiLiveVideoViewModel.this.f59215x1.set(false);
            MultiLiveVideoViewModel.this.f59218y1.set("");
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamDisplayCallback, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void recordSuccess(int i11, String str) {
            MultiLiveVideoViewModel.this.f59215x1.set(false);
            MultiLiveVideoViewModel.this.f59218y1.set("");
            MultiLiveVideoViewModel.this.f59216x2.c(vo.d.c(MultiLiveVideoViewModel.this.getApplication(), str).i0(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.play.n2
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f59621a.j((Bitmap) obj);
                }
            }).L0());
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamDisplayCallback, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void relayPreviewTimeLimit(int i11) {
            f(false);
            MultiLiveVideoViewModel.this.f59205p3.f59433o4.set(false);
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamDisplayCallback, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void retryResolutions(BitStreamType bitStreamType) {
            MultiLiveVideoViewModel.this.q1(bitStreamType);
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamDisplayCallback, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void showLoadingView() {
            MultiLiveVideoViewModel.this.f59205p3.f59431n4.set(false);
            MultiLiveVideoViewModel.this.f59205p3.f59433o4.set(false);
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamDisplayCallback, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void startHoldToTalk() {
            if (MultiLiveVideoViewModel.this.f59219y2 != null) {
                MultiLiveVideoViewModel.this.f59219y2.dispose();
            }
            LiveMediaAPI.muteVolume(MultiLiveVideoViewModel.this.f59189c, true);
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamDisplayCallback, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void stopHoldToTalk() {
            if (MultiLiveVideoViewModel.this.Q0()) {
                return;
            }
            if (MultiLiveVideoViewModel.this.f59219y2 != null) {
                MultiLiveVideoViewModel.this.f59219y2.dispose();
            }
            MultiLiveVideoViewModel.this.f59219y2 = ze0.q.f1(1L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a()).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.r2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59651a.k((Long) obj);
                }
            });
            MultiLiveVideoViewModel.this.f59216x2.c(MultiLiveVideoViewModel.this.f59219y2);
        }

        /* JADX INFO: renamed from: com.tplink.iot.viewmodel.ipcamera.play.MultiLiveVideoViewModel$a$a, reason: collision with other inner class name */
        class C0398a implements x0.f {
            C0398a() {
            }

            @Override // com.tplink.iot.Utils.x0.f
            public void a(View view) {
                MultiLiveVideoViewModel.this.i1(BitStreamType.MINOR_VGA);
            }

            @Override // com.tplink.iot.Utils.x0.f
            public void b(View view) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void v0(Boolean bool) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void x0(Boolean bool) throws Exception {
    }
}

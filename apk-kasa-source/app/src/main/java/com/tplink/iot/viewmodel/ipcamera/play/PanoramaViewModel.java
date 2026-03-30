package com.tplink.iot.viewmodel.ipcamera.play;

import android.app.Application;
import android.graphics.Bitmap;
import android.util.Log;
import android.util.Pair;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.tplink.iot.cloud.bean.thing.result.ThingPanoramaViewResult;
import com.tplink.kasa_android.R;
import com.tplink.libmediaapi.common.apicallback.StreamDisplayPanoramaCallback;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import com.tplink.libtapocameraapi.repo.PanoramaRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class PanoramaViewModel extends AndroidViewModel implements LifecycleObserver {
    private String A;
    private int B;
    private int H;
    private final r10.d I;
    private final StreamDisplayPanoramaCallback L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f59225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private io.reactivex.disposables.a f59226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PanoramaRepository f59227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f59228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ALCameraDevice f59229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private VideoPlayViewModel f59230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f59231g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f59232i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData<p20.a<String>> f59233k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final MutableLiveData<p20.a<n20.j>> f59234o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final MutableLiveData<p20.a<Pair<String, Integer>>> f59235p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ObservableInt f59236q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ObservableBoolean f59237r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ObservableField<String> f59238s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ObservableField<Animation> f59239v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ObservableBoolean f59240w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ObservableBoolean f59241x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ObservableBoolean f59242y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f59243z;

    class a implements StreamDisplayPanoramaCallback {
        a() {
        }

        @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayPanoramaCallback
        public void onPanoFailed(int i11, String str) {
            qb0.a.f("PanoramaViewModel", "onPanoFailed: " + Log.getStackTraceString(new Exception(str)));
            PanoramaViewModel.this.m0();
            PanoramaViewModel panoramaViewModel = PanoramaViewModel.this;
            panoramaViewModel.f59233k.postValue(new p20.a<>(panoramaViewModel.getApplication().getString(R.string.general_failed)));
            PanoramaViewModel.this.A0();
        }

        @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayPanoramaCallback
        public void onPanoProcess(int i11, int i12, int i13, float f11) {
            qb0.a.f("PanoramaViewModel", "process width " + i11 + " , height " + i12 + " , stride " + i13 + " , progress " + f11);
            PanoramaViewModel panoramaViewModel = PanoramaViewModel.this;
            ObservableField<String> observableField = panoramaViewModel.f59238s;
            Application application = panoramaViewModel.getApplication();
            StringBuilder sb2 = new StringBuilder();
            sb2.append((int) (f11 * 100.0f));
            sb2.append("%");
            observableField.set(application.getString(R.string.panorama_generating_image_tip, sb2.toString()));
        }

        @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayPanoramaCallback
        public void onPanoSuccess(String str, int i11, int i12, int i13, boolean z11) {
            qb0.a.f("PanoramaViewModel", "success: " + str + ", angle: " + i11);
            PanoramaViewModel.this.m0();
            if (z11) {
                a80.d.I(PanoramaViewModel.this.f59229e, String.valueOf(System.currentTimeMillis()), str, i11);
                PanoramaViewModel panoramaViewModel = PanoramaViewModel.this;
                panoramaViewModel.f59233k.postValue(new p20.a<>(panoramaViewModel.getApplication().getString(R.string.panorama_panorama_save_to_photo)));
                return;
            }
            PanoramaViewModel.this.f59234o.postValue(new p20.a<>(new n20.j(i11, str, i12, i13)));
            PanoramaViewModel.this.f59237r.set(true);
            a80.d.s(PanoramaViewModel.this.A);
            a80.d.r(new File(PanoramaViewModel.this.A).getParentFile());
            PanoramaViewModel.this.B0(str, i11, i12, i13);
            PanoramaViewModel.this.f59235p.postValue(new p20.a<>(new Pair(str, Integer.valueOf(i11))));
            PanoramaViewModel.this.E0().G(jf0.a.c()).u(bf0.a.a()).C();
        }
    }

    public PanoramaViewModel(@NonNull Application application) {
        super(application);
        this.f59225a = "PanoramaViewModel";
        this.f59226b = new io.reactivex.disposables.a();
        this.f59231g = new ObservableBoolean(false);
        this.f59232i = new ObservableBoolean(false);
        this.f59233k = new MutableLiveData<>();
        this.f59234o = new MutableLiveData<>();
        this.f59235p = new MutableLiveData<>();
        this.f59236q = new ObservableInt(360);
        this.f59237r = new ObservableBoolean(false);
        this.f59238s = new ObservableField<>();
        this.f59239v = new ObservableField<>();
        this.f59240w = new ObservableBoolean(false);
        this.f59241x = new ObservableBoolean(false);
        this.f59242y = new ObservableBoolean(false);
        this.I = r10.d.H0();
        this.L = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0() {
        this.f59226b.c(this.f59227c.j0().A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.play.d3
            @Override // df0.a
            public final void run() throws Exception {
                this.f59503a.j0();
            }
        }).L0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B0(String str, int i11, int i12, int i13) {
        this.f59243z = i11;
        this.A = str;
        this.B = i12;
        this.H = i13;
        this.I.i(S(), this.f59243z);
        this.I.k(U(), this.A);
        this.I.i(V(), this.B);
        this.I.i(T(), this.H);
    }

    private void D0() {
        if (this.f59228d != null) {
            qb0.a.d("PanoramaViewModel", "deviceIdMD5: " + this.f59228d + " unRegisterStreamDisplayCallback");
            LiveMediaAPI.removePanoramaCallback(this.f59228d, this.L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.a E0() {
        String str = this.A;
        if (str == null || !a80.d.g(str)) {
            return ze0.a.p(new Exception());
        }
        final String str2 = a80.d.h() + File.separator + "tmp_pano_" + System.currentTimeMillis() + ".jpg";
        return ze0.q.h0(1).T(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.play.b3
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f59484a.k0(str2, (Integer) obj);
            }
        }).k(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.play.c3
            @Override // df0.a
            public final void run() {
                a80.d.s(str2);
            }
        }).G(jf0.a.c());
    }

    private ze0.a N() {
        String str = this.A;
        return (str == null || !a80.d.g(str)) ? ze0.a.e() : this.f59227c.J().o(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.h3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59535a.W((io.reactivex.disposables.b) obj);
            }
        });
    }

    private void O() {
        this.f59227c.j0().E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.e3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                PanoramaViewModel.X((Throwable) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.play.f3
            @Override // df0.a
            public final void run() throws Exception {
                this.f59518a.Y();
            }
        }).L0();
    }

    private ze0.q<n20.j> P() {
        return this.f59227c.M().P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.play.x2
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f59697a.Z((ThingPanoramaViewResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(io.reactivex.disposables.b bVar) throws Exception {
        a80.d.s(this.A);
        a80.d.r(new File(this.A).getParentFile());
        p0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y() throws Exception {
        LiveMediaAPI.stopPanorama(this.f59228d);
        m0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t Z(final ThingPanoramaViewResult thingPanoramaViewResult) throws Exception {
        return vo.d.c(getApplication(), thingPanoramaViewResult.getUrl().replace("\\u003d", "=").replace("\\u0026", "&")).i0(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.play.y2
            @Override // df0.l
            public final Object apply(Object obj) {
                return PanoramaViewModel.a0(thingPanoramaViewResult, (Bitmap) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ n20.j a0(ThingPanoramaViewResult thingPanoramaViewResult, Bitmap bitmap) throws Exception {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(o40.a.b());
        String str = File.separator;
        sb2.append(str);
        sb2.append(System.currentTimeMillis());
        String string = sb2.toString();
        File file = new File(string);
        if (!file.exists()) {
            file.mkdir();
        }
        String str2 = string + str + "core_panorama_" + System.currentTimeMillis() + ".jpg";
        if (!bitmap.compress(Bitmap.CompressFormat.JPEG, 100, new FileOutputStream(str2))) {
            return new n20.j();
        }
        return new n20.j(thingPanoramaViewResult.getAngle(), str2, bitmap.getWidth(), bitmap.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0(Boolean bool) throws Exception {
        this.f59242y.set(x40.c.a(bool));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0(io.reactivex.disposables.b bVar) throws Exception {
        this.f59231g.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0(n20.j jVar) throws Exception {
        if (jVar.a() > 0) {
            this.f59237r.set(true);
            this.f59234o.postValue(new p20.a<>(jVar));
            B0(jVar.c(), jVar.a(), jVar.d(), jVar.b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e0() throws Exception {
        this.f59231g.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t f0(float f11, boolean z11, PanoramaRepository.a aVar) throws Exception {
        LiveMediaAPI.startPanorama(this.f59228d, aVar.f66112a, (int) f11, aVar.f66113b, aVar.f66114c, aVar.f66115d, z11);
        return y0(f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g0(Throwable th2) throws Exception {
        A0();
        qb0.a.f("PanoramaViewModel", "startPanoramaView error: " + th2);
        this.f59233k.postValue(new p20.a<>(getApplication().getString(R.string.general_failed)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h0(boolean z11, io.reactivex.disposables.b bVar) throws Exception {
        this.f59240w.set(z11);
        this.f59238s.set(getApplication().getString(R.string.panorama_calibrate_ptz));
        this.f59232i.set(true);
        VideoPlayViewModel videoPlayViewModel = this.f59230f;
        if (videoPlayViewModel != null) {
            videoPlayViewModel.f59435p0.set(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t i0(Boolean bool) throws Exception {
        return this.f59227c.i0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j0() throws Exception {
        LiveMediaAPI.stopPanorama(this.f59228d);
        m0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e k0(String str, Integer num) throws Exception {
        na0.a.u(this.A, 300, str);
        return a80.d.g(str) ? this.f59227c.k0(new File(str), this.f59243z) : ze0.a.p(new Exception());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0() {
        this.f59238s.set("");
        this.f59232i.set(false);
        this.f59240w.set(false);
        VideoPlayViewModel videoPlayViewModel = this.f59230f;
        if (videoPlayViewModel != null) {
            videoPlayViewModel.f59435p0.set(false);
        }
    }

    private void n0() {
        int i11;
        int i12;
        this.f59243z = this.I.d(S(), -1);
        this.A = this.I.f(U(), "");
        this.B = this.I.d(V(), -1);
        this.H = this.I.d(T(), -1);
        if (!a80.d.g(this.A) || (i11 = this.B) <= 0 || (i12 = this.H) <= 0) {
            this.f59237r.set(false);
            this.f59226b.c(P().R0(jf0.a.c()).o0(bf0.a.a()).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.t2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59665a.c0((io.reactivex.disposables.b) obj);
                }
            }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.u2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59674a.d0((n20.j) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.play.v2
                @Override // df0.a
                public final void run() throws Exception {
                    this.f59683a.e0();
                }
            }).L0());
        } else {
            this.f59234o.postValue(new p20.a<>(new n20.j(this.f59243z, this.A, i11, i12)));
            this.f59237r.set(true);
        }
    }

    private void o0() {
        if (this.f59228d != null) {
            qb0.a.d("PanoramaViewModel", "deviceIdMD5: " + this.f59228d + " registerStreamDisplayCallback");
            LiveMediaAPI.addPanoramaCallback(this.f59228d, this.L);
        }
    }

    private void p0() {
        this.I.i(S(), -1);
        this.I.k(U(), "");
        this.I.i(V(), -1);
        this.I.i(T(), -1);
        this.f59237r.set(false);
    }

    private void r0(String str) {
        PanoramaRepository panoramaRepository = str != null ? (PanoramaRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, PanoramaRepository.class) : null;
        this.f59227c = panoramaRepository;
        if (panoramaRepository != null) {
            panoramaRepository.e0();
        }
    }

    private void w0(final float f11, final boolean z11) {
        PanoramaRepository panoramaRepository;
        if (LiveMediaAPI.isPanoramaing(this.f59228d) || (panoramaRepository = this.f59227c) == null) {
            return;
        }
        this.f59226b.c(panoramaRepository.P(f11).P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.play.s2
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f59658a.f0(f11, z11, (PanoramaRepository.a) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.z2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59714a.g0((Throwable) obj);
            }
        }).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.a3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59474a.h0(z11, (io.reactivex.disposables.b) obj);
            }
        }).L0());
    }

    private ze0.q<Boolean> y0(float f11) {
        return this.f59227c.f0(f11).P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.play.g3
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f59525a.i0((Boolean) obj);
            }
        });
    }

    public void C0(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    public void F(int i11, int i12) {
        int i13 = this.f59243z;
        if (i13 <= 0 || i12 <= 0) {
            return;
        }
        G(i13, i11, i12);
    }

    public void G(int i11, int i12, int i13) {
        this.f59226b.c(this.f59227c.S(LiveMediaAPI.locatePosition(i11, i12, i13)).L0());
    }

    public ze0.q<Boolean> Q() {
        return this.f59227c.N().G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.w2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59688a.b0((Boolean) obj);
            }
        });
    }

    public String R() {
        return this.f59228d;
    }

    public String S() {
        return this.f59228d + SSLClient.COLON + "panorama_angle";
    }

    public String T() {
        return this.f59228d + SSLClient.COLON + "panorama_height";
    }

    public String U() {
        return this.f59228d + SSLClient.COLON + "panorama_image_path";
    }

    public String V() {
        return this.f59228d + SSLClient.COLON + "panorama_width";
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onActivityStart() {
        o0();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onActivityStop() {
        D0();
        this.f59230f.g0("VideoPlay.VideoControlPanelFragment");
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f59226b.e();
    }

    public void q0() {
        this.f59226b.c(N().G(jf0.a.c()).u(bf0.a.a()).C());
    }

    public void s0(String str, int i11) {
        if (!a80.d.g(str) || i11 <= 0) {
            return;
        }
        String str2 = a80.d.k() + File.separator + "Pano_" + new File(str).getName();
        try {
            a80.d.o(str, new File(str2));
            a80.d.I(this.f59229e, String.valueOf(System.currentTimeMillis()), str2, i11);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public void t0(String str) {
        this.f59228d = str;
        this.f59229e = TPIoTClientManager.Y0(str).getCameraDevice();
        this.f59239v.set(AnimationUtils.loadAnimation(getApplication(), R.anim.anim_common_roate));
        r0(str);
        n0();
        o0();
    }

    public void u0(VideoPlayViewModel videoPlayViewModel) {
        this.f59230f = videoPlayViewModel;
    }

    public void v0() {
        w0(this.f59236q.get(), false);
    }

    public void x0(boolean z11) {
        w0(this.f59236q.get(), z11);
    }

    public void z0() {
        if (this.f59232i.get()) {
            O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void X(Throwable th2) throws Exception {
    }
}

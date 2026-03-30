package com.tplink.iot.viewmodel.ipcamera.play;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import com.tplink.iot.view.ipcamera.play.CloudTerraceSensitivityDialogFragment;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.CloudTerraceMoveRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtapocameranetwork.model.CloudTerraceMoveInfo;
import com.tplink.libtapocameranetwork.net.CameraException;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;

/* JADX INFO: loaded from: classes5.dex */
public class CloudTerraceControlViewModel extends AndroidViewModel implements LifecycleObserver, CloudTerraceSensitivityDialogFragment.a {
    public final MutableLiveData<Boolean> A;
    public final MutableLiveData<p20.a<String>> B;
    private boolean H;
    private Handler I;
    private Runnable L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f59040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f59041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private r10.d f59042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f59043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f59044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f59045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f59046g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f59047i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f59048k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f59049o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int[] f59050p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f59051q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private io.reactivex.disposables.a f59052r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CloudTerraceMoveRepository f59053s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59054v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final MutableLiveData<Integer> f59055w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59056x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59057y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59058z;

    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 3) {
                qb0.a.d(CloudTerraceControlViewModel.this.f59040a, "Handler handle CLOUD_TERRACE_CLICK_MERGE_MSG");
                CloudTerraceControlViewModel.this.C0(-1, false);
            }
        }
    }

    public CloudTerraceControlViewModel(@NonNull Application application) {
        super(application);
        this.f59040a = CloudTerraceControlViewModel.class.getSimpleName();
        this.f59042c = r10.d.H0();
        this.f59044e = 5;
        this.f59045f = 10;
        this.f59046g = 15;
        this.f59047i = 0;
        this.f59048k = 50;
        this.f59049o = 100;
        this.f59050p = new int[4];
        this.f59051q = 0;
        this.f59052r = new io.reactivex.disposables.a();
        this.f59054v = new MutableLiveData<>();
        this.f59055w = new MutableLiveData<>();
        this.f59056x = new MutableLiveData<>();
        this.f59057y = new MutableLiveData<>();
        this.f59058z = new MutableLiveData<>();
        this.A = new MutableLiveData<>();
        this.B = new MutableLiveData<>();
        this.H = true;
        this.I = new a(Looper.getMainLooper());
        this.L = new Runnable() { // from class: com.tplink.iot.viewmodel.ipcamera.play.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f59499a.x0();
            }
        };
    }

    private void A0(String str) {
        String str2 = str + "_" + u10.a.g().e().getEmail() + "_cloud_terrace_sensitivity";
        this.f59043d = str2;
        int iD = this.f59042c.d(str2, 10);
        if (iD == 10) {
            this.f59055w.setValue(50);
        } else if (iD != 15) {
            this.f59055w.setValue(0);
        } else {
            this.f59055w.setValue(100);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C0(int i11, boolean z11) {
        if (Z() || c0()) {
            return;
        }
        if (z11) {
            int[] iArr = this.f59050p;
            iArr[i11] = iArr[i11] + 1;
            if (this.I.hasMessages(3)) {
                qb0.a.d(this.f59040a, "Already has CLOUD_TERRACE_CLICK_MERGE_MSG, record click and return.");
                return;
            } else {
                this.I.sendEmptyMessageDelayed(3, 500L);
                qb0.a.d(this.f59040a, "Send CLOUD_TERRACE_CLICK_MERGE_MSG after 500 MILLISECOND");
            }
        }
        if (!d0()) {
            qb0.a.d(this.f59040a, "Has unavailable move info()");
            return;
        }
        this.f59052r.c(this.f59053s.U(V()).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.j
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                CloudTerraceControlViewModel.t0((Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.k
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59556a.u0((Throwable) obj);
            }
        }));
        uo.f.o(this.f59041b);
    }

    private void H0() {
        if (g80.i.i(this.A)) {
            this.A.postValue(Boolean.TRUE);
        }
    }

    private void M(int i11) {
        this.f59051q = i11;
    }

    private void N() {
        z70.o.p(this.f59041b, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.play.a
            @Override // h80.b
            public final void a(Object obj) {
                this.f59470a.h0((com.tplink.libtpmediaother.database.model.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        if (g80.i.j(this.A)) {
            this.A.postValue(Boolean.FALSE);
        }
    }

    private int T() {
        ALCameraDevice cameraDevice;
        if (TextUtils.isEmpty(this.f59041b) || (cameraDevice = TPIoTClientManager.Y0(this.f59041b).getCameraDevice()) == null) {
            return 57000;
        }
        if (TextUtils.equals(cameraDevice.getDeviceModel(), DeviceModel.CAMERA_C225.value())) {
            return 24000;
        }
        return TextUtils.equals(cameraDevice.getDeviceModel(), DeviceModel.CAMERA_C500.value()) ? 25000 : 57000;
    }

    private String U(int i11) {
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? "0" : "90" : "180" : "270";
    }

    private CloudTerraceMoveInfo V() {
        int[] iArr = this.f59050p;
        int i11 = iArr[3] - iArr[1];
        iArr[3] = i11;
        int i12 = iArr[0] - iArr[2];
        iArr[0] = i12;
        int i13 = this.f59051q;
        iArr[3] = 0;
        iArr[2] = 0;
        iArr[1] = 0;
        iArr[0] = 0;
        CloudTerraceMoveInfo cloudTerraceMoveInfo = new CloudTerraceMoveInfo(String.valueOf(i12 * i13), String.valueOf(i11 * i13));
        qb0.a.d(this.f59040a, cloudTerraceMoveInfo.toString());
        return cloudTerraceMoveInfo;
    }

    private int W() {
        ALCameraDevice cameraDevice;
        if (TextUtils.isEmpty(this.f59041b) || (cameraDevice = TPIoTClientManager.Y0(this.f59041b).getCameraDevice()) == null) {
            return 25000;
        }
        if (TextUtils.equals(cameraDevice.getDeviceModel(), DeviceModel.CAMERA_C225.value())) {
            return 21000;
        }
        return TextUtils.equals(cameraDevice.getDeviceModel(), DeviceModel.CAMERA_C500.value()) ? 24000 : 25000;
    }

    private String X(@StringRes int i11) {
        return getApplication().getString(i11);
    }

    private int Y() {
        ALCameraDevice cameraDevice;
        if (TextUtils.isEmpty(this.f59041b) || (cameraDevice = TPIoTClientManager.Y0(this.f59041b).getCameraDevice()) == null) {
            return 11000;
        }
        if (TextUtils.equals(cameraDevice.getDeviceModel(), DeviceModel.CAMERA_C225.value())) {
            return 15000;
        }
        return TextUtils.equals(cameraDevice.getDeviceModel(), DeviceModel.CAMERA_C500.value()) ? 12000 : 11000;
    }

    private boolean Z() {
        if (!f0()) {
            return false;
        }
        this.B.postValue(new p20.a<>(X(R.string.cloud_terrace_correcting_hint)));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(Throwable th2) {
        b0(th2, Integer.valueOf(R.string.general_failed));
    }

    private void b0(Throwable th2, @StringRes Integer num) {
        qb0.a.f(this.f59040a, Log.getStackTraceString(th2));
        if (th2 instanceof CameraException) {
            switch (((CameraException) th2).getErrorCode()) {
                case -64305:
                case -64303:
                    this.B.postValue(new p20.a<>(X(R.string.cloud_terrace_motor_busy_hint_v2)));
                    break;
                case -64304:
                    this.B.postValue(new p20.a<>(X(R.string.video_live_ptz_ready_boundary)));
                    break;
            }
            return;
        }
        if (num != null) {
            this.B.postValue(new p20.a<>(X(num.intValue())));
        }
    }

    private boolean c0() {
        if (this.f59053s != null) {
            return false;
        }
        a0(new RuntimeException("cloudTerraceMoveRepository is null"));
        return true;
    }

    private boolean d0() {
        int[] iArr = this.f59050p;
        return ((iArr[3] - iArr[1]) + iArr[0]) - iArr[2] != 0;
    }

    private void e0(@NonNull TPCameraDeviceContext tPCameraDeviceContext) {
        this.f59053s = (CloudTerraceMoveRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, CloudTerraceMoveRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ void h0(com.tplink.libtpmediaother.database.model.c r11) {
        /*
            r10 = this;
            java.lang.Long r0 = r11.i()
            r1 = 0
            java.lang.Long r3 = java.lang.Long.valueOf(r1)
            java.lang.Object r0 = g80.x.b(r0, r3)
            java.lang.Long r0 = (java.lang.Long) r0
            long r4 = r0.longValue()
            java.lang.Long r0 = r11.g()
            java.lang.Object r0 = g80.x.b(r0, r3)
            java.lang.Long r0 = (java.lang.Long) r0
            long r6 = r0.longValue()
            java.lang.Long r11 = r11.h()
            java.lang.Object r11 = g80.x.b(r11, r3)
            java.lang.Long r11 = (java.lang.Long) r11
            long r8 = r11.longValue()
            int r11 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r0 = 1
            r3 = 2
            if (r11 <= 0) goto L39
            r11 = r0
            r4 = r6
            goto L3a
        L39:
            r11 = r3
        L3a:
            int r6 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r7 = 0
            if (r6 <= 0) goto L41
            r11 = r7
            goto L42
        L41:
            r8 = r4
        L42:
            long r4 = java.lang.System.currentTimeMillis()
            long r4 = r4 - r8
            if (r11 == 0) goto L59
            if (r11 == r0) goto L54
            if (r11 == r3) goto L4f
            r8 = r1
            goto L5f
        L4f:
            int r6 = r10.W()
            goto L5d
        L54:
            int r6 = r10.T()
            goto L5d
        L59:
            int r6 = r10.Y()
        L5d:
            long r8 = (long) r6
            long r8 = r8 - r4
        L5f:
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r1 <= 0) goto Lab
            if (r11 == r3) goto L7a
            boolean r1 = r10.H
            if (r1 == 0) goto L7a
            androidx.lifecycle.MutableLiveData<p20.a<java.lang.String>> r1 = r10.B
            p20.a r2 = new p20.a
            r4 = 2131953721(0x7f130839, float:1.954392E38)
            java.lang.String r4 = r10.X(r4)
            r2.<init>(r4)
            r1.postValue(r2)
        L7a:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r10.f59056x
            if (r11 != r3) goto L80
            r2 = r0
            goto L81
        L80:
            r2 = r7
        L81:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.postValue(r2)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r10.f59058z
            if (r11 != r0) goto L8e
            r2 = r0
            goto L8f
        L8e:
            r2 = r7
        L8f:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.postValue(r2)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r10.f59057y
            if (r11 != 0) goto L9b
            goto L9c
        L9b:
            r0 = r7
        L9c:
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r0)
            r1.postValue(r11)
            android.os.Handler r11 = r10.I
            java.lang.Runnable r0 = r10.L
            r11.postDelayed(r0, r8)
            goto Lb0
        Lab:
            java.lang.Runnable r11 = r10.L
            r11.run()
        Lb0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.viewmodel.ipcamera.play.CloudTerraceControlViewModel.h0(com.tplink.libtpmediaother.database.model.c):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i0(io.reactivex.disposables.b bVar) throws Exception {
        H0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j0(com.tplink.libtpmediaother.database.model.c cVar) {
        cVar.x(Long.valueOf(System.currentTimeMillis()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k0(Boolean bool) throws Exception {
        this.B.postValue(new p20.a<>(X(R.string.cloud_terrace_control_resetting)));
        this.f59056x.postValue(Boolean.TRUE);
        this.I.postDelayed(this.L, W());
        z70.o.F(this.f59041b, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.play.m
            @Override // h80.b
            public final void a(Object obj) {
                CloudTerraceControlViewModel.j0((com.tplink.libtpmediaother.database.model.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0(Throwable th2) throws Exception {
        b0(th2, Integer.valueOf(R.string.cloud_terrace_correct_fail));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(io.reactivex.disposables.b bVar) throws Exception {
        H0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n0(boolean z11, com.tplink.libtpmediaother.database.model.c cVar) {
        if (z11) {
            cVar.w(Long.valueOf(System.currentTimeMillis()));
        } else {
            cVar.v(Long.valueOf(System.currentTimeMillis()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0(final boolean z11, Boolean bool) throws Exception {
        this.B.postValue(new p20.a<>(X(R.string.cloud_terrace_control_cruising)));
        if (z11) {
            this.f59057y.postValue(Boolean.TRUE);
        } else {
            this.f59058z.postValue(Boolean.TRUE);
        }
        this.I.postDelayed(this.L, z11 ? Y() : T());
        z70.o.F(this.f59041b, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.play.f
            @Override // h80.b
            public final void a(Object obj) {
                CloudTerraceControlViewModel.n0(z11, (com.tplink.libtpmediaother.database.model.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0(boolean z11, io.reactivex.disposables.b bVar) throws Exception {
        if (z11) {
            H0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void q0(com.tplink.libtpmediaother.database.model.c cVar) {
        cVar.v(0L);
        cVar.w(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0(Runnable runnable, Boolean bool) throws Exception {
        z70.o.F(this.f59041b, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.play.e
            @Override // h80.b
            public final void a(Object obj) {
                CloudTerraceControlViewModel.q0((com.tplink.libtpmediaother.database.model.c) obj);
            }
        });
        this.L.run();
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s0(Runnable runnable, Throwable th2) throws Exception {
        if (runnable == null) {
            b0(th2, Integer.valueOf(R.string.cloud_terrace_cruise_stop_fail));
        } else {
            a0(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u0(Throwable th2) throws Exception {
        b0(th2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w0(Throwable th2) throws Exception {
        b0(th2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x0() {
        if (g80.i.j(this.f59056x)) {
            this.f59056x.postValue(Boolean.FALSE);
        }
        if (g80.i.j(this.f59058z)) {
            this.f59058z.postValue(Boolean.FALSE);
        }
        if (g80.i.j(this.f59057y)) {
            this.f59057y.postValue(Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y0(Integer num) {
        if (num == null) {
            return;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            if (this.f59042c.d(this.f59043d, 10) != 5) {
                this.f59042c.i(this.f59043d, 5);
            }
            M(5);
        } else if (iIntValue == 50) {
            if (this.f59042c.d(this.f59043d, 10) != 10) {
                this.f59042c.i(this.f59043d, 10);
            }
            M(10);
        } else {
            if (iIntValue != 100) {
                return;
            }
            if (this.f59042c.d(this.f59043d, 10) != 15) {
                this.f59042c.i(this.f59043d, 15);
            }
            M(15);
        }
    }

    public void B0(int i11) {
        C0(i11, true);
    }

    public void D0(int i11) {
        if (Z() || c0()) {
            return;
        }
        this.f59052r.c(this.f59053s.W(U(i11)).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.q
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                CloudTerraceControlViewModel.v0((Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.r
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59648a.w0((Throwable) obj);
            }
        }));
    }

    public void E0(String str) {
        if (g80.x.a(this.f59041b, str)) {
            return;
        }
        this.f59041b = str;
        this.f59053s = null;
        if (str != null) {
            e0(TPIoTClientManager.Y0(str));
            A0(str);
            N();
        }
    }

    public void F0(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getLifecycle().addObserver(this);
        this.f59055w.observe(lifecycleOwner, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.play.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f59655a.y0((Integer) obj);
            }
        });
    }

    public void G0(boolean z11) {
        this.H = z11;
    }

    public void I0() {
        if (g80.i.j(this.f59056x) || c0()) {
            return;
        }
        this.f59052r.c(this.f59053s.Y().N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.t
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                CloudTerraceControlViewModel.z0((Boolean) obj);
            }
        }, new p(this)));
    }

    public void P() {
        if (c0()) {
            return;
        }
        this.f59052r.c(this.f59053s.K().H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.g
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59522a.i0((io.reactivex.disposables.b) obj);
            }
        }).A(new n(this)).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.h
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59531a.k0((Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.i
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59540a.l0((Throwable) obj);
            }
        }));
    }

    public void Q(final boolean z11) {
        if (Z() || c0()) {
            return;
        }
        this.f59052r.c(this.f59053s.N(z11).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.l
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59603a.m0((io.reactivex.disposables.b) obj);
            }
        }).A(new n(this)).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.o
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59625a.o0(z11, (Boolean) obj);
            }
        }, new p(this)));
    }

    public void R() {
        S(true, null);
    }

    public void S(final boolean z11, final Runnable runnable) {
        if (Z() || c0()) {
            return;
        }
        if (g80.i.j(this.f59057y) || g80.i.j(this.f59058z)) {
            this.f59052r.c(this.f59053s.Q().o0(bf0.a.a()).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.u
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59670a.p0(z11, (io.reactivex.disposables.b) obj);
                }
            }).A(new n(this)).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.b
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59479a.r0(runnable, (Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.c
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59489a.s0(runnable, (Throwable) obj);
                }
            }));
        } else if (runnable != null) {
            runnable.run();
        }
    }

    public boolean f0() {
        return g80.i.j(this.f59056x);
    }

    @Override // com.tplink.iot.view.ipcamera.play.CloudTerraceSensitivityDialogFragment.a
    public int g() {
        if (this.f59055w.getValue() == null) {
            return 50;
        }
        return this.f59055w.getValue().intValue();
    }

    public boolean g0() {
        return g80.i.j(this.f59058z) || g80.i.j(this.f59057y);
    }

    @Override // com.tplink.iot.view.ipcamera.play.CloudTerraceSensitivityDialogFragment.a
    public void h(int i11) {
        this.f59055w.setValue(Integer.valueOf(i11));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onActivityDestroyed() {
        this.I.removeCallbacks(this.L);
        this.f59052r.e();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onActivityStarted() {
        N();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t0(Boolean bool) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void v0(Boolean bool) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void z0(Boolean bool) throws Exception {
    }
}

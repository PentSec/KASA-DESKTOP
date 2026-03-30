package com.tplink.iot.viewmodel.ipcamera.setting.patrolmode;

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
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libtapocameraapi.repo.PatrolModeRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.PatrolScheduleBean;
import com.tplink.libtapocameranetwork.model.Switch;
import com.tplink.libtpmediastatistics.SSLClient;
import df0.g;
import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import r10.d;

/* JADX INFO: loaded from: classes5.dex */
public class PatrolModeScheduleViewModel extends AndroidViewModel {
    private int A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f61324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PatrolModeRepository f61325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f61326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f61327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MutableLiveData<Boolean> f61328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public MutableLiveData<Boolean> f61329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableBoolean f61330g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObservableBoolean f61331i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableBoolean f61332k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ObservableBoolean f61333o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ObservableBoolean f61334p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ObservableBoolean f61335q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ObservableField<String> f61336r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ObservableField<String> f61337s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ObservableInt f61338v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ObservableField<String> f61339w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ObservableField<String> f61340x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final a f61341y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f61342z;

    public PatrolModeScheduleViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        d dVarH0 = d.H0();
        this.f61326c = dVarH0;
        Boolean bool = Boolean.FALSE;
        this.f61328e = new MutableLiveData<>(bool);
        this.f61329f = new MutableLiveData<>(bool);
        this.f61330g = new ObservableBoolean(false);
        this.f61331i = new ObservableBoolean(false);
        this.f61332k = new ObservableBoolean(false);
        this.f61333o = new ObservableBoolean(false);
        this.f61334p = new ObservableBoolean(false);
        this.f61335q = new ObservableBoolean(false);
        this.f61336r = new ObservableField<>();
        this.f61337s = new ObservableField<>();
        this.f61338v = new ObservableInt(BR.liveTagVisible);
        this.f61339w = new ObservableField<>();
        this.f61340x = new ObservableField<>();
        this.f61341y = new a();
        this.f61342z = 540;
        this.A = PointerIconCompat.TYPE_GRAB;
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f61324a = deviceIdMD5;
        this.f61325b = (PatrolModeRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, PatrolModeRepository.class);
        this.f61327d = dVarH0.U(deviceIdMD5);
        String strA = y.a(application.getApplicationContext(), 480);
        String strA2 = y.a(application.getApplicationContext(), 1200);
        this.f61336r.set(getApplication().getResources().getString(R.string.patrol_schedule_time, strA, strA2));
        this.f61337s.set(getApplication().getResources().getString(R.string.patrol_schedule_time, strA2, strA));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(b bVar) throws Exception {
        this.f61328e.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            o0();
        } else {
            this.f61329f.postValue(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(Throwable th2) throws Exception {
        this.f61329f.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T() throws Exception {
        this.f61328e.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(b bVar) throws Exception {
        this.f61328e.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            v0();
        } else {
            this.f61329f.postValue(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(Throwable th2) throws Exception {
        this.f61329f.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X() throws Exception {
        this.f61328e.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y(b bVar) throws Exception {
        this.f61328e.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            u0(this.f61327d);
        } else {
            this.f61329f.postValue(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a0(Throwable th2) throws Exception {
        this.f61329f.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0() throws Exception {
        this.f61328e.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0(Throwable th2) throws Exception {
        this.f61329f.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0() throws Exception {
        this.f61328e.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e0(b bVar) throws Exception {
        this.f61328e.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f0(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            x0();
        } else {
            this.f61329f.postValue(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g0(b bVar) throws Exception {
        this.f61328e.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h0(Throwable th2) throws Exception {
        this.f61329f.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i0(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            y0();
        } else {
            this.f61329f.postValue(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j0() throws Exception {
        this.f61328e.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k0(b bVar) throws Exception {
        this.f61328e.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0(Throwable th2) throws Exception {
        this.f61329f.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(int i11, int i12, int i13, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            String strA = y.a(getApplication(), i11);
            String strA2 = y.a(getApplication(), i12);
            this.f61339w.set(strA);
            this.f61340x.set(strA2);
            this.f61335q.set(i12 <= i11);
            this.f61338v.set(i13);
            this.f61342z = i11;
            this.A = i12;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n0() throws Exception {
        this.f61328e.postValue(Boolean.FALSE);
    }

    private String t0(int i11) {
        StringBuilder sb2;
        String str;
        int i12 = (i11 / 60) % 24;
        int i13 = i11 % 60;
        if (i12 < 10) {
            sb2 = new StringBuilder();
            sb2.append("0");
        } else {
            sb2 = new StringBuilder();
            sb2.append("");
        }
        sb2.append(i12);
        String string = sb2.toString();
        if (i13 < 10) {
            str = "0" + i13;
        } else {
            str = "" + i13;
        }
        return string + str;
    }

    private void u0(String str) {
        String[] strArrSplit = str.split(SSLClient.COMMA);
        int i11 = Integer.parseInt(strArrSplit[1]);
        String[] strArrSplit2 = strArrSplit[0].split("-");
        int i12 = (Integer.parseInt(strArrSplit2[0].substring(0, 2)) * 60) + Integer.parseInt(strArrSplit2[0].substring(2, 4));
        int i13 = (Integer.parseInt(strArrSplit2[1].substring(0, 2)) * 60) + Integer.parseInt(strArrSplit2[1].substring(2, 4));
        String strA = y.a(getApplication(), i12);
        String strA2 = y.a(getApplication(), i13);
        w0();
        this.f61339w.set(strA);
        this.f61340x.set(strA2);
        this.f61335q.set(i13 <= i12);
        this.f61338v.set(i11);
        this.f61342z = i12;
        this.A = i13;
    }

    private void v0() {
        this.f61331i.set(false);
        this.f61332k.set(false);
        this.f61333o.set(false);
        this.f61334p.set(false);
        this.f61330g.set(true);
    }

    private void w0() {
        this.f61330g.set(false);
        this.f61331i.set(false);
        this.f61332k.set(false);
        this.f61335q.set(false);
        this.f61333o.set(true);
        this.f61334p.set(true);
    }

    private void x0() {
        this.f61330g.set(false);
        this.f61332k.set(false);
        this.f61333o.set(false);
        this.f61334p.set(false);
        this.f61331i.set(true);
    }

    private void y0() {
        this.f61330g.set(false);
        this.f61331i.set(false);
        this.f61333o.set(false);
        this.f61334p.set(false);
        this.f61332k.set(true);
    }

    public int N() {
        return this.A;
    }

    public int O() {
        return this.f61342z;
    }

    public void P() {
        this.f61341y.c(this.f61325b.Q().H(new g() { // from class: wy.m
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92332a.Q((io.reactivex.disposables.b) obj);
            }
        }).G(new g() { // from class: wy.n
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92334a.R((Boolean) obj);
            }
        }).E(new g() { // from class: wy.o
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92336a.S((Throwable) obj);
            }
        }).A(new df0.a() { // from class: wy.p
            @Override // df0.a
            public final void run() throws Exception {
                this.f92338a.T();
            }
        }).L0());
    }

    public void o0() {
        PatrolScheduleBean patrolScheduleBeanS = this.f61325b.S();
        if (Switch.OFF.getValue().equals(patrolScheduleBeanS.getEnabled())) {
            v0();
            return;
        }
        String scheduleTime = patrolScheduleBeanS.getScheduleTime();
        if (TextUtils.equals(scheduleTime, "0800-2000,127")) {
            x0();
        } else if (TextUtils.equals(scheduleTime, "2000-0800,127")) {
            y0();
        } else if (scheduleTime != null) {
            u0(scheduleTime);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f61341y.dispose();
    }

    public void p0() {
        PatrolScheduleBean patrolScheduleBeanS = this.f61325b.S();
        patrolScheduleBeanS.setEnabled(Switch.OFF.getValue());
        patrolScheduleBeanS.setScheduleTime("0000-0000,127");
        this.f61325b.f0(patrolScheduleBeanS).H(new g() { // from class: wy.d
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92313a.U((io.reactivex.disposables.b) obj);
            }
        }).G(new g() { // from class: wy.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92315a.V((Boolean) obj);
            }
        }).E(new g() { // from class: wy.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92317a.W((Throwable) obj);
            }
        }).A(new df0.a() { // from class: wy.g
            @Override // df0.a
            public final void run() throws Exception {
                this.f92319a.X();
            }
        }).L0();
    }

    public void q0() {
        this.f61327d = this.f61326c.U(this.f61324a);
        PatrolScheduleBean patrolScheduleBeanS = this.f61325b.S();
        patrolScheduleBeanS.setScheduleTime(this.f61327d);
        patrolScheduleBeanS.setEnabled(Switch.ON.getValue());
        this.f61325b.f0(patrolScheduleBeanS).H(new g() { // from class: wy.h
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92321a.Y((io.reactivex.disposables.b) obj);
            }
        }).G(new g() { // from class: wy.i
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92323a.Z((Boolean) obj);
            }
        }).E(new g() { // from class: wy.j
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92325a.a0((Throwable) obj);
            }
        }).A(new df0.a() { // from class: wy.k
            @Override // df0.a
            public final void run() throws Exception {
                this.f92327a.b0();
            }
        }).L0();
    }

    public void r0() {
        PatrolScheduleBean patrolScheduleBeanS = this.f61325b.S();
        patrolScheduleBeanS.setScheduleTime("0800-2000,127");
        patrolScheduleBeanS.setEnabled(Switch.ON.getValue());
        this.f61325b.f0(patrolScheduleBeanS).H(new g() { // from class: wy.a
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92307a.e0((io.reactivex.disposables.b) obj);
            }
        }).G(new g() { // from class: wy.l
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92330a.f0((Boolean) obj);
            }
        }).E(new g() { // from class: wy.q
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92340a.c0((Throwable) obj);
            }
        }).A(new df0.a() { // from class: wy.r
            @Override // df0.a
            public final void run() throws Exception {
                this.f92343a.d0();
            }
        }).L0();
    }

    public void s0() {
        PatrolScheduleBean patrolScheduleBeanS = this.f61325b.S();
        patrolScheduleBeanS.setScheduleTime("2000-0800,127");
        patrolScheduleBeanS.setEnabled(Switch.ON.getValue());
        this.f61325b.f0(patrolScheduleBeanS).H(new g() { // from class: wy.w
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92356a.g0((io.reactivex.disposables.b) obj);
            }
        }).E(new g() { // from class: wy.x
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92358a.h0((Throwable) obj);
            }
        }).G(new g() { // from class: wy.b
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92309a.i0((Boolean) obj);
            }
        }).A(new df0.a() { // from class: wy.c
            @Override // df0.a
            public final void run() throws Exception {
                this.f92311a.j0();
            }
        }).L0();
    }

    public void z0(final int i11, final int i12, final int i13) {
        String str = t0(i11) + "-" + t0(i12) + SSLClient.COMMA + i13;
        PatrolScheduleBean patrolScheduleBeanS = this.f61325b.S();
        patrolScheduleBeanS.setScheduleTime(str);
        patrolScheduleBeanS.setEnabled(Switch.ON.getValue());
        if (str.equals("0800-2000,127")) {
            r0();
        } else if (str.equals("2000-0800,127")) {
            s0();
        } else {
            this.f61326c.B1(this.f61324a, str);
            this.f61325b.f0(patrolScheduleBeanS).H(new g() { // from class: wy.s
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f92345a.k0((io.reactivex.disposables.b) obj);
                }
            }).E(new g() { // from class: wy.t
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f92347a.l0((Throwable) obj);
                }
            }).G(new g() { // from class: wy.u
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f92349a.m0(i11, i12, i13, (Boolean) obj);
                }
            }).A(new df0.a() { // from class: wy.v
                @Override // df0.a
                public final void run() throws Exception {
                    this.f92354a.n0();
                }
            }).L0();
        }
    }
}

package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.AlarmSettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.business.model.AlertOption;
import com.tplink.libtapocameranetwork.model.AlarmSoundType;
import com.tplink.libtapocameranetwork.model.BitwiseWeekDay;
import com.tplink.libtapocameranetwork.model.BitwiseWeekDayUtils;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.CommonSchedule;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.Schedule;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class AlarmSettingViewModel extends AndroidViewModel {
    public ObservableField<String> A;
    public ObservableInt B;
    public ObservableBoolean H;
    public ObservableBoolean I;
    private AlertOption L;
    private AlarmSoundType M;
    private n20.b P;
    private io.reactivex.disposables.a Q;
    private AlarmSettingRepository W;
    private CommonCameraRepository X;
    private String Y;
    private int Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59746b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private TPCameraDeviceContext f59747b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MutableLiveData<CommonSchedule> f59748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableBoolean f59749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableBoolean f59750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObservableBoolean f59751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableBoolean f59752g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObservableBoolean f59753i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableBoolean f59754k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ObservableBoolean f59755o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ObservableBoolean f59756p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f59757p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ObservableField<String> f59758q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ObservableField<String> f59759r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ObservableField<String> f59760s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f59761v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f59762w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ObservableField<String> f59763x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ObservableField<String> f59764y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ObservableField<String> f59765z;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f59766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f59767b;

        static {
            int[] iArr = new int[AlarmSoundType.values().length];
            f59767b = iArr;
            try {
                iArr[AlarmSoundType.NOTICE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f59767b[AlarmSoundType.ALARM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[AlertOption.values().length];
            f59766a = iArr2;
            try {
                iArr2[AlertOption.SOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f59766a[AlertOption.LIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f59766a[AlertOption.BOTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public AlarmSettingViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        Boolean bool = Boolean.FALSE;
        this.f59745a = new MutableLiveData<>(bool);
        this.f59746b = new MutableLiveData<>(bool);
        this.f59748c = new MutableLiveData<>(CommonSchedule.ALWAYS);
        this.f59749d = new ObservableBoolean(false);
        this.f59750e = new ObservableBoolean(true);
        this.f59751f = new ObservableBoolean(true);
        this.f59752g = new ObservableBoolean(false);
        this.f59753i = new ObservableBoolean(false);
        this.f59754k = new ObservableBoolean(false);
        this.f59755o = new ObservableBoolean(false);
        this.f59756p = new ObservableBoolean(false);
        this.f59758q = new ObservableField<>();
        this.f59759r = new ObservableField<>();
        this.f59760s = new ObservableField<>();
        this.f59761v = 0;
        this.f59762w = 1439;
        this.f59763x = new ObservableField<>();
        this.f59764y = new ObservableField<>();
        this.f59765z = new ObservableField<>();
        this.A = new ObservableField<>();
        this.B = new ObservableInt(BR.liveTagVisible);
        this.H = new ObservableBoolean(false);
        this.I = new ObservableBoolean(false);
        this.Q = new io.reactivex.disposables.a();
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.Y = deviceIdMD5;
        this.f59747b1 = tPCameraDeviceContext;
        this.W = (AlarmSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, AlarmSettingRepository.class);
        if (this.f59747b1.getCameraDevice() != null) {
            this.f59751f.set(this.f59747b1.getCameraDevice().getCameraComponent().getComponent(ComponentType.ALERT) == 2);
            this.W.k1(this.f59751f.get());
        }
        this.X = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.Y, CommonCameraRepository.class);
    }

    private void I(ze0.q<Boolean> qVar) {
        this.Q.c(qVar.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.q
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61431a.R((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.r
            @Override // df0.a
            public final void run() throws Exception {
                this.f61451a.S();
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.s
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61471a.T((Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.t
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61494a.U((Throwable) obj);
            }
        }));
    }

    private String J(AlertOption alertOption) {
        int i11 = a.f59766a[alertOption.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? "" : getApplication().getString(R.string.alarm_type_sound_light) : getApplication().getString(R.string.alarm_type_light) : getApplication().getString(R.string.alarm_type_sound);
    }

    private String K(AlarmSoundType alarmSoundType) {
        if (alarmSoundType == null) {
            return getApplication().getString(R.string.common_custom);
        }
        int i11 = a.f59767b[alarmSoundType.ordinal()];
        return i11 != 1 ? i11 != 2 ? getApplication().getString(R.string.camera_alarm_sound_siren) : getApplication().getString(R.string.camera_alarm_sound_siren) : getApplication().getString(R.string.alarm_sound_notice);
    }

    private static AlertOption N(boolean z11, boolean z12) {
        return (z11 && z12) ? AlertOption.BOTH : z12 ? AlertOption.LIGHT : AlertOption.SOUND;
    }

    private CommonSchedule O(int i11, int i12, int i13, int i14, int i15) {
        return (i11 == 8 && i12 == 0 && i13 == 20 && i14 == 0 && i15 == 127) ? CommonSchedule.DAY : (i11 == 20 && i12 == 0 && i13 == 8 && i14 == 0 && i15 == 127) ? CommonSchedule.NIGHT : CommonSchedule.CUSTOM;
    }

    private int P(int i11, int i12) {
        return (i11 * 60) + i12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(io.reactivex.disposables.b bVar) throws Exception {
        this.f59745a.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S() throws Exception {
        this.f59745a.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(Boolean bool) throws Exception {
        k0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(Throwable th2) throws Exception {
        th2.printStackTrace();
        k0();
        this.f59746b.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(CameraComponent cameraComponent) throws Exception {
        this.f59751f.set(cameraComponent.isSupportCameraAlarmV2());
        this.f59756p.set(cameraComponent.isSupportFloodLight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t W(CameraComponent cameraComponent) throws Exception {
        return this.W.d1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X(n20.c cVar) throws Exception {
        m0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y(Throwable th2) throws Exception {
        m0();
        th2.printStackTrace();
        this.f59746b.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(io.reactivex.disposables.b bVar) throws Exception {
        this.f59745a.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a0() throws Exception {
        this.f59745a.postValue(Boolean.FALSE);
        this.f59753i.set(this.W.J());
        this.f59752g.set(this.W.I());
        this.f59754k.set(this.W.G());
        this.f59755o.set(this.W.H());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0(n20.c cVar) throws Exception {
        k0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0(Throwable th2) throws Exception {
        k0();
        th2.printStackTrace();
        this.f59746b.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0(CameraComponent cameraComponent) throws Exception {
        this.f59751f.set(cameraComponent.isSupportCameraAlarmV2());
        this.f59756p.set(cameraComponent.isSupportFloodLight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t e0(CameraComponent cameraComponent) throws Exception {
        return this.W.d1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f0(io.reactivex.disposables.b bVar) throws Exception {
        this.f59745a.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g0() throws Exception {
        this.f59745a.postValue(Boolean.FALSE);
        this.f59753i.set(this.W.J());
        this.f59752g.set(this.W.I());
        this.f59754k.set(this.W.G());
        this.f59755o.set(this.W.H());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h0(com.tplink.libtpmediaother.database.model.e eVar) {
        this.f59749d.set(eVar.f());
        if (eVar.c0()) {
            this.f59748c.postValue(O(eVar.o(), eVar.p(), eVar.g(), eVar.h(), eVar.b()));
        } else {
            this.f59748c.postValue(CommonSchedule.ALWAYS);
        }
        this.L = N(eVar.l(), eVar.i());
        this.M = AlarmSoundType.fromString(eVar.m());
        this.f59758q.set(J(this.L));
        this.I.set(this.L != AlertOption.LIGHT);
        if (eVar.e() == -1) {
            this.f59760s.set(this.W.E().b() + SSLClient.WHITE_SPACE + getApplication().getString(R.string.plug_time_unit_sec));
        } else {
            this.f59760s.set(eVar.e() + SSLClient.WHITE_SPACE + getApplication().getString(R.string.plug_time_unit_sec));
        }
        this.f59759r.set(K(this.M));
        int iO = eVar.o();
        int iP = eVar.p();
        int iG = eVar.g();
        int iH = eVar.h();
        this.H.set((iO * 60) + iP >= (iG * 60) + iH);
        this.B.set(eVar.b());
        n20.b bVar = new n20.b(iO, iP, iG, iH, BitwiseWeekDayUtils.daysFromRawSet(eVar.b()));
        this.P = bVar;
        v0(bVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i0(boolean z11, Schedule schedule, com.tplink.libtpmediaother.database.model.e eVar) {
        eVar.m1(z11);
        eVar.z0(schedule.getStartHour());
        eVar.A0(schedule.getStartMinute());
        eVar.r0(schedule.getEndHour());
        eVar.s0(schedule.getEndMinute());
        eVar.m0(schedule.getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j0(boolean z11, com.tplink.libtpmediaother.database.model.e eVar) {
        eVar.q0(z11);
        this.f59749d.set(z11);
    }

    private void k0() {
        l0(true);
    }

    private void l0(boolean z11) {
        n20.c cVarE = this.W.E();
        this.f59749d.set(cVarE.g());
        this.f59750e.set((cVarE.j() && cVarE.g()) ? false : true);
        this.L = N(cVarE.j(), cVarE.h());
        this.M = cVarE.f();
        this.f59758q.set(J(this.L));
        this.I.set(this.L != AlertOption.LIGHT);
        this.f59759r.set(K(this.M));
        this.f59760s.set(cVarE.b() + SSLClient.WHITE_SPACE + getApplication().getString(R.string.plug_time_unit_sec));
        if (!cVarE.i()) {
            this.f59748c.postValue(CommonSchedule.ALWAYS);
            return;
        }
        if (cVarE.e() != null) {
            this.P = cVarE.e();
        } else {
            this.P = new n20.b(0, 0, 0, 0, BitwiseWeekDayUtils.daysFromRawSet(BR.liveTagVisible));
        }
        n20.b bVarE = cVarE.e();
        this.P = bVarE;
        if (z11 && bVarE != null) {
            Schedule scheduleB = bVarE.b();
            CommonSchedule commonScheduleO = O(scheduleB.getStartHour(), scheduleB.getStartMinute(), scheduleB.getEndHour(), scheduleB.getEndMinute(), scheduleB.getType());
            this.f59748c.postValue(commonScheduleO);
            if (commonScheduleO == CommonSchedule.CUSTOM) {
                r10.d.H0().z1(this.Y, xc0.b.g(this.P));
                v0(scheduleB);
                this.H.set(scheduleB.getIsCrossTwoDays());
                this.B.set(scheduleB.getType());
            }
        }
    }

    private void m0() {
        z70.o.s(this.Y, this.f59757p0, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.v
            @Override // h80.b
            public final void a(Object obj) {
                this.f61552a.h0((com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    private void t0(final boolean z11, final Schedule schedule) {
        z70.o.H(this.Y, this.f59757p0, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.w
            @Override // h80.b
            public final void a(Object obj) {
                AlarmSettingViewModel.i0(z11, schedule, (com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    private void v0(Schedule schedule) {
        this.f59761v = P(schedule.getStartHour(), schedule.getStartMinute());
        this.f59762w = P(schedule.getEndHour(), schedule.getEndMinute());
        this.f59763x.set(L(this.f59761v));
        this.f59764y.set(L(this.f59762w));
    }

    public String L(int i11) {
        return com.tplink.libbaseui.base.utils.y.a(getApplication().getApplicationContext(), i11);
    }

    public n20.b M() {
        return this.P;
    }

    public void Q(int i11) {
        this.Z = i11;
        this.f59757p0 = i11 == 1;
        this.f59763x.set(L(this.f59761v));
        this.f59764y.set(L(this.f59762w));
        this.f59765z.set(getApplication().getResources().getString(R.string.patrol_schedule_time, L(480), L(1200)));
        this.A.set(getApplication().getResources().getString(R.string.patrol_schedule_time, L(1200), L(480)));
        if (this.Z == 3) {
            this.Q.c(this.X.V1().G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.n
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61272a.V((CameraComponent) obj);
                }
            }).P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.z
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f61666a.W((CameraComponent) obj);
                }
            }).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.a0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60369a.Z((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.b0
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60718a.a0();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.c0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60861a.b0((n20.c) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.d0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60882a.c0((Throwable) obj);
                }
            }));
        } else {
            this.Q.c(this.X.V1().G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.e0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60953a.d0((CameraComponent) obj);
                }
            }).P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.f0
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f60971a.e0((CameraComponent) obj);
                }
            }).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.o
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61293a.f0((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.p
                @Override // df0.a
                public final void run() throws Exception {
                    this.f61314a.g0();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.x
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61632a.X((n20.c) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.y
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61651a.Y((Throwable) obj);
                }
            }));
        }
    }

    public void n0() {
        if (this.Z == 3) {
            l0(false);
        } else {
            m0();
        }
    }

    public void o0() {
        n20.b bVar = new n20.b(0, 0, 0, 0, BitwiseWeekDayUtils.daysFromRawSet(BR.liveTagVisible));
        if (this.Z == 3) {
            I(this.W.r0(false, bVar));
        } else {
            this.f59748c.postValue(CommonSchedule.ALWAYS);
            t0(false, bVar.b());
        }
        this.P = bVar;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.Q.dispose();
    }

    public void p0() {
        n20.b bVar = new n20.b(8, 0, 20, 0, BitwiseWeekDayUtils.daysFromRawSet(BR.liveTagVisible));
        if (this.Z == 3) {
            I(this.W.r0(true, bVar));
        } else {
            this.f59748c.postValue(CommonSchedule.DAY);
            t0(true, bVar.b());
        }
        this.P = bVar;
    }

    public void q0() {
        n20.b bVar = new n20.b(20, 0, 8, 0, BitwiseWeekDayUtils.daysFromRawSet(BR.liveTagVisible));
        if (this.Z == 3) {
            I(this.W.r0(true, bVar));
        } else {
            this.f59748c.postValue(CommonSchedule.NIGHT);
            t0(true, bVar.b());
        }
        this.P = bVar;
    }

    public void r0() {
        n20.b bVar = new n20.b(9, 0, 18, 0, BitwiseWeekDayUtils.daysFromRawSet(62));
        if (this.Z == 3) {
            String strR = r10.d.H0().R(this.Y);
            if (!TextUtils.isEmpty(strR)) {
                bVar = (n20.b) xc0.b.f(strR, n20.b.class);
            }
            if (bVar != null) {
                I(this.W.r0(true, bVar));
            }
        } else {
            Schedule scheduleB = bVar.b();
            String strC0 = this.f59757p0 ? r10.d.H0().c0(this.Y) : r10.d.H0().J(this.Y);
            if (!TextUtils.isEmpty(strC0)) {
                bVar = (n20.b) xc0.b.f(strC0, n20.b.class);
            }
            if (bVar != null) {
                scheduleB = bVar.b();
            }
            w0(true, (scheduleB.getStartHour() * 60) + scheduleB.getStartMinute(), (scheduleB.getEndHour() * 60) + scheduleB.getEndMinute(), BitwiseWeekDayUtils.daysFromRawSet(scheduleB.getType()));
            this.f59748c.postValue(CommonSchedule.CUSTOM);
            t0(true, scheduleB);
        }
        this.P = bVar;
    }

    public boolean[] s0(int i11) {
        List<BitwiseWeekDay> allDays = BitwiseWeekDayUtils.getAllDays();
        List<BitwiseWeekDay> listDaysFromRawSet = BitwiseWeekDayUtils.daysFromRawSet(i11);
        boolean[] zArr = new boolean[allDays.size()];
        for (int i12 = 0; i12 < allDays.size(); i12++) {
            zArr[i12] = listDaysFromRawSet.contains(allDays.get(i12));
        }
        return zArr;
    }

    public void u0(final boolean z11) {
        if (this.Z == 3) {
            I(this.W.z(z11));
        } else {
            z70.o.H(this.Y, this.f59757p0, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.u
                @Override // h80.b
                public final void a(Object obj) {
                    this.f61533a.j0(z11, (com.tplink.libtpmediaother.database.model.e) obj);
                }
            });
        }
        uo.e.a(this.Y, z11, this.Z != 3);
    }

    public void w0(boolean z11, int i11, int i12, @NonNull List<BitwiseWeekDay> list) {
        int i13 = (i11 / 60) % 24;
        int i14 = i11 % 60;
        int i15 = (i12 / 60) % 24;
        int i16 = i12 % 60;
        n20.b bVar = new n20.b(i13, i14, i15, i16, list);
        Schedule scheduleB = bVar.b();
        this.f59761v = P(scheduleB.getStartHour(), scheduleB.getStartMinute());
        this.f59762w = P(scheduleB.getEndHour(), scheduleB.getEndMinute());
        this.f59763x.set(L(this.f59761v));
        this.f59764y.set(L(this.f59762w));
        this.H.set(scheduleB.getIsCrossTwoDays());
        this.B.set(scheduleB.getType());
        if (this.Z == 3) {
            I(this.W.r0(z11, bVar));
            return;
        }
        if (O(i13, i14, i15, i16, BitwiseWeekDayUtils.daysToRawSet(list)) == CommonSchedule.CUSTOM) {
            if (this.f59757p0) {
                r10.d.H0().I1(this.Y, xc0.b.g(bVar));
            } else {
                r10.d.H0().q1(this.Y, xc0.b.g(bVar));
            }
        }
        t0(z11, scheduleB);
    }
}

package com.tplink.iot.viewmodel.ipcamera.setting;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.AlarmSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.AlarmSoundType;
import com.tplink.libtapocameranetwork.model.AlarmVolumeType;
import com.tplink.libtapocameranetwork.model.UsrDefAudioFile;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class AlarmSoundViewModel extends AndroidViewModel {
    public ObservableBoolean A;
    private io.reactivex.disposables.b B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MutableLiveData<String> f59770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MutableLiveData<String> f59771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AlarmSettingRepository f59772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f59773f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f59774g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private io.reactivex.disposables.a f59775i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableBoolean f59776k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ObservableBoolean f59777o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ObservableBoolean f59778p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ObservableBoolean f59779q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ObservableBoolean f59780r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ObservableInt f59781s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<UsrDefAudioFile> f59782v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public MutableLiveData<List<UsrDefAudioFile>> f59783w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ObservableBoolean f59784x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List<UsrDefAudioFile> f59785y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public MutableLiveData<List<UsrDefAudioFile>> f59786z;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f59787a;

        static {
            int[] iArr = new int[AlarmVolumeType.values().length];
            f59787a = iArr;
            try {
                iArr[AlarmVolumeType.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f59787a[AlarmVolumeType.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f59787a[AlarmVolumeType.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public AlarmSoundViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        Boolean bool = Boolean.FALSE;
        this.f59768a = new MutableLiveData<>(bool);
        this.f59769b = new MutableLiveData<>(bool);
        this.f59770c = new MutableLiveData<>();
        this.f59771d = new MutableLiveData<>();
        this.f59775i = new io.reactivex.disposables.a();
        this.f59776k = new ObservableBoolean(true);
        this.f59777o = new ObservableBoolean(false);
        this.f59778p = new ObservableBoolean(true);
        this.f59779q = new ObservableBoolean(false);
        this.f59780r = new ObservableBoolean(true);
        this.f59781s = new ObservableInt(50);
        this.f59782v = new ArrayList();
        this.f59783w = new MutableLiveData<>();
        this.f59784x = new ObservableBoolean(false);
        this.f59785y = new ArrayList();
        this.f59786z = new MutableLiveData<>();
        this.A = new ObservableBoolean(true);
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f59773f = deviceIdMD5;
        this.f59772e = (AlarmSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, AlarmSettingRepository.class);
        this.f59776k.set(tPCameraDeviceContext.getIoTDevice() != null && tPCameraDeviceContext.getIoTDevice().isOnline());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A0(com.tplink.libtpmediaother.database.model.e eVar) {
        eVar.y0(S().getRaw());
    }

    private void B0() {
        String raw = AlarmSoundType.ALARM.getRaw();
        String raw2 = AlarmVolumeType.NORMAL.getRaw();
        n20.c cVarE = this.f59772e.E();
        if (cVarE != null) {
            raw = cVarE.c();
            raw2 = cVarE.d();
        }
        this.f59770c.postValue(raw);
        if (raw2 != null) {
            M0(raw2);
        }
        F0();
    }

    private void C0() {
        z70.o.s(this.f59773f, this.f59774g == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.j0
            @Override // h80.b
            public final void a(Object obj) {
                this.f61186a.h0((com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
        if (this.f59772e.z0() && this.f59772e.C() == null) {
            this.f59772e.d1().H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.k0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61211a.d0((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.l0
                @Override // df0.a
                public final void run() throws Exception {
                    this.f61234a.e0();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.m0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61253a.f0((n20.c) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.n0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61273a.g0((Throwable) obj);
                }
            });
        } else {
            F0();
        }
    }

    @SuppressLint({"CheckResult"})
    private void D0(@Nullable final String str) {
        if (TextUtils.isEmpty(str)) {
            str = AlarmSoundType.ALARM.getRaw();
        }
        this.f59779q.set(false);
        if (this.f59772e.z0() && this.f59772e.C() == null) {
            this.f59772e.d1().H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.b1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60719a.i0((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.c1
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60862a.j0();
                }
            }).o0(bf0.a.a()).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.d1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60883a.k0(str, (n20.c) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.e1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60954a.l0((Throwable) obj);
                }
            });
        } else {
            F0();
            this.f59770c.postValue(str);
        }
    }

    private void F0() {
        this.f59782v.clear();
        this.f59782v.addAll(U());
        if (this.f59782v.size() > 1) {
            Collections.sort(this.f59782v, new Comparator() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.h0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return AlarmSoundViewModel.n0((UsrDefAudioFile) obj, (UsrDefAudioFile) obj2);
                }
            });
        }
        this.f59783w.postValue(this.f59782v);
        this.f59784x.set(!this.f59772e.F().isEmpty());
        this.f59785y.clear();
        this.f59785y.addAll(this.f59772e.F());
        if (this.f59785y.size() > 1) {
            Collections.sort(this.f59785y, new Comparator() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.i0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return AlarmSoundViewModel.o0((UsrDefAudioFile) obj, (UsrDefAudioFile) obj2);
                }
            });
        }
        this.f59777o.set(this.f59772e.J());
        if (this.f59774g == 4) {
            this.f59779q.set(false);
            this.f59778p.set(this.f59776k.get());
        } else {
            this.f59779q.set(this.f59772e.I());
        }
        this.f59786z.postValue(this.f59785y);
        this.A.set(true ^ X());
    }

    private void H0(final String str) {
        z70.o.H(this.f59773f, this.f59774g == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.u0
            @Override // h80.b
            public final void a(Object obj) {
                ((com.tplink.libtpmediaother.database.model.e) obj).x0(str);
            }
        });
    }

    private void M0(String str) {
        AlarmVolumeType alarmVolumeTypeFromString = AlarmVolumeType.fromString(str);
        if (alarmVolumeTypeFromString != null) {
            int i11 = a.f59787a[alarmVolumeTypeFromString.ordinal()];
            if (i11 == 1) {
                this.f59781s.set(0);
            } else if (i11 == 2) {
                this.f59781s.set(50);
            } else {
                if (i11 != 3) {
                    return;
                }
                this.f59781s.set(100);
            }
        }
    }

    private AlarmVolumeType S() {
        return this.f59781s.get() == 0 ? AlarmVolumeType.LOW : this.f59781s.get() == 50 ? AlarmVolumeType.NORMAL : this.f59781s.get() == 100 ? AlarmVolumeType.HIGH : AlarmVolumeType.NORMAL;
    }

    private UsrDefAudioFile T(String str) {
        return "Siren".equals(str) ? new UsrDefAudioFile("0", getApplication().getString(R.string.camera_alarm_sound_siren), 0, 1000) : "Tone".equals(str) ? new UsrDefAudioFile("1", getApplication().getString(R.string.alarm_sound_notice), 1, 1000) : "Dog".equals(str) ? new UsrDefAudioFile(ExifInterface.GPS_MEASUREMENT_2D, getApplication().getString(R.string.bat_cam_dog_bark), 2, 1000) : "Emergency".equals(str) ? new UsrDefAudioFile(ExifInterface.GPS_MEASUREMENT_3D, getApplication().getString(R.string.camera_alarm_type_emergency), 3, 1000) : "Red Alert".equals(str) ? new UsrDefAudioFile("4", getApplication().getString(R.string.camera_alarm_type_red_alert), 4, 1000) : new UsrDefAudioFile("0", getApplication().getString(R.string.camera_alarm_sound_siren), 0, 1000);
    }

    private List<UsrDefAudioFile> U() {
        List<String> listB = this.f59772e.B();
        if (listB.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new UsrDefAudioFile("0", getApplication().getString(R.string.camera_alarm_sound_siren), 0, 1000));
            arrayList.add(new UsrDefAudioFile("1", getApplication().getString(R.string.alarm_sound_notice), 1, 1000));
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<String> it = listB.iterator();
        while (it.hasNext()) {
            arrayList2.add(T(it.next()));
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(io.reactivex.disposables.b bVar) throws Exception {
        this.f59768a.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a0() throws Exception {
        this.f59768a.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0(Boolean bool) throws Exception {
        K0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0(Throwable th2) throws Exception {
        K0();
        th2.printStackTrace();
        this.f59769b.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0(io.reactivex.disposables.b bVar) throws Exception {
        this.f59768a.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e0() throws Exception {
        this.f59768a.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f0(n20.c cVar) throws Exception {
        F0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g0(Throwable th2) throws Exception {
        th2.printStackTrace();
        this.f59769b.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h0(com.tplink.libtpmediaother.database.model.e eVar) {
        this.f59770c.postValue(eVar.m());
        if (eVar.n().equals(AlarmVolumeType.LOW.getRaw())) {
            this.f59781s.set(0);
        } else if (eVar.n().equals(AlarmVolumeType.NORMAL.getRaw())) {
            this.f59781s.set(50);
        } else {
            this.f59781s.set(100);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i0(io.reactivex.disposables.b bVar) throws Exception {
        this.f59768a.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j0() throws Exception {
        this.f59768a.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k0(String str, n20.c cVar) throws Exception {
        F0();
        this.f59770c.postValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0(Throwable th2) throws Exception {
        th2.printStackTrace();
        this.f59769b.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(String str, Long l11) throws Exception {
        this.f59771d.postValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int n0(UsrDefAudioFile usrDefAudioFile, UsrDefAudioFile usrDefAudioFile2) {
        return Integer.compare(usrDefAudioFile.getIndex(), usrDefAudioFile2.getIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int o0(UsrDefAudioFile usrDefAudioFile, UsrDefAudioFile usrDefAudioFile2) {
        return Integer.compare(usrDefAudioFile.getIndex(), usrDefAudioFile2.getIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0(io.reactivex.disposables.b bVar) throws Exception {
        this.f59768a.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int q0(UsrDefAudioFile usrDefAudioFile, UsrDefAudioFile usrDefAudioFile2) {
        return Integer.compare(usrDefAudioFile.getIndex(), usrDefAudioFile2.getIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0(Boolean bool) throws Exception {
        this.f59784x.set(!this.f59772e.F().isEmpty());
        this.f59785y.clear();
        this.f59785y.addAll(this.f59772e.F());
        if (this.f59785y.size() > 1) {
            Collections.sort(this.f59785y, new Comparator() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.t0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return AlarmSoundViewModel.q0((UsrDefAudioFile) obj, (UsrDefAudioFile) obj2);
                }
            });
        }
        this.f59786z.postValue(this.f59785y);
        this.A.set(!X());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s0() throws Exception {
        this.f59768a.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u0(io.reactivex.disposables.b bVar) throws Exception {
        this.f59768a.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v0() throws Exception {
        this.f59768a.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w0(Boolean bool) throws Exception {
        B0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x0(Throwable th2) throws Exception {
        B0();
        th2.printStackTrace();
        this.f59769b.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int y0(UsrDefAudioFile usrDefAudioFile, UsrDefAudioFile usrDefAudioFile2) {
        return Integer.compare(usrDefAudioFile.getIndex(), usrDefAudioFile2.getIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z0(int i11, Throwable th2) throws Exception {
        this.f59781s.set(i11);
        this.f59769b.postValue(Boolean.TRUE);
    }

    public void E0(final String str, int i11) {
        io.reactivex.disposables.b bVar = this.B;
        if (bVar != null) {
            bVar.isDisposed();
        }
        this.B = ze0.q.f1(i11, TimeUnit.MILLISECONDS).R0(jf0.a.c()).o0(bf0.a.a()).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.g0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61127a.m0(str, (Long) obj);
            }
        });
        this.f59775i.c(this.f59772e.o1(str, true).L0());
    }

    public void G0() {
        this.f59772e.y0().R0(jf0.a.c()).o0(bf0.a.a()).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.f1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60972a.p0((io.reactivex.disposables.b) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.g1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61129a.r0((Boolean) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.h1
            @Override // df0.a
            public final void run() throws Exception {
                this.f61146a.s0();
            }
        }).L0();
    }

    public void I0(String str) {
        int i11 = this.f59774g;
        if (i11 == 3) {
            this.f59775i.c(this.f59772e.s0(str).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.o0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61294a.u0((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.p0
                @Override // df0.a
                public final void run() throws Exception {
                    this.f61315a.v0();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.q0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61432a.w0((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.s0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61472a.x0((Throwable) obj);
                }
            }));
        } else if (i11 == 4) {
            this.f59770c.postValue(str);
        } else {
            H0(str);
            this.f59770c.postValue(str);
        }
    }

    public void J0() {
        io.reactivex.disposables.b bVar = this.B;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        this.f59772e.m1().L0();
    }

    public void K0() {
        this.f59784x.set(!this.f59772e.F().isEmpty());
        this.f59785y.clear();
        this.f59785y.addAll(this.f59772e.F());
        if (this.f59785y.size() > 1) {
            Collections.sort(this.f59785y, new Comparator() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.z0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return AlarmSoundViewModel.y0((UsrDefAudioFile) obj, (UsrDefAudioFile) obj2);
                }
            });
        }
        this.f59786z.postValue(this.f59785y);
        this.A.set(!X());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void L0(int r5) {
        /*
            r4 = this;
            androidx.databinding.ObservableInt r0 = r4.f59781s
            int r0 = r0.get()
            androidx.databinding.ObservableInt r1 = r4.f59781s
            r1.set(r5)
            r1 = 50
            r2 = 0
            if (r5 <= r0) goto L1c
            r3 = 58
            if (r5 <= r3) goto L17
            r1 = 100
            goto L2a
        L17:
            r3 = 8
            if (r5 <= r3) goto L29
            goto L2a
        L1c:
            if (r5 >= r0) goto L29
            r3 = 42
            if (r5 >= r3) goto L24
            r1 = r2
            goto L2a
        L24:
            r3 = 92
            if (r5 >= r3) goto L29
            goto L2a
        L29:
            r1 = r0
        L2a:
            androidx.databinding.ObservableInt r5 = r4.f59781s
            r5.set(r1)
            int r5 = r4.f59774g
            r1 = 3
            if (r5 != r1) goto L4b
            com.tplink.libtapocameraapi.repo.AlarmSettingRepository r5 = r4.f59772e
            com.tplink.libtapocameranetwork.model.AlarmVolumeType r1 = r4.S()
            ze0.q r5 = r5.l1(r1)
            com.tplink.iot.viewmodel.ipcamera.setting.r0 r1 = new com.tplink.iot.viewmodel.ipcamera.setting.r0
            r1.<init>()
            ze0.q r5 = r5.E(r1)
            r5.L0()
            goto L59
        L4b:
            r0 = 1
            if (r5 != r0) goto L4f
            r2 = r0
        L4f:
            java.lang.String r5 = r4.f59773f
            com.tplink.iot.viewmodel.ipcamera.setting.a1 r0 = new com.tplink.iot.viewmodel.ipcamera.setting.a1
            r0.<init>()
            z70.o.H(r5, r2, r0)
        L59:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.viewmodel.ipcamera.setting.AlarmSoundViewModel.L0(int):void");
    }

    public void R(String str) {
        int i11 = this.f59774g;
        if (i11 == 3 || i11 == 4) {
            this.f59775i.c(this.f59772e.v0(str).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.v0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61553a.Z((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.w0
                @Override // df0.a
                public final void run() throws Exception {
                    this.f61616a.a0();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.x0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61633a.b0((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.y0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61652a.c0((Throwable) obj);
                }
            }));
        }
    }

    public void V(int i11) {
        W(i11, null);
    }

    public void W(int i11, @Nullable String str) {
        this.f59774g = i11;
        if (i11 == 3) {
            B0();
        } else if (i11 == 4) {
            D0(str);
        } else {
            C0();
        }
    }

    public boolean X() {
        return this.f59772e.F().size() >= this.f59772e.D();
    }

    public boolean Y() {
        return this.f59772e.J();
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f59775i.dispose();
        io.reactivex.disposables.b bVar = this.B;
        if (bVar != null) {
            bVar.dispose();
        }
    }
}

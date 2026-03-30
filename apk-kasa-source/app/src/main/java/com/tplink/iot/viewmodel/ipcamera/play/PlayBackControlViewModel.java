package com.tplink.iot.viewmodel.ipcamera.play;

import android.app.Application;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libmediaapi.common.apicallback.VodStreamDisplayCallback;
import com.tplink.libmediaapi.vod.VodMediaAPI;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.PlayBackRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.business.model.PlayBackEventType;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.net.CameraException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class PlayBackControlViewModel extends AndroidViewModel implements VodStreamDisplayCallback {

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    public static final SimpleDateFormat f59264p4 = new SimpleDateFormat("HH:mm:ss", Locale.US);
    private String A;
    private PlaybackMainViewModel B;
    private boolean H;
    public ObservableField<String> I;
    public long L;
    public ObservableField<String> M;
    public ObservableField<com.tplink.libbaseui.base.widget.calendar.a> M1;
    public ObservableBoolean P;
    public ObservableBoolean Q;
    public ObservableFloat V1;
    public ObservableInt V2;
    public ObservableBoolean W;
    public ObservableBoolean X;
    public ObservableBoolean Y;
    public ObservableBoolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f59265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MutableLiveData<p20.a<Integer>> f59266b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59267b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public ObservableBoolean f59268b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MutableLiveData<p20.a<Boolean>> f59269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MediatorLiveData<Boolean> f59270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final MediatorLiveData<Boolean> f59271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<qt.d> f59272f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final MediatorLiveData<List<qt.d>> f59273g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Set<Integer> f59274i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final ObservableBoolean f59275i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    public ObservableInt f59276i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final MediatorLiveData<List<Integer>> f59277k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private Boolean f59278m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private io.reactivex.disposables.a f59279n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final MediatorLiveData<p20.a<Boolean>> f59280o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private CommonCameraRepository f59281o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final MediatorLiveData<p20.a<List<PlayBackEventType>>> f59282p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public ObservableBoolean f59283p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public ObservableField<com.tplink.libbaseui.base.widget.calendar.a> f59284p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public ObservableField<Pair<ArrayList<int[]>, ArrayList<int[]>>> f59285p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    public ObservableBoolean f59286p3;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ObservableBoolean f59287q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final MediatorLiveData<n20.u> f59288r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final MediatorLiveData<p20.a<n20.t>> f59289s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final MediatorLiveData<p20.a<Long>> f59290v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public ObservableField<List<com.tplink.libbaseui.base.widget.calendar.a>> f59291v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    public ObservableField<List<ArrayList<int[]>>> f59292v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    public VodPlayRate f59293v3;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final MediatorLiveData<List<n20.l>> f59294w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final MediatorLiveData<p20.a<Integer>> f59295x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public ObservableField<com.tplink.libbaseui.base.widget.calendar.a> f59296x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    public ObservableBoolean f59297x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final MediatorLiveData<p20.a<Boolean>> f59298y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public ObservableField<Calendar> f59299y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    public ObservableInt f59300y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final PlayBackRepository f59301z;

    public PlayBackControlViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f59265a = "PlayBackControlViewModel";
        this.f59266b = new MutableLiveData<>();
        this.f59269c = new MutableLiveData<>();
        this.f59270d = new MediatorLiveData<>();
        this.f59271e = new MediatorLiveData<>();
        this.f59272f = new ArrayList();
        this.f59273g = new MediatorLiveData<>();
        this.f59274i = new HashSet();
        this.f59277k = new MediatorLiveData<>();
        this.f59280o = new MediatorLiveData<>();
        this.f59282p = new MediatorLiveData<>();
        this.f59287q = new ObservableBoolean(false);
        this.f59288r = new MediatorLiveData<>();
        this.f59289s = new MediatorLiveData<>();
        this.f59290v = new MediatorLiveData<>();
        this.f59294w = new MediatorLiveData<>();
        this.f59295x = new MediatorLiveData<>();
        this.f59298y = new MediatorLiveData<>();
        this.H = false;
        this.I = new ObservableField<>();
        this.M = new ObservableField<>();
        this.P = new ObservableBoolean(true);
        this.Q = new ObservableBoolean(true);
        this.W = new ObservableBoolean(false);
        this.X = new ObservableBoolean(false);
        this.Y = new ObservableBoolean(false);
        this.Z = new ObservableBoolean(true);
        this.f59283p0 = new ObservableBoolean(false);
        this.f59267b1 = new MutableLiveData<>(Boolean.FALSE);
        this.f59275i1 = new ObservableBoolean(true);
        this.f59284p1 = new ObservableField<>();
        this.f59291v1 = new ObservableField<>();
        this.f59296x1 = new ObservableField<>();
        this.f59299y1 = new ObservableField<>();
        this.M1 = new ObservableField<>();
        this.V1 = new ObservableFloat();
        this.f59268b2 = new ObservableBoolean(true);
        this.f59276i2 = new ObservableInt();
        this.f59285p2 = new ObservableField<>();
        this.f59292v2 = new ObservableField<>();
        this.f59297x2 = new ObservableBoolean(false);
        this.f59300y2 = new ObservableInt();
        this.V2 = new ObservableInt();
        this.f59286p3 = new ObservableBoolean(false);
        this.f59278m4 = Boolean.valueOf(n00.a.d(AppContext.f64084c));
        this.f59279n4 = new io.reactivex.disposables.a();
        o0();
        this.f59301z = (PlayBackRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, PlayBackRepository.class);
        H0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t A0(CameraComponent cameraComponent) throws Exception {
        return ze0.q.m1(this.f59301z.e3(cameraComponent).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.l3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59606a.y0((Throwable) obj);
            }
        }), O0(cameraComponent), new df0.c() { // from class: com.tplink.iot.viewmodel.ipcamera.play.m3
            @Override // df0.c
            public final Object apply(Object obj, Object obj2) {
                return PlayBackControlViewModel.z0((Boolean) obj, (Boolean) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B0(Throwable th2) throws Exception {
        PlaybackMainViewModel playbackMainViewModel = this.B;
        if (playbackMainViewModel != null) {
            playbackMainViewModel.f59316s.set(false);
        }
        if (th2 instanceof CameraException) {
            int errorCode = ((CameraException) th2).getErrorCode();
            if (errorCode == -71101) {
                this.f59301z.S1();
                PlaybackMainViewModel playbackMainViewModel2 = this.B;
                if (playbackMainViewModel2 != null) {
                    playbackMainViewModel2.f59316s.set(true);
                    return;
                }
                return;
            }
            if (errorCode == -71102) {
                this.f59301z.S1();
                PlaybackMainViewModel playbackMainViewModel3 = this.B;
                if (playbackMainViewModel3 != null) {
                    playbackMainViewModel3.L(getApplication().getString(R.string.playback_download_expire_hint));
                    return;
                }
                return;
            }
            this.f59301z.S1();
            PlaybackMainViewModel playbackMainViewModel4 = this.B;
            if (playbackMainViewModel4 != null) {
                playbackMainViewModel4.L(getApplication().getString(R.string.common_operation_failed));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t C0(long j11, long j12, CameraComponent cameraComponent) throws Exception {
        return this.f59301z.n3(cameraComponent, j11, j12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t D0(CameraComponent cameraComponent) throws Exception {
        if (cameraComponent.isSupportSnapshot()) {
            return this.f59301z.m3();
        }
        this.f59283p0.set(false);
        MutableLiveData<Boolean> mutableLiveData = this.f59267b1;
        Boolean bool = Boolean.FALSE;
        mutableLiveData.postValue(bool);
        return ze0.q.h0(bool);
    }

    private List<Integer> E() {
        return new ArrayList(this.f59274i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E0() throws Exception {
        this.f59275i1.set(false);
    }

    private void H0() {
        this.f59274i.clear();
        this.f59270d.removeSource(this.f59301z.t1());
        MediatorLiveData<Boolean> mediatorLiveData = this.f59270d;
        MutableLiveData<Boolean> mutableLiveDataT1 = this.f59301z.t1();
        MediatorLiveData<Boolean> mediatorLiveData2 = this.f59270d;
        Objects.requireNonNull(mediatorLiveData2);
        mediatorLiveData.addSource(mutableLiveDataT1, new x0(mediatorLiveData2));
        this.f59271e.removeSource(this.f59301z.B1());
        MediatorLiveData<Boolean> mediatorLiveData3 = this.f59271e;
        MutableLiveData<Boolean> mutableLiveDataB1 = this.f59301z.B1();
        MediatorLiveData<Boolean> mediatorLiveData4 = this.f59271e;
        Objects.requireNonNull(mediatorLiveData4);
        mediatorLiveData3.addSource(mutableLiveDataB1, new x0(mediatorLiveData4));
        this.f59288r.removeSource(this.f59301z.u1());
        MediatorLiveData<n20.u> mediatorLiveData5 = this.f59288r;
        MutableLiveData<n20.u> mutableLiveDataU1 = this.f59301z.u1();
        final MediatorLiveData<n20.u> mediatorLiveData6 = this.f59288r;
        Objects.requireNonNull(mediatorLiveData6);
        mediatorLiveData5.addSource(mutableLiveDataU1, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.play.i3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                mediatorLiveData6.setValue((n20.u) obj);
            }
        });
        this.f59289s.removeSource(this.f59301z.w1());
        MediatorLiveData<p20.a<n20.t>> mediatorLiveData7 = this.f59289s;
        MutableLiveData<p20.a<n20.t>> mutableLiveDataW1 = this.f59301z.w1();
        MediatorLiveData<p20.a<n20.t>> mediatorLiveData8 = this.f59289s;
        Objects.requireNonNull(mediatorLiveData8);
        mediatorLiveData7.addSource(mutableLiveDataW1, new vb.c(mediatorLiveData8));
        this.f59280o.removeSource(this.f59301z.y1());
        MediatorLiveData<p20.a<Boolean>> mediatorLiveData9 = this.f59280o;
        MutableLiveData<p20.a<Boolean>> mutableLiveDataY1 = this.f59301z.y1();
        MediatorLiveData<p20.a<Boolean>> mediatorLiveData10 = this.f59280o;
        Objects.requireNonNull(mediatorLiveData10);
        mediatorLiveData9.addSource(mutableLiveDataY1, new vb.c(mediatorLiveData10));
        this.f59282p.removeSource(this.f59301z.z1());
        MediatorLiveData<p20.a<List<PlayBackEventType>>> mediatorLiveData11 = this.f59282p;
        MutableLiveData<p20.a<List<PlayBackEventType>>> mutableLiveDataZ1 = this.f59301z.z1();
        MediatorLiveData<p20.a<List<PlayBackEventType>>> mediatorLiveData12 = this.f59282p;
        Objects.requireNonNull(mediatorLiveData12);
        mediatorLiveData11.addSource(mutableLiveDataZ1, new vb.c(mediatorLiveData12));
        this.f59290v.removeSource(this.f59301z.v1());
        MediatorLiveData<p20.a<Long>> mediatorLiveData13 = this.f59290v;
        MutableLiveData<p20.a<Long>> mutableLiveDataV1 = this.f59301z.v1();
        MediatorLiveData<p20.a<Long>> mediatorLiveData14 = this.f59290v;
        Objects.requireNonNull(mediatorLiveData14);
        mediatorLiveData13.addSource(mutableLiveDataV1, new vb.c(mediatorLiveData14));
        this.f59294w.removeSource(this.f59301z.A1());
        MediatorLiveData<List<n20.l>> mediatorLiveData15 = this.f59294w;
        MutableLiveData<List<n20.l>> mutableLiveDataA1 = this.f59301z.A1();
        final MediatorLiveData<List<n20.l>> mediatorLiveData16 = this.f59294w;
        Objects.requireNonNull(mediatorLiveData16);
        mediatorLiveData15.addSource(mutableLiveDataA1, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.play.o3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                mediatorLiveData16.setValue((List) obj);
            }
        });
        this.f59295x.removeSource(this.f59301z.x1());
        MediatorLiveData<p20.a<Integer>> mediatorLiveData17 = this.f59295x;
        MutableLiveData<p20.a<Integer>> mutableLiveDataX1 = this.f59301z.x1();
        MediatorLiveData<p20.a<Integer>> mediatorLiveData18 = this.f59295x;
        Objects.requireNonNull(mediatorLiveData18);
        mediatorLiveData17.addSource(mutableLiveDataX1, new vb.c(mediatorLiveData18));
        this.f59273g.removeSource(this.f59301z.C1());
        this.f59273g.addSource(this.f59301z.C1(), new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.play.p3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f59639a.I0((n20.v) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I0(n20.v vVar) {
        ze0.q.h0(vVar).R0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.k3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59560a.u0((n20.v) obj);
            }
        }).E(new bb.d()).L0();
    }

    private ze0.q<Boolean> O0(CameraComponent cameraComponent) {
        if (cameraComponent.isSupportSnapshot()) {
            return this.f59301z.m3();
        }
        this.f59283p0.set(false);
        MutableLiveData<Boolean> mutableLiveData = this.f59267b1;
        Boolean bool = Boolean.FALSE;
        mutableLiveData.postValue(bool);
        return ze0.q.h0(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int t0(qt.d dVar, qt.d dVar2) {
        if (dVar == null && dVar2 == null) {
            return 0;
        }
        if (dVar == null) {
            return 1;
        }
        if (dVar2 == null) {
            return -1;
        }
        long jE = dVar2.e() - dVar.e();
        if (jE > 0) {
            return 1;
        }
        return jE < 0 ? -1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:32:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0220  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ void u0(n20.v r34) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 984
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.viewmodel.ipcamera.play.PlayBackControlViewModel.u0(n20.v):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v0(io.reactivex.disposables.b bVar) throws Exception {
        this.f59279n4.c(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w0() throws Exception {
        this.f59275i1.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t x0(Integer num) throws Exception {
        VodMediaAPI.releaseStream(this.A);
        return this.f59281o4.V1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y0(Throwable th2) throws Exception {
        PlaybackMainViewModel playbackMainViewModel = this.B;
        if (playbackMainViewModel != null) {
            playbackMainViewModel.f59316s.set(false);
        }
        if (th2 instanceof CameraException) {
            if (((CameraException) th2).getErrorCode() == -71101) {
                this.f59301z.S1();
                PlaybackMainViewModel playbackMainViewModel2 = this.B;
                if (playbackMainViewModel2 != null) {
                    playbackMainViewModel2.f59316s.set(true);
                    return;
                }
                return;
            }
            this.f59301z.S1();
            PlaybackMainViewModel playbackMainViewModel3 = this.B;
            if (playbackMainViewModel3 != null) {
                playbackMainViewModel3.L(getApplication().getString(R.string.common_operation_failed));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean z0(Boolean bool, Boolean bool2) throws Exception {
        return Boolean.TRUE;
    }

    public void C(boolean z11) {
        PlayBackRepository playBackRepository = this.f59301z;
        if (playBackRepository != null) {
            playBackRepository.H1().setTimeInMillis(this.f59301z.Z0().getTimeInMillis());
            if (z11) {
                a1(this.f59301z.H1());
            } else {
                Z0(this.f59301z.H1());
                N0(this.f59301z.Z0().getTimeInMillis());
            }
            this.f59269c.postValue(new p20.a<>(Boolean.valueOf(com.tplink.libbaseui.base.utils.a0.m(this.f59301z.H1(), this.f59301z.Z0()))));
        }
    }

    public void D(String str, @NonNull VodPlayRate vodPlayRate, VodPlayRate vodPlayRate2) {
        qb0.a.d("PlayBackControlViewModel", "currentTimestamp " + this.L + " playRate " + vodPlayRate + " oldPlayRate " + vodPlayRate2);
        this.f59293v3 = vodPlayRate2;
        VodMediaAPI.changeVodPlayRate(str, vodPlayRate.getValue(), this.L / 1000);
    }

    public void F(int i11, int i12, List<Integer> list) {
        G(i11, i12, R(list));
    }

    public boolean F0(long j11) {
        PlayBackRepository playBackRepository = this.f59301z;
        if (playBackRepository != null) {
            return playBackRepository.X2(j11);
        }
        return false;
    }

    public void G(int i11, int i12, Set<PlayBackEventType> set) {
        PlayBackRepository playBackRepository = this.f59301z;
        if (playBackRepository != null) {
            playBackRepository.M0(i11, i12, set);
        }
    }

    public int G0(long j11) {
        PlayBackRepository playBackRepository = this.f59301z;
        if (playBackRepository != null) {
            return playBackRepository.a3(j11);
        }
        return 0;
    }

    public String H(long j11) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j11);
        d1(calendar);
        return this.f59278m4.booleanValue() ? n00.a.b(f59264p4.format(calendar.getTime())) : f59264p4.format(calendar.getTime());
    }

    public long I(long j11, long j12) {
        PlayBackRepository playBackRepository = this.f59301z;
        if (playBackRepository != null) {
            return playBackRepository.T0(j11, j12);
        }
        return -1L;
    }

    public long J(int i11, boolean z11) {
        PlayBackRepository playBackRepository = this.f59301z;
        if (playBackRepository != null) {
            return playBackRepository.V0(i11, z11);
        }
        return -1L;
    }

    public void J0() {
        PlayBackRepository playBackRepository = this.f59301z;
        if (playBackRepository != null) {
            playBackRepository.b3();
        }
    }

    public long K(int i11, boolean z11) {
        PlayBackRepository playBackRepository = this.f59301z;
        if (playBackRepository != null) {
            return playBackRepository.W0(i11, z11);
        }
        return -1L;
    }

    public void K0() {
        PlayBackRepository playBackRepository = this.f59301z;
        if (playBackRepository != null) {
            if (playBackRepository.Y1()) {
                this.f59301z.c3();
            } else {
                M0();
            }
        }
    }

    public long L() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        PlayBackRepository playBackRepository = this.f59301z;
        return playBackRepository != null ? playBackRepository.Y0() : jCurrentTimeMillis;
    }

    public void L0(long j11) {
        PlayBackRepository playBackRepository = this.f59301z;
        if (playBackRepository != null) {
            playBackRepository.d3(j11);
        }
    }

    public Calendar M() {
        PlayBackRepository playBackRepository = this.f59301z;
        return playBackRepository != null ? playBackRepository.Z0() : Calendar.getInstance();
    }

    public void M0() {
        this.Z.set(true);
        this.Y.set(false);
        this.X.set(false);
        if (this.f59301z != null) {
            int i11 = M().get(1);
            int i12 = M().get(2);
            this.f59296x1.set(new com.tplink.libbaseui.base.widget.calendar.a(i11, i12 + 1, M().get(5)));
        }
        if (this.f59301z == null) {
            this.f59289s.postValue(new p20.a<>(n20.t.d()));
        } else {
            this.f59275i1.set(true);
            ze0.q.h0(1).P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.play.q3
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f59645a.x0((Integer) obj);
                }
            }).P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.play.r3
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f59652a.A0((CameraComponent) obj);
                }
            }).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.s3
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59661a.v0((io.reactivex.disposables.b) obj);
                }
            }).E(new bb.d()).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.play.t3
                @Override // df0.a
                public final void run() throws Exception {
                    this.f59666a.w0();
                }
            }).R0(jf0.a.c()).L0();
        }
    }

    public int N(long j11) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j11 * 1000);
        d1(calendar);
        return calendar.get(6) - M().get(6);
    }

    public void N0(long j11) {
        this.f59279n4.c(this.f59301z.j3(j11).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.j3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59553a.B0((Throwable) obj);
            }
        }).L0());
    }

    public MutableLiveData<p20.a<Boolean>> O() {
        return this.f59280o;
    }

    public MutableLiveData<p20.a<List<PlayBackEventType>>> P() {
        return this.f59282p;
    }

    public void P0(long j11) {
        Q0(j11, 0L);
    }

    public int[] Q() {
        PlayBackRepository playBackRepository;
        if (!this.f59287q.get() || (playBackRepository = this.f59301z) == null) {
            return null;
        }
        return playBackRepository.X0();
    }

    public void Q0(final long j11, long j12) {
        this.f59275i1.set(true);
        this.f59272f.clear();
        this.f59273g.postValue(new ArrayList());
        if (j12 > 0 && j11 >= j12) {
            long j13 = j11 / 1000;
            if (j13 - j12 > 252288000) {
                j12 = j13 - 252288000;
            }
        }
        final long j14 = j12;
        this.f59279n4.c(this.f59281o4.V1().P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.play.u3
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f59675a.C0(j11, j14, (CameraComponent) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a()).P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.play.v3
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f59684a.D0((CameraComponent) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.play.w3
            @Override // df0.a
            public final void run() throws Exception {
                this.f59689a.E0();
            }
        }).L0());
    }

    public Set<PlayBackEventType> R(List<Integer> list) {
        HashSet hashSet = new HashSet();
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(PlayBackEventType.fromName(it.next().toString()));
        }
        return hashSet;
    }

    public void R0(int i11, boolean z11) {
        PlayBackRepository playBackRepository = this.f59301z;
        if (playBackRepository != null) {
            if (playBackRepository.Y1()) {
                this.f59301z.q3(i11, z11);
            } else {
                M0();
            }
        }
    }

    public long S() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        PlayBackRepository playBackRepository = this.f59301z;
        return playBackRepository != null ? playBackRepository.m1() : jCurrentTimeMillis;
    }

    public void S0(long j11) {
        PlayBackRepository playBackRepository = this.f59301z;
        if (playBackRepository != null) {
            if (playBackRepository.Y1()) {
                this.f59301z.r3(j11);
            } else {
                M0();
            }
        }
    }

    public MutableLiveData<Boolean> T() {
        return this.f59270d;
    }

    public void T0(int i11, int i12, int i13) {
        PlayBackRepository playBackRepository = this.f59301z;
        if (playBackRepository != null) {
            playBackRepository.s3(i11, i12, i13);
            Z0(this.f59301z.Z0());
        }
    }

    public MutableLiveData<p20.a<Boolean>> U() {
        return this.f59269c;
    }

    public void U0(long j11) {
        this.I.set(H(j11));
        this.L = j11;
    }

    public MutableLiveData<n20.u> V() {
        return this.f59288r;
    }

    public void V0(List<Integer> list) {
        this.f59274i.clear();
        if (!com.tplink.iot.Utils.o.b(list)) {
            this.f59274i.addAll(list);
        }
        this.f59277k.postValue(E());
    }

    public MutableLiveData<p20.a<Long>> W() {
        return this.f59290v;
    }

    public void W0() {
        VodMediaAPI.setVodStreamDisplayCallback(this.A, this);
    }

    public MutableLiveData<p20.a<n20.t>> X() {
        return this.f59289s;
    }

    public void X0(int i11, boolean z11) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, this.f59301z.Z0().get(1));
        calendar.set(2, this.f59301z.Z0().get(2));
        calendar.set(5, this.f59301z.Z0().get(5));
        calendar.set(11, i11 / 3600);
        calendar.set(12, (i11 % 3600) / 60);
        calendar.set(13, i11 % 60);
        if (this.f59301z.g1() != null) {
            calendar.setTimeZone(this.f59301z.g1());
        }
        if (z11) {
            calendar.add(11, -(this.f59301z.s1().k() / 3600000));
        }
        int i12 = calendar.get(11);
        int i13 = calendar.get(12);
        int i14 = calendar.get(13);
        if (i12 != 0 || i13 != 0 || i14 != 0 || i11 == 0) {
            String str = String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14));
            if (this.f59278m4.booleanValue()) {
                this.I.set(n00.a.b(str));
            } else {
                this.I.set(str);
            }
        } else if (this.f59278m4.booleanValue()) {
            this.I.set(n00.a.b("24:00:00"));
        } else {
            this.I.set("24:00:00");
        }
        if (!this.f59297x2.get()) {
            this.f59286p3.set(false);
            return;
        }
        qb0.a.f("time:", calendar.getTimeInMillis() + "");
        this.f59286p3.set(F0(calendar.getTimeInMillis()));
    }

    public MediatorLiveData<p20.a<Integer>> Y() {
        return this.f59295x;
    }

    public void Y0(boolean z11) {
        this.H = z11;
    }

    public MutableLiveData<List<n20.l>> Z() {
        return this.f59294w;
    }

    public void Z0(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(S());
        d1(calendar2);
        boolean zK = com.tplink.libbaseui.base.utils.a0.k(calendar2.getTime(), calendar.getTime());
        this.P.set(zK);
        this.W.set(!zK);
        this.M.set(zK ? getApplication().getString(R.string.play_back_today) : new SimpleDateFormat("yyyy-MM-dd").format(calendar.getTime()));
    }

    public MutableLiveData<p20.a<Integer>> a0() {
        return this.f59266b;
    }

    public void a1(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(S());
        d1(calendar2);
        boolean zN = com.tplink.libbaseui.base.utils.a0.n(calendar2.getTime(), calendar.getTime());
        this.Q.set(zN);
        this.W.set(!zN);
        this.M.set(new SimpleDateFormat("yyyy-MM").format(calendar.getTime()));
    }

    public MutableLiveData<Boolean> b0() {
        return this.f59271e;
    }

    public qt.d c0(long j11) {
        for (qt.d dVar : this.f59272f) {
            if (j11 >= dVar.e() && j11 < dVar.c()) {
                return dVar;
            }
            if (1 + j11 >= dVar.e() && j11 < dVar.c()) {
                return dVar;
            }
            if (2 + j11 >= dVar.e() && j11 < dVar.c()) {
                return dVar;
            }
        }
        return null;
    }

    public void c1() {
        PlayBackRepository playBackRepository = this.f59301z;
        if (playBackRepository != null) {
            Z0(playBackRepository.Z0());
        }
    }

    public MutableLiveData<List<qt.d>> d0() {
        return this.f59273g;
    }

    public void d1(Calendar calendar) {
        PlayBackRepository playBackRepository = this.f59301z;
        if (playBackRepository != null) {
            playBackRepository.Y2(calendar);
        }
    }

    public int e0(long j11) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j11 * 1000);
        d1(calendar);
        return (calendar.get(11) * 3600) + (calendar.get(12) * 60) + calendar.get(13);
    }

    public long f0(int i11, boolean z11) {
        PlayBackRepository playBackRepository = this.f59301z;
        if (playBackRepository != null) {
            return playBackRepository.G1(i11, z11);
        }
        return -1L;
    }

    public Calendar g0() {
        PlayBackRepository playBackRepository = this.f59301z;
        return playBackRepository != null ? playBackRepository.H1() : Calendar.getInstance();
    }

    public int h0() {
        PlayBackRepository playBackRepository = this.f59301z;
        if (playBackRepository != null) {
            return playBackRepository.I1();
        }
        return -1;
    }

    public MutableLiveData<List<Integer>> i0() {
        return this.f59277k;
    }

    public void j0() {
        if (this.f59301z != null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(S());
            d1(calendar);
            T0(calendar.get(1), calendar.get(2), calendar.get(5));
            if (this.f59301z.y0(calendar.getTime())) {
                this.f59270d.postValue(Boolean.TRUE);
            } else {
                this.f59270d.postValue(Boolean.FALSE);
            }
            M0();
        }
    }

    public void k0() {
        PlayBackRepository playBackRepository = this.f59301z;
        if (playBackRepository != null) {
            playBackRepository.Z0().add(5, 1);
            Z0(this.f59301z.Z0());
            M0();
        }
    }

    public void l0() {
        PlayBackRepository playBackRepository = this.f59301z;
        if (playBackRepository != null) {
            playBackRepository.H1().add(2, 1);
            this.M1.set(new com.tplink.libbaseui.base.widget.calendar.a(this.f59301z.H1().get(1), this.f59301z.H1().get(2) + 1, 1));
            this.f59269c.postValue(new p20.a<>(Boolean.valueOf(com.tplink.libbaseui.base.utils.a0.m(this.f59301z.H1(), this.f59301z.Z0()))));
            a1(this.f59301z.H1());
            N0(this.f59301z.H1().getTimeInMillis());
        }
    }

    public void m0() {
        PlayBackRepository playBackRepository = this.f59301z;
        if (playBackRepository != null) {
            playBackRepository.Z0().add(5, -1);
            Z0(this.f59301z.Z0());
            M0();
        }
    }

    public void n0() {
        PlayBackRepository playBackRepository = this.f59301z;
        if (playBackRepository != null) {
            playBackRepository.H1().add(2, -1);
            this.M1.set(new com.tplink.libbaseui.base.widget.calendar.a(this.f59301z.H1().get(1), this.f59301z.H1().get(2) + 1, 1));
            this.f59269c.postValue(new p20.a<>(Boolean.valueOf(com.tplink.libbaseui.base.utils.a0.m(this.f59301z.H1(), this.f59301z.Z0()))));
            a1(this.f59301z.H1());
            N0(this.f59301z.H1().getTimeInMillis());
        }
    }

    public void o0() {
        PlayBackRepository playBackRepository = this.f59301z;
        if (playBackRepository != null) {
            playBackRepository.Q1();
        }
        this.M.set(getApplication().getString(R.string.play_back_today));
        this.L = System.currentTimeMillis();
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f59279n4.dispose();
    }

    public void p0(PlaybackMainViewModel playbackMainViewModel) {
        String str = playbackMainViewModel.f59306d;
        this.A = str;
        this.f59281o4 = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, CommonCameraRepository.class);
        this.B = playbackMainViewModel;
    }

    public void q0() {
        PlayBackRepository playBackRepository = this.f59301z;
        if (playBackRepository != null) {
            playBackRepository.R1();
        }
    }

    public void r0() {
        PlayBackRepository playBackRepository = this.f59301z;
        if (playBackRepository != null) {
            playBackRepository.S1();
        }
    }

    public boolean s0(long j11, long j12) {
        PlayBackRepository playBackRepository = this.f59301z;
        if (playBackRepository != null) {
            return playBackRepository.U1(j11, j12);
        }
        return false;
    }

    @Override // com.tplink.libmediaapi.common.apicallback.VodStreamDisplayCallback
    public void showDisplayProgress(long j11) {
        if (this.H || VodMediaAPI.isFlushing(this.A)) {
            return;
        }
        this.B.f59318w.set(false);
        U0(j11);
        this.f59266b.postValue(new p20.a<>(Integer.valueOf(e0(j11 / 1000) + G0(j11))));
        PlayBackRepository playBackRepository = this.f59301z;
        if (playBackRepository != null) {
            playBackRepository.t3(j11);
        }
        if (this.f59297x2.get()) {
            this.f59286p3.set(F0(j11));
        } else {
            this.f59286p3.set(false);
        }
    }

    @Override // com.tplink.libmediaapi.common.apicallback.VodStreamDisplayCallback
    public void vodPlayRate(boolean z11, float f11) {
        PlaybackMainViewModel playbackMainViewModel;
        qb0.a.d("PlayBackControlViewModel", "play rate success " + z11 + " rate " + f11);
        if (!z11 && (playbackMainViewModel = this.B) != null) {
            playbackMainViewModel.L(getApplication().getString(R.string.general_failed));
        }
        this.f59293v3 = null;
    }

    @Override // com.tplink.libmediaapi.common.apicallback.VodStreamDisplayCallback
    public void vodSeekTime(boolean z11) {
        qb0.a.d("PlayBackControlViewModel", "seek time success " + z11);
        if (!z11) {
            this.B.f59315r.set(true);
        }
        this.f59298y.postValue(new p20.a<>(Boolean.valueOf(z11)));
    }

    public void b1(LifecycleOwner lifecycleOwner) {
    }
}

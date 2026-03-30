package com.tplink.iot.viewmodel.ipcamera.play;

import android.app.Application;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libmediaapi.vod.VodMediaAPI;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.SdCardStatus;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class PlaybackMainViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final String f59302p0 = "PlaybackMainViewModel";
    public final ObservableBoolean A;
    public final ObservableBoolean B;
    public final ObservableBoolean H;
    private io.reactivex.disposables.b I;
    public final MutableLiveData<p20.a<String>> L;
    public final MutableLiveData<p20.a<Boolean>> M;
    public final MutableLiveData<Integer> P;
    public final ObservableBoolean Q;
    public final ObservableBoolean W;
    public final MutableLiveData<p20.a<Pair<Integer, Integer>>> X;
    public final MutableLiveData<p20.a<Boolean>> Y;
    public final MutableLiveData<p20.a<Boolean>> Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MutableLiveData<p20.a<Boolean>> f59303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MutableLiveData<p20.a<String>> f59304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public ALCameraDevice f59305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f59306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData<String> f59307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private io.reactivex.disposables.a f59308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f59309g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CameraSettingRepository f59310i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CommonCameraRepository f59311k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final MutableLiveData<p20.a<b>> f59312o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f59313p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ObservableBoolean f59314q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ObservableBoolean f59315r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ObservableBoolean f59316s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ObservableField<String> f59317v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ObservableBoolean f59318w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ObservableBoolean f59319x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ObservableBoolean f59320y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ObservableBoolean f59321z;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f59322a;

        static {
            int[] iArr = new int[SdCardStatus.values().length];
            f59322a = iArr;
            try {
                iArr[SdCardStatus.OFFLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f59322a[SdCardStatus.UNFORMATTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f59322a[SdCardStatus.FULL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f59322a[SdCardStatus.NORMAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f59322a[SdCardStatus.INSUFFICIENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f59322a[SdCardStatus.FORMATTING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f59322a[SdCardStatus.ABNORMAL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f59323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f59324b;

        public b(String str, boolean z11) {
            this.f59323a = str;
            this.f59324b = z11;
        }
    }

    public PlaybackMainViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f59303a = new MutableLiveData<>();
        this.f59304b = new MutableLiveData<>();
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        this.f59307e = mutableLiveData;
        this.f59308f = new io.reactivex.disposables.a();
        this.f59309g = new ObservableBoolean(false);
        this.f59312o = new MutableLiveData<>();
        this.f59314q = new ObservableBoolean(false);
        this.f59315r = new ObservableBoolean(false);
        this.f59316s = new ObservableBoolean(false);
        this.f59317v = new ObservableField<>();
        this.f59318w = new ObservableBoolean(true);
        this.f59319x = new ObservableBoolean(false);
        this.f59320y = new ObservableBoolean(true);
        this.f59321z = new ObservableBoolean(false);
        this.A = new ObservableBoolean(false);
        this.B = new ObservableBoolean(false);
        this.H = new ObservableBoolean(false);
        this.L = new MutableLiveData<>();
        this.M = new MutableLiveData<>();
        this.P = new MutableLiveData<>(null);
        this.Q = new ObservableBoolean(false);
        this.W = new ObservableBoolean(false);
        this.X = new MutableLiveData<>();
        this.Y = new MutableLiveData<>();
        this.Z = new MutableLiveData<>();
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f59306d = deviceIdMD5;
        mutableLiveData.setValue(deviceIdMD5);
        this.f59305c = tPCameraDeviceContext.getCameraDevice();
        this.f59311k = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f59306d, CommonCameraRepository.class);
        this.f59310i = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f59306d, CameraSettingRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t D(CameraComponent cameraComponent) throws Exception {
        ALCameraDevice aLCameraDevice = this.f59305c;
        this.Q.set(!(aLCameraDevice != null && aLCameraDevice.isUserRoleTypeDevice()) && cameraComponent.isSupportRecordDownload());
        return this.f59310i.y0(cameraComponent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void E(Throwable th2) throws Exception {
        qb0.a.f(f59302p0, Log.getStackTraceString(th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(Long l11) throws Exception {
        this.H.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Boolean] */
    public static /* synthetic */ void G(h80.a aVar, com.tplink.libtpmediaother.database.model.c cVar) {
        aVar.f77100a = Boolean.valueOf(cVar != null && org.apache.commons.lang.b.d(cVar.e()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void H(boolean z11, com.tplink.libtpmediaother.database.model.c cVar) {
        cVar.t(Boolean.valueOf(z11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean I() {
        final h80.a aVar = new h80.a(Boolean.FALSE);
        z70.o.F(this.f59306d, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.play.x3
            @Override // h80.b
            public final void a(Object obj) {
                PlaybackMainViewModel.G(aVar, (com.tplink.libtpmediaother.database.model.c) obj);
            }
        });
        return ((Boolean) aVar.f77100a).booleanValue();
    }

    private void M(final boolean z11, String str) {
        z70.o.F(str, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.play.y3
            @Override // h80.b
            public final void a(Object obj) {
                PlaybackMainViewModel.H(z11, (com.tplink.libtpmediaother.database.model.c) obj);
            }
        });
    }

    private String z(@StringRes int i11) {
        return getApplication().getResources().getString(i11);
    }

    public LiveData<p20.a<String>> A() {
        return this.f59304b;
    }

    void B(SdCardStatus sdCardStatus) {
        if (sdCardStatus != null) {
            this.f59313p = true;
            switch (a.f59322a[sdCardStatus.ordinal()]) {
                case 1:
                    this.f59312o.setValue(new p20.a<>(new b(z(R.string.playback_insert_sd_card), false)));
                    qb0.a.d(f59302p0, "需要插入SD卡才可以播放");
                    return;
                case 2:
                    this.f59312o.setValue(new p20.a<>(new b(z(R.string.playback_initialize_sd_card), true)));
                    qb0.a.d(f59302p0, "需要格式化");
                    return;
                case 3:
                    if (!this.f59310i.u0().getSdCardInfoCache().getLoopEnable()) {
                        this.f59312o.setValue(new p20.a<>(new b(z(R.string.playback_full_sd_card), true)));
                        qb0.a.d(f59302p0, "存储卡满了");
                    }
                    break;
                case 4:
                case 5:
                    break;
                case 6:
                    this.f59312o.setValue(new p20.a<>(new b(z(R.string.playback_initializing_sd_card), false)));
                    qb0.a.d(f59302p0, "格式化中");
                    return;
                default:
                    this.f59312o.setValue(new p20.a<>(new b(z(R.string.playback_wrong_sd_card), true)));
                    qb0.a.d(f59302p0, "请重新插入SD卡或换一张SD卡");
                    return;
            }
            this.f59313p = false;
        }
    }

    public void C() {
        N(I(), this.f59306d);
    }

    public void J() {
        io.reactivex.disposables.b bVar = this.I;
        if (bVar != null && !bVar.isDisposed()) {
            this.I.dispose();
        }
        this.H.set(true);
    }

    public void K(boolean z11) {
        this.f59321z.set(z11);
    }

    public void L(String str) {
        this.f59304b.postValue(new p20.a<>(str));
    }

    public void N(boolean z11, String str) {
        this.f59309g.set(z11);
        VodMediaAPI.muteAudio(str, z11);
        M(z11, str);
    }

    public void O(boolean z11) {
        if (this.f59321z.get() != z11) {
            this.f59321z.set(z11);
        }
    }

    public void P(boolean z11) {
        if (this.f59321z.get() != z11) {
            this.f59321z.set(z11);
            this.f59303a.setValue(new p20.a<>(Boolean.valueOf(z11)));
        }
    }

    public void Q() {
        N(!this.f59309g.get(), this.f59306d);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f59308f.dispose();
        io.reactivex.disposables.b bVar = this.I;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        this.I.dispose();
    }

    public void t() {
        io.reactivex.disposables.b bVar = this.I;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        this.I.dispose();
    }

    void u() {
        if (this.f59313p && this.f59315r.get()) {
            this.f59312o.setValue(null);
            this.f59313p = false;
        }
    }

    public void v() {
        this.f59308f.c(this.f59311k.V1().P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.play.z3
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f59715a.D((CameraComponent) obj);
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.a4
            @Override // df0.g
            public final void accept(Object obj) {
                this.f59476a.B((SdCardStatus) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.b4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                PlaybackMainViewModel.E((Throwable) obj);
            }
        }));
    }

    public void w() {
        io.reactivex.disposables.b bVar = this.I;
        if (bVar != null && !bVar.isDisposed()) {
            this.I.dispose();
        }
        this.I = ze0.q.f1(5L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a()).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.c4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59496a.F((Long) obj);
            }
        });
    }

    public LiveData<p20.a<Boolean>> y() {
        return this.f59303a;
    }
}

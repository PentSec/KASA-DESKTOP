package com.tplink.iot.viewmodel.ipcamera.play;

import android.app.Application;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libcommonapi.HomeRepository;
import com.tplink.libtapocameraapi.firmware.FirmwareManager;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.DetectionSettingRepository;
import com.tplink.libtapocameraapi.repo.FirmwareRepository;
import com.tplink.libtapocameraapi.repo.FloodLightSettingRepository;
import com.tplink.libtapocameraapi.repo.LiveViewSettingRepository;
import com.tplink.libtapocameraapi.repo.MotionDetectionRepository;
import com.tplink.libtapocameraapi.repo.NightVisionRepository;
import com.tplink.libtapocameraapi.repo.PatrolModeRepository;
import com.tplink.libtapocameraapi.repo.QuickRespRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtapocameranetwork.model.AllDetectionsSetting;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.LiveViewConfig;
import com.tplink.libtapocameranetwork.model.MarkPointInfo;
import com.tplink.libtapocameranetwork.model.PatrolAction;
import com.tplink.libtapocameranetwork.model.QuickRespCapability;
import com.tplink.libtapocameranetwork.model.QuickRespItem;
import com.tplink.libtapocameranetwork.model.SdCardStatus;
import com.tplink.libtapocameranetwork.model.WhiteLampStatus;
import com.tplink.libtpmediaother.database.model.c;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Stack;

/* JADX INFO: loaded from: classes5.dex */
public class VideoPlayViewModel extends AndroidViewModel {
    public final MutableLiveData<Boolean> A;
    public final ObservableBoolean A4;
    public final MediatorLiveData<WhiteLampStatus> B;
    public final ObservableBoolean B4;
    public final ObservableBoolean C4;
    public final ObservableBoolean D4;
    public final ObservableBoolean E4;
    public final ObservableBoolean F4;
    public final ObservableField<String> G4;
    public final MediatorLiveData<Integer> H;
    public final ObservableField<String> H4;
    public final MediatorLiveData<Boolean> I;
    public final ObservableBoolean I4;
    public final MediatorLiveData<Boolean> L;
    public final MutableLiveData<Boolean> M;
    private HomeRepository M1;
    public final MutableLiveData<String> P;
    private Stack<com.tplink.libbaseui.base.utils.o> Q;
    private io.reactivex.disposables.b V1;
    private PatrolModeRepository V2;

    @Nullable
    public String W;
    public ObservableBoolean X;
    public ObservableBoolean Y;
    public ObservableBoolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private io.reactivex.disposables.a f59417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MutableLiveData<p20.a<String>> f59418b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public ObservableBoolean f59419b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    @Nullable
    private MotionDetectionRepository f59420b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MutableLiveData<p20.a<Boolean>> f59421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MutableLiveData<p20.a<String>> f59422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData<p20.a<String>> f59423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData<p20.a<CharSequence>> f59424f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MediatorLiveData<p20.a<Pair<String, Long>>> f59425g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f59426i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public ObservableBoolean f59427i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private CameraSettingRepository f59428i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f59429k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    @Deprecated
    public final ObservableBoolean f59430m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    public final ObservableBoolean f59431n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final List<String> f59432o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    public final ObservableBoolean f59433o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final MutableLiveData<p20.a<CharSequence>> f59434p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public ObservableBoolean f59435p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @Nullable
    private FirmwareRepository f59436p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private DetectionSettingRepository f59437p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private QuickRespRepository f59438p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    public final ObservableBoolean f59439p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f59440q;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    public final ObservableBoolean f59441q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public String f59442r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    public final ObservableBoolean f59443r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final MutableLiveData<String> f59444s;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    public final ObservableBoolean f59445s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    public final ObservableBoolean f59446t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    public final ObservableBoolean f59447u4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ObservableBoolean f59448v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public ObservableBoolean f59449v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private CommonCameraRepository f59450v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private LiveViewSettingRepository f59451v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    public final ObservableBoolean f59452v4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59453w;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    public final ObservableBoolean f59454w4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final MutableLiveData<SdCardStatus> f59455x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private FirmwareManager f59456x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private NightVisionRepository f59457x2;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    public final ObservableBoolean f59458x4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final MutableLiveData<String> f59459y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private TPIoTClientManager f59460y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private FloodLightSettingRepository f59461y2;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    public final ObservableBoolean f59462y4;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final MutableLiveData<String> f59463z;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    public final ObservableBoolean f59464z4;

    class a implements df0.l<CameraComponent, ze0.t<Boolean>> {

        /* JADX INFO: renamed from: com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel$a$a, reason: collision with other inner class name */
        class C0399a implements df0.l<AllDetectionsSetting, Boolean> {
            C0399a() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean apply(@NonNull AllDetectionsSetting allDetectionsSetting) throws Exception {
                return Boolean.valueOf(VideoPlayViewModel.this.f59428i2.I0());
            }
        }

        a() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(@NonNull CameraComponent cameraComponent) throws Exception {
            return VideoPlayViewModel.this.f59437p2.X1(cameraComponent).i0(new C0399a());
        }
    }

    class b implements df0.g<LiveViewConfig> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CameraComponent f59467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LifecycleOwner f59468b;

        b(CameraComponent cameraComponent, LifecycleOwner lifecycleOwner) {
            this.f59467a = cameraComponent;
            this.f59468b = lifecycleOwner;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void c(QuickRespCapability quickRespCapability, List list, com.tplink.libtpmediaother.database.model.c cVar) {
            if (quickRespCapability != null) {
                cVar.z(new c.a(quickRespCapability));
            }
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < list.size(); i11++) {
                    arrayList.add(new c.b((QuickRespItem) list.get(i11)));
                }
                cVar.A(arrayList);
            }
        }

        @Override // df0.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void accept(LiveViewConfig liveViewConfig) throws Exception {
            if (this.f59467a.isSupportPatrol()) {
                List<MarkPointInfo> patrolInfo = liveViewConfig.getPatrolInfo();
                boolean zD = org.apache.commons.lang.b.d(liveViewConfig.getPatrolStatus());
                PatrolAction patrolAction = liveViewConfig.getPatrolAction();
                VideoPlayViewModel videoPlayViewModel = VideoPlayViewModel.this;
                MediatorLiveData<Boolean> mediatorLiveData = videoPlayViewModel.L;
                MutableLiveData<Boolean> mutableLiveDataO = videoPlayViewModel.V2.O();
                MediatorLiveData<Boolean> mediatorLiveData2 = VideoPlayViewModel.this.L;
                Objects.requireNonNull(mediatorLiveData2);
                mediatorLiveData.addSource(mutableLiveDataO, new n6(mediatorLiveData2));
                VideoPlayViewModel.this.V2.i0(patrolInfo, zD, patrolAction);
                VideoPlayViewModel videoPlayViewModel2 = VideoPlayViewModel.this;
                videoPlayViewModel2.k0(this.f59468b, videoPlayViewModel2.f59442r);
            }
            if (this.f59467a.isSupportQuickResponse()) {
                final QuickRespCapability quickRespCapability = liveViewConfig.getQuickRespCapability();
                final List<QuickRespItem> quickRespList = liveViewConfig.getQuickRespList();
                VideoPlayViewModel.this.f59438p3.X(quickRespCapability, quickRespList);
                z70.o.F(VideoPlayViewModel.this.f59442r, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.play.o6
                    @Override // h80.b
                    public final void a(Object obj) {
                        VideoPlayViewModel.b.c(quickRespCapability, quickRespList, (com.tplink.libtpmediaother.database.model.c) obj);
                    }
                });
            }
        }
    }

    public VideoPlayViewModel(@NonNull Application application) {
        super(application);
        this.f59417a = new io.reactivex.disposables.a();
        this.f59418b = new MutableLiveData<>();
        this.f59421c = new MutableLiveData<>();
        this.f59422d = new MutableLiveData<>();
        this.f59423e = new MutableLiveData<>();
        this.f59424f = new MutableLiveData<>();
        this.f59425g = new MediatorLiveData<>();
        this.f59426i = new ObservableBoolean(false);
        this.f59429k = new ObservableBoolean(false);
        this.f59432o = new ArrayList();
        this.f59434p = new MutableLiveData<>();
        this.f59440q = new MutableLiveData<>();
        this.f59444s = new MutableLiveData<>();
        this.f59448v = new ObservableBoolean(true);
        this.f59453w = new MutableLiveData<>();
        this.f59455x = new MutableLiveData<>();
        this.f59459y = new MutableLiveData<>();
        this.f59463z = new MutableLiveData<>();
        this.A = new MutableLiveData<>();
        this.B = new MediatorLiveData<>();
        this.H = new MediatorLiveData<>();
        this.I = new MediatorLiveData<>();
        this.L = new MediatorLiveData<>();
        this.M = new MutableLiveData<>();
        this.P = new MutableLiveData<>();
        this.Q = new Stack<>();
        this.X = new ObservableBoolean(false);
        this.Y = new ObservableBoolean(false);
        this.Z = new ObservableBoolean(false);
        this.f59435p0 = new ObservableBoolean(false);
        this.f59419b1 = new ObservableBoolean(true);
        this.f59427i1 = new ObservableBoolean(false);
        this.f59449v1 = new ObservableBoolean(false);
        this.f59430m4 = new ObservableBoolean(false);
        this.f59431n4 = new ObservableBoolean(false);
        this.f59433o4 = new ObservableBoolean(false);
        this.f59439p4 = new ObservableBoolean(false);
        this.f59441q4 = new ObservableBoolean(true);
        this.f59443r4 = new ObservableBoolean(true);
        this.f59445s4 = new ObservableBoolean(true);
        this.f59446t4 = new ObservableBoolean(true);
        this.f59447u4 = new ObservableBoolean(false);
        this.f59452v4 = new ObservableBoolean(false);
        this.f59454w4 = new ObservableBoolean(true);
        this.f59458x4 = new ObservableBoolean(true);
        this.f59462y4 = new ObservableBoolean(false);
        this.f59464z4 = new ObservableBoolean(true);
        this.A4 = new ObservableBoolean(false);
        this.B4 = new ObservableBoolean(false);
        this.C4 = new ObservableBoolean(false);
        this.D4 = new ObservableBoolean(false);
        this.E4 = new ObservableBoolean(false);
        this.F4 = new ObservableBoolean(false);
        this.G4 = new ObservableField<>(AppContext.f64084c.getString(R.string.video_play_mode_hq));
        this.H4 = new ObservableField<>(AppContext.f64084c.getString(R.string.video_play_mode_lq));
        this.I4 = new ObservableBoolean(false);
        this.f59456x1 = (FirmwareManager) s7.b.a(u10.a.g(), FirmwareManager.class);
        this.f59460y1 = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        this.M1 = (HomeRepository) s7.b.a(u10.a.g(), HomeRepository.class);
    }

    private boolean Q() {
        p20.a<CharSequence> value = this.f59434p.getValue();
        return (value == null ? null : value.c()) instanceof SpannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t S(CameraComponent cameraComponent) throws Exception {
        return cameraComponent.isSupportPatrol() ? ze0.q.h0(Boolean.valueOf(this.V2.L())) : ze0.q.h0(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(io.reactivex.disposables.b bVar) throws Exception {
        this.X.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U() throws Exception {
        this.X.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(Throwable th2) throws Exception {
        this.M.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(CameraComponent cameraComponent) throws Exception {
        this.f59419b1.set(!cameraComponent.isSupportSmartLightNight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X(LifecycleOwner lifecycleOwner, String str) {
        this.f59442r = str;
        this.f59434p.setValue(new p20.a<>(""));
        D();
        C();
        if (this.f59442r != null) {
            NightVisionRepository nightVisionRepository = this.f59457x2;
            if (nightVisionRepository != null) {
                this.B.removeSource(nightVisionRepository.i1());
                this.H.removeSource(this.f59457x2.h1());
            }
            FloodLightSettingRepository floodLightSettingRepository = this.f59461y2;
            if (floodLightSettingRepository != null) {
                this.B.removeSource(floodLightSettingRepository.u2());
                this.H.removeSource(this.f59461y2.v2());
            }
            d0(lifecycleOwner);
            this.f59450v2 = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f59442r, CommonCameraRepository.class);
            this.f59420b2 = (MotionDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f59442r, MotionDetectionRepository.class);
            this.f59437p2 = (DetectionSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f59442r, DetectionSettingRepository.class);
            this.f59436p1 = (FirmwareRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f59442r, FirmwareRepository.class);
            this.f59428i2 = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f59442r, CameraSettingRepository.class);
            this.f59457x2 = (NightVisionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f59442r, NightVisionRepository.class);
            this.f59461y2 = (FloodLightSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f59442r, FloodLightSettingRepository.class);
            this.V2 = (PatrolModeRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f59442r, PatrolModeRepository.class);
            this.f59438p3 = (QuickRespRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f59442r, QuickRespRepository.class);
            this.f59451v3 = (LiveViewSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f59442r, LiveViewSettingRepository.class);
            this.f59417a.c(this.f59450v2.V1().M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.j6
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59555a.W((CameraComponent) obj);
                }
            }));
            ALCameraDevice cameraDevice = TPIoTClientManager.Y0(this.f59442r).getCameraDevice();
            this.f59453w.setValue(Boolean.valueOf(cameraDevice != null && cameraDevice.isUserRoleTypeDevice()));
            MediatorLiveData<Integer> mediatorLiveData = this.H;
            MutableLiveData<Integer> mutableLiveDataH1 = this.f59457x2.h1();
            final MediatorLiveData<Integer> mediatorLiveData2 = this.H;
            Objects.requireNonNull(mediatorLiveData2);
            mediatorLiveData.addSource(mutableLiveDataH1, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.play.k6
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    mediatorLiveData2.postValue((Integer) obj);
                }
            });
            MediatorLiveData<Integer> mediatorLiveData3 = this.H;
            MutableLiveData<Integer> mutableLiveDataV2 = this.f59461y2.v2();
            final MediatorLiveData<Integer> mediatorLiveData4 = this.H;
            Objects.requireNonNull(mediatorLiveData4);
            mediatorLiveData3.addSource(mutableLiveDataV2, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.play.k6
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    mediatorLiveData4.postValue((Integer) obj);
                }
            });
            if (cameraDevice != null) {
                Z(cameraDevice.getCameraComponent(), lifecycleOwner);
            }
            if (com.tplink.iot.Utils.iot.m.K(str)) {
                MediatorLiveData<WhiteLampStatus> mediatorLiveData5 = this.B;
                MutableLiveData<WhiteLampStatus> mutableLiveDataU2 = this.f59461y2.u2();
                MediatorLiveData<WhiteLampStatus> mediatorLiveData6 = this.B;
                Objects.requireNonNull(mediatorLiveData6);
                mediatorLiveData5.addSource(mutableLiveDataU2, new l6(mediatorLiveData6));
            }
            if (com.tplink.iot.Utils.iot.m.L(str)) {
                MediatorLiveData<WhiteLampStatus> mediatorLiveData7 = this.B;
                MutableLiveData<WhiteLampStatus> mutableLiveDataI1 = this.f59457x2.i1();
                MediatorLiveData<WhiteLampStatus> mediatorLiveData8 = this.B;
                Objects.requireNonNull(mediatorLiveData8);
                mediatorLiveData7.addSource(mutableLiveDataI1, new l6(mediatorLiveData8));
                return;
            }
        } else {
            this.f59420b2 = null;
            this.f59428i2 = null;
            this.f59436p1 = null;
            this.f59453w.setValue(Boolean.FALSE);
        }
        c0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Y(String str, int i11, x40.f fVar) {
        String str2 = fVar != null ? (String) ((Pair) fVar.b()).second : "";
        String strP0 = r10.d.H0().p0(str, i11);
        if (TextUtils.isEmpty(str2) || TextUtils.equals(strP0, str2)) {
            return;
        }
        if (!TextUtils.isEmpty(strP0)) {
            a80.d.s(strP0);
        }
        r10.d.H0().T1(str, i11, str2);
    }

    private void d0(LifecycleOwner lifecycleOwner) {
        if (this.V2 == null) {
            return;
        }
        this.L.setValue(Boolean.FALSE);
        this.L.removeSource(this.V2.O());
        for (int i11 = 1; i11 <= 8; i11++) {
            this.V2.T(i11).removeObservers(lifecycleOwner);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0(LifecycleOwner lifecycleOwner, final String str) {
        for (final int i11 = 1; i11 <= 8; i11++) {
            this.V2.T(i11).observe(lifecycleOwner, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.play.m6
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    VideoPlayViewModel.Y(str, i11, (x40.f) obj);
                }
            });
        }
    }

    public void B(String str) {
        if (str == null || this.f59432o.contains(str)) {
            return;
        }
        this.f59432o.add(str);
    }

    public void C() {
        if (this.f59442r != null && !this.f59439p4.get() && this.f59432o.contains(this.f59442r)) {
            int iD = r10.d.H0().d(this.f59442r + "_CLOSE_RSSI_HIT", 0);
            long jE = r10.d.H0().e(this.f59442r + "_CLOSE_RSSI_TIME", 0L);
            if (iD == 0) {
                this.f59429k.set(true);
                return;
            } else if (iD < 3 && System.currentTimeMillis() - jE > 86400000) {
                this.f59429k.set(true);
                return;
            }
        }
        this.f59429k.set(false);
    }

    public void D() {
        boolean z11 = false;
        if (this.f59442r == null || this.f59439p4.get()) {
            this.f59426i.set(false);
            return;
        }
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(this.f59442r).getCameraDevice();
        ObservableBoolean observableBoolean = this.f59426i;
        if (cameraDevice != null && cameraDevice.isLocalOnly()) {
            z11 = true;
        }
        observableBoolean.set(z11);
    }

    public ze0.q<Boolean> E() {
        CommonCameraRepository commonCameraRepository = this.f59450v2;
        return (commonCameraRepository == null || this.V2 == null) ? ze0.q.h0(Boolean.FALSE) : commonCameraRepository.V1().P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.play.h6
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f59539a.S((CameraComponent) obj);
            }
        });
    }

    public void F(String str) {
        if (str != null) {
            int iD = r10.d.H0().d(str + "_CLOSE_RSSI_HIT", 0);
            r10.d.H0().i(str + "_CLOSE_RSSI_HIT", iD + 1);
            r10.d.H0().j(str + "_CLOSE_RSSI_TIME", System.currentTimeMillis());
        }
    }

    public void G() {
        if (Q()) {
            this.f59434p.setValue(new p20.a<>(""));
        }
    }

    public void H() {
        ze0.q<Boolean> qVarH0 = this.V2.h0(false);
        final MutableLiveData<Boolean> mutableLiveData = this.M;
        Objects.requireNonNull(mutableLiveData);
        this.f59417a.c(qVarH0.G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.d6
            @Override // df0.g
            public final void accept(Object obj) {
                mutableLiveData.postValue((Boolean) obj);
            }
        }).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.e6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59513a.T((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.play.f6
            @Override // df0.a
            public final void run() throws Exception {
                this.f59521a.U();
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.g6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59530a.V((Throwable) obj);
            }
        }).L0());
    }

    public boolean I(String str) {
        return str != null && this.f59432o.contains(str);
    }

    public ze0.q<Boolean> J() {
        CameraSettingRepository cameraSettingRepository = this.f59428i2;
        return (cameraSettingRepository == null || this.f59450v2 == null || this.f59442r == null || this.f59437p2 == null) ? ze0.q.h0(Boolean.FALSE) : (cameraSettingRepository.L0() || !this.f59428i2.I0()) ? this.f59450v2.V1().P(new a()) : ze0.q.h0(Boolean.TRUE);
    }

    public DeviceModel K() {
        ALCameraDevice aLCameraDevice = (ALCameraDevice) TPIoTClientManager.W0(this.f59442r);
        if (aLCameraDevice != null) {
            return DeviceModel.fromValue(aLCameraDevice.getDeviceModel());
        }
        return null;
    }

    public LiveData<p20.a<String>> L() {
        return this.f59418b;
    }

    public LiveData<p20.a<Boolean>> M() {
        return this.f59421c;
    }

    public Stack<com.tplink.libbaseui.base.utils.o> N() {
        return this.Q;
    }

    public LiveData<p20.a<String>> O() {
        return this.f59422d;
    }

    public boolean P(String str) {
        return ((CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, CommonCameraRepository.class)).isHttpTMPAvailable();
    }

    public boolean R() {
        return wb0.b.i(getApplication()) && wb0.b.h(getApplication());
    }

    public void Z(CameraComponent cameraComponent, LifecycleOwner lifecycleOwner) {
        LiveViewSettingRepository liveViewSettingRepository;
        if (TextUtils.isEmpty(this.f59442r) || cameraComponent == null || (liveViewSettingRepository = this.f59451v3) == null) {
            return;
        }
        liveViewSettingRepository.z(cameraComponent).G(new b(cameraComponent, lifecycleOwner)).L0();
    }

    public void a0(String str) {
        this.f59422d.postValue(new p20.a<>(str));
    }

    public void b0() {
        io.reactivex.disposables.b bVar = this.V1;
        if (bVar != null) {
            bVar.dispose();
        }
        this.V1 = this.f59460y1.B2(R()).L0();
    }

    public void c0() {
        String str = this.f59442r;
        if (str == null || this.f59436p1 == null) {
            this.f59449v1.set(false);
            return;
        }
        g20.m mVarY = this.f59456x1.y(str);
        if (mVarY != null) {
            this.f59449v1.set(mVarY.e());
        }
    }

    public void e0(String str) {
        if (str != null) {
            this.f59432o.remove(str);
        }
        this.f59429k.set(false);
    }

    public void f0() {
        this.M1.u();
    }

    public void g0(String str) {
        this.f59418b.setValue(new p20.a<>(str));
    }

    public void h0(boolean z11) {
        if (this.f59439p4.get() != z11) {
            this.f59439p4.set(z11);
        }
    }

    public void i0(boolean z11) {
        if (this.f59439p4.get() != z11) {
            this.f59439p4.set(z11);
            this.f59421c.setValue(new p20.a<>(Boolean.valueOf(z11)));
        }
    }

    public void j0(final LifecycleOwner lifecycleOwner) {
        this.f59444s.observe(lifecycleOwner, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.play.i6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f59548a.X(lifecycleOwner, (String) obj);
            }
        });
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f59417a.dispose();
        io.reactivex.disposables.b bVar = this.V1;
        if (bVar != null) {
            bVar.dispose();
        }
    }
}

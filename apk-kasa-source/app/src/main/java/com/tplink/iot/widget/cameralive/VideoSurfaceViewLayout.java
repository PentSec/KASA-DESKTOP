package com.tplink.iot.widget.cameralive;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.Observable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableLong;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import com.tplink.iot.Utils.iot.m;
import com.tplink.iot.Utils.l;
import com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.play.l6;
import com.tplink.iot.viewmodel.ipcamera.play.x0;
import com.tplink.iot.widget.cameralive.VideoSurfaceViewLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libmediaapi.common.apicallback.SimpleStreamNotificationCallback;
import com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import com.tplink.libtapocameraapi.repo.AntiTheftRepository;
import com.tplink.libtapocameraapi.repo.BatteryCamAlarmSettingRepository;
import com.tplink.libtapocameraapi.repo.BatterySettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.FloodLightSettingRepository;
import com.tplink.libtapocameraapi.repo.LensMaskRepository;
import com.tplink.libtapocameraapi.repo.NightVisionRepository;
import com.tplink.libtapocameraapi.repo.PatrolModeRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.AntiTheftStatus;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.SirenStatusResult;
import com.tplink.libtapocameranetwork.model.WhiteLampStatus;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpappcommonmedia.exception.MediaException;
import com.tplink.libtpcommonstream.stream.control.notification.DeviceLockedInfo;
import com.tplink.libtpcommonstream.stream.control.notification.WhiteLampInfo;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import g80.i;
import io.reactivex.subjects.PublishSubject;
import java.math.BigDecimal;
import java.util.Formatter;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import z70.o;
import z70.p;
import ze0.q;
import ze0.t;

/* JADX INFO: loaded from: classes6.dex */
public class VideoSurfaceViewLayout extends FrameLayout implements StreamDisplayCommonCallback, LifecycleObserver {
    private final ObservableBoolean A;
    private long A4;
    private final ObservableBoolean B;
    private long B4;
    private int C4;
    private boolean D4;
    private boolean E4;
    private String F4;
    private final View.OnLongClickListener G4;
    private final ObservableBoolean H;
    private final View.OnClickListener H4;
    private final ObservableBoolean I;
    private g I4;
    private final ObservableBoolean L;
    private final ObservableBoolean M;
    private final ObservableField<String> M1;
    private final ObservableField<String> P;
    private final ObservableBoolean Q;
    private final ObservableField<String> V1;
    LensMaskRepository V2;
    private final ObservableField<String> W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f63107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ALCameraDevice f63108b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private final ObservableBoolean f63109b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private final ObservableField<String> f63110b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    AtomicBoolean f63111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f63112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f63113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f63114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f63115g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private io.reactivex.disposables.a f63116i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private final ObservableField<String> f63117i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private PublishSubject<Integer> f63118i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private io.reactivex.disposables.a f63119k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    PatrolModeRepository f63120m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    FloodLightSettingRepository f63121n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private io.reactivex.disposables.b f63122o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    MediatorLiveData<WhiteLampStatus> f63123o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    io.reactivex.disposables.b f63124p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final ObservableField<String> f63125p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private final ObservableBoolean f63126p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private PublishSubject<String> f63127p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    CommonCameraRepository f63128p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    BatterySettingRepository f63129p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    io.reactivex.disposables.b f63130q;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    MediatorLiveData<Boolean> f63131q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f63132r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    MediatorLiveData<Integer> f63133r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ViewVideoSurfaceLayoutBinding f63134s;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    MediatorLiveData<Integer> f63135s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    MediatorLiveData<Boolean> f63136t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    MediatorLiveData<String> f63137u4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private LifecycleOwner f63138v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private final ObservableBoolean f63139v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private PublishSubject<String> f63140v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    NightVisionRepository f63141v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    BatteryCamAlarmSettingRepository f63142v4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ObservableBoolean f63143w;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    MediatorLiveData<SirenStatusResult> f63144w4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ObservableBoolean f63145x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private final ObservableBoolean f63146x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private PublishSubject<String> f63147x2;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    Animation f63148x4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final ObservableBoolean f63149y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private final ObservableBoolean f63150y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private Observable.OnPropertyChangedCallback f63151y2;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    AntiTheftRepository f63152y4;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ObservableBoolean f63153z;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    MediatorLiveData<AntiTheftStatus> f63154z4;

    class a extends Observable.OnPropertyChangedCallback {
        a() {
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable observable, int i11) {
            VideoSurfaceViewLayout.this.P.set(p.a(((ObservableLong) observable).get()));
        }
    }

    class b implements df0.g<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ NightVisionRepository f63156a;

        b(NightVisionRepository nightVisionRepository) {
            this.f63156a = nightVisionRepository;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            this.f63156a.l1().L0();
        }
    }

    class c implements df0.g<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FloodLightSettingRepository f63158a;

        c(FloodLightSettingRepository floodLightSettingRepository) {
            this.f63158a = floodLightSettingRepository;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            this.f63158a.p2().L0();
        }
    }

    class d implements df0.g<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WhiteLampStatus f63160a;

        d(WhiteLampStatus whiteLampStatus) {
            this.f63160a = whiteLampStatus;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            VideoSurfaceViewLayout.this.M1.set(y.f((int) (((long) this.f63160a.getRestTime().intValue()) - l11.longValue())));
            if (l11.longValue() == this.f63160a.getRestTime().intValue()) {
                VideoSurfaceViewLayout.this.f63139v1.set(false);
                if (m.K(VideoSurfaceViewLayout.this.f63107a)) {
                    FloodLightSettingRepository floodLightSettingRepository = VideoSurfaceViewLayout.this.f63121n4;
                    if (floodLightSettingRepository != null) {
                        floodLightSettingRepository.p2().L0();
                        return;
                    }
                    return;
                }
                NightVisionRepository nightVisionRepository = VideoSurfaceViewLayout.this.f63141v3;
                if (nightVisionRepository != null) {
                    nightVisionRepository.l1().L0();
                }
            }
        }
    }

    class e implements df0.g<Long> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            if (m.K(VideoSurfaceViewLayout.this.f63107a)) {
                VideoSurfaceViewLayout.this.f63121n4.p2().L0();
            } else {
                VideoSurfaceViewLayout.this.f63141v3.l1().L0();
            }
            qb0.a.d("VideoSurfaceViewLayout", "load every 30s");
        }
    }

    class f extends SimpleStreamNotificationCallback {
        f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(View view) {
            ((Activity) VideoSurfaceViewLayout.this.getContext()).finish();
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamNotificationCallback, com.tplink.libmediaapi.common.apicallback.StreamNotificationCallback
        public void onReceiveDeviceLockedInfo(String str, DeviceLockedInfo deviceLockedInfo) {
            VideoSurfaceViewLayout.this.G0();
            if (VideoSurfaceViewLayout.this.getContext() instanceof Activity) {
                com.tplink.iot.viewmodel.home.m.h((Activity) VideoSurfaceViewLayout.this.getContext(), deviceLockedInfo.getEventMessage(), new TPMaterialDialogV2.d() { // from class: com.tplink.iot.widget.cameralive.a
                    @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
                    public final void onClick(View view) {
                        this.f63164a.b(view);
                    }
                });
            }
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamNotificationCallback, com.tplink.libmediaapi.common.apicallback.StreamNotificationCallback
        public void onReceiveLensMaskInfo(String str, boolean z11) {
            VideoSurfaceViewLayout.this.R0(z11);
            LensMaskRepository lensMaskRepository = VideoSurfaceViewLayout.this.V2;
            if (lensMaskRepository != null) {
                lensMaskRepository.c0().postValue(Boolean.valueOf(z11));
            }
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamNotificationCallback, com.tplink.libmediaapi.common.apicallback.StreamNotificationCallback
        public void onReceiveWhiteLampInfo(String str, WhiteLampInfo whiteLampInfo) {
            super.onReceiveWhiteLampInfo(str, whiteLampInfo);
            qb0.a.d("VideoSurfaceViewLayout", "signal ::" + whiteLampInfo.getStatus());
            if (m.K(str)) {
                FloodLightSettingRepository floodLightSettingRepository = VideoSurfaceViewLayout.this.f63121n4;
                if (floodLightSettingRepository != null) {
                    floodLightSettingRepository.p2().L0();
                }
            } else {
                NightVisionRepository nightVisionRepository = VideoSurfaceViewLayout.this.f63141v3;
                if (nightVisionRepository != null) {
                    nightVisionRepository.h1().postValue(Integer.valueOf(whiteLampInfo.getStatus()));
                }
            }
            VideoSurfaceViewLayout.this.U0(whiteLampInfo.getStatus());
            if (VideoSurfaceViewLayout.this.I4 != null) {
                VideoSurfaceViewLayout.this.I4.b();
            }
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamNotificationCallback, com.tplink.libmediaapi.common.apicallback.StreamNotificationCallback
        public void onStreamBitrateChange(String str, int i11, int i12) {
            qb0.a.f("VideoSurfaceViewLayout", "onStreamBitrateChange, bitrate " + i11 + " reason " + i12);
            if (i12 != 0 || VideoSurfaceViewLayout.this.f63147x2 == null) {
                return;
            }
            VideoSurfaceViewLayout.this.f63147x2.onNext(str);
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamNotificationCallback, com.tplink.libmediaapi.common.apicallback.StreamNotificationCallback
        public void onStreamResolutionChange(String str, String str2) {
            qb0.a.f("VideoSurfaceViewLayout", "onStreamResolutionChange: " + str2);
            if (VideoSurfaceViewLayout.this.f63140v2 != null) {
                VideoSurfaceViewLayout.this.f63140v2.onNext(str2);
            }
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamNotificationCallback, com.tplink.libmediaapi.common.apicallback.StreamNotificationCallback
        public void updatePatrolAction(String str, boolean z11) {
            VideoSurfaceViewLayout.this.f63120m4 = (PatrolModeRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, PatrolModeRepository.class);
            VideoSurfaceViewLayout.this.f63120m4.O().postValue(Boolean.valueOf(z11));
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamNotificationCallback, com.tplink.libmediaapi.common.apicallback.StreamNotificationCallback
        public void updatePatrolPoint(String str, int i11) {
            VideoSurfaceViewLayout.this.f63120m4 = (PatrolModeRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, PatrolModeRepository.class);
            int iM = VideoSurfaceViewLayout.this.f63120m4.M(i11);
            if (iM < 1 || iM > 8) {
                return;
            }
            LiveMediaAPI.snapshot(str, VideoSurfaceViewLayout.this.f63120m4.T(iM));
        }
    }

    public interface g {
        void a();

        void b();
    }

    public VideoSurfaceViewLayout(@NonNull Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A0(Long l11) throws Exception {
        this.f63143w.set(false);
        this.f63145x.set(false);
        this.f63111c.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B0(Long l11) throws Exception {
        this.f63143w.set(false);
        this.f63145x.set(true);
        this.f63111c.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C0(com.tplink.libtpmediaother.database.model.c cVar) {
        this.F4 = vv.d.a(cVar.j());
        qb0.a.d("PreviewLog", "VideoSurfaceViewLayout updateLensMaskScreen-- preImageUri=" + this.F4);
    }

    private void F0() {
        if (this.A4 == 0) {
            return;
        }
        n40.a.a(this.f63107a, new w70.a() { // from class: iz.c0
            @Override // w70.a
            public final void a(Object obj) {
                this.f79644a.n0((BitStreamType) obj);
            }
        });
    }

    private void J0(@StringRes int i11) {
        TSnackbar.x((Activity) getContext(), i11, -1).O();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void M0(Context context) {
        if (context instanceof LifecycleOwner) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
            this.f63138v = lifecycleOwner;
            lifecycleOwner.getLifecycle().addObserver(this);
            this.f63136t4.observe(this.f63138v, new Observer() { // from class: iz.k
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f79657a.s0((Boolean) obj);
                }
            });
            this.f63133r4.observe(this.f63138v, new Observer() { // from class: iz.m
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f79659a.t0((Integer) obj);
                }
            });
            this.f63135s4.observe(this.f63138v, new Observer() { // from class: iz.n
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f79660a.u0((Integer) obj);
                }
            });
            MediatorLiveData<String> mediatorLiveData = this.f63137u4;
            LifecycleOwner lifecycleOwner2 = this.f63138v;
            final ObservableField<String> observableField = this.f63117i1;
            Objects.requireNonNull(observableField);
            mediatorLiveData.observe(lifecycleOwner2, new Observer() { // from class: iz.o
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    observableField.set((String) obj);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"CheckResult"})
    private void N0(Context context) {
        if (context instanceof LifecycleOwner) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
            this.f63138v = lifecycleOwner;
            lifecycleOwner.getLifecycle().addObserver(this);
            this.f63131q4.observe(this.f63138v, new Observer() { // from class: iz.d
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f79645a.w0((Boolean) obj);
                }
            });
        }
    }

    private String O(float f11) {
        Formatter formatter = new Formatter();
        formatter.format("%.1f", Float.valueOf(f11));
        return formatter.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void O0(Context context) {
        if (context instanceof LifecycleOwner) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
            this.f63138v = lifecycleOwner;
            lifecycleOwner.getLifecycle().addObserver(this);
            this.f63144w4.observe(this.f63138v, new Observer() { // from class: iz.h
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f79652a.y0((SirenStatusResult) obj);
                }
            });
            this.f63123o4.observe(this.f63138v, new Observer() { // from class: iz.i
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f79654a.z0((WhiteLampStatus) obj);
                }
            });
        }
    }

    private void P0() {
        qb0.a.d("VideoSurfaceViewLayout", getLogPrefix() + "switchCameraLockedErrorStatus");
        this.f63143w.get();
        this.f63116i.c(q.f1(10L, TimeUnit.MILLISECONDS).R0(jf0.a.c()).o0(bf0.a.a()).M0(new df0.g() { // from class: iz.d0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f79646a.A0((Long) obj);
            }
        }));
        this.B4 = System.currentTimeMillis();
        F0();
    }

    private void Q0(boolean z11) {
        qb0.a.d("VideoSurfaceViewLayout", getLogPrefix() + "switchErrorStatus: " + z11);
        if (!z11) {
            this.f63143w.set(true);
            this.f63145x.set(false);
            H0();
            return;
        }
        this.f63143w.get();
        this.f63116i.c(q.f1(10L, TimeUnit.MILLISECONDS).R0(jf0.a.c()).o0(bf0.a.a()).M0(new df0.g() { // from class: iz.e0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f79648a.B0((Long) obj);
            }
        }));
        qb0.a.f("VideoSurfaceViewLayout", Log.getStackTraceString(new RuntimeException("switchErrorStatus")));
        this.B4 = System.currentTimeMillis();
        F0();
        this.f63119k.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R0(boolean z11) {
        if (this.A.get() == z11) {
            return;
        }
        qb0.a.d("VideoSurfaceViewLayout", getLogPrefix() + "switchLensMaskStatus: " + z11);
        this.A.set(z11);
        if (z11) {
            G0();
        } else {
            this.f63143w.set(true);
            this.f63145x.set(false);
            H0();
        }
        V0(z11);
        if (this.V2 == null) {
            U();
            if (this.V2 == null) {
                return;
            }
        }
        if (i.c(this.V2.c0(), Boolean.valueOf(z11))) {
            this.V2.c0().postValue(this.V2.c0().getValue());
        } else {
            this.V2.c0().postValue(Boolean.valueOf(z11));
        }
    }

    private void S0(boolean z11) {
        if (this.f63145x.get() || this.f63143w.get() != z11) {
            this.f63145x.set(false);
            this.f63143w.set(z11);
            qb0.a.d("VideoSurfaceViewLayout", getLogPrefix() + "switchLoadingStatus: " + z11);
            if (z11) {
                return;
            }
            if (this.f63138v.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                LiveMediaAPI.muteVolume(this.f63107a, !this.f63112d);
            }
            LiveMediaAPI.stopKeepDoubleTalk(this.f63107a);
            this.f63134s.executePendingBindings();
            this.A4 = System.currentTimeMillis();
            this.C4 = LiveMediaAPI.getConnectType(this.f63107a);
        }
    }

    private void T() {
        String str = this.f63107a;
        this.f63108b = str == null ? null : TPIoTClientManager.Y0(str).getCameraDevice();
        S();
        U();
        V();
        Q();
        W();
        R();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U0(int i11) {
        if (i11 == 0) {
            this.f63134s.F(R.mipmap.whitelamp_off);
        } else if (i11 == 1) {
            this.f63134s.F(R.mipmap.whitelamp_on);
        }
    }

    private void V() {
        ALCameraDevice aLCameraDevice = this.f63108b;
        if (aLCameraDevice != null) {
            this.Q.set(aLCameraDevice.isCameraLocked());
        }
    }

    private void V0(boolean z11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("VideoSurfaceViewLayout updateLensMaskScreen-- url=");
        final String str = "preview_url_privacy_mode";
        sb2.append("preview_url_privacy_mode");
        qb0.a.d("PreviewLog", sb2.toString());
        o.p(this.f63107a, new h80.b() { // from class: iz.e
            @Override // h80.b
            public final void a(Object obj) {
                this.f79647a.C0((com.tplink.libtpmediaother.database.model.c) obj);
            }
        });
        if (!z11) {
            if ("preview_url_privacy_mode".equals(this.F4)) {
                qb0.a.d("PreviewLog", "VideoSurfaceViewLayout setPreImageUrl-- url is null");
                o.F(this.f63107a, new h80.b() { // from class: iz.g
                    @Override // h80.b
                    public final void a(Object obj) {
                        ((com.tplink.libtpmediaother.database.model.c) obj).y(null);
                    }
                });
                return;
            }
            return;
        }
        qb0.a.d("PreviewLog", "VideoSurfaceViewLayout setPreImageUrl-- url=preview_url_privacy_mode");
        o.F(this.f63107a, new h80.b() { // from class: iz.f
            @Override // h80.b
            public final void a(Object obj) {
                ((com.tplink.libtpmediaother.database.model.c) obj).y(str);
            }
        });
    }

    private void X() {
        PublishSubject<Integer> publishSubject = this.f63118i2;
        if (publishSubject != null) {
            this.f63116i.c(publishSubject.o0(bf0.a.a()).N0(new df0.g() { // from class: iz.b
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f79642a.f0((Integer) obj);
                }
            }, new df0.g() { // from class: iz.c
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    VideoSurfaceViewLayout.g0((Throwable) obj);
                }
            }));
        }
    }

    private boolean a0() {
        String str = this.f63107a;
        ALCameraDevice cameraDevice = str == null ? null : TPIoTClientManager.Y0(str).getCameraDevice();
        return cameraDevice != null && cameraDevice.isUserRoleTypeDevice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t b0(CameraComponent cameraComponent) throws Exception {
        return cameraComponent.getComponent(ComponentType.LEN_MASK) == 2 ? this.V2.N(Boolean.FALSE) : this.V2.T(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0(Throwable th2) throws Exception {
        R0(true);
        qb0.a.f("VideoSurfaceViewLayout", getLogPrefix() + Log.getStackTraceString(th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e0(CameraComponent cameraComponent) throws Exception {
        if (cameraComponent.isSupportAntiTheft()) {
            AntiTheftRepository antiTheftRepository = (AntiTheftRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(TPIoTClientManager.Y0(this.f63107a), AntiTheftRepository.class);
            this.f63152y4 = antiTheftRepository;
            MediatorLiveData<AntiTheftStatus> mediatorLiveData = this.f63154z4;
            MutableLiveData<AntiTheftStatus> mutableLiveDataJ = antiTheftRepository.J();
            final MediatorLiveData<AntiTheftStatus> mediatorLiveData2 = this.f63154z4;
            Objects.requireNonNull(mediatorLiveData2);
            mediatorLiveData.addSource(mutableLiveDataJ, new Observer() { // from class: iz.j
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    mediatorLiveData2.postValue((AntiTheftStatus) obj);
                }
            });
            L0(getContext());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f0(Integer num) throws Exception {
        if (num.equals(-1)) {
            Q0(false);
        }
    }

    private String getLogPrefix() {
        return "ItemPosition: " + this.f63132r + ",DeviceIdMD5: " + this.f63107a + SSLClient.WHITE_SPACE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h0(View view) {
        Q0(false);
        uo.f.x(this.f63107a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i0(View view) {
        Q0(false);
        uo.f.x(this.f63107a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j0(View view) {
        Q0(false);
        uo.f.x(this.f63107a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k0(View view) {
        if (!m.K(this.f63107a)) {
            NightVisionRepository nightVisionRepository = this.f63141v3;
            if (nightVisionRepository != null) {
                nightVisionRepository.p1().L0();
                g gVar = this.I4;
                if (gVar != null) {
                    gVar.a();
                    return;
                }
                return;
            }
            return;
        }
        if (this.f63121n4.v2().getValue() != null) {
            if (this.f63121n4.v2().getValue().intValue() == 1) {
                this.f63121n4.y2().C();
            } else {
                this.f63121n4.B2().L0();
            }
            g gVar2 = this.I4;
            if (gVar2 != null) {
                gVar2.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0(Context context, View view) {
        if (a0()) {
            Toast.makeText(context, R.string.camera_share_tip_no_permission, 0).show();
        } else {
            P();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(Context context, View view) {
        ALCameraDevice aLCameraDevice = this.f63108b;
        if (aLCameraDevice != null) {
            com.tplink.iot.viewmodel.home.m.g((Activity) context, aLCameraDevice.getLockMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n0(BitStreamType bitStreamType) {
        double d11 = (this.B4 - this.A4) / 1000.0d;
        int connectType = LiveMediaAPI.getConnectType(this.f63107a);
        if (connectType == -1) {
            connectType = this.C4;
        }
        ALCameraDevice aLCameraDevice = this.f63108b;
        uo.f.p(this.f63107a, d11, bitStreamType, l.a(connectType), this.f63149y.get(), this.M.get(), (aLCameraDevice == null || aLCameraDevice.getCameraComponent() == null || !this.f63108b.getCameraComponent().isSupportVideoQuality() || TextUtils.isEmpty(this.W.get())) ? "" : this.W.get());
        this.A4 = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean o0(View view) {
        performLongClick();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0(View view) {
        performClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q0(BitStreamType bitStreamType) {
        LiveMediaAPI.startLiveStreamDisplay(this.f63107a, this.f63134s.f38795g, bitStreamType);
        LiveMediaAPI.setOnSurfaceClickListener(this.f63107a, this.H4);
        LiveMediaAPI.setOnSurfaceLongClickListener(this.f63107a, this.G4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0(AntiTheftStatus antiTheftStatus) {
        if (antiTheftStatus.getStatus() == null || antiTheftStatus.getStatus().intValue() != 1) {
            this.f63150y1.set(false);
        } else {
            this.f63150y1.set(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s0(Boolean bool) {
        this.f63109b1.set(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t0(Integer num) {
        this.f63134s.e(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u0(Integer num) {
        this.f63134s.d(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v0(Long l11) throws Exception {
        H0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w0(Boolean bool) {
        if (org.apache.commons.lang.b.d(bool)) {
            R0(bool.booleanValue());
        } else if (bool != null && this.A.get() != bool.booleanValue()) {
            this.A.set(false);
            this.f63145x.set(false);
            this.f63143w.set(true);
            this.B.set(true);
            V0(false);
            ALCameraDevice aLCameraDevice = this.f63108b;
            if (aLCameraDevice != null) {
                aLCameraDevice.isSubDevice();
            }
            this.f63116i.c(q.f1(3000, TimeUnit.MILLISECONDS).R0(jf0.a.c()).o0(bf0.a.a()).M0(new df0.g() { // from class: iz.a0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f79641a.v0((Long) obj);
                }
            }));
        }
        if (m.L(this.f63107a)) {
            q.f1(1L, TimeUnit.SECONDS).M0(new b((NightVisionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(TPIoTClientManager.Y0(this.f63107a), NightVisionRepository.class)));
        }
        if (m.K(this.f63107a)) {
            q.f1(1L, TimeUnit.SECONDS).M0(new c((FloodLightSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(TPIoTClientManager.Y0(this.f63107a), FloodLightSettingRepository.class)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x0(Long l11) throws Exception {
        this.f63126p1.set(false);
        this.f63142v4.y0().L0();
        this.f63122o = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y0(SirenStatusResult sirenStatusResult) {
        this.f63126p1.set(false);
        if (OptionSwitch.isOn(sirenStatusResult.getStatus())) {
            if (this.f63122o == null) {
                this.f63122o = q.f1(sirenStatusResult.getTimeLeft(), TimeUnit.SECONDS).M0(new df0.g() { // from class: iz.z
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f79673a.x0((Long) obj);
                    }
                });
            }
        } else {
            io.reactivex.disposables.b bVar = this.f63122o;
            if (bVar != null) {
                bVar.dispose();
                this.f63122o = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z0(WhiteLampStatus whiteLampStatus) {
        if (!m.L(this.f63107a) && !m.K(this.f63107a)) {
            this.f63139v1.set(false);
            return;
        }
        if (whiteLampStatus == null || whiteLampStatus.getStatus() == null || whiteLampStatus.getRestTime() == null || whiteLampStatus.getRestTime().intValue() < 0) {
            return;
        }
        this.f63139v1.set(whiteLampStatus.getRestTime().intValue() != 0);
        U0(whiteLampStatus.getStatus().intValue());
        io.reactivex.disposables.b bVar = this.f63124p;
        if (bVar != null && !bVar.isDisposed()) {
            this.f63124p.dispose();
        }
        long jIntValue = whiteLampStatus.getRestTime().intValue();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        io.reactivex.disposables.b bVarM0 = q.f0(1L, jIntValue, 0L, 1L, timeUnit).o0(bf0.a.a()).M0(new d(whiteLampStatus));
        this.f63124p = bVarM0;
        this.f63119k.c(bVarM0);
        io.reactivex.disposables.b bVar2 = this.f63130q;
        if (bVar2 != null && !bVar2.isDisposed()) {
            this.f63130q.dispose();
        }
        io.reactivex.disposables.b bVarM02 = q.c0(20L, 20L, timeUnit).M0(new e());
        this.f63130q = bVarM02;
        this.f63119k.c(bVarM02);
        if (this.f63146x1.get()) {
            return;
        }
        LiveMediaAPI.muteAudio(this.f63107a, true);
    }

    public void G0() {
        if (TextUtils.isEmpty(this.f63107a)) {
            return;
        }
        LiveMediaAPI.stopRecord(this.f63107a);
        LiveMediaAPI.removeSteamDisplayCommonCallback(this.f63107a, this);
        ObservableLong recordDuration = LiveMediaAPI.getRecordDuration(this.f63107a);
        if (recordDuration != null) {
            recordDuration.removeOnPropertyChangedCallback(this.f63151y2);
        }
        this.f63134s.y(null);
        this.f63111c.set(false);
        qb0.a.d("VideoSurfaceViewLayout", getLogPrefix() + "pause play");
        LiveMediaAPI.stopNetworkStatics(this.f63107a);
        if (this.B.get()) {
            LiveMediaAPI.previewScreenShot(this.f63107a);
        }
        LiveMediaAPI.stopDisplay(this.f63107a);
        this.B4 = System.currentTimeMillis();
        F0();
        this.f63119k.e();
    }

    public void H0() {
        if (this.f63111c.get() || TextUtils.isEmpty(this.f63107a)) {
            return;
        }
        qb0.a.d("VideoSurfaceViewLayout", getLogPrefix() + "play");
        this.f63111c.set(true);
        qb0.a.d("VideoSurfaceViewLayout", getLogPrefix() + "registerStreamDisplayCallback");
        LiveMediaAPI.addSteamDisplayCommonCallback(this.f63107a, 0, this);
        ObservableLong recordDuration = LiveMediaAPI.getRecordDuration(this.f63107a);
        if (recordDuration != null) {
            recordDuration.addOnPropertyChangedCallback(this.f63151y2);
        }
        this.f63134s.y(LiveMediaAPI.isRecordingObservable(this.f63107a));
        LiveMediaAPI.setStreamControlNotificationCallback(this.f63107a, new f());
        n40.a.a(this.f63107a, new w70.a() { // from class: iz.w
            @Override // w70.a
            public final void a(Object obj) {
                this.f79671a.q0((BitStreamType) obj);
            }
        });
        W();
    }

    public void I0() {
        this.f63146x1.set(false);
    }

    public void K0() {
        if (TextUtils.isEmpty(this.f63107a)) {
            return;
        }
        G0();
        qb0.a.d("VideoSurfaceViewLayout", getLogPrefix() + "stop play");
        LiveMediaAPI.commitNatStatistics(this.f63107a);
        List<Object> listCommitModifyStatistics = LiveMediaAPI.commitModifyStatistics(this.f63107a);
        if (listCommitModifyStatistics == null || listCommitModifyStatistics.isEmpty()) {
            return;
        }
        uo.d.a(this.f63107a, listCommitModifyStatistics);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void L0(Context context) {
        if (context instanceof LifecycleOwner) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
            this.f63138v = lifecycleOwner;
            lifecycleOwner.getLifecycle().addObserver(this);
            this.f63154z4.observe(this.f63138v, new Observer() { // from class: iz.b0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f79643a.r0((AntiTheftStatus) obj);
                }
            });
        }
    }

    public void P() {
        this.f63116i.c(this.f63128p3.V1().P(new df0.l() { // from class: iz.v
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f79670a.b0((CameraComponent) obj);
            }
        }).o0(bf0.a.a()).N0(new df0.g() { // from class: iz.x
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                VideoSurfaceViewLayout.c0((Boolean) obj);
            }
        }, new df0.g() { // from class: iz.y
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f79672a.d0((Throwable) obj);
            }
        }));
    }

    public void Q() {
        if (this.f63107a == null) {
            return;
        }
        BatteryCamAlarmSettingRepository batteryCamAlarmSettingRepository = this.f63142v4;
        if (batteryCamAlarmSettingRepository != null) {
            this.f63144w4.removeSource(batteryCamAlarmSettingRepository.f65917r);
        }
        BatteryCamAlarmSettingRepository batteryCamAlarmSettingRepository2 = (BatteryCamAlarmSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(TPIoTClientManager.Y0(this.f63107a), BatteryCamAlarmSettingRepository.class);
        this.f63142v4 = batteryCamAlarmSettingRepository2;
        final MediatorLiveData<SirenStatusResult> mediatorLiveData = this.f63144w4;
        MutableLiveData<SirenStatusResult> mutableLiveData = batteryCamAlarmSettingRepository2.f65917r;
        Objects.requireNonNull(mediatorLiveData);
        mediatorLiveData.addSource(mutableLiveData, new Observer() { // from class: iz.f0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                mediatorLiveData.postValue((SirenStatusResult) obj);
            }
        });
    }

    public void R() {
        if (this.f63107a == null) {
            return;
        }
        AntiTheftRepository antiTheftRepository = this.f63152y4;
        if (antiTheftRepository != null) {
            this.f63154z4.removeSource(antiTheftRepository.J());
        }
        this.f63116i.c(((CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(TPIoTClientManager.Y0(this.f63107a), CommonCameraRepository.class)).V1().G(new df0.g() { // from class: iz.g0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f79651a.e0((CameraComponent) obj);
            }
        }).L0());
    }

    public void S() {
        if (this.f63107a == null) {
            return;
        }
        BatterySettingRepository batterySettingRepository = this.f63129p4;
        if (batterySettingRepository != null) {
            this.f63137u4.removeSource(batterySettingRepository.f65938k);
            this.f63133r4.removeSource(this.f63129p4.f65937j);
            this.f63135s4.removeSource(this.f63129p4.f65939l);
            this.f63136t4.removeSource(this.f63129p4.f65935h);
        }
        BatterySettingRepository batterySettingRepository2 = (BatterySettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(TPIoTClientManager.Y0(this.f63107a), BatterySettingRepository.class);
        this.f63129p4 = batterySettingRepository2;
        final MediatorLiveData<String> mediatorLiveData = this.f63137u4;
        MutableLiveData<String> mutableLiveData = batterySettingRepository2.f65938k;
        Objects.requireNonNull(mediatorLiveData);
        mediatorLiveData.addSource(mutableLiveData, new Observer() { // from class: iz.h0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                mediatorLiveData.setValue((String) obj);
            }
        });
        final MediatorLiveData<Integer> mediatorLiveData2 = this.f63133r4;
        MutableLiveData<Integer> mutableLiveData2 = this.f63129p4.f65937j;
        Objects.requireNonNull(mediatorLiveData2);
        mediatorLiveData2.addSource(mutableLiveData2, new Observer() { // from class: iz.i0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                mediatorLiveData2.setValue((Integer) obj);
            }
        });
        final MediatorLiveData<Integer> mediatorLiveData3 = this.f63135s4;
        MutableLiveData<Integer> mutableLiveData3 = this.f63129p4.f65939l;
        Objects.requireNonNull(mediatorLiveData3);
        mediatorLiveData3.addSource(mutableLiveData3, new Observer() { // from class: iz.i0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                mediatorLiveData3.setValue((Integer) obj);
            }
        });
        MediatorLiveData<Boolean> mediatorLiveData4 = this.f63136t4;
        MutableLiveData<Boolean> mutableLiveData4 = this.f63129p4.f65935h;
        Objects.requireNonNull(mediatorLiveData4);
        mediatorLiveData4.addSource(mutableLiveData4, new x0(mediatorLiveData4));
        M0(getContext());
    }

    public void T0(boolean z11) {
        this.I.set(z11);
        if (z11) {
            return;
        }
        this.L.set(false);
    }

    public void U() {
        if (this.f63107a == null) {
            return;
        }
        LensMaskRepository lensMaskRepository = this.V2;
        if (lensMaskRepository != null) {
            this.f63131q4.removeSource(lensMaskRepository.c0());
        }
        LensMaskRepository lensMaskRepository2 = (LensMaskRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(TPIoTClientManager.Y0(this.f63107a), LensMaskRepository.class);
        this.V2 = lensMaskRepository2;
        if (i.j(lensMaskRepository2.c0())) {
            this.V2.c0().setValue(null);
        }
        MediatorLiveData<Boolean> mediatorLiveData = this.f63131q4;
        MutableLiveData<Boolean> mutableLiveDataC0 = this.V2.c0();
        MediatorLiveData<Boolean> mediatorLiveData2 = this.f63131q4;
        Objects.requireNonNull(mediatorLiveData2);
        mediatorLiveData.addSource(mutableLiveDataC0, new x0(mediatorLiveData2));
        this.f63128p3 = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(TPIoTClientManager.Y0(this.f63107a), CommonCameraRepository.class);
    }

    public void W() {
        String str = this.f63107a;
        if (str == null) {
            return;
        }
        if (!m.L(str) && !m.K(this.f63107a)) {
            this.f63139v1.set(false);
            return;
        }
        NightVisionRepository nightVisionRepository = this.f63141v3;
        if (nightVisionRepository != null) {
            this.f63123o4.removeSource(nightVisionRepository.i1());
        }
        FloodLightSettingRepository floodLightSettingRepository = this.f63121n4;
        if (floodLightSettingRepository != null) {
            this.f63123o4.removeSource(floodLightSettingRepository.u2());
        }
        this.f63141v3 = (NightVisionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(TPIoTClientManager.Y0(this.f63107a), NightVisionRepository.class);
        this.f63121n4 = (FloodLightSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(TPIoTClientManager.Y0(this.f63107a), FloodLightSettingRepository.class);
        MediatorLiveData<WhiteLampStatus> mediatorLiveData = this.f63123o4;
        MutableLiveData<WhiteLampStatus> mutableLiveDataI1 = this.f63141v3.i1();
        MediatorLiveData<WhiteLampStatus> mediatorLiveData2 = this.f63123o4;
        Objects.requireNonNull(mediatorLiveData2);
        mediatorLiveData.addSource(mutableLiveDataI1, new l6(mediatorLiveData2));
        MediatorLiveData<WhiteLampStatus> mediatorLiveData3 = this.f63123o4;
        MutableLiveData<WhiteLampStatus> mutableLiveDataU2 = this.f63121n4.u2();
        MediatorLiveData<WhiteLampStatus> mediatorLiveData4 = this.f63123o4;
        Objects.requireNonNull(mediatorLiveData4);
        mediatorLiveData3.addSource(mutableLiveDataU2, new l6(mediatorLiveData4));
        O0(getContext());
    }

    void Y(final Context context) {
        ViewVideoSurfaceLayoutBinding viewVideoSurfaceLayoutBinding = (ViewVideoSurfaceLayoutBinding) DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.view_video_surface_layout, this, true);
        this.f63134s = viewVideoSurfaceLayoutBinding;
        viewVideoSurfaceLayoutBinding.w(this.f63149y);
        this.f63134s.j(this.f63153z);
        this.f63134s.v(this.A);
        this.f63134s.t(this.f63143w);
        this.f63134s.u(this.f63145x);
        this.f63134s.i(this.I);
        this.f63134s.x(this.L);
        this.f63134s.B(this.H);
        this.f63134s.L(this.P);
        this.f63134s.q(this.M);
        this.f63134s.I(Boolean.valueOf(r10.d.H0().J0()));
        this.f63134s.O(Boolean.valueOf(r10.d.H0().c("SPEED_ICON_VISIBLE", false)));
        this.f63134s.N(this.f63125p0);
        this.f63134s.m(this.Q);
        this.f63134s.f(this.f63117i1);
        this.f63134s.l(this.f63109b1);
        this.f63134s.A(this.f63126p1);
        this.f63134s.p(this.f63150y1);
        this.f63134s.executePendingBindings();
        this.f63134s.s(this.f63139v1);
        this.f63134s.o(this.f63146x1);
        this.f63134s.G(this.M1);
        this.f63134s.K(this.V1);
        this.f63134s.h(this.f63110b2);
        if (n00.a.d(context)) {
            this.f63134s.f38788b.setLayoutDirection(1);
            this.f63134s.L.setLayoutDirection(1);
            this.f63134s.I.setLayoutDirection(1);
        }
        this.f63148x4 = AnimationUtils.loadAnimation(getContext(), R.anim.red_square_flash);
        this.f63134s.f38811r.setOnLongClickListener(this.G4);
        this.f63134s.f38811r.setOnClickListener(this.H4);
        this.f63134s.f38824z.setOnClickListener(new View.OnClickListener() { // from class: iz.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f79662a.h0(view);
            }
        });
        this.f63134s.A.setOnClickListener(new View.OnClickListener() { // from class: iz.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f79663a.i0(view);
            }
        });
        this.f63134s.f38794f.setOnClickListener(new View.OnClickListener() { // from class: iz.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f79664a.j0(view);
            }
        });
        this.f63134s.f38794f.setOnLongClickListener(this.G4);
        this.f63134s.P.setOnClickListener(new View.OnClickListener() { // from class: iz.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f79665a.k0(view);
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: iz.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f79666a.l0(context, view);
            }
        };
        View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: iz.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f79668a.m0(context, view);
            }
        };
        this.f63134s.f38813v.setOnClickListener(onClickListener);
        this.f63134s.f38817w.setOnClickListener(onClickListener);
        this.f63134s.f38799k.setOnClickListener(onClickListener2);
        this.f63114f = n00.a.d(context);
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void displayDestroy() {
        qb0.a.d("VideoSurfaceViewLayout", getLogPrefix() + "displayDestroy");
        this.f63111c.set(false);
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void displayNetworkSpeed(float f11) {
        if (this.f63114f) {
            if (f11 <= 999.9f) {
                this.f63125p0.set(O(f11) + " KB/s");
                return;
            }
            Float fValueOf = Float.valueOf(new BigDecimal(f11 / 1000.0f).setScale(1, 4).floatValue());
            this.f63125p0.set(O(fValueOf.floatValue()) + " MB/s");
            return;
        }
        if (f11 <= 999.9f) {
            this.f63125p0.set(f11 + " KB/s");
            return;
        }
        BigDecimal bigDecimal = new BigDecimal(f11 / 1000.0f);
        this.f63125p0.set(bigDecimal.setScale(1, 4) + " MB/s");
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void hideLoadingView() {
        S0(false);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onActivityResume() {
        qb0.a.d("VideoSurfaceViewLayout", getLogPrefix() + "onActivityResume");
        if (this.A.get()) {
            this.A.set(false);
        }
        S0(true);
        H0();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onActivityStop() {
        qb0.a.d("VideoSurfaceViewLayout", getLogPrefix() + "onActivityPause");
        G0();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        qb0.a.d("VideoSurfaceViewLayout", getLogPrefix() + "onAttachedToWindow");
        super.onAttachedToWindow();
        LifecycleOwner lifecycleOwner = this.f63138v;
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().addObserver(this);
        }
        this.A.set(false);
        this.B.set(false);
        this.f63145x.set(false);
        T();
        X();
        Z();
        String str = this.f63107a;
        if (str != null) {
            if (this.D4) {
                this.D4 = false;
            } else {
                uo.f.e(str);
            }
        }
        H0();
        if (!this.f63149y.get()) {
            this.f63134s.f38787a.startAnimation(this.f63148x4);
        }
        this.f63134s.f38818x.startAnimation(this.f63148x4);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        qb0.a.d("VideoSurfaceViewLayout", getLogPrefix() + "onDetachedFromWindow");
        LifecycleOwner lifecycleOwner = this.f63138v;
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().removeObserver(this);
        }
        K0();
        LensMaskRepository lensMaskRepository = this.V2;
        if (lensMaskRepository != null) {
            this.f63131q4.removeSource(lensMaskRepository.c0());
        }
        this.f63116i.e();
        this.f63119k.e();
        this.f63134s.f38787a.clearAnimation();
        this.f63134s.f38818x.clearAnimation();
        super.onDetachedFromWindow();
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void onSnapshotComplete(String str) {
        qb0.a.d("VideoSurfaceViewLayout", getLogPrefix() + "onSnapshotComplete");
        if (this.f63111c.get() && a80.d.g(str)) {
            J0(R.string.video_capture_saved);
            a80.d.D(this.f63108b, String.valueOf(System.currentTimeMillis()), str, -1);
        }
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void onStreamFinish() {
        G0();
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void onVisionScaleChanged(float f11) {
        this.f63153z.set(Float.compare(f11, 1.0f) != 0);
        if (this.f63153z.get()) {
            this.f63134s.f38818x.clearAnimation();
        } else {
            this.f63134s.f38818x.startAnimation(this.f63148x4);
        }
        qb0.a.d("VideoSurfaceViewLayout", "onVisionScaleChanged:" + this.f63153z.get());
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void playFatalException(Exception exc) {
        qb0.a.d("VideoSurfaceViewLayout", getLogPrefix() + "playFatalException:" + Log.getStackTraceString(exc));
        if ((exc instanceof MediaException) && ((MediaException) exc).getErrorCode() == -52405) {
            this.f63134s.A.setText(getContext().getString(R.string.camera_too_many_user_tip));
            if (!this.E4) {
                uo.f.E(this.f63107a);
                this.E4 = true;
            }
        } else {
            this.f63134s.A.setText(getContext().getString(R.string.live_display_error_hint));
        }
        if (this.Q.get()) {
            P0();
        } else {
            Q0(true);
        }
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void recordStart() {
        this.P.set(p.a(0L));
        J0(R.string.video_play_recording);
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void recordSuccess(int i11, String str) {
        if (i11 <= 0 || !a80.d.g(str)) {
            J0(R.string.record_error_video_damaged);
        } else {
            J0(R.string.video_recording_saved);
        }
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void relayPreviewTimeLimit(int i11) {
        qb0.a.d("VideoSurfaceViewLayout", getLogPrefix() + "relayPreviewTimeLimit");
        G0();
        Q0(true);
        this.f63118i2.onNext(Integer.valueOf(i11));
    }

    public void setDeviceIdMD5(String str) {
        this.f63107a = str;
    }

    public void setDisablePrivacyModeText(@StringRes int i11) {
        this.f63110b2.set(com.tplink.libbaseui.base.utils.q.b(i11));
    }

    public void setFullScreen(boolean z11) {
        this.M.set(z11);
    }

    public void setIsFocused(boolean z11) {
        if (this.f63112d != z11) {
            this.f63112d = z11;
            if (this.f63107a == null) {
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getLogPrefix());
            sb2.append(z11 ? "get" : "lose");
            sb2.append(" focus");
            qb0.a.d("VideoSurfaceViewLayout", sb2.toString());
            if (!z11) {
                LiveMediaAPI.destroyDoubleTalkClient(this.f63107a);
                LiveMediaAPI.stopRecord(this.f63107a);
            }
            if (LiveMediaAPI.isPlayingProperly(this.f63107a)) {
                LiveMediaAPI.muteVolume(this.f63107a, !z11);
            }
        }
    }

    public void setIsHQ(boolean z11) {
        this.f63113e = z11;
    }

    public void setItemPosition(int i11) {
        qb0.a.d("VideoSurfaceViewLayout", getLogPrefix() + "new position:" + i11);
        this.f63132r = i11;
    }

    public void setMultiScreen(boolean z11) {
        this.f63149y.set(z11);
    }

    public void setPrivacyOnTextHint(@StringRes int i11) {
        this.V1.set(com.tplink.libbaseui.base.utils.q.b(i11));
    }

    public void setRearranging() {
        this.L.set(true);
    }

    public void setRelayEventSubject(PublishSubject<Integer> publishSubject) {
        this.f63118i2 = publishSubject;
    }

    public void setResolutionEventSubject(PublishSubject<String> publishSubject) {
        this.f63140v2 = publishSubject;
    }

    public void setSpeedTagVisible(boolean z11) {
        this.f63134s.O(Boolean.valueOf(z11));
    }

    public void setStreamBitrateEventSubject(PublishSubject<String> publishSubject) {
        this.f63147x2 = publishSubject;
    }

    public void setVideoResolution(String str) {
        this.W.set(str);
    }

    public void setViewChangeEventSubject(PublishSubject<String> publishSubject) {
        this.f63127p2 = publishSubject;
    }

    public void setWhiteLampCallback(g gVar) {
        this.I4 = gVar;
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void showLoadingView() {
        S0(true);
    }

    public VideoSurfaceViewLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f63111c = new AtomicBoolean(false);
        this.f63112d = false;
        this.f63113e = false;
        this.f63114f = false;
        this.f63115g = false;
        this.f63116i = new io.reactivex.disposables.a();
        this.f63119k = new io.reactivex.disposables.a();
        this.f63122o = null;
        this.f63124p = null;
        this.f63130q = null;
        this.f63143w = new ObservableBoolean(false);
        this.f63145x = new ObservableBoolean(false);
        this.f63149y = new ObservableBoolean();
        this.f63153z = new ObservableBoolean(false);
        this.A = new ObservableBoolean(false);
        this.B = new ObservableBoolean(false);
        this.H = new ObservableBoolean(false);
        this.I = new ObservableBoolean(false);
        this.L = new ObservableBoolean(false);
        this.M = new ObservableBoolean(false);
        this.P = new ObservableField<>("");
        this.Q = new ObservableBoolean(false);
        this.W = new ObservableField<>("");
        this.f63125p0 = new ObservableField<>("");
        this.f63109b1 = new ObservableBoolean(false);
        this.f63117i1 = new ObservableField<>("");
        this.f63126p1 = new ObservableBoolean(false);
        this.f63139v1 = new ObservableBoolean(false);
        this.f63146x1 = new ObservableBoolean(true);
        this.f63150y1 = new ObservableBoolean(false);
        this.M1 = new ObservableField<>("");
        this.V1 = new ObservableField<>(com.tplink.libbaseui.base.utils.q.b(R.string.privacy_mode_active_hint));
        this.f63110b2 = new ObservableField<>(com.tplink.libbaseui.base.utils.q.b(R.string.smart_camera_exit_privacy_mode));
        this.f63151y2 = new a();
        this.f63123o4 = new MediatorLiveData<>();
        this.f63131q4 = new MediatorLiveData<>();
        this.f63133r4 = new MediatorLiveData<>();
        this.f63135s4 = new MediatorLiveData<>();
        this.f63136t4 = new MediatorLiveData<>();
        this.f63137u4 = new MediatorLiveData<>();
        this.f63144w4 = new MediatorLiveData<>();
        this.f63154z4 = new MediatorLiveData<>();
        this.A4 = 0L;
        this.B4 = 0L;
        this.C4 = -1;
        this.D4 = true;
        this.E4 = false;
        this.G4 = new View.OnLongClickListener() { // from class: iz.a
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return this.f79640a.o0(view);
            }
        };
        this.H4 = new View.OnClickListener() { // from class: iz.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f79658a.p0(view);
            }
        };
        Y(context);
        N0(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c0(Boolean bool) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g0(Throwable th2) throws Exception {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void recordFailed(int i11) {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void recordProgress(long j11) {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void retryResolutions(BitStreamType bitStreamType) {
    }

    private void Z() {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void recordStop() {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void startHoldToTalk() {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void stopHoldToTalk() {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void framePerSecond(String str, int i11) {
    }

    public VideoSurfaceViewLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f63111c = new AtomicBoolean(false);
        this.f63112d = false;
        this.f63113e = false;
        this.f63114f = false;
        this.f63115g = false;
        this.f63116i = new io.reactivex.disposables.a();
        this.f63119k = new io.reactivex.disposables.a();
        this.f63122o = null;
        this.f63124p = null;
        this.f63130q = null;
        this.f63143w = new ObservableBoolean(false);
        this.f63145x = new ObservableBoolean(false);
        this.f63149y = new ObservableBoolean();
        this.f63153z = new ObservableBoolean(false);
        this.A = new ObservableBoolean(false);
        this.B = new ObservableBoolean(false);
        this.H = new ObservableBoolean(false);
        this.I = new ObservableBoolean(false);
        this.L = new ObservableBoolean(false);
        this.M = new ObservableBoolean(false);
        this.P = new ObservableField<>("");
        this.Q = new ObservableBoolean(false);
        this.W = new ObservableField<>("");
        this.f63125p0 = new ObservableField<>("");
        this.f63109b1 = new ObservableBoolean(false);
        this.f63117i1 = new ObservableField<>("");
        this.f63126p1 = new ObservableBoolean(false);
        this.f63139v1 = new ObservableBoolean(false);
        this.f63146x1 = new ObservableBoolean(true);
        this.f63150y1 = new ObservableBoolean(false);
        this.M1 = new ObservableField<>("");
        this.V1 = new ObservableField<>(com.tplink.libbaseui.base.utils.q.b(R.string.privacy_mode_active_hint));
        this.f63110b2 = new ObservableField<>(com.tplink.libbaseui.base.utils.q.b(R.string.smart_camera_exit_privacy_mode));
        this.f63151y2 = new a();
        this.f63123o4 = new MediatorLiveData<>();
        this.f63131q4 = new MediatorLiveData<>();
        this.f63133r4 = new MediatorLiveData<>();
        this.f63135s4 = new MediatorLiveData<>();
        this.f63136t4 = new MediatorLiveData<>();
        this.f63137u4 = new MediatorLiveData<>();
        this.f63144w4 = new MediatorLiveData<>();
        this.f63154z4 = new MediatorLiveData<>();
        this.A4 = 0L;
        this.B4 = 0L;
        this.C4 = -1;
        this.D4 = true;
        this.E4 = false;
        this.G4 = new View.OnLongClickListener() { // from class: iz.a
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return this.f79640a.o0(view);
            }
        };
        this.H4 = new View.OnClickListener() { // from class: iz.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f79658a.p0(view);
            }
        };
        Y(context);
        N0(context);
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void changeVideoBitStreamType(String str, BitStreamType bitStreamType, boolean z11, int i11) {
    }
}

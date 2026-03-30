package com.tplink.iot.viewmodel.ipcamera.play;

import android.app.Application;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.databinding.Observable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.kasa_android.R;
import com.tplink.libmediaapi.common.apicallback.DoubleTalkStreamCallback;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import com.tplink.libtapocameraapi.repo.VolumeRepository;
import com.tplink.libtapocameranetwork.model.AudioInfo;
import com.tplink.libtapocameranetwork.model.MicroPhoneInfo;
import com.tplink.libtapocameranetwork.model.SpeakerInfo;
import java.util.Locale;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class TalkViewModel extends AndroidViewModel {
    public final ObservableBoolean A;
    private io.reactivex.disposables.b B;
    private io.reactivex.disposables.b H;
    private final io.reactivex.disposables.a I;
    private final MutableLiveData<p20.a<String>> L;
    private DoubleTalkStreamCallback M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f59386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f59387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private VolumeRepository f59388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MediatorLiveData<AudioInfo> f59389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f59390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f59391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField<String> f59392g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f59393i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f59394k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ObservableBoolean f59395o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ObservableBoolean f59396p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ObservableBoolean f59397q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ObservableBoolean f59398r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f59399s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Timer f59400v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f59401w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f59402x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f59403y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f59404z;

    class a extends Observable.OnPropertyChangedCallback {
        a() {
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable observable, int i11) {
            if (TalkViewModel.this.f59387b != null) {
                if (TalkViewModel.this.f59390e.get() == 0) {
                    if (LiveMediaAPI.lockLiveStreamAudio()) {
                        LiveMediaAPI.muteAudio(TalkViewModel.this.f59387b, true);
                    }
                } else {
                    if (!LiveMediaAPI.unlockLiveStreamAudio() || TalkViewModel.this.f59394k.get()) {
                        return;
                    }
                    LiveMediaAPI.muteAudio(TalkViewModel.this.f59387b, false);
                }
            }
        }
    }

    class b implements DoubleTalkStreamCallback {
        b() {
        }

        @Override // com.tplink.libmediaapi.common.apicallback.DoubleTalkStreamCallback
        public void onDoubleTalkClose(String str) {
            TalkViewModel.this.F(R.string.voice_call_unable_to_connect);
            LiveMediaAPI.notifyAudioProcess(TalkViewModel.this.f59387b, false);
        }

        @Override // com.tplink.libmediaapi.common.apicallback.DoubleTalkStreamCallback
        public void onDoubleTalkCreateFailure(String str, int i11) {
            TalkViewModel.this.F(1 == i11 ? R.string.voice_line_is_busy : R.string.voice_call_unable_to_connect);
            LiveMediaAPI.notifyAudioProcess(TalkViewModel.this.f59387b, false);
        }

        @Override // com.tplink.libmediaapi.common.apicallback.DoubleTalkStreamCallback
        public void onDoubleTalkCreateSuccess(String str) {
            TalkViewModel.this.f59395o.set(true);
            TalkViewModel.this.d0(System.currentTimeMillis());
            if (TalkViewModel.this.f59398r.get()) {
                LiveMediaAPI.notifyAudioProcess(TalkViewModel.this.f59387b, true);
                TalkViewModel.this.f0();
                TalkViewModel.this.i0();
                if (TalkViewModel.this.f59394k.get()) {
                    LiveMediaAPI.muteVolume(str, false);
                    TalkViewModel.this.f59394k.set(false);
                }
            }
        }

        @Override // com.tplink.libmediaapi.common.apicallback.DoubleTalkStreamCallback
        public void onDoubleTalkSendDataFailure(String str, int i11, Exception exc) {
            TalkViewModel.this.F(R.string.voice_call_unable_to_connect);
            LiveMediaAPI.notifyAudioProcess(TalkViewModel.this.f59387b, false);
        }
    }

    class c extends TimerTask {
        c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            long jCurrentTimeMillis = (System.currentTimeMillis() - TalkViewModel.this.f59401w) / 1000;
            TalkViewModel.this.f59392g.set(String.format(Locale.getDefault(), "%02d:%02d", Long.valueOf((jCurrentTimeMillis / 60) % 60), Long.valueOf(jCurrentTimeMillis % 60)));
        }
    }

    public TalkViewModel(@NonNull Application application) {
        super(application);
        this.f59386a = TalkViewModel.class.getSimpleName();
        this.f59389d = new MediatorLiveData<>();
        this.f59390e = new ObservableInt(50);
        this.f59391f = new ObservableInt(50);
        this.f59392g = new ObservableField<>("00:00");
        this.f59393i = new ObservableBoolean(false);
        this.f59394k = new ObservableBoolean(false);
        this.f59395o = new ObservableBoolean(false);
        this.f59396p = new ObservableBoolean(false);
        this.f59397q = new ObservableBoolean(false);
        this.f59398r = new ObservableBoolean(false);
        this.f59399s = new MutableLiveData<>();
        this.f59403y = false;
        this.A = new ObservableBoolean(false);
        this.I = new io.reactivex.disposables.a();
        this.L = new MutableLiveData<>();
        this.M = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(@StringRes int i11) {
        this.f59395o.set(false);
        this.f59396p.set(false);
        W(getApplication().getString(i11));
        this.f59403y = true;
        D(this.f59387b);
        this.f59399s.setValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(Throwable th2) throws Exception {
        qb0.a.d(this.f59386a, th2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(Boolean bool) throws Exception {
        qb0.a.d(this.f59386a, "Save microphone successfully:" + this.f59390e.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(Throwable th2) throws Exception {
        qb0.a.d(this.f59386a, "Save microphone " + th2.toString());
        int iL = this.f59388c.L();
        if (iL != -1) {
            this.f59390e.set(iL);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(Boolean bool) throws Exception {
        qb0.a.d(this.f59386a, "Save speaker successfully:" + this.f59391f.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(Throwable th2) throws Exception {
        qb0.a.d(this.f59386a, "Save speaker " + th2.toString());
        int iM = this.f59388c.M();
        if (iM != -1) {
            this.f59391f.set(iM);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(Long l11) throws Exception {
        this.f59395o.set(false);
        this.f59396p.set(false);
        this.f59399s.setValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(AudioInfo audioInfo) {
        if (audioInfo != null) {
            try {
                SpeakerInfo speakerInfo = audioInfo.getSpeakerInfo();
                if (speakerInfo != null) {
                    this.f59391f.set(Integer.parseInt(speakerInfo.getVolume()));
                }
                MicroPhoneInfo microPhoneInfo = audioInfo.getMicroPhoneInfo();
                if (microPhoneInfo != null) {
                    this.f59390e.set(Integer.parseInt(microPhoneInfo.getVolume()));
                }
            } catch (NumberFormatException e11) {
                qb0.a.f(this.f59386a, Log.getStackTraceString(e11));
            }
        }
    }

    private void R(int i11) {
        uo.f.f(this.f59387b, i11);
    }

    private void S(boolean z11) {
        uo.f.H(this.f59387b, z11);
    }

    private void T(int i11) {
        uo.f.i(this.f59387b, i11);
    }

    private void U(boolean z11) {
        if (this.f59398r.get()) {
            uo.f.I(this.f59387b, z11);
        } else {
            uo.f.C(this.f59387b, z11);
        }
    }

    private void V() {
        if (this.f59402x == 0) {
            return;
        }
        uo.f.D(this.f59387b, (System.currentTimeMillis() - this.f59402x) / 1000.0d);
        this.f59402x = 0L;
    }

    private void Y(String str) {
        VolumeRepository volumeRepository = str != null ? (VolumeRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, VolumeRepository.class) : null;
        this.f59388c = volumeRepository;
        if (volumeRepository != null) {
            LiveData<AudioInfo> liveDataI = volumeRepository.I();
            if (this.f59388c.H() != null) {
                this.f59390e.set(this.f59388c.J());
                this.f59390e.set(this.f59388c.K());
            }
            this.f59389d.removeSource(liveDataI);
            final MediatorLiveData<AudioInfo> mediatorLiveData = this.f59389d;
            Objects.requireNonNull(mediatorLiveData);
            mediatorLiveData.addSource(liveDataI, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.play.s5
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    mediatorLiveData.setValue((AudioInfo) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0() {
        LiveMediaAPI.startSendAudio(this.f59387b);
    }

    private void g0() {
        io.reactivex.disposables.b bVar = this.H;
        if (bVar != null && !bVar.isDisposed()) {
            this.H.dispose();
        }
        if (this.f59398r.get()) {
            return;
        }
        this.H = ze0.q.f1(60L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a()).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.o5
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59632a.P((Long) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0() {
        if (this.f59400v == null) {
            this.f59400v = new Timer();
        }
        this.f59400v.schedule(new c(), 0L, 1000L);
    }

    private void k0() {
        io.reactivex.disposables.b bVar = this.H;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        this.H.dispose();
    }

    public void C(String str) {
        this.f59393i.set(false);
        this.f59403y = false;
        g0();
        LiveMediaAPI.addDoubleTalkStreamCallback(this.f59387b, this.M);
        LiveMediaAPI.openDoubleTalkClient(this.f59387b, str);
    }

    public void D(String str) {
        if (!this.f59403y && this.f59398r.get()) {
            W(getApplication().getString(this.f59395o.get() ? R.string.voice_call_ended : R.string.voice_call_cancelled));
        }
        this.f59395o.set(false);
        LiveMediaAPI.destroyDoubleTalkClient(str);
    }

    public void E() {
        if (this.f59390e.get() == 0) {
            this.f59390e.set(60);
            Z();
        }
    }

    public String G() {
        return this.f59404z;
    }

    public long H() {
        return this.f59401w;
    }

    public LiveData<p20.a<String>> I() {
        return this.L;
    }

    public void W(String str) {
        this.L.postValue(new p20.a<>(str));
    }

    public void X() {
        if (this.f59387b == null || this.A.get() || this.f59388c == null) {
            return;
        }
        io.reactivex.disposables.b bVar = this.B;
        if (bVar != null && !bVar.isDisposed()) {
            this.B.dispose();
        }
        io.reactivex.disposables.b bVarN0 = this.f59388c.X().N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.p5
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                TalkViewModel.J((Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.q5
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59647a.K((Throwable) obj);
            }
        });
        this.B = bVarN0;
        this.I.c(bVarN0);
    }

    public void Z() {
        VolumeRepository volumeRepository = this.f59388c;
        if (volumeRepository == null || volumeRepository.H() == null) {
            return;
        }
        if (this.f59388c.P(this.f59390e.get())) {
            this.I.c(this.f59388c.Y(this.f59390e.get()).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.k5
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59563a.L((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.l5
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59608a.M((Throwable) obj);
                }
            }));
            R(this.f59390e.get());
        }
        if (this.f59388c.Q(this.f59391f.get())) {
            this.I.c(this.f59388c.Z(this.f59391f.get()).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.m5
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59614a.N((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.n5
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59623a.O((Throwable) obj);
                }
            }));
            T(this.f59391f.get());
        }
    }

    public void a0(String str) {
        this.f59396p.set(false);
        this.f59387b = str;
        Y(str);
        X();
    }

    public void b0(boolean z11, String str) {
        this.f59394k.set(z11);
        LiveMediaAPI.muteVolume(str, z11);
    }

    public void c0(String str) {
        this.f59404z = str;
    }

    public void d0(long j11) {
        this.f59401w = j11;
    }

    public void e0(int i11, int i12) {
        LiveMediaAPI.setMaxVolume(this.f59387b, i11);
        LiveMediaAPI.setVolume(this.f59387b, i12);
    }

    public void h0() {
        k0();
        if (this.f59387b != null) {
            this.f59402x = System.currentTimeMillis();
            LiveMediaAPI.startHoldToTalk(this.f59387b);
            LiveMediaAPI.startSendAudio(this.f59387b);
        }
    }

    public void j0() {
        g0();
        if (this.f59387b != null) {
            V();
            LiveMediaAPI.stopHoldToTalk(this.f59387b);
            LiveMediaAPI.pauseSendAudio(this.f59387b);
        }
    }

    public void l0() {
        Timer timer = this.f59400v;
        if (timer != null) {
            timer.cancel();
            this.f59400v = null;
        }
    }

    public void m0(LifecycleOwner lifecycleOwner) {
        this.f59389d.observe(lifecycleOwner, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.play.r5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f59654a.Q((AudioInfo) obj);
            }
        });
        this.f59390e.addOnPropertyChangedCallback(new a());
    }

    public void n0() {
        boolean z11 = !this.f59394k.get();
        b0(z11, this.f59387b);
        U(z11);
    }

    public void o0() {
        boolean z11 = this.f59393i.get();
        LiveMediaAPI.muteRecordAudio(this.f59387b, !z11);
        this.f59393i.set(!z11);
        S(!z11);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.I.e();
        io.reactivex.disposables.b bVar = this.H;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        this.H.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void J(Boolean bool) throws Exception {
    }
}

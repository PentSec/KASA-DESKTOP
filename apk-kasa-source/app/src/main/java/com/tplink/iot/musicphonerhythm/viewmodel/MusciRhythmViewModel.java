package com.tplink.iot.musicphonerhythm.viewmodel;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.musicphonerhythm.bean.MusicRhythmCryptoResult;
import com.tplink.iot.musicphonerhythm.bean.MusicRhythmGlobalConfigBean;
import com.tplink.iot.musicphonerhythm.bean.MusicRhythmModeConfigParams;
import com.tplink.iot.musicphonerhythm.bean.MusicRhythmModeResult;
import com.tplink.iot.musicphonerhythm.bean.MusicRhythmSupportModeResult;
import com.tplink.iot.musicphonerhythm.repository.MusicNetworkRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.lightstrip.IoTLightStripDevice;
import java.util.concurrent.TimeUnit;
import ze0.q;
import ze0.t;

/* JADX INFO: loaded from: classes4.dex */
public class MusciRhythmViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f46750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MusicNetworkRepository f46751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MutableLiveData<MusicRhythmGlobalConfigBean> f46752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MutableLiveData<MusicRhythmCryptoResult> f46753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MutableLiveData<MusicRhythmSupportModeResult> f46754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MutableLiveData<MusicRhythmModeResult> f46755f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MutableLiveData<Boolean> f46756g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MediatorLiveData<IoTLightStripDevice> f46757i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private io.reactivex.disposables.b f46758k;

    class a implements df0.g<MusicRhythmSupportModeResult> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(MusicRhythmSupportModeResult musicRhythmSupportModeResult) throws Exception {
            MusciRhythmViewModel.this.f46754e.postValue(musicRhythmSupportModeResult);
        }
    }

    class b implements df0.g<Throwable> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            MusicRhythmModeResult musicRhythmModeResult = new MusicRhythmModeResult(null);
            musicRhythmModeResult.setMode(vt.b.d().get(0));
            MusciRhythmViewModel.this.f46755f.postValue(musicRhythmModeResult);
        }
    }

    class c implements df0.g<MusicRhythmModeResult> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(MusicRhythmModeResult musicRhythmModeResult) throws Exception {
            MusciRhythmViewModel.this.f46755f.postValue(musicRhythmModeResult);
        }
    }

    class d implements df0.g<Long> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            if (MusciRhythmViewModel.this.f46751b.isHttpTMPAvailable()) {
                MusciRhythmViewModel.this.f46751b.Q1();
            } else if (MusciRhythmViewModel.this.f46758k != null) {
                MusciRhythmViewModel.this.f46758k.dispose();
            }
        }
    }

    class e implements Observer<IoTLightStripDevice> {
        e() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(IoTLightStripDevice ioTLightStripDevice) {
            MusciRhythmViewModel.this.f46757i.postValue(ioTLightStripDevice);
        }
    }

    class f implements df0.g<Throwable> {
        f() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            MusciRhythmViewModel.this.f46752c.postValue(vt.b.b());
        }
    }

    class g implements df0.g<MusicRhythmGlobalConfigBean> {
        g() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(MusicRhythmGlobalConfigBean musicRhythmGlobalConfigBean) throws Exception {
            MusciRhythmViewModel.this.f46752c.postValue(musicRhythmGlobalConfigBean);
        }
    }

    class h implements df0.g<Throwable> {
        h() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            MusciRhythmViewModel.this.f46753d.postValue(new MusicRhythmCryptoResult());
        }
    }

    class i implements df0.g<MusicRhythmCryptoResult> {
        i() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(MusicRhythmCryptoResult musicRhythmCryptoResult) throws Exception {
            MusciRhythmViewModel.this.f46753d.postValue(musicRhythmCryptoResult);
        }
    }

    class j implements df0.g<MusicRhythmCryptoResult> {
        j() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(MusicRhythmCryptoResult musicRhythmCryptoResult) throws Exception {
            if (musicRhythmCryptoResult == null || musicRhythmCryptoResult.getKey() == null) {
                MusciRhythmViewModel.this.f46756g.postValue(Boolean.FALSE);
            } else {
                MusciRhythmViewModel.this.f46753d.postValue(musicRhythmCryptoResult);
                MusciRhythmViewModel.this.f46756g.postValue(Boolean.TRUE);
            }
        }
    }

    class k implements df0.g<Throwable> {
        k() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.g("user start", th2, th2.toString(), new Object[0]);
            MusciRhythmViewModel.this.f46756g.postValue(Boolean.FALSE);
        }
    }

    class l implements df0.g<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IoTLightStripDevice f46770a;

        l(IoTLightStripDevice ioTLightStripDevice) {
            this.f46770a = ioTLightStripDevice;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            MusciRhythmViewModel.this.f46757i.postValue(this.f46770a);
        }
    }

    class m implements df0.g<Throwable> {
        m() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            MusicRhythmSupportModeResult musicRhythmSupportModeResult = new MusicRhythmSupportModeResult();
            musicRhythmSupportModeResult.setMode(vt.b.d());
            MusciRhythmViewModel.this.f46754e.postValue(musicRhythmSupportModeResult);
        }
    }

    public MusciRhythmViewModel(@NonNull Application application, ThingContext thingContext) {
        super(application);
        this.f46752c = new MutableLiveData<>();
        this.f46753d = new MutableLiveData<>();
        this.f46754e = new MutableLiveData<>();
        this.f46755f = new MutableLiveData<>();
        this.f46756g = new MutableLiveData<>();
        this.f46757i = new MediatorLiveData<>();
        this.f46758k = null;
        this.f46750a = thingContext.getDeviceIdMD5();
        MusicNetworkRepository musicNetworkRepository = (MusicNetworkRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, MusicNetworkRepository.class);
        this.f46751b = musicNetworkRepository;
        this.f46757i.addSource(musicNetworkRepository.P1(), new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t J(Boolean bool) throws Exception {
        return (A() == null || A().getKey() == null) ? this.f46751b.R1() : q.h0(A());
    }

    public MusicRhythmCryptoResult A() {
        return this.f46753d.getValue();
    }

    public MutableLiveData<MusicRhythmCryptoResult> B() {
        return this.f46753d;
    }

    public void C() {
        this.f46751b.S1().o0(bf0.a.a()).G(new g()).E(new f()).L0();
    }

    public void D() {
        this.f46751b.T1().o0(bf0.a.a()).G(new c()).E(new b()).L0();
    }

    public MutableLiveData<MusicRhythmModeResult> E() {
        return this.f46755f;
    }

    public MutableLiveData<Boolean> F() {
        return this.f46756g;
    }

    public MutableLiveData<MusicRhythmSupportModeResult> G() {
        return this.f46754e;
    }

    public MutableLiveData<MusicRhythmGlobalConfigBean> H() {
        return this.f46752c;
    }

    public void I() {
        this.f46751b.U1().o0(bf0.a.a()).G(new a()).E(new m()).L0();
    }

    public void K(MusicRhythmGlobalConfigBean musicRhythmGlobalConfigBean) {
        this.f46751b.h2(musicRhythmGlobalConfigBean).L0();
    }

    public void L(MusicRhythmModeResult musicRhythmModeResult) {
        this.f46751b.i2(musicRhythmModeResult).L0();
    }

    public void M(MusicRhythmModeConfigParams musicRhythmModeConfigParams) {
        this.f46751b.j2(musicRhythmModeConfigParams).L0();
    }

    @SuppressLint({"CheckResult"})
    public void N() {
        this.f46751b.k2().P(new df0.l() { // from class: wt.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f92295a.J((Boolean) obj);
            }
        }).o0(bf0.a.a()).N0(new j(), new k());
    }

    public void O() {
        Q();
        if (this.f46751b.isHttpTMPAvailable()) {
            this.f46758k = q.c0(0L, 5L, TimeUnit.SECONDS).M0(new d());
        } else {
            this.f46751b.Q1();
        }
    }

    public q<Boolean> P() {
        IoTLightStripDevice value = this.f46757i.getValue();
        if (value != null) {
            value.setMusicRhythmEnable(Boolean.FALSE);
        }
        return this.f46751b.l2().G(new l(value));
    }

    public void Q() {
        io.reactivex.disposables.b bVar = this.f46758k;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    public LiveData<IoTLightStripDevice> y() {
        return this.f46757i;
    }

    public void z() {
        this.f46751b.R1().o0(bf0.a.a()).G(new i()).E(new h()).L0();
    }
}

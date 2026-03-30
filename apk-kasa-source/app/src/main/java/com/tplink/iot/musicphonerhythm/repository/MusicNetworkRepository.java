package com.tplink.iot.musicphonerhythm.repository;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.iot.cloud.bean.thing.common.ThingProperty;
import com.tplink.iot.musicphonerhythm.bean.MusicRhythmCryptoResult;
import com.tplink.iot.musicphonerhythm.bean.MusicRhythmGlobalConfigBean;
import com.tplink.iot.musicphonerhythm.bean.MusicRhythmModeConfigParams;
import com.tplink.iot.musicphonerhythm.bean.MusicRhythmModeResult;
import com.tplink.iot.musicphonerhythm.bean.MusicRhythmSupportModeResult;
import com.tplink.iot.musicphonerhythm.repository.MusicNetworkRepository;
import com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.bean.lightstrip.IoTLightStripDevice;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightStripDeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.lightstrip.result.LightStripDeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTTransportType;
import com.tplink.libtapoiotnetwork.exception.IoTTransportException;
import com.tplink.libtpnetwork.enumerate.EnumFeatureType;
import df0.n;
import java.util.ArrayList;
import ze0.q;
import ze0.r;
import ze0.s;
import ze0.t;

/* JADX INFO: loaded from: classes4.dex */
public class MusicNetworkRepository extends AbstractThingRepository {

    class a implements df0.l<DeviceRunningInfoResult, MusicRhythmModeResult> {
        a() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MusicRhythmModeResult apply(@NonNull DeviceRunningInfoResult deviceRunningInfoResult) throws Exception {
            LightStripDeviceRunningInfoResult lightStripDeviceRunningInfoResult = (LightStripDeviceRunningInfoResult) deviceRunningInfoResult;
            qb0.a.d("user", lightStripDeviceRunningInfoResult.getMusicRhythmMode());
            return new MusicRhythmModeResult(lightStripDeviceRunningInfoResult.getMusicRhythmMode());
        }
    }

    class b implements df0.l<Throwable, q<MusicRhythmGlobalConfigBean>> {

        class a implements df0.l<com.google.gson.h, MusicRhythmGlobalConfigBean> {
            a() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public MusicRhythmGlobalConfigBean apply(com.google.gson.h hVar) throws Exception {
                qb0.a.d("Music Rhythm user", hVar.toString());
                return (MusicRhythmGlobalConfigBean) xc0.b.a(hVar, MusicRhythmGlobalConfigBean.class);
            }
        }

        b() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public q<MusicRhythmGlobalConfigBean> apply(Throwable th2) throws Exception {
            return MusicNetworkRepository.this.tryRemote(th2) ? MusicNetworkRepository.this.getThingFeature(EnumFeatureType.MUSIC_RHYTHM_GLOBAL_CONFIG.getName()).i0(new a()) : q.L(th2);
        }
    }

    class c implements df0.l<com.google.gson.h, MusicRhythmGlobalConfigBean> {
        c() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MusicRhythmGlobalConfigBean apply(com.google.gson.h hVar) throws Exception {
            return (MusicRhythmGlobalConfigBean) xc0.b.a(hVar, MusicRhythmGlobalConfigBean.class);
        }
    }

    class d implements Function<LocalIoTBaseDevice, IoTLightStripDevice> {
        d() {
        }

        @Override // androidx.arch.core.util.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IoTLightStripDevice apply(LocalIoTBaseDevice localIoTBaseDevice) {
            return localIoTBaseDevice instanceof IoTLightStripDevice ? (IoTLightStripDevice) localIoTBaseDevice : new IoTLightStripDevice();
        }
    }

    class e implements n<Throwable> {
        e() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(@NonNull Throwable th2) throws Exception {
            g30.b ioTClient;
            if (!(th2 instanceof IoTTransportException) || (ioTClient = MusicNetworkRepository.this.getIoTClient()) == null) {
                return false;
            }
            ioTClient.p(com.tplink.libtapoiotnetwork.transport.klap.n.h(((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) MusicNetworkRepository.this).mThingContext) ? EnumIoTTransportType.KLAP : EnumIoTTransportType.HTTP, true);
            return true;
        }
    }

    class f implements df0.l<Throwable, t<MusicRhythmCryptoResult>> {

        class a implements df0.g<Throwable> {
            a() {
            }

            @Override // df0.g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Throwable th2) throws Exception {
                qb0.a.d("Music Rhythm user", th2.getLocalizedMessage());
            }
        }

        class b implements df0.l<com.google.gson.h, MusicRhythmCryptoResult> {
            b() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public MusicRhythmCryptoResult apply(com.google.gson.h hVar) throws Exception {
                qb0.a.d("Music Rhythm user", hVar.toString());
                return (MusicRhythmCryptoResult) xc0.b.a(hVar, MusicRhythmCryptoResult.class);
            }
        }

        f() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<MusicRhythmCryptoResult> apply(Throwable th2) throws Exception {
            return MusicNetworkRepository.this.tryRemote(th2) ? MusicNetworkRepository.this.getThingFeature(EnumFeatureType.MUSIC_RHYTHM_CRYPTO.getName()).i0(new b()).E(new a()) : q.L(th2);
        }
    }

    class g implements df0.l<com.google.gson.h, MusicRhythmCryptoResult> {
        g() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MusicRhythmCryptoResult apply(com.google.gson.h hVar) throws Exception {
            return (MusicRhythmCryptoResult) xc0.b.a(hVar, MusicRhythmCryptoResult.class);
        }
    }

    class h implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f46740a;

        h(r rVar) {
            this.f46740a = rVar;
        }

        @Override // df0.a
        public void run() throws Exception {
            this.f46740a.onNext(Boolean.TRUE);
        }
    }

    class i implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f46742a;

        i(r rVar) {
            this.f46742a = rVar;
        }

        @Override // df0.a
        public void run() throws Exception {
            this.f46742a.onNext(Boolean.TRUE);
        }
    }

    class j implements df0.l<Throwable, t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MusicRhythmGlobalConfigBean f46744a;

        class a implements df0.l<com.google.gson.h, Boolean> {
            a() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean apply(com.google.gson.h hVar) throws Exception {
                qb0.a.c("Music Rhythm user", hVar);
                return Boolean.TRUE;
            }
        }

        j(MusicRhythmGlobalConfigBean musicRhythmGlobalConfigBean) {
            this.f46744a = musicRhythmGlobalConfigBean;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<Boolean> apply(Throwable th2) throws Exception {
            return MusicNetworkRepository.this.tryRemote(th2) ? MusicNetworkRepository.this.updateThingFeature(EnumFeatureType.MUSIC_RHYTHM_GLOBAL_CONFIG.getName(), this.f46744a).i0(new a()).t0(Boolean.FALSE) : q.L(th2);
        }
    }

    class k implements df0.l<Throwable, t<MusicRhythmSupportModeResult>> {
        k() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<MusicRhythmSupportModeResult> apply(@NonNull Throwable th2) throws Exception {
            ThingProperty thingProperty = ((ThingContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) MusicNetworkRepository.this).mThingContext).getThingModel().getThingProperty("music_rhythm_mode");
            if (thingProperty == null) {
                return q.h0(new MusicRhythmSupportModeResult());
            }
            qb0.a.c("user", thingProperty.getSpecs().getValues());
            return q.h0(new MusicRhythmSupportModeResult(new ArrayList(thingProperty.getSpecs().getValues())));
        }
    }

    class l implements df0.l<com.google.gson.h, MusicRhythmSupportModeResult> {
        l() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MusicRhythmSupportModeResult apply(com.google.gson.h hVar) throws Exception {
            return (MusicRhythmSupportModeResult) xc0.b.a(hVar, MusicRhythmSupportModeResult.class);
        }
    }

    class m implements df0.l<com.google.gson.h, MusicRhythmModeResult> {
        m() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MusicRhythmModeResult apply(com.google.gson.h hVar) throws Exception {
            return (MusicRhythmModeResult) xc0.b.a(hVar, MusicRhythmModeResult.class);
        }
    }

    public MusicNetworkRepository(ThingContext thingContext) {
        super(thingContext, IoTLightStripDevice.class, LightStripDeviceRunningInfoResult.class);
        ALIoTDevice ioTDevice = thingContext.getIoTDevice();
        if (ioTDevice == null || !(ioTDevice.getLocalIoTDevice() instanceof IoTLightStripDevice)) {
            this.mDeviceInfoLiveData.postValue(new IoTLightStripDevice());
        } else {
            this.mDeviceInfoLiveData.postValue((IoTLightStripDevice) ioTDevice.getLocalIoTDevice());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t V1(Throwable th2) throws Exception {
        return tryRemote(th2) ? getDeviceRunningInfo().i0(new a()) : q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void W1(r rVar, Throwable th2) throws Exception {
        qb0.a.d("Music Rhythm user", "doOnError");
        rVar.onError(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X1(MusicRhythmModeResult musicRhythmModeResult, final r rVar) throws Exception {
        LightStripDeviceInfoParams lightStripDeviceInfoParams = new LightStripDeviceInfoParams();
        lightStripDeviceInfoParams.setMusicRhythmMode(musicRhythmModeResult.getMode());
        setDeviceShadow(lightStripDeviceInfoParams, false).m(new df0.g() { // from class: st.b
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                MusicNetworkRepository.W1(rVar, (Throwable) obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t Y1(final MusicRhythmModeResult musicRhythmModeResult, Throwable th2) throws Exception {
        return tryRemote(th2) ? q.o(new s() { // from class: st.i
            @Override // ze0.s
            public final void subscribe(r rVar) throws Exception {
                this.f89447a.X1(musicRhythmModeResult, rVar);
            }
        }) : q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a2(r rVar, Throwable th2) throws Exception {
        qb0.a.d("Music Rhythm user", "doOnError" + th2.getLocalizedMessage());
        rVar.onError(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b2(final r rVar) throws Exception {
        LightStripDeviceInfoParams lightStripDeviceInfoParams = new LightStripDeviceInfoParams();
        lightStripDeviceInfoParams.setMusicRhythmEnable(Boolean.TRUE);
        setDeviceShadow(lightStripDeviceInfoParams, false).l(new h(rVar)).m(new df0.g() { // from class: st.k
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                MusicNetworkRepository.a2(rVar, (Throwable) obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t c2(Throwable th2) throws Exception {
        return tryRemote(th2) ? q.o(new s() { // from class: st.h
            @Override // ze0.s
            public final void subscribe(r rVar) throws Exception {
                this.f89446a.b2(rVar);
            }
        }) : q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d2(r rVar, Throwable th2) throws Exception {
        qb0.a.d("Music Rhythm user", "doOnError" + th2.getLocalizedMessage());
        rVar.onError(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e2(final r rVar) throws Exception {
        LightStripDeviceInfoParams lightStripDeviceInfoParams = new LightStripDeviceInfoParams();
        lightStripDeviceInfoParams.setMusicRhythmEnable(Boolean.FALSE);
        setDeviceShadow(lightStripDeviceInfoParams, false).l(new i(rVar)).m(new df0.g() { // from class: st.j
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                MusicNetworkRepository.d2(rVar, (Throwable) obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t f2(Throwable th2) throws Exception {
        return tryRemote(th2) ? q.o(new s() { // from class: st.e
            @Override // ze0.s
            public final void subscribe(r rVar) throws Exception {
                this.f89442a.e2(rVar);
            }
        }) : q.L(th2);
    }

    private <T, R> q<R> g2(String str, T t11, Class<R> cls) {
        return postRequest(str, t11, cls).A0(1L, new e());
    }

    public LiveData<IoTLightStripDevice> P1() {
        return Transformations.map(super.getDeviceInfoLiveData(), new d());
    }

    public void Q1() {
        getDeviceRunningInfo().L0();
    }

    public q<MusicRhythmCryptoResult> R1() {
        return g2("get_music_rhythm_crypto", null, com.google.gson.h.class).i0(new g()).q0(new f());
    }

    public q<MusicRhythmGlobalConfigBean> S1() {
        return g2("get_music_rhythm_global_config", null, com.google.gson.h.class).i0(new c()).q0(new b());
    }

    public q<MusicRhythmModeResult> T1() {
        return g2("get_music_rhythm_mode", null, com.google.gson.h.class).i0(new m()).q0(new df0.l() { // from class: st.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f89441a.V1((Throwable) obj);
            }
        });
    }

    public q<MusicRhythmSupportModeResult> U1() {
        return g2("get_support_music_rhythm_modes", null, com.google.gson.h.class).i0(new l()).q0(new k());
    }

    public q<Boolean> h2(MusicRhythmGlobalConfigBean musicRhythmGlobalConfigBean) {
        return g2("set_music_rhythm_global_config", musicRhythmGlobalConfigBean, Boolean.class).q0(new j(musicRhythmGlobalConfigBean));
    }

    public q<Boolean> i2(final MusicRhythmModeResult musicRhythmModeResult) {
        return g2("set_music_rhythm_mode", musicRhythmModeResult, Boolean.class).q0(new df0.l() { // from class: st.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f89444a.Y1(musicRhythmModeResult, (Throwable) obj);
            }
        });
    }

    public q<Boolean> j2(MusicRhythmModeConfigParams musicRhythmModeConfigParams) {
        return g2("set_music_rhythm_mode_config", musicRhythmModeConfigParams, Boolean.class).q0(new df0.l() { // from class: st.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return q.L((Throwable) obj);
            }
        });
    }

    @SuppressLint({"CheckResult"})
    public q<Boolean> k2() {
        return g2("start_music_rhythm", null, Boolean.class).q0(new df0.l() { // from class: st.f
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f89443a.c2((Throwable) obj);
            }
        });
    }

    public q<Boolean> l2() {
        return g2("stop_music_rhythm", null, Boolean.class).q0(new df0.l() { // from class: st.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f89440a.f2((Throwable) obj);
            }
        });
    }
}

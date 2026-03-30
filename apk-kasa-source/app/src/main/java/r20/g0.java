package r20;

import androidx.annotation.NonNull;
import com.tplink.libtapocameranetwork.model.BatCamAlarmConfig;
import com.tplink.libtapocameranetwork.model.BatCamAlarmPlan;
import com.tplink.libtapocameranetwork.model.BatCamOsdConfig;
import com.tplink.libtapocameranetwork.model.BatteryCamAlarmMultiInfo;
import com.tplink.libtapocameranetwork.model.BatteryCamMultiInfo;
import com.tplink.libtapocameranetwork.model.BatteryConfig;
import com.tplink.libtapocameranetwork.model.BatteryPowerSave;
import com.tplink.libtapocameranetwork.model.BatteryStatus;
import com.tplink.libtapocameranetwork.model.BatteryUseTime;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ChargingMode;
import com.tplink.libtapocameranetwork.model.ClipsConfig;
import com.tplink.libtapocameranetwork.model.CommonStatus;
import com.tplink.libtapocameranetwork.model.HubAlarmSoundConfig;
import com.tplink.libtapocameranetwork.model.HubSirenPlayStatus;
import com.tplink.libtapocameranetwork.model.InfLampIntensityConfig;
import com.tplink.libtapocameranetwork.model.Model;
import com.tplink.libtapocameranetwork.model.MultiChildCameraSDCardInfos;
import com.tplink.libtapocameranetwork.model.MultipleRequest;
import com.tplink.libtapocameranetwork.model.MultipleResponse;
import com.tplink.libtapocameranetwork.model.Request;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.SingleChildCameraDeviceId;
import com.tplink.libtapocameranetwork.model.SirenStatusParams;
import com.tplink.libtapocameranetwork.model.SirenStatusResult;
import com.tplink.libtapocameranetwork.model.TriggerHubAlarmSetting;
import com.tplink.libtapocameranetwork.model.Wrappers;
import com.tplink.libtapocameranetwork.model.camerahub.EmptyMap;
import java.util.List;
import m20.e8;
import u20.z7;

/* JADX INFO: compiled from: BatteryCameraProtocolImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class g0 implements r20.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final e8 f87607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    protected final h0 f87608b = new h0();

    /* JADX INFO: compiled from: BatteryCameraProtocolImpl.java */
    class a implements df0.l<Response<Wrappers>, Response<InfLampIntensityConfig>> {
        a() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Response<InfLampIntensityConfig> apply(Response<Wrappers> response) throws Exception {
            return (response.getResult() == null || response.getResult().getWrapperList().size() <= 0 || response.getResult().getWrapperList().get(0).getData() == null) ? response.repack(null) : response.repack((InfLampIntensityConfig) xc0.b.b(response.getResult().getWrapperList().get(0).getData().toString(), InfLampIntensityConfig.class));
        }
    }

    public g0(@NonNull e8 e8Var) {
        this.f87607a = e8Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response A0(Response response) throws Exception {
        return response.repack(EmptyMap.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response B0(Response response) throws Exception {
        return response.repack(EmptyMap.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response C0(Response response) throws Exception {
        return response.repack(EmptyMap.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response D0(Response response) throws Exception {
        return response.repack(EmptyMap.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response E0(Response response) throws Exception {
        return response.repack(EmptyMap.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response F0(Response response) throws Exception {
        return response.repack(EmptyMap.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response G0(Response response) throws Exception {
        return response.repack(EmptyMap.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response H0(Response response) throws Exception {
        return response.repack(EmptyMap.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response I0(Response response) throws Exception {
        return response.repack(EmptyMap.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response J0(Response response) throws Exception {
        return response.repack(EmptyMap.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response K0(Response response) throws Exception {
        return response.repack(EmptyMap.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response L0(Response response) throws Exception {
        return response.repack(EmptyMap.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response M0(Response response) throws Exception {
        return response.repack(EmptyMap.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response N0(Response response) throws Exception {
        return response.repack(EmptyMap.INSTANCE);
    }

    private ze0.q<Response<Wrappers>> O0(final Request<MultipleRequest> request) {
        return this.f87607a.k4(null).P(new df0.l() { // from class: r20.m
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.y0(request, (z7) obj);
            }
        });
    }

    private ze0.q<Response<MultipleResponse>> P0(final Request<MultipleRequest> request) {
        return this.f87607a.k4(null).P(new df0.l() { // from class: r20.p
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.z0(request, (z7) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response j0(Response response) throws Exception {
        return response.repack((BatCamAlarmConfig) Model.typeCastJson((Wrappers) response.getResult(), BatCamAlarmConfig.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response k0(Response response) throws Exception {
        return response.repack(BatCamOsdConfig.INSTANCE.fromResponse((Response<Wrappers>) response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response l0(Response response) throws Exception {
        return response.repack(BatteryCamAlarmMultiInfo.INSTANCE.fromMultipleResponse((MultipleResponse) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response m0(Response response) throws Exception {
        return response.repack(BatteryCamMultiInfo.INSTANCE.fromMultipleResponse((MultipleResponse) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response n0(Response response) throws Exception {
        return response.repack((BatteryConfig) Model.typeCast((Wrappers) response.getResult(), BatteryConfig.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response o0(Response response) throws Exception {
        return response.repack((BatteryPowerSave) Model.typeCast((Wrappers) response.getResult(), BatteryPowerSave.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response p0(Response response) throws Exception {
        return response.repack((BatteryStatus) Model.typeCast((Wrappers) response.getResult(), BatteryStatus.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response q0(Response response) throws Exception {
        return response.repack((ChargingMode) Model.typeCast((Wrappers) response.getResult(), ChargingMode.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response r0(Response response) throws Exception {
        return response.repack((CommonStatus) Model.typeCast((Wrappers) response.getResult(), CommonStatus.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response s0(Response response) throws Exception {
        return response.repack((ClipsConfig) Model.typeCastJson((Wrappers) response.getResult(), ClipsConfig.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response t0(Response response) throws Exception {
        return response.repack((HubSirenPlayStatus) Model.typeCastFromWrappers((Wrappers) response.getResult(), HubSirenPlayStatus.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response u0(Response response) throws Exception {
        return response.repack((BatteryUseTime) Model.typeCast((Wrappers) response.getResult(), BatteryUseTime.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response v0(Response response) throws Exception {
        MultiChildCameraSDCardInfos multiChildCameraSDCardInfos = (MultiChildCameraSDCardInfos) Model.typeCastJson((Wrappers) response.getResult(), MultiChildCameraSDCardInfos.class);
        return multiChildCameraSDCardInfos == null ? response.repack((MultiChildCameraSDCardInfos) Model.typeCast((Wrappers) response.getResult(), MultiChildCameraSDCardInfos.class)) : response.repack(multiChildCameraSDCardInfos);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response w0(Response response) throws Exception {
        return response.repack((SirenStatusResult) Model.typeCastJson((Wrappers) response.getResult(), SirenStatusResult.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response x0(Response response) throws Exception {
        return response.repack(TriggerHubAlarmSetting.INSTANCE.fromMultipleResponse((MultipleResponse) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t y0(Request request, z7 z7Var) throws Exception {
        return z7Var.Ca(request);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t z0(Request request, z7 z7Var) throws Exception {
        return z7Var.Da(request);
    }

    @Override // r20.a
    public ze0.q<Response> A(CommonStatus commonStatus) {
        return O0(this.f87608b.u4(commonStatus)).W0(1L).i0(new df0.l() { // from class: r20.o
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.K0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response> B(ChargingMode chargingMode) {
        return O0(this.f87608b.q4(chargingMode)).W0(1L).i0(new df0.l() { // from class: r20.e0
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.G0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response<BatCamOsdConfig>> C() {
        return O0(this.f87608b.V3()).i0(new df0.l() { // from class: r20.w
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.k0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response<HubSirenPlayStatus>> D() {
        return O0(this.f87608b.e4()).W0(1L).i0(new df0.l() { // from class: r20.f
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.t0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response<SirenStatusResult>> a() {
        return O0(this.f87608b.i4()).W0(1L).i0(new df0.l() { // from class: r20.y
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.w0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response<BatteryCamAlarmMultiInfo>> b(CameraComponent cameraComponent) {
        return P0(this.f87608b.W3(cameraComponent)).W0(1L).i0(new df0.l() { // from class: r20.s
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.l0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response<BatteryConfig>> c() {
        return O0(this.f87608b.Y3()).W0(1L).i0(new df0.l() { // from class: r20.i
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.n0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response> d(HubSirenPlayStatus hubSirenPlayStatus) {
        return O0(this.f87608b.v4(hubSirenPlayStatus)).W0(1L).i0(new df0.l() { // from class: r20.f0
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.L0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response<EmptyMap>> e(String str) {
        return O0(this.f87608b.w4(str)).i0(new df0.l() { // from class: r20.v
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.M0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response<TriggerHubAlarmSetting>> f() {
        return P0(this.f87608b.j4()).W0(1L).i0(new df0.l() { // from class: r20.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.x0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response<BatteryCamMultiInfo>> g() {
        return P0(this.f87608b.X3()).W0(1L).i0(new df0.l() { // from class: r20.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.m0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response<CommonStatus>> h() {
        return O0(this.f87608b.c4()).W0(1L).i0(new df0.l() { // from class: r20.q
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.r0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response<EmptyMap>> i(ClipsConfig clipsConfig) {
        return O0(this.f87608b.s4(clipsConfig)).W0(1L).i0(new df0.l() { // from class: r20.r
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.I0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response<EmptyMap>> j(String str) {
        return O0(this.f87608b.k4(str)).i0(new df0.l() { // from class: r20.a0
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.A0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response<ChargingMode>> k() {
        return O0(this.f87608b.b4()).W0(1L).i0(new df0.l() { // from class: r20.z
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.q0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response<EmptyMap>> l(BatCamAlarmPlan batCamAlarmPlan) {
        return O0(this.f87608b.m4(batCamAlarmPlan)).W0(1L).i0(new df0.l() { // from class: r20.e
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.C0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response<BatteryStatus>> m() {
        return O0(this.f87608b.a4()).W0(1L).i0(new df0.l() { // from class: r20.j
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.p0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response<EmptyMap>> n(BatteryConfig batteryConfig) {
        return O0(this.f87608b.o4(batteryConfig)).W0(1L).i0(new df0.l() { // from class: r20.n
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.E0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response<BatCamAlarmConfig>> o() {
        return O0(this.f87608b.U3()).W0(1L).i0(new df0.l() { // from class: r20.t
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.j0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response<MultiChildCameraSDCardInfos>> p(List<SingleChildCameraDeviceId> list) {
        return O0(this.f87608b.h4(list)).W0(1L).i0(new df0.l() { // from class: r20.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.v0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response> q(HubAlarmSoundConfig hubAlarmSoundConfig) {
        return O0(this.f87608b.t4(hubAlarmSoundConfig)).W0(1L).i0(new df0.l() { // from class: r20.c0
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.J0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response<InfLampIntensityConfig>> r() {
        return O0(this.f87608b.f4()).W0(1L).i0(new a());
    }

    @Override // r20.a
    public ze0.q<Response<EmptyMap>> s(BatCamAlarmConfig batCamAlarmConfig) {
        return O0(this.f87608b.l4(batCamAlarmConfig)).W0(1L).i0(new df0.l() { // from class: r20.h
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.B0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response<BatteryPowerSave>> t() {
        return O0(this.f87608b.Z3()).W0(1L).i0(new df0.l() { // from class: r20.k
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.o0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response<BatteryUseTime>> u() {
        return O0(this.f87608b.g4()).W0(1L).i0(new df0.l() { // from class: r20.l
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.u0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response<EmptyMap>> v(BatteryPowerSave batteryPowerSave) {
        return O0(this.f87608b.p4(batteryPowerSave)).W0(1L).i0(new df0.l() { // from class: r20.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.F0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response<ClipsConfig>> w() {
        return O0(this.f87608b.d4()).W0(1L).i0(new df0.l() { // from class: r20.x
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.s0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response<EmptyMap>> x(SirenStatusParams sirenStatusParams) {
        return O0(this.f87608b.x4(sirenStatusParams)).W0(1L).i0(new df0.l() { // from class: r20.b0
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.N0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response<EmptyMap>> y(boolean z11) {
        return O0(this.f87608b.r4(z11)).W0(1L).i0(new df0.l() { // from class: r20.d0
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.H0((Response) obj);
            }
        });
    }

    @Override // r20.a
    public ze0.q<Response<EmptyMap>> z(Boolean bool, Boolean bool2, Boolean bool3, String str) {
        return O0(this.f87608b.n4(bool, bool2, bool3, str)).W0(1L).i0(new df0.l() { // from class: r20.u
            @Override // df0.l
            public final Object apply(Object obj) {
                return g0.D0((Response) obj);
            }
        });
    }
}

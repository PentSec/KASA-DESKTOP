package s20;

import androidx.annotation.NonNull;
import com.tplink.iot.cloud.bean.thing.common.ThingSupportCategory;
import com.tplink.iot.cloud.bean.thing.result.SubThingScanListResult;
import com.tplink.libtapocameranetwork.common.EnumCameraTransportType;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.Model;
import com.tplink.libtapocameranetwork.model.MultipleRequest;
import com.tplink.libtapocameranetwork.model.MultipleResponse;
import com.tplink.libtapocameranetwork.model.Request;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.Wrappers;
import com.tplink.libtapocameranetwork.model.camerahub.AddPairingDeviceInfo;
import com.tplink.libtapocameranetwork.model.camerahub.AddPairingDeviceListResult;
import com.tplink.libtapocameranetwork.model.camerahub.AddScanChildDeviceInfo;
import com.tplink.libtapocameranetwork.model.camerahub.CameraHubModel;
import com.tplink.libtapocameranetwork.model.camerahub.CameraHubSettingComposite;
import com.tplink.libtapocameranetwork.model.camerahub.ChildDeviceComponentList;
import com.tplink.libtapocameranetwork.model.camerahub.ChildDeviceIdList;
import com.tplink.libtapocameranetwork.model.camerahub.ChildInheritInfoResult;
import com.tplink.libtapocameranetwork.model.camerahub.DeviceErrorList;
import com.tplink.libtapocameranetwork.model.camerahub.DeviceLoadInfo;
import com.tplink.libtapocameranetwork.model.camerahub.EmptyMap;
import com.tplink.libtapocameranetwork.model.camerahub.GenericChildDeviceList;
import com.tplink.libtapocameranetwork.model.camerahub.PageParams;
import com.tplink.libtapocameranetwork.model.camerahub.PairingDeviceList;
import com.tplink.libtapocameranetwork.model.camerahub.ScanChildDeviceList;
import com.tplink.libtapocameranetwork.model.camerahub.SetSirenStatusResult;
import com.tplink.libtapocameranetwork.model.camerahub.SirenConfig;
import com.tplink.libtapocameranetwork.model.camerahub.SirenConfigComposite;
import com.tplink.libtapocameranetwork.model.camerahub.SirenStatusParams;
import com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult;
import com.tplink.libtapocameranetwork.model.camerahub.SirenTypeList;
import java.util.List;
import m20.e8;
import u20.z7;

/* JADX INFO: compiled from: CameraHubProtocolImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class e0 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final e8 f88598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final f0 f88599b = new f0();

    public e0(@NonNull e8 e8Var) {
        this.f88598a = e8Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response A0(Response response) throws Exception {
        return CameraHubModel.resolveIoTSubFirstMethodResponseOrNull((Wrappers) response.getResult(), Boolean.class);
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
        return ((Wrappers) response.getResult()).getWrapperList().isEmpty() ? response.repack(new SetSirenStatusResult(null)) : response.repack((SetSirenStatusResult) Model.typeCastJson((Wrappers) response.getResult(), SetSirenStatusResult.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response E0(Response response) throws Exception {
        return response.repack(EmptyMap.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response F0(Response response) throws Exception {
        return response.repack(EmptyMap.INSTANCE);
    }

    private ze0.q<Response<Wrappers>> G0(final Request<MultipleRequest> request) {
        return this.f88598a.k4(null).P(new df0.l() { // from class: s20.p
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.v0(request, (z7) obj);
            }
        });
    }

    private ze0.q<Response<MultipleResponse>> H0(final Request<MultipleRequest> request) {
        return this.f88598a.k4(null).P(new df0.l() { // from class: s20.w
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.w0(request, (z7) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response d0(Response response) throws Exception {
        return response.repack((AddPairingDeviceListResult) Model.typeCastJson((Wrappers) response.getResult(), AddPairingDeviceListResult.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response e0(Response response) throws Exception {
        return response.repack(EmptyMap.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response f0(Class cls, Response response) throws Exception {
        return CameraHubModel.getControlChildResponseFromWrappers((Wrappers) response.getResult(), cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t g0(String str, Request request, final Class cls, z7 z7Var) throws Exception {
        return z7Var.Ca(this.f88599b.W3(str, request)).W0(1L).i0(new df0.l() { // from class: s20.v
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.f0(cls, (Response) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response h0(Response response) throws Exception {
        return response.repack(CameraHubModel.getChildDeviceComponentListFromWrappers((Wrappers) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response i0(Response response) throws Exception {
        return response.repack(CameraHubModel.getChildDeviceListFromWrappers((Wrappers) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response j0(Response response) throws Exception {
        return CameraHubModel.resolveIoTSubFirstMethodResponseOrNull((Wrappers) response.getResult(), ChildInheritInfoResult.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response k0(Response response) throws Exception {
        return response.repack((DeviceLoadInfo) Model.typeCastJson((Wrappers) response.getResult(), DeviceLoadInfo.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response l0(Response response) throws Exception {
        return response.repack((PairingDeviceList) Model.typeCastJson((Wrappers) response.getResult(), PairingDeviceList.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response m0(Response response) throws Exception {
        return response.repack((ScanChildDeviceList) Model.typeCastJson((Wrappers) response.getResult(), ScanChildDeviceList.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response n0(Response response) throws Exception {
        return response.repack((SubThingScanListResult) Model.typeCastJson((Wrappers) response.getResult(), SubThingScanListResult.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response o0(Response response) throws Exception {
        return response.repack(CameraHubSettingComposite.INSTANCE.fromMultipleResponse((MultipleResponse) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response p0(Response response) throws Exception {
        return response.repack(CameraHubSettingComposite.INSTANCE.fromMultipleResponse((MultipleResponse) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response q0(Response response) throws Exception {
        return response.repack((SirenConfig) Model.typeCastJson((Wrappers) response.getResult(), SirenConfig.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response r0(Response response) throws Exception {
        return response.repack(SirenConfigComposite.INSTANCE.fromMultipleResponse((MultipleResponse) response.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response s0(Response response) throws Exception {
        return response.repack((SirenStatusResult) Model.typeCastJson((Wrappers) response.getResult(), SirenStatusResult.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response t0(Response response) throws Exception {
        return response.repack((SirenTypeList) Model.typeCastJson((Wrappers) response.getResult(), SirenTypeList.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response u0(Response response) throws Exception {
        return response.repack((ThingSupportCategory) Model.typeCastJson((Wrappers) response.getResult(), ThingSupportCategory.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t v0(Request request, z7 z7Var) throws Exception {
        return z7Var.Ca(request);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t w0(Request request, z7 z7Var) throws Exception {
        return z7Var.Da(request);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response x0(Response response) throws Exception {
        return response.repack((DeviceErrorList) Model.typeCastJson((Wrappers) response.getResult(), DeviceErrorList.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response y0(Response response) throws Exception {
        return response.repack(EmptyMap.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response z0(Response response) throws Exception {
        return CameraHubModel.resolveIoTSubFirstMethodResponseOrNull((Wrappers) response.getResult(), Boolean.class);
    }

    @Override // s20.a
    public ze0.q<Response<SirenStatusResult>> a() {
        return G0(this.f88599b.h4()).W0(1L).i0(new df0.l() { // from class: s20.s
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.s0((Response) obj);
            }
        });
    }

    @Override // s20.a
    public ze0.q<Response<EmptyMap>> b(@NonNull List<AddScanChildDeviceInfo> list) {
        return G0(this.f88599b.V3(list)).W0(1L).i0(new df0.l() { // from class: s20.y
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.e0((Response) obj);
            }
        });
    }

    @Override // s20.a
    public ze0.q<Response<DeviceErrorList>> c(ChildDeviceIdList childDeviceIdList) {
        return G0(this.f88599b.k4(childDeviceIdList)).W0(1L).i0(new df0.l() { // from class: s20.t
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.x0((Response) obj);
            }
        });
    }

    @Override // s20.a
    public ze0.q<Response<EmptyMap>> d(String str, String str2, String str3) {
        return G0(this.f88599b.l4(str, str2, str3)).W0(1L).i0(new df0.l() { // from class: s20.o
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.y0((Response) obj);
            }
        });
    }

    @Override // s20.a
    public ze0.q<Response<DeviceLoadInfo>> e() {
        return G0(this.f88599b.c4()).W0(1L).i0(new df0.l() { // from class: s20.u
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.k0((Response) obj);
            }
        });
    }

    @Override // s20.a
    public ze0.q<Response<EmptyMap>> f(SirenConfig sirenConfig) {
        return G0(this.f88599b.o4(sirenConfig)).W0(1L).i0(new df0.l() { // from class: s20.q
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.C0((Response) obj);
            }
        });
    }

    @Override // s20.a
    public ze0.q<Response<ChildDeviceComponentList>> g(PageParams pageParams) {
        return G0(this.f88599b.Z3(pageParams)).W0(1L).i0(new df0.l() { // from class: s20.l
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.h0((Response) obj);
            }
        });
    }

    @Override // s20.a
    public ze0.q<Response<SetSirenStatusResult>> h(SirenStatusParams sirenStatusParams) {
        return G0(this.f88599b.p4(sirenStatusParams)).W0(1L).i0(new df0.l() { // from class: s20.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.D0((Response) obj);
            }
        });
    }

    @Override // s20.a
    public ze0.q<Response<GenericChildDeviceList>> i(PageParams pageParams) {
        return G0(this.f88599b.a4(pageParams)).W0(1L).i0(new df0.l() { // from class: s20.j
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.i0((Response) obj);
            }
        });
    }

    @Override // s20.a
    public ze0.q<Response<SirenTypeList>> j() {
        return G0(this.f88599b.i4()).W0(1L).i0(new df0.l() { // from class: s20.a0
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.t0((Response) obj);
            }
        });
    }

    @Override // s20.a
    public ze0.q<Response<Boolean>> k(String str, String str2, String str3) {
        return G0(this.f88599b.m4(str, str2, str3)).W0(1L).i0(new df0.l() { // from class: s20.f
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.z0((Response) obj);
            }
        });
    }

    @Override // s20.a
    public ze0.q<Response> l(List<String> list) {
        return H0(this.f88599b.n3(list)).i0(new df0.l() { // from class: s20.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.B0((Response) obj);
            }
        });
    }

    @Override // s20.a
    public ze0.q<Response<CameraHubSettingComposite>> m(@NonNull CameraComponent cameraComponent) {
        return H0(this.f88599b.u1(cameraComponent)).i0(new df0.l() { // from class: s20.k
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.o0((Response) obj);
            }
        });
    }

    @Override // s20.a
    public ze0.q<Response<PairingDeviceList>> n(@NonNull List<String> list) {
        return G0(this.f88599b.d4(list)).W0(1L).i0(new df0.l() { // from class: s20.m
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.l0((Response) obj);
            }
        });
    }

    @Override // s20.a
    public ze0.q<Response<ThingSupportCategory>> o() {
        return G0(this.f88599b.j4()).W0(1L).i0(new df0.l() { // from class: s20.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.u0((Response) obj);
            }
        });
    }

    @Override // s20.a
    public ze0.q<Response<SirenConfig>> p() {
        return G0(this.f88599b.f4()).W0(1L).i0(new df0.l() { // from class: s20.x
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.q0((Response) obj);
            }
        });
    }

    @Override // s20.a
    public ze0.q<Response<ChildInheritInfoResult>> q(String str) {
        return G0(this.f88599b.b4(str)).W0(1L).i0(new df0.l() { // from class: s20.n
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.j0((Response) obj);
            }
        });
    }

    @Override // s20.a
    public ze0.q<Response<ScanChildDeviceList>> r() {
        return G0(this.f88599b.e4(null)).W0(1L).i0(new df0.l() { // from class: s20.d0
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.m0((Response) obj);
            }
        });
    }

    @Override // s20.a
    public ze0.q<Response<Boolean>> s(String str, boolean z11) {
        return G0(this.f88599b.n4(str, z11)).W0(1L).i0(new df0.l() { // from class: s20.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.A0((Response) obj);
            }
        });
    }

    @Override // s20.a
    public ze0.q<Response<AddPairingDeviceListResult>> t(@NonNull List<AddPairingDeviceInfo> list) {
        return G0(this.f88599b.U3(list)).W0(1L).i0(new df0.l() { // from class: s20.c0
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.d0((Response) obj);
            }
        });
    }

    @Override // s20.a
    public <T> ze0.q<Response<T>> u(final String str, final Request request, final Class<T> cls) {
        return (ze0.q<Response<T>>) this.f88598a.k4(EnumCameraTransportType.LOCAL).P(new df0.l() { // from class: s20.h
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f88600a.g0(str, request, cls, (z7) obj);
            }
        });
    }

    @Override // s20.a
    public ze0.q<Response<CameraHubSettingComposite>> v(@NonNull CameraComponent cameraComponent) {
        return H0(this.f88599b.Y3(cameraComponent)).i0(new df0.l() { // from class: s20.i
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.p0((Response) obj);
            }
        });
    }

    @Override // s20.a
    public ze0.q<Response<EmptyMap>> w() {
        return G0(this.f88599b.r4()).W0(1L).i0(new df0.l() { // from class: s20.r
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.F0((Response) obj);
            }
        });
    }

    @Override // s20.a
    public ze0.q<Response<SubThingScanListResult>> x(@NonNull List<String> list) {
        return G0(this.f88599b.e4(list)).W0(1L).i0(new df0.l() { // from class: s20.z
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.n0((Response) obj);
            }
        });
    }

    @Override // s20.a
    public ze0.q<Response<SirenConfigComposite>> y() {
        return H0(this.f88599b.g4()).i0(new df0.l() { // from class: s20.b0
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.r0((Response) obj);
            }
        });
    }

    @Override // s20.a
    public ze0.q<Response<EmptyMap>> z(@NonNull List<String> list) {
        return G0(this.f88599b.q4(list)).W0(1L).i0(new df0.l() { // from class: s20.e
            @Override // df0.l
            public final Object apply(Object obj) {
                return e0.E0((Response) obj);
            }
        });
    }
}

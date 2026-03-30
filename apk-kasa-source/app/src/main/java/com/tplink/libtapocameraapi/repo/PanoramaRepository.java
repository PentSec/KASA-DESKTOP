package com.tplink.libtapocameraapi.repo;

import com.tplink.iot.cloud.bean.thing.result.ThingPanoramaViewResult;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.AbsoluteMoveInfo;
import com.tplink.libtapocameranetwork.model.CalibratedParam;
import com.tplink.libtapocameranetwork.model.CoverConfigInfo;
import com.tplink.libtapocameranetwork.model.FieldOfViewInfo;
import com.tplink.libtapocameranetwork.model.MotorAngleRange;
import com.tplink.libtapocameranetwork.model.PanoramaInfo;
import java.io.File;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes6.dex */
public class PanoramaRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CalibratedParam f66106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FieldOfViewInfo f66107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MotorAngleRange f66108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f66109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ThingCloudRepository f66110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TPCameraDeviceContext f66111g;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f66112a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f66113b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public double[] f66114c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public double[] f66115d;

        public a(int i11, int i12, double[] dArr, double[] dArr2) {
            this.f66112a = i11;
            this.f66113b = i12;
            this.f66114c = dArr;
            this.f66115d = dArr2;
        }
    }

    public PanoramaRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f66111g = tPCameraDeviceContext;
        this.f66110f = (ThingCloudRepository) s7.b.a(u10.a.g(), ThingCloudRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(CalibratedParam calibratedParam) throws Exception {
        this.f66106b = calibratedParam;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(FieldOfViewInfo fieldOfViewInfo) throws Exception {
        this.f66107c = fieldOfViewInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean W(CoverConfigInfo coverConfigInfo) throws Exception {
        return Boolean.valueOf(coverConfigInfo.getConfig() != null && "on".equals(coverConfigInfo.getConfig().getEnabled()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X(MotorAngleRange motorAngleRange) throws Exception {
        this.f66108d = motorAngleRange;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ a Y(float f11, CalibratedParam calibratedParam, FieldOfViewInfo fieldOfViewInfo) throws Exception {
        return new a(xc0.e.a(f11, fieldOfViewInfo.getHFieldOfView()), fieldOfViewInfo.getHFieldOfView(), calibratedParam.getCaliParamsK(), calibratedParam.getCaliParamsD());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(String str) throws Exception {
        this.f66109e = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t a0(float f11, String str) throws Exception {
        return T(new AbsoluteMoveInfo(String.valueOf(f11), str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean b0(CalibratedParam calibratedParam, FieldOfViewInfo fieldOfViewInfo, MotorAngleRange motorAngleRange) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PanoramaInfo c0(float f11, int i11, FieldOfViewInfo fieldOfViewInfo, MotorAngleRange motorAngleRange) throws Exception {
        int hFieldOfView = fieldOfViewInfo.getHFieldOfView();
        int iA = xc0.e.a(f11, hFieldOfView);
        String[] strArrB = xc0.e.b(f11, hFieldOfView, motorAngleRange.getXAngleRange());
        return new PanoramaInfo(iA, i11, strArrB[0], strArrB[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e d0(File file, int i11, Integer num) throws Exception {
        return this.f66110f.z1(this.f66111g.getThingUrl(), this.f66111g.getThingName(), i11, MultipartBody.Part.createFormData("file", "panorama.jpg", RequestBody.create((MediaType) null, file)));
    }

    public ze0.a J() {
        return (this.f66111g.getThingUrl() == null || this.f66111g.getThingName() == null) ? ze0.a.p(new Exception("")) : this.f66110f.K(this.f66111g.getThingUrl(), this.f66111g.getThingName());
    }

    public ze0.q<CalibratedParam> K() {
        CalibratedParam calibratedParam = this.f66106b;
        return calibratedParam != null ? ze0.q.h0(calibratedParam) : t().G2().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.kc
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66479a.U((CalibratedParam) obj);
            }
        });
    }

    public ze0.q<FieldOfViewInfo> L() {
        FieldOfViewInfo fieldOfViewInfo = this.f66107c;
        return fieldOfViewInfo != null ? ze0.q.h0(fieldOfViewInfo) : t().H2().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.lc
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66502a.V((FieldOfViewInfo) obj);
            }
        });
    }

    public ze0.q<ThingPanoramaViewResult> M() {
        return (this.f66111g.getThingUrl() == null || this.f66111g.getThingName() == null) ? ze0.q.h0(new ThingPanoramaViewResult()) : this.f66110f.f0(this.f66111g.getThingUrl(), this.f66111g.getThingName());
    }

    public ze0.q<Boolean> N() {
        return t().O2().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.dc
            @Override // df0.l
            public final Object apply(Object obj) {
                return PanoramaRepository.W((CoverConfigInfo) obj);
            }
        });
    }

    public ze0.q<MotorAngleRange> O() {
        MotorAngleRange motorAngleRange = this.f66108d;
        return motorAngleRange != null ? ze0.q.h0(motorAngleRange) : t().z3().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.ec
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66356a.X((MotorAngleRange) obj);
            }
        });
    }

    public ze0.q<a> P(final float f11) {
        return ze0.q.m1(K(), L(), new df0.c() { // from class: com.tplink.libtapocameraapi.repo.ic
            @Override // df0.c
            public final Object apply(Object obj, Object obj2) {
                return PanoramaRepository.Y(f11, (CalibratedParam) obj, (FieldOfViewInfo) obj2);
            }
        });
    }

    public ze0.q<PanoramaInfo> Q() {
        return t().K3().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public ze0.q<String> R() {
        String str = this.f66109e;
        return str != null ? ze0.q.h0(str) : Q().i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.fc
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((PanoramaInfo) obj).getTiltCenter();
            }
        }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.gc
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66397a.Z((String) obj);
            }
        });
    }

    public ze0.q<Boolean> S(final float f11) {
        return R().P(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.cc
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66313a.a0(f11, (String) obj);
            }
        });
    }

    public ze0.q<Boolean> T(AbsoluteMoveInfo absoluteMoveInfo) {
        return t().w4(absoluteMoveInfo).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public void e0() {
        ze0.q.n1(K(), L(), O(), new df0.h() { // from class: com.tplink.libtapocameraapi.repo.jc
            @Override // df0.h
            public final Object a(Object obj, Object obj2, Object obj3) {
                return PanoramaRepository.b0((CalibratedParam) obj, (FieldOfViewInfo) obj2, (MotorAngleRange) obj3);
            }
        }).L0();
    }

    public ze0.q<Boolean> f0(float f11) {
        return g0(f11, 3000);
    }

    public ze0.q<Boolean> g0(final float f11, final int i11) {
        return ze0.q.m1(L(), O(), new df0.c() { // from class: com.tplink.libtapocameraapi.repo.mc
            @Override // df0.c
            public final Object apply(Object obj, Object obj2) {
                return PanoramaRepository.c0(f11, i11, (FieldOfViewInfo) obj, (MotorAngleRange) obj2);
            }
        }).P(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.nc
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66538a.h0((PanoramaInfo) obj);
            }
        });
    }

    public ze0.q<Boolean> h0(PanoramaInfo panoramaInfo) {
        return t().C8(panoramaInfo).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public ze0.q<Boolean> i0() {
        return t().g9().k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public ze0.q<Boolean> j0() {
        return t().i9().k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public ze0.a k0(final File file, final int i11) {
        return (this.f66111g.getThingUrl() == null || this.f66111g.getThingName() == null) ? ze0.a.p(new Exception("")) : ze0.q.h0(1).T(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.hc
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66419a.d0(file, i11, (Integer) obj);
            }
        });
    }
}

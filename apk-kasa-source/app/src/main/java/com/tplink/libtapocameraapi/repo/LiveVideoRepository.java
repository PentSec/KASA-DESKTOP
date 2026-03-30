package com.tplink.libtapocameraapi.repo;

import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.FrameRate;
import com.tplink.libtapocameranetwork.model.Light;
import com.tplink.libtapocameranetwork.model.NightMode;
import com.tplink.libtapocameranetwork.model.ResolutionType;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.VideoCapabilities;
import com.tplink.libtapocameranetwork.model.VideoCapability;
import com.tplink.libtapocameranetwork.model.VideoQuality;
import com.tplink.libtapocameranetwork.model.VideoRatio;
import com.tplink.libtapocameranetwork.net.CameraException;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class LiveVideoRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MutableLiveData<NightMode> f66066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private VideoCapability f66067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private VideoCapability f66068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f66069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f66070f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f66071g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f66072h;

    public LiveVideoRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f66066b = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(Throwable th2) {
        boolean z11 = th2 instanceof CameraException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U(NightMode nightMode) {
        this.f66066b.postValue(nightMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(String str, Response response) throws Exception {
        if (!response.isSuccess() || response.getResult() == null) {
            return;
        }
        if (str != null) {
            this.f66069e = str;
        }
        VideoCapabilities videoCapabilities = (VideoCapabilities) response.getResult();
        this.f66067c = videoCapabilities.getMain();
        this.f66068d = videoCapabilities.getMinor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a0(NightMode nightMode) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0(VideoQuality videoQuality) throws Exception {
        this.f66071g = videoQuality.getResolution();
        this.f66072h = videoQuality.isHDROn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean c0(VideoQuality videoQuality) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0(FrameRate frameRate, Boolean bool) throws Exception {
        this.f66070f = frameRate.getFrameRate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e0(boolean z11, Boolean bool) throws Exception {
        this.f66072h = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f0(boolean z11, Throwable th2) throws Exception {
        this.f66072h = !z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean g0(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean i0(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    public String L() {
        return this.f66070f;
    }

    public ResolutionType M() {
        ResolutionType resolutionTypeFromString;
        ResolutionType resolutionType = ResolutionType.HD_4M;
        VideoCapability videoCapability = this.f66067c;
        if (videoCapability == null || videoCapability.getResolutions() == null) {
            return resolutionType;
        }
        List<String> resolutions = this.f66067c.getResolutions();
        return (resolutions.isEmpty() || resolutions.get(0) == null || (resolutionTypeFromString = ResolutionType.fromString(resolutions.get(0))) == null) ? resolutionType : resolutionTypeFromString;
    }

    public ResolutionType N() {
        ResolutionType resolutionTypeFromString;
        ResolutionType resolutionType = ResolutionType.HD_720P;
        VideoCapability videoCapability = this.f66068d;
        if (videoCapability == null || videoCapability.getResolutions() == null) {
            return resolutionType;
        }
        List<String> resolutions = this.f66068d.getResolutions();
        return (resolutions.isEmpty() || resolutions.get(0) == null || (resolutionTypeFromString = ResolutionType.fromString(resolutions.get(0))) == null) ? resolutionType : resolutionTypeFromString;
    }

    public MutableLiveData<NightMode> O() {
        return this.f66066b;
    }

    public ze0.q<Boolean> P(final String str) {
        String str2;
        return (this.f66067c == null || (str2 = this.f66069e) == null || !str2.equals(str)) ? t().p4().R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.k8
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66476a.Z(str, (Response) obj);
            }
        }).k(t20.m.o()) : ze0.q.h0(Boolean.TRUE);
    }

    public VideoCapability Q() {
        return this.f66067c;
    }

    public VideoRatio R() {
        VideoCapability videoCapability = this.f66067c;
        return videoCapability == null ? VideoRatio.WIDTH_HEIGHT_16_9 : videoCapability.getVideoRatio();
    }

    public String S() {
        return this.f66071g;
    }

    public boolean V() {
        return this.f66072h;
    }

    public boolean W() {
        VideoCapability videoCapability = this.f66067c;
        return videoCapability != null && videoCapability.isSupportChangeFrameRate();
    }

    public boolean X() {
        VideoCapability videoCapability = this.f66067c;
        return (videoCapability == null || videoCapability.getMinorStreamSupport() == null || !this.f66067c.isSupportMinorStreamSwitch()) ? false : true;
    }

    public boolean Y() {
        VideoCapability videoCapability = this.f66067c;
        return (videoCapability == null || videoCapability.getHdrs() == null || this.f66067c.getHdrs().isEmpty()) ? false : true;
    }

    public ze0.q<Boolean> j0() {
        return t().R2().k(t20.m.i()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.t8
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((Light) obj).getNightMode();
            }
        }).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.u8
            @Override // df0.g
            public final void accept(Object obj) {
                this.f66657a.U((NightMode) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.j8
            @Override // df0.l
            public final Object apply(Object obj) {
                return LiveVideoRepository.a0((NightMode) obj);
            }
        }).E(new i8(this));
    }

    public ze0.q<Boolean> k0() {
        return t().w3().k(t20.m.i()).R0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.o8
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66551a.b0((VideoQuality) obj);
            }
        }).o0(bf0.a.a()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.p8
            @Override // df0.l
            public final Object apply(Object obj) {
                return LiveVideoRepository.c0((VideoQuality) obj);
            }
        }).E(new i8(this));
    }

    public ze0.q<Boolean> l0(final FrameRate frameRate) {
        return t().V7(frameRate).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.l8
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66495a.d0(frameRate, (Boolean) obj);
            }
        }).E(new i8(this));
    }

    public void m0(String str) {
        this.f66070f = str;
    }

    public ze0.q<Boolean> n0(final boolean z11) {
        return t().X7(null, z11).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.q8
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66581a.e0(z11, (Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.r8
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66597a.f0(z11, (Throwable) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.s8
            @Override // df0.l
            public final Object apply(Object obj) {
                return LiveVideoRepository.g0((Boolean) obj);
            }
        });
    }

    public ze0.q<Boolean> o0(NightMode nightMode) {
        return t().x8(nightMode).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).E(new i8(this)).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.m8
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                LiveVideoRepository.h0((Boolean) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.n8
            @Override // df0.l
            public final Object apply(Object obj) {
                return LiveVideoRepository.i0((Boolean) obj);
            }
        });
    }

    public void p0(VideoCapability videoCapability) {
        if (videoCapability != null) {
            this.f66067c = videoCapability;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h0(Boolean bool) throws Exception {
    }
}

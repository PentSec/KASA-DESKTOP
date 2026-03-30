package com.tplink.libtapocameraapi.repo;

import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.ClipsConfig;
import com.tplink.libtapocameranetwork.model.Response;

/* JADX INFO: loaded from: classes6.dex */
public class BatteryClipsSettingRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ClipsConfig f65928b;

    public BatteryClipsSettingRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f65928b = new ClipsConfig();
    }

    private r20.a C() {
        return t().F2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean F(Response response) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(ClipsConfig clipsConfig, Boolean bool) throws Exception {
        E(clipsConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void E(ClipsConfig clipsConfig) {
        this.f65928b = clipsConfig;
    }

    public ze0.q<ClipsConfig> D() {
        return C().w().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.s1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66611a.E((ClipsConfig) obj);
            }
        });
    }

    public ze0.a H(final ClipsConfig clipsConfig) {
        return C().i(clipsConfig).R0(jf0.a.c()).o0(bf0.a.a()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.t1
            @Override // df0.l
            public final Object apply(Object obj) {
                return BatteryClipsSettingRepository.F((Response) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.u1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66652a.G(clipsConfig, (Boolean) obj);
            }
        }).b0();
    }
}

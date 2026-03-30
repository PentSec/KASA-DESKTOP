package com.tplink.libtapocameraapi.repo;

import com.tplink.libtapocameranetwork.TPCameraDeviceContext;

/* JADX INFO: loaded from: classes6.dex */
public class RecordAudioRepository extends CameraSettingRepository {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f66169g;

    public RecordAudioRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f66169g = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W1(boolean z11, Boolean bool) throws Exception {
        this.f66169g = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X1(boolean z11, Throwable th2) throws Exception {
        this.f66169g = !z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean Y1(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    public boolean V1() {
        return this.f66169g;
    }

    public ze0.q<Boolean> Z1(final boolean z11) {
        return t().M8(z11).E(new bb.d()).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.gg
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66403a.W1(z11, (Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.hg
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66427a.X1(z11, (Throwable) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.ig
            @Override // df0.l
            public final Object apply(Object obj) {
                return RecordAudioRepository.Y1((Boolean) obj);
            }
        });
    }

    public void a2(boolean z11) {
        this.f66169g = z11;
    }
}

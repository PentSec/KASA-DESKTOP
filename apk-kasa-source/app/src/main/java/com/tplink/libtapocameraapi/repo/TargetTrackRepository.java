package com.tplink.libtapocameraapi.repo;

import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.TargetTrackInfo;

/* JADX INFO: loaded from: classes6.dex */
public class TargetTrackRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MutableLiveData<Boolean> f66181b;

    public TargetTrackRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f66181b = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(Response response) throws Exception {
        this.f66181b.setValue(Boolean.valueOf("on".equals(((TargetTrackInfo) response.getResult()).getEnabled())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean I(Response response) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(boolean z11, Response response) throws Exception {
        this.f66181b.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean L(Response response) throws Exception {
        return Boolean.TRUE;
    }

    public ze0.q<Boolean> F() {
        return t().h4().R0(jf0.a.c()).o0(bf0.a.a()).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.ch
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                TargetTrackRepository.G((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.dh
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66337a.H((Response) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.eh
            @Override // df0.l
            public final Object apply(Object obj) {
                return TargetTrackRepository.I((Response) obj);
            }
        });
    }

    public ze0.q<Boolean> M(final boolean z11) {
        return t().V8(z11).R0(jf0.a.c()).o0(bf0.a.a()).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.fh
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                TargetTrackRepository.J((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.gh
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66405a.K(z11, (Response) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.hh
            @Override // df0.l
            public final Object apply(Object obj) {
                return TargetTrackRepository.L((Response) obj);
            }
        });
    }

    public void N(TargetTrackInfo targetTrackInfo) {
        if (targetTrackInfo != null) {
            this.f66181b.postValue(Boolean.valueOf(OptionSwitch.isOn(targetTrackInfo.getEnabled())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void G(Throwable th2) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void J(Throwable th2) throws Exception {
    }
}

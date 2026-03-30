package com.tplink.libtapocameraapi.repo;

import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.Light;
import com.tplink.libtapocameranetwork.model.NightMode;
import com.tplink.libtapocameranetwork.model.Response;

/* JADX INFO: loaded from: classes6.dex */
public class SmartLightRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f66178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MutableLiveData<Boolean> f66179c;

    public SmartLightRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f66178b = false;
        this.f66179c = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(Response response) throws Exception {
        boolean z11 = NightMode.AUTO == ((Light) response.getResult()).getNightMode();
        this.f66178b = z11;
        this.f66179c.postValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean G(Response response) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(boolean z11, Response response) throws Exception {
        this.f66178b = z11;
        this.f66179c.postValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean I(Response response) throws Exception {
        return Boolean.TRUE;
    }

    public MutableLiveData<Boolean> D() {
        return this.f66179c;
    }

    public ze0.q<Boolean> E() {
        return t().R2().G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.wg
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66704a.F((Response) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.xg
            @Override // df0.l
            public final Object apply(Object obj) {
                return SmartLightRepository.G((Response) obj);
            }
        }).R0(jf0.a.c());
    }

    public ze0.q<Boolean> J(final boolean z11) {
        return t().x8(z11 ? NightMode.AUTO : NightMode.DAY).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.yg
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66741a.H(z11, (Response) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.zg
            @Override // df0.l
            public final Object apply(Object obj) {
                return SmartLightRepository.I((Response) obj);
            }
        }).R0(jf0.a.c());
    }
}

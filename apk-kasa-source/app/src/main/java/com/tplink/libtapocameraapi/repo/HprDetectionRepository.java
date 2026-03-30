package com.tplink.libtapocameraapi.repo;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.base.CameraBaseRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.DetectionBean;
import com.tplink.libtapocameranetwork.model.Switch;

/* JADX INFO: loaded from: classes6.dex */
public class HprDetectionRepository extends CameraBaseRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MutableLiveData<Boolean> f66049b;

    public HprDetectionRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f66049b = new MutableLiveData<>(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean D(DetectionBean detectionBean) throws Exception {
        this.f66049b.postValue(Boolean.valueOf(TextUtils.equals(detectionBean.getEnabled(), Switch.ON.getValue())));
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(boolean z11, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f66049b.postValue(Boolean.valueOf(z11));
        }
    }

    public boolean B() {
        return g80.i.j(this.f66049b);
    }

    public MutableLiveData<Boolean> C() {
        return this.f66049b;
    }

    public ze0.q<Boolean> F() {
        return t().k3().k(t20.m.i()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.b7
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66219a.D((DetectionBean) obj);
            }
        }).o0(bf0.a.a());
    }

    public ze0.q<Boolean> G(final boolean z11) {
        return t().Y7(z11).k(t20.m.o()).R0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.c7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66245a.E(z11, (Boolean) obj);
            }
        }).o0(bf0.a.a());
    }

    public void H(DetectionBean detectionBean) {
        this.f66049b.postValue(Boolean.valueOf(TextUtils.equals(detectionBean.getEnabled(), Switch.ON.getValue())));
    }
}

package com.tplink.libtapocameraapi.repo;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.base.CameraBaseRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.DetectionBean;
import com.tplink.libtapocameranetwork.model.Switch;

/* JADX INFO: loaded from: classes6.dex */
public class ExpressionDetectionRepository extends CameraBaseRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MutableLiveData<Boolean> f66029b;

    public ExpressionDetectionRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f66029b = new MutableLiveData<>(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean D(DetectionBean detectionBean) throws Exception {
        this.f66029b.postValue(Boolean.valueOf(TextUtils.equals(detectionBean.getEnabled(), Switch.ON.getValue())));
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean E(boolean z11, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f66029b.postValue(Boolean.valueOf(z11));
        }
        return Boolean.TRUE;
    }

    public boolean B() {
        return g80.i.j(this.f66029b);
    }

    public MutableLiveData<Boolean> C() {
        return this.f66029b;
    }

    public ze0.q<Boolean> F() {
        return t().b3().k(t20.m.i()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.x5
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66710a.D((DetectionBean) obj);
            }
        }).o0(bf0.a.a());
    }

    public ze0.q<Boolean> G(final boolean z11) {
        return t().S7(z11).k(t20.m.o()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.w5
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66690a.E(z11, (Boolean) obj);
            }
        }).o0(bf0.a.a());
    }

    public void H(DetectionBean detectionBean) {
        this.f66029b.postValue(Boolean.valueOf(TextUtils.equals(detectionBean.getEnabled(), Switch.ON.getValue())));
    }
}

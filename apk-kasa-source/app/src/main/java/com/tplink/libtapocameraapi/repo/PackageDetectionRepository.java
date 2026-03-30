package com.tplink.libtapocameraapi.repo;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.DetectionBean;
import com.tplink.libtapocameranetwork.model.Switch;

/* JADX INFO: loaded from: classes6.dex */
public class PackageDetectionRepository extends CameraSettingRepository {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final MutableLiveData<Boolean> f66105g;

    public PackageDetectionRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f66105g = new MutableLiveData<>(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean W1(DetectionBean detectionBean) throws Exception {
        if (TextUtils.isEmpty(detectionBean.getEnabled())) {
            return Boolean.FALSE;
        }
        this.f66105g.postValue(Boolean.valueOf(TextUtils.equals(detectionBean.getEnabled(), Switch.ON.getValue())));
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X1(boolean z11, Boolean bool) throws Exception {
        if (org.apache.commons.lang.b.d(bool)) {
            this.f66105g.postValue(Boolean.valueOf(z11));
        }
    }

    public boolean U1() {
        return g80.i.j(this.f66105g);
    }

    public MutableLiveData<Boolean> V1() {
        return this.f66105g;
    }

    public ze0.q<Boolean> Y1() {
        return t().J3().k(t20.m.i()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.ac
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66203a.W1((DetectionBean) obj);
            }
        }).o0(bf0.a.a());
    }

    public ze0.q<Boolean> Z1(final boolean z11) {
        return t().B8(z11).k(t20.m.o()).R0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.bc
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66229a.X1(z11, (Boolean) obj);
            }
        }).o0(bf0.a.a());
    }

    public void a2(DetectionBean detectionBean) {
        this.f66105g.postValue(Boolean.valueOf(TextUtils.equals(detectionBean.getEnabled(), Switch.ON.getValue())));
    }
}

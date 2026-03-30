package com.tplink.libtapocameraapi.repo;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.base.CameraBaseRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.DetectionBean;
import com.tplink.libtapocameranetwork.model.Switch;

/* JADX INFO: loaded from: classes6.dex */
public class VehicleDetectionRepository extends CameraBaseRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MutableLiveData<Boolean> f66186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MutableLiveData<Integer> f66187c;

    public VehicleDetectionRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f66186b = new MutableLiveData<>(Boolean.FALSE);
        this.f66187c = new MutableLiveData<>(10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean F(DetectionBean detectionBean) throws Exception {
        if (TextUtils.isEmpty(detectionBean.getEnabled()) || TextUtils.isEmpty(detectionBean.getSensitivity())) {
            return Boolean.FALSE;
        }
        this.f66186b.postValue(Boolean.valueOf(TextUtils.equals(detectionBean.getEnabled(), Switch.ON.getValue())));
        this.f66187c.postValue(Integer.valueOf(Integer.parseInt(detectionBean.getSensitivity())));
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(boolean z11, int i11, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f66186b.postValue(Boolean.valueOf(z11));
            this.f66187c.postValue(Integer.valueOf(i11));
        }
    }

    public boolean B() {
        return g80.i.j(this.f66186b);
    }

    public int C() {
        return ((Integer) g80.i.f(this.f66187c, 10)).intValue();
    }

    public MutableLiveData<Boolean> D() {
        return this.f66186b;
    }

    public MutableLiveData<Integer> E() {
        return this.f66187c;
    }

    public ze0.q<Boolean> H() {
        return t().o4().k(t20.m.i()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.lh
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66510a.F((DetectionBean) obj);
            }
        }).o0(bf0.a.a());
    }

    public ze0.q<Boolean> I(final boolean z11, final int i11) {
        return t().Z8(z11, i11).k(t20.m.o()).R0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.mh
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66524a.G(z11, i11, (Boolean) obj);
            }
        }).o0(bf0.a.a());
    }

    public void J(DetectionBean detectionBean) {
        this.f66186b.postValue(Boolean.valueOf(TextUtils.equals(detectionBean.getEnabled(), Switch.ON.getValue())));
        this.f66187c.postValue(Integer.valueOf(detectionBean.getSensitivity() != null ? Integer.parseInt(detectionBean.getSensitivity()) : 10));
    }
}

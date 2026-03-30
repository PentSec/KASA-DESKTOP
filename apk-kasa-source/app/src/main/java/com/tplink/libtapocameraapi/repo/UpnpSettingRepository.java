package com.tplink.libtapocameraapi.repo;

import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.UpnpInfo;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;

/* JADX INFO: loaded from: classes6.dex */
public class UpnpSettingRepository extends CameraSettingRepository {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MutableLiveData<Boolean> f66182g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    CommonCameraRepository f66183h;

    class a implements df0.g<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f66184a;

        a(boolean z11) {
            this.f66184a = z11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            UpnpSettingRepository.this.f66182g.postValue(Boolean.valueOf(this.f66184a));
            CommonCameraRepository commonCameraRepository = UpnpSettingRepository.this.f66183h;
            if (commonCameraRepository != null) {
                commonCameraRepository.refreshDeviceInfo().L0();
            }
        }
    }

    public UpnpSettingRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f66182g = new MutableLiveData<>();
        if (tPCameraDeviceContext != null) {
            this.f66183h = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(tPCameraDeviceContext.getDeviceIdMD5(), CommonCameraRepository.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W1(boolean z11, Throwable th2) throws Exception {
        this.f66182g.postValue(Boolean.valueOf(!z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean X1(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    public MutableLiveData<Boolean> V1() {
        return this.f66182g;
    }

    public ze0.q<Boolean> Y1(final boolean z11) {
        return t().Y8(new UpnpInfo(z11 ? "on" : "off", CurrentSmartMode.AUTO_MODE)).E(new bb.d()).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).G(new a(z11)).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.jh
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66469a.W1(z11, (Throwable) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.kh
            @Override // df0.l
            public final Object apply(Object obj) {
                return UpnpSettingRepository.X1((Boolean) obj);
            }
        });
    }

    public void Z1(boolean z11) {
        this.f66182g.postValue(Boolean.valueOf(z11));
    }
}

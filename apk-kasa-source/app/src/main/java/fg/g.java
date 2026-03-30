package fg;

import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.GetUpnpInfoResponse;
import hb.o;

/* JADX INFO: compiled from: KCUpnpSettingPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class g extends com.tplink.hellotp.ui.mvp.a<b> implements a {
    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H8(GetUpnpInfoResponse getUpnpInfoResponse) throws Exception {
        if (C8()) {
            B8().Nc(getUpnpInfoResponse.isEnabled());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I8(Throwable th2) throws Exception {
        if (C8()) {
            B8().Xg();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J8(boolean z11, Boolean bool) throws Exception {
        if (C8()) {
            B8().Nc(z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K8(boolean z11, Throwable th2) throws Exception {
        if (C8()) {
            B8().Nc(!z11);
            B8().X2();
        }
    }

    @Override // fg.a
    public void C3(DeviceContext deviceContext, final boolean z11) {
        o.r().e0(deviceContext, z11).G(new df0.g() { // from class: fg.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f76018a.J8(z11, (Boolean) obj);
            }
        }).E(new df0.g() { // from class: fg.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f76020a.K8(z11, (Throwable) obj);
            }
        }).L0();
    }

    @Override // fg.a
    public void j6(DeviceContext deviceContext) {
        o.r().c0(deviceContext).G(new df0.g() { // from class: fg.c
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f76016a.H8((GetUpnpInfoResponse) obj);
            }
        }).E(new df0.g() { // from class: fg.d
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f76017a.I8((Throwable) obj);
            }
        }).L0();
    }
}

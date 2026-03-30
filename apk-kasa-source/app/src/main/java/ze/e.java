package ze;

import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.AddPresetRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ConfirmActivityZoneViewpointPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0015B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016R\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lze/e;", "Lcom/tplink/hellotp/ui/mvp/a;", "Lze/b;", "Lze/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "position", "", "viewpointName", "Lpf0/j;", "t3", "Lzd0/a;", "b", "Lzd0/a;", "getAppConfig", "()Lzd0/a;", "appConfig", "<init>", "(Lzd0/a;)V", "c", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class e extends com.tplink.hellotp.ui.mvp.a<ze.b> implements a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f93805d = e.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: compiled from: ConfirmActivityZoneViewpointPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"ze/e$b", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e f93807d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, e eVar) {
            super(bVar);
            this.f93807d = eVar;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            super.d(iOTResponse);
            ze.b bVarB8 = this.f93807d.B8();
            if (bVarB8 != null) {
                bVarB8.e(false);
            }
            ze.b bVarB82 = this.f93807d.B8();
            if (bVarB82 != null) {
                bVarB82.n9();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            super.f(iOTResponse);
            r.b(e.f93805d, r.d(iOTResponse != null ? iOTResponse.getException() : null));
            ze.b bVarB8 = this.f93807d.B8();
            if (bVarB8 != null) {
                bVarB8.e(false);
            }
            ze.b bVarB82 = this.f93807d.B8();
            if (bVarB82 != null) {
                bVarB82.Kf();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            super.g(iOTResponse);
            r.a(e.f93805d, "onFailed to create viewpoint");
            ze.b bVarB8 = this.f93807d.B8();
            if (bVarB8 != null) {
                bVarB8.e(false);
            }
            ze.b bVarB82 = this.f93807d.B8();
            if (bVarB82 != null) {
                bVarB82.Kf();
            }
        }
    }

    public e(zd0.a appConfig) {
        j.h(appConfig, "appConfig");
        this.appConfig = appConfig;
    }

    @Override // ze.a
    public void t3(DeviceContext deviceContext, int i11, String viewpointName) {
        j.h(deviceContext, "deviceContext");
        j.h(viewpointName, "viewpointName");
        ze.b bVarB8 = B8();
        if (bVarB8 != null) {
            bVarB8.e(true);
        }
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        AddPresetRequest addPresetRequest = new AddPresetRequest();
        addPresetRequest.setIndex(Integer.valueOf(i11));
        addPresetRequest.setName(viewpointName);
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(addPresetRequest).iotContext(iOTContextI).build();
        try {
            DeviceFactory.resolve(iOTRequestBuild, deviceContext).invoke(iOTRequestBuild, new b(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.FALSE).f(), this));
        } catch (Exception e11) {
            r.b(f93805d, r.d(e11));
        }
    }
}

package pg;

import cg.b;
import com.tplink.hellotp.features.devicesettings.camera.sirensettings.AlertSoundVolume;
import com.tplink.hellotp.features.devicesettings.camera.sirensettings.CameraSirenConfig;
import com.tplink.hellotp.features.devicesettings.camera.sirensettings.SirenDuration;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.c;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.hub.AbstractHub;
import com.tplinkra.iot.devices.hub.impl.GetAudioConfigRequest;
import com.tplinkra.iot.devices.hub.impl.GetAudioConfigResponse;
import com.tplinkra.iot.devices.siren.AbstractSiren;
import com.tplinkra.iot.devices.siren.impl.GetSirenConfigRequest;
import com.tplinkra.iot.devices.siren.impl.GetSirenConfigResponse;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import vd0.d;

/* JADX INFO: compiled from: AlertSoundSettingItemPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends com.tplink.hellotp.ui.mvp.a<b> implements cg.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f86524d = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Executor f86525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private zd0.a f86526c;

    /* JADX INFO: renamed from: pg.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AlertSoundSettingItemPresenter.java */
    class C0678a extends c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f86527d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0678a(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext) {
            super(bVar);
            this.f86527d = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (td0.c.c(iOTResponse, vd0.c.class)) {
                vd0.c cVar = (vd0.c) iOTResponse.getData();
                GetSirenConfigResponse getSirenConfigResponse = (GetSirenConfigResponse) d.b(cVar, AbstractSiren.getSirenConfig);
                GetAudioConfigResponse getAudioConfigResponse = (GetAudioConfigResponse) d.b(cVar, AbstractHub.getAudioConfig);
                if (getSirenConfigResponse == null || getAudioConfigResponse == null || !a.this.C8()) {
                    return;
                }
                boolean z11 = false;
                if (Utils.O(getSirenConfigResponse.getEnable(), false) && Utils.O(getAudioConfigResponse.getEnable(), false)) {
                    z11 = true;
                }
                a.this.B8().U4(new CameraSirenConfig(Utils.O(Boolean.valueOf(z11), true), AlertSoundVolume.h(this.f86527d, AlertSoundVolume.Source.SIREN, Utils.J(getSirenConfigResponse.getVolume(), 80)), Utils.J(getSirenConfigResponse.getDuration(), SirenDuration.SHORT.getValue())));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.c(a.f86524d, "siren + audio get config multi request onException", iOTResponse.getException());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a(a.f86524d, "siren + audio get config multi request onFailed");
        }
    }

    public a(Executor executor, zd0.a aVar) {
        this.f86525b = executor;
        this.f86526c = aVar;
    }

    @Override // cg.a
    public void A7(DeviceContext deviceContext) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new GetSirenConfigRequest());
        arrayList.add(new GetAudioConfigRequest());
        vd0.b bVar = new vd0.b();
        bVar.b(arrayList);
        IOTContext iOTContextI = td0.c.i(this.f86526c, deviceContext);
        new vd0.a(this.f86525b).d(IOTRequest.builder().withIotContext(iOTContextI).withRequest(bVar).build(), new C0678a(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.FALSE).f(), deviceContext));
    }
}

package dd;

import android.util.Log;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.Protocol;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateRequest;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateResponse;

/* JADX INFO: compiled from: TunableWhiteDetailPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class p extends dd.a<o> implements n {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f74646q = "p";

    /* JADX INFO: compiled from: TunableWhiteDetailPresenter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f74647d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, boolean z11) {
            super(bVar);
            this.f74647d = z11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (this.f74647d && p.this.C8()) {
                ((o) p.this.B8()).zb(ae.g.b(((TransitionLightStateResponse) iOTResponse.getData()).getLightState()));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(p.f74646q, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(p.f74646q, "Could not transition color temp");
        }
    }

    public p(String str, g gVar) {
        super(str, gVar);
    }

    @Override // dd.n
    public void X(int i11, int i12, boolean z11, boolean z12) {
        IOTContext iOTContextG8 = G8(z12 ? Protocol.TCP : Protocol.UDP);
        if (iOTContextG8 == null || J8(z11)) {
            return;
        }
        if (C8()) {
            ((o) B8()).H6();
        }
        TransitionLightStateRequest transitionLightStateRequest = new TransitionLightStateRequest();
        transitionLightStateRequest.setMode(LightMode.NORMAL);
        transitionLightStateRequest.setTransitionPeriod(Integer.valueOf(BR.onBoardingViewModel));
        transitionLightStateRequest.setIgnoreDefault(1);
        transitionLightStateRequest.setRelayState(1);
        transitionLightStateRequest.setBrightness(Integer.valueOf(i12));
        transitionLightStateRequest.setColorTemperature(Integer.valueOf(i11));
        transitionLightStateRequest.setHue(0);
        transitionLightStateRequest.setSaturation(0);
        this.f74616e.invoke(new IOTRequest(iOTContextG8, transitionLightStateRequest), new a(new b.C0358b().g(this.f74615d).j(iOTContextG8.getUserContext()).i(Boolean.valueOf(z11)).f(), z11));
    }
}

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

/* JADX INFO: compiled from: ColorDetailPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class f extends dd.a<e> implements d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f74634q = "f";

    /* JADX INFO: compiled from: ColorDetailPresenter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f74635d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, boolean z11) {
            super(bVar);
            this.f74635d = z11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (this.f74635d && f.this.C8()) {
                ((e) f.this.B8()).zb(ae.g.b(((TransitionLightStateResponse) iOTResponse.getData()).getLightState()));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(f.f74634q, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(f.f74634q, "Could not transition color temp");
        }
    }

    /* JADX INFO: compiled from: ColorDetailPresenter.java */
    class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f74637d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, boolean z11) {
            super(bVar);
            this.f74637d = z11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (this.f74637d && f.this.C8()) {
                ((e) f.this.B8()).zb(ae.g.b(((TransitionLightStateResponse) iOTResponse.getData()).getLightState()));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(f.f74634q, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(f.f74634q, "Could not transition color");
        }
    }

    public f(String str, g gVar) {
        super(str, gVar);
    }

    @Override // dd.d
    public void X(int i11, int i12, boolean z11, boolean z12) {
        IOTContext iOTContextG8 = G8(z12 ? Protocol.TCP : Protocol.UDP);
        if (iOTContextG8 == null || J8(z11)) {
            return;
        }
        if (C8()) {
            ((e) B8()).H6();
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

    @Override // dd.d
    public void o4(int i11, int i12, int i13, int i14, boolean z11, boolean z12) {
        IOTContext iOTContextG8 = G8(z12 ? Protocol.TCP : Protocol.UDP);
        if (iOTContextG8 == null || J8(z11)) {
            return;
        }
        if (C8()) {
            ((e) B8()).H6();
        }
        TransitionLightStateRequest transitionLightStateRequest = new TransitionLightStateRequest();
        transitionLightStateRequest.setMode(LightMode.NORMAL);
        transitionLightStateRequest.setTransitionPeriod(Integer.valueOf(BR.onBoardingViewModel));
        transitionLightStateRequest.setIgnoreDefault(1);
        transitionLightStateRequest.setRelayState(1);
        transitionLightStateRequest.setBrightness(Integer.valueOf(i14));
        transitionLightStateRequest.setHue(Integer.valueOf(i11));
        transitionLightStateRequest.setSaturation(Integer.valueOf(i12));
        transitionLightStateRequest.setColorTemperature(0);
        this.f74616e.invoke(new IOTRequest(iOTContextG8, transitionLightStateRequest), new b(new b.C0358b().g(this.f74615d).j(iOTContextG8.getUserContext()).i(Boolean.valueOf(z11)).f(), z11));
    }
}

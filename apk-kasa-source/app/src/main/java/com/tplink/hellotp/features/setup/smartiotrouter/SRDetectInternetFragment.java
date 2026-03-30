package com.tplink.hellotp.features.setup.smartiotrouter;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.router.impl.GetWANConnectivityRequest;
import com.tplinkra.iot.devices.router.impl.GetWANConnectivityResponse;
import com.tplinkra.iot.devices.router.impl.InternetStatus;
import com.tplinkra.iot.devices.router.impl.OnboardingStatus;
import com.tplinkra.router.iotrouter.IOTRouter;
import td0.c;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SRDetectInternetFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ProgressBar f20985f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f20986g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f20987i;

    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: com.tplink.hellotp.features.setup.smartiotrouter.SRDetectInternetFragment$a$a, reason: collision with other inner class name */
        class RunnableC0345a implements Runnable {
            RunnableC0345a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (SRDetectInternetFragment.this.f20987i != null) {
                    SRDetectInternetFragment.this.f20987i.Fc();
                }
            }
        }

        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            SRDetectInternetFragment.this.f20985f.setVisibility(4);
            SRDetectInternetFragment.this.f20986g.setVisibility(0);
            GetWANConnectivityResponse getWANConnectivityResponse = (GetWANConnectivityResponse) iOTResponse.getData();
            if (!getWANConnectivityResponse.getInternetStatus().equals(InternetStatus.CONNECTED) && !getWANConnectivityResponse.getInternetStatus().equals(InternetStatus.POORLY_CONNECTED)) {
                r.a("SRDetectInternetFragment", "SR20 get wifi config: onComplete " + getWANConnectivityResponse.getInternetStatus());
                if (SRDetectInternetFragment.this.f20987i != null) {
                    SRDetectInternetFragment.this.f20987i.Cb();
                    return;
                }
                return;
            }
            r.a("SRDetectInternetFragment", "SR20 get wifi config: onComplete " + getWANConnectivityResponse.getInternetStatus());
            new Handler().postDelayed(new RunnableC0345a(), 1500L);
            if (SRDetectInternetFragment.this.f20987i != null) {
                SRDetectInternetFragment.this.f20987i.De();
                SRDetectInternetFragment.this.f20987i.Gb();
                SRDetectInternetFragment.this.f20987i.J0();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.a("SRDetectInternetFragment", "SR20 get wifi config: onException");
            if (SRDetectInternetFragment.this.f20987i != null) {
                SRDetectInternetFragment.this.f20987i.Cb();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a("SRDetectInternetFragment", "SR20 get wifi config: onFailed");
            if (SRDetectInternetFragment.this.f20987i != null) {
                SRDetectInternetFragment.this.f20987i.Cb();
            }
        }
    }

    public interface b {
        void Cb();

        void De();

        void Fc();

        void Gb();

        void J0();
    }

    private void Ad() {
        try {
            UserContext userContextO = c.o(zd0.a.r());
            DeviceContext deviceContext = ((SRQuickSetupActivity) getActivity()).getDeviceContext();
            ((IOTRouter) DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel())).invoke(new IOTRequest(new IOTContextImpl(userContextO, deviceContext), new GetWANConnectivityRequest()), new a());
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof b) {
            this.f20987i = (b) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_sr_detect_internet, viewGroup, false);
        this.f21518b = viewInflate;
        ((TextView) viewInflate.findViewById(i.connecting_title)).setText(getString(p.sr_detecting_internet_title));
        ((TextView) this.f21518b.findViewById(i.connecting_text)).setText(getString(p.sr_detecting_internet_message));
        this.f20985f = (ProgressBar) this.f21518b.findViewById(i.connecting_progress);
        this.f20986g = (ImageView) this.f21518b.findViewById(i.iv_detect_check);
        ((SRQuickSetupActivity) getActivity()).Ch(OnboardingStatus.CONNECTING_CLOUD);
        Ad();
        return this.f21518b;
    }
}

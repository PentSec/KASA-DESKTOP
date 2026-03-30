package com.tplink.hellotp.features.device.detail.camera.microphone;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;
import cn.n;
import com.tplink.hellotp.features.device.detail.camera.microphone.MultiColorSeekBar;
import com.tplink.hellotp.util.a0;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.GetMicConfigRequest;
import com.tplinkra.iot.devices.camera.impl.GetMicConfigResponse;
import com.tplinkra.iot.devices.camera.impl.SetMicConfigRequest;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.iot.factory.ContextFactory;
import u7.h;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class MicrophoneControlDialogFragment extends AppCompatDialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f13112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MultiColorSeekBar f13113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f13114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DialogInterface.OnDismissListener f13115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f13116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceContext f13117f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f13118g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f13119i = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f13120k = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f13121o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f13122p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Runnable f13123q = new d();

    class a implements MultiColorSeekBar.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n f13124a;

        a(n nVar) {
            this.f13124a = nVar;
        }

        @Override // com.tplink.hellotp.features.device.detail.camera.microphone.MultiColorSeekBar.a
        public void E(int i11) {
            MicrophoneControlDialogFragment.this.f13122p = true;
            MicrophoneControlDialogFragment.this.rd();
            if (this.f13124a.c()) {
                return;
            }
            MicrophoneControlDialogFragment.this.sd(i11);
        }

        @Override // com.tplink.hellotp.features.device.detail.camera.microphone.MultiColorSeekBar.a
        public void F(int i11) {
            MicrophoneControlDialogFragment.this.sd(i11);
        }
    }

    class b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f13126c;

        b(int i11) {
            this.f13126c = i11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a("MicrophoneControlDialogFragment", "on Set Microphone Volume Success");
            MicrophoneControlDialogFragment.this.f13118g = this.f13126c;
            if (MicrophoneControlDialogFragment.this.f13114c != null) {
                MicrophoneControlDialogFragment.this.f13114c.a(this.f13126c);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.a("MicrophoneControlDialogFragment", "on Set Microphone Volume Failed");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a("MicrophoneControlDialogFragment", "on Set Microphone Volume Failed");
        }
    }

    class c extends AndroidResponseHandler {
        c() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (!td0.c.c(iOTResponse, GetMicConfigResponse.class) || MicrophoneControlDialogFragment.this.f13121o || MicrophoneControlDialogFragment.this.f13113b == null || MicrophoneControlDialogFragment.this.f13122p) {
                return;
            }
            MicrophoneControlDialogFragment.this.f13113b.setProgress(((GetMicConfigResponse) iOTResponse.getData()).getVolume().intValue());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b("MicrophoneControlDialogFragment", "get camera microphone failed");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b("MicrophoneControlDialogFragment", "get camera microphone failed");
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MicrophoneControlDialogFragment.this.f13121o || MicrophoneControlDialogFragment.this.getDialog() == null || !MicrophoneControlDialogFragment.this.getDialog().isShowing()) {
                return;
            }
            try {
                MicrophoneControlDialogFragment.this.dismiss();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    public interface e {
        void a(int i11);
    }

    private void cd() {
        if (getArguments() != null) {
            if (getArguments().containsKey("DEVICE_CONTEXT")) {
                this.f13117f = (DeviceContext) JsonUtils.c(getArguments().getString("DEVICE_CONTEXT"), DeviceContextImpl.class);
            }
            if (getArguments().containsKey("IS_FULL_SCREEN")) {
                this.f13116e = getArguments().getBoolean("IS_FULL_SCREEN");
            }
            if (getArguments().containsKey("MICROPHONE_VOLUME")) {
                this.f13118g = getArguments().getInt("MICROPHONE_VOLUME");
            }
        }
    }

    private void gd(Window window) {
        window.setFlags(1024, 1024);
        window.getDecorView().setSystemUiVisibility(2566);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kd(Window window, DialogInterface dialogInterface) {
        window.clearFlags(8);
        gd(window);
    }

    public static MicrophoneControlDialogFragment qd(DeviceContext deviceContext, int i11, boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("IS_FULL_SCREEN", z11);
        bundle.putInt("MICROPHONE_VOLUME", i11);
        bundle.putString("DEVICE_CONTEXT", JsonUtils.p(deviceContext));
        MicrophoneControlDialogFragment microphoneControlDialogFragment = new MicrophoneControlDialogFragment();
        microphoneControlDialogFragment.setArguments(bundle);
        return microphoneControlDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rd() {
        this.f13112a.removeCallbacks(this.f13123q);
        this.f13112a.postDelayed(this.f13123q, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sd(int i11) {
        SmartDevice smartDeviceResolve;
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(zd0.a.s(getContext())), this.f13117f);
        SetMicConfigRequest setMicConfigRequest = new SetMicConfigRequest();
        setMicConfigRequest.setVolume(i11);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextB).withRequest(setMicConfigRequest).build();
        try {
            smartDeviceResolve = DeviceFactory.resolve(this.f13117f.getDeviceType(), this.f13117f.getModel());
        } catch (UnknownDeviceException e11) {
            r.b("MicrophoneControlDialogFragment", Log.getStackTraceString(e11));
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve == null) {
            r.b("MicrophoneControlDialogFragment", "Could not resolve smart device");
        } else {
            smartDeviceResolve.invoke(iOTRequestBuild, new b(i11));
        }
    }

    private void td() {
        this.f13112a.postDelayed(this.f13123q, 5000L);
    }

    public void Lc(View view, int i11, int i12) {
        int[] iArr = new int[2];
        if (view != null) {
            view.getLocationOnScreen(iArr);
        }
        this.f13119i = iArr[1] - i11;
        this.f13120k = i12;
    }

    public int jd() {
        return getResources().getDisplayMetrics().widthPixels;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.dialog_microphone_control_protocol_kasa, viewGroup, false);
        cd();
        this.f13112a = new Handler(Looper.getMainLooper());
        getDialog().requestWindowFeature(1);
        n nVar = new n(1.0d, 500.0d);
        MultiColorSeekBar multiColorSeekBar = (MultiColorSeekBar) viewInflate.findViewById(i.seekBar);
        this.f13113b = multiColorSeekBar;
        multiColorSeekBar.setProgress(this.f13118g);
        this.f13113b.setSeekbarAttrsChangedListener(new a(nVar));
        pd();
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f13121o = true;
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.f13115d;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        td();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = getDialog().getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(h.shape_round_corner_64);
            window.setDimAmount(0.0f);
            WindowManager.LayoutParams attributes = window.getAttributes();
            int iJd = (jd() - (this.f13120k * 2)) - (a0.e(50) * 2);
            attributes.width = iJd;
            int iE = a0.e(315);
            attributes.gravity = 49;
            attributes.width = Math.min(iJd, iE);
            int iE2 = a0.e(59);
            attributes.height = iE2;
            attributes.y = this.f13119i - iE2;
            window.setAttributes(attributes);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        final Window window;
        super.onViewCreated(view, bundle);
        if (getDialog() == null || !this.f13116e || (window = getDialog().getWindow()) == null) {
            return;
        }
        window.addFlags(8);
        getDialog().setOnShowListener(new DialogInterface.OnShowListener() { // from class: ac.a
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f341a.kd(window, dialogInterface);
            }
        });
    }

    public void pd() {
        SmartDevice smartDeviceResolve;
        if (td0.b.v(this.f13117f)) {
            IOTContext iOTContextB = ContextFactory.b(td0.c.o(zd0.a.r()), this.f13117f);
            IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextB).withRequest(new GetMicConfigRequest()).build();
            try {
                smartDeviceResolve = DeviceFactory.resolve(this.f13117f.getDeviceType(), DiscoveryUtils.a(this.f13117f.getModel(), this.f13117f.getHardwareVersion()));
            } catch (UnknownDeviceException e11) {
                r.b("MicrophoneControlDialogFragment", Log.getStackTraceString(e11));
                smartDeviceResolve = null;
            }
            if (smartDeviceResolve == null) {
                r.b("MicrophoneControlDialogFragment", "Could not resolve smart device");
            } else {
                smartDeviceResolve.invoke(iOTRequestBuild, new c());
            }
        }
    }

    public void ud(DialogInterface.OnDismissListener onDismissListener) {
        this.f13115d = onDismissListener;
    }

    public void yd(e eVar) {
        this.f13114c = eVar;
    }
}

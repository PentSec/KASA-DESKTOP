package com.tplink.hellotp.features.setup.smartiotrouter;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.felipecsl.gifimageview.library.GifImageView;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.ButtonPlus;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.router.impl.OnboardingStatus;
import im.f;
import im.g;
import im.h;
import java.io.InputStream;
import java.math.BigDecimal;
import u7.i;
import u7.j;
import u7.o;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SRSpeedTestFragment extends AbstractMvpFragment<g, f> implements g {
    private Handler A = new Handler();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextViewPlus f21014i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextViewPlus f21015k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f21016o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private GifImageView f21017p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextViewPlus f21018q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextViewPlus f21019r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextViewPlus f21020s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextViewPlus f21021v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private RelativeLayout f21022w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private byte[] f21023x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ButtonPlus f21024y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private DeviceContext f21025z;

    class a implements Runnable {

        /* JADX INFO: renamed from: com.tplink.hellotp.features.setup.smartiotrouter.SRSpeedTestFragment$a$a, reason: collision with other inner class name */
        class RunnableC0347a implements Runnable {
            RunnableC0347a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SRSpeedTestFragment sRSpeedTestFragment = SRSpeedTestFragment.this;
                sRSpeedTestFragment.de(sRSpeedTestFragment.f21023x);
            }
        }

        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                InputStream inputStreamOpenRawResource = SRSpeedTestFragment.this.getActivity().getResources().openRawResource(o.speed_test_gif);
                SRSpeedTestFragment.this.f21023x = new byte[inputStreamOpenRawResource.available()];
                inputStreamOpenRawResource.read(SRSpeedTestFragment.this.f21023x);
                SRSpeedTestFragment.this.A.post(new RunnableC0347a());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((TPFragment) SRSpeedTestFragment.this).f21517a.c().getDiscoveryManager().z(SRSpeedTestFragment.this.f21025z);
            ((SRQuickSetupActivity) SRSpeedTestFragment.this.getActivity()).Ch(OnboardingStatus.FINISHED);
            ((SRQuickSetupActivity) SRSpeedTestFragment.this.getActivity()).Gh();
            SRSpeedTestFragment.this.getActivity().finish();
        }
    }

    private String Wd(int i11) {
        return i11 <= -1 ? "- -" : i11 <= 100 ? "0.1" : i11 < 10000 ? String.valueOf(new BigDecimal(Integer.valueOf(i11).doubleValue() / 1000.0d).setScale(2, 4).doubleValue()) : i11 < 999000 ? String.valueOf(i11 / 1000) : "999";
    }

    private String ce(int i11) {
        return i11 <= -1 ? "- -" : i11 < 999 ? String.valueOf(i11) : "999";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void de(byte[] bArr) {
        this.f21017p.setVisibility(0);
        this.f21017p.setBytes(bArr);
        this.f21017p.h();
    }

    private void fe() {
        this.f21024y.setOnClickListener(new b());
    }

    private void je(boolean z11) {
        if (z11) {
            this.f21016o.setVisibility(0);
        } else {
            this.f21016o.setVisibility(8);
        }
    }

    private void le() {
        this.f21017p.i();
        this.f21017p.setVisibility(8);
    }

    @Override // im.g
    public void K3(int i11, int i12, int i13) {
        this.f21018q.setText(ce(i11));
        this.f21019r.setText(Wd(i12));
        this.f21020s.setText(Wd(i13));
    }

    @Override // im.g
    public void O7() {
        this.f21014i.setText(p.test_network_speed_congratulations);
        this.f21015k.setVisibility(0);
        le();
        je(true);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Sd, reason: merged with bridge method [inline-methods] */
    public f i1() {
        if (getActivity() instanceof SRQuickSetupActivity) {
            this.f21025z = ((SRQuickSetupActivity) getActivity()).getDeviceContext();
        }
        if (this.f21025z == null && getArguments().containsKey("SRQuickSetupActivity.EXTRA_DEVICE_CONTEXT")) {
            String string = getArguments().getString("SRQuickSetupActivity.EXTRA_DEVICE_CONTEXT");
            JsonUtils.m(DeviceState.class, DeviceState.DeviceStateDeserializer.class);
            this.f21025z = (DeviceContext) JsonUtils.c(string, DeviceContextImpl.class);
        }
        return new h(zd0.a.r(), this.f21025z);
    }

    @Override // im.g
    public void Y9() {
        this.f21014i.setText(p.test_network_speed_congratulations);
        le();
        je(true);
        this.f21021v.setVisibility(0);
        this.f21022w.setVisibility(8);
    }

    @Override // im.g
    public void i3() {
        this.f21014i.setText(p.test_network_speed_running_test);
        this.f21021v.setVisibility(8);
        this.f21022w.setVisibility(0);
        K3(-1, -1, -1);
        je(false);
        byte[] bArr = this.f21023x;
        if (bArr == null) {
            new Thread(new a()).start();
        } else {
            de(bArr);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_speed_test, viewGroup, false);
        this.f21518b = viewInflate;
        this.f21014i = (TextViewPlus) viewInflate.findViewById(i.titleTextView);
        this.f21015k = (TextViewPlus) this.f21518b.findViewById(i.successTipsTextView);
        this.f21016o = (ImageView) this.f21518b.findViewById(i.routerImageView);
        this.f21017p = (GifImageView) this.f21518b.findViewById(i.speedTestGifImageView);
        this.f21018q = (TextViewPlus) this.f21518b.findViewById(i.pingSpeedTextView);
        this.f21019r = (TextViewPlus) this.f21518b.findViewById(i.downloadSpeedTextView);
        this.f21020s = (TextViewPlus) this.f21518b.findViewById(i.uploadSpeedTextView);
        this.f21021v = (TextViewPlus) this.f21518b.findViewById(i.testFaildTipTextView);
        this.f21022w = (RelativeLayout) this.f21518b.findViewById(i.testResultRelativeLayout);
        this.f21024y = (ButtonPlus) this.f21518b.findViewById(i.button_next);
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ((f) this.f22611g).b();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ((f) this.f22611g).a();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        i3();
        ((f) this.f22611g).q8();
        ((SRQuickSetupActivity) getActivity()).Ch(OnboardingStatus.CONGRATULATION);
        fe();
    }
}

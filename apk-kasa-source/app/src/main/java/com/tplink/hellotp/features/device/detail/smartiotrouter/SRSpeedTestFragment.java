package com.tplink.hellotp.features.device.detail.smartiotrouter;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.Toolbar;
import com.felipecsl.gifimageview.library.GifImageView;
import com.tplink.hellotp.ui.ButtonPlus;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.DeviceContext;
import im.f;
import im.g;
import java.io.InputStream;
import java.math.BigDecimal;
import u7.h;
import u7.j;
import u7.o;
import u7.p;
import x7.i;
import zd0.c;

/* JADX INFO: loaded from: classes3.dex */
public class SRSpeedTestFragment extends AbstractMvpFragment<g, f> implements g, View.OnClickListener {
    public static final String H = "SRSpeedTestFragment";
    private DeviceContext A;
    private Handler B = new Handler();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextViewPlus f14469i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ImageView f14470k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private GifImageView f14471o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextViewPlus f14472p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextViewPlus f14473q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextViewPlus f14474r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ButtonPlus f14475s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextViewPlus f14476v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextViewPlus f14477w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private RelativeLayout f14478x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Toolbar f14479y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private byte[] f14480z;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SRSpeedTestFragment.this.getActivity().onBackPressed();
        }
    }

    class b implements Runnable {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SRSpeedTestFragment sRSpeedTestFragment = SRSpeedTestFragment.this;
                sRSpeedTestFragment.Wd(sRSpeedTestFragment.f14480z);
            }
        }

        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                InputStream inputStreamOpenRawResource = i.e().getResources().openRawResource(o.speed_test_gif);
                SRSpeedTestFragment.this.f14480z = new byte[inputStreamOpenRawResource.available()];
                inputStreamOpenRawResource.read(SRSpeedTestFragment.this.f14480z);
                SRSpeedTestFragment.this.B.post(new a());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    private String Od(int i11) {
        return i11 <= -1 ? "- -" : i11 <= 100 ? "0.1" : i11 < 10000 ? String.valueOf(new BigDecimal(Integer.valueOf(i11).doubleValue() / 1000.0d).setScale(2, 4).doubleValue()) : i11 < 999000 ? String.valueOf(i11 / 1000) : "999";
    }

    private String Sd(int i11) {
        return i11 <= -1 ? "- -" : i11 < 999 ? String.valueOf(i11) : "999";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wd(byte[] bArr) {
        if (this.f21519c) {
            this.f14471o.setVisibility(0);
            this.f14471o.setBytes(bArr);
            this.f14471o.h();
        }
    }

    private void ce() {
        Toolbar toolbar = this.f14479y;
        if (toolbar != null) {
            toolbar.setNavigationIcon(h.icon_back);
            this.f14479y.setNavigationOnClickListener(new a());
        }
    }

    private void de(boolean z11) {
        if (z11) {
            this.f14470k.setVisibility(0);
        } else {
            this.f14470k.setVisibility(8);
        }
    }

    private void fe() {
        this.f14471o.i();
        this.f14471o.setVisibility(8);
    }

    @Override // im.g
    public void K3(int i11, int i12, int i13) {
        this.f14472p.setText(Sd(i11));
        this.f14473q.setText(Od(i12));
        this.f14474r.setText(Od(i13));
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ld, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public f i1() {
        this.A = c.i().c();
        return new im.h(zd0.a.r(), this.A);
    }

    @Override // im.g
    public void O7() {
        this.f14469i.setText(p.smart_router_device_detail_speed_test_result);
        fe();
        de(true);
        this.f14476v.setEnabled(true);
        this.f14475s.setEnabled(true);
    }

    @Override // im.g
    public void Y9() {
        fe();
        de(true);
        this.f14476v.setEnabled(true);
        this.f14475s.setEnabled(true);
        this.f14477w.setVisibility(0);
        this.f14478x.setVisibility(8);
    }

    @Override // im.g
    public void i3() {
        this.f14469i.setText(p.test_network_speed_running_test);
        this.f14477w.setVisibility(8);
        this.f14478x.setVisibility(0);
        K3(-1, -1, -1);
        de(false);
        this.f14476v.setEnabled(false);
        this.f14475s.setEnabled(false);
        byte[] bArr = this.f14480z;
        if (bArr == null) {
            new Thread(new b()).start();
        } else {
            Wd(bArr);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == u7.i.button_done) {
            ((SRDetailActivity) getActivity()).qh();
        } else if (id2 == u7.i.button_test_again) {
            ((f) this.f22611g).V5();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_iotrouter_speed_test, viewGroup, false);
        this.f21518b = viewInflate;
        this.f14479y = (Toolbar) viewInflate.findViewById(u7.i.toolbar);
        this.f14469i = (TextViewPlus) this.f21518b.findViewById(u7.i.titleTextView);
        this.f14470k = (ImageView) this.f21518b.findViewById(u7.i.routerImageView);
        this.f14471o = (GifImageView) this.f21518b.findViewById(u7.i.speedTestGifImageView);
        this.f14472p = (TextViewPlus) this.f21518b.findViewById(u7.i.pingSpeedTextView);
        this.f14473q = (TextViewPlus) this.f21518b.findViewById(u7.i.downloadSpeedTextView);
        this.f14474r = (TextViewPlus) this.f21518b.findViewById(u7.i.uploadSpeedTextView);
        ButtonPlus buttonPlus = (ButtonPlus) this.f21518b.findViewById(u7.i.button_done);
        this.f14475s = buttonPlus;
        buttonPlus.setOnClickListener(this);
        TextViewPlus textViewPlus = (TextViewPlus) this.f21518b.findViewById(u7.i.button_test_again);
        this.f14476v = textViewPlus;
        textViewPlus.setOnClickListener(this);
        this.f14477w = (TextViewPlus) this.f21518b.findViewById(u7.i.testFaildTipTextView);
        this.f14478x = (RelativeLayout) this.f21518b.findViewById(u7.i.testResultRelativeLayout);
        K3(-1, -1, -1);
        ce();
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
        ((f) this.f22611g).V5();
    }
}

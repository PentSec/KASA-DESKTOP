package com.tplink.hellotp.features.device.detail.smartiotrouter.view.internetstatus;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.router.impl.InternetStatus;
import com.tplinkra.iot.devices.router.impl.RouterDeviceState;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import u7.f;
import u7.h;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SRInternetStatusView extends AbstractMvpFrameLayout<fd.c, fd.b> implements fd.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DeviceContext f14491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f14492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f14493g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f14494i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ImageView f14495k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f14496o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ImageView f14497p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Button f14498q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Handler f14499r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private zd0.a f14500s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private c f14501v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private InternetStatus f14502w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View.OnClickListener f14503x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Runnable f14504y;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SRInternetStatusView.this.f14491e != null) {
                if (SRInternetStatusView.this.f14502w == null || !(SRInternetStatusView.this.f14502w == InternetStatus.UNPLUGGED || SRInternetStatusView.this.f14502w == InternetStatus.NOT_CONNECTED)) {
                    if (SRInternetStatusView.this.f14501v != null) {
                        SRInternetStatusView.this.f14501v.fe();
                    }
                } else if (SRInternetStatusView.this.f14501v != null) {
                    SRInternetStatusView.this.f14501v.Jg();
                }
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SRInternetStatusView.this.getContext() == null || SRInternetStatusView.this.getPresenter() == null) {
                return;
            }
            SRInternetStatusView.this.getPresenter().r1();
            SRInternetStatusView.this.A();
        }
    }

    public interface c {
        void Jg();

        void fe();
    }

    public SRInternetStatusView(Context context) {
        super(context);
        this.f14503x = new a();
        this.f14504y = new b();
        y(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        this.f14499r.removeCallbacks(this.f14504y);
        this.f14499r.postDelayed(this.f14504y, AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
    }

    private void B() {
        Resources resources = getResources();
        TextView textView = this.f14492f;
        int i11 = f.mid_gray;
        textView.setTextColor(resources.getColor(i11));
        this.f14493g.setTextColor(resources.getColor(i11));
        this.f14495k.setImageDrawable(resources.getDrawable(h.icon_smart_router_grey));
        this.f14496o.setImageDrawable(resources.getDrawable(h.icon_internet_grey));
        this.f14497p.setImageDrawable(resources.getDrawable(h.internet_status_disconnected));
        this.f14498q.setText(p.smart_router_detail_troubleshoot_uppercase);
        this.f14494i.setText(String.format(resources.getString(p.smart_router_status_message), resources.getString(p.device_offline)));
    }

    private void E() {
        Resources resources = getResources();
        TextView textView = this.f14492f;
        int i11 = f.warm_grey;
        textView.setTextColor(resources.getColor(i11));
        this.f14493g.setTextColor(resources.getColor(i11));
        this.f14495k.setImageDrawable(resources.getDrawable(h.icon_smart_router));
        this.f14496o.setImageDrawable(resources.getDrawable(h.icon_internet));
        this.f14497p.setImageDrawable(resources.getDrawable(h.internet_status_connected));
        this.f14498q.setText(p.smart_router_device_detail_speed_test_text);
        this.f14494i.setText(String.format(resources.getString(p.smart_router_status_message), resources.getString(p.device_online)));
    }

    private void G(InternetStatus internetStatus) {
        this.f14502w = internetStatus;
        ((RouterDeviceState) this.f14491e.getDeviceState()).setWanConnectionStatus(internetStatus);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void y(Context context) {
        if (isInEditMode()) {
            return;
        }
        zd0.c cVarI = zd0.c.i();
        if (cVarI.c() != null && "IOT.ROUTER".equals(cVarI.c().getDeviceType())) {
            this.f14491e = cVarI.c();
        }
        if (context instanceof c) {
            this.f14501v = (c) context;
        }
        this.f14499r = new Handler();
        this.f14500s = zd0.a.s(context);
        A();
    }

    @Override // fd.c
    public void Ie(InternetStatus internetStatus) {
        if (getContext() != null) {
            G(internetStatus);
            if (internetStatus == InternetStatus.NOT_CONNECTED || internetStatus == InternetStatus.UNPLUGGED) {
                B();
            } else {
                E();
            }
        }
    }

    @Override // fd.c
    public void a(String str) {
        if (getContext() != null) {
            Toast.makeText(getContext(), str, 0).show();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
        if (this.f14491e.getDeviceState() == null || !(this.f14491e.getDeviceState() instanceof RouterDeviceState)) {
            B();
            return;
        }
        InternetStatus wanConnectionStatus = ((RouterDeviceState) this.f14491e.getDeviceState()).getWanConnectionStatus();
        this.f14502w = wanConnectionStatus;
        if (wanConnectionStatus == null || !(wanConnectionStatus == InternetStatus.UNPLUGGED || wanConnectionStatus == InternetStatus.NOT_CONNECTED)) {
            E();
        } else {
            B();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f14499r.removeCallbacks(this.f14504y);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f14492f = (TextView) findViewById(i.home_desc);
        this.f14493g = (TextView) findViewById(i.internet_desc);
        this.f14494i = (TextView) findViewById(i.device_status_text);
        this.f14495k = (ImageView) findViewById(i.home_image);
        this.f14496o = (ImageView) findViewById(i.internet_image);
        this.f14498q = (Button) findViewById(i.router_control_button);
        this.f14497p = (ImageView) findViewById(i.internet_status_image);
        this.f14498q.setOnClickListener(this.f14503x);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i11) {
        if (isInEditMode()) {
            return;
        }
        super.onVisibilityChanged(view, i11);
        if (i11 == 0) {
            A();
        } else {
            this.f14499r.removeCallbacks(this.f14504y);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z11) {
        super.onWindowFocusChanged(z11);
        if (z11) {
            A();
        } else {
            this.f14499r.removeCallbacks(this.f14504y);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public fd.b i1() {
        return new fd.a(this.f14491e, this.f14500s);
    }

    public SRInternetStatusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14503x = new a();
        this.f14504y = new b();
        y(context);
    }

    public SRInternetStatusView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14503x = new a();
        this.f14504y = new b();
        y(context);
    }
}

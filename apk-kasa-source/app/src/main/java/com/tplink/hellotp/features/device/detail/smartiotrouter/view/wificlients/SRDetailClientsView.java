package com.tplink.hellotp.features.device.detail.smartiotrouter.view.wificlients;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.hannesdorfmann.mosby.mvp.layout.MvpFrameLayout;
import com.tplinkra.iot.devices.DeviceContext;
import gd.b;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import u7.i;
import zd0.c;

/* JADX INFO: loaded from: classes3.dex */
public class SRDetailClientsView extends MvpFrameLayout<b, gd.a> implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    TextView f14507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    TextView f14508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    TextView f14509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    DeviceContext f14510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    zd0.a f14511g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Handler f14512i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Runnable f14513k;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SRDetailClientsView.this.getContext() == null || SRDetailClientsView.this.getPresenter() == null) {
                return;
            }
            SRDetailClientsView.this.getPresenter().N5();
            SRDetailClientsView.this.getPresenter().k1();
            SRDetailClientsView.this.p();
        }
    }

    public SRDetailClientsView(Context context) {
        super(context);
        this.f14513k = new a();
        f(context);
    }

    private void f(Context context) {
        if (isInEditMode()) {
            return;
        }
        this.f14512i = new Handler();
        this.f14510f = c.i().c();
        this.f14511g = zd0.a.s(context);
    }

    private void k() {
        if (getPresenter() != null) {
            getPresenter().k1();
            getPresenter().N5();
        }
        p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        this.f14512i.removeCallbacks(this.f14513k);
        this.f14512i.postDelayed(this.f14513k, AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
    }

    @Override // gd.b
    public void F7(int i11) {
        if (getContext() != null) {
            this.f14508d.setText(String.valueOf(i11));
        }
    }

    @Override // gd.b
    public void Mg(int i11) {
        if (getContext() != null) {
            this.f14507c.setText(String.valueOf(i11));
        }
    }

    @Override // gd.b
    public void b(String str) {
        if (getContext() != null) {
            Toast.makeText(getContext(), str, 0).show();
        }
    }

    @Override // q4.e
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public gd.a i1() {
        return new gd.c(this.f14511g, this.f14510f);
    }

    @Override // com.hannesdorfmann.mosby.mvp.layout.MvpFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
        p();
        getPresenter().k1();
        getPresenter().N5();
    }

    @Override // com.hannesdorfmann.mosby.mvp.layout.MvpFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f14512i.removeCallbacks(this.f14513k);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f14507c = (TextView) findViewById(i.active_num);
        this.f14508d = (TextView) findViewById(i.pause_num);
        this.f14509e = (TextView) findViewById(i.block_num);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i11) {
        if (isInEditMode()) {
            return;
        }
        super.onVisibilityChanged(view, i11);
        if (i11 == 0) {
            k();
        } else {
            this.f14512i.removeCallbacks(this.f14513k);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z11) {
        super.onWindowFocusChanged(z11);
        if (z11) {
            k();
        } else {
            this.f14512i.removeCallbacks(this.f14513k);
        }
    }

    @Override // gd.b
    public void sc(int i11) {
        if (getContext() != null) {
            this.f14509e.setText(String.valueOf(i11));
        }
    }

    public SRDetailClientsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14513k = new a();
        f(context);
    }

    public SRDetailClientsView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14513k = new a();
        f(context);
    }
}

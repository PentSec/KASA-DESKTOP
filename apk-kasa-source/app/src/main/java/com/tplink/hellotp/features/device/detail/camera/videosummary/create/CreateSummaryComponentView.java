package com.tplink.hellotp.features.device.detail.camera.videosummary.create;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.hellotp.ui.ButtonWithProgressView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.Date;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class CreateSummaryComponentView extends AbstractMvpFrameLayout<jc.b, jc.a> implements jc.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DeviceContext f13434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Date f13435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f13436g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ButtonWithProgressView f13437i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private c f13438k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f13439o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ImageView f13440p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ViewTreeObserver.OnPreDrawListener f13441q;

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CreateSummaryComponentView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            int height = CreateSummaryComponentView.this.getHeight();
            int width = CreateSummaryComponentView.this.getWidth();
            ViewGroup.LayoutParams layoutParams = CreateSummaryComponentView.this.getLayoutParams();
            layoutParams.width = width;
            layoutParams.height = Math.min((width * 9) / 16, height);
            CreateSummaryComponentView.this.setLayoutParams(layoutParams);
            CreateSummaryComponentView.this.p();
            return true;
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CreateSummaryComponentView.this.x();
        }
    }

    public interface c {
        void a(String str, String str2, String str3);
    }

    public CreateSummaryComponentView(Context context) {
        super(context);
        this.f13441q = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        ImageView imageView = this.f13440p;
        if (imageView == null) {
            return;
        }
        imageView.setAlpha(0.2f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        kc();
        getPresenter().E6(this.f13434e, this.f13435f);
    }

    public void A() {
        this.f13437i.a();
        this.f13436g.setText(getResources().getString(p.summary_generic_error_text));
        this.f13437i.setVisibility(8);
        this.f13436g.setVisibility(0);
        this.f13439o.setVisibility(8);
    }

    public void B() {
        this.f13437i.c();
        this.f13437i.setVisibility(0);
        this.f13436g.setVisibility(8);
        this.f13439o.setVisibility(8);
    }

    @Override // jc.b
    public void Dg() {
        this.f13437i.a();
        this.f13436g.setText(getResources().getString(p.summary_no_clips_error_desc));
        this.f13439o.setText(getResources().getString(p.summary_no_clips_error_text));
        this.f13437i.setVisibility(8);
        this.f13436g.setVisibility(0);
        this.f13439o.setVisibility(0);
    }

    public void E() {
        this.f13437i.a();
        this.f13436g.setText(getResources().getString(p.summary_unavailable_text));
        this.f13437i.setVisibility(8);
        this.f13436g.setVisibility(0);
        this.f13439o.setVisibility(8);
    }

    public void G() {
        getPresenter().A2();
    }

    @Override // jc.b
    public void W3(String str, String str2, String str3) {
        c cVar = this.f13438k;
        if (cVar != null) {
            cVar.a(str, str2, str3);
        }
    }

    @Override // jc.b
    public void cb() {
        A();
    }

    @Override // jc.b
    public void ec() {
        ButtonWithProgressView buttonWithProgressView = this.f13437i;
        if (buttonWithProgressView == null || this.f13436g == null) {
            return;
        }
        buttonWithProgressView.a();
        this.f13436g.setText(getResources().getString(p.create_summary_sub_text));
        this.f13437i.setVisibility(0);
        this.f13436g.setVisibility(0);
        this.f13439o.setVisibility(8);
    }

    @Override // jc.b
    public void kc() {
        ButtonWithProgressView buttonWithProgressView = this.f13437i;
        if (buttonWithProgressView == null || this.f13436g == null) {
            return;
        }
        buttonWithProgressView.c();
        this.f13436g.setText(getResources().getString(p.create_summary_in_progress_sub_text));
        this.f13437i.setVisibility(0);
        this.f13436g.setVisibility(0);
        this.f13439o.setVisibility(8);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        getViewTreeObserver().addOnPreDrawListener(this.f13441q);
        if (getPresenter() == null) {
            setPresenter(td());
        }
        this.f13436g = (TextView) findViewById(i.create_summary_sub_text);
        this.f13437i = (ButtonWithProgressView) findViewById(i.create_summary_button);
        this.f13440p = (ImageView) findViewById(i.blur_background_view);
        this.f13439o = (TextView) findViewById(i.create_summary_main_text);
    }

    public void setCreateVideoSummaryListener(c cVar) {
        this.f13438k = cVar;
    }

    public void setCurrentSelectedDate(Date date) {
        this.f13435f = date;
    }

    public void setDeviceContext(DeviceContext deviceContext) {
        this.f13434e = deviceContext;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public jc.c i1() {
        return new jc.c(zd0.a.s(getContext()), ic.b.b(getContext()));
    }

    @Override // jc.b
    public void wd() {
        kc();
    }

    public void y() {
        getPresenter().K5(this.f13434e, this.f13435f);
        this.f13437i.setOnClickListener(new b());
    }

    public CreateSummaryComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13441q = new a();
    }

    public CreateSummaryComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f13441q = new a();
    }
}

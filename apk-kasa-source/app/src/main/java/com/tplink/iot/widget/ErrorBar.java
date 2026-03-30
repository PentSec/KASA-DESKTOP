package com.tplink.iot.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes6.dex */
public class ErrorBar extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f62512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f62513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Animation f62514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f62515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ErrorBarStatus f62516e;

    private enum ErrorBarStatus {
        SHOWN,
        HIDDEN
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ErrorBar.this.f62515d) {
                ErrorBar.this.f();
            } else {
                ErrorBar.this.e();
            }
        }
    }

    public ErrorBar(Context context) {
        super(context);
        this.f62515d = false;
        this.f62516e = ErrorBarStatus.HIDDEN;
        g(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.f62516e = ErrorBarStatus.HIDDEN;
        if (this.f62514c == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, -1.0f);
            this.f62514c = translateAnimation;
            translateAnimation.setFillAfter(false);
            this.f62514c.setDuration(300L);
        }
        startAnimation(this.f62514c);
        setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        this.f62516e = ErrorBarStatus.HIDDEN;
        if (this.f62514c == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
            this.f62514c = translateAnimation;
            translateAnimation.setFillAfter(false);
            this.f62514c.setDuration(300L);
        }
        startAnimation(this.f62514c);
        setVisibility(8);
    }

    private void g(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.widget_error_bar, (ViewGroup) this, true);
        this.f62512a = (TextView) viewInflate.findViewById(R.id.error_tv);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.error_close_btn);
        this.f62513b = imageView;
        imageView.setOnClickListener(new a());
    }

    public void d() {
        if (ErrorBarStatus.HIDDEN.equals(this.f62516e)) {
            return;
        }
        e();
    }

    public ErrorBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f62515d = false;
        this.f62516e = ErrorBarStatus.HIDDEN;
        g(context);
    }
}

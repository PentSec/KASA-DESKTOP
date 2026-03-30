package com.tplink.iot.view.ipcamera.widget.tipsbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.text.method.MovementMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ObservableBoolean;
import com.tplink.iot.databinding.WidgetTipsBarBinding;
import com.tplink.kasa_android.R;
import oo.b;

/* JADX INFO: loaded from: classes5.dex */
public class TipsBar extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f55162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f55163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f55164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Animation f55165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Animation f55166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f55167f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f55168g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f55169i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f55170k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ObservableBoolean f55171o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f55172p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View.OnClickListener f55173q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ErrorBarStatus f55174r;

    private enum ErrorBarStatus {
        SHOWN,
        HIDDEN
    }

    public TipsBar(Context context) {
        super(context);
        this.f55167f = false;
        this.f55169i = false;
        this.f55170k = false;
        this.f55171o = new ObservableBoolean(false);
        this.f55172p = 2131232841;
        this.f55174r = ErrorBarStatus.HIDDEN;
        h(context, null);
    }

    private void f() {
        this.f55174r = ErrorBarStatus.HIDDEN;
        if (this.f55166e == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, -1.0f);
            this.f55166e = translateAnimation;
            translateAnimation.setFillAfter(false);
            this.f55166e.setDuration(300L);
        }
        startAnimation(this.f55166e);
        setVisibility(8);
    }

    private void g() {
        this.f55174r = ErrorBarStatus.HIDDEN;
        if (this.f55166e == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
            this.f55166e = translateAnimation;
            translateAnimation.setFillAfter(false);
            this.f55166e.setDuration(300L);
        }
        startAnimation(this.f55166e);
        setVisibility(8);
    }

    private void h(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.TipsBar);
            this.f55168g = typedArrayObtainStyledAttributes.getColor(0, ContextCompat.getColor(context, R.color.common_tips_background));
            this.f55170k = typedArrayObtainStyledAttributes.getBoolean(1, false);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.f55168g = ContextCompat.getColor(context, R.color.common_tips_background);
        }
        WidgetTipsBarBinding widgetTipsBarBinding = (WidgetTipsBarBinding) DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.widget_tips_bar, this, true);
        if (widgetTipsBarBinding != null) {
            widgetTipsBarBinding.d(this.f55171o);
            ConstraintLayout constraintLayout = widgetTipsBarBinding.f38837c;
            this.f55162a = constraintLayout;
            constraintLayout.setBackground(new ColorDrawable(this.f55168g));
            this.f55163b = widgetTipsBarBinding.f38836b;
            ImageView imageView = widgetTipsBarBinding.f38835a;
            this.f55164c = imageView;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: vw.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f91833a.i(view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(View view) {
        if (this.f55170k) {
            this.f55169i = true;
        }
        if (this.f55167f) {
            g();
        } else {
            f();
        }
        View.OnClickListener onClickListener = this.f55173q;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    private void q() {
        this.f55167f = false;
        this.f55174r = ErrorBarStatus.SHOWN;
        if (this.f55165d == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, -1.0f, 1, 0.0f);
            this.f55165d = translateAnimation;
            translateAnimation.setDuration(300L);
        }
        startAnimation(this.f55165d);
        setVisibility(0);
    }

    public void d(boolean z11) {
        this.f55171o.set(z11);
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void k() {
        if (ErrorBarStatus.HIDDEN.equals(this.f55174r)) {
            return;
        }
        f();
    }

    public int getCloseBtnImageResId() {
        return this.f55172p;
    }

    public void l() {
        this.f55169i = false;
    }

    public void m(CharSequence charSequence, long j11) {
        o(charSequence, false, j11);
    }

    public void n(CharSequence charSequence, MovementMethod movementMethod) {
        p(charSequence, true, 0L, movementMethod);
    }

    public void o(CharSequence charSequence, boolean z11, long j11) {
        View view;
        if (this.f55169i) {
            return;
        }
        this.f55163b.setText(charSequence);
        this.f55164c.setVisibility(z11 ? 0 : 8);
        if (!ErrorBarStatus.SHOWN.equals(this.f55174r)) {
            q();
        }
        if (z11 || j11 <= 0 || (view = this.f55162a) == null) {
            return;
        }
        view.postDelayed(new Runnable() { // from class: vw.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f91834a.k();
            }
        }, j11);
    }

    public void p(CharSequence charSequence, boolean z11, long j11, MovementMethod movementMethod) {
        View view;
        if (this.f55169i) {
            return;
        }
        ErrorBarStatus errorBarStatus = ErrorBarStatus.SHOWN;
        if (errorBarStatus.equals(this.f55174r)) {
            return;
        }
        this.f55163b.setText(charSequence);
        this.f55163b.setClickable(true);
        this.f55163b.setMovementMethod(movementMethod);
        this.f55164c.setVisibility(z11 ? 0 : 8);
        if (!errorBarStatus.equals(this.f55174r)) {
            q();
        }
        if (z11 || j11 <= 0 || (view = this.f55162a) == null) {
            return;
        }
        view.postDelayed(new Runnable() { // from class: vw.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f91835a.j();
            }
        }, j11);
    }

    public void setBackground(@ColorRes int i11) {
        this.f55162a.setBackgroundColor(getResources().getColor(i11));
    }

    public void setCloseBtnClickListener(View.OnClickListener onClickListener) {
        this.f55173q = onClickListener;
    }

    public void setCloseBtnImageResId(@DrawableRes int i11) {
        if (this.f55172p == i11) {
            return;
        }
        this.f55172p = i11;
        this.f55164c.setImageResource(i11);
    }

    public TipsBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f55167f = false;
        this.f55169i = false;
        this.f55170k = false;
        this.f55171o = new ObservableBoolean(false);
        this.f55172p = 2131232841;
        this.f55174r = ErrorBarStatus.HIDDEN;
        h(context, attributeSet);
    }
}

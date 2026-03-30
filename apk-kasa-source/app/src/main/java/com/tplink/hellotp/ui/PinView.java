package com.tplink.hellotp.ui;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public class PinView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextViewPlus[] f22117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BlockBackEditText f22118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ch.a f22119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f22120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView.OnEditorActionListener f22121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextWatcher f22122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Animation.AnimationListener f22123g;

    class a implements TextView.OnEditorActionListener {
        a() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            return true;
        }
    }

    public PinView(Context context) {
        super(context);
        this.f22117a = new TextViewPlus[4];
        this.f22121e = new a();
        this.f22122f = new b();
        this.f22123g = new c();
    }

    public void e() {
        int i11 = 0;
        while (true) {
            TextViewPlus[] textViewPlusArr = this.f22117a;
            if (i11 >= textViewPlusArr.length) {
                this.f22120d = null;
                this.f22118b.setText((CharSequence) null);
                this.f22118b.requestFocus();
                return;
            }
            textViewPlusArr[i11].setText((CharSequence) null);
            i11++;
        }
    }

    public void f() {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), u7.d.anim_shake);
        animationLoadAnimation.setAnimationListener(this.f22123g);
        startAnimation(animationLoadAnimation);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f22117a[0] = (TextViewPlus) findViewById(u7.i.tv_pin_1);
        this.f22117a[1] = (TextViewPlus) findViewById(u7.i.tv_pin_2);
        this.f22117a[2] = (TextViewPlus) findViewById(u7.i.tv_pin_3);
        this.f22117a[3] = (TextViewPlus) findViewById(u7.i.tv_pin_4);
        BlockBackEditText blockBackEditText = (BlockBackEditText) findViewById(u7.i.et_hidden_pin);
        this.f22118b = blockBackEditText;
        blockBackEditText.addTextChangedListener(this.f22122f);
        this.f22118b.setOnEditorActionListener(this.f22121e);
    }

    public void setAccessPinListener(ch.a aVar) {
        this.f22119c = aVar;
    }

    public PinView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22117a = new TextViewPlus[4];
        this.f22121e = new a();
        this.f22122f = new b();
        this.f22123g = new c();
    }

    public PinView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f22117a = new TextViewPlus[4];
        this.f22121e = new a();
        this.f22122f = new b();
        this.f22123g = new c();
    }

    class c implements Animation.AnimationListener {
        c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            PinView.this.e();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            PinView.this.f22120d = editable.toString();
            char[] charArray = PinView.this.f22120d.toCharArray();
            for (int i11 = 0; i11 < PinView.this.f22117a.length; i11++) {
                if (i11 < charArray.length) {
                    PinView.this.f22117a[i11].setText(String.valueOf(charArray[i11]));
                } else {
                    PinView.this.f22117a[i11].setText((CharSequence) null);
                }
            }
            if (charArray.length != PinView.this.f22117a.length || PinView.this.f22119c == null) {
                return;
            }
            PinView.this.f22119c.N4(PinView.this.f22120d);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}

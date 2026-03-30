package com.tplink.hellotp.ui;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.gc.materialdesign.views.ButtonFlat;

/* JADX INFO: compiled from: MaterialDesignDialog.java */
/* JADX INFO: loaded from: classes3.dex */
public class h extends Dialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f22570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    View f22571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    View f22572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f22573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    TextView f22574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f22575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    TextView f22576g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ButtonFlat f22577i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    ButtonFlat f22578k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    String f22579o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    View.OnClickListener f22580p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    View.OnClickListener f22581q;

    /* JADX INFO: compiled from: MaterialDesignDialog.java */
    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getX() >= h.this.f22571b.getLeft() && motionEvent.getX() <= h.this.f22571b.getRight() && motionEvent.getY() <= h.this.f22571b.getBottom() && motionEvent.getY() >= h.this.f22571b.getTop()) {
                return false;
            }
            h.this.dismiss();
            return false;
        }
    }

    /* JADX INFO: compiled from: MaterialDesignDialog.java */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h.this.dismiss();
            View.OnClickListener onClickListener = h.this.f22580p;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* JADX INFO: compiled from: MaterialDesignDialog.java */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h.this.dismiss();
            View.OnClickListener onClickListener = h.this.f22581q;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public h(Context context, String str, String str2) {
        super(context, R.style.Theme.Translucent);
        this.f22570a = context;
        this.f22573d = str2;
        this.f22575f = str;
    }

    public void b(String str) {
        this.f22579o = str;
    }

    public ButtonFlat c() {
        return this.f22577i;
    }

    public ButtonFlat d() {
        return this.f22578k;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f22570a, l1.a.dialog_main_hide_amination);
        animationLoadAnimation.setAnimationListener(new d());
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(this.f22570a, l1.a.dialog_root_hide_amin);
        this.f22571b.startAnimation(animationLoadAnimation);
        this.f22572c.startAnimation(animationLoadAnimation2);
    }

    public TextView e() {
        return this.f22574e;
    }

    public TextView f() {
        return this.f22576g;
    }

    public void g(String str) {
        this.f22573d = str;
        this.f22574e.setText(str);
    }

    public void h(View.OnClickListener onClickListener) {
        this.f22580p = onClickListener;
        ButtonFlat buttonFlat = this.f22577i;
        if (buttonFlat != null) {
            buttonFlat.setOnClickListener(onClickListener);
        }
    }

    public void i(View.OnClickListener onClickListener) {
        this.f22581q = onClickListener;
        ButtonFlat buttonFlat = this.f22578k;
        if (buttonFlat != null) {
            buttonFlat.setOnClickListener(onClickListener);
        }
    }

    public void j(String str) {
        this.f22575f = str;
        if (str == null) {
            this.f22576g.setVisibility(8);
        } else {
            this.f22576g.setVisibility(0);
            this.f22576g.setText(str);
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        setContentView(u7.j.material_design_dialog);
        this.f22571b = (RelativeLayout) findViewById(u7.i.contentDialog);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(u7.i.dialog_rootView);
        this.f22572c = relativeLayout;
        relativeLayout.setOnTouchListener(new a());
        this.f22576g = (TextView) findViewById(u7.i.title);
        j(this.f22575f);
        this.f22574e = (TextView) findViewById(u7.i.message);
        g(this.f22573d);
        ButtonFlat buttonFlat = (ButtonFlat) findViewById(u7.i.button_accept);
        this.f22577i = buttonFlat;
        buttonFlat.setOnClickListener(new b());
        if (this.f22579o != null) {
            ButtonFlat buttonFlat2 = (ButtonFlat) findViewById(u7.i.button_cancel);
            this.f22578k = buttonFlat2;
            buttonFlat2.setVisibility(0);
            this.f22578k.setText(this.f22579o);
            this.f22578k.setOnClickListener(new c());
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        this.f22571b.startAnimation(AnimationUtils.loadAnimation(this.f22570a, l1.a.dialog_main_show_amination));
        this.f22572c.startAnimation(AnimationUtils.loadAnimation(this.f22570a, l1.a.dialog_root_show_amin));
    }

    /* JADX INFO: compiled from: MaterialDesignDialog.java */
    class d implements Animation.AnimationListener {

        /* JADX INFO: compiled from: MaterialDesignDialog.java */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    h.super.dismiss();
                } catch (IllegalArgumentException e11) {
                    e11.printStackTrace();
                }
            }
        }

        d() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            h.this.f22571b.post(new a());
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }
}

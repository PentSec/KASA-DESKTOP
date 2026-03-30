package com.tplink.hellotp.features.device.detail.camera.outdoor.whitelight.view;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import u7.i;
import u7.j;
import u7.q;

/* JADX INFO: loaded from: classes3.dex */
public class ThreeChoiceItemDialog extends AlertDialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f13176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    View f13177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    View f13178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f13179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    TextView f13180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f13181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    TextView f13182g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    TextView f13183i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    TextView f13184k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    TextView f13185o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    String f13186p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    View.OnClickListener f13187q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    View.OnClickListener f13188r;

    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getX() >= ThreeChoiceItemDialog.this.f13177b.getLeft() && motionEvent.getX() <= ThreeChoiceItemDialog.this.f13177b.getRight() && motionEvent.getY() <= ThreeChoiceItemDialog.this.f13177b.getBottom() && motionEvent.getY() >= ThreeChoiceItemDialog.this.f13177b.getTop()) {
                return false;
            }
            ThreeChoiceItemDialog.this.dismiss();
            return false;
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ThreeChoiceItemDialog.this.dismiss();
            View.OnClickListener onClickListener = ThreeChoiceItemDialog.this.f13187q;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ThreeChoiceItemDialog.this.dismiss();
            View.OnClickListener onClickListener = ThreeChoiceItemDialog.this.f13188r;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ThreeChoiceItemDialog.this.dismiss();
        }
    }

    public ThreeChoiceItemDialog(Context context, String str, String str2) {
        super(context, q.ThreeChoiceDialog);
        this.f13176a = context;
        this.f13179d = str2;
        this.f13181f = str;
    }

    public TextView b() {
        return this.f13185o;
    }

    public TextView c() {
        return this.f13184k;
    }

    public TextView d() {
        return this.f13183i;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f13176a, l1.a.dialog_main_hide_amination);
        animationLoadAnimation.setAnimationListener(new e());
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(this.f13176a, l1.a.dialog_root_hide_amin);
        this.f13177b.startAnimation(animationLoadAnimation);
        this.f13178c.startAnimation(animationLoadAnimation2);
    }

    public TextView e() {
        return this.f13180e;
    }

    public TextView f() {
        return this.f13182g;
    }

    public void g(String str) {
        this.f13185o.setText(str);
    }

    public void h(String str) {
        this.f13179d = str;
        this.f13180e.setText(str);
    }

    public void i(String str) {
        this.f13184k.setText(str);
    }

    public void j(View.OnClickListener onClickListener) {
        this.f13188r = onClickListener;
    }

    public void k(View.OnClickListener onClickListener) {
        this.f13187q = onClickListener;
    }

    public void l(String str) {
        this.f13183i.setText(str);
    }

    public void m(String str) {
        this.f13181f = str;
        if (str == null) {
            this.f13182g.setVisibility(8);
        } else {
            this.f13182g.setVisibility(0);
            this.f13182g.setText(str);
        }
    }

    @Override // androidx.appcompat.app.AlertDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        setContentView(j.layout_three_choice_item_dialog);
        this.f13177b = (RelativeLayout) findViewById(i.contentDialog);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(i.dialog_rootView);
        this.f13178c = relativeLayout;
        relativeLayout.setOnTouchListener(new a());
        this.f13182g = (TextView) findViewById(i.title);
        m(this.f13181f);
        this.f13180e = (TextView) findViewById(i.message);
        h(this.f13179d);
        TextView textView = (TextView) findViewById(i.button_accept);
        this.f13183i = textView;
        textView.setOnClickListener(new b());
        TextView textView2 = (TextView) findViewById(i.button_reject);
        this.f13184k = textView2;
        textView2.setOnClickListener(new c());
        TextView textView3 = (TextView) findViewById(i.button_cancel);
        this.f13185o = textView3;
        textView3.setVisibility(0);
        this.f13185o.setText(this.f13186p);
        this.f13185o.setOnClickListener(new d());
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        this.f13177b.startAnimation(AnimationUtils.loadAnimation(this.f13176a, l1.a.dialog_main_show_amination));
        this.f13178c.startAnimation(AnimationUtils.loadAnimation(this.f13176a, l1.a.dialog_root_show_amin));
    }

    class e implements Animation.AnimationListener {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    ThreeChoiceItemDialog.super.dismiss();
                } catch (IllegalArgumentException e11) {
                    e11.printStackTrace();
                }
            }
        }

        e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            ThreeChoiceItemDialog.this.f13177b.post(new a());
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }
}

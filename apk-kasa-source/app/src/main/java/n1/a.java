package n1;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import com.gc.materialdesign.views.ButtonFlat;

/* JADX INFO: compiled from: SnackBar.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends Dialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f83067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f83068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f83069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    View.OnClickListener f83070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Activity f83071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    View f83072f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ButtonFlat f83073g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f83074i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f83075k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f83076o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f83077p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    Thread f83078q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    Handler f83079r;

    /* JADX INFO: renamed from: n1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SnackBar.java */
    class ViewOnClickListenerC0613a implements View.OnClickListener {
        ViewOnClickListenerC0613a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.dismiss();
            a.this.f83070d.onClick(view);
        }
    }

    /* JADX INFO: compiled from: SnackBar.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Thread.sleep(a.this.f83077p);
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
            a.this.f83079r.sendMessage(new Message());
        }
    }

    /* JADX INFO: compiled from: SnackBar.java */
    class c implements Handler.Callback {
        c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            a.this.getClass();
            a.this.dismiss();
            return false;
        }
    }

    public a(Activity activity, String str) {
        super(activity, R.style.Theme.Translucent);
        this.f83068b = 14.0f;
        this.f83074i = Color.parseColor("#333333");
        this.f83075k = Color.parseColor("#1E88E5");
        this.f83076o = false;
        this.f83077p = 3000;
        this.f83078q = new Thread(new b());
        this.f83079r = new Handler(new c());
        this.f83071e = activity;
        this.f83067a = str;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f83071e, l1.a.snackbar_hide_animation);
        animationLoadAnimation.setAnimationListener(new d());
        this.f83072f.startAnimation(animationLoadAnimation);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(l1.d.snackbar);
        setCanceledOnTouchOutside(false);
        int i11 = l1.c.text;
        ((TextView) findViewById(i11)).setText(this.f83067a);
        ((TextView) findViewById(i11)).setTextSize(this.f83068b);
        ButtonFlat buttonFlat = (ButtonFlat) findViewById(l1.c.buttonflat);
        this.f83073g = buttonFlat;
        if (this.f83067a == null || this.f83070d == null) {
            buttonFlat.setVisibility(8);
        } else {
            buttonFlat.setText(this.f83069c);
            this.f83073g.setBackgroundColor(this.f83075k);
            this.f83073g.setOnClickListener(new ViewOnClickListenerC0613a());
        }
        View viewFindViewById = findViewById(l1.c.snackbar);
        this.f83072f = viewFindViewById;
        viewFindViewById.setBackgroundColor(this.f83074i);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        if (i11 == 4) {
            dismiss();
        }
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f83071e.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        this.f83072f.setVisibility(0);
        this.f83072f.startAnimation(AnimationUtils.loadAnimation(this.f83071e, l1.a.snackbar_show_animation));
        if (this.f83076o) {
            return;
        }
        this.f83078q.start();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
    }

    /* JADX INFO: compiled from: SnackBar.java */
    class d implements Animation.AnimationListener {
        d() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            a.super.dismiss();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }
}

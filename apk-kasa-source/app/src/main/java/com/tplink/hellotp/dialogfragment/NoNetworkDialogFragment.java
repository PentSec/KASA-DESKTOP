package com.tplink.hellotp.dialogfragment;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import androidx.fragment.app.DialogFragment;
import u7.d;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class NoNetworkDialogFragment extends DialogFragment {
    @Override // androidx.fragment.app.DialogFragment
    /* JADX INFO: renamed from: Jc, reason: merged with bridge method [inline-methods] */
    public a onCreateDialog(Bundle bundle) {
        return new a(getActivity());
    }

    public class a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f11078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        View f11079b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        View f11080c;

        /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.NoNetworkDialogFragment$a$a, reason: collision with other inner class name */
        class ViewOnTouchListenerC0206a implements View.OnTouchListener {
            ViewOnTouchListenerC0206a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getX() >= a.this.f11079b.getLeft() && motionEvent.getX() <= a.this.f11079b.getRight() && motionEvent.getY() <= a.this.f11079b.getBottom() && motionEvent.getY() >= a.this.f11079b.getTop()) {
                    return false;
                }
                a.this.dismiss();
                return false;
            }
        }

        class b implements View.OnClickListener {
            b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.this.dismiss();
            }
        }

        public a(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f11078a = context;
        }

        @Override // android.app.Dialog, android.content.DialogInterface
        public void dismiss() {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f11078a, d.dialog_main_hide_amination);
            animationLoadAnimation.setAnimationListener(new c());
            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(this.f11078a, d.dialog_root_hide_amin);
            this.f11079b.startAnimation(animationLoadAnimation);
            this.f11080c.startAnimation(animationLoadAnimation2);
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_no_network);
            this.f11079b = (RelativeLayout) findViewById(i.contentDialog);
            RelativeLayout relativeLayout = (RelativeLayout) findViewById(i.dialog_rootView);
            this.f11080c = relativeLayout;
            relativeLayout.setOnTouchListener(new ViewOnTouchListenerC0206a());
            findViewById(i.button_got_it).setOnClickListener(new b());
        }

        @Override // android.app.Dialog
        public void show() {
            super.show();
            this.f11079b.startAnimation(AnimationUtils.loadAnimation(this.f11078a, d.dialog_main_show_amination));
            this.f11080c.startAnimation(AnimationUtils.loadAnimation(this.f11078a, d.dialog_root_show_amin));
        }

        class c implements Animation.AnimationListener {

            /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.NoNetworkDialogFragment$a$c$a, reason: collision with other inner class name */
            class RunnableC0207a implements Runnable {
                RunnableC0207a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.super.dismiss();
                }
            }

            c() {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                a.this.f11079b.post(new RunnableC0207a());
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        }
    }
}

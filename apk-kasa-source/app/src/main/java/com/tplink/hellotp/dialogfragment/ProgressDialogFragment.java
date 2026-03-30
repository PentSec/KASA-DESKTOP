package com.tplink.hellotp.dialogfragment;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.tplink.hellotp.util.n;
import com.tplink.hellotp.util.r;
import ln.c;
import u7.d;
import u7.f;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class ProgressDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f11098c = "ProgressDialogFragment";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f11099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DialogInterface.OnCancelListener f11100b;

    public static ProgressDialogFragment Jc(Bundle bundle) {
        ProgressDialogFragment progressDialogFragment = new ProgressDialogFragment();
        progressDialogFragment.setArguments(bundle);
        return progressDialogFragment;
    }

    public void Lc(DialogInterface.OnCancelListener onCancelListener) {
        this.f11100b = onCancelListener;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        DialogInterface.OnCancelListener onCancelListener = this.f11100b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        this.f11099a = getArguments().getString("ProgressDialogFragment.args_message");
        return new a(getActivity(), this.f11099a, getResources().getColor(f.theme_blue_1));
    }

    private class a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f11101a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        View f11102b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        View f11103c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f11104d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        TextView f11105e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f11106f;

        public a(Context context, String str, int i11) {
            super(context, R.style.Theme.Translucent);
            this.f11104d = str;
            this.f11106f = i11;
            this.f11101a = context;
        }

        private void b(String str) {
            this.f11104d = str;
            if (str == null) {
                this.f11105e.setVisibility(8);
            } else {
                this.f11105e.setVisibility(0);
                this.f11105e.setText(str);
            }
        }

        @Override // android.app.Dialog, android.content.DialogInterface
        public void dismiss() {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f11101a, d.dialog_main_hide_amination);
            animationLoadAnimation.setAnimationListener(new AnimationAnimationListenerC0210a());
            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(this.f11101a, d.dialog_root_hide_amin);
            this.f11102b.startAnimation(animationLoadAnimation);
            this.f11103c.startAnimation(animationLoadAnimation2);
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.progress_dialog);
            this.f11102b = (RelativeLayout) findViewById(i.contentDialog);
            this.f11103c = (RelativeLayout) findViewById(i.dialog_rootView);
            TextView textView = (TextView) findViewById(i.title);
            this.f11105e = textView;
            textView.setTextSize(2, 20.0f);
            this.f11105e.setTextColor(ProgressDialogFragment.this.getResources().getColor(f.black));
            TextView textView2 = this.f11105e;
            n.c(textView2, textView2.getContext());
            b(this.f11104d);
        }

        @Override // android.app.Dialog
        public void show() {
            super.show();
            this.f11102b.startAnimation(AnimationUtils.loadAnimation(this.f11101a, d.dialog_main_show_amination));
            this.f11103c.startAnimation(AnimationUtils.loadAnimation(this.f11101a, d.dialog_root_show_amin));
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.ProgressDialogFragment$a$a, reason: collision with other inner class name */
        class AnimationAnimationListenerC0210a implements Animation.AnimationListener {

            /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.ProgressDialogFragment$a$a$a, reason: collision with other inner class name */
            class RunnableC0211a implements Runnable {
                RunnableC0211a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (c.a(a.this)) {
                        try {
                            a.super.dismiss();
                        } catch (IllegalArgumentException e11) {
                            r.b(ProgressDialogFragment.f11098c, Log.getStackTraceString(e11));
                        } catch (Exception e12) {
                            r.b(ProgressDialogFragment.f11098c, Log.getStackTraceString(e12));
                        }
                    }
                }
            }

            AnimationAnimationListenerC0210a() {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                a.this.f11102b.post(new RunnableC0211a());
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

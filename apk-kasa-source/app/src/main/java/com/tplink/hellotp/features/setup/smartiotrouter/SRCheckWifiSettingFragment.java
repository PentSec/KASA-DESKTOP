package com.tplink.hellotp.features.setup.smartiotrouter;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.DialogFragment;
import com.tplink.hellotp.ui.ButtonPlus;
import u7.d;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SRCheckWifiSettingFragment extends DialogFragment {
    @Override // androidx.fragment.app.DialogFragment
    /* JADX INFO: renamed from: Jc, reason: merged with bridge method [inline-methods] */
    public a onCreateDialog(Bundle bundle) {
        a aVar = new a(getActivity());
        aVar.show();
        return aVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    public class a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f20961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private View f20962b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private View f20963c;

        /* JADX INFO: renamed from: com.tplink.hellotp.features.setup.smartiotrouter.SRCheckWifiSettingFragment$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0344a implements View.OnClickListener {
            ViewOnClickListenerC0344a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.this.dismiss();
            }
        }

        public a(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f20961a = context;
        }

        @Override // android.app.Dialog, android.content.DialogInterface
        public void dismiss() {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f20961a, d.dialog_main_hide_amination);
            animationLoadAnimation.setAnimationListener(new b());
            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(this.f20961a, d.dialog_root_hide_amin);
            this.f20962b.startAnimation(animationLoadAnimation);
            this.f20963c.startAnimation(animationLoadAnimation2);
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.fragment_check_wifi_setting);
            this.f20962b = findViewById(i.contentDialog);
            this.f20963c = findViewById(i.dialog_rootView);
            ((ButtonPlus) findViewById(i.button_got_it)).setOnClickListener(new ViewOnClickListenerC0344a());
        }

        @Override // android.app.Dialog
        public void show() {
            super.show();
            this.f20962b.startAnimation(AnimationUtils.loadAnimation(this.f20961a, d.dialog_main_show_amination));
            this.f20963c.startAnimation(AnimationUtils.loadAnimation(this.f20961a, d.dialog_root_show_amin));
        }

        class b implements Animation.AnimationListener {
            b() {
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
}

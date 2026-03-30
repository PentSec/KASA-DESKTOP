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
public class SRSetupFailedFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f21005a;

    public interface b {
        void L3();

        void R0();
    }

    @Override // androidx.fragment.app.DialogFragment
    /* JADX INFO: renamed from: Jc, reason: merged with bridge method [inline-methods] */
    public a onCreateDialog(Bundle bundle) {
        a aVar = new a(getActivity());
        aVar.c(this.f21005a);
        aVar.show();
        return aVar;
    }

    public void Lc(b bVar) {
        this.f21005a = bVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    public class a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f21006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private View f21007b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private View f21008c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private b f21009d;

        /* JADX INFO: renamed from: com.tplink.hellotp.features.setup.smartiotrouter.SRSetupFailedFragment$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0346a implements View.OnClickListener {
            ViewOnClickListenerC0346a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.this.dismiss();
                if (a.this.f21009d != null) {
                    a.this.f21009d.L3();
                }
            }
        }

        class b implements View.OnClickListener {
            b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.this.dismiss();
                if (a.this.f21009d != null) {
                    a.this.f21009d.R0();
                }
            }
        }

        public a(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f21006a = context;
        }

        public void c(b bVar) {
            this.f21009d = bVar;
        }

        @Override // android.app.Dialog, android.content.DialogInterface
        public void dismiss() {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f21006a, d.dialog_main_hide_amination);
            animationLoadAnimation.setAnimationListener(new c());
            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(this.f21006a, d.dialog_root_hide_amin);
            this.f21007b.startAnimation(animationLoadAnimation);
            this.f21008c.startAnimation(animationLoadAnimation2);
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.fragment_setup_failed);
            this.f21007b = findViewById(i.contentDialog);
            this.f21008c = findViewById(i.dialog_rootView);
            ((ButtonPlus) findViewById(i.button_try_again)).setOnClickListener(new ViewOnClickListenerC0346a());
            ((ButtonPlus) findViewById(i.button_exit)).setOnClickListener(new b());
        }

        @Override // android.app.Dialog
        public void show() {
            super.show();
            this.f21007b.startAnimation(AnimationUtils.loadAnimation(this.f21006a, d.dialog_main_show_amination));
            this.f21008c.startAnimation(AnimationUtils.loadAnimation(this.f21006a, d.dialog_root_show_amin));
        }

        class c implements Animation.AnimationListener {
            c() {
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

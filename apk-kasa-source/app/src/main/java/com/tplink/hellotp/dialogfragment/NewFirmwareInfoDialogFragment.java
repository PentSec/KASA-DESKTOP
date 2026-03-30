package com.tplink.hellotp.dialogfragment;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.gc.materialdesign.views.ButtonFlat;
import com.tplink.hellotp.util.n;
import u7.d;
import u7.f;
import u7.j;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class NewFirmwareInfoDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected i f11056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f11057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f11058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f11059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f11060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f11061f;

    @Override // androidx.fragment.app.DialogFragment
    /* JADX INFO: renamed from: Uc, reason: merged with bridge method [inline-methods] */
    public a onCreateDialog(Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f11057b = arguments.getString("NewFirmwareInfoDialogFragment.ARGS_DEVICE_TYPE");
            this.f11058c = arguments.getString("NewFirmwareInfoDialogFragment.ARGS_VERSION");
            this.f11059d = arguments.getString("NewFirmwareInfoDialogFragment.ARGS_DATE");
            this.f11060e = arguments.getString("NewFirmwareInfoDialogFragment.ARGS_VERSION_LOG");
            this.f11061f = arguments.getString("NewFirmwareInfoDialogFragment.ARGS_CURRENT_VER");
        }
        a aVar = new a(getActivity());
        aVar.show();
        return aVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f11056a = i.u();
    }

    public class a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f11062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        View f11063b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        View f11064c;

        /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.NewFirmwareInfoDialogFragment$a$a, reason: collision with other inner class name */
        class ViewOnTouchListenerC0202a implements View.OnTouchListener {
            ViewOnTouchListenerC0202a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getX() >= a.this.f11063b.getLeft() && motionEvent.getX() <= a.this.f11063b.getRight() && motionEvent.getY() <= a.this.f11063b.getBottom() && motionEvent.getY() >= a.this.f11063b.getTop()) {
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
            this.f11062a = context;
        }

        @Override // android.app.Dialog, android.content.DialogInterface
        public void dismiss() {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f11062a, d.dialog_main_hide_amination);
            animationLoadAnimation.setAnimationListener(new c());
            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(this.f11062a, d.dialog_root_hide_amin);
            this.f11063b.startAnimation(animationLoadAnimation);
            this.f11064c.startAnimation(animationLoadAnimation2);
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_new_firmware_info);
            this.f11063b = (RelativeLayout) findViewById(u7.i.contentDialog);
            RelativeLayout relativeLayout = (RelativeLayout) findViewById(u7.i.dialog_rootView);
            this.f11064c = relativeLayout;
            relativeLayout.setOnTouchListener(new ViewOnTouchListenerC0202a());
            ((TextView) findViewById(u7.i.device_type)).setText(NewFirmwareInfoDialogFragment.this.f11057b);
            ((TextView) findViewById(u7.i.version)).setText(td0.b.h(NewFirmwareInfoDialogFragment.this.f11058c));
            ((TextView) findViewById(u7.i.current_version)).setText(td0.b.h(NewFirmwareInfoDialogFragment.this.f11061f));
            ((TextView) findViewById(u7.i.date)).setText(NewFirmwareInfoDialogFragment.this.f11059d);
            ((TextView) findViewById(u7.i.version_log)).setText(NewFirmwareInfoDialogFragment.this.f11060e);
            ((ButtonFlat) findViewById(u7.i.button_cancel)).setVisibility(8);
            ButtonFlat buttonFlat = (ButtonFlat) findViewById(u7.i.button_accept);
            TextView textView = buttonFlat.getTextView();
            textView.setTextSize(2, 16.0f);
            textView.setTextColor(NewFirmwareInfoDialogFragment.this.getResources().getColor(f.muted_blue));
            textView.setText(NewFirmwareInfoDialogFragment.this.getString(p.button_ok_uppercase));
            n.b(textView, NewFirmwareInfoDialogFragment.this.getActivity());
            buttonFlat.setOnClickListener(new b());
        }

        @Override // android.app.Dialog
        public void show() {
            super.show();
            this.f11063b.startAnimation(AnimationUtils.loadAnimation(this.f11062a, d.dialog_main_show_amination));
            this.f11064c.startAnimation(AnimationUtils.loadAnimation(this.f11062a, d.dialog_root_show_amin));
        }

        class c implements Animation.AnimationListener {

            /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.NewFirmwareInfoDialogFragment$a$c$a, reason: collision with other inner class name */
            class RunnableC0203a implements Runnable {
                RunnableC0203a() {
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
                a.this.f11063b.post(new RunnableC0203a());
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

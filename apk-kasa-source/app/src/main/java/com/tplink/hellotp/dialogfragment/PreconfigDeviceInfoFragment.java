package com.tplink.hellotp.dialogfragment;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.gc.materialdesign.views.ButtonFlat;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.util.n;
import com.tplinkra.iot.devices.DeviceContext;
import u7.f;
import u7.j;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class PreconfigDeviceInfoFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected i f11086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f11087b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f11088c;

    public interface b {
        void Hb(DeviceContext deviceContext);
    }

    @Override // androidx.fragment.app.DialogFragment
    /* JADX INFO: renamed from: Pc, reason: merged with bridge method [inline-methods] */
    public a onCreateDialog(Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("PreconfigDeviceInfoFragment.ARGS_DEVICE_ID");
            if (!TextUtils.isEmpty(string)) {
                this.f11088c = this.f11086a.c().B(string);
            }
        }
        a aVar = new a(getActivity());
        aVar.show();
        return aVar;
    }

    public void Rc(b bVar) {
        this.f11087b = bVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f11086a = i.u();
    }

    public class a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f11089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        View f11090b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        View f11091c;

        /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.PreconfigDeviceInfoFragment$a$a, reason: collision with other inner class name */
        class ViewOnTouchListenerC0208a implements View.OnTouchListener {
            ViewOnTouchListenerC0208a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getX() >= a.this.f11090b.getLeft() && motionEvent.getX() <= a.this.f11090b.getRight() && motionEvent.getY() <= a.this.f11090b.getBottom() && motionEvent.getY() >= a.this.f11090b.getTop()) {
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

        class c implements View.OnClickListener {
            c() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (PreconfigDeviceInfoFragment.this.f11087b != null) {
                    PreconfigDeviceInfoFragment.this.f11087b.Hb(PreconfigDeviceInfoFragment.this.f11088c);
                }
                a.this.dismiss();
            }
        }

        public a(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f11089a = context;
        }

        @Override // android.app.Dialog, android.content.DialogInterface
        public void dismiss() {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f11089a, u7.d.dialog_main_hide_amination);
            animationLoadAnimation.setAnimationListener(new d());
            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(this.f11089a, u7.d.dialog_root_hide_amin);
            this.f11090b.startAnimation(animationLoadAnimation);
            this.f11091c.startAnimation(animationLoadAnimation2);
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_preconfig_device_info);
            this.f11090b = (RelativeLayout) findViewById(u7.i.contentDialog);
            RelativeLayout relativeLayout = (RelativeLayout) findViewById(u7.i.dialog_rootView);
            this.f11091c = relativeLayout;
            relativeLayout.setOnTouchListener(new ViewOnTouchListenerC0208a());
            if (PreconfigDeviceInfoFragment.this.f11088c == null) {
                return;
            }
            ((TextView) findViewById(u7.i.name)).setText(PreconfigDeviceInfoFragment.this.f11088c.getDeviceAlias());
            ((TextView) findViewById(u7.i.model)).setText(PreconfigDeviceInfoFragment.this.f11088c.getDeviceModel());
            String displayString = DeviceType.getDeviceTypeFrom(PreconfigDeviceInfoFragment.this.f11088c).getDisplayString(PreconfigDeviceInfoFragment.this.getActivity());
            if (!TextUtils.isEmpty(displayString)) {
                ((TextView) findViewById(u7.i.type)).setText(displayString);
            }
            ((TextView) findViewById(u7.i.mac_address)).setText(PreconfigDeviceInfoFragment.this.f11088c.getDeviceAddress());
            ButtonFlat buttonFlat = (ButtonFlat) findViewById(u7.i.button_cancel);
            TextView textView = buttonFlat.getTextView();
            ButtonFlat buttonFlat2 = (ButtonFlat) findViewById(u7.i.button_accept);
            TextView textView2 = buttonFlat2.getTextView();
            textView.setTextSize(2, 16.0f);
            Resources resources = PreconfigDeviceInfoFragment.this.getResources();
            int i11 = f.muted_blue;
            textView.setTextColor(resources.getColor(i11));
            n.b(textView, PreconfigDeviceInfoFragment.this.getActivity());
            buttonFlat.setOnClickListener(new b());
            textView2.setTextSize(2, 16.0f);
            textView2.setTextColor(PreconfigDeviceInfoFragment.this.getResources().getColor(i11));
            n.b(textView2, PreconfigDeviceInfoFragment.this.getActivity());
            buttonFlat2.setOnClickListener(new c());
        }

        @Override // android.app.Dialog
        public void show() {
            super.show();
            this.f11090b.startAnimation(AnimationUtils.loadAnimation(this.f11089a, u7.d.dialog_main_show_amination));
            this.f11091c.startAnimation(AnimationUtils.loadAnimation(this.f11089a, u7.d.dialog_root_show_amin));
        }

        class d implements Animation.AnimationListener {

            /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.PreconfigDeviceInfoFragment$a$d$a, reason: collision with other inner class name */
            class RunnableC0209a implements Runnable {
                RunnableC0209a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.super.dismiss();
                }
            }

            d() {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                a.this.f11090b.post(new RunnableC0209a());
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

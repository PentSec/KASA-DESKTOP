package com.tplink.hellotp.dialogfragment;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import com.tplink.hellotp.util.r;
import u7.j;
import u7.p;
import um.b;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class REUnableToSetupDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected i f11137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f11138b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11139c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    b f11140d;

    public class a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f11141a;

        /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.REUnableToSetupDialogFragment$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0215a implements View.OnClickListener {
            ViewOnClickListenerC0215a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                r.e("REUnableToSetupDialogFragment", "failed to connect to range extender.  try again");
                a.this.dismiss();
                REUnableToSetupDialogFragment rEUnableToSetupDialogFragment = REUnableToSetupDialogFragment.this;
                if (rEUnableToSetupDialogFragment.f11140d != null) {
                    if (rEUnableToSetupDialogFragment.Rc()) {
                        REUnableToSetupDialogFragment.this.f11140d.Y();
                    } else {
                        REUnableToSetupDialogFragment.this.f11140d.d();
                    }
                }
            }
        }

        class b implements View.OnClickListener {
            b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                r.e("REUnableToSetupDialogFragment", "failed to connect to range extender.  try again");
                a.this.dismiss();
                um.b bVar = REUnableToSetupDialogFragment.this.f11140d;
                if (bVar != null) {
                    bVar.Y();
                }
            }
        }

        class c implements View.OnClickListener {
            c() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                r.e("REUnableToSetupDialogFragment", "failed to connect to range extender.  exit installation guide");
                a.this.dismiss();
                um.b bVar = REUnableToSetupDialogFragment.this.f11140d;
                if (bVar != null) {
                    bVar.d();
                }
            }
        }

        public a(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f11141a = context;
        }

        private void a() {
            findViewById(u7.i.message_band).setVisibility(0);
            ((TextView) findViewById(u7.i.message_band_title)).setText(p.re_unable_setup_subtitle2);
            ((TextView) findViewById(u7.i.message_band_text)).setText(p.re_unable_setup_desc2);
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_re_unable_to_setup);
            if (REUnableToSetupDialogFragment.this.f11138b) {
                findViewById(u7.i.message_band).setVisibility(0);
            }
            if (REUnableToSetupDialogFragment.this.f11139c) {
                a();
            }
            findViewById(u7.i.dialog_exit_image_view).setOnClickListener(new ViewOnClickListenerC0215a());
            findViewById(u7.i.button_try_again).setOnClickListener(new b());
            findViewById(u7.i.button_exit_setup).setOnClickListener(new c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Rc() {
        return this.f11138b || this.f11139c;
    }

    public void Tc() {
        this.f11138b = true;
    }

    public void Uc() {
        this.f11139c = true;
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    /* JADX INFO: renamed from: Vc, reason: merged with bridge method [inline-methods] */
    public a onCreateDialog(Bundle bundle) {
        a aVar = new a(getActivity());
        aVar.show();
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f11137a = i.u();
        this.f11140d = (b) activity;
    }
}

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
import com.tplink.hellotp.features.setup.smartre.SmartREQuickSetupActivity;
import com.tplink.hellotp.util.r;
import u7.j;
import u7.p;
import um.b;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class REUnableToReconfigureDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected i f11130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    b f11131b;

    public class a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f11132a;

        /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.REUnableToReconfigureDialogFragment$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0214a implements View.OnClickListener {
            ViewOnClickListenerC0214a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                r.e("REUnableToSetupDialogFragment", "failed to connect to range extender.  try again");
                a.this.dismiss();
                um.b bVar = REUnableToReconfigureDialogFragment.this.f11131b;
                if (bVar != null) {
                    bVar.Y();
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
                um.b bVar = REUnableToReconfigureDialogFragment.this.f11131b;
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
                um.b bVar = REUnableToReconfigureDialogFragment.this.f11131b;
                if (bVar != null) {
                    bVar.d();
                }
            }
        }

        public a(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f11132a = context;
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_re_unable_to_reconfigure);
            if (this.f11132a instanceof SmartREQuickSetupActivity) {
                ((TextView) findViewById(u7.i.tv_check_title)).setText(REUnableToReconfigureDialogFragment.this.getString(p.troubleshoot_check_network_title));
                ((TextView) findViewById(u7.i.tv_check_content)).setText(REUnableToReconfigureDialogFragment.this.getString(p.check_network_band_message));
            }
            findViewById(u7.i.dialog_exit_image_view).setOnClickListener(new ViewOnClickListenerC0214a());
            findViewById(u7.i.button_try_again).setOnClickListener(new b());
            findViewById(u7.i.button_exit_setup).setOnClickListener(new c());
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    /* JADX INFO: renamed from: Jc, reason: merged with bridge method [inline-methods] */
    public a onCreateDialog(Bundle bundle) {
        a aVar = new a(getActivity());
        aVar.show();
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f11130a = i.u();
        this.f11131b = (b) activity;
    }
}

package com.tplink.hellotp.dialogfragment;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class TroubleshootDualBandDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f11185a;

    public class a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f11186a;

        /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.TroubleshootDualBandDialogFragment$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0219a implements View.OnClickListener {
            ViewOnClickListenerC0219a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.this.dismiss();
            }
        }

        class b implements View.OnClickListener {
            b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TroubleshootDualBandDialogFragment.this.f11185a.u3();
                a.this.dismiss();
            }
        }

        class c implements View.OnClickListener {
            c() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TroubleshootDualBandDialogFragment.this.f11185a.P4();
                a.this.dismiss();
            }
        }

        public a(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f11186a = context;
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_troubleshoot_dual_band);
            findViewById(i.dialog_exit_image_view).setOnClickListener(new ViewOnClickListenerC0219a());
            findViewById(i.button_yes).setOnClickListener(new b());
            findViewById(i.button_no).setOnClickListener(new c());
        }
    }

    public interface b {
        void P4();

        void u3();
    }

    @Override // androidx.fragment.app.DialogFragment
    /* JADX INFO: renamed from: Lc, reason: merged with bridge method [inline-methods] */
    public a onCreateDialog(Bundle bundle) {
        a aVar = new a(getActivity());
        aVar.show();
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f11185a = (b) activity;
    }
}

package com.tplink.hellotp.dialogfragment;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import com.tplink.hellotp.util.r;
import u7.j;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class TroubleshootReconfigureDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected i f11197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    b f11198b;

    public class a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f11199a;

        /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.TroubleshootReconfigureDialogFragment$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0221a implements View.OnClickListener {
            ViewOnClickListenerC0221a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                r.e("TroubleshootReconfigureDialogFragment", "troubleshoot reconfigure dialog - close");
                a.this.dismiss();
            }
        }

        class b implements View.OnClickListener {
            b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                r.e("TroubleshootReconfigureDialogFragment", "troubleshoot reconfigure dialog - rescan");
                a.this.dismiss();
                b bVar = TroubleshootReconfigureDialogFragment.this.f11198b;
                if (bVar != null) {
                    bVar.w();
                }
            }
        }

        class c implements View.OnClickListener {
            c() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                r.e("TroubleshootReconfigureDialogFragment", "troubleshoot reconfigure dialog - exit setup");
                a.this.dismiss();
                b bVar = TroubleshootReconfigureDialogFragment.this.f11198b;
                if (bVar != null) {
                    bVar.h6();
                }
            }
        }

        public a(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f11199a = context;
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_troubleshoot_reconfigure);
            findViewById(u7.i.dialog_exit_image_view).setOnClickListener(new ViewOnClickListenerC0221a());
            findViewById(u7.i.button_rescan).setOnClickListener(new b());
            findViewById(u7.i.button_more_help).setOnClickListener(new c());
        }
    }

    public interface b {
        void h6();

        void w();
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
        this.f11197a = i.u();
        this.f11198b = (b) activity;
    }
}

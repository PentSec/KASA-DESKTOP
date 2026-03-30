package com.tplink.hellotp.dialogfragment;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.DialogFragment;
import com.tplink.hellotp.features.setup.smartre.SmartREReconfigActivity;
import u7.h;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class TroubleshootMoveCloserDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f11191a;

    public class a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f11192a;

        /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.TroubleshootMoveCloserDialogFragment$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0220a implements View.OnClickListener {
            ViewOnClickListenerC0220a() {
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
                TroubleshootMoveCloserDialogFragment.this.f11191a.w();
                a.this.dismiss();
            }
        }

        class c implements View.OnClickListener {
            c() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TroubleshootMoveCloserDialogFragment.this.f11191a instanceof SmartREReconfigActivity) {
                    ((SmartREReconfigActivity) TroubleshootMoveCloserDialogFragment.this.f11191a).L1();
                } else {
                    TroubleshootMoveCloserDialogFragment.this.f11191a.d();
                }
                a.this.dismiss();
            }
        }

        public a(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f11192a = context;
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_troubleshoot_move_closer);
            if (TroubleshootMoveCloserDialogFragment.this.f11191a instanceof SmartREReconfigActivity) {
                ((ImageView) findViewById(i.iv_move_router_closer)).setImageResource(h.move_se_closer);
            }
            findViewById(i.dialog_exit_image_view).setOnClickListener(new ViewOnClickListenerC0220a());
            findViewById(i.button_rescan).setOnClickListener(new b());
            findViewById(i.button_exit_setup).setOnClickListener(new c());
        }
    }

    public interface b {
        void d();

        void w();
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
        this.f11191a = (b) activity;
    }
}

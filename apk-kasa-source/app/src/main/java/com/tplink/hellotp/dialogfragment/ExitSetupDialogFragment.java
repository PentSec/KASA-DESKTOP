package com.tplink.hellotp.dialogfragment;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.tplink.hellotp.ui.h;
import com.tplink.hellotp.util.n;
import com.tplink.hellotp.util.r;
import u7.f;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class ExitSetupDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected i f11001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f11002b;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ExitSetupDialogFragment.this.f11002b != null) {
                ExitSetupDialogFragment.this.f11002b.d();
            }
            ExitSetupDialogFragment.this.Lc();
        }
    }

    public interface b {
        void d();
    }

    public void Lc() {
        r.f("ExitDialogFragment", "onClose triggered - redirecting to ob info screen");
        this.f11001a.k().f();
        dismissAllowingStateLoss();
        getActivity().finish();
        this.f11001a.l().b();
    }

    public void Pc(b bVar) {
        this.f11002b = bVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f11001a = i.u();
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        h hVar = new h(getActivity(), getString(p.alert_exit_setup_title), getString(p.device_onboarding_exit_dialog_message));
        hVar.b(getString(p.button_exit));
        hVar.show();
        TextView textViewF = hVar.f();
        textViewF.setTextSize(2, 20.0f);
        textViewF.setTextColor(getResources().getColor(f.black));
        n.b(textViewF, getActivity());
        TextView textViewE = hVar.e();
        textViewE.setTextSize(2, 16.0f);
        textViewE.setTextColor(getResources().getColor(f.grey_dialog_message));
        n.c(textViewE, getActivity());
        TextView textView = hVar.c().getTextView();
        textView.setText(p.button_return_uppercase);
        textView.setTextSize(2, 14.0f);
        textView.setTextColor(getResources().getColor(f.grey_positive_text));
        n.c(textView, getActivity());
        TextView textView2 = hVar.d().getTextView();
        textView2.setTextSize(2, 14.0f);
        textView2.setTextColor(getResources().getColor(f.grey_negative_text));
        n.c(textView2, getActivity());
        hVar.i(new a());
        return hVar;
    }
}

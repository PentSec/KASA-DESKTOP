package com.tplink.hellotp.dialogfragment;

import android.app.Activity;
import android.app.Dialog;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.ui.h;
import com.tplink.hellotp.util.n;
import u7.f;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SignOutDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f11182a;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SignOutDialogFragment.this.dismiss();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!SignOutDialogFragment.this.getActivity().isFinishing()) {
                SignOutDialogFragment.this.dismiss();
            }
            SignOutDialogFragment.this.f11182a.bc();
        }
    }

    public interface c {
        void bc();
    }

    public void Lc(c cVar) {
        this.f11182a = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (this.f11182a != null) {
            return;
        }
        if (!(activity instanceof c)) {
            throw new IllegalArgumentException("fragment must implement SignoutListener");
        }
        this.f11182a = (c) activity;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        FragmentActivity activity = getActivity();
        int i11 = p.alert_confirm_sign_out_title;
        h hVar = new h(activity, getString(i11), getString(p.alert_confirm_sign_out_message));
        int i12 = p.common_cancel;
        hVar.b(getString(i12));
        hVar.show();
        TextView textViewF = hVar.f();
        textViewF.setTextSize(2, 20.0f);
        textViewF.setTextColor(getResources().getColor(f.dark_gray));
        n.b(textViewF, getActivity());
        TextView textViewE = hVar.e();
        textViewE.setTextSize(2, 16.0f);
        textViewE.setTextColor(getResources().getColor(f.brownish_grey));
        n.c(textViewE, getActivity());
        TextView textView = hVar.c().getTextView();
        textView.setAllCaps(false);
        textView.setText(i11);
        textView.setTextSize(2, 14.0f);
        Resources resources = getResources();
        int i13 = f.button_link_text_primary;
        textView.setTextColor(resources.getColor(i13));
        n.b(textView, getActivity());
        TextView textView2 = hVar.d().getTextView();
        textView2.setAllCaps(false);
        textView2.setText(getString(i12));
        textView2.setTextSize(2, 14.0f);
        textView2.setTextColor(getResources().getColor(i13));
        n.b(textView2, getActivity());
        hVar.i(new a());
        hVar.h(new b());
        return hVar;
    }
}

package com.tplink.hellotp.dialogfragment;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.gc.materialdesign.views.ButtonFlat;
import com.tplink.hellotp.ui.h;
import com.tplink.hellotp.util.n;
import u7.f;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class InfoDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f11007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f11008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnClickListener f11009c = null;

    public void Jc(View.OnClickListener onClickListener) {
        this.f11009c = onClickListener;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        this.f11007a = getArguments().getString("InfoDialogFragment.ARGS_TITLE");
        this.f11008b = getArguments().getString("InfoDialogFragment.ARGS_MESSAGE");
        h hVar = new h(getActivity(), this.f11007a, this.f11008b);
        hVar.show();
        TextView textViewF = hVar.f();
        textViewF.setTextSize(2, 20.0f);
        textViewF.setTextColor(getResources().getColor(f.black));
        n.b(textViewF, getActivity());
        TextView textViewE = hVar.e();
        textViewE.setTextSize(2, 16.0f);
        textViewE.setTextColor(getResources().getColor(f.grey_dialog_message));
        n.c(textViewE, getActivity());
        ButtonFlat buttonFlatC = hVar.c();
        TextView textView = buttonFlatC.getTextView();
        textView.setText(p.button_ok_uppercase);
        textView.setTextSize(2, 14.0f);
        textView.setTextColor(getResources().getColor(f.grey_positive_text));
        n.c(textView, getActivity());
        View.OnClickListener onClickListener = this.f11009c;
        if (onClickListener != null) {
            buttonFlatC.setOnClickListener(onClickListener);
        }
        return hVar;
    }
}

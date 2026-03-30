package com.tplink.hellotp.dialogfragment;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.gc.materialdesign.views.ButtonFlat;
import com.tplink.hellotp.ui.h;
import com.tplink.hellotp.util.n;
import u7.f;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SetupExitDialogFragment extends InfoDialogFragment {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f11162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f11163f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View.OnClickListener f11161d = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View.OnClickListener f11164g = null;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SetupExitDialogFragment.this.dismiss();
        }
    }

    @Override // com.tplink.hellotp.dialogfragment.InfoDialogFragment
    public void Jc(View.OnClickListener onClickListener) {
        this.f11164g = onClickListener;
    }

    @Override // com.tplink.hellotp.dialogfragment.InfoDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        this.f11162e = getArguments().getString("InfoDialogFragment.ARGS_TITLE");
        this.f11163f = getArguments().getString("InfoDialogFragment.ARGS_MESSAGE");
        h hVar = new h(getActivity(), this.f11162e, this.f11163f);
        hVar.b("Cancel");
        hVar.show();
        TextView textViewF = hVar.f();
        textViewF.setTextSize(2, 20.0f);
        textViewF.setTextColor(getResources().getColor(f.black));
        n.b(textViewF, getActivity());
        TextView textViewE = hVar.e();
        textViewE.setTextSize(2, 16.0f);
        textViewE.setTextColor(getResources().getColor(f.grey_dialog_message));
        n.c(textViewE, getActivity());
        ButtonFlat buttonFlatD = hVar.d();
        TextView textView = buttonFlatD.getTextView();
        textView.setText(getString(p.button_cancel_uppercase));
        textView.setTextSize(2, 14.0f);
        textView.setTextColor(getResources().getColor(f.muted_blue));
        n.b(textView, getActivity());
        buttonFlatD.setOnClickListener(new a());
        ButtonFlat buttonFlatC = hVar.c();
        TextView textView2 = buttonFlatC.getTextView();
        textView2.setText(getString(p.button_exit));
        textView2.setTextSize(2, 14.0f);
        textView2.setTextColor(getResources().getColor(f.grey_positive_text));
        n.b(textView2, getActivity());
        View.OnClickListener onClickListener = this.f11164g;
        if (onClickListener != null) {
            buttonFlatC.setOnClickListener(onClickListener);
        }
        return hVar;
    }
}

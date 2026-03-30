package com.tplink.hellotp.dialogfragment;

import android.app.Dialog;
import android.content.res.Resources;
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
public class RemoveDeviceDialog extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f11146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f11147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnClickListener f11148c = null;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RemoveDeviceDialog.this.dismiss();
        }
    }

    public void Jc(View.OnClickListener onClickListener) {
        this.f11148c = onClickListener;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        this.f11146a = getArguments().getString("RemoveDeviceDialog.ARGS_TITLE");
        this.f11147b = getArguments().getString("RemoveDeviceDialog.ARGS_MESSAGE");
        h hVar = new h(getActivity(), this.f11146a, this.f11147b);
        int i11 = p.button_cancel;
        hVar.b(getString(i11));
        hVar.show();
        TextView textViewF = hVar.f();
        textViewF.setTextSize(2, 20.0f);
        textViewF.setTextColor(getResources().getColor(f.dark_gray));
        n.b(textViewF, getActivity());
        TextView textViewE = hVar.e();
        textViewE.setTextSize(2, 16.0f);
        textViewE.setTextColor(getResources().getColor(f.brownish_grey));
        n.c(textViewE, getActivity());
        ButtonFlat buttonFlatC = hVar.c();
        TextView textView = buttonFlatC.getTextView();
        textView.setAllCaps(false);
        textView.setText(getString(p.button_yes));
        textView.setTextSize(2, 14.0f);
        Resources resources = getResources();
        int i12 = f.muted_blue;
        textView.setTextColor(resources.getColor(i12));
        n.b(textView, getActivity());
        TextView textView2 = hVar.d().getTextView();
        textView2.setAllCaps(false);
        textView2.setText(getString(i11));
        textView2.setTextSize(2, 14.0f);
        textView2.setTextColor(getResources().getColor(i12));
        n.b(textView2, getActivity());
        hVar.i(new a());
        View.OnClickListener onClickListener = this.f11148c;
        if (onClickListener != null) {
            buttonFlatC.setOnClickListener(onClickListener);
        }
        return hVar;
    }
}

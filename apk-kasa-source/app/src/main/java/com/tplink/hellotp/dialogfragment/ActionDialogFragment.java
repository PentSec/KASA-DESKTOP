package com.tplink.hellotp.dialogfragment;

import android.app.Dialog;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.gc.materialdesign.views.ButtonFlat;
import com.tplink.hellotp.ui.h;
import com.tplink.hellotp.util.n;
import com.tplink.hellotp.util.r;
import u7.f;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class ActionDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f10955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f10956c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View.OnClickListener f10954a = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10957d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10958e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View.OnClickListener f10959f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View.OnClickListener f10960g = null;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ActionDialogFragment.this.dismissAllowingStateLoss();
        }
    }

    public void Jc(int i11) {
        this.f10958e = i11;
    }

    public void Lc(View.OnClickListener onClickListener) {
        this.f10959f = onClickListener;
    }

    public void Pc(int i11) {
        this.f10957d = i11;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e11) {
            r.c(ActionDialogFragment.class.getSimpleName(), "dismiss ActionDialog failed", e11);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        this.f10955b = getArguments().getString("InfoDialogFragment.ARGS_TITLE");
        this.f10956c = getArguments().getString("InfoDialogFragment.ARGS_MESSAGE");
        h hVar = new h(getActivity(), this.f10955b, this.f10956c);
        hVar.b(getString(p.button_cancel).toUpperCase());
        hVar.show();
        TextView textViewF = hVar.f();
        textViewF.setTextSize(2, 20.0f);
        Resources resources = getResources();
        int i11 = f.black;
        textViewF.setTextColor(resources.getColor(i11));
        n.b(textViewF, getActivity());
        TextView textViewE = hVar.e();
        textViewE.setTextSize(2, 16.0f);
        textViewE.setTextColor(getResources().getColor(i11));
        n.c(textViewE, getActivity());
        ButtonFlat buttonFlatD = hVar.d();
        TextView textView = buttonFlatD.getTextView();
        textView.setTextSize(2, 15.0f);
        Resources resources2 = getResources();
        int i12 = f.muted_blue;
        textView.setTextColor(resources2.getColor(i12));
        n.c(textView, getActivity());
        hVar.i(new a());
        ButtonFlat buttonFlatC = hVar.c();
        TextView textView2 = buttonFlatC.getTextView();
        textView2.setText(p.button_ok_uppercase);
        textView2.setTextSize(2, 15.0f);
        textView2.setTextColor(getResources().getColor(i12));
        n.c(textView2, getActivity());
        int i13 = this.f10957d;
        if (i13 != -1) {
            textView2.setText(i13);
        }
        View.OnClickListener onClickListener = this.f10959f;
        if (onClickListener != null) {
            buttonFlatC.setOnClickListener(onClickListener);
        }
        int i14 = this.f10958e;
        if (i14 != -1) {
            textView.setText(i14);
        }
        View.OnClickListener onClickListener2 = this.f10960g;
        if (onClickListener2 != null) {
            buttonFlatD.setOnClickListener(onClickListener2);
        }
        return hVar;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        try {
            super.show(fragmentManager, str);
        } catch (Exception e11) {
            r.c(ActionDialogFragment.class.getSimpleName(), "Show ActionDialog failed", e11);
        }
    }
}

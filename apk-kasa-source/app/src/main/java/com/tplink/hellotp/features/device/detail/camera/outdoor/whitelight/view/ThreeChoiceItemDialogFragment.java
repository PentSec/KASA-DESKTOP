package com.tplink.hellotp.features.device.detail.camera.outdoor.whitelight.view;

import android.app.Dialog;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.dialogfragment.ActionDialogFragment;
import com.tplink.hellotp.util.n;
import com.tplink.hellotp.util.r;
import u7.f;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class ThreeChoiceItemDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f13196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f13197c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View.OnClickListener f13195a = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View.OnClickListener f13198d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View.OnClickListener f13199e = null;

    public void Jc(String str) {
        this.f13197c = str;
    }

    public void Lc(View.OnClickListener onClickListener) {
        this.f13199e = onClickListener;
    }

    public void Pc(String str) {
        this.f13196b = str;
    }

    public void Rc(View.OnClickListener onClickListener) {
        this.f13198d = onClickListener;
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
        ThreeChoiceItemDialog threeChoiceItemDialog = new ThreeChoiceItemDialog(getActivity(), getArguments().getString("InfoDialogFragment.ARGS_TITLE"), getArguments().getString("InfoDialogFragment.ARGS_MESSAGE"));
        threeChoiceItemDialog.show();
        TextView textViewF = threeChoiceItemDialog.f();
        textViewF.setTextSize(2, 20.0f);
        Resources resources = getResources();
        int i11 = f.black;
        textViewF.setTextColor(resources.getColor(i11));
        n.b(textViewF, getActivity());
        TextView textViewE = threeChoiceItemDialog.e();
        textViewE.setTextSize(2, 16.0f);
        textViewE.setTextColor(getResources().getColor(i11));
        n.c(textViewE, getActivity());
        TextView textViewB = threeChoiceItemDialog.b();
        textViewB.setTextSize(2, 15.0f);
        Resources resources2 = getResources();
        int i12 = f.muted_blue;
        textViewB.setTextColor(resources2.getColor(i12));
        n.c(textViewB, getActivity());
        TextView textViewD = threeChoiceItemDialog.d();
        textViewD.setText(p.button_ok);
        textViewD.setTextSize(2, 15.0f);
        textViewD.setTextColor(getResources().getColor(i12));
        n.c(textViewD, getActivity());
        TextView textViewC = threeChoiceItemDialog.c();
        textViewC.setText(p.button_reject);
        textViewC.setTextSize(2, 15.0f);
        textViewC.setTextColor(getResources().getColor(i12));
        n.c(textViewC, getActivity());
        threeChoiceItemDialog.g(getString(p.button_cancel));
        String str = this.f13196b;
        if (str != null) {
            threeChoiceItemDialog.l(str);
        }
        View.OnClickListener onClickListener = this.f13198d;
        if (onClickListener != null) {
            threeChoiceItemDialog.k(onClickListener);
        }
        String str2 = this.f13197c;
        if (str2 != null) {
            threeChoiceItemDialog.i(str2);
        }
        View.OnClickListener onClickListener2 = this.f13199e;
        if (onClickListener2 != null) {
            threeChoiceItemDialog.j(onClickListener2);
        }
        return threeChoiceItemDialog;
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

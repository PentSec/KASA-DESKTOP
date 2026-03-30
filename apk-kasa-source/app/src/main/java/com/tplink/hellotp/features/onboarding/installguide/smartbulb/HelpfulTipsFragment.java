package com.tplink.hellotp.features.onboarding.installguide.smartbulb;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class HelpfulTipsFragment extends DialogFragment {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f19058b = HelpfulTipsFragment.class.getSimpleName() + ".EXTRA_KEY_CONTENT_LAYOUT_RES";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View.OnClickListener f19059a = new a();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HelpfulTipsFragment.this.dismiss();
        }
    }

    private int Jc() {
        if (getArguments() == null) {
            return 0;
        }
        Bundle arguments = getArguments();
        String str = f19058b;
        if (arguments.containsKey(str)) {
            return getArguments().getInt(str);
        }
        return 0;
    }

    public static HelpfulTipsFragment Lc(int i11) {
        Bundle bundle = new Bundle();
        bundle.putInt(f19058b, i11);
        HelpfulTipsFragment helpfulTipsFragment = new HelpfulTipsFragment();
        helpfulTipsFragment.setArguments(bundle);
        return helpfulTipsFragment;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_common_page_template, viewGroup, false);
        int iJc = Jc();
        if (iJc > 0) {
            new xk.a(viewInflate).d(new b.C0802b().f0(getString(p.smart_bulb_install_guide_helpful_tips)).I(iJc).S(h.ic_close_cross).R(this.f19059a).E());
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.getWindow().setLayout(-1, -1);
        }
    }
}

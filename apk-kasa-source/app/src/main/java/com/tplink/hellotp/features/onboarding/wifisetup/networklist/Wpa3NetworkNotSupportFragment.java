package com.tplink.hellotp.features.onboarding.wifisetup.networklist;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import u7.j;
import u7.p;
import u7.q;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class Wpa3NetworkNotSupportFragment extends DialogFragment {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f19929b = "Wpa3NetworkNotSupportFragment";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View.OnClickListener f19930a = new View.OnClickListener() { // from class: bl.f
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f1323a.Lc(view);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Lc(View view) {
        dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, q.full_screen_dialog_theme);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_common_page_template, viewGroup, false);
        new xk.a(viewInflate).d(new b.C0802b().f0(getString(p.wpa3_not_support_title)).I(j.view_wpa3_network_not_support_content).R(this.f19930a).E());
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

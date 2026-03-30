package com.tplink.hellotp.features.onboarding.wifisetup.networklist;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import u7.j;
import u7.p;
import u7.q;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class UnsecuredNetworkFragment extends DialogFragment {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f19926b = "UnsecuredNetworkFragment";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View.OnClickListener f19927a = new a();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UnsecuredNetworkFragment.this.dismiss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, q.full_screen_dialog_theme);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_common_page_template, viewGroup, false);
        new xk.a(viewInflate).d(new b.C0802b().f0(getString(p.unsecured_network_title)).I(j.view_unsecured_network_content).R(this.f19927a).E());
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

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}

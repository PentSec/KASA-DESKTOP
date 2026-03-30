package com.tplink.hellotp.features.setup.installguide;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import u7.i;
import u7.j;
import u7.q;

/* JADX INFO: loaded from: classes3.dex */
public class InstallGuideWithExitDialogFragment extends DialogFragment {

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            InstallGuideWithExitDialogFragment.this.dismiss();
        }
    }

    public static InstallGuideWithExitDialogFragment Jc(Bundle bundle) {
        InstallGuideWithExitDialogFragment installGuideWithExitDialogFragment = new InstallGuideWithExitDialogFragment();
        installGuideWithExitDialogFragment.setArguments(bundle);
        return installGuideWithExitDialogFragment;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, q.full_screen_dialog_theme);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i11 = getArguments().getInt("TWSSafetyInfoDialogFragment.EXTRA_LAYOUT_ID");
        if (i11 <= 0) {
            i11 = j.view_tws_safety_info;
        }
        View viewInflate = layoutInflater.inflate(i11, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(i.view_exit);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new a());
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

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}

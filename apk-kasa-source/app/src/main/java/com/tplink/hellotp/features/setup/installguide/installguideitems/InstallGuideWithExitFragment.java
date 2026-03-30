package com.tplink.hellotp.features.setup.installguide.installguideitems;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import u7.q;

/* JADX INFO: loaded from: classes3.dex */
public class InstallGuideWithExitFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f20745a = "InstallGuideWithExitFragment.EXTRA_KEY_TITLE";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f20746b = "InstallGuideWithExitFragment.EXTRA_KEY_MESSAGE";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f20747c = "InstallGuideWithExitFragment.EXTRA_KEY_IMAGE";

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            InstallGuideWithExitFragment.this.dismiss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, q.full_screen_dialog_theme);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(u7.j.layout_install_guide_with_exit, viewGroup, false);
        viewInflate.findViewById(u7.i.view_exit).setOnClickListener(new a());
        TextView textView = (TextView) viewInflate.findViewById(u7.i.guide_title);
        TextView textView2 = (TextView) viewInflate.findViewById(u7.i.guide_text);
        ImageView imageView = (ImageView) viewInflate.findViewById(u7.i.guide_image);
        if (getArguments() != null) {
            if (getArguments().containsKey(f20745a)) {
                textView.setText(getArguments().getInt(f20745a));
            }
            if (getArguments().containsKey(f20746b)) {
                textView2.setText(getArguments().getInt(f20746b));
            }
            if (getArguments().containsKey(f20747c)) {
                imageView.setImageResource(getArguments().getInt(f20747c));
            }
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

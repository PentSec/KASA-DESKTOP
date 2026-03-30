package com.tplink.hellotp.features.devicesettings.camera.extensioncord;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import pn.d;
import qi.g;
import u7.j;
import u7.q;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class CommonModalFragment extends DialogFragment implements d, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private qi.d f16352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View.OnClickListener f16353b = new a();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CommonModalFragment.this.dismiss();
        }
    }

    private String Jc() {
        if (getArguments() == null || !getArguments().containsKey("PAGE_VIEW_MODEL")) {
            return null;
        }
        return getArguments().getString("PAGE_VIEW_MODEL");
    }

    public static CommonModalFragment Lc(String str) {
        Bundle bundle = new Bundle();
        CommonModalFragment commonModalFragment = new CommonModalFragment();
        bundle.putString("PAGE_VIEW_MODEL", str);
        commonModalFragment.setArguments(bundle);
        return commonModalFragment;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, q.full_screen_dialog_theme);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_common_page_with_svg_template, viewGroup, false);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.getWindow().setLayout(-1, -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        b bVarA = new lf.b(this.f16353b, getResources()).a(Jc());
        xk.a aVar = new xk.a(view);
        if (bVarA == null) {
            return;
        }
        aVar.d(bVarA);
    }

    @Override // qi.g
    public void q8(qi.d dVar) {
        this.f16352a = dVar;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}

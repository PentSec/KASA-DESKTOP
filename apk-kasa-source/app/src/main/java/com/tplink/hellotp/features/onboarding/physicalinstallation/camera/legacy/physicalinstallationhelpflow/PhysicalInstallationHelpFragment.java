package com.tplink.hellotp.features.onboarding.physicalinstallation.camera.legacy.physicalinstallationhelpflow;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.features.onboarding.physicalinstallation.camera.legacy.LegacyPhysicalInstallationActivity;
import com.tplinkra.common.utils.Utils;
import u7.j;
import u7.q;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class PhysicalInstallationHelpFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f19227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.tplink.hellotp.features.device.a f19228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private bk.a f19229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View.OnClickListener f19230d = new a();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PhysicalInstallationHelpFragment.this.dismiss();
        }
    }

    private void Jc() {
        if (getArguments() != null && getArguments().containsKey("EXTRA_FRAGMENT_TAG") && getArguments().containsKey("EXTRA_DEVICE_DISPLAY_CRITERIA")) {
            this.f19227a = getArguments().getString("EXTRA_FRAGMENT_TAG");
            this.f19228b = (com.tplink.hellotp.features.device.a) Utils.C(getArguments().getString("EXTRA_DEVICE_DISPLAY_CRITERIA"), com.tplink.hellotp.features.device.a.class);
        }
    }

    public static PhysicalInstallationHelpFragment Lc(String str, com.tplink.hellotp.features.device.a aVar) {
        Bundle bundle = new Bundle();
        PhysicalInstallationHelpFragment physicalInstallationHelpFragment = new PhysicalInstallationHelpFragment();
        bundle.putString("EXTRA_FRAGMENT_TAG", str);
        bundle.putString("EXTRA_DEVICE_DISPLAY_CRITERIA", Utils.A0(aVar));
        physicalInstallationHelpFragment.setArguments(bundle);
        return physicalInstallationHelpFragment;
    }

    private int Pc(String str) {
        return str.equals(LegacyPhysicalInstallationActivity.M) ? j.fragment_common_page_with_animation_template : j.fragment_common_page_template;
    }

    private b Rc(String str) {
        return this.f19229c.c(this.f19228b, str);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, q.full_screen_dialog_theme);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Jc();
        this.f19229c = new bk.a(getResources(), this.f19230d);
        return layoutInflater.inflate(Pc(this.f19227a), viewGroup, false);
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
        xk.a aVar = new xk.a(view);
        b bVarRc = Rc(this.f19227a);
        if (bVarRc == null) {
            return;
        }
        aVar.d(bVarRc);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}

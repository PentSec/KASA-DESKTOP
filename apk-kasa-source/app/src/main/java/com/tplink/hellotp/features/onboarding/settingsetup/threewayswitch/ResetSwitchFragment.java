package com.tplink.hellotp.features.onboarding.settingsetup.threewayswitch;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.dialogfragment.TPDialogFragment;
import u7.h;
import u7.j;
import u7.p;
import u7.q;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class ResetSwitchFragment extends TPDialogFragment {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f19508e = "ResetSwitchFragment";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private xk.a f19509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.settingsetup.a f19510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnClickListener f19511c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View.OnClickListener f19512d = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ResetSwitchFragment.this.f19510b != null) {
                ResetSwitchFragment.this.f19510b.a(null);
            }
            ResetSwitchFragment.this.dismiss();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ResetSwitchFragment.this.dismiss();
        }
    }

    public static ResetSwitchFragment Tc() {
        Bundle bundle = new Bundle();
        ResetSwitchFragment resetSwitchFragment = new ResetSwitchFragment();
        resetSwitchFragment.setArguments(bundle);
        return resetSwitchFragment;
    }

    public void Uc(com.tplink.hellotp.features.onboarding.settingsetup.a aVar) {
        this.f19510b = aVar;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, q.full_screen_dialog_theme);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_common_page_with_animation_template, viewGroup, false);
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
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f19509a = new xk.a(view);
        this.f19509a.d(new b.C0802b().f0(getString(p.smart_switch_qig_reset_smart_switch_title)).c0(getString(p.smart_switch_qig_reset_smart_switch_msg)).V(getString(p.button_next)).T(this.f19511c).S(h.ic_arrow_back).R(this.f19512d).F("lottie/installguide/smartswitch/reset_smart_switch.json").E());
    }
}

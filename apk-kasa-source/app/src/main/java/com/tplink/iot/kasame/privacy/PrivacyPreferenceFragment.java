package com.tplink.iot.kasame.privacy;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.tplink.hellotp.ui.SwitchWithProgressView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.view.about.AboutWebActivity;
import com.tplink.kasa_android.R;
import ct.a;
import ct.b;
import gh.b;
import l00.c;
import pn.d;

/* JADX INFO: loaded from: classes4.dex */
public class PrivacyPreferenceFragment extends AbstractMvpFragment<b, a> implements b, d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f46121o = PrivacyPreferenceFragment.class.getSimpleName() + "_TAG_PROGRESS_DIALOG";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SwitchWithProgressView f46122i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private SwitchWithProgressView f46123k;

    /* JADX INFO: Access modifiers changed from: private */
    public void Ed() {
        Intent intent = new Intent(getActivity(), (Class<?>) AboutWebActivity.class);
        intent.putExtra("toolbar_title", getString(R.string.check_experience_improvement_sub_str));
        intent.putExtra("url", tm.a.d());
        startActivity(intent);
        getActivity().overridePendingTransition(R.anim.translate_between_interface_right_in, R.anim.translate_between_interface_left_out);
    }

    private void M0(boolean z11) {
        if (this.f21519c) {
            if (z11) {
                ln.b.d((AppCompatActivity) getActivity(), f46121o, true);
            } else {
                ln.b.g((AppCompatActivity) getActivity(), f46121o);
            }
        }
    }

    @Override // ct.b
    public void D1() {
        Toast.makeText(getActivity(), R.string.error_try_again_later, 0).show();
        M0(false);
        getActivity().finish();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Dd, reason: merged with bridge method [inline-methods] */
    public a i1() {
        return new ct.d(zd0.a.s(getActivity()), rh.b.f(getActivity()));
    }

    @Override // ct.b
    public void E9(boolean z11, boolean z12) {
        this.f46122i.setEnableState(z11, true);
        this.f46123k.setEnableState(z12, true);
    }

    @Override // ct.b
    public void G1() {
        M0(false);
        com.tplink.hellotp.tpanalytics.a.d(this.f21517a, this.f46122i.isEnabled());
        if (this.f46123k.isEnabled()) {
            g8.a.b(getActivity());
        }
        getActivity().finish();
    }

    @Override // pn.d
    public boolean onBackPressed() {
        M0(true);
        getPresenter().O7(this.f46122i.isEnabled(), this.f46123k.isEnabled());
        c.c(this.f46123k.isEnabled());
        c.h(this.f46122i.isEnabled());
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        if (getActivity() != null && ((AppCompatActivity) getActivity()).getSupportActionBar() != null) {
            ((AppCompatActivity) getActivity()).getSupportActionBar().hide();
        }
        return layoutInflater.inflate(R.layout.fragment_app_setting_privacy, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(R.id.switch_analytics);
        new gh.a(viewFindViewById).a(new b.C0502b().o(getString(R.string.join_user_experience_switch)).n());
        View viewFindViewById2 = view.findViewById(R.id.switch_bug_reporting);
        new gh.a(viewFindViewById2).a(new b.C0502b().o(getString(R.string.cloud_onboarding_bug_reports_title)).n());
        w0.j((TextView) view.findViewById(R.id.analytics_desc), getString(R.string.join_user_experience_description, getString(R.string.join_user_experience_description_sub_str)), getString(R.string.join_user_experience_description_sub_str), getResources().getColor(R.color.common_iot_main_blue), new w0.i() { // from class: ct.c
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f74033a.Ed();
            }
        });
        this.f46122i = (SwitchWithProgressView) viewFindViewById.findViewById(R.id.switch_with_progress_view);
        this.f46123k = (SwitchWithProgressView) viewFindViewById2.findViewById(R.id.switch_with_progress_view);
        getPresenter().q4();
    }
}

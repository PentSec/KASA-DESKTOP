package com.tplink.hellotp.features.appsettings.emailpreference;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.tplink.hellotp.ui.SwitchWithProgressView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.libcloud.repository.TCAccountRepository;
import gh.b;
import java.util.HashMap;
import pn.d;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class EmailPreferenceFragment extends AbstractMvpFragment<com.tplink.hellotp.features.appsettings.emailpreference.b, com.tplink.hellotp.features.appsettings.emailpreference.a> implements com.tplink.hellotp.features.appsettings.emailpreference.b, d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f12173o = EmailPreferenceFragment.class.getSimpleName() + "_TAG_PROGRESS_DIALOG";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SwitchWithProgressView f12174i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TCAccountRepository f12175k = (TCAccountRepository) s7.b.a(u10.a.g(), TCAccountRepository.class);

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (EmailPreferenceFragment.this.getActivity() instanceof w7.a) {
                ((w7.a) EmailPreferenceFragment.this.getActivity()).y4("");
            }
        }
    }

    class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f12177a;

        b(String str) {
            this.f12177a = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (EmailPreferenceFragment.this.getActivity() instanceof w7.a) {
                ((w7.a) EmailPreferenceFragment.this.getActivity()).y4(this.f12177a);
            }
        }
    }

    private void M0(boolean z11) {
        if (this.f21519c) {
            if (z11) {
                ln.b.d((AppCompatActivity) getActivity(), f12173o, true);
            } else {
                ln.b.g((AppCompatActivity) getActivity(), f12173o);
            }
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Cd, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.appsettings.emailpreference.a i1() {
        return new c(zd0.a.s(getActivity()), rh.b.f(getActivity()));
    }

    @Override // com.tplink.hellotp.features.appsettings.emailpreference.b
    public void D1() {
        Toast.makeText(getActivity(), p.error_try_again_later, 0).show();
        M0(false);
        getActivity().finish();
    }

    @Override // com.tplink.hellotp.features.appsettings.emailpreference.b
    public void G1() {
        M0(false);
        getActivity().finish();
    }

    @Override // com.tplink.hellotp.features.appsettings.emailpreference.b
    public void R2(String str) {
        if (getView() == null) {
            return;
        }
        new gh.a(getView().findViewById(i.preferred_language)).a(new b.C0502b().o(getString(p.email_preferences_setting__preferred_language_title)).v(new pa.d(new pa.b(pa.c.c(getActivity()))).b(str)).p(new b(str)).n());
    }

    @Override // pn.d
    public boolean onBackPressed() {
        M0(true);
        getPresenter().v7(this.f12174i.isEnabled());
        l00.c.g(this.f12174i.isEnabled());
        HashMap map = new HashMap();
        map.put("GlobalMarketing", Boolean.valueOf(this.f12174i.isEnabled()));
        this.f12175k.t1(zd0.b.d(), "NBU", map).G(jf0.a.c()).u(bf0.a.a()).C();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        if (getActivity() != null && ((AppCompatActivity) getActivity()).getSupportActionBar() != null) {
            ((AppCompatActivity) getActivity()).getSupportActionBar().hide();
        }
        return layoutInflater.inflate(j.fragment_app_setting_email_preference, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(i.switch_marketing);
        new gh.a(viewFindViewById).a(new b.C0502b().o(getString(p.email_preferences_setting_marketing_communications_title)).n());
        this.f12174i = (SwitchWithProgressView) viewFindViewById.findViewById(i.switch_with_progress_view);
        getPresenter().U2();
        new gh.a(view.findViewById(i.preferred_language)).a(new b.C0502b().o(getString(p.email_preferences_setting__preferred_language_title)).p(new a()).n());
        getPresenter().e0();
    }

    @Override // com.tplink.hellotp.features.appsettings.emailpreference.b
    public void r2(boolean z11) {
        this.f12174i.setEnableState(z11, true);
    }
}

package com.tplink.hellotp.features.accountmanagement.electiveconsent;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.cloud.bean.account.result.TopicSubscriptionResult;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.ui.CheckableContainerLayout;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.util.a0;
import com.tplink.hellotp.util.r;
import com.tplink.libcloud.repository.TCAccountRepository;
import com.tplinkra.legalese.model.UserConsent;
import df0.g;
import f00.EventValuePair;
import gh.b;
import java.util.HashMap;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class ElectiveConsentsFragment extends AbstractMvpFragment<f9.c, f9.b> implements f9.c {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final String f11460v = "ElectiveConsentsFragment";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CheckableContainerLayout f11461i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CheckableContainerLayout f11462k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ButtonWithProgress f11463o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f11464p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View.OnClickListener f11465q = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View.OnClickListener f11466r = new b();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View.OnClickListener f11467s = new c();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ElectiveConsentsFragment.this.f11461i.toggle();
            f00.c.l("account_opt", "privacy_policy_edit", new EventValuePair("app_analytics", Boolean.valueOf(ElectiveConsentsFragment.this.f11461i.isChecked())));
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ElectiveConsentsFragment.this.f11462k.toggle();
            f00.c.l("account_opt", "privacy_policy_edit", new EventValuePair("crash_reporting", Boolean.valueOf(ElectiveConsentsFragment.this.f11462k.isChecked())));
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ElectiveConsentsFragment.this.Od();
        }
    }

    class d implements g<Throwable> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            ElectiveConsentsFragment.this.fe(false);
        }
    }

    class e implements g<TopicSubscriptionResult> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(TopicSubscriptionResult topicSubscriptionResult) {
            if (topicSubscriptionResult == null || topicSubscriptionResult.getTopicSubscription() == null) {
                return;
            }
            Boolean bool = topicSubscriptionResult.getTopicSubscription().get("GlobalMarketing");
            if (bool != null) {
                ElectiveConsentsFragment.this.fe(bool.booleanValue());
            } else {
                ElectiveConsentsFragment.this.fe(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public void Od() {
        ((TCAccountRepository) s7.b.a(u10.a.g(), TCAccountRepository.class)).u0(zd0.b.d(), "NBU").R0(jf0.a.c()).o0(bf0.a.a()).G(new e()).E(new d()).L0();
    }

    private void Sd() {
        gh.a aVar = new gh.a(this.f11461i);
        b.C0502b c0502bO = new b.C0502b().o(getString(p.cloud_onboarding_anonymous_analytics_title));
        int i11 = i.checkable;
        b.C0502b c0502bR = c0502bO.r(i11);
        int i12 = h.selector_check_box_teal;
        aVar.a(c0502bR.q(i12).p(this.f11465q).n());
        new gh.a(this.f11462k).a(new b.C0502b().o(getString(p.cloud_onboarding_bug_reports_title)).r(i11).q(i12).p(this.f11466r).n());
        this.f11461i.setChecked(true);
        this.f11462k.setChecked(true);
        this.f11463o.setOnClickListener(this.f11467s);
        if (Wd()) {
            de();
        }
    }

    private boolean Wd() {
        if (getArguments() != null && getArguments().containsKey("EXTRA_IS_RETURNING_USER_FLOW")) {
            return getArguments().getBoolean("EXTRA_IS_RETURNING_USER_FLOW", false);
        }
        return false;
    }

    public static ElectiveConsentsFragment ce(boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("EXTRA_IS_RETURNING_USER_FLOW", z11);
        ElectiveConsentsFragment electiveConsentsFragment = new ElectiveConsentsFragment();
        electiveConsentsFragment.setArguments(bundle);
        return electiveConsentsFragment;
    }

    private void de() {
        ViewGroup.LayoutParams layoutParams = this.f11464p.getLayoutParams();
        layoutParams.height = (int) a0.a(16.0f, this.f11464p.getContext());
        this.f11464p.setLayoutParams(layoutParams);
        this.f11464p.setVisibility(4);
        this.f11463o.setButtonText(getString(p.button_done));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fe(boolean z11) {
        HashMap map = new HashMap();
        zd0.a aVarT = zd0.a.t(this.f21517a);
        map.put(ElectiveConsentType.MARKETING_COMMUNICATIONS, Boolean.valueOf(z11));
        map.put(ElectiveConsentType.ANONYMOUS_ANALYTICS, Boolean.valueOf(this.f11461i.isChecked()));
        map.put(ElectiveConsentType.BUG_REPORTS, Boolean.valueOf(this.f11462k.isChecked()));
        getPresenter().x5(UserConsent.builder().consentEntry(f9.a.a(map, aVarT)).build());
        r.a(f11460v, "Non Legal consents Saved");
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ld, reason: merged with bridge method [inline-methods] */
    public f9.b i1() {
        return new f9.d(zd0.a.s(getActivity()), rh.b.f(getActivity()));
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_elective_consents, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f11461i = (CheckableContainerLayout) view.findViewById(i.check_box_analytics);
        this.f11462k = (CheckableContainerLayout) view.findViewById(i.check_box_bug_reporting);
        this.f11463o = (ButtonWithProgress) view.findViewById(i.get_started_button);
        this.f11464p = (TextView) view.findViewById(i.body_text_view);
        Sd();
    }

    @Override // f9.c
    public void u0() {
        x7.i iVar = this.f21517a;
        com.tplink.hellotp.tpanalytics.a.d(iVar, com.tplink.hellotp.tpanalytics.a.b(iVar));
        if (this.f11462k.isChecked()) {
            g8.a.b(x7.i.e());
        }
        if (getActivity() == null) {
            return;
        }
        getActivity().finish();
        w00.a.i(getActivity());
    }
}

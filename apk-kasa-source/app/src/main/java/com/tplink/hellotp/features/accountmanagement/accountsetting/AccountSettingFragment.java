package com.tplink.hellotp.features.accountmanagement.accountsetting;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.hellotp.util.SpeedyLinearLayoutManager;
import en.a;
import in.myinnos.alphabetsindexfastscrollrecycler.IndexFastScrollRecyclerView;
import java.util.ArrayList;
import java.util.List;
import pn.d;
import u7.f;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class AccountSettingFragment extends AbstractMvpFragment<e9.b, e9.a> implements e9.b, d, a.d {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f11437w = "AccountSettingFragment";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f11438x = AccountSettingFragment.class.getSimpleName() + ".KEY_IS_CLOUD_ONBOARDING";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private IndexFastScrollRecyclerView f11439i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AccountSettingAdapter f11440k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ButtonWithProgress f11441o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f11442p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private c f11443q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private SpeedyLinearLayoutManager f11444r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    TitleBarView f11445s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View.OnClickListener f11446v = new b();

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f11447a;

        a(int i11) {
            this.f11447a = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            AccountSettingFragment.this.f11444r.smoothScrollToPosition(AccountSettingFragment.this.f11439i, new RecyclerView.State(), this.f11447a);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AccountSettingCountry accountSettingCountryM = AccountSettingFragment.this.f11440k.m();
            if (!AccountSettingFragment.this.f11442p) {
                AccountSettingFragment.this.f11441o.c(true);
            }
            AccountSettingFragment.this.getPresenter().V1(accountSettingCountryM, AccountSettingFragment.this.f11442p);
        }
    }

    public interface c {
        void U7();

        void tf(AccountSettingCountry accountSettingCountry);

        void u5();
    }

    private void Sd() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f11438x;
            if (arguments.containsKey(str)) {
                this.f11442p = getArguments().getBoolean(str);
            }
        }
    }

    private void Wd() {
        getPresenter().F3(getContext());
    }

    public static AccountSettingFragment ce(boolean z11) {
        AccountSettingFragment accountSettingFragment = new AccountSettingFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean(f11438x, z11);
        accountSettingFragment.setArguments(bundle);
        return accountSettingFragment;
    }

    private void de() {
        if (this.f11442p) {
            this.f11441o.setVisibility(8);
        }
    }

    @Override // e9.b
    public void Ef(List<AccountSettingCountry> list, int i11) {
        this.f11440k.q(list);
        this.f11440k.notifyDataSetChanged();
        this.f11440k.p(i11);
        new Handler().postDelayed(new a(i11), 100L);
    }

    @Override // e9.b
    public void Jd() {
        this.f11441o.c(false);
        this.f11443q.u5();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Od, reason: merged with bridge method [inline-methods] */
    public e9.a i1() {
        Sd();
        return new e9.d(getContext(), td0.c.o(zd0.a.t(this.f21517a)), this.f11442p);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment
    public String Vc() {
        return getString(p.account_setting_title);
    }

    @Override // en.a.d
    public void W9(RecyclerView recyclerView, int i11, View view) {
        this.f11440k.p(i11);
        if (!this.f11442p || getActivity() == null) {
            return;
        }
        getActivity().onBackPressed();
    }

    @Override // e9.b
    public void Wa() {
        this.f11441o.c(false);
        this.f11443q.U7();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof c)) {
            throw new IllegalArgumentException("fragment must implement CredentialsListener");
        }
        this.f11443q = (c) activity;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        AccountSettingCountry accountSettingCountryM = this.f11440k.m();
        if (accountSettingCountryM == null) {
            return false;
        }
        this.f11443q.tf(accountSettingCountryM);
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_account_setting, viewGroup, false);
    }

    @Override // e9.b
    public void onFinish() {
        this.f11441o.c(false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ButtonWithProgress buttonWithProgress = (ButtonWithProgress) view.findViewById(i.button_save);
        this.f11441o = buttonWithProgress;
        buttonWithProgress.setOnClickListener(this.f11446v);
        this.f11441o.setButtonText(getString(p.button_next_uppercase));
        this.f11445s = (TitleBarView) view.findViewById(i.toolbar);
        this.f11439i = (IndexFastScrollRecyclerView) view.findViewById(i.recycler_view);
        SpeedyLinearLayoutManager speedyLinearLayoutManager = new SpeedyLinearLayoutManager(getContext(), 1, false);
        this.f11444r = speedyLinearLayoutManager;
        this.f11439i.setLayoutManager(speedyLinearLayoutManager);
        AccountSettingAdapter accountSettingAdapter = new AccountSettingAdapter(new ArrayList());
        this.f11440k = accountSettingAdapter;
        this.f11439i.setAdapter(accountSettingAdapter);
        this.f11439i.addItemDecoration(new DividerItemDecoration(getActivity(), 1, h.list_divider_with_margin_20));
        en.a.f(this.f11439i).g(this);
        this.f11439i.setIndexBarColor(f.index_bar_color);
        this.f11439i.setIndexBarTextColor(f.index_bar_text);
        this.f11439i.setIndexBarCornerRadius(10);
        de();
        Wd();
    }
}

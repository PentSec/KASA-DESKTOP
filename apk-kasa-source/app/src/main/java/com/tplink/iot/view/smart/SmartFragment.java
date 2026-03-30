package com.tplink.iot.view.smart;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tplink.iot.Utils.o;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.iot.kasasmart.view.template.KasaSmartTemplateFragment;
import com.tplink.iot.view.main.MainActivity;
import com.tplink.iot.view.smart.actionsetup.SmartActionDetailActivity;
import com.tplink.iot.view.smart.automation.SmartAutomationFragment;
import com.tplink.iot.view.smart.myactions.ActionHistoryActivity;
import com.tplink.iot.view.smart.myactions.ShortcutResortActivity;
import com.tplink.iot.view.smart.shortcut.SmartShortcutFragment;
import com.tplink.iot.view.smart.template.SmartTemplateFragment;
import com.tplink.iot.view.smart.utils.h;
import com.tplink.iot.view.smart.widget.SmartViewPager;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.viewmodel.KasaDataMigrationViewModel;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository;
import e70.e;
import java.util.ArrayList;
import pf0.j;
import r10.d;
import s7.b;
import uo.w;
import yf0.l;

/* JADX INFO: loaded from: classes5.dex */
public class SmartFragment extends BaseFragment implements ViewPager.OnPageChangeListener, View.OnClickListener, zx.a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f56955v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f56956w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f56957x;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f56958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f56959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f56960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SmartViewPager f56961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TabLayout f56962g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PopupWindow f56963i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f56964k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Group f56965o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private KasaDataMigrationViewModel f56967q;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f56966p = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ArrayList<BaseFragment> f56968r = new ArrayList<>();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ArrayList<String> f56969s = new ArrayList<>();

    private class a extends FragmentPagerAdapter {
        a(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return 3;
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public Fragment getItem(int i11) {
            return (Fragment) SmartFragment.this.f56968r.get(i11);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @Nullable
        public CharSequence getPageTitle(int i11) {
            return (CharSequence) SmartFragment.this.f56969s.get(i11);
        }
    }

    static {
        if (m.i()) {
            f56956w = 0;
            f56957x = 1;
            f56955v = 2;
        } else {
            f56955v = 0;
            f56956w = 1;
            f56957x = 2;
        }
    }

    private boolean Ad() {
        return !o.b(((SmartRepository) b.a(u10.a.g(), SmartRepository.class)).l0().getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Cd(Boolean bool) {
        if (bool.booleanValue()) {
            f0.L(getActivity(), getString(R.string.common_waiting));
        } else {
            f0.l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dd(Boolean bool) {
        if (bool.booleanValue()) {
            for (BaseFragment baseFragment : this.f56968r) {
                if (baseFragment instanceof SmartShortcutFragment) {
                    ((SmartShortcutFragment) baseFragment).ne();
                } else if (baseFragment instanceof SmartAutomationFragment) {
                    ((SmartAutomationFragment) baseFragment).de();
                }
            }
        }
    }

    private boolean De() {
        if (!((ActionSetupViewModel) ViewModelProviders.of(this).get(ActionSetupViewModel.class)).M1()) {
            return false;
        }
        h.D(getActivity());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ j Ed(ViewGroup.LayoutParams layoutParams) {
        layoutParams.height = wb0.a.a(requireContext(), 36.0f);
        return j.f86523a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ j Gd(ViewGroup.LayoutParams layoutParams) {
        layoutParams.height = wb0.a.a(requireContext(), 56.0f);
        return j.f86523a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ld(View view) {
        P2(true);
        ce();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Od(View view) {
        P2(false);
        Wd();
    }

    private void Sd() {
        zo.a.d();
    }

    private void Wd() {
        zo.a.c();
    }

    private void ce() {
        zo.a.b();
    }

    private void de() {
        zo.a.n();
    }

    private void fe(int i11) {
        if (i11 == f56956w) {
            zo.a.s();
        } else if (i11 == f56957x) {
            zo.a.v();
        } else if (i11 == f56955v) {
            zo.a.h();
        }
    }

    private void initView() {
        View viewFindViewById = this.f56958c.findViewById(R.id.smart_resort_shortcut);
        this.f56959d = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        View viewFindViewById2 = this.f56958c.findViewById(R.id.smart_add_action);
        this.f56960e = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this);
        this.f56961f = (SmartViewPager) this.f56958c.findViewById(R.id.smart_content);
        if (m.i()) {
            this.f56968r.add(ud());
            this.f56968r.add(td());
            this.f56968r.add(sd());
            this.f56969s.add(getString(R.string.text_scenes));
            this.f56969s.add(getString(R.string.smart_action_title_text_plural));
            this.f56969s.add(getString(R.string.smart_template_tab_title));
        } else {
            this.f56968r.add(yd());
            this.f56968r.add(ud());
            this.f56968r.add(td());
            this.f56969s.add(getString(R.string.routine_action_tag));
            this.f56969s.add(getString(R.string.shortcuts_tag));
            this.f56969s.add(getString(R.string.smart_automation));
        }
        this.f56961f.setAdapter(new a(getChildFragmentManager()));
        this.f56961f.addOnPageChangeListener(this);
        View viewFindViewById3 = this.f56958c.findViewById(R.id.layout_tab);
        TabLayout tabLayout = (TabLayout) this.f56958c.findViewById(R.id.smart_tab);
        this.f56962g = tabLayout;
        tabLayout.setupWithViewPager(this.f56961f);
        ne();
        if (m.i()) {
            ViewKt.updateLayoutParams(viewFindViewById3, new l() { // from class: vx.a
                @Override // yf0.l
                public final Object invoke(Object obj) {
                    return this.f91836a.Ed((ViewGroup.LayoutParams) obj);
                }
            });
            this.f56962g.setTabIndicatorFullWidth(false);
            this.f56962g.setTabMode(2);
        } else {
            ViewKt.updateLayoutParams(viewFindViewById3, new l() { // from class: vx.b
                @Override // yf0.l
                public final Object invoke(Object obj) {
                    return this.f91837a.Gd((ViewGroup.LayoutParams) obj);
                }
            });
            this.f56962g.setTabIndicatorFullWidth(true);
            this.f56962g.setTabMode(1);
        }
        this.f56964k = this.f56958c.findViewById(R.id.view_cover_tab_view);
        this.f56965o = (Group) this.f56958c.findViewById(R.id.group_edit_shortcut_mode);
        this.f56958c.findViewById(R.id.iv_close_edit_shortcut).setOnClickListener(this);
        this.f56958c.findViewById(R.id.tv_edit_shortcut_done).setOnClickListener(this);
        int iX0 = f56955v;
        if (Ad()) {
            iX0 = d.H0().x0();
        }
        this.f56961f.setCurrentItem(iX0);
    }

    private String je(int i11, long j11) {
        return "android:switcher:" + i11 + SSLClient.COLON + j11;
    }

    private void kd() {
        SmartViewPager smartViewPager = this.f56961f;
        if (smartViewPager != null) {
            BaseFragment baseFragment = this.f56968r.get(smartViewPager.getCurrentItem());
            if (baseFragment instanceof SmartShortcutFragment) {
                ((SmartShortcutFragment) baseFragment).S6(false);
            }
        }
    }

    public static Intent le(int i11) {
        Intent intent = new Intent();
        intent.putExtra("ExtraFragmentPageType", i11);
        return intent;
    }

    private boolean me() {
        SmartViewPager smartViewPager = this.f56961f;
        if (smartViewPager != null) {
            BaseFragment baseFragment = this.f56968r.get(smartViewPager.getCurrentItem());
            int currentItem = this.f56961f.getCurrentItem();
            if (currentItem == f56956w) {
                ((SmartShortcutFragment) baseFragment).ne();
                return true;
            }
            if (currentItem == f56957x) {
                ((SmartAutomationFragment) baseFragment).de();
                return true;
            }
        }
        return false;
    }

    private void ne() {
        if (m.i()) {
            this.f56962g.setTabTextColors(ContextCompat.getColor(requireContext(), R.color.kasa_home_tab_normal_color), ContextCompat.getColor(requireContext(), R.color.color_252525));
        } else {
            this.f56962g.setTabTextColors(ContextCompat.getColor(requireContext(), R.color.common_iot_light_black), ContextCompat.getColor(requireContext(), R.color.common_iot_main_blue));
        }
    }

    private void pd() {
        PopupWindow popupWindow = this.f56963i;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f56963i.dismiss();
    }

    private void pe(View view) {
        PopupWindow popupWindow = this.f56963i;
        if ((popupWindow == null || !popupWindow.isShowing()) && !De()) {
            View viewInflate = LayoutInflater.from(requireContext()).inflate(R.layout.layout_smart_action_add_popup, (ViewGroup) null);
            PopupWindow popupWindow2 = new PopupWindow(viewInflate, wb0.a.a(requireContext(), 190.0f), wb0.a.a(requireContext(), 110.0f), true);
            this.f56963i = popupWindow2;
            popupWindow2.setContentView(viewInflate);
            this.f56963i.setElevation(wb0.a.a(requireContext(), 4.0f));
            this.f56963i.setOutsideTouchable(true);
            this.f56963i.setAnimationStyle(R.style.popupAnim);
            if (m.i()) {
                ((TextView) viewInflate.findViewById(R.id.tv_shortcut_in_popup)).setText(R.string.text_scenes);
                ((ImageView) viewInflate.findViewById(R.id.iv_shortcut_in_popup)).setImageResource(R.drawable.ic_kasa_shortcut_one_click);
                ((TextView) viewInflate.findViewById(R.id.textView6)).setText(R.string.smart_action_title_text_plural);
                ((ImageView) viewInflate.findViewById(R.id.iv_automation_in_popup)).setImageResource(R.drawable.ic_kasa_shortcut_auto);
            }
            viewInflate.findViewById(R.id.btn_add_shortcut).setOnClickListener(new View.OnClickListener() { // from class: vx.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f91840a.Ld(view2);
                }
            });
            viewInflate.findViewById(R.id.btn_add_automation).setOnClickListener(new View.OnClickListener() { // from class: vx.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f91841a.Od(view2);
                }
            });
            this.f56963i.showAsDropDown(view, wb0.a.a(requireContext(), -8.0f), wb0.a.a(requireContext(), 6.0f), GravityCompat.END);
        }
    }

    public static int qd(@Nullable Intent intent) {
        if (intent == null) {
            return 100;
        }
        return intent.getIntExtra("ExtraFragmentPageType", 100);
    }

    private void rd() {
        if (m.i()) {
            this.f56967q.E().observe(getViewLifecycleOwner(), new Observer() { // from class: vx.c
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f91838a.Cd((Boolean) obj);
                }
            });
            this.f56967q.G().observe(getViewLifecycleOwner(), new Observer() { // from class: vx.d
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f91839a.Dd((Boolean) obj);
                }
            });
        }
    }

    private void re() {
        this.f56961f.setCurrentItem(f56957x);
    }

    private BaseFragment sd() {
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(je(this.f56961f.getId(), f56955v));
        KasaSmartTemplateFragment kasaSmartTemplateFragment = fragmentFindFragmentByTag instanceof KasaSmartTemplateFragment ? (KasaSmartTemplateFragment) fragmentFindFragmentByTag : null;
        return kasaSmartTemplateFragment == null ? new KasaSmartTemplateFragment() : kasaSmartTemplateFragment;
    }

    private BaseFragment td() {
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(je(this.f56961f.getId(), f56957x));
        SmartAutomationFragment smartAutomationFragment = fragmentFindFragmentByTag instanceof SmartAutomationFragment ? (SmartAutomationFragment) fragmentFindFragmentByTag : null;
        return smartAutomationFragment == null ? SmartAutomationFragment.ce() : smartAutomationFragment;
    }

    private BaseFragment ud() {
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(je(this.f56961f.getId(), f56956w));
        SmartShortcutFragment smartShortcutFragment = fragmentFindFragmentByTag instanceof SmartShortcutFragment ? (SmartShortcutFragment) fragmentFindFragmentByTag : null;
        return smartShortcutFragment == null ? SmartShortcutFragment.me(2) : smartShortcutFragment;
    }

    private void xe() {
        this.f56961f.setCurrentItem(f56956w);
    }

    private BaseFragment yd() {
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(je(this.f56961f.getId(), f56955v));
        SmartTemplateFragment smartTemplateFragment = fragmentFindFragmentByTag instanceof SmartTemplateFragment ? (SmartTemplateFragment) fragmentFindFragmentByTag : null;
        return smartTemplateFragment == null ? new SmartTemplateFragment() : smartTemplateFragment;
    }

    @Override // zx.a
    public void M2() {
        d.H0().k("new_smart_info", null);
        ActionHistoryActivity.lh(getContext());
    }

    @Override // zx.a
    public void P2(boolean z11) {
        w.c();
        if (De()) {
            return;
        }
        d.H0().k("new_smart_info", null);
        if (z11) {
            startActivityForResult(SmartActionDetailActivity.INSTANCE.e(getContext(), -1, 1, false), 123);
        } else {
            startActivityForResult(SmartActionDetailActivity.INSTANCE.e(getContext(), -1, 2, false), 123);
        }
    }

    @Override // zx.a
    public void P4(boolean z11) {
        this.f56966p = z11;
        View view = this.f56959d;
        int i11 = 8;
        if (z11 && this.f56961f.getCurrentItem() == f56956w && this.f56965o.getVisibility() == 8) {
            i11 = 0;
        }
        view.setVisibility(i11);
    }

    @Override // zx.a
    public void S6(boolean z11) {
        this.f56961f.setScrollable(!z11);
        if (getActivity() instanceof MainActivity) {
            ((MainActivity) getActivity()).bi(!z11);
        }
        if (z11) {
            this.f56964k.setVisibility(0);
            this.f56962g.setSelectedTabIndicatorColor(ContextCompat.getColor(requireContext(), R.color.divider_gray));
            this.f56962g.setTabTextColors(ContextCompat.getColor(requireContext(), R.color.divider_gray), ContextCompat.getColor(requireContext(), R.color.divider_gray));
            this.f56965o.setVisibility(0);
            this.f56960e.setVisibility(8);
            this.f56959d.setVisibility(8);
            return;
        }
        this.f56964k.setVisibility(8);
        this.f56962g.setSelectedTabIndicatorColor(ContextCompat.getColor(requireContext(), R.color.common_iot_main_blue));
        ne();
        this.f56965o.setVisibility(8);
        this.f56960e.setVisibility(0);
        this.f56959d.setVisibility((this.f56966p && this.f56961f.getCurrentItem() == f56956w) ? 0 : 4);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        if (m.i()) {
            KasaDataMigrationViewModel kasaDataMigrationViewModel = (KasaDataMigrationViewModel) ViewModelProviders.of(this).get(KasaDataMigrationViewModel.class);
            this.f56967q = kasaDataMigrationViewModel;
            kasaDataMigrationViewModel.B(MigrationParams.Trait.SMART_ACTION);
        }
        rd();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 123 && i12 == -1) {
            ve(qd(intent));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_close_edit_shortcut /* 2131365006 */:
            case R.id.tv_edit_shortcut_done /* 2131369249 */:
                S6(false);
                kd();
                break;
            case R.id.smart_add_action /* 2131368099 */:
                pe(view);
                Sd();
                break;
            case R.id.smart_resort_shortcut /* 2131368116 */:
                d.H0().k("new_smart_info", null);
                Pc(ShortcutResortActivity.class);
                de();
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f56958c = layoutInflater.inflate(R.layout.fragment_smart, viewGroup, false);
        com.tplink.iot.view.quicksetup.base.j.P(getActivity(), this.f56958c.findViewById(R.id.smart_header));
        setHasOptionsMenu(true);
        initView();
        if (!m.i()) {
            e.t().d("tapo_pageid_smart");
            e.t().i("tapo_pageid_smart");
        }
        if (m.i()) {
            this.f56958c.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.kasa_common_background));
        } else {
            this.f56958c.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.white));
        }
        return this.f56958c;
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        pd();
        if (!me()) {
            d.H0().k("new_smart_info", null);
        }
        if (z11) {
            return;
        }
        int iX0 = d.H0().x0();
        SmartViewPager smartViewPager = this.f56961f;
        if (smartViewPager == null || smartViewPager.getCurrentItem() == 0 || iX0 != 0) {
            return;
        }
        this.f56961f.setCurrentItem(iX0);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i11) {
        this.f56959d.setVisibility((this.f56966p && i11 == f56956w) ? 0 : 4);
        d.H0().j1(i11);
        fe(i11);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        pd();
        super.onStop();
    }

    public void ve(int i11) {
        if (i11 == 200) {
            re();
        } else {
            xe();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i11) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i11, float f11, int i12) {
    }
}

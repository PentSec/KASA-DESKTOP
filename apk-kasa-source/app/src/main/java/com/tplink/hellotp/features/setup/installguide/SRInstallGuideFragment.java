package com.tplink.hellotp.features.setup.installguide;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.dialogfragment.ResetYourSRDialogFragment;
import com.tplink.hellotp.features.setup.installguide.AbstractInstallGuideFragment;
import com.tplink.hellotp.features.setup.installguide.installguideitems.AbstractInstallItemView;
import com.tplink.hellotp.features.setup.installguide.installguideitems.BaseInstallGuideViewModel;
import com.tplink.hellotp.features.setup.installguide.installguideitems.DeviceInstallItemResolver;
import com.tplink.hellotp.features.setup.installguide.installguideitems.f;
import com.tplink.hellotp.model.DeviceType;
import java.util.List;
import u7.i;
import um.b;

/* JADX INFO: loaded from: classes3.dex */
public class SRInstallGuideFragment extends AbstractInstallGuideFragment {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected b f20671k;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f20674q;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f20670i = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f20672o = SRInstallGuideFragment.class.getSimpleName();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f20673p = this.f20672o + ".TAG_RESET_ROUTER_DIALOG";

    class a extends AbstractInstallGuideFragment.AbstractInstallGuidePagerAdapter {

        /* JADX INFO: renamed from: com.tplink.hellotp.features.setup.installguide.SRInstallGuideFragment$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0341a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ViewPager f20676a;

            ViewOnClickListenerC0341a(ViewPager viewPager) {
                this.f20676a = viewPager;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f20676a.setCurrentItem(a.this.f20640b.size() - 1, false);
                SRInstallGuideFragment.this.f20670i = true;
            }
        }

        class b implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f20678a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ViewPager f20679b;

            b(int i11, ViewPager viewPager) {
                this.f20678a = i11;
                this.f20679b = viewPager;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                um.b bVar;
                int i11 = this.f20678a;
                if (i11 == 0) {
                    SRInstallGuideFragment.this.f20670i = false;
                }
                if (i11 == a.this.f20640b.size() - 1 && (bVar = SRInstallGuideFragment.this.f20671k) != null) {
                    bVar.Dd();
                } else {
                    ViewPager viewPager = this.f20679b;
                    viewPager.setCurrentItem(viewPager.getCurrentItem() + 1, false);
                }
            }
        }

        class c implements View.OnClickListener {
            c() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SRInstallGuideFragment.this.Ld();
            }
        }

        public a(Context context, List<BaseInstallGuideViewModel> list) {
            super(context, list);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i11) {
            TextView textView;
            BaseInstallGuideViewModel baseInstallGuideViewModel = (BaseInstallGuideViewModel) this.f20640b.get(i11);
            ViewPager viewPager = (ViewPager) viewGroup;
            View viewInflate = ((LayoutInflater) this.f20639a.getSystemService("layout_inflater")).inflate(DeviceInstallItemResolver.q(baseInstallGuideViewModel), viewGroup, false);
            ((AbstractInstallItemView) viewInflate).a(baseInstallGuideViewModel);
            if (i11 == 0 && (baseInstallGuideViewModel instanceof f)) {
                viewInflate.findViewById(i.sub_text).setOnClickListener(new ViewOnClickListenerC0341a(viewPager));
            }
            viewInflate.findViewById(i.install_guide_next_button).setOnClickListener(new b(i11, viewPager));
            if (i11 == 1 && (textView = (TextView) viewInflate.findViewById(i.note_text)) != null) {
                textView.setGravity(2);
            }
            if (i11 == DeviceInstallItemResolver.n(DeviceType.SMART_ROUTER).size() - 1) {
                viewInflate.findViewById(i.sub_text).setOnClickListener(new c());
            }
            viewPager.addView(viewInflate);
            return viewInflate;
        }
    }

    private void Gd() {
        ((TPActivity) getActivity()).getSupportActionBar().hide();
        this.f20637f.setAdapter(Dd(getActivity(), DeviceInstallItemResolver.n(DeviceType.SMART_ROUTER)));
        if (this.f20674q) {
            yd(r0.size() - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ld() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        ResetYourSRDialogFragment resetYourSRDialogFragment = (ResetYourSRDialogFragment) childFragmentManager.findFragmentByTag(this.f20673p);
        if (resetYourSRDialogFragment == null) {
            resetYourSRDialogFragment = new ResetYourSRDialogFragment();
            resetYourSRDialogFragment.setCancelable(false);
        }
        resetYourSRDialogFragment.show(childFragmentManager, this.f20673p);
    }

    protected <T> AbstractInstallGuideFragment.AbstractInstallGuidePagerAdapter Dd(Context context, List<T> list) {
        return new a(context, list);
    }

    public void Ed(boolean z11) {
        this.f20674q = z11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof b) {
            this.f20671k = (b) activity;
        }
    }

    @Override // com.tplink.hellotp.features.setup.installguide.AbstractInstallGuideFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = super.onCreateView(layoutInflater, viewGroup, bundle);
        Gd();
        return this.f21518b;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    @Override // com.tplink.hellotp.features.setup.installguide.AbstractInstallGuideFragment
    public boolean td() {
        if (!this.f20670i || this.f20637f.getCurrentItem() != DeviceInstallItemResolver.n(DeviceType.SMART_ROUTER).size() - 1) {
            return super.td();
        }
        yd(0);
        return true;
    }
}

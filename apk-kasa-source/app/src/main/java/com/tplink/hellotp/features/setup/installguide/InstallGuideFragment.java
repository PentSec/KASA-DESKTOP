package com.tplink.hellotp.features.setup.installguide;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.viewpager.widget.ViewPager;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.setup.installguide.AbstractInstallGuideFragment;
import com.tplink.hellotp.features.setup.installguide.installguideitems.AbstractInstallItemView;
import com.tplink.hellotp.features.setup.installguide.installguideitems.BaseInstallGuideViewModel;
import com.tplink.hellotp.features.setup.installguide.installguideitems.DeviceInstallItemResolver;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.NonSwipeableViewPager;
import com.tplink.hellotp.util.r;
import com.viewpagerindicator.CirclePageIndicator;
import java.util.List;
import u7.i;
import u7.j;
import um.b;

/* JADX INFO: loaded from: classes3.dex */
public class InstallGuideFragment extends AbstractInstallGuideFragment {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f20647i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private InstallGuidePagerAdapter f20648k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected b f20649o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected DeviceType f20650p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected AddDeviceViewType f20651q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f20652r = false;

    protected class InstallGuidePagerAdapter extends AbstractInstallGuideFragment.AbstractInstallGuidePagerAdapter {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private View.OnClickListener f20653d;

        class a implements View.OnClickListener {
            a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                InstallGuidePagerAdapter.this.b();
            }
        }

        class b implements View.OnClickListener {
            b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int currentItem = InstallGuideFragment.this.f20637f.getCurrentItem();
                if (currentItem == 0) {
                    InstallGuideFragment.this.f20637f.setCurrentItem(1, false);
                    return;
                }
                if (currentItem != 1) {
                    InstallGuideFragment.this.f20649o.Dd();
                    return;
                }
                InstallGuideFragment installGuideFragment = InstallGuideFragment.this;
                if (installGuideFragment.f20650p == DeviceType.MOTION_SENSOR) {
                    installGuideFragment.f20637f.setCurrentItem(2, false);
                } else {
                    installGuideFragment.f20649o.Dd();
                }
            }
        }

        public InstallGuidePagerAdapter(Context context, List<BaseInstallGuideViewModel> list) {
            super(context, list);
            this.f20653d = new b();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            if (InstallGuideFragment.this.f20637f.getCurrentItem() != 0) {
                NonSwipeableViewPager nonSwipeableViewPager = InstallGuideFragment.this.f20637f;
                nonSwipeableViewPager.setCurrentItem(nonSwipeableViewPager.getCurrentItem() + 1, false);
                return;
            }
            InstallGuideFragment installGuideFragment = InstallGuideFragment.this;
            if (installGuideFragment.f20650p != DeviceType.SMART_BULB) {
                NonSwipeableViewPager nonSwipeableViewPager2 = installGuideFragment.f20637f;
                nonSwipeableViewPager2.setCurrentItem(nonSwipeableViewPager2.getCurrentItem() + 1, false);
            } else {
                Bundle bundle = new Bundle();
                bundle.putInt("TWSSafetyInfoDialogFragment.EXTRA_LAYOUT_ID", j.view_sb_helpful_tips);
                InstallGuideWithExitDialogFragment.Jc(bundle).show(InstallGuideFragment.this.getChildFragmentManager(), "TWSSafetyInfoDialogFragment");
            }
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i11) {
            BaseInstallGuideViewModel baseInstallGuideViewModel = (BaseInstallGuideViewModel) this.f20640b.get(i11);
            ViewPager viewPager = (ViewPager) viewGroup;
            View viewInflate = ((LayoutInflater) this.f20639a.getSystemService("layout_inflater")).inflate(DeviceInstallItemResolver.q(baseInstallGuideViewModel), viewGroup, false);
            ((AbstractInstallItemView) viewInflate).a(baseInstallGuideViewModel);
            ((Button) viewInflate.findViewById(i.install_guide_next_button)).setOnClickListener(this.f20653d);
            View viewFindViewById = viewInflate.findViewById(i.sub_text);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new a());
            }
            viewPager.addView(viewInflate);
            return viewInflate;
        }
    }

    private void Ed() {
        ((TPActivity) getActivity()).getSupportActionBar().hide();
        List<BaseInstallGuideViewModel> listO = DeviceInstallItemResolver.o(this.f20650p, this.f20651q);
        this.f20637f = (NonSwipeableViewPager) this.f20647i.findViewById(i.install_guide_view);
        InstallGuidePagerAdapter installGuidePagerAdapterCd = Cd(getContext(), listO);
        this.f20648k = installGuidePagerAdapterCd;
        this.f20637f.setAdapter(installGuidePagerAdapterCd);
        if (this.f20652r) {
            if (this.f20650p == DeviceType.SMART_BULB) {
                this.f20637f.setCurrentItem(2);
            } else {
                this.f20637f.setCurrentItem(1);
            }
        } else if (this.f20638g) {
            if (this.f20650p == DeviceType.EXTENDER_SMART_PLUG) {
                this.f20637f.setCurrentItem(3);
            } else {
                this.f20637f.setCurrentItem(2);
            }
        }
        this.f20637f.setScrollDurationFactor(4.0d);
        ((CirclePageIndicator) this.f20647i.findViewById(i.guide_indicator)).setViewPager(this.f20637f);
    }

    protected <T> InstallGuidePagerAdapter Cd(Context context, List<T> list) {
        return new InstallGuidePagerAdapter(context, list);
    }

    public void Dd(boolean z11) {
        this.f20652r = z11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        r.e("InstallGuideFragment", "onAttach");
        super.onAttach(activity);
        if (activity instanceof b) {
            this.f20649o = (b) activity;
        }
    }

    @Override // com.tplink.hellotp.features.setup.installguide.AbstractInstallGuideFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        r.e("InstallGuideFragment", "onCreateView");
        this.f20647i = layoutInflater.inflate(j.fragment_install_guide, viewGroup, false);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f20650p = (DeviceType) arguments.getSerializable("InstallGuideFragment_deviceType");
            if (arguments.containsKey("InstallGuideFragment_addDeviceViewType")) {
                this.f20651q = AddDeviceViewType.fromValue(arguments.getString("InstallGuideFragment_addDeviceViewType"));
            }
        }
        if (this.f20650p == null) {
            this.f20650p = DeviceType.SMART_BULB;
        }
        Ed();
        return this.f20647i;
    }
}

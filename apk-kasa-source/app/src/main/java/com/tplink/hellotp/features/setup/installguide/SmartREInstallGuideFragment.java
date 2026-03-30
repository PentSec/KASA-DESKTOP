package com.tplink.hellotp.features.setup.installguide;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.viewpager.widget.ViewPager;
import com.tplink.hellotp.dialogfragment.WifiOffDialogFragment;
import com.tplink.hellotp.features.setup.installguide.InstallGuideFragment;
import com.tplink.hellotp.features.setup.installguide.installguideitems.AbstractInstallItemView;
import com.tplink.hellotp.features.setup.installguide.installguideitems.BaseInstallGuideViewModel;
import com.tplink.hellotp.features.setup.installguide.installguideitems.DeviceInstallItemResolver;
import java.util.List;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class SmartREInstallGuideFragment extends InstallGuideFragment {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View.OnClickListener f20682s = new a();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private WifiOffDialogFragment.SmartRELightsOffListener f20683v = new WifiOffDialogFragment.SmartRELightsOffListener() { // from class: com.tplink.hellotp.features.setup.installguide.SmartREInstallGuideFragment.2
        @Override // com.tplink.hellotp.dialogfragment.WifiOffDialogFragment.SmartRELightsOffListener
        public void onStartConfiguration() {
            SmartREInstallGuideFragment.this.f20637f.setCurrentItem(3, false);
        }
    };

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int currentItem = SmartREInstallGuideFragment.this.f20637f.getCurrentItem();
            if (currentItem == 0 || currentItem == 1) {
                SmartREInstallGuideFragment.this.f20637f.setCurrentItem(currentItem + 1, false);
            } else {
                SmartREInstallGuideFragment.this.f20649o.Dd();
            }
        }
    }

    private class b extends InstallGuideFragment.InstallGuidePagerAdapter {

        class a implements View.OnClickListener {
            a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SmartREInstallGuideFragment.this.Ld();
            }
        }

        public b(Context context, List<BaseInstallGuideViewModel> list) {
            super(context, list);
        }

        @Override // com.tplink.hellotp.features.setup.installguide.InstallGuideFragment.InstallGuidePagerAdapter, androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i11) {
            BaseInstallGuideViewModel baseInstallGuideViewModel = (BaseInstallGuideViewModel) this.f20640b.get(i11);
            ViewPager viewPager = (ViewPager) viewGroup;
            View viewInflate = ((LayoutInflater) this.f20639a.getSystemService("layout_inflater")).inflate(DeviceInstallItemResolver.q(baseInstallGuideViewModel), viewGroup, false);
            ((AbstractInstallItemView) viewInflate).a(baseInstallGuideViewModel);
            ((Button) viewInflate.findViewById(i.install_guide_next_button)).setOnClickListener(SmartREInstallGuideFragment.this.f20682s);
            View viewFindViewById = viewInflate.findViewById(i.sub_text);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new a());
            }
            viewPager.addView(viewInflate);
            return viewInflate;
        }
    }

    @Override // com.tplink.hellotp.features.setup.installguide.InstallGuideFragment
    protected <T> InstallGuideFragment.InstallGuidePagerAdapter Cd(Context context, List<T> list) {
        return new b(getActivity(), DeviceInstallItemResolver.n(this.f20650p));
    }

    public void Ld() {
        if (((WifiOffDialogFragment) getActivity().getSupportFragmentManager().findFragmentByTag("WifiOffDialogFragment")) == null) {
            WifiOffDialogFragment wifiOffDialogFragmentLc = WifiOffDialogFragment.Lc(this.f20683v);
            if (getActivity().getSupportFragmentManager() != null) {
                wifiOffDialogFragmentLc.show(getActivity().getSupportFragmentManager(), "WifiOffDialogFragment");
            }
        }
    }
}

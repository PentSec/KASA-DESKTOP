package com.tplink.hellotp.features.powerstats.smartplug;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.features.powerstats.smartextender.RunTimeFragment;
import com.tplink.hellotp.ui.adapter.SmartFragmentPagerAdapter;

/* JADX INFO: loaded from: classes3.dex */
public class UsageInfoPagerAdapter extends SmartFragmentPagerAdapter {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f20234b;

    UsageInfoPagerAdapter(FragmentManager fragmentManager, String str) {
        super(fragmentManager);
        this.f20234b = str;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return 2;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public Fragment getItem(int i11) {
        return i11 != 0 ? RunTimeFragment.ve(this.f20234b) : EnergyFragment.fe(this.f20234b);
    }
}

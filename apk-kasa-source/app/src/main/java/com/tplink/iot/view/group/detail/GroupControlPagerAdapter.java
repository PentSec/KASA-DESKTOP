package com.tplink.iot.view.group.detail;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.ui.adapter.SmartFragmentStatePagerAdapter;
import com.tplinkra.common.utils.Utils;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class GroupControlPagerAdapter extends SmartFragmentStatePagerAdapter {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<a> f50303b;

    public GroupControlPagerAdapter(FragmentManager fragmentManager, String str, List<a> list) {
        super(fragmentManager);
        this.f50303b = list;
    }

    public String b(int i11) {
        return this.f50303b.get(i11).b();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        if (Utils.i0(this.f50303b)) {
            return 0;
        }
        return this.f50303b.size();
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    @NonNull
    public Fragment getItem(int i11) {
        if (i11 < this.f50303b.size()) {
            return this.f50303b.get(i11).a();
        }
        return null;
    }
}

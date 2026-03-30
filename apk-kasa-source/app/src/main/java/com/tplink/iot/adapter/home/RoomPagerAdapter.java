package com.tplink.iot.adapter.home;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.tplink.iot.view.home.alldevice.RoomDevicesFragment;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class RoomPagerAdapter extends FragmentStatePagerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<RoomDevicesFragment> f24334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<String> f24335b;

    public RoomPagerAdapter(FragmentManager fragmentManager, List<RoomDevicesFragment> list, List<String> list2) {
        super(fragmentManager);
        this.f24334a = new ArrayList();
        this.f24335b = new ArrayList();
        b(list, list2);
    }

    private void b(List<RoomDevicesFragment> list, List<String> list2) {
        this.f24334a.clear();
        if (list != null && !list.isEmpty()) {
            this.f24334a.addAll(list);
        }
        this.f24335b.clear();
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        this.f24335b.addAll(list2);
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public RoomDevicesFragment getItem(int i11) {
        if (i11 < getCount()) {
            return this.f24334a.get(i11);
        }
        return null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.f24334a.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NonNull Object obj) {
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int i11) {
        return this.f24335b.get(i11);
    }
}

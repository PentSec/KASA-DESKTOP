package com.tplink.iot.view.ipcamera.setting.tapocaretrialintroduce;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class TapoCareTrialIntroduceVP2Adapter extends FragmentStateAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<TapoCareTrialIntroduceItemFragment> f54726a;

    public TapoCareTrialIntroduceVP2Adapter(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle, List<TapoCareTrialIntroduceItemFragment> list) {
        super(fragmentManager, lifecycle);
        this.f54726a = list;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NonNull
    public Fragment createFragment(int i11) {
        return this.f54726a.get(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f54726a.size();
    }
}

package com.tplink.iot.view.ipcamera.play.functionintroduce.singlefunctionintroduce;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class CameraSingleFunctionIntroducePager2Adapter extends FragmentStateAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<CameraSingleFunctionIntroduceItemFragment> f52624a;

    public CameraSingleFunctionIntroducePager2Adapter(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle, List<CameraSingleFunctionIntroduceItemFragment> list) {
        super(fragmentManager, lifecycle);
        this.f52624a = list;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NonNull
    public Fragment createFragment(int i11) {
        return this.f52624a.get(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f52624a.size();
    }
}

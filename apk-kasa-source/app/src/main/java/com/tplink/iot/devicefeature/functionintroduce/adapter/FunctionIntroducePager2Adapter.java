package com.tplink.iot.devicefeature.functionintroduce.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tplink.iot.devicefeature.functionintroduce.view.FunctionIntroduceItemFragment;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class FunctionIntroducePager2Adapter extends FragmentStateAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<FunctionIntroduceItemFragment> f39417a;

    public FunctionIntroducePager2Adapter(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle, List<FunctionIntroduceItemFragment> list) {
        super(fragmentManager, lifecycle);
        this.f39417a = list;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NonNull
    public Fragment createFragment(int i11) {
        return this.f39417a.get(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f39417a.size();
    }
}

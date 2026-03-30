package com.tplink.iot.view.ipcamera.memories;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tplink.libtpmediaother.memory.MemoryBean;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class MemoriesHorizontalVpAdapter extends FragmentStateAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<MemoryBean> f51797a;

    public MemoriesHorizontalVpAdapter(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle, List<MemoryBean> list) {
        super(fragmentManager, lifecycle);
        this.f51797a = list;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NonNull
    public Fragment createFragment(int i11) {
        Fragment memoriesImageFragment = this.f51797a.get(i11).getVideoPath() == null ? new MemoriesImageFragment() : new MemoriesVideoPlayFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("MemoryBean", this.f51797a.get(i11));
        memoriesImageFragment.setArguments(bundle);
        return memoriesImageFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f51797a.size();
    }
}

package com.tplink.iot.robot.tab;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: RobotTabAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0016\u001a\u00020\r\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005¢\u0006\u0004\b\u0017\u0010\u0018J\f\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002J\u0016\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005J\b\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\nH\u0016J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\nH\u0016J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0003H\u0016R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/robot/tab/RobotTabAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "Lcom/tplink/iot/robot/tab/RobotDetailFragment;", "", "n", "", "fragments", "Lpf0/j;", "o", "m", "", "getItemCount", "position", "Landroidx/fragment/app/Fragment;", "createFragment", "getItemId", "itemId", "", "containsItem", "a", "Ljava/util/List;", "fragmentList", "fragment", "<init>", "(Landroidx/fragment/app/Fragment;Ljava/util/List;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotTabAdapter extends FragmentStateAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<RobotDetailFragment> fragmentList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotTabAdapter(Fragment fragment, List<RobotDetailFragment> list) {
        super(fragment);
        kotlin.jvm.internal.j.h(fragment, "fragment");
        ArrayList arrayList = new ArrayList();
        this.fragmentList = arrayList;
        if (list != null) {
            arrayList.addAll(list);
        }
    }

    private final long n(RobotDetailFragment robotDetailFragment) {
        String deviceId = robotDetailFragment.getDeviceId();
        boolean z11 = true;
        String string = null;
        if (!(!kotlin.text.t.t(deviceId))) {
            deviceId = null;
        }
        if (deviceId == null) {
            Bundle arguments = robotDetailFragment.getArguments();
            if (arguments != null) {
                string = arguments.getString("device_id");
            }
        } else {
            string = deviceId;
        }
        if (string != null && string.length() != 0) {
            z11 = false;
        }
        if (z11) {
            return 0L;
        }
        return string.hashCode();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public boolean containsItem(long itemId) {
        Iterator<RobotDetailFragment> it = this.fragmentList.iterator();
        while (it.hasNext()) {
            if (n(it.next()) == itemId) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int position) {
        List<RobotDetailFragment> list = this.fragmentList;
        return list.get(position % list.size());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.fragmentList.size();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        RobotDetailFragment robotDetailFragment = (RobotDetailFragment) CollectionsKt___CollectionsKt.O(this.fragmentList, position);
        if (robotDetailFragment != null) {
            return n(robotDetailFragment);
        }
        return 0L;
    }

    public final List<RobotDetailFragment> m() {
        return this.fragmentList;
    }

    public final void o(List<RobotDetailFragment> list) {
        this.fragmentList.clear();
        if (list != null) {
            this.fragmentList.addAll(list);
        }
        notifyDataSetChanged();
    }

    public /* synthetic */ RobotTabAdapter(Fragment fragment, List list, int i11, kotlin.jvm.internal.f fVar) {
        this(fragment, (i11 & 2) != 0 ? null : list);
    }
}

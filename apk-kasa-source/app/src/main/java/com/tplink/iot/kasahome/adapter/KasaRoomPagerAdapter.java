package com.tplink.iot.kasahome.adapter;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.kasahome.KasaRoomDevicesFragment;
import java.util.ArrayList;
import java.util.List;
import xs.b;

/* JADX INFO: loaded from: classes4.dex */
public class KasaRoomPagerAdapter extends BaseFragmentStatePagerAdapter {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<String> f45720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<String> f45721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Fragment f45722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f45723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RecyclerView.RecycledViewPool f45724f;

    public KasaRoomPagerAdapter(FragmentManager fragmentManager, List<String> list, List<String> list2) {
        super(fragmentManager);
        this.f45720b = new ArrayList();
        this.f45721c = new ArrayList();
        d(list, list2);
    }

    private void d(List<String> list, List<String> list2) {
        this.f45720b.clear();
        if (list != null && !list.isEmpty()) {
            this.f45720b.addAll(list);
        }
        this.f45721c.clear();
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        this.f45721c.addAll(list2);
    }

    public Fragment b() {
        return this.f45722d;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    @NonNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public KasaRoomDevicesFragment getItem(int i11) {
        if (i11 == 0) {
            KasaRoomDevicesFragment kasaRoomDevicesFragmentKh = KasaRoomDevicesFragment.Kh(this.f45724f);
            kasaRoomDevicesFragmentKh.Ph(this.f45723e);
            return kasaRoomDevicesFragmentKh;
        }
        if (i11 == 1) {
            KasaRoomDevicesFragment kasaRoomDevicesFragmentLh = KasaRoomDevicesFragment.Lh(this.f45724f);
            kasaRoomDevicesFragmentLh.Ph(this.f45723e);
            return kasaRoomDevicesFragmentLh;
        }
        if (i11 <= 1 || i11 >= this.f45721c.size()) {
            return null;
        }
        KasaRoomDevicesFragment kasaRoomDevicesFragmentNh = KasaRoomDevicesFragment.Nh(this.f45720b.get(i11), this.f45724f);
        kasaRoomDevicesFragmentNh.Ph(this.f45723e);
        return kasaRoomDevicesFragmentNh;
    }

    public void e(b bVar) {
        this.f45723e = bVar;
    }

    public void f(RecyclerView.RecycledViewPool recycledViewPool) {
        this.f45724f = recycledViewPool;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.f45721c.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NonNull Object obj) {
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int i11) {
        return this.f45721c.get(i11);
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(@NonNull ViewGroup viewGroup, int i11, @NonNull Object obj) {
        if (obj instanceof Fragment) {
            this.f45722d = (Fragment) obj;
            b bVar = this.f45723e;
            if (bVar != null) {
                bVar.Z1();
            }
        }
        super.setPrimaryItem(viewGroup, i11, obj);
    }
}

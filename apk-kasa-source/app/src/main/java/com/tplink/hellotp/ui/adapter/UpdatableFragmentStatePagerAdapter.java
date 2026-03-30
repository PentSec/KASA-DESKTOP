package com.tplink.hellotp.ui.adapter;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.PagerAdapter;

/* JADX INFO: loaded from: classes3.dex */
public abstract class UpdatableFragmentStatePagerAdapter extends PagerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final FragmentManager f22300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private FragmentTransaction f22301b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private Fragment f22302c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final LongSparseArray<Fragment> f22303d = new LongSparseArray<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final LongSparseArray<Fragment.SavedState> f22304e = new LongSparseArray<>();

    public UpdatableFragmentStatePagerAdapter(@NonNull FragmentManager fragmentManager) {
        this.f22300a = fragmentManager;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i11, @NonNull Object obj) {
        long jKeyAt;
        Fragment fragment = (Fragment) obj;
        int itemPosition = getItemPosition(fragment);
        int iIndexOfValue = this.f22303d.indexOfValue(fragment);
        if (iIndexOfValue != -1) {
            jKeyAt = this.f22303d.keyAt(iIndexOfValue);
            this.f22303d.removeAt(iIndexOfValue);
        } else {
            jKeyAt = -1;
        }
        if (!fragment.isAdded() || itemPosition == -2) {
            this.f22304e.remove(jKeyAt);
        } else {
            this.f22304e.put(jKeyAt, this.f22300a.saveFragmentInstanceState(fragment));
        }
        if (this.f22301b == null) {
            this.f22301b = this.f22300a.beginTransaction();
        }
        this.f22301b.remove(fragment);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void finishUpdate(ViewGroup viewGroup) {
        FragmentTransaction fragmentTransaction = this.f22301b;
        if (fragmentTransaction != null) {
            fragmentTransaction.commitNowAllowingStateLoss();
            this.f22301b = null;
        }
    }

    public abstract Fragment getItem(int i11);

    public long getItemId(int i11) {
        return i11;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NonNull
    public Object instantiateItem(ViewGroup viewGroup, int i11) {
        long itemId = getItemId(i11);
        Fragment fragment = this.f22303d.get(itemId);
        if (fragment != null) {
            return fragment;
        }
        if (this.f22301b == null) {
            this.f22301b = this.f22300a.beginTransaction();
        }
        Fragment item = getItem(i11);
        Fragment.SavedState savedState = this.f22304e.get(itemId);
        if (item != null) {
            if (savedState != null) {
                item.setInitialSavedState(savedState);
            }
            item.setMenuVisibility(false);
            item.setUserVisibleHint(false);
            this.f22303d.put(itemId, item);
            this.f22301b.add(viewGroup.getId(), item, "f" + itemId);
        }
        return item;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        return fragment != null && fragment.getView() == view;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void restoreState(@Nullable Parcelable parcelable, ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            long[] longArray = bundle.getLongArray("states");
            this.f22304e.clear();
            this.f22303d.clear();
            if (longArray != null) {
                for (long j11 : longArray) {
                    this.f22304e.put(j11, (Fragment.SavedState) bundle.getParcelable(Long.toString(j11)));
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    Fragment fragment = this.f22300a.getFragment(bundle, str);
                    if (fragment != null) {
                        fragment.setMenuVisibility(false);
                        this.f22303d.put(Long.parseLong(str.substring(1)), fragment);
                    } else {
                        Log.w("FragmentPagerAdapter", "Bad fragment at key " + str);
                    }
                }
            }
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Parcelable saveState() {
        Bundle bundle;
        if (this.f22304e.size() > 0) {
            bundle = new Bundle();
            long[] jArr = new long[this.f22304e.size()];
            for (int i11 = 0; i11 < this.f22304e.size(); i11++) {
                Fragment.SavedState savedStateValueAt = this.f22304e.valueAt(i11);
                long jKeyAt = this.f22304e.keyAt(i11);
                jArr[i11] = jKeyAt;
                bundle.putParcelable(Long.toString(jKeyAt), savedStateValueAt);
            }
            bundle.putLongArray("states", jArr);
        } else {
            bundle = null;
        }
        for (int i12 = 0; i12 < this.f22303d.size(); i12++) {
            Fragment fragmentValueAt = this.f22303d.valueAt(i12);
            if (fragmentValueAt != null && fragmentValueAt.isAdded()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.f22300a.putFragment(bundle, "f" + this.f22303d.keyAt(i12), fragmentValueAt);
            }
        }
        return bundle;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i11, @Nullable Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f22302c;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                this.f22302c.setUserVisibleHint(false);
            }
            if (fragment != null) {
                fragment.setMenuVisibility(true);
                fragment.setUserVisibleHint(true);
            }
            this.f22302c = fragment;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void startUpdate(@NonNull ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }
}

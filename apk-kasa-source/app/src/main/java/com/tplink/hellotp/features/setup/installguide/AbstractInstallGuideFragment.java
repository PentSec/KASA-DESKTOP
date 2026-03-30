package com.tplink.hellotp.features.setup.installguide;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.PagerAdapter;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.NonSwipeableViewPager;
import java.util.List;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractInstallGuideFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected NonSwipeableViewPager f20637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected boolean f20638g = false;

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract class AbstractInstallGuidePagerAdapter<T> extends PagerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected Context f20639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected List<T> f20640b;

        public AbstractInstallGuidePagerAdapter(Context context, List<T> list) {
            this.f20639a = context;
            this.f20640b = list;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i11, Object obj) {
            viewGroup.removeView((ViewGroup) obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.f20640b.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }
    }

    public void Ad(boolean z11) {
        this.f20638g = z11;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_install_guide, viewGroup, false);
        this.f21518b = viewInflate;
        this.f20637f = (NonSwipeableViewPager) viewInflate.findViewById(i.install_guide_view);
        return this.f21518b;
    }

    public boolean td() {
        int currentItem = this.f20637f.getCurrentItem();
        if (currentItem <= 0) {
            return false;
        }
        this.f20637f.setCurrentItem(currentItem - 1, false);
        return true;
    }

    public int ud() {
        return this.f20637f.getCurrentItem();
    }

    public void yd(int i11) {
        NonSwipeableViewPager nonSwipeableViewPager = this.f20637f;
        if (nonSwipeableViewPager != null) {
            nonSwipeableViewPager.setCurrentItem(i11, false);
        }
    }
}

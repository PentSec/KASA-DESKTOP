package com.tplink.libtpanalytics.utils;

import android.R;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentStateMonitor extends FragmentManager.FragmentLifecycleCallbacks {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static FragmentStateMonitor f68028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final b f68029d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference<Fragment> f68030a = new WeakReference<>(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<b> f68031b = new ArrayList<>();

    public interface b {
        void a(Fragment fragment);

        void b(Fragment fragment, Fragment fragment2);
    }

    private class c implements FragmentManager.OnBackStackChangedListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference<FragmentManager> f68032a;

        public c(FragmentManager fragmentManager) {
            this.f68032a = new WeakReference<>(fragmentManager);
        }

        @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
        public void onBackStackChanged() {
            Fragment fragment;
            if (this.f68032a.get() != null) {
                FragmentManager fragmentManager = this.f68032a.get();
                int size = fragmentManager.getFragments().size() - 1;
                while (true) {
                    if (size < 0) {
                        fragment = null;
                        break;
                    } else {
                        if (fragmentManager.getFragments().get(size) != null && fragmentManager.getFragments().get(size).getView() != null) {
                            fragment = fragmentManager.getFragments().get(size);
                            break;
                        }
                        size--;
                    }
                }
                if (fragment == null || fragment == FragmentStateMonitor.this.f68030a.get() || !FragmentStateMonitor.this.j(fragment)) {
                    return;
                }
                FragmentStateMonitor.this.l(fragment, false);
            }
        }
    }

    private class d implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference<Fragment> f68034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private WeakReference<View> f68035b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f68036c;

        public d(View view, Fragment fragment) {
            this.f68034a = new WeakReference<>(fragment);
            this.f68035b = new WeakReference<>(view);
            this.f68036c = view.getVisibility();
        }

        private void a(Fragment fragment) {
            if (fragment == null || fragment.getHost() == null) {
                return;
            }
            for (Fragment fragment2 : fragment.getChildFragmentManager().getFragments()) {
                if (FragmentStateMonitor.this.j(fragment2)) {
                    FragmentStateMonitor.this.l(fragment2, false);
                    a(fragment2);
                }
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (this.f68035b.get() == null || this.f68035b.get().getVisibility() == this.f68036c) {
                return;
            }
            int visibility = this.f68035b.get().getVisibility();
            this.f68036c = visibility;
            if (visibility == 0) {
                FragmentStateMonitor.this.l(this.f68034a.get(), false);
                a(this.f68034a.get());
            }
        }
    }

    private void e(Fragment fragment, View view) {
        if (fragment == null || view == null) {
            return;
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(new d(view, fragment));
    }

    private void f(Fragment fragment) {
        if (fragment == null || fragment.getHost() == null) {
            return;
        }
        fragment.getChildFragmentManager().addOnBackStackChangedListener(new c(fragment.getChildFragmentManager()));
    }

    private void g(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return;
        }
        fragmentActivity.getSupportFragmentManager().addOnBackStackChangedListener(new c(fragmentActivity.getSupportFragmentManager()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void k(View view) {
        if (view != null && (view instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = viewGroup.getChildAt(i11);
                if (childAt == null) {
                    return;
                }
                if (childAt instanceof ViewPager) {
                    ViewPager viewPager = (ViewPager) childAt;
                    if (((viewPager.getAdapter() instanceof FragmentPagerAdapter) || (viewPager.getAdapter() instanceof FragmentStatePagerAdapter)) && viewPager.getAdapter() != null) {
                        viewPager.addOnPageChangeListener(new e(viewPager.getAdapter()));
                    }
                }
                k(childAt);
            }
        }
    }

    public static FragmentStateMonitor i() {
        if (f68028c == null) {
            synchronized (FragmentStateMonitor.class) {
                if (f68028c == null) {
                    f68028c = new FragmentStateMonitor();
                }
            }
        }
        return f68028c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j(Fragment fragment) {
        return (fragment == null || fragment.isHidden() || !fragment.getUserVisibleHint() || fragment.getView() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(Fragment fragment, boolean z11) {
        if (z11 || this.f68030a.get() == null || fragment == null || this.f68030a.get() != fragment) {
            for (b bVar : this.f68031b) {
                bVar.a(fragment);
                bVar.b(this.f68030a.get(), fragment);
            }
            this.f68030a = new WeakReference<>(fragment);
        }
    }

    public void m(Activity activity) {
        final View viewFindViewById;
        if (activity != null && (activity instanceof FragmentActivity)) {
            FragmentActivity fragmentActivity = (FragmentActivity) activity;
            fragmentActivity.getSupportFragmentManager().registerFragmentLifecycleCallbacks(this, true);
            g(fragmentActivity);
            if (activity.getWindow() == null || (viewFindViewById = activity.getWindow().getDecorView().findViewById(R.id.content)) == null) {
                return;
            }
            viewFindViewById.post(new Runnable() { // from class: i40.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f77803a.k(viewFindViewById);
                }
            });
        }
    }

    public void n(b bVar) {
        if (bVar == null || this.f68031b.contains(bVar)) {
            return;
        }
        this.f68031b.add(bVar);
    }

    public void o(Activity activity) {
        if (activity instanceof FragmentActivity) {
            ((FragmentActivity) activity).getSupportFragmentManager().unregisterFragmentLifecycleCallbacks(this);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentCreated(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @Nullable Bundle bundle) {
        f(fragment);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentResumed(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        boolean z11;
        Fragment parentFragment = fragment;
        while (true) {
            if (parentFragment == null) {
                z11 = true;
                break;
            } else {
                if (!j(parentFragment)) {
                    z11 = false;
                    break;
                }
                parentFragment = parentFragment.getParentFragment();
            }
        }
        if (z11) {
            l(fragment, false);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentViewCreated(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull View view, @Nullable Bundle bundle) {
        k(view);
        e(fragment, view);
    }

    public void p(b bVar) {
        if (bVar != null) {
            this.f68031b.remove(bVar);
        }
    }

    static class a implements b {
        a() {
        }

        @Override // com.tplink.libtpanalytics.utils.FragmentStateMonitor.b
        public void a(Fragment fragment) {
        }

        @Override // com.tplink.libtpanalytics.utils.FragmentStateMonitor.b
        public void b(Fragment fragment, Fragment fragment2) {
        }
    }

    private class e implements ViewPager.OnPageChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference<PagerAdapter> f68038a;

        public e(PagerAdapter pagerAdapter) {
            this.f68038a = new WeakReference<>(pagerAdapter);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            PagerAdapter pagerAdapter = this.f68038a.get();
            if (pagerAdapter == null || i11 >= pagerAdapter.getCount()) {
                return;
            }
            if (pagerAdapter instanceof FragmentPagerAdapter) {
                FragmentStateMonitor.this.l(((FragmentPagerAdapter) pagerAdapter).getItem(i11), false);
            } else if (pagerAdapter instanceof FragmentStatePagerAdapter) {
                FragmentStateMonitor.this.l(((FragmentStatePagerAdapter) pagerAdapter).getItem(i11), false);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }
}

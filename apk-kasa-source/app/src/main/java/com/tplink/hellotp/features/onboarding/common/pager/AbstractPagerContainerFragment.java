package com.tplink.hellotp.features.onboarding.common.pager;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.common.pager.adapter.AbstractPagerAdapter;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplink.hellotp.features.onboarding.softap.OBChooseCorrectVersionFragment;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.util.r;
import pn.d;
import qi.c;
import qi.e;
import qi.g;
import qi.h;
import ri.a;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractPagerContainerFragment<T> extends TPFragment implements ViewPager.OnPageChangeListener, h<T>, e, d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static String f18669q = "AbstractPagerContainerFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected AddDeviceViewType f18670f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected c f18671g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    protected qi.d f18672i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ViewPager f18673k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private AbstractPagerAdapter f18674o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a f18675p;

    @Nullable
    private ti.a Ad() {
        try {
            return (ti.a) this.f18674o.a(this.f18673k.getCurrentItem());
        } catch (ClassCastException e11) {
            r.b(f18669q, r.d(e11));
            return null;
        }
    }

    private boolean Ed() {
        return getFragmentManager().getBackStackEntryCount() > 1;
    }

    private AddDeviceViewType ud() {
        if (getArguments() == null || !getArguments().containsKey("EXTRA_ADD_DEVICE_TYPE")) {
            return null;
        }
        String string = getArguments().getString("EXTRA_ADD_DEVICE_TYPE");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return AddDeviceViewType.fromValue(string);
    }

    @Override // qi.h
    public void C8(View view) {
        int currentItem = this.f18673k.getCurrentItem();
        int iC = currentItem - 1;
        if (this.f18675p.b(currentItem)) {
            iC = this.f18675p.c(currentItem);
        }
        if (iC >= 0) {
            this.f18673k.setCurrentItem(iC, false);
        } else {
            this.f18675p.a();
            Ld();
        }
    }

    protected int Cd() {
        ViewPager viewPager = this.f18673k;
        if (viewPager == null) {
            return 0;
        }
        return viewPager.getCurrentItem();
    }

    public int Dd() {
        return j.fragment_view_pager_container;
    }

    protected boolean Gd() {
        return this.f18673k.getCurrentItem() <= 0;
    }

    @Override // qi.h
    public void Ia() {
        qi.d dVar = this.f18672i;
        if (dVar != null) {
            dVar.o8();
        }
    }

    @Override // qi.h
    public void L4(si.c cVar, View view) {
        int iA = cVar.a();
        int currentItem = this.f18673k.getCurrentItem();
        if (currentItem < iA && cVar.b()) {
            this.f18675p.d(iA, currentItem);
        }
        this.f18673k.setCurrentItem(iA, false);
    }

    public void Ld() {
        qi.d dVar = this.f18672i;
        if (dVar != null) {
            dVar.p2();
        }
    }

    @Override // qi.h
    public void M6() {
        OBChooseCorrectVersionFragment.INSTANCE.a(this.f18670f).show(getChildFragmentManager(), OBChooseCorrectVersionFragment.f19574g);
    }

    public void Od() {
        this.f18673k.setAdapter(this.f18674o);
        this.f18673k.addOnPageChangeListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void Sd(Fragment fragment, String str) {
        if (getActivity() != null && (getActivity() instanceof qi.d)) {
            if (fragment instanceof g) {
                ((g) fragment).q8(this.f18672i);
            } else if (fragment instanceof PagerStaticPageFragment) {
                ((PagerStaticPageFragment) fragment).m4(this);
            }
            ((qi.d) getActivity()).L2(fragment, str);
        }
    }

    @Override // qi.h
    public void Y4(View view) {
        int currentItem = this.f18673k.getCurrentItem() + 1;
        if (currentItem >= this.f18674o.getCount()) {
            a3();
        } else {
            this.f18673k.setCurrentItem(currentItem, false);
        }
    }

    @Override // qi.h
    public void a3() {
        qi.d dVar = this.f18672i;
        if (dVar != null) {
            dVar.A6();
        }
    }

    @Override // qi.h
    public T getData() {
        return null;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        ti.a aVarAd;
        if ((Gd() && Ed()) || (aVarAd = Ad()) == null || !aVarAd.onBackPressed()) {
            return false;
        }
        r.a(f18669q, "onBackPressed handled by page");
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f18670f = ud();
        yd();
        this.f18671g = ga(this.f18670f);
        this.f18675p = new a();
        td(getContext(), getChildFragmentManager(), this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(Dd(), viewGroup, false);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i11) {
        ti.a aVarAd = Ad();
        if (aVarAd == null) {
            return;
        }
        aVarAd.onPageSelected(i11);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f18673k = (ViewPager) view.findViewById(i.view_pager);
        Od();
    }

    @Override // qi.g
    public void q8(qi.d dVar) {
        this.f18672i = dVar;
    }

    public AbstractPagerAdapter td(Context context, FragmentManager fragmentManager, h hVar) {
        AbstractPagerAdapter abstractPagerAdapterE = this.f18671g.e(getContext(), fragmentManager, hVar);
        this.f18674o = abstractPagerAdapterE;
        return abstractPagerAdapterE;
    }

    public boolean xb(String str) {
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i11) {
    }

    @Override // qi.h
    public void t2(T t11) {
    }

    public void yd() {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i11, float f11, int i12) {
    }
}

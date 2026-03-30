package com.tplink.hellotp.features.onboarding.common.pager.adapter;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.ui.adapter.SmartFragmentStatePagerAdapter;
import com.tplink.hellotp.util.r;
import java.util.List;
import qi.c;
import qi.h;
import ti.a;
import ti.b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractPagerAdapter extends SmartFragmentStatePagerAdapter {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f18676e = "AbstractPagerAdapter";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f18677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<b> f18678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private h f18679d;

    public AbstractPagerAdapter(Context context, FragmentManager fragmentManager, c cVar, h hVar) {
        super(fragmentManager);
        this.f18677b = cVar;
        this.f18679d = hVar;
        this.f18678c = cVar.a(context);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.f18678c.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public Fragment getItem(int i11) {
        try {
            b bVar = this.f18678c.get(i11);
            Fragment fragmentD = this.f18677b.d(i11, bVar);
            a aVar = (a) fragmentD;
            aVar.m4(this.f18679d);
            aVar.Qb(bVar);
            return fragmentD;
        } catch (ClassCastException | IndexOutOfBoundsException e11) {
            r.b(f18676e, r.d(e11));
            return null;
        }
    }
}

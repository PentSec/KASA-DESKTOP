package com.tplink.hellotp.features.featuretutorial;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.ui.adapter.SmartFragmentStatePagerAdapter;
import com.tplink.hellotp.util.r;
import ih.b;
import java.util.List;
import qi.h;
import ti.a;

/* JADX INFO: loaded from: classes3.dex */
public class FeatureTutorialPagerAdapter extends SmartFragmentStatePagerAdapter {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f17705e = "FeatureTutorialPagerAdapter";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f17706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<ti.b> f17707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private h f17708d;

    public FeatureTutorialPagerAdapter(Context context, FragmentManager fragmentManager, b bVar, h hVar) {
        super(fragmentManager);
        this.f17706b = bVar;
        this.f17708d = hVar;
        this.f17707c = bVar.a(context);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.f17707c.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public Fragment getItem(int i11) {
        try {
            Fragment fragmentD = this.f17706b.d(i11, this.f17707c.get(i11));
            ((a) fragmentD).m4(this.f17708d);
            return fragmentD;
        } catch (ClassCastException | IndexOutOfBoundsException e11) {
            r.b(f17705e, r.d(e11));
            return null;
        }
    }
}

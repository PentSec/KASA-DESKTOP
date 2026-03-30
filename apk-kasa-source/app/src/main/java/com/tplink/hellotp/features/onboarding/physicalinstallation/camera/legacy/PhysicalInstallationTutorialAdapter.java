package com.tplink.hellotp.features.onboarding.physicalinstallation.camera.legacy;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.ui.adapter.SmartFragmentStatePagerAdapter;
import com.tplink.hellotp.util.r;
import java.util.List;
import ti.b;

/* JADX INFO: loaded from: classes3.dex */
public class PhysicalInstallationTutorialAdapter extends SmartFragmentStatePagerAdapter {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f19215d = PhysicalInstallationTutorialFragment.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<b> f19216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ih.b f19217c;

    public PhysicalInstallationTutorialAdapter(Context context, FragmentManager fragmentManager, ih.b bVar) {
        super(fragmentManager);
        this.f19217c = bVar;
        this.f19216b = bVar.a(context);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.f19216b.size();
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public Fragment getItem(int i11) {
        try {
            return this.f19217c.d(i11, this.f19216b.get(i11));
        } catch (ClassCastException | IndexOutOfBoundsException e11) {
            r.b(f19215d, r.d(e11));
            return null;
        }
    }
}

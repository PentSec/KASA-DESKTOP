package com.tplink.hellotp.features.kasacare.planview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.PagerAdapter;
import com.tplink.hellotp.data.kasacare.model.KasaCareFeature;
import com.tplink.hellotp.features.kasacare.model.KasaCareSubscriptionPlan;
import com.tplink.hellotp.features.kasacare.model.legacy.DeviceKasaCareInfo;
import com.tplink.hellotp.features.kasacare.planview.featurelistview.KasaCareFeatureListView;
import com.tplink.hellotp.util.w;
import java.util.ArrayList;
import java.util.List;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class KasaCarePlanPageAdapter extends PagerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<KasaCareSubscriptionPlan> f17881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f17882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceKasaCareInfo f17883c;

    public KasaCarePlanPageAdapter(List<KasaCareSubscriptionPlan> list, Context context, DeviceKasaCareInfo deviceKasaCareInfo) {
        this.f17881a = list;
        this.f17882b = context;
        this.f17883c = deviceKasaCareInfo;
    }

    private List<KasaCareFeature> a(int i11) {
        KasaCareSubscriptionPlan kasaCareSubscriptionPlan = this.f17881a.get(i11);
        return kasaCareSubscriptionPlan.getFeatureSets() != null ? (kasaCareSubscriptionPlan.getKasaCareKey().equals(this.f17883c.getKasaCareKey()) && kasaCareSubscriptionPlan.getFeatureSets().containsKey(this.f17883c.getKasaCareFeatureKey())) ? kasaCareSubscriptionPlan.getFeatureSets().get(this.f17883c.getKasaCareFeatureKey()) : kasaCareSubscriptionPlan.getFeatureSets().get("default") : new ArrayList();
    }

    private String b(KasaCareSubscriptionPlan kasaCareSubscriptionPlan) {
        int iA = w.a(this.f17882b, kasaCareSubscriptionPlan.getLocKey());
        return iA == 0 ? kasaCareSubscriptionPlan.getDefaultTitle() : this.f17882b.getString(iA);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NonNull ViewGroup viewGroup, int i11, @NonNull Object obj) {
        viewGroup.removeView((View) obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        List<KasaCareSubscriptionPlan> list = this.f17881a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int i11) {
        try {
            return b(this.f17881a.get(i11));
        } catch (IndexOutOfBoundsException unused) {
            return "Unknown Plan";
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NonNull
    public Object instantiateItem(@NonNull ViewGroup viewGroup, int i11) {
        List<KasaCareFeature> listA = a(i11);
        KasaCareFeatureListView kasaCareFeatureListView = (KasaCareFeatureListView) LayoutInflater.from(viewGroup.getContext()).inflate(j.view_kasa_care_plan_item, viewGroup, false);
        kasaCareFeatureListView.G(listA, Boolean.FALSE);
        viewGroup.addView(kasaCareFeatureListView);
        return kasaCareFeatureListView;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
        return view == obj;
    }
}

package com.tplink.hellotp.features.kasacare.planview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.tplink.hellotp.features.kasacare.KasaCareSubscriptionPlanComparator;
import com.tplink.hellotp.features.kasacare.h;
import com.tplink.hellotp.features.kasacare.model.KasaCareSubscriptionPlan;
import com.tplink.hellotp.features.kasacare.model.KasaCareTerm;
import com.tplink.hellotp.features.kasacare.model.legacy.DeviceKasaCareInfo;
import com.tplink.hellotp.ui.NonSwipeableViewPager;
import com.tplink.hellotp.ui.tab.SlidingSelectorTabLayout;
import com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout;
import com.tplink.hellotp.util.w;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class KasaCarePlanView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f17884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f17885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SlidingSelectorTabLayout f17886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private NonSwipeableViewPager f17887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h f17888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private List<KasaCareSubscriptionPlan> f17889f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f17890g;

    public KasaCarePlanView(Context context) {
        super(context);
    }

    private List<KasaCareSubscriptionPlan> B(List<KasaCareSubscriptionPlan> list, String str) {
        ArrayList arrayList = new ArrayList();
        for (KasaCareSubscriptionPlan kasaCareSubscriptionPlan : list) {
            if (!str.equalsIgnoreCase(kasaCareSubscriptionPlan.getKasaCareKey())) {
                arrayList.add(kasaCareSubscriptionPlan);
            }
        }
        return arrayList;
    }

    private int E(List<KasaCareSubscriptionPlan> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            KasaCareSubscriptionPlan kasaCareSubscriptionPlan = list.get(i11);
            if ("free".equalsIgnoreCase(kasaCareSubscriptionPlan.getKasaCareKey()) || "spot".equalsIgnoreCase(kasaCareSubscriptionPlan.getKasaCareKey())) {
                return i11;
            }
        }
        return -1;
    }

    private KasaCarePlanPageAdapter G(List<KasaCareSubscriptionPlan> list, DeviceKasaCareInfo deviceKasaCareInfo) {
        return new KasaCarePlanPageAdapter(list, getContext(), deviceKasaCareInfo);
    }

    private List<KasaCareSubscriptionPlan> K(DeviceContext deviceContext) {
        DeviceKasaCareInfo deviceKasaCareInfoF = this.f17888e.f(deviceContext);
        List<KasaCareSubscriptionPlan> listC = this.f17888e.c();
        return (deviceKasaCareInfoF == null || !deviceKasaCareInfoF.isEligibleForFreeBasicPlan()) ? B(listC, "free") : B(listC, "spot");
    }

    private String M(KasaCareTerm kasaCareTerm) {
        int iA = w.a(getContext(), kasaCareTerm.getLocKey());
        return iA == 0 ? kasaCareTerm.getTitle() : getContext().getString(iA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(KasaCareSubscriptionPlan kasaCareSubscriptionPlan) {
        if (kasaCareSubscriptionPlan == null || kasaCareSubscriptionPlan.getTerms() == null || kasaCareSubscriptionPlan.getTerms().isEmpty()) {
            this.f17890g.setVisibility(4);
            return;
        }
        this.f17890g.setVisibility(0);
        this.f17890g.setText(M(kasaCareSubscriptionPlan.getTerms().get(0)));
    }

    private void O(List<KasaCareSubscriptionPlan> list) {
        int iE = E(list);
        if (iE == -1) {
            return;
        }
        CustomizableTabLayout.e eVarV = this.f17886c.v(iE);
        N(list.get(iE));
        if (eVarV == null) {
            return;
        }
        eVarV.h();
    }

    private void setupViewPager(com.tplink.hellotp.features.kasacare.planview.a aVar) {
        List<KasaCareSubscriptionPlan> listK = K(aVar.b());
        this.f17889f = listK;
        if (listK == null) {
            return;
        }
        Collections.sort(listK, new KasaCareSubscriptionPlanComparator());
        DeviceKasaCareInfo deviceKasaCareInfoF = this.f17888e.f(aVar.b());
        if (deviceKasaCareInfoF == null) {
            return;
        }
        KasaCarePlanPageAdapter kasaCarePlanPageAdapterG = G(this.f17889f, deviceKasaCareInfoF);
        this.f17887d.setAdapter(kasaCarePlanPageAdapterG);
        this.f17886c.setupWithViewPager(this.f17887d);
        for (int i11 = 0; i11 < this.f17886c.getTabCount(); i11++) {
            CustomizableTabLayout.e eVarV = this.f17886c.v(i11);
            if (eVarV != null) {
                eVarV.n(kasaCarePlanPageAdapterG.getPageTitle(i11));
            }
        }
        O(this.f17889f);
        this.f17887d.addOnPageChangeListener(new a());
    }

    public void A(com.tplink.hellotp.features.kasacare.planview.a aVar) {
        this.f17884a.setText(aVar.c());
        this.f17885b.setText(aVar.a());
        setupViewPager(aVar);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f17884a = (TextView) findViewById(i.kasa_care_plan_view_title);
        this.f17885b = (TextView) findViewById(i.kasa_care_plan_view_description);
        this.f17886c = (SlidingSelectorTabLayout) findViewById(i.layout_sliding_selector_tab);
        this.f17890g = (TextView) findViewById(i.term_text);
        this.f17887d = (NonSwipeableViewPager) findViewById(i.view_pager);
        if (isInEditMode()) {
            return;
        }
        this.f17888e = (h) x7.i.u().h().get(h.class);
    }

    public KasaCarePlanView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public KasaCarePlanView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    class a implements ViewPager.OnPageChangeListener {
        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            KasaCarePlanView.this.N((KasaCareSubscriptionPlan) KasaCarePlanView.this.f17889f.get(i11));
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }
}

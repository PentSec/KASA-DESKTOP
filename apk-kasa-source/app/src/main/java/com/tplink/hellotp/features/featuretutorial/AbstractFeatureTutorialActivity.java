package com.tplink.hellotp.features.featuretutorial;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.util.r;
import me.relex.circleindicator.CircleIndicator;
import pn.d;
import qi.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractFeatureTutorialActivity extends TPActivity {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f17692s = "AbstractFeatureTutorialActivity";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f17693v = pn.a.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ih.b f17694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ViewPager f17695g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CircleIndicator f17696i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f17697k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private FeatureTutorialPagerAdapter f17698o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View.OnClickListener f17699p = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ViewPager.OnPageChangeListener f17700q = new b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private i f17701r = new c();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractFeatureTutorialActivity.this.th();
        }
    }

    class c extends i {
        c() {
        }

        @Override // qi.h
        public void Y4(View view) {
            if (AbstractFeatureTutorialActivity.this.yh(AbstractFeatureTutorialActivity.this.f17695g.getCurrentItem())) {
                AbstractFeatureTutorialActivity.this.th();
            }
        }
    }

    private void Ah() {
        ih.b bVar = this.f17694f;
        if (bVar != null && bVar.c(0)) {
            Dh(false);
        } else if (this.f17698o.getCount() > 1) {
            Dh(true);
        } else {
            Dh(false);
        }
    }

    private void Bh() {
        if (this.f17698o.getCount() > 1) {
            this.f17696i.setViewPager(this.f17695g);
        } else {
            this.f17696i.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Dh(boolean z11) {
        this.f17697k.setVisibility(z11 ? 0 : 4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean xh(@Nullable Fragment fragment) {
        if (fragment == 0 || !(fragment instanceof d)) {
            return false;
        }
        return ((d) fragment).onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean yh(int i11) {
        return i11 == this.f17698o.getCount() - 1;
    }

    public void Ch() {
        ih.b bVarVh = vh();
        this.f17694f = bVarVh;
        if (bVarVh == null) {
            return;
        }
        FeatureTutorialPagerAdapter featureTutorialPagerAdapter = new FeatureTutorialPagerAdapter(this, getSupportFragmentManager(), this.f17694f, this.f17701r);
        this.f17698o = featureTutorialPagerAdapter;
        featureTutorialPagerAdapter.registerDataSetObserver(this.f17696i.getDataSetObserver());
        this.f17695g.setAdapter(this.f17698o);
        this.f17695g.addOnPageChangeListener(this.f17700q);
        Bh();
        Ah();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        int currentItem = this.f17695g.getCurrentItem();
        if (!zh(currentItem)) {
            th();
            return;
        }
        r.a(f17692s, "Page: " + currentItem + " is handling back press.");
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(wh());
        this.f17695g = (ViewPager) findViewById(u7.i.view_pager);
        this.f17696i = (CircleIndicator) findViewById(u7.i.page_indicator);
        View viewFindViewById = findViewById(u7.i.button_link_text);
        this.f17697k = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f17699p);
    }

    protected void th() {
        setResult(-1);
        finish();
    }

    protected int uh() {
        return this.f17695g.getCurrentItem();
    }

    public abstract ih.b vh();

    protected int wh() {
        return j.activity_feature_tutorial;
    }

    protected boolean zh(int i11) {
        if (i11 < 0 || i11 >= this.f17698o.getCount()) {
            return false;
        }
        return xh(this.f17698o.a(i11));
    }

    class b implements ViewPager.OnPageChangeListener {
        b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            ih.b bVar = AbstractFeatureTutorialActivity.this.f17694f;
            if (bVar == null) {
                return;
            }
            if (bVar.c(i11)) {
                AbstractFeatureTutorialActivity.this.Dh(false);
            } else {
                AbstractFeatureTutorialActivity.this.Dh(true);
            }
            try {
                ti.a aVar = (ti.a) AbstractFeatureTutorialActivity.this.f17698o.a(i11);
                if (aVar != null) {
                    aVar.onPageSelected(i11);
                }
            } catch (ClassCastException e11) {
                r.b(AbstractFeatureTutorialActivity.f17692s, r.d(e11));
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

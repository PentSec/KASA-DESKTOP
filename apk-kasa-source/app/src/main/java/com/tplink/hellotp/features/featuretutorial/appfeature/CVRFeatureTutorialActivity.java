package com.tplink.hellotp.features.featuretutorial.appfeature;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.featuretutorial.FeatureTutorialPagerAdapter;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import me.relex.circleindicator.CircleIndicator;
import pn.d;
import qi.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class CVRFeatureTutorialActivity extends TPActivity {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f17711v = "CVRFeatureTutorialActivity";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f17712w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f17713x;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceContext f17714f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ih.b f17715g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ViewPager f17716i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CircleIndicator f17717k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected View f17718o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private FeatureTutorialPagerAdapter f17719p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View.OnClickListener f17720q = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ViewPager.OnPageChangeListener f17721r = new b();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected i f17722s = new c();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CVRFeatureTutorialActivity.this.Kh();
            CVRFeatureTutorialActivity.this.vh();
        }
    }

    class c extends i {
        c() {
        }

        @Override // qi.h
        public void Y4(View view) {
            if (CVRFeatureTutorialActivity.this.Ch(CVRFeatureTutorialActivity.this.f17716i.getCurrentItem())) {
                CVRFeatureTutorialActivity.this.vh();
            }
        }
    }

    static {
        String simpleName = CVRFeatureTutorialActivity.class.getSimpleName();
        f17712w = pn.a.a();
        f17713x = simpleName + ".TAG_TIMEZONE_CONFLICT_DIALOG";
    }

    private static Intent Ah(Context context, @Nullable DeviceContext deviceContext) {
        Intent intent = new Intent(context, (Class<?>) CVRFeatureTutorialActivity.class);
        if (deviceContext != null) {
            intent.putExtra("EXTRA_DEVICE_CONTEXT", Utils.A0(deviceContext));
        }
        return intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean Bh(@Nullable Fragment fragment) {
        if (fragment == 0 || !(fragment instanceof d)) {
            return false;
        }
        return ((d) fragment).onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ch(int i11) {
        return i11 == this.f17719p.getCount() - 1;
    }

    private void Eh() {
        ih.b bVar = this.f17715g;
        if (bVar != null && bVar.c(0)) {
            Hh(false);
        } else if (this.f17719p.getCount() > 1) {
            Hh(true);
        } else {
            Hh(false);
        }
    }

    private void Fh() {
        if (this.f17719p.getCount() > 1) {
            this.f17717k.setViewPager(this.f17716i);
        } else {
            this.f17717k.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Hh(boolean z11) {
        this.f17718o.setVisibility(z11 ? 0 : 4);
    }

    public static void Ih(Activity activity, @Nullable DeviceContext deviceContext) {
        activity.startActivity(Ah(activity, deviceContext));
    }

    private void Jh() {
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_feature_tutorial_begin").e("feature", "CONTINUOUS_VIDEO_RECORDING").g(AnalyticsUtil.a(this.f17714f)).h());
        com.tplink.hellotp.tpanalytics.a.e(com.tplink.hellotp.tpanalytics.b.c().i("device_feature_tutorial_end").e("feature", "CONTINUOUS_VIDEO_RECORDING").g(AnalyticsUtil.a(this.f17714f)).h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Kh() {
        com.tplink.hellotp.tpanalytics.a.a(com.tplink.hellotp.tpanalytics.b.c().i("device_feature_tutorial_end").e("feature", "CONTINUOUS_VIDEO_RECORDING").c("exit_page", xh()).h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vh() {
        wh();
    }

    private void yh() {
        Bundle extras = getIntent().getExtras();
        if (extras != null && extras.containsKey("EXTRA_DEVICE_CONTEXT")) {
            this.f17714f = (DeviceContext) Utils.C(extras.getString("EXTRA_DEVICE_CONTEXT"), DeviceContextImpl.class);
        }
    }

    protected boolean Dh(int i11) {
        if (i11 < 0 || i11 >= this.f17719p.getCount()) {
            return false;
        }
        return Bh(this.f17719p.a(i11));
    }

    public void Gh() {
        ih.b bVarZh = zh();
        this.f17715g = bVarZh;
        if (bVarZh == null) {
            return;
        }
        FeatureTutorialPagerAdapter featureTutorialPagerAdapter = new FeatureTutorialPagerAdapter(this, getSupportFragmentManager(), this.f17715g, this.f17722s);
        this.f17719p = featureTutorialPagerAdapter;
        featureTutorialPagerAdapter.registerDataSetObserver(this.f17717k.getDataSetObserver());
        this.f17716i.setAdapter(this.f17719p);
        this.f17716i.addOnPageChangeListener(this.f17721r);
        Fh();
        Eh();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        int currentItem = this.f17716i.getCurrentItem();
        if (!Dh(currentItem)) {
            wh();
            return;
        }
        r.a(f17711v, "Page: " + currentItem + " is handling back press.");
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Jh();
        setContentView(j.activity_feature_tutorial);
        yh();
        this.f17716i = (ViewPager) findViewById(u7.i.view_pager);
        this.f17717k = (CircleIndicator) findViewById(u7.i.page_indicator);
        View viewFindViewById = findViewById(u7.i.button_link_text);
        this.f17718o = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f17720q);
        Gh();
    }

    protected void wh() {
        setResult(-1);
        finish();
    }

    protected int xh() {
        return this.f17716i.getCurrentItem();
    }

    public ih.b zh() {
        return jh.b.a(this.f17714f, "CONTINUOUS_VIDEO_RECORDING");
    }

    class b implements ViewPager.OnPageChangeListener {
        b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            ih.b bVar = CVRFeatureTutorialActivity.this.f17715g;
            if (bVar == null) {
                return;
            }
            if (bVar.c(i11)) {
                CVRFeatureTutorialActivity.this.Hh(false);
            } else {
                CVRFeatureTutorialActivity.this.Hh(true);
            }
            try {
                ti.a aVar = (ti.a) CVRFeatureTutorialActivity.this.f17719p.a(i11);
                if (aVar != null) {
                    aVar.onPageSelected(i11);
                }
            } catch (ClassCastException e11) {
                r.b(CVRFeatureTutorialActivity.f17711v, r.d(e11));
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

package com.tplink.hellotp.features.thirdpartyintegration.Ifttt;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.setup.installguide.installguideitems.BaseInstallGuideView;
import com.tplink.hellotp.features.setup.installguide.installguideitems.BaseInstallGuideViewModel;
import com.tplink.hellotp.features.thirdpartyintegration.Ifttt.IFTTTInstallGuidePagesAndFlow;
import java.util.ArrayList;
import java.util.List;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class IFTTTSetupActivity extends TPActivity {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ViewPager f21140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Button f21141g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    TextView f21142i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    IFTTTViewPagerAdapter f21143k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    IFTTTInstallGuidePagesAndFlow f21144o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    List<BaseInstallGuideViewModel> f21145p = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    View.OnClickListener f21146q = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    ViewPager.OnPageChangeListener f21147r = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id2 = view.getId();
            if (id2 == i.install_guide_next_button) {
                IFTTTSetupActivity.this.qh(IFTTTInstallGuidePagesAndFlow.IFTTTPageState.BUTTON);
            } else if (id2 == i.sub_text) {
                IFTTTSetupActivity.this.qh(IFTTTInstallGuidePagesAndFlow.IFTTTPageState.SUBTEXT);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean qh(IFTTTInstallGuidePagesAndFlow.IFTTTPageState iFTTTPageState) {
        int iC = this.f21144o.c((this.f21143k.getCount() * 10) + this.f21140f.getCurrentItem(), iFTTTPageState);
        if (iC == -7) {
            ph();
            return true;
        }
        if (iC == -6) {
            try {
                getPackageManager().getPackageInfo("com.ifttt.ifttt", 0);
                startActivityForResult(getPackageManager().getLaunchIntentForPackage("com.ifttt.ifttt"), 9999);
            } catch (PackageManager.NameNotFoundException unused) {
                startActivityForResult(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=com.ifttt.ifttt")), 9999);
            }
            return true;
        }
        if (iC == -5) {
            this.f21140f.setCurrentItem(0);
            List<BaseInstallGuideViewModel> listD = this.f21144o.d(1);
            this.f21145p = listD;
            this.f21143k.a(listD);
            return true;
        }
        if (iC != -3) {
            return iC != -2;
        }
        this.f21140f.setCurrentItem(0);
        List<BaseInstallGuideViewModel> listD2 = this.f21144o.d(0);
        this.f21145p = listD2;
        this.f21143k.a(listD2);
        return true;
    }

    public static void sh(Activity activity) {
        activity.startActivity(new Intent(activity, (Class<?>) IFTTTSetupActivity.class));
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (qh(IFTTTInstallGuidePagesAndFlow.IFTTTPageState.BACK)) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.install_guide_view_with_view_pager);
        ViewPager viewPager = (ViewPager) findViewById(i.view_pager);
        this.f21140f = viewPager;
        viewPager.addOnPageChangeListener(this.f21147r);
        ((TabLayout) findViewById(i.tabDots)).setupWithViewPager(this.f21140f, true);
        this.f21141g = (Button) findViewById(i.install_guide_next_button);
        this.f21142i = (TextView) findViewById(i.sub_text);
        this.f21141g.setVisibility(8);
        this.f21142i.setVisibility(8);
        this.f21141g.setOnClickListener(this.f21146q);
        this.f21142i.setOnClickListener(this.f21146q);
        rh();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
    }

    public void ph() {
        w00.a.i(this);
    }

    public void rh() {
        IFTTTInstallGuidePagesAndFlow iFTTTInstallGuidePagesAndFlow = new IFTTTInstallGuidePagesAndFlow();
        this.f21144o = iFTTTInstallGuidePagesAndFlow;
        List<BaseInstallGuideViewModel> listD = iFTTTInstallGuidePagesAndFlow.d(0);
        this.f21145p = listD;
        IFTTTViewPagerAdapter iFTTTViewPagerAdapter = new IFTTTViewPagerAdapter(this, listD);
        this.f21143k = iFTTTViewPagerAdapter;
        this.f21140f.setAdapter(iFTTTViewPagerAdapter);
    }

    class b implements ViewPager.OnPageChangeListener {
        b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
            if (i11 != IFTTTSetupActivity.this.f21143k.getCount() - 1) {
                IFTTTSetupActivity.this.f21141g.setVisibility(8);
                IFTTTSetupActivity.this.f21142i.setVisibility(8);
                return;
            }
            if (i11 == 1) {
                IFTTTSetupActivity.this.f21141g.setText(p.button_setup_ifttt_uppercase);
            } else if (i11 == 3) {
                IFTTTSetupActivity.this.f21141g.setText(p.button_open_ifttt_uppercase);
                IFTTTSetupActivity.this.f21142i.setText(p.text_exit);
                IFTTTSetupActivity.this.f21142i.setVisibility(0);
            }
            IFTTTSetupActivity.this.f21141g.setVisibility(0);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
        }
    }

    public class IFTTTViewPagerAdapter extends PagerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f21148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<BaseInstallGuideViewModel> f21149b;

        private class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            TextView f21151a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            TextView f21152b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            ImageView f21153c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Button f21154d;

            private a() {
            }

            /* synthetic */ a(IFTTTViewPagerAdapter iFTTTViewPagerAdapter, a aVar) {
                this();
            }
        }

        public IFTTTViewPagerAdapter(Context context, List<BaseInstallGuideViewModel> list) {
            this.f21148a = context;
            this.f21149b = list;
        }

        public void a(List<BaseInstallGuideViewModel> list) {
            this.f21149b.clear();
            this.f21149b.addAll(list);
            notifyDataSetChanged();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.f21149b.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object obj) {
            return -2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i11) {
            View viewInflate = LayoutInflater.from(this.f21148a).inflate(j.view_pager_base_layout_view, (ViewGroup) null);
            a aVar = new a(this, null);
            aVar.f21151a = (TextView) viewInflate.findViewById(i.guide_title);
            aVar.f21152b = (TextView) viewInflate.findViewById(i.guide_text);
            aVar.f21153c = (ImageView) viewInflate.findViewById(i.guide_image);
            Button button = (Button) viewInflate.findViewById(i.install_guide_next_button);
            aVar.f21154d = button;
            button.setVisibility(8);
            ((BaseInstallGuideView) viewInflate).a(this.f21149b.get(i11));
            viewGroup.addView(viewInflate);
            return viewInflate;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i11, Object obj) {
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
    }
}

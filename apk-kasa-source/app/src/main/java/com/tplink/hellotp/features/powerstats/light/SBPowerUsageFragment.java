package com.tplink.hellotp.features.powerstats.light;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.viewpagerindicator.CirclePageIndicator;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import rl.e;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SBPowerUsageFragment extends AbstractMvpFragment<rl.b, rl.a> implements rl.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f20170i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    String f20171k;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SBPowerUsageFragment.this.getActivity().onBackPressed();
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f20173a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ double f20174b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TextView f20175c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ double f20176d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ TextView f20177e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Integer f20178f;

        b(TextView textView, double d11, TextView textView2, double d12, TextView textView3, Integer num) {
            this.f20173a = textView;
            this.f20174b = d11;
            this.f20175c = textView2;
            this.f20176d = d12;
            this.f20177e = textView3;
            this.f20178f = num;
        }

        @Override // java.lang.Runnable
        public void run() {
            TextView textView = this.f20173a;
            double d11 = this.f20174b;
            textView.setText(d11 < 0.0d ? SBPowerUsageFragment.this.getString(p.statistics_not_available) : SBPowerUsageFragment.this.Gd(d11));
            TextView textView2 = this.f20175c;
            double d12 = this.f20176d;
            textView2.setText(d12 < 0.0d ? SBPowerUsageFragment.this.getString(p.statistics_not_available) : SBPowerUsageFragment.this.Gd(d12));
            this.f20177e.setText(SBPowerUsageFragment.this.getResources().getString(p.usage_energy_savings_message2).replace("%lu", String.valueOf(this.f20178f)));
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f20180a;

        c(String str) {
            this.f20180a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(SBPowerUsageFragment.this.getActivity(), this.f20180a, 0).show();
        }
    }

    private class d extends FragmentStatePagerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SBUsageViewFragment f20182a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SBUsageViewFragment f20183b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private SBUsageViewFragment f20184c;

        public d(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        public SBUsageViewFragment a() {
            if (this.f20184c == null) {
                this.f20184c = new SBUsageViewFragment();
                Bundle bundle = new Bundle();
                bundle.putString(this.f20184c.f20191p, SBPowerUsageFragment.this.getString(p.statistics_ave_in__past_30_days_uppercase));
                this.f20184c.setArguments(bundle);
            }
            return this.f20184c;
        }

        public SBUsageViewFragment b() {
            if (this.f20183b == null) {
                this.f20183b = new SBUsageViewFragment();
                Bundle bundle = new Bundle();
                bundle.putString(this.f20183b.f20191p, SBPowerUsageFragment.this.getString(p.statistics_ave_in_past_7_days_uppercase));
                this.f20183b.setArguments(bundle);
            }
            return this.f20183b;
        }

        public SBUsageViewFragment c() {
            if (this.f20182a == null) {
                this.f20182a = new SBUsageViewFragment();
                Bundle bundle = new Bundle();
                bundle.putString(this.f20182a.f20191p, SBPowerUsageFragment.this.getString(p.usage_todays_usage_uppercase));
                this.f20182a.setArguments(bundle);
            }
            return this.f20182a;
        }

        public void d(ql.b bVar) {
            c().Od(bVar.b());
            b().Od(bVar.e());
            a().Od(bVar.c());
        }

        public void e(ql.b bVar) {
            c().Sd(bVar.b());
            b().Sd(bVar.e());
            a().Sd(bVar.c());
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return 3;
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        public Fragment getItem(int i11) {
            if (i11 == 0) {
                return c();
            }
            if (i11 == 1) {
                return b();
            }
            if (i11 != 2) {
                return null;
            }
            return a();
        }
    }

    private void Ed() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f20171k = arguments.getString("EXTRA_KEY_DEVICE_ID");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String Gd(double d11) {
        DecimalFormat decimalFormat = d11 >= 100.0d ? new DecimalFormat("000") : d11 >= 10.0d ? new DecimalFormat(IdManager.DEFAULT_VERSION_NAME) : new DecimalFormat("0.00");
        decimalFormat.setRoundingMode(RoundingMode.HALF_DOWN);
        return decimalFormat.format(d11);
    }

    private void Ld(View view) {
        ViewPager viewPager = (ViewPager) view.findViewById(i.time_pager);
        d dVar = new d(getChildFragmentManager());
        this.f20170i = dVar;
        viewPager.setAdapter(dVar);
        ((CirclePageIndicator) view.findViewById(i.indicator)).setViewPager(viewPager);
        Ed();
        Sd();
    }

    public static SBPowerUsageFragment Od(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", str);
        SBPowerUsageFragment sBPowerUsageFragment = new SBPowerUsageFragment();
        sBPowerUsageFragment.setArguments(bundle);
        return sBPowerUsageFragment;
    }

    private void Sd() {
        Toolbar toolbar = (Toolbar) this.f21518b.findViewById(i.toolbar);
        if (toolbar != null) {
            toolbar.setNavigationIcon(h.icon_back);
            toolbar.setTitle(p.usage_title);
            toolbar.setOnClickListener(new a());
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Dd, reason: merged with bridge method [inline-methods] */
    public rl.a td() {
        return new e(zd0.a.t(this.f21517a), this.f21517a.c(), this.f20171k);
    }

    @Override // rl.b
    public void N1(ql.b bVar) {
        this.f20170i.e(bVar);
    }

    @Override // rl.b
    public void Og(Integer num, double d11, double d12) {
        TextView textView = (TextView) this.f21518b.findViewById(i.today_data_view);
        textView.post(new b(textView, d11, (TextView) this.f21518b.findViewById(i.predict_data_view), d12, (TextView) this.f21518b.findViewById(i.saving_text_view), num));
    }

    @Override // rl.b
    public void b(String str) {
        new Handler(Looper.getMainLooper()).post(new c(str));
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_sb_power_usage, viewGroup, false);
        this.f21518b = viewInflate;
        Ld(viewInflate);
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getPresenter().i();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    @Override // rl.b
    public void x0(ql.b bVar) {
        this.f20170i.d(bVar);
    }
}

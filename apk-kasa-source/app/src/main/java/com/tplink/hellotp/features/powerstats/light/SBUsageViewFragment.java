package com.tplink.hellotp.features.powerstats.light;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.tplink.hellotp.fragment.TPFragment;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SBUsageViewFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f20186f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f20187g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f20188i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private double f20189k = -1.0d;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private double f20190o = -1.0d;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f20191p = "SBUsageViewFragment.TAG_TITLE";

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String strGd;
            TextView textView = SBUsageViewFragment.this.f20186f;
            if (SBUsageViewFragment.this.f20189k < 0.0d) {
                strGd = SBUsageViewFragment.this.getString(p.statistics_not_available);
            } else {
                SBUsageViewFragment sBUsageViewFragment = SBUsageViewFragment.this;
                strGd = sBUsageViewFragment.Gd(sBUsageViewFragment.f20189k);
            }
            textView.setText(strGd);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String strGd;
            TextView textView = SBUsageViewFragment.this.f20187g;
            if (SBUsageViewFragment.this.f20190o < 0.0d) {
                strGd = SBUsageViewFragment.this.getString(p.statistics_not_available);
            } else {
                SBUsageViewFragment sBUsageViewFragment = SBUsageViewFragment.this;
                strGd = sBUsageViewFragment.Gd(sBUsageViewFragment.f20190o);
            }
            textView.setText(strGd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String Gd(double d11) {
        DecimalFormat decimalFormat = d11 >= 100.0d ? new DecimalFormat("000") : d11 >= 10.0d ? new DecimalFormat(IdManager.DEFAULT_VERSION_NAME) : new DecimalFormat("0.00");
        decimalFormat.setRoundingMode(RoundingMode.HALF_DOWN);
        return decimalFormat.format(d11);
    }

    private void Ld() {
        this.f20186f = (TextView) this.f21518b.findViewById(i.energy_data_view);
        this.f20187g = (TextView) this.f21518b.findViewById(i.time_data_view);
        this.f20188i = (TextView) this.f21518b.findViewById(i.title_text_view);
        Wd(getArguments());
    }

    private void Wd(Bundle bundle) {
        if (bundle == null || !bundle.containsKey(this.f20191p)) {
            return;
        }
        this.f20188i.setText(bundle.getString(this.f20191p));
    }

    private void td() {
        this.f20186f.post(new a());
    }

    private void ud() {
        this.f20187g.post(new b());
    }

    public void Od(double d11) {
        this.f20189k = d11;
        if (this.f21519c) {
            td();
        }
    }

    public void Sd(double d11) {
        this.f20190o = d11;
        if (this.f21519c) {
            ud();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_sb_usage_view, viewGroup, false);
        Ld();
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        td();
        ud();
    }
}

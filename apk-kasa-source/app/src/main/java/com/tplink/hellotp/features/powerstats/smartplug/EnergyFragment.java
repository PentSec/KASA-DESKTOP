package com.tplink.hellotp.features.powerstats.smartplug;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import tl.c;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class EnergyFragment extends AbstractMvpFragment<tl.b, tl.a> implements tl.b {
    private static final String H = "EnergyFragment";
    private static final String I = EnergyFragment.class.getSimpleName() + ".EXTRA_KEY_DEVICE_ID";
    private View A;
    private View B;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    String f20214i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    DeviceContext f20215k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f20216o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f20217p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f20218q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f20219r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f20220s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView f20221v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f20222w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f20223x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View f20224y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View f20225z;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EnergyFragment.this.getActivity().onBackPressed();
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ql.b f20227a;

        b(ql.b bVar) {
            this.f20227a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            EnergyFragment.this.f20218q.setText(this.f20227a.e() < 0.0d ? EnergyFragment.this.getString(p.statistics_not_available) : EnergyFragment.this.ce(this.f20227a.e()));
            EnergyFragment.this.f20219r.setText(this.f20227a.f() < 0.0d ? EnergyFragment.this.getString(p.statistics_not_available) : EnergyFragment.this.ce(this.f20227a.f()));
            EnergyFragment.this.f20220s.setText(this.f20227a.c() < 0.0d ? EnergyFragment.this.getString(p.statistics_not_available) : EnergyFragment.this.ce(this.f20227a.c()));
            EnergyFragment.this.f20221v.setText(this.f20227a.d() < 0.0d ? EnergyFragment.this.getString(p.statistics_not_available) : EnergyFragment.this.ce(this.f20227a.d()));
            EnergyFragment.this.f20217p.setText(this.f20227a.b() < 0.0d ? EnergyFragment.this.getString(p.statistics_not_available) : EnergyFragment.this.ce(this.f20227a.b()));
            EnergyFragment.this.je(this.f20227a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String ce(double d11) {
        DecimalFormat decimalFormat = d11 >= 100.0d ? new DecimalFormat("000") : d11 >= 10.0d ? new DecimalFormat(IdManager.DEFAULT_VERSION_NAME) : new DecimalFormat("0.00");
        decimalFormat.setRoundingMode(RoundingMode.HALF_DOWN);
        return decimalFormat.format(d11);
    }

    private void de() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String str = I;
            if (arguments.containsKey(str)) {
                String string = arguments.getString(str);
                this.f20214i = string;
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                this.f20215k = this.f21517a.c().z(this.f20214i);
            }
        }
    }

    public static EnergyFragment fe(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(I, str);
        EnergyFragment energyFragment = new EnergyFragment();
        energyFragment.setArguments(bundle);
        return energyFragment;
    }

    private void initView() {
        this.f20216o = (TextView) this.f21518b.findViewById(i.current_power);
        this.f20217p = (TextView) this.f21518b.findViewById(i.today_total_consumption);
        this.f20218q = (TextView) this.f21518b.findViewById(i.past_7_daily_tv);
        this.f20219r = (TextView) this.f21518b.findViewById(i.past_7_total_comsumption_tv);
        this.f20220s = (TextView) this.f21518b.findViewById(i.past_30_daily_tv);
        this.f20221v = (TextView) this.f21518b.findViewById(i.past_30_total_consumption_tv);
        this.f21518b.findViewById(i.back_exit).setOnClickListener(new a());
        this.f20222w = this.f21518b.findViewById(i.ll_current_runtime);
        this.f20223x = this.f21518b.findViewById(i.ll_total_runtime);
        this.f20224y = this.f21518b.findViewById(i.ll_past7_daily_average);
        this.f20225z = this.f21518b.findViewById(i.ll_past7_total_runtime);
        this.A = this.f21518b.findViewById(i.ll_past30_daily_average);
        this.B = this.f21518b.findViewById(i.ll_past30_total_runtime);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void je(ql.b bVar) {
        this.f20224y.setContentDescription(bVar.e() < 0.0d ? getString(p.talkback_no_validate_data) : String.format("%s, %s %s.", getString(p.statistics_daily_average), ce(bVar.e()), getString(p.talkback_kwh)));
        this.f20225z.setContentDescription(bVar.f() < 0.0d ? getString(p.talkback_no_validate_data) : String.format("%s, %s %s.", getString(p.usage_total_consumption), ce(bVar.f()), getString(p.talkback_kwh)));
        this.A.setContentDescription(bVar.c() < 0.0d ? getString(p.talkback_no_validate_data) : String.format("%s, %s %s.", getString(p.statistics_daily_average), ce(bVar.c()), getString(p.talkback_kwh)));
        this.B.setContentDescription(bVar.d() < 0.0d ? getString(p.talkback_no_validate_data) : String.format("%s, %s %s.", getString(p.usage_total_consumption), ce(bVar.d()), getString(p.talkback_kwh)));
        this.f20223x.setContentDescription(bVar.b() < 0.0d ? getString(p.talkback_no_validate_data) : String.format("%s, %s %s.", getString(p.usage_total_consumption), ce(bVar.b()), getString(p.talkback_kwh)));
    }

    private void le(ql.b bVar) {
        this.f21518b.post(new b(bVar));
    }

    @Override // tl.b
    public void K5(String str) {
        if (!this.f21519c || this.f20216o == null) {
            return;
        }
        try {
            Double dValueOf = Double.valueOf(Double.parseDouble(str));
            this.f20216o.setText(dValueOf.doubleValue() < 0.0d ? getString(p.statistics_not_available) : ce(dValueOf.doubleValue()));
            this.f20222w.setContentDescription(dValueOf.doubleValue() < 0.0d ? getString(p.talkback_no_validate_data) : String.format("%s, %s %s.", getString(p.usage_current_power), ce(dValueOf.doubleValue()), getString(p.talkback_watt)));
        } catch (NumberFormatException unused) {
            r.b(H, "Invalid number" + str);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Wd, reason: merged with bridge method [inline-methods] */
    public c td() {
        if (this.f20215k != null) {
            return new c(zd0.a.t(this.f21517a), this.f20215k);
        }
        return null;
    }

    @Override // tl.b
    public void b(String str) {
        if (this.f21519c) {
            Toast.makeText(getContext(), getString(p.text_something_went_wrong), 0).show();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.activity_energy_statistic, viewGroup, false);
        de();
        initView();
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f22611g == 0 || this.f20215k == null) {
            return;
        }
        getPresenter().i();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        getPresenter().k3();
    }

    @Override // tl.b
    public void x0(ql.b bVar) {
        if (this.f21519c) {
            le(bVar);
        }
    }
}

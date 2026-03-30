package com.tplink.hellotp.features.powerstats.smartextender;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class RunTimeFragment extends AbstractMvpFragment<sl.b, sl.a> implements sl.b {
    private static final String L = RunTimeFragment.class.getSimpleName() + ".EXTRA_KEY_DEVICE_ID";
    private static Long M = 120000L;
    private View A;
    private View B;
    private Handler H = new Handler();
    private Runnable I = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    String f20198i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    DeviceContext f20199k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f20200o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f20201p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f20202q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f20203r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f20204s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView f20205v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f20206w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f20207x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View f20208y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View f20209z;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RunTimeFragment.this.getActivity().onBackPressed();
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ql.b f20211a;

        b(ql.b bVar) {
            this.f20211a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            RunTimeFragment runTimeFragment;
            double dRe;
            String strNe;
            RunTimeFragment.this.f20202q.setText(this.f20211a.e() < 0.0d ? RunTimeFragment.this.getString(p.statistics_not_available) : RunTimeFragment.this.ne(this.f20211a.e()));
            RunTimeFragment.this.f20203r.setText(this.f20211a.f() < 0.0d ? RunTimeFragment.this.getString(p.statistics_not_available) : RunTimeFragment.this.ne(this.f20211a.f()));
            RunTimeFragment.this.f20204s.setText(this.f20211a.c() < 0.0d ? RunTimeFragment.this.getString(p.statistics_not_available) : RunTimeFragment.this.ne(this.f20211a.c()));
            RunTimeFragment.this.f20205v.setText(this.f20211a.d() < 0.0d ? RunTimeFragment.this.getString(p.statistics_not_available) : RunTimeFragment.this.ne(this.f20211a.d()));
            RunTimeFragment.this.f20201p.setText(this.f20211a.b() < 0.0d ? RunTimeFragment.this.getString(p.statistics_not_available) : RunTimeFragment.this.ne(this.f20211a.b()));
            TextView textView = RunTimeFragment.this.f20200o;
            if (RunTimeFragment.this.re() < 0.0d) {
                strNe = RunTimeFragment.this.getString(p.statistics_not_available);
            } else {
                if (RunTimeFragment.this.re() > this.f20211a.b()) {
                    runTimeFragment = RunTimeFragment.this;
                    dRe = this.f20211a.b();
                } else {
                    runTimeFragment = RunTimeFragment.this;
                    dRe = runTimeFragment.re();
                }
                strNe = runTimeFragment.ne(dRe);
            }
            textView.setText(strNe);
            RunTimeFragment.this.xe(this.f20211a);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((AbstractMvpFragment) RunTimeFragment.this).f22611g != null) {
                RunTimeFragment runTimeFragment = RunTimeFragment.this;
                if (runTimeFragment.f20199k != null) {
                    runTimeFragment.getPresenter().i();
                    RunTimeFragment.this.H.postDelayed(RunTimeFragment.this.I, RunTimeFragment.M.longValue());
                }
            }
        }
    }

    private void De(ql.b bVar) {
        this.f21518b.post(new b(bVar));
    }

    private void initView() {
        this.f20200o = (TextView) this.f21518b.findViewById(i.current_runtime);
        this.f20201p = (TextView) this.f21518b.findViewById(i.today_total_runtime);
        this.f20202q = (TextView) this.f21518b.findViewById(i.past_7_daily_tv);
        this.f20203r = (TextView) this.f21518b.findViewById(i.past_7_total_runtime_tv);
        this.f20204s = (TextView) this.f21518b.findViewById(i.past_30_daily_tv);
        this.f20205v = (TextView) this.f21518b.findViewById(i.past_30_total_runtime_tv);
        this.f21518b.findViewById(i.back_exit).setOnClickListener(new a());
        this.f20206w = this.f21518b.findViewById(i.ll_current_runtime);
        this.f20207x = this.f21518b.findViewById(i.ll_total_runtime);
        this.f20208y = this.f21518b.findViewById(i.ll_past7_daily_average);
        this.f20209z = this.f21518b.findViewById(i.ll_past7_total_runtime);
        this.A = this.f21518b.findViewById(i.ll_past30_daily_average);
        this.B = this.f21518b.findViewById(i.ll_past30_total_runtime);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String ne(double d11) {
        DecimalFormat decimalFormat = d11 >= 100.0d ? new DecimalFormat("000") : d11 >= 10.0d ? new DecimalFormat(IdManager.DEFAULT_VERSION_NAME) : new DecimalFormat("0.00");
        decimalFormat.setRoundingMode(RoundingMode.HALF_DOWN);
        return decimalFormat.format(d11);
    }

    private void pe() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String str = L;
            if (arguments.containsKey(str)) {
                this.f20198i = arguments.getString(str);
                this.f20199k = this.f21517a.c().z(this.f20198i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public double re() {
        SmartPlugDeviceState smartPlugDeviceState;
        DeviceContext deviceContext = this.f20199k;
        return ((deviceContext == null || (smartPlugDeviceState = (SmartPlugDeviceState) td0.b.f(deviceContext, SmartPlugDeviceState.class, "IOT.SMARTPLUGSWITCH")) == null || smartPlugDeviceState.getOnTime() == null) ? -1.0d : smartPlugDeviceState.getOnTime().intValue()) / 3600.0d;
    }

    public static RunTimeFragment ve(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(L, str);
        RunTimeFragment runTimeFragment = new RunTimeFragment();
        runTimeFragment.setArguments(bundle);
        return runTimeFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xe(ql.b bVar) {
        this.f20208y.setContentDescription(bVar.e() < 0.0d ? getString(p.talkback_no_validate_data) : getString(p.talkback_runtime_description, getString(p.statistics_daily_average), ne(bVar.e())));
        this.f20209z.setContentDescription(bVar.f() < 0.0d ? getString(p.talkback_no_validate_data) : getString(p.talkback_runtime_description, getString(p.runtime_total), ne(bVar.f())));
        this.A.setContentDescription(bVar.c() < 0.0d ? getString(p.talkback_no_validate_data) : getString(p.talkback_runtime_description, getString(p.statistics_daily_average), ne(bVar.c())));
        this.B.setContentDescription(bVar.d() < 0.0d ? getString(p.talkback_no_validate_data) : getString(p.talkback_runtime_description, getString(p.runtime_total), ne(bVar.d())));
        this.f20207x.setContentDescription(bVar.b() < 0.0d ? getString(p.talkback_no_validate_data) : getString(p.talkback_runtime_description, getString(p.runtime_total), ne(bVar.b())));
        this.f20206w.setContentDescription(re() < 0.0d ? getString(p.talkback_no_validate_data) : re() > bVar.b() ? getString(p.talkback_runtime_description, getString(p.runtime_current), ne(bVar.b())) : getString(p.talkback_runtime_description, getString(p.runtime_current), ne(re())));
    }

    @Override // sl.b
    public void N1(ql.b bVar) {
        if (this.f21519c) {
            De(bVar);
        }
    }

    @Override // sl.b
    public void b(String str) {
        if (this.f21519c) {
            Toast.makeText(getActivity(), str, 0).show();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: me, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public sl.a td() {
        if (this.f20199k != null) {
            return new sl.c(zd0.a.t(this.f21517a), this.f20199k);
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.activity_time_statistic, viewGroup, false);
        pe();
        initView();
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f22611g == 0 || TextUtils.isEmpty(this.f20198i)) {
            return;
        }
        getPresenter().i();
        this.H.postDelayed(this.I, M.longValue());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.H.removeCallbacks(this.I);
    }
}

package com.tplink.iot.weeklyreport;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.card.MaterialCardView;
import com.tplink.iot.adapter.weekyreport.WeeklyReportAdapter;
import com.tplink.iot.databinding.ActivityWeeklyReportHistoryBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.weeklyreport.viewmodel.WeeklyReportViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class WeeklyReportHistoryActivity extends BaseActivity implements SwipeRefreshLayout.OnRefreshListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f62383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WeeklyReportAdapter f62384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WeeklyReportViewModel f62385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ActivityWeeklyReportHistoryBinding f62386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RecyclerView.OnScrollListener f62387e = new a();

    class a extends RecyclerView.OnScrollListener {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i11) {
            super.onScrollStateChanged(recyclerView, i11);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i11, int i12) {
            View childAt;
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager == null || (childAt = layoutManager.getChildAt(recyclerView.getLayoutManager().getChildCount() - 1)) == null) {
                return;
            }
            int bottom = childAt instanceof MaterialCardView ? childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).bottomMargin : childAt.getBottom();
            int bottom2 = recyclerView.getBottom() - recyclerView.getPaddingBottom();
            int position = recyclerView.getLayoutManager().getPosition(childAt);
            if (bottom == bottom2 && position == recyclerView.getLayoutManager().getItemCount() - 1 && !WeeklyReportHistoryActivity.this.f62385c.R()) {
                WeeklyReportHistoryActivity.this.f62385c.H();
            }
        }
    }

    private void initData() {
        this.f62383a = getIntent().getStringExtra("device_id_md5");
        this.f62385c = (WeeklyReportViewModel) new ViewModelProvider(this).get(WeeklyReportViewModel.class);
        this.f62384b = new WeeklyReportAdapter(this, this.f62383a, new ArrayList());
    }

    private void initView() {
        ActivityWeeklyReportHistoryBinding activityWeeklyReportHistoryBinding = (ActivityWeeklyReportHistoryBinding) DataBindingUtil.setContentView(this, R.layout.activity_weekly_report_history);
        this.f62386d = activityWeeklyReportHistoryBinding;
        activityWeeklyReportHistoryBinding.d(this.f62385c);
        this.f62386d.f30574b.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.weeklyreport.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f62398a.ph(view);
            }
        });
        this.f62386d.f30577e.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.f62386d.f30577e.setAdapter(this.f62384b);
        this.f62386d.f30577e.addOnScrollListener(this.f62387e);
        this.f62386d.f30576d.setOnRefreshListener(this);
        List<String> listM = this.f62385c.M();
        if (listM.size() == 0) {
            this.f62385c.H();
        } else {
            this.f62385c.getHasWeeklyHistoryReport().set(true);
            this.f62384b.n(listM, this.f62385c.R());
        }
    }

    private void kh() {
        this.f62385c.B().observe(this, new Observer() { // from class: com.tplink.iot.weeklyreport.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f62394a.lh((Integer) obj);
            }
        });
        this.f62385c.F().observe(this, new Observer() { // from class: com.tplink.iot.weeklyreport.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f62395a.mh((Boolean) obj);
            }
        });
        this.f62385c.D().observe(this, new Observer() { // from class: com.tplink.iot.weeklyreport.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f62396a.nh((Boolean) obj);
            }
        });
        this.f62385c.C().observe(this, new Observer() { // from class: com.tplink.iot.weeklyreport.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f62397a.oh((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lh(Integer num) {
        List<String> listM = this.f62385c.M();
        if (num.intValue() < 0) {
            return;
        }
        this.f62384b.n(listM.subList(num.intValue() * 20, listM.size()), this.f62385c.R());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mh(Boolean bool) {
        if (bool.booleanValue()) {
            this.f62384b.q(this.f62385c.M(), this.f62385c.R());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nh(Boolean bool) {
        if (bool.booleanValue()) {
            this.f62386d.f30573a.b();
        } else {
            this.f62386d.f30573a.a();
            this.f62386d.f30576d.setRefreshing(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oh(Boolean bool) {
        if (bool.booleanValue()) {
            TSnackbar.y(this, getString(R.string.general_failed), 3000).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ph(View view) {
        finish();
    }

    public static void qh(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) WeeklyReportHistoryActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        kh();
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
    public void onRefresh() {
        this.f62385c.S();
    }
}

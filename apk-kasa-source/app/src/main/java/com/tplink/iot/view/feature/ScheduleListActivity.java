package com.tplink.iot.view.feature;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.n0;
import com.tplink.iot.adapter.feature.ScheduleAdapter;
import com.tplink.iot.devices.trv.view.TRVEarlyStartActivity;
import com.tplink.iot.viewmodel.iotcommon.feature.ScheduleViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.g;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.DesiredStatesBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.ScheduleRuleBean;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import uo.i;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class ScheduleListActivity extends BaseActivity implements ScheduleAdapter.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f50067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RecyclerView f50068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PullToRefreshContainer f50069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MenuItem f50070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f50071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f50072f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ScheduleAdapter f50073g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ScheduleViewModel f50074i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f50075k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Comparator<ScheduleRuleBean> f50076o = new e();

    class a implements Observer<List<ScheduleRuleBean>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ScheduleRuleBean> list) {
            ScheduleListActivity.this.f50069c.A();
            int size = 0;
            if (list == null || list.isEmpty()) {
                ScheduleListActivity.this.f50067a.setVisibility(0);
                ScheduleListActivity.this.f50068b.setVisibility(8);
            } else {
                ScheduleListActivity.this.f50067a.setVisibility(8);
                ScheduleListActivity.this.f50068b.setVisibility(0);
                ScheduleListActivity.this.oh(list);
                size = list.size();
            }
            i.M(size);
        }
    }

    class b implements Observer<Boolean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            if (bool == null || !bool.booleanValue()) {
                return;
            }
            ScheduleListActivity.this.f50069c.A();
            f0.A(ScheduleListActivity.this, R.string.common_operation_failed);
        }
    }

    class c implements Observer<n<ScheduleRuleBean>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(n<ScheduleRuleBean> nVar) {
            ScheduleRuleBean scheduleRuleBeanA;
            if (nVar == null || nVar.b() == 0 || (scheduleRuleBeanA = nVar.a()) == null) {
                return;
            }
            scheduleRuleBeanA.setDeleting(false);
            ScheduleListActivity.this.f50073g.notifyDataSetChanged();
            if (nVar.b() == -1012) {
                n0.f();
            } else {
                f0.A(ScheduleListActivity.this, R.string.common_operation_failed);
            }
        }
    }

    class e implements Comparator<ScheduleRuleBean> {
        e() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ScheduleRuleBean scheduleRuleBean, ScheduleRuleBean scheduleRuleBean2) {
            return ScheduleListActivity.this.f50074i.F(scheduleRuleBean.getStartTimeMin()) - ScheduleListActivity.this.f50074i.F(scheduleRuleBean2.getStartTimeMin());
        }
    }

    private void initData() {
        boolean z11 = false;
        boolean booleanExtra = getIntent().getBooleanExtra("is_color_bulb", false);
        ScheduleViewModel scheduleViewModel = this.f50074i;
        ScheduleAdapter scheduleAdapter = new ScheduleAdapter(this, scheduleViewModel.B, booleanExtra, scheduleViewModel.P(), this.f50074i.R(), this.f50074i.E(), this.f50071e);
        this.f50073g = scheduleAdapter;
        scheduleAdapter.w(this);
        this.f50068b.setLayoutManager(new LinearLayoutManager(this));
        this.f50068b.setAdapter(this.f50073g);
        ScheduleViewModel scheduleViewModel2 = this.f50074i;
        if (scheduleViewModel2.f58690x && scheduleViewModel2.f58691y) {
            z11 = true;
        }
        this.f50075k = z11;
    }

    private void lh() {
        setToolbarTitle(getString(R.string.plug_schedule));
        this.f50067a = findViewById(R.id.view_empty);
        this.f50068b = (RecyclerView) findViewById(R.id.recycler_view);
        PullToRefreshContainer pullToRefreshContainer = (PullToRefreshContainer) findViewById(R.id.refresh_layout);
        this.f50069c = pullToRefreshContainer;
        pullToRefreshContainer.setHeader(new g());
        this.f50069c.setEnableFooter(false);
        this.f50069c.setListener(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mh(Integer num) {
        if (num == null || num.intValue() == 0 || num.intValue() == 1001) {
            return;
        }
        if (num.intValue() == 10000) {
            f0.F(this, R.string.schedule_event_conflict);
            return;
        }
        if (num.intValue() == -1012) {
            n0.f();
        } else if (num.intValue() == -1803) {
            f0.C(this, getResources().getString(R.string.schedule_event_conflict));
        } else if (num.intValue() == -1) {
            f0.A(this, R.string.common_operation_failed);
        }
    }

    public static void nh(Context context, String str, boolean z11) {
        Intent intent = new Intent(context, (Class<?>) ScheduleListActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("is_color_bulb", z11);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oh(List<ScheduleRuleBean> list) {
        if (list == null) {
            return;
        }
        Collections.sort(list, this.f50076o);
        this.f50073g.u(list);
    }

    private void ph(boolean z11) {
        MenuItem menuItem = this.f50070d;
        if (menuItem != null) {
            menuItem.setVisible(z11);
        }
    }

    private void qh(DesiredStatesBean desiredStatesBean) {
        if (desiredStatesBean == null) {
            return;
        }
        desiredStatesBean.isTRV = this.f50075k;
    }

    private void rh() {
        this.f50074i.N().observe(this, new a());
        this.f50074i.G().observe(this, new b());
        this.f50074i.M().observe(this, new c());
        this.f50074i.J().observe(this, new Observer() { // from class: ev.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f75433a.mh((Integer) obj);
            }
        });
    }

    @Override // com.tplink.iot.adapter.feature.ScheduleAdapter.f
    public void Q8(ScheduleRuleBean scheduleRuleBean) {
        this.f50074i.V(scheduleRuleBean);
        i.N(this.f50071e);
    }

    @Override // com.tplink.iot.adapter.feature.ScheduleAdapter.f
    public void i5(ScheduleRuleBean scheduleRuleBean) {
        ScheduleDetailActivity.Ih(this, scheduleRuleBean, this.f50071e);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_schedule_list);
        this.f50072f = y.u(this);
        this.f50071e = getIntent().getStringExtra("device_id_md5");
        this.f50074i = (ScheduleViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f50071e)).get(ScheduleViewModel.class);
        lh();
        initData();
        rh();
        this.f50069c.e();
        i.D();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_schedule_list, menu);
        this.f50070d = menu.findItem(R.id.schedule_settings);
        ph(this.f50074i.f58692z);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.plug_schedule_list) {
            if (this.f50073g.getItemCount() >= this.f50074i.L()) {
                f0.I(this, getResources().getString(R.string.smart_action_add_limit_tip, Integer.valueOf(this.f50074i.L())));
            } else {
                ScheduleDetailActivity.Ih(this, null, this.f50071e);
            }
            return true;
        }
        if (menuItem.getItemId() == R.id.schedule_settings && this.f50074i.f58692z) {
            gotoActivityByDeviceIdMD5(TRVEarlyStartActivity.class, this.f50071e);
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        ScheduleAdapter scheduleAdapter;
        super.onResume();
        if (this.f50072f == y.u(this) || (scheduleAdapter = this.f50073g) == null) {
            return;
        }
        scheduleAdapter.notifyDataSetChanged();
        this.f50072f = y.u(this);
    }

    @Override // com.tplink.iot.adapter.feature.ScheduleAdapter.f
    public void td(ScheduleRuleBean scheduleRuleBean) {
        qh(scheduleRuleBean.getDesiredStates());
        this.f50074i.y(scheduleRuleBean, true);
    }

    class d implements PullToRefreshContainer.f {
        d() {
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void onRefresh() {
            ScheduleListActivity.this.f50074i.U();
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void qc() {
        }
    }
}

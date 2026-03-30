package com.tplink.iot.kasadevices.common.feature;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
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
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.ScheduleItemEditResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.ScheduleRuleBean;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import uo.i;
import zy.n;

/* JADX INFO: loaded from: classes4.dex */
public class ScheduleListKasaStyleActivity extends BaseActivity implements ScheduleAdapter.f, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f42248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RecyclerView f42249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PullToRefreshContainer f42250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MenuItem f42251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Button f42252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f42253f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f42254g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ScheduleAdapter f42255i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ScheduleViewModel f42256k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f42257o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Comparator<ScheduleRuleBean> f42258p = new f();

    class a implements Observer<List<ScheduleRuleBean>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ScheduleRuleBean> list) {
            ScheduleListKasaStyleActivity.this.f42250c.A();
            int size = 0;
            if (list == null || list.isEmpty()) {
                ScheduleListKasaStyleActivity.this.f42248a.setVisibility(0);
                ScheduleListKasaStyleActivity.this.f42249b.setVisibility(8);
            } else {
                ScheduleListKasaStyleActivity.this.f42248a.setVisibility(8);
                ScheduleListKasaStyleActivity.this.f42249b.setVisibility(0);
                ScheduleListKasaStyleActivity.this.oh(list);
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
            ScheduleListKasaStyleActivity.this.f42250c.A();
            f0.A(ScheduleListKasaStyleActivity.this, R.string.common_operation_failed);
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
            ScheduleListKasaStyleActivity.this.f42255i.notifyDataSetChanged();
            if (nVar.b() == -1012) {
                n0.f();
            } else {
                f0.A(ScheduleListKasaStyleActivity.this, R.string.common_operation_failed);
            }
        }
    }

    class d implements Observer<ScheduleItemEditResult> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ScheduleItemEditResult scheduleItemEditResult) {
            if (scheduleItemEditResult != null) {
                Integer stateResult = scheduleItemEditResult.getStateResult();
                int position = scheduleItemEditResult.getPosition();
                ScheduleRuleBean scheduleRule = scheduleItemEditResult.getScheduleRule();
                if (stateResult != null) {
                    if (stateResult.intValue() == 0 || stateResult.intValue() == 10000) {
                        ScheduleListKasaStyleActivity.this.f42255i.v(position, scheduleRule);
                        if (stateResult.intValue() == 10000) {
                            f0.F(ScheduleListKasaStyleActivity.this, R.string.schedule_event_conflict);
                            return;
                        }
                        return;
                    }
                    scheduleRule.setEnable(!scheduleRule.isEnable());
                    ScheduleListKasaStyleActivity.this.f42255i.v(position, scheduleRule);
                    if (stateResult.intValue() == -1012) {
                        n0.f();
                        return;
                    }
                    if (stateResult.intValue() == -1803) {
                        ScheduleListKasaStyleActivity scheduleListKasaStyleActivity = ScheduleListKasaStyleActivity.this;
                        f0.C(scheduleListKasaStyleActivity, scheduleListKasaStyleActivity.getResources().getString(R.string.schedule_event_conflict));
                    } else if (stateResult.intValue() == -1) {
                        f0.A(ScheduleListKasaStyleActivity.this, R.string.common_operation_failed);
                    }
                }
            }
        }
    }

    class f implements Comparator<ScheduleRuleBean> {
        f() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ScheduleRuleBean scheduleRuleBean, ScheduleRuleBean scheduleRuleBean2) {
            return ScheduleListKasaStyleActivity.this.f42256k.F(scheduleRuleBean.getStartTimeMin()) - ScheduleListKasaStyleActivity.this.f42256k.F(scheduleRuleBean2.getStartTimeMin());
        }
    }

    private void initData() {
        boolean z11 = false;
        boolean booleanExtra = getIntent().getBooleanExtra("is_color_bulb", false);
        ScheduleViewModel scheduleViewModel = this.f42256k;
        ScheduleAdapter scheduleAdapter = new ScheduleAdapter(this, scheduleViewModel.B, booleanExtra, scheduleViewModel.P(), this.f42256k.R(), this.f42256k.E(), this.f42253f);
        this.f42255i = scheduleAdapter;
        scheduleAdapter.w(this);
        this.f42249b.setLayoutManager(new LinearLayoutManager(this));
        this.f42249b.setAdapter(this.f42255i);
        ScheduleViewModel scheduleViewModel2 = this.f42256k;
        if (scheduleViewModel2.f58690x && scheduleViewModel2.f58691y) {
            z11 = true;
        }
        this.f42257o = z11;
    }

    private void lh() {
        setToolbarTitle(getString(R.string.plug_schedule));
        this.f42248a = findViewById(R.id.view_empty);
        this.f42249b = (RecyclerView) findViewById(R.id.recycler_view);
        Button button = (Button) findViewById(R.id.btn_add_schedule);
        this.f42252e = button;
        button.setOnClickListener(this);
        PullToRefreshContainer pullToRefreshContainer = (PullToRefreshContainer) findViewById(R.id.refresh_layout);
        this.f42250c = pullToRefreshContainer;
        pullToRefreshContainer.setHeader(new g());
        this.f42250c.setEnableFooter(false);
        this.f42250c.setListener(new e());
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
        Intent intent = new Intent(context, (Class<?>) ScheduleListKasaStyleActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("is_color_bulb", z11);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oh(List<ScheduleRuleBean> list) {
        if (list == null) {
            return;
        }
        Collections.sort(list, this.f42258p);
        this.f42255i.u(list);
    }

    private void ph(boolean z11) {
        MenuItem menuItem = this.f42251d;
        if (menuItem != null) {
            menuItem.setVisible(z11);
        }
    }

    private void qh(DesiredStatesBean desiredStatesBean) {
        if (desiredStatesBean == null) {
            return;
        }
        desiredStatesBean.isTRV = this.f42257o;
    }

    private void rh() {
        this.f42256k.N().observe(this, new a());
        this.f42256k.G().observe(this, new b());
        this.f42256k.M().observe(this, new c());
        this.f42256k.J().observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.common.feature.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f42323a.mh((Integer) obj);
            }
        });
        this.f42256k.K().observe(this, new d());
    }

    @Override // com.tplink.iot.adapter.feature.ScheduleAdapter.f
    public void Q8(ScheduleRuleBean scheduleRuleBean) {
        this.f42256k.V(scheduleRuleBean);
        i.N(this.f42253f);
    }

    @Override // com.tplink.iot.adapter.feature.ScheduleAdapter.f
    public void ff(ScheduleRuleBean scheduleRuleBean, int i11) {
        qh(scheduleRuleBean.getDesiredStates());
        this.f42256k.v(scheduleRuleBean, i11, true);
    }

    @Override // com.tplink.iot.adapter.feature.ScheduleAdapter.f
    public void i5(ScheduleRuleBean scheduleRuleBean) {
        ScheduleDetailKasaStyleActivity.Hh(this, scheduleRuleBean, this.f42253f);
        i.a0(this.f42253f);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_add_schedule) {
            ScheduleDetailKasaStyleActivity.Hh(this, null, this.f42253f);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f42254g = y.u(this);
        this.f42253f = getIntent().getStringExtra("device_id_md5");
        this.f42256k = (ScheduleViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f42253f)).get(ScheduleViewModel.class);
        setContentView(R.layout.activity_schedule_list_old_kasa_style);
        lh();
        initData();
        rh();
        this.f42250c.e();
        i.D();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_schedule_list, menu);
        this.f42251d = menu.findItem(R.id.schedule_settings);
        ph(this.f42256k.f58692z);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.plug_schedule_list) {
            if (this.f42255i.getItemCount() >= this.f42256k.L()) {
                f0.I(this, getResources().getString(R.string.smart_action_add_limit_tip, Integer.valueOf(this.f42256k.L())));
            } else {
                ScheduleDetailKasaStyleActivity.Hh(this, null, this.f42253f);
            }
            return true;
        }
        if (menuItem.getItemId() == R.id.schedule_settings && this.f42256k.f58692z) {
            gotoActivityByDeviceIdMD5(TRVEarlyStartActivity.class, this.f42253f);
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        ScheduleAdapter scheduleAdapter;
        super.onResume();
        if (this.f42254g == y.u(this) || (scheduleAdapter = this.f42255i) == null) {
            return;
        }
        scheduleAdapter.notifyDataSetChanged();
        this.f42254g = y.u(this);
    }

    @Override // com.tplink.iot.adapter.feature.ScheduleAdapter.f
    public void td(ScheduleRuleBean scheduleRuleBean) {
        qh(scheduleRuleBean.getDesiredStates());
        this.f42256k.y(scheduleRuleBean, true);
    }

    class e implements PullToRefreshContainer.f {
        e() {
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void onRefresh() {
            ScheduleListKasaStyleActivity.this.f42256k.U();
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void qc() {
        }
    }
}

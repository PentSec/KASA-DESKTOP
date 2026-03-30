package com.tplink.iot.view.group.device;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.group.EditGroupAdapter;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.group.common.GroupThingsInfo;
import com.tplink.iot.view.group.create.CreateGroupActivity;
import com.tplink.iot.viewmodel.group.GroupListViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class DeviceAddGroupListActivity extends BaseActivity implements EditGroupAdapter.a, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private EditGroupAdapter f50419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f50420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MenuItem f50421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f50422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private GroupListViewModel f50423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f50424f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<GroupInfo> f50425g;

    class a implements Observer<List<GroupInfo>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<GroupInfo> list) {
            DeviceAddGroupListActivity deviceAddGroupListActivity = DeviceAddGroupListActivity.this;
            deviceAddGroupListActivity.f50425g = deviceAddGroupListActivity.f50423e.s(DeviceAddGroupListActivity.this.f50424f);
            if (DeviceAddGroupListActivity.this.f50425g == null || DeviceAddGroupListActivity.this.f50425g.isEmpty()) {
                DeviceAddGroupListActivity.this.f50420b.setVisibility(8);
            } else {
                DeviceAddGroupListActivity.this.f50419a.r(DeviceAddGroupListActivity.this.f50425g);
                DeviceAddGroupListActivity.this.f50420b.setVisibility(0);
            }
        }
    }

    class b implements Observer<Boolean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool == null || !bool.booleanValue()) {
                f0.j();
                DeviceAddGroupListActivity.this.qh();
            } else {
                f0.j();
                DeviceAddGroupListActivity.this.finish();
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DeviceAddGroupListActivity.this.f50422d.isEnabled()) {
                DeviceAddGroupListActivity.this.nh();
            }
        }
    }

    private int getLayoutId() {
        return m.i() ? R.layout.activity_add_device_to_group_list_kasaui : R.layout.activity_add_device_to_group_list;
    }

    private void initView() {
        this.f50423e = (GroupListViewModel) ViewModelProviders.of(this).get(GroupListViewModel.class);
        this.f50420b = findViewById(R.id.data_view);
        setToolbarTitle(R.string.device_group_list_add_to_group);
        TextView textView = (TextView) findViewById(R.id.tv_add);
        textView.setText(getString(R.string.device_group_list_add_a_group));
        textView.setOnClickListener(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        if (m.i()) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
        } else {
            recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        }
        EditGroupAdapter editGroupAdapter = new EditGroupAdapter(this);
        this.f50419a = editGroupAdapter;
        editGroupAdapter.s(this);
        this.f50419a.setHasStableIds(true);
        recyclerView.setAdapter(this.f50419a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nh() {
        f0.w(this);
        ArrayList arrayList = new ArrayList();
        for (GroupInfo groupInfo : this.f50419a.q()) {
            if (groupInfo != null && !TextUtils.isEmpty(groupInfo.getId())) {
                arrayList.add(groupInfo.getId());
            }
        }
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(this.f50424f));
        GroupThingsInfo groupThingsInfo = new GroupThingsInfo();
        if (baseALIoTDeviceW0 != null) {
            groupThingsInfo = new GroupThingsInfo(baseALIoTDeviceW0.getDeviceId(), baseALIoTDeviceW0.getDeviceType(), baseALIoTDeviceW0.getDeviceModel(), baseALIoTDeviceW0.getDeviceHwVer());
        }
        this.f50423e.q(groupThingsInfo, arrayList);
    }

    private void oh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f50424f = intent.getStringExtra("device_id");
        }
    }

    public static void ph(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) DeviceAddGroupListActivity.class);
        intent.putExtra("device_id", str);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qh() {
        f0.C(this, getString(R.string.common_operation_failed));
    }

    private void rh(boolean z11) {
        this.f50421c.setEnabled(z11);
        TextView textView = this.f50422d;
        if (textView == null) {
            return;
        }
        textView.setEnabled(z11);
        if (z11) {
            this.f50422d.setAlpha(1.0f);
        } else {
            this.f50422d.setAlpha(0.5f);
        }
    }

    private void sh() {
        this.f50423e.t().observe(this, new a());
        this.f50423e.r().observe(this, new b());
    }

    @Override // com.tplink.iot.adapter.group.EditGroupAdapter.a
    public void k(int i11) {
        if (this.f50421c != null) {
            rh(i11 > 0);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.tv_add) {
            return;
        }
        finish();
        CreateGroupActivity.kh(this, this.f50424f);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getLayoutId());
        oh();
        initView();
        sh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        this.f50421c = menu.findItem(R.id.common_save);
        if (m.i()) {
            this.f50421c.setActionView(R.layout.menu_save_kasa);
            TextView textView = (TextView) this.f50421c.getActionView().findViewById(R.id.menu_save_btn);
            this.f50422d = textView;
            textView.setOnClickListener(new c());
        }
        rh(false);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (!m.i() && menuItem.getItemId() == R.id.common_save) {
            nh();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}

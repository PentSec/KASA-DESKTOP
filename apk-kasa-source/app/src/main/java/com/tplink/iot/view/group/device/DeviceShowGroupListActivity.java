package com.tplink.iot.view.group.device;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.iot.Utils.iot.t;
import com.tplink.iot.adapter.group.GroupAdapter;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.view.group.create.CreateGroupActivity;
import com.tplink.iot.viewmodel.group.GroupListViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.core.m;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Route(path = "/tapoGroup/tapoGroupList")
public class DeviceShowGroupListActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LinearLayout f50429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LinearLayout f50430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f50431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private GroupListViewModel f50432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private GroupAdapter f50433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f50434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<GroupInfo> f50435g;

    class a implements GroupAdapter.a {
        a() {
        }

        @Override // com.tplink.iot.adapter.group.GroupAdapter.a
        public void a(View view, GroupInfo groupInfo) {
            DeviceShowGroupListActivity.this.qh(groupInfo);
        }
    }

    class b implements Observer<List<GroupInfo>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<GroupInfo> list) {
            DeviceShowGroupListActivity deviceShowGroupListActivity = DeviceShowGroupListActivity.this;
            deviceShowGroupListActivity.f50435g = deviceShowGroupListActivity.f50432d.u(list, DeviceShowGroupListActivity.this.f50434f);
            if (DeviceShowGroupListActivity.this.rh()) {
                DeviceShowGroupListActivity.this.f50431c.setText(DeviceShowGroupListActivity.this.getString(R.string.device_group_list_add_to_group));
            } else {
                DeviceShowGroupListActivity.this.f50431c.setText(DeviceShowGroupListActivity.this.getString(R.string.device_group_list_add_a_group));
            }
            if (DeviceShowGroupListActivity.this.f50435g == null || DeviceShowGroupListActivity.this.f50435g.isEmpty()) {
                DeviceShowGroupListActivity.this.uh();
            } else {
                DeviceShowGroupListActivity.this.f50433e.p(DeviceShowGroupListActivity.this.f50435g);
                DeviceShowGroupListActivity.this.vh();
            }
        }
    }

    private int getLayoutId() {
        return m.i() ? R.layout.activity_device_show_group_list_kasaui : R.layout.activity_device_show_group_list;
    }

    private void initView() {
        setToolbarTitle(R.string.groups);
        TextView textView = (TextView) findViewById(R.id.tv_add);
        this.f50431c = textView;
        textView.setText(getString(R.string.device_group_list_add_a_group));
        this.f50431c.setOnClickListener(this);
        this.f50429a = (LinearLayout) findViewById(R.id.ll_content);
        this.f50430b = (LinearLayout) findViewById(R.id.ll_empty);
        this.f50433e = new GroupAdapter(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycle_view_user);
        if (m.i()) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
        } else {
            recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
            recyclerView.setItemAnimator(new DefaultItemAnimator());
        }
        recyclerView.setAdapter(this.f50433e);
        this.f50433e.q(new a());
    }

    private void oh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f50434f = intent.getStringExtra("device_id");
        }
    }

    private void ph() {
        if (rh()) {
            DeviceAddGroupListActivity.ph(this, this.f50434f);
        } else {
            CreateGroupActivity.kh(this, this.f50434f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qh(GroupInfo groupInfo) {
        t.f(this, groupInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean rh() {
        return this.f50432d.v(this.f50434f);
    }

    public static void sh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) DeviceShowGroupListActivity.class);
        intent.putExtra("device_id", str);
        context.startActivity(intent);
    }

    private void th() {
        this.f50432d.t().observe(this, new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uh() {
        this.f50429a.setVisibility(8);
        this.f50430b.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vh() {
        this.f50429a.setVisibility(0);
        this.f50430b.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.tv_add) {
            return;
        }
        ph();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(getLayoutId());
        this.f50432d = (GroupListViewModel) ViewModelProviders.of(this).get(GroupListViewModel.class);
        oh();
        initView();
        th();
    }
}

package com.tplink.iot.view.group.detail;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.adapter.group.EditDeviceAdapter;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.viewmodel.group.DeviceListViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.f0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class GroupEditDeviceListActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private EditDeviceAdapter f50366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RecyclerView f50367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f50368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DeviceListViewModel f50369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f50370e;

    class b implements Observer<List<GroupInfo>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<GroupInfo> list) {
            GroupInfo groupInfoMh = GroupEditDeviceListActivity.this.mh(list);
            if (groupInfoMh == null) {
                GroupEditDeviceListActivity.this.th();
                return;
            }
            List<BaseALIoTDevice> listZ = GroupEditDeviceListActivity.this.f50369d.z(groupInfoMh.getThingNames());
            if (listZ == null || listZ.isEmpty() || GroupEditDeviceListActivity.this.oh(listZ)) {
                GroupEditDeviceListActivity.this.gotoMainActivity();
                return;
            }
            com.tplink.iot.viewmodel.home.j.k(listZ);
            GroupEditDeviceListActivity.this.f50366a.x(listZ, g80.e.D(groupInfoMh), true);
            GroupEditDeviceListActivity.this.sh();
        }
    }

    class c implements Observer<Boolean> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool != null && bool.booleanValue()) {
                f0.j();
            } else {
                f0.j();
                GroupEditDeviceListActivity.this.qh();
            }
        }
    }

    class d implements TPLongMaterialDialogV2.c {
        d() {
        }

        @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
        public void onClick(View view) {
            GroupEditDeviceListActivity.this.rh();
        }
    }

    private void initView() {
        this.f50369d = (DeviceListViewModel) ViewModelProviders.of(this).get(DeviceListViewModel.class);
        setToolbarTitle(getString(R.string.group_settings));
        ((ViewGroup) findViewById(R.id.layout_remove_bottom)).setVisibility(0);
        TextView textView = (TextView) findViewById(R.id.tv_add);
        TextView textView2 = (TextView) findViewById(R.id.tv_remove);
        textView2.setEnabled(false);
        textView2.setAlpha(0.6f);
        this.f50368c = findViewById(R.id.layout_empty);
        this.f50367b = (RecyclerView) findViewById(R.id.recycler_view);
        if (m.i()) {
            this.f50367b.setLayoutManager(new LinearLayoutManager(this));
        } else {
            this.f50367b.setLayoutManager(new GridLayoutManager(this, 2));
        }
        EditDeviceAdapter editDeviceAdapter = new EditDeviceAdapter(this);
        this.f50366a = editDeviceAdapter;
        editDeviceAdapter.setHasStableIds(true);
        this.f50366a.y(new a(textView2));
        this.f50367b.setAdapter(this.f50366a);
        textView.setOnClickListener(this);
        textView2.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public GroupInfo mh(List<GroupInfo> list) {
        for (GroupInfo groupInfo : list) {
            if (groupInfo != null && groupInfo.getId() != null && groupInfo.getId().equals(this.f50370e)) {
                return groupInfo;
            }
        }
        return null;
    }

    private void nh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f50370e = intent.getStringExtra(FirebaseAnalytics.Param.GROUP_ID);
        }
        if (this.f50370e == null) {
            this.f50370e = "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean oh(List<BaseALIoTDevice> list) {
        Iterator<BaseALIoTDevice> it = list.iterator();
        while (it.hasNext()) {
            if (!it.next().isDeviceOffLine()) {
                return false;
            }
        }
        return true;
    }

    public static void ph(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) GroupEditDeviceListActivity.class);
        intent.putExtra(FirebaseAnalytics.Param.GROUP_ID, str);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qh() {
        f0.C(this, getString(R.string.common_operation_failed));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rh() {
        List<BaseALIoTDevice> listV = this.f50366a.v();
        if (listV == null || listV.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : listV) {
            if (baseALIoTDevice != null && baseALIoTDevice.getDeviceId() != null) {
                arrayList.add(baseALIoTDevice.getDeviceId());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        f0.w(this);
        this.f50369d.A(this.f50370e, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sh() {
        this.f50368c.setVisibility(8);
        this.f50367b.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void th() {
        this.f50368c.setVisibility(0);
        this.f50367b.setVisibility(8);
    }

    private void uh() {
        new TPLongMaterialDialogV2.Builder(this).g(getString(R.string.remove_device_from_group_tip)).i(R.string.common_cancel, R.color.common_iot_light_black, null).l(R.string.remove_device_from_group, R.color.common_iot_red, new d()).d(8, 8).setCancelable(false).c(false).create().show();
    }

    private void vh() {
        this.f50369d.y().observe(this, new b());
        this.f50369d.v().observe(this, new c());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.tv_add) {
            GroupAddDeviceListActivity.qh(this, this.f50370e);
        } else {
            if (id2 != R.id.tv_remove) {
                return;
            }
            uh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_group_edit_device_list);
        nh();
        initView();
        vh();
    }

    class a implements EditDeviceAdapter.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f50371a;

        a(TextView textView) {
            this.f50371a = textView;
        }

        @Override // com.tplink.iot.adapter.group.EditDeviceAdapter.a
        public void k(int i11) {
            if (i11 > 0) {
                this.f50371a.setEnabled(true);
                this.f50371a.setAlpha(1.0f);
            } else {
                this.f50371a.setEnabled(false);
                this.f50371a.setAlpha(0.6f);
            }
        }

        @Override // com.tplink.iot.adapter.group.EditDeviceAdapter.a
        public void e1() {
        }
    }
}

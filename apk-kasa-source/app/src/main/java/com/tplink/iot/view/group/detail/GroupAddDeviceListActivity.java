package com.tplink.iot.view.group.detail;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.Utils.iot.t;
import com.tplink.iot.adapter.group.DeviceAdapter;
import com.tplink.iot.adapter.group.EditDeviceAdapter;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.group.common.GroupThingsInfo;
import com.tplink.iot.viewmodel.group.DeviceListViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import uo.m;

/* JADX INFO: loaded from: classes5.dex */
public class GroupAddDeviceListActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private EditDeviceAdapter f50264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceAdapter f50265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f50266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f50267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f50268e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f50269f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DeviceListViewModel f50270g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f50271i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private GroupInfo f50272k;

    class a implements EditDeviceAdapter.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Button f50273a;

        a(Button button) {
            this.f50273a = button;
        }

        @Override // com.tplink.iot.adapter.group.EditDeviceAdapter.a
        public void e1() {
            if (g80.e.D(GroupAddDeviceListActivity.this.f50272k)) {
                GroupAddDeviceListActivity groupAddDeviceListActivity = GroupAddDeviceListActivity.this;
                f0.C(groupAddDeviceListActivity, groupAddDeviceListActivity.getString(R.string.trv_group_devices_limit, "10"));
            } else {
                GroupAddDeviceListActivity groupAddDeviceListActivity2 = GroupAddDeviceListActivity.this;
                f0.C(groupAddDeviceListActivity2, groupAddDeviceListActivity2.getString(R.string.group_devices_limit, "32"));
            }
        }

        @Override // com.tplink.iot.adapter.group.EditDeviceAdapter.a
        public void k(int i11) {
            this.f50273a.setEnabled(i11 > 0);
        }
    }

    class b implements Observer<List<GroupInfo>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<GroupInfo> list) {
            GroupAddDeviceListActivity groupAddDeviceListActivity = GroupAddDeviceListActivity.this;
            groupAddDeviceListActivity.f50272k = groupAddDeviceListActivity.mh(list);
            if (GroupAddDeviceListActivity.this.f50272k == null) {
                GroupAddDeviceListActivity.this.th();
            } else {
                GroupAddDeviceListActivity.this.oh();
            }
        }
    }

    class c implements Observer<Integer> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            f0.j();
            if (num != null) {
                if (num.intValue() == 0) {
                    GroupAddDeviceListActivity.this.finish();
                    m.b();
                } else if (num.intValue() == 15017) {
                    GroupAddDeviceListActivity.this.uh();
                } else {
                    GroupAddDeviceListActivity.this.rh();
                }
            }
        }
    }

    private void initView() {
        this.f50270g = (DeviceListViewModel) ViewModelProviders.of(this).get(DeviceListViewModel.class);
        setToolbarTitle(getString(R.string.home_group_device_empty_add));
        Button button = (Button) findViewById(R.id.btn_bottom);
        button.setText(getString(R.string.common_save));
        button.setEnabled(false);
        button.setOnClickListener(this);
        this.f50269f = findViewById(R.id.layout_empty);
        this.f50266c = findViewById(R.id.layout_device);
        this.f50267d = findViewById(R.id.layout_available_device);
        this.f50268e = findViewById(R.id.layout_old_device);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        if (com.tplink.libbaseui.base.core.m.i()) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
        } else {
            recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        }
        EditDeviceAdapter editDeviceAdapter = new EditDeviceAdapter(this);
        this.f50264a = editDeviceAdapter;
        editDeviceAdapter.setHasStableIds(true);
        this.f50264a.y(new a(button));
        recyclerView.setAdapter(this.f50264a);
        RecyclerView recyclerView2 = (RecyclerView) findViewById(R.id.recycler_view_old_device);
        if (com.tplink.libbaseui.base.core.m.i()) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(this));
        } else {
            recyclerView2.setLayoutManager(new GridLayoutManager(this, 2));
        }
        DeviceAdapter deviceAdapter = new DeviceAdapter(this);
        this.f50265b = deviceAdapter;
        deviceAdapter.setHasStableIds(true);
        recyclerView2.setAdapter(this.f50265b);
    }

    private void lh() {
        boolean z11;
        List<BaseALIoTDevice> listV = this.f50264a.v();
        if (listV == null || listV.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : listV) {
            if (baseALIoTDevice != null && baseALIoTDevice.getDeviceId() != null) {
                arrayList.add(new GroupThingsInfo(baseALIoTDevice.getDeviceId(), baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceModel(), baseALIoTDevice.getDeviceHwVer()));
            }
        }
        GroupInfo groupInfo = this.f50272k;
        if (groupInfo != null && groupInfo.getThings() != null) {
            for (GroupThingsInfo groupThingsInfo : this.f50272k.getThings()) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((GroupThingsInfo) it.next()).getThingName().equals(groupThingsInfo.getThingName())) {
                            z11 = true;
                            break;
                        }
                    } else {
                        z11 = false;
                        break;
                    }
                }
                if (!z11) {
                    arrayList.add(groupThingsInfo);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        f0.w(this);
        this.f50270g.r(this.f50271i, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public GroupInfo mh(List<GroupInfo> list) {
        for (GroupInfo groupInfo : list) {
            if (groupInfo != null && groupInfo.getId() != null && groupInfo.getId().equals(this.f50271i)) {
                return groupInfo;
            }
        }
        return null;
    }

    private void nh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f50271i = intent.getStringExtra(FirebaseAnalytics.Param.GROUP_ID);
        }
        if (this.f50271i == null) {
            this.f50271i = "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oh() {
        List<BaseALIoTDevice> listT = this.f50270g.t();
        if (listT == null || listT.isEmpty()) {
            th();
            return;
        }
        List<String> thingNames = this.f50272k.getThingNames();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : listT) {
            if (baseALIoTDevice != null && ph(thingNames, baseALIoTDevice.getDeviceId()) && baseALIoTDevice.isSupportGroup()) {
                if (baseALIoTDevice.isSupportIoTCloud()) {
                    if (baseALIoTDevice.isTapoBulb() || baseALIoTDevice.isTapoProtocolSwitch() || baseALIoTDevice.isTapoProtocolPlug() || baseALIoTDevice.isEnergy()) {
                        arrayList.add(baseALIoTDevice);
                    } else if (baseALIoTDevice.isKasa()) {
                        ALKasaDevice aLKasaDevice = (ALKasaDevice) baseALIoTDevice;
                        if (aLKasaDevice.isKasaBulb() || (aLKasaDevice.isKasaPlug() && (!td0.b.y(aLKasaDevice.getDeviceContext()) || !td0.b.Q(aLKasaDevice.getDeviceContext())))) {
                            arrayList.add(baseALIoTDevice);
                        }
                    }
                } else if (t.h(baseALIoTDevice)) {
                    arrayList2.add(baseALIoTDevice);
                }
            }
        }
        if (arrayList.isEmpty() && arrayList2.isEmpty()) {
            th();
            return;
        }
        sh();
        if (arrayList.isEmpty()) {
            this.f50267d.setVisibility(8);
        } else {
            com.tplink.iot.viewmodel.home.j.f(arrayList);
            this.f50264a.w(arrayList, true, this.f50270g.w(this.f50272k), g80.e.D(this.f50272k), false);
            this.f50267d.setVisibility(0);
        }
        if (arrayList2.isEmpty()) {
            this.f50268e.setVisibility(8);
            return;
        }
        com.tplink.iot.viewmodel.home.j.f(arrayList2);
        this.f50265b.n(arrayList2);
        this.f50268e.setVisibility(0);
    }

    private boolean ph(List<String> list, String str) {
        return list == null || !list.contains(str);
    }

    public static void qh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) GroupAddDeviceListActivity.class);
        intent.putExtra(FirebaseAnalytics.Param.GROUP_ID, str);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rh() {
        f0.C(this, getString(R.string.common_operation_failed));
    }

    private void sh() {
        this.f50269f.setVisibility(8);
        this.f50266c.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void th() {
        this.f50269f.setVisibility(0);
        this.f50266c.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uh() {
        if (g80.e.D(this.f50272k)) {
            f0.C(this, getString(R.string.trv_group_devices_limit, "10"));
        } else {
            f0.C(this, getString(R.string.group_devices_limit, "32"));
        }
    }

    private void vh() {
        this.f50270g.y().observe(this, new b());
        this.f50270g.s().observe(this, new c());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.btn_bottom) {
            return;
        }
        lh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_group_add_device_list);
        nh();
        initView();
        vh();
    }
}

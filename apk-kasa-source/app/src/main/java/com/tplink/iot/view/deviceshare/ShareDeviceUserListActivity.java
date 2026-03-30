package com.tplink.iot.view.deviceshare;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.iot.adapter.deviceshare.DeviceShareUserAdapter;
import com.tplink.iot.viewmodel.deviceshare.DeviceShareViewModel;
import com.tplink.iot.viewmodel.home.m;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libcloud.enumerate.EnumUserRole;
import com.tplink.libiotcloud.bean.TCDeviceUserInfoBean;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import uo.q;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class ShareDeviceUserListActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LinearLayout f49912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LinearLayout f49913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceShareViewModel f49914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<TCDeviceUserInfoBean> f49915d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DeviceShareUserAdapter f49916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BaseALIoTDevice f49917f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MenuItem f49918g;

    class a implements DeviceShareUserAdapter.d {
        a() {
        }

        @Override // com.tplink.iot.adapter.deviceshare.DeviceShareUserAdapter.d
        public void c(View view, int i11) {
            ShareDeviceUserListActivity shareDeviceUserListActivity = ShareDeviceUserListActivity.this;
            shareDeviceUserListActivity.ph((TCDeviceUserInfoBean) shareDeviceUserListActivity.f49915d.get(i11));
        }

        @Override // com.tplink.iot.adapter.deviceshare.DeviceShareUserAdapter.d
        public void d(View view, int i11) {
            ShareDeviceUserListActivity.this.Ch(i11);
        }
    }

    class b implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f49920a;

        b(int i11) {
            this.f49920a = i11;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            ShareDeviceUserListActivity.this.yh(this.f49920a);
            q.z();
        }
    }

    class c implements TPMaterialDialogV2.d {
        c() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            ShareDeviceUserListActivity.this.xh();
            q.y();
        }
    }

    class d implements Observer<List<BaseALIoTDevice>> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<BaseALIoTDevice> list) {
            ShareDeviceUserListActivity.this.Eh(list);
        }
    }

    class e implements Observer<n<CloudResult<Void>>> {
        e() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<CloudResult<Void>> nVar) {
            f0.j();
            if (nVar == null || nVar.b() != 0) {
                ShareDeviceUserListActivity.this.vh();
            }
        }
    }

    class f implements TPMaterialDialogV2.d {
        f() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            ShareDeviceUserListActivity.this.oh();
        }
    }

    class g implements Comparator<TCDeviceUserInfoBean> {
        g() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(TCDeviceUserInfoBean tCDeviceUserInfoBean, TCDeviceUserInfoBean tCDeviceUserInfoBean2) {
            if (tCDeviceUserInfoBean == null) {
                return 1;
            }
            String strC = dv.a.c(tCDeviceUserInfoBean);
            if (TextUtils.isEmpty(strC)) {
                return 1;
            }
            if (tCDeviceUserInfoBean2 == null) {
                return -1;
            }
            String strC2 = dv.a.c(tCDeviceUserInfoBean2);
            if (TextUtils.isEmpty(strC2)) {
                return -1;
            }
            return strC.compareToIgnoreCase(strC2);
        }
    }

    private void Ah() {
        BaseALIoTDevice baseALIoTDevice = this.f49917f;
        if (baseALIoTDevice == null) {
            return;
        }
        if (baseALIoTDevice.isTapoCamera()) {
            m.i(this, new f());
        } else {
            oh();
        }
    }

    private void Bh() {
        TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(this);
        builder.setMessage(R.string.share_device_share_device_clear_all);
        builder.c(false);
        builder.setCancelable(false);
        builder.o(R.string.share_device_share_device_clear, R.color.common_iot_red, new c());
        builder.l(R.string.common_cancel, R.color.common_iot_light_black, null);
        builder.g(8, 8);
        builder.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ch(int i11) {
        TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(this);
        builder.setMessage(R.string.share_device_share_device_delete);
        builder.c(false);
        builder.setCancelable(false);
        builder.o(R.string.delete, R.color.common_iot_red, new b(i11));
        builder.l(R.string.common_cancel, R.color.common_iot_light_black, null);
        builder.g(8, 8);
        builder.create().show();
    }

    private void Dh() {
        Collections.sort(this.f49915d, new g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Eh(List<BaseALIoTDevice> list) {
        BaseALIoTDevice baseALIoTDevice;
        if (list != null && !list.isEmpty() && (baseALIoTDevice = this.f49917f) != null && baseALIoTDevice.isHasThingOrCloudDevice()) {
            Iterator<BaseALIoTDevice> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                BaseALIoTDevice next = it.next();
                if (next.isHasThingOrCloudDevice() && !TextUtils.isEmpty(next.getDeviceId()) && next.getDeviceId().equals(this.f49917f.getDeviceId())) {
                    this.f49917f = next;
                    sh();
                    break;
                }
            }
        }
        Fh();
    }

    private void Fh() {
        qh();
        rh();
        if (this.f49915d.isEmpty()) {
            this.f49912a.setVisibility(8);
            this.f49913b.setVisibility(0);
        } else {
            this.f49912a.setVisibility(0);
            this.f49913b.setVisibility(8);
            this.f49916e.notifyDataSetChanged();
        }
    }

    private void initView() {
        rh();
        this.f49912a = (LinearLayout) findViewById(R.id.ll_content);
        this.f49913b = (LinearLayout) findViewById(R.id.ll_empty);
        findViewById(R.id.tv_device_share).setOnClickListener(this);
        Dh();
        this.f49916e = new DeviceShareUserAdapter(this, this.f49915d);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycle_view_user);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        recyclerView.setAdapter(this.f49916e);
        this.f49916e.o(new a());
    }

    private String mh() {
        BaseALIoTDevice baseALIoTDevice = this.f49917f;
        if (baseALIoTDevice != null) {
            return baseALIoTDevice.getDeviceType();
        }
        return null;
    }

    private void nh() {
        BaseALIoTDevice baseALIoTDeviceW0;
        Intent intent = getIntent();
        if (intent == null || (baseALIoTDeviceW0 = TPIoTClientManager.W0(intent.getStringExtra("device_id_md5"))) == null) {
            return;
        }
        this.f49917f = baseALIoTDeviceW0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oh() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f49917f);
        AddShareDeviceActivity.Ch(this, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ph(TCDeviceUserInfoBean tCDeviceUserInfoBean) {
        ShareDeviceUserDetailActivity.ih(this, this.f49917f.getDeviceId(), tCDeviceUserInfoBean, this.f49917f.isTapoSubDevice());
    }

    private void qh() {
        MenuItem menuItem = this.f49918g;
        if (menuItem == null) {
            return;
        }
        List<TCDeviceUserInfoBean> list = this.f49915d;
        menuItem.setEnabled((list == null || list.isEmpty()) ? false : true);
    }

    private void rh() {
        BaseALIoTDevice baseALIoTDevice = this.f49917f;
        if (baseALIoTDevice != null) {
            setToolbarTitle(com.tplink.iot.Utils.iot.q.h(this, baseALIoTDevice.getDeviceType(), this.f49917f.getDeviceName(), this.f49917f.getDeviceModel()));
        } else {
            setToolbarTitle(R.string.share_device_share_devices);
        }
    }

    private void sh() {
        List<TCDeviceUserInfoBean> userInfo = this.f49917f.getDeviceManagerInfo() != null ? this.f49917f.getDeviceManagerInfo().getUserInfo() : null;
        if (userInfo == null || userInfo.isEmpty()) {
            return;
        }
        this.f49915d.clear();
        for (TCDeviceUserInfoBean tCDeviceUserInfoBean : userInfo) {
            if (tCDeviceUserInfoBean != null && tCDeviceUserInfoBean.getRole() == EnumUserRole.ROLE_USER) {
                this.f49915d.add(tCDeviceUserInfoBean);
            }
        }
        Dh();
        this.f49914c.p0(this.f49915d);
        this.f49914c.o0(this.f49915d);
    }

    private boolean th() {
        return this.f49915d.size() >= dv.a.d(mh());
    }

    public static void uh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) ShareDeviceUserListActivity.class);
        intent.putExtra("device_id_md5", str);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vh() {
        f0.C(this, getString(R.string.common_operation_failed));
    }

    private void wh(List<String> list) {
        f0.w(this);
        this.f49914c.i0(this.f49917f.getDeviceId(), list, this.f49917f.isTapoSubDevice());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xh() {
        ArrayList arrayList = new ArrayList();
        Iterator<TCDeviceUserInfoBean> it = this.f49915d.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getCloudUserName());
        }
        wh(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yh(int i11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f49915d.get(i11).getCloudUserName());
        wh(arrayList);
    }

    private void zh() {
        this.f49914c.U().observe(this, new d());
        this.f49914c.Y().observe(this, new e());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.tv_device_share) {
            return;
        }
        if (th()) {
            f0.C(this, dv.a.a(this, mh()));
        } else {
            Ah();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_device_share_user_list);
        this.f49914c = (DeviceShareViewModel) ViewModelProviders.of(this).get(DeviceShareViewModel.class);
        nh();
        initView();
        zh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_device_share_user_list, menu);
        this.f49918g = menu.findItem(R.id.action_clear_all);
        qh();
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_clear_all) {
            Bh();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        BaseALIoTDevice baseALIoTDevice = this.f49917f;
        if (baseALIoTDevice == null || !baseALIoTDevice.isHasThingOrCloudDevice()) {
            return;
        }
        BaseALIoTDevice baseALIoTDevice2 = this.f49917f;
        if (baseALIoTDevice2 instanceof ALKasaDevice) {
            return;
        }
        this.f49914c.P(baseALIoTDevice2.getDeviceId(), this.f49917f.isTapoSubDevice());
    }
}

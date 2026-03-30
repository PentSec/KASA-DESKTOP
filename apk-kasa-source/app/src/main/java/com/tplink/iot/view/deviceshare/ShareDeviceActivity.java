package com.tplink.iot.view.deviceshare;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.iot.adapter.deviceshare.DeviceShareOwnerSharedAdapter;
import com.tplink.iot.adapter.deviceshare.DeviceShareOwnerUnsharedAdapter;
import com.tplink.iot.adapter.deviceshare.DeviceSharePullingAdapter;
import com.tplink.iot.adapter.deviceshare.DeviceSharePullingDecoration;
import com.tplink.iot.adapter.deviceshare.DeviceShareUserDeviceAdapter;
import com.tplink.iot.cloud.bean.share.EnumDeviceShareAction;
import com.tplink.iot.cloud.bean.share.params.DeviceShareActionListParams;
import com.tplink.iot.cloud.bean.share.params.DeviceShareActionParams;
import com.tplink.iot.cloud.bean.share.result.ShareDeviceResult;
import com.tplink.iot.viewmodel.deviceshare.DeviceShareViewModel;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libcloud.enumerate.EnumUserRole;
import com.tplink.libiotcloud.bean.DeviceManagerInfoBean;
import com.tplink.libiotcloud.bean.TCDeviceUserInfoBean;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import uo.q;

/* JADX INFO: loaded from: classes5.dex */
public class ShareDeviceActivity extends BaseActivity implements View.OnClickListener, DeviceSharePullingAdapter.c {
    private DeviceShareOwnerSharedAdapter H;
    private DeviceShareOwnerUnsharedAdapter I;
    private DeviceShareUserDeviceAdapter L;
    private DeviceSharePullingAdapter M;
    private boolean P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f49869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f49870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f49871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f49872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ViewGroup f49873e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ViewGroup f49874f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ViewGroup f49875g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ViewGroup f49876i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ViewGroup f49877k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ViewGroup f49878o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ViewGroup f49879p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ViewGroup f49880q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private RecyclerView f49881r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f49882s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView f49883v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private PullToRefreshContainer f49884w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private DeviceShareViewModel f49885x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List<BaseALIoTDevice> f49886y = new ArrayList();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private List<BaseALIoTDevice> f49887z = new ArrayList();
    private List<BaseALIoTDevice> A = new ArrayList();
    private List<ShareDeviceResult> B = new ArrayList();
    private boolean Q = false;

    class a implements Observer<zy.n<CloudResult<Void>>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable zy.n<CloudResult<Void>> nVar) {
            f0.j();
            if (nVar == null || nVar.b() != 0) {
                ShareDeviceActivity.this.Hh();
            }
        }
    }

    class b implements Observer<List<ShareDeviceResult>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<ShareDeviceResult> list) {
            ShareDeviceActivity.this.B.clear();
            if (list != null && !list.isEmpty()) {
                for (ShareDeviceResult shareDeviceResult : list) {
                    if (!shareDeviceResult.getExpired().booleanValue()) {
                        ShareDeviceActivity.this.B.add(shareDeviceResult);
                    }
                }
            }
            ShareDeviceActivity.this.Rh();
            ShareDeviceActivity.this.M.t(ShareDeviceActivity.this.B);
            if (ShareDeviceActivity.this.B == null || ShareDeviceActivity.this.B.isEmpty()) {
                ShareDeviceActivity.this.f49881r.setVisibility(8);
                ShareDeviceActivity.this.f49882s.setVisibility(8);
            } else {
                ShareDeviceActivity.this.f49880q.setVisibility(8);
                ShareDeviceActivity.this.f49879p.setVisibility(0);
                ShareDeviceActivity.this.f49881r.setVisibility(0);
                ShareDeviceActivity.this.f49882s.setVisibility(0);
                TextView textView = ShareDeviceActivity.this.f49882s;
                ShareDeviceActivity shareDeviceActivity = ShareDeviceActivity.this;
                textView.setText(shareDeviceActivity.getString(R.string.share_device_available_devices, Integer.valueOf(shareDeviceActivity.B.size())));
            }
            ShareDeviceActivity.this.Q = false;
            ShareDeviceActivity.this.f49884w.A();
        }
    }

    class c implements Observer<zy.n<String>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable zy.n<String> nVar) {
            f0.j();
            if (nVar != null) {
                if (nVar.b() == 0) {
                    f0.P(ShareDeviceActivity.this, null);
                    return;
                }
                if (nVar.b() == -20508) {
                    f0.C(ShareDeviceActivity.this, dv.a.a(ShareDeviceActivity.this, nVar.a()));
                } else if (nVar.b() == -27001) {
                    f0.A(ShareDeviceActivity.this, R.string.common_operation_failed);
                } else {
                    ShareDeviceActivity.this.Hh();
                }
            }
        }
    }

    class d implements Observer<Boolean> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            ShareDeviceActivity.this.f49884w.A();
            ShareDeviceActivity.this.Q = false;
        }
    }

    class e implements Comparator<BaseALIoTDevice> {
        e() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(BaseALIoTDevice baseALIoTDevice, BaseALIoTDevice baseALIoTDevice2) {
            if (baseALIoTDevice == null || TextUtils.isEmpty(baseALIoTDevice.getDeviceName()) || baseALIoTDevice2 == null || TextUtils.isEmpty(baseALIoTDevice2.getDeviceName())) {
                return 1;
            }
            return baseALIoTDevice.getDeviceName().compareToIgnoreCase(baseALIoTDevice2.getDeviceName());
        }
    }

    class g implements DeviceShareOwnerSharedAdapter.d {
        g() {
        }

        @Override // com.tplink.iot.adapter.deviceshare.DeviceShareOwnerSharedAdapter.d
        public void c(View view, int i11) {
            ShareDeviceActivity shareDeviceActivity = ShareDeviceActivity.this;
            shareDeviceActivity.Fh((BaseALIoTDevice) shareDeviceActivity.f49886y.get(i11));
        }

        @Override // com.tplink.iot.adapter.deviceshare.DeviceShareOwnerSharedAdapter.d
        public void d(View view, int i11) {
            ShareDeviceActivity.this.Mh((BaseALIoTDevice) ShareDeviceActivity.this.f49886y.get(i11));
        }
    }

    class h implements qp.e {
        h() {
        }

        @Override // qp.e
        public void c(View view, int i11) {
            BaseALIoTDevice baseALIoTDevice = (BaseALIoTDevice) ShareDeviceActivity.this.f49887z.get(i11);
            if (!baseALIoTDevice.isSupportDeviceShare()) {
                ShareDeviceActivity.this.Nh();
            } else if (baseALIoTDevice.isHasThingOrCloudDevice()) {
                ShareDeviceActivity.this.Fh(baseALIoTDevice);
            } else {
                ShareDeviceActivity.this.Oh(baseALIoTDevice);
            }
        }
    }

    class i implements DeviceShareUserDeviceAdapter.d {
        i() {
        }

        @Override // com.tplink.iot.adapter.deviceshare.DeviceShareUserDeviceAdapter.d
        public void c(View view, int i11) {
            if (ShareDeviceActivity.this.A == null || i11 >= ShareDeviceActivity.this.A.size()) {
                return;
            }
            ShareDeviceActivity shareDeviceActivity = ShareDeviceActivity.this;
            shareDeviceActivity.Eh((BaseALIoTDevice) shareDeviceActivity.A.get(i11));
        }

        @Override // com.tplink.iot.adapter.deviceshare.DeviceShareUserDeviceAdapter.d
        public void d(View view, int i11) {
            if (ShareDeviceActivity.this.A == null || i11 >= ShareDeviceActivity.this.A.size()) {
                return;
            }
            ShareDeviceActivity.this.Kh((BaseALIoTDevice) ShareDeviceActivity.this.A.get(i11));
        }
    }

    class j implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BaseALIoTDevice f49897a;

        j(BaseALIoTDevice baseALIoTDevice) {
            this.f49897a = baseALIoTDevice;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            BaseALIoTDevice baseALIoTDevice = this.f49897a;
            if (baseALIoTDevice != null) {
                arrayList.add(baseALIoTDevice);
            }
            DeviceShareHelpActivity.gh(ShareDeviceActivity.this, arrayList, 3);
        }
    }

    class k implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BaseALIoTDevice f49899a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f49900b;

        k(BaseALIoTDevice baseALIoTDevice, List list) {
            this.f49899a = baseALIoTDevice;
            this.f49900b = list;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            ShareDeviceActivity.this.Ih(this.f49899a, this.f49900b);
        }
    }

    class l implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BaseALIoTDevice f49902a;

        l(BaseALIoTDevice baseALIoTDevice) {
            this.f49902a = baseALIoTDevice;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            q.u();
            ShareDeviceActivity.this.eh(this.f49902a);
        }
    }

    class m implements Observer<List<BaseALIoTDevice>> {
        m() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<BaseALIoTDevice> list) {
            ShareDeviceActivity.this.Sh(list);
        }
    }

    class n implements Observer<zy.n<String>> {
        n() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable zy.n<String> nVar) {
            f0.j();
            if (nVar == null || nVar.b() != 0) {
                ShareDeviceActivity.this.Hh();
            }
        }
    }

    private void Dh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.P = extras.getBoolean("share_push_msg");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Eh(@Nullable BaseALIoTDevice baseALIoTDevice) {
        com.tplink.iot.devicecommon.utils.a.a(this, baseALIoTDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fh(BaseALIoTDevice baseALIoTDevice) {
        ShareDeviceUserListActivity.uh(this, baseALIoTDevice.getDeviceIdMD5());
    }

    public static void Gh(Context context, boolean z11) {
        Intent intent = new Intent(context, (Class<?>) ShareDeviceActivity.class);
        intent.putExtra("share_push_msg", z11);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Hh() {
        f0.C(this, getString(R.string.common_operation_failed));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ih(BaseALIoTDevice baseALIoTDevice, List<String> list) {
        f0.w(this);
        this.f49885x.i0(baseALIoTDevice.getDeviceId(), list, baseALIoTDevice.isTapoSubDevice());
    }

    private void Jh() {
        this.f49885x.U().observe(this, new m());
        this.f49885x.J().observe(this, new n());
        this.f49885x.Y().observe(this, new a());
        this.f49885x.a0().observe(this, new b());
        this.f49885x.T().observe(this, new c());
        this.f49885x.W().observe(this, new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Kh(BaseALIoTDevice baseALIoTDevice) {
        new TPMaterialDialogV2.Builder(this).j(getString(R.string.share_device_share_device_no_longer)).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_remove, R.color.common_iot_red, new l(baseALIoTDevice)).g(8, 8).setCancelable(false).c(false).create().show();
    }

    private void Lh() {
        this.f49869a.setTextColor(ContextCompat.getColor(this, R.color.common_iot_main_blue));
        this.f49870b.setVisibility(0);
        this.f49871c.setTextColor(ContextCompat.getColor(this, R.color.common_iot_light_black));
        this.f49872d.setVisibility(4);
        this.f49873e.setVisibility(0);
        this.f49878o.setVisibility(8);
        this.f49884w.setEnableHeader(false);
        this.f49884w.A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Mh(BaseALIoTDevice baseALIoTDevice) {
        ArrayList arrayList = new ArrayList();
        List<TCDeviceUserInfoBean> userInfo = (baseALIoTDevice.getDeviceManagerInfo() == null || baseALIoTDevice.getDeviceManagerInfo().getUserInfo() == null) ? null : baseALIoTDevice.getDeviceManagerInfo().getUserInfo();
        qb0.a.f("testShare", xc0.b.i(arrayList));
        if (userInfo != null) {
            for (TCDeviceUserInfoBean tCDeviceUserInfoBean : userInfo) {
                if (tCDeviceUserInfoBean.getRole() == EnumUserRole.ROLE_USER) {
                    arrayList.add(tCDeviceUserInfoBean.getCloudUserName());
                }
            }
        }
        new TPMaterialDialogV2.Builder(this).j((arrayList.isEmpty() || arrayList.size() == 1) ? getString(R.string.share_device_share_device_user, "1") : getString(R.string.share_device_share_device_users, arrayList.size() + "")).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.share_device_share_device_stop, R.color.common_iot_red, new k(baseALIoTDevice, arrayList)).g(8, 8).setCancelable(false).c(false).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Nh() {
        new TPMaterialDialogV3.Builder(this).i(getString(R.string.device_share_camera_cannot_share)).setCancelable(false).c(false).l(null, R.color.common_iot_light_black, null).n(R.string.action_got_it, R.color.common_iot_main_blue, null).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Oh(BaseALIoTDevice baseALIoTDevice) {
        TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(this);
        builder.setTitle(R.string.share_device_share_device_unable_share);
        builder.setMessage(R.string.share_device_share_device_unable_share_check);
        builder.c(false);
        builder.setCancelable(false);
        builder.o(R.string.share_device_share_device_need_help, R.color.common_iot_main_blue, new j(baseALIoTDevice));
        builder.l(R.string.share_device_share_device_got_it, R.color.common_iot_light_black, null);
        builder.g(8, 8);
        builder.create().show();
    }

    private void Ph() {
        this.f49871c.setTextColor(ContextCompat.getColor(this, R.color.common_iot_main_blue));
        this.f49872d.setVisibility(0);
        this.f49869a.setTextColor(ContextCompat.getColor(this, R.color.common_iot_light_black));
        this.f49870b.setVisibility(4);
        this.f49878o.setVisibility(0);
        this.f49873e.setVisibility(8);
        this.f49884w.setEnableHeader(true);
        if (this.Q) {
            this.f49884w.d();
        }
    }

    private void Qh(List<BaseALIoTDevice> list) {
        Collections.sort(list, new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Rh() {
        if (this.A.isEmpty()) {
            this.f49883v.setVisibility(8);
            this.f49881r.setLayoutManager(new GridLayoutManager(this, 2));
            return;
        }
        List<ShareDeviceResult> list = this.B;
        if (list == null || list.size() != 1) {
            this.f49881r.setLayoutManager(new LinearLayoutManager(this, 0, false));
        } else {
            this.f49881r.setLayoutManager(new GridLayoutManager(this, 2));
        }
        this.f49883v.setVisibility(0);
        this.f49883v.setText(R.string.share_device_accepted_devices);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Sh(List<BaseALIoTDevice> list) {
        List<ShareDeviceResult> list2;
        this.f49886y.clear();
        this.f49887z.clear();
        this.A.clear();
        if (list != null && !list.isEmpty()) {
            for (BaseALIoTDevice baseALIoTDevice : list) {
                if (baseALIoTDevice.isUserRoleTypeDevice()) {
                    this.A.add(baseALIoTDevice);
                } else {
                    DeviceManagerInfoBean deviceManagerInfo = baseALIoTDevice.getDeviceManagerInfo();
                    if (deviceManagerInfo == null || deviceManagerInfo.getUserInfo() == null || deviceManagerInfo.getUserInfo().size() <= 1) {
                        this.f49887z.add(baseALIoTDevice);
                    } else {
                        this.f49886y.add(baseALIoTDevice);
                    }
                }
            }
        }
        Qh(this.f49886y);
        Qh(this.f49887z);
        Qh(this.A);
        Rh();
        this.M.notifyDataSetChanged();
        if (this.A.isEmpty() && ((list2 = this.B) == null || list2.isEmpty())) {
            this.f49879p.setVisibility(8);
            this.f49880q.setVisibility(0);
        } else {
            this.L.notifyDataSetChanged();
            this.f49879p.setVisibility(0);
            this.f49880q.setVisibility(8);
        }
        if (this.f49886y.isEmpty() && this.f49887z.isEmpty()) {
            this.f49874f.setVisibility(8);
            this.f49877k.setVisibility(0);
            return;
        }
        this.f49874f.setVisibility(0);
        this.f49877k.setVisibility(8);
        this.H.notifyDataSetChanged();
        this.I.notifyDataSetChanged();
        this.f49875g.setVisibility(this.f49886y.isEmpty() ? 8 : 0);
        this.f49876i.setVisibility(this.f49887z.isEmpty() ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eh(BaseALIoTDevice baseALIoTDevice) {
        f0.w(this);
        this.f49885x.r(baseALIoTDevice.getDeviceId());
    }

    private void initView() {
        setToolbarTitle(R.string.share_device_share_devices);
        ((LinearLayout) findViewById(R.id.ll_title_left)).setOnClickListener(this);
        this.f49869a = (TextView) findViewById(R.id.tv_title_left);
        this.f49870b = findViewById(R.id.line_left);
        ((LinearLayout) findViewById(R.id.ll_title_right)).setOnClickListener(this);
        this.f49871c = (TextView) findViewById(R.id.tv_title_right);
        this.f49872d = findViewById(R.id.line_right);
        this.f49873e = (ViewGroup) findViewById(R.id.ll_owner);
        this.f49874f = (ViewGroup) findViewById(R.id.ll_owner_content);
        this.f49877k = (ViewGroup) findViewById(R.id.ll_owner_empty);
        this.f49875g = (ViewGroup) findViewById(R.id.ll_owner_shared);
        this.f49876i = (ViewGroup) findViewById(R.id.ll_owner_unshared);
        this.f49878o = (ViewGroup) findViewById(R.id.ll_user);
        this.f49879p = (ViewGroup) findViewById(R.id.ll_user_content);
        this.f49880q = (ViewGroup) findViewById(R.id.ll_user_empty);
        this.f49882s = (TextView) findViewById(R.id.tv_acceptable_devices);
        this.f49883v = (TextView) findViewById(R.id.tv_accepted_devices);
        PullToRefreshContainer pullToRefreshContainer = (PullToRefreshContainer) findViewById(R.id.refresh_layout);
        this.f49884w = pullToRefreshContainer;
        pullToRefreshContainer.setHeader(new com.tplink.iot.widget.g());
        this.f49884w.setEnableFooter(false);
        this.f49884w.setListener(new f());
        Qh(this.f49886y);
        this.H = new DeviceShareOwnerSharedAdapter(this, this.f49886y);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycle_view_owner_shared);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        recyclerView.setAdapter(this.H);
        this.H.o(new g());
        Qh(this.f49887z);
        this.I = new DeviceShareOwnerUnsharedAdapter(this, this.f49887z);
        RecyclerView recyclerView2 = (RecyclerView) findViewById(R.id.recycle_view_owner_unshared);
        recyclerView2.setLayoutManager(new LinearLayoutManager(this));
        recyclerView2.setItemAnimator(new DefaultItemAnimator());
        recyclerView2.setAdapter(this.I);
        this.I.n(new h());
        Qh(this.A);
        this.L = new DeviceShareUserDeviceAdapter(this, this.A);
        RecyclerView recyclerView3 = (RecyclerView) findViewById(R.id.recycle_view_user);
        recyclerView3.setLayoutManager(new LinearLayoutManager(this));
        recyclerView3.setItemAnimator(new DefaultItemAnimator());
        recyclerView3.setAdapter(this.L);
        this.L.o(new i());
        DeviceSharePullingAdapter deviceSharePullingAdapter = new DeviceSharePullingAdapter(this, this.B);
        this.M = deviceSharePullingAdapter;
        deviceSharePullingAdapter.u(this);
        RecyclerView recyclerView4 = (RecyclerView) findViewById(R.id.recycle_view_share_pulling);
        this.f49881r = recyclerView4;
        recyclerView4.setLayoutManager(new LinearLayoutManager(this, 0, false));
        this.f49881r.setItemAnimator(new DefaultItemAnimator());
        this.f49881r.setAdapter(this.M);
        this.f49881r.addItemDecoration(new DeviceSharePullingDecoration(a30.d.a(5, this)));
        Dh();
        if (!this.P) {
            Lh();
        } else {
            Ph();
            this.f49884w.e();
        }
    }

    @Override // com.tplink.iot.adapter.deviceshare.DeviceSharePullingAdapter.c
    public void F5(ShareDeviceResult shareDeviceResult) {
        f0.w(this);
        DeviceShareActionListParams deviceShareActionListParams = new DeviceShareActionListParams();
        DeviceShareActionParams deviceShareActionParams = new DeviceShareActionParams();
        deviceShareActionParams.setAction(EnumDeviceShareAction.ACCEPT);
        deviceShareActionParams.setShareId(shareDeviceResult.getShareId());
        ArrayList arrayList = new ArrayList();
        arrayList.add(deviceShareActionParams);
        deviceShareActionListParams.setShareList(arrayList);
        this.f49885x.b0(deviceShareActionListParams, shareDeviceResult.getDeviceType(), shareDeviceResult.getThingName());
    }

    @Override // com.tplink.iot.adapter.deviceshare.DeviceSharePullingAdapter.c
    public void m9(ShareDeviceResult shareDeviceResult) {
        f0.w(this);
        DeviceShareActionListParams deviceShareActionListParams = new DeviceShareActionListParams();
        DeviceShareActionParams deviceShareActionParams = new DeviceShareActionParams();
        deviceShareActionParams.setAction(EnumDeviceShareAction.REJECT);
        deviceShareActionParams.setShareId(shareDeviceResult.getShareId());
        ArrayList arrayList = new ArrayList();
        arrayList.add(deviceShareActionParams);
        deviceShareActionListParams.setShareList(arrayList);
        this.f49885x.b0(deviceShareActionListParams, shareDeviceResult.getDeviceType(), null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.ll_title_left /* 2131366252 */:
                Lh();
                break;
            case R.id.ll_title_right /* 2131366253 */:
                Ph();
                qb0.a.f("ShareDeviceActivity", ((LinearLayoutManager) this.f49881r.getLayoutManager()).findLastVisibleItemPosition() + "");
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_device_share);
        this.f49885x = (DeviceShareViewModel) ViewModelProviders.of(this).get(DeviceShareViewModel.class);
        initView();
        Jh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_blacklist, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_blacklist) {
            gotoActivity(DeviceShareBlacklistActivity.class);
            q.x();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f49885x.Q();
        this.f49885x.M();
    }

    class f implements PullToRefreshContainer.f {
        f() {
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void onRefresh() {
            if (ShareDeviceActivity.this.Q) {
                return;
            }
            ShareDeviceActivity.this.Q = true;
            ShareDeviceActivity.this.f49885x.M();
            ShareDeviceActivity.this.f49885x.g0();
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void qc() {
        }
    }
}

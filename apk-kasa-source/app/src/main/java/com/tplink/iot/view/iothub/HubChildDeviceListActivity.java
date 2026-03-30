package com.tplink.iot.view.iothub;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.adapter.iothub.HubChildDeviceListAdapter;
import com.tplink.iot.devicecommon.feature.LoseControlDialogController;
import com.tplink.iot.devices.iothub.exception.HubReachMaxLoadException;
import com.tplink.iot.model.home.LocalDeviceBean;
import com.tplink.iot.view.home.dialog.HomeOfflineDeviceActionSheet;
import com.tplink.iot.view.iotcommon.IoTFirmwareUpdateActivity;
import com.tplink.iot.view.ipcamera.setting.firmware.FirmwareUpdateNewIpcActivity;
import com.tplink.iot.viewmodel.iothub.HubChildDeviceViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.camerahub.DeviceLoadInfo;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class HubChildDeviceListActivity extends BaseActivity implements View.OnClickListener, lp.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f51050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f51051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f51052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f51053d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f51054e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RecyclerView f51055f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private HubChildDeviceListAdapter f51056g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private HubChildDeviceViewModel f51057i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Toolbar f51058k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f51059o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LoseControlDialogController f51060p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f51061q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f51062r = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ah(Throwable th2) throws Exception {
        f0.j();
        sh(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ch(List list) {
        if (list == null || list.isEmpty()) {
            this.f51056g.r(new ArrayList());
            this.f51050a.setVisibility(0);
            this.f51051b.setVisibility(8);
            Nh(0);
            return;
        }
        this.f51056g.r(list);
        this.f51050a.setVisibility(8);
        this.f51051b.setVisibility(0);
        Nh(list.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dh(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == -1) {
                f0.A(this, R.string.common_operation_failed);
                return;
            }
            if (iIntValue == 0) {
                f0.w(this);
            } else {
                if (iIntValue != 1) {
                    f0.j();
                    return;
                }
                this.f51056g.r1(false);
                ph();
                f0.P(this, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Eh(p20.a aVar) {
        BaseALIoTDevice baseALIoTDevice;
        if (aVar == null || (baseALIoTDevice = (BaseALIoTDevice) aVar.a()) == null) {
            return;
        }
        this.f51060p.g(this, baseALIoTDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fh(View view) {
        Ih();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gh(BaseALIoTDevice baseALIoTDevice, View view) {
        Hh(baseALIoTDevice);
    }

    private void Hh(@NonNull BaseALIoTDevice baseALIoTDevice) {
        this.f51057i.T(Collections.singletonList(baseALIoTDevice));
    }

    private void Ih() {
        BaseALIoTDevice baseALIoTDeviceG;
        List<nt.g> listO = this.f51056g.o();
        ArrayList arrayList = new ArrayList();
        for (nt.g gVar : listO) {
            if ((gVar instanceof LocalDeviceBean) && (baseALIoTDeviceG = ((LocalDeviceBean) gVar).g()) != null) {
                arrayList.add(baseALIoTDeviceG);
            }
        }
        this.f51057i.T(arrayList);
    }

    private void Jh(int i11) {
        if (i11 == 0) {
            this.f51053d.setEnabled(false);
            this.f51053d.setAlpha(0.5f);
        } else {
            this.f51053d.setEnabled(true);
            this.f51053d.setAlpha(1.0f);
        }
    }

    private void Kh() {
        oh(new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.view.iothub.f
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                this.f51097a.Fh(view);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Lh, reason: merged with bridge method [inline-methods] */
    public void Bh(@NonNull final BaseALIoTDevice baseALIoTDevice) {
        oh(new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.view.iothub.n
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                this.f51106a.Gh(baseALIoTDevice, view);
            }
        }).show();
    }

    private void Mh(boolean z11) {
        if (z11) {
            this.f51053d.setVisibility(0);
            this.f51052c.setVisibility(8);
            this.f51054e.setVisibility(8);
        } else {
            if (this.f51057i.L()) {
                this.f51052c.setVisibility(8);
                this.f51054e.setVisibility(0);
            } else {
                this.f51052c.setVisibility(0);
                this.f51054e.setVisibility(8);
            }
            this.f51053d.setVisibility(8);
        }
    }

    private void Nh(int i11) {
        this.f51062r = i11;
        this.f51058k.setTitle(getString(R.string.hub_paired_devices) + " (" + i11 + ")");
    }

    private void initData() {
        this.f51059o = getIntent().getStringExtra("device_id_md5");
        this.f51057i = (HubChildDeviceViewModel) new ViewModelProvider(this, new TPBaseDeviceViewModelFactory(this, this.f51059o)).get(HubChildDeviceViewModel.class);
    }

    private void nh() {
        uo.o.f(this.f51059o);
        f0.w(this);
        this.f51057i.v(false, DeviceLoadInfo.LoadType.ALL).P(new df0.l() { // from class: com.tplink.iot.view.iothub.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f51098a.yh((Boolean) obj);
            }
        }).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.iot.view.iothub.h
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f51099a.zh((Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.view.iothub.i
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f51100a.Ah((Throwable) obj);
            }
        }).L0();
    }

    private TPLongMaterialDialogV2 oh(@NonNull TPLongMaterialDialogV2.c cVar) {
        return new TPLongMaterialDialogV2.Builder(this).g(getString(R.string.remove_child_device_from_hub_tips)).i(R.string.common_cancel, R.color.common_iot_light_black, null).l(R.string.remove_device_from_group, R.color.common_iot_red, cVar).d(8, 8).setCancelable(false).c(false).create();
    }

    private void ph() {
        this.f51058k.setNavigationIcon(2131231869);
        Nh(this.f51062r);
        Mh(false);
    }

    private void qh(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.f51061q) < 500) {
            return;
        }
        this.f51061q = jCurrentTimeMillis;
        com.tplink.iot.Utils.iot.m.B(this, str);
    }

    private void rh(BaseALIoTDevice baseALIoTDevice) {
        String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        if (!baseALIoTDevice.isCamera()) {
            com.tplink.iot.devicecommon.utils.a.a(this, baseALIoTDevice);
        } else {
            if (com.tplink.iot.viewmodel.home.m.J(this, deviceIdMD5, getSupportFragmentManager())) {
                return;
            }
            String parentDeviceIDMD5 = baseALIoTDevice.getParentDeviceIDMD5();
            if ((TextUtils.isEmpty(parentDeviceIDMD5) || TPIoTClientManager.W0(parentDeviceIDMD5) == null) ? false : com.tplink.iot.viewmodel.home.m.J(this, parentDeviceIDMD5, getSupportFragmentManager())) {
                return;
            }
            qh(deviceIdMD5);
        }
    }

    private void sh(Throwable th2) {
        if (th2 instanceof HubReachMaxLoadException) {
            com.tplink.iot.Utils.iot.v.m(this);
        } else {
            f0.A(this, R.string.common_operation_failed);
        }
    }

    private void th(boolean z11) {
        if (!z11) {
            HubAddChildDeviceActivity.wh(this, this.f51059o, false, false);
        } else if (this.f51057i.J()) {
            FirmwareUpdateNewIpcActivity.jh(this, this.f51059o, false, true);
        } else {
            IoTFirmwareUpdateActivity.Kh(this, this.f51059o, true);
        }
    }

    private void uh(@Nullable final BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return;
        }
        if (!baseALIoTDevice.isOnline()) {
            if (baseALIoTDevice.isDeviceOffLine()) {
                com.tplink.iot.viewmodel.home.m.l(this, baseALIoTDevice.getDeviceId(), new HomeOfflineDeviceActionSheet.a() { // from class: com.tplink.iot.view.iothub.m
                    @Override // com.tplink.iot.view.home.dialog.HomeOfflineDeviceActionSheet.a
                    public final void a() {
                        this.f51104a.Bh(baseALIoTDevice);
                    }
                }, null);
            }
        } else if ((baseALIoTDevice instanceof ALCameraDevice) && ((ALCameraDevice) baseALIoTDevice).isBatteryEmpty()) {
            ew.e.g(this, baseALIoTDevice);
        } else {
            rh(baseALIoTDevice);
        }
    }

    private void vh(@Nullable BaseALIoTDevice baseALIoTDevice, boolean z11, int i11) {
        if (baseALIoTDevice == null || TextUtils.isEmpty(baseALIoTDevice.getDeviceIdMD5())) {
            return;
        }
        this.f51057i.V(baseALIoTDevice, z11);
        baseALIoTDevice.setDeviceOn(z11);
        this.f51056g.notifyItemChanged(i11);
        uo.o.g(this.f51059o);
    }

    private void wh() {
        this.f51057i.y().observe(this, new Observer() { // from class: com.tplink.iot.view.iothub.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f51101a.Ch((List) obj);
            }
        });
        this.f51057i.G().observe(this, new Observer() { // from class: com.tplink.iot.view.iothub.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f51102a.Dh((Integer) obj);
            }
        });
        this.f51057i.B().observe(this, new Observer() { // from class: com.tplink.iot.view.iothub.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f51103a.Eh((p20.a) obj);
            }
        });
    }

    private void xh() {
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.f51058k = toolbar;
        toolbar.setContentInsetStartWithNavigation(0);
        Nh(0);
        setSupportActionBar(this.f51058k);
        this.f51050a = findViewById(R.id.tv_empty_layout);
        this.f51051b = findViewById(R.id.content_layout);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.f51055f = recyclerView;
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        this.f51052c = (TextView) findViewById(R.id.tv_add_device);
        this.f51053d = (TextView) findViewById(R.id.tv_delete);
        this.f51054e = (TextView) findViewById(R.id.tv_shared_hub_hint);
        this.f51052c.setOnClickListener(this);
        this.f51053d.setOnClickListener(this);
        this.f51060p = new LoseControlDialogController();
        HubChildDeviceListAdapter hubChildDeviceListAdapter = new HubChildDeviceListAdapter(this);
        this.f51056g = hubChildDeviceListAdapter;
        hubChildDeviceListAdapter.w(false);
        this.f51056g.t(false);
        this.f51056g.v(true);
        this.f51056g.u(this);
        this.f51056g.setHasStableIds(true);
        this.f51055f.setAdapter(this.f51056g);
        z.m(this.f51055f);
        Mh(false);
        this.f51057i.H(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t yh(Boolean bool) throws Exception {
        return bool.booleanValue() ? ze0.q.L(new HubReachMaxLoadException()) : this.f51057i.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void zh(Boolean bool) throws Exception {
        f0.j();
        th(bool.booleanValue());
    }

    @Override // lp.a
    public void L0(nt.g gVar) {
        if (gVar instanceof LocalDeviceBean) {
            uh(((LocalDeviceBean) gVar).g());
        }
    }

    @Override // lp.a
    public void k(int i11) {
        Jh(i11);
        if (this.f51056g.Y()) {
            this.f51058k.setTitle(getResources().getString(R.string.home_toolbar_selected_with_number, Integer.valueOf(i11)));
        }
    }

    @Override // lp.a
    public void n1(int i11, nt.g gVar, boolean z11) {
        if (gVar instanceof LocalDeviceBean) {
            vh(((LocalDeviceBean) gVar).g(), z11, i11);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!this.f51056g.Y()) {
            super.onBackPressed();
        } else {
            this.f51056g.r1(false);
            ph();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.tv_add_device) {
            uo.g.t();
            nh();
        } else {
            if (id2 != R.id.tv_delete) {
                return;
            }
            Kh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_hub_child_device_list);
        initData();
        xh();
        wh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (16908332 != menuItem.getItemId()) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    @SuppressLint({"NotifyDataSetChanged"})
    protected void onResume() {
        super.onResume();
        this.f51056g.notifyDataSetChanged();
    }

    @Override // lp.a
    public void E0(nt.g gVar) {
    }

    @Override // lp.a
    public void N(nt.g gVar) {
    }

    @Override // lp.a
    public void S(int i11, int i12) {
    }
}

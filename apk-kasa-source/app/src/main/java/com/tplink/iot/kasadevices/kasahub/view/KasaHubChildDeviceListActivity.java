package com.tplink.iot.kasadevices.kasahub.view;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.devicecommon.feature.LoseControlDialogController;
import com.tplink.iot.devices.iothub.exception.HubReachMaxLoadException;
import com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTFirmwareUpdateActivity;
import com.tplink.iot.kasahome.dialog.KasaHomeOfflineDeviceActionSheet;
import com.tplink.iot.model.home.LocalDeviceBean;
import com.tplink.iot.viewmodel.iothub.HubChildDeviceViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplink.libtapocameranetwork.model.camerahub.DeviceLoadInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class KasaHubChildDeviceListActivity extends BaseActivity implements View.OnClickListener, xs.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f42521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f42522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f42523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f42524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f42525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RecyclerView f42526f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private HubChildDeviceViewModel f42527g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f42528i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private LoseControlDialogController f42529k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f42530o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ws.g f42531p;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ah(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == -1) {
                com.tplink.libbaseui.base.utils.f0.A(this, R.string.common_operation_failed);
                return;
            }
            if (iIntValue == 0) {
                com.tplink.libbaseui.base.utils.f0.w(this);
            } else {
                if (iIntValue != 1) {
                    com.tplink.libbaseui.base.utils.f0.j();
                    return;
                }
                this.f42531p.U(false);
                ph();
                com.tplink.libbaseui.base.utils.f0.P(this, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Bh(p20.a aVar) {
        BaseALIoTDevice baseALIoTDevice;
        if (aVar == null || (baseALIoTDevice = (BaseALIoTDevice) aVar.a()) == null) {
            return;
        }
        this.f42529k.g(this, baseALIoTDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ch(View view) {
        Fh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dh(BaseALIoTDevice baseALIoTDevice, View view) {
        Eh(baseALIoTDevice);
    }

    private void Eh(@NonNull BaseALIoTDevice baseALIoTDevice) {
        this.f42527g.T(Collections.singletonList(baseALIoTDevice));
    }

    private void Fh() {
        BaseALIoTDevice baseALIoTDeviceG;
        List<nt.g> listB = this.f42531p.B();
        ArrayList arrayList = new ArrayList();
        for (nt.g gVar : listB) {
            if ((gVar instanceof LocalDeviceBean) && (baseALIoTDeviceG = ((LocalDeviceBean) gVar).g()) != null) {
                arrayList.add(baseALIoTDeviceG);
            }
        }
        this.f42527g.T(arrayList);
    }

    private void Gh(int i11) {
        if (i11 == 0) {
            this.f42524d.setEnabled(false);
            this.f42524d.setAlpha(0.5f);
        } else {
            this.f42524d.setEnabled(true);
            this.f42524d.setAlpha(1.0f);
        }
    }

    private void Hh() {
        oh(new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.kasadevices.kasahub.view.g
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                this.f42595a.Ch(view);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Ih, reason: merged with bridge method [inline-methods] */
    public void yh(@NonNull final BaseALIoTDevice baseALIoTDevice) {
        oh(new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.kasadevices.kasahub.view.o
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                this.f42606a.Dh(baseALIoTDevice, view);
            }
        }).show();
    }

    private void Jh(boolean z11) {
        if (z11) {
            this.f42524d.setVisibility(0);
            this.f42523c.setVisibility(8);
            this.f42525e.setVisibility(8);
        } else {
            if (this.f42527g.L()) {
                this.f42523c.setVisibility(8);
                this.f42525e.setVisibility(0);
            } else {
                this.f42523c.setVisibility(0);
                this.f42525e.setVisibility(8);
            }
            this.f42524d.setVisibility(8);
        }
    }

    private void initData() {
        this.f42528i = getIntent().getStringExtra("device_id_md5");
        this.f42527g = (HubChildDeviceViewModel) new ViewModelProvider(this, new TPBaseDeviceViewModelFactory(this, this.f42528i)).get(HubChildDeviceViewModel.class);
    }

    private void loadData() {
        this.f42527g.H(false);
    }

    private void nh() {
        com.tplink.libbaseui.base.utils.f0.w(this);
        this.f42527g.v(false, DeviceLoadInfo.LoadType.IOT).P(new df0.l() { // from class: com.tplink.iot.kasadevices.kasahub.view.h
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f42597a.vh((Boolean) obj);
            }
        }).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.iot.kasadevices.kasahub.view.i
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f42599a.wh((Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.kasadevices.kasahub.view.j
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f42600a.xh((Throwable) obj);
            }
        }).L0();
    }

    private TPLongMaterialDialogV2 oh(@NonNull TPLongMaterialDialogV2.c cVar) {
        return new TPLongMaterialDialogV2.Builder(this).g(getString(R.string.remove_child_device_from_hub_tips)).i(R.string.common_cancel, R.color.common_iot_light_black, null).l(R.string.remove_device_from_group, R.color.common_iot_red, cVar).d(8, 8).setCancelable(false).c(false).create();
    }

    private void ph() {
        Jh(false);
    }

    private void qh(Throwable th2) {
        if (th2 instanceof HubReachMaxLoadException) {
            com.tplink.iot.Utils.iot.v.m(this);
        } else {
            com.tplink.libbaseui.base.utils.f0.A(this, R.string.common_operation_failed);
        }
    }

    private void rh(boolean z11) {
        if (z11) {
            KasaIoTFirmwareUpdateActivity.Kh(this, this.f42528i, true);
        } else {
            KasaHubAddChildDeviceActivity.vh(this, this.f42528i, false, false);
        }
    }

    private void sh(@Nullable final BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return;
        }
        if (baseALIoTDevice.isOnline()) {
            com.tplink.iot.devicecommon.utils.a.a(this, baseALIoTDevice);
        } else if (baseALIoTDevice.isDeviceOffLine()) {
            com.tplink.iot.viewmodel.home.m.v(this, baseALIoTDevice.getDeviceId(), new KasaHomeOfflineDeviceActionSheet.a() { // from class: com.tplink.iot.kasadevices.kasahub.view.n
                @Override // com.tplink.iot.kasahome.dialog.KasaHomeOfflineDeviceActionSheet.a
                public final void a() {
                    this.f42604a.yh(baseALIoTDevice);
                }
            }, null);
        }
    }

    private void th() {
        this.f42527g.y().observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasahub.view.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f42601a.zh((List) obj);
            }
        });
        this.f42527g.G().observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasahub.view.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f42602a.Ah((Integer) obj);
            }
        });
        this.f42527g.B().observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasahub.view.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f42603a.Bh((p20.a) obj);
            }
        });
    }

    private void uh() {
        StatusBarUtils.m(this, R.color.kasa_common_background);
        this.f42521a = findViewById(R.id.tv_empty_layout);
        this.f42522b = findViewById(R.id.content_layout);
        this.f42523c = (TextView) findViewById(R.id.tv_add_device);
        this.f42524d = (TextView) findViewById(R.id.tv_delete);
        this.f42525e = (TextView) findViewById(R.id.tv_shared_hub_hint);
        this.f42523c.setOnClickListener(this);
        this.f42524d.setOnClickListener(this);
        this.f42529k = new LoseControlDialogController();
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.f42526f = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        com.tplink.iot.Utils.extension.z.m(this.f42526f);
        ws.g gVar = new ws.g(this, getSupportFragmentManager(), true, true);
        this.f42531p = gVar;
        gVar.F(this.f42526f, false, true);
        this.f42531p.S(this);
        Jh(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t vh(Boolean bool) throws Exception {
        return bool.booleanValue() ? ze0.q.L(new HubReachMaxLoadException()) : this.f42527g.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wh(Boolean bool) throws Exception {
        com.tplink.libbaseui.base.utils.f0.j();
        rh(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void xh(Throwable th2) throws Exception {
        com.tplink.libbaseui.base.utils.f0.j();
        qh(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void zh(List list) {
        if (list == null || list.isEmpty()) {
            this.f42531p.Q(new ArrayList());
            this.f42521a.setVisibility(0);
            this.f42522b.setVisibility(8);
        } else {
            this.f42531p.Q(list);
            this.f42521a.setVisibility(8);
            this.f42522b.setVisibility(0);
        }
    }

    @Override // xs.a
    public void W6(nt.g gVar) {
        if (gVar instanceof LocalDeviceBean) {
            sh(((LocalDeviceBean) gVar).g());
        }
    }

    @Override // xs.a
    public void k(int i11) {
        Gh(i11);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!this.f42531p.G()) {
            super.onBackPressed();
        } else {
            this.f42531p.U(false);
            ph();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.tv_add_device) {
            nh();
        } else {
            if (id2 != R.id.tv_delete) {
                return;
            }
            Hh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_kasa_hub_child_device_list);
        initData();
        uh();
        th();
        loadData();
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
        this.f42531p.K();
    }

    @Override // xs.a
    public void E0(nt.g gVar) {
    }

    @Override // xs.a
    public void N(nt.g gVar) {
    }

    @Override // xs.a
    public void aa(nt.g gVar) {
    }

    @Override // xs.a
    public void ia() {
    }

    @Override // xs.a
    public void S(int i11, int i12) {
    }
}

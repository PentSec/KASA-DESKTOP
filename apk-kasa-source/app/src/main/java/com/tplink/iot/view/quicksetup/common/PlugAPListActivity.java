package com.tplink.iot.view.quicksetup.common;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.Utils.z0;
import com.tplink.iot.adapter.quicksetup.PlugScanAPListAdapter;
import com.tplink.iot.view.quicksetup.base.QuickSetupInfoBean;
import com.tplink.iot.view.quicksetup.ble.BlePlugConnectAPActivity;
import com.tplink.iot.view.quicksetup.ble.kasa.BleConnectPlugKasaAPActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.WirelessScanInfoBean;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import uo.s;

/* JADX INFO: loaded from: classes5.dex */
public class PlugAPListActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QuickSetupInfoBean f56186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<WirelessScanInfoBean> f56187b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TPMaterialDialogV2 f56188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f56189d;

    class a implements qp.e {
        a() {
        }

        @Override // qp.e
        public void c(View view, int i11) {
            PlugAPListActivity.this.sh(i11);
        }
    }

    class b implements w0.i {
        b() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            PlugAPListActivity.this.mh();
        }
    }

    class c implements w0.i {
        c() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            PlugAPListActivity.this.mh();
        }
    }

    class d implements Comparator<WirelessScanInfoBean> {
        d() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(WirelessScanInfoBean wirelessScanInfoBean, WirelessScanInfoBean wirelessScanInfoBean2) {
            return wirelessScanInfoBean2.getSignalLevel() - wirelessScanInfoBean.getSignalLevel();
        }
    }

    class e implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WirelessScanInfoBean f56194a;

        e(WirelessScanInfoBean wirelessScanInfoBean) {
            this.f56194a = wirelessScanInfoBean;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            PlugAPListActivity.this.zh(this.f56194a);
        }
    }

    class f implements TPMaterialDialogV2.d {
        f() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            PlugAPListActivity.this.f56189d = true;
            com.tplink.iot.view.quicksetup.base.j.j0(PlugAPListActivity.this.f56186a, "ChooseWiFiPage");
        }
    }

    private void initView() {
        View viewFindViewById = findViewById(R.id.view_content);
        View viewFindViewById2 = findViewById(R.id.view_empty);
        oh();
        List<WirelessScanInfoBean> list = this.f56187b;
        if (list == null || list.isEmpty()) {
            viewFindViewById2.setVisibility(0);
            viewFindViewById.setVisibility(8);
            qh();
        } else {
            viewFindViewById.setVisibility(0);
            viewFindViewById2.setVisibility(8);
            ph();
        }
    }

    private void jh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f56186a = (QuickSetupInfoBean) extras.getSerializable("device_info_bean");
        List<WirelessScanInfoBean> list = (List) extras.getSerializable("ap_ssid_list");
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (WirelessScanInfoBean wirelessScanInfoBean : list) {
            if ("wep".equalsIgnoreCase(wirelessScanInfoBean.getKeyType())) {
                arrayList.add(wirelessScanInfoBean);
            } else {
                this.f56187b.add(wirelessScanInfoBean);
            }
        }
        yh(this.f56187b);
        yh(arrayList);
        this.f56187b.addAll(arrayList);
    }

    private void kh(WirelessScanInfoBean wirelessScanInfoBean) {
        com.tplink.iot.view.quicksetup.base.j.H(this, ApPasswordInputActivity.class, this.f56186a, new WirelessInfoParams(wirelessScanInfoBean.getSsid(), wirelessScanInfoBean.getKeyType()));
        vh(wirelessScanInfoBean);
    }

    private void lh() {
        com.tplink.iot.view.quicksetup.base.j.H(this, ApNamePasswordInputActivity.class, this.f56186a, null);
        th();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mh() {
        com.tplink.iot.view.quicksetup.base.j.H(this, NoFindAPActivity.class, this.f56186a, null);
    }

    private void nh(WirelessScanInfoBean wirelessScanInfoBean) {
        WirelessInfoParams wirelessInfoParams = new WirelessInfoParams(wirelessScanInfoBean.getSsid(), wirelessScanInfoBean.getKeyType());
        if (com.tplink.libbaseui.base.core.m.i()) {
            com.tplink.iot.view.quicksetup.base.j.I(this, BleConnectPlugKasaAPActivity.class, this.f56186a, wirelessInfoParams, BR.playbackViewModel);
        } else {
            com.tplink.iot.view.quicksetup.base.j.I(this, BlePlugConnectAPActivity.class, this.f56186a, wirelessInfoParams, BR.playbackViewModel);
        }
        vh(wirelessScanInfoBean);
    }

    private void oh() {
        ((ImageView) findViewById(R.id.content_img_close)).setOnClickListener(this);
        ((TextView) findViewById(R.id.tv_rescan_content)).setOnClickListener(this);
    }

    private void ph() {
        PlugScanAPListAdapter plugScanAPListAdapter = new PlugScanAPListAdapter(this, this.f56187b);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.ssid_recycle_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        recyclerView.setAdapter(plugScanAPListAdapter);
        plugScanAPListAdapter.o(new a());
        w0.o((TextView) findViewById(R.id.tv_no_find_ap), getString(R.string.quicksetup_ap_can_not_find_wifi), ContextCompat.getColor(this, R.color.common_iot_purple), new b());
    }

    private void qh() {
        ((Button) findViewById(R.id.btn_bottom)).setOnClickListener(this);
        ((Button) findViewById(R.id.btn_other)).setOnClickListener(this);
        w0.o((TextView) findViewById(R.id.tv_bottom), getString(R.string.quicksetup_ap_can_not_find_wifi), ContextCompat.getColor(this, R.color.common_iot_purple), new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sh(int i11) {
        if (i11 >= this.f56187b.size()) {
            lh();
            return;
        }
        WirelessScanInfoBean wirelessScanInfoBean = this.f56187b.get(i11);
        if ("none".equals(wirelessScanInfoBean.getKeyType())) {
            xh(wirelessScanInfoBean);
        } else {
            kh(wirelessScanInfoBean);
        }
    }

    private void th() {
        QuickSetupInfoBean quickSetupInfoBean = this.f56186a;
        if (quickSetupInfoBean != null) {
            s.h(quickSetupInfoBean.getDeviceType(), this.f56186a.getDeviceModel(), this.f56186a.getDeviceIdMD5());
        }
    }

    private void uh() {
        QuickSetupInfoBean quickSetupInfoBean = this.f56186a;
        if (quickSetupInfoBean != null) {
            s.D(quickSetupInfoBean.getDeviceType(), this.f56186a.getDeviceModel(), this.f56186a.getDeviceIdMD5());
        }
    }

    private void vh(WirelessScanInfoBean wirelessScanInfoBean) {
        QuickSetupInfoBean quickSetupInfoBean = this.f56186a;
        if (quickSetupInfoBean != null) {
            s.G(quickSetupInfoBean.getDeviceType(), this.f56186a.getDeviceModel(), this.f56186a.getDeviceIdMD5(), wirelessScanInfoBean.getSignalLevel(), wirelessScanInfoBean.getKeyType());
        }
    }

    private void wh() {
        com.tplink.iot.view.quicksetup.base.j.q0(this, new f());
    }

    private void xh(WirelessScanInfoBean wirelessScanInfoBean) {
        TPMaterialDialogV2 tPMaterialDialogV2Create = new TPMaterialDialogV2.Builder(this).setMessage(R.string.quicksetup_ap_password_key_none).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.quicksetup_ap_password_key_none_continue, R.color.common_iot_main_blue, new e(wirelessScanInfoBean)).g(8, 8).create();
        this.f56188c = tPMaterialDialogV2Create;
        tPMaterialDialogV2Create.show();
    }

    private void yh(List<WirelessScanInfoBean> list) {
        if (list == null || list.size() <= 1) {
            return;
        }
        z0.a(list, new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zh(WirelessScanInfoBean wirelessScanInfoBean) {
        nh(wirelessScanInfoBean);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 != 160) {
            super.onActivityResult(i11, i12, intent);
        }
        switch (i12) {
            case -1705:
                f0.E(this, getString(R.string.quicksetup_encryption_not_supported), 5000L);
                break;
            case -1704:
                f0.E(this, getString(R.string.quicksetup_can_not_find), 5000L);
                break;
            case -1703:
                f0.E(this, getString(R.string.quicksetup_double_check), 5000L);
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        wh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_bottom /* 2131362385 */:
            case R.id.tv_rescan_content /* 2131369773 */:
                setResult(-1);
                uh();
                finish();
                break;
            case R.id.btn_other /* 2131362481 */:
                lh();
                break;
            case R.id.content_img_close /* 2131363269 */:
                wh();
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_plug_ap_list_all);
        jh();
        initView();
        rh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f56188c;
        if (tPMaterialDialogV2 != null) {
            tPMaterialDialogV2.dismiss();
            this.f56188c = null;
        }
        f0.j();
        if (this.f56189d) {
            com.tplink.iot.view.quicksetup.base.j.j(this.f56186a);
        }
    }

    private void rh() {
    }
}

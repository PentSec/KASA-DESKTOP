package com.tplink.iot.kasadevices.onboarding.softap.view.common;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.z0;
import com.tplink.iot.databinding.ActivityKasaSoftapWifiListBinding;
import com.tplink.iot.kasadevices.onboarding.softap.adapter.KasaWiFiListAdapter;
import com.tplink.iot.view.quicksetup.base.k;
import com.tplink.iot.view.quicksetup.bulb.kasa.SoftAPBulbConnectAPKasaActivity;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.WirelessScanInfoBean;
import g80.m;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import qp.e;
import uo.s;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSoftApWiFiListActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QuickSetupInfoBundle f44471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<WirelessScanInfoBean> f44472b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ActivityKasaSoftapWifiListBinding f44473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPMaterialDialogV2 f44474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k f44475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WirelessScanInfoBean f44476f;

    class a implements e {
        a() {
        }

        @Override // qp.e
        public void c(View view, int i11) {
            KasaSoftApWiFiListActivity.this.oh(i11);
        }
    }

    class b implements Comparator<WirelessScanInfoBean> {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(WirelessScanInfoBean wirelessScanInfoBean, WirelessScanInfoBean wirelessScanInfoBean2) {
            return wirelessScanInfoBean2.getSignalLevel() - wirelessScanInfoBean.getSignalLevel();
        }
    }

    class c implements TPMaterialDialogV2.d {
        c() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            KasaSoftApWiFiListActivity.this.th();
        }
    }

    private void gh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f44471a = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
        List<WirelessScanInfoBean> list = (List) extras.getSerializable("ap_ssid_list");
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (WirelessScanInfoBean wirelessScanInfoBean : list) {
                if ("wep".equalsIgnoreCase(wirelessScanInfoBean.getKeyType())) {
                    arrayList.add(wirelessScanInfoBean);
                } else {
                    this.f44472b.add(wirelessScanInfoBean);
                }
            }
            sh(this.f44472b);
            sh(arrayList);
            this.f44472b.addAll(arrayList);
        }
        nh();
    }

    private WirelessInfoParams hh() {
        WirelessScanInfoBean wirelessScanInfoBean = this.f44476f;
        if (wirelessScanInfoBean != null) {
            return new WirelessInfoParams(wirelessScanInfoBean.getSsid(), this.f44476f.getKeyType());
        }
        return null;
    }

    private void ih() {
        KasaSoftApWiFiPasswordInputActivity.nh(this, this.f44471a, hh());
        s.G(this.f44471a.getDeviceType(), this.f44471a.getDeviceModel(), this.f44471a.getDeviceIdMD5(), this.f44476f.getSignalLevel(), this.f44476f.getKeyType());
    }

    private void initView() {
        this.f44473c.d(this);
        this.f44475e = new k(this);
        this.f44473c.f27616f.setText(getString(R.string.choose_a_network_message, getString(R.string.smart_hub)));
        this.f44473c.f27612b.setEnabled(false);
        KasaWiFiListAdapter kasaWiFiListAdapter = new KasaWiFiListAdapter(this, this.f44472b);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.ssid_recycle_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        recyclerView.setAdapter(kasaWiFiListAdapter);
        kasaWiFiListAdapter.o(new a());
    }

    private void jh() {
        KasaSoftApWiFiNamePasswordInputActivity.ph(this, this.f44471a);
        s.h(this.f44471a.getDeviceType(), this.f44471a.getDeviceModel(), this.f44471a.getDeviceIdMD5());
    }

    private void kh() {
        if (yc0.c.D(this.f44471a.getDeviceModel())) {
            SoftAPBulbConnectAPKasaActivity.yh(this, this.f44471a, hh());
        } else {
            KasaSoftApPairDeviceActivity.rh(this, this.f44471a, hh());
        }
        s.G(this.f44471a.getDeviceType(), this.f44471a.getDeviceModel(), this.f44471a.getDeviceIdMD5(), this.f44476f.getSignalLevel(), this.f44476f.getKeyType());
    }

    private void lh() {
        KasaSoftApInheritBeforeSetQsInfoActivity.hh(this, this.f44471a, hh());
    }

    private void mh() {
        KasaSoftApNoFindWiFiActivity.hh(this, this.f44471a);
    }

    private void nh() {
        List<WirelessInfoParams> listB = m.b();
        if (this.f44472b.isEmpty() || listB == null || listB.isEmpty()) {
            return;
        }
        for (WirelessInfoParams wirelessInfoParams : listB) {
            for (WirelessScanInfoBean wirelessScanInfoBean : this.f44472b) {
                if (TextUtils.equals(wirelessScanInfoBean.getSsid(), wirelessInfoParams.getSsid()) && !TextUtils.isEmpty(wirelessInfoParams.getPassword())) {
                    s.F(this.f44471a.getDeviceType(), this.f44471a.getDeviceModel(), this.f44471a.getDeviceIdMD5(), true);
                    this.f44476f = wirelessScanInfoBean;
                    ih();
                    return;
                }
            }
        }
        s.F(this.f44471a.getDeviceType(), this.f44471a.getDeviceModel(), this.f44471a.getDeviceIdMD5(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oh(int i11) {
        if (i11 >= this.f44472b.size()) {
            jh();
            return;
        }
        WirelessScanInfoBean wirelessScanInfoBean = this.f44472b.get(i11);
        this.f44476f = wirelessScanInfoBean;
        if ("none".equals(wirelessScanInfoBean.getKeyType())) {
            rh();
        } else {
            ih();
        }
    }

    private void ph() {
        if (ix.a.f(this, this.f44471a)) {
            kh();
        } else {
            this.f44475e.d(this.f44471a.getBulbSSID());
        }
    }

    private void qh() {
        ix.a.h(this, this.f44471a.getDeviceType(), this.f44471a.getDeviceModel(), "ChooseWiFiPage");
    }

    private void rh() {
        TPMaterialDialogV2 tPMaterialDialogV2Create = new TPMaterialDialogV2.Builder(this).setMessage(R.string.quicksetup_ap_password_key_none).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.quicksetup_ap_password_key_none_continue, R.color.common_iot_main_blue, new c()).g(8, 8).create();
        this.f44474d = tPMaterialDialogV2Create;
        tPMaterialDialogV2Create.show();
    }

    private void sh(List<WirelessScanInfoBean> list) {
        if (list == null || list.size() <= 1) {
            return;
        }
        z0.a(list, new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void th() {
        if (this.f44471a.inNeedDisplayInherit()) {
            lh();
        } else {
            ph();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        qh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.button_cant_find_network) {
            mh();
            return;
        }
        if (id2 == R.id.image_nav_back) {
            qh();
        } else {
            if (id2 != R.id.tv_rescan_content) {
                return;
            }
            setResult(-1);
            finish();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        this.f44473c = (ActivityKasaSoftapWifiListBinding) DataBindingUtil.setContentView(this, R.layout.activity_kasa_softap_wifi_list);
        gh();
        initView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f44474d;
        if (tPMaterialDialogV2 != null) {
            tPMaterialDialogV2.dismiss();
            this.f44474d = null;
        }
        k kVar = this.f44475e;
        if (kVar != null) {
            kVar.b();
        }
    }
}

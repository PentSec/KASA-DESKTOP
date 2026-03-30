package com.tplink.iot.view.quicksetup.bulb;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.Utils.z0;
import com.tplink.iot.adapter.quicksetup.PlugScanAPListAdapter;
import com.tplink.iot.view.quicksetup.base.k;
import com.tplink.iot.view.quicksetup.bulb.kasa.SoftAPBulbConnectAPKasaActivity;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.WirelessScanInfoBean;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import qp.e;
import uo.s;

/* JADX INFO: loaded from: classes5.dex */
public class BulbAPListActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QuickSetupInfoBundle f55825a = new QuickSetupInfoBundle();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<WirelessScanInfoBean> f55826b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TPMaterialDialogV2 f55827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private k f55828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WirelessScanInfoBean f55829e;

    class a implements e {
        a() {
        }

        @Override // qp.e
        public void c(View view, int i11) {
            BulbAPListActivity.this.qh(i11);
        }
    }

    class b implements w0.i {
        b() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            BulbAPListActivity.this.nh();
        }
    }

    class c implements Comparator<WirelessScanInfoBean> {
        c() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(WirelessScanInfoBean wirelessScanInfoBean, WirelessScanInfoBean wirelessScanInfoBean2) {
            return wirelessScanInfoBean2.getSignalLevel() - wirelessScanInfoBean.getSignalLevel();
        }
    }

    class d implements TPMaterialDialogV2.d {
        d() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            BulbAPListActivity.this.vh();
        }
    }

    private void hh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f55825a = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
        List<WirelessScanInfoBean> list = (List) extras.getSerializable("ap_ssid_list");
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (WirelessScanInfoBean wirelessScanInfoBean : list) {
                if ("wep".equalsIgnoreCase(wirelessScanInfoBean.getKeyType())) {
                    arrayList.add(wirelessScanInfoBean);
                } else {
                    this.f55826b.add(wirelessScanInfoBean);
                }
            }
            uh(this.f55826b);
            uh(arrayList);
            this.f55826b.addAll(arrayList);
        }
        oh();
    }

    private WirelessInfoParams ih() {
        WirelessScanInfoBean wirelessScanInfoBean = this.f55829e;
        if (wirelessScanInfoBean != null) {
            return new WirelessInfoParams(wirelessScanInfoBean.getSsid(), this.f55829e.getKeyType());
        }
        return null;
    }

    private void initView() {
        this.f55828d = new k(this);
        ((ImageView) findViewById(R.id.content_img_close)).setOnClickListener(this);
        ((TextView) findViewById(R.id.tv_rescan_content)).setOnClickListener(this);
        PlugScanAPListAdapter plugScanAPListAdapter = new PlugScanAPListAdapter(this, this.f55826b);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.ssid_recycle_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        recyclerView.setAdapter(plugScanAPListAdapter);
        plugScanAPListAdapter.o(new a());
        w0.o((TextView) findViewById(R.id.tv_no_find_ap), getString(R.string.quicksetup_ap_can_not_find_wifi), ContextCompat.getColor(this, R.color.common_iot_purple), new b());
    }

    private void jh() {
        BulbApPasswordInputActivity.nh(this, this.f55825a, ih());
        s.G(this.f55825a.getDeviceType(), this.f55825a.getDeviceModel(), this.f55825a.getDeviceIdMD5(), this.f55829e.getSignalLevel(), this.f55829e.getKeyType());
    }

    private void kh() {
        BulbApNamePasswordInputActivity.ph(this, this.f55825a);
        s.h(this.f55825a.getDeviceType(), this.f55825a.getDeviceModel(), this.f55825a.getDeviceIdMD5());
    }

    private void lh() {
        if (m.i()) {
            SoftAPBulbConnectAPKasaActivity.yh(this, this.f55825a, ih());
        } else {
            SoftAPBulbConnectAPActivity.Eh(this, this.f55825a, ih());
        }
        s.G(this.f55825a.getDeviceType(), this.f55825a.getDeviceModel(), this.f55825a.getDeviceIdMD5(), this.f55829e.getSignalLevel(), this.f55829e.getKeyType());
    }

    private void mh() {
        BulbInheritBeforeSetQsInfoActivity.ih(this, this.f55825a, ih());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nh() {
        s.e0(this.f55825a);
        BulbApNoFindAPActivity.hh(this, this.f55825a);
    }

    private void oh() {
        List<WirelessInfoParams> listB = g80.m.b();
        if (this.f55826b.isEmpty() || listB == null || listB.isEmpty()) {
            s.F(this.f55825a.getDeviceType(), this.f55825a.getDeviceModel(), this.f55825a.getDeviceIdMD5(), false);
            return;
        }
        for (WirelessInfoParams wirelessInfoParams : listB) {
            for (WirelessScanInfoBean wirelessScanInfoBean : this.f55826b) {
                if (TextUtils.equals(wirelessScanInfoBean.getSsid(), wirelessInfoParams.getSsid()) && !TextUtils.isEmpty(wirelessInfoParams.getPassword())) {
                    s.F(this.f55825a.getDeviceType(), this.f55825a.getDeviceModel(), this.f55825a.getDeviceIdMD5(), true);
                    this.f55829e = wirelessScanInfoBean;
                    jh();
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qh(int i11) {
        if (i11 >= this.f55826b.size()) {
            kh();
            return;
        }
        WirelessScanInfoBean wirelessScanInfoBean = this.f55826b.get(i11);
        this.f55829e = wirelessScanInfoBean;
        if ("none".equals(wirelessScanInfoBean.getKeyType())) {
            th();
        } else {
            jh();
        }
    }

    private void rh() {
        if (ix.a.f(this, this.f55825a)) {
            lh();
        } else {
            this.f55828d.d(this.f55825a.getBulbSSID());
        }
    }

    private void sh() {
        ix.a.h(this, this.f55825a.getDeviceType(), this.f55825a.getDeviceModel(), "ChooseWiFiPage");
    }

    private void th() {
        TPMaterialDialogV2 tPMaterialDialogV2Create = new TPMaterialDialogV2.Builder(this).setMessage(R.string.quicksetup_ap_password_key_none).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.quicksetup_ap_password_key_none_continue, R.color.common_iot_main_blue, new d()).g(8, 8).create();
        this.f55827c = tPMaterialDialogV2Create;
        tPMaterialDialogV2Create.show();
    }

    private void uh(List<WirelessScanInfoBean> list) {
        if (list == null || list.size() <= 1) {
            return;
        }
        z0.a(list, new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vh() {
        if (this.f55825a.inNeedDisplayInherit()) {
            mh();
        } else {
            rh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        sh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.content_img_close) {
            sh();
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
        setContentView(R.layout.activity_softap_bulb_ap_list_content);
        hh();
        initView();
        ph();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f55827c;
        if (tPMaterialDialogV2 != null) {
            tPMaterialDialogV2.dismiss();
            this.f55827c = null;
        }
        k kVar = this.f55828d;
        if (kVar != null) {
            kVar.b();
        }
    }

    private void ph() {
    }
}

package com.tplink.iot.kasadevices.onboarding.softap.view.common;

import android.content.Intent;
import android.net.wifi.ScanResult;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.WorkRequest;
import com.tplink.iot.Utils.z0;
import com.tplink.iot.adapter.quicksetup.BulbSSIDAdapter;
import com.tplink.iot.databinding.ActivityKasaSoftapDeviceSsidListBinding;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libtpwifi.TPWifiScanReceiver;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import qp.e;
import wc0.i;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSoftApDeviceSsidListActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivityKasaSoftapDeviceSsidListBinding f44424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BulbSSIDAdapter f44425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<ScanResult> f44426c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f44427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TPWifiScanReceiver f44428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private QuickSetupInfoBundle f44429f;

    class a implements e {
        a() {
        }

        @Override // qp.e
        public void c(View view, int i11) {
            if (!com.tplink.iot.view.quicksetup.base.wifi.d.a(KasaSoftApDeviceSsidListActivity.this)) {
                KasaSoftApDeviceSsidListActivity.this.kh();
                return;
            }
            ScanResult scanResult = (ScanResult) KasaSoftApDeviceSsidListActivity.this.f44426c.get(i11);
            KasaSoftApDeviceSsidListActivity kasaSoftApDeviceSsidListActivity = KasaSoftApDeviceSsidListActivity.this;
            KasaSoftApConnectDeviceApActivity.Qh(kasaSoftApDeviceSsidListActivity, scanResult.SSID, kasaSoftApDeviceSsidListActivity.f44429f);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (KasaSoftApDeviceSsidListActivity.this.isDestroyed()) {
                return;
            }
            KasaSoftApDeviceSsidListActivity.this.ih();
        }
    }

    class c implements Comparator<ScanResult> {
        c() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ScanResult scanResult, ScanResult scanResult2) {
            return scanResult.level - scanResult2.level;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ih() {
        if (!com.tplink.iot.view.quicksetup.base.wifi.d.a(this)) {
            kh();
            return;
        }
        TPWifiScanReceiver tPWifiScanReceiver = this.f44428e;
        if (tPWifiScanReceiver == null) {
            kh();
            return;
        }
        List<ScanResult> listA = tPWifiScanReceiver.a();
        if (listA == null || listA.isEmpty()) {
            kh();
            return;
        }
        List<ScanResult> listD = j.D(listA, this.f44429f.getDeviceModel());
        if (listD == null || listD.isEmpty()) {
            kh();
            return;
        }
        this.f44426c.clear();
        this.f44426c.addAll(listD);
        mh();
    }

    private void initView() {
        this.f44427d = new Handler();
        this.f44424a.d(this);
        this.f44425b = new BulbSSIDAdapter(this, this.f44426c);
        RecyclerView recyclerView = this.f44424a.f27602b;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        recyclerView.setAdapter(this.f44425b);
        this.f44425b.o(new a());
        List<ScanResult> list = this.f44426c;
        if (list == null || list.isEmpty()) {
            kh();
        } else {
            mh();
        }
    }

    private void jh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        List list = (List) extras.getSerializable("bulb_ssid_list");
        if (list != null && !list.isEmpty()) {
            this.f44426c.addAll(list);
        }
        this.f44429f = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kh() {
        KasaSoftApDeviceSsidEmptyActivity.lh(this, this.f44429f);
        finish();
    }

    private void lh() {
        if (this.f44428e == null) {
            TPWifiScanReceiver tPWifiScanReceiver = new TPWifiScanReceiver();
            this.f44428e = tPWifiScanReceiver;
            k10.a.a(this, tPWifiScanReceiver, TPWifiScanReceiver.b());
        }
    }

    private void mh() {
        nh();
        this.f44425b.notifyDataSetChanged();
    }

    private void nh() {
        List<ScanResult> list = this.f44426c;
        if (list == null || list.size() <= 1) {
            return;
        }
        z0.a(this.f44426c, new c());
    }

    private void oh() {
        TPWifiScanReceiver tPWifiScanReceiver = this.f44428e;
        if (tPWifiScanReceiver != null) {
            unregisterReceiver(tPWifiScanReceiver);
            this.f44428e = null;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.image_nav_back) {
            onBackPressed();
            return;
        }
        if (id2 != R.id.tv_rescan_content) {
            return;
        }
        if (!com.tplink.iot.view.quicksetup.base.wifi.d.a(this)) {
            kh();
        } else {
            i.k().s();
            this.f44427d.postDelayed(new b(), WorkRequest.MIN_BACKOFF_MILLIS);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        this.f44424a = (ActivityKasaSoftapDeviceSsidListBinding) DataBindingUtil.setContentView(this, R.layout.activity_kasa_softap_device_ssid_list);
        jh();
        lh();
        initView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Handler handler = this.f44427d;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        oh();
        super.onDestroy();
    }
}

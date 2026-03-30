package com.tplink.iot.view.quicksetup.bulb;

import android.content.Intent;
import android.net.wifi.ScanResult;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.WorkRequest;
import com.tplink.iot.Utils.z0;
import com.tplink.iot.adapter.quicksetup.BulbSSIDAdapter;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.base.wifi.d;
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

/* JADX INFO: loaded from: classes5.dex */
public class SoftAPBulbSSIDListActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BulbSSIDAdapter f55937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ScanResult> f55938b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f55939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPWifiScanReceiver f55940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private QuickSetupInfoBundle f55941e;

    class a implements e {
        a() {
        }

        @Override // qp.e
        public void c(View view, int i11) {
            if (!d.a(SoftAPBulbSSIDListActivity.this)) {
                SoftAPBulbSSIDListActivity.this.kh();
                return;
            }
            ScanResult scanResult = (ScanResult) SoftAPBulbSSIDListActivity.this.f55938b.get(i11);
            SoftAPBulbSSIDListActivity softAPBulbSSIDListActivity = SoftAPBulbSSIDListActivity.this;
            SoftAPConnectBulbActivity.oi(softAPBulbSSIDListActivity, scanResult.SSID, softAPBulbSSIDListActivity.f55941e);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SoftAPBulbSSIDListActivity.this.isDestroyed()) {
                return;
            }
            SoftAPBulbSSIDListActivity.this.ih();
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
        if (!d.a(this)) {
            kh();
            return;
        }
        TPWifiScanReceiver tPWifiScanReceiver = this.f55940d;
        if (tPWifiScanReceiver == null) {
            kh();
            return;
        }
        List<ScanResult> listA = tPWifiScanReceiver.a();
        if (listA == null || listA.isEmpty()) {
            kh();
            return;
        }
        List<ScanResult> listD = j.D(listA, this.f55941e.getDeviceModel());
        if (listD == null || listD.isEmpty()) {
            kh();
            return;
        }
        this.f55938b.clear();
        this.f55938b.addAll(listD);
        mh();
    }

    private void initView() {
        this.f55939c = new Handler();
        findViewById(R.id.iv_back).setOnClickListener(this);
        findViewById(R.id.tv_rescan).setOnClickListener(this);
        this.f55937a = new BulbSSIDAdapter(this, this.f55938b);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.ssid_recycle_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        recyclerView.setAdapter(this.f55937a);
        this.f55937a.o(new a());
        List<ScanResult> list = this.f55938b;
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
            this.f55938b.addAll(list);
        }
        this.f55941e = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kh() {
        SoftAPBulbSSIDEmptyActivity.mh(this, this.f55941e);
        finish();
    }

    private void lh() {
        if (this.f55940d == null) {
            TPWifiScanReceiver tPWifiScanReceiver = new TPWifiScanReceiver();
            this.f55940d = tPWifiScanReceiver;
            k10.a.a(this, tPWifiScanReceiver, TPWifiScanReceiver.b());
        }
    }

    private void mh() {
        nh();
        this.f55937a.notifyDataSetChanged();
    }

    private void nh() {
        List<ScanResult> list = this.f55938b;
        if (list == null || list.size() <= 1) {
            return;
        }
        z0.a(this.f55938b, new c());
    }

    private void oh() {
        TPWifiScanReceiver tPWifiScanReceiver = this.f55940d;
        if (tPWifiScanReceiver != null) {
            unregisterReceiver(tPWifiScanReceiver);
            this.f55940d = null;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.iv_back) {
            onBackPressed();
            return;
        }
        if (id2 != R.id.tv_rescan) {
            return;
        }
        if (!d.a(this)) {
            kh();
        } else {
            i.k().s();
            this.f55939c.postDelayed(new b(), WorkRequest.MIN_BACKOFF_MILLIS);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_softap_bulb_ssid_list);
        jh();
        lh();
        initView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Handler handler = this.f55939c;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        oh();
        super.onDestroy();
    }
}

package com.tplink.iot.view.quicksetup.common;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.quicksetup.IoTIconAdapter;
import com.tplink.iot.view.quicksetup.base.QuickSetupInfoBean;
import com.tplink.iot.view.quicksetup.ble.ConnectWiFiPairActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.QuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupDeviceInfoBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import uo.s;
import uo.u;

/* JADX INFO: loaded from: classes5.dex */
public class PlugIconSelectActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private QuickSetupInfoBean f56200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private QuickSetupDeviceInfoBean f56201e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private QuickSetupViewModel f56202f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TPRefreshableButton2 f56203g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f56204i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f56205k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f56206o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ImageView f56207p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f56208q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f56209r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f56210s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f56197a = PlugIconSelectActivity.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IoTIconAdapter f56198b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<qp.d> f56199c = new ArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f56211v = 0;

    class a implements Observer<zy.n<Boolean>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable zy.n<Boolean> nVar) {
            PlugIconSelectActivity.this.f56210s = nVar == null || nVar.b() != 0;
            PlugIconSelectActivity plugIconSelectActivity = PlugIconSelectActivity.this;
            plugIconSelectActivity.yh(plugIconSelectActivity.f56210s);
            if (!PlugIconSelectActivity.this.f56205k) {
                PlugIconSelectActivity.this.uh();
                PlugIconSelectActivity.this.vh(nVar);
            } else {
                if (PlugIconSelectActivity.this.f56206o) {
                    PlugIconSelectActivity.this.f56202f.o1(PlugIconSelectActivity.this.f56204i);
                }
                PlugIconSelectActivity.this.rh();
            }
        }
    }

    class b implements Observer<Boolean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            if (bool == null || !bool.booleanValue()) {
                PlugIconSelectActivity.this.th();
            } else if (PlugIconSelectActivity.this.f56205k) {
                PlugIconSelectActivity.this.uh();
            } else {
                PlugIconSelectActivity.this.Ah();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ah() {
        this.f56201e.setAvatar(this.f56198b.p());
        QuickSetupInfoBean quickSetupInfoBean = this.f56200d;
        int iB = quickSetupInfoBean != null ? com.tplink.iot.view.quicksetup.base.j.B(quickSetupInfoBean.getComponentResult()) : 1;
        QuickSetupDeviceInfoBean quickSetupDeviceInfoBean = new QuickSetupDeviceInfoBean(this.f56201e.getNickname(), this.f56201e.getAvatar());
        if (!this.f56206o) {
            quickSetupDeviceInfoBean.setLocation(this.f56201e.getLocation());
        }
        this.f56202f.s1(quickSetupDeviceInfoBean, iB);
        if (this.f56206o) {
            this.f56202f.r1(this.f56200d.getResultDeviceId(), this.f56201e.getLocation());
        }
    }

    private void Bh() {
        this.f56202f.H0().observe(this, new a());
        this.f56202f.C0().observe(this, new b());
    }

    private void initData() {
        Iterator<String> it = ix.b.n(com.tplink.iot.view.quicksetup.base.j.x(this.f56200d), com.tplink.iot.view.quicksetup.base.j.t(this.f56200d)).iterator();
        while (it.hasNext()) {
            this.f56199c.add(new qp.d(it.next(), false));
        }
        this.f56199c.get(0).d(true);
    }

    private void initView() {
        ImageView imageView = (ImageView) findViewById(R.id.img_back);
        this.f56207p = imageView;
        imageView.setOnClickListener(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.icon_list);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        QuickSetupInfoBean quickSetupInfoBean = this.f56200d;
        String deviceModel = quickSetupInfoBean != null ? quickSetupInfoBean.getDeviceModel() : null;
        QuickSetupInfoBean quickSetupInfoBean2 = this.f56200d;
        IoTIconAdapter ioTIconAdapter = new IoTIconAdapter(this.f56199c, quickSetupInfoBean2 != null ? quickSetupInfoBean2.getDeviceType() : null, deviceModel);
        this.f56198b = ioTIconAdapter;
        recyclerView.setAdapter(ioTIconAdapter);
        TPRefreshableButton2 tPRefreshableButton2 = (TPRefreshableButton2) findViewById(R.id.btn_bottom);
        this.f56203g = tPRefreshableButton2;
        tPRefreshableButton2.setOnClickListener(this);
    }

    private void qh() {
        TPRefreshableButton2 tPRefreshableButton2 = this.f56203g;
        if (tPRefreshableButton2 != null) {
            tPRefreshableButton2.setText(getString(R.string.try_again));
            this.f56203g.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rh() {
        this.f56211v = System.currentTimeMillis();
        this.f56202f.o0(this.f56200d.getResultDeviceIdMD5(), this.f56205k, this.f56206o);
    }

    private void sh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f56200d = (QuickSetupInfoBean) extras.getSerializable("device_info_bean");
        this.f56201e = (QuickSetupDeviceInfoBean) extras.getSerializable("device_info");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void th() {
        ConnectWiFiPairActivity.qh(this, this.f56200d, this.f56210s ? this.f56201e : null);
        wh();
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uh() {
        if (this.f56205k) {
            this.f56209r = true;
        }
        zh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vh(zy.n<Boolean> nVar) {
        if (nVar == null || nVar.b() == 0) {
            return;
        }
        u.g(nVar.b());
    }

    private void wh() {
        if (this.f56200d != null) {
            s.a0(this.f56200d.getDeviceType(), this.f56200d.getDeviceModel(), this.f56200d.getDeviceIdMD5(), (int) ((System.currentTimeMillis() - this.f56211v) / 1000));
        }
    }

    private void xh() {
        if (this.f56200d != null) {
            s.Z(this.f56200d.getDeviceType(), this.f56200d.getDeviceModel(), this.f56200d.getDeviceIdMD5(), (int) ((System.currentTimeMillis() - this.f56211v) / 1000));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yh(boolean z11) {
        QuickSetupInfoBean quickSetupInfoBean = this.f56200d;
        if (quickSetupInfoBean == null) {
            return;
        }
        if (z11) {
            s.z(quickSetupInfoBean.getDeviceType(), this.f56200d.getDeviceModel(), this.f56200d.getDeviceIdMD5());
        } else {
            s.A(quickSetupInfoBean.getDeviceType(), this.f56200d.getDeviceModel(), this.f56200d.getDeviceIdMD5());
        }
    }

    private void zh() {
        CommonQuickSetupBean commonQuickSetupBean;
        QuickSetupInfoBean quickSetupInfoBean = this.f56200d;
        if (quickSetupInfoBean != null) {
            if (this.f56205k) {
                quickSetupInfoBean.setDeviceIdMD5(quickSetupInfoBean.getResultDeviceIdMD5());
            }
            commonQuickSetupBean = new CommonQuickSetupBean(this.f56200d.getDeviceIdMD5(), this.f56200d.getComponentResult());
        } else {
            commonQuickSetupBean = null;
        }
        QuickSetupDeviceInfoBean quickSetupDeviceInfoBean = this.f56210s ? this.f56201e : null;
        QuickSetupInfoBean quickSetupInfoBean2 = this.f56200d;
        SetupSuccessActivity.oh(this, commonQuickSetupBean, quickSetupDeviceInfoBean, quickSetupInfoBean2 != null ? quickSetupInfoBean2.getOnboardingStartTime() : 0L);
        xh();
        finish();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f56208q) {
            return;
        }
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 != R.id.btn_bottom) {
            if (id2 != R.id.img_back) {
                return;
            }
            finish();
        } else {
            this.f56208q = true;
            this.f56207p.setVisibility(4);
            if (this.f56205k) {
                Ah();
            } else {
                rh();
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_qs_plug_icon_select_icon);
        sh();
        QuickSetupInfoBean quickSetupInfoBean = this.f56200d;
        if (quickSetupInfoBean != null) {
            this.f56204i = quickSetupInfoBean.getDeviceIdMD5();
        }
        this.f56205k = com.tplink.iot.view.quicksetup.base.j.R(this.f56200d);
        this.f56206o = com.tplink.iot.view.quicksetup.base.j.d0(this.f56200d);
        if (this.f56205k) {
            QuickSetupInfoBean quickSetupInfoBean2 = this.f56200d;
            this.f56202f = (QuickSetupViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, quickSetupInfoBean2 == null ? "" : quickSetupInfoBean2.getDeviceIdMD5())).get(QuickSetupViewModel.class);
        } else {
            this.f56202f = (QuickSetupViewModel) ViewModelProviders.of(this).get(QuickSetupViewModel.class);
        }
        initData();
        initView();
        Bh();
        s.q(this.f56200d);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        QuickSetupViewModel quickSetupViewModel = this.f56202f;
        if (quickSetupViewModel != null) {
            quickSetupViewModel.e0();
            if (this.f56209r) {
                this.f56202f.o1(this.f56204i);
            }
        }
        qh();
        super.onDestroy();
    }
}

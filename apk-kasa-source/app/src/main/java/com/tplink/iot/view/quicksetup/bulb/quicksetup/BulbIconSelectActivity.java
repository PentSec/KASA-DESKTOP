package com.tplink.iot.view.quicksetup.bulb.quicksetup;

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
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.iot.view.quicksetup.common.SetupSuccessActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.bulb.BulbQuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupDeviceInfoBean;
import com.tplink.libtpnetwork.enumerate.EnumIoTAvatarType;
import ix.b;
import java.util.ArrayList;
import qp.d;
import uo.s;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class BulbIconSelectActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IoTIconAdapter f56056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private QuickSetupInfoBundle f56057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private QuickSetupDeviceInfoBean f56058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BulbQuickSetupViewModel f56059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TPRefreshableButton2 f56060f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f56055a = "BulbIconSelectActivity";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f56061g = false;

    class a implements Observer<n<Boolean>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<Boolean> nVar) {
            BulbIconSelectActivity.this.hh(nVar == null || nVar.b() != 0);
        }
    }

    private void fh() {
        TPRefreshableButton2 tPRefreshableButton2 = this.f56060f;
        if (tPRefreshableButton2 != null) {
            tPRefreshableButton2.setText(getString(R.string.try_again));
            this.f56060f.h();
        }
    }

    private void gh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f56057c = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
        this.f56058d = (QuickSetupDeviceInfoBean) extras.getSerializable("device_info");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hh(boolean z11) {
        CommonQuickSetupBean commonQuickSetupBean = new CommonQuickSetupBean(this.f56057c.getDeviceIdMD5(), this.f56057c.getComponentResult());
        commonQuickSetupBean.setFromQuickDiscovery(this.f56057c.isFromQuickDiscovery());
        SetupSuccessActivity.oh(this, commonQuickSetupBean, z11 ? this.f56058d : null, this.f56057c.getOnboardingStartTime());
        ih(z11);
        finish();
    }

    private void ih(boolean z11) {
        if (!z11) {
            s.A(this.f56057c.getDeviceType(), this.f56057c.getDeviceModel(), this.f56057c.getDeviceIdMD5());
        } else {
            s.z(this.f56057c.getDeviceType(), this.f56057c.getDeviceModel(), this.f56057c.getDeviceIdMD5());
            s.M(this.f56057c);
        }
    }

    private void initView() {
        ((ImageView) findViewById(R.id.img_back)).setOnClickListener(this);
        TPRefreshableButton2 tPRefreshableButton2 = (TPRefreshableButton2) findViewById(R.id.btn_bottom);
        this.f56060f = tPRefreshableButton2;
        tPRefreshableButton2.setOnClickListener(this);
        lh();
    }

    private void jh() {
        qb0.a.e("setDeviceInfo");
        IoTIconAdapter ioTIconAdapter = this.f56056b;
        this.f56058d.setAvatar(ioTIconAdapter != null ? ioTIconAdapter.p() : EnumIoTAvatarType.PLUG.getName());
        this.f56059e.o1(this.f56058d, j.B(this.f56057c.getComponentResult()));
        if (this.f56061g) {
            return;
        }
        qb0.a.e("setDeviceInfo setDeviceFamilyAndRoom2Cloud");
        this.f56059e.h1(this.f56058d.getLocation());
        this.f56061g = true;
    }

    private void kh() {
        this.f56059e.A0().observe(this, new a());
    }

    private void lh() {
        ArrayList arrayList = new ArrayList();
        for (String str : b.n(this.f56057c.getDeviceType(), this.f56057c.getDeviceModel())) {
            new d().c(str);
            arrayList.add(new d(str, false));
        }
        ((d) arrayList.get(0)).d(true);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.icon_list);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        IoTIconAdapter ioTIconAdapter = new IoTIconAdapter(arrayList, this.f56057c.getDeviceType(), this.f56057c.getDeviceModel());
        this.f56056b = ioTIconAdapter;
        recyclerView.setAdapter(ioTIconAdapter);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_bottom) {
            jh();
        } else {
            if (id2 != R.id.img_back) {
                return;
            }
            finish();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_qs_plug_icon_select_icon);
        gh();
        QuickSetupInfoBundle quickSetupInfoBundle = this.f56057c;
        this.f56059e = (BulbQuickSetupViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, quickSetupInfoBundle == null ? "" : quickSetupInfoBundle.getDeviceIdMD5())).get(BulbQuickSetupViewModel.class);
        initView();
        kh();
        s.r(this.f56057c);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        fh();
        super.onDestroy();
    }
}

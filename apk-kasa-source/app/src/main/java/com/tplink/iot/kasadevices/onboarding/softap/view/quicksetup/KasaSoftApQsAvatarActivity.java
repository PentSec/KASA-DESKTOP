package com.tplink.iot.kasadevices.onboarding.softap.view.quicksetup;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.iot.databinding.LayoutKasaOnboardingQsAvatarBinding;
import com.tplink.iot.kasadevices.onboarding.common.KasaOnboardingQsSuccessActivity;
import com.tplink.iot.kasadevices.onboarding.subg.adapter.KasaIoTIconAdapter;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.bulb.BulbQuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupDeviceInfoBean;
import com.tplink.libtpnetwork.enumerate.EnumIoTAvatarType;
import ix.b;
import java.util.ArrayList;
import qp.d;
import uo.s;
import zy.n;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSoftApQsAvatarActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private KasaIoTIconAdapter f44529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private QuickSetupInfoBundle f44530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private QuickSetupDeviceInfoBean f44531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BulbQuickSetupViewModel f44532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LayoutKasaOnboardingQsAvatarBinding f44533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ButtonWithProgress f44534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f44535g = false;

    class a implements Observer<n<Boolean>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<Boolean> nVar) {
            KasaSoftApQsAvatarActivity.this.hh(nVar == null || nVar.b() != 0);
        }
    }

    private void fh() {
        ButtonWithProgress buttonWithProgress = this.f44534f;
        if (buttonWithProgress != null) {
            buttonWithProgress.setButtonText(getString(R.string.try_again));
            this.f44534f.c(false);
        }
    }

    private void gh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f44530b = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
        this.f44531c = (QuickSetupDeviceInfoBean) extras.getSerializable("device_info");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hh(boolean z11) {
        CommonQuickSetupBean commonQuickSetupBean = new CommonQuickSetupBean(this.f44530b.getDeviceIdMD5(), this.f44530b.getComponentResult());
        commonQuickSetupBean.setFromQuickDiscovery(this.f44530b.isFromQuickDiscovery());
        KasaOnboardingQsSuccessActivity.oh(this, commonQuickSetupBean, z11 ? this.f44531c : null, this.f44530b.getOnboardingStartTime());
        ih(z11);
        finish();
    }

    private void ih(boolean z11) {
        if (z11) {
            s.z(this.f44530b.getDeviceType(), this.f44530b.getDeviceModel(), this.f44530b.getDeviceIdMD5());
        } else {
            s.A(this.f44530b.getDeviceType(), this.f44530b.getDeviceModel(), this.f44530b.getDeviceIdMD5());
        }
    }

    private void initView() {
        this.f44533e.d(this);
        this.f44533e.f37371q.setText(getString(R.string.customize_icon_message, getString(R.string.smart_hub)));
        this.f44534f = this.f44533e.f37362c;
        lh();
    }

    private void jh() {
        qb0.a.e("setDeviceInfo");
        KasaIoTIconAdapter kasaIoTIconAdapter = this.f44529a;
        this.f44531c.setAvatar(kasaIoTIconAdapter != null ? kasaIoTIconAdapter.p() : EnumIoTAvatarType.PLUG.getName());
        this.f44532d.o1(this.f44531c, j.B(this.f44530b.getComponentResult()));
        if (this.f44535g) {
            return;
        }
        qb0.a.e("setDeviceInfo setDeviceFamilyAndRoom2Cloud");
        this.f44532d.h1(this.f44531c.getLocation());
        this.f44535g = true;
    }

    private void kh() {
        this.f44532d.A0().observe(this, new a());
    }

    private void lh() {
        ArrayList arrayList = new ArrayList();
        for (String str : b.n(this.f44530b.getDeviceType(), this.f44530b.getDeviceModel())) {
            new d().c(str);
            arrayList.add(new d(str, false));
        }
        ((d) arrayList.get(0)).d(true);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.rv_image_icons);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        KasaIoTIconAdapter kasaIoTIconAdapter = new KasaIoTIconAdapter(arrayList, b.l(this.f44530b.getDeviceModel()), this.f44530b.getDeviceModel());
        this.f44529a = kasaIoTIconAdapter;
        recyclerView.setAdapter(kasaIoTIconAdapter);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.button_with_progress) {
            this.f44534f.c(true);
            jh();
        } else {
            if (id2 != R.id.image_nav_back) {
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
        this.f44533e = (LayoutKasaOnboardingQsAvatarBinding) DataBindingUtil.setContentView(this, R.layout.layout_kasa_onboarding_qs_avatar);
        gh();
        QuickSetupInfoBundle quickSetupInfoBundle = this.f44530b;
        this.f44532d = (BulbQuickSetupViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, quickSetupInfoBundle == null ? "" : quickSetupInfoBundle.getDeviceIdMD5())).get(BulbQuickSetupViewModel.class);
        initView();
        kh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        fh();
        super.onDestroy();
    }
}

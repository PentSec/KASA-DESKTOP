package com.tplink.iot.kasadevices.onboarding.softap.view.quicksetup;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.view.quicksetup.bulb.quicksetup.BulbNickNameInputActivity;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.bulb.BulbQuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.InheritInfoParams;
import gs.b;
import yc0.c;
import zy.n;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSoftApInheritAfterSetQsInfoActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QuickSetupInfoBundle f44526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BulbQuickSetupViewModel f44527b;

    class a implements Observer<n<Boolean>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<Boolean> nVar) {
            f0.j();
            if (nVar == null || !nVar.a().booleanValue()) {
                KasaSoftApInheritAfterSetQsInfoActivity.this.f44526a.setInheritAndSuccess(false);
                KasaSoftApInheritAfterSetQsInfoActivity.this.jh();
            } else {
                KasaSoftApInheritAfterSetQsInfoActivity.this.f44526a.setInheritAndSuccess(true);
                KasaSoftApInheritAfterSetQsInfoActivity.this.ih();
            }
        }
    }

    private void hh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f44526a = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ih() {
        b.a(this, this.f44526a);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jh() {
        if (c.D(this.f44526a.getDeviceModel())) {
            BulbNickNameInputActivity.lh(this, this.f44526a);
        } else {
            KasaSoftApQsNicknameActivity.lh(this, this.f44526a);
        }
        finish();
    }

    private void kh() {
        ((ImageView) findViewById(R.id.image_nav_back)).setVisibility(4);
        ((Button) findViewById(R.id.btn_follow)).setOnClickListener(this);
        ((TextView) findViewById(R.id.tv_skip)).setOnClickListener(this);
    }

    public static void lh(Context context, QuickSetupInfoBundle quickSetupInfoBundle) {
        Intent intent = new Intent(context, (Class<?>) KasaSoftApInheritAfterSetQsInfoActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("quick_setup_bundle", quickSetupInfoBundle);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private void mh(boolean z11) {
        f0.w(this);
        this.f44527b.k1(new InheritInfoParams(z11));
    }

    private void nh() {
        this.f44527b.z0().observe(this, new a());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_follow) {
            mh(true);
        } else {
            if (id2 != R.id.tv_skip) {
                return;
            }
            mh(false);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.layout_kasa_onboarding_select_inherit_info);
        hh();
        QuickSetupInfoBundle quickSetupInfoBundle = this.f44526a;
        BulbQuickSetupViewModel bulbQuickSetupViewModel = (BulbQuickSetupViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, quickSetupInfoBundle == null ? "" : quickSetupInfoBundle.getDeviceIdMD5())).get(BulbQuickSetupViewModel.class);
        this.f44527b = bulbQuickSetupViewModel;
        bulbQuickSetupViewModel.i1(this.f44526a.getDeviceModel());
        kh();
        nh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}

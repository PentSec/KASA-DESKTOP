package com.tplink.iot.kasadevices.onboarding.softap.view.common;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.databinding.ActivityKasaSoftapDeviceSsidEmptyBinding;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.iot.viewmodel.quicksetup.bulb.BulbQuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import df0.g;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSoftApDeviceSsidEmptyActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QuickSetupInfoBundle f44413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BulbQuickSetupViewModel f44414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ActivityKasaSoftapDeviceSsidEmptyBinding f44415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.reactivex.disposables.b f44416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Animation f44417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f44418f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f44419g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f44420i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f44421k;

    class a implements g<i80.a> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(i80.a aVar) throws Exception {
            if (aVar.d()) {
                KasaSoftApDeviceSsidEmptyActivity.this.kh(null);
            } else {
                KasaSoftApDeviceSsidEmptyActivity.this.oh();
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (KasaSoftApDeviceSsidEmptyActivity.this.f44421k) {
                return;
            }
            KasaSoftApDeviceSsidEmptyActivity.this.oh();
        }
    }

    private void hh() {
        if (!com.tplink.iot.view.quicksetup.base.wifi.d.a(this)) {
            nh();
            mh();
            return;
        }
        String strR = j.r();
        if (j.U(strR, this.f44413a.getDeviceModel())) {
            kh(strR);
        } else {
            nh();
            ih();
        }
    }

    private void ih() {
        Handler handler = this.f44420i;
        if (handler == null) {
            return;
        }
        handler.postDelayed(new b(), 2000L);
    }

    private void initView() {
        this.f44420i = new Handler();
        this.f44417e = AnimationUtils.loadAnimation(this, R.anim.anim_common_roate);
        this.f44415c.d(this);
        ActivityKasaSoftapDeviceSsidEmptyBinding activityKasaSoftapDeviceSsidEmptyBinding = this.f44415c;
        this.f44418f = activityKasaSoftapDeviceSsidEmptyBinding.f27592c;
        this.f44419g = activityKasaSoftapDeviceSsidEmptyBinding.f27590a;
        TextViewPlus textViewPlus = activityKasaSoftapDeviceSsidEmptyBinding.f27595f;
        ImageView imageView = activityKasaSoftapDeviceSsidEmptyBinding.f27593d;
        textViewPlus.setText(getString(R.string.qs_connect_device_network_content_common, ix.b.y(this.f44413a.getDeviceModel())));
        imageView.setImageResource(gs.a.c(this.f44413a.getDeviceModel()));
    }

    private void jh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f44413a = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kh(String str) {
        KasaSoftApConnectDeviceApActivity.Qh(this, str, this.f44413a);
    }

    public static void lh(Context context, QuickSetupInfoBundle quickSetupInfoBundle) {
        Intent intent = new Intent(context, (Class<?>) KasaSoftApDeviceSsidEmptyActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("quick_setup_bundle", quickSetupInfoBundle);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private void mh() {
        this.f44416d = this.f44414b.Y0(ix.b.l(this.f44413a.getDeviceModel())).M0(new a());
    }

    private void nh() {
        ImageView imageView = this.f44418f;
        if (imageView != null) {
            imageView.setVisibility(0);
            this.f44418f.startAnimation(this.f44417e);
        }
        TextView textView = this.f44419g;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oh() {
        ImageView imageView = this.f44418f;
        if (imageView != null) {
            imageView.clearAnimation();
            this.f44418f.setVisibility(8);
        }
        TextView textView = this.f44419g;
        if (textView != null) {
            textView.setVisibility(0);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.button_link_text) {
            hh();
        } else {
            if (id2 != R.id.image_nav_back) {
                return;
            }
            onBackPressed();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f44415c = (ActivityKasaSoftapDeviceSsidEmptyBinding) DataBindingUtil.setContentView(this, R.layout.activity_kasa_softap_device_ssid_empty);
        jh();
        BulbQuickSetupViewModel bulbQuickSetupViewModel = (BulbQuickSetupViewModel) ViewModelProviders.of(this).get(BulbQuickSetupViewModel.class);
        this.f44414b = bulbQuickSetupViewModel;
        bulbQuickSetupViewModel.i1(this.f44413a.getDeviceModel());
        initView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f44421k = true;
        io.reactivex.disposables.b bVar = this.f44416d;
        if (bVar != null) {
            bVar.dispose();
        }
        Handler handler = this.f44420i;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        oh();
    }
}

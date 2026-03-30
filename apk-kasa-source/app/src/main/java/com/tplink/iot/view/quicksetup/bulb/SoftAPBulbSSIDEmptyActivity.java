package com.tplink.iot.view.quicksetup.bulb;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.base.wifi.d;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.iot.viewmodel.quicksetup.bulb.BulbQuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import df0.g;

/* JADX INFO: loaded from: classes5.dex */
public class SoftAPBulbSSIDEmptyActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QuickSetupInfoBundle f55926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BulbQuickSetupViewModel f55927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.reactivex.disposables.b f55928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Animation f55929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f55930e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f55931f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handler f55932g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f55933i;

    class a implements w0.i {
        a() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            SoftAPBulbSSIDEmptyActivity.this.ih();
        }
    }

    class b implements g<i80.a> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(i80.a aVar) throws Exception {
            if (aVar.d()) {
                SoftAPBulbSSIDEmptyActivity.this.lh(null);
            } else {
                SoftAPBulbSSIDEmptyActivity.this.ph();
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SoftAPBulbSSIDEmptyActivity.this.f55933i) {
                return;
            }
            SoftAPBulbSSIDEmptyActivity.this.ph();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ih() {
        if (!d.a(this)) {
            oh();
            nh();
            return;
        }
        String strR = j.r();
        if (j.U(strR, this.f55926a.getDeviceModel())) {
            lh(strR);
        } else {
            oh();
            jh();
        }
    }

    private void initView() {
        this.f55932g = new Handler();
        this.f55929d = AnimationUtils.loadAnimation(this, R.anim.anim_common_roate);
        this.f55930e = (ImageView) findViewById(R.id.iv_device_loading);
        TextView textView = (TextView) findViewById(R.id.tv_bottom_tip);
        this.f55931f = textView;
        w0.o(textView, getString(R.string.quicksetup_already_connected), ContextCompat.getColor(this, R.color.common_iot_purple), new a());
        TextView textView2 = (TextView) findViewById(R.id.tv_device_network_content);
        ImageView imageView = (ImageView) findViewById(R.id.iv_device_ssid_connect);
        textView2.setText(getString(R.string.qs_connect_device_network_content_common, ix.b.y(this.f55926a.getDeviceModel())));
        imageView.setImageResource(ix.b.x(this.f55926a.getDeviceModel()));
    }

    private void jh() {
        Handler handler = this.f55932g;
        if (handler == null) {
            return;
        }
        handler.postDelayed(new c(), 2000L);
    }

    private void kh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f55926a = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lh(String str) {
        SoftAPConnectBulbActivity.oi(this, str, this.f55926a);
    }

    public static void mh(Context context, QuickSetupInfoBundle quickSetupInfoBundle) {
        Intent intent = new Intent(context, (Class<?>) SoftAPBulbSSIDEmptyActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("quick_setup_bundle", quickSetupInfoBundle);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private void nh() {
        this.f55928c = this.f55927b.Y0(ix.b.l(this.f55926a.getDeviceModel())).M0(new b());
    }

    private void oh() {
        ImageView imageView = this.f55930e;
        if (imageView != null) {
            imageView.setVisibility(0);
            this.f55930e.startAnimation(this.f55929d);
        }
        TextView textView = this.f55931f;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ph() {
        ImageView imageView = this.f55930e;
        if (imageView != null) {
            imageView.clearAnimation();
            this.f55930e.setVisibility(8);
        }
        TextView textView = this.f55931f;
        if (textView != null) {
            textView.setVisibility(0);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_softap_bulb_ssid_empty);
        setToolbarTitle("");
        kh();
        BulbQuickSetupViewModel bulbQuickSetupViewModel = (BulbQuickSetupViewModel) ViewModelProviders.of(this).get(BulbQuickSetupViewModel.class);
        this.f55927b = bulbQuickSetupViewModel;
        bulbQuickSetupViewModel.i1(this.f55926a.getDeviceModel());
        initView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f55933i = true;
        io.reactivex.disposables.b bVar = this.f55928c;
        if (bVar != null) {
            bVar.dispose();
        }
        Handler handler = this.f55932g;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        ph();
    }
}

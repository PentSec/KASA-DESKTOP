package com.tplink.hellotp.features.devicesettings.smartbulb_old;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.tplink.hellotp.model.LightState;
import com.tplink.hellotp.model.SmartBulb;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SBDefaultStateActivity extends AbstractMvpActivity<com.tplink.hellotp.features.devicesettings.smartbulb_old.b, com.tplink.hellotp.features.devicesettings.smartbulb_old.a> implements com.tplink.hellotp.features.devicesettings.smartbulb_old.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private SmartBulb f17100k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private zd0.c f17101o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f17102p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f17103q;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SBDefaultStateActivity.this.finish();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SBSelectDefaultStateActivity.xh(SBDefaultStateActivity.this, false);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SBSelectDefaultStateActivity.xh(SBDefaultStateActivity.this, true);
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LightState f17107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LightState f17108b;

        d(LightState lightState, LightState lightState2) {
            this.f17107a = lightState;
            this.f17108b = lightState2;
        }

        @Override // java.lang.Runnable
        public void run() {
            TextView textView = SBDefaultStateActivity.this.f17102p;
            LightState lightState = this.f17107a;
            SBDefaultStateActivity sBDefaultStateActivity = SBDefaultStateActivity.this;
            textView.setText(lightState.getDisplayName(sBDefaultStateActivity, sBDefaultStateActivity.f17100k.getLightPreferredState()));
            TextView textView2 = SBDefaultStateActivity.this.f17103q;
            LightState lightState2 = this.f17108b;
            SBDefaultStateActivity sBDefaultStateActivity2 = SBDefaultStateActivity.this;
            textView2.setText(lightState2.getDisplayName(sBDefaultStateActivity2, sBDefaultStateActivity2.f17100k.getLightPreferredState()));
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartbulb_old.b
    public void Zf(LightState lightState, LightState lightState2) {
        new Handler(Looper.getMainLooper()).post(new d(lightState, lightState2));
    }

    public void initView() {
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(p.bulb_default_states_title);
        }
        findViewById(u7.i.back_exit).setOnClickListener(new a());
        findViewById(u7.i.activity_lb_default_state_app_on_entry).setOnClickListener(new b());
        findViewById(u7.i.activity_lb_default_state_power_on_entry).setOnClickListener(new c());
        this.f17102p = (TextView) findViewById(u7.i.activity_lb_default_state_app_on_value);
        this.f17103q = (TextView) findViewById(u7.i.activity_lb_default_state_power_on_value);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_lb_default_state);
        zd0.c cVarI = zd0.c.i();
        this.f17101o = cVarI;
        this.f17100k = (SmartBulb) cVarI.b();
        initView();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        getPresenter().H0();
        Zf(this.f17100k.getLightDefaultBehaviorApp(), this.f17100k.getLightDefaultBehaviorPower());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: wh, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.devicesettings.smartbulb_old.a i1() {
        return new com.tplink.hellotp.features.devicesettings.smartbulb_old.c(this.f10589a);
    }
}

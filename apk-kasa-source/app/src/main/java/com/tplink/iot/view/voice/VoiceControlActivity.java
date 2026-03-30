package com.tplink.iot.view.voice;

import android.os.Bundle;
import android.view.View;
import com.tplink.iot.view.about.CommonWebActivity;
import com.tplink.iot.view.ifttt.IftttHintActivity;
import com.tplink.iot.view.thirdpartlink.ThirdPartLinkAppSelectActivity;
import com.tplink.iot.view.thirdpartlink.ThirdPartLinkNetworkType;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import g80.t;
import kt.d;
import uo.q;

/* JADX INFO: loaded from: classes5.dex */
public class VoiceControlActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f57813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f57814b;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.tv_alice /* 2131368935 */:
                CommonWebActivity.sh(this, getResources().getString(R.string.yandex_alice), "https://www.tapo.com/app/#/guidance/alice?locale=" + d.g());
                q.b();
                break;
            case R.id.tv_amazon /* 2131368939 */:
                ThirdPartLinkAppSelectActivity.INSTANCE.a(this, ThirdPartLinkNetworkType.AMAZON);
                q.c();
                break;
            case R.id.tv_clova /* 2131369070 */:
                CommonWebActivity.sh(this, getResources().getString(R.string.clova), "https://www.tp-link.com/support/faq/3451?locale=" + d.g());
                q.i();
                break;
            case R.id.tv_google /* 2131369338 */:
                ThirdPartLinkAppSelectActivity.INSTANCE.a(this, ThirdPartLinkNetworkType.GOOGLE);
                q.m();
                break;
            case R.id.tv_ifttt /* 2131369418 */:
                gotoActivity(IftttHintActivity.class);
                q.o();
                break;
            case R.id.tv_mail_ru /* 2131369521 */:
                CommonWebActivity.sh(this, getResources().getString(R.string.mail_ru), "https://www.tapo.com/app/#/guidance/mailRu?locale=" + d.g());
                q.q();
                break;
            case R.id.tv_smart_things /* 2131369995 */:
                CommonWebActivity.sh(this, getResources().getString(R.string.samsung_smart_things), "https://www.tapo.com/app/#/guidance/smartThings?locale=" + d.g());
                q.A();
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_voice_control);
        setToolbarTitle(R.string.drawer_voice_v2);
        findViewById(R.id.tv_ifttt).setOnClickListener(this);
        findViewById(R.id.tv_google).setOnClickListener(this);
        findViewById(R.id.tv_amazon).setOnClickListener(this);
        findViewById(R.id.tv_alice).setOnClickListener(this);
        findViewById(R.id.tv_smart_things).setOnClickListener(this);
        findViewById(R.id.tv_mail_ru).setOnClickListener(this);
        findViewById(R.id.tv_clova).setOnClickListener(this);
        this.f57813a = findViewById(R.id.ll_alice);
        this.f57814b = findViewById(R.id.ll_mail_ru);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        this.f57813a.setVisibility(t.a() ? 0 : 8);
        this.f57814b.setVisibility(t.a() ? 0 : 8);
    }
}

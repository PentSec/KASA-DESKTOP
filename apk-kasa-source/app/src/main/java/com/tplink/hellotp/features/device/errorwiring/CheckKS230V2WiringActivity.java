package com.tplink.hellotp.features.device.errorwiring;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.setup.installguide.installguideitems.InstallGuideWithWebViewFragment;
import u7.d;
import u7.f;
import u7.i;
import u7.j;
import u7.p;
import zn.c;
import zn.d;

/* JADX INFO: loaded from: classes3.dex */
public class CheckKS230V2WiringActivity extends TPActivity {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f15290f = false;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ph() {
        Bundle bundle = new Bundle();
        bundle.putString(InstallGuideWithWebViewFragment.f20750b, "https://www.tp-link.com/support/faq/3400");
        InstallGuideWithWebViewFragment.Jc(bundle).show(getSupportFragmentManager(), InstallGuideWithWebViewFragment.f20749a);
    }

    public static void qh(Activity activity) {
        activity.startActivity(new Intent(activity, (Class<?>) CheckKS230V2WiringActivity.class));
        activity.overridePendingTransition(d.slide_in_from_bottom, d.hold);
    }

    public static void rh(Context context) {
        context.startActivity(new Intent(context, (Class<?>) CheckKS230V2WiringActivity.class));
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(d.hold, d.slide_out_to_bottom);
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.fragment_layout_check_wiring_state_v2);
        TextView textView = (TextView) findViewById(i.subtitle);
        String string = getString(p.ks230_check_wiring_subtitle_v2_new);
        String string2 = getString(p.text_installation_guide);
        int color = ContextCompat.getColor(this, f.text_body_highlight);
        c.e eVar = new c.e() { // from class: xd.a
            @Override // zn.c.e
            public final void d() {
                this.f92728a.ph();
            }
        };
        String string3 = getString(p.ks230_turn_off_circuit_breaker);
        int i11 = f.text_body_danger_highlight;
        c.g(this, textView, string, string2, color, eVar, string3, ContextCompat.getColor(this, i11));
        TextView textView2 = (TextView) findViewById(i.subtitle_1);
        zn.d dVarC = new d.b().d(Integer.valueOf(i11)).e("Roboto/Roboto-Medium.ttf").c();
        int i12 = p.ks230_check_wiring_subtitle_seek_assistance_v2;
        int i13 = p.technical_support;
        textView2.setText(c.b(this, dVarC, getString(i12, getString(i13)), getString(i13)));
        if (getIntent() != null) {
            this.f15290f = getIntent().getBooleanExtra("IS_FROM_DEEPLINK", false);
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        super.startActivity(intent);
        overridePendingTransition(u7.d.slide_in_from_bottom, u7.d.hold);
    }
}

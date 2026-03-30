package com.tplink.hellotp.features.device.errorwiring;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.setup.installguide.installguideitems.InstallGuideWithWebViewFragment;
import com.tplink.hellotp.ui.a;
import u7.d;
import u7.f;
import u7.i;
import u7.j;
import u7.p;
import zn.c;
import zn.d;

/* JADX INFO: loaded from: classes3.dex */
public class CheckKS230WiringActivity extends TPActivity {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f15291f = false;

    class a implements a.InterfaceC0353a {
        a() {
        }

        @Override // com.tplink.hellotp.ui.a.InterfaceC0353a
        public void d() {
            Bundle bundle = new Bundle();
            bundle.putString(InstallGuideWithWebViewFragment.f20750b, "https://www.tp-link.com/support/faq/3037");
            InstallGuideWithWebViewFragment.Jc(bundle).show(CheckKS230WiringActivity.this.getSupportFragmentManager(), InstallGuideWithWebViewFragment.f20749a);
        }
    }

    public static void oh(Activity activity) {
        activity.startActivity(new Intent(activity, (Class<?>) CheckKS230WiringActivity.class));
        activity.overridePendingTransition(d.slide_in_from_bottom, d.hold);
    }

    public static void ph(Context context) {
        context.startActivity(new Intent(context, (Class<?>) CheckKS230WiringActivity.class));
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(d.hold, d.slide_out_to_bottom);
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.fragment_layout_check_wiring_state);
        TextView textView = (TextView) findViewById(i.subtitle);
        zn.d dVarC = new d.b().d(Integer.valueOf(f.text_body_highlight)).e("Roboto/Roboto-Medium.ttf").c();
        int i11 = p.ks230_check_wiring_subtitle;
        int i12 = p.text_installation_guide;
        textView.setText(c.c(this, dVarC, getString(i11, getString(i12)), zn.a.a(getString(i12), new a())));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        TextView textView2 = (TextView) findViewById(i.subtitle_4);
        d.b bVar = new d.b();
        int i13 = f.text_body_danger_highlight;
        zn.d dVarC2 = bVar.d(Integer.valueOf(i13)).e("Roboto/Roboto-Medium.ttf").c();
        int i14 = p.ks230_check_wiring_subtitle_swap_wires_2;
        int i15 = p.text_satellite_upper;
        textView2.setText(c.b(this, dVarC2, getString(i14, getString(i15)), getString(i15)));
        TextView textView3 = (TextView) findViewById(i.subtitle_7);
        zn.d dVarC3 = new d.b().d(Integer.valueOf(i13)).e("Roboto/Roboto-Medium.ttf").c();
        int i16 = p.ks230_check_wiring_subtitle_seek_assistance;
        int i17 = p.technical_support;
        textView3.setText(c.b(this, dVarC3, getString(i16, getString(i17)), getString(i17)));
        if (getIntent() != null) {
            this.f15291f = getIntent().getBooleanExtra("IS_FROM_DEEPLINK", false);
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        super.startActivity(intent);
        overridePendingTransition(u7.d.slide_in_from_bottom, u7.d.hold);
    }
}

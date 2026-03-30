package com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.fragment.PostSetupFirmwareUpdateFragment;
import com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.fragment.legacy.PostSetupFirmwareUpdateFragmentLegacy;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class PostSetupFirmwareActivity extends TPActivity {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f19249i = "PostSetupFirmwareActivity";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f19250k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f19251o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f19252p;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f19253f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.a f19254g = new a();

    class a implements com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.a {
        a() {
        }

        @Override // com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.a
        public void a() {
            Intent intent = new Intent();
            intent.putExtra(PostSetupFirmwareActivity.f19251o, -100);
            PostSetupFirmwareActivity.this.setResult(-1, intent);
            PostSetupFirmwareActivity.this.finish();
        }

        @Override // com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.a
        public void b() {
            Intent intent = new Intent();
            intent.putExtra(PostSetupFirmwareActivity.f19251o, -102);
            PostSetupFirmwareActivity.this.setResult(-1, intent);
            PostSetupFirmwareActivity.this.finish();
        }

        @Override // com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.a
        public void c() {
            Intent intent = new Intent();
            intent.putExtra(PostSetupFirmwareActivity.f19251o, 100);
            PostSetupFirmwareActivity.this.setResult(-1, intent);
            PostSetupFirmwareActivity.this.finish();
        }
    }

    static {
        String simpleName = PostSetupFirmwareActivity.class.getSimpleName();
        f19250k = simpleName + "EXTRA_DEVICE_ID";
        f19251o = simpleName + "EXTRA_RESPONSE_CODE";
        f19252p = pn.a.a();
    }

    private void ph() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f19253f = intent.getStringExtra(f19250k);
        }
    }

    private Fragment qh(DeviceContext deviceContext) {
        return PostSetupFirmwareUpdateHelper.a(deviceContext) ? PostSetupFirmwareUpdateFragment.ce(deviceContext, this.f19254g) : PostSetupFirmwareUpdateFragmentLegacy.Ed(deviceContext, this.f19254g);
    }

    private void rh() {
        DeviceContext deviceContextZ;
        ph();
        if (TextUtils.isEmpty(this.f19253f) || (deviceContextZ = this.f10589a.c().z(this.f19253f)) == null) {
            return;
        }
        getSupportFragmentManager().beginTransaction().add(i.content, qh(deviceContextZ), PostSetupFirmwareUpdateFragment.A).commit();
    }

    public static boolean sh(Activity activity, com.tplink.hellotp.features.onboarding.b bVar) {
        if (bVar.getData() == null || !(bVar.getData() instanceof DeviceContext)) {
            return false;
        }
        DeviceContext deviceContext = (DeviceContext) bVar.getData();
        Intent intent = new Intent(activity, (Class<?>) PostSetupFirmwareActivity.class);
        intent.putExtra(f19250k, deviceContext.getDeviceId());
        activity.startActivityForResult(intent, f19252p);
        return true;
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        r.e(f19249i, "on Create");
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        rh();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}

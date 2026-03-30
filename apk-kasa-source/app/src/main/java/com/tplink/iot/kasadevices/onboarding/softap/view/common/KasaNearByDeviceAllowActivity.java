package com.tplink.iot.kasadevices.onboarding.softap.view.common;

import an.h;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.ActivityCompat;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.k;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: KasaNearByDeviceAllowActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000  2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001!B\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\b\u0010\r\u001a\u00020\u0004H\u0014J/\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\""}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/softap/view/common/KasaNearByDeviceAllowActivity;", "Lcom/tplink/hellotp/activity/TPActivity;", "Landroid/view/View$OnClickListener;", "Landroidx/core/app/ActivityCompat$OnRequestPermissionsResultCallback;", "Lpf0/j;", "ph", "rh", "qh", "oh", "sh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onResume", "", "requestCode", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/view/quicksetup/bulb/utils/QuickSetupInfoBundle;", "f", "Lcom/tplink/iot/view/quicksetup/bulb/utils/QuickSetupInfoBundle;", "mQuickSetupInfo", "<init>", "()V", "i", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaNearByDeviceAllowActivity extends TPActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private QuickSetupInfoBundle mQuickSetupInfo;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f44375g = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.onboarding.softap.view.common.KasaNearByDeviceAllowActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaNearByDeviceAllowActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/softap/view/common/KasaNearByDeviceAllowActivity$a;", "", "Landroid/app/Activity;", "context", "Lcom/tplink/iot/view/quicksetup/bulb/utils/QuickSetupInfoBundle;", "quickSetupInfoBundle", "", "requestCode", "Lpf0/j;", "a", "REQUEST_CODE_NEARBY_DEVICES_PERMISSION", "I", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Activity context, QuickSetupInfoBundle quickSetupInfoBundle, int i11) {
            j.h(context, "context");
            Intent intent = new Intent(context, (Class<?>) KasaNearByDeviceAllowActivity.class);
            Bundle bundle = new Bundle();
            bundle.putSerializable("quick_setup_bundle", quickSetupInfoBundle);
            intent.putExtras(bundle);
            context.startActivityForResult(intent, i11);
        }

        private Companion() {
        }
    }

    private final void oh() {
        sh();
        KasaSoftApDeviceSsidEmptyActivity.lh(this, this.mQuickSetupInfo);
        finish();
    }

    private final void ph() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.mQuickSetupInfo = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
    }

    private final void qh() {
        setResult(-1);
        finish();
    }

    private final void rh() {
        ImageView imageView = (ImageView) findViewById(R.id.img_back);
        TextView textView = (TextView) findViewById(R.id.btn_bottom);
        TextView textView2 = (TextView) findViewById(R.id.tv_skip);
        imageView.setOnClickListener(this);
        textView.setOnClickListener(this);
        textView2.setOnClickListener(this);
    }

    private final void sh() {
        r10.d.H0().h("has_refused_nearby_device_permission", true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            finish();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_bottom) {
            if (h.b(this)) {
                qh();
                return;
            } else {
                ActivityCompat.requestPermissions(this, new String[]{"android.permission.NEARBY_WIFI_DEVICES"}, 32);
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_skip) {
            oh();
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.kasa_near_by_devices_allow_activity);
        ph();
        rh();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        j.h(permissions, "permissions");
        j.h(grantResults, "grantResults");
        if (requestCode == 32) {
            if (h.d(grantResults, new String[]{"android.permission.NEARBY_WIFI_DEVICES"})) {
                qh();
            } else {
                if (ActivityCompat.shouldShowRequestPermissionRationale(this, "android.permission.NEARBY_WIFI_DEVICES")) {
                    return;
                }
                oh();
            }
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (h.b(this)) {
            qh();
        }
    }
}

package com.tplink.iot.view.quicksetup.discovery;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.databinding.ActivityDiscoveryDevicePairingFailedBinding;
import com.tplink.iot.view.quicksetup.discovery.DiscoveryDevicePairingFailedActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplinkra.db.android.model.Device;
import ix.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DiscoveryDevicePairingFailedActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\u0012\u0010\b\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\b\u0010\t\u001a\u00020\u0002H\u0016R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/view/quicksetup/discovery/DiscoveryDevicePairingFailedActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "initData", "initView", "jh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onBackPressed", "Lcom/tplink/iot/databinding/ActivityDiscoveryDevicePairingFailedBinding;", "a", "Lcom/tplink/iot/databinding/ActivityDiscoveryDevicePairingFailedBinding;", "mBinding", "", "b", "Ljava/lang/String;", "mDeviceModel", "<init>", "()V", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DiscoveryDevicePairingFailedActivity extends BaseActivity {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityDiscoveryDevicePairingFailedBinding mBinding;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f56356c = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mDeviceModel = "";

    /* JADX INFO: renamed from: com.tplink.iot.view.quicksetup.discovery.DiscoveryDevicePairingFailedActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DiscoveryDevicePairingFailedActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/quicksetup/discovery/DiscoveryDevicePairingFailedActivity$a;", "", "Landroid/app/Activity;", "activity", "", Device.DEVICE_MODEL, "", "requestCode", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Activity activity, String str, int i11) {
            j.h(activity, "activity");
            Intent intent = new Intent(activity, (Class<?>) DiscoveryDevicePairingFailedActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("device_model", str);
            intent.putExtras(bundle);
            activity.startActivityForResult(intent, i11);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gh(DiscoveryDevicePairingFailedActivity this$0, View view) {
        j.h(this$0, "this$0");
        this$0.setResult(-1);
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hh(DiscoveryDevicePairingFailedActivity this$0, View view) {
        j.h(this$0, "this$0");
        this$0.jh();
    }

    public static final void ih(Activity activity, String str, int i11) {
        INSTANCE.a(activity, str, i11);
    }

    private final void initData() {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("device_model") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mDeviceModel = stringExtra;
    }

    private final void initView() {
        ActivityDiscoveryDevicePairingFailedBinding activityDiscoveryDevicePairingFailedBinding = this.mBinding;
        ActivityDiscoveryDevicePairingFailedBinding activityDiscoveryDevicePairingFailedBinding2 = null;
        if (activityDiscoveryDevicePairingFailedBinding == null) {
            j.y("mBinding");
            activityDiscoveryDevicePairingFailedBinding = null;
        }
        com.tplink.iot.view.quicksetup.base.j.n0(this, activityDiscoveryDevicePairingFailedBinding.f26536d, this.mDeviceModel);
        ActivityDiscoveryDevicePairingFailedBinding activityDiscoveryDevicePairingFailedBinding3 = this.mBinding;
        if (activityDiscoveryDevicePairingFailedBinding3 == null) {
            j.y("mBinding");
            activityDiscoveryDevicePairingFailedBinding3 = null;
        }
        activityDiscoveryDevicePairingFailedBinding3.f26533a.setOnClickListener(new View.OnClickListener() { // from class: mx.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DiscoveryDevicePairingFailedActivity.gh(this.f83018a, view);
            }
        });
        ActivityDiscoveryDevicePairingFailedBinding activityDiscoveryDevicePairingFailedBinding4 = this.mBinding;
        if (activityDiscoveryDevicePairingFailedBinding4 == null) {
            j.y("mBinding");
        } else {
            activityDiscoveryDevicePairingFailedBinding2 = activityDiscoveryDevicePairingFailedBinding4;
        }
        activityDiscoveryDevicePairingFailedBinding2.f26534b.setOnClickListener(new View.OnClickListener() { // from class: mx.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DiscoveryDevicePairingFailedActivity.hh(this.f83019a, view);
            }
        });
    }

    private final void jh() {
        ix.a.h(this, b.l(this.mDeviceModel).getDeviceType(), this.mDeviceModel, "PairingFailedPage");
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        jh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_discovery_device_pairing_failed);
        j.g(contentView, "setContentView(this, R.l…ry_device_pairing_failed)");
        this.mBinding = (ActivityDiscoveryDevicePairingFailedBinding) contentView;
        initData();
        initView();
    }
}

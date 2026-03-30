package com.tplink.iot.kasadevices.kasaswitch.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentTransaction;
import com.tplink.iot.databinding.ActivityWifiSwitchDetailKasauiBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.BaseFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: WifiSwitchDetailActivityKasaUi.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0012\u0010\n\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014R\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/WifiSwitchDetailActivityKasaUi;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "initView", "initDataBinding", "initData", "", "getLayoutId", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Lcom/tplink/iot/databinding/ActivityWifiSwitchDetailKasauiBinding;", "a", "Lcom/tplink/iot/databinding/ActivityWifiSwitchDetailKasauiBinding;", "mBinding", "", "b", "Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "c", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "fragment", "<init>", "()V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WifiSwitchDetailActivityKasaUi extends BaseActivity {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityWifiSwitchDetailKasauiBinding mBinding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private BaseFragment fragment;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f43022d = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasaswitch.view.WifiSwitchDetailActivityKasaUi$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WifiSwitchDetailActivityKasaUi.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/WifiSwitchDetailActivityKasaUi$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMd5", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMd5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMd5, "deviceIdMd5");
            Intent intent = new Intent(context, (Class<?>) WifiSwitchDetailActivityKasaUi.class);
            intent.putExtra("device_id_md5", deviceIdMd5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final int getLayoutId() {
        return R.layout.activity_wifi_switch_detail_kasaui;
    }

    private final void initData() {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("device_id_md5") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mDeviceIdMD5 = stringExtra;
    }

    private final void initDataBinding() {
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, getLayoutId());
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, getLayoutId())");
        this.mBinding = (ActivityWifiSwitchDetailKasauiBinding) contentView;
    }

    private final void initView() {
        this.fragment = ds.a.f74850a.k(this.mDeviceIdMD5) ? SmartDimmerWifiSwitchFragment.INSTANCE.b(this.mDeviceIdMD5) : SmartWifiSwitchFragment.INSTANCE.b(this.mDeviceIdMD5);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        ActivityWifiSwitchDetailKasauiBinding activityWifiSwitchDetailKasauiBinding = this.mBinding;
        BaseFragment baseFragment = null;
        if (activityWifiSwitchDetailKasauiBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityWifiSwitchDetailKasauiBinding = null;
        }
        int id2 = activityWifiSwitchDetailKasauiBinding.f30653a.getId();
        BaseFragment baseFragment2 = this.fragment;
        if (baseFragment2 == null) {
            kotlin.jvm.internal.j.y("fragment");
        } else {
            baseFragment = baseFragment2;
        }
        fragmentTransactionBeginTransaction.replace(id2, baseFragment).commit();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initDataBinding();
        initView();
    }
}

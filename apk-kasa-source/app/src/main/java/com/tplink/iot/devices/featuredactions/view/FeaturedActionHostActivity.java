package com.tplink.iot.devices.featuredactions.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NavigationRes;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import com.tplink.iot.databinding.ActivityFeaturedActionHostBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.kasa_android.R;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.db.android.model.Device;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import uo.w;

/* JADX INFO: compiled from: FeaturedActionHostActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0004\u001a\u00020\u0003H\u0003J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/devices/featuredactions/view/FeaturedActionHostActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityFeaturedActionHostBinding;", "", "eh", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "getLayoutId", "initData", "initView", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "", "a", "Ljava/lang/String;", "mDeviceModel", "b", "mDeviceType", "<init>", "()V", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FeaturedActionHostActivity extends IoTMVVMBaseActivity<ActivityFeaturedActionHostBinding> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f39943c = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String mDeviceModel = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mDeviceType = "";

    /* JADX INFO: renamed from: com.tplink.iot.devices.featuredactions.view.FeaturedActionHostActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FeaturedActionHostActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ.\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0007R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/devices/featuredactions/view/FeaturedActionHostActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "deviceType", Device.DEVICE_MODEL, "Lpf0/j;", "a", "", "INVALID_GRAPH", "I", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String str, String str2, String str3) {
            j.h(context, "context");
            Intent intent = new Intent(context, (Class<?>) FeaturedActionHostActivity.class);
            intent.putExtra("device_id_md5", str);
            intent.putExtra("DeviceType", str2);
            intent.putExtra("DeviceModel", str3);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    @NavigationRes
    private final int eh() {
        EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(this.mDeviceType);
        j.g(enumDeviceTypeFromType, "fromType(mDeviceType)");
        if (enumDeviceTypeFromType == EnumDeviceType.TAPO_HUB) {
            return R.navigation.graph_hub_featured_action;
        }
        if (yc0.c.v(this.mDeviceModel)) {
            return R.navigation.graph_motion_sensor_featured_action;
        }
        if (yc0.c.p(this.mDeviceModel)) {
            return R.navigation.graph_contact_sensor_featured_action;
        }
        if (yc0.c.e(this.mDeviceModel)) {
            return R.navigation.graph_button_featured_action;
        }
        if (yc0.c.B(this.mDeviceModel)) {
            return R.navigation.graph_water_leak_sensor_featured_action;
        }
        if (yc0.c.A(this.mDeviceModel)) {
            return R.navigation.graph_temp_hmdt_sensor_featured_action;
        }
        return -1;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f39943c.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f39943c;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_featured_action_host;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("DeviceModel") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mDeviceModel = stringExtra;
        Intent intent2 = getIntent();
        String stringExtra2 = intent2 != null ? intent2.getStringExtra("DeviceType") : null;
        this.mDeviceType = stringExtra2 != null ? stringExtra2 : "";
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        NavController navController;
        setToolbarTitle(R.string.smart_scene_recommend);
        Bundle bundle = new Bundle();
        bundle.putString("device_id_md5", getMDeviceIdMD5());
        bundle.putString("DeviceModel", this.mDeviceModel);
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.featured_action_container);
        NavHostFragment navHostFragment = fragmentFindFragmentById instanceof NavHostFragment ? (NavHostFragment) fragmentFindFragmentById : null;
        if (eh() == -1 || navHostFragment == null || (navController = navHostFragment.getNavController()) == null) {
            return;
        }
        navController.setGraph(eh(), bundle);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        w.g(getMDeviceIdMD5());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        j.h(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        onBackPressed();
        return true;
    }
}

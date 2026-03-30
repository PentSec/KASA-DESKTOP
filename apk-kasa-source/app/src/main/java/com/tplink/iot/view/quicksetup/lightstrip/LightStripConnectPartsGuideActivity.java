package com.tplink.iot.view.quicksetup.lightstrip;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.databinding.ActivityLightStripConnectPartsGuideBinding;
import com.tplink.iot.view.quicksetup.softap.common.SoftApCommonGuideActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplinkra.db.android.model.Device;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: LightStripConnectPartsGuideActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0001\rB\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016R\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/tplink/iot/view/quicksetup/lightstrip/LightStripConnectPartsGuideActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initData", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/databinding/ActivityLightStripConnectPartsGuideBinding;", "a", "Lcom/tplink/iot/databinding/ActivityLightStripConnectPartsGuideBinding;", "mBinding", "", "b", "Ljava/lang/String;", "mDeviceModel", "<init>", "()V", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightStripConnectPartsGuideActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityLightStripConnectPartsGuideBinding mBinding;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f56413c = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mDeviceModel = "";

    /* JADX INFO: renamed from: com.tplink.iot.view.quicksetup.lightstrip.LightStripConnectPartsGuideActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LightStripConnectPartsGuideActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/view/quicksetup/lightstrip/LightStripConnectPartsGuideActivity$a;", "", "Landroid/content/Context;", "activity", "", Device.DEVICE_MODEL, "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Context activity, String str) {
            j.h(activity, "activity");
            Intent intent = new Intent(activity, (Class<?>) LightStripConnectPartsGuideActivity.class);
            intent.putExtra("device_model", str);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    public static final void eh(Context context, String str) {
        INSTANCE.a(context, str);
    }

    private final void initData() {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("device_model") : null;
        if (stringExtra == null) {
            stringExtra = "L900";
        }
        this.mDeviceModel = stringExtra;
    }

    private final void initView() {
        ActivityLightStripConnectPartsGuideBinding activityLightStripConnectPartsGuideBinding = this.mBinding;
        if (activityLightStripConnectPartsGuideBinding == null) {
            j.y("mBinding");
            activityLightStripConnectPartsGuideBinding = null;
        }
        activityLightStripConnectPartsGuideBinding.d(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            finish();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_bottom) {
            SoftApCommonGuideActivity.INSTANCE.a(this, this.mDeviceModel);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_light_strip_connect_parts_guide);
        j.g(contentView, "setContentView(this, R.l…trip_connect_parts_guide)");
        this.mBinding = (ActivityLightStripConnectPartsGuideBinding) contentView;
        initData();
        initView();
    }
}

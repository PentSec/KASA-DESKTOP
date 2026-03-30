package com.tplink.iot.devices.lightstrip.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.databinding.ActivityLightStripPlacementGuideBinding;
import com.tplink.iot.view.quicksetup.lightstrip.LightStripUserGuideActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplinkra.db.android.model.Device;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: LightStripPlacementGuideActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 \u001e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0012\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\"\u0010\r\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018¨\u0006\u001f"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/LightStripPlacementGuideActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "gh", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "Lcom/tplink/iot/databinding/ActivityLightStripPlacementGuideBinding;", "a", "Lcom/tplink/iot/databinding/ActivityLightStripPlacementGuideBinding;", "mBinding", "", "b", "Ljava/lang/String;", "mDeviceModel", "", "c", "Z", "mIsOnBoarding", "d", "mIsFromDiscovery", "<init>", "()V", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightStripPlacementGuideActivity extends BaseActivity {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityLightStripPlacementGuideBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mDeviceModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean mIsOnBoarding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean mIsFromDiscovery;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f40255e = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.devices.lightstrip.view.LightStripPlacementGuideActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LightStripPlacementGuideActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0007R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/LightStripPlacementGuideActivity$a;", "", "Landroid/content/Context;", "context", "", Device.DEVICE_MODEL, "", "isOnBoarding", "Lpf0/j;", "a", "isFromDiscovery", "b", "EXTRA_IS_FROM_DISCOVERY", "Ljava/lang/String;", "EXTRA_IS_ONBOARDING", "", "REQUEST_CODE_USER_GUIDE", "I", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceModel, boolean z11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceModel, "deviceModel");
            b(context, deviceModel, z11, false);
        }

        public final void b(Context context, String deviceModel, boolean z11, boolean z12) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceModel, "deviceModel");
            Intent intent = new Intent(context, (Class<?>) LightStripPlacementGuideActivity.class);
            intent.putExtra("device_model", deviceModel);
            intent.putExtra("ExtraIsOnboarding", z11);
            intent.putExtra("ExtraIsFromDiscovery", z12);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final void gh() {
        Intent intent = getIntent();
        this.mDeviceModel = intent != null ? intent.getStringExtra("device_model") : null;
        Intent intent2 = getIntent();
        this.mIsOnBoarding = intent2 != null ? intent2.getBooleanExtra("ExtraIsOnboarding", false) : false;
        Intent intent3 = getIntent();
        this.mIsFromDiscovery = intent3 != null ? intent3.getBooleanExtra("ExtraIsFromDiscovery", false) : false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hh(LightStripPlacementGuideActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ih(LightStripPlacementGuideActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.startActivityForResult(LightStripUserGuideActivity.eh(this$0, this$0.mIsOnBoarding), 20);
    }

    private final void initView() {
        String str = this.mDeviceModel;
        ActivityLightStripPlacementGuideBinding activityLightStripPlacementGuideBinding = null;
        if ((str == null || kotlin.text.t.C(str, "L930", false, 2, null)) ? false : true) {
            ActivityLightStripPlacementGuideBinding activityLightStripPlacementGuideBinding2 = this.mBinding;
            if (activityLightStripPlacementGuideBinding2 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityLightStripPlacementGuideBinding2 = null;
            }
            activityLightStripPlacementGuideBinding2.f28044d.setText(R.string.light_strip_placement_guide_note_not_l930_V2);
        } else {
            ActivityLightStripPlacementGuideBinding activityLightStripPlacementGuideBinding3 = this.mBinding;
            if (activityLightStripPlacementGuideBinding3 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityLightStripPlacementGuideBinding3 = null;
            }
            activityLightStripPlacementGuideBinding3.f28044d.setText(R.string.light_strip_placement_guide_note_l930);
        }
        ActivityLightStripPlacementGuideBinding activityLightStripPlacementGuideBinding4 = this.mBinding;
        if (activityLightStripPlacementGuideBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityLightStripPlacementGuideBinding4 = null;
        }
        activityLightStripPlacementGuideBinding4.f28042b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.lightstrip.view.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LightStripPlacementGuideActivity.hh(this.f40480a, view);
            }
        });
        if (this.mIsOnBoarding) {
            ActivityLightStripPlacementGuideBinding activityLightStripPlacementGuideBinding5 = this.mBinding;
            if (activityLightStripPlacementGuideBinding5 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityLightStripPlacementGuideBinding5 = null;
            }
            activityLightStripPlacementGuideBinding5.f28041a.setVisibility(0);
            ActivityLightStripPlacementGuideBinding activityLightStripPlacementGuideBinding6 = this.mBinding;
            if (activityLightStripPlacementGuideBinding6 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityLightStripPlacementGuideBinding = activityLightStripPlacementGuideBinding6;
            }
            activityLightStripPlacementGuideBinding.f28041a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.lightstrip.view.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LightStripPlacementGuideActivity.ih(this.f40481a, view);
                }
            });
        }
    }

    public static final void jh(Context context, String str, boolean z11, boolean z12) {
        INSTANCE.b(context, str, z11, z12);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i12 == -1 && i11 == 20) {
            finish();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_light_strip_placement_guide);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…ht_strip_placement_guide)");
        this.mBinding = (ActivityLightStripPlacementGuideBinding) contentView;
        gh();
        initView();
    }
}

package com.tplink.iot.devices.lightstrip.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.iot.databinding.ActivityLightStripSoftApResetHintBinding;
import com.tplink.iot.devicecommon.feature.LottieAnimationViewFeature;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.kasa_android.R;
import com.tplinkra.db.android.model.Device;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: LightStripSoftApResetHintActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0014J\b\u0010\f\u001a\u00020\u0003H\u0014R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/LightStripSoftApResetHintActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityLightStripSoftApResetHintBinding;", "Lpf0/j;", "eh", "gh", "hh", "fh", "", "getLayoutId", "initView", "onStart", "onStop", "", "a", "Ljava/lang/String;", "mDeviceModel", "<init>", "()V", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightStripSoftApResetHintActivity extends IoTMVVMBaseActivity<ActivityLightStripSoftApResetHintBinding> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String mDeviceModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f40271b = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.devices.lightstrip.view.LightStripSoftApResetHintActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LightStripSoftApResetHintActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/LightStripSoftApResetHintActivity$a;", "", "Landroid/content/Context;", "context", "", Device.DEVICE_MODEL, "Lpf0/j;", "a", "EXTRA_DEVICE_MODEL", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String str) {
            kotlin.jvm.internal.j.h(context, "context");
            Intent intent = new Intent(context, (Class<?>) LightStripSoftApResetHintActivity.class);
            intent.putExtra("DeviceModel", str);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final void eh() {
        Intent intent = getIntent();
        this.mDeviceModel = intent != null ? intent.getStringExtra("DeviceModel") : null;
    }

    private final void fh() {
        getMBinding().f28067d.setText(R.string.light_strip_obd_reset_hint_l920);
        ImageView setupViewsForMarqueeEffectStrip$lambda$0 = getMBinding().f28065b;
        setupViewsForMarqueeEffectStrip$lambda$0.setImageResource(0);
        kotlin.jvm.internal.j.g(setupViewsForMarqueeEffectStrip$lambda$0, "setupViewsForMarqueeEffectStrip$lambda$0");
        setupViewsForMarqueeEffectStrip$lambda$0.setVisibility(8);
        LottieAnimationViewFeature.Companion companion = LottieAnimationViewFeature.INSTANCE;
        LottieAnimationView lottieAnimationView = getMBinding().f28066c;
        kotlin.jvm.internal.j.g(lottieAnimationView, "mBinding.lottieAnimationView");
        companion.a(this, lottieAnimationView, R.raw.light_strip_marquee_reset);
    }

    private final void gh() {
        Drawable drawable = getMBinding().f28065b.getDrawable();
        if (drawable instanceof AnimationDrawable) {
            ((AnimationDrawable) drawable).start();
        }
    }

    private final void hh() {
        Drawable drawable = getMBinding().f28065b.getDrawable();
        if (drawable instanceof AnimationDrawable) {
            ((AnimationDrawable) drawable).stop();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f40271b.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f40271b;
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
        return R.layout.activity_light_strip_soft_ap_reset_hint;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        eh();
        if (jr.b.j(this.mDeviceModel)) {
            fh();
        }
        gh();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        gh();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        hh();
        super.onStop();
    }
}

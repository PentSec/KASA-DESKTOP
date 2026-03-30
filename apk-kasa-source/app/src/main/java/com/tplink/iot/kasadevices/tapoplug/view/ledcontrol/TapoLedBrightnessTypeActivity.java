package com.tplink.iot.kasadevices.tapoplug.view.ledcontrol;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.databinding.ActivityLedBrightnessTypeBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TapoLedBrightnessTypeActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001d2\u00020\u00012\u00020\u0002:\u0001\u0014B\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016J\"\u0010\u0011\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0016R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/ledcontrol/TapoLedBrightnessTypeActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lcom/tplink/libtpcontrols/materialnormalcompat/radio/TPRadioButton$a;", "Lpf0/j;", "initView", "m", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "Landroid/widget/CompoundButton;", "button", "isChecked", "fromUser", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "onBackPressed", "", "a", "Ljava/lang/String;", "mBriType", "Lcom/tplink/iot/databinding/ActivityLedBrightnessTypeBinding;", "b", "Lcom/tplink/iot/databinding/ActivityLedBrightnessTypeBinding;", "mBinding", "<init>", "()V", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TapoLedBrightnessTypeActivity extends BaseActivity implements TPRadioButton.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ActivityLedBrightnessTypeBinding mBinding;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f45021c = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String mBriType = "overall";

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.tapoplug.view.ledcontrol.TapoLedBrightnessTypeActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TapoLedBrightnessTypeActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/ledcontrol/TapoLedBrightnessTypeActivity$a;", "", "Landroid/content/Context;", "context", "", "briType", "Landroid/content/Intent;", "a", "BRIGHTNESS_TYPE", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final Intent a(Context context, String briType) {
            j.h(context, "context");
            j.h(briType, "briType");
            Intent intent = new Intent(context, (Class<?>) TapoLedBrightnessTypeActivity.class);
            intent.putExtra("BRIGHTNESS_TYPE", briType);
            return intent;
        }

        private Companion() {
        }
    }

    private final void initView() {
        setToolbarTitle(R.string.brightness_settings);
        ActivityLedBrightnessTypeBinding activityLedBrightnessTypeBinding = null;
        if (j.c(this.mBriType, "scheduled")) {
            ActivityLedBrightnessTypeBinding activityLedBrightnessTypeBinding2 = this.mBinding;
            if (activityLedBrightnessTypeBinding2 == null) {
                j.y("mBinding");
                activityLedBrightnessTypeBinding2 = null;
            }
            activityLedBrightnessTypeBinding2.f27978c.check(R.id.rb_scheduled_brightness);
        } else {
            ActivityLedBrightnessTypeBinding activityLedBrightnessTypeBinding3 = this.mBinding;
            if (activityLedBrightnessTypeBinding3 == null) {
                j.y("mBinding");
                activityLedBrightnessTypeBinding3 = null;
            }
            activityLedBrightnessTypeBinding3.f27978c.check(R.id.rb_constant_brightness);
        }
        ActivityLedBrightnessTypeBinding activityLedBrightnessTypeBinding4 = this.mBinding;
        if (activityLedBrightnessTypeBinding4 == null) {
            j.y("mBinding");
            activityLedBrightnessTypeBinding4 = null;
        }
        activityLedBrightnessTypeBinding4.f27976a.setOnCheckedChangeListener(this);
        ActivityLedBrightnessTypeBinding activityLedBrightnessTypeBinding5 = this.mBinding;
        if (activityLedBrightnessTypeBinding5 == null) {
            j.y("mBinding");
        } else {
            activityLedBrightnessTypeBinding = activityLedBrightnessTypeBinding5;
        }
        activityLedBrightnessTypeBinding.f27977b.setOnCheckedChangeListener(this);
    }

    private final void m() {
        Intent intent = new Intent();
        intent.putExtra("BRIGHTNESS_TYPE", this.mBriType);
        setResult(-1, intent);
        finish();
    }

    @Override // com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton.a
    public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
        if (z11) {
            Integer numValueOf = compoundButton != null ? Integer.valueOf(compoundButton.getId()) : null;
            if (numValueOf != null && numValueOf.intValue() == R.id.rb_constant_brightness) {
                this.mBriType = "overall";
            } else if (numValueOf != null && numValueOf.intValue() == R.id.rb_scheduled_brightness) {
                this.mBriType = "scheduled";
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("BRIGHTNESS_TYPE");
        if (stringExtra == null) {
            stringExtra = "overall";
        }
        this.mBriType = stringExtra;
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_led_brightness_type);
        j.g(contentView, "setContentView(this, R.l…vity_led_brightness_type)");
        this.mBinding = (ActivityLedBrightnessTypeBinding) contentView;
        initView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        j.h(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        m();
        return true;
    }
}

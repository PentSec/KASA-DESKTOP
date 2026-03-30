package com.tplink.iot.devices.sensor.view;

import android.os.Bundle;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.databinding.ActivitySensorEffectiveRangeBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SensorEffectiveRangeTestActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/devices/sensor/view/SensorEffectiveRangeTestActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "Lcom/tplink/iot/databinding/ActivitySensorEffectiveRangeBinding;", "a", "Lcom/tplink/iot/databinding/ActivitySensorEffectiveRangeBinding;", "fh", "()Lcom/tplink/iot/databinding/ActivitySensorEffectiveRangeBinding;", "hh", "(Lcom/tplink/iot/databinding/ActivitySensorEffectiveRangeBinding;)V", "mBinding", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SensorEffectiveRangeTestActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public ActivitySensorEffectiveRangeBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f40895b = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gh(SensorEffectiveRangeTestActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    public final ActivitySensorEffectiveRangeBinding fh() {
        ActivitySensorEffectiveRangeBinding activitySensorEffectiveRangeBinding = this.mBinding;
        if (activitySensorEffectiveRangeBinding != null) {
            return activitySensorEffectiveRangeBinding;
        }
        kotlin.jvm.internal.j.y("mBinding");
        return null;
    }

    public final void hh(ActivitySensorEffectiveRangeBinding activitySensorEffectiveRangeBinding) {
        kotlin.jvm.internal.j.h(activitySensorEffectiveRangeBinding, "<set-?>");
        this.mBinding = activitySensorEffectiveRangeBinding;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_sensor_effective_range);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…y_sensor_effective_range)");
        hh((ActivitySensorEffectiveRangeBinding) contentView);
        fh().f29674a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.sensor.view.t0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SensorEffectiveRangeTestActivity.gh(this.f41026a, view);
            }
        });
        setToolbarTitle(R.string.effective_range_test);
        if (com.tplink.libbaseui.base.core.m.i()) {
            fh().f29676c.setGravity(17);
            fh().f29675b.setImageResource(R.drawable.t300_effective_range_test_kasaui);
        }
    }
}

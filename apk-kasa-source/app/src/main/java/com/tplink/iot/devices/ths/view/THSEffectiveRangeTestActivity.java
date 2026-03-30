package com.tplink.iot.devices.ths.view;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.databinding.ActivityThsEffectiveRangeTestBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: THSEffectiveRangeTestActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/devices/ths/view/THSEffectiveRangeTestActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "Lcom/tplink/iot/databinding/ActivityThsEffectiveRangeTestBinding;", "a", "Lcom/tplink/iot/databinding/ActivityThsEffectiveRangeTestBinding;", "fh", "()Lcom/tplink/iot/databinding/ActivityThsEffectiveRangeTestBinding;", "hh", "(Lcom/tplink/iot/databinding/ActivityThsEffectiveRangeTestBinding;)V", "mBinding", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class THSEffectiveRangeTestActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public ActivityThsEffectiveRangeTestBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f41340b = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gh(THSEffectiveRangeTestActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    public final ActivityThsEffectiveRangeTestBinding fh() {
        ActivityThsEffectiveRangeTestBinding activityThsEffectiveRangeTestBinding = this.mBinding;
        if (activityThsEffectiveRangeTestBinding != null) {
            return activityThsEffectiveRangeTestBinding;
        }
        kotlin.jvm.internal.j.y("mBinding");
        return null;
    }

    public final void hh(ActivityThsEffectiveRangeTestBinding activityThsEffectiveRangeTestBinding) {
        kotlin.jvm.internal.j.h(activityThsEffectiveRangeTestBinding, "<set-?>");
        this.mBinding = activityThsEffectiveRangeTestBinding;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_ths_effective_range_test);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…ths_effective_range_test)");
        hh((ActivityThsEffectiveRangeTestBinding) contentView);
        fh().setLifecycleOwner(this);
        fh().f30202a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.ths.view.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                THSEffectiveRangeTestActivity.gh(this.f41553a, view);
            }
        });
        if (com.tplink.libbaseui.base.core.m.i()) {
            ActivityThsEffectiveRangeTestBinding activityThsEffectiveRangeTestBindingFh = fh();
            activityThsEffectiveRangeTestBindingFh.f30203b.setImageResource(R.drawable.ic_t310_tips_1);
            activityThsEffectiveRangeTestBindingFh.f30204c.setImageResource(R.drawable.ic_t310_tips_2);
            activityThsEffectiveRangeTestBindingFh.f30208g.setGravity(17);
            activityThsEffectiveRangeTestBindingFh.f30205d.setGravity(17);
            activityThsEffectiveRangeTestBindingFh.f30206e.setGravity(17);
            TextView textView = activityThsEffectiveRangeTestBindingFh.f30208g;
            String string = getString(R.string.ths_effective_range_test_note);
            kotlin.jvm.internal.j.g(string, "getString(R.string.ths_effective_range_test_note)");
            textView.setText(kotlin.text.t.y(string, "Kasa", "Tapo", false, 4, null));
            activityThsEffectiveRangeTestBindingFh.f30206e.setText(getString(R.string.ths_effective_range_test_option_2));
        }
    }
}

package com.tplink.iot.devices.ths.view;

import android.os.Bundle;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.databinding.ActivityThsTipsForUseBinding;
import com.tplink.iot.devicecommon.feature.PAGViewFeature;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.libpag.PAGView;

/* JADX INFO: compiled from: THSTipsForUseActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/devices/ths/view/THSTipsForUseActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "Lcom/tplink/iot/databinding/ActivityThsTipsForUseBinding;", "a", "Lcom/tplink/iot/databinding/ActivityThsTipsForUseBinding;", "fh", "()Lcom/tplink/iot/databinding/ActivityThsTipsForUseBinding;", "hh", "(Lcom/tplink/iot/databinding/ActivityThsTipsForUseBinding;)V", "mBinding", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class THSTipsForUseActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public ActivityThsTipsForUseBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f41363b = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gh(THSTipsForUseActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    public final ActivityThsTipsForUseBinding fh() {
        ActivityThsTipsForUseBinding activityThsTipsForUseBinding = this.mBinding;
        if (activityThsTipsForUseBinding != null) {
            return activityThsTipsForUseBinding;
        }
        kotlin.jvm.internal.j.y("mBinding");
        return null;
    }

    public final void hh(ActivityThsTipsForUseBinding activityThsTipsForUseBinding) {
        kotlin.jvm.internal.j.h(activityThsTipsForUseBinding, "<set-?>");
        this.mBinding = activityThsTipsForUseBinding;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_ths_tips_for_use);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…ctivity_ths_tips_for_use)");
        hh((ActivityThsTipsForUseBinding) contentView);
        fh().setLifecycleOwner(this);
        if (com.tplink.libbaseui.base.core.m.i()) {
            ActivityThsTipsForUseBinding activityThsTipsForUseBindingFh = fh();
            activityThsTipsForUseBindingFh.f30266b.setImageResource(R.drawable.t315_tips);
            activityThsTipsForUseBindingFh.f30269e.setGravity(17);
            activityThsTipsForUseBindingFh.f30270f.setGravity(17);
            activityThsTipsForUseBindingFh.f30271g.setGravity(17);
        }
        fh().f30265a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.ths.view.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                THSTipsForUseActivity.gh(this.f41530a, view);
            }
        });
        PAGViewFeature.Companion companion = PAGViewFeature.INSTANCE;
        PAGView pAGView = fh().f30268d;
        kotlin.jvm.internal.j.g(pAGView, "mBinding.pagSingleClick");
        PAGViewFeature.Companion.c(companion, this, pAGView, "subg/t315_single_click.pag", null, 8, null);
        PAGView pAGView2 = fh().f30267c;
        kotlin.jvm.internal.j.g(pAGView2, "mBinding.pagDoubleClick");
        PAGViewFeature.Companion.c(companion, this, pAGView2, "subg/t315_double_click.pag", null, 8, null);
    }
}

package com.tplink.iot.devices.ths.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.databinding.ActivityThsPlacementGuideBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplinkra.db.android.model.Device;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: THSPlacementGuideActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/devices/ths/view/THSPlacementGuideActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "Lcom/tplink/iot/databinding/ActivityThsPlacementGuideBinding;", "a", "Lcom/tplink/iot/databinding/ActivityThsPlacementGuideBinding;", "fh", "()Lcom/tplink/iot/databinding/ActivityThsPlacementGuideBinding;", "hh", "(Lcom/tplink/iot/databinding/ActivityThsPlacementGuideBinding;)V", "mBinding", "", "b", "Ljava/lang/String;", "mDeviceModel", "<init>", "()V", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class THSPlacementGuideActivity extends BaseActivity {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public ActivityThsPlacementGuideBinding mBinding;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f41352c = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mDeviceModel = "T310";

    /* JADX INFO: renamed from: com.tplink.iot.devices.ths.view.THSPlacementGuideActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: THSPlacementGuideActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/devices/ths/view/THSPlacementGuideActivity$a;", "", "Landroid/content/Context;", "context", "", Device.DEVICE_MODEL, "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String str) {
            kotlin.jvm.internal.j.h(context, "context");
            Intent intent = new Intent(context, (Class<?>) THSPlacementGuideActivity.class);
            intent.putExtra("device_model", str);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gh(THSPlacementGuideActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    public final ActivityThsPlacementGuideBinding fh() {
        ActivityThsPlacementGuideBinding activityThsPlacementGuideBinding = this.mBinding;
        if (activityThsPlacementGuideBinding != null) {
            return activityThsPlacementGuideBinding;
        }
        kotlin.jvm.internal.j.y("mBinding");
        return null;
    }

    public final void hh(ActivityThsPlacementGuideBinding activityThsPlacementGuideBinding) {
        kotlin.jvm.internal.j.h(activityThsPlacementGuideBinding, "<set-?>");
        this.mBinding = activityThsPlacementGuideBinding;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("device_model");
        if (stringExtra == null) {
            stringExtra = "T310";
        }
        this.mDeviceModel = stringExtra;
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_ths_placement_guide);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…vity_ths_placement_guide)");
        hh((ActivityThsPlacementGuideBinding) contentView);
        fh().setLifecycleOwner(this);
        fh().f30226a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.ths.view.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                THSPlacementGuideActivity.gh(this.f41518a, view);
            }
        });
        if (com.tplink.libbaseui.base.core.m.i()) {
            ActivityThsPlacementGuideBinding activityThsPlacementGuideBindingFh = fh();
            activityThsPlacementGuideBindingFh.f30238r.setGravity(17);
            activityThsPlacementGuideBindingFh.f30239s.setGravity(17);
            activityThsPlacementGuideBindingFh.f30241w.setGravity(17);
            activityThsPlacementGuideBindingFh.f30240v.setGravity(17);
            activityThsPlacementGuideBindingFh.f30242x.setGravity(17);
            activityThsPlacementGuideBindingFh.f30243y.setGravity(17);
            activityThsPlacementGuideBindingFh.f30244z.setGravity(17);
            activityThsPlacementGuideBindingFh.A.setGravity(17);
            activityThsPlacementGuideBindingFh.B.setGravity(17);
            activityThsPlacementGuideBindingFh.H.setGravity(17);
            TextView textView = activityThsPlacementGuideBindingFh.f30238r;
            String string = getString(R.string.ths_placement_guide_before_note);
            kotlin.jvm.internal.j.g(string, "getString(R.string.ths_p…cement_guide_before_note)");
            textView.setText(kotlin.text.t.y(string, "Kasa", "Tapo", false, 4, null));
        }
        if (kotlin.text.t.C(this.mDeviceModel, "T310", false, 2, null)) {
            fh().f30239s.setText(getString(R.string.install_guide_option_num, 1));
            fh().f30241w.setText(getString(R.string.install_guide_option_num, 2));
            if (com.tplink.libbaseui.base.core.m.i()) {
                ActivityThsPlacementGuideBinding activityThsPlacementGuideBindingFh2 = fh();
                activityThsPlacementGuideBindingFh2.f30234k.setVisibility(8);
                activityThsPlacementGuideBindingFh2.f30227b.setImageResource(R.drawable.ic_t310_tips_1);
                activityThsPlacementGuideBindingFh2.f30228c.setImageResource(R.drawable.ic_t310_tips_2);
                activityThsPlacementGuideBindingFh2.f30229d.setImageResource(R.drawable.ic_t310_option1);
                activityThsPlacementGuideBindingFh2.f30230e.setImageResource(R.drawable.ic_t310_option2_1);
                activityThsPlacementGuideBindingFh2.f30231f.setImageResource(R.drawable.ic_t310_option2_2);
                activityThsPlacementGuideBindingFh2.f30232g.setImageResource(R.drawable.ic_t310_option3_1);
                activityThsPlacementGuideBindingFh2.f30233i.setImageResource(R.drawable.ic_t310_option3_2);
                return;
            }
            return;
        }
        ActivityThsPlacementGuideBinding activityThsPlacementGuideBindingFh3 = fh();
        TextView textView2 = activityThsPlacementGuideBindingFh3.f30238r;
        String string2 = getString(R.string.t315_placement_guide_before_start);
        kotlin.jvm.internal.j.g(string2, "getString(R.string.t315_…ement_guide_before_start)");
        textView2.setText(kotlin.text.t.y(string2, "Kasa", "Tapo", false, 4, null));
        activityThsPlacementGuideBindingFh3.f30227b.setImageResource(com.tplink.libbaseui.base.core.m.i() ? R.drawable.t315_tips : R.mipmap.t315_placement_guide_before_start);
        activityThsPlacementGuideBindingFh3.f30239s.setVisibility(8);
        activityThsPlacementGuideBindingFh3.f30241w.setVisibility(8);
        activityThsPlacementGuideBindingFh3.f30240v.setVisibility(8);
        activityThsPlacementGuideBindingFh3.f30242x.setVisibility(8);
        activityThsPlacementGuideBindingFh3.f30228c.setVisibility(8);
        activityThsPlacementGuideBindingFh3.f30235o.setTitle("");
        activityThsPlacementGuideBindingFh3.f30243y.setText(R.string.t315_placement_guide_option_1);
        activityThsPlacementGuideBindingFh3.f30229d.setImageResource(com.tplink.libbaseui.base.core.m.i() ? R.drawable.ic_t315_option_1 : R.mipmap.t315_option_1);
        activityThsPlacementGuideBindingFh3.f30236p.setTitle("");
        activityThsPlacementGuideBindingFh3.f30244z.setText(R.string.t315_placement_guide_option_2);
        activityThsPlacementGuideBindingFh3.f30230e.setImageResource(com.tplink.libbaseui.base.core.m.i() ? R.drawable.ic_t315_option_2 : R.mipmap.t315_option_2);
        activityThsPlacementGuideBindingFh3.A.setVisibility(8);
        activityThsPlacementGuideBindingFh3.f30231f.setVisibility(8);
        activityThsPlacementGuideBindingFh3.f30237q.setTitle("");
        activityThsPlacementGuideBindingFh3.f30232g.setVisibility(8);
        activityThsPlacementGuideBindingFh3.H.setText(R.string.t315_placement_guide_option_3_b);
        activityThsPlacementGuideBindingFh3.f30233i.setImageResource(com.tplink.libbaseui.base.core.m.i() ? R.drawable.ic_t315_option_3 : R.mipmap.t315_option_3);
    }
}

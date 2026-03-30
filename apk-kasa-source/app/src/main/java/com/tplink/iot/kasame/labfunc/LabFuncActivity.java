package com.tplink.iot.kasame.labfunc;

import android.os.Bundle;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityLabFuncBinding;
import com.tplink.iot.kasame.geofencing.GeofencingSettingViewModel;
import com.tplink.iot.kasame.geofencing.dialog.GeofencingEnableIntroduceActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.b;
import pf0.f;
import pf0.j;
import w10.c;
import yf0.l;

/* JADX INFO: compiled from: LabFuncActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\f\u001a\u00020\u0003H\u0014R\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/kasame/labfunc/LabFuncActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "hh", "jh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "v", "onClick", "onResume", "Lcom/tplink/iot/databinding/ActivityLabFuncBinding;", "a", "Lcom/tplink/iot/databinding/ActivityLabFuncBinding;", "mBinding", "Lcom/tplink/iot/kasame/geofencing/GeofencingSettingViewModel;", "b", "Lpf0/f;", "gh", "()Lcom/tplink/iot/kasame/geofencing/GeofencingSettingViewModel;", "mGeofencingSettingViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LabFuncActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityLabFuncBinding mBinding;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f46119c = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f mGeofencingSettingViewModel = b.b(new yf0.a<GeofencingSettingViewModel>() { // from class: com.tplink.iot.kasame.labfunc.LabFuncActivity$mGeofencingSettingViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final GeofencingSettingViewModel invoke() {
            return (GeofencingSettingViewModel) new ViewModelProvider(this.this$0).get(GeofencingSettingViewModel.class);
        }
    });

    private final GeofencingSettingViewModel gh() {
        return (GeofencingSettingViewModel) this.mGeofencingSettingViewModel.getValue();
    }

    private final void hh() {
        LiveData<Boolean> liveDataJ = gh().J();
        final l<Boolean, j> lVar = new l<Boolean, j>() { // from class: com.tplink.iot.kasame.labfunc.LabFuncActivity$subscribeViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ j invoke(Boolean bool) {
                invoke2(bool);
                return j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                ActivityLabFuncBinding activityLabFuncBinding = this.this$0.mBinding;
                if (activityLabFuncBinding == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    activityLabFuncBinding = null;
                }
                activityLabFuncBinding.f27958d.setText(kotlin.jvm.internal.j.c(bool, Boolean.TRUE) ? this.this$0.getString(R.string.device_on) : this.this$0.getString(R.string.device_off));
            }
        };
        liveDataJ.observe(this, new Observer() { // from class: com.tplink.iot.kasame.labfunc.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LabFuncActivity.ih(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ih(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void jh() {
        ActivityLabFuncBinding activityLabFuncBinding = this.mBinding;
        if (activityLabFuncBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityLabFuncBinding = null;
        }
        View view = activityLabFuncBinding.f27959e;
        kotlin.jvm.internal.j.g(view, "mBinding.viewRedPoint");
        view.setVisibility(c.Q() ^ true ? 0 : 8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ActivityLabFuncBinding activityLabFuncBinding = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_geofencing) {
            ActivityLabFuncBinding activityLabFuncBinding2 = this.mBinding;
            if (activityLabFuncBinding2 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityLabFuncBinding = activityLabFuncBinding2;
            }
            View view2 = activityLabFuncBinding.f27959e;
            kotlin.jvm.internal.j.g(view2, "mBinding.viewRedPoint");
            view2.setVisibility(8);
            c.H0();
            if (com.tplink.iot.view.smart.actionsetup.conditionterminal.f.j(this)) {
                gotoActivity(GeofencingEnableIntroduceActivity.class);
            } else {
                com.tplink.iot.view.smart.actionsetup.conditionterminal.f.k(this);
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_lab_func);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.layout.activity_lab_func)");
        this.mBinding = (ActivityLabFuncBinding) contentView;
        setToolbarTitle(R.string.drawer_lab_func);
        ActivityLabFuncBinding activityLabFuncBinding = this.mBinding;
        if (activityLabFuncBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityLabFuncBinding = null;
        }
        activityLabFuncBinding.f27955a.setOnClickListener(this);
        hh();
        gh().I();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        jh();
    }
}

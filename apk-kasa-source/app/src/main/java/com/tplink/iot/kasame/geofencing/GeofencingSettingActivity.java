package com.tplink.iot.kasame.geofencing;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartTerminalTrigger;
import com.tplink.iot.databinding.ActivityGeofencingSettingBinding;
import com.tplink.iot.kasame.geofencing.GeofencingFuncDescriptionDialog;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeofencingSettingActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b+\u0010,J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\"\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/tplink/iot/kasame/geofencing/GeofencingSettingActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "Lpf0/j;", "mh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "v", "onClick", "Landroid/widget/CompoundButton;", "buttonView", "", "isChecked", "onCheckedChanged", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "Lcom/tplink/iot/databinding/ActivityGeofencingSettingBinding;", "a", "Lcom/tplink/iot/databinding/ActivityGeofencingSettingBinding;", "mBinding", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "b", "Ljava/util/List;", "geofencingSmartInfo", "Lcom/tplink/iot/kasame/geofencing/GeofencingSettingViewModel;", "c", "Lpf0/f;", "kh", "()Lcom/tplink/iot/kasame/geofencing/GeofencingSettingViewModel;", "mGeofencingSettingViewModel", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "d", "lh", "()Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "mSmartActionViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GeofencingSettingActivity extends BaseActivity implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityGeofencingSettingBinding mBinding;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f46014e = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<? extends SmartInfo> geofencingSmartInfo = kotlin.collections.r.i();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mGeofencingSettingViewModel = kotlin.b.b(new yf0.a<GeofencingSettingViewModel>() { // from class: com.tplink.iot.kasame.geofencing.GeofencingSettingActivity$mGeofencingSettingViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final GeofencingSettingViewModel invoke() {
            return (GeofencingSettingViewModel) new ViewModelProvider(this.this$0).get(GeofencingSettingViewModel.class);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSmartActionViewModel = kotlin.b.b(new yf0.a<SmartActionViewModel>() { // from class: com.tplink.iot.kasame.geofencing.GeofencingSettingActivity$mSmartActionViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SmartActionViewModel invoke() {
            return (SmartActionViewModel) new ViewModelProvider(this.this$0).get(SmartActionViewModel.class);
        }
    });

    private final GeofencingSettingViewModel kh() {
        return (GeofencingSettingViewModel) this.mGeofencingSettingViewModel.getValue();
    }

    private final SmartActionViewModel lh() {
        return (SmartActionViewModel) this.mSmartActionViewModel.getValue();
    }

    private final void mh() {
        LiveData<Boolean> liveDataJ = kh().J();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasame.geofencing.GeofencingSettingActivity$subscribeViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                boolean z11 = com.tplink.iot.view.smart.actionsetup.conditionterminal.f.b(this.this$0) && kotlin.jvm.internal.j.c(bool, Boolean.TRUE);
                ActivityGeofencingSettingBinding activityGeofencingSettingBinding = this.this$0.mBinding;
                ActivityGeofencingSettingBinding activityGeofencingSettingBinding2 = null;
                if (activityGeofencingSettingBinding == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    activityGeofencingSettingBinding = null;
                }
                activityGeofencingSettingBinding.f26957a.setOnCheckedChangeListener(null);
                ActivityGeofencingSettingBinding activityGeofencingSettingBinding3 = this.this$0.mBinding;
                if (activityGeofencingSettingBinding3 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    activityGeofencingSettingBinding3 = null;
                }
                activityGeofencingSettingBinding3.f26957a.setChecked(z11);
                ActivityGeofencingSettingBinding activityGeofencingSettingBinding4 = this.this$0.mBinding;
                if (activityGeofencingSettingBinding4 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                } else {
                    activityGeofencingSettingBinding2 = activityGeofencingSettingBinding4;
                }
                activityGeofencingSettingBinding2.f26957a.setOnCheckedChangeListener(this.this$0);
            }
        };
        liveDataJ.observe(this, new Observer() { // from class: com.tplink.iot.kasame.geofencing.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GeofencingSettingActivity.nh(lVar, obj);
            }
        });
        LiveData<Boolean> liveDataH = kh().H();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasame.geofencing.GeofencingSettingActivity$subscribeViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                if (bool == null) {
                    f0.w(this.this$0);
                    return;
                }
                f0.j();
                if (bool.booleanValue()) {
                    return;
                }
                f0.A(this.this$0, R.string.account_login_common_failed_tip);
            }
        };
        liveDataH.observe(this, new Observer() { // from class: com.tplink.iot.kasame.geofencing.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GeofencingSettingActivity.oh(lVar2, obj);
            }
        });
        LiveData<Boolean> liveDataG = kh().G();
        final yf0.l<Boolean, pf0.j> lVar3 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasame.geofencing.GeofencingSettingActivity$subscribeViewModel$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                if (bool == null) {
                    f0.w(this.this$0);
                    return;
                }
                f0.j();
                if (bool.booleanValue()) {
                    return;
                }
                f0.A(this.this$0, R.string.account_login_common_failed_tip);
            }
        };
        liveDataG.observe(this, new Observer() { // from class: com.tplink.iot.kasame.geofencing.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GeofencingSettingActivity.ph(lVar3, obj);
            }
        });
        MutableLiveData<List<SmartInfo>> mutableLiveDataA0 = lh().a0();
        final yf0.l<List<SmartInfo>, pf0.j> lVar4 = new yf0.l<List<SmartInfo>, pf0.j>() { // from class: com.tplink.iot.kasame.geofencing.GeofencingSettingActivity$subscribeViewModel$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<SmartInfo> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<SmartInfo> it) {
                GeofencingSettingActivity geofencingSettingActivity = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                geofencingSettingActivity.geofencingSmartInfo = it;
            }
        };
        mutableLiveDataA0.observe(this, new Observer() { // from class: com.tplink.iot.kasame.geofencing.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GeofencingSettingActivity.qh(lVar4, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 18 && i12 == -1) {
            f0.w(this);
            kh().C();
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
        ActivityGeofencingSettingBinding activityGeofencingSettingBinding = this.mBinding;
        ActivityGeofencingSettingBinding activityGeofencingSettingBinding2 = null;
        if (activityGeofencingSettingBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityGeofencingSettingBinding = null;
        }
        activityGeofencingSettingBinding.f26957a.setOnCheckedChangeListener(null);
        ActivityGeofencingSettingBinding activityGeofencingSettingBinding3 = this.mBinding;
        if (activityGeofencingSettingBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityGeofencingSettingBinding3 = null;
        }
        activityGeofencingSettingBinding3.f26957a.setChecked(!z11);
        ActivityGeofencingSettingBinding activityGeofencingSettingBinding4 = this.mBinding;
        if (activityGeofencingSettingBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityGeofencingSettingBinding2 = activityGeofencingSettingBinding4;
        }
        activityGeofencingSettingBinding2.f26957a.setOnCheckedChangeListener(this);
        if (z11) {
            if (com.tplink.iot.view.smart.actionsetup.conditionterminal.f.b(this)) {
                kh().C();
                return;
            } else {
                GeofencingLocationAllowActivity.INSTANCE.a(this);
                return;
            }
        }
        for (SmartInfo smartInfo : this.geofencingSmartInfo) {
            if (smartInfo.isEnabled() && smartInfo.getTriggerSetting() != null && smartInfo.getTriggerSetting().getTerminals() != null) {
                for (SmartTerminalTrigger smartTerminalTrigger : smartInfo.getTriggerSetting().getTerminals()) {
                    if (smartTerminalTrigger.getPlaceCondition().getTerminalIds() != null && smartTerminalTrigger.getPlaceCondition().getTerminalIds().contains(com.tplink.libbaseui.base.core.h.f64140b)) {
                        gotoActivity(GeofencingDisableSmartActionListActivity.class);
                        return;
                    }
                }
            }
        }
        kh().z();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_geofencing_bottom_tips) {
            GeofencingFuncDescriptionDialog.Companion companion = GeofencingFuncDescriptionDialog.INSTANCE;
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
            companion.a(supportFragmentManager);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_geofencing_setting);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…ivity_geofencing_setting)");
        this.mBinding = (ActivityGeofencingSettingBinding) contentView;
        setToolbarTitle(R.string.func_geofencing);
        ActivityGeofencingSettingBinding activityGeofencingSettingBinding = this.mBinding;
        ActivityGeofencingSettingBinding activityGeofencingSettingBinding2 = null;
        if (activityGeofencingSettingBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityGeofencingSettingBinding = null;
        }
        activityGeofencingSettingBinding.f26957a.setOnCheckedChangeListener(this);
        ActivityGeofencingSettingBinding activityGeofencingSettingBinding3 = this.mBinding;
        if (activityGeofencingSettingBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityGeofencingSettingBinding3 = null;
        }
        activityGeofencingSettingBinding3.f26959c.setOnClickListener(this);
        ActivityGeofencingSettingBinding activityGeofencingSettingBinding4 = this.mBinding;
        if (activityGeofencingSettingBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityGeofencingSettingBinding2 = activityGeofencingSettingBinding4;
        }
        activityGeofencingSettingBinding2.f26958b.setOnClickListener(this);
        mh();
    }
}

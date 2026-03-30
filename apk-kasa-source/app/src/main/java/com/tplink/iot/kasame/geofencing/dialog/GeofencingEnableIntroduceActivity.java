package com.tplink.iot.kasame.geofencing.dialog;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartTerminalTrigger;
import com.tplink.iot.databinding.ActivityGeofencingFuncIntroduceBinding;
import com.tplink.iot.kasame.geofencing.GeofencingDisableSmartActionListActivity;
import com.tplink.iot.kasame.geofencing.GeofencingEnableSmartActionListActivity;
import com.tplink.iot.kasame.geofencing.GeofencingLocationAllowActivity;
import com.tplink.iot.kasame.geofencing.GeofencingSettingViewModel;
import com.tplink.iot.kasame.geofencing.dialog.GeofencingLearnMoreDialog;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpcommonstream.stream.control.notification.StreamFinish;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;

/* JADX INFO: compiled from: GeofencingEnableIntroduceActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 <2\u00020\u00012\u00020\u0002:\u0001\u001eB\u0007¢\u0006\u0004\b:\u0010;J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\"\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014J\b\u0010\u001c\u001a\u00020\u0003H\u0016R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001c\u0010'\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001b\u00102\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010*\u001a\u0004\b0\u00101R\u0016\u00105\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u0006="}, d2 = {"Lcom/tplink/iot/kasame/geofencing/dialog/GeofencingEnableIntroduceActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initView", "xh", "", "on", "wh", "th", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "v", "onClick", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", StreamFinish.StreamFinishReason.FINISH, "Lcom/tplink/iot/databinding/ActivityGeofencingFuncIntroduceBinding;", "a", "Lcom/tplink/iot/databinding/ActivityGeofencingFuncIntroduceBinding;", "mBinding", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "b", "Ljava/util/List;", "geofencingSmartInfo", "c", "smartAutomationList", "Lcom/tplink/iot/kasame/geofencing/GeofencingSettingViewModel;", "d", "Lpf0/f;", "uh", "()Lcom/tplink/iot/kasame/geofencing/GeofencingSettingViewModel;", "mGeofencingSettingViewModel", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "e", "vh", "()Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "mSmartActionViewModel", "f", "Z", "fromEditSmart", "Ljava/lang/Runnable;", "g", "Ljava/lang/Runnable;", "dismissRunnable", "<init>", "()V", "k", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GeofencingEnableIntroduceActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityGeofencingFuncIntroduceBinding mBinding;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean fromEditSmart;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f46067i = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<? extends SmartInfo> geofencingSmartInfo = r.i();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<? extends SmartInfo> smartAutomationList = r.i();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mGeofencingSettingViewModel = kotlin.b.b(new yf0.a<GeofencingSettingViewModel>() { // from class: com.tplink.iot.kasame.geofencing.dialog.GeofencingEnableIntroduceActivity$mGeofencingSettingViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final GeofencingSettingViewModel invoke() {
            return (GeofencingSettingViewModel) new ViewModelProvider(this.this$0).get(GeofencingSettingViewModel.class);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSmartActionViewModel = kotlin.b.b(new yf0.a<SmartActionViewModel>() { // from class: com.tplink.iot.kasame.geofencing.dialog.GeofencingEnableIntroduceActivity$mSmartActionViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SmartActionViewModel invoke() {
            return (SmartActionViewModel) new ViewModelProvider(this.this$0).get(SmartActionViewModel.class);
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Runnable dismissRunnable = new Runnable() { // from class: com.tplink.iot.kasame.geofencing.dialog.i
        @Override // java.lang.Runnable
        public final void run() {
            GeofencingEnableIntroduceActivity.sh(this.f46089a);
        }
    };

    /* JADX INFO: renamed from: com.tplink.iot.kasame.geofencing.dialog.GeofencingEnableIntroduceActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GeofencingEnableIntroduceActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/kasame/geofencing/dialog/GeofencingEnableIntroduceActivity$a;", "", "Landroid/app/Activity;", "activity", "Lpf0/j;", "a", "", "CATEGORY_GEOFENCING", "Ljava/lang/String;", "EXTRA_FROM_EDIT_SMART", "", "REQUEST_CODE", "I", "SWITCH_ACTION", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity) {
            kotlin.jvm.internal.j.h(activity, "activity");
            Intent intent = new Intent(activity, (Class<?>) GeofencingEnableIntroduceActivity.class);
            intent.putExtra("EXTRA_FROM_EDIT_SMART", true);
            activity.startActivityForResult(intent, 16);
            activity.overridePendingTransition(R.anim.translate_between_interface_bottom_in, R.anim.anim_fake_out);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void initView() {
        setToolbarTitle(R.string.func_geofencing);
        ActivityGeofencingFuncIntroduceBinding activityGeofencingFuncIntroduceBinding = this.mBinding;
        ActivityGeofencingFuncIntroduceBinding activityGeofencingFuncIntroduceBinding2 = null;
        if (activityGeofencingFuncIntroduceBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityGeofencingFuncIntroduceBinding = null;
        }
        activityGeofencingFuncIntroduceBinding.d(this);
        ActivityGeofencingFuncIntroduceBinding activityGeofencingFuncIntroduceBinding3 = this.mBinding;
        if (activityGeofencingFuncIntroduceBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityGeofencingFuncIntroduceBinding3 = null;
        }
        activityGeofencingFuncIntroduceBinding3.f26951k.setAdapter(new GeofencingIntroducePageAdapter(this));
        ActivityGeofencingFuncIntroduceBinding activityGeofencingFuncIntroduceBinding4 = this.mBinding;
        if (activityGeofencingFuncIntroduceBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityGeofencingFuncIntroduceBinding4 = null;
        }
        activityGeofencingFuncIntroduceBinding4.f26951k.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.tplink.iot.kasame.geofencing.dialog.GeofencingEnableIntroduceActivity.initView.1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i11) {
                super.onPageSelected(i11);
                ActivityGeofencingFuncIntroduceBinding activityGeofencingFuncIntroduceBinding5 = GeofencingEnableIntroduceActivity.this.mBinding;
                ActivityGeofencingFuncIntroduceBinding activityGeofencingFuncIntroduceBinding6 = null;
                if (activityGeofencingFuncIntroduceBinding5 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    activityGeofencingFuncIntroduceBinding5 = null;
                }
                activityGeofencingFuncIntroduceBinding5.f26943a.setSelected(i11 == 0);
                ActivityGeofencingFuncIntroduceBinding activityGeofencingFuncIntroduceBinding7 = GeofencingEnableIntroduceActivity.this.mBinding;
                if (activityGeofencingFuncIntroduceBinding7 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                } else {
                    activityGeofencingFuncIntroduceBinding6 = activityGeofencingFuncIntroduceBinding7;
                }
                activityGeofencingFuncIntroduceBinding6.f26944b.setSelected(i11 != 0);
            }
        });
        ActivityGeofencingFuncIntroduceBinding activityGeofencingFuncIntroduceBinding5 = this.mBinding;
        if (activityGeofencingFuncIntroduceBinding5 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityGeofencingFuncIntroduceBinding2 = activityGeofencingFuncIntroduceBinding5;
        }
        activityGeofencingFuncIntroduceBinding2.f26945c.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(GeofencingEnableIntroduceActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.th();
    }

    private final void th() {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R.anim.push_out_to_top);
        animationLoadAnimation.setAnimationListener(new b());
        ActivityGeofencingFuncIntroduceBinding activityGeofencingFuncIntroduceBinding = this.mBinding;
        if (activityGeofencingFuncIntroduceBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityGeofencingFuncIntroduceBinding = null;
        }
        activityGeofencingFuncIntroduceBinding.f26946d.startAnimation(animationLoadAnimation);
    }

    private final GeofencingSettingViewModel uh() {
        return (GeofencingSettingViewModel) this.mGeofencingSettingViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SmartActionViewModel vh() {
        return (SmartActionViewModel) this.mSmartActionViewModel.getValue();
    }

    private final void wh(boolean z11) {
        HashMap map = new HashMap();
        map.put("status", z11 ? "on" : "off");
        map.put("terminal_uuid", com.tplink.libbaseui.base.core.h.f64140b);
        map.put("user_email", ac0.a.h(zd0.b.d()));
        f00.e.a().e("geofencing", "geofencing_switch", xc0.b.g(map));
    }

    private final void xh() {
        LiveData<Boolean> liveDataJ = uh().J();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasame.geofencing.dialog.GeofencingEnableIntroduceActivity$subscribeViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean enabled) {
                ActivityGeofencingFuncIntroduceBinding activityGeofencingFuncIntroduceBinding = this.this$0.mBinding;
                ActivityGeofencingFuncIntroduceBinding activityGeofencingFuncIntroduceBinding2 = null;
                if (activityGeofencingFuncIntroduceBinding == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    activityGeofencingFuncIntroduceBinding = null;
                }
                TextView textView = activityGeofencingFuncIntroduceBinding.f26948f;
                kotlin.jvm.internal.j.g(textView, "mBinding.tvEnableGeofencing");
                textView.setVisibility(enabled.booleanValue() ^ true ? 0 : 8);
                ActivityGeofencingFuncIntroduceBinding activityGeofencingFuncIntroduceBinding3 = this.this$0.mBinding;
                if (activityGeofencingFuncIntroduceBinding3 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                } else {
                    activityGeofencingFuncIntroduceBinding2 = activityGeofencingFuncIntroduceBinding3;
                }
                TextView textView2 = activityGeofencingFuncIntroduceBinding2.f26947e;
                kotlin.jvm.internal.j.g(textView2, "mBinding.tvDisableGeofencing");
                kotlin.jvm.internal.j.g(enabled, "enabled");
                textView2.setVisibility(enabled.booleanValue() ? 0 : 8);
            }
        };
        liveDataJ.observe(this, new Observer() { // from class: com.tplink.iot.kasame.geofencing.dialog.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GeofencingEnableIntroduceActivity.yh(lVar, obj);
            }
        });
        MediatorLiveData<List<com.tplink.iot.model.smart.b>> mediatorLiveDataL0 = vh().l0();
        final yf0.l<List<com.tplink.iot.model.smart.b>, pf0.j> lVar2 = new yf0.l<List<com.tplink.iot.model.smart.b>, pf0.j>() { // from class: com.tplink.iot.kasame.geofencing.dialog.GeofencingEnableIntroduceActivity$subscribeViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<com.tplink.iot.model.smart.b> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<com.tplink.iot.model.smart.b> list) {
                GeofencingEnableIntroduceActivity geofencingEnableIntroduceActivity = this.this$0;
                List<SmartInfo> listO = geofencingEnableIntroduceActivity.vh().O();
                kotlin.jvm.internal.j.g(listO, "mSmartActionViewModel.automationActions");
                geofencingEnableIntroduceActivity.smartAutomationList = listO;
            }
        };
        mediatorLiveDataL0.observe(this, new Observer() { // from class: com.tplink.iot.kasame.geofencing.dialog.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GeofencingEnableIntroduceActivity.zh(lVar2, obj);
            }
        });
        LiveData<Boolean> liveDataH = uh().H();
        final yf0.l<Boolean, pf0.j> lVar3 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasame.geofencing.dialog.GeofencingEnableIntroduceActivity$subscribeViewModel$3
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
                if (!bool.booleanValue()) {
                    f0.A(this.this$0, R.string.account_login_common_failed_tip);
                    return;
                }
                if (!this.this$0.geofencingSmartInfo.isEmpty()) {
                    if (this.this$0.fromEditSmart) {
                        GeofencingEnableSmartActionListActivity.INSTANCE.a(this.this$0);
                    } else {
                        this.this$0.gotoActivity(GeofencingEnableSmartActionListActivity.class);
                    }
                } else if (this.this$0.smartAutomationList.isEmpty() && !w10.c.R()) {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.this$0, R.anim.push_in_from_top);
                    animationLoadAnimation.setAnimationListener(new a(this.this$0));
                    ActivityGeofencingFuncIntroduceBinding activityGeofencingFuncIntroduceBinding = this.this$0.mBinding;
                    if (activityGeofencingFuncIntroduceBinding == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                        activityGeofencingFuncIntroduceBinding = null;
                    }
                    activityGeofencingFuncIntroduceBinding.f26946d.startAnimation(animationLoadAnimation);
                    w10.c.z0();
                }
                if (this.this$0.fromEditSmart) {
                    this.this$0.setResult(-1);
                    this.this$0.finish();
                }
            }

            /* JADX INFO: compiled from: GeofencingEnableIntroduceActivity.kt */
            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/kasame/geofencing/dialog/GeofencingEnableIntroduceActivity$subscribeViewModel$3$a", "Landroid/view/animation/Animation$AnimationListener;", "Landroid/view/animation/Animation;", "animation", "Lpf0/j;", "onAnimationStart", "onAnimationEnd", "onAnimationRepeat", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
            public static final class a implements Animation.AnimationListener {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ GeofencingEnableIntroduceActivity f46070a;

                a(GeofencingEnableIntroduceActivity geofencingEnableIntroduceActivity) {
                    this.f46070a = geofencingEnableIntroduceActivity;
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    ActivityGeofencingFuncIntroduceBinding activityGeofencingFuncIntroduceBinding = this.f46070a.mBinding;
                    ActivityGeofencingFuncIntroduceBinding activityGeofencingFuncIntroduceBinding2 = null;
                    if (activityGeofencingFuncIntroduceBinding == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                        activityGeofencingFuncIntroduceBinding = null;
                    }
                    activityGeofencingFuncIntroduceBinding.f26946d.setVisibility(0);
                    ActivityGeofencingFuncIntroduceBinding activityGeofencingFuncIntroduceBinding3 = this.f46070a.mBinding;
                    if (activityGeofencingFuncIntroduceBinding3 == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                    } else {
                        activityGeofencingFuncIntroduceBinding2 = activityGeofencingFuncIntroduceBinding3;
                    }
                    activityGeofencingFuncIntroduceBinding2.f26946d.postDelayed(this.f46070a.dismissRunnable, 3000L);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }
            }
        };
        liveDataH.observe(this, new Observer() { // from class: com.tplink.iot.kasame.geofencing.dialog.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GeofencingEnableIntroduceActivity.Ah(lVar3, obj);
            }
        });
        LiveData<Boolean> liveDataG = uh().G();
        final yf0.l<Boolean, pf0.j> lVar4 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasame.geofencing.dialog.GeofencingEnableIntroduceActivity$subscribeViewModel$4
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
        liveDataG.observe(this, new Observer() { // from class: com.tplink.iot.kasame.geofencing.dialog.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GeofencingEnableIntroduceActivity.Bh(lVar4, obj);
            }
        });
        MutableLiveData<List<SmartInfo>> mutableLiveDataA0 = vh().a0();
        final yf0.l<List<SmartInfo>, pf0.j> lVar5 = new yf0.l<List<SmartInfo>, pf0.j>() { // from class: com.tplink.iot.kasame.geofencing.dialog.GeofencingEnableIntroduceActivity$subscribeViewModel$5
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
                GeofencingEnableIntroduceActivity geofencingEnableIntroduceActivity = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                geofencingEnableIntroduceActivity.geofencingSmartInfo = it;
            }
        };
        mutableLiveDataA0.observe(this, new Observer() { // from class: com.tplink.iot.kasame.geofencing.dialog.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GeofencingEnableIntroduceActivity.Ch(lVar5, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        if (this.fromEditSmart) {
            overridePendingTransition(0, R.anim.translate_between_interface_bottom_out);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 18 && i12 == -1) {
            f0.w(this);
            uh().C();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ActivityGeofencingFuncIntroduceBinding activityGeofencingFuncIntroduceBinding = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_enable_geofencing) {
            wh(true);
            if (com.tplink.iot.view.smart.actionsetup.conditionterminal.f.b(this)) {
                uh().C();
                return;
            } else {
                GeofencingLocationAllowActivity.INSTANCE.a(this);
                return;
            }
        }
        if (numValueOf == null || numValueOf.intValue() != R.id.tv_disable_geofencing) {
            if (numValueOf != null && numValueOf.intValue() == R.id.tv_enhanced_location) {
                gotoActivity(EnhancedLocationActivity.class);
                return;
            }
            if (numValueOf != null && numValueOf.intValue() == R.id.iv_tip_close) {
                ActivityGeofencingFuncIntroduceBinding activityGeofencingFuncIntroduceBinding2 = this.mBinding;
                if (activityGeofencingFuncIntroduceBinding2 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                } else {
                    activityGeofencingFuncIntroduceBinding = activityGeofencingFuncIntroduceBinding2;
                }
                activityGeofencingFuncIntroduceBinding.f26946d.removeCallbacks(this.dismissRunnable);
                th();
                return;
            }
            return;
        }
        wh(false);
        for (SmartInfo smartInfo : this.geofencingSmartInfo) {
            if (smartInfo.getTriggerSetting() != null && smartInfo.getTriggerSetting().getTerminals() != null) {
                for (SmartTerminalTrigger smartTerminalTrigger : smartInfo.getTriggerSetting().getTerminals()) {
                    if (smartTerminalTrigger.getPlaceCondition().getTerminalIds() != null && smartTerminalTrigger.getPlaceCondition().getTerminalIds().contains(com.tplink.libbaseui.base.core.h.f64140b)) {
                        gotoActivity(GeofencingDisableSmartActionListActivity.class);
                        return;
                    }
                }
            }
        }
        uh().z();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.fromEditSmart = getIntent().getBooleanExtra("EXTRA_FROM_EDIT_SMART", false);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_geofencing_func_introduce);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…eofencing_func_introduce)");
        this.mBinding = (ActivityGeofencingFuncIntroduceBinding) contentView;
        initView();
        xh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_question, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() == R.id.action_question) {
            GeofencingLearnMoreDialog.Companion companion = GeofencingLearnMoreDialog.INSTANCE;
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
            companion.a(supportFragmentManager);
        }
        return super.onOptionsItemSelected(item);
    }

    /* JADX INFO: compiled from: GeofencingEnableIntroduceActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/kasame/geofencing/dialog/GeofencingEnableIntroduceActivity$b", "Landroid/view/animation/Animation$AnimationListener;", "Landroid/view/animation/Animation;", "animation", "Lpf0/j;", "onAnimationStart", "onAnimationEnd", "onAnimationRepeat", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements Animation.AnimationListener {
        b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            ActivityGeofencingFuncIntroduceBinding activityGeofencingFuncIntroduceBinding = GeofencingEnableIntroduceActivity.this.mBinding;
            if (activityGeofencingFuncIntroduceBinding == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityGeofencingFuncIntroduceBinding = null;
            }
            activityGeofencingFuncIntroduceBinding.f26946d.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }
}

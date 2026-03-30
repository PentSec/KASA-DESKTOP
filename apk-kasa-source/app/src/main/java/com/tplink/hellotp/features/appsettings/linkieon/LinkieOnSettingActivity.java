package com.tplink.hellotp.features.appsettings.linkieon;

import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.hellotp.databinding.ActivityLinkieOnSettingBinding;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.p;
import yf0.l;

/* JADX INFO: compiled from: LinkieOnSettingActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\u0012\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014R\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/tplink/hellotp/features/appsettings/linkieon/LinkieOnSettingActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "initView", "mh", "", "isChecked", "sh", "lh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Lcom/tplink/hellotp/databinding/ActivityLinkieOnSettingBinding;", "a", "Lcom/tplink/hellotp/databinding/ActivityLinkieOnSettingBinding;", "mBinding", "Lcom/tplink/hellotp/features/appsettings/linkieon/LinkieOnSettingViewModel;", "b", "Lpf0/f;", "kh", "()Lcom/tplink/hellotp/features/appsettings/linkieon/LinkieOnSettingViewModel;", "mLinkieOnSettingViewModel", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "c", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "switchCheckedChangeListener", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LinkieOnSettingActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityLinkieOnSettingBinding mBinding;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f12188d = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mLinkieOnSettingViewModel = kotlin.b.b(new yf0.a<LinkieOnSettingViewModel>() { // from class: com.tplink.hellotp.features.appsettings.linkieon.LinkieOnSettingActivity$mLinkieOnSettingViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final LinkieOnSettingViewModel invoke() {
            return (LinkieOnSettingViewModel) new ViewModelProvider(this.this$0).get(LinkieOnSettingViewModel.class);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final CompoundButton.OnCheckedChangeListener switchCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.hellotp.features.appsettings.linkieon.a
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            LinkieOnSettingActivity.ph(this.f12194a, compoundButton, z11);
        }
    };

    private final void initView() {
        ActivityLinkieOnSettingBinding activityLinkieOnSettingBinding = this.mBinding;
        ActivityLinkieOnSettingBinding activityLinkieOnSettingBinding2 = null;
        if (activityLinkieOnSettingBinding == null) {
            j.y("mBinding");
            activityLinkieOnSettingBinding = null;
        }
        activityLinkieOnSettingBinding.f10843e.setEnableState(lh(), true);
        ActivityLinkieOnSettingBinding activityLinkieOnSettingBinding3 = this.mBinding;
        if (activityLinkieOnSettingBinding3 == null) {
            j.y("mBinding");
        } else {
            activityLinkieOnSettingBinding2 = activityLinkieOnSettingBinding3;
        }
        activityLinkieOnSettingBinding2.f10843e.setOnCheckedChangeListener(this.switchCheckedChangeListener);
    }

    private final LinkieOnSettingViewModel kh() {
        return (LinkieOnSettingViewModel) this.mLinkieOnSettingViewModel.getValue();
    }

    private final boolean lh() {
        return w10.c.h0() == 1;
    }

    private final void mh() {
        LiveData<p20.a<Boolean>> liveDataU = kh().u();
        final l<p20.a<Boolean>, pf0.j> lVar = new l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.hellotp.features.appsettings.linkieon.LinkieOnSettingActivity$subscribeViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Boolean> aVar) {
                Boolean boolA;
                if (aVar == null || (boolA = aVar.a()) == null) {
                    return;
                }
                LinkieOnSettingActivity linkieOnSettingActivity = this.this$0;
                ActivityLinkieOnSettingBinding activityLinkieOnSettingBinding = linkieOnSettingActivity.mBinding;
                ActivityLinkieOnSettingBinding activityLinkieOnSettingBinding2 = null;
                if (activityLinkieOnSettingBinding == null) {
                    j.y("mBinding");
                    activityLinkieOnSettingBinding = null;
                }
                boolean zIsEnabled = activityLinkieOnSettingBinding.f10843e.isEnabled();
                if (!boolA.booleanValue()) {
                    f0.j();
                    return;
                }
                ActivityLinkieOnSettingBinding activityLinkieOnSettingBinding3 = linkieOnSettingActivity.mBinding;
                if (activityLinkieOnSettingBinding3 == null) {
                    j.y("mBinding");
                } else {
                    activityLinkieOnSettingBinding2 = activityLinkieOnSettingBinding3;
                }
                activityLinkieOnSettingBinding2.f10843e.setEnableState(!zIsEnabled, true);
                f0.A(linkieOnSettingActivity, p.common_operation_failed);
            }
        };
        liveDataU.observe(this, new Observer() { // from class: com.tplink.hellotp.features.appsettings.linkieon.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LinkieOnSettingActivity.nh(lVar, obj);
            }
        });
        LiveData<Boolean> liveDataV = kh().v();
        final l<Boolean, pf0.j> lVar2 = new l<Boolean, pf0.j>() { // from class: com.tplink.hellotp.features.appsettings.linkieon.LinkieOnSettingActivity$subscribeViewModel$2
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
                if (bool != null) {
                    LinkieOnSettingActivity linkieOnSettingActivity = this.this$0;
                    boolean zBooleanValue = bool.booleanValue();
                    ActivityLinkieOnSettingBinding activityLinkieOnSettingBinding = linkieOnSettingActivity.mBinding;
                    if (activityLinkieOnSettingBinding == null) {
                        j.y("mBinding");
                        activityLinkieOnSettingBinding = null;
                    }
                    activityLinkieOnSettingBinding.f10843e.setEnableState(zBooleanValue, true);
                }
            }
        };
        liveDataV.observe(this, new Observer() { // from class: com.tplink.hellotp.features.appsettings.linkieon.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LinkieOnSettingActivity.oh(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(final LinkieOnSettingActivity this$0, CompoundButton compoundButton, final boolean z11) {
        j.h(this$0, "this$0");
        new TPMaterialDialogV3.Builder(this$0).setTitle(z11 ? p.titile_linkie_on_enable : p.titile_linkie_on_disable).i(this$0.getString(p.message_linkie_on) + '\n' + this$0.getString(p.message_linkie_on_2)).n(z11 ? p.button_still_enable : p.button_still_disable, u7.f.common_iot_main_blue, new TPMaterialDialogV3.d() { // from class: com.tplink.hellotp.features.appsettings.linkieon.d
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
            public final void onClick(View view) {
                LinkieOnSettingActivity.qh(this.f12197a, z11, view);
            }
        }).k(p.button_cancel, u7.f.common_iot_light_black, new TPMaterialDialogV3.d() { // from class: com.tplink.hellotp.features.appsettings.linkieon.e
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
            public final void onClick(View view) {
                LinkieOnSettingActivity.rh(this.f12199a, z11, view);
            }
        }).setCancelable(false).c(false).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(LinkieOnSettingActivity this$0, boolean z11, View view) {
        j.h(this$0, "this$0");
        this$0.sh(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(LinkieOnSettingActivity this$0, boolean z11, View view) {
        j.h(this$0, "this$0");
        ActivityLinkieOnSettingBinding activityLinkieOnSettingBinding = this$0.mBinding;
        if (activityLinkieOnSettingBinding == null) {
            j.y("mBinding");
            activityLinkieOnSettingBinding = null;
        }
        activityLinkieOnSettingBinding.f10843e.setEnableState(!z11, true);
    }

    private final void sh(boolean z11) {
        f0.w(this);
        kh().B(OptionSwitch.INSTANCE.fromBoolean(z11).getRaw());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, u7.j.activity_linkie_on_setting);
        j.g(contentView, "setContentView(this, R.l…tivity_linkie_on_setting)");
        this.mBinding = (ActivityLinkieOnSettingBinding) contentView;
        initView();
        mh();
    }
}

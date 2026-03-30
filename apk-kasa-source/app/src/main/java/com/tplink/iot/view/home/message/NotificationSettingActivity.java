package com.tplink.iot.view.home.message;

import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import bx.c;
import com.tplink.cloud.bean.push.SilentModeRule;
import com.tplink.iot.base.BaseAutoSizeActivity;
import com.tplink.iot.databinding.ActivityNotificationSettingBinding;
import com.tplink.iot.view.home.message.NotificationSettingActivity;
import com.tplink.iot.viewmodel.notification.MessagePushViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: NotificationSettingActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016J\b\u0010\u000b\u001a\u00020\u0006H\u0016J\b\u0010\f\u001a\u00020\u0006H\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016J\u0012\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/view/home/message/NotificationSettingActivity;", "Lcom/tplink/iot/base/BaseAutoSizeActivity;", "Lcom/tplink/iot/databinding/ActivityNotificationSettingBinding;", "Landroid/view/View$OnClickListener;", "", "hasDeviceSubscribe", "Lpf0/j;", "oh", "", "getLayoutId", "setupDataBinding", "initView", "loadData", "subscribeToViewModel", "Landroid/view/View;", "view", "onClick", "Lcom/tplink/iot/viewmodel/notification/MessagePushViewModel;", "c", "Lpf0/f;", "lh", "()Lcom/tplink/iot/viewmodel/notification/MessagePushViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NotificationSettingActivity extends BaseAutoSizeActivity<ActivityNotificationSettingBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f50876d = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<MessagePushViewModel>() { // from class: com.tplink.iot.view.home.message.NotificationSettingActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final MessagePushViewModel invoke() {
            return (MessagePushViewModel) new ViewModelProvider(this.this$0).get(MessagePushViewModel.class);
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.view.home.message.NotificationSettingActivity$subscribeToViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: NotificationSettingActivity.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "kotlin.jvm.PlatformType", "alIoTDeviceList", "Lpf0/j;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass1 extends Lambda implements yf0.l<List<? extends BaseALIoTDevice>, pf0.j> {
        AnonymousClass1() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(NotificationSettingActivity this$0, List alIoTDeviceList, CompoundButton compoundButton, boolean z11) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            this$0.oh(z11);
            if (compoundButton.isPressed()) {
                if (z11) {
                    c.Companion companion = bx.c.INSTANCE;
                    if (!companion.a(this$0)) {
                        compoundButton.setChecked(false);
                        companion.b(this$0);
                        return;
                    }
                }
                MessagePushViewModel messagePushViewModelLh = this$0.lh();
                kotlin.jvm.internal.j.g(alIoTDeviceList, "alIoTDeviceList");
                messagePushViewModelLh.O(alIoTDeviceList, z11);
                uo.r.d(z11);
            }
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends BaseALIoTDevice> list) {
            invoke2(list);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final List<? extends BaseALIoTDevice> list) {
            List<? extends BaseALIoTDevice> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                return;
            }
            ActivityNotificationSettingBinding activityNotificationSettingBindingIh = NotificationSettingActivity.ih(NotificationSettingActivity.this);
            final NotificationSettingActivity notificationSettingActivity = NotificationSettingActivity.this;
            SwitchCompat switchCompat = activityNotificationSettingBindingIh.f28572p;
            boolean zW = notificationSettingActivity.lh().w();
            notificationSettingActivity.oh(zW);
            switchCompat.setChecked(zW);
            switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.view.home.message.k0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    NotificationSettingActivity.AnonymousClass1.b(notificationSettingActivity, list, compoundButton, z11);
                }
            });
        }
    }

    public static final /* synthetic */ ActivityNotificationSettingBinding ih(NotificationSettingActivity notificationSettingActivity) {
        return notificationSettingActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MessagePushViewModel lh() {
        return (MessagePushViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(NotificationSettingActivity this$0, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (compoundButton.isPressed()) {
            this$0.lh().R(z11);
            uo.r.n(z11, "marketPromotion");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void oh(boolean z11) {
        ActivityNotificationSettingBinding mBinding = getMBinding();
        if (z11) {
            mBinding.I.setVisibility(0);
            mBinding.f28570k.setVisibility(0);
        } else {
            mBinding.I.setVisibility(8);
            mBinding.f28570k.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public int getLayoutId() {
        return R.layout.activity_notification_setting;
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public void initView() {
        com.tplink.iot.view.quicksetup.base.j.P(this, getMBinding().f28571o);
        uo.r.g();
        SwitchCompat switchCompat = getMBinding().f28573q;
        switchCompat.setChecked(lh().K());
        switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.view.home.message.j0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                NotificationSettingActivity.mh(this.f50909a, compoundButton, z11);
            }
        });
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public void loadData() {
        super.loadData();
        lh().D();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_back) {
            finish();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_question) {
            uo.r.h();
            gotoActivity(NotificationAboutActivity.class);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.card_system) {
            gotoActivity(NotificationSystemActivity.class);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.ll_device_management) {
            gotoActivity(NotificationDeviceManagementActivity.class);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.card_do_not_disturb) {
            gotoActivity(NotDisturbSettingActivity.class);
        }
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public void setupDataBinding() {
        ActivityNotificationSettingBinding mBinding = getMBinding();
        mBinding.e(lh());
        mBinding.d(this);
        mBinding.setLifecycleOwner(this);
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public void subscribeToViewModel() {
        MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveDataY = lh().y();
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        mediatorLiveDataY.observe(this, new Observer() { // from class: com.tplink.iot.view.home.message.h0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NotificationSettingActivity.nh(anonymousClass1, obj);
            }
        });
        MutableLiveData<SilentModeRule> mutableLiveDataC = lh().C();
        final yf0.l<SilentModeRule, pf0.j> lVar = new yf0.l<SilentModeRule, pf0.j>() { // from class: com.tplink.iot.view.home.message.NotificationSettingActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SilentModeRule silentModeRule) {
                invoke2(silentModeRule);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SilentModeRule silentModeRule) {
                NotificationSettingActivity notificationSettingActivity;
                int i11;
                Integer status;
                qb0.a.d("msgDotDisturb", "NotificationSetting notDisturbStatus=" + silentModeRule.getStatus());
                TextView textView = NotificationSettingActivity.ih(NotificationSettingActivity.this).f28580z;
                if (silentModeRule.getStatus() == null || (status = silentModeRule.getStatus()) == null || status.intValue() != 0) {
                    notificationSettingActivity = NotificationSettingActivity.this;
                    i11 = R.string.common_off;
                } else {
                    notificationSettingActivity = NotificationSettingActivity.this;
                    i11 = R.string.common_on;
                }
                textView.setText(notificationSettingActivity.getString(i11));
            }
        };
        mutableLiveDataC.observe(this, new Observer() { // from class: com.tplink.iot.view.home.message.i0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NotificationSettingActivity.subscribeToViewModel$lambda$5(lVar, obj);
            }
        });
    }
}

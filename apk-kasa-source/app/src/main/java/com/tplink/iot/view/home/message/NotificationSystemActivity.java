package com.tplink.iot.view.home.message;

import android.view.View;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.cloud.bean.push.NotificationMsgBean;
import com.tplink.iot.base.BaseAutoSizeActivity;
import com.tplink.iot.databinding.ActivityNotificationSystemBinding;
import com.tplink.iot.view.home.message.NotificationSystemActivity;
import com.tplink.iot.viewmodel.notification.MessagePushViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: NotificationSystemActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016J\u0012\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016R\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/view/home/message/NotificationSystemActivity;", "Lcom/tplink/iot/base/BaseAutoSizeActivity;", "Lcom/tplink/iot/databinding/ActivityNotificationSystemBinding;", "Landroid/view/View$OnClickListener;", "", "getLayoutId", "Lpf0/j;", "initView", "setupDataBinding", "subscribeToViewModel", "Landroid/view/View;", "view", "onClick", "Lcom/tplink/iot/viewmodel/notification/MessagePushViewModel;", "c", "Lpf0/f;", "nh", "()Lcom/tplink/iot/viewmodel/notification/MessagePushViewModel;", "mViewModel", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "d", "Ljava/util/List;", "mAlIoTDevices", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "e", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "mOnCheckedChangeListener", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NotificationSystemActivity extends BaseAutoSizeActivity<ActivityNotificationSystemBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private CompoundButton.OnCheckedChangeListener mOnCheckedChangeListener;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f50880f = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<MessagePushViewModel>() { // from class: com.tplink.iot.view.home.message.NotificationSystemActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final MessagePushViewModel invoke() {
            return (MessagePushViewModel) new ViewModelProvider(this.this$0).get(MessagePushViewModel.class);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<BaseALIoTDevice> mAlIoTDevices = new ArrayList();

    /* JADX INFO: renamed from: com.tplink.iot.view.home.message.NotificationSystemActivity$subscribeToViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: NotificationSystemActivity.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "alIoTDevices", "Lpf0/j;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass1 extends Lambda implements yf0.l<List<? extends BaseALIoTDevice>, pf0.j> {
        AnonymousClass1() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(NotificationSystemActivity this$0, CompoundButton compoundButton, boolean z11) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            if (compoundButton.isPressed()) {
                ArrayList arrayList = new ArrayList();
                if (!this$0.mAlIoTDevices.isEmpty()) {
                    arrayList.addAll(this$0.mAlIoTDevices);
                }
                if (!arrayList.isEmpty()) {
                    this$0.nh().Y(arrayList, z11);
                    uo.r.n(z11, NotificationMsgBean.MsgType.NEW_FIRMWARE);
                } else {
                    w10.c.e1(z11);
                    uo.r.n(z11, NotificationMsgBean.MsgType.NEW_FIRMWARE);
                }
            }
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends BaseALIoTDevice> list) {
            invoke2(list);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<? extends BaseALIoTDevice> alIoTDevices) {
            kotlin.jvm.internal.j.h(alIoTDevices, "alIoTDevices");
            List<? extends BaseALIoTDevice> list = alIoTDevices;
            if (!list.isEmpty()) {
                NotificationSystemActivity.this.mAlIoTDevices.clear();
                NotificationSystemActivity.this.mAlIoTDevices.addAll(list);
            }
            ActivityNotificationSystemBinding activityNotificationSystemBindingJh = NotificationSystemActivity.jh(NotificationSystemActivity.this);
            final NotificationSystemActivity notificationSystemActivity = NotificationSystemActivity.this;
            SwitchCompat switchCompat = activityNotificationSystemBindingJh.f28587g;
            if (notificationSystemActivity.mOnCheckedChangeListener == null) {
                notificationSystemActivity.mOnCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.view.home.message.o0
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                        NotificationSystemActivity.AnonymousClass1.b(notificationSystemActivity, compoundButton, z11);
                    }
                };
                switchCompat.setOnCheckedChangeListener(notificationSystemActivity.mOnCheckedChangeListener);
            }
        }
    }

    public static final /* synthetic */ ActivityNotificationSystemBinding jh(NotificationSystemActivity notificationSystemActivity) {
        return notificationSystemActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MessagePushViewModel nh() {
        return (MessagePushViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(NotificationSystemActivity this$0, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (compoundButton.isPressed()) {
            this$0.nh().Q(z11);
            uo.r.n(z11, NotificationMsgBean.MsgType.SHARE_LAUNCH);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(NotificationSystemActivity this$0, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (compoundButton.isPressed()) {
            this$0.nh().S(z11);
            uo.r.n(z11, "tapoFfsNewDeviceFound");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public int getLayoutId() {
        return R.layout.activity_notification_system;
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public void initView() {
        com.tplink.iot.view.quicksetup.base.j.P(this, getMBinding().f28585e);
        ActivityNotificationSystemBinding mBinding = getMBinding();
        SwitchCompat switchCompat = mBinding.f28586f;
        switchCompat.setChecked(nh().I());
        switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.view.home.message.l0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                NotificationSystemActivity.oh(this.f50914a, compoundButton, z11);
            }
        });
        SwitchCompat switchCompat2 = mBinding.f28588i;
        switchCompat2.setChecked(nh().L());
        switchCompat2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.view.home.message.m0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                NotificationSystemActivity.ph(this.f50916a, compoundButton, z11);
            }
        });
        mBinding.f28587g.setChecked(nh().J());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_back) {
            finish();
        }
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public void setupDataBinding() {
        ActivityNotificationSystemBinding mBinding = getMBinding();
        mBinding.e(nh());
        mBinding.d(this);
        mBinding.setLifecycleOwner(this);
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public void subscribeToViewModel() {
        MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveDataY = nh().y();
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        mediatorLiveDataY.observe(this, new Observer() { // from class: com.tplink.iot.view.home.message.n0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NotificationSystemActivity.qh(anonymousClass1, obj);
            }
        });
    }
}

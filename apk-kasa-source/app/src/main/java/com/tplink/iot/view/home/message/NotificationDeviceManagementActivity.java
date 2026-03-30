package com.tplink.iot.view.home.message;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.view.View;
import android.widget.PopupWindow;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.iot.adapter.home.HomeFamilySelectBean;
import com.tplink.iot.adapter.notification.NotificationDevicesAdapter;
import com.tplink.iot.base.BaseAutoSizeActivity;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.iot.databinding.ActivityNotificationDeviceManagementBinding;
import com.tplink.iot.model.notification.DeviceNotificationBean;
import com.tplink.iot.model.notification.DeviceNotificationFamilyBean;
import com.tplink.iot.model.notification.DeviceOneTypeNotificationBean;
import com.tplink.iot.view.home.message.NotificationDeviceManagementActivity;
import com.tplink.iot.view.home.message.z;
import com.tplink.iot.viewmodel.notification.MessagePushViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplinkra.iot.messagebroker.AbstractMessageBroker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: NotificationDeviceManagementActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00017B\u0007¢\u0006\u0004\b4\u00105J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\n\u001a\u0004\u0018\u00010\u0010H\u0002J\u0018\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\b\u0010\u0017\u001a\u00020\u0006H\u0016J\b\u0010\u0018\u001a\u00020\u0004H\u0016J\b\u0010\u0019\u001a\u00020\u0004H\u0016J\b\u0010\u001a\u001a\u00020\u0004H\u0016J\u0012\u0010\u001b\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\"\u0010 \u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0014R\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u0016\u0010/\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00068"}, d2 = {"Lcom/tplink/iot/view/home/message/NotificationDeviceManagementActivity;", "Lcom/tplink/iot/base/BaseAutoSizeActivity;", "Lcom/tplink/iot/databinding/ActivityNotificationDeviceManagementBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "vh", "", "familyIndex", "zh", "Lcom/tplink/iot/model/notification/b;", "familyBean", "wh", "xh", "Landroid/view/View;", "view", "th", "Lcom/tplink/iot/cloud/bean/family/common/FamilyInfo;", "", "rh", "deviceIdMD5", "", AbstractMessageBroker.subscribe, "sh", "getLayoutId", "initView", "setupDataBinding", "subscribeToViewModel", "onClick", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "Lcom/tplink/iot/viewmodel/notification/MessagePushViewModel;", "c", "Lpf0/f;", "qh", "()Lcom/tplink/iot/viewmodel/notification/MessagePushViewModel;", "mViewModel", "", "d", "Ljava/util/List;", "mFamilyInfoList", "e", "mFamily", "f", "I", "mCurrentFamilyIndex", "Lcom/tplink/iot/view/home/message/z;", "g", "Lcom/tplink/iot/view/home/message/z;", "familyListPopupMenu", "<init>", "()V", "k", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NotificationDeviceManagementActivity extends BaseAutoSizeActivity<ActivityNotificationDeviceManagementBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int mCurrentFamilyIndex;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private z familyListPopupMenu;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f50862i = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<MessagePushViewModel>() { // from class: com.tplink.iot.view.home.message.NotificationDeviceManagementActivity$mViewModel$2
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
    private List<FamilyInfo> mFamilyInfoList = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private List<DeviceNotificationFamilyBean> mFamily = new ArrayList();

    /* JADX INFO: compiled from: NotificationDeviceManagementActivity.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/view/home/message/NotificationDeviceManagementActivity$b", "Lcom/tplink/iot/view/home/message/z$a;", "Landroid/view/View;", "view", "", "position", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements z.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List<HomeFamilySelectBean> f50863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ NotificationDeviceManagementActivity f50864b;

        b(List<HomeFamilySelectBean> list, NotificationDeviceManagementActivity notificationDeviceManagementActivity) {
            this.f50863a = list;
            this.f50864b = notificationDeviceManagementActivity;
        }

        @Override // com.tplink.iot.view.home.message.z.a
        public void a(View view, int i11) {
            kotlin.jvm.internal.j.h(view, "view");
            if (i11 < 0 || i11 >= this.f50863a.size()) {
                return;
            }
            this.f50864b.mCurrentFamilyIndex = i11;
            NotificationDeviceManagementActivity notificationDeviceManagementActivity = this.f50864b;
            notificationDeviceManagementActivity.zh(notificationDeviceManagementActivity.mCurrentFamilyIndex);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.view.home.message.NotificationDeviceManagementActivity$subscribeToViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: NotificationDeviceManagementActivity.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Lcom/tplink/iot/cloud/bean/family/common/FamilyInfo;", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass1 extends Lambda implements yf0.l<List<? extends FamilyInfo>, pf0.j> {
        AnonymousClass1() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(yf0.l tmp0, Object obj) {
            kotlin.jvm.internal.j.h(tmp0, "$tmp0");
            tmp0.invoke(obj);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends FamilyInfo> list) {
            invoke2(list);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<? extends FamilyInfo> it) {
            List<? extends FamilyInfo> list = it;
            if (list == null || list.isEmpty()) {
                NotificationDeviceManagementActivity.ih(NotificationDeviceManagementActivity.this).f28549c.setVisibility(4);
                NotificationDeviceManagementActivity.this.vh();
                return;
            }
            if (NotificationDeviceManagementActivity.this.mFamilyInfoList.isEmpty()) {
                List list2 = NotificationDeviceManagementActivity.this.mFamilyInfoList;
                kotlin.jvm.internal.j.g(it, "it");
                list2.addAll(list);
                if (!NotificationDeviceManagementActivity.this.mFamilyInfoList.isEmpty()) {
                    String string = NotificationDeviceManagementActivity.this.getString(R.string.home_all_device);
                    kotlin.jvm.internal.j.g(string, "getString(R.string.home_all_device)");
                    NotificationDeviceManagementActivity.this.mFamilyInfoList.add(0, new FamilyInfo(string, string));
                }
                MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveDataY = NotificationDeviceManagementActivity.this.qh().y();
                final NotificationDeviceManagementActivity notificationDeviceManagementActivity = NotificationDeviceManagementActivity.this;
                final yf0.l<List<? extends BaseALIoTDevice>, pf0.j> lVar = new yf0.l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.view.home.message.NotificationDeviceManagementActivity.subscribeToViewModel.1.1
                    {
                        super(1);
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends BaseALIoTDevice> list3) {
                        invoke2(list3);
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(List<? extends BaseALIoTDevice> list3) {
                        List<? extends BaseALIoTDevice> list4 = list3;
                        boolean z11 = true;
                        int i11 = 0;
                        if (list4 == null || list4.isEmpty()) {
                            NotificationDeviceManagementActivity.ih(notificationDeviceManagementActivity).f28549c.setVisibility(4);
                            notificationDeviceManagementActivity.vh();
                            return;
                        }
                        MessagePushViewModel messagePushViewModelQh = notificationDeviceManagementActivity.qh();
                        NotificationDeviceManagementActivity notificationDeviceManagementActivity2 = notificationDeviceManagementActivity;
                        List<DeviceNotificationFamilyBean> listA0 = messagePushViewModelQh.a0(notificationDeviceManagementActivity2, list3, notificationDeviceManagementActivity2.mFamilyInfoList);
                        if (listA0 != null && !listA0.isEmpty()) {
                            z11 = false;
                        }
                        if (z11) {
                            NotificationDeviceManagementActivity.ih(notificationDeviceManagementActivity).f28549c.setVisibility(4);
                            notificationDeviceManagementActivity.vh();
                            return;
                        }
                        NotificationDeviceManagementActivity.ih(notificationDeviceManagementActivity).f28549c.setVisibility(0);
                        notificationDeviceManagementActivity.mFamily.clear();
                        notificationDeviceManagementActivity.mFamily.addAll(listA0);
                        notificationDeviceManagementActivity.mCurrentFamilyIndex = 0;
                        List list5 = notificationDeviceManagementActivity.mFamily;
                        NotificationDeviceManagementActivity notificationDeviceManagementActivity3 = notificationDeviceManagementActivity;
                        for (Object obj : list5) {
                            int i12 = i11 + 1;
                            if (i11 < 0) {
                                kotlin.collections.r.r();
                            }
                            if (notificationDeviceManagementActivity3.qh().H(((DeviceNotificationFamilyBean) obj).getFamilyId())) {
                                notificationDeviceManagementActivity3.mCurrentFamilyIndex = i11;
                            }
                            i11 = i12;
                        }
                        NotificationDeviceManagementActivity notificationDeviceManagementActivity4 = notificationDeviceManagementActivity;
                        notificationDeviceManagementActivity4.zh(notificationDeviceManagementActivity4.mCurrentFamilyIndex);
                    }
                };
                mediatorLiveDataY.observe(notificationDeviceManagementActivity, new Observer() { // from class: com.tplink.iot.view.home.message.d0
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        NotificationDeviceManagementActivity.AnonymousClass1.b(lVar, obj);
                    }
                });
            }
        }
    }

    public static final /* synthetic */ ActivityNotificationDeviceManagementBinding ih(NotificationDeviceManagementActivity notificationDeviceManagementActivity) {
        return notificationDeviceManagementActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MessagePushViewModel qh() {
        return (MessagePushViewModel) this.mViewModel.getValue();
    }

    private final String rh(FamilyInfo familyBean) {
        if (familyBean == null) {
            return "";
        }
        String string = getString(R.string.home_all_device);
        kotlin.jvm.internal.j.g(string, "this@NotificationDeviceM…R.string.home_all_device)");
        if (kotlin.jvm.internal.j.c(familyBean.getId(), string)) {
            return string;
        }
        if (familyBean.isDefault() && familyBean.getName() != null) {
            String name = familyBean.getName();
            kotlin.jvm.internal.j.g(name, "familyBean.name");
            if (name.length() == 0) {
                return getString(R.string.home_default_family);
            }
        }
        return familyBean.getName();
    }

    private final void sh(String str, boolean z11) {
        Iterator<T> it = this.mFamily.iterator();
        boolean z12 = false;
        while (it.hasNext()) {
            Iterator<T> it2 = ((DeviceNotificationFamilyBean) it.next()).a().iterator();
            while (it2.hasNext()) {
                for (DeviceNotificationBean deviceNotificationBean : ((DeviceOneTypeNotificationBean) it2.next()).b()) {
                    BaseALIoTDevice alIoTDevice = deviceNotificationBean.getAlIoTDevice();
                    if (kotlin.jvm.internal.j.c(alIoTDevice != null ? alIoTDevice.getDeviceIdMD5() : null, str) && deviceNotificationBean.isSubscribe() != z11) {
                        deviceNotificationBean.setSubscribe(z11);
                        z12 = true;
                    }
                }
            }
        }
        if (z12) {
            zh(this.mCurrentFamilyIndex);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void th(View view) {
        z zVar = this.familyListPopupMenu;
        if (zVar != null && zVar.isShowing()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (Object obj : this.mFamilyInfoList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.r.r();
            }
            FamilyInfo familyInfo = (FamilyInfo) obj;
            HomeFamilySelectBean homeFamilySelectBean = new HomeFamilySelectBean();
            homeFamilySelectBean.setFamilyId(familyInfo.getId());
            homeFamilySelectBean.setFamilyName(rh(familyInfo));
            homeFamilySelectBean.setSelected(i11 == this.mCurrentFamilyIndex);
            arrayList.add(homeFamilySelectBean);
            i11 = i12;
        }
        z zVar2 = new z(this, arrayList);
        zVar2.setAnimationStyle(R.style.home_popupAnim);
        zVar2.g(new b(arrayList, this));
        zVar2.h(view);
        ObjectAnimator.ofFloat(getMBinding().f28548b, View.ROTATION.getName(), 180.0f).start();
        zVar2.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.tplink.iot.view.home.message.c0
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                NotificationDeviceManagementActivity.uh(this.f50886a);
            }
        });
        this.familyListPopupMenu = zVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(NotificationDeviceManagementActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ObjectAnimator.ofFloat(this$0.getMBinding().f28548b, View.ROTATION.getName(), -180.0f, 0.0f).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void vh() {
        ActivityNotificationDeviceManagementBinding mBinding = getMBinding();
        mBinding.f28552f.setVisibility(0);
        mBinding.f28551e.setVisibility(8);
    }

    private final void wh(DeviceNotificationFamilyBean deviceNotificationFamilyBean) {
        ActivityNotificationDeviceManagementBinding mBinding = getMBinding();
        mBinding.f28551e.setVisibility(0);
        mBinding.f28551e.setLayoutManager(new LinearLayoutManager(this));
        NotificationDevicesAdapter notificationDevicesAdapter = new NotificationDevicesAdapter(R.layout.item_devices_of_one_type, qh());
        mBinding.f28551e.setAdapter(notificationDevicesAdapter);
        notificationDevicesAdapter.p0(deviceNotificationFamilyBean.a());
    }

    private final void xh(int i11) {
        FamilyInfo familyInfo;
        ActivityNotificationDeviceManagementBinding mBinding = getMBinding();
        try {
            familyInfo = this.mFamilyInfoList.get(i11);
        } catch (Exception e11) {
            e11.printStackTrace();
            familyInfo = null;
        }
        mBinding.f28553g.setText(rh(familyInfo));
        if (this.mFamily.isEmpty()) {
            mBinding.f28549c.setVisibility(4);
            return;
        }
        if (this.mFamily.size() == 1) {
            mBinding.f28549c.setVisibility(0);
            mBinding.f28548b.setVisibility(8);
        } else {
            mBinding.f28549c.setVisibility(0);
            mBinding.f28548b.setVisibility(0);
            mBinding.f28549c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.home.message.b0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NotificationDeviceManagementActivity.yh(this.f50884a, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(NotificationDeviceManagementActivity this$0, View it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.g(it, "it");
        this$0.th(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zh(int i11) {
        DeviceNotificationFamilyBean deviceNotificationFamilyBean;
        try {
            deviceNotificationFamilyBean = this.mFamily.get(i11);
        } catch (Exception unused) {
            deviceNotificationFamilyBean = null;
        }
        if (deviceNotificationFamilyBean == null) {
            getMBinding().f28549c.setVisibility(4);
            vh();
        } else {
            getMBinding();
            xh(i11);
            wh(deviceNotificationFamilyBean);
        }
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public int getLayoutId() {
        return R.layout.activity_notification_device_management;
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public void initView() {
        com.tplink.iot.view.quicksetup.base.j.P(this, getMBinding().f28550d);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 100 && i12 == -1) {
            String stringExtra = intent != null ? intent.getStringExtra("device_id_md5") : null;
            Boolean boolValueOf = intent != null ? Boolean.valueOf(intent.getBooleanExtra("KEY_INTENT_IS_SUBSCRIBE", false)) : null;
            if ((stringExtra == null || stringExtra.length() == 0) || boolValueOf == null) {
                return;
            }
            sh(stringExtra, boolValueOf.booleanValue());
        }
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
        ActivityNotificationDeviceManagementBinding mBinding = getMBinding();
        mBinding.e(qh());
        mBinding.d(this);
        mBinding.setLifecycleOwner(this);
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public void subscribeToViewModel() {
        MutableLiveData<List<FamilyInfo>> mutableLiveDataB = qh().B();
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        mutableLiveDataB.observe(this, new Observer() { // from class: com.tplink.iot.view.home.message.a0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NotificationDeviceManagementActivity.subscribeToViewModel$lambda$1(anonymousClass1, obj);
            }
        });
    }
}

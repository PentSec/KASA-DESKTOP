package com.tplink.iot.view.home.message;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tplink.iot.adapter.notification.NotDisturbDeviceApplyAdapter;
import com.tplink.iot.base.BaseKtActivity;
import com.tplink.iot.databinding.ActivityNotDisturbExcludeDeviceListBinding;
import com.tplink.iot.viewmodel.notification.NotDisturbViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: NotDisturbExcludeDeviceListActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b#\u0010$J\u0016\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002J\b\u0010\n\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0014J\u0012\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/tplink/iot/view/home/message/NotDisturbExcludeDeviceListActivity;", "Lcom/tplink/iot/base/BaseKtActivity;", "Lcom/tplink/iot/databinding/ActivityNotDisturbExcludeDeviceListBinding;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/adapter/notification/NotDisturbDeviceApplyAdapter$a;", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "deviceList", "Lpf0/j;", "nh", "mh", "jh", "setupDataBinding", "", "getLayoutId", "initView", "subscribeToViewModel", "onResume", "Landroid/view/View;", "v", "onClick", "", "deviceId", "F0", "c", "Ljava/util/List;", "getMDeviceList", "()Ljava/util/List;", "mDeviceList", "Lcom/tplink/iot/viewmodel/notification/NotDisturbViewModel;", "d", "Lpf0/f;", "ih", "()Lcom/tplink/iot/viewmodel/notification/NotDisturbViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NotDisturbExcludeDeviceListActivity extends BaseKtActivity<ActivityNotDisturbExcludeDeviceListBinding> implements View.OnClickListener, NotDisturbDeviceApplyAdapter.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f50815e = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<BaseALIoTDevice> mDeviceList = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<NotDisturbViewModel>() { // from class: com.tplink.iot.view.home.message.NotDisturbExcludeDeviceListActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final NotDisturbViewModel invoke() {
            return (NotDisturbViewModel) new ViewModelProvider(this.this$0).get(NotDisturbViewModel.class);
        }
    });

    private final NotDisturbViewModel ih() {
        return (NotDisturbViewModel) this.mViewModel.getValue();
    }

    private final void jh() {
        gotoActivity(NotDisturbAddDeviceActivity.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kh(NotDisturbExcludeDeviceListActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.jh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void mh() {
        this.mDeviceList.clear();
        List<BaseALIoTDevice> value = ih().w().getValue();
        if (value != null) {
            for (BaseALIoTDevice baseALIoTDevice : value) {
                NotDisturbViewModel notDisturbViewModelIh = ih();
                String deviceId = baseALIoTDevice.getDeviceId();
                kotlin.jvm.internal.j.g(deviceId, "device.deviceId");
                if (notDisturbViewModelIh.I(deviceId)) {
                    this.mDeviceList.add(baseALIoTDevice);
                }
            }
        }
        nh(this.mDeviceList);
    }

    private final void nh(List<BaseALIoTDevice> list) {
        ActivityNotDisturbExcludeDeviceListBinding mBinding = getMBinding();
        mBinding.f28463e.setVisibility(0);
        mBinding.f28463e.setLayoutManager(new LinearLayoutManager(this));
        NotDisturbDeviceApplyAdapter notDisturbDeviceApplyAdapter = new NotDisturbDeviceApplyAdapter(R.layout.item_notification_not_disturb_exclude_device_apply, ih(), this);
        mBinding.f28463e.setAdapter(notDisturbDeviceApplyAdapter);
        notDisturbDeviceApplyAdapter.o0(list);
        View footerView = LayoutInflater.from(this).inflate(R.layout.item_notification_not_disturb_exclude_device_apply_footer_add, (ViewGroup) null);
        kotlin.jvm.internal.j.g(footerView, "footerView");
        BaseQuickAdapter.m0(notDisturbDeviceApplyAdapter, footerView, 0, 0, 6, null);
        LinearLayout linearLayoutC = notDisturbDeviceApplyAdapter.C();
        if (linearLayoutC != null) {
            linearLayoutC.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.home.message.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NotDisturbExcludeDeviceListActivity.oh(this.f50902a, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(NotDisturbExcludeDeviceListActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.jh();
    }

    @Override // com.tplink.iot.adapter.notification.NotDisturbDeviceApplyAdapter.a
    public void F0(String deviceId) {
        kotlin.jvm.internal.j.h(deviceId, "deviceId");
        ih().J(deviceId);
        mh();
    }

    @Override // com.tplink.iot.base.BaseKtActivity
    public int getLayoutId() {
        return R.layout.activity_not_disturb_exclude_device_list;
    }

    @Override // com.tplink.iot.base.BaseKtActivity
    public void initView() {
        com.tplink.iot.view.quicksetup.base.j.P(this, getMBinding().f28462d);
        ActivityNotDisturbExcludeDeviceListBinding mBinding = getMBinding();
        mBinding.f28463e.setVisibility(0);
        mBinding.f28463e.setLayoutManager(new LinearLayoutManager(this));
        NotDisturbDeviceApplyAdapter notDisturbDeviceApplyAdapter = new NotDisturbDeviceApplyAdapter(R.layout.item_notification_not_disturb_exclude_device_apply, ih(), this);
        mBinding.f28463e.setAdapter(notDisturbDeviceApplyAdapter);
        notDisturbDeviceApplyAdapter.o0(this.mDeviceList);
        View footerView = LayoutInflater.from(this).inflate(R.layout.item_notification_not_disturb_exclude_device_apply_footer_add, (ViewGroup) null);
        kotlin.jvm.internal.j.g(footerView, "footerView");
        BaseQuickAdapter.m0(notDisturbDeviceApplyAdapter, footerView, 0, 0, 6, null);
        LinearLayout linearLayoutC = notDisturbDeviceApplyAdapter.C();
        if (linearLayoutC != null) {
            linearLayoutC.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.home.message.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NotDisturbExcludeDeviceListActivity.kh(this.f50891a, view);
                }
            });
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_back) {
            onBackPressed();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.iv_add) {
            jh();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        mh();
    }

    @Override // com.tplink.iot.base.BaseKtActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        getMBinding().d(this);
    }

    @Override // com.tplink.iot.base.BaseKtActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveDataW = ih().w();
        final yf0.l<List<? extends BaseALIoTDevice>, pf0.j> lVar = new yf0.l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.view.home.message.NotDisturbExcludeDeviceListActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends BaseALIoTDevice> list) {
                NotDisturbExcludeDeviceListActivity.this.mh();
            }
        };
        mediatorLiveDataW.observe(this, new Observer() { // from class: com.tplink.iot.view.home.message.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NotDisturbExcludeDeviceListActivity.lh(lVar, obj);
            }
        });
    }
}

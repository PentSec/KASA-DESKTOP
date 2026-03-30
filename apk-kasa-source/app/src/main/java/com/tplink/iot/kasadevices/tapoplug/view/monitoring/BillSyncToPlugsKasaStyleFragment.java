package com.tplink.iot.kasadevices.tapoplug.view.monitoring;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.gms.common.util.CollectionUtils;
import com.tplink.iot.databinding.FragmentBillSyncToPlugsKasaStyleBinding;
import com.tplink.iot.view.iotplug.energymonitor.adapter.SyncPlugItemBean;
import com.tplink.iot.view.iotplug.energymonitor.adapter.SyncToOthersAdapter;
import com.tplink.iot.view.iotplug.energymonitor.bill.BillSettingViewModel;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: BillSyncToPlugsKasaStyleFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001>B\u000f\u0012\u0006\u0010;\u001a\u00020\u001d¢\u0006\u0004\b<\u0010=J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0016\u0010\u000f\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H\u0002J\u001a\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J\b\u0010\u0017\u001a\u00020\u0004H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016J\u0012\u0010\u001b\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u001c\u001a\u00020\u0004H\u0016R\u0017\u0010\"\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001b\u0010(\u001a\u00020#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00070)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b0\u0010%\u001a\u0004\b1\u00102R\"\u0010:\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006?"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/BillSyncToPlugsKasaStyleFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentBillSyncToPlugsKasaStyleBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "td", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "devices", "Lcom/tplink/iot/view/iotplug/energymonitor/adapter/d;", "pd", "", "isReSync", "Ad", "data", "qd", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "", "getLayoutId", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "v", "onClick", "onStop", "", "g", "Ljava/lang/String;", "getMDeviceIdMD5", "()Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillSettingViewModel;", "i", "Lpf0/f;", "sd", "()Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillSettingViewModel;", "mViewModel", "", "k", "Ljava/util/List;", "getPlugList", "()Ljava/util/List;", "plugList", "Lcom/tplink/iot/view/iotplug/energymonitor/adapter/SyncToOthersAdapter;", "o", "rd", "()Lcom/tplink/iot/view/iotplug/energymonitor/adapter/SyncToOthersAdapter;", "mAdapter", "p", "Z", "getSyncComplete", "()Z", "setSyncComplete", "(Z)V", "syncComplete", "deviceIdMD5", "<init>", "(Ljava/lang/String;)V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BillSyncToPlugsKasaStyleFragment extends BaseBottomSheetFragment<FragmentBillSyncToPlugsKasaStyleBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String mDeviceIdMD5;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final List<BaseALIoTDevice> plugList;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mAdapter;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean syncComplete;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f45206q;

    /* JADX INFO: compiled from: BillSyncToPlugsKasaStyleFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¨\u0006\u0007"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/BillSyncToPlugsKasaStyleFragment$a;", "", "", "Lcom/tplink/iot/view/iotplug/energymonitor/adapter/d;", "devices", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(List<SyncPlugItemBean> list);
    }

    /* JADX INFO: compiled from: BillSyncToPlugsKasaStyleFragment.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/kasadevices/tapoplug/view/monitoring/BillSyncToPlugsKasaStyleFragment$b", "Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/BillSyncToPlugsKasaStyleFragment$a;", "", "Lcom/tplink/iot/view/iotplug/energymonitor/adapter/d;", "devices", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements a {
        b() {
        }

        @Override // com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillSyncToPlugsKasaStyleFragment.a
        public void a(List<SyncPlugItemBean> devices) {
            boolean z11;
            kotlin.jvm.internal.j.h(devices, "devices");
            Iterator<SyncPlugItemBean> it = devices.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z11 = true;
                    break;
                } else if (it.next().getIsChecked()) {
                    z11 = false;
                    break;
                }
            }
            BillSyncToPlugsKasaStyleFragment.kd(BillSyncToPlugsKasaStyleFragment.this).f31407b.setEnabled(!z11);
        }
    }

    public BillSyncToPlugsKasaStyleFragment(String deviceIdMD5) {
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        this.f45206q = new LinkedHashMap();
        this.mDeviceIdMD5 = deviceIdMD5;
        this.mViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.m.b(BillSettingViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillSyncToPlugsKasaStyleFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ViewModelStore invoke() {
                FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
                kotlin.jvm.internal.j.d(fragmentActivityRequireActivity, "requireActivity()");
                ViewModelStore viewModelStore = fragmentActivityRequireActivity.getViewModelStore();
                kotlin.jvm.internal.j.d(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillSyncToPlugsKasaStyleFragment$special$$inlined$activityViewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ViewModelProvider.Factory invoke() {
                FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
                kotlin.jvm.internal.j.d(fragmentActivityRequireActivity, "requireActivity()");
                ViewModelProvider.Factory defaultViewModelProviderFactory = fragmentActivityRequireActivity.getDefaultViewModelProviderFactory();
                kotlin.jvm.internal.j.d(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
        this.plugList = new ArrayList();
        this.mAdapter = kotlin.b.b(new yf0.a<SyncToOthersAdapter>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillSyncToPlugsKasaStyleFragment$mAdapter$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final SyncToOthersAdapter invoke() {
                Context contextRequireContext = this.this$0.requireContext();
                kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
                return new SyncToOthersAdapter(contextRequireContext);
            }
        });
    }

    private final void Ad(boolean z11) {
        List<SyncPlugItemBean> listN = z11 ? rd().n() : rd().o();
        if (z11) {
            this.syncComplete = false;
        }
        if (!listN.isEmpty()) {
            uo.i.Z(this.mDeviceIdMD5);
            sd().j0(listN);
        }
    }

    public static final /* synthetic */ FragmentBillSyncToPlugsKasaStyleBinding kd(BillSyncToPlugsKasaStyleFragment billSyncToPlugsKasaStyleFragment) {
        return billSyncToPlugsKasaStyleFragment.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<SyncPlugItemBean> pd(List<? extends BaseALIoTDevice> devices) {
        if (CollectionUtils.isEmpty(devices)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<? extends BaseALIoTDevice> it = devices.iterator();
        while (it.hasNext()) {
            arrayList.add(new SyncPlugItemBean(it.next(), !r3.isDeviceOffLine(), 0, 4, null));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qd(List<SyncPlugItemBean> list) {
        boolean z11 = false;
        if (list.get(0).getStatus() == 3) {
            getMBinding().f31410e.setText(R.string.select_plugs_to_sync_to);
            getMBinding().f31406a.setVisibility(8);
            getMBinding().f31407b.setText(R.string.common_sync);
            getMBinding().f31407b.setVisibility(0);
            Iterator<SyncPlugItemBean> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next().getIsChecked()) {
                        break;
                    }
                } else {
                    z11 = true;
                    break;
                }
            }
            getMBinding().f31407b.setEnabled(!z11);
            return;
        }
        int i11 = 0;
        boolean z12 = false;
        boolean z13 = false;
        for (SyncPlugItemBean syncPlugItemBean : list) {
            if (syncPlugItemBean.getStatus() == 1) {
                z12 = true;
            }
            if (syncPlugItemBean.getStatus() == 2) {
                i11++;
                z13 = true;
            }
        }
        boolean z14 = i11 == list.size();
        if (z12) {
            getMBinding().f31407b.setVisibility(8);
            getMBinding().f31406a.setVisibility(8);
            getMBinding().f31410e.setText(R.string.syncing);
        } else {
            if (!z13) {
                getMBinding().f31407b.setVisibility(8);
                getMBinding().f31406a.setVisibility(0);
                getMBinding().f31410e.setText(R.string.sync_complete);
                this.syncComplete = true;
                return;
            }
            getMBinding().f31407b.setVisibility(0);
            getMBinding().f31406a.setVisibility(0);
            getMBinding().f31407b.setText(getString(R.string.re_sync_failed_devices));
            getMBinding().f31407b.setEnabled(true);
            if (z14) {
                getMBinding().f31410e.setText(R.string.sync_failed);
            } else {
                getMBinding().f31410e.setText(R.string.part_of_sync_failed);
            }
            this.syncComplete = true;
        }
    }

    private final void td() {
        LiveData<List<BaseALIoTDevice>> liveDataI = sd().I();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<List<? extends BaseALIoTDevice>, pf0.j> lVar = new yf0.l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillSyncToPlugsKasaStyleFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends BaseALIoTDevice> it) {
                if (this.this$0.sd().R().getValue() == null) {
                    MutableLiveData<List<SyncPlugItemBean>> mutableLiveDataR = this.this$0.sd().R();
                    BillSyncToPlugsKasaStyleFragment billSyncToPlugsKasaStyleFragment = this.this$0;
                    kotlin.jvm.internal.j.g(it, "it");
                    mutableLiveDataR.setValue(billSyncToPlugsKasaStyleFragment.pd(it));
                }
            }
        };
        liveDataI.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.g0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillSyncToPlugsKasaStyleFragment.ud(lVar, obj);
            }
        });
        MutableLiveData<List<SyncPlugItemBean>> mutableLiveDataR = sd().R();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final yf0.l<List<? extends SyncPlugItemBean>, pf0.j> lVar2 = new yf0.l<List<? extends SyncPlugItemBean>, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillSyncToPlugsKasaStyleFragment$subscribeToViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends SyncPlugItemBean> list) {
                invoke2((List<SyncPlugItemBean>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<SyncPlugItemBean> list) {
                if (list != null) {
                    BillSyncToPlugsKasaStyleFragment billSyncToPlugsKasaStyleFragment = this.this$0;
                    billSyncToPlugsKasaStyleFragment.qd(list);
                    billSyncToPlugsKasaStyleFragment.rd().u(list);
                }
            }
        };
        mutableLiveDataR.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.h0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillSyncToPlugsKasaStyleFragment.yd(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ud(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f45206q.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_bill_sync_to_plugs_kasa_style;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(true).noDim(false).skipCollapsed(true).topRoundCorner(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        FragmentBillSyncToPlugsKasaStyleBinding mBinding = getMBinding();
        mBinding.f31408c.setOnClickListener(this);
        mBinding.f31407b.setOnClickListener(this);
        mBinding.f31406a.setOnClickListener(this);
        mBinding.f31409d.setLayoutManager(new LinearLayoutManager(requireContext()));
        mBinding.f31409d.setAdapter(rd());
        rd().s(new b());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_close) {
            dismiss();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_sync) {
            Ad(kotlin.jvm.internal.j.c(getMBinding().f31407b.getText(), getString(R.string.re_sync_failed_devices)));
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_ok) {
            this.syncComplete = true;
            dismiss();
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        if (this.syncComplete) {
            sd().R().setValue(null);
        }
        super.onStop();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        td();
    }

    public final SyncToOthersAdapter rd() {
        return (SyncToOthersAdapter) this.mAdapter.getValue();
    }

    public final BillSettingViewModel sd() {
        return (BillSettingViewModel) this.mViewModel.getValue();
    }
}

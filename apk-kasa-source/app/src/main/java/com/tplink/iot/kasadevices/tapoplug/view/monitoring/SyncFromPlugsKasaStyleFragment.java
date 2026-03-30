package com.tplink.iot.kasadevices.tapoplug.view.monitoring;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.gms.common.util.CollectionUtils;
import com.tplink.iot.databinding.FragmentBillSyncToPlugsKasaStyleBinding;
import com.tplink.iot.view.iotplug.energymonitor.adapter.ConfiguredPlugAdapter;
import com.tplink.iot.view.iotplug.energymonitor.adapter.ConfiguredPlugItemBean;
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
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* JADX INFO: compiled from: SyncFromPlugsKasaStyleFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010(\u001a\u00020\u0017¢\u0006\u0004\b)\u0010*J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\u001a\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u0004H\u0016J\u0012\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016R\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\"\u001a\u00020\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001b\u0010'\u001a\u00020#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010&¨\u0006+"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/SyncFromPlugsKasaStyleFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentBillSyncToPlugsKasaStyleBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "pd", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "devices", "Lcom/tplink/iot/view/iotplug/energymonitor/adapter/c;", "gd", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "", "getLayoutId", "initView", "v", "onClick", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "", "g", "Ljava/lang/String;", "getMDeviceIdMD5", "()Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillSettingViewModel;", "i", "Lpf0/f;", "kd", "()Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillSettingViewModel;", "mViewModel", "Lcom/tplink/iot/view/iotplug/energymonitor/adapter/ConfiguredPlugAdapter;", "k", "jd", "()Lcom/tplink/iot/view/iotplug/energymonitor/adapter/ConfiguredPlugAdapter;", "mAdapter", "deviceIdMD5", "<init>", "(Ljava/lang/String;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SyncFromPlugsKasaStyleFragment extends BaseBottomSheetFragment<FragmentBillSyncToPlugsKasaStyleBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String mDeviceIdMD5;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mAdapter;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f45274o;

    public SyncFromPlugsKasaStyleFragment(String deviceIdMD5) {
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        this.f45274o = new LinkedHashMap();
        this.mDeviceIdMD5 = deviceIdMD5;
        this.mViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.m.b(BillSettingViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.SyncFromPlugsKasaStyleFragment$special$$inlined$activityViewModels$default$1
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
        }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.SyncFromPlugsKasaStyleFragment$special$$inlined$activityViewModels$default$2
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
        this.mAdapter = kotlin.b.b(new yf0.a<ConfiguredPlugAdapter>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.SyncFromPlugsKasaStyleFragment$mAdapter$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ConfiguredPlugAdapter invoke() {
                Context contextRequireContext = this.this$0.requireContext();
                kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
                return new ConfiguredPlugAdapter(contextRequireContext);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ConfiguredPlugItemBean> gd(List<? extends BaseALIoTDevice> devices) {
        if (CollectionUtils.isEmpty(devices)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<? extends BaseALIoTDevice> it = devices.iterator();
        while (it.hasNext()) {
            arrayList.add(new ConfiguredPlugItemBean(it.next(), false));
        }
        return arrayList;
    }

    private final void pd() {
        MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveDataQ = kd().Q();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<List<? extends BaseALIoTDevice>, pf0.j> lVar = new yf0.l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.SyncFromPlugsKasaStyleFragment$subscribeToViewModel$1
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
                ConfiguredPlugAdapter configuredPlugAdapterJd = this.this$0.jd();
                SyncFromPlugsKasaStyleFragment syncFromPlugsKasaStyleFragment = this.this$0;
                kotlin.jvm.internal.j.g(list, "list");
                configuredPlugAdapterJd.u(syncFromPlugsKasaStyleFragment.gd(SequencesKt___SequencesKt.s(SequencesKt___SequencesKt.k(CollectionsKt___CollectionsKt.F(list), new yf0.l<BaseALIoTDevice, Boolean>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.SyncFromPlugsKasaStyleFragment$subscribeToViewModel$1.1
                    @Override // yf0.l
                    public final Boolean invoke(BaseALIoTDevice it) {
                        kotlin.jvm.internal.j.h(it, "it");
                        return Boolean.valueOf(!it.isDeviceOffLine());
                    }
                }))));
            }
        };
        mediatorLiveDataQ.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.b2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SyncFromPlugsKasaStyleFragment.qd(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f45274o.clear();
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
        mBinding.f31410e.setText(R.string.sync_to_plugs_already_configured);
        mBinding.f31407b.setText(R.string.action_confirm);
        mBinding.f31409d.setLayoutManager(new LinearLayoutManager(requireContext()));
        mBinding.f31409d.setAdapter(jd());
    }

    public final ConfiguredPlugAdapter jd() {
        return (ConfiguredPlugAdapter) this.mAdapter.getValue();
    }

    public final BillSettingViewModel kd() {
        return (BillSettingViewModel) this.mViewModel.getValue();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_close) {
            dismiss();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_sync) {
            String strO = jd().o();
            if (strO != null) {
                if (kd().p0(strO)) {
                    uo.i.Q(this.mDeviceIdMD5);
                    FragmentActivity activity = getActivity();
                    if (activity != null) {
                        com.tplink.libbaseui.base.utils.f0.w(activity);
                    }
                } else {
                    uo.i.R(this.mDeviceIdMD5);
                }
            }
            dismiss();
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        pd();
    }
}

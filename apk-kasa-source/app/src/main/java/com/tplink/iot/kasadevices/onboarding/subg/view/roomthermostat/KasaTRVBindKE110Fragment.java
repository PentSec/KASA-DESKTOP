package com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.FragmentKasaTrvBindKe110Binding;
import com.tplink.iot.devices.trv.viewmodel.TRVTemperatureCorrectionViewModel;
import com.tplink.iot.kasadevices.onboarding.subg.adapter.PickerDeviceAdapter;
import com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment;
import com.tplink.iot.mfa.accountsetting.view.turnonoff.TPRefreshableButtonFullScreenWidth;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtapoiotapi.repository.child.TRVRepository;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.BoundTRVInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TemperatureCorrectionBean;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.t;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: KasaTRVBindKE110Fragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b-\u0010.J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016J\u001a\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\u0006\u0010\u0015\u001a\u00020\u0005J\u0012\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0010H\u0016J\u0012\u0010\u001a\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u001b\u001a\u00020\u0005H\u0016J\u0012\u0010\u001c\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/view/roomthermostat/KasaTRVBindKE110Fragment;", "Lcom/tplink/iot/kasadevices/onboarding/subg/view/base/KasaSubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentKasaTrvBindKe110Binding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGBaseViewModel;", "Lcom/tplink/iot/kasadevices/onboarding/subg/adapter/PickerDeviceAdapter$b;", "Lpf0/j;", "Ke", "je", "pe", "ve", "", "throwable", "re", "", "getLayoutId", "gd", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "initView", "v", "onClick", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "q4", "y", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tplink/iot/kasadevices/onboarding/subg/adapter/PickerDeviceAdapter;", "e", "Lcom/tplink/iot/kasadevices/onboarding/subg/adapter/PickerDeviceAdapter;", "pickerDeviceAdapter", "", "f", "Ljava/lang/String;", "mSelectedId", "g", "mParentDeviceIdMd5", "Lcom/tplink/iot/devices/trv/viewmodel/TRVTemperatureCorrectionViewModel;", "i", "Lpf0/f;", "ne", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVTemperatureCorrectionViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVBindKE110Fragment extends KasaSubGBaseFragment<FragmentKasaTrvBindKe110Binding, SubGBaseViewModel> implements PickerDeviceAdapter.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private PickerDeviceAdapter pickerDeviceAdapter;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f44712k = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String mSelectedId = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String mParentDeviceIdMd5 = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVTemperatureCorrectionViewModel>() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.KasaTRVBindKE110Fragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVTemperatureCorrectionViewModel invoke() {
            KasaTRVBindKE110Fragment kasaTRVBindKE110Fragment = this.this$0;
            String strP0 = ((KasaSubGBaseFragment) kasaTRVBindKE110Fragment).f44597d.P0();
            kotlin.jvm.internal.j.g(strP0, "subGViewModel.realChildDeviceIdMD5");
            FragmentActivity fragmentActivityRequireActivity = kasaTRVBindKE110Fragment.requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
            return (TRVTemperatureCorrectionViewModel) ((AndroidViewModel) new ViewModelProvider(fragmentActivityRequireActivity, new IoTViewModelFactory(kasaTRVBindKE110Fragment.requireActivity(), strP0)).get(TRVTemperatureCorrectionViewModel.class));
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final void De(KasaTRVBindKE110Fragment this$0, BaseALIoTDevice baseALIoTDevice) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        f0.j();
        String deviceId = baseALIoTDevice.getDeviceId();
        kotlin.jvm.internal.j.g(deviceId, "baseALIoTDevice.deviceId");
        this$0.mSelectedId = deviceId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fe(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Ke() {
        MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveDataF = ne().F();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final l<List<? extends BaseALIoTDevice>, pf0.j> lVar = new l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.KasaTRVBindKE110Fragment$subscribeToViewModel$1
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
                PickerDeviceAdapter pickerDeviceAdapter = this.this$0.pickerDeviceAdapter;
                if (pickerDeviceAdapter == null) {
                    kotlin.jvm.internal.j.y("pickerDeviceAdapter");
                    pickerDeviceAdapter = null;
                }
                pickerDeviceAdapter.v(list, "", this.this$0.mParentDeviceIdMd5);
            }
        };
        mediatorLiveDataF.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVBindKE110Fragment.Le(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Le(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void je() {
        ze0.a aVarL = ne().T(new TemperatureCorrectionBean(true, 0, this.mSelectedId, true)).u(bf0.a.a()).l(new df0.a() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.e
            @Override // df0.a
            public final void run() {
                KasaTRVBindKE110Fragment.le(this.f44722a);
            }
        });
        final l<Throwable, pf0.j> lVar = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.KasaTRVBindKE110Fragment$bindDevice$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                ((FragmentKasaTrvBindKe110Binding) ((KasaSubGBaseFragment) this.this$0).f44594a).f33248a.f();
                f0.A(this.this$0.getActivity(), R.string.ke110_ob_trv_bind_failed_toast);
                TextView textView = ((FragmentKasaTrvBindKe110Binding) ((KasaSubGBaseFragment) this.this$0).f44594a).f33249b;
                kotlin.jvm.internal.j.g(textView, "binding.buttonSkip");
                textView.setVisibility(0);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.f
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVBindKE110Fragment.me(lVar, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void le(KasaTRVBindKE110Fragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.pe();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void me(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final TRVTemperatureCorrectionViewModel ne() {
        return (TRVTemperatureCorrectionViewModel) this.mViewModel.getValue();
    }

    private final void pe() {
        Vc(KasaTRVSetupDoneFragment.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void re(Throwable th2) {
        if (t.s(th2.getMessage(), "Max Trvs", false, 2, null)) {
            new TPMaterialDialogV2.Builder(getContext()).setMessage(R.string.ke110_bind_trv_reached_maximum_dialog).o(R.string.common_ok, R.color.common_iot_main_blue, null).setCancelable(true).c(true).show();
        } else {
            f0.A(getActivity(), R.string.common_operation_failed);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ve() {
        PickerDeviceAdapter pickerDeviceAdapter = this.pickerDeviceAdapter;
        if (pickerDeviceAdapter == null) {
            kotlin.jvm.internal.j.y("pickerDeviceAdapter");
            pickerDeviceAdapter = null;
        }
        pickerDeviceAdapter.x(pickerDeviceAdapter.getLastSelectDeviceId());
        pickerDeviceAdapter.v(ne().F().getValue(), pickerDeviceAdapter.getLastSelectDeviceId(), this.mParentDeviceIdMd5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t xe(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    public void _$_clearFindViewByIdCache() {
        this.f44712k.clear();
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public SubGBaseViewModel gd() {
        return (SubGBaseViewModel) new ViewModelProvider(this).get(SubGBaseViewModel.class);
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_trv_bind_ke110;
    }

    public final void initView() {
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        PickerDeviceAdapter pickerDeviceAdapter = new PickerDeviceAdapter(contextRequireContext);
        pickerDeviceAdapter.w(this);
        pickerDeviceAdapter.setHasStableIds(true);
        this.pickerDeviceAdapter = pickerDeviceAdapter;
        RecyclerView recyclerView = ((FragmentKasaTrvBindKe110Binding) this.f44594a).f33252e;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        PickerDeviceAdapter pickerDeviceAdapter2 = this.pickerDeviceAdapter;
        if (pickerDeviceAdapter2 == null) {
            kotlin.jvm.internal.j.y("pickerDeviceAdapter");
            pickerDeviceAdapter2 = null;
        }
        recyclerView.setAdapter(pickerDeviceAdapter2);
        ((FragmentKasaTrvBindKe110Binding) this.f44594a).f33248a.setEnabled(this.mSelectedId.length() > 0);
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.button_bind) {
            ((FragmentKasaTrvBindKe110Binding) this.f44594a).f33248a.e();
            TextView textView = ((FragmentKasaTrvBindKe110Binding) this.f44594a).f33249b;
            kotlin.jvm.internal.j.g(textView, "binding.buttonSkip");
            textView.setVisibility(8);
            je();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.button_skip) {
            pe();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.image_nav_back) {
            this.f44597d.z2(TDPDefine.TDP_SERVER_PORT);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        ((FragmentKasaTrvBindKe110Binding) this.f44594a).d(this);
        BaseALIoTDevice mParentDevice = ne().getMParentDevice();
        String deviceIdMD5 = mParentDevice != null ? mParentDevice.getDeviceIdMD5() : null;
        if (deviceIdMD5 == null) {
            deviceIdMD5 = "";
        }
        this.mParentDeviceIdMd5 = deviceIdMD5;
        initView();
        Ke();
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.adapter.PickerDeviceAdapter.b
    public void q4(final BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return;
        }
        f0.w(requireActivity());
        q<BoundTRVInfo> qVarH6 = ((TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), TRVRepository.class)).H6();
        final KasaTRVBindKE110Fragment$onUsefulItemClick$1 kasaTRVBindKE110Fragment$onUsefulItemClick$1 = new l<BoundTRVInfo, ze0.t<? extends Boolean>>() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.KasaTRVBindKE110Fragment$onUsefulItemClick$1
            @Override // yf0.l
            public final ze0.t<? extends Boolean> invoke(BoundTRVInfo boundInfo) {
                kotlin.jvm.internal.j.h(boundInfo, "boundInfo");
                List<String> boundDeviceList = boundInfo.getBoundDeviceList();
                return (boundDeviceList != null ? boundDeviceList.size() : 0) >= 12 ? q.L(new Exception("Max Trvs")) : q.h0(Boolean.TRUE);
            }
        };
        q qVarB = qVarH6.P(new df0.l() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return KasaTRVBindKE110Fragment.xe(kasaTRVBindKE110Fragment$onUsefulItemClick$1, obj);
            }
        }).o0(bf0.a.a()).B(new df0.a() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.h
            @Override // df0.a
            public final void run() {
                KasaTRVBindKE110Fragment.De(this.f44725a, baseALIoTDevice);
            }
        });
        final l<Throwable, pf0.j> lVar = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.KasaTRVBindKE110Fragment$onUsefulItemClick$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable throwable) {
                kotlin.jvm.internal.j.h(throwable, "throwable");
                f0.j();
                this.this$0.re(throwable);
                this.this$0.ve();
            }
        };
        qVarB.E(new df0.g() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.i
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVBindKE110Fragment.Fe(lVar, obj);
            }
        }).L0();
        TPRefreshableButtonFullScreenWidth tPRefreshableButtonFullScreenWidth = ((FragmentKasaTrvBindKe110Binding) this.f44594a).f33248a;
        PickerDeviceAdapter pickerDeviceAdapter = this.pickerDeviceAdapter;
        if (pickerDeviceAdapter == null) {
            kotlin.jvm.internal.j.y("pickerDeviceAdapter");
            pickerDeviceAdapter = null;
        }
        tPRefreshableButtonFullScreenWidth.setEnabled(pickerDeviceAdapter.getSelectDeviceId().length() > 0);
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.adapter.PickerDeviceAdapter.b
    public void V(BaseALIoTDevice baseALIoTDevice) {
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.adapter.PickerDeviceAdapter.b
    public void y() {
    }
}

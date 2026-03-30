package com.tplink.iot.devicefeature.firmware.errorstatus;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.Utils.extension.u;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.databinding.FragmentSubgQsFirmwareRestartGuideBinding;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplinkra.db.android.model.Device;
import df0.g;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import pf0.j;
import vv.f;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: RestartGuideCheckFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001(B\u0007¢\u0006\u0004\b%\u0010&J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\u000b\u001a\u00020\u0004H\u0016J\u0012\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u0014\u0010\u0015\u001a\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0013R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006)"}, d2 = {"Lcom/tplink/iot/devicefeature/firmware/errorstatus/RestartGuideCheckFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentSubgQsFirmwareRestartGuideBinding;", "Lvv/f;", "Lpf0/j;", "ud", "pd", "yd", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "initView", "Landroid/view/View;", "v", "onClick", "", "getLayoutId", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Lkotlin/Function0;", "callback", "td", "", "g", "Ljava/lang/String;", "mDeviceIdMD5", "i", "mDeviceModel", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/RestartGuideCheckViewModel;", "k", "Lpf0/f;", "rd", "()Lcom/tplink/iot/devicefeature/firmware/errorstatus/RestartGuideCheckViewModel;", "mViewModel", "o", "Lyf0/a;", "mCheckSuccessCallback", "<init>", "()V", "q", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RestartGuideCheckFragment extends BaseBottomSheetFragment<FragmentSubgQsFirmwareRestartGuideBinding> implements f {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private yf0.a<j> mCheckSuccessCallback;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f39410p = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String mDeviceModel = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<RestartGuideCheckViewModel>() { // from class: com.tplink.iot.devicefeature.firmware.errorstatus.RestartGuideCheckFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final RestartGuideCheckViewModel invoke() {
            RestartGuideCheckFragment restartGuideCheckFragment = this.this$0;
            return (RestartGuideCheckViewModel) ((AndroidViewModel) new ViewModelProvider(restartGuideCheckFragment, new IoTViewModelFactory(restartGuideCheckFragment, restartGuideCheckFragment.mDeviceIdMD5)).get(RestartGuideCheckViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.devicefeature.firmware.errorstatus.RestartGuideCheckFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RestartGuideCheckFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0007R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/devicefeature/firmware/errorstatus/RestartGuideCheckFragment$a;", "", "", "deviceIdMD5", Device.DEVICE_MODEL, "Lcom/tplink/iot/devicefeature/firmware/errorstatus/RestartGuideCheckFragment;", "a", "TAG", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final RestartGuideCheckFragment a(String deviceIdMD5, String deviceModel) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            kotlin.jvm.internal.j.h(deviceModel, "deviceModel");
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            bundle.putString("device_model", deviceModel);
            RestartGuideCheckFragment restartGuideCheckFragment = new RestartGuideCheckFragment();
            restartGuideCheckFragment.setArguments(bundle);
            return restartGuideCheckFragment;
        }

        private Companion() {
        }
    }

    private final void pd() {
        getMBinding().f35493a.g();
        q<FirmwareDownloadState> qVarO0 = rd().o().o0(bf0.a.a());
        final l<FirmwareDownloadState, j> lVar = new l<FirmwareDownloadState, j>() { // from class: com.tplink.iot.devicefeature.firmware.errorstatus.RestartGuideCheckFragment$checkFirmwareDownloadState$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ j invoke(FirmwareDownloadState firmwareDownloadState) {
                invoke2(firmwareDownloadState);
                return j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FirmwareDownloadState firmwareDownloadState) {
                this.this$0.getMBinding().f35493a.h();
                if (FirmwareErrorStatusUtils.b(firmwareDownloadState)) {
                    this.this$0.yd();
                    return;
                }
                yf0.a aVar = this.this$0.mCheckSuccessCallback;
                if (aVar != null) {
                    aVar.invoke();
                }
                this.this$0.dismissAllowingStateLoss();
            }
        };
        qVarO0.G(new g() { // from class: com.tplink.iot.devicefeature.firmware.errorstatus.e
            @Override // df0.g
            public final void accept(Object obj) {
                RestartGuideCheckFragment.qd(lVar, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qd(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final RestartGuideCheckViewModel rd() {
        return (RestartGuideCheckViewModel) this.mViewModel.getValue();
    }

    public static final RestartGuideCheckFragment sd(String str, String str2) {
        return INSTANCE.a(str, str2);
    }

    private final void ud() {
        getChildFragmentManager().beginTransaction().add(R.id.fragment_container, FirmwareErrorStatusUtils.a(this.mDeviceModel, false), (String) null).commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void yd() {
        Context context = getContext();
        if (context != null) {
            com.tplink.iot.Utils.extension.l.I(context, new l<u, j>() { // from class: com.tplink.iot.devicefeature.firmware.errorstatus.RestartGuideCheckFragment$showMakeSureHaveRestartDeviceDialog$1
                @Override // yf0.l
                public /* bridge */ /* synthetic */ j invoke(u uVar) {
                    invoke2(uVar);
                    return j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(u showTPMaterialDialogV3) {
                    kotlin.jvm.internal.j.h(showTPMaterialDialogV3, "$this$showTPMaterialDialogV3");
                    showTPMaterialDialogV3.l(R.string.make_sure_restart_device);
                    u.j(showTPMaterialDialogV3, R.string.common_ok, showTPMaterialDialogV3.getBtnColorBlue(), null, 4, null);
                }
            });
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f39410p.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_subg_qs_firmware_restart_guide;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topRoundCorner(true).fullscreen(true).skipCollapsed(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        FragmentSubgQsFirmwareRestartGuideBinding mBinding = getMBinding();
        mBinding.d(this);
        mBinding.f35495c.setImageResource(R.mipmap.close);
        mBinding.f35496d.setBackgroundColor(0);
        com.tplink.iot.view.quicksetup.base.j.n0(requireActivity(), mBinding.f35497e, this.mDeviceModel);
        ud();
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            dismissAllowingStateLoss();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_restart) {
            pd();
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("device_id_md5") : null;
        if (string == null) {
            string = "";
        }
        this.mDeviceIdMD5 = string;
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString("device_model") : null;
        this.mDeviceModel = string2 != null ? string2 : "";
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void td(yf0.a<j> callback) {
        kotlin.jvm.internal.j.h(callback, "callback");
        this.mCheckSuccessCallback = callback;
    }
}

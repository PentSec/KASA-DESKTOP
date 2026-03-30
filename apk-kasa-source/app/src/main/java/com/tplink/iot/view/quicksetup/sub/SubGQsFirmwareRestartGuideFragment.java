package com.tplink.iot.view.quicksetup.sub;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.databinding.FragmentSubgQsFirmwareRestartGuideBinding;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusUtils;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SubGQsFirmwareRestartGuideFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u00192\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0016R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/SubGQsFirmwareRestartGuideFragment;", "Lcom/tplink/iot/view/quicksetup/sub/SubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubgQsFirmwareRestartGuideBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGQsFirmwareViewModel;", "Lpf0/j;", "Od", "Ed", "Sd", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "view", "onViewCreated", "v", "onClick", "", "getLayoutId", "Ld", "", "e", "Ljava/lang/String;", "mDeviceIdMD5", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubGQsFirmwareRestartGuideFragment extends SubGBaseFragment<FragmentSubgQsFirmwareRestartGuideBinding, SubGQsFirmwareViewModel> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f56561f = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    private final void Ed() {
        ((FragmentSubgQsFirmwareRestartGuideBinding) this.f56515a).f35493a.g();
        ze0.q<FirmwareDownloadState> qVarO0 = ((SubGQsFirmwareViewModel) this.f56516b).P().o0(bf0.a.a());
        final yf0.l<FirmwareDownloadState, pf0.j> lVar = new yf0.l<FirmwareDownloadState, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.sub.SubGQsFirmwareRestartGuideFragment$checkFirmwareDownloadState$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(FirmwareDownloadState firmwareDownloadState) {
                invoke2(firmwareDownloadState);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FirmwareDownloadState firmwareDownloadState) {
                ((FragmentSubgQsFirmwareRestartGuideBinding) this.this$0.f56515a).f35493a.h();
                if (FirmwareErrorStatusUtils.b(firmwareDownloadState)) {
                    this.this$0.Sd();
                } else {
                    this.this$0.f56518d.z2(TDPDefine.TDP_SERVER_PORT);
                }
            }
        };
        qVarO0.G(new df0.g() { // from class: com.tplink.iot.view.quicksetup.sub.e0
            @Override // df0.g
            public final void accept(Object obj) {
                SubGQsFirmwareRestartGuideFragment.Gd(lVar, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Od() {
        getChildFragmentManager().beginTransaction().add(R.id.fragment_container, FirmwareErrorStatusUtils.a(this.f56518d.J0().value(), false), (String) null).commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Sd() {
        Context context = getContext();
        if (context != null) {
            com.tplink.iot.Utils.extension.l.I(context, new yf0.l<com.tplink.iot.Utils.extension.u, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.sub.SubGQsFirmwareRestartGuideFragment$showMakeSureHaveRestartDeviceDialog$1
                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(com.tplink.iot.Utils.extension.u uVar) {
                    invoke2(uVar);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(com.tplink.iot.Utils.extension.u showTPMaterialDialogV3) {
                    kotlin.jvm.internal.j.h(showTPMaterialDialogV3, "$this$showTPMaterialDialogV3");
                    showTPMaterialDialogV3.l(R.string.make_sure_restart_device);
                    com.tplink.iot.Utils.extension.u.j(showTPMaterialDialogV3, R.string.common_ok, showTPMaterialDialogV3.getBtnColorBlue(), null, 4, null);
                }
            });
        }
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    /* JADX INFO: renamed from: Ld, reason: merged with bridge method [inline-methods] */
    public SubGQsFirmwareViewModel cd() {
        return (SubGQsFirmwareViewModel) new ViewModelProvider(this, new TPBaseDeviceViewModelFactory(this, this.mDeviceIdMD5)).get(SubGQsFirmwareViewModel.class);
    }

    public void _$_clearFindViewByIdCache() {
        this.f56561f.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_subg_qs_firmware_restart_guide;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            this.f56518d.z2(TDPDefine.TDP_SERVER_PORT);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_restart) {
            Ed();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("device_id_md5") : null;
        if (string == null) {
            string = "";
        }
        this.mDeviceIdMD5 = string;
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        Od();
        com.tplink.iot.view.quicksetup.base.j.n0(requireActivity(), ((FragmentSubgQsFirmwareRestartGuideBinding) this.f56515a).f35497e, this.f56518d.J0().value());
    }
}

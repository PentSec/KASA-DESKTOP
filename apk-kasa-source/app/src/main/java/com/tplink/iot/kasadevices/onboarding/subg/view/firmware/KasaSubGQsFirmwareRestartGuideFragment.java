package com.tplink.iot.kasadevices.onboarding.subg.view.firmware;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.Utils.extension.u;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.databinding.FragmentKasaSubgQsFirmwareRestartGuideBinding;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusUtils;
import com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import ze0.q;

/* JADX INFO: compiled from: KasaSubGQsFirmwareRestartGuideFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0016R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/view/firmware/KasaSubGQsFirmwareRestartGuideFragment;", "Lcom/tplink/iot/kasadevices/onboarding/subg/view/base/KasaSubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentKasaSubgQsFirmwareRestartGuideBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGQsFirmwareViewModel;", "Lpf0/j;", "ce", "Ld", "de", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "view", "onViewCreated", "v", "onClick", "", "getLayoutId", "Sd", "", "e", "Ljava/lang/String;", "mDeviceIdMD5", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaSubGQsFirmwareRestartGuideFragment extends KasaSubGBaseFragment<FragmentKasaSubgQsFirmwareRestartGuideBinding, SubGQsFirmwareViewModel> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f44609f = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    private final void Ld() {
        ((FragmentKasaSubgQsFirmwareRestartGuideBinding) this.f44594a).f33186a.g();
        q<FirmwareDownloadState> qVarO0 = ((SubGQsFirmwareViewModel) this.f44595b).P().o0(bf0.a.a());
        final yf0.l<FirmwareDownloadState, pf0.j> lVar = new yf0.l<FirmwareDownloadState, pf0.j>() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.firmware.KasaSubGQsFirmwareRestartGuideFragment$checkFirmwareDownloadState$1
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
                ((FragmentKasaSubgQsFirmwareRestartGuideBinding) ((KasaSubGBaseFragment) this.this$0).f44594a).f33186a.h();
                if (FirmwareErrorStatusUtils.b(firmwareDownloadState)) {
                    this.this$0.de();
                } else {
                    ((KasaSubGBaseFragment) this.this$0).f44597d.z2(TDPDefine.TDP_SERVER_PORT);
                }
            }
        };
        qVarO0.G(new df0.g() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.firmware.m
            @Override // df0.g
            public final void accept(Object obj) {
                KasaSubGQsFirmwareRestartGuideFragment.Od(lVar, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Od(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wd(KasaSubGQsFirmwareRestartGuideFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ns.b.b(this$0.getActivity());
    }

    private final void ce() {
        getChildFragmentManager().beginTransaction().add(R.id.fragment_container, FirmwareErrorStatusUtils.a(this.f44597d.J0().value(), true), (String) null).commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void de() {
        Context context = getContext();
        if (context != null) {
            com.tplink.iot.Utils.extension.l.I(context, new yf0.l<u, pf0.j>() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.firmware.KasaSubGQsFirmwareRestartGuideFragment$showMakeSureHaveRestartDeviceDialog$1
                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(u uVar) {
                    invoke2(uVar);
                    return pf0.j.f86523a;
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

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    /* JADX INFO: renamed from: Sd, reason: merged with bridge method [inline-methods] */
    public SubGQsFirmwareViewModel gd() {
        return (SubGQsFirmwareViewModel) new ViewModelProvider(this, new IoTViewModelFactory(this, this.mDeviceIdMD5)).get(SubGQsFirmwareViewModel.class);
    }

    public void _$_clearFindViewByIdCache() {
        this.f44609f.clear();
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_subg_qs_firmware_restart_guide;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            this.f44597d.z2(TDPDefine.TDP_SERVER_PORT);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_restart) {
            Ld();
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
        ((FragmentKasaSubgQsFirmwareRestartGuideBinding) this.f44594a).d(this);
        ce();
        w0.h(requireContext(), ((FragmentKasaSubgQsFirmwareRestartGuideBinding) this.f44594a).f33190e, R.string.quicksetup_common_contact_us_problem, getString(R.string.quicksetup_common_contact_us_end), new w0.i() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.firmware.n
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                KasaSubGQsFirmwareRestartGuideFragment.Wd(this.f44625a);
            }
        });
    }
}

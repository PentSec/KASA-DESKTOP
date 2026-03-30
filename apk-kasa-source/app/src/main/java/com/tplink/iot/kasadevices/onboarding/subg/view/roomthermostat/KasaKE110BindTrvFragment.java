package com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentKasaKe110BindTrvBinding;
import com.tplink.iot.devices.iothub.exception.HubReachMaxLoadException;
import com.tplink.iot.kasadevices.kasatrv.view.bind.KasaKE110BindTRVBaseActivity;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel;
import com.tplink.iot.kasadevices.onboarding.subg.view.KasaSubGOnBoardingActivity;
import com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment;
import com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTFirmwareUpdateActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGOnboardingEntry;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtapocameranetwork.model.camerahub.DeviceLoadInfo;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import yf0.l;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: KasaKE110BindTrvFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 $2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001%B\u0007¢\u0006\u0004\b\"\u0010#J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016J\u001a\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010H\u0016J\"\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016R\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006&"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/view/roomthermostat/KasaKE110BindTrvFragment;", "Lcom/tplink/iot/kasadevices/onboarding/subg/view/base/KasaSubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentKasaKe110BindTrvBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGBaseViewModel;", "Lpf0/j;", "Sd", "", "needToUpgrade", "me", "", "throwable", "le", "je", "", "getLayoutId", "gd", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "v", "onClick", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/KasaTrvKe110ViewModel;", "e", "Lpf0/f;", "fe", "()Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/KasaTrvKe110ViewModel;", "mViewModel", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaKE110BindTrvFragment extends KasaSubGBaseFragment<FragmentKasaKe110BindTrvBinding, SubGBaseViewModel> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f44704f = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<KasaTrvKe110ViewModel>() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.KasaKE110BindTrvFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final KasaTrvKe110ViewModel invoke() {
            KasaKE110BindTrvFragment kasaKE110BindTrvFragment = this.this$0;
            String strP0 = ((KasaSubGBaseFragment) kasaKE110BindTrvFragment).f44597d.P0();
            kotlin.jvm.internal.j.g(strP0, "subGViewModel.realChildDeviceIdMD5");
            return (KasaTrvKe110ViewModel) ((AndroidViewModel) new ViewModelProvider(kasaKE110BindTrvFragment, new IoTViewModelFactory(kasaKE110BindTrvFragment, strP0)).get(KasaTrvKe110ViewModel.class));
        }
    });

    private final void Sd() {
        f0.w(requireActivity());
        q<Boolean> qVarD1 = fe().D1(false, DeviceLoadInfo.LoadType.IOT);
        final l<Boolean, t<? extends Boolean>> lVar = new l<Boolean, t<? extends Boolean>>() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.KasaKE110BindTrvFragment$checkIfHubSupport$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ t<? extends Boolean> invoke(Boolean bool) {
                return invoke(bool.booleanValue());
            }

            public final t<? extends Boolean> invoke(boolean z11) {
                return z11 ? q.L(new HubReachMaxLoadException()) : this.this$0.fe().F1();
            }
        };
        q qVarO0 = qVarD1.P(new df0.l() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return KasaKE110BindTrvFragment.Wd(lVar, obj);
            }
        }).o0(bf0.a.a());
        final l<Boolean, pf0.j> lVar2 = new l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.KasaKE110BindTrvFragment$checkIfHubSupport$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return pf0.j.f86523a;
            }

            public final void invoke(boolean z11) {
                f0.j();
                this.this$0.me(z11);
            }
        };
        q qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.b
            @Override // df0.g
            public final void accept(Object obj) {
                KasaKE110BindTrvFragment.ce(lVar2, obj);
            }
        });
        final l<Throwable, pf0.j> lVar3 = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.KasaKE110BindTrvFragment$checkIfHubSupport$3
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
                this.this$0.le(throwable);
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.c
            @Override // df0.g
            public final void accept(Object obj) {
                KasaKE110BindTrvFragment.de(lVar3, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t Wd(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ce(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void de(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final KasaTrvKe110ViewModel fe() {
        return (KasaTrvKe110ViewModel) this.mViewModel.getValue();
    }

    private final void je() {
        String strF0 = this.f44597d.F0();
        if (strF0 != null) {
            Intent intent = new Intent(getActivity(), (Class<?>) KasaKE110BindTRVBaseActivity.class);
            Bundle bundle = new Bundle();
            bundle.putSerializable("device_id_md5", strF0);
            Boolean bool = Boolean.TRUE;
            bundle.putSerializable("IS_ADD", bool);
            bundle.putSerializable("IS_FROM_OB", bool);
            intent.putExtras(bundle);
            startActivityForResult(intent, 100);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void le(Throwable th2) {
        if (th2 instanceof HubReachMaxLoadException) {
            Vc(KasaHubLoadMaxFragment.class);
        } else {
            f0.A(getActivity(), R.string.common_operation_failed);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void me(boolean z11) {
        if (z11) {
            KasaIoTFirmwareUpdateActivity.Kh(requireContext(), this.f44597d.H0(), true);
        } else {
            KasaSubGOnBoardingActivity.Dh(requireContext(), this.f44597d.H0(), DeviceRegistry.Energy.KE100, SubGOnboardingEntry.BIND_NEW_TRV_OB, this.f44597d.E0());
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f44704f.clear();
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public SubGBaseViewModel gd() {
        return (SubGBaseViewModel) new ViewModelProvider(this).get(SubGBaseViewModel.class);
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_ke110_bind_trv;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 100 && i12 == -1) {
            Vc(KasaKE110SetupDoneFragment.class);
        }
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.button_secondary) {
            Vc(KasaKE110SetupDoneFragment.class);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_add_trv) {
            Sd();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_bind_trv) {
            je();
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
        ((FragmentKasaKe110BindTrvBinding) this.f44594a).d(this);
    }
}

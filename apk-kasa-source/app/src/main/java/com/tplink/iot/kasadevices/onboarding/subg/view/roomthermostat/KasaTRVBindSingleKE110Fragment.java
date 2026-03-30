package com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentKasaTrvBindSingleKe110Binding;
import com.tplink.iot.devices.trv.viewmodel.TRVTemperatureCorrectionViewModel;
import com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TemperatureCorrectionBean;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import yf0.l;

/* JADX INFO: compiled from: KasaTRVBindSingleKE110Fragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\u001a\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\fH\u0016R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/view/roomthermostat/KasaTRVBindSingleKE110Fragment;", "Lcom/tplink/iot/kasadevices/onboarding/subg/view/base/KasaSubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentKasaTrvBindSingleKe110Binding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGBaseViewModel;", "Lpf0/j;", "Gd", "", "continueBind", "Wd", "", "getLayoutId", "gd", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "v", "onClick", "", "e", "Ljava/lang/String;", "mSelectedId", "Lcom/tplink/iot/devices/trv/viewmodel/TRVTemperatureCorrectionViewModel;", "f", "Lpf0/f;", "Sd", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVTemperatureCorrectionViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVBindSingleKE110Fragment extends KasaSubGBaseFragment<FragmentKasaTrvBindSingleKe110Binding, SubGBaseViewModel> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f44716g = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String mSelectedId = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVTemperatureCorrectionViewModel>() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.KasaTRVBindSingleKE110Fragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVTemperatureCorrectionViewModel invoke() {
            KasaTRVBindSingleKE110Fragment kasaTRVBindSingleKE110Fragment = this.this$0;
            String strP0 = ((KasaSubGBaseFragment) kasaTRVBindSingleKE110Fragment).f44597d.P0();
            kotlin.jvm.internal.j.g(strP0, "subGViewModel.realChildDeviceIdMD5");
            FragmentActivity fragmentActivityRequireActivity = kasaTRVBindSingleKE110Fragment.requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
            return (TRVTemperatureCorrectionViewModel) ((AndroidViewModel) new ViewModelProvider(fragmentActivityRequireActivity, new IoTViewModelFactory(kasaTRVBindSingleKE110Fragment.requireActivity(), strP0)).get(TRVTemperatureCorrectionViewModel.class));
        }
    });

    private final void Gd() {
        ze0.a aVarL = Sd().T(new TemperatureCorrectionBean(true, 0, this.mSelectedId, true)).u(bf0.a.a()).l(new df0.a() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.j
            @Override // df0.a
            public final void run() {
                KasaTRVBindSingleKE110Fragment.Ld(this.f44728a);
            }
        });
        final l<Throwable, pf0.j> lVar = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.KasaTRVBindSingleKE110Fragment$bindDevice$2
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
                f0.A(this.this$0.getActivity(), R.string.ke110_ob_trv_bind_failed_toast);
                ViewDataBinding viewDataBinding = ((KasaSubGBaseFragment) this.this$0).f44594a;
                KasaTRVBindSingleKE110Fragment kasaTRVBindSingleKE110Fragment = this.this$0;
                FragmentKasaTrvBindSingleKe110Binding fragmentKasaTrvBindSingleKe110Binding = (FragmentKasaTrvBindSingleKe110Binding) viewDataBinding;
                fragmentKasaTrvBindSingleKe110Binding.f33271b.f();
                fragmentKasaTrvBindSingleKe110Binding.f33271b.setText(kasaTRVBindSingleKE110Fragment.getString(R.string.common_retry));
                TextView buttonSkip = fragmentKasaTrvBindSingleKe110Binding.f33272c;
                kotlin.jvm.internal.j.g(buttonSkip, "buttonSkip");
                buttonSkip.setVisibility(0);
                Button btnBindOther = fragmentKasaTrvBindSingleKe110Binding.f33270a;
                kotlin.jvm.internal.j.g(btnBindOther, "btnBindOther");
                btnBindOther.setVisibility(0);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.k
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVBindSingleKE110Fragment.Od(lVar, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ld(KasaTRVBindSingleKE110Fragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Wd(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Od(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final TRVTemperatureCorrectionViewModel Sd() {
        return (TRVTemperatureCorrectionViewModel) this.mViewModel.getValue();
    }

    private final void Wd(boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("CONTINUE_BIND", Boolean.valueOf(z11));
        Wc(KasaKE110SetupDoneFragment.class, bundle);
    }

    public void _$_clearFindViewByIdCache() {
        this.f44716g.clear();
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public SubGBaseViewModel gd() {
        return (SubGBaseViewModel) new ViewModelProvider(this).get(SubGBaseViewModel.class);
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_trv_bind_single_ke110;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.button_bind) {
            FragmentKasaTrvBindSingleKe110Binding fragmentKasaTrvBindSingleKe110Binding = (FragmentKasaTrvBindSingleKe110Binding) this.f44594a;
            fragmentKasaTrvBindSingleKe110Binding.f33271b.e();
            TextView buttonSkip = fragmentKasaTrvBindSingleKe110Binding.f33272c;
            kotlin.jvm.internal.j.g(buttonSkip, "buttonSkip");
            buttonSkip.setVisibility(8);
            Button btnBindOther = fragmentKasaTrvBindSingleKe110Binding.f33270a;
            kotlin.jvm.internal.j.g(btnBindOther, "btnBindOther");
            btnBindOther.setVisibility(8);
            Gd();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.button_skip) {
            Wd(false);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_bind_other) {
            Zc();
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
        ((FragmentKasaTrvBindSingleKe110Binding) this.f44594a).d(this);
        String strL0 = this.f44597d.L0();
        if (strL0 == null) {
            strL0 = "";
        }
        this.mSelectedId = strL0;
    }
}

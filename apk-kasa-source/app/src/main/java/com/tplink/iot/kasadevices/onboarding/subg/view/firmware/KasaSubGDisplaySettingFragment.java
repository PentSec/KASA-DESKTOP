package com.tplink.iot.kasadevices.onboarding.subg.view.firmware;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentKasaSubgDisplaySettingBinding;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.KasaTRVBindKE110GuideFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.KasaTRVBindSingleKE110Fragment;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGOnboardingEntry;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareDoneViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ScreenSettingBean;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import ze0.q;

/* JADX INFO: compiled from: KasaSubGDisplaySettingFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\"\u0010#J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0006H\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\u001a\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0016R\u0016\u0010\u001b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/view/firmware/KasaSubGDisplaySettingFragment;", "Lcom/tplink/iot/kasadevices/onboarding/subg/view/base/KasaSubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentKasaSubgDisplaySettingBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGQsFirmwareDoneViewModel;", "Lpf0/j;", "pe", "", "showNext", "xe", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ScreenSettingBean;", "setting", "Fe", "De", "ledRotation", "fe", "", "getLayoutId", "de", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "v", "onClick", "e", "Z", "isFirstSet", "Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "f", "Lpf0/f;", "ce", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaSubGDisplaySettingFragment extends KasaSubGBaseFragment<FragmentKasaSubgDisplaySettingBinding, SubGQsFirmwareDoneViewModel> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f44600g = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isFirstSet = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSettingsViewModel>() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.firmware.KasaSubGDisplaySettingFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSettingsViewModel invoke() {
            KasaSubGDisplaySettingFragment kasaSubGDisplaySettingFragment = this.this$0;
            String strP0 = ((KasaSubGBaseFragment) kasaSubGDisplaySettingFragment).f44597d.P0();
            kotlin.jvm.internal.j.g(strP0, "subGViewModel.realChildDeviceIdMD5");
            return (TRVSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(kasaSubGDisplaySettingFragment, new IoTViewModelFactory(kasaSubGDisplaySettingFragment, strP0)).get(TRVSettingsViewModel.class));
        }
    });

    private final void De() {
        ((FragmentKasaSubgDisplaySettingBinding) this.f44594a).f33102b.setText(sd() ? pr.a.h(this.f44597d.J0().value()) ? getString(R.string.switch_install_guide_title) : getString(R.string.light_strip_placement_guide) : getString(R.string.common_done));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Fe(ScreenSettingBean screenSettingBean) {
        Boolean ledRotation = screenSettingBean.getLedRotation();
        if (ledRotation != null) {
            if (ledRotation.booleanValue()) {
                ((FragmentKasaSubgDisplaySettingBinding) this.f44594a).f33104d.setImageResource(R.drawable.ic_24_select);
                ((FragmentKasaSubgDisplaySettingBinding) this.f44594a).f33112q.setImageResource(R.drawable.ic_24_unselect);
            } else {
                ((FragmentKasaSubgDisplaySettingBinding) this.f44594a).f33104d.setImageResource(R.drawable.ic_24_unselect);
                ((FragmentKasaSubgDisplaySettingBinding) this.f44594a).f33112q.setImageResource(R.drawable.ic_24_select);
            }
        }
    }

    private final TRVSettingsViewModel ce() {
        return (TRVSettingsViewModel) this.mViewModel.getValue();
    }

    private final void fe(boolean z11) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final int i11 = this.isFirstSet ? 10000 : 5000;
        q qVarC1 = ce().J2(z11).N().o0(bf0.a.a()).c1(i11, TimeUnit.SECONDS);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.firmware.KasaSubGDisplaySettingFragment$setScreenSettingInfo$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                f0.w(this.this$0.getActivity());
            }
        };
        q qVarB = qVarC1.H(new df0.g() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.firmware.a
            @Override // df0.g
            public final void accept(Object obj) {
                KasaSubGDisplaySettingFragment.je(lVar, obj);
            }
        }).B(new df0.a() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.firmware.b
            @Override // df0.a
            public final void run() {
                KasaSubGDisplaySettingFragment.le(this.f44613a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.firmware.KasaSubGDisplaySettingFragment$setScreenSettingInfo$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                if (System.currentTimeMillis() - jCurrentTimeMillis < i11) {
                    return;
                }
                com.tplink.iot.view.smart.utils.h.B(this.getActivity());
            }
        };
        qVarB.E(new df0.g() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.firmware.c
            @Override // df0.g
            public final void accept(Object obj) {
                KasaSubGDisplaySettingFragment.me(lVar2, obj);
            }
        }).C0(new df0.e() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.firmware.d
            @Override // df0.e
            public final boolean a() {
                return KasaSubGDisplaySettingFragment.ne(jCurrentTimeMillis, i11);
            }
        }).L0();
        this.isFirstSet = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void je(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void le(KasaSubGDisplaySettingFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        f0.P(this$0.getActivity(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void me(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ne(long j11, int i11) {
        return System.currentTimeMillis() - j11 >= ((long) i11);
    }

    private final void pe() {
        LiveData<ScreenSettingBean> liveDataP1 = ce().P1();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<ScreenSettingBean, pf0.j> lVar = new yf0.l<ScreenSettingBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.firmware.KasaSubGDisplaySettingFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ScreenSettingBean screenSettingBean) {
                invoke2(screenSettingBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ScreenSettingBean screenSettingBean) {
                if (screenSettingBean != null) {
                    this.this$0.Fe(screenSettingBean);
                }
            }
        };
        liveDataP1.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.firmware.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaSubGDisplaySettingFragment.re(lVar, obj);
            }
        });
        MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveDataK1 = ce().k1();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final yf0.l<List<? extends BaseALIoTDevice>, pf0.j> lVar2 = new yf0.l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.firmware.KasaSubGDisplaySettingFragment$subscribeToViewModel$2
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
                boolean z11;
                Iterator<? extends BaseALIoTDevice> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z11 = false;
                        break;
                    }
                    BaseALIoTDevice next = it.next();
                    if (TextUtils.equals(next.getParentDeviceIDMD5(), ((KasaSubGBaseFragment) this.this$0).f44597d.H0()) && es.g.c(next)) {
                        z11 = true;
                        break;
                    }
                }
                this.this$0.xe(z11);
            }
        };
        mediatorLiveDataK1.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.firmware.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaSubGDisplaySettingFragment.ve(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void re(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ve(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void xe(boolean z11) {
        FragmentKasaSubgDisplaySettingBinding fragmentKasaSubgDisplaySettingBinding = (FragmentKasaSubgDisplaySettingBinding) this.f44594a;
        Button buttonPrimary = fragmentKasaSubgDisplaySettingBinding.f33102b;
        kotlin.jvm.internal.j.g(buttonPrimary, "buttonPrimary");
        buttonPrimary.setVisibility(z11 ^ true ? 0 : 8);
        TextView buttonSecondary = fragmentKasaSubgDisplaySettingBinding.f33103c;
        kotlin.jvm.internal.j.g(buttonSecondary, "buttonSecondary");
        buttonSecondary.setVisibility(z11 ^ true ? 0 : 8);
        Button buttonBind = fragmentKasaSubgDisplaySettingBinding.f33101a;
        kotlin.jvm.internal.j.g(buttonBind, "buttonBind");
        buttonBind.setVisibility(z11 ? 0 : 8);
    }

    public void _$_clearFindViewByIdCache() {
        this.f44600g.clear();
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    /* JADX INFO: renamed from: de, reason: merged with bridge method [inline-methods] */
    public SubGQsFirmwareDoneViewModel gd() {
        return (SubGQsFirmwareDoneViewModel) new ViewModelProvider(this).get(SubGQsFirmwareDoneViewModel.class);
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_subg_display_setting;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.button_primary) {
            qd();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.button_secondary) {
            Tc();
            return;
        }
        boolean z11 = true;
        if (((numValueOf != null && numValueOf.intValue() == R.id.horizontal_select_iv) || (numValueOf != null && numValueOf.intValue() == R.id.install_horizontal_iv)) || (numValueOf != null && numValueOf.intValue() == R.id.install_horizontal_tv)) {
            ((FragmentKasaSubgDisplaySettingBinding) this.f44594a).f33104d.setImageResource(R.drawable.ic_24_select);
            ((FragmentKasaSubgDisplaySettingBinding) this.f44594a).f33112q.setImageResource(R.drawable.ic_24_unselect);
            fe(true);
            return;
        }
        if (!((numValueOf != null && numValueOf.intValue() == R.id.vertical_select_iv) || (numValueOf != null && numValueOf.intValue() == R.id.install_vertical_iv)) && (numValueOf == null || numValueOf.intValue() != R.id.install_vertical_tv)) {
            z11 = false;
        }
        if (z11) {
            ((FragmentKasaSubgDisplaySettingBinding) this.f44594a).f33104d.setImageResource(R.drawable.ic_24_unselect);
            ((FragmentKasaSubgDisplaySettingBinding) this.f44594a).f33112q.setImageResource(R.drawable.ic_24_select);
            fe(false);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.button_bind) {
            if (this.f44597d.N0() == SubGOnboardingEntry.BIND_NEW_TRV_OB || this.f44597d.N0() == SubGOnboardingEntry.BIND_NEW_TRV) {
                Vc(KasaTRVBindSingleKE110Fragment.class);
            } else {
                Vc(KasaTRVBindKE110GuideFragment.class);
            }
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
        this.f44596c.Le();
        ((FragmentKasaSubgDisplaySettingBinding) this.f44594a).d(this);
        De();
        TextView textView = ((FragmentKasaSubgDisplaySettingBinding) this.f44594a).f33103c;
        kotlin.jvm.internal.j.g(textView, "binding.buttonSecondary");
        textView.setVisibility(sd() ^ true ? 0 : 8);
        ce().N1();
        pe();
    }
}

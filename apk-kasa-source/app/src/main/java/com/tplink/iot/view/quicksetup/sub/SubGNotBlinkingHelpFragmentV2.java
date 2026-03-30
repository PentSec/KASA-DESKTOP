package com.tplink.iot.view.quicksetup.sub;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentSubgLedNotBlinkingHelpV2Binding;
import com.tplink.iot.devicecommon.widget.VariousImageViewLayout;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGCheckStatusViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import sx.a;

/* JADX INFO: compiled from: SubGNotBlinkingHelpFragmentV2.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 \u00132\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u001a\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0016J\u0006\u0010\r\u001a\u00020\u0004J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/SubGNotBlinkingHelpFragmentV2;", "Lcom/tplink/iot/view/quicksetup/sub/SubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubgLedNotBlinkingHelpV2Binding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGBaseViewModel;", "Lpf0/j;", "Dd", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "v", "onClick", "initView", "", "getLayoutId", "cd", "<init>", "()V", "f", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubGNotBlinkingHelpFragmentV2 extends SubGBaseFragment<FragmentSubgLedNotBlinkingHelpV2Binding, SubGBaseViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f56534e = new LinkedHashMap();

    /* JADX INFO: compiled from: SubGNotBlinkingHelpFragmentV2.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56535a;

        static {
            int[] iArr = new int[SubDeviceModel.values().length];
            try {
                iArr[SubDeviceModel.SENSOR_T315.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SubDeviceModel.SENSOR_T300.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f56535a = iArr;
        }
    }

    private final void Dd() {
        int i11 = b.f56535a[this.f56518d.J0().ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                return;
            }
            ((FragmentSubgLedNotBlinkingHelpV2Binding) this.f56515a).f35438q.setText(R.string.led_is_off);
            ((FragmentSubgLedNotBlinkingHelpV2Binding) this.f56515a).f35435k.setContent(getString(R.string.switch_check_battery_end));
            PointTextView pointTextView = ((FragmentSubgLedNotBlinkingHelpV2Binding) this.f56515a).f35436o;
            kotlin.jvm.internal.j.g(pointTextView, "binding.tvTip3");
            pointTextView.setVisibility(0);
            return;
        }
        ((FragmentSubgLedNotBlinkingHelpV2Binding) this.f56515a).f35438q.setText(R.string.connection_icon_not_blinking);
        ((FragmentSubgLedNotBlinkingHelpV2Binding) this.f56515a).f35434i.setContent(getString(R.string.switch_check_battery_end));
        ((FragmentSubgLedNotBlinkingHelpV2Binding) this.f56515a).f35435k.setContent(getString(R.string.switch_check_battery_charged));
        PointTextView customizeTipsByModel$lambda$1 = ((FragmentSubgLedNotBlinkingHelpV2Binding) this.f56515a).f35436o;
        kotlin.jvm.internal.j.g(customizeTipsByModel$lambda$1, "customizeTipsByModel$lambda$1");
        customizeTipsByModel$lambda$1.setVisibility(0);
        customizeTipsByModel$lambda$1.setContent(getString(R.string.switch_reset_and_set_up_again));
        ((FragmentSubgLedNotBlinkingHelpV2Binding) this.f56515a).f35433g.setText(getString(R.string.t315_reset, 5));
        ((FragmentSubgLedNotBlinkingHelpV2Binding) this.f56515a).f35427a.setText(getString(R.string.subg_qs_check_connection_icon_blinking));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ed(SubGNotBlinkingHelpFragmentV2 this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        uo.y.N(this$0.f56518d.J0().value());
    }

    public void _$_clearFindViewByIdCache() {
        this.f56534e.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public SubGBaseViewModel cd() {
        return (SubGBaseViewModel) ViewModelProviders.of(this).get(SubGCheckStatusViewModel.class);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_subg_led_not_blinking_help_v2;
    }

    public final void initView() {
        SubDeviceModel subDeviceModelJ0 = this.f56518d.J0();
        kotlin.jvm.internal.j.g(subDeviceModelJ0, "subGViewModel.currentModel");
        sx.g gVarB = sx.h.b(subDeviceModelJ0);
        ((FragmentSubgLedNotBlinkingHelpV2Binding) this.f56515a).f35433g.setText(gVarB.n());
        Dd();
        if (this.f56518d.J0() == SubDeviceModel.BUTTON_S200B || this.f56518d.J0() == SubDeviceModel.BUTTON_S200D) {
            a.C0731a c0731a = a.C0731a.f89458a;
            VariousImageViewLayout variousImageViewLayout = ((FragmentSubgLedNotBlinkingHelpV2Binding) this.f56515a).f35429c;
            kotlin.jvm.internal.j.g(variousImageViewLayout, "binding.ivReset");
            c0731a.z(variousImageViewLayout, this);
        } else {
            ((FragmentSubgLedNotBlinkingHelpV2Binding) this.f56515a).f35429c.setDynamicImageResource(this, gVarB.o());
        }
        com.tplink.iot.view.quicksetup.base.j.o0(requireActivity(), ((FragmentSubgLedNotBlinkingHelpV2Binding) this.f56515a).f35432f, this.f56518d.J0().value(), null, new w0.i() { // from class: com.tplink.iot.view.quicksetup.sub.x
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                SubGNotBlinkingHelpFragmentV2.Ed(this.f56757a);
            }
        });
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            this.f56518d.z2(TDPDefine.TDP_SERVER_PORT);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_next) {
            if (com.tplink.libbaseui.base.core.m.i()) {
                this.f56517c.Od("SubGSearchingDeviceKasaFragment.TAG", null);
            } else {
                this.f56517c.Od("SubGSearchingDeviceFragment.TAG", null);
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
        super.onViewCreated(view, bundle);
        initView();
    }
}

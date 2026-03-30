package com.tplink.iot.view.quicksetup.sub;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentSubgEnablePairingModeBinding;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGCheckStatusViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import sx.a;

/* JADX INFO: loaded from: classes5.dex */
public class SubGEnablePairingModeFragment extends SubGBaseFragment<FragmentSubgEnablePairingModeBinding, SubGCheckStatusViewModel> {

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f56522a;

        static {
            int[] iArr = new int[SubDeviceModel.values().length];
            f56522a = iArr;
            try {
                iArr[SubDeviceModel.SENSOR_T315.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56522a[SubDeviceModel.SENSOR_T300.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private String Dd() {
        int i11 = a.f56522a[this.f56518d.J0().ordinal()];
        return i11 != 1 ? i11 != 2 ? getString(R.string.subg_qs_led_is_not_blinking) : getString(R.string.led_is_off) : getString(R.string.connection_icon_not_blinking);
    }

    private void Gd() {
        SubDeviceModel subDeviceModelJ0 = this.f56518d.J0();
        if (subDeviceModelJ0 == SubDeviceModel.BUTTON_S200B || subDeviceModelJ0 == SubDeviceModel.BUTTON_S200D) {
            a.C0731a.f89458a.z(((FragmentSubgEnablePairingModeBinding) this.f56515a).f35398c, this);
        } else {
            ((FragmentSubgEnablePairingModeBinding) this.f56515a).f35398c.setDynamicImageResource(getViewLifecycleOwner(), this.f56518d.Y0().h());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ld() {
        uo.y.T(this.f56518d.J0().value());
        if (this.f56518d.J0() == SubDeviceModel.SENSOR_T300 || this.f56518d.J0() == SubDeviceModel.SENSOR_T315) {
            this.f56517c.Od("SubGNotBlinkingHelpFragmentV2.TAG", null);
        } else {
            SubGLedNotBlinkingHelpFragment.Rc(this.f56518d.J0()).show(getChildFragmentManager(), (String) null);
        }
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    /* JADX INFO: renamed from: Ed, reason: merged with bridge method [inline-methods] */
    public SubGCheckStatusViewModel cd() {
        return (SubGCheckStatusViewModel) ViewModelProviders.of(this).get(SubGCheckStatusViewModel.class);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_subg_enable_pairing_mode;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 != R.id.btn_next) {
            if (id2 != R.id.img_back) {
                return;
            }
            this.f56518d.z2(TDPDefine.TDP_SERVER_PORT);
        } else if (com.tplink.libbaseui.base.core.m.i()) {
            this.f56517c.Od("SubGSearchingDeviceKasaFragment.TAG", null);
        } else {
            this.f56517c.Od("SubGSearchingDeviceFragment.TAG", null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Gd();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        w0.o((TextView) view.findViewById(R.id.tv_bottom_tip), Dd(), ContextCompat.getColor(requireContext(), R.color.common_iot_purple), new w0.i() { // from class: com.tplink.iot.view.quicksetup.sub.g
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f56713a.Ld();
            }
        });
        ((FragmentSubgEnablePairingModeBinding) this.f56515a).f35402g.setText(this.f56518d.Y0().i());
        if (this.f56518d.J0() == SubDeviceModel.SENSOR_T315) {
            ((FragmentSubgEnablePairingModeBinding) this.f56515a).f35404k.setText(R.string.subg_qs_enter_pairing_mode);
            ((FragmentSubgEnablePairingModeBinding) this.f56515a).f35402g.setText(getString(R.string.t315_reset, 5));
            ((FragmentSubgEnablePairingModeBinding) this.f56515a).f35396a.setText(R.string.subg_qs_check_pairing_btn_next);
        } else if (this.f56518d.J0() == SubDeviceModel.SENSOR_T300) {
            ((FragmentSubgEnablePairingModeBinding) this.f56515a).f35404k.setText(R.string.subg_qs_enter_pairing_mode);
            ((FragmentSubgEnablePairingModeBinding) this.f56515a).f35403i.setVisibility(0);
        }
    }
}

package com.tplink.iot.kasadevices.onboarding.subg.view.pairing;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentKasaSubgNoFoundBinding;
import com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGNoFoundViewModel;
import com.tplink.kasa_android.R;
import uo.y;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSubGNoFoundFragment extends KasaSubGBaseFragment<FragmentKasaSubgNoFoundBinding, SubGNoFoundViewModel> {

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44658a;

        static {
            int[] iArr = new int[SubDeviceModel.values().length];
            f44658a = iArr;
            try {
                iArr[SubDeviceModel.SENSOR_T100.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44658a[SubDeviceModel.SENSOR_T110.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44658a[SubDeviceModel.BUTTON_S200B.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44658a[SubDeviceModel.SWITCH_S220.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44658a[SubDeviceModel.SWITCH_S210.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44658a[SubDeviceModel.TRV_E100.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44658a[SubDeviceModel.TRV_KE100.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f44658a[SubDeviceModel.TRV_KE110.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private void Ad() {
        ((FragmentKasaSubgNoFoundBinding) this.f44594a).f33147f.setVisibility(0);
        ((FragmentKasaSubgNoFoundBinding) this.f44594a).f33147f.setText(this.f44597d.Y0().n());
    }

    private void Cd() {
        switch (a.f44658a[this.f44597d.J0().ordinal()]) {
            case 1:
            case 2:
            case 3:
                ((FragmentKasaSubgNoFoundBinding) this.f44594a).f33148g.setContent(getString(R.string.subg_qs_need_help_tip_one_battery_charged));
                ((FragmentKasaSubgNoFoundBinding) this.f44594a).f33149i.setContent(getString(R.string.subg_qs_no_found_move_closer_to_hub));
                ((FragmentKasaSubgNoFoundBinding) this.f44594a).f33150k.setContent(getString(R.string.subg_qs_no_found_ensure_hub_led_blink_blue));
                ((FragmentKasaSubgNoFoundBinding) this.f44594a).f33151o.setContent(getString(R.string.subg_qs_no_found_reset_and_try));
                ((FragmentKasaSubgNoFoundBinding) this.f44594a).f33152p.setVisibility(8);
                break;
            case 4:
            case 5:
                ((FragmentKasaSubgNoFoundBinding) this.f44594a).f33148g.setContent(getString(R.string.switch_check_battery_end));
                ((FragmentKasaSubgNoFoundBinding) this.f44594a).f33149i.setContent(getString(R.string.switch_check_battery_charged));
                ((FragmentKasaSubgNoFoundBinding) this.f44594a).f33150k.setContent(getString(R.string.subg_qs_no_found_move_closer_to_hub));
                ((FragmentKasaSubgNoFoundBinding) this.f44594a).f33151o.setContent(getString(R.string.subg_qs_no_found_ensure_hub_led_blink_blue));
                ((FragmentKasaSubgNoFoundBinding) this.f44594a).f33152p.setContent(getString(R.string.switch_reset_and_set_up_again));
                ((FragmentKasaSubgNoFoundBinding) this.f44594a).f33152p.setVisibility(0);
                break;
            case 6:
            case 7:
            case 8:
                ((FragmentKasaSubgNoFoundBinding) this.f44594a).f33148g.setContent(getString(R.string.subg_onboarding_make_sure_hub_closer_to_device));
                ((FragmentKasaSubgNoFoundBinding) this.f44594a).f33149i.setContent(getString(R.string.subg_onboarding_make_sure_hub_led_or_sync));
                ((FragmentKasaSubgNoFoundBinding) this.f44594a).f33150k.setContent(getString(R.string.trv_onboarding_make_sure_led_blinking));
                ((FragmentKasaSubgNoFoundBinding) this.f44594a).f33151o.setContent(getString(R.string.subg_onboarding_make_sure_battery_power_enough));
                ((FragmentKasaSubgNoFoundBinding) this.f44594a).f33152p.setVisibility(8);
                break;
        }
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    /* JADX INFO: renamed from: Dd, reason: merged with bridge method [inline-methods] */
    public SubGNoFoundViewModel gd() {
        return (SubGNoFoundViewModel) ViewModelProviders.of(this).get(SubGNoFoundViewModel.class);
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_subg_no_found;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_try_again) {
            Vc(KasaSubGSearchingDeviceFragment.class);
        } else {
            if (id2 != R.id.image_nav_back) {
                return;
            }
            this.f44597d.z2(20001);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f44596c.Le();
        ns.b.c(getActivity(), ((FragmentKasaSubgNoFoundBinding) this.f44594a).f33146e);
        Cd();
        Ad();
        y.R(this.f44597d.J0().value());
    }
}

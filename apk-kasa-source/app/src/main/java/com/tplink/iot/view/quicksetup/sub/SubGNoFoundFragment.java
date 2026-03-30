package com.tplink.iot.view.quicksetup.sub;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentSubGNoFoundBinding;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGNoFoundViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.kasa_android.R;
import sx.a;
import sx.k;

/* JADX INFO: loaded from: classes5.dex */
public class SubGNoFoundFragment extends SubGBaseFragment<FragmentSubGNoFoundBinding, SubGNoFoundViewModel> {

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f56532a;

        static {
            int[] iArr = new int[SubDeviceModel.values().length];
            f56532a = iArr;
            try {
                iArr[SubDeviceModel.SENSOR_T100.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56532a[SubDeviceModel.SENSOR_T110.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f56532a[SubDeviceModel.BUTTON_S200B.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f56532a[SubDeviceModel.BUTTON_S200D.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f56532a[SubDeviceModel.SWITCH_S220.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f56532a[SubDeviceModel.SWITCH_S210.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f56532a[SubDeviceModel.TRV_E100.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f56532a[SubDeviceModel.TRV_KE100.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f56532a[SubDeviceModel.SENSOR_T315.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f56532a[SubDeviceModel.SENSOR_T300.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    private void Cd() {
        ((FragmentSubGNoFoundBinding) this.f56515a).f35228r.setText(this.f56518d.Y0().n());
        SubDeviceModel subDeviceModelJ0 = this.f56518d.J0();
        if (subDeviceModelJ0 == SubDeviceModel.BUTTON_S200B || subDeviceModelJ0 == SubDeviceModel.BUTTON_S200D) {
            ((FragmentSubGNoFoundBinding) this.f56515a).f35228r.setVisibility(8);
            TextView textView = ((FragmentSubGNoFoundBinding) this.f56515a).f35224k;
            a.C0731a c0731a = a.C0731a.f89458a;
            textView.setText(c0731a.x());
            ((FragmentSubGNoFoundBinding) this.f56515a).f35225o.setText(c0731a.y());
            ((FragmentSubGNoFoundBinding) this.f56515a).f35222g.setVisibility(0);
            c0731a.z(((FragmentSubGNoFoundBinding) this.f56515a).f35219d, this);
            return;
        }
        if (subDeviceModelJ0 != SubDeviceModel.SENSOR_T310) {
            if (subDeviceModelJ0 == SubDeviceModel.SENSOR_T315) {
                ((FragmentSubGNoFoundBinding) this.f56515a).f35228r.setText(getString(R.string.t315_reset, 5));
                ((FragmentSubGNoFoundBinding) this.f56515a).f35219d.setStaticImageResource(k.b.f89480a.o());
                return;
            } else {
                ((FragmentSubGNoFoundBinding) this.f56515a).f35228r.setVisibility(0);
                ((FragmentSubGNoFoundBinding) this.f56515a).f35222g.setVisibility(8);
                ((FragmentSubGNoFoundBinding) this.f56515a).f35219d.setDynamicImageResource(getViewLifecycleOwner(), this.f56518d.Y0().o());
                return;
            }
        }
        ((FragmentSubGNoFoundBinding) this.f56515a).f35228r.setVisibility(8);
        ((FragmentSubGNoFoundBinding) this.f56515a).f35222g.setVisibility(0);
        TextView textView2 = ((FragmentSubGNoFoundBinding) this.f56515a).f35224k;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("1. ");
        k.a aVar = k.a.f89479a;
        sb2.append(aVar.x());
        textView2.setText(sb2.toString());
        ((FragmentSubGNoFoundBinding) this.f56515a).f35225o.setText("2. " + aVar.y());
        ((FragmentSubGNoFoundBinding) this.f56515a).f35226p.setVisibility(8);
        ((FragmentSubGNoFoundBinding) this.f56515a).f35219d.setStaticImageResource(aVar.o());
    }

    private void Dd() {
        switch (a.f56532a[this.f56518d.J0().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                ((FragmentSubGNoFoundBinding) this.f56515a).f35229s.setContent(getString(R.string.subg_qs_need_help_tip_one_battery_charged));
                ((FragmentSubGNoFoundBinding) this.f56515a).f35230v.setContent(getString(R.string.subg_qs_no_found_move_closer_to_hub));
                ((FragmentSubGNoFoundBinding) this.f56515a).f35231w.setContent(getString(R.string.subg_qs_no_found_ensure_hub_led_blink_blue));
                ((FragmentSubGNoFoundBinding) this.f56515a).f35232x.setContent(getString(R.string.subg_qs_no_found_ensure_hub_online));
                ((FragmentSubGNoFoundBinding) this.f56515a).f35233y.setVisibility(0);
                break;
            case 5:
            case 6:
                ((FragmentSubGNoFoundBinding) this.f56515a).f35229s.setContent(getString(R.string.switch_check_battery_end));
                ((FragmentSubGNoFoundBinding) this.f56515a).f35230v.setContent(getString(R.string.switch_check_battery_charged));
                ((FragmentSubGNoFoundBinding) this.f56515a).f35231w.setContent(getString(R.string.subg_qs_no_found_move_closer_to_hub));
                ((FragmentSubGNoFoundBinding) this.f56515a).f35232x.setContent(getString(R.string.subg_qs_no_found_ensure_hub_led_blink_blue));
                ((FragmentSubGNoFoundBinding) this.f56515a).f35233y.setContent(getString(R.string.switch_reset_and_set_up_again));
                ((FragmentSubGNoFoundBinding) this.f56515a).f35233y.setVisibility(0);
                break;
            case 7:
            case 8:
                ((FragmentSubGNoFoundBinding) this.f56515a).f35229s.setContent(getString(R.string.switch_check_battery_end));
                ((FragmentSubGNoFoundBinding) this.f56515a).f35230v.setContent(getString(R.string.switch_check_battery_charged));
                ((FragmentSubGNoFoundBinding) this.f56515a).f35231w.setContent(getString(R.string.subg_qs_no_found_move_closer_to_hub));
                ((FragmentSubGNoFoundBinding) this.f56515a).f35232x.setContent(getString(R.string.subg_qs_no_found_ensure_hub_led_blink_blue));
                ((FragmentSubGNoFoundBinding) this.f56515a).f35233y.setContent(getString(R.string.switch_reset_and_set_up_again));
                ((FragmentSubGNoFoundBinding) this.f56515a).f35233y.setVisibility(0);
                break;
            case 9:
            case 10:
                ((FragmentSubGNoFoundBinding) this.f56515a).f35229s.setContent(getString(R.string.switch_check_battery_charged));
                break;
        }
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    /* JADX INFO: renamed from: Ed, reason: merged with bridge method [inline-methods] */
    public SubGNoFoundViewModel cd() {
        return (SubGNoFoundViewModel) ViewModelProviders.of(this).get(SubGNoFoundViewModel.class);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_g_no_found;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 != R.id.btn_try_again) {
            if (id2 != R.id.img_close) {
                return;
            }
            this.f56518d.z2(20001);
        } else if (com.tplink.libbaseui.base.core.m.i()) {
            this.f56517c.Od("SubGSearchingDeviceKasaFragment.TAG", null);
        } else {
            this.f56517c.Od("SubGSearchingDeviceFragment.TAG", null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f56517c.Le();
        com.tplink.iot.view.quicksetup.base.j.n0(getActivity(), ((FragmentSubGNoFoundBinding) this.f56515a).f35227q, this.f56518d.J0().value());
        if (this.f56518d.J0().isCamera()) {
            SubGViewModel subGViewModel = this.f56518d;
            subGViewModel.f61973g = subGViewModel.f61972f != null;
            ((FragmentSubGNoFoundBinding) this.f56515a).f35220e.setVisibility(0);
            ((FragmentSubGNoFoundBinding) this.f56515a).f35221f.setVisibility(8);
        } else {
            this.f56518d.f61973g = false;
            ((FragmentSubGNoFoundBinding) this.f56515a).f35220e.setVisibility(8);
            ((FragmentSubGNoFoundBinding) this.f56515a).f35221f.setVisibility(0);
            Dd();
            Cd();
        }
        uo.y.R(this.f56518d.J0().value());
    }
}

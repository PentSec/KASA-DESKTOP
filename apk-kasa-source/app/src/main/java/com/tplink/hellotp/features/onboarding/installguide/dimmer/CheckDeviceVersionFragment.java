package com.tplink.hellotp.features.onboarding.installguide.dimmer;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import ti.c;
import u7.h;
import u7.i;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class CheckDeviceVersionFragment extends PagerStaticPageFragment {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f19032o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f19033p;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.installguide.dimmer.CheckDeviceVersionFragment$a$a, reason: collision with other inner class name */
        class DialogInterfaceOnDismissListenerC0320a implements DialogInterface.OnDismissListener {
            DialogInterfaceOnDismissListenerC0320a() {
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                CheckDeviceVersionFragment.this.Wd();
            }
        }

        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DeviceVersionPickerBottomDialog deviceVersionPickerBottomDialog = new DeviceVersionPickerBottomDialog();
            deviceVersionPickerBottomDialog.Tc(new DialogInterfaceOnDismissListenerC0320a());
            deviceVersionPickerBottomDialog.show(CheckDeviceVersionFragment.this.getActivity().getSupportFragmentManager(), "DeviceVersionPickerBottomDialog");
        }
    }

    public static CheckDeviceVersionFragment Sd() {
        return new CheckDeviceVersionFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wd() {
        this.f19033p.setEnabled(true);
        if (TextUtils.isEmpty(lj.a.b().a())) {
            this.f19032o.setText("V1");
        } else {
            this.f19032o.setText(lj.a.b().a());
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        b bVarE = new b.C0802b().f0(getString(p.smart_switch_qig_check_device_version)).c0(getString(p.smart_switch_qig_check_device_version_subtitle)).V(getString(p.button_next)).S(h.ic_arrow_back).O(h.ic_close_cross).W("svg/wireinguide/dimmer/threeway/check_device_version_new.svg").E();
        c.b bVar = new c.b();
        int i11 = j.fragment_check_your_device_version;
        this.f18693g = bVar.g(Integer.valueOf(i11)).i(bVarE).h(new b.C0317b().h(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.SHOW_MODAL, "MODAL_SCREEN_WIRE_IN_GUIDE")).f(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.NAVIGATE_BACKWARD)).e()).e();
        return layoutInflater.inflate(i11, viewGroup, false);
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) view.findViewById(i.tv_device_version);
        this.f19032o = textView;
        textView.setOnClickListener(new a());
        TextView textView2 = (TextView) view.findViewById(i.button_primary);
        this.f19033p = textView2;
        textView2.setEnabled(false);
        lj.a.b().d(null);
    }
}

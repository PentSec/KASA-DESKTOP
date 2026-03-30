package com.tplink.hellotp.features.devicesettings.smartdimmer.fadeonoff;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetFadeTimeSettingsRequest;
import gh.b;
import u7.i;
import u7.j;
import u7.p;
import vg.c;

/* JADX INFO: loaded from: classes3.dex */
public class DimmerFadeOnOffEntranceFragment extends AbstractMvpFragment<vg.b, vg.a> implements vg.b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f17266o = "DimmerFadeOnOffEntranceFragment";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private gh.a f17267i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private gh.a f17268k;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DimmerFadeOnOffEntranceFragment.this.Sd(DimmerFadeOnOffFragment.Od(DimmerFadeOnOffEntranceFragment.this.Gd(), SetFadeTimeSettingsRequest.Mode.FADE_ON), DimmerFadeOnOffFragment.f17271r);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DimmerFadeOnOffEntranceFragment.this.Sd(DimmerFadeOnOffFragment.Od(DimmerFadeOnOffEntranceFragment.this.Gd(), SetFadeTimeSettingsRequest.Mode.FADE_OFF), DimmerFadeOnOffFragment.f17271r);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DeviceContext Gd() {
        if (getArguments() == null || !getArguments().containsKey("KEY_DEVICE_ID")) {
            return null;
        }
        return this.f21517a.c().z(getArguments().getString("KEY_DEVICE_ID"));
    }

    public static DimmerFadeOnOffEntranceFragment Ld(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putString("KEY_DEVICE_ID", deviceContext.getDeviceId());
        DimmerFadeOnOffEntranceFragment dimmerFadeOnOffEntranceFragment = new DimmerFadeOnOffEntranceFragment();
        dimmerFadeOnOffEntranceFragment.setArguments(bundle);
        return dimmerFadeOnOffEntranceFragment;
    }

    private String Od(Integer num) {
        if (num == null) {
            return "";
        }
        return num.intValue() > 0 ? getString(p.seconds, Integer.valueOf(num.intValue() / 1000)) : getResources().getString(p.dimmer_settings_fade_on_off_instant);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Sd(Fragment fragment, String str) {
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        if (fragment.isAdded()) {
            supportFragmentManager.beginTransaction().show(fragment).commit();
        } else {
            supportFragmentManager.beginTransaction().replace(i.content, fragment, str).addToBackStack(str).commit();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ed, reason: merged with bridge method [inline-methods] */
    public vg.a i1() {
        return new c(zd0.a.s(getContext()), Gd());
    }

    @Override // vg.b
    public void H9(Integer num, Integer num2) {
        this.f17267i.x(Od(num));
        this.f17267i.A(false);
        this.f17268k.x(Od(num2));
        this.f17268k.A(false);
    }

    @Override // vg.b
    public void a(String str) {
        this.f17267i.A(false);
        this.f17268k.A(false);
        if (!this.f21519c || getView() == null) {
            return;
        }
        Snackbar.make(getView(), str, 0).show();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_layout_dimmer_setting_fade_on_off_entrance, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f17267i.A(true);
        this.f17268k.A(true);
        getPresenter().J();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        gh.a aVar = new gh.a(view.findViewById(i.view_row_fade_on));
        this.f17267i = aVar;
        aVar.a(new b.C0502b().o(getString(p.fade_on)).p(new a()).n());
        gh.a aVar2 = new gh.a(view.findViewById(i.view_row_fade_off));
        this.f17268k = aVar2;
        aVar2.a(new b.C0502b().o(getString(p.fade_off)).p(new b()).n());
    }
}

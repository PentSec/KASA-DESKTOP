package com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.brightness.ManualControlsBrightnessFragment;
import com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.fadeonoff.ManualControlsFadeOnOffFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.DeviceContext;
import gh.b;
import u7.i;
import u7.j;
import u7.p;
import zg.d;

/* JADX INFO: loaded from: classes3.dex */
public class ManualControlsFragment extends AbstractMvpFragment<zg.b, zg.a> implements zg.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f17344p = ManualControlsFragment.class.getSimpleName() + "KEY_DIALOG_TAG";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private gh.a f17345i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private gh.a f17346k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private gh.a f17347o;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ManualControlsFragment.this.Sd(ManualControlsFadeOnOffFragment.Od(ManualControlsFragment.this.Gd(), 0), ManualControlsFadeOnOffFragment.f17370r);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ManualControlsFragment.this.Sd(ManualControlsBrightnessFragment.Ld(ManualControlsFragment.this.Gd()), ManualControlsBrightnessFragment.f17363r);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ManualControlsFragment.this.Sd(ManualControlsFadeOnOffFragment.Od(ManualControlsFragment.this.Gd(), 1), ManualControlsFadeOnOffFragment.f17370r);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DeviceContext Gd() {
        if (getArguments() == null || !getArguments().containsKey("EXTRA_DEVICE_ID")) {
            return null;
        }
        return this.f21517a.c().z(getArguments().getString("EXTRA_DEVICE_ID"));
    }

    private String Ld(Integer num, Integer num2) {
        if (num == null) {
            return "";
        }
        String string = getString(p.dimmer_setting_last_on_state);
        if (num.intValue() != 1) {
            return string;
        }
        if (num2 == null) {
            return "";
        }
        return num2 + "%";
    }

    private String Od(Integer num) {
        if (num == null) {
            return "";
        }
        return num.intValue() > 0 ? getString(p.seconds, num) : getResources().getString(p.dimmer_settings_fade_on_off_instant);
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

    private void X() {
        if (getPresenter() != null) {
            W0(true);
            getPresenter().w();
        }
    }

    private void f1(boolean z11) {
        if (!this.f21519c || getActivity() == null) {
            return;
        }
        if (z11) {
            ln.b.b((AppCompatActivity) getActivity(), ln.b.f82009a);
        } else {
            ln.b.g((AppCompatActivity) getActivity(), ln.b.f82009a);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ed, reason: merged with bridge method [inline-methods] */
    public zg.a i1() {
        return new d(zd0.a.s(getContext()), Gd());
    }

    public void W0(boolean z11) {
        this.f17345i.A(z11);
        this.f17347o.A(z11);
        this.f17346k.A(z11);
    }

    @Override // zg.b
    public void W2(zg.c cVar) {
        this.f17345i.x(Od(cVar.d()));
        this.f17345i.A(false);
        this.f17346k.x(Ld(cVar.b(), cVar.a()));
        this.f17346k.A(false);
        this.f17347o.x(Od(cVar.c()));
        this.f17347o.A(false);
    }

    @Override // zg.b
    public void a(String str) {
        if (!this.f21519c || getView() == null) {
            return;
        }
        f1(false);
        Snackbar.make(getView(), str, 0).show();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_manual_controls, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        X();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        gh.a aVar = new gh.a(view.findViewById(i.view_row_fade_on));
        this.f17345i = aVar;
        aVar.a(new b.C0502b().o(getString(p.fade_on)).p(new a()).n());
        gh.a aVar2 = new gh.a(view.findViewById(i.view_row_brightness));
        this.f17346k = aVar2;
        aVar2.a(new b.C0502b().o(getString(p.group_details_tab_brightness)).p(new b()).n());
        gh.a aVar3 = new gh.a(view.findViewById(i.view_row_fade_off));
        this.f17347o = aVar3;
        aVar3.a(new b.C0502b().o(getString(p.fade_off)).p(new c()).n());
        X();
    }
}

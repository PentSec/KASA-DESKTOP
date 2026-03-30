package com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.List;
import qk.d;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractMultiOutletSettingOverviewFragment extends TPFragment implements on.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f19413p = "AbstractMultiOutletSettingOverviewFragment";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f19414q = AbstractMultiOutletSettingOverviewFragment.class.getSimpleName() + ".EXTRA_KEY_PARENT_DEVICE_CONTEXT";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected DeviceContext f19415f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected List<DeviceContext> f19416g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f19417i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected com.tplink.hellotp.features.onboarding.settingsetup.a f19418k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected d f19419o;

    private void Cd() {
        this.f19416g = this.f21517a.c().x(this.f19415f);
    }

    private void td() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f19414q;
            if (arguments.containsKey(str)) {
                this.f19415f = (DeviceContextImpl) getArguments().getSerializable(str);
            }
        }
    }

    protected boolean Ad() {
        return qk.a.d(this.f19416g);
    }

    protected void Dd() {
        if (Ad()) {
            this.f19417i.setEnabled(true);
        } else {
            this.f19417i.setEnabled(false);
        }
    }

    public void Ed(com.tplink.hellotp.features.onboarding.settingsetup.a aVar) {
        this.f19418k = aVar;
    }

    public void Gd(d dVar) {
        this.f19419o = dVar;
    }

    @Override // on.b
    public void X() {
        Cd();
        Dd();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        td();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(ud(), viewGroup, false);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        X();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f19417i = (TextView) view.findViewById(i.button_primary);
    }

    public abstract int ud();

    protected boolean yd() {
        return qk.a.c(this.f19416g);
    }
}

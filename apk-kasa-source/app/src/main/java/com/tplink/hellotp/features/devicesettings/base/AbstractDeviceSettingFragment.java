package com.tplink.hellotp.features.devicesettings.base;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.device.setdevicename.SetDeviceNameFragment;
import com.tplink.hellotp.features.devicesettings.common.deletedevice.DeleteDeviceButton;
import com.tplink.hellotp.features.devicesettings.common.featuretutorial.DeviceFeatureTutorialActivity;
import com.tplink.hellotp.features.devicesettings.common.remotecontrol.RemoteControlSwitchView;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.mvp.b;
import com.tplink.hellotp.ui.mvp.c;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import gh.b;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDeviceSettingFragment<V extends com.tplink.hellotp.ui.mvp.c, P extends com.tplink.hellotp.ui.mvp.b<V>> extends AbstractMvpFragment<V, P> implements we.a, RemoteControlSwitchView.c {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f15812y = "AbstractDeviceSettingFragment";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected static final String f15813z = AbstractDeviceSettingFragment.class.getSimpleName() + ".DIALOG_FRAGMENT_TAG";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected DeviceContext f15814i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    protected View f15815k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    protected RemoteControlSwitchView f15816o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    protected TextView f15817p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    protected DeleteDeviceButton f15818q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected ve.a f15819r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private gh.a f15820s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private DeleteDeviceButton.b f15821v = new c();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View.OnClickListener f15822w = new d();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.settingsetup.a f15823x = new e();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SetDeviceNameFragment setDeviceNameFragmentLe = SetDeviceNameFragment.Le(AbstractDeviceSettingFragment.this.f15814i, false);
            setDeviceNameFragmentLe.re(AbstractDeviceSettingFragment.this.f15823x);
            AbstractDeviceSettingFragment.this.f15819r.jf(setDeviceNameFragmentLe, SetDeviceNameFragment.A);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DeviceFeatureTutorialActivity.Fh(AbstractDeviceSettingFragment.this.getActivity(), AbstractDeviceSettingFragment.this.f15814i.getDeviceId());
        }
    }

    class c implements DeleteDeviceButton.b {
        c() {
        }

        @Override // com.tplink.hellotp.features.devicesettings.common.deletedevice.DeleteDeviceButton.b
        public void a() {
            ((TPActivity) AbstractDeviceSettingFragment.this.getActivity()).hh();
        }

        @Override // com.tplink.hellotp.features.devicesettings.common.deletedevice.DeleteDeviceButton.b
        public void b(boolean z11) {
            if (z11) {
                ln.b.b((AppCompatActivity) AbstractDeviceSettingFragment.this.getActivity(), AbstractDeviceSettingFragment.f15813z);
            } else {
                ln.b.g((AppCompatActivity) AbstractDeviceSettingFragment.this.getActivity(), AbstractDeviceSettingFragment.f15813z);
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractDeviceSettingFragment abstractDeviceSettingFragment = AbstractDeviceSettingFragment.this;
            abstractDeviceSettingFragment.f15818q.w(abstractDeviceSettingFragment.f15814i, (AppCompatActivity) abstractDeviceSettingFragment.getActivity());
        }
    }

    class e implements com.tplink.hellotp.features.onboarding.settingsetup.a {
        e() {
        }

        @Override // com.tplink.hellotp.features.onboarding.settingsetup.a
        public void a(DeviceContext deviceContext) {
            if (AbstractDeviceSettingFragment.this.getActivity() == null) {
                return;
            }
            AbstractDeviceSettingFragment.this.getActivity().onBackPressed();
        }
    }

    private void Dd() {
        if (getArguments() != null) {
            String string = getArguments().getString("EXTRA_KEY_DEVICE_ID");
            if (!TextUtils.isEmpty(string)) {
                this.f15814i = i.u().c().z(string);
            }
        }
        if (this.f15814i == null) {
            this.f15814i = new DeviceContextImpl();
        }
    }

    private void Gd() {
        DeleteDeviceButton deleteDeviceButton = this.f15818q;
        if (deleteDeviceButton != null) {
            deleteDeviceButton.setDeleteDeviceListener(this.f15821v);
            this.f15818q.setOnClickListener(this.f15822w);
        }
    }

    private void Ld() {
        gh.a aVar = this.f15820s;
        if (aVar != null) {
            aVar.x(this.f15814i.getDeviceAlias());
        }
    }

    private void Od() {
        DeviceContext deviceContext;
        RemoteControlSwitchView remoteControlSwitchView = this.f15816o;
        if (remoteControlSwitchView == null || (deviceContext = this.f15814i) == null) {
            return;
        }
        remoteControlSwitchView.y(deviceContext);
    }

    protected abstract int Ed();

    @Override // on.b
    public void X() {
        if (this.f15814i == null) {
            return;
        }
        Od();
        Ld();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof ve.a) {
            this.f15819r = (ve.a) activity;
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Dd();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(Ed(), viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        X();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(u7.i.view_device_name);
        if (viewFindViewById != null) {
            gh.a aVar = new gh.a(viewFindViewById);
            this.f15820s = aVar;
            aVar.a(new b.C0502b().o(getString(p.device_settings_device_name)).p(new a()).n());
        }
        this.f15815k = view.findViewById(u7.i.remote_control_panel);
        RemoteControlSwitchView remoteControlSwitchView = (RemoteControlSwitchView) view.findViewById(u7.i.view_remote_control);
        this.f15816o = remoteControlSwitchView;
        if (remoteControlSwitchView != null) {
            remoteControlSwitchView.setRemoteControlListener(this);
            this.f15817p = (TextView) view.findViewById(u7.i.tv_remote_control_message);
        }
        this.f15818q = (DeleteDeviceButton) view.findViewById(u7.i.button_delete_device);
        Gd();
        View viewFindViewById2 = view.findViewById(u7.i.feature_tutorial_view_container);
        if (viewFindViewById2 != null) {
            if (ig.a.a(this.f15814i)) {
                new gh.a(view.findViewById(u7.i.view_feature_tutorial)).a(new b.C0502b().o(getString(p.device_settings_feature_tutorial)).p(new b()).n());
            } else {
                viewFindViewById2.setVisibility(8);
            }
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.common.remotecontrol.RemoteControlSwitchView.c
    public void zc(boolean z11) {
        if (this.f15815k == null || this.f15816o == null || this.f15817p == null) {
            return;
        }
        zd0.a aVarS = zd0.a.s(getContext());
        if (z11 && aVarS.c0()) {
            this.f15815k.setVisibility(8);
        } else {
            this.f15815k.setVisibility(0);
            this.f15817p.setText(getResources().getString(p.device_settings_remote_control_message, DeviceType.getDeviceTypeFrom(this.f15814i).getDisplayString(getContext(), this.f15814i)));
        }
    }
}

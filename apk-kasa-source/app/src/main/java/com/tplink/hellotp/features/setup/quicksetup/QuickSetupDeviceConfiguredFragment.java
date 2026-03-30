package com.tplink.hellotp.features.setup.quicksetup;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import com.tplink.hellotp.features.setup.smartre.SmartREQuickSetupActivity;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.util.r;
import com.tplink.hellotp.util.u;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import gm.d;
import gm.e;
import gm.f;
import gm.g;
import jm.c;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class QuickSetupDeviceConfiguredFragment extends AbstractMvpFragment<e, d> implements e, View.OnClickListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    g f20898i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f20899k;

    class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            QuickSetupDeviceConfiguredFragment.this.Ld();
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20901a;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f20901a = iArr;
            try {
                iArr[DeviceType.SMART_SWITCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20901a[DeviceType.IP_CAMERA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ld() {
        g gVar = this.f20898i;
        if (gVar != null) {
            gVar.g();
        } else if (getActivity() instanceof SmartREQuickSetupActivity) {
            ((SmartREQuickSetupActivity) getActivity()).Xh("SmartREQuickSetupActivity.TAG_SET_PASSWORD_FRAGMENT", null);
        }
    }

    private void Od() {
        this.f21518b.findViewById(i.no_reset_button).setVisibility(4);
        this.f21518b.findViewById(i.change_wifi_text).setVisibility(4);
        this.f21518b.findViewById(i.recommended_text).setVisibility(4);
        View view = this.f21518b;
        int i11 = i.exit_setup_text;
        view.findViewById(i11).setVisibility(0);
        this.f21518b.findViewById(i11).setOnClickListener(this);
    }

    public static QuickSetupDeviceConfiguredFragment Sd(DeviceContext deviceContext, DeviceType deviceType) {
        QuickSetupDeviceConfiguredFragment quickSetupDeviceConfiguredFragment = new QuickSetupDeviceConfiguredFragment();
        Bundle bundle = new Bundle();
        bundle.putString("QuickSetupDeviceConfiguredFragment.ARG_DEVICE_CONTEXT", Utils.A0(deviceContext));
        bundle.putString("QuickSetupDeviceConfiguredFragment.ARG_DEVICE_TYPE", deviceType.name());
        quickSetupDeviceConfiguredFragment.setArguments(bundle);
        return quickSetupDeviceConfiguredFragment;
    }

    private void Wd() {
        qd(getString(p.alert_resetting_device), "QuickSetupDeviceConfiguredFragment.TAG_PROGRESS_FRAGMENT");
        getPresenter().reset();
    }

    private void ce(DeviceType deviceType) {
        TextView textView = (TextView) this.f21518b.findViewById(i.configured_desc);
        if (deviceType == DeviceType.SMART_SWITCH) {
            textView.setText(p.tws_preconfigured_message1);
            return;
        }
        if (deviceType == DeviceType.SMART_BULB) {
            textView.setText(getString(p.preconfigured_device_message1, getString(p.smart_bulb)));
            return;
        }
        if (deviceType == DeviceType.EXTENDER_SMART_PLUG) {
            textView.setText(getString(p.preconfigured_device_message1, getString(p.wifi_extender)));
            return;
        }
        if (deviceType == DeviceType.IP_CAMERA) {
            textView.setText(getString(p.preconfigured_device_message1, getString(p.ip_camera)));
        } else {
            if (deviceType == null || deviceType.getDisplayString(getContext()) == null) {
                return;
            }
            textView.setText(getString(p.preconfigured_device_message1, deviceType.getDisplayString(getContext())));
        }
    }

    private void de(DeviceType deviceType) {
        TextView textView = (TextView) this.f21518b.findViewById(i.configured_desc2);
        if (b.f20901a[deviceType.ordinal()] != 1) {
            textView.setText(p.preconfigured_device_message2);
        } else {
            textView.setText(p.tws_preconfigured_message2);
        }
    }

    private void fe(DeviceType deviceType) {
        TextView textView = (TextView) this.f21518b.findViewById(i.configured_desc2);
        int i11 = b.f20901a[deviceType.ordinal()];
        if (i11 == 1) {
            textView.setText(p.tws_preconfigured_message2);
        } else {
            if (i11 != 2) {
                return;
            }
            textView.setText(p.preconfigured_device_message3);
        }
    }

    private void je() {
        ce(Gd());
        de(Gd());
        this.f21518b.findViewById(i.reset_device_button).setOnClickListener(this);
        this.f21518b.findViewById(i.no_reset_button).setOnClickListener(this);
        if ((DeviceRegistry.IOT_CAMERA.equals(Ed().getDeviceType()) || DiscoveryUtils.a(Ed().getModel(), Ed().getHardwareVersion()).equals(DeviceRegistry.SmartPlug.HS210)) && !this.f20899k) {
            fe(Gd());
            Od();
        }
    }

    private void le(String str, String str2, DialogInterface.OnClickListener onClickListener) {
        if (getFragmentManager() == null) {
            return;
        }
        r.e("QuickSetupDeviceConfiguredFragment", "showInfoDialog: " + str2);
        AlertDialog.Builder builderVc = AlertStyleDialogFragment.Vc(getActivity(), onClickListener);
        AlertStyleDialogFragment alertStyleDialogFragmentGd = (AlertStyleDialogFragment) getFragmentManager().findFragmentByTag("QuickSetupDeviceConfiguredFragment.TAG_INFO_DIALOG_FRAGMENT");
        if (alertStyleDialogFragmentGd == null) {
            alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(str, str2, builderVc);
        }
        alertStyleDialogFragmentGd.setCancelable(false);
        if (alertStyleDialogFragmentGd.isVisible()) {
            return;
        }
        if (alertStyleDialogFragmentGd.isAdded()) {
            try {
                getFragmentManager().beginTransaction().remove(alertStyleDialogFragmentGd).commitNow();
            } catch (IllegalStateException e11) {
                r.b("QuickSetupDeviceConfiguredFragment", r.d(e11));
                return;
            }
        }
        alertStyleDialogFragmentGd.sd(getActivity(), "QuickSetupDeviceConfiguredFragment");
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Dd, reason: merged with bridge method [inline-methods] */
    public d i1() {
        return (Ed() == null || !Ed().getDeviceType().equals("IOT.RANGEEXTENDER.SMARTPLUG")) ? new f(zd0.a.t(this.f21517a), Ed()) : new c(zd0.a.t(this.f21517a), Ed());
    }

    @Nullable
    public DeviceContext Ed() {
        if (getArguments() != null) {
            return (DeviceContext) Utils.C(getArguments().getString("QuickSetupDeviceConfiguredFragment.ARG_DEVICE_CONTEXT"), DeviceContextImpl.class);
        }
        return null;
    }

    public DeviceType Gd() {
        if (getArguments() != null) {
            return DeviceType.valueOf(getArguments().getString("QuickSetupDeviceConfiguredFragment.ARG_DEVICE_TYPE"));
        }
        return null;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment
    protected void Rc(String str) {
        if (this.f21519c) {
            u.a(getFragmentManager(), str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof g) {
            this.f20898i = (g) activity;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 != i.no_reset_button) {
            if (id2 == i.reset_device_button) {
                Wd();
                return;
            } else {
                if (id2 == i.exit_setup_text) {
                    getActivity().finish();
                    return;
                }
                return;
            }
        }
        if (Ed() != null && Ed().getDeviceType().equals("IOT.RANGEEXTENDER.SMARTPLUG")) {
            ((c) getPresenter()).G8(null);
        }
        if (this.f20899k) {
            getPresenter().j();
            Ld();
        } else {
            getPresenter().j();
            le(getString(p.alert_no_associated_account_title), "", new a());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_device_configured, viewGroup, false);
        this.f20899k = mb.a.g(Ed(), zd0.a.s(getActivity()).E());
        je();
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment
    protected void qd(String str, String str2) {
        if (this.f21519c) {
            u.b(getActivity(), getFragmentManager(), str, str2);
        }
    }

    @Override // gm.e
    public void t5() {
        g gVar = this.f20898i;
        if (gVar != null) {
            ((DeviceContextImpl) gVar.getDeviceContext()).setDeviceAlias("");
        }
        Rc("QuickSetupDeviceConfiguredFragment.TAG_PROGRESS_FRAGMENT");
        Ld();
    }
}

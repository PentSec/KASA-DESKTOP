package com.tplink.hellotp.dialogfragment;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.tplink.hellotp.features.setup.iotdevice.IOTDeviceSetupActivity;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.smarthome.model.SmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import gm.g;
import u7.h;
import u7.i;
import u7.j;
import u7.p;
import zd0.c;

/* JADX INFO: loaded from: classes3.dex */
public class ConfigSucceedDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f10973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceType f10974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f10975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View.OnClickListener f10976d = new a();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ConfigSucceedDialogFragment.this.dismiss();
            w00.a.i(ConfigSucceedDialogFragment.this.getActivity());
        }
    }

    public class b extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f10978a;

        public b(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f10978a = context;
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            TextView textView;
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_config_succeed);
            setCancelable(false);
            textView = (TextView) findViewById(i.sp_config_status);
            ConfigSucceedDialogFragment.this.jd((ImageView) findViewById(i.device_image));
            String str = ConfigSucceedDialogFragment.this.f10973a;
            str.hashCode();
            switch (str) {
                case "ConfigSPSucceedDialogFragment.TAG_NOT_VERIFIED":
                    textView.setText(ConfigSucceedDialogFragment.this.cd());
                    break;
                case "ConfigSPSucceedDialogFragment.TAG_NOT_LOG_IN":
                    textView.setText(ConfigSucceedDialogFragment.this.Zc());
                    break;
                case "ConfigSPSucceedDialogFragment.TAG_NOT_BOUND":
                    textView.setText(ConfigSucceedDialogFragment.this.Yc());
                    break;
                case "ConfigSPSucceedDialogFragment.TAG_ALL_SET":
                    textView.setText(ConfigSucceedDialogFragment.this.Vc());
                    break;
            }
            ((Button) findViewById(i.config_succeed_done)).setOnClickListener(ConfigSucceedDialogFragment.this.f10976d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String Vc() {
        DeviceType deviceType = this.f10974b;
        return (deviceType == DeviceType.CONTACT_SENSOR || deviceType == DeviceType.MOTION_SENSOR) ? getString(p.smart_sensor_succeed_popup_detail) : deviceType == DeviceType.DOOR_LOCK ? getString(p.door_lock_succeed) : String.format(getString(p.config_success_status_all_set), this.f10974b.getDisplayString(getActivity()));
    }

    private String Wc() {
        zd0.a aVarS = zd0.a.s(getActivity());
        SmartDevice smartDeviceB = c.i().b();
        return !aVarS.c0() ? "ConfigSPSucceedDialogFragment.TAG_NOT_LOG_IN" : !aVarS.k0() ? "ConfigSPSucceedDialogFragment.TAG_NOT_VERIFIED" : getActivity() instanceof IOTDeviceSetupActivity ? "ConfigSPSucceedDialogFragment.TAG_ALL_SET" : (smartDeviceB == null || smartDeviceB.getEmailBound() == "") ? "ConfigSPSucceedDialogFragment.TAG_NOT_BOUND" : "ConfigSPSucceedDialogFragment.TAG_ALL_SET";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String Yc() {
        return String.format(getString(p.config_success_status_not_bind), this.f10974b.getDisplayString(getActivity()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String Zc() {
        return String.format(getString(p.config_success_status_not_login), this.f10974b.getDisplayString(getActivity()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String cd() {
        return String.format(getString(p.config_success_status_not_verified), this.f10974b.getDisplayString(getActivity()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jd(ImageView imageView) {
        DeviceContext deviceContext = this.f10975c;
        String strA = deviceContext != null ? DiscoveryUtils.a(deviceContext.getModel(), this.f10975c.getHardwareVersion()) : null;
        DeviceType deviceType = this.f10974b;
        if (deviceType == DeviceType.SMART_BULB) {
            if (this.f10975c == null || !(DeviceRegistry.Light.LB200.equals(strA) || DeviceRegistry.Light.LB230.equals(strA))) {
                imageView.setImageResource(h.icon_success_lb);
                return;
            } else {
                imageView.setImageResource(h.icon_success_lb_200_series);
                return;
            }
        }
        if (deviceType == DeviceType.CONTACT_SENSOR) {
            imageView.setImageResource(h.success_contact_sensor);
            return;
        }
        if (deviceType == DeviceType.MOTION_SENSOR) {
            imageView.setImageResource(h.success_motion_sensor);
            return;
        }
        if (deviceType == DeviceType.DOOR_LOCK) {
            imageView.setImageResource(h.success_door_lock);
        } else if (deviceType == DeviceType.IOT_ROUTER_SMART_BULB) {
            imageView.setImageResource(h.success_zbulb);
        } else {
            imageView.setImageResource(h.graphic_configed_sp);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    /* JADX INFO: renamed from: gd, reason: merged with bridge method [inline-methods] */
    public b onCreateDialog(Bundle bundle) {
        this.f10973a = Wc();
        b bVar = new b(getActivity());
        bVar.show();
        return bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof g) {
            g gVar = (g) activity;
            this.f10974b = gVar.getDeviceType();
            this.f10975c = gVar.getDeviceContext();
        } else if (activity instanceof IOTDeviceSetupActivity) {
            this.f10974b = ((IOTDeviceSetupActivity) activity).getDeviceType();
        }
    }
}

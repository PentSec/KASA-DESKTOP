package com.tplink.hellotp.dialogfragment;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import com.tplink.hellotp.features.setup.b;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.util.r;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class ManualConnectionDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f11028a;

    public class a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f11029a;

        /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.ManualConnectionDialogFragment$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0199a implements View.OnClickListener {
            ViewOnClickListenerC0199a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                r.e("ManualConnectionDialogFragment", "Connected to device. Try to search again");
                a.this.dismiss();
                if (ManualConnectionDialogFragment.this.f11028a != null) {
                    ManualConnectionDialogFragment.this.f11028a.onConnected();
                }
            }
        }

        class b implements View.OnClickListener {
            b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                r.e("ManualConnectionDialogFragment", "Exit from manual connect screen.");
                a.this.dismiss();
                if (ManualConnectionDialogFragment.this.f11028a != null) {
                    ManualConnectionDialogFragment.this.f11028a.T6();
                }
            }
        }

        public a(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f11029a = context;
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_manual_connection);
            DeviceType deviceTypePc = ManualConnectionDialogFragment.this.Pc();
            if (deviceTypePc == null) {
                deviceTypePc = DeviceType.SMART_PLUG;
            }
            ((TextView) findViewById(i.tip_title_desc_2)).setText(String.format(ManualConnectionDialogFragment.this.getString(p.manual_connection_tip_desc_2), deviceTypePc.getDisplayString(ManualConnectionDialogFragment.this.getActivity())));
            TextView textView = (TextView) findViewById(i.wifi_ssid);
            if (ManualConnectionDialogFragment.this.Pc() == DeviceType.SMART_BULB) {
                textView.setText("TP-LINK_Smart Bulb_XXXX");
            } else if (ManualConnectionDialogFragment.this.Pc() == DeviceType.SMART_SWITCH) {
                textView.setText("TP-LINK_Smart Switch_XXXX");
            } else if (ManualConnectionDialogFragment.this.Pc() == DeviceType.EXTENDER_SMART_PLUG) {
                textView.setText("TP-LINK_2G_EXT_XXXX");
            } else if (ManualConnectionDialogFragment.this.Pc() == DeviceType.IP_CAMERA) {
                textView.setText("Kasa_Cam_XXXX");
            } else {
                textView.setText("TP-LINK_Smart Plug_XXXX");
            }
            Button button = (Button) findViewById(i.button_connected);
            button.setText(String.format(ManualConnectionDialogFragment.this.getString(p.manual_connection_button_connected), deviceTypePc.getDisplayString(ManualConnectionDialogFragment.this.getActivity())));
            button.setOnClickListener(new ViewOnClickListenerC0199a());
            findViewById(i.dialog_exit_image_view).setOnClickListener(new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DeviceType Pc() {
        if (getArguments() == null) {
            return DeviceType.SMART_PLUG;
        }
        try {
            return DeviceType.valueOf(getArguments().getString("ManualConnectionDialogFragment.ARG_DEVICE_TYPE", DeviceType.SMART_PLUG.toString()));
        } catch (IllegalArgumentException e11) {
            e11.printStackTrace();
            return DeviceType.SMART_PLUG;
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    /* JADX INFO: renamed from: Rc, reason: merged with bridge method [inline-methods] */
    public a onCreateDialog(Bundle bundle) {
        a aVar = new a(getActivity());
        aVar.show();
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof b)) {
            throw new IllegalArgumentException("Must implement IManualConnectListener");
        }
        this.f11028a = (b) activity;
    }
}

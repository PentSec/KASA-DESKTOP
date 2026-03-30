package com.tplink.hellotp.fragment;

import android.R;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.devices.common.TimeZone;
import java.util.Arrays;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SDKDemoAppSettingsFragment extends TPFragment {

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SDKDemoAppSettingsFragment.this.ud();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ud() {
        try {
            this.f21517a.d().l(this.f21517a.c().getSavedDevices(), TimeZone.resolveStandardIdFromTimeZone(TimeZone.fromValue(String.valueOf(((Spinner) this.f21518b.findViewById(i.location_list)).getSelectedItem()))), null);
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
        }
    }

    private void yd() {
        Spinner spinner = (Spinner) this.f21518b.findViewById(i.location_list);
        ArrayAdapter arrayAdapter = new ArrayAdapter(getActivity(), R.layout.simple_spinner_item, Arrays.asList(TimeZone.values()));
        arrayAdapter.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter((SpinnerAdapter) arrayAdapter);
        ((Button) this.f21518b.findViewById(i.location_save)).setOnClickListener(new a());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_sdk_demo_app_settings, viewGroup, false);
        yd();
        return this.f21518b;
    }
}

package com.tplink.hellotp.features.setup.smartiotrouter;

import android.app.Activity;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.ButtonPlus;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SRConnectToNewWifiFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextViewPlus f20977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextViewPlus f20978g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ButtonPlus f20979i;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f20980a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f20981b;

        a(String str, String str2) {
            this.f20980a = str;
            this.f20981b = str2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SRConnectToNewWifiFragment.this.yd(this.f20980a, this.f20981b)) {
                ((SRQuickSetupActivity) SRConnectToNewWifiFragment.this.getActivity()).V1();
            } else {
                SRConnectToNewWifiFragment.this.Ad();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ad() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        if (((SRCheckWifiSettingFragment) childFragmentManager.findFragmentByTag("TConnectToNewWifiFragment.TAG_CHECK_WIFI_SETTING_DIALOG")) == null) {
            SRCheckWifiSettingFragment sRCheckWifiSettingFragment = new SRCheckWifiSettingFragment();
            sRCheckWifiSettingFragment.setCancelable(true);
            sRCheckWifiSettingFragment.show(childFragmentManager, "TConnectToNewWifiFragment.TAG_CHECK_WIFI_SETTING_DIALOG");
            childFragmentManager.executePendingTransactions();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean yd(String str, String str2) {
        FragmentActivity activity = getActivity();
        getActivity();
        WifiInfo connectionInfo = ((WifiManager) activity.getSystemService(ResetParams.WIFI)).getConnectionInfo();
        return str.equals(connectionInfo.getSSID().replaceAll("^\"|\"$", "")) || str2.equals(connectionInfo.getSSID().replaceAll("^\"|\"$", ""));
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_connect_to_new_wifi, viewGroup, false);
        this.f21518b = viewInflate;
        this.f20977f = (TextViewPlus) viewInflate.findViewById(i.newSSIDTextView);
        this.f20978g = (TextViewPlus) this.f21518b.findViewById(i.newPwdTextView);
        String strX = zd0.a.r().x();
        String str = zd0.a.r().x() + "_5G";
        this.f20977f.setText(strX);
        this.f20978g.setText(zd0.a.r().R());
        ButtonPlus buttonPlus = (ButtonPlus) this.f21518b.findViewById(i.connectNewWifiButton);
        this.f20979i = buttonPlus;
        buttonPlus.setOnClickListener(new a(strX, str));
        return this.f21518b;
    }
}

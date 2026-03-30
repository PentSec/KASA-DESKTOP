package com.tplink.hellotp.features.devicesettings.smartiotrouter.wifisetting;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.e;
import com.tplink.hellotp.ui.g;
import com.tplinkra.iot.devices.common.AccessPointKeyType;
import dh.f;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SRWifiSecurityFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f f17526f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f17527g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private g f17528i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f17529k = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SRWifiSecurityFragment.this.f17526f != null) {
                SRWifiSecurityFragment.this.f17526f.m();
            }
        }
    }

    class b extends e {
        b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            int iC = SRWifiSecurityFragment.this.f17528i.c();
            AccessPointKeyType accessPointKeyType = iC == i.radio_wpa2 ? AccessPointKeyType.WPA2PSK : (iC != i.radio_wpa && iC == i.radio_wep) ? AccessPointKeyType.WEP : AccessPointKeyType.WPAPSK;
            if (SRWifiSecurityFragment.this.f17526f != null) {
                SRWifiSecurityFragment.this.f17526f.je(accessPointKeyType);
            }
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17532a;

        static {
            int[] iArr = new int[AccessPointKeyType.values().length];
            f17532a = iArr;
            try {
                iArr[AccessPointKeyType.WEP128.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17532a[AccessPointKeyType.WEP64.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17532a[AccessPointKeyType.WPA2PSK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17532a[AccessPointKeyType.WPAPSK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17532a[AccessPointKeyType.WPAAUTO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private void Ad() {
        if (getArguments() == null || !getArguments().containsKey("securityButtonId")) {
            return;
        }
        this.f17528i.f(this.f21518b.findViewById(i.radioGroup), yd(AccessPointKeyType.fromValue(getArguments().getString("securityButtonId"))));
    }

    public static SRWifiSecurityFragment Cd(String str) {
        SRWifiSecurityFragment sRWifiSecurityFragment = new SRWifiSecurityFragment();
        Bundle bundle = new Bundle();
        bundle.putString("securityButtonId", str);
        sRWifiSecurityFragment.setArguments(bundle);
        return sRWifiSecurityFragment;
    }

    private void initView() {
        this.f17527g = (ImageView) this.f21518b.findViewById(i.iv_back_arrow);
        g gVar = new g(this.f21518b, i.radio_wpa2, i.radio_wpa, i.radio_wep);
        this.f17528i = gVar;
        gVar.d(this.f17529k);
        this.f17527g.setOnClickListener(new a());
    }

    private int yd(AccessPointKeyType accessPointKeyType) {
        int i11 = c.f17532a[accessPointKeyType.ordinal()];
        return (i11 == 1 || i11 == 2) ? i.radio_wep : i11 != 3 ? (i11 == 4 || i11 == 5) ? i.radio_wpa : i.radio_wpa : i.radio_wpa2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f21517a = x7.i.u();
        if (activity instanceof f) {
            this.f17526f = (f) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_wifi_security_type, viewGroup, false);
        initView();
        Ad();
        return this.f21518b;
    }
}

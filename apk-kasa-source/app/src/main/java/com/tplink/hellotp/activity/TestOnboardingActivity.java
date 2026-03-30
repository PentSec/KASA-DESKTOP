package com.tplink.hellotp.activity;

import android.R;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.os.Handler;
import android.text.format.Formatter;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.tplink.hellotp.model.WirelessBand;
import com.tplink.hellotp.shared.AppManagerNotification;
import com.tplink.hellotp.util.r;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import org.json.JSONException;
import u7.i;
import u7.j;
import x7.l;

/* JADX INFO: loaded from: classes3.dex */
public class TestOnboardingActivity extends TPActivity {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Handler f10600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private WifiManager.MulticastLock f10601g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f10602i = 9658;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f10603k = false;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f10604a;

        a(String str) {
            this.f10604a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            TextView textView = (TextView) TestOnboardingActivity.this.findViewById(i.received_text);
            textView.setText(textView.getText().toString() + this.f10604a);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TestOnboardingActivity.this.sh();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TestOnboardingActivity.this.uh();
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10608a;

        static {
            int[] iArr = new int[AppManagerNotification.values().length];
            f10608a = iArr;
            try {
                iArr[AppManagerNotification.ONBOARDING_TEST_ACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private void qh(String str) {
        this.f10600f.post(new a(str));
    }

    private WifiManager.MulticastLock rh() {
        if (this.f10601g == null) {
            r.e("TestOnboardingActivity", "creating multicast lock");
            WifiManager wifiManager = (WifiManager) getSystemService(ResetParams.WIFI);
            if (wifiManager != null) {
                WifiManager.MulticastLock multicastLockCreateMulticastLock = wifiManager.createMulticastLock("MulticastLock");
                this.f10601g = multicastLockCreateMulticastLock;
                multicastLockCreateMulticastLock.setReferenceCounted(false);
            }
        }
        return this.f10601g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sh() {
        r.e("TestOnboardingActivity", "make onboarding request");
        org.json.b bVar = new org.json.b();
        this.f10602i = Integer.parseInt(((EditText) findViewById(i.port_edit)).getText().toString());
        String ipAddress = Formatter.formatIpAddress(((WifiManager) getSystemService(ResetParams.WIFI)).getConnectionInfo().getIpAddress());
        new Thread(new c()).start();
        try {
            bVar.put("ONBOARD_CONFIG_FILE", "onboarding.json");
            String string = ((EditText) findViewById(i.ssid_edit)).getText().toString();
            if (l.x().E(l.x().m(l.x().A(getBaseContext(), string).frequency))) {
                bVar.put("ONBOARD_UPLINK_BAND", WirelessBand.BAND_2G.toString());
            } else {
                bVar.put("ONBOARD_UPLINK_BAND", WirelessBand.BAND_5G.toString());
            }
            bVar.put("ssid", string);
            bVar.put("passphrase", ((EditText) findViewById(i.passphrase_edit)).getText());
            bVar.put("security", ((Spinner) findViewById(i.security_select)).getSelectedItem().toString());
            bVar.put("encryption", ((Spinner) findViewById(i.encryption_select)).getSelectedItem().toString());
            bVar.put(RtspHeaders.Values.PORT, this.f10602i);
            bVar.put("ip_address", ipAddress);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        r.e("TestOnboardingActivity", "onboarding data: " + bVar.toString());
        this.f10589a.c().o(bVar.toString());
    }

    private void th() {
        String strW = l.x().w(this);
        ((EditText) findViewById(i.ssid_edit)).setText(strW);
        l.x().A(this, strW);
        Spinner spinner = (Spinner) findViewById(i.security_select);
        ArrayList arrayList = new ArrayList();
        arrayList.add("PSK2");
        arrayList.add("ENT2");
        arrayList.add("PSK");
        arrayList.add("ENT");
        arrayList.add("PSK_AUTO");
        arrayList.add("NONE");
        ArrayAdapter arrayAdapter = new ArrayAdapter(this, R.layout.simple_spinner_item, arrayList);
        arrayAdapter.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter((SpinnerAdapter) arrayAdapter);
        Spinner spinner2 = (Spinner) findViewById(i.encryption_select);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("AES");
        arrayList2.add("TKIP");
        arrayList2.add("AUTO");
        arrayList2.add("WEP");
        arrayList2.add("NONE");
        ArrayAdapter arrayAdapter2 = new ArrayAdapter(this, R.layout.simple_spinner_item, arrayList2);
        arrayAdapter2.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        spinner2.setAdapter((SpinnerAdapter) arrayAdapter2);
        ((Button) findViewById(i.button_test_onboarding)).setOnClickListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uh() {
        WifiManager.MulticastLock multicastLockRh = rh();
        multicastLockRh.acquire();
        byte[] bArr = new byte[1024];
        try {
            MulticastSocket multicastSocket = new MulticastSocket(this.f10602i);
            while (this.f10603k) {
                r.e("TestOnboardingActivity", "listening for udp response");
                try {
                    DatagramPacket datagramPacket = new DatagramPacket(bArr, 1024);
                    multicastSocket.setSoTimeout(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
                    multicastSocket.receive(datagramPacket);
                    String str = new String(datagramPacket.getData(), 0, datagramPacket.getLength());
                    r.e("TestOnboardingActivity", "received data: " + str);
                    qh(str);
                } catch (SocketTimeoutException unused) {
                    r.e("TestOnboardingActivity", "timeout waiting for udp response ");
                }
            }
        } catch (UnknownHostException e11) {
            r.b("TestOnboardingActivity", "unknown host " + e11.getMessage());
        } catch (IOException e12) {
            r.e("TestOnboardingActivity", "io warning " + e12.getMessage());
        }
        try {
            multicastLockRh.release();
        } catch (NullPointerException e13) {
            r.b("TestOnboardingActivity", "null pointer exception " + e13.getMessage());
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_test_onboarding);
        this.f10600f = new Handler();
        th();
    }

    public void onEventMainThread(cn.c cVar) {
        r.e("TestOnboardingActivity", "onEventMainThread(AppManagerEvent event)");
        if (d.f10608a[cVar.f2081a.ordinal()] != 1) {
            return;
        }
        sh();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.f10603k = true;
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        this.f10603k = false;
        super.onStop();
    }
}

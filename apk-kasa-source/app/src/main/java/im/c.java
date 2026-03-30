package im;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.Handler;
import android.util.Log;
import android.widget.VideoView;
import com.tplink.hellotp.shared.SubTaskEnum;
import com.tplink.hellotp.shared.TaskEnum;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.APInfo;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.AccessPointCipherType;
import com.tplinkra.iot.devices.common.AccessPointKeyType;
import com.tplinkra.iot.devices.common.BindCloudRequest;
import com.tplinkra.iot.devices.common.BindCloudResponse;
import com.tplinkra.iot.devices.common.EncryptionCrypto;
import com.tplinkra.iot.devices.common.WirelessSecurity;
import com.tplinkra.iot.devices.router.impl.PasswordChangeFrequency;
import com.tplinkra.iot.devices.router.impl.RouterDeviceState;
import com.tplinkra.iot.devices.router.impl.SetGuestWirelessDualRequest;
import com.tplinkra.iot.devices.router.impl.SetWirelessDualRequest;
import com.tplinkra.router.iotrouter.IOTRouter;
import u7.p;
import x7.i;
import x7.l;

/* JADX INFO: compiled from: SREstablishProcessPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<im.b> implements im.a, MediaPlayer.OnCompletionListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handler f78615g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private VideoView f78616i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f78617k;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private DeviceContext f78619p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f78620q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f78621r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f78622s;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f78611c = 6;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f78612d = 11;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f78613e = 17;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f78614f = 23;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f78618o = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Runnable f78623v = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f78610b = i.e();

    /* JADX INFO: compiled from: SREstablishProcessPresenter.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.C8()) {
                int currentPosition = c.this.f78616i.getCurrentPosition() / 1000;
                String string = currentPosition <= 6 ? c.this.f78610b.getString(p.establish_network_progress_build_wifi) : (currentPosition <= 6 || currentPosition > 11) ? (currentPosition <= 11 || currentPosition > 17) ? (currentPosition <= 17 || currentPosition > 23) ? currentPosition > 23 ? c.this.f78610b.getString(p.establish_network_progress_start_intelligence) : "" : c.this.f78610b.getString(p.establish_network_progress_connect_cloud) : c.this.f78610b.getString(p.establish_network_progress_build_zwave) : c.this.f78610b.getString(p.establish_network_progress_build_zigbee);
                if (c.this.f78618o == 1) {
                    string = string + " .  ";
                } else if (c.this.f78618o == 2) {
                    string = string + " .. ";
                } else if (c.this.f78618o == 3) {
                    string = string + " ...";
                    c.this.f78618o = 0;
                }
                c.this.B8().mg(string);
                c.K8(c.this);
                if (c.this.f78617k) {
                    if (c.this.f78616i.isPlaying()) {
                        c.this.B8().W7();
                    } else {
                        c.this.B8().V8();
                    }
                    c.this.f78615g.postDelayed(this, 300L);
                }
            }
        }
    }

    /* JADX INFO: compiled from: SREstablishProcessPresenter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            BindCloudResponse bindCloudResponse = (BindCloudResponse) iOTResponse.getData();
            if (bindCloudResponse.getCloudStatus() == null || bindCloudResponse.getCloudStatus().intValue() != 0) {
                r.b("SREstablishProcessPresenter", "SR20 bind cloud failed with cloudStatus = " + bindCloudResponse.getCloudStatus());
                return;
            }
            r.a("SREstablishProcessPresenter", "SR20 bind cloud: onComplete");
            String strE = zd0.a.s(c.this.f78610b.getApplicationContext()).E();
            String strP = zd0.a.s(c.this.f78610b.getApplicationContext()).P();
            ((DeviceContextImpl) c.this.f78619p).setUsername(strE);
            ((DeviceContextImpl) c.this.f78619p).setPassword(strP);
            ((DeviceContextImpl) c.this.f78619p).setIsBoundToCloud(Boolean.TRUE);
            c.this.U8();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b("SREstablishProcessPresenter", Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b("SREstablishProcessPresenter", "SR20 bind cloud: onFailed");
        }
    }

    /* JADX INFO: renamed from: im.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SREstablishProcessPresenter.java */
    class RunnableC0533c implements Runnable {
        RunnableC0533c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar = c.this;
            cVar.S8(cVar.f78621r, c.this.f78622s);
        }
    }

    /* JADX INFO: compiled from: SREstablishProcessPresenter.java */
    class d extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AccessPoint f78627c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AccessPoint f78628d;

        d(AccessPoint accessPoint, AccessPoint accessPoint2) {
            this.f78627c = accessPoint;
            this.f78628d = accessPoint2;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a("SREstablishProcessPresenter", "SR20 set guest wireless dual: onComplete");
            c.this.Z8(this.f78627c, this.f78628d);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b("SREstablishProcessPresenter", Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b("SREstablishProcessPresenter", "SR20 set guest wireless dual: onFailed");
        }
    }

    /* JADX INFO: compiled from: SREstablishProcessPresenter.java */
    class e extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AccessPoint f78630c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AccessPoint f78631d;

        e(AccessPoint accessPoint, AccessPoint accessPoint2) {
            this.f78630c = accessPoint;
            this.f78631d = accessPoint2;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            c.this.f78620q = true;
            r.a("SREstablishProcessPresenter", "SR20 set wireless dual: onComplete");
            c.this.Y8(this.f78630c, this.f78631d);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b("SREstablishProcessPresenter", Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b("SREstablishProcessPresenter", "SR20 set wireless dual: onFailed");
        }
    }

    public c(i iVar, DeviceContext deviceContext, VideoView videoView) {
        this.f78616i = videoView;
        this.f78619p = deviceContext;
        VideoView videoView2 = this.f78616i;
        if (videoView2 != null) {
            videoView2.setOnCompletionListener(this);
        }
        this.f78615g = new Handler();
    }

    static /* synthetic */ int K8(c cVar) {
        int i11 = cVar.f78618o;
        cVar.f78618o = i11 + 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S8(String str, String str2) {
        APInfo aPInfo = new APInfo();
        aPInfo.setSSID(str);
        aPInfo.setPassphrase(str2);
        aPInfo.setSecurity(WirelessSecurity.WPA2_PSK);
        aPInfo.setEncryption(EncryptionCrypto.AUTO);
        i.u().q().i(TaskEnum.CONNECT_TO_NEW_HOST, SubTaskEnum.CONNECT_TO_AP, aPInfo);
    }

    private void T8() {
        try {
            IOTContextImpl iOTContextImpl = new IOTContextImpl(td0.c.o(zd0.a.s(this.f78610b.getApplicationContext())), this.f78619p);
            IOTRouter iOTRouter = (IOTRouter) DeviceFactory.resolve(this.f78619p.getDeviceType(), this.f78619p.getModel());
            BindCloudRequest bindCloudRequest = new BindCloudRequest();
            String strE = zd0.a.s(this.f78610b.getApplicationContext()).E();
            String strP = zd0.a.s(this.f78610b.getApplicationContext()).P();
            bindCloudRequest.setUsername(strE);
            bindCloudRequest.setPassword(strP);
            iOTRouter.invoke(new IOTRequest(iOTContextImpl, bindCloudRequest), new b());
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U8() {
        AccessPoint accessPoint = new AccessPoint();
        AccessPoint accessPoint2 = new AccessPoint();
        accessPoint.setSsid(V8("_Guest"));
        Boolean bool = Boolean.FALSE;
        accessPoint.setEnabled(bool);
        PasswordChangeFrequency passwordChangeFrequency = PasswordChangeFrequency.DAILY;
        accessPoint.setPasswordChangeFrequency(passwordChangeFrequency);
        AccessPointKeyType accessPointKeyType = AccessPointKeyType.WPA2PSK;
        accessPoint.setKeyType(accessPointKeyType);
        accessPoint2.setSsid(V8("_Guest"));
        accessPoint2.setEnabled(bool);
        accessPoint2.setPasswordChangeFrequency(passwordChangeFrequency);
        accessPoint2.setKeyType(accessPointKeyType);
        X8(accessPoint, accessPoint2);
        AccessPoint accessPoint3 = new AccessPoint();
        AccessPoint accessPoint4 = new AccessPoint();
        accessPoint3.setSsid(this.f78621r);
        accessPoint3.setKeyType(accessPointKeyType);
        AccessPointCipherType accessPointCipherType = AccessPointCipherType.AUTO;
        accessPoint3.setCipherType(accessPointCipherType);
        accessPoint3.setPassword(this.f78622s);
        Boolean bool2 = Boolean.TRUE;
        accessPoint3.setEnabled(bool2);
        accessPoint4.setSsid(V8("_5G"));
        accessPoint4.setKeyType(accessPointKeyType);
        accessPoint4.setCipherType(accessPointCipherType);
        accessPoint4.setPassword(this.f78622s);
        accessPoint4.setEnabled(bool2);
        z0(accessPoint3, accessPoint4);
        this.f78615g.postDelayed(new RunnableC0533c(), 5000L);
    }

    private String V8(String str) {
        int length = 32 - str.length();
        if (this.f78621r.length() <= length) {
            return this.f78621r + str;
        }
        return this.f78621r.substring(0, length) + str;
    }

    private boolean W8() {
        return !TextUtils.a(this.f78621r) && this.f78621r.equalsIgnoreCase(l.x().w(this.f78610b));
    }

    private void X8(AccessPoint accessPoint, AccessPoint accessPoint2) {
        SetGuestWirelessDualRequest setGuestWirelessDualRequest = new SetGuestWirelessDualRequest();
        setGuestWirelessDualRequest.setWlanConfig2G(accessPoint);
        setGuestWirelessDualRequest.setWlanConfig5G(accessPoint2);
        try {
            ((IOTRouter) DeviceFactory.resolve(this.f78619p.getDeviceType(), td0.c.t(this.f78619p.getModel()))).invoke(new IOTRequest(new IOTContextImpl(td0.c.o(zd0.a.s(this.f78610b)), this.f78619p), setGuestWirelessDualRequest), new d(accessPoint, accessPoint2));
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y8(AccessPoint accessPoint, AccessPoint accessPoint2) {
        DeviceContext deviceContext = this.f78619p;
        if (deviceContext == null || !"IOT.ROUTER".equals(deviceContext.getDeviceType()) || this.f78619p.getDeviceState() == null || !(this.f78619p.getDeviceState() instanceof RouterDeviceState)) {
            return;
        }
        RouterDeviceState routerDeviceState = (RouterDeviceState) this.f78619p.getDeviceState();
        routerDeviceState.setAccessPoint2g(accessPoint);
        routerDeviceState.setAccessPoint5g(accessPoint2);
        if (C8()) {
            B8().o(this.f78619p);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z8(AccessPoint accessPoint, AccessPoint accessPoint2) {
        DeviceContext deviceContext = this.f78619p;
        if (deviceContext == null || !"IOT.ROUTER".equals(deviceContext.getDeviceType()) || this.f78619p.getDeviceState() == null || !(this.f78619p.getDeviceState() instanceof RouterDeviceState)) {
            return;
        }
        RouterDeviceState routerDeviceState = (RouterDeviceState) this.f78619p.getDeviceState();
        routerDeviceState.setGuestAccessPoint2g(accessPoint);
        routerDeviceState.setGuestAccessPoint5g(accessPoint2);
        if (C8()) {
            B8().o(this.f78619p);
        }
    }

    private void z0(AccessPoint accessPoint, AccessPoint accessPoint2) {
        SetWirelessDualRequest setWirelessDualRequest = new SetWirelessDualRequest();
        setWirelessDualRequest.setWlanConfig2G(accessPoint);
        setWirelessDualRequest.setWlanConfig5G(accessPoint2);
        try {
            ((IOTRouter) DeviceFactory.resolve(this.f78619p.getDeviceType(), td0.c.t(this.f78619p.getModel()))).invoke(new IOTRequest(new IOTContextImpl(td0.c.o(zd0.a.s(this.f78610b)), this.f78619p), setWirelessDualRequest), new e(accessPoint, accessPoint2));
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
        }
    }

    @Override // im.a
    public void E2() {
        VideoView videoView = this.f78616i;
        if (videoView != null) {
            videoView.stopPlayback();
        }
        this.f78616i = null;
    }

    @Override // im.a
    public void O0() {
        if (C8()) {
            this.f78617k = false;
            this.f78616i.pause();
        }
    }

    @Override // im.a
    public void h2(String str, String str2) {
        if (C8()) {
            this.f78621r = str;
            this.f78622s = str2;
            this.f78620q = false;
            this.f78617k = true;
            this.f78616i.start();
            this.f78615g.postDelayed(this.f78623v, 1000L);
            if (mb.a.f(this.f78619p, zd0.a.s(this.f78610b).E())) {
                U8();
            } else {
                T8();
            }
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        this.f78617k = false;
        if (C8()) {
            if (this.f78620q && W8()) {
                B8().V8();
                B8().V1();
            } else if (!this.f78620q || W8()) {
                B8().Me();
            } else {
                B8().M8();
            }
        }
    }
}

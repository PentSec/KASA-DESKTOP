package bq;

import androidx.work.WorkRequest;
import com.google.gson.Gson;
import com.tplink.iot.cloud.bean.auth.params.AuthParams;
import com.tplink.iot.cloud.bean.common.AsyncResult;
import com.tplink.iot.cloud.bean.relay.RelayReplyResult;
import com.tplink.libtpmediastatistics.SSLClient;
import io.reactivex.subjects.AsyncSubject;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.security.cert.X509Certificate;
import org.eclipse.paho.client.mqttv3.IMqttActionListener;
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.IMqttMessageListener;
import org.eclipse.paho.client.mqttv3.IMqttToken;
import org.eclipse.paho.client.mqttv3.MqttAsyncClient;
import org.eclipse.paho.client.mqttv3.MqttCallbackExtended;
import org.eclipse.paho.client.mqttv3.MqttClientPersistence;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.eclipse.paho.client.mqttv3.MqttPingSender;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import org.eclipse.paho.client.mqttv3.ScheduledExecutorPingSender;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttWireMessage;

/* JADX INFO: compiled from: MqttConnection.java */
/* JADX INFO: loaded from: classes4.dex */
public class s implements MqttCallbackExtended, IMqttMessageListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f1421r = "s";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Gson f1422s = new com.google.gson.c().c().b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private zp.b f1426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MqttConnectOptions f1427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SSLSocketFactory f1428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MqttClientPersistence f1429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private MqttPingSender f1430h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f1435m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f1437o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, ze0.g<RelayReplyResult>> f1423a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MqttAsyncClient f1431i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile boolean f1432j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile boolean f1433k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f1434l = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private io.reactivex.subjects.c<Boolean> f1436n = AsyncSubject.x1();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Set<u> f1438p = new HashSet();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ConcurrentHashMap<String, b1> f1439q = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: MqttConnection.java */
    class a implements IMqttActionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ze0.r f1440a;

        a(ze0.r rVar) {
            this.f1440a = rVar;
        }

        @Override // org.eclipse.paho.client.mqttv3.IMqttActionListener
        public void onFailure(IMqttToken iMqttToken, Throwable th2) {
            qb0.a.d(s.f1421r, "connect fail, call connect to reconnect.reason:" + th2.getMessage());
            s.this.o0(true);
            s.this.n0(false);
            this.f1440a.onError(th2);
        }

        @Override // org.eclipse.paho.client.mqttv3.IMqttActionListener
        public void onSuccess(IMqttToken iMqttToken) {
            qb0.a.d(s.f1421r, "connect success!");
            s.this.n0(false);
            s.this.o0(false);
            this.f1440a.onNext(Boolean.valueOf(iMqttToken.getSessionPresent()));
            this.f1440a.onComplete();
        }
    }

    /* JADX INFO: compiled from: MqttConnection.java */
    class b implements IMqttActionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ze0.b f1442a;

        b(ze0.b bVar) {
            this.f1442a = bVar;
        }

        @Override // org.eclipse.paho.client.mqttv3.IMqttActionListener
        public void onFailure(IMqttToken iMqttToken, Throwable th2) {
            qb0.a.d(s.f1421r, "realDisconnect onFailure:" + th2.getMessage());
            this.f1442a.onError(th2);
        }

        @Override // org.eclipse.paho.client.mqttv3.IMqttActionListener
        public void onSuccess(IMqttToken iMqttToken) {
            qb0.a.d(s.f1421r, "realDisconnect onSuccess");
            this.f1442a.onComplete();
        }
    }

    /* JADX INFO: compiled from: MqttConnection.java */
    class c implements IMqttActionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ze0.r f1444a;

        c(ze0.r rVar) {
            this.f1444a = rVar;
        }

        @Override // org.eclipse.paho.client.mqttv3.IMqttActionListener
        public void onFailure(IMqttToken iMqttToken, Throwable th2) {
            this.f1444a.onError(th2);
            qb0.a.d("MqttDebug", "realPublish onError");
        }

        @Override // org.eclipse.paho.client.mqttv3.IMqttActionListener
        public void onSuccess(IMqttToken iMqttToken) {
            this.f1444a.onNext(iMqttToken.getResponse());
            this.f1444a.onComplete();
            qb0.a.d("MqttDebug", "realPublish ok");
        }
    }

    /* JADX INFO: compiled from: MqttConnection.java */
    class d implements IMqttActionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String[] f1446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ze0.r f1447b;

        d(String[] strArr, ze0.r rVar) {
            this.f1446a = strArr;
            this.f1447b = rVar;
        }

        @Override // org.eclipse.paho.client.mqttv3.IMqttActionListener
        public void onFailure(IMqttToken iMqttToken, Throwable th2) {
            s.this.A0(this.f1446a, 3);
            this.f1447b.onError(th2);
            qb0.a.d("MqttDebug", "sdk 订阅主题失败==" + Arrays.toString(this.f1446a));
        }

        @Override // org.eclipse.paho.client.mqttv3.IMqttActionListener
        public void onSuccess(IMqttToken iMqttToken) {
            s.this.A0(this.f1446a, 1);
            this.f1447b.onNext(iMqttToken.getResponse());
            this.f1447b.onComplete();
            qb0.a.d("MqttDebug", "sdk 订阅主题成功==" + Arrays.toString(this.f1446a));
        }
    }

    /* JADX INFO: compiled from: MqttConnection.java */
    class e implements IMqttActionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String[] f1449a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ze0.b f1450b;

        e(String[] strArr, ze0.b bVar) {
            this.f1449a = strArr;
            this.f1450b = bVar;
        }

        @Override // org.eclipse.paho.client.mqttv3.IMqttActionListener
        public void onFailure(IMqttToken iMqttToken, Throwable th2) {
            s.this.A0(this.f1449a, 1);
            qb0.a.d("MqttDebug", "sdk unsubscribe fail ==" + Arrays.toString(this.f1449a));
            this.f1450b.onError(th2);
        }

        @Override // org.eclipse.paho.client.mqttv3.IMqttActionListener
        public void onSuccess(IMqttToken iMqttToken) {
            s.this.A0(this.f1449a, 3);
            qb0.a.d("MqttDebug", "sdk unsubscribe success ==" + Arrays.toString(this.f1449a));
            this.f1450b.onComplete();
        }
    }

    /* JADX INFO: compiled from: MqttConnection.java */
    class f implements HostnameVerifier {
        f() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            Certificate certificateB;
            try {
                certificateB = cq.c.b();
            } catch (SSLPeerUnverifiedException e11) {
                qb0.a.f("MqttConnection", "HostnameVerifier SSLPeerUnverifiedException=" + e11.getMessage());
            } catch (Exception e12) {
                qb0.a.f("MqttConnection", "HostnameVerifier Exception=" + e12.getMessage());
            }
            if (certificateB == null) {
                return false;
            }
            X509Certificate[] peerCertificateChain = sSLSession.getPeerCertificateChain();
            if (peerCertificateChain != null && peerCertificateChain.length != 0) {
                for (X509Certificate x509Certificate : peerCertificateChain) {
                    if (x509Certificate.getPublicKey().equals(certificateB.getPublicKey())) {
                        return true;
                    }
                    x509Certificate.checkValidity();
                }
                return false;
            }
            qb0.a.f("MqttConnection", "trustedCertificates=null or length=0");
            return false;
        }
    }

    public s(String str, zp.b bVar, MqttClientPersistence mqttClientPersistence) {
        this.f1424b = B0(str);
        this.f1426d = bVar;
        this.f1425c = bVar.e();
        this.f1437o = String.format("$tpiot/apps/%1$s/%2$s/api/reply", bVar.getAppType(), bVar.i());
        this.f1435m = String.format("$tpiot/app/%s/refresh/reply", this.f1425c);
        MqttConnectOptions mqttConnectOptions = new MqttConnectOptions();
        this.f1427e = mqttConnectOptions;
        mqttConnectOptions.setUserName(bVar.c());
        this.f1427e.setMqttVersion(4);
        this.f1427e.setKeepAliveInterval(235);
        this.f1427e.setHttpsHostnameVerificationEnabled(false);
        this.f1428f = o7.a.e(Collections.singletonList("-----BEGIN CERTIFICATE-----\nMIIDBzCCAe+gAwIBAgIQT5x0ma7QnINHCQvhnmzR9zANBgkqhkiG9w0BAQsFADAV\nMRMwEQYDVQQDEwp0cC1saW5rLUNBMCAXDTE4MDExOTA4Mjc1MloYDzIwNjgwMTE5\nMDgzNzUyWjAVMRMwEQYDVQQDEwp0cC1saW5rLUNBMIIBIjANBgkqhkiG9w0BAQEF\nAAOCAQ8AMIIBCgKCAQEAuGG8n5zEUN1j5wuvUz4pAIMurhKHbpfUUu+b2acFHKS6\niU9hNJWvDyhXcihY5Wz6aq9m4D5SZcgW3k31YoNNtrztDjdg2qw7AaX85S99/G0B\nVbIXktrhs34OW19WA/haDwut3dFhLem+gCRRKUXcmuqchZc84dY7JFVfhPcJci4m\nsRjLCFNO0ho9OX+MZwfO4BLaeAqKVoAor6rf4BXVtO0xjYHDKO0fb3AWLLJ4EjGe\nq6YieqPiYlPFEqRm5PrvBXTm0IuQogygyVpK4LHr/K207ZLyV33DxLLbsUgSEJVn\npZUv/WUujXjlIDgxIvyZZCYiXO3dle2/MEvpmZk6JQIDAQABo1EwTzALBgNVHQ8E\nBAMCAYYwDwYDVR0TAQH/BAUwAwEB/zAdBgNVHQ4EFgQUxu2iBRTsef5iNnsADVhM\nJDQWi6kwEAYJKwYBBAGCNxUBBAMCAQAwDQYJKoZIhvcNAQELBQADggEBAB52Majd\n+wo3cb5BsTo63z2Psbbyl4ACMUaw68NxUMy61Oihx3mcLzLJqiIZcKePiHskLqLJ\nF7QfT9TqjvizMjFJVgsLuVubUBXKBzqyN+3KKlQci0PO3mH+ObhyaE7BzV+qrS3P\ndVTgsCWFv8DkgLTRudSWxL7VwVoedc7lRz5EroGgJ33nRGCR0ngcW919tLTARDQO\npULmzulcdWeZgG+0PLX0xjJQIjFEvbOxR1Z+gxMupBz0rWFokmWYrcga8eWiWzjQ\nIa3/ASBVJ69srV77trWlfLumkChbXk9i64NXBKnce0Jmll0Y9OC1nMPqrbQKnzcn\ndSAA4fejD/qMQn0=\n-----END CERTIFICATE-----")).c();
        this.f1427e.setSSLHostnameVerifier(new f());
        this.f1429g = mqttClientPersistence;
        qb0.a.d("MqttDebug", "sdk new MqttConnection init hashCode=" + hashCode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0(String[] strArr, int i11) {
        synchronized (this.f1439q) {
            for (String str : strArr) {
                b1 b1Var = this.f1439q.get(str);
                if (b1Var != null) {
                    b1Var.g(i11);
                }
                if (i11 == 3) {
                    this.f1439q.remove(str);
                }
            }
        }
    }

    private String B0(String str) {
        if (!str.contains("://")) {
            str = "wss://" + str;
        }
        int iIndexOf = str.indexOf("://") + 3;
        if (str.indexOf(SSLClient.COLON, iIndexOf) != -1) {
            return str;
        }
        String str2 = str.startsWith("tcp://") ? ":1883" : (!str.startsWith("ssl://") && str.startsWith("ws://")) ? ":8883" : ":443";
        int iIndexOf2 = str.indexOf(MqttTopic.TOPIC_LEVEL_SEPARATOR, iIndexOf);
        if (iIndexOf2 == -1) {
            return str + str2;
        }
        return str.substring(0, iIndexOf2) + str2 + str.substring(iIndexOf2);
    }

    private void C(String[] strArr, IMqttMessageListener[] iMqttMessageListenerArr, List<String> list, List<IMqttMessageListener> list2) {
        qb0.a.d("MqttDebug", "getRealSubscribeTopic current connect" + Arrays.toString(this.f1439q.keySet().toArray()));
        synchronized (this.f1439q) {
            IMqttMessageListener iMqttMessageListener = null;
            for (int i11 = 0; i11 < strArr.length; i11++) {
                String str = strArr[i11];
                if (iMqttMessageListenerArr != null) {
                    iMqttMessageListener = iMqttMessageListenerArr[i11];
                }
                if (str.equals(this.f1437o) || str.equals(this.f1435m)) {
                    list.add(str);
                    list2.add(iMqttMessageListener);
                } else {
                    b1 b1Var = this.f1439q.get(str);
                    if (b1Var != null) {
                        b1Var.f(iMqttMessageListener);
                        if (b1Var.d()) {
                            b1Var.g(0);
                            list.add(str);
                            list2.add(iMqttMessageListener);
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("getRealSubscribeTopic getCache ThingTopic=");
                        sb2.append(str);
                        sb2.append("  code=");
                        sb2.append(b1Var.hashCode());
                        sb2.append("  listenerCode");
                        sb2.append(iMqttMessageListener != null ? Integer.valueOf(iMqttMessageListener.hashCode()) : "null");
                        qb0.a.d("MqttDebug", sb2.toString());
                    } else {
                        b1 b1Var2 = new b1(str, 0, iMqttMessageListener);
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("getRealSubscribeTopic new ThingTopic=");
                        sb3.append(str);
                        sb3.append("  code=");
                        sb3.append(b1Var2.hashCode());
                        sb3.append("  listenerCode");
                        sb3.append(iMqttMessageListener != null ? Integer.valueOf(iMqttMessageListener.hashCode()) : "null");
                        qb0.a.d("MqttDebug", sb3.toString());
                        list.add(str);
                        list2.add(iMqttMessageListener);
                        this.f1439q.put(str, b1Var2);
                    }
                }
            }
        }
    }

    private String[] D(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            b1 b1Var = this.f1439q.get(str);
            if (b1Var != null && b1Var.e()) {
                b1Var.g(2);
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    private String E() {
        StringBuilder sb2 = new StringBuilder("current mThingTopicMap:");
        if (this.f1439q.size() != 0) {
            for (b1 b1Var : this.f1439q.values()) {
                sb2.append("(topic:" + b1Var.c() + SSLClient.COLON + b1Var.b() + ")");
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void P(String str, String str2, boolean z11) throws MqttException {
        if (this.f1431i == null) {
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(5);
            this.f1430h = new ScheduledExecutorPingSender(scheduledExecutorServiceNewScheduledThreadPool);
            MqttAsyncClient mqttAsyncClient = new MqttAsyncClient(this.f1424b, this.f1425c, this.f1429g, this.f1430h, scheduledExecutorServiceNewScheduledThreadPool);
            this.f1431i = mqttAsyncClient;
            mqttAsyncClient.setCallback(this);
        }
        if (str == null) {
            this.f1427e.setSocketFactory(this.f1428f);
        } else {
            String strB0 = B0(str);
            if (strB0.startsWith("ssl://") || strB0.startsWith("wss://")) {
                this.f1427e.setSocketFactory(this.f1428f);
            } else {
                this.f1427e.setSocketFactory(null);
            }
            this.f1427e.setServerURIs(new String[]{strB0});
        }
        this.f1427e.setPassword(str2.toCharArray());
        this.f1427e.setCleanSession(z11);
    }

    public static boolean I(Throwable th2) {
        if (th2 instanceof MqttException) {
            MqttException mqttException = (MqttException) th2;
            if (mqttException.getReasonCode() == 32000 || mqttException.getReasonCode() == 32002) {
                return true;
            }
        }
        return false;
    }

    private boolean L() {
        if (this.f1439q.isEmpty()) {
            qb0.a.d("MqttDebug", "isThingTopicEmpty----1");
            return true;
        }
        qb0.a.d("MqttDebug", "isThingTopicEmpty----2--" + E());
        Iterator<b1> it = this.f1439q.values().iterator();
        while (it.hasNext()) {
            if (it.next().b() != 3) {
                qb0.a.d("MqttDebug", "isThingTopicEmpty----not empty");
                return false;
            }
        }
        qb0.a.d("MqttDebug", "isThingTopicEmpty--是空的需要disconnect");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e N(String str, String str2, Boolean bool) throws Exception {
        return bool.booleanValue() ? l0(str, str2) : ze0.a.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            qb0.a.d("MqttDebug", "connect ok");
        } else {
            qb0.a.d("MqttDebug", "connect 重连建立主题");
            m0().L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q() throws Exception {
        this.f1434l = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(io.reactivex.disposables.b bVar) throws Exception {
        qb0.a.d(f1421r, "disconnect()");
        o0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(ze0.r rVar) throws Exception {
        this.f1431i.connect(this.f1427e, null, new a(rVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(io.reactivex.disposables.b bVar) throws Exception {
        String str = f1421r;
        qb0.a.d(str, "mDelegateClient != null and the client is not connected");
        qb0.a.d(str, "Connecting {" + Arrays.toString(this.f1427e.getServerURIs()) + "} as {" + this.f1425c + "}");
        qb0.a.d(str, "Do Real connect!");
        n0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(Throwable th2) throws Exception {
        n0(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t X(MqttWireMessage mqttWireMessage) throws Exception {
        return this.f1436n.W0(1L).c1(3L, TimeUnit.SECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(String[] strArr, IMqttMessageListener[] iMqttMessageListenerArr, ze0.r rVar) throws Exception {
        qb0.a.d("MqttDebug", "sdk subscribe topicFilters=subscribe({" + Arrays.toString(strArr) + "})");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C(strArr, iMqttMessageListenerArr, arrayList, arrayList2);
        IMqttMessageListener[] iMqttMessageListenerArr2 = new IMqttMessageListener[arrayList2.size()];
        Arrays.fill(iMqttMessageListenerArr2, this);
        Y((String[]) arrayList.toArray(new String[0]), iMqttMessageListenerArr2, rVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a0(String[] strArr, ze0.b bVar) throws Exception {
        j0(D(strArr), bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0() throws Exception {
        if (L()) {
            A().G(jf0.a.c()).C();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0() throws Exception {
        if (L()) {
            A().G(jf0.a.c()).C();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0() throws Exception {
        if (L()) {
            A().G(jf0.a.c()).C();
        }
    }

    private ze0.q<MqttWireMessage> e0(final String str, final MqttMessage mqttMessage) {
        return ze0.q.o(new ze0.s() { // from class: bq.i
            @Override // ze0.s
            public final void subscribe(ze0.r rVar) throws Exception {
                this.f1391a.T(str, mqttMessage, rVar);
            }
        });
    }

    private ze0.q<Boolean> f0() {
        return ze0.q.o(new ze0.s() { // from class: bq.d
            @Override // ze0.s
            public final void subscribe(ze0.r rVar) throws Exception {
                this.f1380a.U(rVar);
            }
        }).H(new df0.g() { // from class: bq.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f1382a.V((io.reactivex.disposables.b) obj);
            }
        }).E(new df0.g() { // from class: bq.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f1384a.W((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public void R(long j11, ze0.b bVar) throws MqttException {
        if (G()) {
            this.f1431i.disconnect(j11, null, new b(bVar));
        } else {
            qb0.a.d(f1421r, "realDisconnect already not connected");
            bVar.onComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public void T(String str, MqttMessage mqttMessage, ze0.r<MqttWireMessage> rVar) throws MqttException {
        qb0.a.d("MqttDebug", "realPublish......");
        if (G()) {
            this.f1431i.publish(str, mqttMessage, (Object) null, new c(rVar));
            return;
        }
        qb0.a.d("MqttDebug", "realPublish error isConnected false");
        qb0.a.d(f1421r, "Client is not connected, so not sending message");
        rVar.onError(new MqttException(32104));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public void Y(String[] strArr, IMqttMessageListener[] iMqttMessageListenerArr, ze0.r<MqttWireMessage> rVar) throws Exception {
        qb0.a.d("MqttDebug", "sdk realSubscribe topicFilters=subscribe({" + Arrays.toString(strArr) + "})");
        String str = f1421r;
        qb0.a.d(str, "subscribe({" + Arrays.toString(strArr) + "})");
        if (strArr.length == 0) {
            qb0.a.d(str, "Available Topic is None, so not need to subscribe");
            qb0.a.d("MqttDebug", "sdk 订阅主题 已订阅");
            rVar.onComplete();
        } else {
            if (G()) {
                int[] iArr = new int[strArr.length];
                Arrays.fill(iArr, 1);
                this.f1431i.subscribe(strArr, iArr, (Object) null, new d(strArr, rVar), iMqttMessageListenerArr);
                return;
            }
            qb0.a.d(str, "Client is not connected, so not subscribe");
            A0(strArr, 3);
            rVar.onError(new MqttException(32104));
            qb0.a.d("MqttDebug", "sdk 订阅主题 client is 未连接" + Arrays.toString(strArr));
        }
    }

    private void j0(String[] strArr, ze0.b bVar) throws MqttException {
        qb0.a.d("MqttDebug", "realUnsubscribe ({" + Arrays.toString(strArr) + "})");
        if (strArr.length == 0) {
            qb0.a.d(f1421r, "Available Topic is None, so not unsubscribe");
            qb0.a.d("MqttDebug", "Available Topic is None, so not unsubscribe");
            bVar.onComplete();
        } else {
            if (G()) {
                this.f1431i.unsubscribe(strArr, (Object) null, new e(strArr, bVar));
                return;
            }
            qb0.a.d(f1421r, "Client is not connected, so not unsubscribe");
            qb0.a.d("MqttDebug", "Client is not connected, so not unsubscribe");
            A0(strArr, 3);
            bVar.onError(new MqttException(32104));
        }
    }

    private ze0.a l0(String str, String str2) {
        qb0.a.d("MqttDebug", "mqtt reset clean session true");
        return z(str, str2, true).b0().c(A().G(jf0.a.c()));
    }

    private ze0.q<MqttWireMessage> m0() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.add(this.f1437o);
        arrayList.add(this.f1435m);
        arrayList2.add(this);
        arrayList2.add(this);
        for (b1 b1Var : this.f1439q.values()) {
            if (b1Var != null && b1Var.e()) {
                arrayList.add(b1Var.c());
                if (b1Var.a() != null) {
                    arrayList2.add(b1Var.a());
                } else {
                    arrayList2.add(this);
                }
            }
        }
        final String[] strArr = (String[]) arrayList.toArray(new String[0]);
        final IMqttMessageListener[] iMqttMessageListenerArr = (IMqttMessageListener[]) arrayList2.toArray(new IMqttMessageListener[0]);
        qb0.a.d("MqttDebug", "resubscribeAfterConnect:" + Arrays.toString(strArr));
        return ze0.q.o(new ze0.s() { // from class: bq.c
            @Override // ze0.s
            public final void subscribe(ze0.r rVar) throws Exception {
                this.f1375a.Y(strArr, iMqttMessageListenerArr, rVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void n0(boolean z11) {
        this.f1433k = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void o0(boolean z11) {
        this.f1432j = z11;
    }

    private ze0.q<MqttWireMessage> p0(String str, IMqttMessageListener iMqttMessageListener) {
        return q0(new String[]{str}, new IMqttMessageListener[]{iMqttMessageListener});
    }

    private ze0.q<MqttWireMessage> q0(final String[] strArr, final IMqttMessageListener[] iMqttMessageListenerArr) {
        return ze0.q.o(new ze0.s() { // from class: bq.n
            @Override // ze0.s
            public final void subscribe(ze0.r rVar) throws Exception {
                this.f1403a.Z(strArr, iMqttMessageListenerArr, rVar);
            }
        });
    }

    private ze0.a v0(String str) {
        return w0(new String[]{str});
    }

    private MqttMessage w() {
        return new MqttMessage(f1422s.u(new AuthParams(this.f1426d.getAppType(), this.f1426d.i(), this.f1426d.f())).getBytes());
    }

    private ze0.a w0(final String[] strArr) {
        return ze0.a.g(new ze0.d() { // from class: bq.r
            @Override // ze0.d
            public final void a(ze0.b bVar) throws Exception {
                this.f1418a.a0(strArr, bVar);
            }
        });
    }

    private ze0.q<Boolean> x() {
        if (!this.f1433k) {
            if (this.f1432j) {
                return f0();
            }
            qb0.a.d(f1421r, "mDelegateClient != null and the client is connected and notify!");
            n0(false);
            o0(false);
            return ze0.q.h0(Boolean.TRUE);
        }
        String str = f1421r;
        qb0.a.d(str, "mDelegateClient != null and the client is connecting. Connect return directly.");
        qb0.a.d(str, "Connect return:mIsConnecting:" + this.f1433k + ".disconnected:" + this.f1432j);
        return ze0.q.L(new MqttException(32110));
    }

    private ze0.q<Boolean> z(final String str, final String str2, final boolean z11) {
        return ze0.a.q(new df0.a() { // from class: bq.b
            @Override // df0.a
            public final void run() throws Exception {
                this.f1365a.P(str, str2, z11);
            }
        }).d(x());
    }

    public ze0.a A() {
        qb0.a.d("MqttDebug", "disconnect QUIESCE_TIMEOUT");
        return B(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
    }

    public ze0.a B(final long j11) {
        return ze0.a.g(new ze0.d() { // from class: bq.a
            @Override // ze0.d
            public final void a(ze0.b bVar) throws Exception {
                this.f1361a.R(j11, bVar);
            }
        }).o(new df0.g() { // from class: bq.j
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f1395a.S((io.reactivex.disposables.b) obj);
            }
        });
    }

    public boolean G() {
        MqttAsyncClient mqttAsyncClient = this.f1431i;
        return mqttAsyncClient != null && mqttAsyncClient.isConnected();
    }

    public boolean H() {
        return this.f1434l;
    }

    public boolean J(String str) {
        qb0.a.d("MqttDebug", "isThingEventTopicSubscribe disconnect=" + this.f1432j);
        b1 b1Var = this.f1439q.get(String.format("$tpiot/things/%s/events/accepted", str));
        return b1Var != null && b1Var.e();
    }

    public boolean K(String str) {
        qb0.a.d("MqttDebug", "isThingMapTopicSubscribe disconnect=" + this.f1432j);
        b1 b1Var = this.f1439q.get(String.format("$tpiot/things/%s/real-time-map/download", str));
        return b1Var != null && b1Var.e();
    }

    public boolean M(String str) {
        qb0.a.d("MqttDebug", "isThingTopicSubscribe disconnect=" + this.f1432j);
        b1 b1Var = this.f1439q.get(String.format("$tpiot/things/%s/shadow/update/accepted", str));
        return b1Var != null && b1Var.e();
    }

    @Override // org.eclipse.paho.client.mqttv3.MqttCallbackExtended
    public void connectComplete(boolean z11, String str) {
        qb0.a.d(f1421r, "connectComplete(" + z11 + SSLClient.COMMA + str + ")");
        o0(false);
    }

    @Override // org.eclipse.paho.client.mqttv3.MqttCallback
    public void connectionLost(Throwable th2) {
        qb0.a.g(f1421r, th2, "connectionLost", new Object[0]);
        o0(true);
        if (this.f1427e.isAutomaticReconnect()) {
            this.f1430h.schedule(100L);
        } else {
            A().C();
        }
    }

    public ze0.q<Boolean> k0() {
        return e0(String.format("$tpiot/app/%s/refresh", this.f1425c), w()).A0(1L, new g()).P(new df0.l() { // from class: bq.h
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f1389a.X((MqttWireMessage) obj);
            }
        }).t0(Boolean.FALSE);
    }

    @Override // org.eclipse.paho.client.mqttv3.MqttCallback, org.eclipse.paho.client.mqttv3.IMqttMessageListener
    public void messageArrived(String str, MqttMessage mqttMessage) throws Exception {
        ze0.g<RelayReplyResult> gVarRemove;
        qb0.a.d(f1421r, "messageArrived(" + str + ",{" + mqttMessage.toString() + "})");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("sdk messageArrived(");
        sb2.append(str);
        sb2.append(")");
        qb0.a.d("MqttDebug", sb2.toString());
        if (str.equals(this.f1437o)) {
            AsyncResult asyncResult = (AsyncResult) f1422s.l(mqttMessage.toString(), AsyncResult.class);
            Iterator<u> it = this.f1438p.iterator();
            while (it.hasNext()) {
                it.next().c(asyncResult);
            }
            return;
        }
        if (str.equals(this.f1435m)) {
            this.f1436n.onNext(Boolean.valueOf(((AsyncResult) f1422s.l(mqttMessage.toString(), AsyncResult.class)).getCode() == 0));
            return;
        }
        if (str.contains("relay/request/get/reply")) {
            RelayReplyResult relayReplyResult = (RelayReplyResult) f1422s.l(mqttMessage.toString(), RelayReplyResult.class);
            if (relayReplyResult == null || relayReplyResult.getClientToken() == null || (gVarRemove = this.f1423a.remove(relayReplyResult.getClientToken())) == null) {
                return;
            }
            gVarRemove.onNext(relayReplyResult);
            gVarRemove.onComplete();
            return;
        }
        b1 b1Var = this.f1439q.get(str);
        if (b1Var == null || b1Var.a() == null) {
            return;
        }
        qb0.a.d("MqttDebug", "messageArrived(" + str + "---callback out");
        b1Var.a().messageArrived(str, mqttMessage);
    }

    public ze0.a r0(String str, IMqttMessageListener iMqttMessageListener) {
        return p0(String.format("$tpiot/things/%s/events/accepted", str), iMqttMessageListener).b0();
    }

    public ze0.a s0(String str, IMqttMessageListener iMqttMessageListener) {
        return p0(String.format("$tpiot/things/%s/real-time-map/download", str), iMqttMessageListener).b0();
    }

    public ze0.a t0(String str) {
        return p0(String.format("$tpiot/things/%s/relay/request/get/reply", str), null).b0();
    }

    public ze0.a u0(String str, IMqttMessageListener iMqttMessageListener) {
        return p0(String.format("$tpiot/things/%s/shadow/update/accepted", str), iMqttMessageListener).b0();
    }

    public void v(u uVar) {
        this.f1438p.add(uVar);
    }

    public ze0.a x0(String str) {
        return v0(String.format("$tpiot/things/%s/events/accepted", str)).l(new df0.a() { // from class: bq.k
            @Override // df0.a
            public final void run() throws Exception {
                this.f1397a.b0();
            }
        });
    }

    public ze0.q<Boolean> y(final String str, final String str2) {
        return ze0.q.h0(Boolean.valueOf(H())).T(new df0.l() { // from class: bq.o
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f1409a.N(str, str2, (Boolean) obj);
            }
        }).d(z(str, str2, false)).G(new df0.g() { // from class: bq.p
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f1414a.O((Boolean) obj);
            }
        }).B(new df0.a() { // from class: bq.q
            @Override // df0.a
            public final void run() throws Exception {
                this.f1416a.Q();
            }
        });
    }

    public ze0.a y0(String str) {
        return v0(String.format("$tpiot/things/%s/real-time-map/download", str)).l(new df0.a() { // from class: bq.m
            @Override // df0.a
            public final void run() throws Exception {
                this.f1401a.c0();
            }
        });
    }

    public ze0.a z0(String str) {
        return v0(String.format("$tpiot/things/%s/shadow/update/accepted", str)).l(new df0.a() { // from class: bq.l
            @Override // df0.a
            public final void run() throws Exception {
                this.f1399a.d0();
            }
        });
    }

    @Override // org.eclipse.paho.client.mqttv3.MqttCallback
    public void deliveryComplete(IMqttDeliveryToken iMqttDeliveryToken) {
    }
}

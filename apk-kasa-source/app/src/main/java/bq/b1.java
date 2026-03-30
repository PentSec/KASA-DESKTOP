package bq;

import org.eclipse.paho.client.mqttv3.IMqttMessageListener;

/* JADX INFO: compiled from: ThingTopic.java */
/* JADX INFO: loaded from: classes4.dex */
public class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IMqttMessageListener f1374c;

    public b1(String str, int i11, IMqttMessageListener iMqttMessageListener) {
        this.f1372a = str;
        this.f1373b = i11;
        this.f1374c = iMqttMessageListener;
    }

    public IMqttMessageListener a() {
        return this.f1374c;
    }

    public int b() {
        return this.f1373b;
    }

    public String c() {
        return this.f1372a;
    }

    public boolean d() {
        int i11 = this.f1373b;
        return (i11 == 0 || i11 == 1) ? false : true;
    }

    public boolean e() {
        int i11 = this.f1373b;
        return i11 == 0 || i11 == 1;
    }

    public void f(IMqttMessageListener iMqttMessageListener) {
        this.f1374c = iMqttMessageListener;
    }

    public void g(int i11) {
        this.f1373b = i11;
    }
}

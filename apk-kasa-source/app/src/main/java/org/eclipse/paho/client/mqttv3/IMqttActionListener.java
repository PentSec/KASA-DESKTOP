package org.eclipse.paho.client.mqttv3;

/* JADX INFO: loaded from: classes8.dex */
public interface IMqttActionListener {
    void onFailure(IMqttToken iMqttToken, Throwable th2);

    void onSuccess(IMqttToken iMqttToken);
}

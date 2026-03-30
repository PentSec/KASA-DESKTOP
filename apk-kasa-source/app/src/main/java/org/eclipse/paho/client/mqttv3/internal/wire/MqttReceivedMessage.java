package org.eclipse.paho.client.mqttv3.internal.wire;

import org.eclipse.paho.client.mqttv3.MqttMessage;

/* JADX INFO: loaded from: classes8.dex */
public class MqttReceivedMessage extends MqttMessage {
    public int getMessageId() {
        return super.getId();
    }

    @Override // org.eclipse.paho.client.mqttv3.MqttMessage
    public void setDuplicate(boolean z11) {
        super.setDuplicate(z11);
    }

    public void setMessageId(int i11) {
        super.setId(i11);
    }
}

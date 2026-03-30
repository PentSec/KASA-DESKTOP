package org.eclipse.paho.client.mqttv3.internal.wire;

/* JADX INFO: loaded from: classes8.dex */
public abstract class MqttAck extends MqttWireMessage {
    public MqttAck(byte b11) {
        super(b11);
    }

    @Override // org.eclipse.paho.client.mqttv3.internal.wire.MqttWireMessage
    protected byte getMessageInfo() {
        return (byte) 0;
    }

    @Override // org.eclipse.paho.client.mqttv3.internal.wire.MqttWireMessage
    public String toString() {
        return String.valueOf(super.toString()) + " msgId " + this.msgId;
    }
}

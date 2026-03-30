package org.eclipse.paho.client.mqttv3.internal;

import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttSecurityException;

/* JADX INFO: loaded from: classes8.dex */
public class ExceptionHelper {
    private ExceptionHelper() {
    }

    public static MqttException createMqttException(int i11) {
        return (i11 == 4 || i11 == 5) ? new MqttSecurityException(i11) : new MqttException(i11);
    }

    public static boolean isClassAvailable(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static MqttException createMqttException(Throwable th2) {
        if (th2.getClass().getName().equals("java.security.GeneralSecurityException")) {
            return new MqttSecurityException(th2);
        }
        return new MqttException(th2);
    }
}

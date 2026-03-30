package bq;

import android.util.Log;
import java.text.MessageFormat;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import org.eclipse.paho.client.mqttv3.logging.Logger;

/* JADX INFO: compiled from: MqttLogger.java */
/* JADX INFO: loaded from: classes4.dex */
public class t implements Logger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ResourceBundle f1457a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1458b = null;

    private String a(String str, Object[] objArr) {
        if (!str.contains("=====")) {
            str = MessageFormat.format(b(this.f1457a, str), objArr);
        }
        return this.f1458b + ": " + str;
    }

    private String b(ResourceBundle resourceBundle, String str) {
        try {
            return resourceBundle.getString(str);
        } catch (MissingResourceException unused) {
            return str;
        }
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void config(String str, String str2, String str3) {
        config(str, str2, str3, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void fine(String str, String str2, String str3) {
        fine(str, str2, str3, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void finer(String str, String str2, String str3) {
        finer(str, str2, str3, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void finest(String str, String str2, String str3) {
        finest(str, str2, str3, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public String formatMessage(String str, Object[] objArr) {
        try {
            return this.f1457a.getString(str);
        } catch (MissingResourceException unused) {
            return str;
        }
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void info(String str, String str2, String str3) {
        info(str, str2, str3, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void initialise(ResourceBundle resourceBundle, String str, String str2) {
        this.f1457a = resourceBundle;
        this.f1458b = str;
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public boolean isLoggable(int i11) {
        return true;
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void log(int i11, String str, String str2, String str3, Object[] objArr, Throwable th2) {
        if (i11 == 2) {
            if (th2 != null) {
                Log.v(str + "-" + str2, a(str3, objArr), th2);
                return;
            }
            Log.v(str + "-" + str2, a(str3, objArr));
            return;
        }
        if (i11 == 3) {
            if (th2 != null) {
                Log.d(str + "-" + str2, a(str3, objArr), th2);
                return;
            }
            Log.d(str + "-" + str2, a(str3, objArr));
            return;
        }
        if (i11 == 4) {
            if (th2 != null) {
                Log.i(str + "-" + str2, a(str3, objArr), th2);
                return;
            }
            Log.i(str + "-" + str2, a(str3, objArr));
            return;
        }
        if (i11 == 5) {
            if (th2 != null) {
                Log.w(str + "-" + str2, a(str3, objArr), th2);
                return;
            }
            Log.w(str + "-" + str2, a(str3, objArr));
            return;
        }
        if (i11 != 6) {
            if (th2 != null) {
                Log.wtf(str + "-" + str2, a(str3, objArr), th2);
                return;
            }
            Log.wtf(str + "-" + str2, a(str3, objArr));
            return;
        }
        if (th2 != null) {
            Log.e(str + "-" + str2, a(str3, objArr), th2);
            return;
        }
        Log.e(str + "-" + str2, a(str3, objArr));
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void severe(String str, String str2, String str3) {
        severe(str, str2, str3, null, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void warning(String str, String str2, String str3) {
        warning(str, str2, str3, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void config(String str, String str2, String str3, Object[] objArr) {
        config(str, str2, str3, objArr, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void fine(String str, String str2, String str3, Object[] objArr) {
        fine(str, str2, str3, objArr, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void finer(String str, String str2, String str3, Object[] objArr) {
        finer(str, str2, str3, objArr, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void finest(String str, String str2, String str3, Object[] objArr) {
        finest(str, str2, str3, objArr, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void info(String str, String str2, String str3, Object[] objArr) {
        info(str, str2, str3, objArr, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void severe(String str, String str2, String str3, Object[] objArr) {
        severe(str, str2, str3, objArr, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void warning(String str, String str2, String str3, Object[] objArr) {
        warning(str, str2, str3, objArr, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void config(String str, String str2, String str3, Object[] objArr, Throwable th2) {
        log(3, str, str2, str3, objArr, th2);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void fine(String str, String str2, String str3, Object[] objArr, Throwable th2) {
        log(3, str, str2, str3, objArr, th2);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void finer(String str, String str2, String str3, Object[] objArr, Throwable th2) {
        log(2, str, str2, str3, objArr, th2);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void finest(String str, String str2, String str3, Object[] objArr, Throwable th2) {
        log(2, str, str2, str3, objArr, th2);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void info(String str, String str2, String str3, Object[] objArr, Throwable th2) {
        log(4, str, str2, str3, objArr, th2);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void severe(String str, String str2, String str3, Object[] objArr, Throwable th2) {
        log(6, str, str2, str3, objArr, th2);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void warning(String str, String str2, String str3, Object[] objArr, Throwable th2) {
        log(5, str, str2, str3, objArr, th2);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void setResourceName(String str) {
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void dumpTrace() {
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void trace(int i11, String str, String str2, String str3, Object[] objArr, Throwable th2) {
    }
}

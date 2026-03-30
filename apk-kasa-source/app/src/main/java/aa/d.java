package aa;

import android.app.Application;
import com.tplinkra.iot.messagebroker.MessageBrokerFactory;
import com.tplinkra.notifications.Notifications;

/* JADX INFO: compiled from: SettingDependencyInjectorInstance.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f190c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Notifications f191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Application f192b;

    public d(Application application) {
        this.f192b = application;
    }

    @Override // aa.c
    public Notifications getSettings() {
        if (this.f191a == null) {
            synchronized (f190c) {
                this.f191a = new b(MessageBrokerFactory.getDefaultMessageBroker());
            }
        }
        return this.f191a;
    }
}

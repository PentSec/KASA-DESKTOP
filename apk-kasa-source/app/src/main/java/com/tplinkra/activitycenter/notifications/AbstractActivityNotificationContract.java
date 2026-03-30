package com.tplinkra.activitycenter.notifications;

import com.tplinkra.iot.activities.Activity;
import com.tplinkra.iot.events.Message;
import com.tplinkra.iot.events.localization.EventLocalizer;
import com.tplinkra.iot.exceptions.GeneralException;
import com.tplinkra.iot.notifications.NotificationContract;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractActivityNotificationContract implements NotificationContract {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Message f72113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Activity f72114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected EventLocalizer f72115c;

    public static Constructor<NotificationContract> a(Class<? extends AbstractActivityNotificationContract> cls) {
        try {
            return cls.getConstructor(Message.class, Activity.class);
        } catch (Exception e11) {
            throw new GeneralException(e11);
        }
    }
}

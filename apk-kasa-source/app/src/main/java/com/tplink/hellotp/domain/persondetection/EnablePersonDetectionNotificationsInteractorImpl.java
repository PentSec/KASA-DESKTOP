package com.tplink.hellotp.domain.persondetection;

import com.tplink.hellotp.features.device.notification.DeviceNotificationSettingType;
import com.tplink.hellotp.util.r;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.common.date.DayOfWeek;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.events.EventType;
import com.tplinkra.notifications.impl.CreateNotificationSettingsResponse;
import com.tplinkra.notifications.impl.UpdateNotificationSettingsResponse;
import com.tplinkra.notifications.model.NotificationSetting;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.q;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.v0;
import td0.c;

/* JADX INFO: compiled from: EnablePersonDetectionNotificationsInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0001\u001bB\u000f\u0012\u0006\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\"\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0002J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0002J%\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, d2 = {"Lcom/tplink/hellotp/domain/persondetection/EnablePersonDetectionNotificationsInteractorImpl;", "Lv8/a;", "Lcom/tplink/hellotp/domain/persondetection/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "enableSetting", "Lcom/tplinkra/notifications/model/NotificationSetting;", "T0", "", "curSettings", "U0", "notificationSetting", "W0", "S0", PreviewAudio.AUDIO_ENABLE, "j0", "(Lcom/tplinkra/iot/devices/DeviceContext;ZLkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplink/hellotp/features/notification/a;", "l", "Lcom/tplink/hellotp/features/notification/a;", "V0", "()Lcom/tplink/hellotp/features/notification/a;", "notificationSettingRepository", "<init>", "(Lcom/tplink/hellotp/features/notification/a;)V", "m", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class EnablePersonDetectionNotificationsInteractorImpl extends v8.a implements b {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f11410n = b.class.getSimpleName();

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.features.notification.a notificationSettingRepository;

    public EnablePersonDetectionNotificationsInteractorImpl(com.tplink.hellotp.features.notification.a notificationSettingRepository) {
        j.h(notificationSettingRepository, "notificationSettingRepository");
        this.notificationSettingRepository = notificationSettingRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NotificationSetting S0(NotificationSetting notificationSetting) {
        mo.b bVar = new mo.b();
        this.notificationSettingRepository.a(notificationSetting, bVar);
        IOTResponse iOTResponseK = bVar.k();
        if (!c.q(iOTResponseK)) {
            r.b(f11410n, c.a(iOTResponseK));
            return null;
        }
        Object data = iOTResponseK.getData();
        j.f(data, "null cannot be cast to non-null type com.tplinkra.notifications.impl.CreateNotificationSettingsResponse");
        List<NotificationSetting> settings = ((CreateNotificationSettingsResponse) data).getSettings();
        j.g(settings, "settings");
        return (NotificationSetting) CollectionsKt___CollectionsKt.N(settings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NotificationSetting T0(DeviceContext deviceContext, boolean enableSetting) {
        NotificationSetting notificationSettingK = be.a.a().u(Boolean.valueOf(enableSetting)).x(Boolean.FALSE).s(kotlin.collections.r.n(DayOfWeek.SUNDAY, DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY, DayOfWeek.THURSDAY, DayOfWeek.FRIDAY, DayOfWeek.SATURDAY)).y(be.b.l(null)).v(be.b.e(null)).t(deviceContext).k(DeviceNotificationSettingType.INTELLIGENCE_DETECTION, q.d(EventType.DEVICE_PERSON_DETECTED.getName()));
        j.g(notificationSettingK, "builder()\n              …RSON_DETECTED.getName()))");
        return notificationSettingK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NotificationSetting U0(List<? extends NotificationSetting> curSettings, DeviceContext deviceContext) {
        return be.b.c(deviceContext, DeviceNotificationSettingType.INTELLIGENCE_DETECTION, curSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NotificationSetting W0(NotificationSetting notificationSetting) {
        mo.b bVar = new mo.b();
        this.notificationSettingRepository.i(notificationSetting, bVar);
        IOTResponse iOTResponseK = bVar.k();
        if (!c.c(iOTResponseK, UpdateNotificationSettingsResponse.class)) {
            r.b(f11410n, c.a(iOTResponseK));
            return null;
        }
        Object data = iOTResponseK.getData();
        j.f(data, "null cannot be cast to non-null type com.tplinkra.notifications.impl.UpdateNotificationSettingsResponse");
        List<NotificationSetting> settings = ((UpdateNotificationSettingsResponse) data).getSettings();
        j.g(settings, "settings");
        return (NotificationSetting) CollectionsKt___CollectionsKt.N(settings);
    }

    /* JADX INFO: renamed from: V0, reason: from getter */
    public final com.tplink.hellotp.features.notification.a getNotificationSettingRepository() {
        return this.notificationSettingRepository;
    }

    @Override // com.tplink.hellotp.domain.persondetection.b
    public Object j0(DeviceContext deviceContext, boolean z11, kotlin.coroutines.c<? super NotificationSetting> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new EnablePersonDetectionNotificationsInteractorImpl$enablePersonDetectionNotifications$2(this, deviceContext, z11, null), cVar);
    }
}

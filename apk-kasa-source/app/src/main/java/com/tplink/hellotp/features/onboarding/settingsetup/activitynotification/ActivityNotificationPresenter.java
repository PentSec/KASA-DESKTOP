package com.tplink.hellotp.features.onboarding.settingsetup.activitynotification;

import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.features.device.notification.DeviceNotificationSettingType;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.r;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfigParams;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.date.DayOfWeek;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.iot.events.EventType;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.notifications.impl.CreateNotificationSettingsRequest;
import com.tplinkra.notifications.impl.RetrieveNotificationSettingsRequest;
import com.tplinkra.notifications.impl.RetrieveNotificationSettingsResponse;
import com.tplinkra.notifications.impl.UpdateNotificationSettingsRequest;
import com.tplinkra.notifications.model.ChannelSettings;
import com.tplinkra.notifications.model.EventSetting;
import com.tplinkra.notifications.model.NotificationSetting;
import com.tplinkra.notifications.model.NotificationSettingMeta;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityNotificationPresenter extends com.tplink.hellotp.ui.mvp.a<Object> implements com.tplink.hellotp.features.onboarding.settingsetup.activitynotification.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private aa.b f19404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Resources f19405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private UserContext f19406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DeviceContext f19407e;

    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f19408c;

        a(boolean z11) {
            this.f19408c = z11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e("GifHeaderParser", "Notification setting list: onComplete");
            List<NotificationSetting> settings = ((RetrieveNotificationSettingsResponse) iOTResponse.getData()).getSettings();
            if (!ActivityNotificationPresenter.this.X8(settings, "key.device-offline")) {
                ActivityNotificationPresenter.this.G8(EventConstants.Device.NAME_OFFLINE);
            }
            NotificationSetting notificationSettingV8 = ActivityNotificationPresenter.this.V8(settings);
            if (notificationSettingV8 == null) {
                ActivityNotificationPresenter.this.D8(this.f19408c);
            } else {
                notificationSettingV8.setEnabled(Boolean.valueOf(this.f19408c));
                ActivityNotificationPresenter.this.J8(notificationSettingV8);
            }
            if (t8.a.INSTANCE.b(ActivityNotificationPresenter.this.f19407e)) {
                NotificationSetting notificationSettingW8 = ActivityNotificationPresenter.this.W8(settings);
                if (notificationSettingW8 == null) {
                    ActivityNotificationPresenter.this.F8(this.f19408c);
                } else {
                    notificationSettingW8.setEnabled(Boolean.valueOf(this.f19408c));
                    ActivityNotificationPresenter.this.J8(notificationSettingW8);
                }
            }
            if (ActivityNotificationPresenter.this.Y8(settings)) {
                return;
            }
            ActivityNotificationPresenter.this.H8(this.f19408c);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b("GifHeaderParser", Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b("GifHeaderParser", "Notification setting list: onFailed");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            ActivityNotificationPresenter activityNotificationPresenter = ActivityNotificationPresenter.this;
            activityNotificationPresenter.Z8(activityNotificationPresenter.f19407e, iOTResponse);
        }
    }

    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e("GifHeaderParser", "Create universal settings: onComplete");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b("GifHeaderParser", Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b("GifHeaderParser", "Create universal settings: onFailed");
        }
    }

    class c extends AndroidResponseHandler {
        c() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e("GifHeaderParser", "KC onboarding Notification setting create: onComplete");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b("GifHeaderParser", Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b("GifHeaderParser", "KC onboarding Notification setting create: onFailed");
        }
    }

    class d extends AndroidResponseHandler {
        d() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e("GifHeaderParser", "KC onboarding Notification setting create: onComplete");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b("GifHeaderParser", Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b("GifHeaderParser", "KC onboarding Notification setting create: onFailed");
        }
    }

    public ActivityNotificationPresenter(DeviceContext deviceContext, UserContext userContext, aa.b bVar, Resources resources) {
        this.f19407e = deviceContext;
        this.f19406d = userContext;
        this.f19404b = bVar;
        this.f19405c = resources;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D8(boolean z11) {
        E8(be.a.a().x(Boolean.FALSE).s(new ArrayList<DayOfWeek>() { // from class: com.tplink.hellotp.features.onboarding.settingsetup.activitynotification.ActivityNotificationPresenter.5
            {
                add(DayOfWeek.SUNDAY);
                add(DayOfWeek.MONDAY);
                add(DayOfWeek.TUESDAY);
                add(DayOfWeek.WEDNESDAY);
                add(DayOfWeek.THURSDAY);
                add(DayOfWeek.FRIDAY);
                add(DayOfWeek.SATURDAY);
            }
        }).y(be.b.l(null)).v(be.b.e(null)).u(Boolean.valueOf(z11)).z(Boolean.TRUE).t(this.f19407e).i());
    }

    private void E8(NotificationSetting notificationSetting) {
        this.f19404b.invoke(new IOTRequest(ContextFactory.b(this.f19406d, null), CreateNotificationSettingsRequest.builder().channelSettings(NotificationSetting.builder().channels(ChannelSettings.builder().push(true).build()).build()).notificationSetting(notificationSetting).build()), new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F8(boolean z11) {
        E8(be.a.a().x(Boolean.FALSE).s(new ArrayList<DayOfWeek>() { // from class: com.tplink.hellotp.features.onboarding.settingsetup.activitynotification.ActivityNotificationPresenter.6
            {
                add(DayOfWeek.SUNDAY);
                add(DayOfWeek.MONDAY);
                add(DayOfWeek.TUESDAY);
                add(DayOfWeek.WEDNESDAY);
                add(DayOfWeek.THURSDAY);
                add(DayOfWeek.FRIDAY);
                add(DayOfWeek.SATURDAY);
            }
        }).y(be.b.l(null)).v(be.b.e(null)).u(Boolean.valueOf(z11)).z(Boolean.TRUE).t(this.f19407e).k(DeviceNotificationSettingType.INTELLIGENCE_DETECTION, Arrays.asList(EventType.DEVICE_RING.getName())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G8(String str) {
        EventSetting eventSetting = new EventSetting();
        eventSetting.setNames(Arrays.asList(str));
        eventSetting.setTypes(Arrays.asList(EventType.DEVICE_LOCK.getType()));
        NotificationSetting.Builder builderEvent = NotificationSetting.builder().meta(NotificationSettingMeta.builder().alias(this.f19405c.getString(p.notification_setting_device_offline)).localeKey("key.device-offline").groupKey(RobotCleanConfigParams.TYPE_GLOBAL).build()).event(eventSetting);
        Boolean bool = Boolean.TRUE;
        NotificationSetting notificationSettingBuild = builderEvent.enabled(bool).evaluate(bool).build();
        CreateNotificationSettingsRequest createNotificationSettingsRequest = new CreateNotificationSettingsRequest();
        createNotificationSettingsRequest.setSettings(Arrays.asList(notificationSettingBuild));
        this.f19404b.invoke(new IOTRequest(ContextFactory.b(this.f19406d, null), createNotificationSettingsRequest), new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H8(boolean z11) {
        E8(be.a.a().u(Boolean.valueOf(z11)).t(this.f19407e).j(DeviceNotificationSettingType.VIDEO_SUMMARY));
    }

    private void I8(boolean z11) {
        this.f19404b.invoke(new IOTRequest(ContextFactory.b(this.f19406d, null), new RetrieveNotificationSettingsRequest()), new a(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J8(NotificationSetting notificationSetting) {
        this.f19404b.invoke(new IOTRequest(ContextFactory.b(this.f19406d, null), UpdateNotificationSettingsRequest.builder().notificationSetting(notificationSetting).build()), new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public NotificationSetting V8(List<NotificationSetting> list) {
        return be.b.c(this.f19407e, DeviceNotificationSettingType.MAIN, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public NotificationSetting W8(List<NotificationSetting> list) {
        return be.b.i(this.f19407e, list, EventType.DEVICE_RING.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean X8(List<NotificationSetting> list, String str) {
        if (list != null && !list.isEmpty()) {
            for (NotificationSetting notificationSetting : list) {
                if (notificationSetting.getMeta() != null && !TextUtils.isEmpty(notificationSetting.getMeta().getKey()) && notificationSetting.getMeta().getKey().equalsIgnoreCase(str)) {
                    r.e("GifHeaderParser", "hasPredefinedUniversalSetting: true " + str);
                    return true;
                }
            }
            r.e("GifHeaderParser", "hasPredefinedUniversalSetting: false " + str);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Y8(List<NotificationSetting> list) {
        boolean z11 = be.b.c(this.f19407e, DeviceNotificationSettingType.VIDEO_SUMMARY, list) != null;
        r.e("GifHeaderParser", "hasVideoSummaryNotificationSetting: " + z11);
        return z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z8(DeviceContext deviceContext, IOTResponse iOTResponse) {
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_control").e(FirebaseAnalytics.Param.METHOD, "createNotificationSettings").c("value", 1).c("error_code", AnalyticsUtil.e(iOTResponse)).e("context", ResetParams.ON_BOARDING).g(AnalyticsUtil.a(deviceContext)).h());
    }

    @Override // com.tplink.hellotp.features.onboarding.settingsetup.activitynotification.a
    public void m5(boolean z11) {
        I8(z11);
    }
}

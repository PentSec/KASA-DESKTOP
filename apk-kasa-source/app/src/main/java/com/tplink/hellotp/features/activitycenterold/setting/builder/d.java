package com.tplink.hellotp.features.activitycenterold.setting.builder;

import android.util.Log;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.notifications.AbstractNotifications;
import com.tplinkra.notifications.Notifications;
import com.tplinkra.notifications.impl.CreateNotificationSettingsRequest;
import com.tplinkra.notifications.impl.CreateNotificationSettingsResponse;
import com.tplinkra.notifications.impl.UpdateNotificationSettingsRequest;
import com.tplinkra.notifications.impl.UpdateNotificationSettingsResponse;
import com.tplinkra.notifications.model.ChannelSettings;
import com.tplinkra.notifications.model.NotificationSetting;

/* JADX INFO: compiled from: SettingBuilderPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends com.tplink.hellotp.ui.mvp.a<c> implements com.tplink.hellotp.features.activitycenterold.setting.builder.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Notifications f12025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private zd0.a f12026c;

    /* JADX INFO: compiled from: SettingBuilderPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e("GifHeaderParser", "Notification setting create: onComplete");
            CreateNotificationSettingsResponse createNotificationSettingsResponse = (CreateNotificationSettingsResponse) iOTResponse.getData();
            if (d.this.C8()) {
                d.this.B8().Mb(createNotificationSettingsResponse.getSettings().get(0));
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b("GifHeaderParser", Log.getStackTraceString(iOTResponse.getException()));
            if (d.this.C8()) {
                d.this.B8().z();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b("GifHeaderParser", "Notification setting create: onFailed");
            if (d.this.C8()) {
                d.this.B8().z();
            }
        }
    }

    /* JADX INFO: compiled from: SettingBuilderPresenter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a("GifHeaderParser", "Notification setting update: onComplete");
            if (!td0.c.q(iOTResponse)) {
                if (d.this.C8()) {
                    d.this.B8().z();
                }
            } else {
                UpdateNotificationSettingsResponse updateNotificationSettingsResponse = (UpdateNotificationSettingsResponse) iOTResponse.getData();
                if (d.this.C8()) {
                    d.this.B8().Ge(updateNotificationSettingsResponse.getSettings().get(0));
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b("GifHeaderParser", Log.getStackTraceString(iOTResponse.getException()));
            if (d.this.C8()) {
                d.this.B8().z();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b("GifHeaderParser", "Notification setting update: onFailed");
            if (d.this.C8()) {
                d.this.B8().z();
            }
        }
    }

    public d(Notifications notifications, zd0.a aVar) {
        this.f12025b = notifications;
        this.f12026c = aVar;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.setting.builder.b
    public void d7(com.tplink.hellotp.features.activitycenterold.setting.builder.a aVar) {
        NotificationSetting notificationSettingBuild = NotificationSetting.builder().channels(ChannelSettings.builder().push(true).build()).build();
        ((AbstractNotifications) this.f12025b).invoke(new IOTRequest(ContextFactory.b(td0.c.o(this.f12026c), null), CreateNotificationSettingsRequest.builder().channelSettings(notificationSettingBuild).notificationSetting(aVar.c()).build()), new a());
    }

    @Override // com.tplink.hellotp.features.activitycenterold.setting.builder.b
    public void r5(com.tplink.hellotp.features.activitycenterold.setting.builder.a aVar) {
        NotificationSetting notificationSettingBuild = NotificationSetting.builder().channels(ChannelSettings.builder().push(true).build()).build();
        NotificationSetting notificationSettingC = aVar.c();
        notificationSettingC.setId(aVar.j());
        ((AbstractNotifications) this.f12025b).invoke(new IOTRequest(ContextFactory.b(td0.c.o(this.f12026c), null), UpdateNotificationSettingsRequest.builder().channelSettings(notificationSettingBuild).notificationSetting(notificationSettingC).build()), new b());
    }
}

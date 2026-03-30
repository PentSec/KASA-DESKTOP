package com.tplink.hellotp.features.activitycenterold.setting.overheatsetting;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.Nullable;
import androidx.core.app.JobIntentService;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.c;
import com.tplink.hellotp.util.r;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfigParams;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.notifications.impl.CreateNotificationSettingsRequest;
import com.tplinkra.notifications.impl.RetrieveNotificationSettingsRequest;
import com.tplinkra.notifications.impl.RetrieveNotificationSettingsResponse;
import com.tplinkra.notifications.model.EventSetting;
import com.tplinkra.notifications.model.NotificationSetting;
import com.tplinkra.notifications.model.NotificationSettingMeta;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class OverheatNotificationSettingCreateService extends JobIntentService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f12043a = "OverheatNotificationSettingCreateService";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f12044b = com.tplink.hellotp.service.b.a();

    class a extends c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            OverheatNotificationSettingCreateService.this.e(iOTResponse);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (td0.c.k(iOTResponse) != null) {
                r.a(OverheatNotificationSettingCreateService.f12043a, td0.c.k(iOTResponse));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (td0.c.j(iOTResponse) != null) {
                r.a(OverheatNotificationSettingCreateService.f12043a, td0.c.j(iOTResponse));
            }
        }
    }

    class b extends c {
        b(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            OverheatNotificationSettingCreateService.this.i();
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (td0.c.k(iOTResponse) != null) {
                r.a(OverheatNotificationSettingCreateService.f12043a, td0.c.k(iOTResponse));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (td0.c.j(iOTResponse) != null) {
                r.a(OverheatNotificationSettingCreateService.f12043a, td0.c.j(iOTResponse));
            }
        }
    }

    private void d() {
        CreateNotificationSettingsRequest createNotificationSettingsRequest = new CreateNotificationSettingsRequest();
        EventSetting eventSetting = new EventSetting();
        eventSetting.setNames(Arrays.asList(EventConstants.Device.TEMP_OVERHEAT.name()));
        eventSetting.setTypes(Arrays.asList(EventConstants.Device.TYPE));
        NotificationSetting.Builder builderEvent = NotificationSetting.builder().meta(NotificationSettingMeta.builder().localeKey("key.temp-overheat").groupKey(RobotCleanConfigParams.TYPE_GLOBAL).build()).event(eventSetting);
        Boolean bool = Boolean.TRUE;
        NotificationSetting notificationSettingBuild = builderEvent.enabled(bool).evaluate(bool).build();
        ArrayList arrayList = new ArrayList();
        arrayList.add(notificationSettingBuild);
        createNotificationSettingsRequest.setSettings(arrayList);
        UserContext userContextO = td0.c.o(zd0.a.s(this));
        g().invoke(IOTRequest.builder().withRequest(createNotificationSettingsRequest).withUserContext(userContextO).build(), new b(new b.C0358b().j(userContextO).h(false).f()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(IOTResponse iOTResponse) {
        if (iOTResponse == null || iOTResponse.getData() == null || !(iOTResponse.getData() instanceof RetrieveNotificationSettingsResponse)) {
            return;
        }
        if (h((RetrieveNotificationSettingsResponse) iOTResponse.getData())) {
            i();
        } else {
            d();
        }
    }

    private static void f(Context context, Intent intent) {
        JobIntentService.enqueueWork(context, (Class<?>) OverheatNotificationSettingCreateService.class, f12044b, intent);
    }

    private aa.b g() {
        return (aa.b) i.u().o().getSettings();
    }

    private boolean h(RetrieveNotificationSettingsResponse retrieveNotificationSettingsResponse) {
        List<NotificationSetting> settings = retrieveNotificationSettingsResponse.getSettings();
        if (settings == null) {
            return false;
        }
        for (NotificationSetting notificationSetting : settings) {
            if (notificationSetting != null && notificationSetting.getEvent() != null && notificationSetting.getEvent().getNames() != null && !notificationSetting.getEvent().getNames().isEmpty()) {
                if (EventConstants.Device.TEMP_OVERHEAT.name().equalsIgnoreCase(notificationSetting.getEvent().getNames().get(0)) && Utils.O(notificationSetting.getEnabled(), false)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        ba.a.a(this).d(zd0.a.s(this).E());
    }

    public static void j(Context context) {
        f(context.getApplicationContext(), new Intent(context.getApplicationContext(), (Class<?>) OverheatNotificationSettingCreateService.class));
    }

    @Override // androidx.core.app.JobIntentService
    protected void onHandleWork(@Nullable Intent intent) {
        zd0.a aVarS = zd0.a.s(this);
        if (aVarS.c0()) {
            RetrieveNotificationSettingsRequest retrieveNotificationSettingsRequest = new RetrieveNotificationSettingsRequest();
            UserContext userContextO = td0.c.o(aVarS);
            g().invoke(IOTRequest.builder().withRequest(retrieveNotificationSettingsRequest).withUserContext(userContextO).build(), new a(new b.C0358b().j(userContextO).h(false).f()));
        }
    }
}

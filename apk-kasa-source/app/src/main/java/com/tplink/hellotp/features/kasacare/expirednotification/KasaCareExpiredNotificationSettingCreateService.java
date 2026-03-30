package com.tplink.hellotp.features.kasacare.expirednotification;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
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
public class KasaCareExpiredNotificationSettingCreateService extends JobIntentService {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f17832d = "KasaCareExpiredNotificationSettingCreateService";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f17833e = com.tplink.hellotp.service.b.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f17834a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f17835b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17836c = false;

    class a extends c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            KasaCareExpiredNotificationSettingCreateService.this.f(iOTResponse);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (td0.c.k(iOTResponse) != null) {
                r.a(KasaCareExpiredNotificationSettingCreateService.f17832d, td0.c.k(iOTResponse));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (td0.c.j(iOTResponse) != null) {
                r.a(KasaCareExpiredNotificationSettingCreateService.f17832d, td0.c.j(iOTResponse));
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
            KasaCareExpiredNotificationSettingCreateService.this.j();
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (td0.c.k(iOTResponse) != null) {
                r.a(KasaCareExpiredNotificationSettingCreateService.f17832d, td0.c.k(iOTResponse));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (td0.c.j(iOTResponse) != null) {
                r.a(KasaCareExpiredNotificationSettingCreateService.f17832d, td0.c.j(iOTResponse));
            }
        }
    }

    private void d(RetrieveNotificationSettingsResponse retrieveNotificationSettingsResponse) {
        List<NotificationSetting> settings = retrieveNotificationSettingsResponse.getSettings();
        if (settings == null) {
            return;
        }
        for (NotificationSetting notificationSetting : settings) {
            if (notificationSetting != null && notificationSetting.getEvent() != null && notificationSetting.getEvent().getNames() != null && !notificationSetting.getEvent().getNames().isEmpty()) {
                String str = notificationSetting.getEvent().getNames().get(0);
                if (EventConstants.KasaCare.SUBSCRIPTION_EXPIRED.name().equalsIgnoreCase(str) && Utils.O(notificationSetting.getEnabled(), false)) {
                    this.f17835b = true;
                }
                if (EventConstants.KasaCare.TRIAL_ENDED.name().equalsIgnoreCase(str) && Utils.O(notificationSetting.getEnabled(), false)) {
                    this.f17834a = true;
                }
                if (EventConstants.KasaCare.PAYMENT_FAILED.name().equalsIgnoreCase(str) && Utils.O(notificationSetting.getEnabled(), false)) {
                    this.f17836c = true;
                }
                if (this.f17834a && this.f17835b && this.f17836c) {
                    return;
                }
            }
        }
    }

    private NotificationSetting e(int i11) {
        EventSetting eventSetting = new EventSetting();
        if (i11 == 0) {
            eventSetting.setNames(Arrays.asList(EventConstants.KasaCare.TRIAL_ENDED.name()));
        } else if (i11 == 1) {
            eventSetting.setNames(Arrays.asList(EventConstants.KasaCare.SUBSCRIPTION_EXPIRED.name()));
        } else if (i11 == 2) {
            eventSetting.setNames(Arrays.asList(EventConstants.KasaCare.PAYMENT_FAILED.name()));
        }
        eventSetting.setTypes(Arrays.asList(EventConstants.KasaCare.TYPE));
        NotificationSetting.Builder builderEvent = NotificationSetting.builder().meta(NotificationSettingMeta.builder().localeKey(m(i11)).groupKey(RobotCleanConfigParams.TYPE_GLOBAL).build()).event(eventSetting);
        Boolean bool = Boolean.TRUE;
        return builderEvent.enabled(bool).evaluate(bool).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(IOTResponse iOTResponse) {
        if (iOTResponse == null || iOTResponse.getData() == null || !(iOTResponse.getData() instanceof RetrieveNotificationSettingsResponse)) {
            return;
        }
        d((RetrieveNotificationSettingsResponse) iOTResponse.getData());
        if (this.f17835b) {
            l();
        }
        if (this.f17834a) {
            j();
        }
        if (this.f17836c) {
            k();
        }
        g();
    }

    private void g() {
        if (this.f17834a && this.f17835b && this.f17836c) {
            return;
        }
        CreateNotificationSettingsRequest createNotificationSettingsRequest = new CreateNotificationSettingsRequest();
        ArrayList arrayList = new ArrayList();
        if (!this.f17834a) {
            arrayList.add(e(0));
        }
        if (!this.f17835b) {
            arrayList.add(e(1));
        }
        if (!this.f17834a) {
            arrayList.add(e(2));
        }
        createNotificationSettingsRequest.setSettings(arrayList);
        UserContext userContextO = td0.c.o(zd0.a.s(this));
        i().invoke(IOTRequest.builder().withRequest(createNotificationSettingsRequest).withUserContext(userContextO).build(), new b(new b.C0358b().j(userContextO).h(false).f()));
    }

    private static void h(Context context, Intent intent) {
        JobIntentService.enqueueWork(context, (Class<?>) KasaCareExpiredNotificationSettingCreateService.class, f17833e, intent);
    }

    private aa.b i() {
        return (aa.b) i.u().o().getSettings();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        nh.a.a(this).f(zd0.a.s(this).E());
    }

    private void k() {
        nh.a.a(this).g(zd0.a.s(this).E());
    }

    private void l() {
        nh.a.a(this).g(zd0.a.s(this).E());
    }

    private String m(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? RobotCleanConfigParams.TYPE_GLOBAL : "key.payment-failed" : "key.subscription-expired" : "key.free-trial-ended";
    }

    public static void n(Context context) {
        h(context.getApplicationContext(), new Intent(context.getApplicationContext(), (Class<?>) KasaCareExpiredNotificationSettingCreateService.class));
    }

    @Override // androidx.core.app.JobIntentService
    protected void onHandleWork(@NonNull Intent intent) {
        zd0.a aVarS = zd0.a.s(this);
        if (aVarS.c0()) {
            RetrieveNotificationSettingsRequest retrieveNotificationSettingsRequest = new RetrieveNotificationSettingsRequest();
            UserContext userContextO = td0.c.o(aVarS);
            i().invoke(IOTRequest.builder().withRequest(retrieveNotificationSettingsRequest).withUserContext(userContextO).build(), new a(new b.C0358b().j(userContextO).h(false).f()));
        }
    }
}

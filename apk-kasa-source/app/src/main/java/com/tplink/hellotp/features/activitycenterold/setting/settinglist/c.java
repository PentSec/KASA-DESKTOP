package com.tplink.hellotp.features.activitycenterold.setting.settinglist;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.tplink.hellotp.util.r;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfigParams;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.iot.events.EventType;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.notifications.impl.CreateNotificationSettingsRequest;
import com.tplinkra.notifications.impl.DeleteNotificationSettingsRequest;
import com.tplinkra.notifications.impl.RetrieveNotificationSettingsRequest;
import com.tplinkra.notifications.impl.RetrieveNotificationSettingsResponse;
import com.tplinkra.notifications.impl.UpdateNotificationSettingsRequest;
import com.tplinkra.notifications.model.ChannelSettings;
import com.tplinkra.notifications.model.EventSetting;
import com.tplinkra.notifications.model.NotificationSetting;
import com.tplinkra.notifications.model.NotificationSettingMeta;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import u7.p;

/* JADX INFO: compiled from: SettingListPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.activitycenterold.setting.settinglist.b> implements com.tplink.hellotp.features.activitycenterold.setting.settinglist.a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f12074o = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private aa.b f12075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private zd0.a f12076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private aa.e f12077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f12078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f12079f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Context f12080g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Comparator<NotificationSetting> f12081i = new d();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Comparator<NotificationSetting> f12082k = new e();

    /* JADX INFO: compiled from: SettingListPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e(c.f12074o, "Create universal settings: onComplete");
            c.this.P8();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                r.b(c.f12074o, Log.getStackTraceString(iOTResponse.getException()));
                c.this.B8().Td("Create universal settings error");
                c.this.B8().Gf();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                r.b(c.f12074o, "Create universal settings: onFailed");
                c.this.B8().Td("Create universal settings error");
                c.this.B8().Gf();
            }
        }
    }

    /* JADX INFO: compiled from: SettingListPresenter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            List<NotificationSetting> settings = ((RetrieveNotificationSettingsResponse) iOTResponse.getData()).getSettings();
            List<String> listJ8 = c.this.J8(settings);
            if (listJ8.size() > 0) {
                r.e(c.f12074o, "Notification setting list: onComplete , No universal settings");
                c.this.H8(listJ8);
            } else if (c.this.C8()) {
                r.e(c.f12074o, "Notification setting list: onComplete, With universal settings");
                c.this.B8().Gf();
                List<ca.b> listI8 = c.this.I8(settings);
                if (listI8 == null || listI8.isEmpty()) {
                    return;
                }
                c.this.B8().setData(listI8);
                c.this.B8().S7(c.this.K8(settings));
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                r.b(c.f12074o, Log.getStackTraceString(iOTResponse.getException()));
                c.this.B8().Td("Retrieve notification settings error");
                c.this.B8().Gf();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                r.b(c.f12074o, "Notification setting list: onFailed");
                c.this.B8().Td("Retrieve notification settings error");
                c.this.B8().Gf();
            }
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.activitycenterold.setting.settinglist.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SettingListPresenter.java */
    class C0237c extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ca.b f12085c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f12086d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f12087e;

        C0237c(ca.b bVar, int i11, boolean z11) {
            this.f12085c = bVar;
            this.f12086d = i11;
            this.f12087e = z11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e(c.f12074o, "Notification setting update: onComplete");
            if (c.this.C8()) {
                c.this.B8().l7(this.f12085c, this.f12086d);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f12074o, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                this.f12085c.e().setEnabled(Boolean.valueOf(!this.f12087e));
                c.this.B8().l7(this.f12085c, this.f12086d);
                c.this.B8().Td("Update notification setting error");
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f12074o, "Notification setting update: onFailed");
            if (c.this.C8()) {
                this.f12085c.e().setEnabled(Boolean.valueOf(!this.f12087e));
                c.this.B8().l7(this.f12085c, this.f12086d);
                c.this.B8().Td("Update notification setting error");
            }
        }
    }

    /* JADX INFO: compiled from: SettingListPresenter.java */
    class d implements Comparator<NotificationSetting> {
        d() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(NotificationSetting notificationSetting, NotificationSetting notificationSetting2) {
            if (notificationSetting == null || notificationSetting2 == null || notificationSetting.getCreatedOn() == null || notificationSetting2.getCreatedOn() == null || notificationSetting.getCreatedOn().before(notificationSetting2.getCreatedOn())) {
                return -1;
            }
            return notificationSetting.getCreatedOn().after(notificationSetting2.getCreatedOn()) ? 1 : 0;
        }
    }

    /* JADX INFO: compiled from: SettingListPresenter.java */
    class e implements Comparator<NotificationSetting> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        List<String> f12090a = Arrays.asList("key.low-battery", "key.tampered", "key.device-offline", "key.firmware-updates");

        e() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(NotificationSetting notificationSetting, NotificationSetting notificationSetting2) {
            if (notificationSetting == null || notificationSetting2 == null || notificationSetting.getMeta() == null || notificationSetting.getMeta().getKey() == null || notificationSetting2.getMeta() == null || notificationSetting2.getMeta().getKey() == null) {
                return -1;
            }
            return this.f12090a.indexOf(notificationSetting.getMeta().getKey()) - this.f12090a.indexOf(notificationSetting2.getMeta().getKey());
        }
    }

    /* JADX INFO: compiled from: SettingListPresenter.java */
    class f extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f12092c;

        f(int i11) {
            this.f12092c = i11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e(c.f12074o, "Notification setting delete: onComplete");
            if (c.this.C8()) {
                c.this.B8().X9(this.f12092c);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f12074o, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().Td("Delete notification setting error");
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f12074o, "Notification setting delete: onFailed");
            if (c.this.C8()) {
                c.this.B8().Td("Delete notification setting error");
            }
        }
    }

    public c(aa.b bVar, zd0.a aVar, aa.e eVar, boolean z11, boolean z12, Context context) {
        this.f12075b = bVar;
        this.f12076c = aVar;
        this.f12077d = eVar;
        this.f12078e = z11;
        this.f12079f = z12;
        this.f12080g = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<ca.b> I8(List<NotificationSetting> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        NotificationSetting notificationSetting = new NotificationSetting();
        for (NotificationSetting notificationSetting2 : list) {
            if (N8(notificationSetting2)) {
                arrayList.add(notificationSetting2);
            } else if (!M8(notificationSetting2)) {
                arrayList2.add(notificationSetting2);
            }
        }
        Collections.sort(arrayList, this.f12082k);
        Collections.sort(arrayList2, this.f12081i);
        arrayList.add(notificationSetting);
        arrayList.addAll(arrayList2);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList3.add(new ca.b((NotificationSetting) it.next(), this.f12077d));
        }
        return arrayList3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<String> J8(List<NotificationSetting> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : this.f12078e ? Arrays.asList("key.low-battery", "key.tampered", "key.device-offline", "key.firmware-updates") : Arrays.asList("key.device-offline", "key.firmware-updates")) {
            boolean z11 = false;
            for (NotificationSetting notificationSetting : list) {
                if (notificationSetting.getMeta() != null && !TextUtils.isEmpty(notificationSetting.getMeta().getKey()) && notificationSetting.getMeta().getKey().equalsIgnoreCase(str)) {
                    z11 = true;
                }
            }
            if (!z11) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] K8(List<NotificationSetting> list) {
        int[] iArr = {0, 0};
        Iterator<NotificationSetting> it = list.iterator();
        while (it.hasNext()) {
            if (N8(it.next())) {
                iArr[1] = iArr[1] + 1;
            }
        }
        return iArr;
    }

    private boolean L8(String str, List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (str.equalsIgnoreCase(it.next())) {
                return true;
            }
        }
        return false;
    }

    private boolean M8(NotificationSetting notificationSetting) {
        if (notificationSetting.getMeta() == null || TextUtils.isEmpty(notificationSetting.getMeta().getKey())) {
            return false;
        }
        return notificationSetting.getMeta().getKey().equalsIgnoreCase("key.low-battery") || notificationSetting.getMeta().getKey().equalsIgnoreCase("key.tampered") || notificationSetting.getMeta().getKey().equalsIgnoreCase("key.device-offline") || notificationSetting.getMeta().getKey().equalsIgnoreCase("key.firmware-updates") || notificationSetting.getMeta().getKey().equalsIgnoreCase("key.temp-overheat") || notificationSetting.getMeta().getKey().equalsIgnoreCase("key.free-trial-ended") || notificationSetting.getMeta().getKey().equalsIgnoreCase("key.subscription-expired") || notificationSetting.getMeta().getKey().equalsIgnoreCase("key.free-trial-ended");
    }

    private boolean N8(NotificationSetting notificationSetting) {
        return (!M8(notificationSetting) || notificationSetting.getMeta() == null || TextUtils.isEmpty(notificationSetting.getMeta().getKey()) || notificationSetting.getMeta().getKey().equalsIgnoreCase("key.tampered") || notificationSetting.getMeta().getKey().equalsIgnoreCase("key.firmware-updates") || notificationSetting.getMeta().getKey().equalsIgnoreCase("key.temp-overheat") || notificationSetting.getMeta().getKey().equalsIgnoreCase("key.free-trial-ended") || notificationSetting.getMeta().getKey().equalsIgnoreCase("key.subscription-expired") || notificationSetting.getMeta().getKey().equalsIgnoreCase("key.free-trial-ended")) ? false : true;
    }

    private List<NotificationSetting> O8(List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (L8("key.firmware-updates", list)) {
            EventSetting eventSetting = new EventSetting();
            eventSetting.setNames(Arrays.asList("FIRMWARE_UPDATE"));
            eventSetting.setTypes(Arrays.asList(EventType.DEVICE_LOCK.getType()));
            NotificationSetting.Builder builderEvent = NotificationSetting.builder().meta(NotificationSettingMeta.builder().alias(this.f12080g.getString(p.notification_setting_firmware_update)).localeKey("key.firmware-updates").groupKey(RobotCleanConfigParams.TYPE_GLOBAL).build()).event(eventSetting);
            Boolean bool = Boolean.FALSE;
            arrayList.add(builderEvent.enabled(bool).evaluate(bool).build());
        }
        if (L8("key.device-offline", list)) {
            EventSetting eventSetting2 = new EventSetting();
            eventSetting2.setNames(Arrays.asList(EventConstants.Device.NAME_OFFLINE));
            eventSetting2.setTypes(Arrays.asList(EventType.DEVICE_LOCK.getType()));
            NotificationSetting.Builder builderEvent2 = NotificationSetting.builder().meta(NotificationSettingMeta.builder().alias(this.f12080g.getString(p.notification_setting_device_offline)).localeKey("key.device-offline").groupKey(RobotCleanConfigParams.TYPE_GLOBAL).build()).event(eventSetting2);
            Boolean bool2 = Boolean.TRUE;
            arrayList.add(builderEvent2.enabled(bool2).evaluate(bool2).build());
        }
        if (L8("key.tampered", list)) {
            EventSetting eventSetting3 = new EventSetting();
            eventSetting3.setNames(Arrays.asList(EventConstants.Device.NAME_TAMPERED));
            eventSetting3.setTypes(Arrays.asList(EventType.DEVICE_LOCK.getType()));
            NotificationSetting.Builder builderEvent3 = NotificationSetting.builder().meta(NotificationSettingMeta.builder().alias(this.f12080g.getString(p.notification_setting_tamper)).localeKey("key.tampered").groupKey(RobotCleanConfigParams.TYPE_GLOBAL).build()).event(eventSetting3);
            Boolean bool3 = Boolean.TRUE;
            arrayList.add(builderEvent3.enabled(bool3).evaluate(bool3).build());
        }
        if (L8("key.low-battery", list)) {
            EventSetting eventSetting4 = new EventSetting();
            eventSetting4.setNames(Arrays.asList(EventConstants.Device.NAME_BATTERY));
            eventSetting4.setTypes(Arrays.asList(EventType.DEVICE_LOCK.getType()));
            NotificationSetting.Builder builderEvent4 = NotificationSetting.builder().meta(NotificationSettingMeta.builder().alias(this.f12080g.getString(p.notification_setting_low_battery)).localeKey("key.low-battery").groupKey(RobotCleanConfigParams.TYPE_GLOBAL).build()).event(eventSetting4);
            Boolean bool4 = Boolean.TRUE;
            arrayList.add(builderEvent4.enabled(bool4).evaluate(bool4).build());
        }
        return arrayList;
    }

    public void H8(List<String> list) {
        List<NotificationSetting> listO8 = O8(list);
        CreateNotificationSettingsRequest createNotificationSettingsRequest = new CreateNotificationSettingsRequest();
        createNotificationSettingsRequest.setSettings(listO8);
        this.f12075b.invoke(new IOTRequest(ContextFactory.b(td0.c.o(this.f12076c), null), createNotificationSettingsRequest), new a());
    }

    public void P8() {
        this.f12075b.invoke(new IOTRequest(ContextFactory.b(td0.c.o(this.f12076c), null), new RetrieveNotificationSettingsRequest()), new b());
    }

    @Override // com.tplink.hellotp.features.activitycenterold.setting.settinglist.a
    public void h1(ca.b bVar, int i11) {
        this.f12075b.invoke(new IOTRequest(ContextFactory.b(td0.c.o(this.f12076c), null), DeleteNotificationSettingsRequest.builder().id(bVar.e().getId()).build()), new f(i11));
    }

    @Override // com.tplink.hellotp.features.activitycenterold.setting.settinglist.a
    public void init() {
        if (C8()) {
            List<NotificationSetting> listM = this.f12075b.m();
            if (listM.isEmpty()) {
                B8().showLoadingView();
            }
            List<ca.b> listI8 = I8(listM);
            if (listI8 != null && !listI8.isEmpty()) {
                B8().setData(listI8);
                B8().S7(K8(listM));
            }
        }
        P8();
    }

    @Override // com.tplink.hellotp.features.activitycenterold.setting.settinglist.a
    public void p1(ca.b bVar, int i11, boolean z11) {
        NotificationSetting notificationSettingBuild = NotificationSetting.builder().channels(ChannelSettings.builder().push(true).build()).build();
        NotificationSetting notificationSettingE = bVar.e();
        notificationSettingE.setEnabled(Boolean.valueOf(z11));
        this.f12075b.invoke(new IOTRequest(ContextFactory.b(td0.c.o(this.f12076c), null), UpdateNotificationSettingsRequest.builder().channelSettings(notificationSettingBuild).notificationSetting(notificationSettingE).build()), new C0237c(bVar, i11, z11));
    }
}

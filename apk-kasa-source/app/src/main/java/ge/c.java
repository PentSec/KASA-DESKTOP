package ge;

import android.util.Log;
import androidx.annotation.NonNull;
import com.tplink.hellotp.features.device.notification.DeviceNotificationSettingType;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.notifications.impl.CreateNotificationSettingsResponse;
import com.tplinkra.notifications.impl.RetrieveNotificationSettingsResponse;
import com.tplinkra.notifications.impl.UpdateNotificationSettingsResponse;
import com.tplinkra.notifications.model.NotificationSetting;
import ge.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DeviceNotificationSettingCommonPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c<V extends ge.b> extends com.tplink.hellotp.ui.mvp.a<V> implements ge.a<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f76579d = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f76580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.tplink.hellotp.features.notification.a f76581c;

    /* JADX INFO: compiled from: DeviceNotificationSettingCommonPresenter.java */
    class a extends ud0.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f76582c;

        a(DeviceContext deviceContext) {
            this.f76582c = deviceContext;
        }

        @Override // ud0.a, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (!td0.c.c(iOTResponse, RetrieveNotificationSettingsResponse.class)) {
                r.a(c.f76579d, "onComplete() response not successful");
                if (c.this.C8()) {
                    ((ge.b) c.this.B8()).g(false);
                    return;
                }
                return;
            }
            List<NotificationSetting> settings = ((RetrieveNotificationSettingsResponse) iOTResponse.getData()).getSettings();
            Map<String, NotificationSetting> mapI8 = c.this.I8(settings, this.f76582c);
            ArrayList arrayList = new ArrayList(mapI8.values());
            List<String> listJ = be.b.j(settings);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                listJ.remove(((NotificationSetting) it.next()).getId());
            }
            if (c.this.C8()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((ge.b) c.this.B8()).Zd((NotificationSetting) it2.next());
                }
            }
            if (!mapI8.containsKey(DeviceNotificationSettingType.MAIN.getValue())) {
                c.this.J8(this.f76582c);
                return;
            }
            c.this.G8(listJ);
            if (c.this.C8()) {
                ((ge.b) c.this.B8()).g(false);
            }
        }
    }

    /* JADX INFO: compiled from: DeviceNotificationSettingCommonPresenter.java */
    class b extends ud0.a {
        b() {
        }

        @Override // ud0.a, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (!td0.c.c(iOTResponse, RetrieveNotificationSettingsResponse.class)) {
                r.a(c.f76579d, "onComplete() response not successful");
                if (c.this.C8()) {
                    ((ge.b) c.this.B8()).g(false);
                    return;
                }
                return;
            }
            NotificationSetting notificationSettingG = be.b.g(((RetrieveNotificationSettingsResponse) iOTResponse.getData()).getSettings());
            if (notificationSettingG != null) {
                notificationSettingG.setId(null);
                notificationSettingG.setCreatedOn(null);
                notificationSettingG.setUpdatedOn(null);
            }
            if (c.this.C8()) {
                ((ge.b) c.this.B8()).g(false);
                ((ge.b) c.this.B8()).Zd(notificationSettingG);
            }
        }
    }

    /* JADX INFO: renamed from: ge.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DeviceNotificationSettingCommonPresenter.java */
    class C0501c extends com.tplink.hellotp.util.c {
        C0501c(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.a(c.f76579d, "onComplete() delete settings");
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f76579d, r.d(iOTResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f76579d, "onFailed() delete settings");
        }
    }

    /* JADX INFO: compiled from: DeviceNotificationSettingCommonPresenter.java */
    class d extends com.tplink.hellotp.util.c {
        d(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.a(c.f76579d, "Notification setting create: onComplete");
            if (!td0.c.c(iOTResponse, CreateNotificationSettingsResponse.class)) {
                if (c.this.C8()) {
                    ((ge.b) c.this.B8()).g(false);
                    ((ge.b) c.this.B8()).Y8(iOTResponse, true);
                    return;
                }
                return;
            }
            CreateNotificationSettingsResponse createNotificationSettingsResponse = (CreateNotificationSettingsResponse) iOTResponse.getData();
            if (c.this.C8()) {
                ((ge.b) c.this.B8()).Pe(be.b.g(createNotificationSettingsResponse.getSettings()));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f76579d, r.d(iOTResponse.getException()));
            if (c.this.C8()) {
                ((ge.b) c.this.B8()).g(false);
                ((ge.b) c.this.B8()).Y8(iOTResponse, true);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f76579d, "Notification setting create: onFailed");
            if (c.this.C8()) {
                ((ge.b) c.this.B8()).g(false);
                ((ge.b) c.this.B8()).Y8(iOTResponse, true);
            }
        }
    }

    /* JADX INFO: compiled from: DeviceNotificationSettingCommonPresenter.java */
    class e extends com.tplink.hellotp.util.c {
        e(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.a(c.f76579d, "Notification setting update: onComplete");
            if (!td0.c.c(iOTResponse, UpdateNotificationSettingsResponse.class)) {
                if (c.this.C8()) {
                    ((ge.b) c.this.B8()).g(false);
                    ((ge.b) c.this.B8()).Y8(iOTResponse, true);
                    return;
                }
                return;
            }
            UpdateNotificationSettingsResponse updateNotificationSettingsResponse = (UpdateNotificationSettingsResponse) iOTResponse.getData();
            if (c.this.C8()) {
                ((ge.b) c.this.B8()).Pe(be.b.g(updateNotificationSettingsResponse.getSettings()));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f76579d, r.d(iOTResponse.getException()));
            if (c.this.C8()) {
                ((ge.b) c.this.B8()).g(false);
                ((ge.b) c.this.B8()).Y8(iOTResponse, true);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f76579d, "Notification setting update: onFailed");
            if (c.this.C8()) {
                ((ge.b) c.this.B8()).g(false);
                ((ge.b) c.this.B8()).Y8(iOTResponse, true);
            }
        }
    }

    /* JADX INFO: compiled from: DeviceNotificationSettingCommonPresenter.java */
    private class f extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final AndroidResponseHandler f76588d;

        /* synthetic */ f(c cVar, com.tplink.hellotp.util.b bVar, AndroidResponseHandler androidResponseHandler, a aVar) {
            this(bVar, androidResponseHandler);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            AndroidResponseHandler androidResponseHandler = this.f76588d;
            if (androidResponseHandler != null) {
                androidResponseHandler.d(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (c.this.C8()) {
                r.b(c.f76579d, Log.getStackTraceString(iOTResponse.getException()));
                ((ge.b) c.this.B8()).kf(false);
                ((ge.b) c.this.B8()).g(false);
                ((ge.b) c.this.B8()).Y8(iOTResponse, false);
            }
            AndroidResponseHandler androidResponseHandler = this.f76588d;
            if (androidResponseHandler != null) {
                androidResponseHandler.f(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                r.b(c.f76579d, "Notification setting list: onFailed");
                ((ge.b) c.this.B8()).kf(false);
                ((ge.b) c.this.B8()).g(false);
                ((ge.b) c.this.B8()).Y8(iOTResponse, false);
            }
            AndroidResponseHandler androidResponseHandler = this.f76588d;
            if (androidResponseHandler != null) {
                androidResponseHandler.g(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            AndroidResponseHandler androidResponseHandler = this.f76588d;
            if (androidResponseHandler != null) {
                androidResponseHandler.h(iOTResponse);
            }
        }

        private f(com.tplink.hellotp.util.b bVar, AndroidResponseHandler androidResponseHandler) {
            super(bVar);
            this.f76588d = androidResponseHandler;
        }
    }

    public c(zd0.a aVar, com.tplink.hellotp.features.notification.a aVar2) {
        this.f76580b = aVar;
        this.f76581c = aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G8(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f76581c.d(list, new C0501c(com.tplink.hellotp.util.b.a().i(Boolean.FALSE).j(td0.c.o(this.f76580b)).f()));
    }

    private void H8(NotificationSetting notificationSetting) {
        this.f76581c.a(notificationSetting, new d(com.tplink.hellotp.util.b.a().j(td0.c.o(this.f76580b)).i(Boolean.TRUE).f()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J8(DeviceContext deviceContext) {
        K8(deviceContext, new b());
    }

    private void K8(DeviceContext deviceContext, AndroidResponseHandler androidResponseHandler) {
        this.f76581c.g(deviceContext, new f(this, com.tplink.hellotp.util.b.a().i(Boolean.FALSE).j(td0.c.o(this.f76580b)).f(), androidResponseHandler, null));
    }

    private void L8(DeviceContext deviceContext, AndroidResponseHandler androidResponseHandler) {
        this.f76581c.h(deviceContext, new f(this, com.tplink.hellotp.util.b.a().i(Boolean.FALSE).j(td0.c.o(this.f76580b)).f(), androidResponseHandler, null));
    }

    private void M8(NotificationSetting notificationSetting) {
        this.f76581c.i(notificationSetting, new e(com.tplink.hellotp.util.b.a().j(td0.c.o(this.f76580b)).i(Boolean.TRUE).f()));
    }

    @Override // ge.a
    public void I0(DeviceContext deviceContext) {
        L8(deviceContext, new a(deviceContext));
    }

    @NonNull
    protected Map<String, NotificationSetting> I8(List<NotificationSetting> list, DeviceContext deviceContext) {
        DeviceNotificationSettingType deviceNotificationSettingType = DeviceNotificationSettingType.MAIN;
        NotificationSetting notificationSettingC = be.b.c(deviceContext, deviceNotificationSettingType, list);
        HashMap map = new HashMap();
        if (notificationSettingC != null) {
            map.put(deviceNotificationSettingType.getValue(), notificationSettingC);
        }
        return map;
    }

    @Override // ge.a
    public void p0(NotificationSetting notificationSetting) {
        if (this.f76581c.e(notificationSetting.getId()) != null) {
            M8(notificationSetting);
        } else {
            H8(notificationSetting);
        }
    }
}

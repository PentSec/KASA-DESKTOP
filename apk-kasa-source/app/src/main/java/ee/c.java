package ee;

import com.tplink.hellotp.features.device.notification.DeviceNotificationSettingType;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.GetBabyCryDetectionEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetBabyCryDetectionEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetPersonDetectionEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetPersonDetectionEnableResponse;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.notifications.model.NotificationSetting;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: IntelligenceDetectionNotificationPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001aB\u0017\u0012\u0006\u0010\u0014\u001a\u00020\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J*\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014R\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001b"}, d2 = {"Lee/c;", "Lde/b;", "Lee/b;", "Lee/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "L", "w8", "", "Lcom/tplinkra/notifications/model/NotificationSetting;", "originalList", "", "", "I8", "Lzd0/a;", "e", "Lzd0/a;", "getAppConfig", "()Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/features/notification/a;", "notificationSettingRepository", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/features/notification/a;)V", "f", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c extends de.b<ee.b> implements a {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f75151g = c.class.getSimpleName();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: ee.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: IntelligenceDetectionNotificationPresenter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u001f\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lee/c$a;", "", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return c.f75151g;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: IntelligenceDetectionNotificationPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"ee/c$b", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c f75153d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, c cVar) {
            super(bVar);
            this.f75153d = cVar;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            super.d(iOTResponse);
            if (!td0.c.c(iOTResponse, GetBabyCryDetectionEnableResponse.class)) {
                r.a(c.INSTANCE.a(), "failed to get BCD status");
                ee.b bVar = (ee.b) this.f75153d.B8();
                if (bVar != null) {
                    bVar.C3(true);
                    return;
                }
                return;
            }
            Object data = iOTResponse != null ? iOTResponse.getData() : null;
            GetBabyCryDetectionEnableResponse getBabyCryDetectionEnableResponse = data instanceof GetBabyCryDetectionEnableResponse ? (GetBabyCryDetectionEnableResponse) data : null;
            boolean zIsEnable = getBabyCryDetectionEnableResponse != null ? getBabyCryDetectionEnableResponse.isEnable() : true;
            ee.b bVar2 = (ee.b) this.f75153d.B8();
            if (bVar2 != null) {
                bVar2.C3(zIsEnable);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            super.f(iOTResponse);
            r.b(c.INSTANCE.a(), r.d(iOTResponse != null ? iOTResponse.getException() : null));
            ee.b bVar = (ee.b) this.f75153d.B8();
            if (bVar != null) {
                bVar.C3(true);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            super.g(iOTResponse);
            r.b(c.INSTANCE.a(), "failed to get BCD status");
            ee.b bVar = (ee.b) this.f75153d.B8();
            if (bVar != null) {
                bVar.C3(true);
            }
        }
    }

    /* JADX INFO: renamed from: ee.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IntelligenceDetectionNotificationPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"ee/c$c", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class C0466c extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c f75154d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0466c(com.tplink.hellotp.util.b bVar, c cVar) {
            super(bVar);
            this.f75154d = cVar;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            super.d(iOTResponse);
            if (!td0.c.c(iOTResponse, GetPersonDetectionEnableResponse.class)) {
                r.a(c.INSTANCE.a(), "failed to get PD status");
                ee.b bVar = (ee.b) this.f75154d.B8();
                if (bVar != null) {
                    bVar.k1(true);
                    return;
                }
                return;
            }
            Object data = iOTResponse != null ? iOTResponse.getData() : null;
            GetPersonDetectionEnableResponse getPersonDetectionEnableResponse = data instanceof GetPersonDetectionEnableResponse ? (GetPersonDetectionEnableResponse) data : null;
            boolean zIsEnable = getPersonDetectionEnableResponse != null ? getPersonDetectionEnableResponse.isEnable() : true;
            ee.b bVar2 = (ee.b) this.f75154d.B8();
            if (bVar2 != null) {
                bVar2.k1(zIsEnable);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            super.f(iOTResponse);
            r.b(c.INSTANCE.a(), r.d(iOTResponse != null ? iOTResponse.getException() : null));
            ee.b bVar = (ee.b) this.f75154d.B8();
            if (bVar != null) {
                bVar.k1(true);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            super.g(iOTResponse);
            r.b(c.INSTANCE.a(), "failed to get PD status");
            ee.b bVar = (ee.b) this.f75154d.B8();
            if (bVar != null) {
                bVar.k1(true);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(zd0.a appConfig, com.tplink.hellotp.features.notification.a notificationSettingRepository) {
        super(appConfig, notificationSettingRepository);
        j.h(appConfig, "appConfig");
        j.h(notificationSettingRepository, "notificationSettingRepository");
        this.appConfig = appConfig;
    }

    @Override // de.b, ge.c
    protected Map<String, NotificationSetting> I8(List<NotificationSetting> originalList, DeviceContext deviceContext) {
        j.h(originalList, "originalList");
        j.h(deviceContext, "deviceContext");
        Map<String, NotificationSetting> mapI8 = super.I8(originalList, deviceContext);
        j.g(mapI8, "super.filterForValidNoti…ginalList, deviceContext)");
        for (NotificationSetting notificationSetting : originalList) {
            if (be.b.n(notificationSetting)) {
                if (notificationSetting.getEvent().getNames().size() == 1) {
                    mapI8.put(DeviceNotificationSettingType.INTELLIGENCE_DETECTION.getValue() + '_' + notificationSetting.getEvent().getNames().get(0), notificationSetting);
                } else {
                    mapI8.put(DeviceNotificationSettingType.INTELLIGENCE_DETECTION.getValue(), notificationSetting);
                }
            }
        }
        return mapI8;
    }

    @Override // ee.a
    public void L(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        GetPersonDetectionEnableRequest getPersonDetectionEnableRequest = new GetPersonDetectionEnableRequest();
        UserContext userContextO = td0.c.o(this.appConfig);
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(getPersonDetectionEnableRequest).iotContext(ContextFactory.b(userContextO, deviceContext)).build();
        try {
            DeviceFactory.resolve(iOTRequestBuild, deviceContext).invoke(iOTRequestBuild, new C0466c(com.tplink.hellotp.util.b.a().i(Boolean.FALSE).j(userContextO).f(), this));
        } catch (Exception unused) {
            ee.b bVar = (ee.b) B8();
            if (bVar != null) {
                bVar.k1(true);
            }
        }
    }

    @Override // ee.a
    public void w8(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        GetBabyCryDetectionEnableRequest getBabyCryDetectionEnableRequest = new GetBabyCryDetectionEnableRequest();
        UserContext userContextO = td0.c.o(this.appConfig);
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(getBabyCryDetectionEnableRequest).iotContext(ContextFactory.b(userContextO, deviceContext)).build();
        try {
            DeviceFactory.resolve(iOTRequestBuild, deviceContext).invoke(iOTRequestBuild, new b(com.tplink.hellotp.util.b.a().i(Boolean.FALSE).j(userContextO).f(), this));
        } catch (Exception unused) {
            ee.b bVar = (ee.b) B8();
            if (bVar != null) {
                bVar.C3(true);
            }
        }
    }
}

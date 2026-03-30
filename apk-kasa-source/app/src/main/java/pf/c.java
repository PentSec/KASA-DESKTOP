package pf;

import com.tplink.hellotp.features.device.notification.DeviceNotificationSettingType;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.notifications.impl.RetrieveNotificationSettingsResponse;
import com.tplinkra.notifications.model.NotificationSetting;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CameraNotificationStatusPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001cB\u0017\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Lpf/c;", "Lcom/tplink/hellotp/ui/mvp/a;", "Lpf/b;", "Lpf/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "Lcom/tplinkra/notifications/model/NotificationSetting;", "notificationSettingList", "", "F8", "(Lcom/tplinkra/iot/devices/DeviceContext;Ljava/util/List;)Ljava/lang/Boolean;", "Lcom/tplinkra/android/AndroidResponseHandler;", "responseHandler", "Lpf0/j;", "G8", "G5", "Lzd0/a;", "b", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/features/notification/a;", "c", "Lcom/tplink/hellotp/features/notification/a;", "notificationSettingRepository", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/features/notification/a;)V", "d", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c extends com.tplink.hellotp.ui.mvp.a<pf.b> implements a {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f86510e;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.features.notification.a notificationSettingRepository;

    /* JADX INFO: renamed from: pf.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraNotificationStatusPresenter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lpf/c$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return c.f86510e;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: CameraNotificationStatusPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"pf/c$b", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c f86513d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ DeviceContext f86514e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, c cVar, DeviceContext deviceContext) {
            super(bVar);
            this.f86513d = cVar;
            this.f86514e = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            super.d(iOTResponse);
            if (!td0.c.c(iOTResponse, RetrieveNotificationSettingsResponse.class)) {
                r.a(c.INSTANCE.a(), "onComplete() response not successful");
                return;
            }
            Object data = iOTResponse != null ? iOTResponse.getData() : null;
            RetrieveNotificationSettingsResponse retrieveNotificationSettingsResponse = data instanceof RetrieveNotificationSettingsResponse ? (RetrieveNotificationSettingsResponse) data : null;
            List<NotificationSetting> settings = retrieveNotificationSettingsResponse != null ? retrieveNotificationSettingsResponse.getSettings() : null;
            pf.b bVarB8 = this.f86513d.B8();
            if (bVarB8 != null) {
                Boolean boolF8 = this.f86513d.F8(this.f86514e, settings);
                bVarB8.C5(boolF8 != null ? boolF8.booleanValue() : false);
            }
        }
    }

    static {
        String simpleName = c.class.getSimpleName();
        j.g(simpleName, "CameraNotificationStatus…er::class.java.simpleName");
        f86510e = simpleName;
    }

    public c(zd0.a appConfig, com.tplink.hellotp.features.notification.a notificationSettingRepository) {
        j.h(appConfig, "appConfig");
        j.h(notificationSettingRepository, "notificationSettingRepository");
        this.appConfig = appConfig;
        this.notificationSettingRepository = notificationSettingRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Boolean F8(DeviceContext deviceContext, List<? extends NotificationSetting> notificationSettingList) {
        NotificationSetting notificationSettingC = be.b.c(deviceContext, DeviceNotificationSettingType.MAIN, notificationSettingList);
        if (notificationSettingC != null ? j.c(notificationSettingC.getEnabled(), Boolean.TRUE) : false) {
            return Boolean.TRUE;
        }
        if (notificationSettingList != null) {
            for (NotificationSetting notificationSetting : notificationSettingList) {
                if (be.b.n(notificationSetting)) {
                    Boolean enabled = notificationSetting.getEnabled();
                    j.g(enabled, "notificationSetting.enabled");
                    if (enabled.booleanValue()) {
                        return Boolean.TRUE;
                    }
                }
            }
        }
        return Boolean.FALSE;
    }

    private final void G8(DeviceContext deviceContext, AndroidResponseHandler androidResponseHandler) {
        this.notificationSettingRepository.h(deviceContext, androidResponseHandler);
    }

    @Override // pf.a
    public void G5(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        G8(deviceContext, new b(com.tplink.hellotp.util.b.a().i(Boolean.FALSE).j(td0.c.o(this.appConfig)).f(), this, deviceContext));
    }
}

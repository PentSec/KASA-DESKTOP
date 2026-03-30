package com.tplink.iot.view.ipcamera.preview.mode.kasa;

import android.util.Log;
import com.tplink.hellotp.features.device.notification.DeviceNotificationSettingType;
import com.tplink.hellotp.util.b;
import com.tplink.iot.viewmodel.ipcamera.play.kasa.KasaModeNotificationViewModel;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.date.DayOfWeek;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.DetectArea;
import com.tplinkra.iot.devices.camera.impl.SetCameraHomeAwaySettingsFirstRequest;
import com.tplinkra.iot.devices.camera.impl.SetCameraHomeAwaySettingsFirstResponse;
import com.tplinkra.iot.devices.camera.impl.SetCameraHomeAwaySettingsSecondRequest;
import com.tplinkra.iot.devices.camera.impl.SetCameraHomeAwaySettingsSecondResponse;
import com.tplinkra.iot.devices.camera.impl.SetMotionDetectAreaRequest;
import com.tplinkra.iot.events.EventType;
import com.tplinkra.notifications.impl.CreateNotificationSettingsResponse;
import com.tplinkra.notifications.impl.RetrieveNotificationSettingsResponse;
import com.tplinkra.notifications.impl.UpdateNotificationSettingsResponse;
import com.tplinkra.notifications.model.NotificationSetting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import org.joda.time.LocalTime;

/* JADX INFO: compiled from: KasaDeviceHomeAwayModeManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u00017B\t\b\u0002¢\u0006\u0004\b5\u00106J\"\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\"\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u001c\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0014H\u0002J\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0007JX\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u001b2\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00102\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u001b2\u0006\u0010#\u001a\u00020\u0007J3\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\n2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u001b2\b\u0010'\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b(\u0010)R\u0017\u0010.\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u00104\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103¨\u00068"}, d2 = {"Lcom/tplink/iot/view/ipcamera/preview/mode/kasa/KasaDeviceHomeAwayModeManager;", "", "Lcom/tplinkra/iot/IOTRequest;", StreamControlType.REQUEST, "Lcom/tplinkra/iot/devices/SmartDevice;", "device", "Lze0/q;", "", "s", "u", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplinkra/android/AndroidResponseHandler;", "externalHandler", "Lpf0/j;", "k", "", "msgPushTime", "Lorg/joda/time/LocalTime;", "z", "Lcom/tplinkra/iot/devices/camera/impl/SetMotionDetectAreaRequest;", "Lcom/tplinkra/iot/IOTResponse;", "y", "", "deviceIdMD5", "inHomeMode", "n", "", "eventNames", "eventEnable", "msgPushSchedule", "msgPushStartTime", "msgPushEndTime", "Lcom/tplinkra/common/date/DayOfWeek;", "msgPushChosenDay", "limitMsgPush", "w", "Lcom/tplinkra/iot/devices/camera/impl/DetectArea;", "detectAreaList", "presetIndex", "l", "(Lcom/tplinkra/iot/devices/DeviceContext;Ljava/util/List;Ljava/lang/Integer;)Lze0/q;", "b", "Ljava/lang/String;", "getTag", "()Ljava/lang/String;", "tag", "Lio/reactivex/disposables/a;", "c", "Lio/reactivex/disposables/a;", "getCompositeDisposable", "()Lio/reactivex/disposables/a;", "compositeDisposable", "<init>", "()V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaDeviceHomeAwayModeManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final KasaDeviceHomeAwayModeManager f52991a = new KasaDeviceHomeAwayModeManager();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final String tag;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final io.reactivex.disposables.a compositeDisposable;

    /* JADX INFO: compiled from: KasaDeviceHomeAwayModeManager.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016R\u0016\u0010\f\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/view/ipcamera/preview/mode/kasa/KasaDeviceHomeAwayModeManager$a;", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", StreamControlType.RESPONSE, "h", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/android/AndroidResponseHandler;", "externalHandler", "Lcom/tplink/hellotp/util/b;", "configuration", "<init>", "(Lcom/tplink/hellotp/util/b;Lcom/tplinkra/android/AndroidResponseHandler;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private static final class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final AndroidResponseHandler externalHandler;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.tplink.hellotp.util.b configuration, AndroidResponseHandler externalHandler) {
            super(configuration);
            kotlin.jvm.internal.j.h(configuration, "configuration");
            kotlin.jvm.internal.j.h(externalHandler, "externalHandler");
            this.externalHandler = externalHandler;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            super.d(iOTResponse);
            AndroidResponseHandler androidResponseHandler = this.externalHandler;
            if (androidResponseHandler != null) {
                androidResponseHandler.d(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            super.f(iotResponse);
            com.tplink.hellotp.util.r.b("KasaDeviceHomeAwayModeManager", Log.getStackTraceString(iotResponse.getException()));
            AndroidResponseHandler androidResponseHandler = this.externalHandler;
            if (androidResponseHandler != null) {
                androidResponseHandler.f(iotResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            com.tplink.hellotp.util.r.b("KasaDeviceHomeAwayModeManager", "Notification setting list: onFailed");
            AndroidResponseHandler androidResponseHandler = this.externalHandler;
            if (androidResponseHandler != null) {
                androidResponseHandler.g(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iOTResponse) {
            super.h(iOTResponse);
            AndroidResponseHandler androidResponseHandler = this.externalHandler;
            if (androidResponseHandler != null) {
                androidResponseHandler.h(iOTResponse);
            }
        }
    }

    /* JADX INFO: compiled from: KasaDeviceHomeAwayModeManager.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/view/ipcamera/preview/mode/kasa/KasaDeviceHomeAwayModeManager$b", "Lud0/a;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends ud0.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ze0.r<Boolean> f52995c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List<String> f52996d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f52997e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f52998f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f52999g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ List<DayOfWeek> f53000h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f53001i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f53002j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ DeviceContext f53003k;

        /* JADX INFO: compiled from: KasaDeviceHomeAwayModeManager.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/view/ipcamera/preview/mode/kasa/KasaDeviceHomeAwayModeManager$b$a", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class a extends com.tplink.hellotp.util.c {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ ze0.r<Boolean> f53004d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(com.tplink.hellotp.util.b bVar, ze0.r<Boolean> rVar) {
                super(bVar);
                this.f53004d = rVar;
            }

            @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
            public void d(IOTResponse<?> iotResponse) {
                kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
                super.d(iotResponse);
                com.tplink.hellotp.util.r.a("KasaDeviceHomeAwayModeManager", "Notification setting create: onComplete");
                if (!td0.c.c(iotResponse, UpdateNotificationSettingsResponse.class)) {
                    this.f53004d.onError(new Throwable("Notification setting create failed"));
                } else {
                    this.f53004d.onNext(Boolean.TRUE);
                    this.f53004d.onComplete();
                }
            }

            @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
            public void f(IOTResponse<?> iotResponse) {
                kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
                super.f(iotResponse);
                com.tplink.hellotp.util.r.b("KasaDeviceHomeAwayModeManager", com.tplink.hellotp.util.r.d(iotResponse.getException()));
                this.f53004d.onError(new Throwable("Notification setting create: onException" + iotResponse.getMsg()));
            }

            @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
            public void g(IOTResponse<?> iOTResponse) {
                com.tplink.hellotp.util.r.b("KasaDeviceHomeAwayModeManager", "Notification setting create: onFailed");
                this.f53004d.onError(new Throwable("Notification setting create: onFailed"));
            }
        }

        /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaDeviceHomeAwayModeManager$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KasaDeviceHomeAwayModeManager.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/view/ipcamera/preview/mode/kasa/KasaDeviceHomeAwayModeManager$b$b", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class C0392b extends com.tplink.hellotp.util.c {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ ze0.r<Boolean> f53005d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0392b(com.tplink.hellotp.util.b bVar, ze0.r<Boolean> rVar) {
                super(bVar);
                this.f53005d = rVar;
            }

            @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
            public void d(IOTResponse<?> iotResponse) {
                kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
                super.d(iotResponse);
                com.tplink.hellotp.util.r.a("KasaDeviceHomeAwayModeManager", "Notification setting create: onComplete");
                if (!td0.c.c(iotResponse, CreateNotificationSettingsResponse.class)) {
                    this.f53005d.onError(new Throwable("Notification setting create failed"));
                } else {
                    this.f53005d.onNext(Boolean.TRUE);
                    this.f53005d.onComplete();
                }
            }

            @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
            public void f(IOTResponse<?> iotResponse) {
                kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
                super.f(iotResponse);
                com.tplink.hellotp.util.r.b("KasaDeviceHomeAwayModeManager", com.tplink.hellotp.util.r.d(iotResponse.getException()));
                this.f53005d.onError(new Throwable("Notification setting create: onException" + iotResponse.getMsg()));
            }

            @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
            public void g(IOTResponse<?> iOTResponse) {
                com.tplink.hellotp.util.r.b("KasaDeviceHomeAwayModeManager", "Notification setting create: onFailed");
                this.f53005d.onError(new Throwable("Notification setting create: onFailed"));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(ze0.r<Boolean> rVar, List<String> list, boolean z11, int i11, int i12, List<? extends DayOfWeek> list2, String str, boolean z12, DeviceContext deviceContext) {
            this.f52995c = rVar;
            this.f52996d = list;
            this.f52997e = z11;
            this.f52998f = i11;
            this.f52999g = i12;
            this.f53000h = list2;
            this.f53001i = str;
            this.f53002j = z12;
            this.f53003k = deviceContext;
        }

        @Override // ud0.a, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            boolean z11;
            NotificationSetting next;
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            super.d(iotResponse);
            if (!td0.c.c(iotResponse, RetrieveNotificationSettingsResponse.class)) {
                com.tplink.hellotp.util.r.a("KasaDeviceHomeAwayModeManager", "onComplete() response not successful");
                this.f52995c.onError(new Throwable("onComplete() response not successful"));
                return;
            }
            Object data = iotResponse.getData();
            kotlin.jvm.internal.j.f(data, "null cannot be cast to non-null type com.tplinkra.notifications.impl.RetrieveNotificationSettingsResponse");
            Iterator<NotificationSetting> it = ((RetrieveNotificationSettingsResponse) data).getSettings().iterator();
            while (true) {
                z11 = false;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.getEvent().getNames().contains(this.f52996d.get(0))) {
                    z11 = true;
                    break;
                }
            }
            be.a aVarU = be.a.a().u(Boolean.valueOf(this.f52997e));
            KasaDeviceHomeAwayModeManager kasaDeviceHomeAwayModeManager = KasaDeviceHomeAwayModeManager.f52991a;
            be.a aVarW = aVarU.y(kasaDeviceHomeAwayModeManager.z(this.f52998f)).v(kasaDeviceHomeAwayModeManager.z(this.f52999g)).s(this.f53000h).x(Boolean.valueOf(true ^ KasaModeNotificationViewModel.f59583r.equals(this.f53001i))).z(Boolean.valueOf(this.f53002j)).t(this.f53003k).w(next);
            if (aVarW != null) {
                boolean z12 = this.f52997e;
                DeviceContext deviceContext = this.f53003k;
                List<String> list = this.f52996d;
                ze0.r<Boolean> rVar = this.f52995c;
                NotificationSetting notificationSettingK = aVarW.u(Boolean.valueOf(z12)).t(deviceContext).w(next).k(DeviceNotificationSettingType.INTELLIGENCE_DETECTION, list);
                Object obj = x7.i.u().h().get(com.tplink.hellotp.features.notification.a.class);
                kotlin.jvm.internal.j.g(obj, "instance().getInjector()…                        )");
                com.tplink.hellotp.features.notification.a aVar = (com.tplink.hellotp.features.notification.a) obj;
                b.C0358b c0358bJ = com.tplink.hellotp.util.b.a().j(td0.c.o(zd0.a.r()));
                Boolean bool = Boolean.TRUE;
                com.tplink.hellotp.util.b bVarF = c0358bJ.i(bool).f();
                if (!z11) {
                    aVar.a(notificationSettingK, new C0392b(bVarF, rVar));
                } else {
                    aVar.i(notificationSettingK, new a(com.tplink.hellotp.util.b.a().j(td0.c.o(zd0.a.r())).i(bool).f(), rVar));
                }
            }
        }

        @Override // ud0.a, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            super.f(iOTResponse);
            this.f52995c.onError(new Throwable(iOTResponse != null ? iOTResponse.getMsg() : null));
        }

        @Override // ud0.a, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            super.g(iOTResponse);
            this.f52995c.onError(new Throwable(iOTResponse != null ? iOTResponse.getMsg() : null));
        }
    }

    static {
        String simpleName = KasaDeviceHomeAwayModeManager.class.getSimpleName();
        kotlin.jvm.internal.j.g(simpleName, "KasaDeviceHomeAwayModeMa…er::class.java.simpleName");
        tag = simpleName;
        compositeDisposable = new io.reactivex.disposables.a();
    }

    private KasaDeviceHomeAwayModeManager() {
    }

    private final void k(DeviceContext deviceContext, AndroidResponseHandler androidResponseHandler) {
        Object obj = x7.i.u().h().get(com.tplink.hellotp.features.notification.a.class);
        kotlin.jvm.internal.j.g(obj, "instance().getInjector()…:class.java\n            )");
        com.tplink.hellotp.util.b appResponseConfiguration = com.tplink.hellotp.util.b.a().i(Boolean.FALSE).j(td0.c.o(zd0.a.r())).f();
        kotlin.jvm.internal.j.g(appResponseConfiguration, "appResponseConfiguration");
        ((com.tplink.hellotp.features.notification.a) obj).h(deviceContext, new a(appResponseConfiguration, androidResponseHandler));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t m(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(String deviceIdMD5, boolean z11, final ze0.r emitter) {
        kotlin.jvm.internal.j.h(deviceIdMD5, "$deviceIdMD5");
        kotlin.jvm.internal.j.h(emitter, "emitter");
        final DeviceContext deviceContextD = t7.a.d(com.tplink.iot.Utils.iot.m.x(deviceIdMD5));
        final IOTContext iOTContextI = td0.c.i(zd0.a.r(), deviceContextD);
        kotlin.jvm.internal.j.g(iOTContextI, "getIOTContext(AppConfig.…pConfig(), deviceContext)");
        final SetCameraHomeAwaySettingsFirstRequest setCameraHomeAwaySettingsFirstRequest = new SetCameraHomeAwaySettingsFirstRequest();
        final SetCameraHomeAwaySettingsSecondRequest setCameraHomeAwaySettingsSecondRequest = new SetCameraHomeAwaySettingsSecondRequest();
        z70.o.r(deviceIdMD5, z11, new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.f
            @Override // h80.b
            public final void a(Object obj) {
                KasaDeviceHomeAwayModeManager.p(setCameraHomeAwaySettingsFirstRequest, setCameraHomeAwaySettingsSecondRequest, iOTContextI, deviceContextD, emitter, (com.tplink.libtpmediaother.database.model.d) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void p(SetCameraHomeAwaySettingsFirstRequest firstRequest, SetCameraHomeAwaySettingsSecondRequest secondRequest, IOTContext iotContext, DeviceContext deviceContext, final ze0.r emitter, com.tplink.libtpmediaother.database.model.d dVar) {
        kotlin.jvm.internal.j.h(firstRequest, "$firstRequest");
        kotlin.jvm.internal.j.h(secondRequest, "$secondRequest");
        kotlin.jvm.internal.j.h(iotContext, "$iotContext");
        kotlin.jvm.internal.j.h(emitter, "$emitter");
        firstRequest.setMotionDetection(dVar.k());
        secondRequest.setMotionDetectionSensitivity(dVar.l());
        firstRequest.setPersonDetection(dVar.r());
        firstRequest.setSoundListenEnable(dVar.t());
        secondRequest.setBabyCryDetection(dVar.e());
        secondRequest.setSoundSensitivity(dVar.u());
        firstRequest.setMotionTrack(dVar.m());
        IOTRequest<?> iotFirstRequest = td0.c.l(iotContext, firstRequest);
        IOTRequest<?> iotSecondRequest = td0.c.l(iotContext, secondRequest);
        SmartDevice device = DeviceFactory.resolve(deviceContext.getDeviceType(), td0.c.t(deviceContext.getModel()));
        ArrayList arrayList = new ArrayList();
        KasaDeviceHomeAwayModeManager kasaDeviceHomeAwayModeManager = f52991a;
        kotlin.jvm.internal.j.g(iotFirstRequest, "iotFirstRequest");
        kotlin.jvm.internal.j.g(device, "device");
        arrayList.add(kasaDeviceHomeAwayModeManager.s(iotFirstRequest, device));
        kotlin.jvm.internal.j.g(iotSecondRequest, "iotSecondRequest");
        arrayList.add(kasaDeviceHomeAwayModeManager.u(iotSecondRequest, device));
        kotlin.jvm.internal.j.g(deviceContext, "deviceContext");
        List<DetectArea> listC = z70.q.c(dVar.g());
        kotlin.jvm.internal.j.g(listC, "convertToDetectArea(info.detectAreaList)");
        arrayList.add(kasaDeviceHomeAwayModeManager.l(deviceContext, listC, null));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(EventType.DEVICE_SOUND_TRIGGERED.getName());
        arrayList2.add(EventType.DEVICE_MOTION_TRIGGERED.getName());
        boolean zC = dVar.c();
        String strP = dVar.p();
        kotlin.jvm.internal.j.g(strP, "info.msgPushSchedule");
        Integer numQ = dVar.q();
        kotlin.jvm.internal.j.g(numQ, "info.msgPushStartTime");
        int iIntValue = numQ.intValue();
        Integer numO = dVar.o();
        kotlin.jvm.internal.j.g(numO, "info.msgPushEndTime");
        int iIntValue2 = numO.intValue();
        List<DayOfWeek> listB = z70.q.b(dVar.n());
        kotlin.jvm.internal.j.g(listB, "convertToDayOfWeek(info.msgPushChosenDays)");
        arrayList.add(kasaDeviceHomeAwayModeManager.w(deviceContext, arrayList2, zC, strP, iIntValue, iIntValue2, listB, dVar.d()));
        if (d.d(deviceContext.getDeviceId())) {
            List<String> listD = kotlin.collections.q.d(EventType.DEVICE_PERSON_DETECTED.getName());
            boolean zS = dVar.s();
            String strP2 = dVar.p();
            kotlin.jvm.internal.j.g(strP2, "info.msgPushSchedule");
            Integer numQ2 = dVar.q();
            kotlin.jvm.internal.j.g(numQ2, "info.msgPushStartTime");
            int iIntValue3 = numQ2.intValue();
            Integer numO2 = dVar.o();
            kotlin.jvm.internal.j.g(numO2, "info.msgPushEndTime");
            int iIntValue4 = numO2.intValue();
            List<DayOfWeek> listB2 = z70.q.b(dVar.n());
            kotlin.jvm.internal.j.g(listB2, "convertToDayOfWeek(info.msgPushChosenDays)");
            arrayList.add(kasaDeviceHomeAwayModeManager.w(deviceContext, listD, zS, strP2, iIntValue3, iIntValue4, listB2, dVar.d()));
        }
        if (d.b(deviceContext.getDeviceId())) {
            List<String> listD2 = kotlin.collections.q.d(EventType.DEVICE_BABY_CRY_DETECTED.getName());
            boolean zF = dVar.f();
            String strP3 = dVar.p();
            kotlin.jvm.internal.j.g(strP3, "info.msgPushSchedule");
            Integer numQ3 = dVar.q();
            kotlin.jvm.internal.j.g(numQ3, "info.msgPushStartTime");
            int iIntValue5 = numQ3.intValue();
            Integer numO3 = dVar.o();
            kotlin.jvm.internal.j.g(numO3, "info.msgPushEndTime");
            int iIntValue6 = numO3.intValue();
            List<DayOfWeek> listB3 = z70.q.b(dVar.n());
            kotlin.jvm.internal.j.g(listB3, "convertToDayOfWeek(info.msgPushChosenDays)");
            arrayList.add(kasaDeviceHomeAwayModeManager.w(deviceContext, listD2, zF, strP3, iIntValue5, iIntValue6, listB3, dVar.d()));
        }
        if (d.c(deviceContext.getDeviceId())) {
            List<String> listD3 = kotlin.collections.q.d(EventType.DEVICE_RING.getName());
            boolean zI = dVar.i();
            String strP4 = dVar.p();
            kotlin.jvm.internal.j.g(strP4, "info.msgPushSchedule");
            Integer numQ4 = dVar.q();
            kotlin.jvm.internal.j.g(numQ4, "info.msgPushStartTime");
            int iIntValue7 = numQ4.intValue();
            Integer numO4 = dVar.o();
            kotlin.jvm.internal.j.g(numO4, "info.msgPushEndTime");
            int iIntValue8 = numO4.intValue();
            List<DayOfWeek> listB4 = z70.q.b(dVar.n());
            kotlin.jvm.internal.j.g(listB4, "convertToDayOfWeek(info.msgPushChosenDays)");
            arrayList.add(kasaDeviceHomeAwayModeManager.w(deviceContext, listD3, zI, strP4, iIntValue7, iIntValue8, listB4, dVar.d()));
        }
        ze0.q qVarO0 = ze0.q.l0(arrayList).c1(30L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaDeviceHomeAwayModeManager$sendKasaHomeAwayCommand$1$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                emitter.onError(th2);
            }
        };
        qVarO0.E(new df0.g() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.g
            @Override // df0.g
            public final void accept(Object obj) {
                KasaDeviceHomeAwayModeManager.q(lVar, obj);
            }
        }).B(new df0.a() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.h
            @Override // df0.a
            public final void run() {
                KasaDeviceHomeAwayModeManager.r(emitter);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(ze0.r emitter) {
        kotlin.jvm.internal.j.h(emitter, "$emitter");
        emitter.onNext(Boolean.TRUE);
        emitter.onComplete();
    }

    private final ze0.q<Boolean> s(IOTRequest<?> request, final SmartDevice device) {
        ze0.q qVarH0 = ze0.q.h0(request);
        final yf0.l<IOTRequest<?>, ze0.t<? extends Boolean>> lVar = new yf0.l<IOTRequest<?>, ze0.t<? extends Boolean>>() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaDeviceHomeAwayModeManager$sendKasaHomeAwayFirstRequest$1
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends Boolean> invoke(IOTRequest<?> it) {
                Integer errorCode;
                Integer errorCode2;
                Integer errorCode3;
                Integer errorCode4;
                kotlin.jvm.internal.j.h(it, "it");
                IOTResponse iOTResponseInvoke = device.invoke(it);
                if (iOTResponseInvoke == null) {
                    return ze0.q.L(new Exception("Invalid Respond: null"));
                }
                Object data = iOTResponseInvoke.getData();
                kotlin.jvm.internal.j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.camera.impl.SetCameraHomeAwaySettingsFirstResponse");
                SetCameraHomeAwaySettingsFirstResponse setCameraHomeAwaySettingsFirstResponse = (SetCameraHomeAwaySettingsFirstResponse) data;
                IOTResponseStatus status = setCameraHomeAwaySettingsFirstResponse.getSetMotionDetectionResponse().getStatus();
                IOTResponseStatus iOTResponseStatus = IOTResponseStatus.SUCCESS;
                if ((status == iOTResponseStatus || ((errorCode4 = setCameraHomeAwaySettingsFirstResponse.getSetMotionDetectionResponse().getErrorCode()) != null && errorCode4.intValue() == -10008)) && ((setCameraHomeAwaySettingsFirstResponse.getSetPersonDetectionResponse().getStatus() == iOTResponseStatus || ((errorCode3 = setCameraHomeAwaySettingsFirstResponse.getSetPersonDetectionResponse().getErrorCode()) != null && errorCode3.intValue() == -10008)) && ((setCameraHomeAwaySettingsFirstResponse.getSetSoundListenEnableResponse().getStatus() == iOTResponseStatus || ((errorCode2 = setCameraHomeAwaySettingsFirstResponse.getSetSoundListenEnableResponse().getErrorCode()) != null && errorCode2.intValue() == -10008)) && (setCameraHomeAwaySettingsFirstResponse.getSetMotionTrackResponse().getStatus() == iOTResponseStatus || ((errorCode = setCameraHomeAwaySettingsFirstResponse.getSetMotionTrackResponse().getErrorCode()) != null && errorCode.intValue() == -10008))))) {
                    return ze0.q.h0(Boolean.TRUE);
                }
                if (iOTResponseInvoke.getException() != null) {
                    return ze0.q.L(iOTResponseInvoke.getException());
                }
                return ze0.q.L(new Exception("errorCode:" + iOTResponseInvoke.getErrorCode() + ", errorMsg:" + iOTResponseInvoke.getMsg()));
            }
        };
        ze0.q<Boolean> qVarO0 = qVarH0.P(new df0.l() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.j
            @Override // df0.l
            public final Object apply(Object obj) {
                return KasaDeviceHomeAwayModeManager.t(lVar, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "device:SmartDevice):Obse…dSchedulers.mainThread())");
        return qVarO0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t t(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    private final ze0.q<Boolean> u(IOTRequest<?> request, final SmartDevice device) {
        ze0.q qVarH0 = ze0.q.h0(request);
        final yf0.l<IOTRequest<?>, ze0.t<? extends Boolean>> lVar = new yf0.l<IOTRequest<?>, ze0.t<? extends Boolean>>() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaDeviceHomeAwayModeManager$sendKasaHomeAwaySecondRequest$1
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends Boolean> invoke(IOTRequest<?> it) {
                Integer errorCode;
                Integer errorCode2;
                Integer errorCode3;
                kotlin.jvm.internal.j.h(it, "it");
                IOTResponse iOTResponseInvoke = device.invoke(it);
                if (iOTResponseInvoke == null) {
                    return ze0.q.L(new Exception("Invalid Respond: null"));
                }
                Object data = iOTResponseInvoke.getData();
                kotlin.jvm.internal.j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.camera.impl.SetCameraHomeAwaySettingsSecondResponse");
                SetCameraHomeAwaySettingsSecondResponse setCameraHomeAwaySettingsSecondResponse = (SetCameraHomeAwaySettingsSecondResponse) data;
                IOTResponseStatus status = setCameraHomeAwaySettingsSecondResponse.getSetSoundSensitivityResponse().getStatus();
                IOTResponseStatus iOTResponseStatus = IOTResponseStatus.SUCCESS;
                if ((status == iOTResponseStatus || ((errorCode3 = setCameraHomeAwaySettingsSecondResponse.getSetSoundSensitivityResponse().getErrorCode()) != null && errorCode3.intValue() == -10008)) && ((setCameraHomeAwaySettingsSecondResponse.getSetBabyCryDetectionResponse().getStatus() == iOTResponseStatus || ((errorCode2 = setCameraHomeAwaySettingsSecondResponse.getSetBabyCryDetectionResponse().getErrorCode()) != null && errorCode2.intValue() == -10008)) && (setCameraHomeAwaySettingsSecondResponse.getSetMotionDetectionSensitivityResponse().getStatus() == iOTResponseStatus || ((errorCode = setCameraHomeAwaySettingsSecondResponse.getSetMotionDetectionSensitivityResponse().getErrorCode()) != null && errorCode.intValue() == -10008)))) {
                    return ze0.q.h0(Boolean.TRUE);
                }
                if (iOTResponseInvoke.getException() != null) {
                    return ze0.q.L(iOTResponseInvoke.getException());
                }
                return ze0.q.L(new Exception("errorCode:" + iOTResponseInvoke.getErrorCode() + ", errorMsg:" + iOTResponseInvoke.getMsg()));
            }
        };
        ze0.q<Boolean> qVarO0 = qVarH0.P(new df0.l() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.k
            @Override // df0.l
            public final Object apply(Object obj) {
                return KasaDeviceHomeAwayModeManager.v(lVar, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "device:SmartDevice):Obse…dSchedulers.mainThread())");
        return qVarO0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t v(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(DeviceContext deviceContext, List eventNames, boolean z11, int i11, int i12, List msgPushChosenDay, String msgPushSchedule, boolean z12, ze0.r emitter) {
        kotlin.jvm.internal.j.h(deviceContext, "$deviceContext");
        kotlin.jvm.internal.j.h(eventNames, "$eventNames");
        kotlin.jvm.internal.j.h(msgPushChosenDay, "$msgPushChosenDay");
        kotlin.jvm.internal.j.h(msgPushSchedule, "$msgPushSchedule");
        kotlin.jvm.internal.j.h(emitter, "emitter");
        f52991a.k(deviceContext, new b(emitter, eventNames, z11, i11, i12, msgPushChosenDay, msgPushSchedule, z12, deviceContext));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IOTResponse<?> y(DeviceContext deviceContext, SetMotionDetectAreaRequest request) {
        IOTResponse<?> iOTResponseInvoke = DeviceFactory.resolve(deviceContext.getDeviceType(), td0.c.t(deviceContext.getModel())).invoke(td0.c.l(td0.c.i(zd0.a.r(), deviceContext), request));
        kotlin.jvm.internal.j.g(iOTResponseInvoke, "device.invoke(iotRequest)");
        return iOTResponseInvoke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LocalTime z(int msgPushTime) {
        return new LocalTime(msgPushTime / 60, msgPushTime % 60);
    }

    public final ze0.q<Boolean> l(DeviceContext deviceContext, List<? extends DetectArea> detectAreaList, Integer presetIndex) {
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        kotlin.jvm.internal.j.h(detectAreaList, "detectAreaList");
        final SetMotionDetectAreaRequest setMotionDetectAreaRequest = new SetMotionDetectAreaRequest();
        setMotionDetectAreaRequest.setDetectAreaList(detectAreaList);
        if (presetIndex != null) {
            presetIndex.intValue();
            setMotionDetectAreaRequest.setViewPointIndex(presetIndex);
        }
        ze0.q qVarH0 = ze0.q.h0(deviceContext);
        final yf0.l<DeviceContext, ze0.t<? extends Boolean>> lVar = new yf0.l<DeviceContext, ze0.t<? extends Boolean>>() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaDeviceHomeAwayModeManager$requestSetDetectArea$2
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends Boolean> invoke(DeviceContext context) {
                Integer errorCode;
                kotlin.jvm.internal.j.h(context, "context");
                IOTResponse iOTResponseY = KasaDeviceHomeAwayModeManager.f52991a.y(context, setMotionDetectAreaRequest);
                if (iOTResponseY == null) {
                    return ze0.q.L(new Exception("Invalid Respond: null"));
                }
                if (IOTResponseStatus.SUCCESS == iOTResponseY.getStatus() || ((errorCode = iOTResponseY.getErrorCode()) != null && errorCode.intValue() == -10008)) {
                    return ze0.q.h0(Boolean.TRUE);
                }
                if (iOTResponseY.getException() != null) {
                    return ze0.q.L(iOTResponseY.getException());
                }
                return ze0.q.L(new Exception("errorCode:" + iOTResponseY.getErrorCode() + ", errorMsg:" + iOTResponseY.getMsg()));
            }
        };
        ze0.q<Boolean> qVarO0 = qVarH0.P(new df0.l() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.l
            @Override // df0.l
            public final Object apply(Object obj) {
                return KasaDeviceHomeAwayModeManager.m(lVar, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "request = SetMotionDetec…dSchedulers.mainThread())");
        return qVarO0;
    }

    public final ze0.q<Boolean> n(final String deviceIdMD5, final boolean inHomeMode) {
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        ze0.q<Boolean> qVarO = ze0.q.o(new ze0.s() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.e
            @Override // ze0.s
            public final void subscribe(ze0.r rVar) {
                KasaDeviceHomeAwayModeManager.o(deviceIdMD5, inHomeMode, rVar);
            }
        });
        kotlin.jvm.internal.j.g(qVarO, "create { emitter->\n     …ibe()\n        }\n        }");
        return qVarO;
    }

    public final ze0.q<Boolean> w(final DeviceContext deviceContext, final List<String> eventNames, final boolean eventEnable, final String msgPushSchedule, final int msgPushStartTime, final int msgPushEndTime, final List<? extends DayOfWeek> msgPushChosenDay, final boolean limitMsgPush) {
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        kotlin.jvm.internal.j.h(eventNames, "eventNames");
        kotlin.jvm.internal.j.h(msgPushSchedule, "msgPushSchedule");
        kotlin.jvm.internal.j.h(msgPushChosenDay, "msgPushChosenDay");
        ze0.q<Boolean> qVarO0 = ze0.q.o(new ze0.s() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.i
            @Override // ze0.s
            public final void subscribe(ze0.r rVar) {
                KasaDeviceHomeAwayModeManager.x(deviceContext, eventNames, eventEnable, msgPushStartTime, msgPushEndTime, msgPushChosenDay, msgPushSchedule, limitMsgPush, rVar);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "create<Boolean> { emitte…dSchedulers.mainThread())");
        return qVarO0;
    }
}

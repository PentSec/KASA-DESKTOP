package z8;

import androidx.exifinterface.media.ExifInterface;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.smartactions.AbstractSmartActions;
import com.tplinkra.smartactions.SmartActions;
import com.tplinkra.smartactions.impl.DeleteDeviceRequest;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SmartActionsDeleteDeviceInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lz8/c;", "Lv8/a;", "Lz8/a;", "", "deviceId", "Ldo/b;", "Lcom/tplinkra/iot/IOTResponse;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lzd0/a;", "l", "Lzd0/a;", "appConfig", "Lcom/tplinkra/smartactions/SmartActions;", "m", "Lcom/tplinkra/smartactions/SmartActions;", "smartActions", "<init>", "(Lzd0/a;Lcom/tplinkra/smartactions/SmartActions;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c extends v8.a implements a {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final SmartActions smartActions;

    public c(zd0.a appConfig, SmartActions smartActions) {
        j.h(appConfig, "appConfig");
        j.h(smartActions, "smartActions");
        this.appConfig = appConfig;
        this.smartActions = smartActions;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IOTResponse P0(String deviceId, c this$0) {
        j.h(deviceId, "$deviceId");
        j.h(this$0, "this$0");
        DeleteDeviceRequest deleteDeviceRequest = new DeleteDeviceRequest();
        deleteDeviceRequest.setDeviceId(deviceId);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(ContextFactory.b(td0.c.o(this$0.appConfig), null)).withRequest(deleteDeviceRequest).build();
        SmartActions smartActions = this$0.smartActions;
        j.f(smartActions, "null cannot be cast to non-null type com.tplinkra.smartactions.AbstractSmartActions");
        return ((AbstractSmartActions) smartActions).invoke(iOTRequestBuild);
    }

    @Override // z8.a
    public p000do.b<IOTResponse<?>> V(final String deviceId) {
        j.h(deviceId, "deviceId");
        return L0(new Callable() { // from class: z8.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return c.P0(deviceId, this);
            }
        });
    }
}

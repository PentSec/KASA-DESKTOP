package rb;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import rb.d;

/* JADX INFO: compiled from: DefaultDeviceDetailPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0017\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lrb/b;", "Lrb/d;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lrb/a;", "Lzd0/a;", "f", "Lzd0/a;", "getAppConfig", "()Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/domain/device/common/c;", "iotDeviceInteractor", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/domain/device/common/c;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b<V extends d> extends a<V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(zd0.a appConfig, com.tplink.hellotp.domain.device.common.c iotDeviceInteractor) {
        super(appConfig, iotDeviceInteractor);
        j.h(appConfig, "appConfig");
        j.h(iotDeviceInteractor, "iotDeviceInteractor");
        this.appConfig = appConfig;
    }
}

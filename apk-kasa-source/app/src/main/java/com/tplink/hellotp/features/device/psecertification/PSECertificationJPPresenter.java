package com.tplink.hellotp.features.device.psecertification;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.tplink.hellotp.features.device.psecertification.c;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.ui.mvp.e;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;

/* JADX INFO: compiled from: PSECertificationJPPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0019B\u0017\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u0014\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/tplink/hellotp/features/device/psecertification/PSECertificationJPPresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/device/psecertification/b;", "Lcom/tplink/hellotp/features/device/psecertification/a;", "", "deviceId", "Lpf0/j;", "G8", "H8", "Lcom/tplinkra/iot/devices/DeviceContext;", "F8", "Lcom/tplink/hellotp/features/device/psecertification/c;", NotificationCompat.CATEGORY_EVENT, "n5", "Lcom/tplink/hellotp/model/AppManager;", "c", "Lcom/tplink/hellotp/model/AppManager;", "appManager", "Lcom/tplink/hellotp/domain/device/psecertification/a;", "d", "Lcom/tplink/hellotp/domain/device/psecertification/a;", "processPSECertificationResponseInteractor", "<init>", "(Lcom/tplink/hellotp/model/AppManager;Lcom/tplink/hellotp/domain/device/psecertification/a;)V", "e", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PSECertificationJPPresenter extends e<b> implements a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f15414f = PSECertificationJPPresenter.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final AppManager appManager;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.device.psecertification.a processPSECertificationResponseInteractor;

    public PSECertificationJPPresenter(AppManager appManager, com.tplink.hellotp.domain.device.psecertification.a processPSECertificationResponseInteractor) {
        j.h(appManager, "appManager");
        j.h(processPSECertificationResponseInteractor, "processPSECertificationResponseInteractor");
        this.appManager = appManager;
        this.processPSECertificationResponseInteractor = processPSECertificationResponseInteractor;
        processPSECertificationResponseInteractor.c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.tplinkra.iot.devices.DeviceContext] */
    public final DeviceContext F8(String deviceId) {
        Object obj = null;
        if (TextUtils.isEmpty(deviceId)) {
            return null;
        }
        DeviceContext deviceContextZ = this.appManager.z(deviceId);
        if (deviceContextZ == null) {
            deviceContextZ = this.appManager.B(deviceId);
        }
        if (deviceContextZ != null) {
            return deviceContextZ;
        }
        List<DeviceContext> filteredNewDevices = this.appManager.getFilteredNewDevices();
        if (filteredNewDevices != null) {
            Iterator it = filteredNewDevices.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (j.c(((DeviceContext) next).getDeviceId(), deviceId)) {
                    obj = next;
                    break;
                }
            }
            obj = (DeviceContext) obj;
        }
        return obj;
    }

    private final void G8(String str) {
        try {
            l.d(this, null, null, new PSECertificationJPPresenter$processAccept$1(this, str, null), 3, null);
        } catch (Exception e11) {
            r.b(f15414f, r.d(e11));
        }
    }

    private final void H8(String str) {
        try {
            l.d(this, null, null, new PSECertificationJPPresenter$processReject$1(this, str, null), 3, null);
        } catch (Exception e11) {
            r.b(f15414f, r.d(e11));
        }
    }

    @Override // com.tplink.hellotp.features.device.psecertification.a
    public void n5(c event) {
        j.h(event, "event");
        if (event instanceof c.AcceptSelected) {
            G8(((c.AcceptSelected) event).getDeviceId());
        } else if (event instanceof c.ConfirmRejectSelected) {
            H8(((c.ConfirmRejectSelected) event).getDeviceId());
        }
    }
}

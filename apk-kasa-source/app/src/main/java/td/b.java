package td;

import android.content.res.Resources;
import android.util.Log;
import android.util.SparseIntArray;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.util.q;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.lock.impl.LockDeviceState;
import com.tplinkra.iot.devices.lock.impl.LockState;
import com.tplinkra.iot.devices.sensor.impl.SensorDeviceState;
import com.tplinkra.iot.devices.sensor.impl.SensorStatus;

/* JADX INFO: compiled from: ZDeviceListItemViewDelegateImpl.java */
/* JADX INFO: loaded from: classes3.dex */
class b implements td.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f90080e = "b";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DeviceContext f90081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f90082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseIntArray f90083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q f90084d;

    /* JADX INFO: compiled from: ZDeviceListItemViewDelegateImpl.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f90085a;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f90085a = iArr;
            try {
                iArr[DeviceType.CONTACT_SENSOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f90085a[DeviceType.MOTION_SENSOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f90085a[DeviceType.DOOR_LOCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    b(DeviceContext deviceContext, Resources resources, SparseIntArray sparseIntArray, q qVar) {
        this.f90081a = deviceContext;
        this.f90082b = resources;
        this.f90083c = sparseIntArray;
        this.f90084d = qVar;
    }

    private boolean d(DeviceContext deviceContext) {
        LockDeviceState lockDeviceState;
        try {
            if (deviceContext.getDeviceState() != null) {
                DeviceState deviceStateE = td0.b.e(deviceContext, deviceContext.getDeviceState().getClass());
                int i11 = a.f90085a[DeviceType.getDeviceTypeFrom(deviceContext).ordinal()];
                if (i11 != 1 && i11 != 2) {
                    return i11 == 3 && (lockDeviceState = (LockDeviceState) deviceStateE) != null && lockDeviceState.getLockState() != null && lockDeviceState.getLockState() == LockState.DOOR_LOCK_OFF;
                }
                SensorDeviceState sensorDeviceState = (SensorDeviceState) deviceStateE;
                return sensorDeviceState != null && sensorDeviceState.getSensorStatus() == SensorStatus.TRIGGERED;
            }
        } catch (ClassCastException e11) {
            r.b(f90080e, Log.getStackTraceString(e11));
        }
        return false;
    }

    @Override // td.a
    public int a() {
        return d(this.f90081a) ? this.f90083c.get(ue.a.f90762d) : this.f90083c.get(ue.a.f90763e);
    }

    @Override // td.a
    public String b() {
        if (d(this.f90081a)) {
            return this.f90082b.getString(this.f90083c.get(ue.a.f90760b));
        }
        return this.f90082b.getString(this.f90083c.get(ue.a.f90761c));
    }

    @Override // td.a
    public String c() {
        boolean zD = d(this.f90081a);
        int iJ = Utils.J(this.f90081a.getDeviceState().getLastUpdateTimestamp(), 0);
        if (zD) {
            return this.f90084d.b(this.f90082b.getString(this.f90083c.get(ue.a.f90764f)), iJ);
        }
        return this.f90084d.b(this.f90082b.getString(this.f90083c.get(ue.a.f90765g)), iJ);
    }
}

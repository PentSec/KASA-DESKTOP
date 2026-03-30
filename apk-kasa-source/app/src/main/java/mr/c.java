package mr;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.iot.devicecommon.feature.LowBatteryFeature;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.child.SensorRepository;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.BatteryDetectInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.RealTimeBatteryInfoResult;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import ze0.q;

/* JADX INFO: compiled from: SensorLowBatteryFeatureHelper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0010\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H\u0016J\u0010\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\u0016J\u0010\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005H\u0016R\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\fR\u001c\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000f¨\u0006\u0013"}, d2 = {"Lmr/c;", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature$b;", "Lze0/q;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/result/RealTimeBatteryInfoResult;", "b", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/result/BatteryDetectInfoResult;", "c", "", "a", "d", "Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;", "Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;", "mSensorRepository", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "Landroidx/lifecycle/LiveData;", "mBaseALIoTDeviceLiveData", "<init>", "(Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;Landroidx/lifecycle/LiveData;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c implements LowBatteryFeature.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SensorRepository mSensorRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final LiveData<BaseALIoTDevice> mBaseALIoTDeviceLiveData;

    public c(SensorRepository mSensorRepository, LiveData<BaseALIoTDevice> mBaseALIoTDeviceLiveData) {
        j.h(mSensorRepository, "mSensorRepository");
        j.h(mBaseALIoTDeviceLiveData, "mBaseALIoTDeviceLiveData");
        this.mSensorRepository = mSensorRepository;
        this.mBaseALIoTDeviceLiveData = mBaseALIoTDeviceLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean f(BaseALIoTDevice baseALIoTDevice) {
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        IoTSubDevice ioTSubDevice = localIoTDevice instanceof IoTSubDevice ? (IoTSubDevice) localIoTDevice : null;
        if (ioTSubDevice != null) {
            return Boolean.valueOf(ioTSubDevice.isAtLowBattery());
        }
        return null;
    }

    @Override // com.tplink.iot.devicecommon.feature.LowBatteryFeature.b
    public LiveData<Boolean> a() {
        LiveData<Boolean> map = Transformations.map(this.mBaseALIoTDeviceLiveData, new Function() { // from class: mr.b
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return c.f((BaseALIoTDevice) obj);
            }
        });
        j.g(map, "map(mBaseALIoTDeviceLive….isAtLowBattery\n        }");
        return map;
    }

    @Override // com.tplink.iot.devicecommon.feature.LowBatteryFeature.b
    public q<RealTimeBatteryInfoResult> b() {
        q<RealTimeBatteryInfoResult> qVarH1 = this.mSensorRepository.H1();
        j.g(qVarH1, "mSensorRepository.realTimeBatteryInfo");
        return qVarH1;
    }

    @Override // com.tplink.iot.devicecommon.feature.LowBatteryFeature.b
    public LiveData<BatteryDetectInfoResult> c() {
        LiveData<BatteryDetectInfoResult> liveDataZ1 = this.mSensorRepository.z1();
        j.g(liveDataZ1, "mSensorRepository.batteryDetectInfoLiveData");
        return liveDataZ1;
    }

    @Override // com.tplink.iot.devicecommon.feature.LowBatteryFeature.b
    public LiveData<RealTimeBatteryInfoResult> d() {
        LiveData<RealTimeBatteryInfoResult> liveDataJ1 = this.mSensorRepository.J1();
        j.g(liveDataJ1, "mSensorRepository.realTimeBatteryInfoLiveData");
        return liveDataJ1;
    }
}

package sr;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.iot.devicecommon.feature.LowBatteryFeature;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.child.TRVRepository;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.BatteryDetectInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.RealTimeBatteryInfoResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import ze0.q;

/* JADX INFO: compiled from: TRVLowBatteryFeatureHelper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0010\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H\u0016J\u0010\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\u0016J\u0010\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005H\u0016R\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\fR\u001c\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000f¨\u0006\u0013"}, d2 = {"Lsr/b;", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature$b;", "Lze0/q;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/result/RealTimeBatteryInfoResult;", "b", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/result/BatteryDetectInfoResult;", "c", "", "a", "d", "Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", "Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", "mTRVRepository", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "Landroidx/lifecycle/LiveData;", "mBaseALIoTDeviceLiveData", "<init>", "(Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;Landroidx/lifecycle/LiveData;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b implements LowBatteryFeature.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TRVRepository mTRVRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final LiveData<BaseALIoTDevice> mBaseALIoTDeviceLiveData;

    public b(TRVRepository mTRVRepository, LiveData<BaseALIoTDevice> mBaseALIoTDeviceLiveData) {
        j.h(mTRVRepository, "mTRVRepository");
        j.h(mBaseALIoTDeviceLiveData, "mBaseALIoTDeviceLiveData");
        this.mTRVRepository = mTRVRepository;
        this.mBaseALIoTDeviceLiveData = mBaseALIoTDeviceLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean f(BaseALIoTDevice baseALIoTDevice) {
        List<EnumTRVState> trvStates;
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        IoTSubDevice ioTSubDevice = localIoTDevice instanceof IoTSubDevice ? (IoTSubDevice) localIoTDevice : null;
        if (ioTSubDevice == null || (trvStates = ioTSubDevice.getTrvStates()) == null) {
            return null;
        }
        return Boolean.valueOf(trvStates.contains(EnumTRVState.LOW_BATTERY));
    }

    @Override // com.tplink.iot.devicecommon.feature.LowBatteryFeature.b
    public LiveData<Boolean> a() {
        LiveData<Boolean> map = Transformations.map(this.mBaseALIoTDeviceLiveData, new Function() { // from class: sr.a
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return b.f((BaseALIoTDevice) obj);
            }
        });
        j.g(map, "map(mBaseALIoTDeviceLive…te.LOW_BATTERY)\n        }");
        return map;
    }

    @Override // com.tplink.iot.devicecommon.feature.LowBatteryFeature.b
    public q<RealTimeBatteryInfoResult> b() {
        q<RealTimeBatteryInfoResult> qVarH1 = this.mTRVRepository.H1();
        j.g(qVarH1, "mTRVRepository.realTimeBatteryInfo");
        return qVarH1;
    }

    @Override // com.tplink.iot.devicecommon.feature.LowBatteryFeature.b
    public LiveData<BatteryDetectInfoResult> c() {
        LiveData<BatteryDetectInfoResult> liveDataZ1 = this.mTRVRepository.z1();
        j.g(liveDataZ1, "mTRVRepository.batteryDetectInfoLiveData");
        return liveDataZ1;
    }

    @Override // com.tplink.iot.devicecommon.feature.LowBatteryFeature.b
    public LiveData<RealTimeBatteryInfoResult> d() {
        LiveData<RealTimeBatteryInfoResult> liveDataJ1 = this.mTRVRepository.J1();
        j.g(liveDataJ1, "mTRVRepository.realTimeBatteryInfoLiveData");
        return liveDataJ1;
    }
}

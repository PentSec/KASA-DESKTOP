package zq;

import com.tplink.iot.cloud.bean.thing.params.ThingServiceParams;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository;
import com.tplink.libtapocameranetwork.model.camerahub.SirenTypeList;
import com.tplink.libtapoiotapi.repository.parent.HubRepository;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.AlarmVolume;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.r;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: FeaturedActionHelper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J,\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bJ\u001e\u0010\r\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0012"}, d2 = {"Lzq/a;", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/AlarmVolume;", "alarmVolume", "", "alarmTimeInSec", "", "specificAlarmType", "Lcom/tplink/iot/cloud/bean/thing/params/ThingServiceParams;", "a", "alarmType", "b", "Lpf0/j;", "d", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f93993a = new a();

    private a() {
    }

    public static /* synthetic */ ThingServiceParams c(a aVar, BaseALIoTDevice baseALIoTDevice, AlarmVolume alarmVolume, int i11, String str, int i12, Object obj) {
        if ((i12 & 8) != 0) {
            str = null;
        }
        return aVar.a(baseALIoTDevice, alarmVolume, i11, str);
    }

    public final ThingServiceParams a(BaseALIoTDevice device, AlarmVolume alarmVolume, int alarmTimeInSec, String specificAlarmType) {
        List<String> listI;
        j.h(alarmVolume, "alarmVolume");
        boolean z11 = true;
        if (device != null && device.isCameraHub()) {
            SirenTypeList value = ((CameraHubSettingRepository) d.e(device.getDeviceIdMD5(), CameraHubSettingRepository.class)).P0().getValue();
            if (value == null || (listI = value.getSirenTypeList()) == null) {
                listI = r.i();
            }
        } else {
            if (!(device != null && device.isHub()) || (listI = ((HubRepository) d.h(device.getDeviceIdMD5(), HubRepository.class)).l2().getValue()) == null) {
                listI = r.i();
            }
        }
        if (specificAlarmType != null && specificAlarmType.length() != 0) {
            z11 = false;
        }
        if ((z11 || !listI.contains(specificAlarmType)) && (specificAlarmType = (String) CollectionsKt___CollectionsKt.N(listI)) == null) {
            specificAlarmType = "";
        }
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.r("type", specificAlarmType);
        jVar.r("volume", alarmVolume.getValue());
        jVar.q(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Integer.valueOf(alarmTimeInSec));
        return new ThingServiceParams("ring", jVar);
    }

    public final ThingServiceParams b(String alarmType, String alarmVolume, int alarmTimeInSec) {
        j.h(alarmType, "alarmType");
        j.h(alarmVolume, "alarmVolume");
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.r("type", alarmType);
        jVar.r("volume", alarmVolume);
        jVar.q(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Integer.valueOf(alarmTimeInSec));
        return new ThingServiceParams("ring", jVar);
    }

    public final void d(BaseALIoTDevice device) {
        j.h(device, "device");
        if (device.isCameraHub()) {
            ((CameraHubSettingRepository) d.e(device.getDeviceIdMD5(), CameraHubSettingRepository.class)).O0().L0();
        } else if (device.isHub()) {
            ((HubRepository) d.h(device.getDeviceIdMD5(), HubRepository.class)).k2().L0();
        }
    }
}

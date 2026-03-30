package k80;

import com.tplink.libtpnetwork.iprovider.base.iDeviceProvider;
import com.tplink.libtpnetwork.iprovider.commondevice.iCommonDeviceProvider;
import com.tplink.libtpnetwork.iprovider.kasa.common.iKasaCommonProvider;
import com.tplink.libtpnetwork.iprovider.kasa.iKasaProvider;
import com.tplink.libtpnetwork.iprovider.tapo.camera.ITapoCameraUtilsProvider;
import com.tplink.libtpnetwork.iprovider.tapo.camera.iTapoCameraProvider;
import com.tplink.libtpnetwork.iprovider.tapo.camera.iTapoSubCameraDeviceProvider;
import com.tplink.libtpnetwork.iprovider.tapo.iot.bulb.iTapoBulbProvider;
import com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider;
import com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoSubIoTDeviceProvider;
import com.tplink.libtpnetwork.iprovider.tapo.iot.sensor.iTapoSensorProvider;
import com.tplink.libtpnetwork.iprovider.tapo.iot.switches.iTapoSwitchProvider;
import com.tplink.libtpnetwork.iprovider.tapo.robot.iTapoRobotProvider;
import l80.b;
import p80.c;

/* JADX INFO: compiled from: DeviceServiceManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static iKasaProvider f80692a = (iKasaProvider) b.a(iKasaProvider.class, new n80.a());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static iTapoIoTProvider f80693b = (iTapoIoTProvider) b.a(iTapoIoTProvider.class, new q80.a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static iTapoCameraProvider f80694c = (iTapoCameraProvider) b.a(iTapoCameraProvider.class, new p80.a());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static iTapoSubCameraDeviceProvider f80695d = (iTapoSubCameraDeviceProvider) b.a(iTapoSubCameraDeviceProvider.class, new c());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static iTapoRobotProvider f80696e = (iTapoRobotProvider) b.a(iTapoRobotProvider.class, new u80.a());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static iTapoBulbProvider f80697f = (iTapoBulbProvider) b.a(iTapoBulbProvider.class, new r80.a());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static iTapoSubIoTDeviceProvider f80698g = (iTapoSubIoTDeviceProvider) b.a(iTapoSubIoTDeviceProvider.class, new q80.b());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static iTapoSensorProvider f80699h = (iTapoSensorProvider) b.a(iTapoSensorProvider.class, new s80.a());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static iTapoSwitchProvider f80700i = (iTapoSwitchProvider) b.a(iTapoSwitchProvider.class, new t80.a());

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static iDeviceProvider f80701j = new l80.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static iKasaCommonProvider f80702k = (iKasaCommonProvider) b.a(iKasaCommonProvider.class, new o80.a());

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static iCommonDeviceProvider f80703l = (iCommonDeviceProvider) b.a(iCommonDeviceProvider.class, new m80.a());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static ITapoCameraUtilsProvider f80704m = (ITapoCameraUtilsProvider) b.a(ITapoCameraUtilsProvider.class, new p80.b());
}

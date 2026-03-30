package r20;

import com.tplink.libtapocameranetwork.model.BatCamAlarmConfig;
import com.tplink.libtapocameranetwork.model.BatCamAlarmPlan;
import com.tplink.libtapocameranetwork.model.BatCamOsdConfig;
import com.tplink.libtapocameranetwork.model.BatteryCamAlarmMultiInfo;
import com.tplink.libtapocameranetwork.model.BatteryCamMultiInfo;
import com.tplink.libtapocameranetwork.model.BatteryConfig;
import com.tplink.libtapocameranetwork.model.BatteryPowerSave;
import com.tplink.libtapocameranetwork.model.BatteryStatus;
import com.tplink.libtapocameranetwork.model.BatteryUseTime;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ChargingMode;
import com.tplink.libtapocameranetwork.model.ClipsConfig;
import com.tplink.libtapocameranetwork.model.CommonStatus;
import com.tplink.libtapocameranetwork.model.HubAlarmSoundConfig;
import com.tplink.libtapocameranetwork.model.HubSirenPlayStatus;
import com.tplink.libtapocameranetwork.model.InfLampIntensityConfig;
import com.tplink.libtapocameranetwork.model.MultiChildCameraSDCardInfos;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.SingleChildCameraDeviceId;
import com.tplink.libtapocameranetwork.model.SirenStatusParams;
import com.tplink.libtapocameranetwork.model.SirenStatusResult;
import com.tplink.libtapocameranetwork.model.TriggerHubAlarmSetting;
import com.tplink.libtapocameranetwork.model.camerahub.EmptyMap;
import java.util.List;

/* JADX INFO: compiled from: BatteryCameraProtocol.java */
/* JADX INFO: loaded from: classes6.dex */
public interface a {
    ze0.q<Response> A(CommonStatus commonStatus);

    ze0.q<Response> B(ChargingMode chargingMode);

    ze0.q<Response<BatCamOsdConfig>> C();

    ze0.q<Response<HubSirenPlayStatus>> D();

    ze0.q<Response<SirenStatusResult>> a();

    ze0.q<Response<BatteryCamAlarmMultiInfo>> b(CameraComponent cameraComponent);

    ze0.q<Response<BatteryConfig>> c();

    ze0.q<Response> d(HubSirenPlayStatus hubSirenPlayStatus);

    ze0.q<Response<EmptyMap>> e(String str);

    ze0.q<Response<TriggerHubAlarmSetting>> f();

    ze0.q<Response<BatteryCamMultiInfo>> g();

    ze0.q<Response<CommonStatus>> h();

    ze0.q<Response<EmptyMap>> i(ClipsConfig clipsConfig);

    ze0.q<Response<EmptyMap>> j(String str);

    ze0.q<Response<ChargingMode>> k();

    ze0.q<Response<EmptyMap>> l(BatCamAlarmPlan batCamAlarmPlan);

    ze0.q<Response<BatteryStatus>> m();

    ze0.q<Response<EmptyMap>> n(BatteryConfig batteryConfig);

    ze0.q<Response<BatCamAlarmConfig>> o();

    ze0.q<Response<MultiChildCameraSDCardInfos>> p(List<SingleChildCameraDeviceId> list);

    ze0.q<Response> q(HubAlarmSoundConfig hubAlarmSoundConfig);

    ze0.q<Response<InfLampIntensityConfig>> r();

    ze0.q<Response<EmptyMap>> s(BatCamAlarmConfig batCamAlarmConfig);

    ze0.q<Response<BatteryPowerSave>> t();

    ze0.q<Response<BatteryUseTime>> u();

    ze0.q<Response<EmptyMap>> v(BatteryPowerSave batteryPowerSave);

    ze0.q<Response<ClipsConfig>> w();

    ze0.q<Response<EmptyMap>> x(SirenStatusParams sirenStatusParams);

    ze0.q<Response<EmptyMap>> y(boolean z11);

    ze0.q<Response<EmptyMap>> z(Boolean bool, Boolean bool2, Boolean bool3, String str);
}

package r20;

import com.tplink.libtapocameranetwork.model.BatCamAlarmConfig;
import com.tplink.libtapocameranetwork.model.BatCamAlarmPlan;
import com.tplink.libtapocameranetwork.model.BatCamOsdElement;
import com.tplink.libtapocameranetwork.model.BatteryConfig;
import com.tplink.libtapocameranetwork.model.BatteryPowerSave;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ChargingMode;
import com.tplink.libtapocameranetwork.model.ClipsConfig;
import com.tplink.libtapocameranetwork.model.CommonStatus;
import com.tplink.libtapocameranetwork.model.HubAlarmSoundConfig;
import com.tplink.libtapocameranetwork.model.HubSirenPlayStatus;
import com.tplink.libtapocameranetwork.model.InfLampIntensityConfig;
import com.tplink.libtapocameranetwork.model.Method;
import com.tplink.libtapocameranetwork.model.Module;
import com.tplink.libtapocameranetwork.model.MultiChildCameraDeviceId;
import com.tplink.libtapocameranetwork.model.MultipleRequest;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.Request;
import com.tplink.libtapocameranetwork.model.Section;
import com.tplink.libtapocameranetwork.model.SingleChildCameraDeviceId;
import com.tplink.libtapocameranetwork.model.SirenStatusParams;
import com.tplink.libtapocameranetwork.model.Wrapper;
import com.tplink.libtapocameranetwork.model.Wrappers;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import u20.h8;

/* JADX INFO: compiled from: BatteryCameraRequestGenerator.java */
/* JADX INFO: loaded from: classes6.dex */
public class h0 extends h8 {
    @Override // u20.h8
    public Request<MultipleRequest> G1() {
        return W1(Collections.singletonList(M(Method.GET_VEHICLE_DETECTION_CONFIG, Module.VEHICLE_DETECTION, Section.EMPTY, Collections.emptyMap())));
    }

    public Request<MultipleRequest> U3() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_ALARM_CONFIG, Module.MSG_ALARM, Section.EMPTY, Collections.emptyMap()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> V3() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Section.OSD_LOGO.getValue());
        arrayList.add(Section.OSD_DATE.getValue());
        arrayList.add(Section.OSD_LABEL.getValue());
        return U1(new Request<>(Method.GET_OSD, new Wrapper(Module.OSD, Section.NAME, arrayList)));
    }

    public Request<MultipleRequest> W3(CameraComponent cameraComponent) {
        ArrayList arrayList = new ArrayList();
        Method method = Method.GET_ALARM_CONFIG;
        Module module = Module.MSG_ALARM;
        Section section = Section.EMPTY;
        arrayList.add(M(method, module, section, Collections.emptyMap()));
        arrayList.add(M(Method.GET_ALARM_PLAN, Module.MSG_ALARM_PLAN, section, Collections.emptyMap()));
        arrayList.add(M(Method.GET_SIREN_TYPE_LIST, module, section, Collections.emptyMap()));
        arrayList.add(M(Method.GET_LIGHT_TYPE_LIST, module, section, Collections.emptyMap()));
        arrayList.add(M(Method.GET_SIREN_STATUS, module, section, Collections.emptyMap()));
        if (cameraComponent != null && cameraComponent.isSupportBatCamAlarmConnectHub()) {
            arrayList.add(M(Method.GET_HUB_ALARM_STATUS, module, section, Collections.emptyMap()));
            arrayList.add(M(Method.GET_HUB_ALARM_SOUND_CONFIG, module, section, Collections.emptyMap()));
            arrayList.add(M(Method.GET_HUB_SIREN_TYPE_LIST, module, section, Collections.emptyMap()));
        }
        return W1(arrayList);
    }

    public Request<MultipleRequest> X3() {
        ArrayList arrayList = new ArrayList();
        Method method = Method.GET_BATTERY_STATUS;
        Module module = Module.BATTERY;
        Section section = Section.EMPTY;
        arrayList.add(M(method, module, section, Collections.emptyMap()));
        arrayList.add(M(Method.GET_BATTERY_CONFIG, module, section, Collections.emptyMap()));
        arrayList.add(M(Method.GET_BATTERY_POWER_SAVE, module, section, Collections.emptyMap()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> Y3() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_BATTERY_CONFIG, Module.BATTERY, Section.EMPTY, Collections.emptyMap()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> Z3() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_BATTERY_POWER_SAVE, Module.BATTERY, Section.EMPTY, Collections.emptyMap()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> a4() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_BATTERY_STATUS, Module.BATTERY, Section.EMPTY, Collections.emptyMap()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> b4() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_CHARGING_MODE, Module.BATTERY, Section.EMPTY, Collections.emptyMap()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> c4() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_CHARGING_PRIVACY_MODE, Module.BATTERY, Section.EMPTY, Collections.emptyMap()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> d4() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_CLIPS_CONFIG, Module.CLIPS, Section.EMPTY, Collections.emptyMap()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> e4() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_HUB_SIREN_PLAY, Module.MSG_ALARM, Section.EMPTY, Collections.emptyMap()));
        return W1(arrayList);
    }

    @Override // u20.h8
    public Request<MultipleRequest> f1() {
        return W1(Collections.singletonList(M(Method.GET_PET_DETECTION_CONFIG, Module.PET_DETECTION, Section.EMPTY, Collections.emptyMap())));
    }

    public Request<MultipleRequest> f4() {
        return W1(Collections.singletonList(M(Method.GET_INF_LAMP_INTENSITY, Module.IMAGE, Section.NAME, Section.INF_LAMP.getValue())));
    }

    public Request<MultipleRequest> g4() {
        return V1(M(Method.GET_LAST_BATTERY_USE_TIME, Module.BATTERY, Section.EMPTY, Collections.emptyMap()));
    }

    public Request<MultipleRequest> h4(List<SingleChildCameraDeviceId> list) {
        return U1(new Request<>(Method.GET_SDCARD_CHILD_USED_SPACE, new Wrapper(Module.HARD_DISK_MANAGE, Section.EMPTY, new MultiChildCameraDeviceId(list))));
    }

    public Request<MultipleRequest> i4() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.GET_SIREN_STATUS, Module.MSG_ALARM, Section.EMPTY, Collections.emptyMap()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> j4() {
        ArrayList arrayList = new ArrayList();
        Method method = Method.GET_HUB_ALARM_SOUND_CONFIG;
        Module module = Module.MSG_ALARM;
        Section section = Section.EMPTY;
        arrayList.add(M(method, module, section, Collections.emptyMap()));
        arrayList.add(M(Method.GET_HUB_SIREN_PLAY, module, section, Collections.emptyMap()));
        return W1(arrayList);
    }

    public Request<MultipleRequest> k4(String str) {
        return U1(new Request<>(Method.REMOVE_SDCARD_CHILD_RECORD, new Wrapper(Module.HARD_DISK_MANAGE, Section.DEVICE_ID, str)));
    }

    public Request<MultipleRequest> l4(BatCamAlarmConfig batCamAlarmConfig) {
        return U1(new Request<>(Method.SET_ALARM_CONFIG, new Wrapper(Module.MSG_ALARM, Section.EMPTY, batCamAlarmConfig)));
    }

    public Request<MultipleRequest> m4(BatCamAlarmPlan batCamAlarmPlan) {
        return U1(new Request<>(Method.SET_ALARM_PLAN, new Wrapper(Module.MSG_ALARM_PLAN, Section.EMPTY, batCamAlarmPlan)));
    }

    public Request<MultipleRequest> n4(Boolean bool, Boolean bool2, Boolean bool3, String str) {
        ArrayList arrayList = new ArrayList();
        if (bool != null) {
            arrayList.add(new Wrapper(Module.OSD, Section.OSD_DATE, new BatCamOsdElement(OptionSwitch.fromBoolean(bool.booleanValue()).getRaw(), null)));
        }
        if (bool2 != null) {
            arrayList.add(new Wrapper(Module.OSD, Section.OSD_LOGO, new BatCamOsdElement(OptionSwitch.fromBoolean(bool2.booleanValue()).getRaw(), null)));
        }
        if (bool3 != null) {
            if (str == null) {
                str = SSLClient.WHITE_SPACE;
            }
            arrayList.add(new Wrapper(Module.OSD, Section.OSD_LABEL, new BatCamOsdElement(OptionSwitch.fromBoolean(bool3.booleanValue()).getRaw(), str)));
        }
        return V1(new Request<>(Method.SET_OSD, new Wrappers(arrayList)));
    }

    public Request<MultipleRequest> o4(BatteryConfig batteryConfig) {
        return U1(new Request<>(Method.SET_BATTERY_CONFIG, new Wrapper(Module.BATTERY, Section.CONFIG, batteryConfig)));
    }

    public Request<MultipleRequest> p4(BatteryPowerSave batteryPowerSave) {
        return U1(new Request<>(Method.SET_BATTERY_POWER_SAVE, new Wrapper(Module.BATTERY, Section.POWER_SAVE, batteryPowerSave)));
    }

    public Request<MultipleRequest> q4(ChargingMode chargingMode) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_CHARGING_MODE, Module.BATTERY, Section.CHARGING_MODE, chargingMode));
        return W1(arrayList);
    }

    public Request<MultipleRequest> r4(boolean z11) {
        return U1(new Request<>(Method.SET_CHARGING_PRIVACY_MODE, new Wrapper(Module.BATTERY, Section.CHARGING_PRIVACY_MODE, new CommonStatus(z11))));
    }

    public Request<MultipleRequest> s4(ClipsConfig clipsConfig) {
        return U1(new Request<>(Method.SET_CLIPS_CONFIG, new Wrapper(Module.CLIPS, Section.EMPTY, clipsConfig)));
    }

    public Request<MultipleRequest> t4(HubAlarmSoundConfig hubAlarmSoundConfig) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_HUB_ALARM_SOUND_CONFIG, Module.MSG_ALARM, Section.CONFIG, hubAlarmSoundConfig));
        return W1(arrayList);
    }

    public Request<MultipleRequest> u4(CommonStatus commonStatus) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_HUB_ALARM_STATUS, Module.MSG_ALARM, Section.CONFIG, commonStatus));
        return W1(arrayList);
    }

    public Request<MultipleRequest> v4(HubSirenPlayStatus hubSirenPlayStatus) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M(Method.SET_HUB_SIREN_PLAY, Module.MSG_ALARM, Section.EMPTY, hubSirenPlayStatus));
        return W1(arrayList);
    }

    public Request<MultipleRequest> w4(String str) {
        return W1(Collections.singletonList(M(Method.SET_INF_LAMP_INTENSITY, Module.IMAGE, Section.INF_LAMP, new InfLampIntensityConfig(str))));
    }

    public Request<MultipleRequest> x4(SirenStatusParams sirenStatusParams) {
        return U1(new Request<>(Method.SET_SIREN_STATUS, new Wrapper(Module.MSG_ALARM, Section.EMPTY, sirenStatusParams)));
    }
}

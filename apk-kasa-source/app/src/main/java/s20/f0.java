package s20;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.Method;
import com.tplink.libtapocameranetwork.model.Module;
import com.tplink.libtapocameranetwork.model.MultipleRequest;
import com.tplink.libtapocameranetwork.model.Request;
import com.tplink.libtapocameranetwork.model.Section;
import com.tplink.libtapocameranetwork.model.SystemInfo;
import com.tplink.libtapocameranetwork.model.Wrapper;
import com.tplink.libtapocameranetwork.model.Wrappers;
import com.tplink.libtapocameranetwork.model.camerahub.AddPairingDeviceInfo;
import com.tplink.libtapocameranetwork.model.camerahub.AddScanChildDeviceInfo;
import com.tplink.libtapocameranetwork.model.camerahub.ChildDeviceIdList;
import com.tplink.libtapocameranetwork.model.camerahub.ChildDeviceInfoParams;
import com.tplink.libtapocameranetwork.model.camerahub.ChildInheritInfoParams;
import com.tplink.libtapocameranetwork.model.camerahub.ControlChildRequestData;
import com.tplink.libtapocameranetwork.model.camerahub.PageParams;
import com.tplink.libtapocameranetwork.model.camerahub.SirenConfig;
import com.tplink.libtapocameranetwork.model.camerahub.SirenStatusParams;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import u20.h8;

/* JADX INFO: compiled from: CameraHubRequestGenerator.java */
/* JADX INFO: loaded from: classes6.dex */
public class f0 extends h8 {
    private <T> Request<MultipleRequest> X3(String str, @Nullable T t11) {
        return new Request<>(Method.MULTIPLE_REQUEST, new MultipleRequest((List<? extends Request<?>>) Collections.singletonList(new Request(str, t11)), (Boolean) null));
    }

    public Request<MultipleRequest> U3(@NonNull List<AddPairingDeviceInfo> list) {
        return V1(new Request<>(Method.ADD_PAIRING_DEVICE_LIST, N(new Wrapper(Module.CHILD_CONTROL, Section.PAIRING_DEVICE_LIST, list))));
    }

    public Request<MultipleRequest> V3(@NonNull List<AddScanChildDeviceInfo> list) {
        return V1(M(Method.ADD_SCAN_CHILD_DEVICE_LIST, Module.CHILD_CONTROL, Section.CHILD_DEVICE_LIST, list));
    }

    public Request<MultipleRequest> W3(String str, Request request) {
        return V1(new Request<>(Method.CONTROL_CHILD, N(new Wrapper(Module.CHILD_CONTROL, Section.EMPTY, new ControlChildRequestData(str, request)))));
    }

    public Request<MultipleRequest> Y3(CameraComponent cameraComponent) {
        ArrayList arrayList = new ArrayList();
        if (cameraComponent.hasComponent(ComponentType.SYSTEM)) {
            Module module = Module.DEVICE_INFO;
            Section section = Section.NAME;
            arrayList.add(new Request<>(Method.GET_DEVICE_INFO, N(new Wrapper(module, section, Collections.singletonList(Section.BASIC_INFO.getValue())))));
            arrayList.add(new Request<>(Method.GET_REBOOT, N(new Wrapper(Module.TIMING_REBOOT, section, Collections.singletonList(Section.REBOOT.getValue())))));
        }
        if (cameraComponent.hasComponent(ComponentType.LED)) {
            arrayList.add(M(Method.GET_LED_STATUS, Module.LED, Section.NAME, Collections.singletonList(Section.CONFIG.getValue())));
        }
        if (cameraComponent.hasComponent(ComponentType.DEVICE_LOAD)) {
            arrayList.add(M(Method.GET_DEVICE_LOAD_INFO, Module.DEVICE_LOAD, Section.EMPTY, Collections.emptyMap()));
        }
        if (cameraComponent.hasComponent(ComponentType.DATE_TIME)) {
            arrayList.add(new Request<>(Method.GET_TIMEZONE, N(new Wrapper(Module.SYSTEM, Section.NAME, Section.BASIC.getValue()))));
        }
        return W1(arrayList);
    }

    public Request<MultipleRequest> Z3(PageParams pageParams) {
        Wrapper wrapper = new Wrapper(Module.CHILD_CONTROL, Section.EMPTY, pageParams);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Request<>(Method.GET_CHILD_DEVICE_COMPONENT_LIST, N(wrapper)));
        return W1(arrayList);
    }

    public Request<MultipleRequest> a4(PageParams pageParams) {
        Wrapper wrapper = new Wrapper(Module.CHILD_CONTROL, Section.EMPTY, pageParams);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Request<>(Method.GET_CHILD_DEVICE_LIST, N(wrapper)));
        return W1(arrayList);
    }

    public Request<MultipleRequest> b4(String str) {
        return W3(str, X3("get_inherit_info", null));
    }

    public Request<MultipleRequest> c4() {
        return V1(M(Method.GET_DEVICE_LOAD_INFO, Module.DEVICE_LOAD, Section.EMPTY, Collections.emptyMap()));
    }

    public Request<MultipleRequest> d4(@NonNull List<String> list) {
        return V1(new Request<>(Method.GET_PAIRING_DEVICE_LIST, N(new Wrapper(Module.CHILD_CONTROL, Section.CATEGORY, list))));
    }

    public Request<MultipleRequest> e4(@Nullable List<String> list) {
        return V1((list == null || list.isEmpty()) ? M(Method.GET_SCAN_CHILD_DEVICE_LIST, Module.CHILD_CONTROL, Section.EMPTY, Collections.emptyMap()) : M(Method.GET_SCAN_CHILD_DEVICE_LIST, Module.CHILD_CONTROL, Section.CATEGORY, list));
    }

    public Request<MultipleRequest> f4() {
        return V1(M(Method.GET_SIREN_CONFIG, Module.SIREN, Section.EMPTY, Collections.emptyMap()));
    }

    public Request<MultipleRequest> g4() {
        ArrayList arrayList = new ArrayList();
        Method method = Method.GET_SIREN_CONFIG;
        Module module = Module.SIREN;
        Section section = Section.EMPTY;
        Request<Wrappers> requestM = M(method, module, section, Collections.emptyMap());
        Request<Wrappers> requestM2 = M(Method.GET_SIREN_TYPE_LIST, module, section, Collections.emptyMap());
        arrayList.add(requestM);
        arrayList.add(requestM2);
        return W1(arrayList);
    }

    public Request<MultipleRequest> h4() {
        return V1(M(Method.GET_SIREN_STATUS, Module.SIREN, Section.EMPTY, Collections.emptyMap()));
    }

    public Request<MultipleRequest> i4() {
        return V1(M(Method.GET_SIREN_TYPE_LIST, Module.SIREN, Section.EMPTY, Collections.emptyMap()));
    }

    public Request<MultipleRequest> j4() {
        return V1(new Request<>(Method.GET_SUPPORT_CHILD_DEVICE_CATEGORY, N(new Wrapper(Module.CHILD_CONTROL, Section.EMPTY, Collections.emptyMap()))));
    }

    public Request<MultipleRequest> k4(ChildDeviceIdList childDeviceIdList) {
        return V1(new Request<>(Method.REMOVE_CHILD_DEVICE_LIST, N(new Wrapper(Module.CHILD_CONTROL, Section.EMPTY, childDeviceIdList))));
    }

    public Request<MultipleRequest> l4(String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str2)) {
            SystemInfo systemInfo = new SystemInfo();
            systemInfo.setAlias(str2);
            arrayList.add(new Request<>(Method.SET_DEVICE_ALIAS, N(new Wrapper(Module.SYSTEM, Section.SYS, systemInfo))));
        }
        if (!TextUtils.isEmpty(str3)) {
            SystemInfo systemInfo2 = new SystemInfo();
            systemInfo2.setAvatar(str3);
            arrayList.add(new Request<>(Method.SET_DEVICE_AVATAR, N(new Wrapper(Module.SYSTEM, Section.SYS, systemInfo2))));
        }
        return W3(str, W1(arrayList));
    }

    public Request<MultipleRequest> m4(String str, String str2, String str3) {
        return W3(str, X3("set_device_info", new ChildDeviceInfoParams(str2, str3)));
    }

    public Request<MultipleRequest> n4(String str, boolean z11) {
        return W3(str, X3("set_inherit_info", new ChildInheritInfoParams(z11)));
    }

    public Request<MultipleRequest> o4(SirenConfig sirenConfig) {
        return V1(M(Method.SET_SIREN_CONFIG, Module.SIREN, Section.EMPTY, sirenConfig));
    }

    public Request<MultipleRequest> p4(SirenStatusParams sirenStatusParams) {
        return V1(M(Method.SET_SIREN_STATUS, Module.SIREN, Section.EMPTY, sirenStatusParams));
    }

    public Request<MultipleRequest> q4(@NonNull List<String> list) {
        return V1(new Request<>(Method.START_SCAN_CHILD_DEVICE, N(new Wrapper(Module.CHILD_CONTROL, Section.CATEGORY, list))));
    }

    public Request<MultipleRequest> r4() {
        return V1(M(Method.STOP_SCAN_CHILD_DEVICE, Module.CHILD_CONTROL, Section.EMPTY, Collections.emptyMap()));
    }

    @Override // u20.h8
    public Request<MultipleRequest> u1(CameraComponent cameraComponent) {
        ArrayList arrayList = new ArrayList();
        if (cameraComponent.hasComponent(ComponentType.SD_CARD)) {
            arrayList.add(new Request<>(Method.GET_SD_CARD_STATUS, N(new Wrapper(Module.HARD_DISK_MANAGE, Section.TABLE, Collections.singletonList(Section.HARD_DISK_INFO.getValue())))));
        }
        if (cameraComponent.hasComponent(ComponentType.HUB_RECORD)) {
            arrayList.add(new Request<>(Method.GET_CIRCULAR_RECORDING_CONFIG, N(new Wrapper(Module.HARD_DISK_MANAGE, Section.NAME, Collections.singletonList(Section.HARD_DISK_LOOP.getValue())))));
        }
        return W1(arrayList);
    }
}

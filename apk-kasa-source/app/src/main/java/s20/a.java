package s20;

import androidx.annotation.NonNull;
import com.tplink.iot.cloud.bean.thing.common.ThingSupportCategory;
import com.tplink.iot.cloud.bean.thing.result.SubThingScanListResult;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.Request;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.camerahub.AddPairingDeviceInfo;
import com.tplink.libtapocameranetwork.model.camerahub.AddPairingDeviceListResult;
import com.tplink.libtapocameranetwork.model.camerahub.AddScanChildDeviceInfo;
import com.tplink.libtapocameranetwork.model.camerahub.CameraHubSettingComposite;
import com.tplink.libtapocameranetwork.model.camerahub.ChildDeviceComponentList;
import com.tplink.libtapocameranetwork.model.camerahub.ChildDeviceIdList;
import com.tplink.libtapocameranetwork.model.camerahub.ChildInheritInfoResult;
import com.tplink.libtapocameranetwork.model.camerahub.DeviceErrorList;
import com.tplink.libtapocameranetwork.model.camerahub.DeviceLoadInfo;
import com.tplink.libtapocameranetwork.model.camerahub.EmptyMap;
import com.tplink.libtapocameranetwork.model.camerahub.GenericChildDeviceList;
import com.tplink.libtapocameranetwork.model.camerahub.PageParams;
import com.tplink.libtapocameranetwork.model.camerahub.PairingDeviceList;
import com.tplink.libtapocameranetwork.model.camerahub.ScanChildDeviceList;
import com.tplink.libtapocameranetwork.model.camerahub.SetSirenStatusResult;
import com.tplink.libtapocameranetwork.model.camerahub.SirenConfig;
import com.tplink.libtapocameranetwork.model.camerahub.SirenConfigComposite;
import com.tplink.libtapocameranetwork.model.camerahub.SirenStatusParams;
import com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult;
import com.tplink.libtapocameranetwork.model.camerahub.SirenTypeList;
import java.util.List;

/* JADX INFO: compiled from: CameraHubProtocol.java */
/* JADX INFO: loaded from: classes6.dex */
public interface a {
    ze0.q<Response<SirenStatusResult>> a();

    ze0.q<Response<EmptyMap>> b(@NonNull List<AddScanChildDeviceInfo> list);

    ze0.q<Response<DeviceErrorList>> c(ChildDeviceIdList childDeviceIdList);

    ze0.q<Response<EmptyMap>> d(String str, String str2, String str3);

    ze0.q<Response<DeviceLoadInfo>> e();

    ze0.q<Response<EmptyMap>> f(SirenConfig sirenConfig);

    ze0.q<Response<ChildDeviceComponentList>> g(PageParams pageParams);

    ze0.q<Response<SetSirenStatusResult>> h(SirenStatusParams sirenStatusParams);

    ze0.q<Response<GenericChildDeviceList>> i(PageParams pageParams);

    ze0.q<Response<SirenTypeList>> j();

    ze0.q<Response<Boolean>> k(String str, String str2, String str3);

    ze0.q<Response> l(List<String> list);

    ze0.q<Response<CameraHubSettingComposite>> m(@NonNull CameraComponent cameraComponent);

    ze0.q<Response<PairingDeviceList>> n(@NonNull List<String> list);

    ze0.q<Response<ThingSupportCategory>> o();

    ze0.q<Response<SirenConfig>> p();

    ze0.q<Response<ChildInheritInfoResult>> q(String str);

    ze0.q<Response<ScanChildDeviceList>> r();

    ze0.q<Response<Boolean>> s(String str, boolean z11);

    ze0.q<Response<AddPairingDeviceListResult>> t(@NonNull List<AddPairingDeviceInfo> list);

    <T> ze0.q<Response<T>> u(String str, Request request, Class<T> cls);

    ze0.q<Response<CameraHubSettingComposite>> v(@NonNull CameraComponent cameraComponent);

    ze0.q<Response<EmptyMap>> w();

    ze0.q<Response<SubThingScanListResult>> x(@NonNull List<String> list);

    ze0.q<Response<SirenConfigComposite>> y();

    ze0.q<Response<EmptyMap>> z(@NonNull List<String> list);
}

package m7;

import cl0.o;
import cl0.s;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.device.params.DeviceConfigInfoParams;
import com.tplink.cloud.bean.device.params.DeviceFeatureParams;
import com.tplink.cloud.bean.device.params.DeviceInfoParams;
import com.tplink.cloud.bean.device.params.DeviceListPageParams;
import com.tplink.cloud.bean.device.params.DeviceProvisioneeNotifyParams;
import com.tplink.cloud.bean.device.params.DeviceUnbindParams;
import com.tplink.cloud.bean.device.params.DeviceUserNumberLimitParams;
import com.tplink.cloud.bean.device.result.DeviceConfigInfoListResult;
import com.tplink.cloud.bean.device.result.DeviceInfoResult;
import com.tplink.cloud.bean.device.result.DeviceListPageResult;
import com.tplink.cloud.bean.device.result.DeviceProvisioneeListResult;
import com.tplink.cloud.bean.device.result.DeviceUnbindFeatureResult;
import com.tplink.cloud.bean.device.result.DeviceUserNumberLimitListResult;
import ze0.q;

/* JADX INFO: compiled from: DeviceV2Api.java */
/* JADX INFO: loaded from: classes3.dex */
public interface c {
    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/common/unbindDeviceListWithFeatureInfo")
    q<CloudResult<DeviceUnbindFeatureResult>> a(@s(encoded = true, value = "url") String str, @cl0.a DeviceFeatureParams deviceFeatureParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/common/batchGetDeviceUserNumberLimit")
    q<CloudResult<DeviceUserNumberLimitListResult>> b(@s(encoded = true, value = "url") String str, @cl0.a DeviceUserNumberLimitParams deviceUserNumberLimitParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/common/notifyDeviceForTSS")
    @Deprecated
    q<CloudResult<Void>> c(@s(encoded = true, value = "url") String str, @cl0.a DeviceProvisioneeNotifyParams deviceProvisioneeNotifyParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/common/getProvisioneesForTSS")
    @Deprecated
    q<CloudResult<DeviceProvisioneeListResult>> d(@s(encoded = true, value = "url") String str);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/common/getDeviceConfigInfo")
    q<CloudResult<DeviceConfigInfoListResult>> e(@s(encoded = true, value = "url") String str, @cl0.a DeviceConfigInfoParams deviceConfigInfoParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/common/getDeviceListByPage")
    q<CloudResult<DeviceListPageResult>> f(@s(encoded = true, value = "url") String str, @cl0.a DeviceListPageParams deviceListPageParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/common/unbindDevice")
    q<CloudResult<Void>> g(@s(encoded = true, value = "url") String str, @cl0.a DeviceUnbindParams deviceUnbindParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/common/getDeviceInfo")
    q<CloudResult<DeviceInfoResult>> h(@s(encoded = true, value = "url") String str, @cl0.a DeviceInfoParams deviceInfoParams);
}

package m7;

import cl0.l;
import cl0.o;
import cl0.s;
import cl0.t;
import cl0.y;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.device.params.DeviceConfigInfoUploadParams;
import com.tplink.cloud.bean.webservice.params.AppServiceUrlParams;
import com.tplink.cloud.bean.webservice.params.DataCollectRequestParams;
import com.tplink.cloud.bean.webservice.params.MultiVersionConfigParams;
import com.tplink.cloud.bean.webservice.params.ServiceStatusInfoParams;
import com.tplink.cloud.bean.webservice.params.WebServiceInfoParams;
import com.tplink.cloud.bean.webservice.result.AccountAvatarResult;
import com.tplink.cloud.bean.webservice.result.AppServiceUrlListResult;
import com.tplink.cloud.bean.webservice.result.AppServiceUrlResult;
import com.tplink.cloud.bean.webservice.result.DeviceAvatarResult;
import com.tplink.cloud.bean.webservice.result.MultiVersionConfigResult;
import com.tplink.cloud.bean.webservice.result.WebServiceInfoResult;
import com.tplink.libtpmediastatistics.SSLClient;
import okhttp3.MultipartBody;
import ze0.q;

/* JADX INFO: compiled from: WebServiceV2Api.java */
/* JADX INFO: loaded from: classes3.dex */
public interface k {
    @o
    @l
    q<CloudResult<AccountAvatarResult>> a(@y String str, @cl0.q MultipartBody.Part part);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/common/uploadServiceStatusInfo")
    q<CloudResult<Void>> b(@s(encoded = true, value = "url") String str, @cl0.a ServiceStatusInfoParams serviceStatusInfoParams);

    @cl0.k({"signature-required:true", "token-required:false"})
    @o("{url}/api/v2/common/getAppServiceUrlById")
    q<CloudResult<AppServiceUrlListResult>> c(@s(encoded = true, value = "url") String str, @cl0.a AppServiceUrlParams appServiceUrlParams);

    @o
    q<CloudResult<Void>> d(@y String str, @cl0.a DeviceConfigInfoUploadParams deviceConfigInfoUploadParams);

    @cl0.k({"signature-required:true", "token-required:false"})
    @o("{url}/api/v2/common/getMultiVersionConfig")
    q<CloudResult<MultiVersionConfigResult>> e(@s(encoded = true, value = "url") String str, @cl0.a MultiVersionConfigParams multiVersionConfigParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/common/getWebServiceInfo")
    q<CloudResult<WebServiceInfoResult>> f(@s(encoded = true, value = "url") String str, @cl0.a WebServiceInfoParams webServiceInfoParams);

    @cl0.k({"Content-Encoding:gzip"})
    @o("{url}/api/v2/data/app/uploadBasicData")
    q<CloudResult> g(@s(encoded = true, value = "url") String str, @cl0.i(SSLClient.X_AUTHORIZATION) String str2, @cl0.a DataCollectRequestParams dataCollectRequestParams);

    @cl0.k({"signature-required:true"})
    @o("{url}/api/v2/common/getAppServiceUrl")
    q<CloudResult<AppServiceUrlResult>> h(@s(encoded = true, value = "url") String str, @cl0.a AppServiceUrlParams appServiceUrlParams);

    @o
    @l
    q<CloudResult<DeviceAvatarResult>> i(@y String str, @t("deviceId") String str2, @cl0.q MultipartBody.Part part);
}

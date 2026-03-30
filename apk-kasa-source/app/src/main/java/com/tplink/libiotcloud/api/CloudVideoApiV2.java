package com.tplink.libiotcloud.api;

import cl0.a;
import cl0.f;
import cl0.h;
import cl0.k;
import cl0.o;
import cl0.p;
import cl0.s;
import cl0.t;
import com.tplink.iot.cloud.bean.cloudvideo.common.HasVideoTime;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.cloud.bean.cloudvideo.params.CloudVideoShareParam;
import com.tplink.iot.cloud.bean.cloudvideo.params.DeviceVideoParams;
import com.tplink.iot.cloud.bean.cloudvideo.params.ModifySharePasswordParam;
import com.tplink.iot.cloud.bean.cloudvideo.params.UnbindDeviceParams;
import com.tplink.iot.cloud.bean.cloudvideo.result.CloudVideoPageListResult;
import com.tplink.iot.cloud.bean.cloudvideo.result.CloudVideoShareResult;
import com.tplink.iot.cloud.bean.cloudvideo.result.DeviceOrderListResult;
import com.tplink.iot.cloud.bean.cloudvideo.result.DeviceVideoDateResult;
import com.tplink.iot.cloud.bean.cloudvideo.result.DowngradeInfoResult;
import com.tplink.iot.cloud.bean.cloudvideo.result.ModelListResult;
import com.tplink.iot.cloud.bean.cloudvideo.result.ModifyShareCodeResult;
import com.tplink.iot.cloud.bean.cloudvideo.result.OrderPageListResult;
import com.tplink.iot.cloud.bean.cloudvideo.result.TapoCareUrlResult;
import com.tplink.iot.cloud.bean.cloudvideo.result.TrialResult;
import com.tplink.libiotcloud.bean.cloudvideo.CloudVideoDevicesResultV2;
import com.tplink.libiotcloud.bean.cloudvideo.CloudVideoV2;
import com.tplink.libiotcloud.bean.cloudvideo.CountryCodeListResultV2;
import com.tplink.libiotcloud.bean.cloudvideo.DeviceCloudProductV2;
import com.tplink.libiotcloud.bean.cloudvideo.DeviceIdListResultV2;
import com.tplink.libiotcloud.bean.cloudvideo.TrialParamsV2;
import ze0.q;

/* JADX INFO: loaded from: classes6.dex */
public interface CloudVideoApiV2 {
    @h(hasBody = true, method = "DELETE", path = "{url}/v2/device/trial")
    q<TrialResult> cancelTrial(@s(encoded = true, value = "url") String str, @a TrialParamsV2 trialParamsV2);

    @p("{url}/v1/video-sharing/password")
    q<ModifyShareCodeResult> changeCloudVideoSharePassword(@s(encoded = true, value = "url") String str, @a ModifySharePasswordParam modifySharePasswordParam);

    @o("{url}/v1/video-sharing")
    q<CloudVideoShareResult> createCloudVideoShareUrl(@s(encoded = true, value = "url") String str, @a CloudVideoShareParam cloudVideoShareParam);

    @h(hasBody = true, method = "DELETE", path = "{url}/v1/videos")
    ze0.a deleteCloudVideos(@s(encoded = true, value = "url") String str, @a DeviceVideoParams deviceVideoParams);

    @h(hasBody = true, method = "DELETE", path = "{url}/v1/device/packages")
    ze0.a deleteDeviceProductList(@s(encoded = true, value = "url") String str, @a UnbindDeviceParams unbindDeviceParams);

    @o("{url}/v2/device/trial")
    q<TrialResult> enableTrial(@s(encoded = true, value = "url") String str, @a TrialParamsV2 trialParamsV2);

    @f("{url}/v2/device/packages/byAccount")
    q<DeviceOrderListResult<DeviceCloudProductV2>> getAllHasCloudProductDevices(@s(encoded = true, value = "url") String str, @t("accountId") String str2, @t("page") int i11, @t("pageSize") int i12, @t("deviceTypeFilters") String str3);

    @f("{url}/v2/service/country")
    q<CountryCodeListResultV2> getCareServiceCountryList(@s(encoded = true, value = "url") String str);

    @f("{url}/v1/service/model")
    q<ModelListResult> getCareServiceModelList(@s(encoded = true, value = "url") String str);

    @f("{url}/v2/device/packages")
    q<DeviceCloudProductV2> getCloudProduct(@s(encoded = true, value = "url") String str, @t("deviceId") String str2, @t("deviceType") String str3);

    @f("{url}/v2/videos/id")
    @k({"x-cipher-suite:2"})
    q<CloudVideoV2> getCloudVideoByUUID(@s(encoded = true, value = "url") String str, @t("deviceId") String str2, @t("uuid") String str3);

    @f("{url}/v2/videos/devices")
    q<CloudVideoDevicesResultV2> getCloudVideoDevices(@s(encoded = true, value = "url") String str);

    @f("{url}/v2/videos/devices")
    q<CloudVideoDevicesResultV2> getCloudVideoDevices(@s(encoded = true, value = "url") String str, @t("deviceTypeFilters") String str2);

    @f("{url}/v2/videos/list")
    q<CloudVideoPageListResult<CloudVideoV2>> getCloudVideos(@s(encoded = true, value = "url") String str, @t("deviceId") String str2, @t("page") int i11, @t("pageSize") int i12, @t("order") String str3, @t("uuid") String str4, @t("startTime") String str5, @t("endTime") String str6, @t("eventTypeFilters") String str7);

    @f("{url}/v1/subscription/downgrade")
    q<DowngradeInfoResult> getDowngradeInfo(@s(encoded = true, value = "url") String str);

    @f("{url}/v1/videos/timestamps")
    q<DeviceVideoDateResult<HasVideoTime>> getHasVideoDateList(@s(encoded = true, value = "url") String str, @t("deviceId") String str2, @t("startDate") String str3, @t("endDate") String str4);

    @f("{url}/v1/orders/app")
    q<OrderPageListResult<OrderInfo>> getOrders(@s(encoded = true, value = "url") String str, @t("accountId") String str2, @t("page") int i11, @t("pageSize") int i12);

    @f("{url}/v2/videos/recent")
    @k({"x-cipher-suite:2"})
    q<CloudVideoPageListResult<CloudVideoV2>> getRecentCloudVideo(@s(encoded = true, value = "url") String str, @t("deviceId") String str2, @t("pageSize") int i11, @t("order") String str3);

    @o("{url}/v2/service/tapocare")
    q<DeviceIdListResultV2> getSupportedDeviceIdList(@s(encoded = true, value = "url") String str, @t("deviceTypeFilters") String str2);

    @f("{url}/v1/service/url/secondary")
    q<TapoCareUrlResult> getTapoCareUrlSecondary(@s(encoded = true, value = "url") String str, @t("clientType") String str2);
}

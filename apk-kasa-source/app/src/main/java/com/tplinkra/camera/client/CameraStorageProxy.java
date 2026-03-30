package com.tplinkra.camera.client;

import com.tplinkra.camera.AbstractCameraStorage;
import com.tplinkra.camera.impl.AccountSummaryRequest;
import com.tplinkra.camera.impl.AccountSummaryResponse;
import com.tplinkra.camera.impl.ActivateSubscriptionRequest;
import com.tplinkra.camera.impl.ActivateSubscriptionResponse;
import com.tplinkra.camera.impl.CreateActivityRequest;
import com.tplinkra.camera.impl.CreateActivityResponse;
import com.tplinkra.camera.impl.CreateCloudStorageEligibleDeviceRequest;
import com.tplinkra.camera.impl.CreateCloudStorageEligibleDeviceResponse;
import com.tplinkra.camera.impl.CreateFreeCloudStorageDeviceRequest;
import com.tplinkra.camera.impl.CreateFreeCloudStorageDeviceResponse;
import com.tplinkra.camera.impl.CreateQuotaRequest;
import com.tplinkra.camera.impl.CreateQuotaResponse;
import com.tplinkra.camera.impl.DeleteActivityRequest;
import com.tplinkra.camera.impl.DeleteActivityResponse;
import com.tplinkra.camera.impl.DeleteCloudStorageEligibleDeviceRequest;
import com.tplinkra.camera.impl.DeleteCloudStorageEligibleDeviceResponse;
import com.tplinkra.camera.impl.DeleteFreeCloudStorageDeviceRequest;
import com.tplinkra.camera.impl.DeleteFreeCloudStorageDeviceResponse;
import com.tplinkra.camera.impl.DeletePreviewRequest;
import com.tplinkra.camera.impl.DeletePreviewResponse;
import com.tplinkra.camera.impl.DeleteQuotaRequest;
import com.tplinkra.camera.impl.DeleteQuotaResponse;
import com.tplinkra.camera.impl.EvaluateQuotaRequest;
import com.tplinkra.camera.impl.EvaluateQuotaResponse;
import com.tplinkra.camera.impl.ExpireSubscriptionRequest;
import com.tplinkra.camera.impl.ExpireSubscriptionResponse;
import com.tplinkra.camera.impl.IsFreeCloudStorageSupportedRequest;
import com.tplinkra.camera.impl.IsFreeCloudStorageSupportedResponse;
import com.tplinkra.camera.impl.ListActivitiesRequest;
import com.tplinkra.camera.impl.ListActivitiesResponse;
import com.tplinkra.camera.impl.ListCloudStorageEligibleDevicesRequest;
import com.tplinkra.camera.impl.ListCloudStorageEligibleDevicesResponse;
import com.tplinkra.camera.impl.ListFreeCloudStorageDevicesRequest;
import com.tplinkra.camera.impl.ListFreeCloudStorageDevicesResponse;
import com.tplinkra.camera.impl.ListQuotasRequest;
import com.tplinkra.camera.impl.ListQuotasResponse;
import com.tplinkra.camera.impl.RetrieveActivityRequest;
import com.tplinkra.camera.impl.RetrieveActivityResponse;
import com.tplinkra.camera.impl.RetrieveCloudStorageEligibleDeviceRequest;
import com.tplinkra.camera.impl.RetrieveCloudStorageEligibleDeviceResponse;
import com.tplinkra.camera.impl.RetrieveFreeCloudStorageDeviceRequest;
import com.tplinkra.camera.impl.RetrieveFreeCloudStorageDeviceResponse;
import com.tplinkra.camera.impl.RetrievePreviewRequest;
import com.tplinkra.camera.impl.RetrievePreviewResponse;
import com.tplinkra.camera.impl.RetrieveQuotaRequest;
import com.tplinkra.camera.impl.RetrieveQuotaResponse;
import com.tplinkra.camera.impl.TagCloudStorageDeviceRequest;
import com.tplinkra.camera.impl.TagCloudStorageDeviceResponse;
import com.tplinkra.camera.impl.UntagCloudStorageDeviceRequest;
import com.tplinkra.camera.impl.UntagCloudStorageDeviceResponse;
import com.tplinkra.camera.impl.UpdateActivityRequest;
import com.tplinkra.camera.impl.UpdateActivityResponse;
import com.tplinkra.camera.impl.UpdateAnalyticsImageRequest;
import com.tplinkra.camera.impl.UpdateAnalyticsImageResponse;
import com.tplinkra.camera.impl.UpdateCloudStorageEligibleDeviceRequest;
import com.tplinkra.camera.impl.UpdateCloudStorageEligibleDeviceResponse;
import com.tplinkra.camera.impl.UpdateFreeCloudStorageDeviceRequest;
import com.tplinkra.camera.impl.UpdateFreeCloudStorageDeviceResponse;
import com.tplinkra.camera.impl.UpdatePreviewRequest;
import com.tplinkra.camera.impl.UpdatePreviewResponse;
import com.tplinkra.camera.impl.UpdateQuotaRequest;
import com.tplinkra.camera.impl.UpdateQuotaResponse;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;

/* JADX INFO: loaded from: classes5.dex */
public class CameraStorageProxy extends AbstractCameraStorage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CameraStorageClient f72171a;

    public static final class Builder {
        private Builder() {
        }
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<UpdateCloudStorageEligibleDeviceResponse> A(IOTRequest<UpdateCloudStorageEligibleDeviceRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<UpdateFreeCloudStorageDeviceResponse> B(IOTRequest<UpdateFreeCloudStorageDeviceRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<UpdatePreviewResponse> C(IOTRequest<UpdatePreviewRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<AccountSummaryResponse> accountSummary(IOTRequest<AccountSummaryRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<CreateQuotaResponse> createQuota(IOTRequest<CreateQuotaRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<ActivateSubscriptionResponse> d(IOTRequest<ActivateSubscriptionRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<DeleteQuotaResponse> deleteQuota(IOTRequest<DeleteQuotaRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<CreateActivityResponse> e(IOTRequest<CreateActivityRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<CreateCloudStorageEligibleDeviceResponse> f(IOTRequest<CreateCloudStorageEligibleDeviceRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<CreateFreeCloudStorageDeviceResponse> g(IOTRequest<CreateFreeCloudStorageDeviceRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<DeleteActivityResponse> h(IOTRequest<DeleteActivityRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<DeleteCloudStorageEligibleDeviceResponse> i(IOTRequest<DeleteCloudStorageEligibleDeviceRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<DeleteFreeCloudStorageDeviceResponse> j(IOTRequest<DeleteFreeCloudStorageDeviceRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<DeletePreviewResponse> k(IOTRequest<DeletePreviewRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<EvaluateQuotaResponse> l(IOTRequest<EvaluateQuotaRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<ExpireSubscriptionResponse> m(IOTRequest<ExpireSubscriptionRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<IsFreeCloudStorageSupportedResponse> n(IOTRequest<IsFreeCloudStorageSupportedRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<ListActivitiesResponse> o(IOTRequest<ListActivitiesRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<ListCloudStorageEligibleDevicesResponse> p(IOTRequest<ListCloudStorageEligibleDevicesRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<ListFreeCloudStorageDevicesResponse> q(IOTRequest<ListFreeCloudStorageDevicesRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<ListQuotasResponse> r(IOTRequest<ListQuotasRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<RetrieveQuotaResponse> retrieveQuota(IOTRequest<RetrieveQuotaRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<RetrieveActivityResponse> s(IOTRequest<RetrieveActivityRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<RetrieveCloudStorageEligibleDeviceResponse> t(IOTRequest<RetrieveCloudStorageEligibleDeviceRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<RetrieveFreeCloudStorageDeviceResponse> u(IOTRequest<RetrieveFreeCloudStorageDeviceRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<UpdateQuotaResponse> updateQuota(IOTRequest<UpdateQuotaRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<RetrievePreviewResponse> v(IOTRequest<RetrievePreviewRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<TagCloudStorageDeviceResponse> w(IOTRequest<TagCloudStorageDeviceRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<UntagCloudStorageDeviceResponse> x(IOTRequest<UntagCloudStorageDeviceRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<UpdateActivityResponse> y(IOTRequest<UpdateActivityRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraStorage
    public IOTResponse<UpdateAnalyticsImageResponse> z(IOTRequest<UpdateAnalyticsImageRequest> iOTRequest) {
        return this.f72171a.invoke(iOTRequest);
    }
}

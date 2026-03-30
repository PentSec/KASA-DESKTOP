package com.tplinkra.camera;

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
import com.tplinkra.iot.compliance.ComplianceService;
import com.tplinkra.network.response.ResponseHandler;
import com.tplinkra.smartactions.AbstractSmartActions;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractCameraStorage extends ComplianceService implements CameraStorage {
    public IOTResponse<UpdateCloudStorageEligibleDeviceResponse> A(IOTRequest<UpdateCloudStorageEligibleDeviceRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateFreeCloudStorageDeviceResponse> B(IOTRequest<UpdateFreeCloudStorageDeviceRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdatePreviewResponse> C(IOTRequest<UpdatePreviewRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<AccountSummaryResponse> accountSummary(IOTRequest<AccountSummaryRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreateQuotaResponse> createQuota(IOTRequest<CreateQuotaRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ActivateSubscriptionResponse> d(IOTRequest<ActivateSubscriptionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteQuotaResponse> deleteQuota(IOTRequest<DeleteQuotaRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreateActivityResponse> e(IOTRequest<CreateActivityRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreateCloudStorageEligibleDeviceResponse> f(IOTRequest<CreateCloudStorageEligibleDeviceRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreateFreeCloudStorageDeviceResponse> g(IOTRequest<CreateFreeCloudStorageDeviceRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public String getModule() {
        return "camera-storage";
    }

    public IOTResponse<DeleteActivityResponse> h(IOTRequest<DeleteActivityRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteCloudStorageEligibleDeviceResponse> i(IOTRequest<DeleteCloudStorageEligibleDeviceRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    public IOTResponse<DeleteFreeCloudStorageDeviceResponse> j(IOTRequest<DeleteFreeCloudStorageDeviceRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeletePreviewResponse> k(IOTRequest<DeletePreviewRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<EvaluateQuotaResponse> l(IOTRequest<EvaluateQuotaRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ExpireSubscriptionResponse> m(IOTRequest<ExpireSubscriptionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<IsFreeCloudStorageSupportedResponse> n(IOTRequest<IsFreeCloudStorageSupportedRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListActivitiesResponse> o(IOTRequest<ListActivitiesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListCloudStorageEligibleDevicesResponse> p(IOTRequest<ListCloudStorageEligibleDevicesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListFreeCloudStorageDevicesResponse> q(IOTRequest<ListFreeCloudStorageDevicesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListQuotasResponse> r(IOTRequest<ListQuotasRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveQuotaResponse> retrieveQuota(IOTRequest<RetrieveQuotaRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveActivityResponse> s(IOTRequest<RetrieveActivityRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveCloudStorageEligibleDeviceResponse> t(IOTRequest<RetrieveCloudStorageEligibleDeviceRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveFreeCloudStorageDeviceResponse> u(IOTRequest<RetrieveFreeCloudStorageDeviceRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateQuotaResponse> updateQuota(IOTRequest<UpdateQuotaRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrievePreviewResponse> v(IOTRequest<RetrievePreviewRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<TagCloudStorageDeviceResponse> w(IOTRequest<TagCloudStorageDeviceRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UntagCloudStorageDeviceResponse> x(IOTRequest<UntagCloudStorageDeviceRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateActivityResponse> y(IOTRequest<UpdateActivityRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateAnalyticsImageResponse> z(IOTRequest<UpdateAnalyticsImageRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        byte b11 = -1;
        switch (method.hashCode()) {
            case -1870955676:
                if (method.equals("retrieveFreeCloudStorageDevice")) {
                    b11 = 0;
                }
                break;
            case -1814135105:
                if (method.equals("updatePreview")) {
                    b11 = 1;
                }
                break;
            case -1708198878:
                if (method.equals("listCloudStorageEligibleDevices")) {
                    b11 = 2;
                }
                break;
            case -1265306660:
                if (method.equals("expireSubscription")) {
                    b11 = 3;
                }
                break;
            case -1222983700:
                if (method.equals("retrievePreview")) {
                    b11 = 4;
                }
                break;
            case -1139713863:
                if (method.equals("accountSummary")) {
                    b11 = 5;
                }
                break;
            case -1134716019:
                if (method.equals(AbstractSmartActions.deleteQuota)) {
                    b11 = 6;
                }
                break;
            case -785795336:
                if (method.equals("updateActivity")) {
                    b11 = 7;
                }
                break;
            case -779652785:
                if (method.equals("createCloudStorageEligibleDevice")) {
                    b11 = 8;
                }
                break;
            case -733397973:
                if (method.equals("createActivity")) {
                    b11 = 9;
                }
                break;
            case -586339537:
                if (method.equals(AbstractSmartActions.updateQuota)) {
                    b11 = 10;
                }
                break;
            case -524209427:
                if (method.equals("listFreeCloudStorageDevices")) {
                    b11 = 11;
                }
                break;
            case -522956899:
                if (method.equals("deletePreview")) {
                    b11 = 12;
                }
                break;
            case -506467620:
                if (method.equals(AbstractSmartActions.createQuota)) {
                    b11 = 13;
                }
                break;
            case -399992481:
                if (method.equals("evaluateQuota")) {
                    b11 = 14;
                }
                break;
            case -385430492:
                if (method.equals("createFreeCloudStorageDevice")) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case -377564514:
                if (method.equals("updateAnalyticsImage")) {
                    b11 = 16;
                }
                break;
            case -203568834:
                if (method.equals("deleteCloudStorageEligibleDevice")) {
                    b11 = 17;
                }
                break;
            case -89515221:
                if (method.equals("listActivities")) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case -27928387:
                if (method.equals("untagCloudStorageDevice")) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
            case 179219888:
                if (method.equals("activateSubscription")) {
                    b11 = BinaryMemcacheOpcodes.DELETEQ;
                }
                break;
            case 241988499:
                if (method.equals("deleteFreeCloudStorageDevice")) {
                    b11 = BinaryMemcacheOpcodes.INCREMENTQ;
                }
                break;
            case 308592441:
                if (method.equals("listQuotas")) {
                    b11 = BinaryMemcacheOpcodes.DECREMENTQ;
                }
                break;
            case 360029035:
                if (method.equals("retrieveActivity")) {
                    b11 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
            case 586023386:
                if (method.equals("deleteActivity")) {
                    b11 = BinaryMemcacheOpcodes.FLUSHQ;
                }
                break;
            case 980267740:
                if (method.equals("updateCloudStorageEligibleDevice")) {
                    b11 = BinaryMemcacheOpcodes.APPENDQ;
                }
                break;
            case 1075621810:
                if (method.equals("isFreeCloudStorageSupported")) {
                    b11 = BinaryMemcacheOpcodes.PREPENDQ;
                }
                break;
            case 1150451855:
                if (method.equals("retrieveCloudStorageEligibleDevice")) {
                    b11 = 27;
                }
                break;
            case 1211407798:
                if (method.equals("tagCloudStorageDevice")) {
                    b11 = BinaryMemcacheOpcodes.TOUCH;
                }
                break;
            case 1590809500:
                if (method.equals(AbstractSmartActions.retrieveQuota)) {
                    b11 = BinaryMemcacheOpcodes.GAT;
                }
                break;
            case 1664998449:
                if (method.equals("updateFreeCloudStorageDevice")) {
                    b11 = BinaryMemcacheOpcodes.GATQ;
                }
                break;
        }
        switch (b11) {
            case 0:
                return u(iOTRequest);
            case 1:
                return C(iOTRequest);
            case 2:
                return p(iOTRequest);
            case 3:
                return m(iOTRequest);
            case 4:
                return v(iOTRequest);
            case 5:
                return accountSummary(iOTRequest);
            case 6:
                return deleteQuota(iOTRequest);
            case 7:
                return y(iOTRequest);
            case 8:
                return f(iOTRequest);
            case 9:
                return e(iOTRequest);
            case 10:
                return updateQuota(iOTRequest);
            case 11:
                return q(iOTRequest);
            case 12:
                return k(iOTRequest);
            case 13:
                return createQuota(iOTRequest);
            case 14:
                return l(iOTRequest);
            case 15:
                return g(iOTRequest);
            case 16:
                return z(iOTRequest);
            case 17:
                return i(iOTRequest);
            case 18:
                return o(iOTRequest);
            case 19:
                return x(iOTRequest);
            case 20:
                return d(iOTRequest);
            case 21:
                return j(iOTRequest);
            case 22:
                return r(iOTRequest);
            case 23:
                return s(iOTRequest);
            case 24:
                return h(iOTRequest);
            case 25:
                return A(iOTRequest);
            case 26:
                return n(iOTRequest);
            case 27:
                return t(iOTRequest);
            case 28:
                return w(iOTRequest);
            case 29:
                return retrieveQuota(iOTRequest);
            case 30:
                return B(iOTRequest);
            default:
                return super.invoke(iOTRequest);
        }
    }
}

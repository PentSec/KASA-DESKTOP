package com.tplinkra.legalese.client;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.legalese.AbstractLegalese;
import com.tplinkra.legalese.impl.CreateCountryLegalDocumentRequest;
import com.tplinkra.legalese.impl.CreateCountryLegalDocumentResponse;
import com.tplinkra.legalese.impl.CreateCountryRequest;
import com.tplinkra.legalese.impl.CreateCountryResponse;
import com.tplinkra.legalese.impl.CreateDeploymentRequest;
import com.tplinkra.legalese.impl.CreateDeploymentResponse;
import com.tplinkra.legalese.impl.CreateDocumentRequest;
import com.tplinkra.legalese.impl.CreateDocumentResponse;
import com.tplinkra.legalese.impl.CreateLanguageRequest;
import com.tplinkra.legalese.impl.CreateLanguageResponse;
import com.tplinkra.legalese.impl.CreateLatestLegalDocumentsRequest;
import com.tplinkra.legalese.impl.CreateLatestLegalDocumentsResponse;
import com.tplinkra.legalese.impl.CreateLegalDocumentRequest;
import com.tplinkra.legalese.impl.CreateLegalDocumentResponse;
import com.tplinkra.legalese.impl.CreateLegalDocumentTypeRequest;
import com.tplinkra.legalese.impl.CreateLegalDocumentTypeResponse;
import com.tplinkra.legalese.impl.CreateNewLegalDocumentRevisionRequest;
import com.tplinkra.legalese.impl.CreateNewLegalDocumentRevisionResponse;
import com.tplinkra.legalese.impl.CreateUserConsentRequest;
import com.tplinkra.legalese.impl.CreateUserConsentResponse;
import com.tplinkra.legalese.impl.DeleteCountryLegalDocumentRequest;
import com.tplinkra.legalese.impl.DeleteCountryLegalDocumentResponse;
import com.tplinkra.legalese.impl.DeleteCountryRequest;
import com.tplinkra.legalese.impl.DeleteCountryResponse;
import com.tplinkra.legalese.impl.DeleteDeploymentRequest;
import com.tplinkra.legalese.impl.DeleteDeploymentResponse;
import com.tplinkra.legalese.impl.DeleteDocumentRequest;
import com.tplinkra.legalese.impl.DeleteDocumentResponse;
import com.tplinkra.legalese.impl.DeleteLanguageRequest;
import com.tplinkra.legalese.impl.DeleteLanguageResponse;
import com.tplinkra.legalese.impl.DeleteLatestLegalDocumentsRequest;
import com.tplinkra.legalese.impl.DeleteLatestLegalDocumentsResponse;
import com.tplinkra.legalese.impl.DeleteLegalDocumentRequest;
import com.tplinkra.legalese.impl.DeleteLegalDocumentResponse;
import com.tplinkra.legalese.impl.DeleteLegalDocumentTypeRequest;
import com.tplinkra.legalese.impl.DeleteLegalDocumentTypeResponse;
import com.tplinkra.legalese.impl.DeleteUserConsentRequest;
import com.tplinkra.legalese.impl.DeleteUserConsentResponse;
import com.tplinkra.legalese.impl.DeployRequest;
import com.tplinkra.legalese.impl.DeployResponse;
import com.tplinkra.legalese.impl.DisableCountryRequest;
import com.tplinkra.legalese.impl.DisableCountryResponse;
import com.tplinkra.legalese.impl.EnableCountryRequest;
import com.tplinkra.legalese.impl.EnableCountryResponse;
import com.tplinkra.legalese.impl.ListCountriesRequest;
import com.tplinkra.legalese.impl.ListCountriesResponse;
import com.tplinkra.legalese.impl.ListCountryLegalDocumentsRequest;
import com.tplinkra.legalese.impl.ListCountryLegalDocumentsResponse;
import com.tplinkra.legalese.impl.ListDeploymentsRequest;
import com.tplinkra.legalese.impl.ListDeploymentsResponse;
import com.tplinkra.legalese.impl.ListDocumentsRequest;
import com.tplinkra.legalese.impl.ListDocumentsResponse;
import com.tplinkra.legalese.impl.ListLanguagesRequest;
import com.tplinkra.legalese.impl.ListLanguagesResponse;
import com.tplinkra.legalese.impl.ListLegalDocumentTypesRequest;
import com.tplinkra.legalese.impl.ListLegalDocumentTypesResponse;
import com.tplinkra.legalese.impl.ListLegalDocumentsRequest;
import com.tplinkra.legalese.impl.ListLegalDocumentsResponse;
import com.tplinkra.legalese.impl.ListUserConsentsRequest;
import com.tplinkra.legalese.impl.ListUserConsentsResponse;
import com.tplinkra.legalese.impl.LogUserConsentRequest;
import com.tplinkra.legalese.impl.LogUserConsentResponse;
import com.tplinkra.legalese.impl.PublishCountryLegalDocumentRequest;
import com.tplinkra.legalese.impl.PublishCountryLegalDocumentResponse;
import com.tplinkra.legalese.impl.PublishLegalDocumentRequest;
import com.tplinkra.legalese.impl.PublishLegalDocumentResponse;
import com.tplinkra.legalese.impl.RetrieveCountryLegalDocumentRequest;
import com.tplinkra.legalese.impl.RetrieveCountryLegalDocumentResponse;
import com.tplinkra.legalese.impl.RetrieveCountryRequest;
import com.tplinkra.legalese.impl.RetrieveCountryResponse;
import com.tplinkra.legalese.impl.RetrieveDeploymentRequest;
import com.tplinkra.legalese.impl.RetrieveDeploymentResponse;
import com.tplinkra.legalese.impl.RetrieveDocumentRequest;
import com.tplinkra.legalese.impl.RetrieveDocumentResponse;
import com.tplinkra.legalese.impl.RetrieveLanguageRequest;
import com.tplinkra.legalese.impl.RetrieveLanguageResponse;
import com.tplinkra.legalese.impl.RetrieveLatestLegalDocumentsRequest;
import com.tplinkra.legalese.impl.RetrieveLatestLegalDocumentsResponse;
import com.tplinkra.legalese.impl.RetrieveLegalDocumentRequest;
import com.tplinkra.legalese.impl.RetrieveLegalDocumentResponse;
import com.tplinkra.legalese.impl.RetrieveLegalDocumentTypeRequest;
import com.tplinkra.legalese.impl.RetrieveLegalDocumentTypeResponse;
import com.tplinkra.legalese.impl.RetrieveUserConsentRequest;
import com.tplinkra.legalese.impl.RetrieveUserConsentResponse;
import com.tplinkra.legalese.impl.SearchCountriesRequest;
import com.tplinkra.legalese.impl.SearchCountriesResponse;
import com.tplinkra.legalese.impl.UpdateCountryLegalDocumentRequest;
import com.tplinkra.legalese.impl.UpdateCountryLegalDocumentResponse;
import com.tplinkra.legalese.impl.UpdateCountryRequest;
import com.tplinkra.legalese.impl.UpdateCountryResponse;
import com.tplinkra.legalese.impl.UpdateDeploymentRequest;
import com.tplinkra.legalese.impl.UpdateDeploymentResponse;
import com.tplinkra.legalese.impl.UpdateDocumentRequest;
import com.tplinkra.legalese.impl.UpdateDocumentResponse;
import com.tplinkra.legalese.impl.UpdateLanguageRequest;
import com.tplinkra.legalese.impl.UpdateLanguageResponse;
import com.tplinkra.legalese.impl.UpdateLatestLegalDocumentsRequest;
import com.tplinkra.legalese.impl.UpdateLatestLegalDocumentsResponse;
import com.tplinkra.legalese.impl.UpdateLegalDocumentRequest;
import com.tplinkra.legalese.impl.UpdateLegalDocumentResponse;
import com.tplinkra.legalese.impl.UpdateLegalDocumentTypeRequest;
import com.tplinkra.legalese.impl.UpdateLegalDocumentTypeResponse;
import com.tplinkra.legalese.impl.UpdateUserConsentRequest;
import com.tplinkra.legalese.impl.UpdateUserConsentResponse;

/* JADX INFO: loaded from: classes7.dex */
public class LegaleseProxy extends AbstractLegalese {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LegaleseClient f73238a;

    public static final class Builder {
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<ListCountryLegalDocumentsResponse> A(IOTRequest<ListCountryLegalDocumentsRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<ListDeploymentsResponse> B(IOTRequest<ListDeploymentsRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<ListDocumentsResponse> C(IOTRequest<ListDocumentsRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<ListLanguagesResponse> D(IOTRequest<ListLanguagesRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<ListLegalDocumentTypesResponse> E(IOTRequest<ListLegalDocumentTypesRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<ListLegalDocumentsResponse> F(IOTRequest<ListLegalDocumentsRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<ListUserConsentsResponse> G(IOTRequest<ListUserConsentsRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<LogUserConsentResponse> H(IOTRequest<LogUserConsentRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<PublishCountryLegalDocumentResponse> I(IOTRequest<PublishCountryLegalDocumentRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<PublishLegalDocumentResponse> J(IOTRequest<PublishLegalDocumentRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<RetrieveCountryResponse> K(IOTRequest<RetrieveCountryRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<RetrieveCountryLegalDocumentResponse> L(IOTRequest<RetrieveCountryLegalDocumentRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<RetrieveDeploymentResponse> M(IOTRequest<RetrieveDeploymentRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<RetrieveDocumentResponse> N(IOTRequest<RetrieveDocumentRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<RetrieveLanguageResponse> O(IOTRequest<RetrieveLanguageRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<RetrieveLatestLegalDocumentsResponse> P(IOTRequest<RetrieveLatestLegalDocumentsRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<RetrieveLegalDocumentResponse> Q(IOTRequest<RetrieveLegalDocumentRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<RetrieveLegalDocumentTypeResponse> R(IOTRequest<RetrieveLegalDocumentTypeRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<RetrieveUserConsentResponse> S(IOTRequest<RetrieveUserConsentRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<SearchCountriesResponse> T(IOTRequest<SearchCountriesRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<UpdateCountryResponse> U(IOTRequest<UpdateCountryRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<UpdateCountryLegalDocumentResponse> V(IOTRequest<UpdateCountryLegalDocumentRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<UpdateDeploymentResponse> W(IOTRequest<UpdateDeploymentRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<UpdateDocumentResponse> X(IOTRequest<UpdateDocumentRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<UpdateLanguageResponse> Y(IOTRequest<UpdateLanguageRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<UpdateLatestLegalDocumentsResponse> Z(IOTRequest<UpdateLatestLegalDocumentsRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<UpdateLegalDocumentResponse> a0(IOTRequest<UpdateLegalDocumentRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<UpdateLegalDocumentTypeResponse> b0(IOTRequest<UpdateLegalDocumentTypeRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<UpdateUserConsentResponse> c0(IOTRequest<UpdateUserConsentRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<CreateCountryResponse> d(IOTRequest<CreateCountryRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<CreateCountryLegalDocumentResponse> e(IOTRequest<CreateCountryLegalDocumentRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<CreateDeploymentResponse> f(IOTRequest<CreateDeploymentRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<CreateDocumentResponse> g(IOTRequest<CreateDocumentRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<CreateLanguageResponse> h(IOTRequest<CreateLanguageRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<CreateLatestLegalDocumentsResponse> i(IOTRequest<CreateLatestLegalDocumentsRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<CreateLegalDocumentResponse> j(IOTRequest<CreateLegalDocumentRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<CreateLegalDocumentTypeResponse> k(IOTRequest<CreateLegalDocumentTypeRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<CreateNewLegalDocumentRevisionResponse> l(IOTRequest<CreateNewLegalDocumentRevisionRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<CreateUserConsentResponse> m(IOTRequest<CreateUserConsentRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<DeleteCountryResponse> n(IOTRequest<DeleteCountryRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<DeleteCountryLegalDocumentResponse> o(IOTRequest<DeleteCountryLegalDocumentRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<DeleteDeploymentResponse> p(IOTRequest<DeleteDeploymentRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<DeleteDocumentResponse> q(IOTRequest<DeleteDocumentRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<DeleteLanguageResponse> r(IOTRequest<DeleteLanguageRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<DeleteLatestLegalDocumentsResponse> s(IOTRequest<DeleteLatestLegalDocumentsRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<DeleteLegalDocumentResponse> t(IOTRequest<DeleteLegalDocumentRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<DeleteLegalDocumentTypeResponse> u(IOTRequest<DeleteLegalDocumentTypeRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<DeleteUserConsentResponse> v(IOTRequest<DeleteUserConsentRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<DeployResponse> w(IOTRequest<DeployRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<DisableCountryResponse> x(IOTRequest<DisableCountryRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<EnableCountryResponse> y(IOTRequest<EnableCountryRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.legalese.AbstractLegalese
    public IOTResponse<ListCountriesResponse> z(IOTRequest<ListCountriesRequest> iOTRequest) {
        return this.f73238a.invoke(iOTRequest);
    }
}

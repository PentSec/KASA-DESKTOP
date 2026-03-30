package com.tplinkra.legalese;

import com.tplinkra.iot.Base;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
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
import com.tplinkra.network.response.ResponseHandler;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractLegalese extends Base implements Legalese {
    public IOTResponse<ListCountryLegalDocumentsResponse> A(IOTRequest<ListCountryLegalDocumentsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListDeploymentsResponse> B(IOTRequest<ListDeploymentsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListDocumentsResponse> C(IOTRequest<ListDocumentsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListLanguagesResponse> D(IOTRequest<ListLanguagesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListLegalDocumentTypesResponse> E(IOTRequest<ListLegalDocumentTypesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListLegalDocumentsResponse> F(IOTRequest<ListLegalDocumentsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListUserConsentsResponse> G(IOTRequest<ListUserConsentsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<LogUserConsentResponse> H(IOTRequest<LogUserConsentRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<PublishCountryLegalDocumentResponse> I(IOTRequest<PublishCountryLegalDocumentRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<PublishLegalDocumentResponse> J(IOTRequest<PublishLegalDocumentRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveCountryResponse> K(IOTRequest<RetrieveCountryRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveCountryLegalDocumentResponse> L(IOTRequest<RetrieveCountryLegalDocumentRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveDeploymentResponse> M(IOTRequest<RetrieveDeploymentRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveDocumentResponse> N(IOTRequest<RetrieveDocumentRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveLanguageResponse> O(IOTRequest<RetrieveLanguageRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveLatestLegalDocumentsResponse> P(IOTRequest<RetrieveLatestLegalDocumentsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveLegalDocumentResponse> Q(IOTRequest<RetrieveLegalDocumentRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveLegalDocumentTypeResponse> R(IOTRequest<RetrieveLegalDocumentTypeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveUserConsentResponse> S(IOTRequest<RetrieveUserConsentRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SearchCountriesResponse> T(IOTRequest<SearchCountriesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateCountryResponse> U(IOTRequest<UpdateCountryRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateCountryLegalDocumentResponse> V(IOTRequest<UpdateCountryLegalDocumentRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateDeploymentResponse> W(IOTRequest<UpdateDeploymentRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateDocumentResponse> X(IOTRequest<UpdateDocumentRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateLanguageResponse> Y(IOTRequest<UpdateLanguageRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateLatestLegalDocumentsResponse> Z(IOTRequest<UpdateLatestLegalDocumentsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateLegalDocumentResponse> a0(IOTRequest<UpdateLegalDocumentRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateLegalDocumentTypeResponse> b0(IOTRequest<UpdateLegalDocumentTypeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateUserConsentResponse> c0(IOTRequest<UpdateUserConsentRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreateCountryResponse> d(IOTRequest<CreateCountryRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreateCountryLegalDocumentResponse> e(IOTRequest<CreateCountryLegalDocumentRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreateDeploymentResponse> f(IOTRequest<CreateDeploymentRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreateDocumentResponse> g(IOTRequest<CreateDocumentRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "legalese";
    }

    public IOTResponse<CreateLanguageResponse> h(IOTRequest<CreateLanguageRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreateLatestLegalDocumentsResponse> i(IOTRequest<CreateLatestLegalDocumentsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    public IOTResponse<CreateLegalDocumentResponse> j(IOTRequest<CreateLegalDocumentRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreateLegalDocumentTypeResponse> k(IOTRequest<CreateLegalDocumentTypeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreateNewLegalDocumentRevisionResponse> l(IOTRequest<CreateNewLegalDocumentRevisionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreateUserConsentResponse> m(IOTRequest<CreateUserConsentRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteCountryResponse> n(IOTRequest<DeleteCountryRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteCountryLegalDocumentResponse> o(IOTRequest<DeleteCountryLegalDocumentRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteDeploymentResponse> p(IOTRequest<DeleteDeploymentRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteDocumentResponse> q(IOTRequest<DeleteDocumentRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteLanguageResponse> r(IOTRequest<DeleteLanguageRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteLatestLegalDocumentsResponse> s(IOTRequest<DeleteLatestLegalDocumentsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteLegalDocumentResponse> t(IOTRequest<DeleteLegalDocumentRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteLegalDocumentTypeResponse> u(IOTRequest<DeleteLegalDocumentTypeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteUserConsentResponse> v(IOTRequest<DeleteUserConsentRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeployResponse> w(IOTRequest<DeployRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DisableCountryResponse> x(IOTRequest<DisableCountryRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<EnableCountryResponse> y(IOTRequest<EnableCountryRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListCountriesResponse> z(IOTRequest<ListCountriesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        byte b11 = -1;
        switch (method.hashCode()) {
            case -2093065881:
                if (method.equals("updateCountryLegalDocument")) {
                    b11 = 0;
                }
                break;
            case -2052052646:
                if (method.equals("retrieveCountryLegalDocument")) {
                    b11 = 1;
                }
                break;
            case -2013545439:
                if (method.equals("retrieveDeployment")) {
                    b11 = 2;
                }
                break;
            case -1861638448:
                if (method.equals("listDeployments")) {
                    b11 = 3;
                }
                break;
            case -1762117746:
                if (method.equals("disableCountry")) {
                    b11 = 4;
                }
                break;
            case -1636316173:
                if (method.equals("retrieveUserConsent")) {
                    b11 = 5;
                }
                break;
            case -1417250441:
                if (method.equals("retrieveDocument")) {
                    b11 = 6;
                }
                break;
            case -1335332633:
                if (method.equals("deploy")) {
                    b11 = 7;
                }
                break;
            case -1270009269:
                if (method.equals("createNewLegalDocumentRevision")) {
                    b11 = 8;
                }
                break;
            case -1235077262:
                if (method.equals("retrieveLegalDocumentType")) {
                    b11 = 9;
                }
                break;
            case -1191256090:
                if (method.equals("deleteDocument")) {
                    b11 = 10;
                }
                break;
            case -1097899703:
                if (method.equals("deleteCountryLegalDocument")) {
                    b11 = 11;
                }
                break;
            case -1090618630:
                if (method.equals("createCountry")) {
                    b11 = 12;
                }
                break;
            case -769046775:
                if (method.equals("deleteLegalDocument")) {
                    b11 = 13;
                }
                break;
            case -743418047:
                if (method.equals("updateLanguage")) {
                    b11 = 14;
                }
                break;
            case -691020684:
                if (method.equals("createLanguage")) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case -538119539:
                if (method.equals("updateCountry")) {
                    b11 = 16;
                }
                break;
            case -529912607:
                if (method.equals("createDeployment")) {
                    b11 = 17;
                }
                break;
            case -517466965:
                if (method.equals("updateLegalDocument")) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case -517262868:
                if (method.equals("searchCountries")) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
            case -490084026:
                if (method.equals("updateUserConsent")) {
                    b11 = BinaryMemcacheOpcodes.DELETEQ;
                }
                break;
            case -45116637:
                if (method.equals("listLegalDocumentTypes")) {
                    b11 = BinaryMemcacheOpcodes.INCREMENTQ;
                }
                break;
            case 53031866:
                if (method.equals("retrieveCountry")) {
                    b11 = BinaryMemcacheOpcodes.DECREMENTQ;
                }
                break;
            case 181834682:
                if (method.equals("listDocuments")) {
                    b11 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
            case 314011314:
                if (method.equals("createLegalDocumentType")) {
                    b11 = BinaryMemcacheOpcodes.FLUSHQ;
                }
                break;
            case 384414338:
                if (method.equals("createLatestLegalDocuments")) {
                    b11 = BinaryMemcacheOpcodes.APPENDQ;
                }
                break;
            case 402406324:
                if (method.equals("retrieveLanguage")) {
                    b11 = BinaryMemcacheOpcodes.PREPENDQ;
                }
                break;
            case 418661072:
                if (method.equals("deleteDeployment")) {
                    b11 = 27;
                }
                break;
            case 590928822:
                if (method.equals("listCountries")) {
                    b11 = BinaryMemcacheOpcodes.TOUCH;
                }
                break;
            case 628400675:
                if (method.equals("deleteLanguage")) {
                    b11 = BinaryMemcacheOpcodes.GAT;
                }
                break;
            case 655829102:
                if (method.equals("updateDeployment")) {
                    b11 = BinaryMemcacheOpcodes.GATQ;
                }
                break;
            case 747641636:
                if (method.equals("deleteUserConsent")) {
                    b11 = 31;
                }
                break;
            case 753058667:
                if (method.equals("deleteCountry")) {
                    b11 = 32;
                }
                break;
            case 753917613:
                if (method.equals("publishCountryLegalDocument")) {
                    b11 = BinaryMemcacheOpcodes.SASL_AUTH;
                }
                break;
            case 756619549:
                if (method.equals("listLanguages")) {
                    b11 = 34;
                }
                break;
            case 814729861:
                if (method.equals("updateLegalDocumentType")) {
                    b11 = BinaryMemcacheOpcodes.GATK;
                }
                break;
            case 869229007:
                if (method.equals("updateLatestLegalDocuments")) {
                    b11 = BinaryMemcacheOpcodes.GATKQ;
                }
                break;
            case 910242242:
                if (method.equals("retrieveLatestLegalDocuments")) {
                    b11 = 37;
                }
                break;
            case 1157289816:
                if (method.equals("createLegalDocument")) {
                    b11 = 38;
                }
                break;
            case 1219469378:
                if (method.equals("listUserConsents")) {
                    b11 = 39;
                }
                break;
            case 1406628659:
                if (method.equals("createUserConsent")) {
                    b11 = 40;
                }
                break;
            case 1435980325:
                if (method.equals("publishLegalDocument")) {
                    b11 = 41;
                }
                break;
            case 1459401707:
                if (method.equals("logUserConsent")) {
                    b11 = 42;
                }
                break;
            case 1717086746:
                if (method.equals("createCountryLegalDocument")) {
                    b11 = 43;
                }
                break;
            case 1731892484:
                if (method.equals("updateDocument")) {
                    b11 = HttpConstants.COMMA;
                }
                break;
            case 1760034840:
                if (method.equals("retrieveLegalDocument")) {
                    b11 = 45;
                }
                break;
            case 1784289847:
                if (method.equals("createDocument")) {
                    b11 = 46;
                }
                break;
            case 1864395185:
                if (method.equals("deleteLatestLegalDocuments")) {
                    b11 = 47;
                }
                break;
            case 2021662781:
                if (method.equals("listLegalDocuments")) {
                    b11 = 48;
                }
                break;
            case 2077302931:
                if (method.equals("enableCountry")) {
                    b11 = 49;
                }
                break;
            case 2090795831:
                if (method.equals("listCountryLegalDocuments")) {
                    b11 = 50;
                }
                break;
            case 2127863267:
                if (method.equals("deleteLegalDocumentType")) {
                    b11 = 51;
                }
                break;
        }
        switch (b11) {
            case 0:
                return V(iOTRequest);
            case 1:
                return L(iOTRequest);
            case 2:
                return M(iOTRequest);
            case 3:
                return B(iOTRequest);
            case 4:
                return x(iOTRequest);
            case 5:
                return S(iOTRequest);
            case 6:
                return N(iOTRequest);
            case 7:
                return w(iOTRequest);
            case 8:
                return l(iOTRequest);
            case 9:
                return R(iOTRequest);
            case 10:
                return q(iOTRequest);
            case 11:
                return o(iOTRequest);
            case 12:
                return d(iOTRequest);
            case 13:
                return t(iOTRequest);
            case 14:
                return Y(iOTRequest);
            case 15:
                return h(iOTRequest);
            case 16:
                return U(iOTRequest);
            case 17:
                return f(iOTRequest);
            case 18:
                return a0(iOTRequest);
            case 19:
                return T(iOTRequest);
            case 20:
                return c0(iOTRequest);
            case 21:
                return E(iOTRequest);
            case 22:
                return K(iOTRequest);
            case 23:
                return C(iOTRequest);
            case 24:
                return k(iOTRequest);
            case 25:
                return i(iOTRequest);
            case 26:
                return O(iOTRequest);
            case 27:
                return p(iOTRequest);
            case 28:
                return z(iOTRequest);
            case 29:
                return r(iOTRequest);
            case 30:
                return W(iOTRequest);
            case 31:
                return v(iOTRequest);
            case 32:
                return n(iOTRequest);
            case 33:
                return I(iOTRequest);
            case 34:
                return D(iOTRequest);
            case 35:
                return b0(iOTRequest);
            case 36:
                return Z(iOTRequest);
            case 37:
                return P(iOTRequest);
            case 38:
                return j(iOTRequest);
            case 39:
                return G(iOTRequest);
            case 40:
                return m(iOTRequest);
            case 41:
                return J(iOTRequest);
            case 42:
                return H(iOTRequest);
            case 43:
                return e(iOTRequest);
            case 44:
                return X(iOTRequest);
            case 45:
                return Q(iOTRequest);
            case 46:
                return g(iOTRequest);
            case 47:
                return s(iOTRequest);
            case 48:
                return F(iOTRequest);
            case 49:
                return y(iOTRequest);
            case 50:
                return A(iOTRequest);
            case 51:
                return u(iOTRequest);
            default:
                return null;
        }
    }
}

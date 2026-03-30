package com.tplinkra.iot.authentication;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.authentication.impl.AccessTokenRequest;
import com.tplinkra.iot.authentication.impl.AccessTokenResponse;
import com.tplinkra.iot.authentication.impl.AddRedirectUrlRequest;
import com.tplinkra.iot.authentication.impl.AddRedirectUrlResponse;
import com.tplinkra.iot.authentication.impl.AuthenticateRequest;
import com.tplinkra.iot.authentication.impl.AuthenticateResponse;
import com.tplinkra.iot.authentication.impl.AuthorizeRequest;
import com.tplinkra.iot.authentication.impl.AuthorizeResponse;
import com.tplinkra.iot.authentication.impl.CancelRequest;
import com.tplinkra.iot.authentication.impl.CancelResponse;
import com.tplinkra.iot.authentication.impl.ChangePasswordRequest;
import com.tplinkra.iot.authentication.impl.ChangePasswordResponse;
import com.tplinkra.iot.authentication.impl.CreateAccountSettingRequest;
import com.tplinkra.iot.authentication.impl.CreateAccountSettingResponse;
import com.tplinkra.iot.authentication.impl.CreateAuthorizationRequest;
import com.tplinkra.iot.authentication.impl.CreateAuthorizationResponse;
import com.tplinkra.iot.authentication.impl.CreateCountryRegionMappingRequest;
import com.tplinkra.iot.authentication.impl.CreateCountryRegionMappingResponse;
import com.tplinkra.iot.authentication.impl.CreateDeviceRefreshTokenRequest;
import com.tplinkra.iot.authentication.impl.CreateDeviceRefreshTokenResponse;
import com.tplinkra.iot.authentication.impl.CreateDirectedAccountRequest;
import com.tplinkra.iot.authentication.impl.CreateDirectedAccountResponse;
import com.tplinkra.iot.authentication.impl.CreateHelloIotCloudConfigRequest;
import com.tplinkra.iot.authentication.impl.CreateHelloIotCloudConfigResponse;
import com.tplinkra.iot.authentication.impl.CreateIntegrationRequest;
import com.tplinkra.iot.authentication.impl.CreateIntegrationResponse;
import com.tplinkra.iot.authentication.impl.CreateIntegrationStateRequest;
import com.tplinkra.iot.authentication.impl.CreateIntegrationStateResponse;
import com.tplinkra.iot.authentication.impl.CreateJwtRefreshTokenRequest;
import com.tplinkra.iot.authentication.impl.CreateJwtRefreshTokenResponse;
import com.tplinkra.iot.authentication.impl.CreateLinkedAccountRequest;
import com.tplinkra.iot.authentication.impl.CreateLinkedAccountResponse;
import com.tplinkra.iot.authentication.impl.CreateLinkedTerminalRequest;
import com.tplinkra.iot.authentication.impl.CreateLinkedTerminalResponse;
import com.tplinkra.iot.authentication.impl.CreateLinkingStateRequest;
import com.tplinkra.iot.authentication.impl.CreateLinkingStateResponse;
import com.tplinkra.iot.authentication.impl.CreateLocationRequest;
import com.tplinkra.iot.authentication.impl.CreateLocationResponse;
import com.tplinkra.iot.authentication.impl.CreateWhitelistRecordRequest;
import com.tplinkra.iot.authentication.impl.CreateWhitelistRecordResponse;
import com.tplinkra.iot.authentication.impl.DeleteAccountSettingRequest;
import com.tplinkra.iot.authentication.impl.DeleteAccountSettingResponse;
import com.tplinkra.iot.authentication.impl.DeleteCountryRegionMappingRequest;
import com.tplinkra.iot.authentication.impl.DeleteCountryRegionMappingResponse;
import com.tplinkra.iot.authentication.impl.DeleteDeviceRefreshTokenRequest;
import com.tplinkra.iot.authentication.impl.DeleteDeviceRefreshTokenResponse;
import com.tplinkra.iot.authentication.impl.DeleteHelloIotCloudConfigRequest;
import com.tplinkra.iot.authentication.impl.DeleteHelloIotCloudConfigResponse;
import com.tplinkra.iot.authentication.impl.DeleteIntegrationRequest;
import com.tplinkra.iot.authentication.impl.DeleteIntegrationResponse;
import com.tplinkra.iot.authentication.impl.DeleteIntegrationStateRequest;
import com.tplinkra.iot.authentication.impl.DeleteIntegrationStateResponse;
import com.tplinkra.iot.authentication.impl.DeleteJwtRefreshTokenRequest;
import com.tplinkra.iot.authentication.impl.DeleteJwtRefreshTokenResponse;
import com.tplinkra.iot.authentication.impl.DeleteLinkedAccountRequest;
import com.tplinkra.iot.authentication.impl.DeleteLinkedAccountResponse;
import com.tplinkra.iot.authentication.impl.DeleteLinkedTerminalRequest;
import com.tplinkra.iot.authentication.impl.DeleteLinkedTerminalResponse;
import com.tplinkra.iot.authentication.impl.DeleteLinkingStateRequest;
import com.tplinkra.iot.authentication.impl.DeleteLinkingStateResponse;
import com.tplinkra.iot.authentication.impl.DeleteLocationRequest;
import com.tplinkra.iot.authentication.impl.DeleteLocationResponse;
import com.tplinkra.iot.authentication.impl.DeleteTerminalRequest;
import com.tplinkra.iot.authentication.impl.DeleteTerminalResponse;
import com.tplinkra.iot.authentication.impl.DeleteWhitelistRecordRequest;
import com.tplinkra.iot.authentication.impl.DeleteWhitelistRecordResponse;
import com.tplinkra.iot.authentication.impl.ForgotPasswordRequest;
import com.tplinkra.iot.authentication.impl.ForgotPasswordResponse;
import com.tplinkra.iot.authentication.impl.GetAccessTokenRequest;
import com.tplinkra.iot.authentication.impl.GetAccessTokenResponse;
import com.tplinkra.iot.authentication.impl.GetAccountInfoRequest;
import com.tplinkra.iot.authentication.impl.GetAccountInfoResponse;
import com.tplinkra.iot.authentication.impl.GetAuthorizationRequest;
import com.tplinkra.iot.authentication.impl.GetAuthorizationResponse;
import com.tplinkra.iot.authentication.impl.GetBulkAccountInfoRequest;
import com.tplinkra.iot.authentication.impl.GetBulkAccountInfoResponse;
import com.tplinkra.iot.authentication.impl.GetClientRequest;
import com.tplinkra.iot.authentication.impl.GetClientResponse;
import com.tplinkra.iot.authentication.impl.GetUserInfoRequest;
import com.tplinkra.iot.authentication.impl.GetUserInfoResponse;
import com.tplinkra.iot.authentication.impl.GetUserRequest;
import com.tplinkra.iot.authentication.impl.GetUserResponse;
import com.tplinkra.iot.authentication.impl.HelloIotCloudRequest;
import com.tplinkra.iot.authentication.impl.HelloIotCloudResponse;
import com.tplinkra.iot.authentication.impl.IsLinkedRequest;
import com.tplinkra.iot.authentication.impl.IsLinkedResponse;
import com.tplinkra.iot.authentication.impl.LinkRequest;
import com.tplinkra.iot.authentication.impl.LinkResponse;
import com.tplinkra.iot.authentication.impl.ListAccessTokensRequest;
import com.tplinkra.iot.authentication.impl.ListAccessTokensResponse;
import com.tplinkra.iot.authentication.impl.ListAuthorizationsRequest;
import com.tplinkra.iot.authentication.impl.ListAuthorizationsResponse;
import com.tplinkra.iot.authentication.impl.ListClientsRequest;
import com.tplinkra.iot.authentication.impl.ListClientsResponse;
import com.tplinkra.iot.authentication.impl.ListCountryRegionMappingsRequest;
import com.tplinkra.iot.authentication.impl.ListCountryRegionMappingsResponse;
import com.tplinkra.iot.authentication.impl.ListDeviceRefreshTokensRequest;
import com.tplinkra.iot.authentication.impl.ListDeviceRefreshTokensResponse;
import com.tplinkra.iot.authentication.impl.ListHelloIotCloudConfigRequest;
import com.tplinkra.iot.authentication.impl.ListHelloIotCloudConfigResponse;
import com.tplinkra.iot.authentication.impl.ListIntegrationStatesRequest;
import com.tplinkra.iot.authentication.impl.ListIntegrationStatesResponse;
import com.tplinkra.iot.authentication.impl.ListIntegrationsRequest;
import com.tplinkra.iot.authentication.impl.ListIntegrationsResponse;
import com.tplinkra.iot.authentication.impl.ListJwtRefreshTokensRequest;
import com.tplinkra.iot.authentication.impl.ListJwtRefreshTokensResponse;
import com.tplinkra.iot.authentication.impl.ListLinkedAccountsRequest;
import com.tplinkra.iot.authentication.impl.ListLinkedAccountsResponse;
import com.tplinkra.iot.authentication.impl.ListLinkedTerminalsRequest;
import com.tplinkra.iot.authentication.impl.ListLinkedTerminalsResponse;
import com.tplinkra.iot.authentication.impl.ListLinkingStatesRequest;
import com.tplinkra.iot.authentication.impl.ListLinkingStatesResponse;
import com.tplinkra.iot.authentication.impl.ListLocationsRequest;
import com.tplinkra.iot.authentication.impl.ListLocationsResponse;
import com.tplinkra.iot.authentication.impl.ListTerminalsRequest;
import com.tplinkra.iot.authentication.impl.ListTerminalsResponse;
import com.tplinkra.iot.authentication.impl.ListUserTagRequest;
import com.tplinkra.iot.authentication.impl.ListUserTagResponse;
import com.tplinkra.iot.authentication.impl.ListUsersRequest;
import com.tplinkra.iot.authentication.impl.ListUsersResponse;
import com.tplinkra.iot.authentication.impl.ListWhitelistRecordsRequest;
import com.tplinkra.iot.authentication.impl.ListWhitelistRecordsResponse;
import com.tplinkra.iot.authentication.impl.LoginRequest;
import com.tplinkra.iot.authentication.impl.LoginResponse;
import com.tplinkra.iot.authentication.impl.LogoutRequest;
import com.tplinkra.iot.authentication.impl.LogoutResponse;
import com.tplinkra.iot.authentication.impl.MergeDirectedAccountRequest;
import com.tplinkra.iot.authentication.impl.MergeDirectedAccountResponse;
import com.tplinkra.iot.authentication.impl.PreAuthorizeRequest;
import com.tplinkra.iot.authentication.impl.PreAuthorizeResponse;
import com.tplinkra.iot.authentication.impl.RegisterRequest;
import com.tplinkra.iot.authentication.impl.RegisterResponse;
import com.tplinkra.iot.authentication.impl.RegisterUserRequest;
import com.tplinkra.iot.authentication.impl.RegisterUserResponse;
import com.tplinkra.iot.authentication.impl.RemoveAccessTokenRequest;
import com.tplinkra.iot.authentication.impl.RemoveAccessTokenResponse;
import com.tplinkra.iot.authentication.impl.RemoveAuthorizationRequest;
import com.tplinkra.iot.authentication.impl.RemoveAuthorizationResponse;
import com.tplinkra.iot.authentication.impl.RemoveClientRequest;
import com.tplinkra.iot.authentication.impl.RemoveClientResponse;
import com.tplinkra.iot.authentication.impl.RemoveRedirectUrlRequest;
import com.tplinkra.iot.authentication.impl.RemoveRedirectUrlResponse;
import com.tplinkra.iot.authentication.impl.RemoveUserRequest;
import com.tplinkra.iot.authentication.impl.RemoveUserResponse;
import com.tplinkra.iot.authentication.impl.ReplaceTerminalRequest;
import com.tplinkra.iot.authentication.impl.ReplaceTerminalResponse;
import com.tplinkra.iot.authentication.impl.ResendRegistrationEmailRequest;
import com.tplinkra.iot.authentication.impl.ResendRegistrationEmailResponse;
import com.tplinkra.iot.authentication.impl.RetrieveAccountSettingRequest;
import com.tplinkra.iot.authentication.impl.RetrieveAccountSettingResponse;
import com.tplinkra.iot.authentication.impl.RetrieveCloudServiceTokenRequest;
import com.tplinkra.iot.authentication.impl.RetrieveCloudServiceTokenResponse;
import com.tplinkra.iot.authentication.impl.RetrieveCountryRegionMappingRequest;
import com.tplinkra.iot.authentication.impl.RetrieveCountryRegionMappingResponse;
import com.tplinkra.iot.authentication.impl.RetrieveDeviceRefreshTokenRequest;
import com.tplinkra.iot.authentication.impl.RetrieveDeviceRefreshTokenResponse;
import com.tplinkra.iot.authentication.impl.RetrieveHelloIotCloudConfigRequest;
import com.tplinkra.iot.authentication.impl.RetrieveHelloIotCloudConfigResponse;
import com.tplinkra.iot.authentication.impl.RetrieveIntegrationRequest;
import com.tplinkra.iot.authentication.impl.RetrieveIntegrationResponse;
import com.tplinkra.iot.authentication.impl.RetrieveIntegrationStateRequest;
import com.tplinkra.iot.authentication.impl.RetrieveIntegrationStateResponse;
import com.tplinkra.iot.authentication.impl.RetrieveJwtRefreshTokenRequest;
import com.tplinkra.iot.authentication.impl.RetrieveJwtRefreshTokenResponse;
import com.tplinkra.iot.authentication.impl.RetrieveLinkedAccountRequest;
import com.tplinkra.iot.authentication.impl.RetrieveLinkedAccountResponse;
import com.tplinkra.iot.authentication.impl.RetrieveLinkedTerminalRequest;
import com.tplinkra.iot.authentication.impl.RetrieveLinkedTerminalResponse;
import com.tplinkra.iot.authentication.impl.RetrieveLinkingStateRequest;
import com.tplinkra.iot.authentication.impl.RetrieveLinkingStateResponse;
import com.tplinkra.iot.authentication.impl.RetrieveLocationRequest;
import com.tplinkra.iot.authentication.impl.RetrieveLocationResponse;
import com.tplinkra.iot.authentication.impl.RetrieveTerminalRequest;
import com.tplinkra.iot.authentication.impl.RetrieveTerminalResponse;
import com.tplinkra.iot.authentication.impl.RetrieveWhitelistRecordRequest;
import com.tplinkra.iot.authentication.impl.RetrieveWhitelistRecordResponse;
import com.tplinkra.iot.authentication.impl.UnlinkRequest;
import com.tplinkra.iot.authentication.impl.UnlinkResponse;
import com.tplinkra.iot.authentication.impl.UpdateAccessTokenRequest;
import com.tplinkra.iot.authentication.impl.UpdateAccessTokenResponse;
import com.tplinkra.iot.authentication.impl.UpdateAccountInfoRequest;
import com.tplinkra.iot.authentication.impl.UpdateAccountInfoResponse;
import com.tplinkra.iot.authentication.impl.UpdateAccountRequest;
import com.tplinkra.iot.authentication.impl.UpdateAccountResponse;
import com.tplinkra.iot.authentication.impl.UpdateAccountSettingRequest;
import com.tplinkra.iot.authentication.impl.UpdateAccountSettingResponse;
import com.tplinkra.iot.authentication.impl.UpdateAuthorizationRequest;
import com.tplinkra.iot.authentication.impl.UpdateAuthorizationResponse;
import com.tplinkra.iot.authentication.impl.UpdateClientRequest;
import com.tplinkra.iot.authentication.impl.UpdateClientResponse;
import com.tplinkra.iot.authentication.impl.UpdateCountryRegionMappingRequest;
import com.tplinkra.iot.authentication.impl.UpdateCountryRegionMappingResponse;
import com.tplinkra.iot.authentication.impl.UpdateDeviceRefreshTokenRequest;
import com.tplinkra.iot.authentication.impl.UpdateDeviceRefreshTokenResponse;
import com.tplinkra.iot.authentication.impl.UpdateHelloIotCloudConfigRequest;
import com.tplinkra.iot.authentication.impl.UpdateHelloIotCloudConfigResponse;
import com.tplinkra.iot.authentication.impl.UpdateIntegrationRequest;
import com.tplinkra.iot.authentication.impl.UpdateIntegrationResponse;
import com.tplinkra.iot.authentication.impl.UpdateIntegrationStateRequest;
import com.tplinkra.iot.authentication.impl.UpdateIntegrationStateResponse;
import com.tplinkra.iot.authentication.impl.UpdateJwtRefreshTokenRequest;
import com.tplinkra.iot.authentication.impl.UpdateJwtRefreshTokenResponse;
import com.tplinkra.iot.authentication.impl.UpdateLinkedAccountRequest;
import com.tplinkra.iot.authentication.impl.UpdateLinkedAccountResponse;
import com.tplinkra.iot.authentication.impl.UpdateLinkedTerminalRequest;
import com.tplinkra.iot.authentication.impl.UpdateLinkedTerminalResponse;
import com.tplinkra.iot.authentication.impl.UpdateLinkingStateRequest;
import com.tplinkra.iot.authentication.impl.UpdateLinkingStateResponse;
import com.tplinkra.iot.authentication.impl.UpdateLocationRequest;
import com.tplinkra.iot.authentication.impl.UpdateLocationResponse;
import com.tplinkra.iot.authentication.impl.UpdateTerminalRequest;
import com.tplinkra.iot.authentication.impl.UpdateTerminalResponse;
import com.tplinkra.iot.authentication.impl.UpdateUserRequest;
import com.tplinkra.iot.authentication.impl.UpdateUserResponse;
import com.tplinkra.iot.authentication.impl.UpdateWhitelistRecordRequest;
import com.tplinkra.iot.authentication.impl.UpdateWhitelistRecordResponse;
import com.tplinkra.iot.authentication.jwt.JwtAuthProvider;
import com.tplinkra.iot.authentication.jwt.JwtTokenCategory;
import com.tplinkra.iot.authentication.oauth2.OAuth2Provider;
import com.tplinkra.iot.common.utils.DebugRequest;
import com.tplinkra.iot.common.utils.DebugResponse;
import com.tplinkra.iot.compliance.ComplianceService;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.networks.ExternalNetwork;
import com.tplinkra.network.response.ResponseHandler;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractAuthentication extends ComplianceService implements Authentication {
    public static final String MODULE = "auth";
    public static final String accessToken = "accessToken";
    public static final String addRedirectUrl = "addRedirectUrl";
    public static final String authRequest = "authRequest";
    public static final String authenticate = "authenticate";
    public static final String authorize = "authorize";
    public static final String cancel = "cancel";
    public static final String changePassword = "changePassword";
    public static final String createAccountSetting = "createAccountSetting";
    public static final String createAuthorization = "createAuthorization";
    public static final String createCountryRegionMapping = "createCountryRegionMapping";
    public static final String createDeviceRefreshToken = "createDeviceRefreshToken";
    public static final String createDirectedAccount = "createDirectedAccount";
    public static final String createHelloIotCloudConfig = "createHelloIotCloudConfig";
    public static final String createIntegration = "createIntegration";
    public static final String createIntegrationState = "createIntegrationState";
    public static final String createJwtRefreshToken = "createJwtRefreshToken";
    public static final String createLinkedAccount = "createLinkedAccount";
    public static final String createLinkedTerminal = "createLinkedTerminal";
    public static final String createLinkingState = "createLinkingState";
    public static final String createLocation = "createLocation";
    public static final String createWhitelistRecord = "createWhitelistRecord";
    public static final String debug = "debug";
    public static final String deleteAccountSetting = "deleteAccountSetting";
    public static final String deleteCountryRegionMapping = "deleteCountryRegionMapping";
    public static final String deleteDeviceRefreshToken = "deleteDeviceRefreshToken";
    public static final String deleteHelloIotCloudConfig = "deleteHelloIotCloudConfig";
    public static final String deleteIntegration = "deleteIntegration";
    public static final String deleteIntegrationState = "deleteIntegrationState";
    public static final String deleteJwtRefreshToken = "deleteJwtRefreshToken";
    public static final String deleteLinkedAccount = "deleteLinkedAccount";
    public static final String deleteLinkedTerminal = "deleteLinkedTerminal";
    public static final String deleteLinkingState = "deleteLinkingState";
    public static final String deleteLocation = "deleteLocation";
    public static final String deleteTerminal = "deleteTerminal";
    public static final String deleteWhitelistRecord = "deleteWhitelistRecord";
    public static final String forgotPassword = "forgotPassword";
    public static final String getAccessToken = "getAccessToken";
    public static final String getAccountInfo = "getAccountInfo";
    public static final String getAuthorization = "getAuthorization";
    public static final String getBulkAccountInfo = "getBulkAccountInfo";
    public static final String getClient = "getClient";
    public static final String getUser = "getUser";
    public static final String getUserInfo = "getUserInfo";
    public static final String helloIotCloud = "helloIotCloud";
    public static final String isLinked = "isLinked";
    public static final String link = "link";
    public static final String listAccessTokens = "listAccessTokens";
    public static final String listAuthorizations = "listAuthorizations";
    public static final String listClients = "listClients";
    public static final String listCountryRegionMappings = "listCountryRegionMappings";
    public static final String listDeviceRefreshTokens = "listDeviceRefreshTokens";
    public static final String listHelloIotCloudConfig = "listHelloIotCloudConfig";
    public static final String listIntegrationStates = "listIntegrationStates";
    public static final String listIntegrations = "listIntegrations";
    public static final String listJwtRefreshTokens = "listJwtRefreshTokens";
    public static final String listLinkedAccounts = "listLinkedAccounts";
    public static final String listLinkedTerminals = "listLinkedTerminals";
    public static final String listLinkingStates = "listLinkingStates";
    public static final String listLocations = "listLocations";
    public static final String listTerminals = "listTerminals";
    public static final String listUserTags = "listUserTags";
    public static final String listUsers = "listUsers";
    public static final String listWhitelistRecords = "listWhitelistRecords";
    public static final String login = "login";
    public static final String logout = "logout";
    public static final String mergeDirectedAccount = "mergeDirectedAccount";
    public static final String preAuthorize = "preAuthorize";
    public static final String register = "register";
    public static final String registerUser = "registerUser";
    public static final String removeAccessToken = "removeAccessToken";
    public static final String removeAuthorization = "removeAuthorization";
    public static final String removeClient = "removeClient";
    public static final String removeRedirectUrl = "removeRedirectUrl";
    public static final String removeUser = "removeUser";
    public static final String replaceTerminal = "replaceTerminal";
    public static final String resendRegistrationEmail = "resendRegistrationEmail";
    public static final String retrieveAccountSetting = "retrieveAccountSetting";
    public static final String retrieveCloudServiceToken = "retrieveCloudServiceToken";
    public static final String retrieveCountryRegionMapping = "retrieveCountryRegionMapping";
    public static final String retrieveDeviceRefreshToken = "retrieveDeviceRefreshToken";
    public static final String retrieveHelloIotCloudConfig = "retrieveHelloIotCloudConfig";
    public static final String retrieveIntegration = "retrieveIntegration";
    public static final String retrieveIntegrationState = "retrieveIntegrationState";
    public static final String retrieveJwtRefreshToken = "retrieveJwtRefreshToken";
    public static final String retrieveLinkedAccount = "retrieveLinkedAccount";
    public static final String retrieveLinkedTerminal = "retrieveLinkedTerminal";
    public static final String retrieveLinkingState = "retrieveLinkingState";
    public static final String retrieveLocation = "retrieveLocation";
    public static final String retrieveTerminal = "retrieveTerminal";
    public static final String retrieveWhitelistRecord = "retrieveWhitelistRecord";
    public static final String unlink = "unlink";
    public static final String updateAccessToken = "updateAccessToken";
    public static final String updateAccount = "updateAccount";
    public static final String updateAccountInfo = "updateAccountInfo";
    public static final String updateAccountSetting = "updateAccountSetting";
    public static final String updateAuthorization = "updateAuthorization";
    public static final String updateClient = "updateClient";
    public static final String updateCountryRegionMapping = "updateCountryRegionMapping";
    public static final String updateDeviceRefreshToken = "updateDeviceRefreshToken";
    public static final String updateHelloIotCloudConfig = "updateHelloIotCloudConfig";
    public static final String updateIntegration = "updateIntegration";
    public static final String updateIntegrationState = "updateIntegrationState";
    public static final String updateJwtRefreshToken = "updateJwtRefreshToken";
    public static final String updateLinkedAccount = "updateLinkedAccount";
    public static final String updateLinkedTerminal = "updateLinkedTerminal";
    public static final String updateLinkingState = "updateLinkingState";
    public static final String updateLocation = "updateLocation";
    public static final String updateTerminal = "updateTerminal";
    public static final String updateUser = "updateUser";
    public static final String updateWhitelistRecord = "updateWhitelistRecord";

    public AbstractAuthentication(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new AuthenticationRequestFactory());
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<AccessTokenResponse> accessToken(IOTRequest<AccessTokenRequest> iOTRequest) {
        return notSupported(iOTRequest, "accessToken");
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<AddRedirectUrlResponse> addRedirectUrl(IOTRequest<AddRedirectUrlRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<AuthenticateResponse> authenticate(IOTRequest<AuthenticateRequest> iOTRequest) {
        return notSupported(iOTRequest, authenticate);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<AuthorizeResponse> authorize(IOTRequest<AuthorizeRequest> iOTRequest) {
        return notSupported(iOTRequest, authorize);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<CancelResponse> cancel(IOTRequest<CancelRequest> iOTRequest) {
        return notSupported(iOTRequest, cancel);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<ChangePasswordResponse> changePassword(IOTRequest<ChangePasswordRequest> iOTRequest) {
        return notSupported(iOTRequest, "changePassword");
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<CreateAccountSettingResponse> createAccountSetting(IOTRequest<CreateAccountSettingRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<CreateAuthorizationResponse> createAuthorization(IOTRequest<CreateAuthorizationRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<CreateCountryRegionMappingResponse> createCountryRegionMapping(IOTRequest<CreateCountryRegionMappingRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<CreateDeviceRefreshTokenResponse> createDeviceRefreshToken(IOTRequest<CreateDeviceRefreshTokenRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<CreateDirectedAccountResponse> createDirectedAccount(IOTRequest<CreateDirectedAccountRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<CreateHelloIotCloudConfigResponse> createHelloIotCloudConfig(IOTRequest<CreateHelloIotCloudConfigRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<CreateIntegrationResponse> createIntegration(IOTRequest<CreateIntegrationRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<CreateIntegrationStateResponse> createIntegrationState(IOTRequest<CreateIntegrationStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<CreateJwtRefreshTokenResponse> createJwtRefreshToken(IOTRequest<CreateJwtRefreshTokenRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<CreateLinkedAccountResponse> createLinkedAccount(IOTRequest<CreateLinkedAccountRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<CreateLinkedTerminalResponse> createLinkedTerminal(IOTRequest<CreateLinkedTerminalRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<CreateLinkingStateResponse> createLinkingState(IOTRequest<CreateLinkingStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<CreateLocationResponse> createLocation(IOTRequest<CreateLocationRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<CreateWhitelistRecordResponse> createWhitelistRecord(IOTRequest<CreateWhitelistRecordRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<DebugResponse> debug(IOTRequest<DebugRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<DeleteAccountSettingResponse> deleteAccountSetting(IOTRequest<DeleteAccountSettingRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<DeleteCountryRegionMappingResponse> deleteCountryRegionMapping(IOTRequest<DeleteCountryRegionMappingRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<DeleteDeviceRefreshTokenResponse> deleteDeviceRefreshToken(IOTRequest<DeleteDeviceRefreshTokenRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<DeleteHelloIotCloudConfigResponse> deleteHelloIotCloudConfig(IOTRequest<DeleteHelloIotCloudConfigRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<DeleteIntegrationResponse> deleteIntegration(IOTRequest<DeleteIntegrationRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<DeleteIntegrationStateResponse> deleteIntegrationState(IOTRequest<DeleteIntegrationStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<DeleteJwtRefreshTokenResponse> deleteJwtRefreshToken(IOTRequest<DeleteJwtRefreshTokenRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<DeleteLinkedAccountResponse> deleteLinkedAccount(IOTRequest<DeleteLinkedAccountRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<DeleteLinkedTerminalResponse> deleteLinkedTerminal(IOTRequest<DeleteLinkedTerminalRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<DeleteLinkingStateResponse> deleteLinkingState(IOTRequest<DeleteLinkingStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<DeleteLocationResponse> deleteLocation(IOTRequest<DeleteLocationRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<DeleteTerminalResponse> deleteTerminal(IOTRequest<DeleteTerminalRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<DeleteWhitelistRecordResponse> deleteWhitelistRecord(IOTRequest<DeleteWhitelistRecordRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<ForgotPasswordResponse> forgotPassword(IOTRequest<ForgotPasswordRequest> iOTRequest) {
        return notSupported(iOTRequest, forgotPassword);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<GetAccessTokenResponse> getAccessToken(IOTRequest<GetAccessTokenRequest> iOTRequest) {
        return notSupported(iOTRequest, getAccessToken);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<GetAccountInfoResponse> getAccountInfo(IOTRequest<GetAccountInfoRequest> iOTRequest) {
        return notSupported(iOTRequest, "getAccountInfo");
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<GetAuthorizationResponse> getAuthorization(IOTRequest<GetAuthorizationRequest> iOTRequest) {
        return notSupported(iOTRequest, getAuthorization);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<GetBulkAccountInfoResponse> getBulkAccountInfo(IOTRequest<GetBulkAccountInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<GetClientResponse> getClient(IOTRequest<GetClientRequest> iOTRequest) {
        return notSupported(iOTRequest, getClient);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public String getCloudServicesAccountToken(IOTRequest iOTRequest, Long l11) throws Exception {
        return null;
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public String getCountryCode(IOTRequest iOTRequest, Long l11) {
        return null;
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public JwtAuthProvider getJwtAuthProvider(JwtTokenCategory jwtTokenCategory) {
        return null;
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public String getModule() {
        return "auth";
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public OAuth2Provider getOAuth2Provider(ExternalNetwork externalNetwork) {
        return null;
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public String getRegion(String str) {
        return null;
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<GetUserResponse> getUser(IOTRequest<GetUserRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<GetUserInfoResponse> getUserInfo(IOTRequest<GetUserInfoRequest> iOTRequest) {
        return notSupported(iOTRequest, getUserInfo);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<HelloIotCloudResponse> helloIotCloud(IOTRequest<HelloIotCloudRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        byte b11 = -1;
        switch (method.hashCode()) {
            case -2142037294:
                if (method.equals("updateHelloIotCloudConfig")) {
                    b11 = 0;
                }
                break;
            case -2023654852:
                if (method.equals(updateJwtRefreshToken)) {
                    b11 = 1;
                }
                break;
            case -1958897568:
                if (method.equals(listLocations)) {
                    b11 = 2;
                }
                break;
            case -1866903816:
                if (method.equals(retrieveLinkedAccount)) {
                    b11 = 3;
                }
                break;
            case -1729966515:
                if (method.equals(deleteWhitelistRecord)) {
                    b11 = 4;
                }
                break;
            case -1719185744:
                if (method.equals(retrieveDeviceRefreshToken)) {
                    b11 = 5;
                }
                break;
            case -1707703026:
                if (method.equals(registerUser)) {
                    b11 = 6;
                }
                break;
            case -1703466862:
                if (method.equals(addRedirectUrl)) {
                    b11 = 7;
                }
                break;
            case -1682957889:
                if (method.equals(getAccessToken)) {
                    b11 = 8;
                }
                break;
            case -1655494623:
                if (method.equals(listDeviceRefreshTokens)) {
                    b11 = 9;
                }
                break;
            case -1651407140:
                if (method.equals(createWhitelistRecord)) {
                    b11 = 10;
                }
                break;
            case -1645282868:
                if (method.equals(listLinkingStates)) {
                    b11 = 11;
                }
                break;
            case -1523752034:
                if (method.equals(updateLocation)) {
                    b11 = 12;
                }
                break;
            case -1471354671:
                if (method.equals(createLocation)) {
                    b11 = 13;
                }
                break;
            case -1455402951:
                if (method.equals(createIntegrationState)) {
                    b11 = 14;
                }
                break;
            case -1438177744:
                if (method.equals(updateAuthorization)) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case -1405968908:
                if (method.equals(updateClient)) {
                    b11 = 16;
                }
                break;
            case -1367724422:
                if (method.equals(cancel)) {
                    b11 = 17;
                }
                break;
            case -1364390315:
                if (method.equals(removeAuthorization)) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case -1338854721:
                if (method.equals(retrieveAccountSetting)) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
            case -1319148177:
                if (method.equals(removeClient)) {
                    b11 = BinaryMemcacheOpcodes.DELETEQ;
                }
                break;
            case -1251401329:
                if (method.equals(deleteCountryRegionMapping)) {
                    b11 = BinaryMemcacheOpcodes.INCREMENTQ;
                }
                break;
            case -1233346550:
                if (method.equals(listUsers)) {
                    b11 = BinaryMemcacheOpcodes.DECREMENTQ;
                }
                break;
            case -1129603080:
                if (method.equals(retrieveIntegration)) {
                    b11 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
            case -1097329270:
                if (method.equals("logout")) {
                    b11 = BinaryMemcacheOpcodes.FLUSHQ;
                }
                break;
            case -1083545839:
                if (method.equals(retrieveLinkedTerminal)) {
                    b11 = BinaryMemcacheOpcodes.APPENDQ;
                }
                break;
            case -1042689291:
                if (method.equals("accessToken")) {
                    b11 = BinaryMemcacheOpcodes.PREPENDQ;
                }
                break;
            case -1032369435:
                if (method.equals(createLinkingState)) {
                    b11 = 27;
                }
                break;
            case -942080144:
                if (method.equals(createDeviceRefreshToken)) {
                    b11 = BinaryMemcacheOpcodes.TOUCH;
                }
                break;
            case -874378715:
                if (method.equals(retrieveLinkingState)) {
                    b11 = BinaryMemcacheOpcodes.GAT;
                }
                break;
            case -840447469:
                if (method.equals("unlink")) {
                    b11 = BinaryMemcacheOpcodes.GATQ;
                }
                break;
            case -750567592:
                if (method.equals(listAuthorizations)) {
                    b11 = 31;
                }
                break;
            case -690213213:
                if (method.equals("register")) {
                    b11 = 32;
                }
                break;
            case -671435440:
                if (method.equals(replaceTerminal)) {
                    b11 = BinaryMemcacheOpcodes.SASL_AUTH;
                }
                break;
            case -616693633:
                if (method.equals("retrieveHelloIotCloudConfig")) {
                    b11 = 34;
                }
                break;
            case -605045626:
                if (method.equals(preAuthorize)) {
                    b11 = BinaryMemcacheOpcodes.GATK;
                }
                break;
            case -547244449:
                if (method.equals(deleteDeviceRefreshToken)) {
                    b11 = BinaryMemcacheOpcodes.GATKQ;
                }
                break;
            case -517037859:
                if (method.equals("listHelloIotCloudConfig")) {
                    b11 = 37;
                }
                break;
            case -479937681:
                if (method.equals(updateWhitelistRecord)) {
                    b11 = 38;
                }
                break;
            case -428632093:
                if (method.equals(isLinked)) {
                    b11 = 39;
                }
                break;
            case -377927663:
                if (method.equals(retrieveLocation)) {
                    b11 = 40;
                }
                break;
            case -373534872:
                if (method.equals(resendRegistrationEmail)) {
                    b11 = 41;
                }
                break;
            case -311077275:
                if (method.equals(updateTerminal)) {
                    b11 = 42;
                }
                break;
            case -300028721:
                if (method.equals(removeRedirectUrl)) {
                    b11 = 43;
                }
                break;
            case -295891916:
                if (method.equals(updateUser)) {
                    b11 = HttpConstants.COMMA;
                }
                break;
            case -273888270:
                if (method.equals(updateAccountInfo)) {
                    b11 = 45;
                }
                break;
            case -252293923:
                if (method.equals(listIntegrations)) {
                    b11 = 46;
                }
                break;
            case -230052397:
                if (method.equals(getBulkAccountInfo)) {
                    b11 = 47;
                }
                break;
            case -159515936:
                if (method.equals(listLinkedTerminals)) {
                    b11 = 48;
                }
                break;
            case -151933312:
                if (method.equals(deleteLocation)) {
                    b11 = 49;
                }
                break;
            case -144356499:
                if (method.equals(mergeDirectedAccount)) {
                    b11 = 50;
                }
                break;
            case -101018135:
                if (method.equals(deleteLinkedAccount)) {
                    b11 = 51;
                }
                break;
            case -75082687:
                if (method.equals(getUser)) {
                    b11 = 52;
                }
                break;
            case 3321850:
                if (method.equals("link")) {
                    b11 = 53;
                }
                break;
            case 13869332:
                if (method.equals(deleteLinkingState)) {
                    b11 = 54;
                }
                break;
            case 16629067:
                if (method.equals(updateIntegration)) {
                    b11 = 55;
                }
                break;
            case 95458899:
                if (method.equals("debug")) {
                    b11 = 56;
                }
                break;
            case 103149417:
                if (method.equals("login")) {
                    b11 = 57;
                }
                break;
            case 109575052:
                if (method.equals(listJwtRefreshTokens)) {
                    b11 = HttpConstants.COLON;
                }
                break;
            case 150561675:
                if (method.equals(updateLinkedAccount)) {
                    b11 = HttpConstants.SEMICOLON;
                }
                break;
            case 225561413:
                if (method.equals("getAccountInfo")) {
                    b11 = 60;
                }
                break;
            case 236579037:
                if (method.equals(createAuthorization)) {
                    b11 = HttpConstants.EQUALS;
                }
                break;
            case 297047004:
                if (method.equals(listAccessTokens)) {
                    b11 = 62;
                }
                break;
            case 299079474:
                if (method.equals(updateLinkingState)) {
                    b11 = 63;
                }
                break;
            case 338302657:
                if (method.equals(getClient)) {
                    b11 = 64;
                }
                break;
            case 404223720:
                if (method.equals(deleteIntegrationState)) {
                    b11 = 65;
                }
                break;
            case 500411910:
                if (method.equals(updateIntegrationState)) {
                    b11 = 66;
                }
                break;
            case 517226089:
                if (method.equals(retrieveJwtRefreshToken)) {
                    b11 = 67;
                }
                break;
            case 629944030:
                if (method.equals(forgotPassword)) {
                    b11 = 68;
                }
                break;
            case 720167097:
                if (method.equals(listWhitelistRecords)) {
                    b11 = 69;
                }
                break;
            case 817319234:
                if (method.equals(listUserTags)) {
                    b11 = 70;
                }
                break;
            case 834747096:
                if (method.equals(retrieveTerminal)) {
                    b11 = 71;
                }
                break;
            case 841850872:
                if (method.equals(listIntegrationStates)) {
                    b11 = 72;
                }
                break;
            case 931431019:
                if (method.equals("changePassword")) {
                    b11 = 73;
                }
                break;
            case 981911505:
                if (method.equals(removeAccessToken)) {
                    b11 = 74;
                }
                break;
            case 1021283610:
                if (method.equals(deleteJwtRefreshToken)) {
                    b11 = 75;
                }
                break;
            case 1060741447:
                if (method.equals(deleteTerminal)) {
                    b11 = 76;
                }
                break;
            case 1073033356:
                if (method.equals(updateAccountSetting)) {
                    b11 = 77;
                }
                break;
            case 1098610287:
                if (method.equals(removeUser)) {
                    b11 = 78;
                }
                break;
            case 1099842985:
                if (method.equals(createJwtRefreshToken)) {
                    b11 = 79;
                }
                break;
            case 1172643722:
                if (method.equals(listClients)) {
                    b11 = 80;
                }
                break;
            case 1254354729:
                if (method.equals(deleteIntegration)) {
                    b11 = 81;
                }
                break;
            case 1255714141:
                if (method.equals(listLinkedAccounts)) {
                    b11 = 82;
                }
                break;
            case 1274281593:
                if (method.equals(listTerminals)) {
                    b11 = 83;
                }
                break;
            case 1328342238:
                if (method.equals(updateLinkedTerminal)) {
                    b11 = 84;
                }
                break;
            case 1353748144:
                if (method.equals("deleteHelloIotCloudConfig")) {
                    b11 = 85;
                }
                break;
            case 1450886015:
                if (method.equals(createAccountSetting)) {
                    b11 = 86;
                }
                break;
            case 1475610601:
                if (method.equals(authorize)) {
                    b11 = 87;
                }
                break;
            case 1563585120:
                if (method.equals(createCountryRegionMapping)) {
                    b11 = 88;
                }
                break;
            case 1621697828:
                if (method.equals("updateAccount")) {
                    b11 = 89;
                }
                break;
            case 1627212721:
                if (method.equals(listCountryRegionMappings)) {
                    b11 = 90;
                }
                break;
            case 1695292925:
                if (method.equals(updateDeviceRefreshToken)) {
                    b11 = 91;
                }
                break;
            case 1706194897:
                if (method.equals(createLinkedTerminal)) {
                    b11 = 92;
                }
                break;
            case 1721116373:
                if (method.equals(authenticate)) {
                    b11 = 93;
                }
                break;
            case 1738911273:
                if (method.equals(createDirectedAccount)) {
                    b11 = 94;
                }
                break;
            case 1791597763:
                if (method.equals(getAuthorization)) {
                    b11 = 95;
                }
                break;
            case 1811096719:
                if (method.equals(getUserInfo)) {
                    b11 = 96;
                }
                break;
            case 1825318456:
                if (method.equals(createLinkedAccount)) {
                    b11 = 97;
                }
                break;
            case 1863993838:
                if (method.equals(deleteAccountSetting)) {
                    b11 = 98;
                }
                break;
            case 1884469689:
                if (method.equals("helloIotCloud")) {
                    b11 = 99;
                }
                break;
            case 1913341752:
                if (method.equals(createIntegration)) {
                    b11 = 100;
                }
                break;
            case 1958309753:
                if (method.equals(retrieveIntegrationState)) {
                    b11 = 101;
                }
                break;
            case 1998743487:
                if (method.equals("createHelloIotCloudConfig")) {
                    b11 = 102;
                }
                break;
            case 2015721021:
                if (method.equals(retrieveCloudServiceToken)) {
                    b11 = 103;
                }
                break;
            case 2048399789:
                if (method.equals(updateCountryRegionMapping)) {
                    b11 = 104;
                }
                break;
            case 2060943260:
                if (method.equals(retrieveWhitelistRecord)) {
                    b11 = 105;
                }
                break;
            case 2089413024:
                if (method.equals(retrieveCountryRegionMapping)) {
                    b11 = 106;
                }
                break;
            case 2112559724:
                if (method.equals(updateAccessToken)) {
                    b11 = 107;
                }
                break;
            case 2119302720:
                if (method.equals(deleteLinkedTerminal)) {
                    b11 = 108;
                }
                break;
        }
        switch (b11) {
            case 0:
                return updateHelloIotCloudConfig(iOTRequest);
            case 1:
                return updateJwtRefreshToken(iOTRequest);
            case 2:
                return listLocations(iOTRequest);
            case 3:
                return retrieveLinkedAccount(iOTRequest);
            case 4:
                return deleteWhitelistRecord(iOTRequest);
            case 5:
                return retrieveDeviceRefreshToken(iOTRequest);
            case 6:
                return registerUser(iOTRequest);
            case 7:
                return addRedirectUrl(iOTRequest);
            case 8:
                return getAccessToken(iOTRequest);
            case 9:
                return listDeviceRefreshTokens(iOTRequest);
            case 10:
                return createWhitelistRecord(iOTRequest);
            case 11:
                return listLinkingStates(iOTRequest);
            case 12:
                return updateLocation(iOTRequest);
            case 13:
                return createLocation(iOTRequest);
            case 14:
                return createIntegrationState(iOTRequest);
            case 15:
                return updateAuthorization(iOTRequest);
            case 16:
                return updateClient(iOTRequest);
            case 17:
                return cancel(iOTRequest);
            case 18:
                return removeAuthorization(iOTRequest);
            case 19:
                return retrieveAccountSetting(iOTRequest);
            case 20:
                return removeClient(iOTRequest);
            case 21:
                return deleteCountryRegionMapping(iOTRequest);
            case 22:
                return listUsers(iOTRequest);
            case 23:
                return retrieveIntegration(iOTRequest);
            case 24:
                return logout(iOTRequest);
            case 25:
                return retrieveLinkedTerminal(iOTRequest);
            case 26:
                return accessToken(iOTRequest);
            case 27:
                return createLinkingState(iOTRequest);
            case 28:
                return createDeviceRefreshToken(iOTRequest);
            case 29:
                return retrieveLinkingState(iOTRequest);
            case 30:
                return unlink(iOTRequest);
            case 31:
                return listAuthorizations(iOTRequest);
            case 32:
                return register(iOTRequest);
            case 33:
                return replaceTerminal(iOTRequest);
            case 34:
                return retrieveHelloIotCloudConfig(iOTRequest);
            case 35:
                return preAuthorize(iOTRequest);
            case 36:
                return deleteDeviceRefreshToken(iOTRequest);
            case 37:
                return listHelloIotCloudConfig(iOTRequest);
            case 38:
                return updateWhitelistRecord(iOTRequest);
            case 39:
                return isLinked(iOTRequest);
            case 40:
                return retrieveLocation(iOTRequest);
            case 41:
                return resendRegistrationEmail(iOTRequest);
            case 42:
                return updateTerminal(iOTRequest);
            case 43:
                return removeRedirectUrl(iOTRequest);
            case 44:
                return updateUser(iOTRequest);
            case 45:
                return updateAccountInfo(iOTRequest);
            case 46:
                return listIntegrations(iOTRequest);
            case 47:
                return getBulkAccountInfo(iOTRequest);
            case 48:
                return listLinkedTerminals(iOTRequest);
            case 49:
                return deleteLocation(iOTRequest);
            case 50:
                return mergeDirectedAccount(iOTRequest);
            case 51:
                return deleteLinkedAccount(iOTRequest);
            case 52:
                return getUser(iOTRequest);
            case 53:
                return link(iOTRequest);
            case 54:
                return deleteLinkingState(iOTRequest);
            case 55:
                return updateIntegration(iOTRequest);
            case 56:
                return debug(iOTRequest);
            case 57:
                return login(iOTRequest);
            case 58:
                return listJwtRefreshTokens(iOTRequest);
            case 59:
                return updateLinkedAccount(iOTRequest);
            case 60:
                return getAccountInfo(iOTRequest);
            case 61:
                return createAuthorization(iOTRequest);
            case 62:
                return listAccessTokens(iOTRequest);
            case 63:
                return updateLinkingState(iOTRequest);
            case 64:
                return getClient(iOTRequest);
            case 65:
                return deleteIntegrationState(iOTRequest);
            case 66:
                return updateIntegrationState(iOTRequest);
            case 67:
                return retrieveJwtRefreshToken(iOTRequest);
            case 68:
                return forgotPassword(iOTRequest);
            case 69:
                return listWhitelistRecords(iOTRequest);
            case 70:
                return listUserTags(iOTRequest);
            case 71:
                return retrieveTerminal(iOTRequest);
            case 72:
                return listIntegrationStates(iOTRequest);
            case 73:
                return changePassword(iOTRequest);
            case 74:
                return removeAccessToken(iOTRequest);
            case 75:
                return deleteJwtRefreshToken(iOTRequest);
            case 76:
                return deleteTerminal(iOTRequest);
            case 77:
                return updateAccountSetting(iOTRequest);
            case 78:
                return removeUser(iOTRequest);
            case 79:
                return createJwtRefreshToken(iOTRequest);
            case 80:
                return listClients(iOTRequest);
            case 81:
                return deleteIntegration(iOTRequest);
            case 82:
                return listLinkedAccounts(iOTRequest);
            case 83:
                return listTerminals(iOTRequest);
            case 84:
                return updateLinkedTerminal(iOTRequest);
            case 85:
                return deleteHelloIotCloudConfig(iOTRequest);
            case 86:
                return createAccountSetting(iOTRequest);
            case 87:
                return authorize(iOTRequest);
            case 88:
                return createCountryRegionMapping(iOTRequest);
            case 89:
                return updateAccount(iOTRequest);
            case 90:
                return listCountryRegionMappings(iOTRequest);
            case 91:
                return updateDeviceRefreshToken(iOTRequest);
            case 92:
                return createLinkedTerminal(iOTRequest);
            case 93:
                return authenticate(iOTRequest);
            case 94:
                return createDirectedAccount(iOTRequest);
            case 95:
                return getAuthorization(iOTRequest);
            case 96:
                return getUserInfo(iOTRequest);
            case 97:
                return createLinkedAccount(iOTRequest);
            case 98:
                return deleteAccountSetting(iOTRequest);
            case 99:
                return helloIotCloud(iOTRequest);
            case 100:
                return createIntegration(iOTRequest);
            case 101:
                return retrieveIntegrationState(iOTRequest);
            case 102:
                return createHelloIotCloudConfig(iOTRequest);
            case 103:
                return retrieveCloudServiceToken(iOTRequest);
            case 104:
                return updateCountryRegionMapping(iOTRequest);
            case 105:
                return retrieveWhitelistRecord(iOTRequest);
            case 106:
                return retrieveCountryRegionMapping(iOTRequest);
            case 107:
                return updateAccessToken(iOTRequest);
            case 108:
                return deleteLinkedTerminal(iOTRequest);
            default:
                return super.invoke(iOTRequest);
        }
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<IsLinkedResponse> isLinked(IOTRequest<IsLinkedRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<LinkResponse> link(IOTRequest<LinkRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<ListAccessTokensResponse> listAccessTokens(IOTRequest<ListAccessTokensRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<ListAuthorizationsResponse> listAuthorizations(IOTRequest<ListAuthorizationsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<ListClientsResponse> listClients(IOTRequest<ListClientsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<ListCountryRegionMappingsResponse> listCountryRegionMappings(IOTRequest<ListCountryRegionMappingsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<ListDeviceRefreshTokensResponse> listDeviceRefreshTokens(IOTRequest<ListDeviceRefreshTokensRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<ListHelloIotCloudConfigResponse> listHelloIotCloudConfig(IOTRequest<ListHelloIotCloudConfigRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<ListIntegrationStatesResponse> listIntegrationStates(IOTRequest<ListIntegrationStatesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<ListIntegrationsResponse> listIntegrations(IOTRequest<ListIntegrationsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<ListJwtRefreshTokensResponse> listJwtRefreshTokens(IOTRequest<ListJwtRefreshTokensRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<ListLinkedAccountsResponse> listLinkedAccounts(IOTRequest<ListLinkedAccountsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<ListLinkedTerminalsResponse> listLinkedTerminals(IOTRequest<ListLinkedTerminalsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<ListLinkingStatesResponse> listLinkingStates(IOTRequest<ListLinkingStatesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<ListLocationsResponse> listLocations(IOTRequest<ListLocationsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<ListTerminalsResponse> listTerminals(IOTRequest<ListTerminalsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<ListUserTagResponse> listUserTags(IOTRequest<ListUserTagRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<ListUsersResponse> listUsers(IOTRequest<ListUsersRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<ListWhitelistRecordsResponse> listWhitelistRecords(IOTRequest<ListWhitelistRecordsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<LoginResponse> login(IOTRequest<LoginRequest> iOTRequest) {
        return notSupported(iOTRequest, "login");
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<LogoutResponse> logout(IOTRequest<LogoutRequest> iOTRequest) {
        return notSupported(iOTRequest, "logout");
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<MergeDirectedAccountResponse> mergeDirectedAccount(IOTRequest<MergeDirectedAccountRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<PreAuthorizeResponse> preAuthorize(IOTRequest<PreAuthorizeRequest> iOTRequest) {
        return notSupported(iOTRequest, preAuthorize);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<RegisterResponse> register(IOTRequest<RegisterRequest> iOTRequest) {
        return notSupported(iOTRequest, "register");
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<RegisterUserResponse> registerUser(IOTRequest<RegisterUserRequest> iOTRequest) {
        return notSupported(iOTRequest, registerUser);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<RemoveAccessTokenResponse> removeAccessToken(IOTRequest<RemoveAccessTokenRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<RemoveAuthorizationResponse> removeAuthorization(IOTRequest<RemoveAuthorizationRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<RemoveClientResponse> removeClient(IOTRequest<RemoveClientRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<RemoveRedirectUrlResponse> removeRedirectUrl(IOTRequest<RemoveRedirectUrlRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<RemoveUserResponse> removeUser(IOTRequest<RemoveUserRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<ReplaceTerminalResponse> replaceTerminal(IOTRequest<ReplaceTerminalRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<ResendRegistrationEmailResponse> resendRegistrationEmail(IOTRequest<ResendRegistrationEmailRequest> iOTRequest) {
        return notSupported(iOTRequest, resendRegistrationEmail);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<RetrieveAccountSettingResponse> retrieveAccountSetting(IOTRequest<RetrieveAccountSettingRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<RetrieveCloudServiceTokenResponse> retrieveCloudServiceToken(IOTRequest<RetrieveCloudServiceTokenRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<RetrieveCountryRegionMappingResponse> retrieveCountryRegionMapping(IOTRequest<RetrieveCountryRegionMappingRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<RetrieveDeviceRefreshTokenResponse> retrieveDeviceRefreshToken(IOTRequest<RetrieveDeviceRefreshTokenRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<RetrieveHelloIotCloudConfigResponse> retrieveHelloIotCloudConfig(IOTRequest<RetrieveHelloIotCloudConfigRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<RetrieveIntegrationResponse> retrieveIntegration(IOTRequest<RetrieveIntegrationRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<RetrieveIntegrationStateResponse> retrieveIntegrationState(IOTRequest<RetrieveIntegrationStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<RetrieveJwtRefreshTokenResponse> retrieveJwtRefreshToken(IOTRequest<RetrieveJwtRefreshTokenRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<RetrieveLinkedAccountResponse> retrieveLinkedAccount(IOTRequest<RetrieveLinkedAccountRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<RetrieveLinkedTerminalResponse> retrieveLinkedTerminal(IOTRequest<RetrieveLinkedTerminalRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<RetrieveLinkingStateResponse> retrieveLinkingState(IOTRequest<RetrieveLinkingStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<RetrieveLocationResponse> retrieveLocation(IOTRequest<RetrieveLocationRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<RetrieveTerminalResponse> retrieveTerminal(IOTRequest<RetrieveTerminalRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<RetrieveWhitelistRecordResponse> retrieveWhitelistRecord(IOTRequest<RetrieveWhitelistRecordRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<UnlinkResponse> unlink(IOTRequest<UnlinkRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<UpdateAccessTokenResponse> updateAccessToken(IOTRequest<UpdateAccessTokenRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<UpdateAccountResponse> updateAccount(IOTRequest<UpdateAccountRequest> iOTRequest) {
        return notSupported(iOTRequest, "updateAccount");
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<UpdateAccountInfoResponse> updateAccountInfo(IOTRequest<UpdateAccountInfoRequest> iOTRequest) {
        return notSupported(iOTRequest, updateAccountInfo);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<UpdateAccountSettingResponse> updateAccountSetting(IOTRequest<UpdateAccountSettingRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<UpdateAuthorizationResponse> updateAuthorization(IOTRequest<UpdateAuthorizationRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<UpdateClientResponse> updateClient(IOTRequest<UpdateClientRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<UpdateCountryRegionMappingResponse> updateCountryRegionMapping(IOTRequest<UpdateCountryRegionMappingRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<UpdateDeviceRefreshTokenResponse> updateDeviceRefreshToken(IOTRequest<UpdateDeviceRefreshTokenRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<UpdateHelloIotCloudConfigResponse> updateHelloIotCloudConfig(IOTRequest<UpdateHelloIotCloudConfigRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<UpdateIntegrationResponse> updateIntegration(IOTRequest<UpdateIntegrationRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<UpdateIntegrationStateResponse> updateIntegrationState(IOTRequest<UpdateIntegrationStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<UpdateJwtRefreshTokenResponse> updateJwtRefreshToken(IOTRequest<UpdateJwtRefreshTokenRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<UpdateLinkedAccountResponse> updateLinkedAccount(IOTRequest<UpdateLinkedAccountRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<UpdateLinkedTerminalResponse> updateLinkedTerminal(IOTRequest<UpdateLinkedTerminalRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<UpdateLinkingStateResponse> updateLinkingState(IOTRequest<UpdateLinkingStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<UpdateLocationResponse> updateLocation(IOTRequest<UpdateLocationRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<UpdateTerminalResponse> updateTerminal(IOTRequest<UpdateTerminalRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<UpdateUserResponse> updateUser(IOTRequest<UpdateUserRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.authentication.Authentication
    public IOTResponse<UpdateWhitelistRecordResponse> updateWhitelistRecord(IOTRequest<UpdateWhitelistRecordRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, iOTRequest.getMethod(), responseHandler);
    }
}

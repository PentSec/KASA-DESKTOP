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
import com.tplinkra.iot.networks.ExternalNetwork;

/* JADX INFO: loaded from: classes7.dex */
public interface Authentication {
    IOTResponse<AccessTokenResponse> accessToken(IOTRequest<AccessTokenRequest> iOTRequest);

    IOTResponse<AddRedirectUrlResponse> addRedirectUrl(IOTRequest<AddRedirectUrlRequest> iOTRequest);

    IOTResponse<AuthenticateResponse> authenticate(IOTRequest<AuthenticateRequest> iOTRequest);

    IOTResponse<AuthorizeResponse> authorize(IOTRequest<AuthorizeRequest> iOTRequest);

    IOTResponse<CancelResponse> cancel(IOTRequest<CancelRequest> iOTRequest);

    IOTResponse<ChangePasswordResponse> changePassword(IOTRequest<ChangePasswordRequest> iOTRequest);

    IOTResponse<CreateAccountSettingResponse> createAccountSetting(IOTRequest<CreateAccountSettingRequest> iOTRequest);

    IOTResponse<CreateAuthorizationResponse> createAuthorization(IOTRequest<CreateAuthorizationRequest> iOTRequest);

    IOTResponse<CreateCountryRegionMappingResponse> createCountryRegionMapping(IOTRequest<CreateCountryRegionMappingRequest> iOTRequest);

    IOTResponse<CreateDeviceRefreshTokenResponse> createDeviceRefreshToken(IOTRequest<CreateDeviceRefreshTokenRequest> iOTRequest);

    IOTResponse<CreateDirectedAccountResponse> createDirectedAccount(IOTRequest<CreateDirectedAccountRequest> iOTRequest);

    IOTResponse<CreateHelloIotCloudConfigResponse> createHelloIotCloudConfig(IOTRequest<CreateHelloIotCloudConfigRequest> iOTRequest);

    IOTResponse<CreateIntegrationResponse> createIntegration(IOTRequest<CreateIntegrationRequest> iOTRequest);

    IOTResponse<CreateIntegrationStateResponse> createIntegrationState(IOTRequest<CreateIntegrationStateRequest> iOTRequest);

    IOTResponse<CreateJwtRefreshTokenResponse> createJwtRefreshToken(IOTRequest<CreateJwtRefreshTokenRequest> iOTRequest);

    IOTResponse<CreateLinkedAccountResponse> createLinkedAccount(IOTRequest<CreateLinkedAccountRequest> iOTRequest);

    IOTResponse<CreateLinkedTerminalResponse> createLinkedTerminal(IOTRequest<CreateLinkedTerminalRequest> iOTRequest);

    IOTResponse<CreateLinkingStateResponse> createLinkingState(IOTRequest<CreateLinkingStateRequest> iOTRequest);

    IOTResponse<CreateLocationResponse> createLocation(IOTRequest<CreateLocationRequest> iOTRequest);

    IOTResponse<CreateWhitelistRecordResponse> createWhitelistRecord(IOTRequest<CreateWhitelistRecordRequest> iOTRequest);

    IOTResponse<DebugResponse> debug(IOTRequest<DebugRequest> iOTRequest);

    IOTResponse<DeleteAccountSettingResponse> deleteAccountSetting(IOTRequest<DeleteAccountSettingRequest> iOTRequest);

    IOTResponse<DeleteCountryRegionMappingResponse> deleteCountryRegionMapping(IOTRequest<DeleteCountryRegionMappingRequest> iOTRequest);

    IOTResponse<DeleteDeviceRefreshTokenResponse> deleteDeviceRefreshToken(IOTRequest<DeleteDeviceRefreshTokenRequest> iOTRequest);

    IOTResponse<DeleteHelloIotCloudConfigResponse> deleteHelloIotCloudConfig(IOTRequest<DeleteHelloIotCloudConfigRequest> iOTRequest);

    IOTResponse<DeleteIntegrationResponse> deleteIntegration(IOTRequest<DeleteIntegrationRequest> iOTRequest);

    IOTResponse<DeleteIntegrationStateResponse> deleteIntegrationState(IOTRequest<DeleteIntegrationStateRequest> iOTRequest);

    IOTResponse<DeleteJwtRefreshTokenResponse> deleteJwtRefreshToken(IOTRequest<DeleteJwtRefreshTokenRequest> iOTRequest);

    IOTResponse<DeleteLinkedAccountResponse> deleteLinkedAccount(IOTRequest<DeleteLinkedAccountRequest> iOTRequest);

    IOTResponse<DeleteLinkedTerminalResponse> deleteLinkedTerminal(IOTRequest<DeleteLinkedTerminalRequest> iOTRequest);

    IOTResponse<DeleteLinkingStateResponse> deleteLinkingState(IOTRequest<DeleteLinkingStateRequest> iOTRequest);

    IOTResponse<DeleteLocationResponse> deleteLocation(IOTRequest<DeleteLocationRequest> iOTRequest);

    IOTResponse<DeleteTerminalResponse> deleteTerminal(IOTRequest<DeleteTerminalRequest> iOTRequest);

    IOTResponse<DeleteWhitelistRecordResponse> deleteWhitelistRecord(IOTRequest<DeleteWhitelistRecordRequest> iOTRequest);

    IOTResponse<ForgotPasswordResponse> forgotPassword(IOTRequest<ForgotPasswordRequest> iOTRequest);

    IOTResponse<GetAccessTokenResponse> getAccessToken(IOTRequest<GetAccessTokenRequest> iOTRequest);

    IOTResponse<GetAccountInfoResponse> getAccountInfo(IOTRequest<GetAccountInfoRequest> iOTRequest);

    IOTResponse<GetAuthorizationResponse> getAuthorization(IOTRequest<GetAuthorizationRequest> iOTRequest);

    IOTResponse<GetBulkAccountInfoResponse> getBulkAccountInfo(IOTRequest<GetBulkAccountInfoRequest> iOTRequest);

    IOTResponse<GetClientResponse> getClient(IOTRequest<GetClientRequest> iOTRequest);

    String getCloudServicesAccountToken(IOTRequest iOTRequest, Long l11) throws Exception;

    String getCountryCode(IOTRequest iOTRequest, Long l11);

    JwtAuthProvider getJwtAuthProvider(JwtTokenCategory jwtTokenCategory);

    OAuth2Provider getOAuth2Provider(ExternalNetwork externalNetwork);

    String getRegion(String str);

    IOTResponse<GetUserResponse> getUser(IOTRequest<GetUserRequest> iOTRequest);

    IOTResponse<GetUserInfoResponse> getUserInfo(IOTRequest<GetUserInfoRequest> iOTRequest);

    IOTResponse<HelloIotCloudResponse> helloIotCloud(IOTRequest<HelloIotCloudRequest> iOTRequest);

    IOTResponse<IsLinkedResponse> isLinked(IOTRequest<IsLinkedRequest> iOTRequest);

    IOTResponse<LinkResponse> link(IOTRequest<LinkRequest> iOTRequest);

    IOTResponse<ListAccessTokensResponse> listAccessTokens(IOTRequest<ListAccessTokensRequest> iOTRequest);

    IOTResponse<ListAuthorizationsResponse> listAuthorizations(IOTRequest<ListAuthorizationsRequest> iOTRequest);

    IOTResponse<ListClientsResponse> listClients(IOTRequest<ListClientsRequest> iOTRequest);

    IOTResponse<ListCountryRegionMappingsResponse> listCountryRegionMappings(IOTRequest<ListCountryRegionMappingsRequest> iOTRequest);

    IOTResponse<ListDeviceRefreshTokensResponse> listDeviceRefreshTokens(IOTRequest<ListDeviceRefreshTokensRequest> iOTRequest);

    IOTResponse<ListHelloIotCloudConfigResponse> listHelloIotCloudConfig(IOTRequest<ListHelloIotCloudConfigRequest> iOTRequest);

    IOTResponse<ListIntegrationStatesResponse> listIntegrationStates(IOTRequest<ListIntegrationStatesRequest> iOTRequest);

    IOTResponse<ListIntegrationsResponse> listIntegrations(IOTRequest<ListIntegrationsRequest> iOTRequest);

    IOTResponse<ListJwtRefreshTokensResponse> listJwtRefreshTokens(IOTRequest<ListJwtRefreshTokensRequest> iOTRequest);

    IOTResponse<ListLinkedAccountsResponse> listLinkedAccounts(IOTRequest<ListLinkedAccountsRequest> iOTRequest);

    IOTResponse<ListLinkedTerminalsResponse> listLinkedTerminals(IOTRequest<ListLinkedTerminalsRequest> iOTRequest);

    IOTResponse<ListLinkingStatesResponse> listLinkingStates(IOTRequest<ListLinkingStatesRequest> iOTRequest);

    IOTResponse<ListLocationsResponse> listLocations(IOTRequest<ListLocationsRequest> iOTRequest);

    IOTResponse<ListTerminalsResponse> listTerminals(IOTRequest<ListTerminalsRequest> iOTRequest);

    IOTResponse<ListUserTagResponse> listUserTags(IOTRequest<ListUserTagRequest> iOTRequest);

    IOTResponse<ListUsersResponse> listUsers(IOTRequest<ListUsersRequest> iOTRequest);

    IOTResponse<ListWhitelistRecordsResponse> listWhitelistRecords(IOTRequest<ListWhitelistRecordsRequest> iOTRequest);

    IOTResponse<LoginResponse> login(IOTRequest<LoginRequest> iOTRequest);

    IOTResponse<LogoutResponse> logout(IOTRequest<LogoutRequest> iOTRequest);

    IOTResponse<MergeDirectedAccountResponse> mergeDirectedAccount(IOTRequest<MergeDirectedAccountRequest> iOTRequest);

    IOTResponse<PreAuthorizeResponse> preAuthorize(IOTRequest<PreAuthorizeRequest> iOTRequest);

    IOTResponse<RegisterResponse> register(IOTRequest<RegisterRequest> iOTRequest);

    IOTResponse<RegisterUserResponse> registerUser(IOTRequest<RegisterUserRequest> iOTRequest);

    IOTResponse<RemoveAccessTokenResponse> removeAccessToken(IOTRequest<RemoveAccessTokenRequest> iOTRequest);

    IOTResponse<RemoveAuthorizationResponse> removeAuthorization(IOTRequest<RemoveAuthorizationRequest> iOTRequest);

    IOTResponse<RemoveClientResponse> removeClient(IOTRequest<RemoveClientRequest> iOTRequest);

    IOTResponse<RemoveRedirectUrlResponse> removeRedirectUrl(IOTRequest<RemoveRedirectUrlRequest> iOTRequest);

    IOTResponse<RemoveUserResponse> removeUser(IOTRequest<RemoveUserRequest> iOTRequest);

    IOTResponse<ReplaceTerminalResponse> replaceTerminal(IOTRequest<ReplaceTerminalRequest> iOTRequest);

    IOTResponse<ResendRegistrationEmailResponse> resendRegistrationEmail(IOTRequest<ResendRegistrationEmailRequest> iOTRequest);

    IOTResponse<RetrieveAccountSettingResponse> retrieveAccountSetting(IOTRequest<RetrieveAccountSettingRequest> iOTRequest);

    IOTResponse<RetrieveCloudServiceTokenResponse> retrieveCloudServiceToken(IOTRequest<RetrieveCloudServiceTokenRequest> iOTRequest);

    IOTResponse<RetrieveCountryRegionMappingResponse> retrieveCountryRegionMapping(IOTRequest<RetrieveCountryRegionMappingRequest> iOTRequest);

    IOTResponse<RetrieveDeviceRefreshTokenResponse> retrieveDeviceRefreshToken(IOTRequest<RetrieveDeviceRefreshTokenRequest> iOTRequest);

    IOTResponse<RetrieveHelloIotCloudConfigResponse> retrieveHelloIotCloudConfig(IOTRequest<RetrieveHelloIotCloudConfigRequest> iOTRequest);

    IOTResponse<RetrieveIntegrationResponse> retrieveIntegration(IOTRequest<RetrieveIntegrationRequest> iOTRequest);

    IOTResponse<RetrieveIntegrationStateResponse> retrieveIntegrationState(IOTRequest<RetrieveIntegrationStateRequest> iOTRequest);

    IOTResponse<RetrieveJwtRefreshTokenResponse> retrieveJwtRefreshToken(IOTRequest<RetrieveJwtRefreshTokenRequest> iOTRequest);

    IOTResponse<RetrieveLinkedAccountResponse> retrieveLinkedAccount(IOTRequest<RetrieveLinkedAccountRequest> iOTRequest);

    IOTResponse<RetrieveLinkedTerminalResponse> retrieveLinkedTerminal(IOTRequest<RetrieveLinkedTerminalRequest> iOTRequest);

    IOTResponse<RetrieveLinkingStateResponse> retrieveLinkingState(IOTRequest<RetrieveLinkingStateRequest> iOTRequest);

    IOTResponse<RetrieveLocationResponse> retrieveLocation(IOTRequest<RetrieveLocationRequest> iOTRequest);

    IOTResponse<RetrieveTerminalResponse> retrieveTerminal(IOTRequest<RetrieveTerminalRequest> iOTRequest);

    IOTResponse<RetrieveWhitelistRecordResponse> retrieveWhitelistRecord(IOTRequest<RetrieveWhitelistRecordRequest> iOTRequest);

    IOTResponse<UnlinkResponse> unlink(IOTRequest<UnlinkRequest> iOTRequest);

    IOTResponse<UpdateAccessTokenResponse> updateAccessToken(IOTRequest<UpdateAccessTokenRequest> iOTRequest);

    IOTResponse<UpdateAccountResponse> updateAccount(IOTRequest<UpdateAccountRequest> iOTRequest);

    IOTResponse<UpdateAccountInfoResponse> updateAccountInfo(IOTRequest<UpdateAccountInfoRequest> iOTRequest);

    IOTResponse<UpdateAccountSettingResponse> updateAccountSetting(IOTRequest<UpdateAccountSettingRequest> iOTRequest);

    IOTResponse<UpdateAuthorizationResponse> updateAuthorization(IOTRequest<UpdateAuthorizationRequest> iOTRequest);

    IOTResponse<UpdateClientResponse> updateClient(IOTRequest<UpdateClientRequest> iOTRequest);

    IOTResponse<UpdateCountryRegionMappingResponse> updateCountryRegionMapping(IOTRequest<UpdateCountryRegionMappingRequest> iOTRequest);

    IOTResponse<UpdateDeviceRefreshTokenResponse> updateDeviceRefreshToken(IOTRequest<UpdateDeviceRefreshTokenRequest> iOTRequest);

    IOTResponse<UpdateHelloIotCloudConfigResponse> updateHelloIotCloudConfig(IOTRequest<UpdateHelloIotCloudConfigRequest> iOTRequest);

    IOTResponse<UpdateIntegrationResponse> updateIntegration(IOTRequest<UpdateIntegrationRequest> iOTRequest);

    IOTResponse<UpdateIntegrationStateResponse> updateIntegrationState(IOTRequest<UpdateIntegrationStateRequest> iOTRequest);

    IOTResponse<UpdateJwtRefreshTokenResponse> updateJwtRefreshToken(IOTRequest<UpdateJwtRefreshTokenRequest> iOTRequest);

    IOTResponse<UpdateLinkedAccountResponse> updateLinkedAccount(IOTRequest<UpdateLinkedAccountRequest> iOTRequest);

    IOTResponse<UpdateLinkedTerminalResponse> updateLinkedTerminal(IOTRequest<UpdateLinkedTerminalRequest> iOTRequest);

    IOTResponse<UpdateLinkingStateResponse> updateLinkingState(IOTRequest<UpdateLinkingStateRequest> iOTRequest);

    IOTResponse<UpdateLocationResponse> updateLocation(IOTRequest<UpdateLocationRequest> iOTRequest);

    IOTResponse<UpdateTerminalResponse> updateTerminal(IOTRequest<UpdateTerminalRequest> iOTRequest);

    IOTResponse<UpdateUserResponse> updateUser(IOTRequest<UpdateUserRequest> iOTRequest);

    IOTResponse<UpdateWhitelistRecordResponse> updateWhitelistRecord(IOTRequest<UpdateWhitelistRecordRequest> iOTRequest);
}

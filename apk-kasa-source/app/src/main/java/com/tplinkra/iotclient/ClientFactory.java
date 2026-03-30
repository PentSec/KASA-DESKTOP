package com.tplinkra.iotclient;

import com.tplinkra.appsetting.AbstractAppSetting;
import com.tplinkra.camera.client.RelayStorageClient;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.config.IOTCloud;
import com.tplinkra.iot.config.providers.EnvironmentConfigProvider;
import com.tplinkra.iot.devices.dimmable.AbstractDimmable;
import com.tplinkra.iot.exceptions.ConfigurationException;
import com.tplinkra.iot.exceptions.GeneralException;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iot.messagebroker.AbstractMessageBroker;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.messagebroker.MessageBrokerFactory;
import com.tplinkra.iot.userfeedback.AbstractUserFeedback;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.lightingeffects.AbstractLightingEffects;
import com.tplinkra.scenes.AbstractScene;
import com.tplinkra.smartactions.AbstractSmartActions;
import com.tplinkra.subscriptiongateway.v3.AbstractSubscriptionGatewayV3;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class ClientFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static EnvironmentConfigProvider f72989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static Map<String, Map<String, CloudClient>> f72990b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<String, String> f72991c = new HashMap();

    static {
        a("auth", "com.tplinkra.iot.authentication.client.AuthenticationClient");
        a("device", "com.tplinkra.iot.device.client.DeviceClient");
        a(AbstractDimmable.MODULE, "com.tplinkra.factory.device.client.DimmableDeviceClient");
        a(AbstractScene.MODULE, "com.tplinkra.scenes.client.SceneClient");
        a(AbstractUserFeedback.MODULE, "com.tplinkra.iot.userfeedback.client.UserFeedbackClient");
        a("router/rules", "com.tplinkra.router.iotrouter.client.RouterRuleClient");
        a("nest", "com.tplinkra.nest.client.NestClient");
        a("camera-server", "com.tplinkra.camera.client.CameraClient");
        a("activitycenter", "com.tplinkra.activitycenter.client.ActivityCenterClient");
        a("notifications", "com.tplinkra.notifications.client.NotificationsClient");
        a("camera-storage", "com.tplinkra.camera.client.CameraStorageClient");
        a("sgw", "com.tplinkra.subscriptiongateway.v2.client.SubscriptionGatewayClient");
        a("kasacare", "com.tplinkra.kasacare.v2.client.KasaCareClient");
        a("legalese", "com.tplinkra.legalese.client.LegaleseClient");
        a("tpra-iam", "com.tplinkra.iam.client.IAMClient");
        a("device-discovery", "com.tplinkra.iot.device.client.DeviceDiscoveryClient");
        a("device-control", "com.tplinkra.factory.device.client.DeviceControlClient");
        a("device-groups", "com.tplinkra.devicegroups.client.DeviceGroupsClient");
        a("homekit-token-factory", "com.tplinkra.apple.homekit.client.HomekitTokenFactoryClient");
        a("video-analytics", "com.tplinkra.video.analytics.client.VideoAnalyticsClient");
        a("healthCheck", "com.tplinkra.iotclient.HealthCheckClient");
        a("tplink-appserver", "com.tplinkra.tplink.appserver.client.AppServerClient");
        a(AbstractSmartActions.MODULE, "com.tplinkra.smartactions.client.SmartActionsClient");
        a(AbstractAppSetting.MODULE, "com.tplinkra.appsetting.client.AppSettingClient");
        a("video-sharing", "com.tplinkra.video.sharing.client.VideoSharingClient");
        a("device-cache", "com.tplinkra.devicecache.client.DeviceCacheClient");
        a("websocket", "com.tplinkra.websocket.client.WebSocketClient");
        a("webrtc-signaling", "com.tplinkra.webrtc.signaling.client.WebrtcSignalingClient");
        a("shortener", "com.tplinkra.shortener.client.ShortenerClient");
        a("campaigns", "com.tplinkra.campaigns.client.CampaignClient");
        a("timezone-index", "com.tplinkra.timezone.index.client.TimezoneIndexClient");
        a(AbstractLightingEffects.MODULE, "com.tplinkra.lightingeffects.client.LightingEffectsClient");
        a(RelayStorageClient.MODULE, "com.tplinkra.camera.client.RelayStorageClient");
        a("amazon", "com.tplinkra.amazon.client.AmazonClient");
        a("directed-customer", "com.tplinkra.directedcustomer.client.DirectedCustomerClient");
        a("account-features", "com.tplinkra.accountfeatures.client.AccountFeaturesClient");
        a("elasticsearch-proxy", "com.tplinkra.elasticsearch.proxy.client.ElasticsearchProxyClient");
        a(AbstractSubscriptionGatewayV3.MODULE, "ccom.tplinkra.subscriptiongateway.v3.client.SubscriptionGatewayClient");
        a("kasacare-v3", "com.tplinkra.kasacare.v3.client.KasaCareV3Client");
        a("device-meta", "com.tplinkra.devicemeta.client.DeviceMetaClient");
        a("user-place", "com.tplinkra.useraccount.userplace.client.UserPlaceClient");
        a("user-profile", "com.tplinkra.useraccount.userprofile.client.UserProfileClient");
        a(AbstractMessageBroker.MODULE, "com.tplinkra.iotclient.MessageBrokerClient");
        a("device-control-jms", "com.tplinkra.devicecontroljms.client.DeviceControlJmsClient");
        a("kasasmart/kasacare-v3", "com.tplinkra.kasacare.kasasmart.client.KasaCareSmartClient");
    }

    private static void a(String str, String str2) {
        IOTUtils.b(str, "module");
        IOTUtils.b(str2, "provider");
        f72991c.put(str, str2);
    }

    public static CloudClient b(String str) {
        return c("default", str);
    }

    private static CloudClient c(String str, String str2) {
        IOTUtils.b(str, "environment");
        CloudClient cloudClient = d(str).get(str2);
        if (cloudClient != null) {
            return cloudClient;
        }
        IOTUtils.b(str2, "module");
        String str3 = f72991c.get(str2);
        if (Utils.h0(str3)) {
            throw new InvalidRequestException("No registered client found for module: " + str2);
        }
        try {
            Class<?> cls = Class.forName(str3);
            MessageBroker defaultMessageBroker = MessageBrokerFactory.getDefaultMessageBroker();
            EndpointConfig endpointConfigE = e(str);
            EndpointConfig endpointConfigA = Configuration.getConfig().getIot().a(str2);
            if (endpointConfigA != null) {
                endpointConfigE.e(endpointConfigA);
            }
            CloudClient cloudClient2 = (CloudClient) cls.getConstructor(MessageBroker.class, EndpointConfig.class).newInstance(defaultMessageBroker, endpointConfigE);
            f(str, cloudClient2);
            return cloudClient2;
        } catch (ClassNotFoundException unused) {
            throw new GeneralException("Client " + str3 + " not found in classpath");
        } catch (Exception e11) {
            throw new GeneralException(Utils.A(e11), e11);
        }
    }

    public static Map<String, CloudClient> d(String str) {
        Map<String, CloudClient> map = f72990b.get(str);
        if (map != null) {
            return map;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        f72990b.put(str, concurrentHashMap);
        return concurrentHashMap;
    }

    protected static EndpointConfig e(String str) {
        IOTCloud iotCloud;
        if (f72989a == null || "default".equalsIgnoreCase(str)) {
            iotCloud = Configuration.getConfig().getIot().getIotCloud();
            if (iotCloud == null) {
                throw new ConfigurationException("SDKConfig > IOT > IOTCloud config is required in sdk-config.xml");
            }
        } else {
            iotCloud = f72989a.a(str);
            if (iotCloud == null) {
                throw new GeneralException("IOTCloud config not found for environment: " + str);
            }
        }
        return iotCloud.b();
    }

    protected static void f(String str, CloudClient cloudClient) {
        d(str).put(cloudClient.getModule(), cloudClient);
    }

    public static CloudClient getAccountFeaturesClient() {
        return b("account-features");
    }

    public static CloudClient getActivityCenterClient() {
        return b("activitycenter");
    }

    public static CloudClient getAmazonClient() {
        return b("amazon");
    }

    public static CloudClient getAppServerClient() {
        return b("tplink-appserver");
    }

    public static CloudClient getAppSettingClient() {
        return b(AbstractAppSetting.MODULE);
    }

    public static CloudClient getAuthenticationClient() {
        return b("auth");
    }

    public static CloudClient getCameraClient() {
        return b("camera-server");
    }

    public static CloudClient getCameraStorageClient() {
        return b("camera-storage");
    }

    public static CloudClient getCampaignClient() {
        return b("campaigns");
    }

    public static CloudClient getDeviceCacheClient() {
        return b("device-cache");
    }

    public static CloudClient getDeviceClient() {
        return b("device");
    }

    public static CloudClient getDeviceControlClient() {
        return b("device-control");
    }

    public static CloudClient getDeviceControlJmsClient() {
        return b("device-control-jms");
    }

    public static CloudClient getDeviceDiscoveryClient() {
        return b("device-discovery");
    }

    public static CloudClient getDeviceGroupsClient() {
        return b("device-groups");
    }

    public static CloudClient getDeviceMetaClient() {
        return b("device-meta");
    }

    public static CloudClient getDimmableDeviceClient() {
        return b(AbstractDimmable.MODULE);
    }

    public static CloudClient getDirectedCustomerClient() {
        return b("directed-customer");
    }

    public static CloudClient getElasticsearchProxyClient() {
        return b("elasticsearch-proxy");
    }

    public static EnvironmentConfigProvider getEnvironmentConfigProvider() {
        return f72989a;
    }

    public static CloudClient getHealthCheckClient() {
        return b("healthCheck");
    }

    public static CloudClient getHomekitTokenFactoryClient() {
        return b("homekit-token-factory");
    }

    public static CloudClient getIamClient() {
        return b("tpra-iam");
    }

    public static CloudClient getKasaCareClient() {
        return b("kasacare");
    }

    public static CloudClient getKasaCareSmartClient() {
        return b("kasasmart/kasacare-v3");
    }

    public static CloudClient getKasaCareV3Client() {
        return b("kasacare-v3");
    }

    public static CloudClient getLegaleseClient() {
        return b("legalese");
    }

    public static CloudClient getLightingEffectsClient() {
        return b(AbstractLightingEffects.MODULE);
    }

    public static CloudClient getMessageBrokerClient() {
        return b(AbstractMessageBroker.MODULE);
    }

    public static CloudClient getNestClient() {
        return b("nest");
    }

    public static CloudClient getNotificationsClient() {
        return b("notifications");
    }

    public static CloudClient getRelayStorageClient() {
        return b(RelayStorageClient.MODULE);
    }

    public static CloudClient getRuleClient() {
        return b("router/rules");
    }

    public static CloudClient getSceneClient() {
        return b(AbstractScene.MODULE);
    }

    public static CloudClient getShortenerClient() {
        return b("shortener");
    }

    public static CloudClient getSmartActionsClient() {
        return b(AbstractSmartActions.MODULE);
    }

    public static CloudClient getSubscriptionGatewayClient() {
        return b("sgw");
    }

    public static CloudClient getSubscriptionGatewayV3Client() {
        return b("sgw");
    }

    public static CloudClient getTimezoneIndexClient() {
        return b("timezone-index");
    }

    public static CloudClient getUserFeedbackClient() {
        return b(AbstractUserFeedback.MODULE);
    }

    public static CloudClient getUserPlaceClient() {
        return b("user-place");
    }

    public static CloudClient getUserProfilesClient() {
        return b("user-profile");
    }

    public static CloudClient getVideoAnalyticsClient() {
        return b("video-analytics");
    }

    public static CloudClient getVideoSharingClient() {
        return b("video-sharing");
    }

    public static CloudClient getWebRTCSignalingClient() {
        return b("webrtc-signaling");
    }

    public static CloudClient getWebSocketClient() {
        return b("websocket");
    }

    public static void setEnvironmentConfigProvider(EnvironmentConfigProvider environmentConfigProvider) {
        f72989a = environmentConfigProvider;
    }
}

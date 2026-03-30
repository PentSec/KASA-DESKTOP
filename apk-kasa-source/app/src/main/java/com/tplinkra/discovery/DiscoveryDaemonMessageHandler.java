package com.tplinkra.discovery;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.iot.discovery.ClientConnectionType;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.iot.events.Message;
import com.tplinkra.iot.events.data.ClientConnectionEventData;
import com.tplinkra.iot.messagebroker.AbstractMessageHandler;

/* JADX INFO: loaded from: classes7.dex */
public class DiscoveryDaemonMessageHandler extends AbstractMessageHandler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SDKLogger f72654b = SDKLogger.v(DiscoveryDaemonMessageHandler.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DiscoveryDaemon f72655a;

    public static final class DiscoveryDaemonMessageHandlerBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private DiscoveryDaemon f72656a;

        public DiscoveryDaemonMessageHandler a() {
            DiscoveryDaemonMessageHandler discoveryDaemonMessageHandler = new DiscoveryDaemonMessageHandler();
            discoveryDaemonMessageHandler.f72655a = this.f72656a;
            return discoveryDaemonMessageHandler;
        }

        public DiscoveryDaemonMessageHandlerBuilder b(DiscoveryDaemon discoveryDaemon) {
            this.f72656a = discoveryDaemon;
            return this;
        }

        private DiscoveryDaemonMessageHandlerBuilder() {
        }
    }

    public static DiscoveryDaemonMessageHandlerBuilder b() {
        return new DiscoveryDaemonMessageHandlerBuilder();
    }

    @Override // com.tplinkra.iot.messagebroker.AbstractMessageHandler
    public void handle(Message message) {
        String type = message.extractor().getType();
        type.hashCode();
        switch (type) {
            case "IOT.DISCOVERY":
                String eventName = message.extractor().getEventName();
                eventName.hashCode();
                switch (eventName) {
                    case "hub.device.added":
                    case "hub.device.updated":
                        f72654b.e(DiscoveryUtils.d(message.extractor().getEventId()), "hub changed event: " + message.extractor().getEventName() + ", device: " + message.getDevice());
                        this.f72655a.z();
                        break;
                    case "hub.device.removed":
                        f72654b.e(DiscoveryUtils.d(message.extractor().getEventId()), "hub changed event: " + message.extractor().getEventName() + ", device: " + message.getDevice());
                        this.f72655a.z();
                        break;
                }
                break;
            case "IOT.ACCOUNT":
                f72654b.e(DiscoveryUtils.d(message.extractor().getEventId()), "user context changed event: " + message.extractor().getType() + ", user: " + message.getUser());
                String eventName2 = message.extractor().getEventName();
                eventName2.hashCode();
                if (!eventName2.equals("logout")) {
                    if (eventName2.equals("login")) {
                        this.f72655a.setUserContext(message.getUser());
                        this.f72655a.z();
                        break;
                    }
                } else {
                    this.f72655a.setUserContext(null);
                    this.f72655a.getDeviceCache().k();
                    this.f72655a.z();
                    break;
                }
                break;
            case "IOT.CLIENT.CONNECTION":
                ClientConnectionEventData clientConnectionEventData = (ClientConnectionEventData) message.getEvent().getData();
                f72654b.e(DiscoveryUtils.d(message.extractor().getEventId()), "client connection event: " + message.extractor().getEventName() + ", connection: " + clientConnectionEventData.getConnectionType());
                if (this.f72655a.getConnectionType() == ClientConnectionType.CELLULAR) {
                    this.f72655a.getDeviceCache().l();
                }
                this.f72655a.setConnectionType(clientConnectionEventData.getConnectionType());
                this.f72655a.z();
                break;
        }
    }

    @Override // com.tplinkra.iot.messagebroker.AbstractMessageHandler
    public boolean isApplicable(Message message) {
        return true;
    }
}

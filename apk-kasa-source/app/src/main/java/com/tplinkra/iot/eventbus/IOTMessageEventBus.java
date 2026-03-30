package com.tplinkra.iot.eventbus;

import com.tplinkra.common.logging.ConsoleLogger;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.iot.events.Message;
import com.tplinkra.iot.messagebroker.AbstractMessageHandler;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class IOTMessageEventBus implements IOTEventBus<AbstractMessageHandler, Message> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SDKLogger f72888b = SDKLogger.v(IOTMessageEventBus.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static ConsoleLogger f72889c = ConsoleLogger.c("IOTMessageEventBus");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap<String, AbstractMessageHandler> f72890a;

    public static final class Builder {
        private Builder() {
        }
    }

    public HashMap<String, AbstractMessageHandler> getHandlers() {
        return this.f72890a;
    }
}

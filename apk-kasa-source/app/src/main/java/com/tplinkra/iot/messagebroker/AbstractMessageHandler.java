package com.tplinkra.iot.messagebroker;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.events.Message;
import w3.a;
import w3.f;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractMessageHandler {
    private static final SDKLogger logger = SDKLogger.v(AbstractMessageHandler.class);

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final String f72934id = Utils.G();

    @a
    @f
    public void $handleEvent(Message message) {
        if (message == null) {
            return;
        }
        String eventId = null;
        try {
            eventId = message.extractor().getEventId();
            handleReceivedMessage(message);
        } catch (Exception e11) {
            if (Utils.h0(eventId)) {
                logger.n(e11.getMessage(), e11);
            } else {
                logger.d(eventId, e11);
            }
        }
    }

    public String getId() {
        return this.f72934id;
    }

    protected abstract void handle(Message message);

    protected void handleReceivedMessage(Message message) {
        if (isApplicable(message)) {
            handle(message);
        }
    }

    protected abstract boolean isApplicable(Message message);
}

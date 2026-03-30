package com.tplink.libtpp2pstun.libs.stun.attribute;

/* JADX INFO: loaded from: classes6.dex */
public class UnknownMessageAttributeException extends MessageAttributeParsingException {
    private static final long serialVersionUID = 5375193544145543299L;
    private MessageAttributeInterface$MessageAttributeType type;

    public UnknownMessageAttributeException(String mesg, MessageAttributeInterface$MessageAttributeType type) {
        super(mesg);
        this.type = type;
    }

    public MessageAttributeInterface$MessageAttributeType getType() {
        return this.type;
    }
}

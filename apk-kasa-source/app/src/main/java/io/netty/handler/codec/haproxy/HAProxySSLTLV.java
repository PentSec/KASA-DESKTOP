package io.netty.handler.codec.haproxy;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.haproxy.HAProxyTLV;
import io.netty.util.internal.StringUtil;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class HAProxySSLTLV extends HAProxyTLV {
    private final byte clientBitField;
    private final List<HAProxyTLV> tlvs;
    private final int verify;

    public HAProxySSLTLV(int i11, byte b11, List<HAProxyTLV> list) {
        this(i11, b11, list, Unpooled.EMPTY_BUFFER);
    }

    public byte client() {
        return this.clientBitField;
    }

    @Override // io.netty.handler.codec.haproxy.HAProxyTLV
    int contentNumBytes() {
        int i11 = 0;
        for (int i12 = 0; i12 < this.tlvs.size(); i12++) {
            i11 += this.tlvs.get(i12).totalNumBytes();
        }
        return i11 + 5;
    }

    public List<HAProxyTLV> encapsulatedTLVs() {
        return this.tlvs;
    }

    public boolean isPP2ClientCertConn() {
        return (this.clientBitField & 2) != 0;
    }

    public boolean isPP2ClientCertSess() {
        return (this.clientBitField & 4) != 0;
    }

    public boolean isPP2ClientSSL() {
        return (this.clientBitField & 1) != 0;
    }

    @Override // io.netty.handler.codec.haproxy.HAProxyTLV, io.netty.buffer.DefaultByteBufHolder
    public String toString() {
        return StringUtil.simpleClassName(this) + "(type: " + type() + ", typeByteValue: " + ((int) typeByteValue()) + ", client: " + ((int) client()) + ", verify: " + verify() + ", numEncapsulatedTlvs: " + this.tlvs.size() + ')';
    }

    public int verify() {
        return this.verify;
    }

    HAProxySSLTLV(int i11, byte b11, List<HAProxyTLV> list, ByteBuf byteBuf) {
        super(HAProxyTLV.Type.PP2_TYPE_SSL, (byte) 32, byteBuf);
        this.verify = i11;
        this.tlvs = Collections.unmodifiableList(list);
        this.clientBitField = b11;
    }
}

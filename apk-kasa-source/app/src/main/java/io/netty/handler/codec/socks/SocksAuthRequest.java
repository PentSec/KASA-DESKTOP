package io.netty.handler.codec.socks;

import com.tplinkra.db.android.model.Device;
import io.netty.buffer.ByteBuf;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.ObjectUtil;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;

/* JADX INFO: loaded from: classes7.dex */
public final class SocksAuthRequest extends SocksRequest {
    private static final SocksSubnegotiationVersion SUBNEGOTIATION_VERSION = SocksSubnegotiationVersion.AUTH_PASSWORD;
    private final String password;
    private final String username;

    public SocksAuthRequest(String str, String str2) {
        super(SocksRequestType.AUTH);
        ObjectUtil.checkNotNull(str, Device.USERNAME);
        ObjectUtil.checkNotNull(str2, "password");
        CharsetEncoder charsetEncoderEncoder = CharsetUtil.encoder(CharsetUtil.US_ASCII);
        if (!charsetEncoderEncoder.canEncode(str) || !charsetEncoderEncoder.canEncode(str2)) {
            throw new IllegalArgumentException("username: " + str + " or password: **** values should be in pure ascii");
        }
        if (str.length() <= 255) {
            if (str2.length() > 255) {
                throw new IllegalArgumentException("password: **** exceeds 255 char limit");
            }
            this.username = str;
            this.password = str2;
            return;
        }
        throw new IllegalArgumentException("username: " + str + " exceeds 255 char limit");
    }

    @Override // io.netty.handler.codec.socks.SocksMessage
    public void encodeAsByteBuf(ByteBuf byteBuf) {
        byteBuf.writeByte(SUBNEGOTIATION_VERSION.byteValue());
        byteBuf.writeByte(this.username.length());
        String str = this.username;
        Charset charset = CharsetUtil.US_ASCII;
        byteBuf.writeCharSequence(str, charset);
        byteBuf.writeByte(this.password.length());
        byteBuf.writeCharSequence(this.password, charset);
    }

    public String password() {
        return this.password;
    }

    public String username() {
        return this.username;
    }
}

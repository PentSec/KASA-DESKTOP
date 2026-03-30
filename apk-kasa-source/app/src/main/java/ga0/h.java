package ga0;

import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeInterface$MessageAttributeType;

/* JADX INFO: compiled from: MessageIntegrity.java */
/* JADX INFO: loaded from: classes6.dex */
public class h extends g {
    public h() {
        super(MessageAttributeInterface$MessageAttributeType.MessageIntegrity);
    }

    public static h h(byte[] data) {
        return new h();
    }

    @Override // ga0.g
    public byte[] a() {
        return new byte[0];
    }
}

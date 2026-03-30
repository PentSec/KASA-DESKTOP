package ga0;

import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeInterface$MessageAttributeType;
import com.tplink.libtpp2pstun.libs.stun.util.UtilityException;

/* JADX INFO: compiled from: Username.java */
/* JADX INFO: loaded from: classes6.dex */
public class n extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f76511c;

    public n() {
        super(MessageAttributeInterface$MessageAttributeType.Username);
    }

    public static n h(byte[] data) {
        n nVar = new n();
        nVar.i(new String(data));
        return nVar;
    }

    @Override // ga0.g
    public byte[] a() throws UtilityException {
        int length = this.f76511c.length();
        int i11 = length % 4;
        if (i11 != 0) {
            length += 4 - i11;
        }
        int i12 = length + 4;
        byte[] bArr = new byte[i12];
        System.arraycopy(com.tplink.libtpp2pstun.libs.stun.util.b.c(g.g(this.f76505a)), 0, bArr, 0, 2);
        System.arraycopy(com.tplink.libtpp2pstun.libs.stun.util.b.c(i12 - 4), 0, bArr, 2, 2);
        byte[] bytes = this.f76511c.getBytes();
        System.arraycopy(bytes, 0, bArr, 4, bytes.length);
        return bArr;
    }

    public void i(String username) {
        this.f76511c = username;
    }
}

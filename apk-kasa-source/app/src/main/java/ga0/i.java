package ga0;

import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeInterface$MessageAttributeType;
import com.tplink.libtpp2pstun.libs.stun.util.UtilityException;

/* JADX INFO: compiled from: Password.java */
/* JADX INFO: loaded from: classes6.dex */
public class i extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f76506c;

    public i() {
        super(MessageAttributeInterface$MessageAttributeType.Password);
    }

    public static i h(byte[] data) {
        i iVar = new i();
        iVar.i(new String(data));
        return iVar;
    }

    @Override // ga0.g
    public byte[] a() throws UtilityException {
        int length = this.f76506c.length();
        int i11 = length % 4;
        if (i11 != 0) {
            length += 4 - i11;
        }
        int i12 = length + 4;
        byte[] bArr = new byte[i12];
        System.arraycopy(com.tplink.libtpp2pstun.libs.stun.util.b.c(g.g(this.f76505a)), 0, bArr, 0, 2);
        System.arraycopy(com.tplink.libtpp2pstun.libs.stun.util.b.c(i12 - 4), 0, bArr, 2, 2);
        byte[] bytes = this.f76506c.getBytes();
        System.arraycopy(bytes, 0, bArr, 4, bytes.length);
        return bArr;
    }

    public void i(String password) {
        this.f76506c = password;
    }
}

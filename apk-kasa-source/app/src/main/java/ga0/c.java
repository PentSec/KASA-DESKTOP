package ga0;

import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeInterface$MessageAttributeType;
import com.tplink.libtpp2pstun.libs.stun.util.UtilityException;

/* JADX INFO: compiled from: Dummy.java */
/* JADX INFO: loaded from: classes6.dex */
public class c extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f76498c;

    public c() {
        super(MessageAttributeInterface$MessageAttributeType.Dummy);
    }

    public static c h(byte[] data) {
        c cVar = new c();
        cVar.i(data.length);
        return cVar;
    }

    @Override // ga0.g
    public byte[] a() throws UtilityException {
        byte[] bArr = new byte[this.f76498c + 4];
        System.arraycopy(com.tplink.libtpp2pstun.libs.stun.util.b.c(g.g(this.f76505a)), 0, bArr, 0, 2);
        System.arraycopy(com.tplink.libtpp2pstun.libs.stun.util.b.c(this.f76498c), 0, bArr, 2, 2);
        return bArr;
    }

    public void i(int length) {
        this.f76498c = length;
    }
}

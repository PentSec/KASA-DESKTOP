package ga0;

import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeInterface$MessageAttributeType;
import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeParsingException;
import com.tplink.libtpp2pstun.libs.stun.util.UtilityException;

/* JADX INFO: compiled from: ChangeRequest.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f76495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f76496d;

    public a() {
        super(MessageAttributeInterface$MessageAttributeType.ChangeRequest);
        this.f76495c = false;
        this.f76496d = false;
    }

    public static a h(byte[] data) throws MessageAttributeParsingException {
        try {
            if (data.length < 4) {
                throw new MessageAttributeParsingException("Data array too short");
            }
            a aVar = new a();
            int iD = com.tplink.libtpp2pstun.libs.stun.util.b.d(data[3]);
            if (iD != 0) {
                if (iD == 2) {
                    aVar.j();
                } else if (iD == 4) {
                    aVar.i();
                } else {
                    if (iD != 6) {
                        throw new MessageAttributeParsingException("Status parsing error");
                    }
                    aVar.i();
                    aVar.j();
                }
            }
            return aVar;
        } catch (UtilityException unused) {
            throw new MessageAttributeParsingException("Parsing error");
        }
    }

    @Override // ga0.g
    public byte[] a() throws UtilityException {
        byte[] bArr = new byte[8];
        System.arraycopy(com.tplink.libtpp2pstun.libs.stun.util.b.c(g.g(this.f76505a)), 0, bArr, 0, 2);
        System.arraycopy(com.tplink.libtpp2pstun.libs.stun.util.b.c(4), 0, bArr, 2, 2);
        if (this.f76495c) {
            bArr[7] = com.tplink.libtpp2pstun.libs.stun.util.b.b(4);
        }
        if (this.f76496d) {
            bArr[7] = com.tplink.libtpp2pstun.libs.stun.util.b.b(2);
        }
        if (this.f76495c && this.f76496d) {
            bArr[7] = com.tplink.libtpp2pstun.libs.stun.util.b.b(6);
        }
        return bArr;
    }

    public void i() {
        this.f76495c = true;
    }

    public void j() {
        this.f76496d = true;
    }
}

package ga0;

import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeException;
import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeInterface$MessageAttributeType;
import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeParsingException;
import com.tplink.libtpp2pstun.libs.stun.util.UtilityException;

/* JADX INFO: compiled from: MappedResponseChangedSourceAddressReflectedFrom.java */
/* JADX INFO: loaded from: classes6.dex */
public class f extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f76502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    com.tplink.libtpp2pstun.libs.stun.util.a f76503d;

    public f(MessageAttributeInterface$MessageAttributeType type) {
        super(type);
    }

    protected static f j(f ma2, byte[] data) throws MessageAttributeParsingException {
        try {
            if (data.length < 8) {
                throw new MessageAttributeParsingException("Data array too short");
            }
            int iD = com.tplink.libtpp2pstun.libs.stun.util.b.d(data[1]);
            if (iD == 1) {
                byte[] bArr = new byte[2];
                System.arraycopy(data, 2, bArr, 0, 2);
                ma2.l(com.tplink.libtpp2pstun.libs.stun.util.b.e(bArr));
                ma2.k(new com.tplink.libtpp2pstun.libs.stun.util.a(com.tplink.libtpp2pstun.libs.stun.util.b.d(data[4]), com.tplink.libtpp2pstun.libs.stun.util.b.d(data[5]), com.tplink.libtpp2pstun.libs.stun.util.b.d(data[6]), com.tplink.libtpp2pstun.libs.stun.util.b.d(data[7])));
                return ma2;
            }
            throw new MessageAttributeParsingException("Family " + iD + " is not supported");
        } catch (MessageAttributeException unused) {
            throw new MessageAttributeParsingException("Port parsing error");
        } catch (UtilityException unused2) {
            throw new MessageAttributeParsingException("Parsing error");
        }
    }

    @Override // ga0.g
    public byte[] a() throws UtilityException {
        byte[] bArr = new byte[12];
        System.arraycopy(com.tplink.libtpp2pstun.libs.stun.util.b.c(g.g(this.f76505a)), 0, bArr, 0, 2);
        System.arraycopy(com.tplink.libtpp2pstun.libs.stun.util.b.c(8), 0, bArr, 2, 2);
        bArr[5] = com.tplink.libtpp2pstun.libs.stun.util.b.b(1);
        System.arraycopy(com.tplink.libtpp2pstun.libs.stun.util.b.c(this.f76502c), 0, bArr, 6, 2);
        System.arraycopy(this.f76503d.a(), 0, bArr, 8, 4);
        return bArr;
    }

    public com.tplink.libtpp2pstun.libs.stun.util.a h() {
        return this.f76503d;
    }

    public int i() {
        return this.f76502c;
    }

    public void k(com.tplink.libtpp2pstun.libs.stun.util.a address) {
        this.f76503d = address;
    }

    public void l(int port) throws MessageAttributeException {
        if (port <= 65536 && port >= 0) {
            this.f76502c = port;
            return;
        }
        throw new MessageAttributeException("Port value " + port + " out of range.");
    }

    public String toString() {
        return "Address " + this.f76503d.toString() + ", Port " + this.f76502c;
    }
}

package ga0;

import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeException;
import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeInterface$MessageAttributeType;
import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeParsingException;
import com.tplink.libtpp2pstun.libs.stun.util.UtilityException;

/* JADX INFO: compiled from: ErrorCode.java */
/* JADX INFO: loaded from: classes6.dex */
public class d extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f76499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f76500d;

    public d() {
        super(MessageAttributeInterface$MessageAttributeType.ErrorCode);
    }

    public static d j(byte[] data) throws MessageAttributeParsingException {
        try {
            if (data.length < 4) {
                throw new MessageAttributeParsingException("Data array too short");
            }
            int iD = com.tplink.libtpp2pstun.libs.stun.util.b.d(data[2]);
            if (iD < 1 || iD > 6) {
                throw new MessageAttributeParsingException("Class parsing error");
            }
            int iD2 = com.tplink.libtpp2pstun.libs.stun.util.b.d(data[3]);
            if (iD2 < 0 || iD2 > 99) {
                throw new MessageAttributeParsingException("Number parsing error");
            }
            int i11 = (iD * 100) + iD2;
            d dVar = new d();
            dVar.k(i11);
            return dVar;
        } catch (MessageAttributeException unused) {
            throw new MessageAttributeParsingException("Parsing error");
        } catch (UtilityException unused2) {
            throw new MessageAttributeParsingException("Parsing error");
        }
    }

    @Override // ga0.g
    public byte[] a() throws UtilityException {
        int length = this.f76500d.length();
        int i11 = length % 4;
        if (i11 != 0) {
            length += 4 - i11;
        }
        int i12 = length + 4;
        byte[] bArr = new byte[i12];
        System.arraycopy(com.tplink.libtpp2pstun.libs.stun.util.b.c(g.g(this.f76505a)), 0, bArr, 0, 2);
        System.arraycopy(com.tplink.libtpp2pstun.libs.stun.util.b.c(i12 - 4), 0, bArr, 2, 2);
        bArr[6] = com.tplink.libtpp2pstun.libs.stun.util.b.b((int) Math.floor(((double) this.f76499c) / 100.0d));
        bArr[7] = com.tplink.libtpp2pstun.libs.stun.util.b.b(this.f76499c % 100);
        byte[] bytes = this.f76500d.getBytes();
        System.arraycopy(bytes, 0, bArr, 8, bytes.length);
        return bArr;
    }

    public String h() {
        return this.f76500d;
    }

    public int i() {
        return this.f76499c;
    }

    public void k(int responseCode) throws MessageAttributeException {
        if (responseCode == 400) {
            this.f76500d = "Bad Request";
        } else if (responseCode == 401) {
            this.f76500d = "Unauthorized";
        } else if (responseCode == 420) {
            this.f76500d = "Unkown Attribute";
        } else if (responseCode == 500) {
            this.f76500d = "Server Error";
        } else if (responseCode != 600) {
            switch (responseCode) {
                case 430:
                    this.f76500d = "Stale Credentials";
                    break;
                case 431:
                    this.f76500d = "Integrity Check Failure";
                    break;
                case 432:
                    this.f76500d = "Missing Username";
                    break;
                case 433:
                    this.f76500d = "Use TLS";
                    break;
                default:
                    throw new MessageAttributeException("Response Code is not valid");
            }
        } else {
            this.f76500d = "Global Failure";
        }
        this.f76499c = responseCode;
    }
}

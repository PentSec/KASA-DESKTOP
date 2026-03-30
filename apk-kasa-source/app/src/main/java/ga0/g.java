package ga0;

import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeInterface$MessageAttributeType;
import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeParsingException;
import com.tplink.libtpp2pstun.libs.stun.attribute.UnknownMessageAttributeException;
import com.tplink.libtpp2pstun.libs.stun.util.UtilityException;

/* JADX INFO: compiled from: MessageAttribute.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f76504b = "g";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    MessageAttributeInterface$MessageAttributeType f76505a;

    public g() {
    }

    public static MessageAttributeInterface$MessageAttributeType d(long type) {
        if (type == 1) {
            return MessageAttributeInterface$MessageAttributeType.MappedAddress;
        }
        if (type == 2) {
            return MessageAttributeInterface$MessageAttributeType.ResponseAddress;
        }
        if (type == 3) {
            return MessageAttributeInterface$MessageAttributeType.ChangeRequest;
        }
        if (type == 4) {
            return MessageAttributeInterface$MessageAttributeType.SourceAddress;
        }
        if (type == 5) {
            return MessageAttributeInterface$MessageAttributeType.ChangedAddress;
        }
        if (type == 6) {
            return MessageAttributeInterface$MessageAttributeType.Username;
        }
        if (type == 7) {
            return MessageAttributeInterface$MessageAttributeType.Password;
        }
        if (type == 8) {
            return MessageAttributeInterface$MessageAttributeType.MessageIntegrity;
        }
        if (type == 9) {
            return MessageAttributeInterface$MessageAttributeType.ErrorCode;
        }
        if (type == 10) {
            return MessageAttributeInterface$MessageAttributeType.UnknownAttribute;
        }
        if (type == 11) {
            return MessageAttributeInterface$MessageAttributeType.ReflectedFrom;
        }
        if (type == 0) {
            return MessageAttributeInterface$MessageAttributeType.Dummy;
        }
        return null;
    }

    public static g e(byte[] data) throws MessageAttributeParsingException {
        try {
            byte[] bArr = new byte[2];
            System.arraycopy(data, 0, bArr, 0, 2);
            int iE = com.tplink.libtpp2pstun.libs.stun.util.b.e(bArr);
            byte[] bArr2 = new byte[2];
            System.arraycopy(data, 2, bArr2, 0, 2);
            int iE2 = com.tplink.libtpp2pstun.libs.stun.util.b.e(bArr2);
            byte[] bArr3 = new byte[iE2];
            System.arraycopy(data, 4, bArr3, 0, iE2);
            switch (iE) {
                case 1:
                    return e.m(bArr3);
                case 2:
                    return k.m(bArr3);
                case 3:
                    return a.h(bArr3);
                case 4:
                    return l.m(bArr3);
                case 5:
                    return b.m(bArr3);
                case 6:
                    return n.h(bArr3);
                case 7:
                    return i.h(bArr3);
                case 8:
                    return h.h(bArr3);
                case 9:
                    return d.j(bArr3);
                case 10:
                    return m.i(bArr3);
                case 11:
                    return j.m(bArr3);
                default:
                    if (iE <= 32767) {
                        throw new UnknownMessageAttributeException("Unkown mandatory message attribute", d(iE));
                    }
                    v70.d.c(f76504b, "MessageAttribute with type " + iE + " unkown.");
                    return c.h(bArr3);
            }
        } catch (UtilityException unused) {
            throw new MessageAttributeParsingException("Parsing error");
        }
    }

    public static int g(MessageAttributeInterface$MessageAttributeType type) {
        if (type == MessageAttributeInterface$MessageAttributeType.MappedAddress) {
            return 1;
        }
        if (type == MessageAttributeInterface$MessageAttributeType.ResponseAddress) {
            return 2;
        }
        if (type == MessageAttributeInterface$MessageAttributeType.ChangeRequest) {
            return 3;
        }
        if (type == MessageAttributeInterface$MessageAttributeType.SourceAddress) {
            return 4;
        }
        if (type == MessageAttributeInterface$MessageAttributeType.ChangedAddress) {
            return 5;
        }
        if (type == MessageAttributeInterface$MessageAttributeType.Username) {
            return 6;
        }
        if (type == MessageAttributeInterface$MessageAttributeType.Password) {
            return 7;
        }
        if (type == MessageAttributeInterface$MessageAttributeType.MessageIntegrity) {
            return 8;
        }
        if (type == MessageAttributeInterface$MessageAttributeType.ErrorCode) {
            return 9;
        }
        if (type == MessageAttributeInterface$MessageAttributeType.UnknownAttribute) {
            return 10;
        }
        if (type == MessageAttributeInterface$MessageAttributeType.ReflectedFrom) {
            return 11;
        }
        return type == MessageAttributeInterface$MessageAttributeType.Dummy ? 0 : -1;
    }

    public abstract byte[] a() throws UtilityException;

    public int b() throws UtilityException {
        return a().length;
    }

    public MessageAttributeInterface$MessageAttributeType c() {
        return this.f76505a;
    }

    public void f(MessageAttributeInterface$MessageAttributeType type) {
        this.f76505a = type;
    }

    public g(MessageAttributeInterface$MessageAttributeType type) {
        f(type);
    }
}

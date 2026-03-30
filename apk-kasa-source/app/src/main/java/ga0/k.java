package ga0;

import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeInterface$MessageAttributeType;
import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeParsingException;

/* JADX INFO: compiled from: ResponseAddress.java */
/* JADX INFO: loaded from: classes6.dex */
public class k extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f76508e = "k";

    public k() {
        super(MessageAttributeInterface$MessageAttributeType.ResponseAddress);
    }

    public static g m(byte[] data) throws MessageAttributeParsingException {
        k kVar = new k();
        f.j(kVar, data);
        v70.d.c(f76508e, "Message Attribute: Response Address parsed: " + kVar.toString() + ".");
        return kVar;
    }
}

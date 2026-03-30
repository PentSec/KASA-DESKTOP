package ga0;

import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeInterface$MessageAttributeType;
import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeParsingException;

/* JADX INFO: compiled from: ChangedAddress.java */
/* JADX INFO: loaded from: classes6.dex */
public class b extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f76497e = "b";

    public b() {
        super(MessageAttributeInterface$MessageAttributeType.ChangedAddress);
    }

    public static g m(byte[] data) throws MessageAttributeParsingException {
        b bVar = new b();
        f.j(bVar, data);
        v70.d.c(f76497e, "Message Attribute: Changed Address parsed: " + bVar.toString() + ".");
        return bVar;
    }
}

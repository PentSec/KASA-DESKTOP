package ga0;

import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeInterface$MessageAttributeType;
import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeParsingException;

/* JADX INFO: compiled from: MappedAddress.java */
/* JADX INFO: loaded from: classes6.dex */
public class e extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f76501e = "e";

    public e() {
        super(MessageAttributeInterface$MessageAttributeType.MappedAddress);
    }

    public static g m(byte[] data) throws MessageAttributeParsingException {
        e eVar = new e();
        f.j(eVar, data);
        v70.d.c(f76501e, "Message Attribute: Mapped Address parsed: " + eVar.toString() + ".");
        return eVar;
    }
}

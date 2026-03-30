package ga0;

import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeInterface$MessageAttributeType;
import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeParsingException;

/* JADX INFO: compiled from: SourceAddress.java */
/* JADX INFO: loaded from: classes6.dex */
public class l extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f76509e = b.class.getSimpleName();

    public l() {
        super(MessageAttributeInterface$MessageAttributeType.SourceAddress);
    }

    public static g m(byte[] data) throws MessageAttributeParsingException {
        l lVar = new l();
        f.j(lVar, data);
        v70.d.c(f76509e, "Message Attribute: Source Address parsed: " + lVar.toString() + ".");
        return lVar;
    }
}

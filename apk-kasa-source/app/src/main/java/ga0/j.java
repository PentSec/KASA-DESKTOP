package ga0;

import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeInterface$MessageAttributeType;
import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeParsingException;

/* JADX INFO: compiled from: ReflectedFrom.java */
/* JADX INFO: loaded from: classes6.dex */
public class j extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f76507e = "j";

    public j() {
        super(MessageAttributeInterface$MessageAttributeType.ReflectedFrom);
    }

    public static j m(byte[] data) throws MessageAttributeParsingException {
        j jVar = new j();
        f.j(jVar, data);
        v70.d.c(f76507e, "Message Attribute: ReflectedFrom parsed: " + jVar.toString() + ".");
        return jVar;
    }
}

package ga0;

import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeInterface$MessageAttributeType;
import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeParsingException;
import com.tplink.libtpp2pstun.libs.stun.util.UtilityException;
import java.util.Iterator;
import java.util.Vector;

/* JADX INFO: compiled from: UnknownAttribute.java */
/* JADX INFO: loaded from: classes6.dex */
public class m extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Vector<MessageAttributeInterface$MessageAttributeType> f76510c;

    public m() {
        super(MessageAttributeInterface$MessageAttributeType.UnknownAttribute);
        this.f76510c = new Vector<>();
    }

    public static m i(byte[] data) throws MessageAttributeParsingException {
        try {
            m mVar = new m();
            if (data.length % 4 != 0) {
                throw new MessageAttributeParsingException("Data array too short");
            }
            for (int i11 = 0; i11 < data.length; i11 += 4) {
                byte[] bArr = new byte[4];
                System.arraycopy(data, i11, bArr, 0, 4);
                mVar.h(g.d(com.tplink.libtpp2pstun.libs.stun.util.b.a(bArr)));
            }
            return mVar;
        } catch (UtilityException unused) {
            throw new MessageAttributeParsingException("Parsing error");
        }
    }

    @Override // ga0.g
    public byte[] a() throws UtilityException {
        int size = ((this.f76510c.size() % 2 == 1 ? this.f76510c.size() + 1 : this.f76510c.size()) * 2) + 4;
        byte[] bArr = new byte[size];
        System.arraycopy(com.tplink.libtpp2pstun.libs.stun.util.b.c(g.g(this.f76505a)), 0, bArr, 0, 2);
        System.arraycopy(com.tplink.libtpp2pstun.libs.stun.util.b.c(size - 4), 0, bArr, 2, 2);
        Iterator<MessageAttributeInterface$MessageAttributeType> it = this.f76510c.iterator();
        while (it.hasNext()) {
            System.arraycopy(com.tplink.libtpp2pstun.libs.stun.util.b.c(g.g(it.next())), 0, bArr, 4, 2);
        }
        if (this.f76510c.size() % 2 == 1) {
            System.arraycopy(com.tplink.libtpp2pstun.libs.stun.util.b.c(g.g(this.f76510c.elementAt(1))), 0, bArr, 4, 2);
        }
        return bArr;
    }

    public void h(MessageAttributeInterface$MessageAttributeType attribute) {
        this.f76510c.add(attribute);
    }
}

package ha0;

import androidx.core.view.InputDeviceCompat;
import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeInterface$MessageAttributeType;
import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeParsingException;
import com.tplink.libtpp2pstun.libs.stun.header.MessageHeaderInterface$MessageHeaderType;
import com.tplink.libtpp2pstun.libs.stun.header.MessageHeaderParsingException;
import com.tplink.libtpp2pstun.libs.stun.util.UtilityException;
import com.tplink.libtpp2pstun.libs.stun.util.b;
import ga0.g;
import java.util.Iterator;
import java.util.TreeMap;
import v70.d;

/* JADX INFO: compiled from: MessageHeader.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f77124d = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    MessageHeaderInterface$MessageHeaderType f77125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    byte[] f77126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    TreeMap<MessageAttributeInterface$MessageAttributeType, g> f77127c;

    public a() {
        this.f77126b = new byte[16];
        this.f77127c = new TreeMap<>();
    }

    public static a h(byte[] data) throws MessageHeaderParsingException {
        try {
            a aVar = new a();
            byte[] bArr = new byte[2];
            System.arraycopy(data, 0, bArr, 0, 2);
            int iE = b.e(bArr);
            if (iE == 1) {
                aVar.i(MessageHeaderInterface$MessageHeaderType.BindingRequest);
                d.c(f77124d, "Binding Request received.");
            } else if (iE == 2) {
                aVar.i(MessageHeaderInterface$MessageHeaderType.SharedSecretRequest);
                d.c(f77124d, "Shared Secret Request received.");
            } else if (iE == 257) {
                aVar.i(MessageHeaderInterface$MessageHeaderType.BindingResponse);
                d.c(f77124d, "Binding Response received.");
            } else if (iE == 258) {
                aVar.i(MessageHeaderInterface$MessageHeaderType.SharedSecretResponse);
                d.c(f77124d, "Shared Secret Response received.");
            } else if (iE == 273) {
                aVar.i(MessageHeaderInterface$MessageHeaderType.BindingErrorResponse);
                d.c(f77124d, "Binding Error Response received.");
            } else if (iE == 274) {
                aVar.i(MessageHeaderInterface$MessageHeaderType.SharedSecretErrorResponse);
                d.c(f77124d, "Shared Secret Error Response received.");
            }
            return aVar;
        } catch (UtilityException unused) {
            throw new MessageHeaderParsingException("Parsing error");
        }
    }

    public static int j(MessageHeaderInterface$MessageHeaderType type) {
        if (type == MessageHeaderInterface$MessageHeaderType.BindingRequest) {
            return 1;
        }
        if (type == MessageHeaderInterface$MessageHeaderType.BindingResponse) {
            return InputDeviceCompat.SOURCE_KEYBOARD;
        }
        if (type == MessageHeaderInterface$MessageHeaderType.BindingErrorResponse) {
            return 273;
        }
        if (type == MessageHeaderInterface$MessageHeaderType.SharedSecretRequest) {
            return 2;
        }
        if (type == MessageHeaderInterface$MessageHeaderType.SharedSecretResponse) {
            return 258;
        }
        return type == MessageHeaderInterface$MessageHeaderType.SharedSecretErrorResponse ? 274 : -1;
    }

    public void a(g attri) {
        this.f77127c.put(attri.c(), attri);
    }

    public boolean b(a header) {
        byte[] bArrF = header.f();
        if (bArrF.length != 16) {
            return false;
        }
        byte b11 = bArrF[0];
        byte[] bArr = this.f77126b;
        return b11 == bArr[0] && bArrF[1] == bArr[1] && bArrF[2] == bArr[2] && bArrF[3] == bArr[3] && bArrF[4] == bArr[4] && bArrF[5] == bArr[5] && bArrF[6] == bArr[6] && bArrF[7] == bArr[7] && bArrF[8] == bArr[8] && bArrF[9] == bArr[9] && bArrF[10] == bArr[10] && bArrF[11] == bArr[11] && bArrF[12] == bArr[12] && bArrF[13] == bArr[13] && bArrF[14] == bArr[14] && bArrF[15] == bArr[15];
    }

    public void c() throws UtilityException {
        System.arraycopy(b.c((int) (Math.random() * 65536.0d)), 0, this.f77126b, 0, 2);
        System.arraycopy(b.c((int) (Math.random() * 65536.0d)), 0, this.f77126b, 2, 2);
        System.arraycopy(b.c((int) (Math.random() * 65536.0d)), 0, this.f77126b, 4, 2);
        System.arraycopy(b.c((int) (Math.random() * 65536.0d)), 0, this.f77126b, 6, 2);
        System.arraycopy(b.c((int) (Math.random() * 65536.0d)), 0, this.f77126b, 8, 2);
        System.arraycopy(b.c((int) (Math.random() * 65536.0d)), 0, this.f77126b, 10, 2);
        System.arraycopy(b.c((int) (Math.random() * 65536.0d)), 0, this.f77126b, 12, 2);
        System.arraycopy(b.c((int) (Math.random() * 65536.0d)), 0, this.f77126b, 14, 2);
    }

    public byte[] d() throws UtilityException {
        Iterator<MessageAttributeInterface$MessageAttributeType> it = this.f77127c.keySet().iterator();
        int iB = 20;
        int iB2 = 20;
        while (it.hasNext()) {
            iB2 += this.f77127c.get(it.next()).b();
        }
        byte[] bArr = new byte[iB2];
        System.arraycopy(b.c(j(this.f77125a)), 0, bArr, 0, 2);
        System.arraycopy(b.c(iB2 - 20), 0, bArr, 2, 2);
        System.arraycopy(this.f77126b, 0, bArr, 4, 16);
        Iterator<MessageAttributeInterface$MessageAttributeType> it2 = this.f77127c.keySet().iterator();
        while (it2.hasNext()) {
            g gVar = this.f77127c.get(it2.next());
            System.arraycopy(gVar.a(), 0, bArr, iB, gVar.b());
            iB += gVar.b();
        }
        return bArr;
    }

    public g e(MessageAttributeInterface$MessageAttributeType type) {
        return this.f77127c.get(type);
    }

    public byte[] f() {
        byte[] bArr = this.f77126b;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public void g(byte[] data) throws MessageAttributeParsingException, UtilityException {
        byte[] bArr = new byte[2];
        System.arraycopy(data, 2, bArr, 0, 2);
        int iE = b.e(bArr);
        System.arraycopy(data, 4, this.f77126b, 0, 16);
        int iB = 20;
        while (iE > 0) {
            byte[] bArr2 = new byte[iE];
            System.arraycopy(data, iB, bArr2, 0, iE);
            g gVarE = g.e(bArr2);
            a(gVarE);
            iE -= gVarE.b();
            iB += gVarE.b();
        }
    }

    public void i(MessageHeaderInterface$MessageHeaderType type) {
        this.f77125a = type;
    }

    public a(MessageHeaderInterface$MessageHeaderType type) {
        this.f77126b = new byte[16];
        this.f77127c = new TreeMap<>();
        i(type);
    }
}

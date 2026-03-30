package zi0;

import gj0.m;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import org.bouncycastle.jce.interfaces.GOST3410PrivateKey;
import org.bouncycastle.jce.interfaces.GOST3410PublicKey;
import vi0.d0;
import vi0.e0;
import vi0.f0;

/* JADX INFO: loaded from: classes8.dex */
public class d {
    public static vi0.b a(PrivateKey privateKey) throws InvalidKeyException {
        if (!(privateKey instanceof GOST3410PrivateKey)) {
            throw new InvalidKeyException("can't identify GOST3410 private key.");
        }
        GOST3410PrivateKey gOST3410PrivateKey = (GOST3410PrivateKey) privateKey;
        m mVarA = gOST3410PrivateKey.getParameters().a();
        return new e0(gOST3410PrivateKey.getX(), new d0(mVarA.b(), mVarA.c(), mVarA.a()));
    }

    public static vi0.b b(PublicKey publicKey) throws InvalidKeyException {
        if (publicKey instanceof GOST3410PublicKey) {
            GOST3410PublicKey gOST3410PublicKey = (GOST3410PublicKey) publicKey;
            m mVarA = gOST3410PublicKey.getParameters().a();
            return new f0(gOST3410PublicKey.getY(), new d0(mVarA.b(), mVarA.c(), mVarA.a()));
        }
        throw new InvalidKeyException("can't identify GOST3410 public key: " + publicKey.getClass().getName());
    }
}

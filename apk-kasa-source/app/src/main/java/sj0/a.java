package sj0;

import hk0.c;
import java.io.IOException;
import java.io.OutputStream;
import java.security.GeneralSecurityException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.List;
import org.bouncycastle.asn1.e;
import org.bouncycastle.asn1.l0;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.z0;
import org.bouncycastle.jcajce.CompositePrivateKey;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.RuntimeOperatorException;
import rj0.d;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SecureRandom f89072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f89073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ii0.a f89074d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private sj0.b f89071a = new sj0.b(new dj0.b());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AlgorithmParameterSpec f89075e = null;

    /* JADX INFO: renamed from: sj0.a$a, reason: collision with other inner class name */
    class C0727a implements rj0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private OutputStream f89076a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Signature f89077b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ii0.a f89078c;

        C0727a(Signature signature, ii0.a aVar) {
            this.f89077b = signature;
            this.f89078c = aVar;
            this.f89076a = yi0.a.a(signature);
        }

        @Override // rj0.a
        public ii0.a a() {
            return this.f89078c;
        }

        @Override // rj0.a
        public OutputStream getOutputStream() {
            return this.f89076a;
        }

        @Override // rj0.a
        public byte[] getSignature() {
            try {
                return this.f89077b.sign();
            } catch (SignatureException e11) {
                throw new RuntimeOperatorException("exception obtaining signature: " + e11.getMessage(), e11);
            }
        }
    }

    class b implements rj0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        OutputStream f89080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ OutputStream f89081b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Signature[] f89082c;

        b(OutputStream outputStream, Signature[] signatureArr) {
            this.f89081b = outputStream;
            this.f89082c = signatureArr;
            this.f89080a = outputStream;
        }

        @Override // rj0.a
        public ii0.a a() {
            return a.this.f89074d;
        }

        @Override // rj0.a
        public OutputStream getOutputStream() {
            return this.f89080a;
        }

        @Override // rj0.a
        public byte[] getSignature() {
            try {
                e eVar = new e();
                for (int i11 = 0; i11 != this.f89082c.length; i11++) {
                    eVar.a(new l0(this.f89082c[i11].sign()));
                }
                return new z0(eVar).f("DER");
            } catch (IOException e11) {
                throw new RuntimeOperatorException("exception encoding signature: " + e11.getMessage(), e11);
            } catch (SignatureException e12) {
                throw new RuntimeOperatorException("exception obtaining signature: " + e12.getMessage(), e12);
            }
        }
    }

    public a(String str) {
        this.f89073c = str;
        this.f89074d = new d().b(str);
    }

    private rj0.a c(CompositePrivateKey compositePrivateKey) throws OperatorCreationException {
        try {
            List privateKeys = compositePrivateKey.getPrivateKeys();
            q qVarN = q.n(this.f89074d.j());
            int size = qVarN.size();
            Signature[] signatureArr = new Signature[size];
            for (int i11 = 0; i11 != qVarN.size(); i11++) {
                Signature signatureB = this.f89071a.b(ii0.a.h(qVarN.q(i11)));
                signatureArr[i11] = signatureB;
                if (this.f89072b != null) {
                    signatureB.initSign((PrivateKey) privateKeys.get(i11), this.f89072b);
                } else {
                    signatureB.initSign((PrivateKey) privateKeys.get(i11));
                }
            }
            OutputStream outputStreamA = yi0.a.a(signatureArr[0]);
            int i12 = 1;
            while (i12 != size) {
                c cVar = new c(outputStreamA, yi0.a.a(signatureArr[i12]));
                i12++;
                outputStreamA = cVar;
            }
            return new b(outputStreamA, signatureArr);
        } catch (GeneralSecurityException e11) {
            throw new OperatorCreationException("cannot create signer: " + e11.getMessage(), e11);
        }
    }

    public rj0.a b(PrivateKey privateKey) throws OperatorCreationException {
        if (privateKey instanceof CompositePrivateKey) {
            return c((CompositePrivateKey) privateKey);
        }
        try {
            Signature signatureB = this.f89071a.b(this.f89074d);
            ii0.a aVar = this.f89074d;
            SecureRandom secureRandom = this.f89072b;
            if (secureRandom != null) {
                signatureB.initSign(privateKey, secureRandom);
            } else {
                signatureB.initSign(privateKey);
            }
            return new C0727a(signatureB, aVar);
        } catch (GeneralSecurityException e11) {
            throw new OperatorCreationException("cannot create signer: " + e11.getMessage(), e11);
        }
    }
}

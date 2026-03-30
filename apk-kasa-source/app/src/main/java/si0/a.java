package si0;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;

/* JADX INFO: loaded from: classes8.dex */
public interface a {
    void a(boolean z11, org.bouncycastle.crypto.e eVar) throws IllegalArgumentException;

    int b(int i11);

    int c(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws DataLengthException;

    int doFinal(byte[] bArr, int i11) throws InvalidCipherTextException, IllegalStateException;
}

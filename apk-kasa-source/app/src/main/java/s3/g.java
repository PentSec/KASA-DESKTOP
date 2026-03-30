package s3;

import android.net.Uri;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.util.s0;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.IOException;
import java.net.URLDecoder;

/* JADX INFO: compiled from: DataSchemeDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class g extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private com.google.android.exoplayer2.upstream.b f88621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private byte[] f88622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f88623g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f88624h;

    public g() {
        super(false);
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public long a(com.google.android.exoplayer2.upstream.b dataSpec) throws IOException {
        p(dataSpec);
        this.f88621e = dataSpec;
        Uri uri = dataSpec.f6412a;
        String scheme = uri.getScheme();
        boolean zEquals = "data".equals(scheme);
        String strValueOf = String.valueOf(scheme);
        com.google.android.exoplayer2.util.a.b(zEquals, strValueOf.length() != 0 ? "Unsupported scheme: ".concat(strValueOf) : new String("Unsupported scheme: "));
        String[] strArrI0 = s0.I0(uri.getSchemeSpecificPart(), SSLClient.COMMA);
        if (strArrI0.length != 2) {
            String strValueOf2 = String.valueOf(uri);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 23);
            sb2.append("Unexpected URI format: ");
            sb2.append(strValueOf2);
            throw ParserException.createForMalformedDataOfUnknownType(sb2.toString(), null);
        }
        String str = strArrI0[1];
        if (strArrI0[0].contains(";base64")) {
            try {
                this.f88622f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e11) {
                String strValueOf3 = String.valueOf(str);
                throw ParserException.createForMalformedDataOfUnknownType(strValueOf3.length() != 0 ? "Error while parsing Base64 encoded string: ".concat(strValueOf3) : new String("Error while parsing Base64 encoded string: "), e11);
            }
        } else {
            this.f88622f = s0.g0(URLDecoder.decode(str, com.google.common.base.c.f7129a.name()));
        }
        long j11 = dataSpec.f6418g;
        byte[] bArr = this.f88622f;
        if (j11 > bArr.length) {
            this.f88622f = null;
            throw new DataSourceException(2008);
        }
        int i11 = (int) j11;
        this.f88623g = i11;
        int length = bArr.length - i11;
        this.f88624h = length;
        long j12 = dataSpec.f6419h;
        if (j12 != -1) {
            this.f88624h = (int) Math.min(length, j12);
        }
        q(dataSpec);
        long j13 = dataSpec.f6419h;
        return j13 != -1 ? j13 : this.f88624h;
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void close() {
        if (this.f88622f != null) {
            this.f88622f = null;
            o();
        }
        this.f88621e = null;
    }

    @Override // com.google.android.exoplayer2.upstream.a
    @Nullable
    public Uri getUri() {
        com.google.android.exoplayer2.upstream.b bVar = this.f88621e;
        if (bVar != null) {
            return bVar.f6412a;
        }
        return null;
    }

    @Override // s3.f
    public int read(byte[] buffer, int offset, int length) {
        if (length == 0) {
            return 0;
        }
        int i11 = this.f88624h;
        if (i11 == 0) {
            return -1;
        }
        int iMin = Math.min(length, i11);
        System.arraycopy(s0.j(this.f88622f), this.f88623g, buffer, offset, iMin);
        this.f88623g += iMin;
        this.f88624h -= iMin;
        n(iMin);
        return iMin;
    }
}

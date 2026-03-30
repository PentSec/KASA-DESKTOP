package y2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.icy.IcyInfo;
import com.google.common.base.c;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import v2.e;

/* JADX INFO: compiled from: IcyDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f92990c = Pattern.compile("(.+?)='(.*?)';", 32);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharsetDecoder f92991a = c.f7131c.newDecoder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharsetDecoder f92992b = c.f7130b.newDecoder();

    @Nullable
    private String c(ByteBuffer data) {
        try {
            return this.f92991a.decode(data).toString();
        } catch (CharacterCodingException unused) {
            try {
                String string = this.f92992b.decode(data).toString();
                this.f92992b.reset();
                data.rewind();
                return string;
            } catch (CharacterCodingException unused2) {
                this.f92992b.reset();
                data.rewind();
                return null;
            } catch (Throwable th2) {
                this.f92992b.reset();
                data.rewind();
                throw th2;
            }
        } finally {
            this.f92991a.reset();
            data.rewind();
        }
    }

    @Override // v2.e
    protected Metadata b(v2.c inputBuffer, ByteBuffer buffer) {
        String strC = c(buffer);
        byte[] bArr = new byte[buffer.limit()];
        buffer.get(bArr);
        String str = null;
        if (strC == null) {
            return new Metadata(new IcyInfo(bArr, null, null));
        }
        Matcher matcher = f92990c.matcher(strC);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String strE = com.google.common.base.a.e(strGroup);
                strE.hashCode();
                if (strE.equals("streamurl")) {
                    str2 = strGroup2;
                } else if (strE.equals("streamtitle")) {
                    str = strGroup2;
                }
            }
        }
        return new Metadata(new IcyInfo(bArr, str, str2));
    }
}

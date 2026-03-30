package r2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.s;
import k2.y;

/* JADX INFO: compiled from: TrackEncryptionBox.java */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f87575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f87576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y.a f87577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f87578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final byte[] f87579e;

    public p(boolean isEncrypted, @Nullable String schemeType, int perSampleIvSize, byte[] keyId, int defaultEncryptedBlocks, int defaultClearBlocks, @Nullable byte[] defaultInitializationVector) {
        com.google.android.exoplayer2.util.a.a((defaultInitializationVector == null) ^ (perSampleIvSize == 0));
        this.f87575a = isEncrypted;
        this.f87576b = schemeType;
        this.f87578d = perSampleIvSize;
        this.f87579e = defaultInitializationVector;
        this.f87577c = new y.a(a(schemeType), keyId, defaultEncryptedBlocks, defaultClearBlocks);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static int a(@Nullable String schemeType) {
        if (schemeType == null) {
            return 1;
        }
        byte b11 = -1;
        switch (schemeType.hashCode()) {
            case 3046605:
                if (schemeType.equals("cbc1")) {
                    b11 = 0;
                }
                break;
            case 3046671:
                if (schemeType.equals("cbcs")) {
                    b11 = 1;
                }
                break;
            case 3049879:
                if (schemeType.equals("cenc")) {
                    b11 = 2;
                }
                break;
            case 3049895:
                if (schemeType.equals("cens")) {
                    b11 = 3;
                }
                break;
        }
        switch (b11) {
            case 0:
            case 1:
                return 2;
            default:
                StringBuilder sb2 = new StringBuilder(schemeType.length() + 68);
                sb2.append("Unsupported protection scheme type '");
                sb2.append(schemeType);
                sb2.append("'. Assuming AES-CTR crypto mode.");
                s.h("TrackEncryptionBox", sb2.toString());
            case 2:
            case 3:
                return 1;
        }
    }
}

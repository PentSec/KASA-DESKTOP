package r2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s;
import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: compiled from: PsshAtomUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: compiled from: PsshAtomUtil.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final UUID f87552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f87553b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f87554c;

        public a(UUID uuid, int version, byte[] schemeData) {
            this.f87552a = uuid;
            this.f87553b = version;
            this.f87554c = schemeData;
        }
    }

    public static byte[] a(UUID systemId, @Nullable byte[] data) {
        return b(systemId, null, data);
    }

    public static byte[] b(UUID systemId, @Nullable UUID[] keyIds, @Nullable byte[] data) {
        int length = (data != null ? data.length : 0) + 32;
        if (keyIds != null) {
            length += (keyIds.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(keyIds != null ? 16777216 : 0);
        byteBufferAllocate.putLong(systemId.getMostSignificantBits());
        byteBufferAllocate.putLong(systemId.getLeastSignificantBits());
        if (keyIds != null) {
            byteBufferAllocate.putInt(keyIds.length);
            for (UUID uuid : keyIds) {
                byteBufferAllocate.putLong(uuid.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
            }
        }
        if (data != null && data.length != 0) {
            byteBufferAllocate.putInt(data.length);
            byteBufferAllocate.put(data);
        }
        return byteBufferAllocate.array();
    }

    public static boolean c(byte[] data) {
        return d(data) != null;
    }

    @Nullable
    private static a d(byte[] atom) {
        d0 d0Var = new d0(atom);
        if (d0Var.f() < 32) {
            return null;
        }
        d0Var.P(0);
        if (d0Var.n() != d0Var.a() + 4 || d0Var.n() != 1886614376) {
            return null;
        }
        int iC = r2.a.c(d0Var.n());
        if (iC > 1) {
            StringBuilder sb2 = new StringBuilder(37);
            sb2.append("Unsupported pssh version: ");
            sb2.append(iC);
            s.h("PsshAtomUtil", sb2.toString());
            return null;
        }
        UUID uuid = new UUID(d0Var.w(), d0Var.w());
        if (iC == 1) {
            d0Var.Q(d0Var.H() * 16);
        }
        int iH = d0Var.H();
        if (iH != d0Var.a()) {
            return null;
        }
        byte[] bArr = new byte[iH];
        d0Var.j(bArr, 0, iH);
        return new a(uuid, iC, bArr);
    }

    @Nullable
    public static byte[] e(byte[] atom, UUID uuid) {
        a aVarD = d(atom);
        if (aVarD == null) {
            return null;
        }
        if (uuid.equals(aVarD.f87552a)) {
            return aVarD.f87554c;
        }
        String strValueOf = String.valueOf(uuid);
        String strValueOf2 = String.valueOf(aVarD.f87552a);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 33 + strValueOf2.length());
        sb2.append("UUID mismatch. Expected: ");
        sb2.append(strValueOf);
        sb2.append(", got: ");
        sb2.append(strValueOf2);
        sb2.append(".");
        s.h("PsshAtomUtil", sb2.toString());
        return null;
    }

    @Nullable
    public static UUID f(byte[] atom) {
        a aVarD = d(atom);
        if (aVarD == null) {
            return null;
        }
        return aVarD.f87552a;
    }

    public static int g(byte[] atom) {
        a aVarD = d(atom);
        if (aVarD == null) {
            return -1;
        }
        return aVarD.f87553b;
    }
}

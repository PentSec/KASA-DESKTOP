package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.y;
import com.google.android.exoplayer2.util.s0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: FrameworkMediaDrm.java */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi(18)
public final class c0 implements y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y.c f4515d = new y.c() { // from class: com.google.android.exoplayer2.drm.a0
        @Override // com.google.android.exoplayer2.drm.y.c
        public final y a(UUID uuid) {
            return c0.x(uuid);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UUID f4516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MediaDrm f4517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4518c;

    private c0(UUID uuid) throws UnsupportedSchemeException {
        com.google.android.exoplayer2.util.a.e(uuid);
        com.google.android.exoplayer2.util.a.b(!com.google.android.exoplayer2.i.f4676b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f4516a = uuid;
        MediaDrm mediaDrm = new MediaDrm(r(uuid));
        this.f4517b = mediaDrm;
        this.f4518c = 1;
        if (com.google.android.exoplayer2.i.f4678d.equals(uuid) && y()) {
            t(mediaDrm);
        }
    }

    private static byte[] n(byte[] data) {
        com.google.android.exoplayer2.util.d0 d0Var = new com.google.android.exoplayer2.util.d0(data);
        int iQ = d0Var.q();
        short s11 = d0Var.s();
        short s12 = d0Var.s();
        if (s11 != 1 || s12 != 1) {
            com.google.android.exoplayer2.util.s.f("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return data;
        }
        short s13 = d0Var.s();
        Charset charset = com.google.common.base.c.f7133e;
        String strB = d0Var.B(s13, charset);
        if (strB.contains("<LA_URL>")) {
            return data;
        }
        int iIndexOf = strB.indexOf("</DATA>");
        if (iIndexOf == -1) {
            com.google.android.exoplayer2.util.s.h("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String strSubstring = strB.substring(0, iIndexOf);
        String strSubstring2 = strB.substring(iIndexOf);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strSubstring).length() + 26 + String.valueOf(strSubstring2).length());
        sb2.append(strSubstring);
        sb2.append("<LA_URL>https://x</LA_URL>");
        sb2.append(strSubstring2);
        String string = sb2.toString();
        int i11 = iQ + 52;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i11);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i11);
        byteBufferAllocate.putShort(s11);
        byteBufferAllocate.putShort(s12);
        byteBufferAllocate.putShort((short) (string.length() * 2));
        byteBufferAllocate.put(string.getBytes(charset));
        return byteBufferAllocate.array();
    }

    private static byte[] o(UUID uuid, byte[] requestData) {
        return com.google.android.exoplayer2.i.f4677c.equals(uuid) ? a.a(requestData) : requestData;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static byte[] p(java.util.UUID r3, byte[] r4) {
        /*
            java.util.UUID r0 = com.google.android.exoplayer2.i.f4679e
            boolean r1 = r0.equals(r3)
            if (r1 == 0) goto L18
            byte[] r1 = r2.l.e(r4, r3)
            if (r1 != 0) goto Lf
            goto L10
        Lf:
            r4 = r1
        L10:
            byte[] r4 = n(r4)
            byte[] r4 = r2.l.a(r0, r4)
        L18:
            int r1 = com.google.android.exoplayer2.util.s0.f6669a
            r2 = 23
            if (r1 >= r2) goto L26
            java.util.UUID r1 = com.google.android.exoplayer2.i.f4678d
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L58
        L26:
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L5f
            java.lang.String r0 = "Amazon"
            java.lang.String r1 = com.google.android.exoplayer2.util.s0.f6671c
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L5f
            java.lang.String r0 = com.google.android.exoplayer2.util.s0.f6672d
            java.lang.String r1 = "AFTB"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L58
            java.lang.String r1 = "AFTS"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L58
            java.lang.String r1 = "AFTM"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L58
            java.lang.String r1 = "AFTT"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L5f
        L58:
            byte[] r3 = r2.l.e(r4, r3)
            if (r3 == 0) goto L5f
            return r3
        L5f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.drm.c0.p(java.util.UUID, byte[]):byte[]");
    }

    private static String q(UUID uuid, String mimeType) {
        return (s0.f6669a < 26 && com.google.android.exoplayer2.i.f4677c.equals(uuid) && ("video/mp4".equals(mimeType) || "audio/mp4".equals(mimeType))) ? "cenc" : mimeType;
    }

    private static UUID r(UUID uuid) {
        return (s0.f6669a >= 27 || !com.google.android.exoplayer2.i.f4677c.equals(uuid)) ? uuid : com.google.android.exoplayer2.i.f4676b;
    }

    @SuppressLint({"WrongConstant"})
    private static void t(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    private static DrmInitData.SchemeData v(UUID uuid, List<DrmInitData.SchemeData> schemeDatas) {
        boolean z11;
        if (!com.google.android.exoplayer2.i.f4678d.equals(uuid)) {
            return schemeDatas.get(0);
        }
        if (s0.f6669a >= 28 && schemeDatas.size() > 1) {
            DrmInitData.SchemeData schemeData = schemeDatas.get(0);
            int length = 0;
            for (int i11 = 0; i11 < schemeDatas.size(); i11++) {
                DrmInitData.SchemeData schemeData2 = schemeDatas.get(i11);
                byte[] bArr = (byte[]) com.google.android.exoplayer2.util.a.e(schemeData2.f4512e);
                if (!s0.c(schemeData2.f4511d, schemeData.f4511d) || !s0.c(schemeData2.f4510c, schemeData.f4510c) || !r2.l.c(bArr)) {
                    z11 = false;
                    break;
                }
                length += bArr.length;
            }
            z11 = true;
            if (z11) {
                byte[] bArr2 = new byte[length];
                int i12 = 0;
                for (int i13 = 0; i13 < schemeDatas.size(); i13++) {
                    byte[] bArr3 = (byte[]) com.google.android.exoplayer2.util.a.e(schemeDatas.get(i13).f4512e);
                    int length2 = bArr3.length;
                    System.arraycopy(bArr3, 0, bArr2, i12, length2);
                    i12 += length2;
                }
                return schemeData.a(bArr2);
            }
        }
        for (int i14 = 0; i14 < schemeDatas.size(); i14++) {
            DrmInitData.SchemeData schemeData3 = schemeDatas.get(i14);
            int iG = r2.l.g((byte[]) com.google.android.exoplayer2.util.a.e(schemeData3.f4512e));
            int i15 = s0.f6669a;
            if (i15 < 23 && iG == 0) {
                return schemeData3;
            }
            if (i15 >= 23 && iG == 1) {
                return schemeData3;
            }
        }
        return schemeDatas.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(y.b bVar, MediaDrm mediaDrm, byte[] bArr, int i11, int i12, byte[] bArr2) {
        bVar.a(this, bArr, i11, i12, bArr2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ y x(UUID uuid) {
        try {
            return z(uuid);
        } catch (UnsupportedDrmException unused) {
            String strValueOf = String.valueOf(uuid);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 53);
            sb2.append("Failed to instantiate a FrameworkMediaDrm for uuid: ");
            sb2.append(strValueOf);
            sb2.append(".");
            com.google.android.exoplayer2.util.s.c("FrameworkMediaDrm", sb2.toString());
            return new v();
        }
    }

    private static boolean y() {
        return "ASUS_Z00AD".equals(s0.f6672d);
    }

    public static c0 z(UUID uuid) throws UnsupportedDrmException {
        try {
            return new c0(uuid);
        } catch (UnsupportedSchemeException e11) {
            throw new UnsupportedDrmException(1, e11);
        } catch (Exception e12) {
            throw new UnsupportedDrmException(2, e12);
        }
    }

    @Override // com.google.android.exoplayer2.drm.y
    public Class<z> a() {
        return z.class;
    }

    @Override // com.google.android.exoplayer2.drm.y
    public Map<String, String> b(byte[] sessionId) {
        return this.f4517b.queryKeyStatus(sessionId);
    }

    @Override // com.google.android.exoplayer2.drm.y
    public y.d c() {
        MediaDrm.ProvisionRequest provisionRequest = this.f4517b.getProvisionRequest();
        return new y.d(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // com.google.android.exoplayer2.drm.y
    public byte[] d() throws MediaDrmException {
        return this.f4517b.openSession();
    }

    @Override // com.google.android.exoplayer2.drm.y
    public void e(byte[] sessionId, byte[] keySetId) {
        this.f4517b.restoreKeys(sessionId, keySetId);
    }

    @Override // com.google.android.exoplayer2.drm.y
    public void f(@Nullable final y.b listener) {
        this.f4517b.setOnEventListener(listener == null ? null : new MediaDrm.OnEventListener() { // from class: com.google.android.exoplayer2.drm.b0
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i11, int i12, byte[] bArr2) {
                this.f4513a.w(listener, mediaDrm, bArr, i11, i12, bArr2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.y
    @Nullable
    public byte[] g(byte[] scope, byte[] response) throws DeniedByServerException, NotProvisionedException {
        if (com.google.android.exoplayer2.i.f4677c.equals(this.f4516a)) {
            response = a.b(response);
        }
        return this.f4517b.provideKeyResponse(scope, response);
    }

    @Override // com.google.android.exoplayer2.drm.y
    public void i(byte[] response) throws DeniedByServerException {
        this.f4517b.provideProvisionResponse(response);
    }

    @Override // com.google.android.exoplayer2.drm.y
    public void j(byte[] sessionId) {
        this.f4517b.closeSession(sessionId);
    }

    @Override // com.google.android.exoplayer2.drm.y
    public y.a k(byte[] scope, @Nullable List<DrmInitData.SchemeData> schemeDatas, int keyType, @Nullable HashMap<String, String> optionalParameters) throws NotProvisionedException {
        DrmInitData.SchemeData schemeDataV;
        byte[] bArrP;
        String strQ;
        if (schemeDatas != null) {
            schemeDataV = v(this.f4516a, schemeDatas);
            bArrP = p(this.f4516a, (byte[]) com.google.android.exoplayer2.util.a.e(schemeDataV.f4512e));
            strQ = q(this.f4516a, schemeDataV.f4511d);
        } else {
            schemeDataV = null;
            bArrP = null;
            strQ = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f4517b.getKeyRequest(scope, bArrP, strQ, keyType, optionalParameters);
        byte[] bArrO = o(this.f4516a, keyRequest.getData());
        String defaultUrl = keyRequest.getDefaultUrl();
        if ("https://x".equals(defaultUrl)) {
            defaultUrl = "";
        }
        if (TextUtils.isEmpty(defaultUrl) && schemeDataV != null && !TextUtils.isEmpty(schemeDataV.f4510c)) {
            defaultUrl = schemeDataV.f4510c;
        }
        return new y.a(bArrO, defaultUrl, s0.f6669a >= 23 ? keyRequest.getRequestType() : Integer.MIN_VALUE);
    }

    @Override // com.google.android.exoplayer2.drm.y
    public synchronized void release() {
        int i11 = this.f4518c - 1;
        this.f4518c = i11;
        if (i11 == 0) {
            this.f4517b.release();
        }
    }

    @Override // com.google.android.exoplayer2.drm.y
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public z h(byte[] sessionId) throws MediaCryptoException {
        return new z(r(this.f4516a), sessionId, s0.f6669a < 21 && com.google.android.exoplayer2.i.f4678d.equals(this.f4516a) && "L3".equals(u("securityLevel")));
    }

    public String u(String propertyName) {
        return this.f4517b.getPropertyString(propertyName);
    }
}

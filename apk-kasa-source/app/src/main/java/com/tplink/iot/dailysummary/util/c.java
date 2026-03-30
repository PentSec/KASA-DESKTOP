package com.tplink.iot.dailysummary.util;

/* JADX INFO: compiled from: ThumbnailUrlUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class c {
    /* JADX WARN: Removed duplicated region for block: B:27:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static wo.c a(com.tplink.iot.dailysummary.model.SummaryClipItem r7) {
        /*
            com.tplink.iot.dailysummary.network.bean.common.SummaryImage r0 = r7.getImage()
            if (r0 == 0) goto L19
            com.tplink.iot.dailysummary.network.bean.common.SummaryImage r0 = r7.getImage()
            java.lang.String r0 = r0.getUri()
            if (r0 == 0) goto L19
            com.tplink.iot.dailysummary.network.bean.common.SummaryImage r0 = r7.getImage()
            java.lang.String r0 = r0.getUri()
            goto L1b
        L19:
            java.lang.String r0 = ""
        L1b:
            r3 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r7.getUuid()
            r0.append(r1)
            long r1 = r7.getSplitPoint()
            r0.append(r1)
            java.lang.String r2 = r0.toString()
            com.tplink.iot.dailysummary.network.bean.common.SummaryImage r0 = r7.getImage()
            r1 = 0
            if (r0 == 0) goto L51
            com.tplink.iot.dailysummary.network.bean.common.SummaryImage r0 = r7.getImage()
            com.tplink.libiotcloud.bean.cloudvideo.DecryptionInfo r0 = r0.getDecryptionInfo()
            if (r0 == 0) goto L51
            com.tplink.iot.dailysummary.network.bean.common.SummaryImage r0 = r7.getImage()
            com.tplink.libiotcloud.bean.cloudvideo.DecryptionInfo r0 = r0.getDecryptionInfo()
            java.lang.String r0 = r0.getKey()
            goto L52
        L51:
            r0 = r1
        L52:
            com.tplink.iot.dailysummary.network.bean.common.SummaryImage r4 = r7.getImage()
            if (r4 == 0) goto L6e
            com.tplink.iot.dailysummary.network.bean.common.SummaryImage r4 = r7.getImage()
            com.tplink.libiotcloud.bean.cloudvideo.DecryptionInfo r4 = r4.getDecryptionInfo()
            if (r4 == 0) goto L6e
            com.tplink.iot.dailysummary.network.bean.common.SummaryImage r1 = r7.getImage()
            com.tplink.libiotcloud.bean.cloudvideo.DecryptionInfo r1 = r1.getDecryptionInfo()
            java.lang.String r1 = r1.getIv()
        L6e:
            com.tplink.iot.dailysummary.network.bean.common.SummaryImage r4 = r7.getImage()
            if (r4 == 0) goto L98
            com.tplink.iot.dailysummary.network.bean.common.SummaryImage r4 = r7.getImage()
            java.lang.String r4 = r4.getEncryptionMethod()
            java.lang.String r5 = "AES-128-CBC"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L86
            r7 = 1
            goto L99
        L86:
            com.tplink.iot.dailysummary.network.bean.common.SummaryImage r7 = r7.getImage()
            java.lang.String r7 = r7.getEncryptionMethod()
            java.lang.String r4 = "AES-128-CTR"
            boolean r7 = r4.equals(r7)
            if (r7 == 0) goto L98
            r7 = 2
            goto L99
        L98:
            r7 = -1
        L99:
            r6 = r7
            wo.c r7 = new wo.c
            byte[] r4 = ac0.a.b(r0)
            byte[] r5 = ac0.a.b(r1)
            r1 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.dailysummary.util.c.a(com.tplink.iot.dailysummary.model.SummaryClipItem):wo.c");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static wo.c b(com.tplink.iot.dailysummary.network.bean.common.SummaryClip r8) {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.dailysummary.util.c.b(com.tplink.iot.dailysummary.network.bean.common.SummaryClip):wo.c");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static wo.c c(eq.SummaryItem r7) {
        /*
            com.tplink.iot.dailysummary.network.bean.common.SummaryImage r0 = r7.getThumbnail()
            if (r0 == 0) goto L19
            com.tplink.iot.dailysummary.network.bean.common.SummaryImage r0 = r7.getThumbnail()
            java.lang.String r0 = r0.getUri()
            if (r0 == 0) goto L19
            com.tplink.iot.dailysummary.network.bean.common.SummaryImage r0 = r7.getThumbnail()
            java.lang.String r0 = r0.getUri()
            goto L1b
        L19:
            java.lang.String r0 = ""
        L1b:
            r3 = r0
            java.lang.String r0 = r7.getUuid()
            if (r0 == 0) goto L27
            java.lang.String r0 = r7.getUuid()
            goto L2b
        L27:
            java.lang.String r0 = r7.getDate()
        L2b:
            r2 = r0
            com.tplink.iot.dailysummary.network.bean.common.SummaryImage r0 = r7.getThumbnail()
            r1 = 0
            if (r0 == 0) goto L4a
            com.tplink.iot.dailysummary.network.bean.common.SummaryImage r0 = r7.getThumbnail()
            com.tplink.libiotcloud.bean.cloudvideo.DecryptionInfo r0 = r0.getDecryptionInfo()
            if (r0 == 0) goto L4a
            com.tplink.iot.dailysummary.network.bean.common.SummaryImage r0 = r7.getThumbnail()
            com.tplink.libiotcloud.bean.cloudvideo.DecryptionInfo r0 = r0.getDecryptionInfo()
            java.lang.String r0 = r0.getKey()
            goto L4b
        L4a:
            r0 = r1
        L4b:
            com.tplink.iot.dailysummary.network.bean.common.SummaryImage r4 = r7.getThumbnail()
            if (r4 == 0) goto L67
            com.tplink.iot.dailysummary.network.bean.common.SummaryImage r4 = r7.getThumbnail()
            com.tplink.libiotcloud.bean.cloudvideo.DecryptionInfo r4 = r4.getDecryptionInfo()
            if (r4 == 0) goto L67
            com.tplink.iot.dailysummary.network.bean.common.SummaryImage r1 = r7.getThumbnail()
            com.tplink.libiotcloud.bean.cloudvideo.DecryptionInfo r1 = r1.getDecryptionInfo()
            java.lang.String r1 = r1.getIv()
        L67:
            com.tplink.iot.dailysummary.network.bean.common.SummaryImage r4 = r7.getThumbnail()
            if (r4 == 0) goto L91
            com.tplink.iot.dailysummary.network.bean.common.SummaryImage r4 = r7.getThumbnail()
            java.lang.String r4 = r4.getEncryptionMethod()
            java.lang.String r5 = "AES-128-CBC"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L7f
            r7 = 1
            goto L92
        L7f:
            com.tplink.iot.dailysummary.network.bean.common.SummaryImage r7 = r7.getThumbnail()
            java.lang.String r7 = r7.getEncryptionMethod()
            java.lang.String r4 = "AES-128-CTR"
            boolean r7 = r4.equals(r7)
            if (r7 == 0) goto L91
            r7 = 2
            goto L92
        L91:
            r7 = -1
        L92:
            r6 = r7
            wo.c r7 = new wo.c
            byte[] r4 = ac0.a.b(r0)
            byte[] r5 = ac0.a.b(r1)
            r1 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.dailysummary.util.c.c(eq.a):wo.c");
    }
}

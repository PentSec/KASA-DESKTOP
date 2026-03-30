package d00;

import ch0.c;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f74199a = Pattern.compile("URI=\"(.+?)\"");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f74200b = Pattern.compile("IV=([^,.*]+)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f74201c = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f74202d = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f74203e = Pattern.compile("METHOD=(NONE|AES-128|AES-128-CTR|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    public static void a(File file) {
        if (file.exists()) {
            if (file.isFile()) {
                file.delete();
                return;
            }
            if (file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    a(file2);
                }
                file.delete();
            }
        }
    }

    public static void b(File file) {
        if (file.exists()) {
            if (file.isFile()) {
                file.delete();
                return;
            }
            if (file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    a(file2);
                }
            }
        }
    }

    public static void c(String str, String str2) {
        try {
            c.o(new File(str), new File(str2));
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e4 A[PHI: r20
  0x00e4: PHI (r20v2 java.lang.String) = (r20v1 java.lang.String), (r20v4 java.lang.String) binds: [B:26:0x00b8, B:34:0x00e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0196 A[Catch: IOException -> 0x0192, TRY_LEAVE, TryCatch #3 {IOException -> 0x0192, blocks: (B:86:0x018e, B:90:0x0196), top: B:94:0x018e }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x018e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static b00.a d(java.lang.String r24, java.lang.String r25, java.lang.String r26, boolean r27, java.lang.String r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 414
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d00.a.d(java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String):b00.a");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0079 A[Catch: IOException -> 0x0075, TRY_LEAVE, TryCatch #1 {IOException -> 0x0075, blocks: (B:47:0x0071, B:51:0x0079), top: B:55:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String e(java.lang.String r5, java.lang.String r6) throws java.lang.Throwable {
        /*
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L53
            java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L53
            java.nio.charset.Charset r4 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L53
            byte[] r5 = r5.getBytes(r4)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L53
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L53
            java.nio.charset.Charset r5 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L53
            r2.<init>(r3, r5)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L53
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4c
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4c
            r0 = 0
        L21:
            java.lang.String r3 = r5.readLine()     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            if (r3 == 0) goto L3d
            java.lang.String r4 = ".ts"
            boolean r4 = r3.endsWith(r4)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            if (r4 == 0) goto L30
            r3 = r6
        L30:
            if (r0 <= 0) goto L37
            java.lang.String r4 = "\n"
            r1.append(r4)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
        L37:
            r1.append(r3)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            int r0 = r0 + 1
            goto L21
        L3d:
            r2.close()     // Catch: java.io.IOException -> L5e
            r5.close()     // Catch: java.io.IOException -> L5e
            goto L69
        L44:
            r6 = move-exception
            goto L4a
        L46:
            r6 = move-exception
            goto L4e
        L48:
            r6 = move-exception
            r5 = r0
        L4a:
            r0 = r2
            goto L6f
        L4c:
            r6 = move-exception
            r5 = r0
        L4e:
            r0 = r2
            goto L55
        L50:
            r6 = move-exception
            r5 = r0
            goto L6f
        L53:
            r6 = move-exception
            r5 = r0
        L55:
            r6.printStackTrace()     // Catch: java.lang.Throwable -> L6e
            if (r0 == 0) goto L60
            r0.close()     // Catch: java.io.IOException -> L5e
            goto L60
        L5e:
            r5 = move-exception
            goto L66
        L60:
            if (r5 == 0) goto L69
            r5.close()     // Catch: java.io.IOException -> L5e
            goto L69
        L66:
            r5.printStackTrace()
        L69:
            java.lang.String r5 = r1.toString()
            return r5
        L6e:
            r6 = move-exception
        L6f:
            if (r0 == 0) goto L77
            r0.close()     // Catch: java.io.IOException -> L75
            goto L77
        L75:
            r5 = move-exception
            goto L7d
        L77:
            if (r5 == 0) goto L80
            r5.close()     // Catch: java.io.IOException -> L75
            goto L80
        L7d:
            r5.printStackTrace()
        L80:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: d00.a.e(java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0093 A[Catch: IOException -> 0x008f, TRY_LEAVE, TryCatch #5 {IOException -> 0x008f, blocks: (B:52:0x008b, B:56:0x0093), top: B:63:0x008b }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x008b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String f(java.lang.String r6, java.lang.String r7, java.lang.String r8) throws java.lang.Throwable {
        /*
            r0 = 0
            if (r6 != 0) goto L4
            return r0
        L4:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            java.nio.charset.Charset r4 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            byte[] r6 = r6.getBytes(r4)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            r3.<init>(r6)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            java.nio.charset.Charset r6 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            r2.<init>(r3, r6)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L66
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L66
            r0 = 0
        L21:
            java.lang.String r3 = r6.readLine()     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60
            if (r3 == 0) goto L57
            java.lang.String r4 = ".ts"
            boolean r4 = r3.endsWith(r4)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60
            if (r4 == 0) goto L30
            r3 = r7
        L30:
            java.lang.String r4 = "#EXT-X-KEY"
            boolean r4 = r3.startsWith(r4)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60
            if (r4 == 0) goto L4a
            java.util.regex.Pattern r4 = d00.a.f74199a     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60
            java.lang.String r5 = ""
            java.lang.String r4 = g(r3, r4, r5)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60
            if (r5 != 0) goto L4a
            java.lang.String r3 = r3.replace(r4, r8)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60
        L4a:
            if (r0 <= 0) goto L51
            java.lang.String r4 = "\n"
            r1.append(r4)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60
        L51:
            r1.append(r3)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60
            int r0 = r0 + 1
            goto L21
        L57:
            r2.close()     // Catch: java.io.IOException -> L78
            r6.close()     // Catch: java.io.IOException -> L78
            goto L83
        L5e:
            r7 = move-exception
            goto L64
        L60:
            r7 = move-exception
            goto L68
        L62:
            r7 = move-exception
            r6 = r0
        L64:
            r0 = r2
            goto L89
        L66:
            r7 = move-exception
            r6 = r0
        L68:
            r0 = r2
            goto L6f
        L6a:
            r7 = move-exception
            r6 = r0
            goto L89
        L6d:
            r7 = move-exception
            r6 = r0
        L6f:
            r7.printStackTrace()     // Catch: java.lang.Throwable -> L88
            if (r0 == 0) goto L7a
            r0.close()     // Catch: java.io.IOException -> L78
            goto L7a
        L78:
            r6 = move-exception
            goto L80
        L7a:
            if (r6 == 0) goto L83
            r6.close()     // Catch: java.io.IOException -> L78
            goto L83
        L80:
            r6.printStackTrace()
        L83:
            java.lang.String r6 = r1.toString()
            return r6
        L88:
            r7 = move-exception
        L89:
            if (r0 == 0) goto L91
            r0.close()     // Catch: java.io.IOException -> L8f
            goto L91
        L8f:
            r6 = move-exception
            goto L97
        L91:
            if (r6 == 0) goto L9a
            r6.close()     // Catch: java.io.IOException -> L8f
            goto L9a
        L97:
            r6.printStackTrace()
        L9a:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: d00.a.f(java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    private static String g(String str, Pattern pattern, String str2) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? (String) com.google.android.exoplayer2.util.a.e(matcher.group(1)) : str2;
    }

    public static void h(String str, byte[] bArr) {
        File file = new File(str);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        if (file.exists()) {
            file.delete();
        }
        if (bArr == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.flush();
                fileOutputStream.close();
            } finally {
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    public static void i(String str, String str2) {
        File file = new File(str);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        if (file.exists()) {
            file.delete();
        }
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file)));
            try {
                bufferedWriter.write(str2);
                bufferedWriter.flush();
                bufferedWriter.close();
            } finally {
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }
}

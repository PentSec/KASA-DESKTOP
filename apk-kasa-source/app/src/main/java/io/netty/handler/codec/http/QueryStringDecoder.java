package io.netty.handler.codec.http;

import com.tplinkra.devicecapability.actions.request.ActionRequest;
import io.netty.util.internal.ObjectUtil;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class QueryStringDecoder {
    private static final int DEFAULT_MAX_PARAMS = 1024;
    private final Charset charset;
    private final int maxParams;
    private Map<String, List<String>> params;
    private String path;
    private int pathEndIdx;
    private final boolean semicolonIsNormalChar;
    private final String uri;

    public QueryStringDecoder(String str) {
        this(str, HttpConstants.DEFAULT_CHARSET);
    }

    private static boolean addParam(String str, int i11, int i12, int i13, Map<String, List<String>> map, Charset charset) {
        if (i11 >= i13) {
            return false;
        }
        if (i12 <= i11) {
            i12 = i13 + 1;
        }
        String strDecodeComponent = decodeComponent(str, i11, i12 - 1, charset, false);
        String strDecodeComponent2 = decodeComponent(str, i12, i13, charset, false);
        List<String> arrayList = map.get(strDecodeComponent);
        if (arrayList == null) {
            arrayList = new ArrayList<>(1);
            map.put(strDecodeComponent, arrayList);
        }
        arrayList.add(strDecodeComponent2);
        return true;
    }

    public static String decodeComponent(String str) {
        return decodeComponent(str, HttpConstants.DEFAULT_CHARSET);
    }

    private static Map<String, List<String>> decodeParams(String str, int i11, Charset charset, int i12, boolean z11) {
        int length = str.length();
        if (i11 >= length) {
            return Collections.emptyMap();
        }
        if (str.charAt(i11) == '?') {
            i11++;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i13 = i11;
        int i14 = i13;
        int i15 = -1;
        while (i14 < length) {
            char cCharAt = str.charAt(i14);
            if (cCharAt == '#') {
                break;
            }
            if (cCharAt == '&') {
                if (addParam(str, i13, i15, i14, linkedHashMap, charset) && i12 - 1 == 0) {
                    return linkedHashMap;
                }
                i13 = i14 + 1;
            } else if (cCharAt == ';') {
                if (z11) {
                    continue;
                }
                if (addParam(str, i13, i15, i14, linkedHashMap, charset)) {
                    return linkedHashMap;
                }
                i13 = i14 + 1;
            } else if (cCharAt == '=') {
                if (i13 == i14) {
                    i13 = i14 + 1;
                } else if (i15 < i13) {
                    i15 = i14 + 1;
                }
            }
            i14++;
        }
        addParam(str, i13, i15, i14, linkedHashMap, charset);
        return linkedHashMap;
    }

    private static int findPathEndIndex(String str) {
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == '?' || cCharAt == '#') {
                return i11;
            }
        }
        return length;
    }

    private int pathEndIdx() {
        if (this.pathEndIdx == -1) {
            this.pathEndIdx = findPathEndIndex(this.uri);
        }
        return this.pathEndIdx;
    }

    public Map<String, List<String>> parameters() {
        if (this.params == null) {
            this.params = decodeParams(this.uri, pathEndIdx(), this.charset, this.maxParams, this.semicolonIsNormalChar);
        }
        return this.params;
    }

    public String path() {
        if (this.path == null) {
            this.path = decodeComponent(this.uri, 0, pathEndIdx(), this.charset, true);
        }
        return this.path;
    }

    public String rawPath() {
        return this.uri.substring(0, pathEndIdx());
    }

    public String rawQuery() {
        int iPathEndIdx = pathEndIdx() + 1;
        return iPathEndIdx < this.uri.length() ? this.uri.substring(iPathEndIdx) : "";
    }

    public String toString() {
        return uri();
    }

    public String uri() {
        return this.uri;
    }

    public QueryStringDecoder(String str, boolean z11) {
        this(str, HttpConstants.DEFAULT_CHARSET, z11);
    }

    public static String decodeComponent(String str, Charset charset) {
        return str == null ? "" : decodeComponent(str, 0, str.length(), charset, false);
    }

    public QueryStringDecoder(String str, Charset charset) {
        this(str, charset, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0064, code lost:
    
        r1 = r6 - 1;
        r5.append(new java.lang.String(r4, 0, r7, r11));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String decodeComponent(java.lang.String r8, int r9, int r10, java.nio.charset.Charset r11, boolean r12) {
        /*
            int r0 = r10 - r9
            if (r0 > 0) goto L7
            java.lang.String r8 = ""
            return r8
        L7:
            r1 = r9
        L8:
            r2 = 43
            r3 = 37
            r4 = -1
            if (r1 >= r10) goto L1d
            char r5 = r8.charAt(r1)
            if (r5 == r3) goto L1e
            if (r5 != r2) goto L1a
            if (r12 != 0) goto L1a
            goto L1e
        L1a:
            int r1 = r1 + 1
            goto L8
        L1d:
            r1 = r4
        L1e:
            if (r1 != r4) goto L25
            java.lang.String r8 = r8.substring(r9, r10)
            return r8
        L25:
            int r4 = r10 - r1
            int r4 = r4 / 3
            byte[] r4 = io.netty.util.internal.PlatformDependent.allocateUninitializedArray(r4)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r0)
            r5.append(r8, r9, r1)
        L35:
            if (r1 >= r10) goto L90
            char r9 = r8.charAt(r1)
            if (r9 == r3) goto L48
            if (r9 != r2) goto L44
            if (r12 == 0) goto L42
            goto L44
        L42:
            r9 = 32
        L44:
            r5.append(r9)
            goto L6e
        L48:
            r9 = 0
            r0 = r9
        L4a:
            int r6 = r1 + 3
            if (r6 > r10) goto L71
            int r7 = r0 + 1
            int r1 = r1 + 1
            byte r1 = io.netty.util.internal.StringUtil.decodeHexByte(r8, r1)
            r4[r0] = r1
            if (r6 >= r10) goto L64
            char r0 = r8.charAt(r6)
            if (r0 == r3) goto L61
            goto L64
        L61:
            r1 = r6
            r0 = r7
            goto L4a
        L64:
            int r1 = r6 + (-1)
            java.lang.String r0 = new java.lang.String
            r0.<init>(r4, r9, r7, r11)
            r5.append(r0)
        L6e:
            int r1 = r1 + 1
            goto L35
        L71:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "unterminated escape sequence at index "
            r10.append(r11)
            r10.append(r1)
            java.lang.String r11 = " of: "
            r10.append(r11)
            r10.append(r8)
            java.lang.String r8 = r10.toString()
            r9.<init>(r8)
            throw r9
        L90:
            java.lang.String r8 = r5.toString()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http.QueryStringDecoder.decodeComponent(java.lang.String, int, int, java.nio.charset.Charset, boolean):java.lang.String");
    }

    public QueryStringDecoder(String str, Charset charset, boolean z11) {
        this(str, charset, z11, 1024);
    }

    public QueryStringDecoder(String str, Charset charset, boolean z11, int i11) {
        this(str, charset, z11, i11, false);
    }

    public QueryStringDecoder(String str, Charset charset, boolean z11, int i11, boolean z12) {
        this.uri = (String) ObjectUtil.checkNotNull(str, ActionRequest.TYPE_URI);
        this.charset = (Charset) ObjectUtil.checkNotNull(charset, "charset");
        this.maxParams = ObjectUtil.checkPositive(i11, "maxParams");
        this.semicolonIsNormalChar = z12;
        this.pathEndIdx = z11 ? -1 : 0;
    }

    public QueryStringDecoder(URI uri) {
        this(uri, HttpConstants.DEFAULT_CHARSET);
    }

    public QueryStringDecoder(URI uri, Charset charset) {
        this(uri, charset, 1024);
    }

    public QueryStringDecoder(URI uri, Charset charset, int i11) {
        this(uri, charset, i11, false);
    }

    public QueryStringDecoder(URI uri, Charset charset, int i11, boolean z11) {
        String str;
        String rawPath = uri.getRawPath();
        rawPath = rawPath == null ? "" : rawPath;
        String rawQuery = uri.getRawQuery();
        if (rawQuery == null) {
            str = rawPath;
        } else {
            str = rawPath + '?' + rawQuery;
        }
        this.uri = str;
        this.charset = (Charset) ObjectUtil.checkNotNull(charset, "charset");
        this.maxParams = ObjectUtil.checkPositive(i11, "maxParams");
        this.semicolonIsNormalChar = z11;
        this.pathEndIdx = rawPath.length();
    }
}

package io.netty.handler.codec.http.cookie;

import io.netty.handler.codec.DateFormatter;
import io.netty.handler.codec.http.cookie.CookieHeaderNames;
import io.netty.util.internal.ObjectUtil;
import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public final class ClientCookieDecoder extends CookieDecoder {
    public static final ClientCookieDecoder STRICT = new ClientCookieDecoder(true);
    public static final ClientCookieDecoder LAX = new ClientCookieDecoder(false);

    private static class CookieBuilder {
        private final DefaultCookie cookie;
        private String domain;
        private int expiresEnd;
        private int expiresStart;
        private final String header;
        private boolean httpOnly;
        private long maxAge = Long.MIN_VALUE;
        private String path;
        private CookieHeaderNames.SameSite sameSite;
        private boolean secure;

        CookieBuilder(DefaultCookie defaultCookie, String str) {
            this.cookie = defaultCookie;
            this.header = str;
        }

        private String computeValue(int i11, int i12) {
            if (isValueDefined(i11, i12)) {
                return this.header.substring(i11, i12);
            }
            return null;
        }

        private static boolean isValueDefined(int i11, int i12) {
            return (i11 == -1 || i11 == i12) ? false : true;
        }

        private long mergeMaxAgeAndExpires() {
            Date httpDate;
            long j11 = this.maxAge;
            if (j11 != Long.MIN_VALUE) {
                return j11;
            }
            if (!isValueDefined(this.expiresStart, this.expiresEnd) || (httpDate = DateFormatter.parseHttpDate(this.header, this.expiresStart, this.expiresEnd)) == null) {
                return Long.MIN_VALUE;
            }
            long time = httpDate.getTime() - System.currentTimeMillis();
            return (time / 1000) + ((long) (time % 1000 != 0 ? 1 : 0));
        }

        private void parse4(int i11, int i12, int i13) {
            if (this.header.regionMatches(true, i11, CookieHeaderNames.PATH, 0, 4)) {
                this.path = computeValue(i12, i13);
            }
        }

        private void parse6(int i11, int i12, int i13) {
            if (this.header.regionMatches(true, i11, CookieHeaderNames.DOMAIN, 0, 5)) {
                this.domain = computeValue(i12, i13);
            } else if (this.header.regionMatches(true, i11, CookieHeaderNames.SECURE, 0, 5)) {
                this.secure = true;
            }
        }

        private void parse7(int i11, int i12, int i13) {
            if (this.header.regionMatches(true, i11, "Expires", 0, 7)) {
                this.expiresStart = i12;
                this.expiresEnd = i13;
            } else if (this.header.regionMatches(true, i11, CookieHeaderNames.MAX_AGE, 0, 7)) {
                setMaxAge(computeValue(i12, i13));
            }
        }

        private void parse8(int i11, int i12, int i13) {
            if (this.header.regionMatches(true, i11, CookieHeaderNames.HTTPONLY, 0, 8)) {
                this.httpOnly = true;
            } else if (this.header.regionMatches(true, i11, CookieHeaderNames.SAMESITE, 0, 8)) {
                this.sameSite = CookieHeaderNames.SameSite.of(computeValue(i12, i13));
            }
        }

        private void setMaxAge(String str) {
            try {
                this.maxAge = Math.max(Long.parseLong(str), 0L);
            } catch (NumberFormatException unused) {
            }
        }

        void appendAttribute(int i11, int i12, int i13, int i14) {
            int i15 = i12 - i11;
            if (i15 == 4) {
                parse4(i11, i13, i14);
                return;
            }
            if (i15 == 6) {
                parse6(i11, i13, i14);
            } else if (i15 == 7) {
                parse7(i11, i13, i14);
            } else if (i15 == 8) {
                parse8(i11, i13, i14);
            }
        }

        Cookie cookie() {
            this.cookie.setDomain(this.domain);
            this.cookie.setPath(this.path);
            this.cookie.setMaxAge(mergeMaxAgeAndExpires());
            this.cookie.setSecure(this.secure);
            this.cookie.setHttpOnly(this.httpOnly);
            this.cookie.setSameSite(this.sameSite);
            return this.cookie;
        }
    }

    private ClientCookieDecoder(boolean z11) {
        super(z11);
    }

    public Cookie decode(String str) {
        int i11;
        int i12;
        int i13;
        int i14;
        int length = ((String) ObjectUtil.checkNotNull(str, "header")).length();
        if (length == 0) {
            return null;
        }
        CookieBuilder cookieBuilder = null;
        int i15 = 0;
        while (i15 != length) {
            char cCharAt = str.charAt(i15);
            if (cCharAt == ',') {
                break;
            }
            if (cCharAt == '\t' || cCharAt == '\n' || cCharAt == 11 || cCharAt == '\f' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == ';') {
                i15++;
            } else {
                int i16 = i15;
                while (true) {
                    char cCharAt2 = str.charAt(i16);
                    if (cCharAt2 == ';') {
                        i11 = i16;
                        i12 = -1;
                        i13 = -1;
                        i14 = i11;
                        break;
                    }
                    if (cCharAt2 == '=') {
                        i12 = i16 + 1;
                        if (i12 == length) {
                            i11 = i16;
                            i14 = i12;
                            i13 = 0;
                            i12 = 0;
                        } else {
                            int iIndexOf = str.indexOf(59, i12);
                            i14 = iIndexOf > 0 ? iIndexOf : length;
                            i11 = i16;
                            i13 = i14;
                        }
                    } else {
                        i16++;
                        if (i16 == length) {
                            i11 = length;
                            i12 = -1;
                            i14 = i16;
                            i13 = -1;
                            break;
                        }
                    }
                }
                if (i13 > 0 && str.charAt(i13 - 1) == ',') {
                    i13--;
                }
                int i17 = i13;
                if (cookieBuilder == null) {
                    DefaultCookie defaultCookieInitCookie = initCookie(str, i15, i11, i12, i17);
                    if (defaultCookieInitCookie == null) {
                        return null;
                    }
                    cookieBuilder = new CookieBuilder(defaultCookieInitCookie, str);
                } else {
                    cookieBuilder.appendAttribute(i15, i11, i12, i17);
                }
                i15 = i14;
            }
        }
        if (cookieBuilder != null) {
            return cookieBuilder.cookie();
        }
        return null;
    }
}

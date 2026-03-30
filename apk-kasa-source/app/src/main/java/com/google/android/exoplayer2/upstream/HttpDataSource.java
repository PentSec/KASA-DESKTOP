package com.google.android.exoplayer2.upstream;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface HttpDataSource extends com.google.android.exoplayer2.upstream.a {

    public static final class CleartextNotPermittedException extends HttpDataSourceException {
        public CleartextNotPermittedException(IOException cause, com.google.android.exoplayer2.upstream.b dataSpec) {
            super("Cleartext HTTP traffic not permitted. See https://exoplayer.dev/issues/cleartext-not-permitted", cause, dataSpec, PlaybackException.ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED, 1);
        }
    }

    public static class HttpDataSourceException extends DataSourceException {
        public static final int TYPE_CLOSE = 3;
        public static final int TYPE_OPEN = 1;
        public static final int TYPE_READ = 2;
        public final com.google.android.exoplayer2.upstream.b dataSpec;
        public final int type;

        @Deprecated
        public HttpDataSourceException(com.google.android.exoplayer2.upstream.b dataSpec, int type) {
            this(dataSpec, PlaybackException.ERROR_CODE_IO_UNSPECIFIED, type);
        }

        private static int assignErrorCode(int errorCode, int type) {
            return (errorCode == 2000 && type == 1) ? PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED : errorCode;
        }

        public static HttpDataSourceException createForIOException(IOException cause, com.google.android.exoplayer2.upstream.b dataSpec, int type) {
            String message = cause.getMessage();
            int i11 = cause instanceof SocketTimeoutException ? PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT : cause instanceof InterruptedIOException ? 1004 : (message == null || !com.google.common.base.a.e(message).matches("cleartext.*not permitted.*")) ? PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED : 2007;
            return i11 == 2007 ? new CleartextNotPermittedException(cause, dataSpec) : new HttpDataSourceException(cause, dataSpec, i11, type);
        }

        public HttpDataSourceException(com.google.android.exoplayer2.upstream.b dataSpec, int errorCode, int type) {
            super(assignErrorCode(errorCode, type));
            this.dataSpec = dataSpec;
            this.type = type;
        }

        @Deprecated
        public HttpDataSourceException(String message, com.google.android.exoplayer2.upstream.b dataSpec, int type) {
            this(message, dataSpec, PlaybackException.ERROR_CODE_IO_UNSPECIFIED, type);
        }

        public HttpDataSourceException(String message, com.google.android.exoplayer2.upstream.b dataSpec, int errorCode, int type) {
            super(message, assignErrorCode(errorCode, type));
            this.dataSpec = dataSpec;
            this.type = type;
        }

        @Deprecated
        public HttpDataSourceException(IOException cause, com.google.android.exoplayer2.upstream.b dataSpec, int type) {
            this(cause, dataSpec, PlaybackException.ERROR_CODE_IO_UNSPECIFIED, type);
        }

        public HttpDataSourceException(IOException cause, com.google.android.exoplayer2.upstream.b dataSpec, int errorCode, int type) {
            super(cause, assignErrorCode(errorCode, type));
            this.dataSpec = dataSpec;
            this.type = type;
        }

        @Deprecated
        public HttpDataSourceException(String message, IOException cause, com.google.android.exoplayer2.upstream.b dataSpec, int type) {
            this(message, cause, dataSpec, PlaybackException.ERROR_CODE_IO_UNSPECIFIED, type);
        }

        public HttpDataSourceException(String message, @Nullable IOException cause, com.google.android.exoplayer2.upstream.b dataSpec, int errorCode, int type) {
            super(message, cause, assignErrorCode(errorCode, type));
            this.dataSpec = dataSpec;
            this.type = type;
        }
    }

    public static final class InvalidContentTypeException extends HttpDataSourceException {
        public final String contentType;

        /* JADX WARN: Illegal instructions before constructor call */
        public InvalidContentTypeException(String contentType, com.google.android.exoplayer2.upstream.b dataSpec) {
            String strValueOf = String.valueOf(contentType);
            super(strValueOf.length() != 0 ? "Invalid content type: ".concat(strValueOf) : new String("Invalid content type: "), dataSpec, PlaybackException.ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE, 1);
            this.contentType = contentType;
        }
    }

    public static final class InvalidResponseCodeException extends HttpDataSourceException {
        public final Map<String, List<String>> headerFields;
        public final byte[] responseBody;
        public final int responseCode;

        @Nullable
        public final String responseMessage;

        @Deprecated
        public InvalidResponseCodeException(int responseCode, Map<String, List<String>> headerFields, com.google.android.exoplayer2.upstream.b dataSpec) {
            this(responseCode, null, null, headerFields, dataSpec, s0.f6674f);
        }

        @Deprecated
        public InvalidResponseCodeException(int responseCode, @Nullable String responseMessage, Map<String, List<String>> headerFields, com.google.android.exoplayer2.upstream.b dataSpec) {
            this(responseCode, responseMessage, null, headerFields, dataSpec, s0.f6674f);
        }

        public InvalidResponseCodeException(int responseCode, @Nullable String responseMessage, @Nullable IOException cause, Map<String, List<String>> headerFields, com.google.android.exoplayer2.upstream.b dataSpec, byte[] responseBody) {
            StringBuilder sb2 = new StringBuilder(26);
            sb2.append("Response code: ");
            sb2.append(responseCode);
            super(sb2.toString(), cause, dataSpec, PlaybackException.ERROR_CODE_IO_BAD_HTTP_STATUS, 1);
            this.responseCode = responseCode;
            this.responseMessage = responseMessage;
            this.headerFields = headerFields;
            this.responseBody = responseBody;
        }
    }

    public static abstract class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f6372a = new c();

        protected abstract HttpDataSource b(c defaultRequestProperties);

        @Override // com.google.android.exoplayer2.upstream.a.InterfaceC0085a
        public final HttpDataSource a() {
            return b(this.f6372a);
        }
    }

    public interface b extends a.InterfaceC0085a {
        @Override // com.google.android.exoplayer2.upstream.a.InterfaceC0085a
        HttpDataSource a();
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, String> f6373a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private Map<String, String> f6374b;

        public synchronized Map<String, String> a() {
            if (this.f6374b == null) {
                this.f6374b = Collections.unmodifiableMap(new HashMap(this.f6373a));
            }
            return this.f6374b;
        }
    }
}

package okhttp3.internal.connection;

import com.tplink.libtpstreamconnectionsocket.http.MediaStreamNullException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketException;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Internal;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealResponseBody;
import okhttp3.internal.ws.RealWebSocket;
import okio.Buffer;
import okio.ForwardingSink;
import okio.ForwardingSource;
import okio.Okio;
import okio.Sink;
import okio.Source;

/* JADX INFO: loaded from: classes8.dex */
public final class Exchange {
    final Call call;
    final ExchangeCodec codec;
    private boolean duplex;
    final EventListener eventListener;
    final ExchangeFinder finder;
    final Transmitter transmitter;

    private final class RequestBodySink extends ForwardingSink {
        private long bytesReceived;
        private boolean closed;
        private boolean completed;
        private long contentLength;

        RequestBodySink(Sink sink, long j11) {
            super(sink);
            this.contentLength = j11;
        }

        private IOException complete(IOException iOException) {
            if (this.completed) {
                return iOException;
            }
            this.completed = true;
            return Exchange.this.bodyComplete(this.bytesReceived, false, true, iOException);
        }

        @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.closed) {
                return;
            }
            this.closed = true;
            long j11 = this.contentLength;
            if (j11 != -1 && this.bytesReceived != j11) {
                throw new ProtocolException(MediaStreamNullException.STREAM_EMPTY_EXCEPTION);
            }
            try {
                super.close();
                complete(null);
            } catch (IOException e11) {
                throw complete(e11);
            }
        }

        @Override // okio.ForwardingSink, okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e11) {
                throw complete(e11);
            }
        }

        @Override // okio.ForwardingSink, okio.Sink
        public void write(Buffer buffer, long j11) throws IOException {
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            long j12 = this.contentLength;
            if (j12 == -1 || this.bytesReceived + j11 <= j12) {
                try {
                    super.write(buffer, j11);
                    this.bytesReceived += j11;
                    return;
                } catch (IOException e11) {
                    throw complete(e11);
                }
            }
            throw new ProtocolException("expected " + this.contentLength + " bytes but received " + (this.bytesReceived + j11));
        }
    }

    final class ResponseBodySource extends ForwardingSource {
        private long bytesReceived;
        private boolean closed;
        private boolean completed;
        private final long contentLength;

        ResponseBodySource(Source source, long j11) {
            super(source);
            this.contentLength = j11;
            if (j11 == 0) {
                complete(null);
            }
        }

        @Override // okio.ForwardingSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.closed) {
                return;
            }
            this.closed = true;
            try {
                super.close();
                complete(null);
            } catch (IOException e11) {
                throw complete(e11);
            }
        }

        IOException complete(IOException iOException) {
            if (this.completed) {
                return iOException;
            }
            this.completed = true;
            return Exchange.this.bodyComplete(this.bytesReceived, true, false, iOException);
        }

        @Override // okio.ForwardingSource, okio.Source
        public long read(Buffer buffer, long j11) throws IOException {
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            try {
                long j12 = delegate().read(buffer, j11);
                if (j12 == -1) {
                    complete(null);
                    return -1L;
                }
                long j13 = this.bytesReceived + j12;
                long j14 = this.contentLength;
                if (j14 != -1 && j13 > j14) {
                    throw new ProtocolException("expected " + this.contentLength + " bytes but received " + j13);
                }
                this.bytesReceived = j13;
                if (j13 == j14) {
                    complete(null);
                }
                return j12;
            } catch (IOException e11) {
                throw complete(e11);
            }
        }
    }

    public Exchange(Transmitter transmitter, Call call, EventListener eventListener, ExchangeFinder exchangeFinder, ExchangeCodec exchangeCodec) {
        this.transmitter = transmitter;
        this.call = call;
        this.eventListener = eventListener;
        this.finder = exchangeFinder;
        this.codec = exchangeCodec;
    }

    IOException bodyComplete(long j11, boolean z11, boolean z12, IOException iOException) {
        if (iOException != null) {
            trackFailure(iOException);
        }
        if (z12) {
            if (iOException != null) {
                this.eventListener.requestFailed(this.call, iOException);
            } else {
                this.eventListener.requestBodyEnd(this.call, j11);
            }
        }
        if (z11) {
            if (iOException != null) {
                this.eventListener.responseFailed(this.call, iOException);
            } else {
                this.eventListener.responseBodyEnd(this.call, j11);
            }
        }
        return this.transmitter.exchangeMessageDone(this, z12, z11, iOException);
    }

    public void cancel() {
        this.codec.cancel();
    }

    public RealConnection connection() {
        return this.codec.connection();
    }

    public Sink createRequestBody(Request request, boolean z11) throws IOException {
        this.duplex = z11;
        long jContentLength = request.body().contentLength();
        this.eventListener.requestBodyStart(this.call);
        return new RequestBodySink(this.codec.createRequestBody(request, jContentLength), jContentLength);
    }

    public void detachWithViolence() {
        this.codec.cancel();
        this.transmitter.exchangeMessageDone(this, true, true, null);
    }

    public void finishRequest() throws IOException {
        try {
            this.codec.finishRequest();
        } catch (IOException e11) {
            this.eventListener.requestFailed(this.call, e11);
            trackFailure(e11);
            throw e11;
        }
    }

    public void flushRequest() throws IOException {
        try {
            this.codec.flushRequest();
        } catch (IOException e11) {
            this.eventListener.requestFailed(this.call, e11);
            trackFailure(e11);
            throw e11;
        }
    }

    public boolean isDuplex() {
        return this.duplex;
    }

    public RealWebSocket.Streams newWebSocketStreams() throws SocketException {
        this.transmitter.timeoutEarlyExit();
        return this.codec.connection().newWebSocketStreams(this);
    }

    public void noNewExchangesOnConnection() {
        this.codec.connection().noNewExchanges();
    }

    public void noRequestBody() {
        this.transmitter.exchangeMessageDone(this, true, false, null);
    }

    public ResponseBody openResponseBody(Response response) throws IOException {
        try {
            this.eventListener.responseBodyStart(this.call);
            String strHeader = response.header("Content-Type");
            long jReportedContentLength = this.codec.reportedContentLength(response);
            return new RealResponseBody(strHeader, jReportedContentLength, Okio.buffer(new ResponseBodySource(this.codec.openResponseBodySource(response), jReportedContentLength)));
        } catch (IOException e11) {
            this.eventListener.responseFailed(this.call, e11);
            trackFailure(e11);
            throw e11;
        }
    }

    public Response.Builder readResponseHeaders(boolean z11) throws IOException {
        try {
            Response.Builder responseHeaders = this.codec.readResponseHeaders(z11);
            if (responseHeaders != null) {
                Internal.instance.initExchange(responseHeaders, this);
            }
            return responseHeaders;
        } catch (IOException e11) {
            this.eventListener.responseFailed(this.call, e11);
            trackFailure(e11);
            throw e11;
        }
    }

    public void responseHeadersEnd(Response response) {
        this.eventListener.responseHeadersEnd(this.call, response);
    }

    public void responseHeadersStart() {
        this.eventListener.responseHeadersStart(this.call);
    }

    public void timeoutEarlyExit() {
        this.transmitter.timeoutEarlyExit();
    }

    void trackFailure(IOException iOException) {
        this.finder.trackFailure();
        this.codec.connection().trackFailure(iOException);
    }

    public Headers trailers() throws IOException {
        return this.codec.trailers();
    }

    public void webSocketUpgradeFailed() {
        bodyComplete(-1L, true, true, null);
    }

    public void writeRequestHeaders(Request request) throws IOException {
        try {
            this.eventListener.requestHeadersStart(this.call);
            this.codec.writeRequestHeaders(request);
            this.eventListener.requestHeadersEnd(this.call, request);
        } catch (IOException e11) {
            this.eventListener.requestFailed(this.call, e11);
            trackFailure(e11);
            throw e11;
        }
    }
}

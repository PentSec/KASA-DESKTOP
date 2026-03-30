package com.tplink.libtpmediastatistics;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import df0.l;
import df0.n;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import ze0.q;
import ze0.t;

/* JADX INFO: loaded from: classes6.dex */
public class FeedbackUploadManager {
    private static final String TAG = "FeedbackUploadManager";
    private static final int TIME_SEC = 200;
    private String clientType;
    private boolean debug;
    private ExecutorService executorService;
    private LinkedBlockingQueue<String> feedbackQueue;
    private String host;
    private io.reactivex.disposables.b payloadUploadDisposable;
    private int port;
    private String token;

    private static class SingletonHolder {
        private static final FeedbackUploadManager INSTANCE = new FeedbackUploadManager();

        private SingletonHolder() {
        }
    }

    public static FeedbackUploadManager getInstance() {
        return SingletonHolder.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t lambda$initSSLClient$0(Long aLong) throws Exception {
        return this.feedbackQueue.isEmpty() ? q.h0(Boolean.FALSE) : uploadPayload(this.feedbackQueue.take());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$uploadPayload$1(String s11) throws Exception {
        return !TextUtils.isEmpty(s11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t lambda$uploadPayload$2(String s11) throws Exception {
        uploadAsync(s11);
        return q.h0(Boolean.TRUE);
    }

    private void uploadAsync(String payload) throws Throwable {
        SSLClient sSLClient = null;
        try {
            try {
                SSLClient sSLClient2 = new SSLClient(this.host, this.port);
                try {
                    sSLClient2.setClientType(this.clientType);
                    sSLClient2.setLoginToken(this.token);
                    if (!sSLClient2.isSocketAvailable()) {
                        sSLClient2.renewSocket();
                    }
                    sSLClient2.connect();
                    sSLClient2.sendPayload(payload);
                    int respondCode = sSLClient2.getRespondCode();
                    v70.d.c(TAG, "code " + respondCode);
                    if (respondCode == 200) {
                        Map<String, String> respondHeader = sSLClient2.getRespondHeader();
                        if (this.debug) {
                            for (Map.Entry<String, String> entry : respondHeader.entrySet()) {
                                v70.d.c(TAG, "key " + entry.getKey() + " value " + entry.getValue());
                            }
                        }
                        v70.d.c(TAG, "result " + new String(sSLClient2.getRaw()));
                    }
                    sSLClient2.disconnect();
                } catch (IOException e11) {
                    e = e11;
                    sSLClient = sSLClient2;
                    e.printStackTrace();
                    v70.d.c(TAG, "e " + e.toString());
                    if (sSLClient != null) {
                        sSLClient.disconnect();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    sSLClient = sSLClient2;
                    if (sSLClient != null) {
                        sSLClient.disconnect();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e12) {
            e = e12;
        }
    }

    private q<Boolean> uploadPayload(String payload) {
        return q.h0(payload).N(new n() { // from class: com.tplink.libtpmediastatistics.b
            @Override // df0.n
            public final boolean test(Object obj) {
                return FeedbackUploadManager.lambda$uploadPayload$1((String) obj);
            }
        }).P(new l() { // from class: com.tplink.libtpmediastatistics.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f70083a.lambda$uploadPayload$2((String) obj);
            }
        }).R0(jf0.a.b(this.executorService));
    }

    public void destroy() {
        io.reactivex.disposables.b bVar = this.payloadUploadDisposable;
        if (bVar != null) {
            bVar.dispose();
            this.payloadUploadDisposable = null;
        }
        this.feedbackQueue.clear();
    }

    public void initSSLClient(String host, int port, String clientType, String token) {
        this.host = host;
        this.port = port;
        this.clientType = clientType;
        this.token = token;
        if (this.payloadUploadDisposable == null) {
            this.payloadUploadDisposable = q.e0(200L, TimeUnit.MILLISECONDS).P(new l() { // from class: com.tplink.libtpmediastatistics.a
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f70082a.lambda$initSSLClient$0((Long) obj);
                }
            }).R0(jf0.a.c()).L0();
        }
    }

    public void offerFeedbackPayload(String payload) {
        this.feedbackQueue.offer(payload);
    }

    private FeedbackUploadManager() {
        this.debug = false;
        this.feedbackQueue = new LinkedBlockingQueue<>();
        this.executorService = Executors.newCachedThreadPool(new ThreadFactory() { // from class: com.tplink.libtpmediastatistics.FeedbackUploadManager.1
            private final AtomicInteger count = new AtomicInteger(0);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(@NonNull Runnable r11) {
                Thread thread = new Thread(r11);
                thread.setName("pool-FeedbackUpload.executorService-" + this.count.incrementAndGet());
                return thread;
            }
        });
    }
}

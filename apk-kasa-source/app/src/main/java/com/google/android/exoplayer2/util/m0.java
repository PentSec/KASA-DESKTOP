package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.n;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: SystemHandlerWrapper.java */
/* JADX INFO: loaded from: classes.dex */
final class m0 implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("messagePool")
    private static final List<b> f6634b = new ArrayList(50);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f6635a;

    /* JADX INFO: compiled from: SystemHandlerWrapper.java */
    private static final class b implements n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private Message f6636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private m0 f6637b;

        private b() {
        }

        private void b() {
            this.f6636a = null;
            this.f6637b = null;
            m0.n(this);
        }

        @Override // com.google.android.exoplayer2.util.n.a
        public void a() {
            ((Message) com.google.android.exoplayer2.util.a.e(this.f6636a)).sendToTarget();
            b();
        }

        public boolean c(Handler handler) {
            boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) com.google.android.exoplayer2.util.a.e(this.f6636a));
            b();
            return zSendMessageAtFrontOfQueue;
        }

        public b d(Message message, m0 handler) {
            this.f6636a = message;
            this.f6637b = handler;
            return this;
        }
    }

    public m0(Handler handler) {
        this.f6635a = handler;
    }

    private static b m() {
        b bVar;
        List<b> list = f6634b;
        synchronized (list) {
            bVar = list.isEmpty() ? new b() : list.remove(list.size() - 1);
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void n(b message) {
        List<b> list = f6634b;
        synchronized (list) {
            if (list.size() < 50) {
                list.add(message);
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.n
    public n.a a(int what) {
        return m().d(this.f6635a.obtainMessage(what), this);
    }

    @Override // com.google.android.exoplayer2.util.n
    public boolean b(int what) {
        return this.f6635a.hasMessages(what);
    }

    @Override // com.google.android.exoplayer2.util.n
    public n.a c(int what, @Nullable Object obj) {
        return m().d(this.f6635a.obtainMessage(what, obj), this);
    }

    @Override // com.google.android.exoplayer2.util.n
    public void d(@Nullable Object token) {
        this.f6635a.removeCallbacksAndMessages(token);
    }

    @Override // com.google.android.exoplayer2.util.n
    public n.a e(int what, int arg1, int arg2) {
        return m().d(this.f6635a.obtainMessage(what, arg1, arg2), this);
    }

    @Override // com.google.android.exoplayer2.util.n
    public boolean f(n.a message) {
        return ((b) message).c(this.f6635a);
    }

    @Override // com.google.android.exoplayer2.util.n
    public n.a g(int what, int arg1, int arg2, @Nullable Object obj) {
        return m().d(this.f6635a.obtainMessage(what, arg1, arg2, obj), this);
    }

    @Override // com.google.android.exoplayer2.util.n
    public boolean h(Runnable runnable) {
        return this.f6635a.post(runnable);
    }

    @Override // com.google.android.exoplayer2.util.n
    public boolean i(int what) {
        return this.f6635a.sendEmptyMessage(what);
    }

    @Override // com.google.android.exoplayer2.util.n
    public boolean j(int what, long uptimeMs) {
        return this.f6635a.sendEmptyMessageAtTime(what, uptimeMs);
    }

    @Override // com.google.android.exoplayer2.util.n
    public void k(int what) {
        this.f6635a.removeMessages(what);
    }
}

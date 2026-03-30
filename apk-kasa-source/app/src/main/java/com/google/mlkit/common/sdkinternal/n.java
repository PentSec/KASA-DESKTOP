package com.google.mlkit.common.sdkinternal;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class n implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final ThreadFactory f8355a = new n();

    private n() {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, "MlKitCleaner");
        thread.setDaemon(true);
        return thread;
    }
}

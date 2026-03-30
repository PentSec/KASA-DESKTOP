package com.tplinkra.camera.network;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.threadpools.ExecutorFactory;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes7.dex */
public class MediaStreamCache {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final SDKLogger f72241c = SDKLogger.v(MediaStreamCache.class);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile MediaStreamCache f72242d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f72243e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, MediaStream> f72244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Executor f72245b = ExecutorFactory.c("camera.streamCache");

    private MediaStreamCache() {
        this.f72244a = new ConcurrentHashMap();
        this.f72244a = new HashMap();
    }

    public static MediaStreamCache getInstance() {
        if (f72242d == null) {
            synchronized (f72243e) {
                f72242d = new MediaStreamCache();
            }
        }
        return f72242d;
    }
}

package com.tplinkra.common.helpers;

import com.tplinkra.common.logging.SDKLogger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes7.dex */
public class AsyncHelper {
    private static final SDKLogger logger = SDKLogger.w(AsyncHelper.class.getName());
    private CountDownLatch countDownLatch;
    private List<Object> objects = Collections.synchronizedList(new ArrayList());
    public boolean proceed = true;
    AtomicInteger errorCount = new AtomicInteger();

    public AsyncHelper() {
    }

    public void addObject(int i11, Object obj) {
        this.objects.add(i11, obj);
    }

    public void await() {
        try {
            this.countDownLatch.await();
        } catch (InterruptedException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
        }
    }

    public void awaitOne() {
        setCountDownLatch(1);
        try {
            this.countDownLatch.await();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
    }

    public void countDown() {
        this.countDownLatch.countDown();
    }

    public long getCounter() {
        return this.countDownLatch.getCount();
    }

    public int getErrorCount() {
        return this.errorCount.get();
    }

    public Object getObject(int i11) {
        if (i11 >= this.objects.size()) {
            return null;
        }
        return this.objects.get(i11);
    }

    public int getObjectSize() {
        List<Object> list = this.objects;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<Object> getObjects() {
        return this.objects;
    }

    public int incrementErrorCount() {
        return this.errorCount.incrementAndGet();
    }

    public void setCountDownLatch(int i11) {
        this.countDownLatch = new CountDownLatch(i11);
    }

    public void addObject(Object obj) {
        this.objects.add(obj);
    }

    public boolean await(long j11) {
        try {
            return this.countDownLatch.await(j11, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            return false;
        }
    }

    public boolean awaitOne(long j11) {
        setCountDownLatch(1);
        try {
            return this.countDownLatch.await(j11, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    public AsyncHelper(int i11) {
        setCountDownLatch(i11);
    }
}

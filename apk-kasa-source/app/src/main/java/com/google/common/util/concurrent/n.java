package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: ListeningExecutorService.java */
/* JADX INFO: loaded from: classes2.dex */
public interface n extends ExecutorService {
    <T> l<T> submit(Callable<T> task);
}

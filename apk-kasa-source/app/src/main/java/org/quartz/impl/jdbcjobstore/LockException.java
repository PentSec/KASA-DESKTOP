package org.quartz.impl.jdbcjobstore;

import org.quartz.JobPersistenceException;

/* JADX INFO: loaded from: classes8.dex */
public class LockException extends JobPersistenceException {
    private static final long serialVersionUID = 3993800462589137228L;

    public LockException(String str) {
        super(str);
    }

    public LockException(String str, Throwable th2) {
        super(str, th2);
    }
}

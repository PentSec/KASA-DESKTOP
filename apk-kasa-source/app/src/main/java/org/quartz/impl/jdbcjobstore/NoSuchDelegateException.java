package org.quartz.impl.jdbcjobstore;

import org.quartz.JobPersistenceException;

/* JADX INFO: loaded from: classes8.dex */
public class NoSuchDelegateException extends JobPersistenceException {
    private static final long serialVersionUID = -4255865028975822979L;

    public NoSuchDelegateException(String str) {
        super(str);
    }

    public NoSuchDelegateException(String str, Throwable th2) {
        super(str, th2);
    }
}

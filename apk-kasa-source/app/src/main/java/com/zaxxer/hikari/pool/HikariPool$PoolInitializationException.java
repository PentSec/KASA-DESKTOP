package com.zaxxer.hikari.pool;

/* JADX INFO: loaded from: classes7.dex */
public class HikariPool$PoolInitializationException extends RuntimeException {
    private static final long serialVersionUID = 929872118275916520L;

    public HikariPool$PoolInitializationException(Throwable th2) {
        super("Failed to initialize pool: " + th2.getMessage(), th2);
    }
}

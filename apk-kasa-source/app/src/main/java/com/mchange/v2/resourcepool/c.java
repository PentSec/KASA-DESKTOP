package com.mchange.v2.resourcepool;

/* JADX INFO: compiled from: ResourcePool.java */
/* JADX INFO: loaded from: classes3.dex */
public interface c {

    /* JADX INFO: compiled from: ResourcePool.java */
    public interface a {
        void a(Object obj) throws Exception;

        Object b() throws Exception;

        void c(Object obj) throws Exception;

        void d(Object obj) throws Exception;

        void e(Object obj, boolean z11) throws Exception;
    }

    int a() throws ResourcePoolException;

    void b() throws ResourcePoolException;

    int c() throws ResourcePoolException;

    void close(boolean z11) throws ResourcePoolException;

    int d() throws ResourcePoolException;

    long e() throws ResourcePoolException;

    void f(Object obj) throws ResourcePoolException;

    long g() throws ResourcePoolException;

    long getStartTime() throws ResourcePoolException;

    int h() throws ResourcePoolException;

    long i() throws ResourcePoolException;

    int j() throws ResourcePoolException;

    Throwable k() throws ResourcePoolException;

    long l() throws ResourcePoolException;

    void m(Object obj) throws ResourcePoolException;

    Throwable n() throws ResourcePoolException;

    Throwable o() throws ResourcePoolException;

    Throwable p() throws ResourcePoolException;

    long q() throws ResourcePoolException;

    Throwable r() throws ResourcePoolException;

    Object s(long j11) throws ResourcePoolException, InterruptedException;
}

package com.github.mikephil.charting.utils;

import com.github.mikephil.charting.utils.ObjectPool;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MPPointD extends ObjectPool.Poolable {
    private static ObjectPool<MPPointD> pool;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public double f3852x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public double f3853y;

    static {
        ObjectPool<MPPointD> objectPoolCreate = ObjectPool.create(64, new MPPointD(0.0d, 0.0d));
        pool = objectPoolCreate;
        objectPoolCreate.setReplenishPercentage(0.5f);
    }

    private MPPointD(double d11, double d12) {
        this.f3852x = d11;
        this.f3853y = d12;
    }

    public static MPPointD getInstance(double d11, double d12) {
        MPPointD mPPointD = (MPPointD) pool.get();
        mPPointD.f3852x = d11;
        mPPointD.f3853y = d12;
        return mPPointD;
    }

    public static void recycleInstance(MPPointD mPPointD) {
        pool.recycle(mPPointD);
    }

    public static void recycleInstances(List<MPPointD> list) {
        pool.recycle(list);
    }

    @Override // com.github.mikephil.charting.utils.ObjectPool.Poolable
    protected ObjectPool.Poolable instantiate() {
        return new MPPointD(0.0d, 0.0d);
    }

    public String toString() {
        return "MPPointD, x: " + this.f3852x + ", y: " + this.f3853y;
    }
}

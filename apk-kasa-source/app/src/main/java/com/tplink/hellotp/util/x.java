package com.tplink.hellotp.util;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;

/* JADX INFO: compiled from: SingletonHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u0001*\u0006\b\u0001\u0010\u0003 \u00002\u00020\u0001B\u001b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u0001¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\t\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00078\b@\bX\u0088\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\u0018\u0010\f\u001a\u0004\u0018\u00018\u00008\b@\bX\u0088\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/tplink/hellotp/util/x;", "", ExifInterface.GPS_DIRECTION_TRUE, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "arg", "a", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lyf0/l;", "creator", "b", "Ljava/lang/Object;", "instance", "<init>", "(Lyf0/l;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class x<T, A> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private yf0.l<? super A, ? extends T> creator;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private volatile T instance;

    public x(yf0.l<? super A, ? extends T> creator) {
        kotlin.jvm.internal.j.h(creator, "creator");
        this.creator = creator;
    }

    public final T a(A arg) {
        T tInvoke;
        T t11 = this.instance;
        if (t11 != null) {
            return t11;
        }
        synchronized (this) {
            tInvoke = this.instance;
            if (tInvoke == null) {
                yf0.l<? super A, ? extends T> lVar = this.creator;
                kotlin.jvm.internal.j.e(lVar);
                tInvoke = lVar.invoke(arg);
                this.instance = tInvoke;
                this.creator = null;
            }
        }
        return tInvoke;
    }
}

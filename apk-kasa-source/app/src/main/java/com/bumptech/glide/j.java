package com.bumptech.glide;

import androidx.annotation.NonNull;
import com.bumptech.glide.j;

/* JADX INFO: compiled from: TransitionOptions.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class j<CHILD extends j<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p0.e<? super TranscodeType> f2741a = p0.c.c();

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e11) {
            throw new RuntimeException(e11);
        }
    }

    final p0.e<? super TranscodeType> e() {
        return this.f2741a;
    }

    @NonNull
    public final CHILD g(@NonNull p0.e<? super TranscodeType> eVar) {
        this.f2741a = (p0.e) r0.i.d(eVar);
        return (CHILD) f();
    }

    private CHILD f() {
        return this;
    }
}

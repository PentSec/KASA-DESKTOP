package com.tplink.libtpdemux.tsdemux;

import androidx.databinding.library.baseAdapters.BR;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Program.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f69620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f69621b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f69622c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f69623d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f69624e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f69625f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ByteBuffer f69626g = ByteBuffer.allocate(1024000);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ByteBuffer f69627h = ByteBuffer.allocate(102400);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f69628i = new byte[BR.sortMode];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final byte[] f69629j = new byte[BR.sortMode];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final byte[] f69630k = new byte[BR.sortMode];

    public d(int pid) {
        this.f69620a = pid;
    }
}

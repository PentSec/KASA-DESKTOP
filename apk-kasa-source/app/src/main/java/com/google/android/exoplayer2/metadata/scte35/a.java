package com.google.android.exoplayer2.metadata.scte35;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.c0;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.o0;
import java.nio.ByteBuffer;
import v2.c;
import v2.e;

/* JADX INFO: compiled from: SpliceInfoDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f5009a = new d0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c0 f5010b = new c0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private o0 f5011c;

    @Override // v2.e
    protected Metadata b(c inputBuffer, ByteBuffer buffer) {
        o0 o0Var = this.f5011c;
        if (o0Var == null || inputBuffer.f91131i != o0Var.e()) {
            o0 o0Var2 = new o0(inputBuffer.f4385d);
            this.f5011c = o0Var2;
            o0Var2.a(inputBuffer.f4385d - inputBuffer.f91131i);
        }
        byte[] bArrArray = buffer.array();
        int iLimit = buffer.limit();
        this.f5009a.N(bArrArray, iLimit);
        this.f5010b.o(bArrArray, iLimit);
        this.f5010b.r(39);
        long jH = (((long) this.f5010b.h(1)) << 32) | ((long) this.f5010b.h(32));
        this.f5010b.r(20);
        int iH = this.f5010b.h(12);
        int iH2 = this.f5010b.h(8);
        this.f5009a.Q(14);
        Metadata.Entry entryA = iH2 != 0 ? iH2 != 255 ? iH2 != 4 ? iH2 != 5 ? iH2 != 6 ? null : TimeSignalCommand.a(this.f5009a, jH, this.f5011c) : SpliceInsertCommand.a(this.f5009a, jH, this.f5011c) : SpliceScheduleCommand.a(this.f5009a) : PrivateCommand.a(this.f5009a, iH, jH) : new SpliceNullCommand();
        return entryA == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(entryA);
    }
}

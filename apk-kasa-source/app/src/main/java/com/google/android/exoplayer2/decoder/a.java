package com.google.android.exoplayer2.decoder;

/* JADX INFO: compiled from: Buffer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    private int flags;

    public final void addFlag(int flag) {
        this.flags = flag | this.flags;
    }

    public void clear() {
        this.flags = 0;
    }

    public final void clearFlag(int flag) {
        this.flags = (~flag) & this.flags;
    }

    protected final boolean getFlag(int flag) {
        return (this.flags & flag) == flag;
    }

    public final boolean hasSupplementalData() {
        return getFlag(268435456);
    }

    public final boolean isDecodeOnly() {
        return getFlag(Integer.MIN_VALUE);
    }

    public final boolean isEndOfStream() {
        return getFlag(4);
    }

    public final boolean isKeyFrame() {
        return getFlag(1);
    }

    public final void setFlags(int flags) {
        this.flags = flags;
    }
}

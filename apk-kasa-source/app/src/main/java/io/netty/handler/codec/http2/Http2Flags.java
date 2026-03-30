package io.netty.handler.codec.http2;

/* JADX INFO: loaded from: classes7.dex */
public final class Http2Flags {
    public static final short ACK = 1;
    public static final short END_HEADERS = 4;
    public static final short END_STREAM = 1;
    public static final short PADDED = 8;
    public static final short PRIORITY = 32;
    private short value;

    public Http2Flags() {
    }

    public boolean ack() {
        return isFlagSet((short) 1);
    }

    public boolean endOfHeaders() {
        return isFlagSet((short) 4);
    }

    public boolean endOfStream() {
        return isFlagSet((short) 1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && Http2Flags.class == obj.getClass() && this.value == ((Http2Flags) obj).value;
    }

    public int getNumPriorityBytes() {
        return priorityPresent() ? 5 : 0;
    }

    public int getPaddingPresenceFieldLength() {
        return paddingPresent() ? 1 : 0;
    }

    public int hashCode() {
        return 31 + this.value;
    }

    public boolean isFlagSet(short s11) {
        return (s11 & this.value) != 0;
    }

    public boolean paddingPresent() {
        return isFlagSet((short) 8);
    }

    public boolean priorityPresent() {
        return isFlagSet((short) 32);
    }

    public Http2Flags setFlag(boolean z11, short s11) {
        if (z11) {
            this.value = (short) (this.value | s11);
        } else {
            this.value = (short) (this.value & (~s11));
        }
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("value = ");
        sb2.append((int) this.value);
        sb2.append(" (");
        if (ack()) {
            sb2.append("ACK,");
        }
        if (endOfHeaders()) {
            sb2.append("END_OF_HEADERS,");
        }
        if (endOfStream()) {
            sb2.append("END_OF_STREAM,");
        }
        if (priorityPresent()) {
            sb2.append("PRIORITY_PRESENT,");
        }
        if (paddingPresent()) {
            sb2.append("PADDING_PRESENT,");
        }
        sb2.append(')');
        return sb2.toString();
    }

    public short value() {
        return this.value;
    }

    public Http2Flags(short s11) {
        this.value = s11;
    }

    public Http2Flags ack(boolean z11) {
        return setFlag(z11, (short) 1);
    }

    public Http2Flags endOfHeaders(boolean z11) {
        return setFlag(z11, (short) 4);
    }

    public Http2Flags endOfStream(boolean z11) {
        return setFlag(z11, (short) 1);
    }

    public Http2Flags paddingPresent(boolean z11) {
        return setFlag(z11, (short) 8);
    }

    public Http2Flags priorityPresent(boolean z11) {
        return setFlag(z11, (short) 32);
    }
}

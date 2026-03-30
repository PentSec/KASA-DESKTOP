package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.proto.ProtoEnum;
import com.google.firebase.encoders.proto.Protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class LogEventDropped {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final LogEventDropped f4011c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f4012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Reason f4013b;

    public enum Reason implements ProtoEnum {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);

        private final int number_;

        Reason(int i11) {
            this.number_ = i11;
        }

        @Override // com.google.firebase.encoders.proto.ProtoEnum
        public int getNumber() {
            return this.number_;
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f4014a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Reason f4015b = Reason.REASON_UNKNOWN;

        a() {
        }

        public LogEventDropped a() {
            return new LogEventDropped(this.f4014a, this.f4015b);
        }

        public a b(long j11) {
            this.f4014a = j11;
            return this;
        }

        public a c(Reason reason) {
            this.f4015b = reason;
            return this;
        }
    }

    LogEventDropped(long j11, Reason reason) {
        this.f4012a = j11;
        this.f4013b = reason;
    }

    public static a c() {
        return new a();
    }

    @Protobuf(tag = 1)
    public long a() {
        return this.f4012a;
    }

    @Protobuf(tag = 3)
    public Reason b() {
        return this.f4013b;
    }
}

package io.netty.resolver.dns;

/* JADX INFO: loaded from: classes7.dex */
final class UnixResolverOptions {
    private final int attempts;
    private final int ndots;
    private final int timeout;

    static final class Builder {
        private int attempts;
        private int ndots;
        private int timeout;

        UnixResolverOptions build() {
            return new UnixResolverOptions(this.ndots, this.timeout, this.attempts);
        }

        void setAttempts(int i11) {
            this.attempts = i11;
        }

        void setNdots(int i11) {
            this.ndots = i11;
        }

        void setTimeout(int i11) {
            this.timeout = i11;
        }

        private Builder() {
            this.ndots = 1;
            this.timeout = 5;
            this.attempts = 16;
        }
    }

    UnixResolverOptions(int i11, int i12, int i13) {
        this.ndots = i11;
        this.timeout = i12;
        this.attempts = i13;
    }

    static Builder newBuilder() {
        return new Builder();
    }

    int attempts() {
        return this.attempts;
    }

    int ndots() {
        return this.ndots;
    }

    int timeout() {
        return this.timeout;
    }
}

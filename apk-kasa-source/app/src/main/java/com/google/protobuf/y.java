package com.google.protobuf;

/* JADX INFO: compiled from: LazyFieldLite.java */
/* JADX INFO: loaded from: classes2.dex */
public class y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final s f9187e = s.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ByteString f9188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private s f9189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected volatile f0 f9190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile ByteString f9191d;

    public y(s sVar, ByteString byteString) {
        a(sVar, byteString);
        this.f9189b = sVar;
        this.f9188a = byteString;
    }

    private static void a(s sVar, ByteString byteString) {
        if (sVar == null) {
            throw new NullPointerException("found null ExtensionRegistry");
        }
        if (byteString == null) {
            throw new NullPointerException("found null ByteString");
        }
    }

    protected void b(f0 f0Var) {
        if (this.f9190c != null) {
            return;
        }
        synchronized (this) {
            if (this.f9190c != null) {
                return;
            }
            try {
                if (this.f9188a != null) {
                    this.f9190c = f0Var.getParserForType().b(this.f9188a, this.f9189b);
                    this.f9191d = this.f9188a;
                } else {
                    this.f9190c = f0Var;
                    this.f9191d = ByteString.EMPTY;
                }
            } catch (InvalidProtocolBufferException unused) {
                this.f9190c = f0Var;
                this.f9191d = ByteString.EMPTY;
            }
        }
    }

    public int c() {
        if (this.f9191d != null) {
            return this.f9191d.size();
        }
        ByteString byteString = this.f9188a;
        if (byteString != null) {
            return byteString.size();
        }
        if (this.f9190c != null) {
            return this.f9190c.getSerializedSize();
        }
        return 0;
    }

    public f0 d(f0 f0Var) {
        b(f0Var);
        return this.f9190c;
    }

    public f0 e(f0 f0Var) {
        f0 f0Var2 = this.f9190c;
        this.f9188a = null;
        this.f9191d = null;
        this.f9190c = f0Var;
        return f0Var2;
    }

    public ByteString f() {
        if (this.f9191d != null) {
            return this.f9191d;
        }
        ByteString byteString = this.f9188a;
        if (byteString != null) {
            return byteString;
        }
        synchronized (this) {
            if (this.f9191d != null) {
                return this.f9191d;
            }
            if (this.f9190c == null) {
                this.f9191d = ByteString.EMPTY;
            } else {
                this.f9191d = this.f9190c.toByteString();
            }
            return this.f9191d;
        }
    }
}

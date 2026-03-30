package ik0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bouncycastle.util.io.pem.PemGenerationException;

/* JADX INFO: loaded from: classes8.dex */
public class b implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List f78589d = Collections.unmodifiableList(new ArrayList());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f78590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f78591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f78592c;

    public b(String str, List list, byte[] bArr) {
        this.f78590a = str;
        this.f78591b = Collections.unmodifiableList(list);
        this.f78592c = bArr;
    }

    public byte[] b() {
        return this.f78592c;
    }

    public List c() {
        return this.f78591b;
    }

    public String d() {
        return this.f78590a;
    }

    public b(String str, byte[] bArr) {
        this(str, f78589d, bArr);
    }

    @Override // ik0.c
    public b a() throws PemGenerationException {
        return this;
    }
}

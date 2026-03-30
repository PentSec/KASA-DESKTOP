package com.jayway.jsonpath.internal.path;

import com.jayway.jsonpath.PathNotFoundException;
import com.jayway.jsonpath.internal.path.ArraySliceOperation;
import java.util.Iterator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: ArrayPathToken.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Logger f9636g = LoggerFactory.getLogger((Class<?>) a.class);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArraySliceOperation f9637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d5.a f9638f;

    /* JADX INFO: renamed from: com.jayway.jsonpath.internal.path.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ArrayPathToken.java */
    static /* synthetic */ class C0176a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9639a;

        static {
            int[] iArr = new int[ArraySliceOperation.Operation.values().length];
            f9639a = iArr;
            try {
                iArr[ArraySliceOperation.Operation.SLICE_FROM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9639a[ArraySliceOperation.Operation.SLICE_BETWEEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9639a[ArraySliceOperation.Operation.SLICE_TO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    a(ArraySliceOperation arraySliceOperation) {
        this.f9637e = arraySliceOperation;
        this.f9638f = null;
    }

    @Override // com.jayway.jsonpath.internal.path.c
    public void b(String str, x4.f fVar, Object obj, d5.c cVar) {
        if (n(str, obj, cVar)) {
            if (this.f9637e != null) {
                p(str, fVar, obj, cVar);
            } else {
                o(str, fVar, obj, cVar);
            }
        }
    }

    @Override // com.jayway.jsonpath.internal.path.c
    public String c() {
        d5.a aVar = this.f9638f;
        return aVar != null ? aVar.toString() : this.f9637e.toString();
    }

    @Override // com.jayway.jsonpath.internal.path.c
    public boolean j() {
        d5.a aVar = this.f9638f;
        if (aVar != null) {
            return aVar.b();
        }
        return false;
    }

    protected boolean n(String str, Object obj, d5.c cVar) {
        if (obj != null) {
            if (cVar.e().j(obj)) {
                return true;
            }
            if (k()) {
                throw new PathNotFoundException(String.format("Filter: %s can only be applied to arrays. Current context is: %s", toString(), obj));
            }
            return false;
        }
        if (!k()) {
            return false;
        }
        throw new PathNotFoundException("The path " + str + " is null");
    }

    public void o(String str, x4.f fVar, Object obj, d5.c cVar) {
        if (n(str, obj, cVar)) {
            if (this.f9638f.b()) {
                d(this.f9638f.a().get(0).intValue(), str, obj, cVar);
                return;
            }
            Iterator<Integer> it = this.f9638f.a().iterator();
            while (it.hasNext()) {
                d(it.next().intValue(), str, obj, cVar);
            }
        }
    }

    public void p(String str, x4.f fVar, Object obj, d5.c cVar) {
        if (n(str, obj, cVar)) {
            int i11 = C0176a.f9639a[this.f9637e.b().ordinal()];
            if (i11 == 1) {
                r(this.f9637e, str, fVar, obj, cVar);
            } else if (i11 == 2) {
                q(this.f9637e, str, fVar, obj, cVar);
            } else {
                if (i11 != 3) {
                    return;
                }
                s(this.f9637e, str, fVar, obj, cVar);
            }
        }
    }

    public void q(ArraySliceOperation arraySliceOperation, String str, x4.f fVar, Object obj, d5.c cVar) {
        int iK = cVar.e().k(obj);
        int iIntValue = arraySliceOperation.a().intValue();
        int iMin = Math.min(iK, arraySliceOperation.d().intValue());
        if (iIntValue >= iMin || iK == 0) {
            return;
        }
        f9636g.debug("Slice between indexes on array with length: {}. From index: {} to: {}. Input: {}", Integer.valueOf(iK), Integer.valueOf(iIntValue), Integer.valueOf(iMin), toString());
        while (iIntValue < iMin) {
            d(iIntValue, str, obj, cVar);
            iIntValue++;
        }
    }

    public void r(ArraySliceOperation arraySliceOperation, String str, x4.f fVar, Object obj, d5.c cVar) {
        int iK = cVar.e().k(obj);
        int iIntValue = arraySliceOperation.a().intValue();
        if (iIntValue < 0) {
            iIntValue += iK;
        }
        int iMax = Math.max(0, iIntValue);
        f9636g.debug("Slice from index on array with length: {}. From index: {} to: {}. Input: {}", Integer.valueOf(iK), Integer.valueOf(iMax), Integer.valueOf(iK - 1), toString());
        if (iK == 0 || iMax >= iK) {
            return;
        }
        while (iMax < iK) {
            d(iMax, str, obj, cVar);
            iMax++;
        }
    }

    public void s(ArraySliceOperation arraySliceOperation, String str, x4.f fVar, Object obj, d5.c cVar) {
        int iK = cVar.e().k(obj);
        if (iK == 0) {
            return;
        }
        int iIntValue = arraySliceOperation.d().intValue();
        if (iIntValue < 0) {
            iIntValue += iK;
        }
        int iMin = Math.min(iK, iIntValue);
        f9636g.debug("Slice to index on array with length: {}. From index: 0 to: {}. Input: {}", Integer.valueOf(iK), Integer.valueOf(iMin), toString());
        for (int i11 = 0; i11 < iMin; i11++) {
            d(i11, str, obj, cVar);
        }
    }

    a(d5.a aVar) {
        this.f9638f = aVar;
        this.f9637e = null;
    }
}

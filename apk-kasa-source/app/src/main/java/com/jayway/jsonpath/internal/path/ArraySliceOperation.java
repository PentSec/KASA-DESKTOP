package com.jayway.jsonpath.internal.path;

import com.jayway.jsonpath.InvalidPathException;
import com.tplink.libtpmediastatistics.SSLClient;

/* JADX INFO: loaded from: classes2.dex */
public class ArraySliceOperation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f9633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f9634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Operation f9635c;

    public enum Operation {
        SLICE_FROM,
        SLICE_TO,
        SLICE_BETWEEN
    }

    private ArraySliceOperation(Integer num, Integer num2, Operation operation) {
        this.f9633a = num;
        this.f9634b = num2;
        this.f9635c = operation;
    }

    public static ArraySliceOperation c(String str) {
        Operation operation;
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (!Character.isDigit(cCharAt) && cCharAt != '-' && cCharAt != ':') {
                throw new InvalidPathException("Failed to parse SliceOperation: " + str);
            }
        }
        String[] strArrSplit = str.split(SSLClient.COLON);
        Integer numE = e(strArrSplit, 0);
        Integer numE2 = e(strArrSplit, 1);
        if (numE != null && numE2 == null) {
            operation = Operation.SLICE_FROM;
        } else if (numE == null || numE2 == null) {
            if (numE != null || numE2 == null) {
                throw new InvalidPathException("Failed to parse SliceOperation: " + str);
            }
            operation = Operation.SLICE_TO;
        } else {
            operation = Operation.SLICE_BETWEEN;
        }
        return new ArraySliceOperation(numE, numE2, operation);
    }

    private static Integer e(String[] strArr, int i11) {
        if (strArr.length <= i11 || strArr[i11].equals("")) {
            return null;
        }
        return Integer.valueOf(Integer.parseInt(strArr[i11]));
    }

    public Integer a() {
        return this.f9633a;
    }

    public Operation b() {
        return this.f9635c;
    }

    public Integer d() {
        return this.f9634b;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        Integer num = this.f9633a;
        sb2.append(num == null ? "" : num.toString());
        sb2.append(SSLClient.COLON);
        Integer num2 = this.f9634b;
        sb2.append(num2 != null ? num2.toString() : "");
        sb2.append("]");
        return sb2.toString();
    }
}

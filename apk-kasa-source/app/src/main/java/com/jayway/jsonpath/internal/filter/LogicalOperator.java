package com.jayway.jsonpath.internal.filter;

import com.jayway.jsonpath.InvalidPathException;

/* JADX INFO: loaded from: classes2.dex */
public enum LogicalOperator {
    AND("&&"),
    OR("||");

    private final String operatorString;

    LogicalOperator(String str) {
        this.operatorString = str;
    }

    public static LogicalOperator fromString(String str) {
        LogicalOperator logicalOperator = AND;
        if (logicalOperator.operatorString.equals(str)) {
            return logicalOperator;
        }
        LogicalOperator logicalOperator2 = OR;
        if (logicalOperator2.operatorString.equals(str)) {
            return logicalOperator2;
        }
        throw new InvalidPathException("Failed to parse operator " + str);
    }

    public String getOperatorString() {
        return this.operatorString;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.operatorString;
    }
}

package com.jayway.jsonpath.internal.filter;

import com.j256.ormlite.stmt.query.SimpleComparison;
import com.jayway.jsonpath.InvalidPathException;

/* JADX INFO: loaded from: classes2.dex */
public enum RelationalOperator {
    GTE(SimpleComparison.GREATER_THAN_EQUAL_TO_OPERATION),
    LTE(SimpleComparison.LESS_THAN_EQUAL_TO_OPERATION),
    EQ("=="),
    TSEQ("==="),
    NE("!="),
    TSNE("!=="),
    LT(SimpleComparison.LESS_THAN_OPERATION),
    GT(SimpleComparison.GREATER_THAN_OPERATION),
    REGEX("=~"),
    NIN("NIN"),
    IN("IN"),
    CONTAINS("CONTAINS"),
    ALL("ALL"),
    SIZE("SIZE"),
    EXISTS("EXISTS"),
    TYPE("TYPE"),
    MATCHES("MATCHES"),
    EMPTY("EMPTY");

    private final String operatorString;

    RelationalOperator(String str) {
        this.operatorString = str;
    }

    public static RelationalOperator fromString(String str) {
        for (RelationalOperator relationalOperator : values()) {
            if (relationalOperator.operatorString.equals(str.toUpperCase())) {
                return relationalOperator;
            }
        }
        throw new InvalidPathException("Filter operator " + str + " is not supported!");
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.operatorString;
    }
}

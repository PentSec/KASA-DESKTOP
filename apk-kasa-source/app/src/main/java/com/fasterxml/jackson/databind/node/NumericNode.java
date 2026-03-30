package com.fasterxml.jackson.databind.node;

/* JADX INFO: loaded from: classes.dex */
public abstract class NumericNode extends ValueNode {
    protected NumericNode() {
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    public final JsonNodeType getNodeType() {
        return JsonNodeType.NUMBER;
    }

    public boolean isNaN() {
        return false;
    }
}

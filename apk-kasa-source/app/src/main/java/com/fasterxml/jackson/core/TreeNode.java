package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.JsonParser;

/* JADX INFO: loaded from: classes.dex */
public interface TreeNode {
    JsonToken asToken();

    JsonParser.NumberType numberType();
}

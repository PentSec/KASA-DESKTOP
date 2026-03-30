package com.jayway.jsonpath;

/* JADX INFO: loaded from: classes2.dex */
public interface EvaluationListener {

    public enum EvaluationContinuation {
        CONTINUE,
        ABORT
    }

    public interface a {
    }

    EvaluationContinuation a(a aVar);
}

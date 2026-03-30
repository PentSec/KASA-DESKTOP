package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.JavaType;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public abstract class AnnotatedWithParams extends AnnotatedMember {
    private static final long serialVersionUID = 1;
    protected final AnnotationMap[] _paramAnnotations;

    protected AnnotatedWithParams(TypeResolutionContext typeResolutionContext, AnnotationMap annotationMap, AnnotationMap[] annotationMapArr) {
        super(typeResolutionContext, annotationMap);
        this._paramAnnotations = annotationMapArr;
    }

    public final void addOrOverrideParam(int i11, Annotation annotation) {
        AnnotationMap annotationMap = this._paramAnnotations[i11];
        if (annotationMap == null) {
            annotationMap = new AnnotationMap();
            this._paramAnnotations[i11] = annotationMap;
        }
        annotationMap.add(annotation);
    }

    public abstract Object call() throws Exception;

    public abstract Object call(Object[] objArr) throws Exception;

    public abstract Object call1(Object obj) throws Exception;

    public final int getAnnotationCount() {
        return this._annotations.size();
    }

    @Deprecated
    public abstract Type getGenericParameterType(int i11);

    public final AnnotatedParameter getParameter(int i11) {
        return new AnnotatedParameter(this, getParameterType(i11), this._typeContext, getParameterAnnotations(i11), i11);
    }

    public final AnnotationMap getParameterAnnotations(int i11) {
        AnnotationMap[] annotationMapArr = this._paramAnnotations;
        if (annotationMapArr == null || i11 < 0 || i11 >= annotationMapArr.length) {
            return null;
        }
        return annotationMapArr[i11];
    }

    public abstract int getParameterCount();

    public abstract JavaType getParameterType(int i11);

    public abstract Class<?> getRawParameterType(int i11);

    protected AnnotatedParameter replaceParameterAnnotations(int i11, AnnotationMap annotationMap) {
        this._paramAnnotations[i11] = annotationMap;
        return getParameter(i11);
    }

    protected AnnotatedWithParams(AnnotatedWithParams annotatedWithParams, AnnotationMap[] annotationMapArr) {
        super(annotatedWithParams);
        this._paramAnnotations = annotationMapArr;
    }
}

package com.tplink.hellotp.util;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.gson.JsonSyntaxException;
import com.tplinkra.common.json.JsonUtils;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: IntentExtraTransferUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f23008a = "o";

    /* JADX INFO: compiled from: IntentExtraTransferUtil.java */
    class a implements ParameterizedType {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f23009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f23010b;

        a(Class cls, Class cls2) {
            this.f23009a = cls;
            this.f23010b = cls2;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return new Type[]{this.f23009a};
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f23010b;
        }
    }

    @Nullable
    public static <T> T a(Intent intent, String str, Class<T> cls) {
        return (T) c(intent.getExtras(), str, cls);
    }

    @Nullable
    public static <T, D> T b(Intent intent, String str, Class<T> cls, Class<D> cls2) {
        return (T) d(intent.getExtras(), str, cls, cls2);
    }

    @Nullable
    public static <T> T c(Bundle bundle, String str, Class<T> cls) {
        String string = bundle != null ? bundle.getString(str) : null;
        if (!TextUtils.isEmpty(string)) {
            try {
                return (T) JsonUtils.c(string, cls);
            } catch (JsonSyntaxException | ClassCastException e11) {
                r.b(f23008a, Log.getStackTraceString(e11));
            }
        }
        return null;
    }

    @Nullable
    public static <T, D> T d(Bundle bundle, String str, Class<T> cls, Class<D> cls2) {
        String string = bundle != null ? bundle.getString(str) : null;
        if (!TextUtils.isEmpty(string)) {
            try {
                return (T) JsonUtils.d(string, e(cls, cls2));
            } catch (JsonSyntaxException | ClassCastException e11) {
                r.b(f23008a, Log.getStackTraceString(e11));
            }
        }
        return null;
    }

    private static Type e(Class<?> cls, Class<?> cls2) {
        return new a(cls2, cls);
    }

    public static void f(Intent intent, String str, Object obj) {
        intent.putExtra(str, JsonUtils.p(obj));
    }

    public static void g(Bundle bundle, String str, Object obj) {
        bundle.putString(str, JsonUtils.p(obj));
    }
}

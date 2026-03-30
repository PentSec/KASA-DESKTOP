package com.tplink.libtpnetwork.robotnetwork.datamodel;

import com.google.gson.Gson;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: TypeDispatcher.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/TypeDispatcher;", "", "()V", "gson", "Lcom/google/gson/Gson;", "typeMap", "", "", "Ljava/lang/reflect/Type;", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TypeDispatcher {
    public static final TypeDispatcher INSTANCE = new TypeDispatcher();
    private static final Map<String, Type> typeMap = new LinkedHashMap();
    private static final Gson gson = new Gson();

    private TypeDispatcher() {
    }
}

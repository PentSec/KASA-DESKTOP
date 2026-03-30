package com.tplink.libtprobotmap;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import ra0.f0;

/* JADX INFO: loaded from: classes6.dex */
public enum TPRobotMapManager {
    INSTANCE;

    private final Map<String, f0> mRobotMapUtilPool = new ConcurrentHashMap();

    TPRobotMapManager() {
    }

    public static TPRobotMapManager getInstance() {
        return INSTANCE;
    }

    public void deleteDevice(@Nullable String str) {
        f0 f0Var = this.mRobotMapUtilPool.get(str);
        if (f0Var != null) {
            f0Var.I();
            this.mRobotMapUtilPool.remove(str);
        }
    }

    @NonNull
    public f0 getRobotMapUtil(@Nullable String str) {
        f0 f0Var = this.mRobotMapUtilPool.get(str);
        if (f0Var != null) {
            return f0Var;
        }
        if (str == null) {
            str = "";
        }
        f0 f0Var2 = new f0(str);
        this.mRobotMapUtilPool.put(str, f0Var2);
        return f0Var2;
    }
}

package com.tplink.hellotp.features.lightingeffects.createedit.setname;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.navigation.NavArgs;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class SetEffectNameFragmentArgs implements NavArgs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f18146a;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f18147a = new HashMap();

        @NonNull
        public SetEffectNameFragmentArgs a() {
            return new SetEffectNameFragmentArgs(this.f18147a);
        }

        @NonNull
        public b b(@Nullable String str) {
            this.f18147a.put("current_name", str);
            return this;
        }

        @NonNull
        public b c(boolean z11) {
            this.f18147a.put("edit_mode", Boolean.valueOf(z11));
            return this;
        }

        @NonNull
        public b d(int i11) {
            this.f18147a.put("nav_graph_id", Integer.valueOf(i11));
            return this;
        }
    }

    @NonNull
    public static SetEffectNameFragmentArgs fromBundle(@NonNull Bundle bundle) {
        SetEffectNameFragmentArgs setEffectNameFragmentArgs = new SetEffectNameFragmentArgs();
        bundle.setClassLoader(SetEffectNameFragmentArgs.class.getClassLoader());
        if (bundle.containsKey("current_name")) {
            setEffectNameFragmentArgs.f18146a.put("current_name", bundle.getString("current_name"));
        } else {
            setEffectNameFragmentArgs.f18146a.put("current_name", null);
        }
        if (bundle.containsKey("edit_mode")) {
            setEffectNameFragmentArgs.f18146a.put("edit_mode", Boolean.valueOf(bundle.getBoolean("edit_mode")));
        } else {
            setEffectNameFragmentArgs.f18146a.put("edit_mode", Boolean.FALSE);
        }
        if (bundle.containsKey("nav_graph_id")) {
            setEffectNameFragmentArgs.f18146a.put("nav_graph_id", Integer.valueOf(bundle.getInt("nav_graph_id")));
        } else {
            setEffectNameFragmentArgs.f18146a.put("nav_graph_id", -1);
        }
        return setEffectNameFragmentArgs;
    }

    @Nullable
    public String a() {
        return (String) this.f18146a.get("current_name");
    }

    public boolean b() {
        return ((Boolean) this.f18146a.get("edit_mode")).booleanValue();
    }

    public int c() {
        return ((Integer) this.f18146a.get("nav_graph_id")).intValue();
    }

    @NonNull
    public Bundle d() {
        Bundle bundle = new Bundle();
        if (this.f18146a.containsKey("current_name")) {
            bundle.putString("current_name", (String) this.f18146a.get("current_name"));
        } else {
            bundle.putString("current_name", null);
        }
        if (this.f18146a.containsKey("edit_mode")) {
            bundle.putBoolean("edit_mode", ((Boolean) this.f18146a.get("edit_mode")).booleanValue());
        } else {
            bundle.putBoolean("edit_mode", false);
        }
        if (this.f18146a.containsKey("nav_graph_id")) {
            bundle.putInt("nav_graph_id", ((Integer) this.f18146a.get("nav_graph_id")).intValue());
        } else {
            bundle.putInt("nav_graph_id", -1);
        }
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SetEffectNameFragmentArgs setEffectNameFragmentArgs = (SetEffectNameFragmentArgs) obj;
        if (this.f18146a.containsKey("current_name") != setEffectNameFragmentArgs.f18146a.containsKey("current_name")) {
            return false;
        }
        if (a() == null ? setEffectNameFragmentArgs.a() == null : a().equals(setEffectNameFragmentArgs.a())) {
            return this.f18146a.containsKey("edit_mode") == setEffectNameFragmentArgs.f18146a.containsKey("edit_mode") && b() == setEffectNameFragmentArgs.b() && this.f18146a.containsKey("nav_graph_id") == setEffectNameFragmentArgs.f18146a.containsKey("nav_graph_id") && c() == setEffectNameFragmentArgs.c();
        }
        return false;
    }

    public int hashCode() {
        return (((((a() != null ? a().hashCode() : 0) + 31) * 31) + (b() ? 1 : 0)) * 31) + c();
    }

    public String toString() {
        return "SetEffectNameFragmentArgs{currentName=" + a() + ", editMode=" + b() + ", navGraphId=" + c() + "}";
    }

    private SetEffectNameFragmentArgs() {
        this.f18146a = new HashMap();
    }

    private SetEffectNameFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.f18146a = map2;
        map2.putAll(map);
    }
}

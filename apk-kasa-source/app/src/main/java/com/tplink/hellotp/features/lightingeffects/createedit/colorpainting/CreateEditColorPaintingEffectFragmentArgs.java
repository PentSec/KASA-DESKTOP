package com.tplink.hellotp.features.lightingeffects.createedit.colorpainting;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.navigation.NavArgs;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class CreateEditColorPaintingEffectFragmentArgs implements NavArgs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f18048a;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f18049a;

        public b(@NonNull String str, boolean z11) {
            HashMap map = new HashMap();
            this.f18049a = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"device_id\" is marked as non-null but was passed a null value.");
            }
            map.put("device_id", str);
            map.put("edit_mode", Boolean.valueOf(z11));
        }

        @NonNull
        public CreateEditColorPaintingEffectFragmentArgs a() {
            return new CreateEditColorPaintingEffectFragmentArgs(this.f18049a);
        }

        @NonNull
        public b b(@Nullable String str) {
            this.f18049a.put("effect_id", str);
            return this;
        }
    }

    @NonNull
    public static CreateEditColorPaintingEffectFragmentArgs fromBundle(@NonNull Bundle bundle) {
        CreateEditColorPaintingEffectFragmentArgs createEditColorPaintingEffectFragmentArgs = new CreateEditColorPaintingEffectFragmentArgs();
        bundle.setClassLoader(CreateEditColorPaintingEffectFragmentArgs.class.getClassLoader());
        if (bundle.containsKey("effect_id")) {
            createEditColorPaintingEffectFragmentArgs.f18048a.put("effect_id", bundle.getString("effect_id"));
        } else {
            createEditColorPaintingEffectFragmentArgs.f18048a.put("effect_id", null);
        }
        if (!bundle.containsKey("device_id")) {
            throw new IllegalArgumentException("Required argument \"device_id\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("device_id");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"device_id\" is marked as non-null but was passed a null value.");
        }
        createEditColorPaintingEffectFragmentArgs.f18048a.put("device_id", string);
        if (!bundle.containsKey("edit_mode")) {
            throw new IllegalArgumentException("Required argument \"edit_mode\" is missing and does not have an android:defaultValue");
        }
        createEditColorPaintingEffectFragmentArgs.f18048a.put("edit_mode", Boolean.valueOf(bundle.getBoolean("edit_mode")));
        return createEditColorPaintingEffectFragmentArgs;
    }

    @NonNull
    public String a() {
        return (String) this.f18048a.get("device_id");
    }

    public boolean b() {
        return ((Boolean) this.f18048a.get("edit_mode")).booleanValue();
    }

    @Nullable
    public String c() {
        return (String) this.f18048a.get("effect_id");
    }

    @NonNull
    public Bundle d() {
        Bundle bundle = new Bundle();
        if (this.f18048a.containsKey("effect_id")) {
            bundle.putString("effect_id", (String) this.f18048a.get("effect_id"));
        } else {
            bundle.putString("effect_id", null);
        }
        if (this.f18048a.containsKey("device_id")) {
            bundle.putString("device_id", (String) this.f18048a.get("device_id"));
        }
        if (this.f18048a.containsKey("edit_mode")) {
            bundle.putBoolean("edit_mode", ((Boolean) this.f18048a.get("edit_mode")).booleanValue());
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
        CreateEditColorPaintingEffectFragmentArgs createEditColorPaintingEffectFragmentArgs = (CreateEditColorPaintingEffectFragmentArgs) obj;
        if (this.f18048a.containsKey("effect_id") != createEditColorPaintingEffectFragmentArgs.f18048a.containsKey("effect_id")) {
            return false;
        }
        if (c() == null ? createEditColorPaintingEffectFragmentArgs.c() != null : !c().equals(createEditColorPaintingEffectFragmentArgs.c())) {
            return false;
        }
        if (this.f18048a.containsKey("device_id") != createEditColorPaintingEffectFragmentArgs.f18048a.containsKey("device_id")) {
            return false;
        }
        if (a() == null ? createEditColorPaintingEffectFragmentArgs.a() == null : a().equals(createEditColorPaintingEffectFragmentArgs.a())) {
            return this.f18048a.containsKey("edit_mode") == createEditColorPaintingEffectFragmentArgs.f18048a.containsKey("edit_mode") && b() == createEditColorPaintingEffectFragmentArgs.b();
        }
        return false;
    }

    public int hashCode() {
        return (((((c() != null ? c().hashCode() : 0) + 31) * 31) + (a() != null ? a().hashCode() : 0)) * 31) + (b() ? 1 : 0);
    }

    public String toString() {
        return "CreateEditColorPaintingEffectFragmentArgs{effectId=" + c() + ", deviceId=" + a() + ", editMode=" + b() + "}";
    }

    private CreateEditColorPaintingEffectFragmentArgs() {
        this.f18048a = new HashMap();
    }

    private CreateEditColorPaintingEffectFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.f18048a = map2;
        map2.putAll(map);
    }
}

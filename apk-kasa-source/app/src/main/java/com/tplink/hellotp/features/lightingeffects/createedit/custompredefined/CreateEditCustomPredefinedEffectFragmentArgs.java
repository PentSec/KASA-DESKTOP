package com.tplink.hellotp.features.lightingeffects.createedit.custompredefined;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.navigation.NavArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class CreateEditCustomPredefinedEffectFragmentArgs implements NavArgs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f18081a;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f18082a;

        public b(@NonNull String str, @NonNull String str2, @Nullable String str3, boolean z11) {
            HashMap map = new HashMap();
            this.f18082a = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"effect_id\" is marked as non-null but was passed a null value.");
            }
            map.put("effect_id", str);
            if (str2 == null) {
                throw new IllegalArgumentException("Argument \"device_id\" is marked as non-null but was passed a null value.");
            }
            map.put("device_id", str2);
            map.put(FirebaseAnalytics.Param.GROUP_ID, str3);
            map.put("edit_mode", Boolean.valueOf(z11));
        }

        @NonNull
        public CreateEditCustomPredefinedEffectFragmentArgs a() {
            return new CreateEditCustomPredefinedEffectFragmentArgs(this.f18082a);
        }
    }

    @NonNull
    public static CreateEditCustomPredefinedEffectFragmentArgs fromBundle(@NonNull Bundle bundle) {
        CreateEditCustomPredefinedEffectFragmentArgs createEditCustomPredefinedEffectFragmentArgs = new CreateEditCustomPredefinedEffectFragmentArgs();
        bundle.setClassLoader(CreateEditCustomPredefinedEffectFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey("effect_id")) {
            throw new IllegalArgumentException("Required argument \"effect_id\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("effect_id");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"effect_id\" is marked as non-null but was passed a null value.");
        }
        createEditCustomPredefinedEffectFragmentArgs.f18081a.put("effect_id", string);
        if (!bundle.containsKey("device_id")) {
            throw new IllegalArgumentException("Required argument \"device_id\" is missing and does not have an android:defaultValue");
        }
        String string2 = bundle.getString("device_id");
        if (string2 == null) {
            throw new IllegalArgumentException("Argument \"device_id\" is marked as non-null but was passed a null value.");
        }
        createEditCustomPredefinedEffectFragmentArgs.f18081a.put("device_id", string2);
        if (!bundle.containsKey(FirebaseAnalytics.Param.GROUP_ID)) {
            throw new IllegalArgumentException("Required argument \"group_id\" is missing and does not have an android:defaultValue");
        }
        createEditCustomPredefinedEffectFragmentArgs.f18081a.put(FirebaseAnalytics.Param.GROUP_ID, bundle.getString(FirebaseAnalytics.Param.GROUP_ID));
        if (!bundle.containsKey("edit_mode")) {
            throw new IllegalArgumentException("Required argument \"edit_mode\" is missing and does not have an android:defaultValue");
        }
        createEditCustomPredefinedEffectFragmentArgs.f18081a.put("edit_mode", Boolean.valueOf(bundle.getBoolean("edit_mode")));
        return createEditCustomPredefinedEffectFragmentArgs;
    }

    @NonNull
    public String a() {
        return (String) this.f18081a.get("device_id");
    }

    public boolean b() {
        return ((Boolean) this.f18081a.get("edit_mode")).booleanValue();
    }

    @NonNull
    public String c() {
        return (String) this.f18081a.get("effect_id");
    }

    @Nullable
    public String d() {
        return (String) this.f18081a.get(FirebaseAnalytics.Param.GROUP_ID);
    }

    @NonNull
    public Bundle e() {
        Bundle bundle = new Bundle();
        if (this.f18081a.containsKey("effect_id")) {
            bundle.putString("effect_id", (String) this.f18081a.get("effect_id"));
        }
        if (this.f18081a.containsKey("device_id")) {
            bundle.putString("device_id", (String) this.f18081a.get("device_id"));
        }
        if (this.f18081a.containsKey(FirebaseAnalytics.Param.GROUP_ID)) {
            bundle.putString(FirebaseAnalytics.Param.GROUP_ID, (String) this.f18081a.get(FirebaseAnalytics.Param.GROUP_ID));
        }
        if (this.f18081a.containsKey("edit_mode")) {
            bundle.putBoolean("edit_mode", ((Boolean) this.f18081a.get("edit_mode")).booleanValue());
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
        CreateEditCustomPredefinedEffectFragmentArgs createEditCustomPredefinedEffectFragmentArgs = (CreateEditCustomPredefinedEffectFragmentArgs) obj;
        if (this.f18081a.containsKey("effect_id") != createEditCustomPredefinedEffectFragmentArgs.f18081a.containsKey("effect_id")) {
            return false;
        }
        if (c() == null ? createEditCustomPredefinedEffectFragmentArgs.c() != null : !c().equals(createEditCustomPredefinedEffectFragmentArgs.c())) {
            return false;
        }
        if (this.f18081a.containsKey("device_id") != createEditCustomPredefinedEffectFragmentArgs.f18081a.containsKey("device_id")) {
            return false;
        }
        if (a() == null ? createEditCustomPredefinedEffectFragmentArgs.a() != null : !a().equals(createEditCustomPredefinedEffectFragmentArgs.a())) {
            return false;
        }
        if (this.f18081a.containsKey(FirebaseAnalytics.Param.GROUP_ID) != createEditCustomPredefinedEffectFragmentArgs.f18081a.containsKey(FirebaseAnalytics.Param.GROUP_ID)) {
            return false;
        }
        if (d() == null ? createEditCustomPredefinedEffectFragmentArgs.d() == null : d().equals(createEditCustomPredefinedEffectFragmentArgs.d())) {
            return this.f18081a.containsKey("edit_mode") == createEditCustomPredefinedEffectFragmentArgs.f18081a.containsKey("edit_mode") && b() == createEditCustomPredefinedEffectFragmentArgs.b();
        }
        return false;
    }

    public int hashCode() {
        return (((((((c() != null ? c().hashCode() : 0) + 31) * 31) + (a() != null ? a().hashCode() : 0)) * 31) + (d() != null ? d().hashCode() : 0)) * 31) + (b() ? 1 : 0);
    }

    public String toString() {
        return "CreateEditCustomPredefinedEffectFragmentArgs{effectId=" + c() + ", deviceId=" + a() + ", groupId=" + d() + ", editMode=" + b() + "}";
    }

    private CreateEditCustomPredefinedEffectFragmentArgs() {
        this.f18081a = new HashMap();
    }

    private CreateEditCustomPredefinedEffectFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.f18081a = map2;
        map2.putAll(map);
    }
}

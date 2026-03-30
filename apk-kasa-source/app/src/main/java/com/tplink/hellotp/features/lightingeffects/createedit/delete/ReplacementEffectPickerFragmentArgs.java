package com.tplink.hellotp.features.lightingeffects.createedit.delete;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.navigation.NavArgs;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class ReplacementEffectPickerFragmentArgs implements NavArgs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f18124a = new HashMap();

    private ReplacementEffectPickerFragmentArgs() {
    }

    @NonNull
    public static ReplacementEffectPickerFragmentArgs fromBundle(@NonNull Bundle bundle) {
        ReplacementEffectPickerFragmentArgs replacementEffectPickerFragmentArgs = new ReplacementEffectPickerFragmentArgs();
        bundle.setClassLoader(ReplacementEffectPickerFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey("effect_id")) {
            throw new IllegalArgumentException("Required argument \"effect_id\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("effect_id");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"effect_id\" is marked as non-null but was passed a null value.");
        }
        replacementEffectPickerFragmentArgs.f18124a.put("effect_id", string);
        if (bundle.containsKey("effect_used_by_bulb")) {
            replacementEffectPickerFragmentArgs.f18124a.put("effect_used_by_bulb", Boolean.valueOf(bundle.getBoolean("effect_used_by_bulb")));
        } else {
            replacementEffectPickerFragmentArgs.f18124a.put("effect_used_by_bulb", Boolean.FALSE);
        }
        if (bundle.containsKey("replacement_effect_id")) {
            replacementEffectPickerFragmentArgs.f18124a.put("replacement_effect_id", bundle.getString("replacement_effect_id"));
        } else {
            replacementEffectPickerFragmentArgs.f18124a.put("replacement_effect_id", null);
        }
        return replacementEffectPickerFragmentArgs;
    }

    @NonNull
    public String a() {
        return (String) this.f18124a.get("effect_id");
    }

    public boolean b() {
        return ((Boolean) this.f18124a.get("effect_used_by_bulb")).booleanValue();
    }

    @Nullable
    public String c() {
        return (String) this.f18124a.get("replacement_effect_id");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ReplacementEffectPickerFragmentArgs replacementEffectPickerFragmentArgs = (ReplacementEffectPickerFragmentArgs) obj;
        if (this.f18124a.containsKey("effect_id") != replacementEffectPickerFragmentArgs.f18124a.containsKey("effect_id")) {
            return false;
        }
        if (a() == null ? replacementEffectPickerFragmentArgs.a() != null : !a().equals(replacementEffectPickerFragmentArgs.a())) {
            return false;
        }
        if (this.f18124a.containsKey("effect_used_by_bulb") == replacementEffectPickerFragmentArgs.f18124a.containsKey("effect_used_by_bulb") && b() == replacementEffectPickerFragmentArgs.b() && this.f18124a.containsKey("replacement_effect_id") == replacementEffectPickerFragmentArgs.f18124a.containsKey("replacement_effect_id")) {
            return c() == null ? replacementEffectPickerFragmentArgs.c() == null : c().equals(replacementEffectPickerFragmentArgs.c());
        }
        return false;
    }

    public int hashCode() {
        return (((((a() != null ? a().hashCode() : 0) + 31) * 31) + (b() ? 1 : 0)) * 31) + (c() != null ? c().hashCode() : 0);
    }

    public String toString() {
        return "ReplacementEffectPickerFragmentArgs{effectId=" + a() + ", effectUsedByBulb=" + b() + ", replacementEffectId=" + c() + "}";
    }
}

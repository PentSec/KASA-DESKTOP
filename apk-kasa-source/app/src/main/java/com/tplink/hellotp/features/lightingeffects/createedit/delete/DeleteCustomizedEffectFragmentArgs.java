package com.tplink.hellotp.features.lightingeffects.createedit.delete;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.navigation.NavArgs;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class DeleteCustomizedEffectFragmentArgs implements NavArgs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f18105a = new HashMap();

    private DeleteCustomizedEffectFragmentArgs() {
    }

    @NonNull
    public static DeleteCustomizedEffectFragmentArgs fromBundle(@NonNull Bundle bundle) {
        DeleteCustomizedEffectFragmentArgs deleteCustomizedEffectFragmentArgs = new DeleteCustomizedEffectFragmentArgs();
        bundle.setClassLoader(DeleteCustomizedEffectFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey("effect_id")) {
            throw new IllegalArgumentException("Required argument \"effect_id\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("effect_id");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"effect_id\" is marked as non-null but was passed a null value.");
        }
        deleteCustomizedEffectFragmentArgs.f18105a.put("effect_id", string);
        return deleteCustomizedEffectFragmentArgs;
    }

    @NonNull
    public String a() {
        return (String) this.f18105a.get("effect_id");
    }

    @NonNull
    public Bundle b() {
        Bundle bundle = new Bundle();
        if (this.f18105a.containsKey("effect_id")) {
            bundle.putString("effect_id", (String) this.f18105a.get("effect_id"));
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
        DeleteCustomizedEffectFragmentArgs deleteCustomizedEffectFragmentArgs = (DeleteCustomizedEffectFragmentArgs) obj;
        if (this.f18105a.containsKey("effect_id") != deleteCustomizedEffectFragmentArgs.f18105a.containsKey("effect_id")) {
            return false;
        }
        return a() == null ? deleteCustomizedEffectFragmentArgs.a() == null : a().equals(deleteCustomizedEffectFragmentArgs.a());
    }

    public int hashCode() {
        return 31 + (a() != null ? a().hashCode() : 0);
    }

    public String toString() {
        return "DeleteCustomizedEffectFragmentArgs{effectId=" + a() + "}";
    }
}

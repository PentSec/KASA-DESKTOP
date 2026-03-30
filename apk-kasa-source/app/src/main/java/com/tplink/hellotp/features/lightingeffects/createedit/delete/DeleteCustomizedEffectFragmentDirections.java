package com.tplink.hellotp.features.lightingeffects.createedit.delete;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.navigation.NavDirections;
import java.util.HashMap;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class DeleteCustomizedEffectFragmentDirections {

    public static class ActionDeleteCustomEffectToReplaceEffect implements NavDirections {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f18106a;

        @NonNull
        public String a() {
            return (String) this.f18106a.get("effect_id");
        }

        public boolean b() {
            return ((Boolean) this.f18106a.get("effect_used_by_bulb")).booleanValue();
        }

        @Nullable
        public String c() {
            return (String) this.f18106a.get("replacement_effect_id");
        }

        @NonNull
        public ActionDeleteCustomEffectToReplaceEffect d(boolean z11) {
            this.f18106a.put("effect_used_by_bulb", Boolean.valueOf(z11));
            return this;
        }

        @NonNull
        public ActionDeleteCustomEffectToReplaceEffect e(@Nullable String str) {
            this.f18106a.put("replacement_effect_id", str);
            return this;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionDeleteCustomEffectToReplaceEffect actionDeleteCustomEffectToReplaceEffect = (ActionDeleteCustomEffectToReplaceEffect) obj;
            if (this.f18106a.containsKey("effect_id") != actionDeleteCustomEffectToReplaceEffect.f18106a.containsKey("effect_id")) {
                return false;
            }
            if (a() == null ? actionDeleteCustomEffectToReplaceEffect.a() != null : !a().equals(actionDeleteCustomEffectToReplaceEffect.a())) {
                return false;
            }
            if (this.f18106a.containsKey("effect_used_by_bulb") != actionDeleteCustomEffectToReplaceEffect.f18106a.containsKey("effect_used_by_bulb") || b() != actionDeleteCustomEffectToReplaceEffect.b() || this.f18106a.containsKey("replacement_effect_id") != actionDeleteCustomEffectToReplaceEffect.f18106a.containsKey("replacement_effect_id")) {
                return false;
            }
            if (c() == null ? actionDeleteCustomEffectToReplaceEffect.c() == null : c().equals(actionDeleteCustomEffectToReplaceEffect.c())) {
                return getActionId() == actionDeleteCustomEffectToReplaceEffect.getActionId();
            }
            return false;
        }

        @Override // androidx.navigation.NavDirections
        public int getActionId() {
            return i.action_delete_custom_effect_to_replace_effect;
        }

        @Override // androidx.navigation.NavDirections
        @NonNull
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.f18106a.containsKey("effect_id")) {
                bundle.putString("effect_id", (String) this.f18106a.get("effect_id"));
            }
            if (this.f18106a.containsKey("effect_used_by_bulb")) {
                bundle.putBoolean("effect_used_by_bulb", ((Boolean) this.f18106a.get("effect_used_by_bulb")).booleanValue());
            } else {
                bundle.putBoolean("effect_used_by_bulb", false);
            }
            if (this.f18106a.containsKey("replacement_effect_id")) {
                bundle.putString("replacement_effect_id", (String) this.f18106a.get("replacement_effect_id"));
            } else {
                bundle.putString("replacement_effect_id", null);
            }
            return bundle;
        }

        public int hashCode() {
            return (((((((a() != null ? a().hashCode() : 0) + 31) * 31) + (b() ? 1 : 0)) * 31) + (c() != null ? c().hashCode() : 0)) * 31) + getActionId();
        }

        public String toString() {
            return "ActionDeleteCustomEffectToReplaceEffect(actionId=" + getActionId() + "){effectId=" + a() + ", effectUsedByBulb=" + b() + ", replacementEffectId=" + c() + "}";
        }

        private ActionDeleteCustomEffectToReplaceEffect(@NonNull String str) {
            HashMap map = new HashMap();
            this.f18106a = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"effect_id\" is marked as non-null but was passed a null value.");
            }
            map.put("effect_id", str);
        }
    }

    @NonNull
    public static ActionDeleteCustomEffectToReplaceEffect a(@NonNull String str) {
        return new ActionDeleteCustomEffectToReplaceEffect(str);
    }
}

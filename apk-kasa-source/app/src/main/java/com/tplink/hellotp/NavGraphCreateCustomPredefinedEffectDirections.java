package com.tplink.hellotp;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.navigation.NavDirections;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashMap;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class NavGraphCreateCustomPredefinedEffectDirections {

    public static class ActionGlobalCreateEditEffect implements NavDirections {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f10556a;

        @NonNull
        public String a() {
            return (String) this.f10556a.get("device_id");
        }

        public boolean b() {
            return ((Boolean) this.f10556a.get("edit_mode")).booleanValue();
        }

        @NonNull
        public String c() {
            return (String) this.f10556a.get("effect_id");
        }

        @Nullable
        public String d() {
            return (String) this.f10556a.get(FirebaseAnalytics.Param.GROUP_ID);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionGlobalCreateEditEffect actionGlobalCreateEditEffect = (ActionGlobalCreateEditEffect) obj;
            if (this.f10556a.containsKey("effect_id") != actionGlobalCreateEditEffect.f10556a.containsKey("effect_id")) {
                return false;
            }
            if (c() == null ? actionGlobalCreateEditEffect.c() != null : !c().equals(actionGlobalCreateEditEffect.c())) {
                return false;
            }
            if (this.f10556a.containsKey("device_id") != actionGlobalCreateEditEffect.f10556a.containsKey("device_id")) {
                return false;
            }
            if (a() == null ? actionGlobalCreateEditEffect.a() != null : !a().equals(actionGlobalCreateEditEffect.a())) {
                return false;
            }
            if (this.f10556a.containsKey(FirebaseAnalytics.Param.GROUP_ID) != actionGlobalCreateEditEffect.f10556a.containsKey(FirebaseAnalytics.Param.GROUP_ID)) {
                return false;
            }
            if (d() == null ? actionGlobalCreateEditEffect.d() == null : d().equals(actionGlobalCreateEditEffect.d())) {
                return this.f10556a.containsKey("edit_mode") == actionGlobalCreateEditEffect.f10556a.containsKey("edit_mode") && b() == actionGlobalCreateEditEffect.b() && getActionId() == actionGlobalCreateEditEffect.getActionId();
            }
            return false;
        }

        @Override // androidx.navigation.NavDirections
        public int getActionId() {
            return i.action_global_create_edit_effect;
        }

        @Override // androidx.navigation.NavDirections
        @NonNull
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.f10556a.containsKey("effect_id")) {
                bundle.putString("effect_id", (String) this.f10556a.get("effect_id"));
            }
            if (this.f10556a.containsKey("device_id")) {
                bundle.putString("device_id", (String) this.f10556a.get("device_id"));
            }
            if (this.f10556a.containsKey(FirebaseAnalytics.Param.GROUP_ID)) {
                bundle.putString(FirebaseAnalytics.Param.GROUP_ID, (String) this.f10556a.get(FirebaseAnalytics.Param.GROUP_ID));
            }
            if (this.f10556a.containsKey("edit_mode")) {
                bundle.putBoolean("edit_mode", ((Boolean) this.f10556a.get("edit_mode")).booleanValue());
            }
            return bundle;
        }

        public int hashCode() {
            return (((((((((c() != null ? c().hashCode() : 0) + 31) * 31) + (a() != null ? a().hashCode() : 0)) * 31) + (d() != null ? d().hashCode() : 0)) * 31) + (b() ? 1 : 0)) * 31) + getActionId();
        }

        public String toString() {
            return "ActionGlobalCreateEditEffect(actionId=" + getActionId() + "){effectId=" + c() + ", deviceId=" + a() + ", groupId=" + d() + ", editMode=" + b() + "}";
        }

        private ActionGlobalCreateEditEffect(@NonNull String str, @NonNull String str2, @Nullable String str3, boolean z11) {
            HashMap map = new HashMap();
            this.f10556a = map;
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
    }

    @NonNull
    public static ActionGlobalCreateEditEffect a(@NonNull String str, @NonNull String str2, @Nullable String str3, boolean z11) {
        return new ActionGlobalCreateEditEffect(str, str2, str3, z11);
    }
}

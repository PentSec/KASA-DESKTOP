package com.tplinkra.kasadevicecapability;

import com.tplinkra.common.utils.Utils;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public class StateProperty {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73192a;

    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return Utils.z(this.f73192a, ((StateProperty) obj).getId());
    }

    public String getId() {
        return this.f73192a;
    }

    public int hashCode() {
        return Objects.hash(this.f73192a);
    }

    public void setId(String str) {
        this.f73192a = str;
    }
}

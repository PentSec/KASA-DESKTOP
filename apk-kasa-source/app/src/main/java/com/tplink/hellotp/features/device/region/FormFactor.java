package com.tplink.hellotp.features.device.region;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: KasaUserFormFactors.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/tplink/hellotp/features/device/region/FormFactor;", "", "code", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "form", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getForm", "getName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class FormFactor {
    private final String code;
    private final String form;
    private final String name;

    public FormFactor(String code, String name, String form) {
        j.h(code, "code");
        j.h(name, "name");
        j.h(form, "form");
        this.code = code;
        this.name = name;
        this.form = form;
    }

    public static /* synthetic */ FormFactor copy$default(FormFactor formFactor, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = formFactor.code;
        }
        if ((i11 & 2) != 0) {
            str2 = formFactor.name;
        }
        if ((i11 & 4) != 0) {
            str3 = formFactor.form;
        }
        return formFactor.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getForm() {
        return this.form;
    }

    public final FormFactor copy(String code, String name, String form) {
        j.h(code, "code");
        j.h(name, "name");
        j.h(form, "form");
        return new FormFactor(code, name, form);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FormFactor)) {
            return false;
        }
        FormFactor formFactor = (FormFactor) other;
        return j.c(this.code, formFactor.code) && j.c(this.name, formFactor.name) && j.c(this.form, formFactor.form);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getForm() {
        return this.form;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (((this.code.hashCode() * 31) + this.name.hashCode()) * 31) + this.form.hashCode();
    }

    public String toString() {
        return "FormFactor(code=" + this.code + ", name=" + this.name + ", form=" + this.form + ')';
    }
}

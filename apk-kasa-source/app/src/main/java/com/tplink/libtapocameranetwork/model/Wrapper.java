package com.tplink.libtapocameranetwork.model;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Base.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0002\u0010\bB\u001d\u0012\u0006\u0010\u0003\u001a\u00020\t\u0012\u0006\u0010\u0005\u001a\u00020\t\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0002\u0010\nJ\t\u0010\u0011\u001a\u00020\tHÆ\u0003J\t\u0010\u0012\u001a\u00020\tHÆ\u0003J\u000e\u0010\u0013\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\fJ2\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\t2\b\b\u0002\u0010\u0007\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\tHÖ\u0001R\u0013\u0010\u0007\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0003\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/Wrapper;", ExifInterface.GPS_DIRECTION_TRUE, "", "module", "Lcom/tplink/libtapocameranetwork/model/Module;", "section", "Lcom/tplink/libtapocameranetwork/model/Section;", "data", "(Lcom/tplink/libtapocameranetwork/model/Module;Lcom/tplink/libtapocameranetwork/model/Section;Ljava/lang/Object;)V", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getModule", "()Ljava/lang/String;", "getSection", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lcom/tplink/libtapocameranetwork/model/Wrapper;", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Wrapper<T> {
    private final T data;
    private final String module;
    private final String section;

    public Wrapper(String module, String section, T t11) {
        j.h(module, "module");
        j.h(section, "section");
        this.module = module;
        this.section = section;
        this.data = t11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Wrapper copy$default(Wrapper wrapper, String str, String str2, Object obj, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            str = wrapper.module;
        }
        if ((i11 & 2) != 0) {
            str2 = wrapper.section;
        }
        if ((i11 & 4) != 0) {
            obj = wrapper.data;
        }
        return wrapper.copy(str, str2, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModule() {
        return this.module;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSection() {
        return this.section;
    }

    public final T component3() {
        return this.data;
    }

    public final Wrapper<T> copy(String module, String section, T data) {
        j.h(module, "module");
        j.h(section, "section");
        return new Wrapper<>(module, section, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Wrapper)) {
            return false;
        }
        Wrapper wrapper = (Wrapper) other;
        return j.c(this.module, wrapper.module) && j.c(this.section, wrapper.section) && j.c(this.data, wrapper.data);
    }

    public final T getData() {
        return this.data;
    }

    public final String getModule() {
        return this.module;
    }

    public final String getSection() {
        return this.section;
    }

    public int hashCode() {
        int iHashCode = ((this.module.hashCode() * 31) + this.section.hashCode()) * 31;
        T t11 = this.data;
        return iHashCode + (t11 == null ? 0 : t11.hashCode());
    }

    public String toString() {
        return "Wrapper(module=" + this.module + ", section=" + this.section + ", data=" + this.data + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Wrapper(Module module, Section section, T t11) {
        this(module.getValue(), section.getValue(), t11);
        j.h(module, "module");
        j.h(section, "section");
    }
}

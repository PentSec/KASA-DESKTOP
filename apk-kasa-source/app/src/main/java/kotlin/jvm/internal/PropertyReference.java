package kotlin.jvm.internal;

import fg0.j;

/* JADX INFO: loaded from: classes8.dex */
public abstract class PropertyReference extends CallableReference implements fg0.j {
    public PropertyReference() {
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof PropertyReference) {
            PropertyReference propertyReference = (PropertyReference) obj;
            return getOwner().equals(propertyReference.getOwner()) && getName().equals(propertyReference.getName()) && getSignature().equals(propertyReference.getSignature()) && j.c(getBoundReceiver(), propertyReference.getBoundReceiver());
        }
        if (obj instanceof fg0.j) {
            return obj.equals(compute());
        }
        return false;
    }

    public abstract /* synthetic */ j.a getGetter();

    public int hashCode() {
        return (((getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // fg0.j
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // fg0.j
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    public String toString() {
        fg0.b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    public PropertyReference(Object obj) {
        super(obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.CallableReference
    public fg0.j getReflected() {
        return (fg0.j) super.getReflected();
    }

    public PropertyReference(Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, (i11 & 1) == 1);
    }
}

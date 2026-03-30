package com.google.android.gms.phenotype;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "FlagCreator")
@SafeParcelable.Reserved({1})
public final class zzi extends AbstractSafeParcelable implements Comparable<zzi> {
    public static final Parcelable.Creator<zzi> CREATOR = new zzk();
    private static final Comparator<zzi> zzai = new zzj();

    @SafeParcelable.Field(id = 2)
    public final String name;

    @SafeParcelable.Field(id = 3)
    private final long zzab;

    @SafeParcelable.Field(id = 4)
    private final boolean zzac;

    @SafeParcelable.Field(id = 5)
    private final double zzad;

    @SafeParcelable.Field(id = 6)
    private final String zzae;

    @SafeParcelable.Field(id = 7)
    private final byte[] zzaf;

    @SafeParcelable.Field(id = 8)
    private final int zzag;

    @SafeParcelable.Field(id = 9)
    public final int zzah;

    @SafeParcelable.Constructor
    public zzi(@SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) long j11, @SafeParcelable.Param(id = 4) boolean z11, @SafeParcelable.Param(id = 5) double d11, @SafeParcelable.Param(id = 6) String str2, @SafeParcelable.Param(id = 7) byte[] bArr, @SafeParcelable.Param(id = 8) int i11, @SafeParcelable.Param(id = 9) int i12) {
        this.name = str;
        this.zzab = j11;
        this.zzac = z11;
        this.zzad = d11;
        this.zzae = str2;
        this.zzaf = bArr;
        this.zzag = i11;
        this.zzah = i12;
    }

    private static int compare(int i11, int i12) {
        if (i11 < i12) {
            return -1;
        }
        return i11 == i12 ? 0 : 1;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(zzi zziVar) {
        zzi zziVar2 = zziVar;
        int iCompareTo = this.name.compareTo(zziVar2.name);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iCompare = compare(this.zzag, zziVar2.zzag);
        if (iCompare != 0) {
            return iCompare;
        }
        int i11 = this.zzag;
        if (i11 == 1) {
            long j11 = this.zzab;
            long j12 = zziVar2.zzab;
            if (j11 < j12) {
                return -1;
            }
            return j11 == j12 ? 0 : 1;
        }
        if (i11 == 2) {
            boolean z11 = this.zzac;
            if (z11 == zziVar2.zzac) {
                return 0;
            }
            return z11 ? 1 : -1;
        }
        if (i11 == 3) {
            return Double.compare(this.zzad, zziVar2.zzad);
        }
        if (i11 == 4) {
            String str = this.zzae;
            String str2 = zziVar2.zzae;
            if (str == str2) {
                return 0;
            }
            if (str == null) {
                return -1;
            }
            if (str2 == null) {
                return 1;
            }
            return str.compareTo(str2);
        }
        if (i11 != 5) {
            int i12 = this.zzag;
            StringBuilder sb2 = new StringBuilder(31);
            sb2.append("Invalid enum value: ");
            sb2.append(i12);
            throw new AssertionError(sb2.toString());
        }
        byte[] bArr = this.zzaf;
        byte[] bArr2 = zziVar2.zzaf;
        if (bArr == bArr2) {
            return 0;
        }
        if (bArr == null) {
            return -1;
        }
        if (bArr2 == null) {
            return 1;
        }
        for (int i13 = 0; i13 < Math.min(this.zzaf.length, zziVar2.zzaf.length); i13++) {
            int i14 = this.zzaf[i13] - zziVar2.zzaf[i13];
            if (i14 != 0) {
                return i14;
            }
        }
        return compare(this.zzaf.length, zziVar2.zzaf.length);
    }

    public final boolean equals(Object obj) {
        int i11;
        if (obj instanceof zzi) {
            zzi zziVar = (zzi) obj;
            if (zzn.equals(this.name, zziVar.name) && (i11 = this.zzag) == zziVar.zzag && this.zzah == zziVar.zzah) {
                if (i11 != 1) {
                    if (i11 == 2) {
                        return this.zzac == zziVar.zzac;
                    }
                    if (i11 == 3) {
                        return this.zzad == zziVar.zzad;
                    }
                    if (i11 == 4) {
                        return zzn.equals(this.zzae, zziVar.zzae);
                    }
                    if (i11 == 5) {
                        return Arrays.equals(this.zzaf, zziVar.zzaf);
                    }
                    int i12 = this.zzag;
                    StringBuilder sb2 = new StringBuilder(31);
                    sb2.append("Invalid enum value: ");
                    sb2.append(i12);
                    throw new AssertionError(sb2.toString());
                }
                if (this.zzab == zziVar.zzab) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String toString() {
        String strEncodeToString;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Flag(");
        sb2.append(this.name);
        sb2.append(", ");
        int i11 = this.zzag;
        if (i11 == 1) {
            sb2.append(this.zzab);
        } else if (i11 == 2) {
            sb2.append(this.zzac);
        } else if (i11 != 3) {
            if (i11 == 4) {
                sb2.append("'");
                strEncodeToString = this.zzae;
            } else {
                if (i11 != 5) {
                    String str = this.name;
                    int i12 = this.zzag;
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 27);
                    sb3.append("Invalid type: ");
                    sb3.append(str);
                    sb3.append(", ");
                    sb3.append(i12);
                    throw new AssertionError(sb3.toString());
                }
                if (this.zzaf == null) {
                    sb2.append("null");
                } else {
                    sb2.append("'");
                    strEncodeToString = Base64.encodeToString(this.zzaf, 3);
                }
            }
            sb2.append(strEncodeToString);
            sb2.append("'");
        } else {
            sb2.append(this.zzad);
        }
        sb2.append(", ");
        sb2.append(this.zzag);
        sb2.append(", ");
        sb2.append(this.zzah);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.name, false);
        SafeParcelWriter.writeLong(parcel, 3, this.zzab);
        SafeParcelWriter.writeBoolean(parcel, 4, this.zzac);
        SafeParcelWriter.writeDouble(parcel, 5, this.zzad);
        SafeParcelWriter.writeString(parcel, 6, this.zzae, false);
        SafeParcelWriter.writeByteArray(parcel, 7, this.zzaf, false);
        SafeParcelWriter.writeInt(parcel, 8, this.zzag);
        SafeParcelWriter.writeInt(parcel, 9, this.zzah);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}

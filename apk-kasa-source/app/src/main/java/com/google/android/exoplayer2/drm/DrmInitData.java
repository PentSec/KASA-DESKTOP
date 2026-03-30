package com.google.android.exoplayer2.drm;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.s0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SchemeData[] f4504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f4506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4507d;

    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final UUID f4509b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final String f4510c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f4511d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final byte[] f4512e;

        class a implements Parcelable.Creator<SchemeData> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SchemeData createFromParcel(Parcel in2) {
                return new SchemeData(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SchemeData[] newArray(int size) {
                return new SchemeData[size];
            }
        }

        public SchemeData(UUID uuid, String mimeType, @Nullable byte[] data) {
            this(uuid, null, mimeType, data);
        }

        public SchemeData a(@Nullable byte[] data) {
            return new SchemeData(this.f4509b, this.f4510c, this.f4511d, data);
        }

        public boolean b() {
            return this.f4512e != null;
        }

        public boolean c(UUID schemeUuid) {
            return com.google.android.exoplayer2.i.f4675a.equals(this.f4509b) || schemeUuid.equals(this.f4509b);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (!(obj instanceof SchemeData)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            SchemeData schemeData = (SchemeData) obj;
            return s0.c(this.f4510c, schemeData.f4510c) && s0.c(this.f4511d, schemeData.f4511d) && s0.c(this.f4509b, schemeData.f4509b) && Arrays.equals(this.f4512e, schemeData.f4512e);
        }

        public int hashCode() {
            if (this.f4508a == 0) {
                int iHashCode = this.f4509b.hashCode() * 31;
                String str = this.f4510c;
                this.f4508a = ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f4511d.hashCode()) * 31) + Arrays.hashCode(this.f4512e);
            }
            return this.f4508a;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeLong(this.f4509b.getMostSignificantBits());
            dest.writeLong(this.f4509b.getLeastSignificantBits());
            dest.writeString(this.f4510c);
            dest.writeString(this.f4511d);
            dest.writeByteArray(this.f4512e);
        }

        public SchemeData(UUID uuid, @Nullable String licenseServerUrl, String mimeType, @Nullable byte[] data) {
            this.f4509b = (UUID) com.google.android.exoplayer2.util.a.e(uuid);
            this.f4510c = licenseServerUrl;
            this.f4511d = (String) com.google.android.exoplayer2.util.a.e(mimeType);
            this.f4512e = data;
        }

        SchemeData(Parcel in2) {
            this.f4509b = new UUID(in2.readLong(), in2.readLong());
            this.f4510c = in2.readString();
            this.f4511d = (String) s0.j(in2.readString());
            this.f4512e = in2.createByteArray();
        }
    }

    class a implements Parcelable.Creator<DrmInitData> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DrmInitData createFromParcel(Parcel in2) {
            return new DrmInitData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DrmInitData[] newArray(int size) {
            return new DrmInitData[size];
        }
    }

    public DrmInitData(List<SchemeData> schemeDatas) {
        this(null, false, (SchemeData[]) schemeDatas.toArray(new SchemeData[0]));
    }

    private static boolean b(ArrayList<SchemeData> datas, int limit, UUID uuid) {
        for (int i11 = 0; i11 < limit; i11++) {
            if (datas.get(i11).f4509b.equals(uuid)) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public static DrmInitData d(@Nullable DrmInitData manifestData, @Nullable DrmInitData mediaData) {
        String str;
        ArrayList arrayList = new ArrayList();
        if (manifestData != null) {
            str = manifestData.f4506c;
            for (SchemeData schemeData : manifestData.f4504a) {
                if (schemeData.b()) {
                    arrayList.add(schemeData);
                }
            }
        } else {
            str = null;
        }
        if (mediaData != null) {
            if (str == null) {
                str = mediaData.f4506c;
            }
            int size = arrayList.size();
            for (SchemeData schemeData2 : mediaData.f4504a) {
                if (schemeData2.b() && !b(arrayList, size, schemeData2.f4509b)) {
                    arrayList.add(schemeData2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new DrmInitData(str, arrayList);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(SchemeData first, SchemeData second) {
        UUID uuid = com.google.android.exoplayer2.i.f4675a;
        return uuid.equals(first.f4509b) ? uuid.equals(second.f4509b) ? 0 : 1 : first.f4509b.compareTo(second.f4509b);
    }

    public DrmInitData c(@Nullable String schemeType) {
        return s0.c(this.f4506c, schemeType) ? this : new DrmInitData(schemeType, false, this.f4504a);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SchemeData e(int index) {
        return this.f4504a[index];
    }

    @Override // java.util.Comparator
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DrmInitData.class != obj.getClass()) {
            return false;
        }
        DrmInitData drmInitData = (DrmInitData) obj;
        return s0.c(this.f4506c, drmInitData.f4506c) && Arrays.equals(this.f4504a, drmInitData.f4504a);
    }

    public DrmInitData f(DrmInitData drmInitData) {
        String str;
        String str2 = this.f4506c;
        com.google.android.exoplayer2.util.a.g(str2 == null || (str = drmInitData.f4506c) == null || TextUtils.equals(str2, str));
        String str3 = this.f4506c;
        if (str3 == null) {
            str3 = drmInitData.f4506c;
        }
        return new DrmInitData(str3, (SchemeData[]) s0.x0(this.f4504a, drmInitData.f4504a));
    }

    public int hashCode() {
        if (this.f4505b == 0) {
            String str = this.f4506c;
            this.f4505b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f4504a);
        }
        return this.f4505b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f4506c);
        dest.writeTypedArray(this.f4504a, 0);
    }

    public DrmInitData(@Nullable String schemeType, List<SchemeData> schemeDatas) {
        this(schemeType, false, (SchemeData[]) schemeDatas.toArray(new SchemeData[0]));
    }

    public DrmInitData(SchemeData... schemeDatas) {
        this((String) null, schemeDatas);
    }

    public DrmInitData(@Nullable String schemeType, SchemeData... schemeDatas) {
        this(schemeType, true, schemeDatas);
    }

    private DrmInitData(@Nullable String schemeType, boolean cloneSchemeDatas, SchemeData... schemeDatas) {
        this.f4506c = schemeType;
        schemeDatas = cloneSchemeDatas ? (SchemeData[]) schemeDatas.clone() : schemeDatas;
        this.f4504a = schemeDatas;
        this.f4507d = schemeDatas.length;
        Arrays.sort(schemeDatas, this);
    }

    DrmInitData(Parcel in2) {
        this.f4506c = in2.readString();
        SchemeData[] schemeDataArr = (SchemeData[]) s0.j((SchemeData[]) in2.createTypedArray(SchemeData.CREATOR));
        this.f4504a = schemeDataArr;
        this.f4507d = schemeDataArr.length;
    }
}

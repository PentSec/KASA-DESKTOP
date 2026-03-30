package com.google.android.exoplayer2.source.hls;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class HlsTrackMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<HlsTrackMetadataEntry> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f5383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f5384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<VariantInfo> f5385c;

    class a implements Parcelable.Creator<HlsTrackMetadataEntry> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public HlsTrackMetadataEntry createFromParcel(Parcel in2) {
            return new HlsTrackMetadataEntry(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public HlsTrackMetadataEntry[] newArray(int size) {
            return new HlsTrackMetadataEntry[size];
        }
    }

    public HlsTrackMetadataEntry(@Nullable String groupId, @Nullable String name, List<VariantInfo> variantInfos) {
        this.f5383a = groupId;
        this.f5384b = name;
        this.f5385c = Collections.unmodifiableList(new ArrayList(variantInfos));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || HlsTrackMetadataEntry.class != other.getClass()) {
            return false;
        }
        HlsTrackMetadataEntry hlsTrackMetadataEntry = (HlsTrackMetadataEntry) other;
        return TextUtils.equals(this.f5383a, hlsTrackMetadataEntry.f5383a) && TextUtils.equals(this.f5384b, hlsTrackMetadataEntry.f5384b) && this.f5385c.equals(hlsTrackMetadataEntry.f5385c);
    }

    public int hashCode() {
        String str = this.f5383a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f5384b;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f5385c.hashCode();
    }

    public String toString() {
        String string;
        String str = this.f5383a;
        if (str != null) {
            String str2 = this.f5384b;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 5 + String.valueOf(str2).length());
            sb2.append(" [");
            sb2.append(str);
            sb2.append(", ");
            sb2.append(str2);
            sb2.append("]");
            string = sb2.toString();
        } else {
            string = "";
        }
        String strValueOf = String.valueOf(string);
        return strValueOf.length() != 0 ? "HlsTrackMetadataEntry".concat(strValueOf) : new String("HlsTrackMetadataEntry");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f5383a);
        dest.writeString(this.f5384b);
        int size = this.f5385c.size();
        dest.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            dest.writeParcelable(this.f5385c.get(i11), 0);
        }
    }

    HlsTrackMetadataEntry(Parcel in2) {
        this.f5383a = in2.readString();
        this.f5384b = in2.readString();
        int i11 = in2.readInt();
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            arrayList.add((VariantInfo) in2.readParcelable(VariantInfo.class.getClassLoader()));
        }
        this.f5385c = Collections.unmodifiableList(arrayList);
    }

    public static final class VariantInfo implements Parcelable {
        public static final Parcelable.Creator<VariantInfo> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f5387b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final String f5388c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final String f5389d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final String f5390e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public final String f5391f;

        class a implements Parcelable.Creator<VariantInfo> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public VariantInfo createFromParcel(Parcel in2) {
                return new VariantInfo(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public VariantInfo[] newArray(int size) {
                return new VariantInfo[size];
            }
        }

        public VariantInfo(int averageBitrate, int peakBitrate, @Nullable String videoGroupId, @Nullable String audioGroupId, @Nullable String subtitleGroupId, @Nullable String captionGroupId) {
            this.f5386a = averageBitrate;
            this.f5387b = peakBitrate;
            this.f5388c = videoGroupId;
            this.f5389d = audioGroupId;
            this.f5390e = subtitleGroupId;
            this.f5391f = captionGroupId;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || VariantInfo.class != other.getClass()) {
                return false;
            }
            VariantInfo variantInfo = (VariantInfo) other;
            return this.f5386a == variantInfo.f5386a && this.f5387b == variantInfo.f5387b && TextUtils.equals(this.f5388c, variantInfo.f5388c) && TextUtils.equals(this.f5389d, variantInfo.f5389d) && TextUtils.equals(this.f5390e, variantInfo.f5390e) && TextUtils.equals(this.f5391f, variantInfo.f5391f);
        }

        public int hashCode() {
            int i11 = ((this.f5386a * 31) + this.f5387b) * 31;
            String str = this.f5388c;
            int iHashCode = (i11 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f5389d;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f5390e;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.f5391f;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.f5386a);
            dest.writeInt(this.f5387b);
            dest.writeString(this.f5388c);
            dest.writeString(this.f5389d);
            dest.writeString(this.f5390e);
            dest.writeString(this.f5391f);
        }

        VariantInfo(Parcel in2) {
            this.f5386a = in2.readInt();
            this.f5387b = in2.readInt();
            this.f5388c = in2.readString();
            this.f5389d = in2.readString();
            this.f5390e = in2.readString();
            this.f5391f = in2.readString();
        }
    }
}

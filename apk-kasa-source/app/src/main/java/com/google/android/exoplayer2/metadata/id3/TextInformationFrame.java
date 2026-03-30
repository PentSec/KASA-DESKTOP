package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.y0;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.util.ArrayList;
import java.util.List;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: loaded from: classes.dex */
public final class TextInformationFrame extends Id3Frame {
    public static final Parcelable.Creator<TextInformationFrame> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f4954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4955c;

    class a implements Parcelable.Creator<TextInformationFrame> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TextInformationFrame createFromParcel(Parcel in2) {
            return new TextInformationFrame(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TextInformationFrame[] newArray(int size) {
            return new TextInformationFrame[size];
        }
    }

    public TextInformationFrame(String id2, @Nullable String description, String value) {
        super(id2);
        this.f4954b = description;
        this.f4955c = value;
    }

    private static List<Integer> a(String value) {
        ArrayList arrayList = new ArrayList();
        try {
            if (value.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(value.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(value.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(value.substring(8, 10))));
            } else if (value.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(value.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(value.substring(5, 7))));
            } else if (value.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(value.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TextInformationFrame.class != obj.getClass()) {
            return false;
        }
        TextInformationFrame textInformationFrame = (TextInformationFrame) obj;
        return s0.c(this.f4943a, textInformationFrame.f4943a) && s0.c(this.f4954b, textInformationFrame.f4954b) && s0.c(this.f4955c, textInformationFrame.f4955c);
    }

    public int hashCode() {
        int iHashCode = (527 + this.f4943a.hashCode()) * 31;
        String str = this.f4954b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f4955c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public void n(y0.b builder) {
        String str = this.f4943a;
        str.hashCode();
        byte b11 = -1;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    b11 = 0;
                }
                break;
            case 82878:
                if (str.equals("TCM")) {
                    b11 = 1;
                }
                break;
            case 82897:
                if (str.equals("TDA")) {
                    b11 = 2;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    b11 = 3;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    b11 = 4;
                }
                break;
            case 83255:
                if (str.equals("TP3")) {
                    b11 = 5;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    b11 = 6;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    b11 = 7;
                }
                break;
            case 83536:
                if (str.equals("TXT")) {
                    b11 = 8;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    b11 = 9;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    b11 = 10;
                }
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    b11 = 11;
                }
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    b11 = 12;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    b11 = 13;
                }
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    b11 = 14;
                }
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    b11 = 16;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    b11 = 17;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    b11 = BinaryMemcacheOpcodes.DELETEQ;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    b11 = BinaryMemcacheOpcodes.INCREMENTQ;
                }
                break;
        }
        try {
            switch (b11) {
                case 0:
                case 10:
                    builder.K(this.f4955c);
                    break;
                case 1:
                case 11:
                    builder.M(this.f4955c);
                    break;
                case 2:
                case 12:
                    builder.Q(Integer.valueOf(Integer.parseInt(this.f4955c.substring(2, 4)))).P(Integer.valueOf(Integer.parseInt(this.f4955c.substring(0, 2))));
                    break;
                case 3:
                case 17:
                    builder.L(this.f4955c);
                    break;
                case 4:
                case 18:
                    builder.J(this.f4955c);
                    break;
                case 5:
                case 19:
                    builder.N(this.f4955c);
                    break;
                case 6:
                case 20:
                    String[] strArrI0 = s0.I0(this.f4955c, MqttTopic.TOPIC_LEVEL_SEPARATOR);
                    builder.X(Integer.valueOf(Integer.parseInt(strArrI0[0]))).W(strArrI0.length > 1 ? Integer.valueOf(Integer.parseInt(strArrI0[1])) : null);
                    break;
                case 7:
                case 16:
                    builder.V(this.f4955c);
                    break;
                case 8:
                case 15:
                    builder.Y(this.f4955c);
                    break;
                case 9:
                case 21:
                    builder.R(Integer.valueOf(Integer.parseInt(this.f4955c)));
                    break;
                case 13:
                    List<Integer> listA = a(this.f4955c);
                    int size = listA.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                builder.P(listA.get(2));
                            }
                        }
                        builder.Q(listA.get(1));
                    }
                    builder.R(listA.get(0));
                    break;
                case 14:
                    List<Integer> listA2 = a(this.f4955c);
                    int size2 = listA2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                builder.S(listA2.get(2));
                            }
                        }
                        builder.T(listA2.get(1));
                    }
                    builder.U(listA2.get(0));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        String str = this.f4943a;
        String str2 = this.f4954b;
        String str3 = this.f4955c;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 22 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb2.append(str);
        sb2.append(": description=");
        sb2.append(str2);
        sb2.append(": value=");
        sb2.append(str3);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f4943a);
        dest.writeString(this.f4954b);
        dest.writeString(this.f4955c);
    }

    TextInformationFrame(Parcel in2) {
        super((String) s0.j(in2.readString()));
        this.f4954b = in2.readString();
        this.f4955c = (String) s0.j(in2.readString());
    }
}

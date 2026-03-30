package androidx.constraintlayout.solver;

import androidx.exifinterface.media.ExifInterface;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class SolverVariable {
    private static final boolean INTERNAL_DEBUG = false;
    static final int MAX_STRENGTH = 9;
    public static final int STRENGTH_BARRIER = 6;
    public static final int STRENGTH_CENTERING = 7;
    public static final int STRENGTH_EQUALITY = 5;
    public static final int STRENGTH_FIXED = 8;
    public static final int STRENGTH_HIGH = 3;
    public static final int STRENGTH_HIGHEST = 4;
    public static final int STRENGTH_LOW = 1;
    public static final int STRENGTH_MEDIUM = 2;
    public static final int STRENGTH_NONE = 0;
    private static final boolean VAR_USE_HASH = false;
    private static int uniqueConstantId = 1;
    private static int uniqueErrorId = 1;
    private static int uniqueId = 1;
    private static int uniqueSlackId = 1;
    private static int uniqueUnrestrictedId = 1;
    public float computedValue;
    int definitionId;
    float[] goalStrengthVector;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public int f691id;
    public boolean inGoal;
    HashSet<ArrayRow> inRows;
    public boolean isFinalValue;
    ArrayRow[] mClientEquations;
    int mClientEquationsCount;
    private String mName;
    Type mType;
    public int strength;
    float[] strengthVector;
    public int usageInRowCount;

    /* JADX INFO: renamed from: androidx.constraintlayout.solver.SolverVariable$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$solver$SolverVariable$Type;

        static {
            int[] iArr = new int[Type.values().length];
            $SwitchMap$androidx$constraintlayout$solver$SolverVariable$Type = iArr;
            try {
                iArr[Type.UNRESTRICTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$solver$SolverVariable$Type[Type.CONSTANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$solver$SolverVariable$Type[Type.SLACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$solver$SolverVariable$Type[Type.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$solver$SolverVariable$Type[Type.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public enum Type {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public SolverVariable(String str, Type type) {
        this.f691id = -1;
        this.definitionId = -1;
        this.strength = 0;
        this.isFinalValue = false;
        this.strengthVector = new float[9];
        this.goalStrengthVector = new float[9];
        this.mClientEquations = new ArrayRow[16];
        this.mClientEquationsCount = 0;
        this.usageInRowCount = 0;
        this.inRows = null;
        this.mName = str;
        this.mType = type;
    }

    private static String getUniqueName(Type type, String str) {
        if (str != null) {
            return str + uniqueErrorId;
        }
        int i11 = AnonymousClass1.$SwitchMap$androidx$constraintlayout$solver$SolverVariable$Type[type.ordinal()];
        if (i11 == 1) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("U");
            int i12 = uniqueUnrestrictedId + 1;
            uniqueUnrestrictedId = i12;
            sb2.append(i12);
            return sb2.toString();
        }
        if (i11 == 2) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("C");
            int i13 = uniqueConstantId + 1;
            uniqueConstantId = i13;
            sb3.append(i13);
            return sb3.toString();
        }
        if (i11 == 3) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(ExifInterface.LATITUDE_SOUTH);
            int i14 = uniqueSlackId + 1;
            uniqueSlackId = i14;
            sb4.append(i14);
            return sb4.toString();
        }
        if (i11 == 4) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append("e");
            int i15 = uniqueErrorId + 1;
            uniqueErrorId = i15;
            sb5.append(i15);
            return sb5.toString();
        }
        if (i11 != 5) {
            throw new AssertionError(type.name());
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
        int i16 = uniqueId + 1;
        uniqueId = i16;
        sb6.append(i16);
        return sb6.toString();
    }

    static void increaseErrorId() {
        uniqueErrorId++;
    }

    public final void addToRow(ArrayRow arrayRow) {
        int i11 = 0;
        while (true) {
            int i12 = this.mClientEquationsCount;
            if (i11 >= i12) {
                ArrayRow[] arrayRowArr = this.mClientEquations;
                if (i12 >= arrayRowArr.length) {
                    this.mClientEquations = (ArrayRow[]) Arrays.copyOf(arrayRowArr, arrayRowArr.length * 2);
                }
                ArrayRow[] arrayRowArr2 = this.mClientEquations;
                int i13 = this.mClientEquationsCount;
                arrayRowArr2[i13] = arrayRow;
                this.mClientEquationsCount = i13 + 1;
                return;
            }
            if (this.mClientEquations[i11] == arrayRow) {
                return;
            } else {
                i11++;
            }
        }
    }

    void clearStrengths() {
        for (int i11 = 0; i11 < 9; i11++) {
            this.strengthVector[i11] = 0.0f;
        }
    }

    public String getName() {
        return this.mName;
    }

    public final void removeFromRow(ArrayRow arrayRow) {
        int i11 = this.mClientEquationsCount;
        int i12 = 0;
        while (i12 < i11) {
            if (this.mClientEquations[i12] == arrayRow) {
                while (i12 < i11 - 1) {
                    ArrayRow[] arrayRowArr = this.mClientEquations;
                    int i13 = i12 + 1;
                    arrayRowArr[i12] = arrayRowArr[i13];
                    i12 = i13;
                }
                this.mClientEquationsCount--;
                return;
            }
            i12++;
        }
    }

    public void reset() {
        this.mName = null;
        this.mType = Type.UNKNOWN;
        this.strength = 0;
        this.f691id = -1;
        this.definitionId = -1;
        this.computedValue = 0.0f;
        this.isFinalValue = false;
        int i11 = this.mClientEquationsCount;
        for (int i12 = 0; i12 < i11; i12++) {
            this.mClientEquations[i12] = null;
        }
        this.mClientEquationsCount = 0;
        this.usageInRowCount = 0;
        this.inGoal = false;
        Arrays.fill(this.goalStrengthVector, 0.0f);
    }

    public void setFinalValue(LinearSystem linearSystem, float f11) {
        this.computedValue = f11;
        this.isFinalValue = true;
        int i11 = this.mClientEquationsCount;
        for (int i12 = 0; i12 < i11; i12++) {
            this.mClientEquations[i12].updateFromFinalVariable(linearSystem, this, false);
        }
        this.mClientEquationsCount = 0;
    }

    public void setName(String str) {
        this.mName = str;
    }

    public void setType(Type type, String str) {
        this.mType = type;
    }

    String strengthsToString() {
        String str = this + "[";
        boolean z11 = false;
        boolean z12 = true;
        for (int i11 = 0; i11 < this.strengthVector.length; i11++) {
            String str2 = str + this.strengthVector[i11];
            float[] fArr = this.strengthVector;
            float f11 = fArr[i11];
            if (f11 > 0.0f) {
                z11 = false;
            } else if (f11 < 0.0f) {
                z11 = true;
            }
            if (f11 != 0.0f) {
                z12 = false;
            }
            str = i11 < fArr.length - 1 ? str2 + ", " : str2 + "] ";
        }
        if (z11) {
            str = str + " (-)";
        }
        if (!z12) {
            return str;
        }
        return str + " (*)";
    }

    public String toString() {
        if (this.mName != null) {
            return "" + this.mName;
        }
        return "" + this.f691id;
    }

    public final void updateReferencesWithNewDefinition(ArrayRow arrayRow) {
        int i11 = this.mClientEquationsCount;
        for (int i12 = 0; i12 < i11; i12++) {
            this.mClientEquations[i12].updateFromRow(arrayRow, false);
        }
        this.mClientEquationsCount = 0;
    }

    public SolverVariable(Type type, String str) {
        this.f691id = -1;
        this.definitionId = -1;
        this.strength = 0;
        this.isFinalValue = false;
        this.strengthVector = new float[9];
        this.goalStrengthVector = new float[9];
        this.mClientEquations = new ArrayRow[16];
        this.mClientEquationsCount = 0;
        this.usageInRowCount = 0;
        this.inRows = null;
        this.mType = type;
    }
}

package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rr2 {
    public static final rr2 U;
    public static final rr2 V;
    public static final rr2 W;
    public static final rr2 X;
    public static final rr2 Y;
    public static final rr2 Z;
    public static final rr2 a0;
    public static final /* synthetic */ rr2[] b0;

    static {
        rr2 rr2Var = new rr2("ERROR_CORRECTION", 0);
        U = rr2Var;
        rr2 rr2Var2 = new rr2("CHARACTER_SET", 1);
        V = rr2Var2;
        rr2 rr2Var3 = new rr2("DATA_MATRIX_SHAPE", 2);
        rr2 rr2Var4 = new rr2("DATA_MATRIX_COMPACT", 3);
        rr2 rr2Var5 = new rr2("MIN_SIZE", 4);
        rr2 rr2Var6 = new rr2("MAX_SIZE", 5);
        rr2 rr2Var7 = new rr2("MARGIN", 6);
        W = rr2Var7;
        rr2 rr2Var8 = new rr2("PDF417_COMPACT", 7);
        rr2 rr2Var9 = new rr2("PDF417_COMPACTION", 8);
        rr2 rr2Var10 = new rr2("PDF417_DIMENSIONS", 9);
        rr2 rr2Var11 = new rr2("PDF417_AUTO_ECI", 10);
        rr2 rr2Var12 = new rr2("AZTEC_LAYERS", 11);
        rr2 rr2Var13 = new rr2("QR_VERSION", 12);
        X = rr2Var13;
        rr2 rr2Var14 = new rr2("QR_MASK_PATTERN", 13);
        Y = rr2Var14;
        rr2 rr2Var15 = new rr2("QR_COMPACT", 14);
        Z = rr2Var15;
        rr2 rr2Var16 = new rr2("GS1_FORMAT", 15);
        a0 = rr2Var16;
        b0 = new rr2[]{rr2Var, rr2Var2, rr2Var3, rr2Var4, rr2Var5, rr2Var6, rr2Var7, rr2Var8, rr2Var9, rr2Var10, rr2Var11, rr2Var12, rr2Var13, rr2Var14, rr2Var15, rr2Var16, new rr2("FORCE_CODE_SET", 16), new rr2("FORCE_C40", 17), new rr2("CODE128_COMPACT", 18)};
    }

    public static rr2 valueOf(String str) {
        return (rr2) Enum.valueOf(rr2.class, str);
    }

    public static rr2[] values() {
        return (rr2[]) b0.clone();
    }
}

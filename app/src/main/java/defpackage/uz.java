package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uz {
    public static final uz U;
    public static final uz V;
    public static final uz W;
    public static final uz X;
    public static final uz Y;
    public static final uz Z;
    public static final uz a0;
    public static final uz b0;
    public static final uz c0;
    public static final uz d0;
    public static final uz e0;
    public static final uz f0;
    public static final uz g0;
    public static final /* synthetic */ uz[] h0;

    static {
        uz uzVar = new uz("AZTEC", 0);
        U = uzVar;
        uz uzVar2 = new uz("CODABAR", 1);
        V = uzVar2;
        uz uzVar3 = new uz("CODE_39", 2);
        W = uzVar3;
        uz uzVar4 = new uz("CODE_93", 3);
        X = uzVar4;
        uz uzVar5 = new uz("CODE_128", 4);
        Y = uzVar5;
        uz uzVar6 = new uz("DATA_MATRIX", 5);
        Z = uzVar6;
        uz uzVar7 = new uz("EAN_8", 6);
        a0 = uzVar7;
        uz uzVar8 = new uz("EAN_13", 7);
        b0 = uzVar8;
        uz uzVar9 = new uz("ITF", 8);
        c0 = uzVar9;
        uz uzVar10 = new uz("MAXICODE", 9);
        uz uzVar11 = new uz("PDF_417", 10);
        d0 = uzVar11;
        uz uzVar12 = new uz("QR_CODE", 11);
        e0 = uzVar12;
        uz uzVar13 = new uz("RSS_14", 12);
        uz uzVar14 = new uz("RSS_EXPANDED", 13);
        uz uzVar15 = new uz("UPC_A", 14);
        f0 = uzVar15;
        uz uzVar16 = new uz("UPC_E", 15);
        g0 = uzVar16;
        h0 = new uz[]{uzVar, uzVar2, uzVar3, uzVar4, uzVar5, uzVar6, uzVar7, uzVar8, uzVar9, uzVar10, uzVar11, uzVar12, uzVar13, uzVar14, uzVar15, uzVar16, new uz("UPC_EAN_EXTENSION", 16)};
    }

    public static uz valueOf(String str) {
        return (uz) Enum.valueOf(uz.class, str);
    }

    public static uz[] values() {
        return (uz[]) h0.clone();
    }
}

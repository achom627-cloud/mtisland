package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gz2 {
    public static final gz2 V;
    public static final gz2 W;
    public static final gz2[] X;
    public static final /* synthetic */ gz2[] Y;
    public final int U;

    /* JADX INFO: Fake field, exist only in values array */
    gz2 EF0;

    static {
        s04 s04Var = s04.Y;
        gz2 gz2Var = new gz2("DOUBLE", 0, 0, 1, s04Var);
        s04 s04Var2 = s04.X;
        gz2 gz2Var2 = new gz2("FLOAT", 1, 1, 1, s04Var2);
        s04 s04Var3 = s04.W;
        gz2 gz2Var3 = new gz2("INT64", 2, 2, 1, s04Var3);
        gz2 gz2Var4 = new gz2("UINT64", 3, 3, 1, s04Var3);
        s04 s04Var4 = s04.V;
        gz2 gz2Var5 = new gz2("INT32", 4, 4, 1, s04Var4);
        gz2 gz2Var6 = new gz2("FIXED64", 5, 5, 1, s04Var3);
        gz2 gz2Var7 = new gz2("FIXED32", 6, 6, 1, s04Var4);
        s04 s04Var5 = s04.Z;
        gz2 gz2Var8 = new gz2("BOOL", 7, 7, 1, s04Var5);
        s04 s04Var6 = s04.a0;
        gz2 gz2Var9 = new gz2("STRING", 8, 8, 1, s04Var6);
        s04 s04Var7 = s04.d0;
        gz2 gz2Var10 = new gz2("MESSAGE", 9, 9, 1, s04Var7);
        s04 s04Var8 = s04.b0;
        gz2 gz2Var11 = new gz2("BYTES", 10, 10, 1, s04Var8);
        gz2 gz2Var12 = new gz2("UINT32", 11, 11, 1, s04Var4);
        s04 s04Var9 = s04.c0;
        gz2 gz2Var13 = new gz2("ENUM", 12, 12, 1, s04Var9);
        gz2 gz2Var14 = new gz2("SFIXED32", 13, 13, 1, s04Var4);
        gz2 gz2Var15 = new gz2("SFIXED64", 14, 14, 1, s04Var3);
        gz2 gz2Var16 = new gz2("SINT32", 15, 15, 1, s04Var4);
        gz2 gz2Var17 = new gz2("SINT64", 16, 16, 1, s04Var3);
        gz2 gz2Var18 = new gz2("GROUP", 17, 17, 1, s04Var7);
        gz2 gz2Var19 = new gz2("DOUBLE_LIST", 18, 18, 2, s04Var);
        gz2 gz2Var20 = new gz2("FLOAT_LIST", 19, 19, 2, s04Var2);
        gz2 gz2Var21 = new gz2("INT64_LIST", 20, 20, 2, s04Var3);
        gz2 gz2Var22 = new gz2("UINT64_LIST", 21, 21, 2, s04Var3);
        gz2 gz2Var23 = new gz2("INT32_LIST", 22, 22, 2, s04Var4);
        gz2 gz2Var24 = new gz2("FIXED64_LIST", 23, 23, 2, s04Var3);
        gz2 gz2Var25 = new gz2("FIXED32_LIST", 24, 24, 2, s04Var4);
        gz2 gz2Var26 = new gz2("BOOL_LIST", 25, 25, 2, s04Var5);
        gz2 gz2Var27 = new gz2("STRING_LIST", 26, 26, 2, s04Var6);
        gz2 gz2Var28 = new gz2("MESSAGE_LIST", 27, 27, 2, s04Var7);
        gz2 gz2Var29 = new gz2("BYTES_LIST", 28, 28, 2, s04Var8);
        gz2 gz2Var30 = new gz2("UINT32_LIST", 29, 29, 2, s04Var4);
        gz2 gz2Var31 = new gz2("ENUM_LIST", 30, 30, 2, s04Var9);
        gz2 gz2Var32 = new gz2("SFIXED32_LIST", 31, 31, 2, s04Var4);
        gz2 gz2Var33 = new gz2("SFIXED64_LIST", 32, 32, 2, s04Var3);
        gz2 gz2Var34 = new gz2("SINT32_LIST", 33, 33, 2, s04Var4);
        gz2 gz2Var35 = new gz2("SINT64_LIST", 34, 34, 2, s04Var3);
        gz2 gz2Var36 = new gz2("DOUBLE_LIST_PACKED", 35, 35, 3, s04Var);
        V = gz2Var36;
        gz2 gz2Var37 = new gz2("FLOAT_LIST_PACKED", 36, 36, 3, s04Var2);
        gz2 gz2Var38 = new gz2("INT64_LIST_PACKED", 37, 37, 3, s04Var3);
        gz2 gz2Var39 = new gz2("UINT64_LIST_PACKED", 38, 38, 3, s04Var3);
        gz2 gz2Var40 = new gz2("INT32_LIST_PACKED", 39, 39, 3, s04Var4);
        gz2 gz2Var41 = new gz2("FIXED64_LIST_PACKED", 40, 40, 3, s04Var3);
        gz2 gz2Var42 = new gz2("FIXED32_LIST_PACKED", 41, 41, 3, s04Var4);
        gz2 gz2Var43 = new gz2("BOOL_LIST_PACKED", 42, 42, 3, s04Var5);
        gz2 gz2Var44 = new gz2("UINT32_LIST_PACKED", 43, 43, 3, s04Var4);
        gz2 gz2Var45 = new gz2("ENUM_LIST_PACKED", 44, 44, 3, s04Var9);
        gz2 gz2Var46 = new gz2("SFIXED32_LIST_PACKED", 45, 45, 3, s04Var4);
        gz2 gz2Var47 = new gz2("SFIXED64_LIST_PACKED", 46, 46, 3, s04Var3);
        gz2 gz2Var48 = new gz2("SINT32_LIST_PACKED", 47, 47, 3, s04Var4);
        gz2 gz2Var49 = new gz2("SINT64_LIST_PACKED", 48, 48, 3, s04Var3);
        W = gz2Var49;
        Y = new gz2[]{gz2Var, gz2Var2, gz2Var3, gz2Var4, gz2Var5, gz2Var6, gz2Var7, gz2Var8, gz2Var9, gz2Var10, gz2Var11, gz2Var12, gz2Var13, gz2Var14, gz2Var15, gz2Var16, gz2Var17, gz2Var18, gz2Var19, gz2Var20, gz2Var21, gz2Var22, gz2Var23, gz2Var24, gz2Var25, gz2Var26, gz2Var27, gz2Var28, gz2Var29, gz2Var30, gz2Var31, gz2Var32, gz2Var33, gz2Var34, gz2Var35, gz2Var36, gz2Var37, gz2Var38, gz2Var39, gz2Var40, gz2Var41, gz2Var42, gz2Var43, gz2Var44, gz2Var45, gz2Var46, gz2Var47, gz2Var48, gz2Var49, new gz2("GROUP_LIST", 49, 49, 2, s04Var7), new gz2("MAP", 50, 50, 4, s04.U)};
        gz2[] gz2VarArrValues = values();
        X = new gz2[gz2VarArrValues.length];
        for (gz2 gz2Var50 : gz2VarArrValues) {
            X[gz2Var50.U] = gz2Var50;
        }
    }

    public gz2(String str, int i, int i2, int i3, s04 s04Var) {
        super(str, i);
        this.U = i2;
        int iD = uq1.D(i3);
        if (iD == 1 || iD == 3) {
            s04Var.getClass();
        }
        if (i3 == 1) {
            s04Var.ordinal();
        }
    }

    public static gz2 valueOf(String str) {
        return (gz2) Enum.valueOf(gz2.class, str);
    }

    public static gz2[] values() {
        return (gz2[]) Y.clone();
    }
}

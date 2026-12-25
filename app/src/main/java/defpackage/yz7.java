package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF2' uses external variables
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
public class yz7 {
    public static final uz7 W;
    public static final vz7 X;
    public static final wz7 Y;
    public static final /* synthetic */ yz7[] Z;
    public final zz7 U;
    public final int V;

    /* JADX INFO: Fake field, exist only in values array */
    yz7 EF0;

    /* JADX INFO: Fake field, exist only in values array */
    yz7 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    yz7 EF2;

    static {
        yz7 yz7Var = new yz7("DOUBLE", 0, zz7.X, 1);
        yz7 yz7Var2 = new yz7("FLOAT", 1, zz7.W, 5);
        zz7 zz7Var = zz7.V;
        yz7 yz7Var3 = new yz7("INT64", 2, zz7Var, 0);
        yz7 yz7Var4 = new yz7("UINT64", 3, zz7Var, 0);
        zz7 zz7Var2 = zz7.U;
        yz7 yz7Var5 = new yz7("INT32", 4, zz7Var2, 0);
        yz7 yz7Var6 = new yz7("FIXED64", 5, zz7Var, 1);
        yz7 yz7Var7 = new yz7("FIXED32", 6, zz7Var2, 5);
        yz7 yz7Var8 = new yz7("BOOL", 7, zz7.Y, 0);
        uz7 uz7Var = new uz7("STRING", 8, zz7.Z, 2);
        W = uz7Var;
        zz7 zz7Var3 = zz7.c0;
        vz7 vz7Var = new vz7("GROUP", 9, zz7Var3, 3);
        X = vz7Var;
        wz7 wz7Var = new wz7("MESSAGE", 10, zz7Var3, 2);
        Y = wz7Var;
        Z = new yz7[]{yz7Var, yz7Var2, yz7Var3, yz7Var4, yz7Var5, yz7Var6, yz7Var7, yz7Var8, uz7Var, vz7Var, wz7Var, new xz7("BYTES", 11, zz7.a0, 2), new yz7("UINT32", 12, zz7Var2, 0), new yz7("ENUM", 13, zz7.b0, 0), new yz7("SFIXED32", 14, zz7Var2, 5), new yz7("SFIXED64", 15, zz7Var, 1), new yz7("SINT32", 16, zz7Var2, 0), new yz7("SINT64", 17, zz7Var, 0)};
    }

    public yz7(String str, int i, zz7 zz7Var, int i2) {
        super(str, i);
        this.U = zz7Var;
        this.V = i2;
    }

    public static yz7 valueOf(String str) {
        return (yz7) Enum.valueOf(yz7.class, str);
    }

    public static yz7[] values() {
        return (yz7[]) Z.clone();
    }
}

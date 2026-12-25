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
public final class s88 {
    public static final s88 W;
    public static final s88 X;
    public static final s88 Y;
    public static final s88 Z;
    public static final s88 a0;
    public static final s88 b0;
    public static final /* synthetic */ s88[] c0;
    public final t88 U;
    public final int V;

    /* JADX INFO: Fake field, exist only in values array */
    s88 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    s88 EF0;

    static {
        s88 s88Var = new s88("DOUBLE", 0, t88.X, 1);
        s88 s88Var2 = new s88("FLOAT", 1, t88.W, 5);
        W = s88Var2;
        t88 t88Var = t88.V;
        s88 s88Var3 = new s88("INT64", 2, t88Var, 0);
        s88 s88Var4 = new s88("UINT64", 3, t88Var, 0);
        X = s88Var4;
        t88 t88Var2 = t88.U;
        s88 s88Var5 = new s88("INT32", 4, t88Var2, 0);
        s88 s88Var6 = new s88("FIXED64", 5, t88Var, 1);
        s88 s88Var7 = new s88("FIXED32", 6, t88Var2, 5);
        s88 s88Var8 = new s88("BOOL", 7, t88.Y, 0);
        s88 s88Var9 = new s88("STRING", 8, t88.Z, 2);
        Y = s88Var9;
        t88 t88Var3 = t88.c0;
        s88 s88Var10 = new s88("GROUP", 9, t88Var3, 3);
        Z = s88Var10;
        s88 s88Var11 = new s88("MESSAGE", 10, t88Var3, 2);
        a0 = s88Var11;
        s88 s88Var12 = new s88("BYTES", 11, t88.a0, 2);
        b0 = s88Var12;
        c0 = new s88[]{s88Var, s88Var2, s88Var3, s88Var4, s88Var5, s88Var6, s88Var7, s88Var8, s88Var9, s88Var10, s88Var11, s88Var12, new s88("UINT32", 12, t88Var2, 0), new s88("ENUM", 13, t88.b0, 0), new s88("SFIXED32", 14, t88Var2, 5), new s88("SFIXED64", 15, t88Var, 1), new s88("SINT32", 16, t88Var2, 0), new s88("SINT64", 17, t88Var, 0)};
    }

    public s88(String str, int i, t88 t88Var, int i2) {
        super(str, i);
        this.U = t88Var;
        this.V = i2;
    }

    public static s88[] values() {
        return (s88[]) c0.clone();
    }
}

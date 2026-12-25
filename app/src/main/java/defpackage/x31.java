package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'W' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x31 {
    public static final x31 W;
    public static final x31 X;
    public static final x31 Y;
    public static final x31 Z;
    public static final x31 a0;
    public static final x31 b0;
    public static final x31 c0;
    public static final x31 d0;
    public static final x31 e0;
    public static final x31 f0;
    public static final x31 g0;
    public static final x31 h0;
    public static final x31 i0;
    public static final x31 j0;
    public static final x31 k0;
    public static final x31 l0;
    public static final /* synthetic */ x31[] m0;
    public static final /* synthetic */ ft2 n0;
    public final boolean U;
    public final boolean V;

    static {
        int i = 3;
        x31 x31Var = new x31(0, i, "SHORTCUTS");
        W = x31Var;
        x31 x31Var2 = new x31(1, i, "SLIDER");
        X = x31Var2;
        int i2 = 2;
        x31 x31Var3 = new x31("PLAYER", 2, true, true);
        Y = x31Var3;
        x31 x31Var4 = new x31(i, i2, "FLASHLIGHT_CONTROL");
        Z = x31Var4;
        x31 x31Var5 = new x31("VOLUME_CONTROL", 4, true, true);
        a0 = x31Var5;
        x31 x31Var6 = new x31("LOADING_INDICATION", 5, true, true);
        b0 = x31Var6;
        x31 x31Var7 = new x31(6, i, "BARCODE");
        c0 = x31Var7;
        x31 x31Var8 = new x31(7, i, "WARNING_CONFIGURE_CARD");
        d0 = x31Var8;
        x31 x31Var9 = new x31(8, i, "NONE");
        e0 = x31Var9;
        x31 x31Var10 = new x31(9, i2, "BATTERY");
        f0 = x31Var10;
        x31 x31Var11 = new x31("TIMER", 10, true, true);
        g0 = x31Var11;
        x31 x31Var12 = new x31("CALL", 11, true, true);
        h0 = x31Var12;
        x31 x31Var13 = new x31(12, i, "UNLOCK_PRO_CARD");
        i0 = x31Var13;
        x31 x31Var14 = new x31(13, i, "APP_SEARCH");
        j0 = x31Var14;
        int i3 = 2;
        x31 x31Var15 = new x31(14, i3, "NETWORK_SPEED");
        k0 = x31Var15;
        x31 x31Var16 = new x31(15, i3, "VOICE_NOTE");
        l0 = x31Var16;
        x31[] x31VarArr = {x31Var, x31Var2, x31Var3, x31Var4, x31Var5, x31Var6, x31Var7, x31Var8, x31Var9, x31Var10, x31Var11, x31Var12, x31Var13, x31Var14, x31Var15, x31Var16};
        m0 = x31VarArr;
        n0 = new ft2(x31VarArr);
    }

    public /* synthetic */ x31(int i, int i2, String str) {
        this(str, i, (i2 & 1) == 0, false);
    }

    public static x31 valueOf(String str) {
        return (x31) Enum.valueOf(x31.class, str);
    }

    public static x31[] values() {
        return (x31[]) m0.clone();
    }

    public x31(String str, int i, boolean z, boolean z2) {
        super(str, i);
        this.U = z;
        this.V = z2;
    }
}

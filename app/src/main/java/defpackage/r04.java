package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r04 {
    public static final r04 U;
    public static final r04 V;
    public static final r04 W;
    public static final r04 X;
    public static final r04 Y;
    public static final r04 Z;
    public static final r04 a0;
    public static final r04 b0;
    public static final r04 c0;
    public static final r04 d0;
    public static final /* synthetic */ r04[] e0;

    static {
        r04 r04Var = new r04("VOID", 0);
        U = r04Var;
        r04 r04Var2 = new r04("INT", 1);
        V = r04Var2;
        r04 r04Var3 = new r04("LONG", 2);
        W = r04Var3;
        r04 r04Var4 = new r04("FLOAT", 3);
        X = r04Var4;
        r04 r04Var5 = new r04("DOUBLE", 4);
        Y = r04Var5;
        r04 r04Var6 = new r04("BOOLEAN", 5);
        Z = r04Var6;
        r04 r04Var7 = new r04("STRING", 6);
        a0 = r04Var7;
        fc0 fc0Var = ec0.V;
        r04 r04Var8 = new r04("BYTE_STRING", 7);
        b0 = r04Var8;
        r04 r04Var9 = new r04("ENUM", 8);
        c0 = r04Var9;
        r04 r04Var10 = new r04("MESSAGE", 9);
        d0 = r04Var10;
        e0 = new r04[]{r04Var, r04Var2, r04Var3, r04Var4, r04Var5, r04Var6, r04Var7, r04Var8, r04Var9, r04Var10};
    }

    public static r04 valueOf(String str) {
        return (r04) Enum.valueOf(r04.class, str);
    }

    public static r04[] values() {
        return (r04[]) e0.clone();
    }
}

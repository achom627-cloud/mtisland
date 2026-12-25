package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s04 {
    public static final s04 U;
    public static final s04 V;
    public static final s04 W;
    public static final s04 X;
    public static final s04 Y;
    public static final s04 Z;
    public static final s04 a0;
    public static final s04 b0;
    public static final s04 c0;
    public static final s04 d0;
    public static final /* synthetic */ s04[] e0;

    static {
        s04 s04Var = new s04("VOID", 0);
        U = s04Var;
        s04 s04Var2 = new s04("INT", 1);
        V = s04Var2;
        s04 s04Var3 = new s04("LONG", 2);
        W = s04Var3;
        s04 s04Var4 = new s04("FLOAT", 3);
        X = s04Var4;
        s04 s04Var5 = new s04("DOUBLE", 4);
        Y = s04Var5;
        s04 s04Var6 = new s04("BOOLEAN", 5);
        Z = s04Var6;
        s04 s04Var7 = new s04("STRING", 6);
        a0 = s04Var7;
        gc0 gc0Var = gc0.W;
        s04 s04Var8 = new s04("BYTE_STRING", 7);
        b0 = s04Var8;
        s04 s04Var9 = new s04("ENUM", 8);
        c0 = s04Var9;
        s04 s04Var10 = new s04("MESSAGE", 9);
        d0 = s04Var10;
        e0 = new s04[]{s04Var, s04Var2, s04Var3, s04Var4, s04Var5, s04Var6, s04Var7, s04Var8, s04Var9, s04Var10};
    }

    public static s04 valueOf(String str) {
        return (s04) Enum.valueOf(s04.class, str);
    }

    public static s04[] values() {
        return (s04[]) e0.clone();
    }
}

package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zz7 {
    public static final zz7 U;
    public static final zz7 V;
    public static final zz7 W;
    public static final zz7 X;
    public static final zz7 Y;
    public static final zz7 Z;
    public static final zz7 a0;
    public static final zz7 b0;
    public static final zz7 c0;
    public static final /* synthetic */ zz7[] d0;

    static {
        zz7 zz7Var = new zz7("INT", 0);
        U = zz7Var;
        zz7 zz7Var2 = new zz7("LONG", 1);
        V = zz7Var2;
        zz7 zz7Var3 = new zz7("FLOAT", 2);
        W = zz7Var3;
        zz7 zz7Var4 = new zz7("DOUBLE", 3);
        X = zz7Var4;
        zz7 zz7Var5 = new zz7("BOOLEAN", 4);
        Y = zz7Var5;
        zz7 zz7Var6 = new zz7("STRING", 5);
        Z = zz7Var6;
        gc0 gc0Var = gc0.W;
        zz7 zz7Var7 = new zz7("BYTE_STRING", 6);
        a0 = zz7Var7;
        zz7 zz7Var8 = new zz7("ENUM", 7);
        b0 = zz7Var8;
        zz7 zz7Var9 = new zz7("MESSAGE", 8);
        c0 = zz7Var9;
        d0 = new zz7[]{zz7Var, zz7Var2, zz7Var3, zz7Var4, zz7Var5, zz7Var6, zz7Var7, zz7Var8, zz7Var9};
    }

    public static zz7 valueOf(String str) {
        return (zz7) Enum.valueOf(zz7.class, str);
    }

    public static zz7[] values() {
        return (zz7[]) d0.clone();
    }
}

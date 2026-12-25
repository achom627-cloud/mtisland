package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pq3 {
    public static final pq3 U;
    public static final pq3 V;
    public static final pq3 W;
    public static final pq3 X;
    public static final pq3 Y;
    public static final pq3 Z;
    public static final pq3 a0;
    public static final pq3 b0;
    public static final pq3 c0;
    public static final pq3 d0;
    public static final /* synthetic */ pq3[] e0;
    public static final /* synthetic */ ft2 f0;

    static {
        pq3 pq3Var = new pq3("NO_EFFECT", 0);
        U = pq3Var;
        pq3 pq3Var2 = new pq3("LIQUID", 1);
        V = pq3Var2;
        pq3 pq3Var3 = new pq3("LIGHT_LIQUID", 2);
        W = pq3Var3;
        pq3 pq3Var4 = new pq3("ABERRATION", 3);
        X = pq3Var4;
        pq3 pq3Var5 = new pq3("HOLOGRAM", 4);
        Y = pq3Var5;
        pq3 pq3Var6 = new pq3("GLITTER", 5);
        Z = pq3Var6;
        pq3 pq3Var7 = new pq3("DITHER", 6);
        a0 = pq3Var7;
        pq3 pq3Var8 = new pq3("PIXEL", 7);
        b0 = pq3Var8;
        pq3 pq3Var9 = new pq3("GLOW", 8);
        c0 = pq3Var9;
        pq3 pq3Var10 = new pq3("VICE", 9);
        d0 = pq3Var10;
        pq3[] pq3VarArr = {pq3Var, pq3Var2, pq3Var3, pq3Var4, pq3Var5, pq3Var6, pq3Var7, pq3Var8, pq3Var9, pq3Var10};
        e0 = pq3VarArr;
        f0 = new ft2(pq3VarArr);
    }

    public static pq3 valueOf(String str) {
        return (pq3) Enum.valueOf(pq3.class, str);
    }

    public static pq3[] values() {
        return (pq3[]) e0.clone();
    }
}

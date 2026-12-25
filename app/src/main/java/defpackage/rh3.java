package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rh3 {
    public static final rh3 U;
    public static final rh3 V;
    public static final rh3 W;
    public static final rh3 X;
    public static final rh3 Y;
    public static final rh3 Z;
    public static final rh3 a0;
    public static final rh3 b0;
    public static final rh3 c0;
    public static final rh3 d0;
    public static final rh3 e0;
    public static final rh3 f0;
    public static final rh3 g0;
    public static final /* synthetic */ rh3[] h0;
    public static final /* synthetic */ ft2 i0;

    static {
        rh3 rh3Var = new rh3("SYSTEM_NOTIFICATION", 0);
        U = rh3Var;
        rh3 rh3Var2 = new rh3("DYNAMIC_CARDS", 1);
        V = rh3Var2;
        rh3 rh3Var3 = new rh3("CARDS", 2);
        W = rh3Var3;
        rh3 rh3Var4 = new rh3("CALIBRATE_BRIGHTNESS", 3);
        X = rh3Var4;
        rh3 rh3Var5 = new rh3("GESTURES", 4);
        Y = rh3Var5;
        rh3 rh3Var6 = new rh3("WHATS_NEW", 5);
        Z = rh3Var6;
        rh3 rh3Var7 = new rh3("BROADCAST_INTENT", 6);
        a0 = rh3Var7;
        rh3 rh3Var8 = new rh3("SCREEN_PROFILES", 7);
        b0 = rh3Var8;
        rh3 rh3Var9 = new rh3("WIDGETS", 8);
        c0 = rh3Var9;
        rh3 rh3Var10 = new rh3("NOTIFICATIONS_GUIDE", 9);
        d0 = rh3Var10;
        rh3 rh3Var11 = new rh3("NOTIFICATIONS_MAIN", 10);
        e0 = rh3Var11;
        rh3 rh3Var12 = new rh3("STATUS_BAR_HIDING", 11);
        f0 = rh3Var12;
        rh3 rh3Var13 = new rh3("CAPSULE_NOTES", 12);
        g0 = rh3Var13;
        rh3[] rh3VarArr = {rh3Var, rh3Var2, rh3Var3, rh3Var4, rh3Var5, rh3Var6, rh3Var7, rh3Var8, rh3Var9, rh3Var10, rh3Var11, rh3Var12, rh3Var13};
        h0 = rh3VarArr;
        i0 = new ft2(rh3VarArr);
    }

    public static rh3 valueOf(String str) {
        return (rh3) Enum.valueOf(rh3.class, str);
    }

    public static rh3[] values() {
        return (rh3[]) h0.clone();
    }
}

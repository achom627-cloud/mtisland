package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class et7 {
    public static final et7 U;
    public static final et7 V;
    public static final et7 W;
    public static final et7 X;
    public static final et7 Y;
    public static final et7 Z;
    public static final et7 a0;
    public static final et7 b0;
    public static final et7 c0;
    public static final /* synthetic */ et7[] d0;

    static {
        et7 et7Var = new et7("LOW_CLICK", 0);
        U = et7Var;
        et7 et7Var2 = new et7("CLICK", 1);
        V = et7Var2;
        et7 et7Var3 = new et7("TICK", 2);
        W = et7Var3;
        et7 et7Var4 = new et7("TICK_LOW", 3);
        X = et7Var4;
        et7 et7Var5 = new et7("TICK_ULTRA_LOW", 4);
        Y = et7Var5;
        et7 et7Var6 = new et7("RISE", 5);
        Z = et7Var6;
        et7 et7Var7 = new et7("FALL", 6);
        a0 = et7Var7;
        et7 et7Var8 = new et7("TICK_MEDIUM", 7);
        b0 = et7Var8;
        et7 et7Var9 = new et7("LOW_AND_MEDIUM", 8);
        et7 et7Var10 = new et7("CLICK_TEST", 9);
        c0 = et7Var10;
        d0 = new et7[]{et7Var, et7Var2, et7Var3, et7Var4, et7Var5, et7Var6, et7Var7, et7Var8, et7Var9, et7Var10, new et7("WAVERAISE", 10)};
    }

    public static et7 valueOf(String str) {
        return (et7) Enum.valueOf(et7.class, str);
    }

    public static et7[] values() {
        return (et7[]) d0.clone();
    }
}

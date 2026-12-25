package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rg1 {
    public static final rg1 U;
    public static final rg1 V;
    public static final rg1 W;
    public static final rg1 X;
    public static final rg1 Y;
    public static final rg1 Z;
    public static final rg1 a0;
    public static final /* synthetic */ rg1[] b0;
    public static final /* synthetic */ ft2 c0;

    static {
        rg1 rg1Var = new rg1("SHORTCUTS", 0);
        U = rg1Var;
        rg1 rg1Var2 = new rg1("SLIDER", 1);
        V = rg1Var2;
        rg1 rg1Var3 = new rg1("TOGGLE", 2);
        W = rg1Var3;
        rg1 rg1Var4 = new rg1("BARCODE", 3);
        X = rg1Var4;
        rg1 rg1Var5 = new rg1("PLAYER", 4);
        Y = rg1Var5;
        rg1 rg1Var6 = new rg1("PROGRESS_INDICATOR", 5);
        rg1 rg1Var7 = new rg1("CHARGING", 6);
        rg1 rg1Var8 = new rg1("TIMER_BUTTON_ONE", 7);
        Z = rg1Var8;
        rg1 rg1Var9 = new rg1("TIMER_BUTTON_TWO", 8);
        a0 = rg1Var9;
        rg1[] rg1VarArr = {rg1Var, rg1Var2, rg1Var3, rg1Var4, rg1Var5, rg1Var6, rg1Var7, rg1Var8, rg1Var9};
        b0 = rg1VarArr;
        c0 = new ft2(rg1VarArr);
    }

    public static rg1 valueOf(String str) {
        return (rg1) Enum.valueOf(rg1.class, str);
    }

    public static rg1[] values() {
        return (rg1[]) b0.clone();
    }
}

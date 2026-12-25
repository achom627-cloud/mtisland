package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ev6 {
    public static final ev6 U;
    public static final ev6 V;
    public static final ev6 W;
    public static final ev6 X;
    public static final ev6 Y;
    public static final /* synthetic */ ev6[] Z;
    public static final /* synthetic */ ft2 a0;

    static {
        ev6 ev6Var = new ev6("SAMSUNG", 0);
        U = ev6Var;
        ev6 ev6Var2 = new ev6("ANDROID_15", 1);
        V = ev6Var2;
        ev6 ev6Var3 = new ev6("ANDROID_16", 2);
        W = ev6Var3;
        ev6 ev6Var4 = new ev6("LABEL", 3);
        X = ev6Var4;
        ev6 ev6Var5 = new ev6("BEAM", 4);
        Y = ev6Var5;
        ev6[] ev6VarArr = {ev6Var, ev6Var2, ev6Var3, ev6Var4, ev6Var5};
        Z = ev6VarArr;
        a0 = new ft2(ev6VarArr);
    }

    public static ev6 valueOf(String str) {
        return (ev6) Enum.valueOf(ev6.class, str);
    }

    public static ev6[] values() {
        return (ev6[]) Z.clone();
    }
}

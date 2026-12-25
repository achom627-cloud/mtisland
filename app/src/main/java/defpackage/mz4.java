package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mz4 {
    public static final mz4 U;
    public static final mz4 V;
    public static final mz4 W;
    public static final /* synthetic */ mz4[] X;

    static {
        mz4 mz4Var = new mz4("PLAYING", 0);
        U = mz4Var;
        mz4 mz4Var2 = new mz4("PAUSED", 1);
        V = mz4Var2;
        mz4 mz4Var3 = new mz4("LOADING", 2);
        W = mz4Var3;
        X = new mz4[]{mz4Var, mz4Var2, mz4Var3, new mz4("NONE", 3)};
    }

    public static mz4 valueOf(String str) {
        return (mz4) Enum.valueOf(mz4.class, str);
    }

    public static mz4[] values() {
        return (mz4[]) X.clone();
    }
}

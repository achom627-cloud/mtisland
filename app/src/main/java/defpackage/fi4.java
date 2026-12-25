package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fi4 {
    public static final fi4 U;
    public static final /* synthetic */ fi4[] V;

    static {
        fi4 fi4Var = new fi4("Immediately", 0);
        U = fi4Var;
        V = new fi4[]{fi4Var, new fi4("OnIterationFinish", 1)};
    }

    public static fi4 valueOf(String str) {
        return (fi4) Enum.valueOf(fi4.class, str);
    }

    public static fi4[] values() {
        return (fi4[]) V.clone();
    }
}

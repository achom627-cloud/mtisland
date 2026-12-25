package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f90 {
    public static final f90 U;
    public static final f90 V;
    public static final f90 W;
    public static final /* synthetic */ f90[] X;

    static {
        f90 f90Var = new f90("SUSPEND", 0);
        U = f90Var;
        f90 f90Var2 = new f90("DROP_OLDEST", 1);
        V = f90Var2;
        f90 f90Var3 = new f90("DROP_LATEST", 2);
        W = f90Var3;
        X = new f90[]{f90Var, f90Var2, f90Var3};
    }

    public static f90 valueOf(String str) {
        return (f90) Enum.valueOf(f90.class, str);
    }

    public static f90[] values() {
        return (f90[]) X.clone();
    }
}

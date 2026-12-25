package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x43 {
    public static final x43 U;
    public static final x43 V;
    public static final x43 W;
    public static final /* synthetic */ x43[] X;

    static {
        x43 x43Var = new x43("Active", 0);
        U = x43Var;
        x43 x43Var2 = new x43("ActiveParent", 1);
        V = x43Var2;
        x43 x43Var3 = new x43("Captured", 2);
        x43 x43Var4 = new x43("Inactive", 3);
        W = x43Var4;
        X = new x43[]{x43Var, x43Var2, x43Var3, x43Var4};
    }

    public static x43 valueOf(String str) {
        return (x43) Enum.valueOf(x43.class, str);
    }

    public static x43[] values() {
        return (x43[]) X.clone();
    }

    public final boolean a() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return true;
        }
        if (iOrdinal == 3) {
            return false;
        }
        ev2.m();
        return false;
    }

    public final boolean b() {
        int iOrdinal = ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return false;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return false;
                }
                ev2.m();
                return false;
            }
        }
        return true;
    }
}

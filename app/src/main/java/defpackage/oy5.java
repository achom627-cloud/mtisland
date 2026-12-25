package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oy5 {
    public static final oy5 U;
    public static final /* synthetic */ oy5[] V;

    static {
        oy5 oy5Var = new oy5("DEFAULT", 0);
        U = oy5Var;
        oy5 oy5Var2 = new oy5("UNMETERED_ONLY", 1);
        oy5 oy5Var3 = new oy5("UNMETERED_OR_DAILY", 2);
        oy5 oy5Var4 = new oy5("FAST_IF_RADIO_AWAKE", 3);
        oy5 oy5Var5 = new oy5("NEVER", 4);
        oy5 oy5Var6 = new oy5("UNRECOGNIZED", 5);
        V = new oy5[]{oy5Var, oy5Var2, oy5Var3, oy5Var4, oy5Var5, oy5Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, oy5Var);
        sparseArray.put(1, oy5Var2);
        sparseArray.put(2, oy5Var3);
        sparseArray.put(3, oy5Var4);
        sparseArray.put(4, oy5Var5);
        sparseArray.put(-1, oy5Var6);
    }

    public static oy5 valueOf(String str) {
        return (oy5) Enum.valueOf(oy5.class, str);
    }

    public static oy5[] values() {
        return (oy5[]) V.clone();
    }
}

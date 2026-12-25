package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u09 implements Executor {
    public static final u09 U;
    public static final /* synthetic */ u09[] V;

    static {
        u09 u09Var = new u09("INSTANCE", 0);
        U = u09Var;
        V = new u09[]{u09Var};
    }

    public static u09[] values() {
        return (u09[]) V.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        ((z38) i36.N().V).post(runnable);
    }
}

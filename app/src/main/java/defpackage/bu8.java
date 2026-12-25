package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bu8 implements Executor {
    public static final bu8 U;
    public static final /* synthetic */ bu8[] V;

    static {
        bu8 bu8Var = new bu8("INSTANCE", 0);
        U = bu8Var;
        V = new bu8[]{bu8Var};
    }

    public static bu8[] values() {
        return (bu8[]) V.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}

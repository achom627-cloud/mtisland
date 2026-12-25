package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class je2 implements Executor {
    public static final je2 U;
    public static final /* synthetic */ je2[] V;

    static {
        je2 je2Var = new je2("INSTANCE", 0);
        U = je2Var;
        V = new je2[]{je2Var};
    }

    public static je2 valueOf(String str) {
        return (je2) Enum.valueOf(je2.class, str);
    }

    public static je2[] values() {
        return (je2[]) V.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}

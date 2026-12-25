package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zy6 {
    public static final /* synthetic */ int a = 0;

    static {
        Object g66Var;
        Object g66Var2;
        Exception exc = new Exception();
        String simpleName = i18.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            g66Var = u00.class.getCanonicalName();
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        if (j66.a(g66Var) != null) {
            g66Var = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        try {
            g66Var2 = zy6.class.getCanonicalName();
        } catch (Throwable th2) {
            g66Var2 = new g66(th2);
        }
        if (j66.a(g66Var2) != null) {
            g66Var2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }
}

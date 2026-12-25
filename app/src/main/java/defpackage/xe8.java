package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xe8 extends gb8 {
    public static final Logger a = Logger.getLogger(xe8.class.getName());
    public static final ThreadLocal b = new ThreadLocal();

    @Override // defpackage.gb8
    public final lb8 a(lb8 lb8Var) {
        lb8 lb8VarC = c();
        b.set(lb8Var);
        return lb8VarC;
    }

    @Override // defpackage.gb8
    public final void b(lb8 lb8Var, lb8 lb8Var2) {
        if (c() != lb8Var) {
            a.logp(Level.SEVERE, "io.grpc.ThreadLocalContextStorage", "detach", "Context was not attached when detaching", new Throwable().fillInStackTrace());
        }
        lb8 lb8Var3 = lb8.b;
        ThreadLocal threadLocal = b;
        if (lb8Var2 != lb8Var3) {
            threadLocal.set(lb8Var2);
        } else {
            threadLocal.set(null);
        }
    }

    @Override // defpackage.gb8
    public final lb8 c() {
        lb8 lb8Var = (lb8) b.get();
        return lb8Var == null ? lb8.b : lb8Var;
    }
}

package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p38 extends b38 {
    public final gv3 b;
    public final p87 c;
    public final fa6 d;

    public p38(int i, gv3 gv3Var, p87 p87Var, fa6 fa6Var) {
        super(i);
        this.c = p87Var;
        this.b = gv3Var;
        this.d = fa6Var;
        if (i == 2 && gv3Var.a) {
            ev2.o("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override // defpackage.b38
    public final boolean a(w28 w28Var) {
        return this.b.a;
    }

    @Override // defpackage.b38
    public final my2[] b(w28 w28Var) {
        return (my2[]) this.b.c;
    }

    @Override // defpackage.b38
    public final void c(Status status) {
        this.d.getClass();
        this.c.a(status.W != null ? new i56(status) : new bn(status));
    }

    @Override // defpackage.b38
    public final void d(Exception exc) {
        this.c.a(exc);
    }

    @Override // defpackage.b38
    public final void e(w28 w28Var) throws DeadObjectException {
        p87 p87Var = this.c;
        try {
            gv3 gv3Var = this.b;
            ((g36) ((gv3) gv3Var.d).c).accept(w28Var.e, p87Var);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            c(b38.g(e2));
        } catch (RuntimeException e3) {
            p87Var.a(e3);
        }
    }

    @Override // defpackage.b38
    public final void f(e26 e26Var, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Map map = (Map) e26Var.W;
        p87 p87Var = this.c;
        map.put(p87Var, boolValueOf);
        w5a w5aVar = p87Var.a;
        e26 e26Var2 = new e26(e26Var, p87Var, false, 25);
        w5aVar.getClass();
        w5aVar.b.w(new v39(q87.a, e26Var2));
        w5aVar.l();
    }
}

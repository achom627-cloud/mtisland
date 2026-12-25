package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q38 extends b38 {
    public final p87 b;

    public q38(ne4 ne4Var, p87 p87Var) {
        super(4);
        this.b = p87Var;
    }

    @Override // defpackage.b38
    public final boolean a(w28 w28Var) {
        return false;
    }

    @Override // defpackage.b38
    public final my2[] b(w28 w28Var) {
        return null;
    }

    @Override // defpackage.b38
    public final void c(Status status) {
        this.b.a(new bn(status));
    }

    @Override // defpackage.b38
    public final void d(Exception exc) {
        this.b.a(exc);
    }

    @Override // defpackage.b38
    public final void e(w28 w28Var) throws DeadObjectException {
        try {
            h(w28Var);
        } catch (DeadObjectException e) {
            c(b38.g(e));
            throw e;
        } catch (RemoteException e2) {
            c(b38.g(e2));
        } catch (RuntimeException e3) {
            this.b.a(e3);
        }
    }

    public final void h(w28 w28Var) {
        this.b.a.j(Boolean.FALSE);
    }

    @Override // defpackage.b38
    public final /* bridge */ /* synthetic */ void f(e26 e26Var, boolean z) {
    }
}

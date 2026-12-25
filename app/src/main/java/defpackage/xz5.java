package defpackage;

import java.io.IOException;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xz5 implements ob0 {
    public final nw3 b;
    public xd1 c;
    public final d90 d;
    public final v04 e;
    public final xq1 f;

    public xz5(nw3 nw3Var, xq1 xq1Var) {
        xq1Var.getClass();
        this.b = nw3Var;
        this.d = new d90();
        v04 v04Var = new v04((t04) xq1Var.Q(m7a.d0));
        this.e = v04Var;
        this.f = xq1Var.F(v04Var).F(new cr1("RawSourceChannel"));
        v04Var.v(true, true, new wv5(7, this));
    }

    @Override // defpackage.ob0, defpackage.jc0
    public final void a(Throwable th) throws IOException {
        if (this.c != null) {
            return;
        }
        CancellationException cancellationExceptionB = null;
        if (th != null) {
            cancellationExceptionB = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionB == null) {
                String message = th.getMessage();
                if (message == null) {
                    message = "Channel was cancelled";
                }
                cancellationExceptionB = dv9.b(message, th);
            }
        }
        this.e.m(cancellationExceptionB);
        if (this.c != null) {
            return;
        }
        this.c = new xd1(cancellationExceptionB);
        this.b.close();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ob0, defpackage.jc0
    public final Throwable b() {
        Throwable th;
        xd1 xd1Var = this.c;
        if (xd1Var == null || (th = xd1Var.a) == 0) {
            return null;
        }
        if (th instanceof wp1) {
            return ((wp1) th).a();
        }
        return th instanceof CancellationException ? dv9.b(((CancellationException) th).getMessage(), th) : new ae1(th);
    }

    @Override // defpackage.ob0
    public final d90 e() {
        return this.d;
    }

    @Override // defpackage.ob0
    public final boolean g() {
        return this.c != null && this.d.J();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ob0
    public final Object h(int i, sp1 sp1Var) throws Throwable {
        wz5 wz5Var;
        if (sp1Var instanceof wz5) {
            wz5Var = (wz5) sp1Var;
            int i2 = wz5Var.a0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                wz5Var.a0 = i2 - Integer.MIN_VALUE;
            } else {
                wz5Var = new wz5(this, sp1Var);
            }
        } else {
            wz5Var = new wz5(this, sp1Var);
        }
        Object obj = wz5Var.Y;
        int i3 = wz5Var.a0;
        rp1 rp1Var = null;
        d90 d90Var = this.d;
        if (i3 == 0) {
            fy9.e(obj);
            if (this.c != null) {
                Throwable thB = b();
                if (thB == null) {
                    return Boolean.valueOf(d90Var.W >= ((long) i));
                }
                throw thB;
            }
            yk3 yk3Var = new yk3(this, i, rp1Var, 15);
            wz5Var.X = i;
            wz5Var.a0 = 1;
            Object objG = t7a.g(this.f, yk3Var, wz5Var);
            hr1 hr1Var = hr1.U;
            if (objG == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i3 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = wz5Var.X;
            fy9.e(obj);
        }
        return Boolean.valueOf(d90Var.W >= ((long) i));
    }
}

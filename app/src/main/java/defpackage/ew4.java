package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ew4 extends p00 {
    public final hy4 c;
    public final ArrayList d;
    public final hy4 e;
    public final tq1 f;

    public ew4() {
        super(6);
        this.c = k0a.c();
        this.d = new ArrayList();
        this.e = new hy4();
        aw4 aw4Var = new aw4(0, this);
        iw6.e(iw6.a);
        synchronized (iw6.c) {
            iw6.h = df1.V(iw6.h, aw4Var);
        }
        this.f = new tq1(13, aw4Var);
    }

    @Override // defpackage.p00
    public final z83 A(il6 il6Var) {
        hy4 hy4Var = this.e;
        z83 z94Var = (z83) hy4Var.g(il6Var);
        if (z94Var == null) {
            z94Var = new z94(4, this, il6Var);
            int iF = hy4Var.f(il6Var);
            if (iF < 0) {
                iF = ~iF;
            }
            Object[] objArr = hy4Var.c;
            Object obj = objArr[iF];
            hy4Var.b[iF] = il6Var;
            objArr[iF] = z94Var;
        }
        return z94Var;
    }

    @Override // defpackage.p00
    public final void B(q81 q81Var) {
        this.e.k(q81Var);
        l(q81Var);
        m();
    }

    @Override // defpackage.p00
    public final void l(il6 il6Var) {
        this.d.add(new cw4(il6Var));
    }

    @Override // defpackage.p00
    public final void m() {
        synchronized (this.b) {
            try {
                ArrayList arrayList = this.d;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    dw4 dw4Var = (dw4) arrayList.get(i);
                    if (dw4Var instanceof bw4) {
                        k0a.b(this.c, ((bw4) dw4Var).a, ((bw4) dw4Var).b);
                    } else {
                        if (!(dw4Var instanceof cw4)) {
                            throw new ii1();
                        }
                        k0a.j(this.c, ((cw4) dw4Var).a);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.d.clear();
    }

    @Override // defpackage.p00
    public final void p() {
        this.f.h();
        this.d.clear();
        this.e.a();
        synchronized (this.b) {
            this.c.a();
        }
    }
}

package defpackage;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class il7 implements yr {
    public final Object U;
    public final ArrayList V = new ArrayList();
    public Object W;

    public il7(u64 u64Var) {
        this.U = u64Var;
        this.W = u64Var;
    }

    public final void a() {
        this.V.clear();
        this.W = this.U;
        ((u64) this.U).Q();
    }

    @Override // defpackage.yr
    public final void c(int i, Object obj) {
        ((u64) this.W).B(i, (u64) obj);
    }

    @Override // defpackage.yr
    public final void d(Object obj) {
        this.V.add(this.W);
        this.W = obj;
    }

    @Override // defpackage.yr
    public final void e() {
        z16 rectManager;
        qb qbVarM19getAutofillManager;
        z16 rectManager2;
        u64 u64Var = (u64) this.W;
        gb gbVar = u64Var.z0;
        if (!u64Var.I()) {
            vv3.a("onReuse is only expected on attached node");
        }
        zt7 zt7Var = u64Var.i0;
        if (zt7Var != null) {
            View view = zt7Var.V;
            if (view.getParent() != zt7Var) {
                zt7Var.addView(view);
            } else {
                zt7Var.c0.c();
            }
        }
        i74 i74Var = u64Var.B0;
        if (i74Var != null) {
            i74Var.i(false);
        }
        u64Var.n0 = false;
        if (u64Var.K0) {
            u64Var.K0 = false;
        } else {
            ku4 ku4Var = (w77) u64Var.z0.f;
            for (ku4 ku4Var2 = ku4Var; ku4Var2 != null; ku4Var2 = ku4Var2.Y) {
                if (ku4Var2.h0) {
                    ku4Var2.S0();
                }
            }
            for (ku4 ku4Var3 = ku4Var; ku4Var3 != null; ku4Var3 = ku4Var3.Y) {
                if (ku4Var3.h0) {
                    ku4Var3.U0();
                }
            }
            while (ku4Var != null) {
                if (ku4Var.h0) {
                    ku4Var.O0();
                }
                ku4Var = ku4Var.Y;
            }
        }
        int i = u64Var.V;
        of5 of5Var = u64Var.h0;
        if (of5Var != null && (rectManager2 = ((uc) of5Var).getRectManager()) != null) {
            rectManager2.i(u64Var);
        }
        u64Var.V = pk6.a.addAndGet(1);
        of5 of5Var2 = u64Var.h0;
        if (of5Var2 != null) {
            uc ucVar = (uc) of5Var2;
            ucVar.getLayoutNodes().g(i);
            ucVar.getLayoutNodes().i(u64Var.V, u64Var);
        }
        for (ku4 ku4Var4 = (ku4) gbVar.g; ku4Var4 != null; ku4Var4 = ku4Var4.Z) {
            ku4Var4.N0();
        }
        gbVar.n();
        if (gbVar.j(8)) {
            u64Var.G();
        }
        u64.X(u64Var);
        of5 of5Var3 = u64Var.h0;
        if (of5Var3 != null && (qbVarM19getAutofillManager = ((uc) of5Var3).m19getAutofillManager()) != null) {
            uc ucVar2 = qbVarM19getAutofillManager.W;
            ds1 ds1Var = qbVarM19getAutofillManager.U;
            mx4 mx4Var = qbVarM19getAutofillManager.b0;
            if (mx4Var.g(i)) {
                ds1Var.Q(ucVar2, i, false);
            }
            nk6 nk6VarW = u64Var.w();
            if (nk6VarW != null && nk6VarW.U.b(wk6.r)) {
                mx4Var.a(u64Var.V);
                ds1Var.Q(ucVar2, u64Var.V, true);
            }
        }
        of5 of5Var4 = u64Var.h0;
        if (of5Var4 == null || (rectManager = ((uc) of5Var4).getRectManager()) == null) {
            return;
        }
        rectManager.h(u64Var);
    }

    @Override // defpackage.yr
    public final /* bridge */ /* synthetic */ void f(int i, Object obj) {
    }

    @Override // defpackage.yr
    public final void g() {
        of5 of5Var = ((u64) this.U).h0;
        if (of5Var != null) {
            ((uc) of5Var).u();
        }
    }

    @Override // defpackage.yr
    public final void h(int i, int i2, int i3) {
        ((u64) this.W).M(i, i2, i3);
    }

    @Override // defpackage.yr
    public final Object i() {
        return this.W;
    }

    @Override // defpackage.yr
    public final void j(int i, int i2) {
        ((u64) this.W).R(i, i2);
    }

    @Override // defpackage.yr
    public final void n() {
        ArrayList arrayList = this.V;
        this.W = arrayList.remove(arrayList.size() - 1);
    }
}

package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d67 extends ll5 {
    public final List V;
    public final c67 W;
    public Object X;
    public final rp1[] Y;
    public int Z;
    public int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d67(Object obj, Object obj2, List list) {
        super(obj2);
        obj.getClass();
        obj2.getClass();
        list.getClass();
        this.V = list;
        this.W = new c67(this);
        this.X = obj;
        this.Y = new rp1[list.size()];
        this.Z = -1;
    }

    @Override // defpackage.ll5
    public final Object a(Object obj, sp1 sp1Var) {
        this.a0 = 0;
        if (this.V.size() == 0) {
            return obj;
        }
        obj.getClass();
        this.X = obj;
        if (this.Z < 0) {
            return c(sp1Var);
        }
        ev2.r("Already started");
        return null;
    }

    @Override // defpackage.ll5
    public final Object b() {
        return this.X;
    }

    @Override // defpackage.ll5
    public final Object c(rp1 rp1Var) {
        Object obj;
        int i = this.a0;
        int size = this.V.size();
        hr1 hr1Var = hr1.U;
        if (i == size) {
            obj = this.X;
        } else {
            rp1Var.getClass();
            int i2 = this.Z + 1;
            this.Z = i2;
            rp1[] rp1VarArr = this.Y;
            rp1VarArr[i2] = rp1Var;
            if (e(true)) {
                int i3 = this.Z;
                if (i3 < 0) {
                    ev2.r("No more continuations to resume");
                    return null;
                }
                this.Z = i3 - 1;
                rp1VarArr[i3] = null;
                obj = this.X;
            } else {
                obj = hr1Var;
            }
        }
        if (obj == hr1Var) {
            rp1Var.getClass();
        }
        return obj;
    }

    @Override // defpackage.ll5
    public final Object d(rp1 rp1Var, Object obj) {
        obj.getClass();
        this.X = obj;
        return c(rp1Var);
    }

    public final boolean e(boolean z) {
        o93 o93Var;
        Object obj;
        c67 c67Var;
        do {
            int i = this.a0;
            List list = this.V;
            if (i == list.size()) {
                if (z) {
                    return true;
                }
                f(this.X);
                return false;
            }
            this.a0 = i + 1;
            o93Var = (o93) list.get(i);
            try {
                obj = this.X;
                c67Var = this.W;
                o93Var.getClass();
                obj.getClass();
                c67Var.getClass();
                qj7.f(3, o93Var);
            } catch (Throwable th) {
                f(new g66(th));
                return false;
            }
        } while (o93Var.h(this, obj, c67Var) != hr1.U);
        return false;
    }

    public final void f(Object obj) {
        int i = this.Z;
        if (i < 0) {
            ev2.r("No more continuations to resume");
            return;
        }
        rp1[] rp1VarArr = this.Y;
        rp1 rp1VarC = rp1VarArr[i];
        rp1VarC.getClass();
        int i2 = this.Z;
        this.Z = i2 - 1;
        rp1VarArr[i2] = null;
        zq1 zq1Var = (zq1) rp1VarC.i().Q(sv4.W);
        if (!(zq1Var instanceof zq1) || zq1Var.t0(rp1VarC.i())) {
            rp1VarC = o6a.c(rp1VarC);
        }
        Throwable thA = j66.a(obj);
        if (thA == null) {
            rp1VarC.j(obj);
        } else {
            try {
                thA.getCause();
            } catch (Throwable unused) {
            }
            rp1VarC.j(new g66(thA));
        }
    }

    @Override // defpackage.gr1
    public final xq1 g() {
        return this.W.i();
    }
}

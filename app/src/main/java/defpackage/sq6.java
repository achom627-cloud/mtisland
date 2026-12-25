package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sq6 {
    public final Set a;
    public final x83 b;
    public final z83 c;
    public final boolean d;
    public final gb e;
    public d03 f;
    public d03 g;

    public sq6(Set set, x83 x83Var, tq6 tq6Var, z83 z83Var, boolean z) {
        this.a = set;
        this.b = x83Var;
        this.c = z83Var;
        this.d = z;
        if (!set.contains(tq6.V)) {
            ev2.o("Expanded must be one of the enabled values.");
            throw null;
        }
        if (!set.contains(tq6Var)) {
            ev2.o("The initial value must be one of the enabled values.");
            throw null;
        }
        int i = pq6.a;
        this.e = new gb(tq6Var, z83Var);
        this.f = u2a.d();
        this.g = u2a.d();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(v03 v03Var, float f, sp1 sp1Var) {
        qq6 qq6Var;
        g26 g26Var;
        if (sp1Var instanceof qq6) {
            qq6Var = (qq6) sp1Var;
            int i = qq6Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                qq6Var.a0 = i - Integer.MIN_VALUE;
            } else {
                qq6Var = new qq6(this, sp1Var);
            }
        } else {
            qq6Var = new qq6(this, sp1Var);
        }
        Object obj = qq6Var.Y;
        int i2 = qq6Var.a0;
        if (i2 == 0) {
            fy9.e(obj);
            g26 g26Var2 = new g26();
            rq6 rq6Var = new rq6(g26Var2, v03Var, this, f, null);
            qq6Var.X = g26Var2;
            qq6Var.a0 = 1;
            Object objC = gb.c(this.e, rq6Var, qq6Var);
            hr1 hr1Var = hr1.U;
            if (objC == hr1Var) {
                return hr1Var;
            }
            g26Var = g26Var2;
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            g26Var = qq6Var.X;
            fy9.e(obj);
        }
        return new Float(g26Var.U);
    }

    public final Object b(tq6 tq6Var, d03 d03Var, e67 e67Var) {
        gb gbVar = this.e;
        Object objB = gbVar.b(tq6Var, vy4.U, new ia(gbVar, d03Var, null), e67Var);
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        if (objB != hr1Var) {
            objB = mm7Var;
        }
        return objB == hr1Var ? objB : mm7Var;
    }

    public final tq6 c() {
        return (tq6) ((ji5) this.e.e).getValue();
    }

    public final Object d(e67 e67Var) {
        Object objB;
        Set set = this.a;
        tq6 tq6Var = tq6.U;
        if (set.contains(tq6Var)) {
            return (((Boolean) this.c.n(tq6Var)).booleanValue() && (objB = b(tq6Var, this.g, e67Var)) == hr1.U) ? objB : mm7.a;
        }
        ev2.r("Attempted to animate to hidden when skipHiddenState was enabled. Set skipHiddenState to false to use this function.");
        return null;
    }

    public final boolean e() {
        return ((ji5) this.e.d).getValue() != tq6.U;
    }

    public final Object f(e67 e67Var) {
        Object objB;
        Set set = this.a;
        tq6 tq6Var = tq6.W;
        if (set.contains(tq6Var)) {
            return (((Boolean) this.c.n(tq6Var)).booleanValue() && (objB = b(tq6Var, this.g, e67Var)) == hr1.U) ? objB : mm7.a;
        }
        ev2.r("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.");
        return null;
    }

    public final Object g(e67 e67Var) {
        Object objB;
        c92 c92VarG = this.e.g();
        tq6 tq6Var = tq6.W;
        if (!c92VarG.c(tq6Var)) {
            tq6Var = tq6.V;
        }
        return (((Boolean) this.c.n(tq6Var)).booleanValue() && (objB = b(tq6Var, this.f, e67Var)) == hr1.U) ? objB : mm7.a;
    }
}

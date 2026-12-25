package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class di7 implements qz6 {
    public final oj7 U;
    public final ji5 V;
    public final ji5 W;
    public final ji5 X;
    public cg6 Y;
    public l87 Z;
    public final ji5 a0;
    public final fi5 b0;
    public boolean c0;
    public final ji5 d0;
    public hm e0;
    public final hi5 f0;
    public boolean g0;
    public final xy6 h0;
    public final /* synthetic */ fi7 i0;

    public di7(fi7 fi7Var, Object obj, hm hmVar, oj7 oj7Var) {
        this.i0 = fi7Var;
        this.U = oj7Var;
        ji5 ji5VarK = a5a.k(obj);
        this.V = ji5VarK;
        Object objN = null;
        ji5 ji5VarK2 = a5a.k(u2a.e(0.0f, 0.0f, null, 7));
        this.W = ji5VarK2;
        this.X = a5a.k(new l87((d03) ji5VarK2.getValue(), oj7Var, obj, ji5VarK.getValue(), hmVar));
        this.a0 = a5a.k(Boolean.TRUE);
        this.b0 = new fi5(-1.0f);
        this.d0 = a5a.k(obj);
        this.e0 = hmVar;
        this.f0 = new hi5(b().c());
        Float f = (Float) dv7.a.get(oj7Var);
        if (f != null) {
            float fFloatValue = f.floatValue();
            hm hmVar2 = (hm) oj7Var.a.n(obj);
            int iB = hmVar2.b();
            for (int i = 0; i < iB; i++) {
                hmVar2.e(i, fFloatValue);
            }
            objN = this.U.b.n(hmVar2);
        }
        this.h0 = u2a.e(0.0f, 0.0f, objN, 3);
    }

    public final l87 b() {
        return (l87) this.X.getValue();
    }

    public final void c(long j) {
        if (this.b0.i() == -1.0f) {
            this.g0 = true;
            if (oz3.d(b().c, b().d)) {
                e(b().c);
            } else {
                e(b().b(j));
                this.e0 = b().f(j);
            }
        }
    }

    public final void e(Object obj) {
        this.d0.setValue(obj);
    }

    public final void g(Object obj, boolean z) {
        l87 l87Var = this.Z;
        Object obj2 = l87Var != null ? l87Var.c : null;
        ji5 ji5Var = this.V;
        boolean zD = oz3.d(obj2, ji5Var.getValue());
        hi5 hi5Var = this.f0;
        ji5 ji5Var2 = this.X;
        d03 d03Var = this.h0;
        if (zD) {
            ji5Var2.setValue(new l87(d03Var, this.U, obj, obj, this.e0.c()));
            this.c0 = true;
            hi5Var.j(b().c());
            return;
        }
        ji5 ji5Var3 = this.W;
        if (!z || this.g0 || (((d03) ji5Var3.getValue()) instanceof xy6)) {
            d03Var = (d03) ji5Var3.getValue();
        }
        fi7 fi7Var = this.i0;
        ji5Var2.setValue(new l87(fi7Var.e() <= 0 ? d03Var : new fz6(d03Var, fi7Var.e()), this.U, obj, ji5Var.getValue(), this.e0));
        hi5Var.j(b().c());
        this.c0 = false;
        fi7Var.p(true);
        if (fi7Var.h()) {
            tw6 tw6Var = fi7Var.j;
            int size = tw6Var.size();
            long jMax = 0;
            for (int i = 0; i < size; i++) {
                di7 di7Var = (di7) tw6Var.get(i);
                jMax = Math.max(jMax, di7Var.f0.i());
                di7Var.c(0L);
            }
            fi7Var.p(false);
        }
    }

    @Override // defpackage.qz6
    public final Object getValue() {
        return this.d0.getValue();
    }

    public final void h(Object obj, Object obj2, d03 d03Var) {
        this.V.setValue(obj2);
        this.W.setValue(d03Var);
        if (oz3.d(b().d, obj) && oz3.d(b().c, obj2)) {
            return;
        }
        g(obj, false);
    }

    public final void i(Object obj, d03 d03Var, Object obj2, hm hmVar) {
        Object value;
        if (this.c0) {
            l87 l87Var = this.Z;
            if (oz3.d(obj, l87Var != null ? l87Var.c : null)) {
                return;
            }
        }
        ji5 ji5Var = this.V;
        boolean zD = oz3.d(ji5Var.getValue(), obj);
        fi5 fi5Var = this.b0;
        if (zD && fi5Var.i() == -1.0f && (obj2 == null || obj2.equals(b().d))) {
            return;
        }
        ji5Var.setValue(obj);
        this.W.setValue(d03Var);
        if (obj2 == null) {
            value = fi5Var.i() == -3.0f ? obj : this.d0.getValue();
        } else {
            value = obj2;
        }
        if (obj2 != null) {
            e(value);
            if (hmVar != null) {
                this.e0 = hmVar;
            }
        }
        ji5 ji5Var2 = this.a0;
        g(value, !((Boolean) ji5Var2.getValue()).booleanValue());
        ji5Var2.setValue(Boolean.valueOf(fi5Var.i() == -3.0f));
        if (fi5Var.i() >= 0.0f) {
            e(b().b((long) (fi5Var.i() * b().c())));
        } else if (fi5Var.i() == -3.0f) {
            e(obj);
        }
        this.c0 = false;
        fi5Var.k(-1.0f);
    }

    public final String toString() {
        return "current value: " + this.d0.getValue() + ", target: " + this.V.getValue() + ", spec: " + ((d03) this.W.getValue());
    }
}

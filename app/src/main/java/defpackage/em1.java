package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class em1 extends o90 {
    public final f90 l0;

    public em1(int i, f90 f90Var, z83 z83Var) {
        super(i, z83Var);
        this.l0 = f90Var;
        if (f90Var == f90.U) {
            b66.m("This implementation does not support suspension for senders, use ", m26.a(o90.class).d(), " instead");
            throw null;
        }
        if (i >= 1) {
            return;
        }
        ev2.g(j33.m(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
        throw null;
    }

    @Override // defpackage.o90
    public final boolean H() {
        return this.l0 == f90.V;
    }

    public final Object W(Object obj, boolean z) {
        z83 z83Var;
        ii1 ii1VarC;
        f90 f90Var = this.l0;
        f90 f90Var2 = f90.W;
        mm7 mm7Var = mm7.a;
        dw7 dw7Var = null;
        if (f90Var == f90Var2) {
            Object objC = super.c(obj);
            if (!(objC instanceof b91) || (objC instanceof a91)) {
                return objC;
            }
            if (z && (z83Var = this.V) != null && (ii1VarC = l79.c(z83Var, obj, null)) != null) {
                throw ii1VarC;
            }
        } else {
            Object obj2 = obj;
            Object obj3 = q90.d;
            d91 d91Var = (d91) o90.b0.get(this);
            while (true) {
                long andIncrement = o90.X.getAndIncrement(this);
                long j = 1152921504606846975L & andIncrement;
                boolean zE = E(andIncrement, false);
                int i = q90.b;
                long j2 = i;
                long j3 = j / j2;
                dw7 dw7Var2 = dw7Var;
                int i2 = (int) (j % j2);
                if (d91Var.Y != j3) {
                    d91 d91VarU = u(j3, d91Var);
                    if (d91VarU != null) {
                        d91Var = d91VarU;
                    } else if (zE) {
                        return new a91(y());
                    }
                    dw7Var = dw7Var2;
                }
                int iD = o90.d(this, d91Var, i2, obj2, j, obj3, zE);
                if (iD == 0) {
                    d91Var.b();
                    return mm7Var;
                }
                if (iD != 1) {
                    if (iD == 2) {
                        if (!zE) {
                            dw7 dw7Var3 = obj3 instanceof dw7 ? (dw7) obj3 : dw7Var2;
                            if (dw7Var3 != null) {
                                dw7Var3.b(d91Var, i2 + i);
                            }
                            l((d91Var.Y * j2) + ((long) i2));
                            break;
                        }
                        d91Var.n();
                        return new a91(y());
                    }
                    if (iD == 3) {
                        ev2.r("unexpected");
                        return dw7Var2;
                    }
                    if (iD == 4) {
                        if (j < o90.Y.get(this)) {
                            d91Var.b();
                        }
                        return new a91(y());
                    }
                    if (iD == 5) {
                        d91Var.b();
                    }
                    obj2 = obj;
                    dw7Var = dw7Var2;
                } else {
                    break;
                }
            }
        }
        return mm7Var;
    }

    @Override // defpackage.o90, defpackage.il6
    public final Object b(rp1 rp1Var, Object obj) throws Throwable {
        ii1 ii1VarC;
        if (!(W(obj, true) instanceof a91)) {
            return mm7.a;
        }
        z83 z83Var = this.V;
        if (z83Var == null || (ii1VarC = l79.c(z83Var, obj, null)) == null) {
            throw y();
        }
        fv9.a(ii1VarC, y());
        throw ii1VarC;
    }

    @Override // defpackage.o90, defpackage.il6
    public final Object c(Object obj) {
        return W(obj, false);
    }
}

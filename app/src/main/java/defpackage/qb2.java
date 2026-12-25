package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qb2 extends ku4 {
    public final int i0 = a45.e(this);
    public ku4 j0;

    @Override // defpackage.ku4
    public final void N0() {
        super.N0();
        for (ku4 ku4Var = this.j0; ku4Var != null; ku4Var = ku4Var.Z) {
            ku4Var.W0(this.b0);
            if (!ku4Var.h0) {
                ku4Var.N0();
            }
        }
    }

    @Override // defpackage.ku4
    public final void O0() {
        for (ku4 ku4Var = this.j0; ku4Var != null; ku4Var = ku4Var.Z) {
            ku4Var.O0();
        }
        super.O0();
    }

    @Override // defpackage.ku4
    public final void S0() {
        super.S0();
        for (ku4 ku4Var = this.j0; ku4Var != null; ku4Var = ku4Var.Z) {
            ku4Var.S0();
        }
    }

    @Override // defpackage.ku4
    public final void T0() {
        for (ku4 ku4Var = this.j0; ku4Var != null; ku4Var = ku4Var.Z) {
            ku4Var.T0();
        }
        super.T0();
    }

    @Override // defpackage.ku4
    public final void U0() {
        super.U0();
        for (ku4 ku4Var = this.j0; ku4Var != null; ku4Var = ku4Var.Z) {
            ku4Var.U0();
        }
    }

    @Override // defpackage.ku4
    public final void V0(ku4 ku4Var) {
        this.U = ku4Var;
        for (ku4 ku4Var2 = this.j0; ku4Var2 != null; ku4Var2 = ku4Var2.Z) {
            ku4Var2.V0(ku4Var);
        }
    }

    @Override // defpackage.ku4
    public final void W0(z35 z35Var) {
        this.b0 = z35Var;
        for (ku4 ku4Var = this.j0; ku4Var != null; ku4Var = ku4Var.Z) {
            ku4Var.W0(z35Var);
        }
    }

    public final ob2 X0(ob2 ob2Var) {
        ku4 ku4Var = ((ku4) ob2Var).U;
        if (ku4Var != ob2Var) {
            ku4 ku4Var2 = ob2Var instanceof ku4 ? (ku4) ob2Var : null;
            ku4 ku4Var3 = ku4Var2 != null ? ku4Var2.Y : null;
            if (ku4Var != this.U || !oz3.d(ku4Var3, this)) {
                ev2.r("Cannot delegate to an already delegated node");
                return null;
            }
        } else {
            if (ku4Var.h0) {
                vv3.b("Cannot delegate to an already attached node");
            }
            ku4Var.V0(this.U);
            int i = this.W;
            int iF = a45.f(ku4Var);
            ku4Var.W = iF;
            int i2 = this.W;
            int i3 = iF & 2;
            if (i3 != 0 && (i2 & 2) != 0 && !(this instanceof m64)) {
                vv3.b("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + ku4Var);
            }
            ku4Var.Z = this.j0;
            this.j0 = ku4Var;
            ku4Var.Y = this;
            Z0(iF | this.W, false);
            if (this.h0) {
                if (i3 == 0 || (i & 2) != 0) {
                    W0(this.b0);
                } else {
                    gb gbVar = x99.h(this).z0;
                    this.U.W0(null);
                    gbVar.q();
                }
                ku4Var.N0();
                ku4Var.T0();
                if (!ku4Var.h0) {
                    vv3.b("autoInvalidateInsertedNode called on unattached node");
                }
                a45.a(ku4Var, -1, 1);
            }
        }
        return ob2Var;
    }

    public final void Y0(ob2 ob2Var) {
        ku4 ku4Var = null;
        for (ku4 ku4Var2 = this.j0; ku4Var2 != null; ku4Var2 = ku4Var2.Z) {
            if (ku4Var2 == ob2Var) {
                boolean z = ku4Var2.h0;
                if (z) {
                    ux4 ux4Var = a45.a;
                    if (!z) {
                        vv3.b("autoInvalidateRemovedNode called on unattached node");
                    }
                    a45.a(ku4Var2, -1, 2);
                    ku4Var2.U0();
                    ku4Var2.O0();
                }
                ku4Var2.V0(ku4Var2);
                ku4Var2.X = 0;
                ku4 ku4Var3 = ku4Var2.Z;
                if (ku4Var == null) {
                    this.j0 = ku4Var3;
                } else {
                    ku4Var.Z = ku4Var3;
                }
                ku4Var2.Z = null;
                ku4Var2.Y = null;
                int i = this.W;
                int iF = a45.f(this);
                Z0(iF, true);
                if (this.h0 && (i & 2) != 0 && (iF & 2) == 0) {
                    gb gbVar = x99.h(this).z0;
                    this.U.W0(null);
                    gbVar.q();
                    return;
                }
                return;
            }
            ku4Var = ku4Var2;
        }
        ev2.i(ob2Var, "Could not find delegate: ");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [ku4] */
    /* JADX WARN: Type inference failed for: r2v2, types: [ku4] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final void Z0(int i, boolean z) {
        ku4 ku4Var;
        int i2 = this.W;
        this.W = i;
        if (i2 != i) {
            ku4 ku4Var2 = this.U;
            if (ku4Var2 == this) {
                this.X = i;
            }
            boolean z2 = this.h0;
            ?? r2 = this;
            if (z2) {
                while (r2 != 0) {
                    i |= r2.W;
                    r2.W = i;
                    if (r2 == ku4Var2) {
                        break;
                    } else {
                        r2 = r2.Y;
                    }
                }
                if (z && r2 == ku4Var2) {
                    i = a45.f(ku4Var2);
                    ku4Var2.W = i;
                }
                int i3 = i | ((r2 == 0 || (ku4Var = r2.Z) == null) ? 0 : ku4Var.X);
                for (?? r3 = r2; r3 != 0; r3 = r3.Y) {
                    i3 |= r3.W;
                    r3.X = i3;
                }
            }
        }
    }
}

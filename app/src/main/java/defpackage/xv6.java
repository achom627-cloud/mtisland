package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xv6 implements v03 {
    public final bw6 a;
    public final q82 b;
    public final yl c;
    public final ne2 d = gf6.b;

    public xv6(bw6 bw6Var, q82 q82Var, yl ylVar) {
        this.a = bw6Var;
        this.b = q82Var;
        this.c = ylVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object b(xv6 xv6Var, xe6 xe6Var, float f, float f2, uv6 uv6Var, sp1 sp1Var) {
        wv6 wv6Var;
        if (sp1Var instanceof wv6) {
            wv6Var = (wv6) sp1Var;
            int i = wv6Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                wv6Var.Z = i - Integer.MIN_VALUE;
            } else {
                wv6Var = new wv6(xv6Var, sp1Var);
            }
        } else {
            wv6Var = new wv6(xv6Var, sp1Var);
        }
        wv6 wv6Var2 = wv6Var;
        Object objB = wv6Var2.X;
        int i2 = wv6Var2.Z;
        if (i2 == 0) {
            fy9.e(objB);
            if (Math.abs(f) == 0.0f || Math.abs(f2) == 0.0f) {
                return v2a.a(f, f2, 28);
            }
            wv6Var2.Z = 1;
            q82 q82Var = xv6Var.b;
            objB = (Math.abs(a99.a(q82Var, 0.0f, f2)) >= Math.abs(f) ? new i36(17, q82Var) : new o83(xv6Var.c)).B(xe6Var, new Float(f), new Float(f2), uv6Var, wv6Var2);
            hr1 hr1Var = hr1.U;
            if (objB == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(objB);
        }
        return ((ul) objB).b;
    }

    @Override // defpackage.v03
    public Object a(xe6 xe6Var, float f, rp1 rp1Var) {
        return d(xe6Var, f, it9.a, (sp1) rp1Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(xe6 xe6Var, float f, z83 z83Var, sp1 sp1Var) throws Throwable {
        tv6 tv6Var;
        z83 z83Var2;
        if (sp1Var instanceof tv6) {
            tv6Var = (tv6) sp1Var;
            int i = tv6Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                tv6Var.a0 = i - Integer.MIN_VALUE;
            } else {
                tv6Var = new tv6(this, sp1Var);
            }
        } else {
            tv6Var = new tv6(this, sp1Var);
        }
        Object objG = tv6Var.Y;
        int i2 = tv6Var.a0;
        if (i2 == 0) {
            fy9.e(objG);
            xj xjVar = new xj(this, f, z83Var, xe6Var, null);
            tv6Var.X = z83Var;
            tv6Var.a0 = 1;
            objG = t7a.g(this.d, xjVar, tv6Var);
            hr1 hr1Var = hr1.U;
            if (objG == hr1Var) {
                return hr1Var;
            }
            z83Var2 = z83Var;
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z83Var2 = tv6Var.X;
            fy9.e(objG);
        }
        ul ulVar = (ul) objG;
        z83Var2.n(new Float(0.0f));
        return ulVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(xe6 xe6Var, float f, z83 z83Var, sp1 sp1Var) throws Throwable {
        vv6 vv6Var;
        if (sp1Var instanceof vv6) {
            vv6Var = (vv6) sp1Var;
            int i = vv6Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                vv6Var.Z = i - Integer.MIN_VALUE;
            } else {
                vv6Var = new vv6(this, sp1Var);
            }
        } else {
            vv6Var = new vv6(this, sp1Var);
        }
        Object objC = vv6Var.X;
        int i2 = vv6Var.Z;
        if (i2 == 0) {
            fy9.e(objC);
            vv6Var.Z = 1;
            objC = c(xe6Var, f, z83Var, vv6Var);
            Object obj = hr1.U;
            if (objC == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(objC);
        }
        ul ulVar = (ul) objC;
        return new Float(ulVar.a.floatValue() != 0.0f ? ((Number) ulVar.b.b()).floatValue() : 0.0f);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xv6)) {
            return false;
        }
        xv6 xv6Var = (xv6) obj;
        return oz3.d(xv6Var.c, this.c) && oz3.d(xv6Var.b, this.b) && xv6Var.a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode() + ((this.b.hashCode() + (this.c.hashCode() * 31)) * 31);
    }
}

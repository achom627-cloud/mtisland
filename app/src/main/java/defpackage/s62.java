package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s62 {
    public final ov1 a;

    public s62(ov1 ov1Var, ty1 ty1Var) {
        ov1Var.getClass();
        this.a = ov1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object a(nv2 nv2Var, List list, boolean z, boolean z2, boolean z3, boolean z4, sp1 sp1Var) {
        c52 c52Var;
        if (sp1Var instanceof c52) {
            c52Var = (c52) sp1Var;
            int i = c52Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                c52Var.Z = i - Integer.MIN_VALUE;
            } else {
                c52Var = new c52(this, sp1Var);
            }
        } else {
            c52Var = new c52(this, sp1Var);
        }
        Object obj = c52Var.X;
        int i2 = c52Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            d52 d52Var = new d52(list, z, nv2Var, z2, z3, z4, null);
            c52Var.Z = 1;
            Object objR = this.a.r(d52Var, c52Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, sp1 sp1Var) {
        e52 e52Var;
        if (sp1Var instanceof e52) {
            e52Var = (e52) sp1Var;
            int i = e52Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                e52Var.Z = i - Integer.MIN_VALUE;
            } else {
                e52Var = new e52(this, sp1Var);
            }
        } else {
            e52Var = new e52(this, sp1Var);
        }
        Object obj = e52Var.X;
        int i2 = e52Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            f52 f52Var = new f52(j, rp1Var, 0);
            e52Var.Z = 1;
            Object objR = this.a.r(f52Var, e52Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(rv2 rv2Var, sp1 sp1Var) {
        k52 k52Var;
        if (sp1Var instanceof k52) {
            k52Var = (k52) sp1Var;
            int i = k52Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                k52Var.a0 = i - Integer.MIN_VALUE;
            } else {
                k52Var = new k52(this, sp1Var);
            }
        } else {
            k52Var = new k52(this, sp1Var);
        }
        Object objK = k52Var.Y;
        int i2 = k52Var.a0;
        Object obj = null;
        if (i2 == 0) {
            fy9.e(objK);
            t13 t13VarV = this.a.v();
            k52Var.X = rv2Var;
            k52Var.a0 = 1;
            objK = pz9.k(t13VarV, k52Var);
            hr1 hr1Var = hr1.U;
            if (objK == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rv2Var = k52Var.X;
            fy9.e(objK);
        }
        vy3 vy3VarU = ((x9) objK).u();
        vy3VarU.getClass();
        for (Object obj2 : vy3VarU) {
            if (((a85) obj2).z0() == e58.t(rv2Var)) {
                obj = obj2;
                break;
            }
        }
        a85 a85Var = (a85) obj;
        return a85Var != null ? e58.f(a85Var) : new nv2(rv2Var);
    }

    public final t13 d() {
        return pz9.i(new xv0(this.a.v(), 11));
    }

    public final t13 e(rv2 rv2Var) {
        rv2Var.getClass();
        return pz9.i(new q52(this.a.v(), rv2Var, 1));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(float f, boolean z, rv2 rv2Var, sp1 sp1Var) {
        t52 t52Var;
        if (sp1Var instanceof t52) {
            t52Var = (t52) sp1Var;
            int i = t52Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                t52Var.Z = i - Integer.MIN_VALUE;
            } else {
                t52Var = new t52(this, sp1Var);
            }
        } else {
            t52Var = new t52(this, sp1Var);
        }
        Object obj = t52Var.X;
        int i2 = t52Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            u52 u52Var = new u52(z, f, rv2Var, null);
            t52Var.Z = 1;
            Object objR = this.a.r(u52Var, t52Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(xr0 xr0Var, rv2 rv2Var, sp1 sp1Var) {
        v52 v52Var;
        if (sp1Var instanceof v52) {
            v52Var = (v52) sp1Var;
            int i = v52Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                v52Var.Z = i - Integer.MIN_VALUE;
            } else {
                v52Var = new v52(this, sp1Var);
            }
        } else {
            v52Var = new v52(this, sp1Var);
        }
        Object obj = v52Var.X;
        int i2 = v52Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            cs csVar = new cs(xr0Var, rv2Var, rp1Var, 25);
            v52Var.Z = 1;
            Object objR = this.a.r(csVar, v52Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(ur0 ur0Var, rv2 rv2Var, sp1 sp1Var) {
        w52 w52Var;
        if (sp1Var instanceof w52) {
            w52Var = (w52) sp1Var;
            int i = w52Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                w52Var.Z = i - Integer.MIN_VALUE;
            } else {
                w52Var = new w52(this, sp1Var);
            }
        } else {
            w52Var = new w52(this, sp1Var);
        }
        Object obj = w52Var.X;
        int i2 = w52Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            cs csVar = new cs(ur0Var, rv2Var, rp1Var, 26);
            w52Var.Z = 1;
            Object objR = this.a.r(csVar, w52Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object i(long j, boolean z, boolean z2, rv2 rv2Var, sp1 sp1Var) {
        x52 x52Var;
        if (sp1Var instanceof x52) {
            x52Var = (x52) sp1Var;
            int i = x52Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                x52Var.Z = i - Integer.MIN_VALUE;
            } else {
                x52Var = new x52(this, sp1Var);
            }
        } else {
            x52Var = new x52(this, sp1Var);
        }
        Object obj = x52Var.X;
        int i2 = x52Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            y52 y52Var = new y52(z2, j, z, rv2Var, null, 0);
            x52Var.Z = 1;
            Object objR = this.a.r(y52Var, x52Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object j(long j, boolean z, boolean z2, rv2 rv2Var, sp1 sp1Var) {
        z52 z52Var;
        if (sp1Var instanceof z52) {
            z52Var = (z52) sp1Var;
            int i = z52Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                z52Var.Z = i - Integer.MIN_VALUE;
            } else {
                z52Var = new z52(this, sp1Var);
            }
        } else {
            z52Var = new z52(this, sp1Var);
        }
        Object obj = z52Var.X;
        int i2 = z52Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            y52 y52Var = new y52(z2, j, z, rv2Var, null, 1);
            z52Var.Z = 1;
            Object objR = this.a.r(y52Var, z52Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object k(long j, boolean z, boolean z2, rv2 rv2Var, sp1 sp1Var) {
        a62 a62Var;
        if (sp1Var instanceof a62) {
            a62Var = (a62) sp1Var;
            int i = a62Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                a62Var.Z = i - Integer.MIN_VALUE;
            } else {
                a62Var = new a62(this, sp1Var);
            }
        } else {
            a62Var = new a62(this, sp1Var);
        }
        Object obj = a62Var.X;
        int i2 = a62Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            y52 y52Var = new y52(z2, j, z, rv2Var, null, 2);
            a62Var.Z = 1;
            Object objR = this.a.r(y52Var, a62Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(sp1 sp1Var) {
        b62 b62Var;
        if (sp1Var instanceof b62) {
            b62Var = (b62) sp1Var;
            int i = b62Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                b62Var.Z = i - Integer.MIN_VALUE;
            } else {
                b62Var = new b62(this, sp1Var);
            }
        } else {
            b62Var = new b62(this, sp1Var);
        }
        Object obj = b62Var.X;
        int i2 = b62Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            q3 q3Var = new q3(2, 7, rp1Var);
            b62Var.Z = 1;
            Object objR = this.a.r(q3Var, b62Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(jq3 jq3Var, boolean z, rv2 rv2Var, sp1 sp1Var) {
        c62 c62Var;
        if (sp1Var instanceof c62) {
            c62Var = (c62) sp1Var;
            int i = c62Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                c62Var.Z = i - Integer.MIN_VALUE;
            } else {
                c62Var = new c62(this, sp1Var);
            }
        } else {
            c62Var = new c62(this, sp1Var);
        }
        Object obj = c62Var.X;
        int i2 = c62Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            xx1 xx1Var = new xx1(z, jq3Var, rv2Var, null, 5);
            c62Var.Z = 1;
            Object objR = this.a.r(xx1Var, c62Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(pq3 pq3Var, rv2 rv2Var, sp1 sp1Var) {
        d62 d62Var;
        if (sp1Var instanceof d62) {
            d62Var = (d62) sp1Var;
            int i = d62Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                d62Var.Z = i - Integer.MIN_VALUE;
            } else {
                d62Var = new d62(this, sp1Var);
            }
        } else {
            d62Var = new d62(this, sp1Var);
        }
        Object obj = d62Var.X;
        int i2 = d62Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            e62 e62Var = new e62(pq3Var, rv2Var, rp1Var, 0);
            d62Var.Z = 1;
            Object objR = this.a.r(e62Var, d62Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(pq3 pq3Var, rv2 rv2Var, sp1 sp1Var) {
        f62 f62Var;
        if (sp1Var instanceof f62) {
            f62Var = (f62) sp1Var;
            int i = f62Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                f62Var.Z = i - Integer.MIN_VALUE;
            } else {
                f62Var = new f62(this, sp1Var);
            }
        } else {
            f62Var = new f62(this, sp1Var);
        }
        Object obj = f62Var.X;
        int i2 = f62Var.Z;
        int i3 = 1;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            e62 e62Var = new e62(pq3Var, rv2Var, rp1Var, i3);
            f62Var.Z = 1;
            Object objR = this.a.r(e62Var, f62Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(gr3 gr3Var, rv2 rv2Var, sp1 sp1Var) {
        g62 g62Var;
        if (sp1Var instanceof g62) {
            g62Var = (g62) sp1Var;
            int i = g62Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                g62Var.Z = i - Integer.MIN_VALUE;
            } else {
                g62Var = new g62(this, sp1Var);
            }
        } else {
            g62Var = new g62(this, sp1Var);
        }
        Object obj = g62Var.X;
        int i2 = g62Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            h62 h62Var = new h62(gr3Var, rv2Var, rp1Var, 0);
            g62Var.Z = 1;
            Object objR = this.a.r(h62Var, g62Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(gr3 gr3Var, rv2 rv2Var, sp1 sp1Var) {
        i62 i62Var;
        if (sp1Var instanceof i62) {
            i62Var = (i62) sp1Var;
            int i = i62Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                i62Var.Z = i - Integer.MIN_VALUE;
            } else {
                i62Var = new i62(this, sp1Var);
            }
        } else {
            i62Var = new i62(this, sp1Var);
        }
        Object obj = i62Var.X;
        int i2 = i62Var.Z;
        int i3 = 1;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            h62 h62Var = new h62(gr3Var, rv2Var, rp1Var, i3);
            i62Var.Z = 1;
            Object objR = this.a.r(h62Var, i62Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(int i, rv2 rv2Var, sp1 sp1Var) {
        j62 j62Var;
        if (sp1Var instanceof j62) {
            j62Var = (j62) sp1Var;
            int i2 = j62Var.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                j62Var.Z = i2 - Integer.MIN_VALUE;
            } else {
                j62Var = new j62(this, sp1Var);
            }
        } else {
            j62Var = new j62(this, sp1Var);
        }
        Object obj = j62Var.X;
        int i3 = j62Var.Z;
        rp1 rp1Var = null;
        if (i3 == 0) {
            fy9.e(obj);
            k62 k62Var = new k62(i, rv2Var, rp1Var, 0);
            j62Var.Z = 1;
            Object objR = this.a.r(k62Var, j62Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i3 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(int i, rv2 rv2Var, sp1 sp1Var) {
        l62 l62Var;
        if (sp1Var instanceof l62) {
            l62Var = (l62) sp1Var;
            int i2 = l62Var.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                l62Var.Z = i2 - Integer.MIN_VALUE;
            } else {
                l62Var = new l62(this, sp1Var);
            }
        } else {
            l62Var = new l62(this, sp1Var);
        }
        Object obj = l62Var.X;
        int i3 = l62Var.Z;
        rp1 rp1Var = null;
        int i4 = 1;
        if (i3 == 0) {
            fy9.e(obj);
            k62 k62Var = new k62(i, rv2Var, rp1Var, i4);
            l62Var.Z = 1;
            Object objR = this.a.r(k62Var, l62Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i3 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(int i, rv2 rv2Var, sp1 sp1Var) {
        m62 m62Var;
        if (sp1Var instanceof m62) {
            m62Var = (m62) sp1Var;
            int i2 = m62Var.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                m62Var.Z = i2 - Integer.MIN_VALUE;
            } else {
                m62Var = new m62(this, sp1Var);
            }
        } else {
            m62Var = new m62(this, sp1Var);
        }
        Object obj = m62Var.X;
        int i3 = m62Var.Z;
        rp1 rp1Var = null;
        if (i3 == 0) {
            fy9.e(obj);
            k62 k62Var = new k62(i, rv2Var, rp1Var, 2);
            m62Var.Z = 1;
            Object objR = this.a.r(k62Var, m62Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i3 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u(int i, rv2 rv2Var, sp1 sp1Var) {
        n62 n62Var;
        if (sp1Var instanceof n62) {
            n62Var = (n62) sp1Var;
            int i2 = n62Var.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                n62Var.Z = i2 - Integer.MIN_VALUE;
            } else {
                n62Var = new n62(this, sp1Var);
            }
        } else {
            n62Var = new n62(this, sp1Var);
        }
        Object obj = n62Var.X;
        int i3 = n62Var.Z;
        rp1 rp1Var = null;
        if (i3 == 0) {
            fy9.e(obj);
            k62 k62Var = new k62(i, rv2Var, rp1Var, 3);
            n62Var.Z = 1;
            Object objR = this.a.r(k62Var, n62Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i3 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object v(int i, rv2 rv2Var, sp1 sp1Var) {
        o62 o62Var;
        if (sp1Var instanceof o62) {
            o62Var = (o62) sp1Var;
            int i2 = o62Var.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                o62Var.Z = i2 - Integer.MIN_VALUE;
            } else {
                o62Var = new o62(this, sp1Var);
            }
        } else {
            o62Var = new o62(this, sp1Var);
        }
        Object obj = o62Var.X;
        int i3 = o62Var.Z;
        rp1 rp1Var = null;
        if (i3 == 0) {
            fy9.e(obj);
            k62 k62Var = new k62(i, rv2Var, rp1Var, 4);
            o62Var.Z = 1;
            Object objR = this.a.r(k62Var, o62Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i3 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object w(boolean z, rv2 rv2Var, sp1 sp1Var) {
        p62 p62Var;
        if (sp1Var instanceof p62) {
            p62Var = (p62) sp1Var;
            int i = p62Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                p62Var.Z = i - Integer.MIN_VALUE;
            } else {
                p62Var = new p62(this, sp1Var);
            }
        } else {
            p62Var = new p62(this, sp1Var);
        }
        Object obj = p62Var.X;
        int i2 = p62Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            q62 q62Var = new q62(z, rv2Var, rp1Var, 0);
            p62Var.Z = 1;
            Object objR = this.a.r(q62Var, p62Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object x(boolean z, rv2 rv2Var, sp1 sp1Var) {
        r62 r62Var;
        if (sp1Var instanceof r62) {
            r62Var = (r62) sp1Var;
            int i = r62Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                r62Var.Z = i - Integer.MIN_VALUE;
            } else {
                r62Var = new r62(this, sp1Var);
            }
        } else {
            r62Var = new r62(this, sp1Var);
        }
        Object obj = r62Var.X;
        int i2 = r62Var.Z;
        rp1 rp1Var = null;
        int i3 = 1;
        if (i2 == 0) {
            fy9.e(obj);
            q62 q62Var = new q62(z, rv2Var, rp1Var, i3);
            r62Var.Z = 1;
            Object objR = this.a.r(q62Var, r62Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }
}

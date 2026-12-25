package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d12 {
    public final ov1 a;
    public final ty1 b;

    public d12(ov1 ov1Var, ty1 ty1Var) {
        ov1Var.getClass();
        this.a = ov1Var;
        this.b = ty1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object A(boolean z, sp1 sp1Var) {
        b12 b12Var;
        if (sp1Var instanceof b12) {
            b12Var = (b12) sp1Var;
            int i = b12Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                b12Var.Z = i - Integer.MIN_VALUE;
            } else {
                b12Var = new b12(this, sp1Var);
            }
        } else {
            b12Var = new b12(this, sp1Var);
        }
        Object obj = b12Var.X;
        int i2 = b12Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            e02 e02Var = new e02(this, z, rp1Var, 5);
            b12Var.Z = 1;
            Object objA = ij9.a(this.a, e02Var, b12Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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
    public final Object B(sp1 sp1Var) {
        c12 c12Var;
        if (sp1Var instanceof c12) {
            c12Var = (c12) sp1Var;
            int i = c12Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                c12Var.Z = i - Integer.MIN_VALUE;
            } else {
                c12Var = new c12(this, sp1Var);
            }
        } else {
            c12Var = new c12(this, sp1Var);
        }
        Object objK = c12Var.X;
        int i2 = c12Var.Z;
        if (i2 == 0) {
            fy9.e(objK);
            t13 t13VarV = this.a.v();
            c12Var.Z = 1;
            objK = pz9.k(t13VarV, c12Var);
            hr1 hr1Var = hr1.U;
            if (objK == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(objK);
        }
        dy4 dy4Var = (dy4) objK;
        bs5 bs5Var = this.b.K0;
        dy4Var.getClass();
        bs5Var.getClass();
        return Boolean.valueOf(dy4Var.a.containsKey(bs5Var));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, sp1 sp1Var) {
        pz1 pz1Var;
        if (sp1Var instanceof pz1) {
            pz1Var = (pz1) sp1Var;
            int i = pz1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                pz1Var.Z = i - Integer.MIN_VALUE;
            } else {
                pz1Var = new pz1(this, sp1Var);
            }
        } else {
            pz1Var = new pz1(this, sp1Var);
        }
        Object obj = pz1Var.X;
        int i2 = pz1Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            qz1 qz1Var = new qz1(this, j, null, 0);
            pz1Var.Z = 1;
            Object objA = ij9.a(this.a, qz1Var, pz1Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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
    public final Object b(sp1 sp1Var) {
        rz1 rz1Var;
        if (sp1Var instanceof rz1) {
            rz1Var = (rz1) sp1Var;
            int i = rz1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                rz1Var.Z = i - Integer.MIN_VALUE;
            } else {
                rz1Var = new rz1(this, sp1Var);
            }
        } else {
            rz1Var = new rz1(this, sp1Var);
        }
        Object objK = rz1Var.X;
        int i2 = rz1Var.Z;
        if (i2 == 0) {
            fy9.e(objK);
            t13 t13VarV = this.a.v();
            rz1Var.Z = 1;
            objK = pz9.k(t13VarV, rz1Var);
            hr1 hr1Var = hr1.U;
            if (objK == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(objK);
        }
        return ((dy4) objK).c(this.b.L0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(sp1 sp1Var) {
        a02 a02Var;
        if (sp1Var instanceof a02) {
            a02Var = (a02) sp1Var;
            int i = a02Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                a02Var.Z = i - Integer.MIN_VALUE;
            } else {
                a02Var = new a02(this, sp1Var);
            }
        } else {
            a02Var = new a02(this, sp1Var);
        }
        Object objK = a02Var.X;
        int i2 = a02Var.Z;
        if (i2 == 0) {
            fy9.e(objK);
            t13 t13VarV = this.a.v();
            a02Var.Z = 1;
            objK = pz9.k(t13VarV, a02Var);
            hr1 hr1Var = hr1.U;
            if (objK == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(objK);
        }
        Boolean bool = (Boolean) ((dy4) objK).c(this.b.M0);
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, sp1 sp1Var) {
        b02 b02Var;
        if (sp1Var instanceof b02) {
            b02Var = (b02) sp1Var;
            int i = b02Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                b02Var.Z = i - Integer.MIN_VALUE;
            } else {
                b02Var = new b02(this, sp1Var);
            }
        } else {
            b02Var = new b02(this, sp1Var);
        }
        Object obj = b02Var.X;
        int i2 = b02Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            cs csVar = new cs(str, this, rp1Var, 11);
            b02Var.Z = 1;
            Object objA = ij9.a(this.a, csVar, b02Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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
    public final Object e(sp1 sp1Var) {
        c02 c02Var;
        if (sp1Var instanceof c02) {
            c02Var = (c02) sp1Var;
            int i = c02Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02Var.Z = i - Integer.MIN_VALUE;
            } else {
                c02Var = new c02(this, sp1Var);
            }
        } else {
            c02Var = new c02(this, sp1Var);
        }
        Object obj = c02Var.X;
        int i2 = c02Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            bb1 bb1Var = new bb1(this, rp1Var, 5);
            c02Var.Z = 1;
            Object objA = ij9.a(this.a, bb1Var, c02Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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
    public final Object f(boolean z, sp1 sp1Var) {
        d02 d02Var;
        if (sp1Var instanceof d02) {
            d02Var = (d02) sp1Var;
            int i = d02Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                d02Var.Z = i - Integer.MIN_VALUE;
            } else {
                d02Var = new d02(this, sp1Var);
            }
        } else {
            d02Var = new d02(this, sp1Var);
        }
        Object obj = d02Var.X;
        int i2 = d02Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            e02 e02Var = new e02(this, z, rp1Var, 0);
            d02Var.Z = 1;
            Object objA = ij9.a(this.a, e02Var, d02Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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
    public final Object g(boolean z, sp1 sp1Var) {
        f02 f02Var;
        if (sp1Var instanceof f02) {
            f02Var = (f02) sp1Var;
            int i = f02Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                f02Var.Z = i - Integer.MIN_VALUE;
            } else {
                f02Var = new f02(this, sp1Var);
            }
        } else {
            f02Var = new f02(this, sp1Var);
        }
        Object obj = f02Var.X;
        int i2 = f02Var.Z;
        rp1 rp1Var = null;
        int i3 = 1;
        if (i2 == 0) {
            fy9.e(obj);
            e02 e02Var = new e02(this, z, rp1Var, i3);
            f02Var.Z = 1;
            Object objA = ij9.a(this.a, e02Var, f02Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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
    public final Object h(xr0 xr0Var, sp1 sp1Var) {
        g02 g02Var;
        if (sp1Var instanceof g02) {
            g02Var = (g02) sp1Var;
            int i = g02Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                g02Var.Z = i - Integer.MIN_VALUE;
            } else {
                g02Var = new g02(this, sp1Var);
            }
        } else {
            g02Var = new g02(this, sp1Var);
        }
        Object obj = g02Var.X;
        int i2 = g02Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            cs csVar = new cs(this, xr0Var, rp1Var, 12);
            g02Var.Z = 1;
            Object objA = ij9.a(this.a, csVar, g02Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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
    public final Object i(ur0 ur0Var, sp1 sp1Var) {
        h02 h02Var;
        if (sp1Var instanceof h02) {
            h02Var = (h02) sp1Var;
            int i = h02Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                h02Var.Z = i - Integer.MIN_VALUE;
            } else {
                h02Var = new h02(this, sp1Var);
            }
        } else {
            h02Var = new h02(this, sp1Var);
        }
        Object obj = h02Var.X;
        int i2 = h02Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            cs csVar = new cs(this, ur0Var, rp1Var, 13);
            h02Var.Z = 1;
            Object objA = ij9.a(this.a, csVar, h02Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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
    public final Object j(boolean z, long j, boolean z2, sp1 sp1Var) {
        i02 i02Var;
        if (sp1Var instanceof i02) {
            i02Var = (i02) sp1Var;
            int i = i02Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                i02Var.Z = i - Integer.MIN_VALUE;
            } else {
                i02Var = new i02(this, sp1Var);
            }
        } else {
            i02Var = new i02(this, sp1Var);
        }
        Object obj = i02Var.X;
        int i2 = i02Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            y52 y52Var = new y52(z, this, j, z2, null);
            i02Var.Z = 1;
            Object objA = ij9.a(this.a, y52Var, i02Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object k(boolean z, boolean z2, long j, boolean z3, sp1 sp1Var) {
        j02 j02Var;
        if (sp1Var instanceof j02) {
            j02Var = (j02) sp1Var;
            int i = j02Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                j02Var.Z = i - Integer.MIN_VALUE;
            } else {
                j02Var = new j02(this, sp1Var);
            }
        } else {
            j02Var = new j02(this, sp1Var);
        }
        j02 j02Var2 = j02Var;
        Object obj = j02Var2.X;
        int i2 = j02Var2.Z;
        if (i2 == 0) {
            fy9.e(obj);
            k02 k02Var = new k02(z, z2, this, j, z3, null);
            j02Var2.Z = 1;
            Object objA = ij9.a(this.a, k02Var, j02Var2);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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
    public final Object l(boolean z, long j, sp1 sp1Var) {
        l02 l02Var;
        if (sp1Var instanceof l02) {
            l02Var = (l02) sp1Var;
            int i = l02Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                l02Var.Z = i - Integer.MIN_VALUE;
            } else {
                l02Var = new l02(this, sp1Var);
            }
        } else {
            l02Var = new l02(this, sp1Var);
        }
        Object obj = l02Var.X;
        int i2 = l02Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            k10 k10Var = new k10(z, this, j, null);
            l02Var.Z = 1;
            Object objA = ij9.a(this.a, k10Var, l02Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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
    public final Object m(boolean z, pq3 pq3Var, sp1 sp1Var) {
        m02 m02Var;
        if (sp1Var instanceof m02) {
            m02Var = (m02) sp1Var;
            int i = m02Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                m02Var.Z = i - Integer.MIN_VALUE;
            } else {
                m02Var = new m02(this, sp1Var);
            }
        } else {
            m02Var = new m02(this, sp1Var);
        }
        Object obj = m02Var.X;
        int i2 = m02Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            xx1 xx1Var = new xx1(z, this, pq3Var, null, 1);
            m02Var.Z = 1;
            Object objA = ij9.a(this.a, xx1Var, m02Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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
    public final Object n(boolean z, gr3 gr3Var, sp1 sp1Var) {
        n02 n02Var;
        if (sp1Var instanceof n02) {
            n02Var = (n02) sp1Var;
            int i = n02Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                n02Var.Z = i - Integer.MIN_VALUE;
            } else {
                n02Var = new n02(this, sp1Var);
            }
        } else {
            n02Var = new n02(this, sp1Var);
        }
        Object obj = n02Var.X;
        int i2 = n02Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            xx1 xx1Var = new xx1(z, this, gr3Var, null, 2);
            n02Var.Z = 1;
            Object objA = ij9.a(this.a, xx1Var, n02Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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
    public final Object o(boolean z, er3 er3Var, sp1 sp1Var) {
        o02 o02Var;
        if (sp1Var instanceof o02) {
            o02Var = (o02) sp1Var;
            int i = o02Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                o02Var.Z = i - Integer.MIN_VALUE;
            } else {
                o02Var = new o02(this, sp1Var);
            }
        } else {
            o02Var = new o02(this, sp1Var);
        }
        Object obj = o02Var.X;
        int i2 = o02Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            xx1 xx1Var = new xx1(z, this, er3Var, null, 3);
            o02Var.Z = 1;
            Object objA = ij9.a(this.a, xx1Var, o02Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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
    public final Object p(boolean z, boolean z2, sp1 sp1Var) {
        p02 p02Var;
        if (sp1Var instanceof p02) {
            p02Var = (p02) sp1Var;
            int i = p02Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                p02Var.Z = i - Integer.MIN_VALUE;
            } else {
                p02Var = new p02(this, sp1Var);
            }
        } else {
            p02Var = new p02(this, sp1Var);
        }
        Object obj = p02Var.X;
        int i2 = p02Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            q02 q02Var = new q02(z, this, z2, null);
            p02Var.Z = 1;
            Object objA = ij9.a(this.a, q02Var, p02Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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
    public final Object q(boolean z, sp1 sp1Var) {
        r02 r02Var;
        if (sp1Var instanceof r02) {
            r02Var = (r02) sp1Var;
            int i = r02Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                r02Var.Z = i - Integer.MIN_VALUE;
            } else {
                r02Var = new r02(this, sp1Var);
            }
        } else {
            r02Var = new r02(this, sp1Var);
        }
        Object obj = r02Var.X;
        int i2 = r02Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            e02 e02Var = new e02(this, z, rp1Var, 2);
            r02Var.Z = 1;
            Object objA = ij9.a(this.a, e02Var, r02Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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
    public final Object r(p11 p11Var, sp1 sp1Var) {
        s02 s02Var;
        if (sp1Var instanceof s02) {
            s02Var = (s02) sp1Var;
            int i = s02Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                s02Var.Z = i - Integer.MIN_VALUE;
            } else {
                s02Var = new s02(this, sp1Var);
            }
        } else {
            s02Var = new s02(this, sp1Var);
        }
        Object obj = s02Var.X;
        int i2 = s02Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            cs csVar = new cs(this, p11Var, rp1Var, 14);
            s02Var.Z = 1;
            Object objA = ij9.a(this.a, csVar, s02Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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
    public final Object s(h21 h21Var, sp1 sp1Var) {
        t02 t02Var;
        if (sp1Var instanceof t02) {
            t02Var = (t02) sp1Var;
            int i = t02Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                t02Var.Z = i - Integer.MIN_VALUE;
            } else {
                t02Var = new t02(this, sp1Var);
            }
        } else {
            t02Var = new t02(this, sp1Var);
        }
        Object obj = t02Var.X;
        int i2 = t02Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            cs csVar = new cs(this, h21Var, rp1Var, 15);
            t02Var.Z = 1;
            Object objA = ij9.a(this.a, csVar, t02Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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
    public final Object t(long j, sp1 sp1Var) {
        u02 u02Var;
        if (sp1Var instanceof u02) {
            u02Var = (u02) sp1Var;
            int i = u02Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                u02Var.Z = i - Integer.MIN_VALUE;
            } else {
                u02Var = new u02(this, sp1Var);
            }
        } else {
            u02Var = new u02(this, sp1Var);
        }
        Object obj = u02Var.X;
        int i2 = u02Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            qz1 qz1Var = new qz1(this, j, null, 1);
            u02Var.Z = 1;
            Object objA = ij9.a(this.a, qz1Var, u02Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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
    public final Object u(er3 er3Var, sp1 sp1Var) {
        v02 v02Var;
        if (sp1Var instanceof v02) {
            v02Var = (v02) sp1Var;
            int i = v02Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                v02Var.Z = i - Integer.MIN_VALUE;
            } else {
                v02Var = new v02(this, sp1Var);
            }
        } else {
            v02Var = new v02(this, sp1Var);
        }
        Object obj = v02Var.X;
        int i2 = v02Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            cs csVar = new cs(this, er3Var, rp1Var, 16);
            v02Var.Z = 1;
            Object objA = ij9.a(this.a, csVar, v02Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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
    public final Object v(boolean z, sp1 sp1Var) {
        w02 w02Var;
        if (sp1Var instanceof w02) {
            w02Var = (w02) sp1Var;
            int i = w02Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                w02Var.Z = i - Integer.MIN_VALUE;
            } else {
                w02Var = new w02(this, sp1Var);
            }
        } else {
            w02Var = new w02(this, sp1Var);
        }
        Object obj = w02Var.X;
        int i2 = w02Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            e02 e02Var = new e02(this, z, rp1Var, 3);
            w02Var.Z = 1;
            Object objA = ij9.a(this.a, e02Var, w02Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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
    public final Object w(int i, sp1 sp1Var) {
        x02 x02Var;
        if (sp1Var instanceof x02) {
            x02Var = (x02) sp1Var;
            int i2 = x02Var.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                x02Var.Z = i2 - Integer.MIN_VALUE;
            } else {
                x02Var = new x02(this, sp1Var);
            }
        } else {
            x02Var = new x02(this, sp1Var);
        }
        Object obj = x02Var.X;
        int i3 = x02Var.Z;
        rp1 rp1Var = null;
        if (i3 == 0) {
            fy9.e(obj);
            ou0 ou0Var = new ou0(this, i, rp1Var, 26);
            x02Var.Z = 1;
            Object objA = ij9.a(this.a, ou0Var, x02Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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
    public final Object x(long j, sp1 sp1Var) {
        y02 y02Var;
        if (sp1Var instanceof y02) {
            y02Var = (y02) sp1Var;
            int i = y02Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                y02Var.Z = i - Integer.MIN_VALUE;
            } else {
                y02Var = new y02(this, sp1Var);
            }
        } else {
            y02Var = new y02(this, sp1Var);
        }
        Object obj = y02Var.X;
        int i2 = y02Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            qz1 qz1Var = new qz1(this, j, null, 2);
            y02Var.Z = 1;
            Object objA = ij9.a(this.a, qz1Var, y02Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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
    public final Object y(c85 c85Var, sp1 sp1Var) {
        z02 z02Var;
        if (sp1Var instanceof z02) {
            z02Var = (z02) sp1Var;
            int i = z02Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                z02Var.Z = i - Integer.MIN_VALUE;
            } else {
                z02Var = new z02(this, sp1Var);
            }
        } else {
            z02Var = new z02(this, sp1Var);
        }
        Object obj = z02Var.X;
        int i2 = z02Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            cs csVar = new cs(this, c85Var, rp1Var, 17);
            z02Var.Z = 1;
            Object objA = ij9.a(this.a, csVar, z02Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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
    public final Object z(boolean z, sp1 sp1Var) {
        a12 a12Var;
        if (sp1Var instanceof a12) {
            a12Var = (a12) sp1Var;
            int i = a12Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                a12Var.Z = i - Integer.MIN_VALUE;
            } else {
                a12Var = new a12(this, sp1Var);
            }
        } else {
            a12Var = new a12(this, sp1Var);
        }
        Object obj = a12Var.X;
        int i2 = a12Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            e02 e02Var = new e02(this, z, rp1Var, 4);
            a12Var.Z = 1;
            Object objA = ij9.a(this.a, e02Var, a12Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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

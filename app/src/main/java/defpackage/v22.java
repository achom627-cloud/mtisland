package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v22 {
    public final ov1 a;
    public final ty1 b;

    public v22(ov1 ov1Var, ty1 ty1Var) {
        ov1Var.getClass();
        this.a = ov1Var;
        this.b = ty1Var;
    }

    public final t13 a() {
        return pz9.i(new h12(this.a.v(), this, 0));
    }

    public final t13 b() {
        return pz9.i(new h12(this.a.v(), this, 1));
    }

    public final t13 c() {
        return pz9.i(new h12(this.a.v(), this, 4));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(sp1 sp1Var) {
        u12 u12Var;
        if (sp1Var instanceof u12) {
            u12Var = (u12) sp1Var;
            int i = u12Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                u12Var.Z = i - Integer.MIN_VALUE;
            } else {
                u12Var = new u12(this, sp1Var);
            }
        } else {
            u12Var = new u12(this, sp1Var);
        }
        Object objK = u12Var.X;
        int i2 = u12Var.Z;
        if (i2 == 0) {
            fy9.e(objK);
            t13 t13VarV = this.a.v();
            u12Var.Z = 1;
            objK = pz9.k(t13VarV, u12Var);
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
        Long l = (Long) ((dy4) objK).c(this.b.e);
        return new Long(l != null ? l.longValue() : System.currentTimeMillis());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(sp1 sp1Var) {
        h22 h22Var;
        if (sp1Var instanceof h22) {
            h22Var = (h22) sp1Var;
            int i = h22Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                h22Var.Z = i - Integer.MIN_VALUE;
            } else {
                h22Var = new h22(this, sp1Var);
            }
        } else {
            h22Var = new h22(this, sp1Var);
        }
        Object obj = h22Var.X;
        int i2 = h22Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            i22 i22Var = new i22(this, null, 0);
            h22Var.Z = 1;
            Object objA = ij9.a(this.a, i22Var, h22Var);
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
    public final Object f(sp1 sp1Var) {
        j22 j22Var;
        if (sp1Var instanceof j22) {
            j22Var = (j22) sp1Var;
            int i = j22Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                j22Var.Z = i - Integer.MIN_VALUE;
            } else {
                j22Var = new j22(this, sp1Var);
            }
        } else {
            j22Var = new j22(this, sp1Var);
        }
        Object obj = j22Var.X;
        int i2 = j22Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            i22 i22Var = new i22(this, null, 1);
            j22Var.Z = 1;
            Object objA = ij9.a(this.a, i22Var, j22Var);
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
    public final Object g(String str, sp1 sp1Var) {
        k22 k22Var;
        if (sp1Var instanceof k22) {
            k22Var = (k22) sp1Var;
            int i = k22Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                k22Var.Z = i - Integer.MIN_VALUE;
            } else {
                k22Var = new k22(this, sp1Var);
            }
        } else {
            k22Var = new k22(this, sp1Var);
        }
        Object obj = k22Var.X;
        int i2 = k22Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            cs csVar = new cs(this, str, rp1Var, 18);
            k22Var.Z = 1;
            Object objA = ij9.a(this.a, csVar, k22Var);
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
    public final Object h(sp1 sp1Var) {
        l22 l22Var;
        if (sp1Var instanceof l22) {
            l22Var = (l22) sp1Var;
            int i = l22Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                l22Var.Z = i - Integer.MIN_VALUE;
            } else {
                l22Var = new l22(this, sp1Var);
            }
        } else {
            l22Var = new l22(this, sp1Var);
        }
        Object obj = l22Var.X;
        int i2 = l22Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            i22 i22Var = new i22(this, null, 2);
            l22Var.Z = 1;
            Object objA = ij9.a(this.a, i22Var, l22Var);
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
    public final Object i(sp1 sp1Var) {
        m22 m22Var;
        if (sp1Var instanceof m22) {
            m22Var = (m22) sp1Var;
            int i = m22Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                m22Var.Z = i - Integer.MIN_VALUE;
            } else {
                m22Var = new m22(this, sp1Var);
            }
        } else {
            m22Var = new m22(this, sp1Var);
        }
        Object obj = m22Var.X;
        int i2 = m22Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            i22 i22Var = new i22(this, null, 3);
            m22Var.Z = 1;
            Object objA = ij9.a(this.a, i22Var, m22Var);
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
    public final Object j(int i, sp1 sp1Var) {
        n22 n22Var;
        if (sp1Var instanceof n22) {
            n22Var = (n22) sp1Var;
            int i2 = n22Var.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                n22Var.Z = i2 - Integer.MIN_VALUE;
            } else {
                n22Var = new n22(this, sp1Var);
            }
        } else {
            n22Var = new n22(this, sp1Var);
        }
        Object obj = n22Var.X;
        int i3 = n22Var.Z;
        rp1 rp1Var = null;
        if (i3 == 0) {
            fy9.e(obj);
            o22 o22Var = new o22(this, i, rp1Var, 0);
            n22Var.Z = 1;
            Object objA = ij9.a(this.a, o22Var, n22Var);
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
    public final Object k(boolean z, sp1 sp1Var) {
        p22 p22Var;
        if (sp1Var instanceof p22) {
            p22Var = (p22) sp1Var;
            int i = p22Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                p22Var.Z = i - Integer.MIN_VALUE;
            } else {
                p22Var = new p22(this, sp1Var);
            }
        } else {
            p22Var = new p22(this, sp1Var);
        }
        Object obj = p22Var.X;
        int i2 = p22Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            r10 r10Var = new r10(this, z, (rp1) null);
            p22Var.Z = 1;
            Object objA = ij9.a(this.a, r10Var, p22Var);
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
    public final Object l(int i, sp1 sp1Var) {
        q22 q22Var;
        if (sp1Var instanceof q22) {
            q22Var = (q22) sp1Var;
            int i2 = q22Var.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                q22Var.Z = i2 - Integer.MIN_VALUE;
            } else {
                q22Var = new q22(this, sp1Var);
            }
        } else {
            q22Var = new q22(this, sp1Var);
        }
        Object obj = q22Var.X;
        int i3 = q22Var.Z;
        rp1 rp1Var = null;
        int i4 = 1;
        if (i3 == 0) {
            fy9.e(obj);
            o22 o22Var = new o22(this, i, rp1Var, i4);
            q22Var.Z = 1;
            Object objA = ij9.a(this.a, o22Var, q22Var);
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
    public final Object m(sr srVar, sp1 sp1Var) {
        r22 r22Var;
        if (sp1Var instanceof r22) {
            r22Var = (r22) sp1Var;
            int i = r22Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                r22Var.Z = i - Integer.MIN_VALUE;
            } else {
                r22Var = new r22(this, sp1Var);
            }
        } else {
            r22Var = new r22(this, sp1Var);
        }
        Object obj = r22Var.X;
        int i2 = r22Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            cs csVar = new cs(this, srVar, rp1Var, 19);
            r22Var.Z = 1;
            Object objA = ij9.a(this.a, csVar, r22Var);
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
    public final Object n(ArrayList arrayList, sp1 sp1Var) {
        s22 s22Var;
        if (sp1Var instanceof s22) {
            s22Var = (s22) sp1Var;
            int i = s22Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                s22Var.Z = i - Integer.MIN_VALUE;
            } else {
                s22Var = new s22(this, sp1Var);
            }
        } else {
            s22Var = new s22(this, sp1Var);
        }
        Object obj = s22Var.X;
        int i2 = s22Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            cs csVar = new cs(this, arrayList, rp1Var, 20);
            s22Var.Z = 1;
            Object objA = ij9.a(this.a, csVar, s22Var);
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
    public final Object o(String str, int i, sp1 sp1Var) {
        t22 t22Var;
        if (sp1Var instanceof t22) {
            t22Var = (t22) sp1Var;
            int i2 = t22Var.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                t22Var.Z = i2 - Integer.MIN_VALUE;
            } else {
                t22Var = new t22(this, sp1Var);
            }
        } else {
            t22Var = new t22(this, sp1Var);
        }
        Object obj = t22Var.X;
        int i3 = t22Var.Z;
        if (i3 == 0) {
            fy9.e(obj);
            cz1 cz1Var = new cz1(this, str, i, (rp1) null);
            t22Var.Z = 1;
            Object objA = ij9.a(this.a, cz1Var, t22Var);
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
    public final Object p(sp1 sp1Var) {
        u22 u22Var;
        if (sp1Var instanceof u22) {
            u22Var = (u22) sp1Var;
            int i = u22Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                u22Var.Z = i - Integer.MIN_VALUE;
            } else {
                u22Var = new u22(this, sp1Var);
            }
        } else {
            u22Var = new u22(this, sp1Var);
        }
        Object obj = u22Var.X;
        int i2 = u22Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            i22 i22Var = new i22(this, null, 4);
            u22Var.Z = 1;
            Object objA = ij9.a(this.a, i22Var, u22Var);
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

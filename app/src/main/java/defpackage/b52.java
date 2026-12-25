package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b52 {
    public final ov1 a;
    public final ty1 b;
    public final f24 c;

    public b52(ov1 ov1Var, ty1 ty1Var) {
        ov1Var.getClass();
        this.a = ov1Var;
        this.b = ty1Var;
        this.c = y6a.c(new ta1(23));
    }

    public static final gp0 a(b52 b52Var, dy4 dy4Var, boolean z) {
        gp0 gp0VarM = b52Var.m(dy4Var, z);
        if (gp0VarM != null) {
            return gp0VarM;
        }
        ty1 ty1Var = b52Var.b;
        if (z) {
            Long l = (Long) dy4Var.c(ty1Var.x0);
            long jLongValue = l != null ? l.longValue() : 0L;
            Boolean bool = (Boolean) dy4Var.c(ty1Var.t0);
            boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
            Float f = (Float) dy4Var.c(ty1Var.v0);
            float fFloatValue = f != null ? f.floatValue() : 0.0f;
            Boolean bool2 = (Boolean) dy4Var.c(ty1Var.x);
            boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
            Boolean bool3 = (Boolean) dy4Var.c(ty1Var.y);
            boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : false;
            Boolean bool4 = (Boolean) dy4Var.c(ty1Var.C);
            return new gp0(jLongValue, zBooleanValue, fFloatValue, zBooleanValue3, zBooleanValue2, bool4 != null ? bool4.booleanValue() : false, 180208);
        }
        Long l2 = (Long) dy4Var.c(ty1Var.w0);
        long jLongValue2 = l2 != null ? l2.longValue() : 0L;
        Boolean bool5 = (Boolean) dy4Var.c(ty1Var.s0);
        boolean zBooleanValue4 = bool5 != null ? bool5.booleanValue() : true;
        Float f2 = (Float) dy4Var.c(ty1Var.u0);
        float fFloatValue2 = f2 != null ? f2.floatValue() : 0.0f;
        Boolean bool6 = (Boolean) dy4Var.c(ty1Var.z);
        boolean zBooleanValue5 = bool6 != null ? bool6.booleanValue() : false;
        Boolean bool7 = (Boolean) dy4Var.c(ty1Var.A);
        boolean zBooleanValue6 = bool7 != null ? bool7.booleanValue() : false;
        Boolean bool8 = (Boolean) dy4Var.c(ty1Var.B);
        return new gp0(jLongValue2, zBooleanValue4, fFloatValue2, zBooleanValue6, zBooleanValue5, bool8 != null ? bool8.booleanValue() : false, 180208);
    }

    public static final a17 b(b52 b52Var, dy4 dy4Var) {
        Object g66Var;
        String str = (String) dy4Var.c(b52Var.b.F);
        if (str != null) {
            try {
                f24 f24Var = b52Var.c;
                f24Var.getClass();
                g66Var = (a17) f24Var.a(a17.Companion.serializer(), str);
            } catch (Throwable th) {
                g66Var = new g66(th);
            }
            if (g66Var instanceof g66) {
                g66Var = null;
            }
            a17 a17Var = (a17) g66Var;
            if (a17Var != null) {
                return a17Var;
            }
        }
        return new a17();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(long j, sp1 sp1Var) {
        h32 h32Var;
        if (sp1Var instanceof h32) {
            h32Var = (h32) sp1Var;
            int i = h32Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                h32Var.Z = i - Integer.MIN_VALUE;
            } else {
                h32Var = new h32(this, sp1Var);
            }
        } else {
            h32Var = new h32(this, sp1Var);
        }
        Object obj = h32Var.X;
        int i2 = h32Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            l10 l10Var = new l10(this, j, null);
            h32Var.Z = 1;
            Object objA = ij9.a(this.a, l10Var, h32Var);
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

    public final t13 d() {
        return pz9.i(new l32(this.a.v(), this, 3));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(vr4 vr4Var, sp1 sp1Var) {
        o42 o42Var;
        if (sp1Var instanceof o42) {
            o42Var = (o42) sp1Var;
            int i = o42Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                o42Var.Z = i - Integer.MIN_VALUE;
            } else {
                o42Var = new o42(this, sp1Var);
            }
        } else {
            o42Var = new o42(this, sp1Var);
        }
        Object obj = o42Var.X;
        int i2 = o42Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            cs csVar = new cs(this, vr4Var, rp1Var, 22);
            o42Var.Z = 1;
            Object objA = ij9.a(this.a, csVar, o42Var);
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
        p42 p42Var;
        if (sp1Var instanceof p42) {
            p42Var = (p42) sp1Var;
            int i = p42Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                p42Var.Z = i - Integer.MIN_VALUE;
            } else {
                p42Var = new p42(this, sp1Var);
            }
        } else {
            p42Var = new p42(this, sp1Var);
        }
        Object obj = p42Var.X;
        int i2 = p42Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            q42 q42Var = new q42(this, null, 0);
            p42Var.Z = 1;
            Object objA = ij9.a(this.a, q42Var, p42Var);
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
    public final Object g(sp1 sp1Var) {
        r42 r42Var;
        if (sp1Var instanceof r42) {
            r42Var = (r42) sp1Var;
            int i = r42Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                r42Var.Z = i - Integer.MIN_VALUE;
            } else {
                r42Var = new r42(this, sp1Var);
            }
        } else {
            r42Var = new r42(this, sp1Var);
        }
        Object obj = r42Var.X;
        int i2 = r42Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            q42 q42Var = new q42(this, null, 1);
            r42Var.Z = 1;
            Object objA = ij9.a(this.a, q42Var, r42Var);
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
        s42 s42Var;
        if (sp1Var instanceof s42) {
            s42Var = (s42) sp1Var;
            int i = s42Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                s42Var.Z = i - Integer.MIN_VALUE;
            } else {
                s42Var = new s42(this, sp1Var);
            }
        } else {
            s42Var = new s42(this, sp1Var);
        }
        Object obj = s42Var.X;
        int i2 = s42Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            q42 q42Var = new q42(this, null, 2);
            s42Var.Z = 1;
            Object objA = ij9.a(this.a, q42Var, s42Var);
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
        t42 t42Var;
        if (sp1Var instanceof t42) {
            t42Var = (t42) sp1Var;
            int i = t42Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                t42Var.Z = i - Integer.MIN_VALUE;
            } else {
                t42Var = new t42(this, sp1Var);
            }
        } else {
            t42Var = new t42(this, sp1Var);
        }
        Object obj = t42Var.X;
        int i2 = t42Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            q42 q42Var = new q42(this, null, 3);
            t42Var.Z = 1;
            Object objA = ij9.a(this.a, q42Var, t42Var);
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
    public final Object j(boolean z, sp1 sp1Var) {
        u42 u42Var;
        if (sp1Var instanceof u42) {
            u42Var = (u42) sp1Var;
            int i = u42Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                u42Var.Z = i - Integer.MIN_VALUE;
            } else {
                u42Var = new u42(this, sp1Var);
            }
        } else {
            u42Var = new u42(this, sp1Var);
        }
        Object obj = u42Var.X;
        int i2 = u42Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            v42 v42Var = new v42(this, z, null, 0);
            u42Var.Z = 1;
            Object objA = ij9.a(this.a, v42Var, u42Var);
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
    public final Object k(sp1 sp1Var) {
        w42 w42Var;
        if (sp1Var instanceof w42) {
            w42Var = (w42) sp1Var;
            int i = w42Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                w42Var.Z = i - Integer.MIN_VALUE;
            } else {
                w42Var = new w42(this, sp1Var);
            }
        } else {
            w42Var = new w42(this, sp1Var);
        }
        Object obj = w42Var.X;
        int i2 = w42Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            q42 q42Var = new q42(this, null, 4);
            w42Var.Z = 1;
            Object objA = ij9.a(this.a, q42Var, w42Var);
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
    public final Object l(boolean z, sp1 sp1Var) {
        x42 x42Var;
        if (sp1Var instanceof x42) {
            x42Var = (x42) sp1Var;
            int i = x42Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                x42Var.Z = i - Integer.MIN_VALUE;
            } else {
                x42Var = new x42(this, sp1Var);
            }
        } else {
            x42Var = new x42(this, sp1Var);
        }
        Object obj = x42Var.X;
        int i2 = x42Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            v42 v42Var = new v42(this, z, null, 1);
            x42Var.Z = 1;
            Object objA = ij9.a(this.a, v42Var, x42Var);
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

    public final gp0 m(dy4 dy4Var, boolean z) {
        Object g66Var;
        ty1 ty1Var = this.b;
        String str = (String) dy4Var.c(z ? ty1Var.E : ty1Var.D);
        if (str == null) {
            return null;
        }
        try {
            f24 f24Var = this.c;
            f24Var.getClass();
            g66Var = (gp0) f24Var.a(gp0.Companion.serializer(), str);
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        return (gp0) (g66Var instanceof g66 ? null : g66Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(boolean z, z83 z83Var, sp1 sp1Var) {
        y42 y42Var;
        if (sp1Var instanceof y42) {
            y42Var = (y42) sp1Var;
            int i = y42Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                y42Var.Z = i - Integer.MIN_VALUE;
            } else {
                y42Var = new y42(this, sp1Var);
            }
        } else {
            y42Var = new y42(this, sp1Var);
        }
        Object obj = y42Var.X;
        int i2 = y42Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            xx1 xx1Var = new xx1(z83Var, this, z, (rp1) null);
            y42Var.Z = 1;
            Object objA = ij9.a(this.a, xx1Var, y42Var);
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
    public final Object o(hf5 hf5Var, sp1 sp1Var) {
        z42 z42Var;
        if (sp1Var instanceof z42) {
            z42Var = (z42) sp1Var;
            int i = z42Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                z42Var.Z = i - Integer.MIN_VALUE;
            } else {
                z42Var = new z42(this, sp1Var);
            }
        } else {
            z42Var = new z42(this, sp1Var);
        }
        Object obj = z42Var.X;
        int i2 = z42Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            cs csVar = new cs(this, hf5Var, rp1Var, 23);
            z42Var.Z = 1;
            Object objA = ij9.a(this.a, csVar, z42Var);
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
    public final Object p(z83 z83Var, sp1 sp1Var) {
        a52 a52Var;
        if (sp1Var instanceof a52) {
            a52Var = (a52) sp1Var;
            int i = a52Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                a52Var.Z = i - Integer.MIN_VALUE;
            } else {
                a52Var = new a52(this, sp1Var);
            }
        } else {
            a52Var = new a52(this, sp1Var);
        }
        Object obj = a52Var.X;
        int i2 = a52Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            cs csVar = new cs(this, z83Var, rp1Var, 24);
            a52Var.Z = 1;
            Object objA = ij9.a(this.a, csVar, a52Var);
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

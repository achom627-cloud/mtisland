package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jg6 extends p00 {
    public static final dm t = new dm(0.0f);
    public static final dm u = new dm(1.0f);
    public final ji5 c;
    public final ji5 d;
    public Object e;
    public fi7 f;
    public long g;
    public final fa5 h;
    public xw6 i;
    public final fi5 j;
    public wl0 k;
    public final ez4 l;
    public final bz4 m;
    public long n;
    public final yx4 o;
    public cg6 p;
    public final bg6 q;
    public float r;
    public final bg6 s;

    /* JADX WARN: Type inference failed for: r3v6, types: [bg6] */
    /* JADX WARN: Type inference failed for: r3v7, types: [bg6] */
    public jg6(uz4 uz4Var) {
        super(8);
        this.c = a5a.k(uz4Var);
        this.d = a5a.k(uz4Var);
        this.e = uz4Var;
        this.h = new fa5(15, this);
        this.j = new fi5(0.0f);
        this.l = new ez4();
        this.m = new bz4();
        this.n = Long.MIN_VALUE;
        this.o = new yx4();
        final int i = 0;
        this.q = new z83(this) { // from class: bg6
            public final /* synthetic */ jg6 V;

            {
                this.V = this;
            }

            @Override // defpackage.z83
            public final Object n(Object obj) {
                int i2 = i;
                mm7 mm7Var = mm7.a;
                jg6 jg6Var = this.V;
                long jLongValue = ((Long) obj).longValue();
                switch (i2) {
                    case 0:
                        jg6Var.n = jLongValue;
                        break;
                    default:
                        long j = jLongValue - jg6Var.n;
                        jg6Var.n = jLongValue;
                        long j2 = ln4.j(j / ((double) jg6Var.r));
                        yx4 yx4Var = jg6Var.o;
                        if (yx4Var.j()) {
                            Object[] objArr = yx4Var.a;
                            int i3 = yx4Var.b;
                            int i4 = 0;
                            for (int i5 = 0; i5 < i3; i5++) {
                                cg6 cg6Var = (cg6) objArr[i5];
                                jg6.N(cg6Var, j2);
                                cg6Var.c = true;
                            }
                            fi7 fi7Var = jg6Var.f;
                            if (fi7Var != null) {
                                fi7Var.q();
                            }
                            int i6 = yx4Var.b;
                            Object[] objArr2 = yx4Var.a;
                            ox3 ox3VarI = xu9.i(0, i6);
                            int i7 = ox3VarI.U;
                            int i8 = ox3VarI.V;
                            if (i7 <= i8) {
                                while (true) {
                                    objArr2[i7 - i4] = objArr2[i7];
                                    if (((cg6) objArr2[i7]).c) {
                                        i4++;
                                    }
                                    if (i7 != i8) {
                                        i7++;
                                    }
                                }
                            }
                            bt.s(i6 - i4, i6, null, objArr2);
                            yx4Var.b -= i4;
                        }
                        cg6 cg6Var2 = jg6Var.p;
                        if (cg6Var2 != null) {
                            cg6Var2.g = jg6Var.g;
                            jg6.N(cg6Var2, j2);
                            jg6Var.Q(cg6Var2.d);
                            if (cg6Var2.d == 1.0f) {
                                jg6Var.p = null;
                            }
                            jg6Var.P();
                        }
                        break;
                }
                return mm7Var;
            }
        };
        final int i2 = 1;
        this.s = new z83(this) { // from class: bg6
            public final /* synthetic */ jg6 V;

            {
                this.V = this;
            }

            @Override // defpackage.z83
            public final Object n(Object obj) {
                int i3 = i2;
                mm7 mm7Var = mm7.a;
                jg6 jg6Var = this.V;
                long jLongValue = ((Long) obj).longValue();
                switch (i3) {
                    case 0:
                        jg6Var.n = jLongValue;
                        break;
                    default:
                        long j = jLongValue - jg6Var.n;
                        jg6Var.n = jLongValue;
                        long j2 = ln4.j(j / ((double) jg6Var.r));
                        yx4 yx4Var = jg6Var.o;
                        if (yx4Var.j()) {
                            Object[] objArr = yx4Var.a;
                            int i4 = yx4Var.b;
                            int i5 = 0;
                            for (int i6 = 0; i6 < i4; i6++) {
                                cg6 cg6Var = (cg6) objArr[i6];
                                jg6.N(cg6Var, j2);
                                cg6Var.c = true;
                            }
                            fi7 fi7Var = jg6Var.f;
                            if (fi7Var != null) {
                                fi7Var.q();
                            }
                            int i7 = yx4Var.b;
                            Object[] objArr2 = yx4Var.a;
                            ox3 ox3VarI = xu9.i(0, i7);
                            int i8 = ox3VarI.U;
                            int i9 = ox3VarI.V;
                            if (i8 <= i9) {
                                while (true) {
                                    objArr2[i8 - i5] = objArr2[i8];
                                    if (((cg6) objArr2[i8]).c) {
                                        i5++;
                                    }
                                    if (i8 != i9) {
                                        i8++;
                                    }
                                }
                            }
                            bt.s(i7 - i5, i7, null, objArr2);
                            yx4Var.b -= i5;
                        }
                        cg6 cg6Var2 = jg6Var.p;
                        if (cg6Var2 != null) {
                            cg6Var2.g = jg6Var.g;
                            jg6.N(cg6Var2, j2);
                            jg6Var.Q(cg6Var2.d);
                            if (cg6Var2.d == 1.0f) {
                                jg6Var.p = null;
                            }
                            jg6Var.P();
                        }
                        break;
                }
                return mm7Var;
            }
        };
    }

    public static final void H(jg6 jg6Var) {
        fi7 fi7Var = jg6Var.f;
        fi5 fi5Var = jg6Var.j;
        if (fi7Var == null) {
            return;
        }
        cg6 cg6Var = jg6Var.p;
        if (cg6Var == null) {
            if (jg6Var.g <= 0 || fi5Var.i() == 1.0f || oz3.d(jg6Var.d.getValue(), jg6Var.c.getValue())) {
                cg6Var = null;
            } else {
                cg6Var = new cg6();
                cg6Var.d = fi5Var.i();
                long j = jg6Var.g;
                cg6Var.g = j;
                cg6Var.h = ln4.j((1.0d - ((double) fi5Var.i())) * j);
                cg6Var.e.e(0, fi5Var.i());
            }
        }
        if (cg6Var != null) {
            cg6Var.g = jg6Var.g;
            jg6Var.o.a(cg6Var);
            fi7Var.n(cg6Var);
        }
        jg6Var.p = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object I(jg6 jg6Var, sp1 sp1Var) {
        eg6 eg6Var;
        yx4 yx4Var = jg6Var.o;
        if (sp1Var instanceof eg6) {
            eg6Var = (eg6) sp1Var;
            int i = eg6Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                eg6Var.Z = i - Integer.MIN_VALUE;
            } else {
                eg6Var = new eg6(jg6Var, sp1Var);
            }
        } else {
            eg6Var = new eg6(jg6Var, sp1Var);
        }
        xq1 xq1Var = eg6Var.V;
        Object obj = eg6Var.X;
        int i2 = eg6Var.Z;
        mm7 mm7Var = mm7.a;
        Object obj2 = hr1.U;
        if (i2 == 0) {
            fy9.e(obj);
            if (yx4Var.i() && jg6Var.p == null) {
                return mm7Var;
            }
            xq1Var.getClass();
            if (p7a.i(xq1Var) == 0.0f) {
                jg6Var.M();
                jg6Var.n = Long.MIN_VALUE;
                return mm7Var;
            }
            if (jg6Var.n == Long.MIN_VALUE) {
                bg6 bg6Var = jg6Var.q;
                eg6Var.Z = 1;
                xq1Var.getClass();
                if (op8.b(xq1Var).a(bg6Var, eg6Var) != obj2) {
                }
            }
            return obj2;
        }
        if (i2 != 1 && i2 != 2) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        do {
            if (!yx4Var.j() && jg6Var.p == null) {
                jg6Var.n = Long.MIN_VALUE;
                return mm7Var;
            }
            eg6Var.Z = 2;
        } while (jg6Var.L(eg6Var) != obj2);
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0075  */
    /* JADX WARN: Code duplicated, block: B:27:0x0078  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object J(jg6 jg6Var, sp1 sp1Var) {
        hg6 hg6Var;
        Object value;
        Object obj;
        ez4 ez4Var = jg6Var.l;
        if (sp1Var instanceof hg6) {
            hg6Var = (hg6) sp1Var;
            int i = hg6Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                hg6Var.a0 = i - Integer.MIN_VALUE;
            } else {
                hg6Var = new hg6(jg6Var, sp1Var);
            }
        } else {
            hg6Var = new hg6(jg6Var, sp1Var);
        }
        Object obj2 = hg6Var.Y;
        int i2 = hg6Var.a0;
        hr1 hr1Var = hr1.U;
        if (i2 == 0) {
            fy9.e(obj2);
            value = jg6Var.c.getValue();
            hg6Var.X = value;
            hg6Var.a0 = 1;
            if (ez4Var.h(hg6Var) != hr1Var) {
            }
            return hr1Var;
        }
        if (i2 == 1) {
            Object obj3 = hg6Var.X;
            fy9.e(obj2);
            value = obj3;
        } else {
            if (i2 != 2) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = hg6Var.X;
            fy9.e(obj2);
        }
        if (oz3.d(obj2, obj)) {
            return mm7.a;
        }
        jg6Var.n = Long.MIN_VALUE;
        throw new CancellationException("targetState while waiting for composition");
        hg6Var.X = value;
        hg6Var.a0 = 2;
        wl0 wl0Var = new wl0(1, o6a.c(hg6Var));
        wl0Var.x();
        jg6Var.k = wl0Var;
        ez4Var.g(null);
        Object objV = wl0Var.v();
        if (objV != hr1Var) {
            obj = value;
            obj2 = objV;
            if (oz3.d(obj2, obj)) {
                return mm7.a;
            }
            jg6Var.n = Long.MIN_VALUE;
            throw new CancellationException("targetState while waiting for composition");
        }
        return hr1Var;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x0084, please report this as an issue */
    public static final Object K(jg6 jg6Var, sp1 sp1Var) {
        ig6 ig6Var;
        Object value;
        Object obj;
        ez4 ez4Var = jg6Var.l;
        if (sp1Var instanceof ig6) {
            ig6Var = (ig6) sp1Var;
            int i = ig6Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ig6Var.a0 = i - Integer.MIN_VALUE;
            } else {
                ig6Var = new ig6(jg6Var, sp1Var);
            }
        } else {
            ig6Var = new ig6(jg6Var, sp1Var);
        }
        Object obj2 = ig6Var.Y;
        int i2 = ig6Var.a0;
        hr1 hr1Var = hr1.U;
        if (i2 == 0) {
            fy9.e(obj2);
            value = jg6Var.c.getValue();
            ig6Var.X = value;
            ig6Var.a0 = 1;
            if (ez4Var.h(ig6Var) != hr1Var) {
            }
            return hr1Var;
        }
        if (i2 == 1) {
            Object obj3 = ig6Var.X;
            fy9.e(obj2);
            value = obj3;
        } else {
            if (i2 != 2) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = ig6Var.X;
            fy9.e(obj2);
        }
        if (!oz3.d(obj2, obj)) {
            jg6Var.n = Long.MIN_VALUE;
            throw new CancellationException("snapTo() was canceled because state was changed to " + obj2 + " instead of " + obj);
        }
        return mm7.a;
        if (!oz3.d(value, jg6Var.e)) {
            ig6Var.X = value;
            ig6Var.a0 = 2;
            wl0 wl0Var = new wl0(1, o6a.c(ig6Var));
            wl0Var.x();
            jg6Var.k = wl0Var;
            ez4Var.g(null);
            Object objV = wl0Var.v();
            if (objV != hr1Var) {
                obj = value;
                obj2 = objV;
                if (!oz3.d(obj2, obj)) {
                    jg6Var.n = Long.MIN_VALUE;
                    throw new CancellationException("snapTo() was canceled because state was changed to " + obj2 + " instead of " + obj);
                }
            }
            return hr1Var;
        }
        ez4Var.g(null);
        return mm7.a;
    }

    public static void N(cg6 cg6Var, long j) {
        long j2 = cg6Var.a + j;
        cg6Var.a = j2;
        long j3 = cg6Var.h;
        if (j2 >= j3) {
            cg6Var.d = 1.0f;
            return;
        }
        hs7 hs7Var = cg6Var.b;
        dm dmVar = cg6Var.e;
        if (hs7Var == null) {
            float f = j2 / j3;
            cg6Var.d = (f * 1.0f) + ((1.0f - f) * dmVar.a(0));
            return;
        }
        dm dmVar2 = cg6Var.f;
        if (dmVar2 == null) {
            dmVar2 = t;
        }
        cg6Var.d = xu9.b(((dm) hs7Var.p(j2, dmVar, u, dmVar2)).a(0), 0.0f, 1.0f);
    }

    @Override // defpackage.p00
    public final void C(Object obj) {
        this.d.setValue(obj);
    }

    @Override // defpackage.p00
    public final void D(fi7 fi7Var) {
        fi7 fi7Var2 = this.f;
        if (fi7Var2 != null && !fi7Var.equals(fi7Var2)) {
            yr5.b("An instance of SeekableTransitionState has been used in different Transitions. Previous instance: " + this.f + ", new instance: " + fi7Var);
        }
        this.f = fi7Var;
    }

    @Override // defpackage.p00
    public final void E() {
        this.f = null;
        xw6 xw6Var = this.i;
        if (xw6Var != null) {
            xw6Var.b(this);
        }
    }

    public final Object L(sp1 sp1Var) {
        float fI = p7a.i(sp1Var.i());
        mm7 mm7Var = mm7.a;
        if (fI <= 0.0f) {
            M();
            return mm7Var;
        }
        this.r = fI;
        Object objA = op8.b(sp1Var.i()).a(this.s, sp1Var);
        return objA == hr1.U ? objA : mm7Var;
    }

    public final void M() {
        fi7 fi7Var = this.f;
        if (fi7Var != null) {
            fi7Var.c();
        }
        this.o.d();
        if (this.p != null) {
            this.p = null;
            Q(1.0f);
            P();
        }
    }

    public final Object O(float f, Object obj, e67 e67Var) {
        if (0.0f > f || f > 1.0f) {
            yr5.a("Expecting fraction between 0 and 1. Got " + f);
        }
        fi7 fi7Var = this.f;
        if (fi7Var != null) {
            Object objA = bz4.a(this.m, new gg6(obj, this.c.getValue(), this, fi7Var, f, null), e67Var);
            if (objA == hr1.U) {
                return objA;
            }
        }
        return mm7.a;
    }

    public final void P() {
        fi7 fi7Var = this.f;
        if (fi7Var == null) {
            return;
        }
        fi7Var.m(ln4.j(((double) this.j.i()) * ((Number) fi7Var.m.getValue()).longValue()));
    }

    public final void Q(float f) {
        this.j.k(f);
    }

    public final void R(xw6 xw6Var) {
        tq1 tq1Var;
        if (oz3.d(this.i, xw6Var)) {
            return;
        }
        xw6 xw6Var2 = this.i;
        if (xw6Var2 != null) {
            xw6Var2.b(this);
        }
        xw6 xw6Var3 = this.i;
        if (xw6Var3 != null && (tq1Var = xw6Var3.h) != null) {
            tq1Var.h();
        }
        this.i = xw6Var;
        if (xw6Var != null) {
            xw6Var.e();
        }
        xw6 xw6Var4 = this.i;
        if (xw6Var4 != null) {
            xw6Var4.d(this, lu9.a, this.h);
        }
    }

    @Override // defpackage.p00
    public final Object u() {
        return this.d.getValue();
    }

    @Override // defpackage.p00
    public final Object w() {
        return this.c.getValue();
    }
}

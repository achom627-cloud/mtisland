package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ug5 implements lf6 {
    public final oy4 A;
    public final oy4 B;
    public final ji5 C;
    public final ji5 D;
    public final ji5 E;
    public final ji5 F;
    public boolean a;
    public lg5 b;
    public final ji5 c;
    public final ng5 d;
    public int e;
    public int f;
    public long g;
    public long h;
    public float i;
    public float j;
    public final ha2 k;
    public final boolean l;
    public final ji5 m;
    public dc2 n;
    public int o;
    public final nx4 p;
    public final gi5 q;
    public final gi5 r;
    public final mc2 s;
    public final w84 t;
    public final cg5 u;
    public final d80 v;
    public final yx w;
    public final ji5 x;
    public final t94 y;
    public final t84 z;

    public ug5(int i, float f) {
        double d = f;
        if (-0.5d > d || d > 0.5d) {
            yv3.a("currentPageOffsetFraction " + f + " is not within the range -0.5 to 0.5");
        }
        this.c = a5a.k(new p95(0L));
        this.d = new ng5(i, f, this);
        this.e = i;
        this.g = Long.MAX_VALUE;
        final int i2 = 0;
        this.k = new ha2(new z83(this) { // from class: pg5
            public final /* synthetic */ ug5 V;

            {
                this.V = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v7 */
            /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Float] */
            /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Number] */
            /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.Long] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // defpackage.z83
            public final Object n(Object obj) {
                lg5 lg5Var;
                int i3 = i2;
                mm7 mm7Var = mm7.a;
                lg5 lg5Var2 = null;
                ug5 ug5Var = this.V;
                switch (i3) {
                    case 0:
                        ?? ValueOf = (Float) obj;
                        float fFloatValue = ValueOf.floatValue();
                        long jC = l89.c(ug5Var);
                        float f2 = ug5Var.i + fFloatValue;
                        long j = ln4.j(f2);
                        ug5Var.i = f2 - j;
                        if (Math.abs(fFloatValue) >= 1.0E-4f) {
                            long j2 = jC + j;
                            long jD = xu9.d(j2, ug5Var.h, ug5Var.g);
                            ?? r0 = j2 != jD;
                            long j3 = jD - jC;
                            float f3 = j3;
                            ug5Var.j = f3;
                            if (Math.abs(j3) != 0) {
                                ug5Var.E.setValue(Boolean.valueOf(f3 > 0.0f));
                                ug5Var.F.setValue(Boolean.valueOf(f3 < 0.0f));
                            }
                            int i4 = (int) j3;
                            int i5 = -i4;
                            lg5 lg5VarH = ((lg5) ug5Var.m.getValue()).h(i5);
                            if (lg5VarH == null || (lg5Var = ug5Var.b) == null) {
                                lg5Var2 = lg5VarH;
                            } else {
                                lg5 lg5VarH2 = lg5Var.h(i5);
                                if (lg5VarH2 != null) {
                                    ug5Var.b = lg5VarH2;
                                    lg5Var2 = lg5VarH;
                                }
                            }
                            if (lg5Var2 != null) {
                                ug5Var.h(lg5Var2, ug5Var.a, true);
                                ug5Var.A.setValue(mm7Var);
                            } else {
                                ng5 ng5Var = ug5Var.d;
                                ug5 ug5Var2 = (ug5) ng5Var.W;
                                fi5 fi5Var = (fi5) ng5Var.Y;
                                fi5Var.k(fi5Var.i() + (ug5Var2.o() != 0 ? i4 / ug5Var2.o() : 0.0f));
                                u64 u64Var = (u64) ug5Var.x.getValue();
                                if (u64Var != null) {
                                    u64Var.k();
                                }
                            }
                            if (r0 != false) {
                                ValueOf = Long.valueOf(j3);
                            }
                            fFloatValue = ValueOf.floatValue();
                        }
                        return Float.valueOf(fFloatValue);
                    default:
                        u84 u84Var = (u84) obj;
                        dw6 dw6VarD = x4a.d();
                        z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
                        dw6 dw6VarE = x4a.e(dw6VarD);
                        try {
                            u84Var.a(ug5Var.e);
                            return mm7Var;
                        } finally {
                            x4a.g(dw6VarD, dw6VarE, z83VarE);
                        }
                }
            }
        });
        final int i3 = 1;
        this.l = true;
        this.m = new ji5(wg5.b, lo8.Z);
        this.n = wg5.a;
        this.p = new nx4();
        this.q = new gi5(-1);
        this.r = new gi5(i);
        z09 z09Var = z09.b0;
        a5a.f(new nq0(this, 5), z09Var);
        this.s = a5a.f(new nq0(this, 6), z09Var);
        w84 w84Var = new w84(new z83(this) { // from class: pg5
            public final /* synthetic */ ug5 V;

            {
                this.V = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v7 */
            /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Float] */
            /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Number] */
            /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.Long] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // defpackage.z83
            public final Object n(Object obj) {
                lg5 lg5Var;
                int i4 = i3;
                mm7 mm7Var = mm7.a;
                lg5 lg5Var2 = null;
                ug5 ug5Var = this.V;
                switch (i4) {
                    case 0:
                        ?? ValueOf = (Float) obj;
                        float fFloatValue = ValueOf.floatValue();
                        long jC = l89.c(ug5Var);
                        float f2 = ug5Var.i + fFloatValue;
                        long j = ln4.j(f2);
                        ug5Var.i = f2 - j;
                        if (Math.abs(fFloatValue) >= 1.0E-4f) {
                            long j2 = jC + j;
                            long jD = xu9.d(j2, ug5Var.h, ug5Var.g);
                            ?? r0 = j2 != jD;
                            long j3 = jD - jC;
                            float f3 = j3;
                            ug5Var.j = f3;
                            if (Math.abs(j3) != 0) {
                                ug5Var.E.setValue(Boolean.valueOf(f3 > 0.0f));
                                ug5Var.F.setValue(Boolean.valueOf(f3 < 0.0f));
                            }
                            int i5 = (int) j3;
                            int i6 = -i5;
                            lg5 lg5VarH = ((lg5) ug5Var.m.getValue()).h(i6);
                            if (lg5VarH == null || (lg5Var = ug5Var.b) == null) {
                                lg5Var2 = lg5VarH;
                            } else {
                                lg5 lg5VarH2 = lg5Var.h(i6);
                                if (lg5VarH2 != null) {
                                    ug5Var.b = lg5VarH2;
                                    lg5Var2 = lg5VarH;
                                }
                            }
                            if (lg5Var2 != null) {
                                ug5Var.h(lg5Var2, ug5Var.a, true);
                                ug5Var.A.setValue(mm7Var);
                            } else {
                                ng5 ng5Var = ug5Var.d;
                                ug5 ug5Var2 = (ug5) ng5Var.W;
                                fi5 fi5Var = (fi5) ng5Var.Y;
                                fi5Var.k(fi5Var.i() + (ug5Var2.o() != 0 ? i5 / ug5Var2.o() : 0.0f));
                                u64 u64Var = (u64) ug5Var.x.getValue();
                                if (u64Var != null) {
                                    u64Var.k();
                                }
                            }
                            if (r0 != false) {
                                ValueOf = Long.valueOf(j3);
                            }
                            fFloatValue = ValueOf.floatValue();
                        }
                        return Float.valueOf(fFloatValue);
                    default:
                        u84 u84Var = (u84) obj;
                        dw6 dw6VarD = x4a.d();
                        z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
                        dw6 dw6VarE = x4a.e(dw6VarD);
                        try {
                            u84Var.a(ug5Var.e);
                            return mm7Var;
                        } finally {
                            x4a.g(dw6VarD, dw6VarE, z83VarE);
                        }
                }
            }
        });
        this.t = w84Var;
        this.u = new cg5(new zm4(this), w84Var, new nq0(this, 7));
        this.v = new d80(1);
        this.w = new yx();
        this.x = a5a.k(null);
        this.y = new t94(this, 2);
        jn1.b(0, 0, 0, 0, 15);
        this.z = new t84();
        this.A = z69.b();
        this.B = z69.b();
        Boolean bool = Boolean.FALSE;
        this.C = a5a.k(bool);
        this.D = a5a.k(bool);
        this.E = a5a.k(bool);
        this.F = a5a.k(bool);
    }

    public static /* synthetic */ Object g(ug5 ug5Var, int i, xy6 xy6Var, sp1 sp1Var, int i2) {
        if ((i2 & 4) != 0) {
            xy6Var = u2a.e(0.0f, 0.0f, null, 7);
        }
        return ug5Var.f(i, xy6Var, sp1Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0074, code lost:
    
        if (r9.d(r7, r8, r0) == r5) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object r(defpackage.ug5 r6, defpackage.vy4 r7, defpackage.n93 r8, defpackage.sp1 r9) {
        /*
            boolean r0 = r9 instanceof defpackage.sg5
            if (r0 == 0) goto L13
            r0 = r9
            sg5 r0 = (defpackage.sg5) r0
            int r1 = r0.c0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c0 = r1
            goto L18
        L13:
            sg5 r0 = new sg5
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.a0
            int r1 = r0.c0
            r2 = 0
            r3 = 2
            r4 = 1
            hr1 r5 = defpackage.hr1.U
            if (r1 == 0) goto L40
            if (r1 == r4) goto L33
            if (r1 != r3) goto L2d
            ug5 r6 = r0.X
            defpackage.fy9.e(r9)
            goto L77
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r6)
            return r2
        L33:
            e67 r6 = r0.Z
            r8 = r6
            n93 r8 = (defpackage.n93) r8
            vy4 r7 = r0.Y
            ug5 r6 = r0.X
            defpackage.fy9.e(r9)
            goto L55
        L40:
            defpackage.fy9.e(r9)
            r0.X = r6
            r0.Y = r7
            r9 = r8
            e67 r9 = (defpackage.e67) r9
            r0.Z = r9
            r0.c0 = r4
            java.lang.Object r9 = r6.i(r0)
            if (r9 != r5) goto L55
            goto L76
        L55:
            ha2 r9 = r6.k
            boolean r9 = r9.b()
            if (r9 != 0) goto L66
            int r9 = r6.k()
            gi5 r1 = r6.r
            r1.i(r9)
        L66:
            ha2 r9 = r6.k
            r0.X = r6
            r0.Y = r2
            r0.Z = r2
            r0.c0 = r3
            java.lang.Object r7 = r9.d(r7, r8, r0)
            if (r7 != r5) goto L77
        L76:
            return r5
        L77:
            r7 = -1
            gi5 r6 = r6.q
            r6.i(r7)
            mm7 r6 = defpackage.mm7.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ug5.r(ug5, vy4, n93, sp1):java.lang.Object");
    }

    public static Object s(ug5 ug5Var, int i, sp1 sp1Var) {
        ug5Var.getClass();
        Object objD = ug5Var.d(vy4.U, new tg5(ug5Var, i, null, 0), sp1Var);
        return objD == hr1.U ? objD : mm7.a;
    }

    @Override // defpackage.lf6
    public final boolean a() {
        return ((Boolean) this.D.getValue()).booleanValue();
    }

    @Override // defpackage.lf6
    public final boolean b() {
        return this.k.b();
    }

    @Override // defpackage.lf6
    public final boolean c() {
        return ((Boolean) this.C.getValue()).booleanValue();
    }

    @Override // defpackage.lf6
    public final Object d(vy4 vy4Var, n93 n93Var, sp1 sp1Var) {
        return r(this, vy4Var, n93Var, sp1Var);
    }

    @Override // defpackage.lf6
    public final float e(float f) {
        return this.k.e(f);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object f(int i, yl ylVar, sp1 sp1Var) {
        qg5 qg5Var;
        int i2;
        yl ylVar2;
        if (sp1Var instanceof qg5) {
            qg5Var = (qg5) sp1Var;
            int i3 = qg5Var.b0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                qg5Var.b0 = i3 - Integer.MIN_VALUE;
            } else {
                qg5Var = new qg5(this, sp1Var);
            }
        } else {
            qg5Var = new qg5(this, sp1Var);
        }
        qg5 qg5Var2 = qg5Var;
        Object obj = qg5Var2.Z;
        int i4 = qg5Var2.b0;
        mm7 mm7Var = mm7.a;
        Object obj2 = hr1.U;
        if (i4 == 0) {
            fy9.e(obj);
            if ((i != k() || ((fi5) this.d.Y).i() != 0.0f) && m() != 0) {
                qg5Var2.Y = ylVar;
                qg5Var2.X = i;
                qg5Var2.b0 = 1;
                if (i(qg5Var2) != obj2) {
                    i2 = i;
                    ylVar2 = ylVar;
                }
            }
        }
        if (i4 != 1) {
            if (i4 == 2) {
                fy9.e(obj);
                return mm7Var;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i2 = qg5Var2.X;
        yl ylVar3 = qg5Var2.Y;
        fy9.e(obj);
        ylVar2 = ylVar3;
        n93 rg5Var = new rg5(this, j(i2), o() * 0.0f, ylVar2, null);
        qg5Var2.Y = null;
        qg5Var2.b0 = 2;
        return d(vy4.U, rg5Var, qg5Var2) == obj2 ? obj2 : mm7Var;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:122:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:127:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:130:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:133:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:145:0x0304 A[Catch: all -> 0x0340, TryCatch #0 {all -> 0x0340, blocks: (B:137:0x02e2, B:140:0x02eb, B:143:0x02f8, B:145:0x0304, B:153:0x033a, B:151:0x0334, B:148:0x031c), top: B:169:0x02e2 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x031b  */
    /* JADX WARN: Code duplicated, block: B:148:0x031c A[Catch: all -> 0x0340, TryCatch #0 {all -> 0x0340, blocks: (B:137:0x02e2, B:140:0x02eb, B:143:0x02f8, B:145:0x0304, B:153:0x033a, B:151:0x0334, B:148:0x031c), top: B:169:0x02e2 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0333  */
    /* JADX WARN: Code duplicated, block: B:151:0x0334 A[Catch: all -> 0x0340, TryCatch #0 {all -> 0x0340, blocks: (B:137:0x02e2, B:140:0x02eb, B:143:0x02f8, B:145:0x0304, B:153:0x033a, B:151:0x0334, B:148:0x031c), top: B:169:0x02e2 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x0355  */
    /* JADX WARN: Code duplicated, block: B:161:0x035c  */
    /* JADX WARN: Code duplicated, block: B:164:0x0372  */
    /* JADX WARN: Code duplicated, block: B:169:0x02e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x01df  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r2v14, types: [int] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void h(lg5 lg5Var, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        float f;
        int i;
        Object obj;
        boolean z7;
        ?? r2;
        ?? r10;
        ?? r7;
        float f2;
        long jI;
        long jC;
        long j;
        List list = lg5Var.a;
        int i2 = lg5Var.l;
        wn4 wn4Var = lg5Var.i;
        wn4 wn4Var2 = lg5Var.j;
        float f3 = lg5Var.k;
        this.t.e = list.size();
        this.o = lg5Var.b + lg5Var.c;
        if (!z && this.a) {
            this.b = lg5Var;
            return;
        }
        boolean z8 = true;
        if (z) {
            this.a = true;
        }
        cg5 cg5Var = this.u;
        boolean z9 = this.l;
        ng5 ng5Var = this.d;
        if (!z2) {
            ng5Var.getClass();
            ng5Var.Z = wn4Var2 != null ? wn4Var2.d : null;
            if (ng5Var.V || !list.isEmpty()) {
                ng5Var.V = true;
                int i3 = wn4Var2 != null ? wn4Var2.a : 0;
                ((gi5) ng5Var.X).i(i3);
                ((p84) ng5Var.a0).b(i3);
                ((fi5) ng5Var.Y).k(f3);
            }
            if (z9) {
                z3 = z9;
                uu4 uu4Var = cg5Var.o;
                lx4 lx4Var = cg5Var.e;
                uu4Var.W = lg5Var;
                uu4Var.X = cg5Var.n;
                zm4 zm4Var = cg5Var.a;
                int i4 = cg5Var.g;
                float f4 = 0.0f;
                int i5 = -1;
                if (i4 != -1 && i4 != uu4Var.O()) {
                    cg5Var.l = true;
                    if (uu4Var.G()) {
                        int i6 = cg5Var.h;
                        if (i6 < 0) {
                            i6 = 0;
                        }
                        cg5Var.h = i6;
                        int iO = uu4Var.I().a.isEmpty() ? -1 : uu4Var.O() - 1;
                        if (iO != -1) {
                            int i7 = cg5Var.i;
                            if (i7 <= iO) {
                                iO = i7;
                            }
                            cg5Var.i = iO;
                        }
                        if (cg5Var.f <= 0.0f) {
                            cg5Var.e(uu4Var.H(), cg5Var.m - 1);
                        } else {
                            cg5Var.e(0, uu4Var.E());
                        }
                    }
                }
                cg5Var.m = uu4Var.O();
                if (uu4Var.G()) {
                    int size = uu4Var.I().r.size() + uu4Var.I().a.size() + uu4Var.I().q.size();
                    int i8 = 0;
                    while (i8 < size) {
                        int size2 = uu4Var.I().q.size();
                        int size3 = uu4Var.I().a.size();
                        if (i8 < size2) {
                            i = ((wn4) uu4Var.I().q.get(i8)).a;
                            f = f4;
                        } else {
                            f = f4;
                            i = (i8 < size2 || i8 >= size2 + size3) ? i8 >= size2 + size3 ? ((wn4) uu4Var.I().r.get((i8 - size2) - size3)).a : i5 : ((wn4) uu4Var.I().a.get(i8 - size2)).a;
                        }
                        int size4 = uu4Var.I().q.size();
                        int size5 = uu4Var.I().a.size();
                        if (i8 < size4) {
                            obj = ((wn4) uu4Var.I().q.get(i8)).d;
                        } else if (i8 < size4 || i8 >= size4 + size5) {
                            obj = i8 >= size4 + size5 ? ((wn4) uu4Var.I().r.get((i8 - size4) - size5)).d : wc0.c;
                        } else {
                            obj = ((wn4) uu4Var.I().a.get(i8 - size4)).d;
                        }
                        int i9 = uu4Var.I().b;
                        if (i != i5) {
                            if (lx4Var.a(i)) {
                                Object objB = lx4Var.b(i);
                                objB.getClass();
                                int i10 = ((wc0) objB).b;
                                Object objB2 = lx4Var.b(i);
                                objB2.getClass();
                                Object obj2 = ((wc0) objB2).a;
                                if (i10 == i9 && oz3.d(obj2, obj)) {
                                    z7 = true;
                                } else {
                                    z7 = true;
                                    cg5Var.l = true;
                                }
                            } else {
                                z7 = true;
                            }
                            wc0 wc0Var = (wc0) lx4Var.b(i);
                            if (wc0Var != null) {
                                wc0Var.b = i9;
                                wc0Var.a = obj;
                            } else {
                                wc0Var = new wc0();
                                wc0Var.a = obj;
                                wc0Var.b = i9;
                            }
                            lx4Var.i(i, wc0Var);
                            cg5Var.h = Math.min(cg5Var.h, i);
                            cg5Var.i = Math.max(cg5Var.i, i);
                            List list2 = (List) cg5Var.b.g(i);
                            if (list2 != null) {
                                int size6 = list2.size();
                                for (int i11 = 0; i11 < size6; i11++) {
                                    ((v84) list2.get(i11)).cancel();
                                }
                            }
                        } else {
                            z7 = true;
                        }
                        i8++;
                        f4 = f;
                        z8 = z7;
                        i5 = -1;
                    }
                    z4 = z8;
                    float f5 = f4;
                    if (cg5Var.l) {
                        boolean z10 = cg5Var.f <= f5 ? z4 : false;
                        if (uu4Var.G()) {
                            i89.b(uu4Var.I());
                            z6 = false;
                            cg5Var.c(uu4Var, uu4Var.E(), uu4Var.H(), uu4Var.I().t != null ? ((ug5) zm4Var.U).o : 0, uu4Var.J(), uu4Var.K(), 0.0f, z10);
                        } else {
                            z6 = false;
                        }
                        cg5Var.l = z6;
                        z5 = z6;
                    } else {
                        z3 = z3;
                        z4 = z4;
                        z5 = false;
                    }
                } else {
                    z3 = z3;
                    z4 = true;
                    z5 = false;
                    cg5Var.f();
                }
                cg5Var.g = uu4Var.O();
                r2 = z5;
            }
            this.m.setValue(lg5Var);
            this.C.setValue(Boolean.valueOf(lg5Var.m));
            if (wn4Var != null) {
                r10 = wn4Var.a;
            } else {
                r10 = r2;
            }
            if (r10 == 0 || i2 != 0) {
                r7 = z4;
            } else {
                r7 = r2;
            }
            this.D.setValue(Boolean.valueOf((boolean) r7));
            if (wn4Var != null) {
                this.e = wn4Var.a;
            }
            this.f = i2;
            dw6 dw6VarD = x4a.d();
            z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
            dw6 dw6VarE = x4a.e(dw6VarD);
            if (z3) {
                try {
                    if (lg5Var.h < m() && Math.abs(this.j) > 0.5f) {
                        f2 = this.j;
                        if (l().e == vd5.U) {
                            if (Math.signum(f2) == Math.signum(-Float.intBitsToFloat((int) (p() & 4294967295L)))) {
                                if (q()) {
                                }
                            }
                        } else if (Math.signum(f2) == Math.signum(-Float.intBitsToFloat((int) (p() >> 32)))) {
                            if (q()) {
                            }
                        }
                        cg5Var.d(this.j, lg5Var);
                    }
                } catch (Throwable th) {
                    x4a.g(dw6VarD, dw6VarE, z83VarE);
                    throw th;
                }
            }
            x4a.g(dw6VarD, dw6VarE, z83VarE);
            this.g = wg5.a(lg5Var, m());
            m();
            if (lg5Var.e == vd5.V) {
                jI = lg5Var.i() >> 32;
            } else {
                jI = lg5Var.i() & 4294967295L;
            }
            int i12 = (int) jI;
            lg5Var.n.getClass();
            jC = xu9.c(r2, r2, i12);
            j = this.g;
            if (jC > j) {
                jC = j;
            }
            this.h = jC;
        }
        ((fi5) ng5Var.Y).k(f3);
        z4 = true;
        z3 = z9;
        r2 = 0;
        this.m.setValue(lg5Var);
        this.C.setValue(Boolean.valueOf(lg5Var.m));
        if (wn4Var != null) {
            r10 = wn4Var.a;
        } else {
            r10 = r2;
        }
        if (r10 == 0) {
            r7 = z4;
        } else {
            r7 = z4;
        }
        this.D.setValue(Boolean.valueOf((boolean) r7));
        if (wn4Var != null) {
            this.e = wn4Var.a;
        }
        this.f = i2;
        dw6 dw6VarD2 = x4a.d();
        z83 z83VarE2 = dw6VarD2 != null ? dw6VarD2.e() : null;
        dw6 dw6VarE2 = x4a.e(dw6VarD2);
        if (z3) {
            if (lg5Var.h < m()) {
                f2 = this.j;
                if (l().e == vd5.U) {
                    if (Math.signum(f2) == Math.signum(-Float.intBitsToFloat((int) (p() & 4294967295L)))) {
                        if (q()) {
                        }
                    }
                } else if (Math.signum(f2) == Math.signum(-Float.intBitsToFloat((int) (p() >> 32)))) {
                    if (q()) {
                    }
                }
                cg5Var.d(this.j, lg5Var);
            }
        }
        x4a.g(dw6VarD2, dw6VarE2, z83VarE2);
        this.g = wg5.a(lg5Var, m());
        m();
        if (lg5Var.e == vd5.V) {
            jI = lg5Var.i() >> 32;
        } else {
            jI = lg5Var.i() & 4294967295L;
        }
        int i13 = (int) jI;
        lg5Var.n.getClass();
        jC = xu9.c(r2, r2, i13);
        j = this.g;
        if (jC > j) {
            jC = j;
        }
        this.h = jC;
    }

    public final Object i(sp1 sp1Var) {
        Object objH;
        return (this.m.getValue() == wg5.b && (objH = this.w.h(sp1Var)) == hr1.U) ? objH : mm7.a;
    }

    public final int j(int i) {
        if (m() > 0) {
            return xu9.c(i, 0, m() - 1);
        }
        return 0;
    }

    public final int k() {
        return ((gi5) this.d.X).a();
    }

    public final lg5 l() {
        return (lg5) this.m.getValue();
    }

    public abstract int m();

    public final int n() {
        return ((lg5) this.m.getValue()).b;
    }

    public final int o() {
        return ((lg5) this.m.getValue()).c + n();
    }

    public final long p() {
        return ((p95) this.c.getValue()).a;
    }

    public final boolean q() {
        return ((int) Float.intBitsToFloat((int) (p() >> 32))) == 0 && ((int) Float.intBitsToFloat((int) (p() & 4294967295L))) == 0;
    }

    public final void t(int i, float f, boolean z) {
        ng5 ng5Var = this.d;
        gi5 gi5Var = (gi5) ng5Var.X;
        fi5 fi5Var = (fi5) ng5Var.Y;
        if (gi5Var.a() != i || fi5Var.i() != f) {
            this.u.f();
        }
        ((gi5) ng5Var.X).i(i);
        ((p84) ng5Var.a0).b(i);
        fi5Var.k(f);
        ng5Var.Z = null;
        if (!z) {
            this.B.setValue(mm7.a);
            return;
        }
        u64 u64Var = (u64) this.x.getValue();
        if (u64Var != null) {
            u64Var.k();
        }
    }
}

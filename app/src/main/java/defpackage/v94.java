package defpackage;

import android.os.Trace;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v94 implements lf6 {
    public static final e26 y = taa.j(new xj1(24, (byte) 0), new an3(25));
    public final q92 a;
    public boolean b;
    public o94 c;
    public boolean d;
    public final jh e;
    public final ji5 f;
    public final nx4 g;
    public float h;
    public boolean i;
    public final ha2 j;
    public final boolean k;
    public u64 l;
    public final t94 m;
    public final yx n;
    public final g84 o;
    public final d80 p;
    public final w84 q;
    public final s94 r;
    public final t84 s;
    public final oy4 t;
    public final ji5 u;
    public final ji5 v;
    public final oy4 w;
    public final ds1 x;

    public v94(int i, int i2) {
        q92 q92Var = new q92();
        q92Var.a = -1;
        q92Var.d = -1;
        this.a = q92Var;
        jh jhVar = new jh();
        jhVar.b = new gi5(i);
        jhVar.c = new gi5(i2);
        jhVar.e = new p84(i, 30, 100);
        this.e = jhVar;
        this.f = new ji5(y94.a, lo8.Z);
        this.g = new nx4();
        this.j = new ha2(new h84(3, this));
        this.k = true;
        this.m = new t94(this, 0);
        this.n = new yx();
        this.o = new g84();
        this.p = new d80(1);
        this.q = new w84(new kc(this, i));
        this.r = new s94(this);
        this.s = new t84();
        this.t = z69.b();
        Boolean bool = Boolean.FALSE;
        this.u = a5a.k(bool);
        this.v = a5a.k(bool);
        this.w = z69.b();
        this.x = new ds1(17);
    }

    @Override // defpackage.lf6
    public final boolean a() {
        return ((Boolean) this.v.getValue()).booleanValue();
    }

    @Override // defpackage.lf6
    public final boolean b() {
        return this.j.b();
    }

    @Override // defpackage.lf6
    public final boolean c() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
    
        if (r6.j.d(r7, r8, r0) == r5) goto L23;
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
    @Override // defpackage.lf6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.vy4 r7, defpackage.n93 r8, defpackage.sp1 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.u94
            if (r0 == 0) goto L13
            r0 = r9
            u94 r0 = (defpackage.u94) r0
            int r1 = r0.b0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.b0 = r1
            goto L18
        L13:
            u94 r0 = new u94
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.Z
            int r1 = r0.b0
            r2 = 0
            r3 = 2
            r4 = 1
            hr1 r5 = defpackage.hr1.U
            if (r1 == 0) goto L3c
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.fy9.e(r9)
            goto L6a
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r6)
            return r2
        L31:
            e67 r7 = r0.Y
            r8 = r7
            n93 r8 = (defpackage.n93) r8
            vy4 r7 = r0.X
            defpackage.fy9.e(r9)
            goto L5b
        L3c:
            defpackage.fy9.e(r9)
            ji5 r9 = r6.f
            java.lang.Object r9 = r9.getValue()
            o94 r1 = defpackage.y94.a
            if (r9 != r1) goto L5b
            r0.X = r7
            r9 = r8
            e67 r9 = (defpackage.e67) r9
            r0.Y = r9
            r0.b0 = r4
            yx r9 = r6.n
            java.lang.Object r9 = r9.h(r0)
            if (r9 != r5) goto L5b
            goto L69
        L5b:
            r0.X = r2
            r0.Y = r2
            r0.b0 = r3
            ha2 r6 = r6.j
            java.lang.Object r6 = r6.d(r7, r8, r0)
            if (r6 != r5) goto L6a
        L69:
            return r5
        L6a:
            mm7 r6 = defpackage.mm7.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v94.d(vy4, n93, sp1):java.lang.Object");
    }

    @Override // defpackage.lf6
    public final float e(float f) {
        return this.j.e(f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, mm7] */
    public final Object f(int i, int i2, rp1 rp1Var) {
        r94 r94Var;
        if (rp1Var instanceof r94) {
            r94Var = (r94) rp1Var;
            int i3 = r94Var.Z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r94Var.Z = i3 - Integer.MIN_VALUE;
            } else {
                r94Var = new r94(this, rp1Var);
            }
        } else {
            r94Var = new r94(this, rp1Var);
        }
        Object obj = r94Var.X;
        int i4 = r94Var.Z;
        try {
            if (i4 == 0) {
                fy9.e(obj);
                this.i = true;
                go0 go0Var = new go0(this, i, i2, null);
                r94Var.Z = 1;
                Object objD = d(vy4.U, go0Var, r94Var);
                hr1 hr1Var = hr1.U;
                if (objD == hr1Var) {
                    return hr1Var;
                }
            } else {
                if (i4 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
            }
            this.i = false;
            this = mm7.a;
            return this;
        } catch (Throwable th) {
            this.i = false;
            throw th;
        }
    }

    public final void g(o94 o94Var, boolean z, boolean z2) {
        List list = o94Var.l;
        int i = o94Var.o;
        int i2 = o94Var.b;
        p94 p94Var = o94Var.a;
        this.q.e = list.size();
        ds1 ds1Var = this.x;
        jh jhVar = this.e;
        if (!z && this.b) {
            this.c = o94Var;
            dw6 dw6VarD = x4a.d();
            z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
            dw6 dw6VarE = x4a.e(dw6VarD);
            try {
                if (!(((Number) ((bm) ds1Var.W).V.getValue()).floatValue() == 0.0f) && p94Var != null && p94Var.a == ((gi5) jhVar.b).a() && i2 == ((gi5) jhVar.c).a()) {
                    ds1Var.S();
                }
                return;
            } finally {
                x4a.g(dw6VarD, dw6VarE, z83VarE);
            }
        }
        if (z) {
            this.b = true;
        }
        this.v.setValue(Boolean.valueOf(((p94Var != null ? p94Var.a : 0) == 0 && i2 == 0) ? false : true));
        this.u.setValue(Boolean.valueOf(o94Var.c));
        this.h -= o94Var.d;
        this.f.setValue(o94Var);
        if (z2) {
            jhVar.getClass();
            if (i2 < 0.0f) {
                yv3.c("scrollOffset should be non-negative");
            }
            ((gi5) jhVar.c).i(i2);
        } else {
            p94 p94Var2 = (p94) df1.H(list);
            p94 p94Var3 = (p94) df1.Q(list);
            Trace.setCounter("firstVisibleItem:index", p94Var2 != null ? p94Var2.a : -1L);
            Trace.setCounter("lastVisibleItem:index", p94Var3 != null ? p94Var3.a : -1L);
            jhVar.getClass();
            jhVar.d = p94Var != null ? p94Var.k : null;
            if (jhVar.a || i > 0) {
                jhVar.a = true;
                if (i2 < r6) {
                    yv3.c("scrollOffset should be non-negative");
                }
                jhVar.g(p94Var != null ? p94Var.a : 0, i2);
            }
            if (this.k) {
                q92 q92Var = this.a;
                int i3 = q92Var.a;
                boolean z3 = q92Var.c;
                if (i3 != -1 && !list.isEmpty() && i3 != q92.a(o94Var, z3)) {
                    q92Var.a = -1;
                    v84 v84Var = q92Var.b;
                    if (v84Var != null) {
                        v84Var.cancel();
                    }
                    q92Var.b = null;
                }
                int i4 = q92Var.d;
                if (i4 != -1 && q92Var.e != r6 && i4 != i && !list.isEmpty()) {
                    int iA = q92.a(o94Var, q92Var.e < 0);
                    if (iA >= 0 && iA < i) {
                        q92Var.a = iA;
                        q92Var.b = s94.b(this.r, iA);
                    }
                }
                q92Var.d = i;
            }
        }
        if (z) {
            ds1Var.T(o94Var.f, o94Var.i, o94Var.h);
        }
    }

    public final int h() {
        return ((gi5) this.e.b).a();
    }

    public final int i() {
        return ((gi5) this.e.c).a();
    }

    public final o94 j() {
        return (o94) this.f.getValue();
    }

    public final void k(float f, o94 o94Var) {
        v84 v84Var;
        v84 v84Var2;
        if (this.k) {
            boolean zIsEmpty = o94Var.l.isEmpty();
            q92 q92Var = this.a;
            if (!zIsEmpty) {
                boolean z = f < 0.0f;
                int iA = q92.a(o94Var, z);
                if (iA >= 0 && iA < o94Var.o) {
                    if (iA != q92Var.a) {
                        if (q92Var.c != z) {
                            q92Var.a = -1;
                            v84 v84Var3 = q92Var.b;
                            if (v84Var3 != null) {
                                v84Var3.cancel();
                            }
                            q92Var.b = null;
                        }
                        q92Var.c = z;
                        q92Var.a = iA;
                        q92Var.b = s94.b(this.r, iA);
                    }
                    List list = o94Var.l;
                    if (z) {
                        p94 p94Var = (p94) df1.P(list);
                        if (((p94Var.o + p94Var.p) + o94Var.r) - o94Var.n < (-f) && (v84Var2 = q92Var.b) != null) {
                            v84Var2.a();
                        }
                    } else if (o94Var.m - ((p94) df1.F(list)).o < f && (v84Var = q92Var.b) != null) {
                        v84Var.a();
                    }
                }
            }
            q92Var.e = f;
        }
    }

    public final Object l(int i, int i2, rp1 rp1Var) {
        Object objD = d(vy4.U, new e10(this, i, i2, (rp1) null), (sp1) rp1Var);
        return objD == hr1.U ? objD : mm7.a;
    }

    public final void m(int i, int i2, boolean z) {
        jh jhVar = this.e;
        if (((gi5) jhVar.b).a() != i || ((gi5) jhVar.c).a() != i2) {
            g84 g84Var = this.o;
            g84Var.e();
            g84Var.d = null;
            g84Var.b = -1;
        }
        jhVar.g(i, i2);
        jhVar.d = null;
        if (!z) {
            this.t.setValue(mm7.a);
            return;
        }
        u64 u64Var = this.l;
        if (u64Var != null) {
            u64Var.k();
        }
    }
}

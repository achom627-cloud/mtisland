package defpackage;

import android.content.Context;
import android.widget.Toast;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xq0 implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    public xq0(j26 j26Var, gr1 gr1Var, z81 z81Var, u13 u13Var) {
        this.U = 1;
        this.W = j26Var;
        this.X = gr1Var;
        this.Y = z81Var;
        this.V = u13Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
    
        if (r1.b(r13, r3) == r4) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0095, code lost:
    
        if (r1.b(r13, r3) == r4) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0097, code lost:
    
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(int[] r14, defpackage.rp1 r15) {
        /*
            r13 = this;
            java.lang.Object r0 = r13.X
            java.lang.String[] r0 = (java.lang.String[]) r0
            java.lang.Object r1 = r13.V
            u13 r1 = (defpackage.u13) r1
            java.lang.Object r2 = r13.W
            j26 r2 = (defpackage.j26) r2
            boolean r3 = r15 instanceof defpackage.zi7
            if (r3 == 0) goto L1f
            r3 = r15
            zi7 r3 = (defpackage.zi7) r3
            int r4 = r3.a0
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L1f
            int r4 = r4 - r5
            r3.a0 = r4
            goto L24
        L1f:
            zi7 r3 = new zi7
            r3.<init>(r13, r15)
        L24:
            java.lang.Object r15 = r3.Y
            int r4 = r3.a0
            r5 = 0
            r6 = 2
            r7 = 1
            if (r4 == 0) goto L3e
            if (r4 == r7) goto L38
            if (r4 != r6) goto L32
            goto L38
        L32:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r13)
            return r5
        L38:
            int[] r14 = r3.X
            defpackage.fy9.e(r15)
            goto L98
        L3e:
            defpackage.fy9.e(r15)
            java.lang.Object r15 = r2.U
            hr1 r4 = defpackage.hr1.U
            if (r15 != 0) goto L56
            java.util.Set r13 = defpackage.bt.K(r0)
            r3.X = r14
            r3.a0 = r7
            java.lang.Object r13 = r1.b(r13, r3)
            if (r13 != r4) goto L98
            goto L97
        L56:
            java.lang.Object r13 = r13.Y
            int[] r13 = (int[]) r13
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            int r7 = r0.length
            r8 = 0
            r9 = r8
        L62:
            if (r8 >= r7) goto L83
            r10 = r0[r8]
            int r11 = r9 + 1
            java.lang.Object r12 = r2.U
            if (r12 == 0) goto L7d
            int[] r12 = (int[]) r12
            r9 = r13[r9]
            r12 = r12[r9]
            r9 = r14[r9]
            if (r12 == r9) goto L79
            r15.add(r10)
        L79:
            int r8 = r8 + 1
            r9 = r11
            goto L62
        L7d:
            java.lang.String r13 = "Required value was null."
            defpackage.ev2.r(r13)
            return r5
        L83:
            boolean r13 = r15.isEmpty()
            if (r13 != 0) goto L98
            java.util.Set r13 = defpackage.df1.r0(r15)
            r3.X = r14
            r3.a0 = r6
            java.lang.Object r13 = r1.b(r13, r3)
            if (r13 != r4) goto L98
        L97:
            return r4
        L98:
            r2.U = r14
            mm7 r13 = defpackage.mm7.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xq0.a(int[], rp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:127:0x0230  */
    /* JADX WARN: Code duplicated, block: B:87:0x016f  */
    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        wq0 wq0Var;
        y81 y81Var;
        co1 co1Var;
        u13 u13Var;
        Object obj2 = obj;
        int i = this.U;
        hr1 hr1Var = hr1.U;
        int i2 = 1;
        int i3 = 0;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.Y;
        Object obj4 = this.X;
        Object obj5 = this.V;
        Object obj6 = this.W;
        switch (i) {
            case 0:
                oy4 oy4Var = (oy4) obj4;
                if (rp1Var instanceof wq0) {
                    wq0Var = (wq0) rp1Var;
                    int i4 = wq0Var.Y;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        wq0Var.Y = i4 - Integer.MIN_VALUE;
                    } else {
                        wq0Var = new wq0(this, rp1Var);
                    }
                } else {
                    wq0Var = new wq0(this, rp1Var);
                }
                Object obj7 = wq0Var.X;
                int i5 = wq0Var.Y;
                if (i5 == 0) {
                    fy9.e(obj7);
                    u13 u13Var2 = (u13) obj5;
                    er0 er0Var = (er0) obj2;
                    wr0 wr0VarA = er0Var != null ? wr0.a(er0Var.a((Context) obj6, ((Boolean) oy4Var.getValue()).booleanValue(), (pg1) ((oy4) obj3).getValue()), ((Boolean) oy4Var.getValue()).booleanValue()) : null;
                    wq0Var.Y = 1;
                    if (u13Var2.b(wr0VarA, wq0Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i5 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj7);
                }
                return mm7Var;
            case 1:
                j26 j26Var = (j26) obj6;
                if (rp1Var instanceof y81) {
                    y81Var = (y81) rp1Var;
                    int i6 = y81Var.a0;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        y81Var.a0 = i6 - Integer.MIN_VALUE;
                    } else {
                        y81Var = new y81(this, rp1Var);
                    }
                } else {
                    y81Var = new y81(this, rp1Var);
                }
                Object obj8 = y81Var.Y;
                int i7 = y81Var.a0;
                if (i7 == 0) {
                    fy9.e(obj8);
                    t04 t04Var = (t04) j26Var.U;
                    if (t04Var != null) {
                        t04Var.m(new oa1("Child of the scoped flow was cancelled"));
                        y81Var.X = obj2;
                        y81Var.a0 = 1;
                        if (t04Var.s0(y81Var) == hr1Var) {
                            return hr1Var;
                        }
                    }
                } else {
                    if (i7 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = y81Var.X;
                    fy9.e(obj8);
                }
                j26Var.U = t7a.e((gr1) obj4, null, jr1.X, new x81((z81) obj3, (u13) obj5, obj2, null), 1);
                return mm7Var;
            case 2:
                if (rp1Var instanceof co1) {
                    co1Var = (co1) rp1Var;
                    int i8 = co1Var.Y;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        co1Var.Y = i8 - Integer.MIN_VALUE;
                    } else {
                        co1Var = new co1(this, rp1Var);
                    }
                } else {
                    co1Var = new co1(this, rp1Var);
                }
                Object obj9 = co1Var.X;
                int i9 = co1Var.Y;
                if (i9 != 0) {
                    if (i9 == 1) {
                        i3 = co1Var.a0;
                        u13Var = co1Var.Z;
                        fy9.e(obj9);
                    } else {
                        if (i9 != 2) {
                            ev2.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        fy9.e(obj9);
                    }
                    return mm7Var;
                }
                fy9.e(obj9);
                u13 u13Var3 = (u13) obj5;
                co1Var.Z = u13Var3;
                co1Var.a0 = 0;
                co1Var.Y = 1;
                Object objA = ((b54) obj2).a((Charset) obj6, (pj7) obj4, (ob0) obj3, co1Var);
                if (objA == hr1Var) {
                    return hr1Var;
                }
                u13Var = u13Var3;
                obj9 = objA;
                co1Var.Z = null;
                co1Var.a0 = i3;
                co1Var.Y = 2;
                if (u13Var.b(obj9, co1Var) == hr1Var) {
                    return hr1Var;
                }
                return mm7Var;
            case 3:
                rb7 rb7Var = (rb7) obj4;
                hb4 hb4Var = (hb4) obj5;
                if (((Boolean) obj2).booleanValue() && hb4Var.b()) {
                    u59.o((fc7) obj6, hb4Var, rb7Var.n(), (qt3) obj3, rb7Var.b);
                } else {
                    u59.f(hb4Var);
                }
                return mm7Var;
            case 4:
                qy3 qy3Var = (qy3) obj2;
                h26 h26Var = (h26) obj4;
                h26 h26Var2 = (h26) obj6;
                h26 h26Var3 = (h26) obj5;
                if (qy3Var instanceof us5) {
                    h26Var3.U++;
                } else if ((qy3Var instanceof vs5) || (qy3Var instanceof ts5)) {
                    h26Var3.U--;
                } else if (qy3Var instanceof ol3) {
                    h26Var2.U++;
                } else if (qy3Var instanceof pl3) {
                    h26Var2.U--;
                } else if (qy3Var instanceof c43) {
                    h26Var.U++;
                } else if (qy3Var instanceof d43) {
                    h26Var.U--;
                }
                boolean z = h26Var3.U > 0;
                boolean z2 = h26Var2.U > 0;
                boolean z3 = h26Var.U > 0;
                a92 a92Var = (a92) obj3;
                if (a92Var.j0 != z) {
                    a92Var.j0 = z;
                    i3 = 1;
                }
                if (a92Var.k0 != z2) {
                    a92Var.k0 = z2;
                    i3 = 1;
                }
                if (a92Var.l0 != z3) {
                    a92Var.l0 = z3;
                } else {
                    i2 = i3;
                }
                if (i2 != 0) {
                    df9.h(a92Var);
                }
                return mm7Var;
            case 5:
                int iIntValue = ((Number) obj2).intValue();
                if (!((boolean[]) obj5)[0]) {
                    ((dt7) obj6).d();
                    float f = nh5.a;
                    ih5 ih5Var = (ih5) df1.I(iIntValue, (List) ((oy4) obj4).getValue());
                    if (ih5Var != null && !ih5Var.c) {
                        ((z83) ((oy4) obj3).getValue()).n(new Integer(iIntValue));
                    }
                }
                return mm7Var;
            case 6:
                return a((int[]) obj2, rp1Var);
            default:
                my5 my5Var = (my5) obj2;
                Context context = (Context) obj6;
                if (my5Var instanceof iy5) {
                    xq7.U((q05) obj5);
                } else if (my5Var instanceof ky5) {
                    Toast.makeText(context, ((String) obj4) + " " + ((ky5) my5Var).a, 0).show();
                } else if (oz3.d(my5Var, ly5.a)) {
                    Toast.makeText(context, (String) obj3, 0).show();
                } else if (!oz3.d(my5Var, jy5.a)) {
                    ev2.m();
                    return null;
                }
                return mm7Var;
        }
    }

    public xq0(j26 j26Var, u13 u13Var, String[] strArr, int[] iArr) {
        this.U = 6;
        this.W = j26Var;
        this.V = u13Var;
        this.X = strArr;
        this.Y = iArr;
    }

    public /* synthetic */ xq0(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
        this.Y = obj4;
    }
}

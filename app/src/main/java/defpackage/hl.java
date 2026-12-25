package defpackage;

import android.content.Context;
import android.widget.Toast;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hl implements u13 {
    public final /* synthetic */ int U;
    public final Object V;
    public final Object W;
    public final Object X;

    public hl(u13 u13Var, xq1 xq1Var) {
        this.U = 12;
        this.V = xq1Var;
        this.W = bu9.d(xq1Var);
        this.X = new p65(u13Var, (rp1) null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0059, code lost:
    
        if (r1.b(defpackage.ob6.X, r3) == r8) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0071, code lost:
    
        if (r1.b(defpackage.ob6.Y, r3) == r8) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(float r8, defpackage.rp1 r9) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.X
            z83 r0 = (defpackage.z83) r0
            java.lang.Object r1 = r7.W
            ly4 r1 = (defpackage.ly4) r1
            java.lang.Object r2 = r7.V
            ug5 r2 = (defpackage.ug5) r2
            boolean r3 = r9 instanceof defpackage.ar0
            if (r3 == 0) goto L1f
            r3 = r9
            ar0 r3 = (defpackage.ar0) r3
            int r4 = r3.Z
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L1f
            int r4 = r4 - r5
            r3.Z = r4
            goto L24
        L1f:
            ar0 r3 = new ar0
            r3.<init>(r7, r9)
        L24:
            java.lang.Object r7 = r3.X
            int r9 = r3.Z
            et7 r4 = defpackage.et7.b0
            r5 = 2
            r6 = 1
            if (r9 == 0) goto L41
            if (r9 == r6) goto L3d
            if (r9 != r5) goto L36
            defpackage.fy9.e(r7)
            goto L74
        L36:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r7)
            r7 = 0
            return r7
        L3d:
            defpackage.fy9.e(r7)
            goto L5c
        L41:
            defpackage.fy9.e(r7)
            r7 = 0
            int r7 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r7 != 0) goto L79
            int r7 = r2.k()
            hr1 r8 = defpackage.hr1.U
            if (r7 != 0) goto L62
            r3.Z = r6
            ob6 r7 = defpackage.ob6.X
            java.lang.Object r7 = r1.b(r7, r3)
            if (r7 != r8) goto L5c
            goto L73
        L5c:
            if (r0 == 0) goto L79
            r0.n(r4)
            goto L79
        L62:
            int r9 = r2.m()
            int r9 = r9 - r6
            if (r7 != r9) goto L79
            r3.Z = r5
            ob6 r7 = defpackage.ob6.Y
            java.lang.Object r7 = r1.b(r7, r3)
            if (r7 != r8) goto L74
        L73:
            return r8
        L74:
            if (r0 == 0) goto L79
            r0.n(r4)
        L79:
            mm7 r7 = defpackage.mm7.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl.a(float, rp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:123:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:145:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:165:0x0344  */
    /* JADX WARN: Code duplicated, block: B:185:0x038c  */
    /* JADX WARN: Code duplicated, block: B:216:0x040f  */
    /* JADX WARN: Code duplicated, block: B:264:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) throws Throwable {
        qf2 qf2Var;
        m23 m23Var;
        p23 p23Var;
        g33 g33Var;
        j26 j26Var;
        ra6 ra6VarA;
        ra6 ra6VarA2;
        ra6 ra6VarA3;
        ra6 ra6VarA4;
        ra6 ra6VarA5;
        ra6 ra6VarA6;
        ra6 ra6VarA7;
        Object obj2 = obj;
        int i = this.U;
        hr1 hr1Var = hr1.U;
        rp1 rp1Var2 = null;
        Object obj3 = this.X;
        mm7 mm7Var = mm7.a;
        Object obj4 = this.W;
        Object obj5 = this.V;
        switch (i) {
            case 0:
                fi7 fi7Var = (fi7) obj4;
                ((bv5) obj5).setValue(Boolean.valueOf(((Boolean) obj2).booleanValue() ? ((Boolean) ((n93) ((oy4) obj3).getValue()).k(fi7Var.a.u(), fi7Var.d.getValue())).booleanValue() : false));
                return mm7Var;
            case 1:
                j26 j26Var2 = (j26) obj4;
                gr0 gr0Var = (gr0) obj2;
                cv5 cv5Var = (cv5) obj3;
                j26 j26Var3 = (j26) obj5;
                int iOrdinal = gr0Var.a.b.ordinal();
                rp1 rp1Var3 = null;
                if (iOrdinal == 5) {
                    t04 t04Var = (t04) j26Var3.U;
                    if (t04Var != null) {
                        t04Var.m(null);
                    }
                    j26Var2.U = gr0Var;
                    j26Var3.U = t7a.e(cv5Var, null, null, new q(j26Var2, j26Var3, cv5Var, rp1Var3, 16), 3);
                    return mm7Var;
                }
                if (iOrdinal != 23 && iOrdinal != 24) {
                    return cv5Var.Z.b(rp1Var, gr0Var);
                }
                t04 t04Var2 = (t04) j26Var3.U;
                if (t04Var2 != null) {
                    t04Var2.m(null);
                }
                j26Var3.U = null;
                j26Var2.U = null;
                return cv5Var.Z.b(rp1Var, gr0Var);
            case 2:
                return a(((Number) obj2).floatValue(), rp1Var);
            case 3:
                j26 j26Var4 = (j26) obj4;
                rf2 rf2Var = (rf2) obj5;
                if (rp1Var instanceof qf2) {
                    qf2Var = (qf2) rp1Var;
                    int i2 = qf2Var.Z;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        qf2Var.Z = i2 - Integer.MIN_VALUE;
                    } else {
                        qf2Var = new qf2(this, rp1Var);
                    }
                } else {
                    qf2Var = new qf2(this, rp1Var);
                }
                Object obj6 = qf2Var.X;
                int i3 = qf2Var.Z;
                if (i3 == 0) {
                    fy9.e(obj6);
                    Object objN = rf2Var.V.n(obj2);
                    Object obj7 = j26Var4.U;
                    if (obj7 == xc9.a || !oz3.d(obj7, objN)) {
                        j26Var4.U = objN;
                        qf2Var.Z = 1;
                        if (((u13) obj3).b(obj2, qf2Var) == hr1Var) {
                            return hr1Var;
                        }
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj6);
                }
                return mm7Var;
            case 4:
                qy3 qy3Var = (qy3) obj2;
                ArrayList arrayList = (ArrayList) obj5;
                if (qy3Var instanceof ol3) {
                    arrayList.add(qy3Var);
                } else if (qy3Var instanceof pl3) {
                    arrayList.remove(((pl3) qy3Var).a);
                } else if (qy3Var instanceof c43) {
                    arrayList.add(qy3Var);
                } else if (qy3Var instanceof d43) {
                    arrayList.remove(((d43) qy3Var).a);
                } else if (qy3Var instanceof us5) {
                    arrayList.add(qy3Var);
                } else if (qy3Var instanceof vs5) {
                    arrayList.remove(((vs5) qy3Var).a);
                } else if (qy3Var instanceof ts5) {
                    arrayList.remove(((ts5) qy3Var).a);
                }
                t7a.e((gr1) obj4, null, null, new jn2((o13) obj3, (qy3) df1.Q(arrayList), rp1Var2, 15), 3);
                return mm7Var;
            case 5:
                u13 u13Var = (u13) obj4;
                f26 f26Var = (f26) obj5;
                if (rp1Var instanceof m23) {
                    m23Var = (m23) rp1Var;
                    int i4 = m23Var.a0;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        m23Var.a0 = i4 - Integer.MIN_VALUE;
                    } else {
                        m23Var = new m23(this, rp1Var);
                    }
                } else {
                    m23Var = new m23(this, rp1Var);
                }
                Object objK = m23Var.Y;
                int i5 = m23Var.a0;
                if (i5 != 0) {
                    if (i5 != 1) {
                        if (i5 == 2) {
                            obj2 = m23Var.X;
                            fy9.e(objK);
                            if (!((Boolean) objK).booleanValue()) {
                                f26Var.U = true;
                                m23Var.X = null;
                                m23Var.a0 = 3;
                                if (u13Var.b(obj2, m23Var) == hr1Var) {
                                    return hr1Var;
                                }
                            }
                        } else if (i5 != 3) {
                            ev2.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    fy9.e(objK);
                } else {
                    fy9.e(objK);
                    if (f26Var.U) {
                        m23Var.X = null;
                        m23Var.a0 = 1;
                        if (u13Var.b(obj2, m23Var) == hr1Var) {
                            return hr1Var;
                        }
                    } else {
                        m23Var.X = obj2;
                        m23Var.a0 = 2;
                        objK = ((n93) obj3).k(obj2, m23Var);
                        if (objK == hr1Var) {
                            return hr1Var;
                        }
                        if (!((Boolean) objK).booleanValue()) {
                            f26Var.U = true;
                            m23Var.X = null;
                            m23Var.a0 = 3;
                            if (u13Var.b(obj2, m23Var) == hr1Var) {
                                return hr1Var;
                            }
                        }
                    }
                }
                return mm7Var;
            case 6:
                if (rp1Var instanceof p23) {
                    p23Var = (p23) rp1Var;
                    int i6 = p23Var.Z;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        p23Var.Z = i6 - Integer.MIN_VALUE;
                    } else {
                        p23Var = new p23(this, rp1Var);
                    }
                } else {
                    p23Var = new p23(this, rp1Var);
                }
                Object obj8 = p23Var.X;
                int i7 = p23Var.Z;
                if (i7 == 0) {
                    fy9.e(obj8);
                    h26 h26Var = (h26) obj5;
                    int i8 = h26Var.U + 1;
                    h26Var.U = i8;
                    u13 u13Var2 = (u13) obj4;
                    if (i8 >= 2) {
                        p23Var.Z = 2;
                        zz9.c(u13Var2, obj2, obj3, p23Var);
                        return hr1Var;
                    }
                    p23Var.Z = 1;
                    if (u13Var2.b(obj2, p23Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i7 != 1 && i7 != 2) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj8);
                }
                return mm7Var;
            case 7:
                j26 j26Var5 = (j26) obj5;
                if (rp1Var instanceof g33) {
                    g33Var = (g33) rp1Var;
                    int i9 = g33Var.a0;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        g33Var.a0 = i9 - Integer.MIN_VALUE;
                    } else {
                        g33Var = new g33(this, rp1Var);
                    }
                } else {
                    g33Var = new g33(this, rp1Var);
                }
                Object objH = g33Var.Y;
                int i10 = g33Var.a0;
                if (i10 != 0) {
                    if (i10 == 1) {
                        j26Var = g33Var.X;
                        fy9.e(objH);
                    } else {
                        if (i10 != 2) {
                            ev2.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        fy9.e(objH);
                    }
                    return mm7Var;
                }
                fy9.e(objH);
                Object obj9 = j26Var5.U;
                g33Var.X = j26Var5;
                g33Var.a0 = 1;
                objH = ((o93) obj4).h(obj9, obj2, g33Var);
                if (objH == hr1Var) {
                    return hr1Var;
                }
                j26Var = j26Var5;
                j26Var.U = objH;
                Object obj10 = j26Var5.U;
                g33Var.X = null;
                g33Var.a0 = 2;
                if (((u13) obj3).b(obj10, g33Var) == hr1Var) {
                    return hr1Var;
                }
                return mm7Var;
            case 8:
                k21 k21Var = (k21) obj2;
                oy4 oy4Var = (oy4) obj3;
                j26 j26Var6 = (j26) obj5;
                t04 t04Var3 = (t04) j26Var6.U;
                if (t04Var3 != null) {
                    t04Var3.m(null);
                }
                oy4Var.setValue(k21Var);
                j26Var6.U = t7a.e((gr1) obj4, null, null, new v71(oy4Var, rp1Var2, 6), 3);
                return mm7Var;
            case 9:
                uz4 uz4Var = (uz4) obj5;
                if (((Boolean) obj2).booleanValue()) {
                    ((z83) ((oy4) obj3).getValue()).n(uz4Var);
                } else {
                    ((z83) ((oy4) obj4).getValue()).n(uz4Var);
                }
                return mm7Var;
            case 10:
                my5 my5Var = (my5) obj2;
                Context context = (Context) obj5;
                if (my5Var instanceof ky5) {
                    if (((ky5) my5Var).a != 1) {
                        Toast.makeText(context, (String) obj4, 0).show();
                    }
                } else if (oz3.d(my5Var, ly5.a)) {
                    Toast.makeText(context, (String) obj3, 0).show();
                } else if (!oz3.d(my5Var, iy5.a) && !oz3.d(my5Var, jy5.a)) {
                    ev2.m();
                    return null;
                }
                return mm7Var;
            case 11:
                wl7 wl7Var = (wl7) obj2;
                Context context2 = (Context) obj4;
                q05 q05Var = (q05) obj5;
                if (wl7Var instanceof jl7) {
                    jl7 jl7Var = (jl7) wl7Var;
                    xq7.T(q05Var, jl7Var.a, jl7Var.b);
                } else if (wl7Var instanceof kl7) {
                    xq7.V(q05Var);
                } else if (wl7Var instanceof sl7) {
                    CharSequence text = context2.getText(R.string.required_permission_title);
                    text.getClass();
                    Toast.makeText(context2, text, 0).show();
                } else if (wl7Var instanceof rl7) {
                    CharSequence text2 = context2.getText(R.string.add_color_toast_message);
                    text2.getClass();
                    Toast.makeText(context2, text2, 0).show();
                } else if (wl7Var instanceof vl7) {
                    ((dt7) obj3).i(et7.b0);
                } else if (wl7Var instanceof tl7) {
                    CharSequence text3 = context2.getText(((tl7) wl7Var).a);
                    text3.getClass();
                    Toast.makeText(context2, text3, 0).show();
                } else if (wl7Var instanceof ul7) {
                    Toast.makeText(context2, ((ul7) wl7Var).a, 0).show();
                } else if (wl7Var instanceof ql7) {
                    CharSequence text4 = context2.getText(R.string.add_shortcut_not_have_adaptive);
                    text4.getClass();
                    Toast.makeText(context2, ((Object) text4) + "\n(" + ((ql7) wl7Var).a + ")", 0).show();
                } else if (wl7Var instanceof nl7) {
                    nl7 nl7Var = (nl7) wl7Var;
                    String str = nl7Var.a;
                    int i11 = nl7Var.b;
                    i07 i07Var = xq7.a;
                    q05Var.getClass();
                    str.getClass();
                    uz4 uz4VarA = q05Var.a();
                    if (uz4VarA != null && (ra6VarA7 = uz4VarA.a()) != null) {
                        ra6VarA7.c("ICON_EXTRA", str);
                    }
                    uz4 uz4VarA2 = q05Var.a();
                    if (uz4VarA2 != null && (ra6VarA6 = uz4VarA2.a()) != null) {
                        ra6VarA6.c("ICON_TYPE_EXTRA", Integer.valueOf(i11));
                    }
                    xq7.V(q05Var);
                } else if (wl7Var instanceof ll7) {
                    f00 f00Var = ((ll7) wl7Var).a;
                    i07 i07Var2 = xq7.a;
                    q05Var.getClass();
                    f00Var.getClass();
                    uz4 uz4VarA3 = q05Var.a();
                    if (uz4VarA3 != null && (ra6VarA5 = uz4VarA3.a()) != null) {
                        ra6VarA5.c("extra_barcode_result", f00Var);
                    }
                    xq7.V(q05Var);
                } else if (wl7Var instanceof ml7) {
                    ml7 ml7Var = (ml7) wl7Var;
                    int i12 = ml7Var.a;
                    boolean z = ml7Var.b;
                    i07 i07Var3 = xq7.a;
                    q05Var.getClass();
                    uz4 uz4VarA4 = q05Var.a();
                    if (uz4VarA4 != null && (ra6VarA4 = uz4VarA4.a()) != null) {
                        ra6VarA4.c("COLOR_EXTRA", Integer.valueOf(i12));
                    }
                    uz4 uz4VarA5 = q05Var.a();
                    if (uz4VarA5 != null && (ra6VarA3 = uz4VarA5.a()) != null) {
                        ra6VarA3.c("IS_FOREGROUND", Boolean.valueOf(z));
                    }
                    xq7.V(q05Var);
                } else if (wl7Var instanceof ol7) {
                    int i13 = ((ol7) wl7Var).a;
                    i07 i07Var4 = xq7.a;
                    q05Var.getClass();
                    uz4 uz4VarA6 = q05Var.a();
                    if (uz4VarA6 != null && (ra6VarA2 = uz4VarA6.a()) != null) {
                        ra6VarA2.c("WIDGET_ID", Integer.valueOf(i13));
                    }
                    xq7.V(q05Var);
                } else {
                    if (!(wl7Var instanceof pl7)) {
                        ev2.m();
                        return null;
                    }
                    i07 i07Var5 = xq7.a;
                    q05Var.getClass();
                    uz4 uz4VarG = q05Var.b.g();
                    if (uz4VarG != null && (ra6VarA = uz4VarG.a()) != null) {
                    }
                }
                return mm7Var;
            case 12:
                Object objI = b58.i((xq1) obj5, obj2, obj4, (p65) obj3, rp1Var);
                return objI == hr1Var ? objI : mm7Var;
            default:
                f26 f26Var2 = (f26) obj5;
                if (!f26Var2.U) {
                    f26Var2.U = true;
                    Object objB = ((u13) obj4).b(obj2, rp1Var);
                    return objB == hr1Var ? objB : mm7Var;
                }
                ng5 ng5Var = (ng5) obj3;
                pe8 pe8Var = pe8.m;
                StringBuilder sb = new StringBuilder(ng5Var.toString().length() + 42);
                sb.append("Expected one request for ");
                sb.append(ng5Var);
                sb.append(" but received two");
                throw new qe8(pe8Var.e(sb.toString()));
        }
    }

    public /* synthetic */ hl(int i, Object obj, Object obj2, Object obj3) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
    }

    public /* synthetic */ hl(int i, oy4 oy4Var, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.X = oy4Var;
        this.W = obj2;
    }
}

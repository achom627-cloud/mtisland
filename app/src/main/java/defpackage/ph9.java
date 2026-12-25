package defpackage;

import android.os.Build;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ph9 {
    public static final p34[] a = new p34[0];

    public static final void a(w7 w7Var, q05 q05Var, ra3 ra3Var, int i) {
        w7 w7Var2;
        int i2;
        ra3Var.c0(-838529902);
        int i3 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    w7Var2 = (w7) fz8.c(m26.a(w7.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                    i2 = i3 & (-15);
                }
            } else {
                ra3Var.U();
                i2 = i3 & (-15);
                w7Var2 = w7Var;
            }
            ra3Var.q();
            r67 r67Var = r67.V;
            cs9.d(qz8.l(new tl2(new p67(null, null, null, r67Var, null, null, 72, 439), i29.c(-1956331818, new p7(w7Var2, 9), ra3Var)), new tl2(new p67(null, null, null, r67Var, null, null, 73, 439), i29.c(-1787080233, new p7(w7Var2, 10), ra3Var)), new tl2(new p67(null, null, null, r67Var, null, null, 74, 311), i29.c(-1617828648, new p7(w7Var2, 11), ra3Var))), w7Var2, q05Var, ra3Var, 72 | ((i2 << 3) & 896));
        } else {
            ra3Var.U();
            w7Var2 = w7Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new t7(w7Var2, q05Var, i, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x02b4 A[PHI: r14 r15
      0x02b4: PHI (r14v4 java.util.List) = (r14v3 java.util.List), (r14v5 java.util.List) binds: [B:106:0x0268, B:119:0x02b2] A[DONT_GENERATE, DONT_INLINE]
      0x02b4: PHI (r15v6 int) = (r15v5 int), (r15v7 int) binds: [B:106:0x0268, B:119:0x02b2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:122:0x02b8 A[LOOP:3: B:105:0x025a->B:122:0x02b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:123:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:185:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:190:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:194:0x03da  */
    /* JADX WARN: Code duplicated, block: B:197:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:199:0x03eb A[LOOP:5: B:198:0x03e9->B:199:0x03eb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:208:0x042d  */
    /* JADX WARN: Code duplicated, block: B:210:0x0434  */
    /* JADX WARN: Code duplicated, block: B:212:0x043d  */
    /* JADX WARN: Code duplicated, block: B:238:0x02c0 A[EDGE_INSN: B:238:0x02c0->B:124:0x02c0 BREAK  A[LOOP:3: B:105:0x025a->B:122:0x02b8], SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:199:0x03eb, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r38v0 */
    /* JADX WARN: Type inference failed for: r38v1, types: [int] */
    /* JADX WARN: Type inference failed for: r38v12 */
    /* JADX WARN: Type inference failed for: r42v0, types: [android.view.ViewStructure] */
    public static final void b(ViewStructure viewStructure, u64 u64Var, AutofillId autofillId, String str, z16 z16Var) {
        ?? r38;
        long j;
        long j2;
        char c;
        long j3;
        boolean zBooleanValue;
        nd ndVar;
        nm nmVar;
        ne neVar;
        bg7 bg7Var;
        y76 y76Var;
        boolean z;
        hp1 hp1Var;
        Boolean bool;
        boolean z2;
        Integer num;
        Object obj;
        List list;
        Integer numValueOf;
        boolean z3;
        boolean z4;
        boolean z5;
        String strD;
        int size;
        String str2;
        int i;
        String[] strArrB;
        String[] strArrB2;
        hy4 hy4Var;
        int i2;
        int i3;
        int i4;
        hy4 hy4Var2;
        boolean z6;
        nd ndVar2;
        bg7 bg7Var2;
        nm nmVar2;
        ne neVar2;
        y76 y76Var2;
        boolean z7;
        yk6 yk6Var = wk6.a;
        yk6 yk6Var2 = mk6.a;
        nk6 nk6VarW = u64Var.w();
        boolean z8 = true;
        if (nk6VarW == null || (hy4Var2 = nk6VarW.U) == null) {
            r38 = 1;
            j = 128;
            j2 = 255;
            c = 7;
            j3 = -9187201950435737472L;
            zBooleanValue = true;
            ndVar = null;
            nmVar = null;
            neVar = null;
            bg7Var = null;
            y76Var = null;
            z = false;
            hp1Var = null;
            bool = null;
            z2 = false;
            num = null;
            obj = null;
        } else {
            j = 128;
            Object[] objArr = hy4Var2.b;
            Object[] objArr2 = hy4Var2.c;
            long[] jArr = hy4Var2.a;
            j2 = 255;
            int length = jArr.length - 2;
            if (length >= 0) {
                zBooleanValue = true;
                int i5 = 0;
                ndVar2 = null;
                z = false;
                bg7Var2 = null;
                nmVar2 = null;
                neVar2 = null;
                hp1Var = null;
                bool = null;
                y76Var2 = null;
                z2 = false;
                num = null;
                obj = null;
                c = 7;
                while (true) {
                    long j4 = jArr[i5];
                    j3 = -9187201950435737472L;
                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i6 = 8 - ((~(i5 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((j4 & 255) < 128) {
                                int i8 = (i5 << 3) + i7;
                                Object obj2 = objArr[i8];
                                Object obj3 = objArr2[i8];
                                yk6 yk6Var3 = (yk6) obj2;
                                if (oz3.d(yk6Var3, wk6.s)) {
                                    obj3.getClass();
                                    ndVar2 = (nd) obj3;
                                } else if (oz3.d(yk6Var3, wk6.a)) {
                                    obj3.getClass();
                                    String str3 = (String) df1.H((List) obj3);
                                    if (str3 != null) {
                                        viewStructure.setContentDescription(str3);
                                    }
                                } else if (oz3.d(yk6Var3, wk6.r)) {
                                    obj3.getClass();
                                    hp1Var = (hp1) obj3;
                                } else if (oz3.d(yk6Var3, wk6.t)) {
                                    obj3.getClass();
                                    neVar2 = (ne) obj3;
                                } else if (oz3.d(yk6Var3, wk6.G)) {
                                    obj3.getClass();
                                    nmVar2 = (nm) obj3;
                                } else if (oz3.d(yk6Var3, wk6.l)) {
                                    obj3.getClass();
                                    viewStructure.setFocused(((Boolean) obj3).booleanValue());
                                } else if (oz3.d(yk6Var3, wk6.R)) {
                                    obj3.getClass();
                                    num = (Integer) obj3;
                                } else if (oz3.d(yk6Var3, wk6.N)) {
                                    z2 = z8;
                                } else if (oz3.d(yk6Var3, wk6.o)) {
                                    obj3.getClass();
                                    zBooleanValue = ((Boolean) obj3).booleanValue();
                                } else if (oz3.d(yk6Var3, wk6.z)) {
                                    obj3.getClass();
                                    y76Var2 = (y76) obj3;
                                } else if (oz3.d(yk6Var3, wk6.K)) {
                                    obj3.getClass();
                                    bool = (Boolean) obj3;
                                } else if (oz3.d(yk6Var3, wk6.L)) {
                                    obj3.getClass();
                                    bg7Var2 = (bg7) obj3;
                                } else if (oz3.d(yk6Var3, mk6.b)) {
                                    viewStructure.setClickable(z8);
                                } else if (oz3.d(yk6Var3, mk6.c)) {
                                    viewStructure.setLongClickable(z8);
                                } else if (oz3.d(yk6Var3, mk6.w)) {
                                    viewStructure.setFocusable(z8);
                                } else if (oz3.d(yk6Var3, mk6.k)) {
                                    z = z8;
                                }
                                z7 = z8;
                                if (Build.VERSION.SDK_INT >= 34 && oz3.d(yk6Var3, yr9.c)) {
                                    obj = obj3;
                                }
                            } else {
                                z7 = z8;
                            }
                            j4 >>= 8;
                            i7++;
                            z8 = z7;
                        }
                        z6 = z8;
                        z6 = z6;
                        if (i6 != 8) {
                            break;
                        }
                    } else {
                        z6 = z8 ? 1 : 0;
                    }
                    if (i5 == length) {
                        break;
                    }
                    i5++;
                    z8 = z6 ? 1 : 0;
                }
            } else {
                z6 = true;
                c = 7;
                j3 = -9187201950435737472L;
                zBooleanValue = true;
                ndVar2 = null;
                z = false;
                bg7Var2 = null;
                nmVar2 = null;
                neVar2 = null;
                hp1Var = null;
                bool = null;
                y76Var2 = null;
                z2 = false;
                num = null;
                obj = null;
            }
            ndVar = ndVar2;
            bg7Var = bg7Var2;
            nmVar = nmVar2;
            neVar = neVar2;
            y76Var = y76Var2;
            r38 = z6;
        }
        nk6 nk6VarW2 = u64Var.w();
        if (nk6VarW2 != null && nk6VarW2.W && !nk6VarW2.X) {
            nk6VarW2 = nk6VarW2.c();
            yx4 yx4Var = new yx4(((ty4) ((wx4) u64Var.n()).V).W);
            yx4Var.c(u64Var.n());
            while (yx4Var.j()) {
                u64 u64Var2 = (u64) yx4Var.l(yx4Var.b - 1);
                nk6 nk6VarW3 = u64Var2.w();
                if (nk6VarW3 != null && !nk6VarW3.W) {
                    nk6VarW2.h(nk6VarW3);
                    if (!nk6VarW3.X) {
                        yx4Var.c(u64Var2.n());
                    }
                }
            }
        }
        if (nk6VarW2 == null || (hy4Var = nk6VarW2.U) == null) {
            list = null;
        } else {
            Object[] objArr3 = hy4Var.b;
            Object[] objArr4 = hy4Var.c;
            long[] jArr2 = hy4Var.a;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i9 = 8;
                list = null;
                int i10 = 0;
                while (true) {
                    long j5 = jArr2[i10];
                    long[] jArr3 = jArr2;
                    Object[] objArr5 = objArr3;
                    if ((((~j5) << c) & j5 & j3) == j3) {
                        i2 = i10;
                        if (i2 != length2) {
                            break;
                            break;
                        } else {
                            i10 = i2 + 1;
                            objArr3 = objArr5;
                            jArr2 = jArr3;
                        }
                    } else {
                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                        int i12 = 0;
                        while (i12 < i11) {
                            if ((j5 & j2) < j) {
                                int i13 = (i10 << 3) + i12;
                                Object obj4 = objArr5[i13];
                                Object obj5 = objArr4[i13];
                                i4 = i9;
                                yk6 yk6Var4 = (yk6) obj4;
                                i3 = i12;
                                if (oz3.d(yk6Var4, wk6.j)) {
                                    viewStructure.setEnabled(false);
                                } else if (oz3.d(yk6Var4, wk6.C)) {
                                    obj5.getClass();
                                    list = (List) obj5;
                                }
                            } else {
                                i3 = i12;
                                i4 = i9;
                            }
                            j5 >>= i4;
                            i12 = i3 + 1;
                            i9 = i4;
                        }
                        if (i11 != i9) {
                            break;
                        }
                        i2 = i10;
                        if (i2 != length2) {
                            break;
                        }
                        i10 = i2 + 1;
                        objArr3 = objArr5;
                        jArr2 = jArr3;
                    }
                }
            } else {
                list = null;
            }
        }
        Integer numValueOf2 = Integer.valueOf(u64Var.V);
        if (u64Var.u() == null) {
            numValueOf2 = null;
        }
        int iIntValue = numValueOf2 != null ? numValueOf2.intValue() : -1;
        viewStructure.setAutofillId(autofillId, iIntValue);
        viewStructure.setId(iIntValue, str, null, null);
        if (ndVar != null) {
            numValueOf = Integer.valueOf(ndVar.a);
        } else if (z) {
            numValueOf = Integer.valueOf((int) r38);
        } else {
            numValueOf = bg7Var != null ? 2 : null;
        }
        if (numValueOf != null) {
            viewStructure.setAutofillType(numValueOf.intValue());
        }
        if (nmVar != null) {
            viewStructure.setAutofillValue(AutofillValue.forText(v4a.b(nmVar.V)));
        }
        if (neVar != null) {
            viewStructure.setAutofillValue(neVar.a);
        }
        if (hp1Var != null && (strArrB2 = i59.b(hp1Var)) != null) {
            viewStructure.setAutofillHints(strArrB2);
        }
        u64 u64Var3 = (u64) z16Var.a.b(u64Var.V);
        if (u64Var3 != null && u64Var3.a0 != -4) {
            cf cfVar = z16Var.c;
            int iE = z16Var.e(u64Var3);
            long[] jArr4 = (long[]) cfVar.W;
            long j6 = jArr4[iE];
            long j7 = jArr4[iE + 1];
            int i14 = (int) (j6 >> 32);
            int i15 = (int) j6;
            viewStructure.setDimens(i14, i15, 0, 0, ((int) (j7 >> 32)) - i14, ((int) j7) - i15);
        }
        if (bool != null) {
            viewStructure.setSelected(bool.booleanValue());
        }
        if (bg7Var != null) {
            viewStructure.setCheckable(r38);
            viewStructure.setChecked(bg7Var == bg7.U);
        } else if (bool != null && (y76Var == null || y76Var.a != 4)) {
            viewStructure.setCheckable(true);
            viewStructure.setChecked(bool.booleanValue());
        }
        hp1.a.getClass();
        String[] strArrB3 = i59.b(dp1.b);
        strArrB3.getClass();
        if (strArrB3.length == 0) {
            b66.l("Array is empty.");
            return;
        }
        String str4 = strArrB3[0];
        if (hp1Var != null && (strArrB = i59.b(hp1Var)) != null) {
            boolean zG = bt.g(strArrB, str4);
            z3 = true;
            boolean z9 = zG;
            if (!z2 || z9) {
                z4 = z3;
            } else {
                z4 = false;
            }
            if (!z4 || zBooleanValue) {
                z5 = z3;
            } else {
                z5 = false;
            }
            viewStructure.setDataIsSensitive(z5);
            viewStructure.setVisibility(((z35) u64Var.z0.e).o1() ? 4 : 0);
            if (list != null) {
                size = list.size();
                str2 = "";
                for (i = 0; i < size; i++) {
                    str2 = ((Object) str2) + ((nm) list.get(i)).V + "\n";
                }
                viewStructure.setText(str2);
                viewStructure.setClassName("android.widget.TextView");
            }
            if (((wx4) u64Var.n()).isEmpty() && y76Var != null && (strD = r1a.d(y76Var.a)) != null) {
                viewStructure.setClassName(strD);
            }
            if (z) {
                viewStructure.setClassName("android.widget.EditText");
                if (num != null) {
                    viewStructure.setMaxTextLength(num.intValue());
                }
                if (z4) {
                    viewStructure.setInputType(129);
                }
            }
            if (Build.VERSION.SDK_INT >= 35 || obj == null) {
            }
            e83.s();
            return;
        }
        z3 = true;
        if (z2) {
            z4 = z3;
        } else {
            z4 = z3;
        }
        if (z4) {
            z5 = z3;
        } else {
            z5 = z3;
        }
        viewStructure.setDataIsSensitive(z5);
        viewStructure.setVisibility(((z35) u64Var.z0.e).o1() ? 4 : 0);
        if (list != null) {
            size = list.size();
            str2 = "";
            while (i < size) {
                str2 = ((Object) str2) + ((nm) list.get(i)).V + "\n";
            }
            viewStructure.setText(str2);
            viewStructure.setClassName("android.widget.TextView");
        }
        if (((wx4) u64Var.n()).isEmpty()) {
            viewStructure.setClassName(strD);
        }
        if (z) {
            viewStructure.setClassName("android.widget.EditText");
            if (num != null) {
                viewStructure.setMaxTextLength(num.intValue());
            }
            if (z4) {
                viewStructure.setInputType(129);
            }
        }
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }
}

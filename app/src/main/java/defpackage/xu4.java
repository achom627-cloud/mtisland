package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xu4 {
    public final ArrayList a;

    public xu4(y86 y86Var, y86 y86Var2) throws Throwable {
        float f;
        Throwable th;
        float f2;
        List listL;
        Iterator it;
        float f3;
        int i;
        int i2;
        float fH;
        int i3;
        ch5 ch5VarA;
        ch5 ch5VarA2;
        float f4;
        y86Var.getClass();
        y86Var2.getClass();
        int i4 = 18;
        yn4 yn4VarH = u58.h(new sv4(i4), y86Var);
        yn4 yn4VarH2 = u58.h(new sv4(i4), y86Var2);
        List list = yn4VarH.W;
        List list2 = yn4VarH2.W;
        List list3 = vy2.a;
        list.getClass();
        list2.getClass();
        pd4 pd4VarG = qz8.g();
        int size = list.size();
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            if (((qw5) list.get(i6)).b instanceof ky2) {
                pd4VarG.add(list.get(i6));
            }
        }
        pd4 pd4VarF = qz8.f(pd4VarG);
        pd4 pd4VarG2 = qz8.g();
        int size2 = list2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            if (((qw5) list2.get(i7)).b instanceof ky2) {
                pd4VarG2.add(list2.get(i7));
            }
        }
        pd4 pd4VarF2 = qz8.f(pd4VarG2);
        pd4VarF.getClass();
        pd4VarF2.getClass();
        pd4 pd4VarG3 = qz8.g();
        ListIterator listIterator = pd4VarF.listIterator(0);
        while (true) {
            hk3 hk3Var = (hk3) listIterator;
            if (!hk3Var.hasNext()) {
                break;
            }
            qw5 qw5Var = (qw5) hk3Var.next();
            ListIterator listIterator2 = pd4VarF2.listIterator(0);
            while (true) {
                hk3 hk3Var2 = (hk3) listIterator2;
                if (hk3Var2.hasNext()) {
                    qw5 qw5Var2 = (qw5) hk3Var2.next();
                    ny2 ny2Var = qw5Var.b;
                    ny2 ny2Var2 = qw5Var2.b;
                    ny2Var.getClass();
                    ny2Var2.getClass();
                    if ((ny2Var instanceof ky2) && (ny2Var2 instanceof ky2) && ((ky2) ny2Var).b != ((ky2) ny2Var2).b) {
                        f4 = Float.MAX_VALUE;
                    } else {
                        long jG = xf9.g(vy2.a(ny2Var), vy2.a(ny2Var2));
                        f4 = (xf9.f(jG) * xf9.f(jG)) + (xf9.e(jG) * xf9.e(jG));
                    }
                    if (f4 != Float.MAX_VALUE) {
                        pd4VarG3.add(new pf2(f4, qw5Var, qw5Var2));
                    }
                }
            }
        }
        List listG0 = df1.g0(qz8.f(pd4VarG3), new e53(21));
        float f5 = 1.0f;
        int i8 = 1;
        if (!listG0.isEmpty()) {
            if (listG0.size() == 1) {
                pf2 pf2Var = (pf2) df1.F(listG0);
                float f6 = pf2Var.b.a;
                float f7 = pf2Var.c.a;
                listL = qz8.l(new ch5(Float.valueOf(f6), Float.valueOf(f7)), new ch5(Float.valueOf((f6 + 0.5f) % 1.0f), Float.valueOf((f7 + 0.5f) % 1.0f)));
            } else {
                ArrayList arrayList = new ArrayList();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                Iterator it2 = listG0.iterator();
                while (it2.hasNext()) {
                    pf2 pf2Var2 = (pf2) it2.next();
                    qw5 qw5Var3 = pf2Var2.b;
                    qw5 qw5Var4 = pf2Var2.c;
                    float f8 = qw5Var3.a;
                    float f9 = qw5Var4.a;
                    if (linkedHashSet.contains(qw5Var3) || linkedHashSet2.contains(qw5Var4)) {
                        it = it2;
                        f3 = f5;
                    } else {
                        Float fValueOf = Float.valueOf(f8);
                        int size3 = arrayList.size();
                        f3 = f5;
                        qz8.o(arrayList.size(), size3);
                        int i9 = size3 - i8;
                        int i10 = i5;
                        while (true) {
                            if (i10 > i9) {
                                i = i8;
                                i2 = -(i10 + 1);
                                break;
                            }
                            i2 = (i10 + i9) >>> 1;
                            i = i8;
                            int iA = x19.a((Float) ((ch5) arrayList.get(i2)).U, fValueOf);
                            if (iA < 0) {
                                i10 = i2 + 1;
                            } else if (iA <= 0) {
                                break;
                            } else {
                                i9 = i2 - 1;
                            }
                            i8 = i;
                        }
                        if (i2 >= 0) {
                            ev2.o("There can't be two features with the same progress");
                            throw null;
                        }
                        int i11 = (-i2) - 1;
                        int size4 = arrayList.size();
                        int i12 = i;
                        if (size4 >= i12) {
                            ch5 ch5Var = (ch5) arrayList.get(((i11 + size4) - i12) % size4);
                            float fFloatValue = ((Number) ch5Var.U).floatValue();
                            float fFloatValue2 = ((Number) ch5Var.V).floatValue();
                            ch5 ch5Var2 = (ch5) arrayList.get(i11 % size4);
                            it = it2;
                            float fFloatValue3 = ((Number) ch5Var2.U).floatValue();
                            float fFloatValue4 = ((Number) ch5Var2.V).floatValue();
                            if (jz9.i(f8, fFloatValue) >= 1.0E-4f && jz9.i(f8, fFloatValue3) >= 1.0E-4f && jz9.i(f9, fFloatValue2) >= 1.0E-4f && jz9.i(f9, fFloatValue4) >= 1.0E-4f) {
                                if (size4 > 1) {
                                    if (fFloatValue4 >= fFloatValue2) {
                                        if (fFloatValue2 > f9 || f9 > fFloatValue4) {
                                        }
                                    } else if (f9 >= fFloatValue2 || f9 <= fFloatValue4) {
                                    }
                                }
                            }
                        } else {
                            it = it2;
                        }
                        arrayList.add(i11, new ch5(Float.valueOf(f8), Float.valueOf(f9)));
                        linkedHashSet.add(qw5Var3);
                        linkedHashSet2.add(qw5Var4);
                    }
                    f5 = f3;
                    it2 = it;
                    i5 = 0;
                    i8 = 1;
                }
                f = f5;
                th = null;
                f2 = 1.0E-4f;
                listL = arrayList;
            }
            ch5[] ch5VarArr = (ch5[]) listL.toArray(new ch5[0]);
            qg2 qg2Var = new qg2((ch5[]) Arrays.copyOf(ch5VarArr, ch5VarArr.length));
            ix4 ix4Var = qg2Var.a;
            ix4 ix4Var2 = qg2Var.b;
            fH = jz9.h(ix4Var, ix4Var2, 0.0f);
            ArrayList arrayList2 = yn4VarH2.V;
            if (0.0f <= fH || fH > f) {
                ev2.o("Cutting point is expected to be between 0 and 1");
                throw th;
            }
            if (fH < f2) {
                i3 = 1;
            } else {
                int size5 = arrayList2.size();
                int i13 = 0;
                int i14 = 0;
                while (true) {
                    if (i14 >= size5) {
                        i13 = -1;
                        break;
                    }
                    Object obj = arrayList2.get(i14);
                    i14++;
                    xn4 xn4Var = (xn4) obj;
                    float f10 = xn4Var.c;
                    if (fH <= xn4Var.d && f10 <= fH) {
                        break;
                    } else {
                        i13++;
                    }
                }
                ch5 ch5VarA3 = ((xn4) arrayList2.get(i13)).a(fH);
                xn4 xn4Var2 = (xn4) ch5VarA3.U;
                ArrayList arrayListM = qz8.m(((xn4) ch5VarA3.V).a);
                int size6 = arrayList2.size();
                for (int i15 = 1; i15 < size6; i15++) {
                    arrayListM.add(((xn4) arrayList2.get((i15 + i13) % arrayList2.size())).a);
                }
                arrayListM.add(xn4Var2.a);
                ix4 ix4Var3 = new ix4(arrayList2.size() + 2);
                int size7 = arrayList2.size() + 2;
                int i16 = 0;
                while (i16 < size7) {
                    ix4Var3.a(i16 == 0 ? 0.0f : i16 == arrayList2.size() + 1 ? f : qq7.c(((xn4) arrayList2.get(((i13 + i16) - 1) % arrayList2.size())).d - fH));
                    i16++;
                }
                i3 = 1;
                pd4 pd4VarG4 = qz8.g();
                int size8 = list2.size();
                for (int i17 = 0; i17 < size8; i17++) {
                    pd4VarG4.add(new qw5(qq7.c(((qw5) list2.get(i17)).a - fH), ((qw5) list2.get(i17)).b));
                }
                yn4VarH2 = new yn4(yn4VarH2.U, qz8.f(pd4VarG4), arrayListM, ix4Var3);
            }
            ArrayList arrayList3 = new ArrayList();
            xn4 xn4Var3 = (xn4) df1.I(0, yn4VarH);
            xn4 xn4Var4 = (xn4) df1.I(0, yn4VarH2);
            int i18 = i3;
            int i19 = i18;
            while (xn4Var3 != null && xn4Var4 != null) {
                float f11 = i19 == yn4VarH.V.size() ? f : xn4Var3.d;
                float fH2 = i18 == yn4VarH2.V.size() ? f : jz9.h(ix4Var2, ix4Var, qq7.c(xn4Var4.d + fH));
                float fMin = Math.min(f11, fH2);
                float f12 = 1.0E-6f + fMin;
                if (f11 > f12) {
                    ch5VarA = xn4Var3.a(fMin);
                } else {
                    ch5 ch5Var3 = new ch5(xn4Var3, df1.I(i19, yn4VarH));
                    i19++;
                    ch5VarA = ch5Var3;
                }
                xn4 xn4Var5 = (xn4) ch5VarA.U;
                xn4Var3 = (xn4) ch5VarA.V;
                if (fH2 > f12) {
                    ch5VarA2 = xn4Var4.a(qq7.c(jz9.h(ix4Var, ix4Var2, fMin) - fH));
                } else {
                    ch5 ch5Var4 = new ch5(xn4Var4, df1.I(i18, yn4VarH2));
                    i18++;
                    ch5VarA2 = ch5Var4;
                }
                xn4 xn4Var6 = (xn4) ch5VarA2.U;
                xn4Var4 = (xn4) ch5VarA2.V;
                arrayList3.add(new ch5(xn4Var5.a, xn4Var6.a));
            }
            if (xn4Var3 == null && xn4Var4 == null) {
                this.a = arrayList3;
                return;
            } else {
                ev2.o("Expected both Polygon's Cubic to be fully matched");
                throw th;
            }
        }
        listL = vy2.a;
        f = 1.0f;
        th = null;
        f2 = 1.0E-4f;
        ch5[] ch5VarArr2 = (ch5[]) listL.toArray(new ch5[0]);
        qg2 qg2Var2 = new qg2((ch5[]) Arrays.copyOf(ch5VarArr2, ch5VarArr2.length));
        ix4 ix4Var4 = qg2Var2.a;
        ix4 ix4Var5 = qg2Var2.b;
        fH = jz9.h(ix4Var4, ix4Var5, 0.0f);
        ArrayList arrayList4 = yn4VarH2.V;
        if (0.0f <= fH) {
        }
        ev2.o("Cutting point is expected to be between 0 and 1");
        throw th;
    }
}

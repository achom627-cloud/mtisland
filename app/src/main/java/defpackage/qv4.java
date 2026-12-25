package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qv4 implements sn4 {
    public final o33 a;

    public qv4(o33 o33Var) {
        this.a = o33Var;
    }

    @Override // defpackage.sn4
    public final int a(fz3 fz3Var, List list, int i) {
        ArrayList arrayListB = t58.b(fz3Var);
        o33 o33Var = this.a;
        m33 m33Var = o33Var.f;
        List list2 = (List) df1.I(1, arrayListB);
        nn4 nn4Var = list2 != null ? (nn4) df1.H(list2) : null;
        List list3 = (List) df1.I(2, arrayListB);
        m33Var.a(nn4Var, list3 != null ? (nn4) df1.H(list3) : null, jn1.b(0, i, 0, 0, 13));
        List list4 = (List) df1.H(arrayListB);
        if (list4 == null) {
            list4 = kr2.U;
        }
        return o33.a(list4, i, fz3Var.W(o33Var.c), fz3Var.W(o33Var.e), o33Var.f);
    }

    @Override // defpackage.sn4
    public final int b(fz3 fz3Var, List list, int i) {
        ArrayList arrayListB = t58.b(fz3Var);
        o33 o33Var = this.a;
        m33 m33Var = o33Var.f;
        List list2 = (List) df1.I(1, arrayListB);
        nn4 nn4Var = list2 != null ? (nn4) df1.H(list2) : null;
        List list3 = (List) df1.I(2, arrayListB);
        m33Var.a(nn4Var, list3 != null ? (nn4) df1.H(list3) : null, jn1.b(0, 0, 0, i, 7));
        List list4 = (List) df1.H(arrayListB);
        if (list4 == null) {
            list4 = kr2.U;
        }
        int iW = fz3Var.W(o33Var.c);
        int size = list4.size();
        int i2 = 0;
        int iMax = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < size) {
            int iC0 = ((nn4) list4.get(i2)).c0(i) + iW;
            int i5 = i2 + 1;
            if (i5 - i3 == Integer.MAX_VALUE || i5 == list4.size()) {
                iMax = Math.max(iMax, (i4 + iC0) - iW);
                i3 = i2;
                i4 = 0;
            } else {
                i4 += iC0;
            }
            i2 = i5;
        }
        return iMax;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qv4) && oz3.d(this.a, ((qv4) obj).a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sn4
    public final un4 f(vn4 vn4Var, List list, long j) {
        nn4 nn4Var;
        nn4 nn4Var2;
        tl5 tl5Var;
        hx3 hx3Var;
        h33 h33Var;
        int i;
        int i2;
        char c;
        nn4 nn4Var3;
        hx3 hx3Var2;
        Integer num;
        hx3 hx3Var3;
        h33 h33Var2;
        int i3;
        Integer num2;
        long jA;
        long jA2;
        tl5 tl5VarE;
        ArrayList arrayListB = t58.b(vn4Var);
        final o33 o33Var = this.a;
        final m33 m33Var = o33Var.f;
        boolean zIsEmpty = arrayListB.isEmpty();
        lr2 lr2Var = lr2.U;
        final int i4 = 0;
        if (!zIsEmpty) {
            if (in1.g(j) != 0) {
                List list2 = (List) df1.F(arrayListB);
                if (list2.isEmpty()) {
                    return vn4Var.p0(0, 0, lr2Var, new an3(14));
                }
                final int i5 = 1;
                List list3 = (List) df1.I(1, arrayListB);
                nn4 nn4Var4 = list3 != null ? (nn4) df1.H(list3) : null;
                List list4 = (List) df1.I(2, arrayListB);
                nn4 nn4Var5 = list4 != null ? (nn4) df1.H(list4) : null;
                list2.size();
                m33Var.getClass();
                j74 j74Var = j74.U;
                long jE = a89.e(a89.c(10, a89.b(j, j74Var)));
                if (nn4Var4 != null) {
                    e0a.e(nn4Var4, o33Var, jE, new z83() { // from class: l33
                        @Override // defpackage.z83
                        public final Object n(Object obj) {
                            int iJ0;
                            int iJ1;
                            int i6 = i4;
                            mm7 mm7Var = mm7.a;
                            int iL0 = 0;
                            o33 o33Var2 = o33Var;
                            m33 m33Var2 = m33Var;
                            tl5 tl5Var2 = (tl5) obj;
                            switch (i6) {
                                case 0:
                                    if (tl5Var2 != null) {
                                        o33Var2.getClass();
                                        iL0 = tl5Var2.l0();
                                        iJ0 = tl5Var2.j0();
                                    } else {
                                        iJ0 = 0;
                                    }
                                    new hx3(hx3.a(iL0, iJ0));
                                    m33Var2.getClass();
                                    break;
                                default:
                                    if (tl5Var2 != null) {
                                        o33Var2.getClass();
                                        iL0 = tl5Var2.l0();
                                        iJ1 = tl5Var2.j0();
                                    } else {
                                        iJ1 = 0;
                                    }
                                    new hx3(hx3.a(iL0, iJ1));
                                    m33Var2.getClass();
                                    break;
                            }
                            return mm7Var;
                        }
                    });
                }
                if (nn4Var5 != null) {
                    e0a.e(nn4Var5, o33Var, jE, new z83() { // from class: l33
                        @Override // defpackage.z83
                        public final Object n(Object obj) {
                            int iJ0;
                            int iJ1;
                            int i6 = i5;
                            mm7 mm7Var = mm7.a;
                            int iL0 = 0;
                            o33 o33Var2 = o33Var;
                            m33 m33Var2 = m33Var;
                            tl5 tl5Var2 = (tl5) obj;
                            switch (i6) {
                                case 0:
                                    if (tl5Var2 != null) {
                                        o33Var2.getClass();
                                        iL0 = tl5Var2.l0();
                                        iJ0 = tl5Var2.j0();
                                    } else {
                                        iJ0 = 0;
                                    }
                                    new hx3(hx3.a(iL0, iJ0));
                                    m33Var2.getClass();
                                    break;
                                default:
                                    if (tl5Var2 != null) {
                                        o33Var2.getClass();
                                        iL0 = tl5Var2.l0();
                                        iJ1 = tl5Var2.j0();
                                    } else {
                                        iJ1 = 0;
                                    }
                                    new hx3(hx3.a(iL0, iJ1));
                                    m33Var2.getClass();
                                    break;
                            }
                            return mm7Var;
                        }
                    });
                }
                Iterator it = list2.iterator();
                float f = o33Var.c;
                float f2 = o33Var.e;
                long jB = a89.b(j, j74Var);
                m33 m33Var2 = o33Var.f;
                ty4 ty4Var = new ty4(new un4[16]);
                int iH = in1.h(jB);
                int iJ = in1.j(jB);
                int iG = in1.g(jB);
                lx4 lx4Var = kx3.a;
                lx4 lx4Var2 = new lx4();
                ArrayList arrayList = new ArrayList();
                int iCeil = (int) Math.ceil(vn4Var.C(f));
                int iCeil2 = (int) Math.ceil(vn4Var.C(f2));
                long jA3 = jn1.a(0, iH, 0, iG);
                long jE2 = a89.e(a89.c(14, jA3));
                if (it.hasNext()) {
                    try {
                        nn4Var = (nn4) it.next();
                    } catch (IndexOutOfBoundsException unused) {
                        nn4Var = null;
                    }
                    nn4Var2 = nn4Var;
                } else {
                    nn4Var2 = null;
                }
                if (nn4Var2 != null) {
                    if (ty9.e(ty9.d(nn4Var2)) == 0.0f) {
                        ty9.d(nn4Var2);
                        tl5VarE = nn4Var2.e(jE2);
                        jA2 = hx3.a(tl5VarE.l0(), tl5VarE.j0());
                    } else {
                        int iX = nn4Var2.X(Integer.MAX_VALUE);
                        jA2 = hx3.a(iX, nn4Var2.e0(iX));
                        tl5VarE = null;
                    }
                    hx3Var = new hx3(jA2);
                    tl5Var = tl5VarE;
                } else {
                    o33Var = o33Var;
                    tl5Var = null;
                    hx3Var = null;
                }
                tl5 tl5Var2 = tl5Var;
                Integer numValueOf = hx3Var != null ? Integer.valueOf((int) (hx3Var.a >> 32)) : null;
                Integer numValueOf2 = hx3Var != null ? Integer.valueOf((int) (hx3Var.a & 4294967295L)) : null;
                int[] iArr = new int[16];
                int[] iArr2 = new int[16];
                nn4 nn4Var6 = nn4Var2;
                mx4 mx4Var = new mx4();
                qs qsVar = new qs(m33Var2, jB, iCeil, iCeil2);
                hx3 hx3Var4 = hx3Var;
                h33 h33VarB = qsVar.b(it.hasNext(), 0, hx3.a(iH, iG), hx3Var4, 0, 0, 0, false, false);
                if (h33VarB.V) {
                    h33Var = h33VarB;
                    qsVar.a(h33Var, hx3Var4 != null, -1, 0, iH, 0);
                } else {
                    h33Var = h33VarB;
                }
                int i6 = iJ;
                int i7 = iG;
                int[] iArrCopyOf = iArr;
                tl5 tl5VarE2 = tl5Var2;
                nn4 nn4Var7 = nn4Var6;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int[] iArrCopyOf2 = iArr2;
                mx4 mx4Var2 = mx4Var;
                h33 h33Var3 = h33Var;
                int i14 = 0;
                int i15 = 0;
                int i16 = iH;
                while (!h33Var3.V && nn4Var7 != null) {
                    numValueOf.getClass();
                    int iIntValue = numValueOf.intValue();
                    numValueOf2.getClass();
                    int iIntValue2 = numValueOf2.intValue();
                    int i17 = i15;
                    int i18 = i10 + iIntValue;
                    int iMax = Math.max(i8, iIntValue2);
                    int i19 = i16 - iIntValue;
                    int i20 = i9 + 1;
                    m33Var2.getClass();
                    arrayList.add(nn4Var7);
                    lx4Var2.i(i9, tl5VarE2);
                    nn4Var7.l();
                    int i21 = i20 - i11;
                    if (it.hasNext()) {
                        try {
                            nn4Var3 = (nn4) it.next();
                        } catch (IndexOutOfBoundsException unused2) {
                            nn4Var3 = null;
                        }
                    } else {
                        nn4Var3 = null;
                    }
                    if (nn4Var3 != null) {
                        if (ty9.e(ty9.d(nn4Var3)) == 0.0f) {
                            ty9.d(nn4Var3);
                            tl5VarE2 = nn4Var3.e(jE2);
                            jA = hx3.a(tl5VarE2.l0(), tl5VarE2.j0());
                        } else {
                            int iX2 = nn4Var3.X(Integer.MAX_VALUE);
                            jA = hx3.a(iX2, nn4Var3.e0(iX2));
                            tl5VarE2 = null;
                        }
                        hx3Var2 = new hx3(jA);
                    } else {
                        jE2 = jE2;
                        tl5VarE2 = null;
                        hx3Var2 = null;
                    }
                    Integer numValueOf3 = hx3Var2 != null ? Integer.valueOf(((int) (hx3Var2.a >> 32)) + iCeil) : null;
                    Integer numValueOf4 = hx3Var2 != null ? Integer.valueOf((int) (hx3Var2.a & 4294967295L)) : null;
                    boolean zHasNext = it.hasNext();
                    int i22 = i12;
                    long jA4 = hx3.a(i19, i7);
                    if (hx3Var2 == null) {
                        num = numValueOf4;
                        hx3Var3 = null;
                    } else {
                        numValueOf3.getClass();
                        int iIntValue3 = numValueOf3.intValue();
                        numValueOf4.getClass();
                        num = numValueOf4;
                        hx3Var3 = new hx3(hx3.a(iIntValue3, num.intValue()));
                    }
                    h33 h33VarB2 = qsVar.b(zHasNext, i21, jA4, hx3Var3, i22, i13, iMax, false, false);
                    if (h33VarB2.U) {
                        int iMin = Math.min(Math.max(i6, i18), iH);
                        int i23 = i13 + iMax;
                        h33Var2 = h33VarB2;
                        qsVar.a(h33Var2, hx3Var2 != null, i22, i23, i19, i21);
                        int i24 = i17 + 1;
                        if (iArrCopyOf2.length < i24) {
                            iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, Math.max(i24, (iArrCopyOf2.length * 3) / 2));
                        }
                        iArrCopyOf2[i17] = iMax;
                        i15 = i17 + 1;
                        i7 = (i7 - i23) - iCeil2;
                        int i25 = i14 + 1;
                        if (iArrCopyOf.length < i25) {
                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, Math.max(i25, (iArrCopyOf.length * 3) / 2));
                        }
                        iArrCopyOf[i14] = i20;
                        i14++;
                        Integer numValueOf5 = numValueOf3 != null ? Integer.valueOf(numValueOf3.intValue() - iCeil) : null;
                        i12 = i22 + 1;
                        i13 = i23 + iCeil2;
                        i6 = iMin;
                        i11 = i20;
                        i16 = iH;
                        iMax = 0;
                        num2 = numValueOf5;
                        i3 = 0;
                    } else {
                        h33Var2 = h33VarB2;
                        i3 = i18;
                        num2 = numValueOf3;
                        i16 = i19;
                        i12 = i22;
                        i15 = i17;
                    }
                    i9 = i20;
                    numValueOf2 = num;
                    h33Var3 = h33Var2;
                    i8 = iMax;
                    nn4Var7 = nn4Var3;
                    i10 = i3;
                    numValueOf = num2;
                    jE2 = jE2;
                }
                int i26 = i15;
                int size = arrayList.size();
                tl5[] tl5VarArr = new tl5[size];
                for (int i27 = 0; i27 < size; i27++) {
                    tl5VarArr[i27] = lx4Var2.b(i27);
                }
                int[] iArr3 = new int[i14];
                int[] iArr4 = new int[i14];
                int iMax2 = i6;
                int i28 = 0;
                int i29 = 0;
                int i30 = 0;
                while (i29 < i14) {
                    int[] iArr5 = iArrCopyOf;
                    int i31 = iArr5[i29];
                    if (i29 < 0 || i29 >= (i2 = i26)) {
                        ev2.j("Index must be between 0 and size");
                        return null;
                    }
                    int iG2 = iArrCopyOf2[i29];
                    mx4 mx4Var3 = mx4Var2;
                    if (mx4Var3.c(i29)) {
                        c = 65535;
                    } else {
                        c = 65535;
                        iG2 = in1.g(jA3) == Integer.MAX_VALUE ? Integer.MAX_VALUE : in1.g(jA3) - i30;
                    }
                    int i32 = in1.i(jA3);
                    mx4Var2 = mx4Var3;
                    int i33 = iG2;
                    int iH2 = in1.h(jA3);
                    int i34 = i14;
                    ArrayList arrayList2 = arrayList;
                    int[] iArr6 = iArr3;
                    un4 un4VarC = vy9.c(o33Var, iMax2, i32, iH2, i33, iCeil, vn4Var, arrayList2, tl5VarArr, i28, i31, iArr6, i29);
                    int iC = un4VarC.c();
                    int iB = un4VarC.b();
                    iArr4[i29] = iB;
                    i30 += iB;
                    iMax2 = Math.max(iMax2, iC);
                    ty4Var.c(un4VarC);
                    i29++;
                    i28 = i31;
                    iArr3 = iArr6;
                    i14 = i34;
                    i26 = i2;
                    iArrCopyOf = iArr5;
                    arrayList = arrayList2;
                }
                int[] iArr7 = iArr3;
                o33 o33Var2 = o33Var;
                if (ty4Var.W == 0) {
                    iMax2 = 0;
                    i = 0;
                } else {
                    i = i30;
                }
                ms msVar = o33Var2.b;
                int iW = ((ty4Var.W - 1) * vn4Var.W(msVar.b())) + i;
                int i35 = in1.i(jB);
                int iG3 = in1.g(jB);
                if (iW < i35) {
                    iW = i35;
                }
                if (iW <= iG3) {
                    iG3 = iW;
                }
                msVar.m(vn4Var, iG3, iArr4, iArr7);
                int iJ2 = in1.j(jB);
                int iH3 = in1.h(jB);
                if (iMax2 < iJ2) {
                    iMax2 = iJ2;
                }
                if (iMax2 <= iH3) {
                    iH3 = iMax2;
                }
                return vn4Var.p0(iH3, iG3, lr2Var, new ip1(12, ty4Var));
            }
            m33Var.getClass();
        }
        return vn4Var.p0(0, 0, lr2Var, new an3(14));
    }

    @Override // defpackage.sn4
    public final int g(fz3 fz3Var, List list, int i) {
        ArrayList arrayListB = t58.b(fz3Var);
        o33 o33Var = this.a;
        m33 m33Var = o33Var.f;
        List list2 = (List) df1.I(1, arrayListB);
        nn4 nn4Var = list2 != null ? (nn4) df1.H(list2) : null;
        List list3 = (List) df1.I(2, arrayListB);
        m33Var.a(nn4Var, list3 != null ? (nn4) df1.H(list3) : null, jn1.b(0, i, 0, 0, 13));
        List list4 = (List) df1.H(arrayListB);
        if (list4 == null) {
            list4 = kr2.U;
        }
        return o33.a(list4, i, fz3Var.W(o33Var.c), fz3Var.W(o33Var.e), o33Var.f);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0228  */
    /* JADX WARN: Code duplicated, block: B:129:0x022c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x0218 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sn4
    public final int i(fz3 fz3Var, List list, int i) {
        int[] iArr;
        long jA;
        ArrayList arrayListB = t58.b(fz3Var);
        o33 o33Var = this.a;
        m33 m33Var = o33Var.f;
        int i2 = 1;
        List list2 = (List) df1.I(1, arrayListB);
        nn4 nn4Var = list2 != null ? (nn4) df1.H(list2) : null;
        List list3 = (List) df1.I(2, arrayListB);
        m33Var.a(nn4Var, list3 != null ? (nn4) df1.H(list3) : null, jn1.b(0, 0, 0, i, 7));
        List list4 = (List) df1.H(arrayListB);
        if (list4 == null) {
            list4 = kr2.U;
        }
        int iW = fz3Var.W(o33Var.c);
        int iW2 = fz3Var.W(o33Var.e);
        m33 m33Var2 = o33Var.f;
        long jA2 = hx3.a(0, 0);
        if (list4.isEmpty()) {
            return 0;
        }
        int size = list4.size();
        int[] iArr2 = new int[size];
        int size2 = list4.size();
        int[] iArr3 = new int[size2];
        int size3 = list4.size();
        for (int i3 = 0; i3 < size3; i3++) {
            nn4 nn4Var2 = (nn4) list4.get(i3);
            int iX = nn4Var2.X(i);
            iArr2[i3] = iX;
            iArr3[i3] = nn4Var2.e0(iX);
        }
        int i4 = Integer.MAX_VALUE;
        if (Integer.MAX_VALUE < list4.size()) {
            m33Var2.getClass();
        }
        if (Integer.MAX_VALUE >= list4.size()) {
            m33Var2.getClass();
        }
        int iMin = Math.min(Integer.MAX_VALUE, list4.size());
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += iArr2[i6];
        }
        int size4 = ((list4.size() - 1) * iW) + i5;
        if (size2 == 0) {
            e83.b();
            return 0;
        }
        int i7 = iArr3[0];
        int i8 = size2 - 1;
        int i9 = 0;
        if (1 <= i8) {
            int i10 = 1;
            while (true) {
                int i11 = iArr3[i10];
                if (i7 < i11) {
                    i7 = i11;
                }
                if (i10 == i8) {
                    break;
                }
                i10++;
            }
        }
        if (size == 0) {
            e83.b();
            return 0;
        }
        int i12 = iArr2[0];
        int i13 = size - 1;
        if (1 <= i13) {
            int i14 = 1;
            while (true) {
                int i15 = iArr2[i14];
                if (i12 < i15) {
                    i12 = i15;
                }
                if (i14 == i13) {
                    break;
                }
                i14++;
            }
        }
        int i16 = size4;
        while (i12 <= i16 && i7 != i) {
            int i17 = (i12 + i16) / 2;
            if (list4.isEmpty()) {
                iArr = iArr2;
            } else {
                int i18 = i9;
                qs qsVar = new qs(m33Var2, jn1.a(i18, i17, i18, i4), iW, iW2);
                nn4 nn4Var3 = (nn4) df1.I(i18, list4);
                int i19 = nn4Var3 != null ? iArr3[i18] : i18;
                int i20 = nn4Var3 != null ? iArr2[i18] : 0;
                iArr = iArr2;
                int i21 = 0;
                if (qsVar.b(list4.size() > i2 ? i2 : 0, 0, hx3.a(i17, Integer.MAX_VALUE), nn4Var3 == null ? null : new hx3(hx3.a(i20, i19)), 0, 0, 0, false, false).V) {
                    m33Var2.getClass();
                } else {
                    int size5 = list4.size();
                    jA2 = jA2;
                    int i22 = i17;
                    int i23 = i20;
                    int i24 = i19;
                    int i25 = 0;
                    int i26 = 0;
                    int i27 = 0;
                    int i28 = 0;
                    int i29 = 0;
                    while (true) {
                        if (i27 >= size5) {
                            list4 = list4;
                            break;
                        }
                        int i30 = i22 - i23;
                        i29 = i27 + 1;
                        int iMax = Math.max(i26, i24);
                        nn4 nn4Var4 = (nn4) df1.I(i29, list4);
                        i24 = nn4Var4 != null ? iArr3[i29] : 0;
                        i23 = nn4Var4 != null ? iArr[i29] + iW : 0;
                        list4 = list4;
                        int i31 = i29 - i28;
                        int i32 = i25;
                        h33 h33VarB = qsVar.b(i27 + 2 < list4.size(), i31, hx3.a(i30, Integer.MAX_VALUE), nn4Var4 == null ? null : new hx3(hx3.a(i23, i24)), i32, i21, iMax, false, false);
                        if (h33VarB.U) {
                            int i33 = iMax + iW2 + i21;
                            qsVar.a(h33VarB, nn4Var4 != null, i32, i33, i30, i31);
                            i23 -= iW;
                            i25 = i32 + 1;
                            if (h33VarB.V) {
                                i21 = i33;
                                break;
                            }
                            i22 = i17;
                            i28 = i29;
                            i21 = i33;
                            i26 = 0;
                        } else {
                            i25 = i32;
                            i26 = iMax;
                            i22 = i30;
                        }
                        i27 = i29;
                        list4 = list4;
                    }
                    jA = hx3.a(i21 - iW2, i29);
                }
                i7 = (int) (jA >> 32);
                int i34 = (int) (jA & 4294967295L);
                if (i7 <= i || i34 < iMin) {
                    i12 = i17 + 1;
                    if (i12 > i16) {
                        return i12;
                    }
                } else {
                    if (i7 >= i) {
                        return i17;
                    }
                    i16 = i17 - 1;
                }
                size4 = i17;
                iArr2 = iArr;
                jA2 = jA2;
                list4 = list4;
                i2 = 1;
                i4 = Integer.MAX_VALUE;
                i9 = 0;
            }
            jA = jA2;
            i7 = (int) (jA >> 32);
            int i35 = (int) (jA & 4294967295L);
            if (i7 <= i) {
                i12 = i17 + 1;
                if (i12 > i16) {
                    return i12;
                }
            } else {
                i12 = i17 + 1;
                if (i12 > i16) {
                    return i12;
                }
            }
            size4 = i17;
            iArr2 = iArr;
            jA2 = jA2;
            list4 = list4;
            i2 = 1;
            i4 = Integer.MAX_VALUE;
            i9 = 0;
        }
        return size4;
    }

    public final String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.a + ")";
    }
}

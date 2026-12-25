package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z09 implements ec2, p66, jr7, r76, pw6, eq7, wq1, pn3, py2, bs1, dm2 {
    public static final ev2 V = new ev2(12);
    public static final z09 W = new z09(2);
    public static final z09 X = new z09(3);
    public static final z09 Y = new z09(4);
    public static final z09 Z = new z09(5);
    public static final z09 a0 = new z09(6);
    public static final z09 b0 = new z09(7);
    public static final z09 c0 = new z09(8);
    public static final z09 d0 = new z09(9);
    public static z09 e0;
    public final /* synthetic */ int U;

    public z09(Context context, e83 e83Var) {
        this.U = 26;
        context.getClass();
        ViewConfiguration.get(context).getScaledTouchSlop();
        new GestureDetector(context, new d18(this));
    }

    public static final String b(ic0 ic0Var, ic0[] ic0VarArr, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        ic0 ic0Var2 = ay5.b;
        int iD = ic0Var.d();
        int i5 = 0;
        while (i5 < iD) {
            int i6 = (i5 + iD) / 2;
            while (i6 > -1 && ic0Var.i(i6) != 10) {
                i6--;
            }
            int i7 = i6 + 1;
            int i8 = 1;
            while (true) {
                i2 = i7 + i8;
                if (ic0Var.i(i2) == 10) {
                    break;
                }
                i8++;
            }
            int i9 = i2 - i7;
            int i10 = i;
            boolean z2 = false;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (z2) {
                    i3 = 46;
                    z = false;
                } else {
                    byte bI = ic0VarArr[i10].i(i11);
                    byte[] bArr = l18.a;
                    int i13 = bI & 255;
                    z = z2;
                    i3 = i13;
                }
                byte bI2 = ic0Var.i(i7 + i12);
                byte[] bArr2 = l18.a;
                i4 = i3 - (bI2 & 255);
                if (i4 != 0) {
                    break;
                }
                i12++;
                i11++;
                if (i12 == i9) {
                    break;
                }
                if (ic0VarArr[i10].d() != i11) {
                    z2 = z;
                } else {
                    if (i10 == ic0VarArr.length - 1) {
                        break;
                    }
                    i10++;
                    i11 = -1;
                    z2 = true;
                }
            }
            if (i4 >= 0) {
                if (i4 <= 0) {
                    int i14 = i9 - i12;
                    int iD2 = ic0VarArr[i10].d() - i11;
                    int length = ic0VarArr.length;
                    for (int i15 = i10 + 1; i15 < length; i15++) {
                        iD2 += ic0VarArr[i15].d();
                    }
                    if (iD2 >= i14) {
                        if (iD2 <= i14) {
                            return ic0Var.o(i7, i9 + i7).n(fa1.a);
                        }
                    }
                }
                i5 = i2 + 1;
            }
            iD = i6;
        }
        return null;
    }

    public static ArrayList f(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((cx5) obj) != cx5.W) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(ye1.r(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((cx5) obj2).U);
        }
        return arrayList2;
    }

    public static byte[] g(List list) {
        list.getClass();
        c90 c90Var = new c90();
        ArrayList arrayListF = f(list);
        int size = arrayListF.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListF.get(i);
            i++;
            String str = (String) obj;
            c90Var.b0(str.length());
            c90Var.u0(str);
        }
        return c90Var.F(c90Var.V);
    }

    public static y86 i(z09 z09Var, List list, int i, int i2) {
        char c;
        long j;
        int i3;
        List listF;
        float f;
        int i4 = i;
        long j2 = 4294967295L;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.5f)) << 32) | (((long) Float.floatToRawIntBits(0.5f)) & 4294967295L);
        boolean z = (i2 & 8) == 0;
        z09Var.getClass();
        int i5 = 2;
        float f2 = 360.0f;
        if (z) {
            pd4 pd4VarG = qz8.g();
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            c = ' ';
            int i6 = 0;
            while (i6 < size) {
                dn4 dn4Var = (dn4) list.get(i6);
                z09 z09Var2 = en4.a;
                long j3 = j2;
                long jG = p95.g(dn4Var.a, jFloatToRawIntBits);
                arrayList.add(Float.valueOf((((float) Math.atan2(Float.intBitsToFloat((int) (jG & j3)), Float.intBitsToFloat((int) (jG >> 32)))) * 180.0f) / 3.1415927f));
                i6++;
                j2 = j3;
            }
            j = j2;
            float f3 = 3.1415927f;
            ArrayList arrayList2 = new ArrayList(list.size());
            int size2 = list.size();
            for (int i7 = 0; i7 < size2; i7++) {
                arrayList2.add(Float.valueOf(p95.d(p95.g(((dn4) list.get(i7)).a, jFloatToRawIntBits))));
            }
            int i8 = i4 * 2;
            float f4 = 360.0f / i8;
            int i9 = 0;
            while (i9 < i8) {
                Iterator it = qz8.h(list).iterator();
                while (((nx3) it).X) {
                    int iNextInt = ((m91) it).nextInt();
                    int i10 = i9 % 2;
                    if (i10 != 0) {
                        iNextInt = (list.size() - 1) - iNextInt;
                    }
                    if (iNextInt > 0 || i10 == 0) {
                        z09 z09Var3 = en4.a;
                        f = f3;
                        double dFloatValue = (((i9 * f4) + (i10 == 0 ? ((Number) arrayList.get(iNextInt)).floatValue() : (((Number) arrayList.get(0)).floatValue() * 2.0f) + (f4 - ((Number) arrayList.get(iNextInt)).floatValue()))) / f2) * 2.0f * f;
                        pd4VarG.add(new dn4(p95.h(p95.i(((Number) arrayList2.get(iNextInt)).floatValue(), (((long) Float.floatToRawIntBits((float) Math.sin(dFloatValue))) & j) | (((long) Float.floatToRawIntBits((float) Math.cos(dFloatValue))) << 32)), jFloatToRawIntBits), ((dn4) list.get(iNextInt)).b));
                    } else {
                        f = f3;
                    }
                    it = it;
                    i5 = i5;
                    f2 = f2;
                    f3 = f;
                    arrayList = arrayList;
                }
                i9++;
                f3 = f3;
            }
            i3 = i5;
            listF = qz8.f(pd4VarG);
        } else {
            c = ' ';
            j = 4294967295L;
            i3 = 2;
            int size3 = list.size();
            ox3 ox3VarI = xu9.i(0, size3 * i4);
            ArrayList arrayList3 = new ArrayList(ye1.r(ox3VarI, 10));
            Iterator it2 = ox3VarI.iterator();
            while (((nx3) it2).X) {
                int iNextInt2 = ((m91) it2).nextInt();
                z09 z09Var4 = en4.a;
                int i11 = iNextInt2 % size3;
                long jG2 = p95.g(((dn4) list.get(i11)).a, jFloatToRawIntBits);
                int i12 = (int) (jG2 >> 32);
                int i13 = i3;
                double d = ((((iNextInt2 / size3) * 360.0f) / i4) / 360.0f) * 2.0f * 3.1415927f;
                int i14 = (int) (jG2 & 4294967295L);
                arrayList3.add(new dn4(p95.h((((long) Float.floatToRawIntBits((Float.intBitsToFloat(i14) * ((float) Math.cos(d))) + (Float.intBitsToFloat(i12) * ((float) Math.sin(d))))) & 4294967295L) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat(i12) * ((float) Math.cos(d))) - (Float.intBitsToFloat(i14) * ((float) Math.sin(d))))) << 32), jFloatToRawIntBits), ((dn4) list.get(i11)).b));
                i4 = i;
                size3 = size3;
                i3 = i13;
            }
            listF = arrayList3;
        }
        int i15 = i3;
        int size4 = listF.size() * 2;
        float[] fArr = new float[size4];
        for (int i16 = 0; i16 < size4; i16++) {
            long j4 = ((dn4) listF.get(i16 / 2)).a;
            fArr[i16] = Float.intBitsToFloat((int) (i16 % 2 == 0 ? j4 >> c : j4 & j));
        }
        pd4 pd4VarG2 = qz8.g();
        Iterator it3 = listF.iterator();
        while (it3.hasNext()) {
            pd4VarG2.add(((dn4) it3.next()).b);
        }
        return ry9.c(fArr, qz8.f(pd4VarG2), Float.intBitsToFloat((int) (jFloatToRawIntBits >> c)), Float.intBitsToFloat((int) (jFloatToRawIntBits & j)), i15);
    }

    public static y86 l() {
        y86 y86Var = en4.v;
        if (y86Var != null) {
            return y86Var;
        }
        y86 y86VarB = c3a.g(f3a.d(9, 0.0f, 0.8f, en4.d, null, 242), en4.g).b();
        en4.v = y86VarB;
        return y86VarB;
    }

    public static y86 r() {
        y86 y86Var = en4.t;
        if (y86Var != null) {
            return y86Var;
        }
        y86 y86VarB = f3a.d(8, 0.0f, 0.8f, en4.b, null, 242).b();
        en4.t = y86VarB;
        return y86VarB;
    }

    public static final /* synthetic */ boolean s(ArrayList arrayList, String str, boolean z) {
        if (arrayList.contains(str)) {
            return true;
        }
        return z && !arrayList.isEmpty();
    }

    @Override // defpackage.py2
    public boolean a(jm6 jm6Var) {
        return false;
    }

    @Override // defpackage.pw6
    public boolean c(Object obj, Object obj2) {
        return oz3.d(obj, obj2);
    }

    @Override // defpackage.dm2
    public int d(Context context, String str, boolean z) {
        return gm2.d(context, str, z);
    }

    @Override // defpackage.dm2
    public int e(Context context, String str) {
        return gm2.a(context, str);
    }

    @Override // defpackage.pn3
    public pu getKey() {
        return z92.c;
    }

    @Override // defpackage.pn3
    public void h(Object obj, cn3 cn3Var) {
        z92 z92Var = (z92) obj;
        z92Var.getClass();
        cn3Var.getClass();
        cn3Var.X.f(ho3.j, new n5(z92Var, (rp1) null, 5));
    }

    public y86 j() {
        y86 y86Var = en4.x;
        if (y86Var != null) {
            return y86Var;
        }
        y86 y86VarB = i(this, qz8.l(new dn4((((long) Float.floatToRawIntBits(0.5f)) << 32) | (((long) Float.floatToRawIntBits(0.074f)) & 4294967295L)), new dn4((((long) Float.floatToRawIntBits(0.725f)) << 32) | (((long) Float.floatToRawIntBits(-0.099f)) & 4294967295L), new oq1(2, 0.476f))), 4, 4).b();
        en4.x = y86VarB;
        return y86VarB;
    }

    public y86 k() {
        y86 y86Var = en4.u;
        if (y86Var != null) {
            return y86Var;
        }
        y86 y86VarB = i(this, qz8.l(new dn4((((long) Float.floatToRawIntBits(1.237f)) << 32) | (((long) Float.floatToRawIntBits(1.236f)) & 4294967295L), new oq1(2, 0.258f)), new dn4((((long) Float.floatToRawIntBits(0.5f)) << 32) | (((long) Float.floatToRawIntBits(0.918f)) & 4294967295L), new oq1(2, 0.233f))), 4, 12).b();
        en4.u = y86VarB;
        return y86VarB;
    }

    public y86 m() {
        y86 y86Var = en4.r;
        if (y86Var != null) {
            return y86Var;
        }
        y86 y86VarB = i(this, qz8.l(new dn4((((long) Float.floatToRawIntBits(0.5f)) << 32) | (((long) Float.floatToRawIntBits(-0.009f)) & 4294967295L), new oq1(2, 0.172f)), new dn4((((long) Float.floatToRawIntBits(1.03f)) << 32) | (((long) Float.floatToRawIntBits(0.365f)) & 4294967295L), new oq1(2, 0.164f)), new dn4((((long) Float.floatToRawIntBits(0.97f)) & 4294967295L) | (Float.floatToRawIntBits(0.828f) << 32), new oq1(2, 0.169f))), 1, 4).b();
        en4.r = y86VarB;
        return y86VarB;
    }

    @Override // defpackage.jr7
    public Object n(u24 u24Var, float f) {
        return a34.b(u24Var, f);
    }

    @Override // defpackage.pn3
    public Object o(z83 z83Var) {
        return new z92(z83Var);
    }

    public y86 p() {
        y86 y86Var = en4.o;
        if (y86Var != null) {
            return y86Var;
        }
        y86 y86VarB = i(this, qz8.l(new dn4((((long) Float.floatToRawIntBits(0.961f)) << 32) | (((long) Float.floatToRawIntBits(0.039f)) & 4294967295L), new oq1(2, 0.426f)), new dn4((((long) Float.floatToRawIntBits(1.001f)) << 32) | (((long) Float.floatToRawIntBits(0.428f)) & 4294967295L)), new dn4((((long) Float.floatToRawIntBits(1.0f)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(0.609f))), new oq1(2, 1.0f))), 2, 4).b();
        en4.o = y86VarB;
        return y86VarB;
    }

    public y86 q() {
        y86 y86Var = en4.A;
        if (y86Var != null) {
            return y86Var;
        }
        y86 y86VarB = i(this, qz8.l(new dn4((((long) Float.floatToRawIntBits(0.193f)) << 32) | (((long) Float.floatToRawIntBits(0.277f)) & 4294967295L), new oq1(2, 0.053f)), new dn4((((long) Float.floatToRawIntBits(0.176f)) << 32) | (((long) Float.floatToRawIntBits(0.055f)) & 4294967295L), new oq1(2, 0.053f))), 10, 12).b();
        en4.A = y86VarB;
        return y86VarB;
    }

    public String toString() {
        switch (this.U) {
            case 7:
                return "StructuralEqualityPolicy";
            case 13:
                return "CompositionErrorContext";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ z09(int i) {
        this.U = i;
    }
}

package com.pryshedko.mtisland.model.room;

import android.content.Context;
import defpackage.c60;
import defpackage.c86;
import defpackage.cv6;
import defpackage.df1;
import defpackage.dv6;
import defpackage.e53;
import defpackage.ev2;
import defpackage.f89;
import defpackage.ft2;
import defpackage.fy9;
import defpackage.hr1;
import defpackage.i0;
import defpackage.iq7;
import defpackage.j21;
import defpackage.k21;
import defpackage.k6a;
import defpackage.kj4;
import defpackage.lj4;
import defpackage.mj4;
import defpackage.mm7;
import defpackage.mr6;
import defpackage.n;
import defpackage.nr6;
import defpackage.qr6;
import defpackage.sp1;
import defpackage.t41;
import defpackage.x31;
import defpackage.xn7;
import defpackage.y45;
import defpackage.y65;
import defpackage.ye1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class MIRepository extends c86 {
    public static final kj4 A;
    public static final kj4 B;
    public static final kj4 C;
    public static final kj4 D;
    public static final kj4 E;
    public static final kj4 F;
    public static final kj4 G;
    public static final kj4 H;
    public static final kj4 I;
    public static final kj4 J;
    public static final kj4 K;
    public static final kj4 L;
    public static final kj4 M;
    public static final kj4 N;
    public static final kj4 O;
    public static final kj4 P;
    public static final kj4 Q;
    public static final kj4 R;
    public static final kj4 S;
    public static final kj4 T;
    public static final kj4 U;
    public static final kj4 V;
    public static final kj4 s;
    public static final kj4 t;
    public static final kj4 u;
    public static final kj4 v;
    public static final kj4 w;
    public static final kj4 x;
    public static final kj4 y;
    public static final kj4 z;
    public static final lj4 l = new lj4(3, 4, 0);
    public static final lj4 m = new lj4(4, 5, 9);
    public static final lj4 n = new lj4(5, 6, 10);
    public static final lj4 o = new lj4(6, 7, 11);
    public static final lj4 p = new lj4(7, 8, 12);
    public static final lj4 q = new lj4(8, 9, 13);
    public static final lj4 r = new lj4(9, 10, 14);
    public static final lj4 W = new lj4(40, 41, 1);
    public static final lj4 X = new lj4(41, 42, 2);
    public static final lj4 Y = new lj4(42, 43, 3);
    public static final lj4 Z = new lj4(43, 44, 4);
    public static final lj4 a0 = new lj4(44, 45, 5);
    public static final lj4 b0 = new lj4(45, 46, 6);
    public static final lj4 c0 = new lj4(47, 48, 8);
    public static final lj4 d0 = new lj4(46, 47, 7);

    static {
        int i = 11;
        s = new kj4(10, i, 0);
        int i2 = 12;
        t = new kj4(i, i2, 1);
        int i3 = 13;
        u = new kj4(i2, i3, 2);
        int i4 = 14;
        v = new kj4(i3, i4, 3);
        int i5 = 15;
        w = new kj4(i4, i5, 4);
        int i6 = 16;
        x = new kj4(i5, i6, 5);
        int i7 = 17;
        y = new kj4(i6, i7, 6);
        int i8 = 18;
        z = new kj4(i7, i8, 7);
        int i9 = 19;
        A = new kj4(i8, i9, 8);
        int i10 = 20;
        B = new kj4(i9, i10, 9);
        int i11 = 21;
        C = new kj4(i10, i11, 10);
        int i12 = 22;
        D = new kj4(i11, i12, 11);
        int i13 = 23;
        E = new kj4(i12, i13, 12);
        int i14 = 24;
        F = new kj4(i13, i14, 13);
        int i15 = 25;
        G = new kj4(i14, i15, 14);
        int i16 = 26;
        H = new kj4(i15, i16, 15);
        int i17 = 27;
        I = new kj4(i16, i17, 16);
        int i18 = 28;
        J = new kj4(i17, i18, 17);
        int i19 = 29;
        K = new kj4(i18, i19, 18);
        int i20 = 30;
        L = new kj4(i19, i20, 19);
        int i21 = 31;
        M = new kj4(i20, i21, 20);
        int i22 = 32;
        N = new kj4(i21, i22, 21);
        int i23 = 33;
        O = new kj4(i22, i23, 22);
        int i24 = 34;
        P = new kj4(i23, i24, 23);
        int i25 = 35;
        Q = new kj4(i24, i25, 24);
        int i26 = 36;
        R = new kj4(i25, i26, 25);
        int i27 = 37;
        S = new kj4(i26, i27, 26);
        int i28 = 38;
        T = new kj4(i27, i28, 27);
        int i29 = 39;
        U = new kj4(i28, i29, 28);
        V = new kj4(i29, 40, 29);
    }

    public static mr6 l(long j, long j2, String str) {
        return new mr6(j2, j, nr6.U, str, null, null, 67092468);
    }

    public abstract t41 m();

    public abstract y45 n();

    public abstract y65 o();

    public abstract qr6 p();

    public abstract xn7 q();

    public abstract iq7 r();

    /* JADX WARN: Code duplicated, block: B:101:0x030f  */
    /* JADX WARN: Code duplicated, block: B:102:0x0317  */
    /* JADX WARN: Code duplicated, block: B:147:0x0324 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x0324 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x01d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x0274 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x025b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x0383 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x035d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0125  */
    /* JADX WARN: Code duplicated, block: B:48:0x0131  */
    /* JADX WARN: Code duplicated, block: B:50:0x0134  */
    /* JADX WARN: Code duplicated, block: B:52:0x0137  */
    /* JADX WARN: Code duplicated, block: B:54:0x013a  */
    /* JADX WARN: Code duplicated, block: B:56:0x013e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0142  */
    /* JADX WARN: Code duplicated, block: B:59:0x0145  */
    /* JADX WARN: Code duplicated, block: B:61:0x014a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0161  */
    /* JADX WARN: Code duplicated, block: B:63:0x0178  */
    /* JADX WARN: Code duplicated, block: B:64:0x018f  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:71:0x01be  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:77:0x01de  */
    /* JADX WARN: Code duplicated, block: B:79:0x0240  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x024c  */
    /* JADX WARN: Code duplicated, block: B:82:0x024e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0261  */
    /* JADX WARN: Code duplicated, block: B:89:0x0278  */
    /* JADX WARN: Code duplicated, block: B:90:0x027d  */
    /* JADX WARN: Code duplicated, block: B:92:0x029b  */
    /* JADX WARN: Code duplicated, block: B:93:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:94:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:95:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:97:0x0301  */
    /* JADX WARN: Code duplicated, block: B:99:0x0307  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v15 */
    public final Object s(Context context, sp1 sp1Var) {
        mj4 mj4Var;
        MIRepository mIRepository;
        List list;
        Context context2;
        Object obj;
        k21 k21Var;
        boolean z2;
        int iOrdinal;
        j21 j21Var;
        k21 k21Var2;
        Iterator it;
        Integer num;
        Integer num2;
        int iIntValue;
        Iterator it2;
        Integer num3;
        Integer num4;
        int iIntValue2;
        if (sp1Var instanceof mj4) {
            mj4Var = (mj4) sp1Var;
            int i = mj4Var.b0;
            if ((i & Integer.MIN_VALUE) != 0) {
                mj4Var.b0 = i - Integer.MIN_VALUE;
                mIRepository = this;
            } else {
                mIRepository = this;
                mj4Var = new mj4(mIRepository, sp1Var);
            }
        } else {
            mIRepository = this;
            mj4Var = new mj4(mIRepository, sp1Var);
        }
        Object obj2 = mj4Var.Z;
        int i2 = mj4Var.b0;
        int i3 = 22;
        mm7 mm7Var = mm7.a;
        k21 k21Var3 = null;
        boolean z3 = false;
        boolean z4 = true;
        if (i2 == 0) {
            fy9.e(obj2);
            t41 t41VarM = mIRepository.m();
            list = (List) f89.g(t41VarM.a, true, false, new c60(t41VarM, i3, z3));
            if (list.isEmpty()) {
                context2 = context;
                mj4Var.X = context2;
                mj4Var.Y = list;
                mj4Var.b0 = 1;
                try {
                    long jA0 = mIRepository.m().a0(new k21(6, x31.W, j21.V, null, null, null, null, -65551, -1, -1, 32767));
                    mIRepository.p().c(l(jA0, 0L, "com.pryshedko.mtisland"));
                    mIRepository.p().c(l(jA0, 1L, "com.android.vending"));
                    mIRepository.p().c(l(jA0, 2L, "com.android.chrome"));
                    mIRepository.p().c(l(jA0, 3L, "com.google.android.youtube"));
                } catch (Throwable unused) {
                }
                hr1 hr1Var = hr1.U;
                if (mm7Var == hr1Var) {
                    return hr1Var;
                }
            } else {
                context2 = context;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = mj4Var.Y;
            Context context3 = mj4Var.X;
            fy9.e(obj2);
            context2 = context3;
        }
        ArrayList arrayList = new ArrayList();
        ft2 ft2Var = x31.n0;
        ArrayList arrayList2 = new ArrayList();
        ft2Var.getClass();
        i0 i0Var = new i0(0, ft2Var);
        while (i0Var.hasNext()) {
            Object next = i0Var.next();
            if (((x31) next).U) {
                arrayList2.add(next);
            }
        }
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            x31 x31Var = (x31) obj3;
            if (list == null || !list.isEmpty()) {
                Iterator it3 = list.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        if (x31Var != x31.k0 || x31Var == x31.l0) {
                            arrayList.add(x31Var);
                        }
                        iOrdinal = x31Var.ordinal();
                        j21Var = j21.U;
                        if (iOrdinal != 2) {
                            z2 = z4;
                            k21Var2 = new k21(0, x31Var, j21Var, null, null, null, null, -75497487, -241, -1, 32767);
                        } else if (iOrdinal != 3) {
                            z2 = z4;
                            k21Var2 = new k21(1, x31Var, j21Var, dv6.W, cv6.X, null, null, -63, -49, -1, 32767);
                        } else if (iOrdinal != 4) {
                            z2 = z4;
                            k21Var2 = new k21(2, x31Var, j21Var, dv6.U, cv6.b0, null, null, -63, -49, -1, 32767);
                        } else if (iOrdinal != 5) {
                            z2 = z4;
                            k21Var2 = new k21(3, x31Var, j21Var, null, null, null, null, -15, -49, -1, 32255);
                        } else if (iOrdinal != 14) {
                            z2 = z4;
                            it = list.iterator();
                            if (it.hasNext()) {
                                num = new Integer(((k21) it.next()).b);
                                while (it.hasNext()) {
                                    num2 = new Integer(((k21) it.next()).b);
                                    if (num.compareTo(num2) < 0) {
                                        num = num2;
                                    }
                                }
                            } else {
                                num = null;
                            }
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            k21Var2 = new k21(Math.max(7, iIntValue + 1), x31Var, j21Var, null, null, null, null, -15, -49, -1, 32767);
                        } else if (iOrdinal != 15) {
                            switch (iOrdinal) {
                                case 9:
                                    k21Var2 = new k21(6, x31Var, j21Var, null, null, null, null, -15, -49, -1, 32767);
                                    break;
                                case 10:
                                    k21Var2 = new k21(4, x31Var, j21Var, null, null, null, null, -15, -49, -1, 32767);
                                    break;
                                case 11:
                                    k21Var2 = new k21(5, x31Var, j21Var, null, null, null, null, -15, -49, -1, 32767);
                                    break;
                                default:
                                    k21Var2 = k21Var3;
                                    break;
                            }
                            z2 = z4;
                        } else {
                            k21 k21Var4 = (k21) k21.j1.getValue();
                            it2 = list.iterator();
                            if (it2.hasNext()) {
                                num3 = new Integer(((k21) it2.next()).b);
                                while (it2.hasNext()) {
                                    boolean z5 = z4;
                                    num4 = new Integer(((k21) it2.next()).b);
                                    if (num3.compareTo(num4) < 0) {
                                        num3 = num4;
                                    }
                                    z4 = z5;
                                    num3 = num3;
                                }
                            } else {
                                num3 = k21Var3;
                            }
                            z2 = z4;
                            if (num3 != 0) {
                                iIntValue2 = num3.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            k21Var2 = k21.a(k21Var4, Math.max(8, iIntValue2 + 2), x31Var, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, null, 0L, 0L, null, null, null, null, null, -15, -49, -1, 32767);
                        }
                        if (k21Var2 == null) {
                            if (k21Var2.c == x31.Z) {
                                new Long(mIRepository.m().a0(k21Var2));
                            } else if (k6a.c0.s(context2)) {
                                mIRepository.m().a0(k21Var2);
                            }
                        }
                    } else if (((k21) it3.next()).c == x31Var) {
                        z2 = z4;
                    }
                }
            } else {
                if (x31Var != x31.k0) {
                    arrayList.add(x31Var);
                } else {
                    arrayList.add(x31Var);
                }
                iOrdinal = x31Var.ordinal();
                j21Var = j21.U;
                if (iOrdinal != 2) {
                    z2 = z4;
                    k21Var2 = new k21(0, x31Var, j21Var, null, null, null, null, -75497487, -241, -1, 32767);
                } else if (iOrdinal != 3) {
                    z2 = z4;
                    k21Var2 = new k21(1, x31Var, j21Var, dv6.W, cv6.X, null, null, -63, -49, -1, 32767);
                } else if (iOrdinal != 4) {
                    z2 = z4;
                    k21Var2 = new k21(2, x31Var, j21Var, dv6.U, cv6.b0, null, null, -63, -49, -1, 32767);
                } else if (iOrdinal != 5) {
                    z2 = z4;
                    k21Var2 = new k21(3, x31Var, j21Var, null, null, null, null, -15, -49, -1, 32255);
                } else if (iOrdinal != 14) {
                    z2 = z4;
                    it = list.iterator();
                    if (it.hasNext()) {
                        num = null;
                    } else {
                        num = new Integer(((k21) it.next()).b);
                        while (it.hasNext()) {
                            num2 = new Integer(((k21) it.next()).b);
                            if (num.compareTo(num2) < 0) {
                                num = num2;
                            }
                        }
                    }
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    k21Var2 = new k21(Math.max(7, iIntValue + 1), x31Var, j21Var, null, null, null, null, -15, -49, -1, 32767);
                } else if (iOrdinal != 15) {
                    switch (iOrdinal) {
                        case 9:
                            k21Var2 = new k21(6, x31Var, j21Var, null, null, null, null, -15, -49, -1, 32767);
                            break;
                        case 10:
                            k21Var2 = new k21(4, x31Var, j21Var, null, null, null, null, -15, -49, -1, 32767);
                            break;
                        case 11:
                            k21Var2 = new k21(5, x31Var, j21Var, null, null, null, null, -15, -49, -1, 32767);
                            break;
                        default:
                            k21Var2 = k21Var3;
                            break;
                    }
                    z2 = z4;
                } else {
                    k21 k21Var5 = (k21) k21.j1.getValue();
                    it2 = list.iterator();
                    if (it2.hasNext()) {
                        num3 = k21Var3;
                    } else {
                        num3 = new Integer(((k21) it2.next()).b);
                        while (it2.hasNext()) {
                            boolean z6 = z4;
                            num4 = new Integer(((k21) it2.next()).b);
                            if (num3.compareTo(num4) < 0) {
                                num3 = num4;
                            }
                            z4 = z6;
                            num3 = num3;
                        }
                    }
                    z2 = z4;
                    if (num3 != 0) {
                        iIntValue2 = num3.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    k21Var2 = k21.a(k21Var5, Math.max(8, iIntValue2 + 2), x31Var, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, null, 0L, 0L, null, null, null, null, null, -15, -49, -1, 32767);
                }
                if (k21Var2 == null) {
                    if (k21Var2.c == x31.Z) {
                        new Long(mIRepository.m().a0(k21Var2));
                    } else if (k6a.c0.s(context2)) {
                        mIRepository.m().a0(k21Var2);
                    }
                }
            }
            z4 = z2;
            k21Var3 = null;
        }
        boolean z7 = z4;
        if (!arrayList.isEmpty()) {
            try {
                t41 t41VarM2 = mIRepository.m();
                ArrayList arrayListO0 = df1.o0(df1.g0((List) f89.g(t41VarM2.a, z7, false, new c60(t41VarM2, i3, z3)), new e53(26)));
                ArrayList arrayList3 = new ArrayList();
                int size2 = arrayList.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj4 = arrayList.get(i5);
                    i5++;
                    x31 x31Var2 = (x31) obj4;
                    int size3 = arrayListO0.size();
                    int i6 = 0;
                    do {
                        if (i6 < size3) {
                            obj = arrayListO0.get(i6);
                            i6++;
                        } else {
                            obj = null;
                        }
                        k21Var = (k21) obj;
                        if (k21Var != null) {
                            arrayList3.add(k21Var);
                        }
                    } while (((k21) obj).c != x31Var2);
                    k21Var = (k21) obj;
                    if (k21Var != null) {
                        arrayList3.add(k21Var);
                    }
                }
                arrayListO0.removeAll(arrayList3);
                int size4 = arrayListO0.size();
                int i7 = 0;
                int i8 = 0;
                while (true) {
                    if (i8 < size4) {
                        Object obj5 = arrayListO0.get(i8);
                        i8++;
                        if (((k21) obj5).c != x31.f0) {
                            i7++;
                        }
                    } else {
                        i7 = -1;
                    }
                }
                if (i7 >= 0) {
                    arrayListO0.addAll(i7, arrayList3);
                    t41 t41VarM3 = mIRepository.m();
                    ArrayList arrayList4 = new ArrayList(ye1.r(arrayListO0, 10));
                    int size5 = arrayListO0.size();
                    int i9 = 0;
                    while (i9 < size5) {
                        Object obj6 = arrayListO0.get(i9);
                        i9++;
                        arrayList4.add(new Long(((k21) obj6).a));
                    }
                    t41VarM3.getClass();
                    f89.g(t41VarM3.a, false, true, new n(27, t41VarM3, arrayList4));
                }
            } catch (Throwable th) {
                fy9.c(th);
            }
        }
        return mm7Var;
    }
}

package defpackage;

import android.content.ClipData;
import android.graphics.Path;
import android.os.Parcel;
import android.text.Annotation;
import android.text.SpannableString;
import android.util.Base64;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class do8 {
    public static final ij1 a = new ij1(-1115535128, false, new lj1(8));

    public static final void a(int i, ra3 ra3Var, q05 q05Var, m85 m85Var) {
        m16 m16VarT;
        us4 us4Var;
        int i2;
        rt0 rt0Var;
        Object obj;
        oy4 oy4Var;
        m85 m85Var2 = m85Var;
        q05Var.getClass();
        ra3Var.c0(1350667996);
        int i3 = (ra3Var.h(m85Var2) ? 4 : 2) | i | (ra3Var.h(q05Var) ? 32 : 16);
        int i4 = 0;
        int i5 = 1;
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            rt0 rt0Var2 = (rt0) a5a.c(m85Var2.p, ra3Var).getValue();
            if (rt0Var2 == null) {
                m16VarT = ra3Var.t();
                if (m16VarT == null) {
                    return;
                } else {
                    us4Var = new us4(m85Var2, q05Var, i, i4);
                }
            } else {
                oy4 oy4VarC = a5a.c(m85Var2.q, ra3Var);
                pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
                boolean zF = m85Var2.f();
                long jE = rt0Var2.e(true, zF, pg1Var, null);
                long jE2 = rt0Var2.e(false, zF, pg1Var, null);
                int i6 = i3 & 14;
                boolean zH = ra3Var.h(q05Var) | (i6 == 4 || ra3Var.h(m85Var2));
                Object objO = ra3Var.O();
                Object obj2 = wk1.a;
                if (zH || objO == obj2) {
                    objO = new zy2(21, q05Var, m85Var2);
                    ra3Var.k0(objO);
                }
                xq7.c((x83) objO, ra3Var, 0);
                float f = gn1.a;
                ij1 ij1VarC = i29.c(665618455, new ys4(zF, m85Var2), ra3Var);
                Object obj3 = obj2;
                ij1 ij1VarC2 = i29.c(-669755274, new i8(rt0Var2, zF, m85Var2, jE, jE2), ra3Var);
                boolean zH2 = (i6 == 4 || ra3Var.h(m85Var2)) | ra3Var.h(rt0Var2) | ra3Var.f(oy4VarC) | ra3Var.g(zF) | ra3Var.e(jE) | ra3Var.e(jE2) | ra3Var.h(pg1Var);
                Object objO2 = ra3Var.O();
                if (zH2) {
                    i2 = 1;
                    rt0Var = rt0Var2;
                    m85Var2 = m85Var2;
                    obj = obj3;
                    Object fp2Var = new fp2(m85Var2, rt0Var, zF, jE, jE2, pg1Var, oy4VarC);
                    oy4Var = oy4VarC;
                    ra3Var.k0(fp2Var);
                    objO2 = fp2Var;
                } else if (objO2 == obj3) {
                    obj3 = obj3;
                    i2 = 1;
                    rt0Var = rt0Var2;
                    m85Var2 = m85Var2;
                    obj = obj3;
                    Object fp2Var2 = new fp2(m85Var2, rt0Var, zF, jE, jE2, pg1Var, oy4VarC);
                    oy4Var = oy4VarC;
                    ra3Var.k0(fp2Var2);
                    objO2 = fp2Var2;
                } else {
                    m85Var2 = m85Var2;
                    oy4Var = oy4VarC;
                    rt0Var = rt0Var2;
                    obj = obj3;
                    i2 = 1;
                }
                z83 z83Var = (z83) objO2;
                boolean z = rt0Var.m;
                int i7 = (i6 == 4 || ra3Var.h(m85Var2)) ? i2 : 0;
                Object objO3 = ra3Var.O();
                if (i7 != 0 || objO3 == obj) {
                    objO3 = new t21(m85Var2, 5);
                    ra3Var.k0(objO3);
                }
                i5 = i2;
                gf5.c(iu4.b, ij1VarC, ij1VarC2, z83Var, z, (x83) objO3, i29.c(-1716282894, new r21(m85Var2, 3), ra3Var), i29.c(1243310673, new e8(26, rt0Var, m85Var2, oy4Var), ra3Var), ra3Var, 113249670, 0);
            }
            m16VarT.d = us4Var;
        }
        ra3Var.U();
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            us4Var = new us4(m85Var2, q05Var, i, i5);
            m16VarT.d = us4Var;
        }
    }

    public static final void b(rt0 rt0Var, final boolean z, final boolean z2, final long j, final long j2, m85 m85Var, ra3 ra3Var, final int i) {
        rt0 rt0Var2;
        final m85 m85Var2 = m85Var;
        ra3Var.c0(-960470969);
        int i2 = i | (ra3Var.f(rt0Var) ? 32 : 16) | (ra3Var.g(z) ? 256 : 128) | (ra3Var.g(z2) ? 2048 : 1024) | (ra3Var.e(j) ? 16384 : 8192) | (ra3Var.e(j2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var.h(m85Var2) ? 1048576 : 524288);
        if (ra3Var.R(i2 & 1, (599187 & i2) != 599186)) {
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = ro3.f();
                ra3Var.k0(objO);
            }
            eh6 eh6Var = (eh6) objO;
            xr0 xr0Var = rt0Var.D;
            int iOrdinal = xr0Var.ordinal();
            int i3 = i2 & 3670016;
            boolean z3 = i3 == 1048576 || ra3Var.h(m85Var2);
            Object objO2 = ra3Var.O();
            if (z3 || objO2 == lo8Var) {
                objO2 = new s21(m85Var2, 11);
                ra3Var.k0(objO2);
            }
            g58.b(eh6Var, iOrdinal, (z83) objO2, ra3Var, 8);
            boolean zF = taa.f(xr0Var);
            ij1 ij1VarC = i29.c(671658883, new kp2(rt0Var, j, j2, z2, pg1Var, m85Var2, 2), ra3Var);
            ih1 ih1Var = ih1.a;
            o58.a(ih1Var, zF, null, ij1VarC, ra3Var, 3078);
            ur0 ur0Var = rt0Var.E;
            boolean z4 = taa.f(xr0Var) && (ur0Var == ur0.W || ur0Var == ur0.X);
            zs4 zs4Var = new zs4(z, z2, pg1Var, rt0Var, m85Var, ur0Var);
            rt0Var2 = rt0Var;
            m85Var2 = m85Var;
            o58.a(ih1Var, z4, null, i29.c(-990186900, zs4Var, ra3Var), ra3Var, 3078);
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = new rt0();
                ra3Var.k0(objO3);
            }
            rt0 rt0Var3 = (rt0) objO3;
            boolean z5 = (xr0Var == rt0Var3.D && rt0Var2.E == rt0Var3.E && rt0Var2.F == rt0Var3.F && rt0Var2.G == rt0Var3.G && rt0Var2.H == rt0Var3.H && rt0Var2.I == rt0Var3.I) ? false : true;
            boolean z6 = i3 == 1048576 || ra3Var.h(m85Var2);
            Object objO4 = ra3Var.O();
            if (z6 || objO4 == lo8Var) {
                objO4 = new t21(m85Var2, 3);
                ra3Var.k0(objO4);
            }
            ln8.c(R.string.event_reset_entry, z5, (x83) objO4, ra3Var, 6);
        } else {
            rt0Var2 = rt0Var;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            final rt0 rt0Var4 = rt0Var2;
            m16VarT.d = new n93(z, z2, j, j2, m85Var2, i) { // from class: at4
                public final /* synthetic */ boolean V;
                public final /* synthetic */ boolean W;
                public final /* synthetic */ long X;
                public final /* synthetic */ long Y;
                public final /* synthetic */ m85 Z;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(2097159);
                    do8.b(this.U, this.V, this.W, this.X, this.Y, this.Z, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final void c(zg3 zg3Var, zr7 zr7Var) {
        List list = zr7Var.d0;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            bs7 bs7Var = (bs7) list.get(i);
            if (bs7Var instanceof ds7) {
                cj5 cj5Var = new cj5();
                ds7 ds7Var = (ds7) bs7Var;
                cj5Var.d = ds7Var.V;
                cj5Var.n = true;
                cj5Var.c();
                cj5Var.s.a.setFillType(ds7Var.W == 1 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
                cj5Var.c();
                cj5Var.c();
                cj5Var.b = ds7Var.X;
                cj5Var.c();
                cj5Var.c = ds7Var.Y;
                cj5Var.c();
                cj5Var.g = ds7Var.Z;
                cj5Var.c();
                cj5Var.e = ds7Var.a0;
                cj5Var.c();
                cj5Var.f = ds7Var.b0;
                cj5Var.o = true;
                cj5Var.c();
                cj5Var.h = ds7Var.c0;
                cj5Var.o = true;
                cj5Var.c();
                cj5Var.i = ds7Var.d0;
                cj5Var.o = true;
                cj5Var.c();
                cj5Var.j = ds7Var.e0;
                cj5Var.o = true;
                cj5Var.c();
                cj5Var.k = ds7Var.f0;
                cj5Var.p = true;
                cj5Var.c();
                cj5Var.l = ds7Var.g0;
                cj5Var.p = true;
                cj5Var.c();
                cj5Var.m = ds7Var.h0;
                cj5Var.p = true;
                cj5Var.c();
                zg3Var.e(i, cj5Var);
            } else if (bs7Var instanceof zr7) {
                zg3 zg3Var2 = new zg3();
                zr7 zr7Var2 = (zr7) bs7Var;
                zg3Var2.k = zr7Var2.U;
                zg3Var2.c();
                zg3Var2.l = zr7Var2.V;
                zg3Var2.s = true;
                zg3Var2.c();
                zg3Var2.o = zr7Var2.Y;
                zg3Var2.s = true;
                zg3Var2.c();
                zg3Var2.p = zr7Var2.Z;
                zg3Var2.s = true;
                zg3Var2.c();
                zg3Var2.q = zr7Var2.a0;
                zg3Var2.s = true;
                zg3Var2.c();
                zg3Var2.r = zr7Var2.b0;
                zg3Var2.s = true;
                zg3Var2.c();
                zg3Var2.m = zr7Var2.W;
                zg3Var2.s = true;
                zg3Var2.c();
                zg3Var2.n = zr7Var2.X;
                zg3Var2.s = true;
                zg3Var2.c();
                zg3Var2.f = zr7Var2.c0;
                zg3Var2.g = true;
                zg3Var2.c();
                c(zg3Var2, zr7Var2);
                zg3Var.e(i, zg3Var2);
            }
        }
    }

    public static final cs7 d(kt3 kt3Var, ra3 ra3Var) {
        dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
        boolean zE = ra3Var.e((((long) Float.floatToRawIntBits(dc2Var.b())) & 4294967295L) | (((long) Float.floatToRawIntBits(kt3Var.j)) << 32));
        Object objO = ra3Var.O();
        if (zE || objO == wk1.a) {
            zg3 zg3Var = new zg3();
            c(zg3Var, kt3Var.f);
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(dc2Var.C(kt3Var.b))) << 32) | (((long) Float.floatToRawIntBits(dc2Var.C(kt3Var.c))) & 4294967295L);
            float fIntBitsToFloat = kt3Var.d;
            float fIntBitsToFloat2 = kt3Var.e;
            if (Float.isNaN(fIntBitsToFloat)) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
            }
            if (Float.isNaN(fIntBitsToFloat2)) {
                fIntBitsToFloat2 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
            }
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat2)));
            cs7 cs7Var = new cs7(zg3Var);
            String str = kt3Var.a;
            long j = kt3Var.g;
            o40 o40Var = j != 16 ? new o40(kt3Var.h, j) : null;
            boolean z = kt3Var.i;
            cs7Var.Z.setValue(new ht6(jFloatToRawIntBits));
            cs7Var.a0.setValue(Boolean.valueOf(z));
            mr7 mr7Var = cs7Var.b0;
            mr7Var.g.setValue(o40Var);
            mr7Var.i.setValue(new ht6(jFloatToRawIntBits2));
            mr7Var.c = str;
            ra3Var.k0(cs7Var);
            objO = cs7Var;
        }
        return (cs7) objO;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c2  */
    public static final nc1 e(nm nmVar) {
        List list = nmVar.W;
        kr2 kr2Var = kr2.U;
        List list2 = list == null ? kr2Var : list;
        CharSequence charSequence = nmVar.V;
        if (!list2.isEmpty()) {
            SpannableString spannableString = new SpannableString(charSequence);
            i36 i36Var = new i36(22, false);
            i36Var.V = Parcel.obtain();
            if (list == null) {
                list = kr2Var;
            }
            int size = list.size();
            int i = 0;
            while (i < size) {
                mm mmVar = (mm) list.get(i);
                px6 px6Var = (px6) mmVar.a;
                int i2 = mmVar.b;
                int i3 = mmVar.c;
                ((Parcel) i36Var.V).recycle();
                i36Var.V = Parcel.obtain();
                cc7 cc7Var = px6Var.a;
                long j = px6Var.l;
                long j2 = px6Var.h;
                long j3 = px6Var.b;
                List list3 = list;
                int i4 = size;
                long jA = cc7Var.a();
                SpannableString spannableString2 = spannableString;
                int i5 = i;
                long j4 = ef1.j;
                if (!ef1.d(jA, j4)) {
                    i36Var.I((byte) 1);
                    ((Parcel) i36Var.V).writeLong(px6Var.a.a());
                }
                long j5 = kd7.c;
                byte b = 2;
                if (!kd7.a(j3, j5)) {
                    i36Var.I((byte) 2);
                    i36Var.K(j3);
                }
                n63 n63Var = px6Var.c;
                if (n63Var != null) {
                    i36Var.I((byte) 3);
                    ((Parcel) i36Var.V).writeInt(n63Var.U);
                }
                j63 j63Var = px6Var.d;
                if (j63Var != null) {
                    int i6 = j63Var.a;
                    i36Var.I((byte) 4);
                    i36Var.I((i6 != 0 && i6 == 1) ? (byte) 1 : (byte) 0);
                }
                k63 k63Var = px6Var.e;
                if (k63Var != null) {
                    int i7 = k63Var.a;
                    i36Var.I((byte) 5);
                    if (i7 == 0) {
                        b = 0;
                    } else if (i7 == 65535) {
                        b = 1;
                    } else if (i7 != 1) {
                        if (i7 == 2) {
                            b = 3;
                        } else {
                            b = 0;
                        }
                    }
                    i36Var.I(b);
                }
                String str = px6Var.g;
                if (str != null) {
                    i36Var.I((byte) 6);
                    ((Parcel) i36Var.V).writeString(str);
                }
                if (!kd7.a(j2, j5)) {
                    i36Var.I((byte) 7);
                    i36Var.K(j2);
                }
                v10 v10Var = px6Var.i;
                if (v10Var != null) {
                    float f = v10Var.a;
                    i36Var.I((byte) 8);
                    i36Var.J(f);
                }
                dc7 dc7Var = px6Var.j;
                if (dc7Var != null) {
                    i36Var.I((byte) 9);
                    i36Var.J(dc7Var.a);
                    i36Var.J(dc7Var.b);
                }
                if (!ef1.d(j, j4)) {
                    i36Var.I((byte) 10);
                    ((Parcel) i36Var.V).writeLong(j);
                }
                ga7 ga7Var = px6Var.m;
                if (ga7Var != null) {
                    i36Var.I((byte) 11);
                    ((Parcel) i36Var.V).writeInt(ga7Var.a);
                }
                io6 io6Var = px6Var.n;
                if (io6Var != null) {
                    i36Var.I((byte) 12);
                    ((Parcel) i36Var.V).writeLong(io6Var.a);
                    long j6 = io6Var.b;
                    i36Var.J(Float.intBitsToFloat((int) (j6 >> 32)));
                    i36Var.J(Float.intBitsToFloat((int) (j6 & 4294967295L)));
                    i36Var.J(io6Var.c);
                }
                spannableString2.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(((Parcel) i36Var.V).marshall(), 0)), i2, i3, 33);
                i = i5 + 1;
                spannableString = spannableString2;
                list = list3;
                size = i4;
            }
            charSequence = spannableString;
        }
        return new nc1(ClipData.newPlainText("plain text", charSequence));
    }
}

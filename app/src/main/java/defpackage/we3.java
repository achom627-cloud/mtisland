package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class we3 {
    public static final float[] a;
    public static final List b;
    public static final float c;
    public static final float d;
    public static final float e;

    static {
        float[] fArr = new float[9];
        for (int i = 0; i < 9; i++) {
            fArr[i] = i / 8.0f;
        }
        a = fArr;
        List listL = qz8.l(new xe3(240.0f, 12.0f, 16.0f, 12.0f, 0.6f, 1.1f), new xe3(180.0f, 9.0f, 3.5f, 5.0f, 0.9f, 1.4f), new xe3(90.0f, 5.0f, 3.5f, 1.5f, 1.0f, 1.6f));
        b = listL;
        c = 28.0f;
        Iterator it = listL.iterator();
        if (!it.hasNext()) {
            e83.b();
            return;
        }
        float fMax = ((xe3) it.next()).a;
        while (it.hasNext()) {
            fMax = Math.max(fMax, ((xe3) it.next()).a);
        }
        d = fMax;
        e = 56.0f;
    }

    public static final void a(final lu4 lu4Var, final boolean z, final long j, final long j2, final float f, final be1 be1Var, final z83 z83Var, final x83 x83Var, ra3 ra3Var, final int i) {
        int i2;
        float f2;
        lu4Var.getClass();
        z83Var.getClass();
        x83Var.getClass();
        ra3Var.c0(2066486832);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.e(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.e(j2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.c(f) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.f(be1Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            i2 |= ra3Var.h(z83Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= ra3Var.h(x83Var) ? 8388608 : 4194304;
        }
        int i3 = i2;
        if (ra3Var.R(i3 & 1, (i3 & 4793491) != 4793490)) {
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = a5a.k(null);
                ra3Var.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            bv6 bv6Var = (bv6) oy4Var.getValue();
            boolean zD = bv6Var != null ? bv6Var.d() : false;
            if (zD) {
                f2 = 1.3f;
            } else {
                f2 = z ? 1.0f : 0.5f;
            }
            ns1 ns1Var = nm2.a;
            ru6.b(f, z83Var, ze9.k(lu4Var, 8.0f, 0.0f, 2), false, x83Var, null, null, be1Var, 0, s09.a, i29.c(-1698882607, new te3(oy4Var, j, j2, wj.b(f2, u2a.f(500, 0, ns1Var, 2), null, ra3Var, 0, 28), wj.b(zD ? 1.0f : 0.0f, zD ? u2a.f(220, 0, ns1Var, 2) : u2a.f(650, 0, ns1Var, 2), null, ra3Var, 0, 28), 0), ra3Var), ra3Var, ((i3 >> 12) & 14) | 805306368 | ((i3 >> 15) & 112) | ((i3 >> 9) & 57344) | (29360128 & (i3 << 6)), 360);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: ue3
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    we3.a(lu4Var, z, j, j2, f, be1Var, z83Var, x83Var, (ra3) obj, hv9.j(i | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(final bv6 bv6Var, final long j, final long j2, x83 x83Var, x83 x83Var2, ra3 ra3Var, int i) {
        int i2;
        x83 x83Var3;
        x83 x83Var4;
        ra3Var.c0(-1443472921);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(bv6Var) : ra3Var.h(bv6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.e(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.e(j2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            x83Var3 = x83Var;
            i2 |= ra3Var.h(x83Var3) ? 2048 : 1024;
        } else {
            x83Var3 = x83Var;
        }
        if ((i & 24576) == 0) {
            x83Var4 = x83Var2;
            i2 |= ra3Var.h(x83Var4) ? 16384 : 8192;
        } else {
            x83Var4 = x83Var2;
        }
        if (ra3Var.R(i2 & 1, (i2 & 9363) != 9362)) {
            final List listD = d(ra3Var);
            lu4 lu4VarE = nt6.e(nt6.c(iu4.b, 1.0f), 6.0f);
            boolean zH = ((i2 & 14) == 4 || ((i2 & 8) != 0 && ra3Var.h(bv6Var))) | ((i2 & 112) == 32) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048) | ((i2 & 57344) == 16384) | ra3Var.h(listD);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                final x83 x83Var5 = x83Var3;
                final x83 x83Var6 = x83Var4;
                Object obj = new z83() { // from class: ve3
                    @Override // defpackage.z83
                    public final Object n(Object obj2) {
                        lj2 lj2Var = (lj2) obj2;
                        lj2Var.getClass();
                        bv6 bv6Var2 = bv6Var;
                        be1 be1Var = bv6Var2.W;
                        float f = be1Var.b;
                        float f2 = be1Var.a;
                        float f3 = f - f2;
                        Float fValueOf = Float.valueOf(f3);
                        if (f3 <= 0.0f) {
                            fValueOf = null;
                        }
                        we3.c(lj2Var, xu9.b((bv6Var2.X.i() - f2) / (fValueOf != null ? fValueOf.floatValue() : 1.0f), 0.0f, 1.0f), j, j2, ((Number) x83Var5.c()).floatValue(), ((Number) x83Var6.c()).floatValue(), listD, 6.0f);
                        return mm7.a;
                    }
                };
                ra3Var.k0(obj);
                objO = obj;
            }
            naa.a(lu4VarE, (z83) objO, ra3Var, 6);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new jg2(bv6Var, j, j2, x83Var, x83Var2, i, 1);
        }
    }

    public static final void c(lj2 lj2Var, float f, long j, long j2, float f2, float f3, List list, float f4) {
        lj2Var.getClass();
        list.getClass();
        float f5 = 2.0f;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) / 2.0f;
        float fC = lj2Var.C(f4);
        float fB = xu9.b(f, 0.0f, 1.0f) * Float.intBitsToFloat((int) (lj2Var.d() >> 32));
        float f6 = 1.0f;
        float f7 = 0.0f;
        lj2Var.r0(j2, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var.d() >> 32)))) << 32), fC, (480 & 16) != 0 ? 0 : 1, (480 & 256) != 0 ? 3 : 0);
        float f8 = (fC / 2.0f) + fB;
        float fA = j33.a(f3, 0.65f, 1.0f, uq1.b(f2, 1.0f, 0.25f, 1.0f));
        float f9 = 1.0f - (f3 * 0.6f);
        float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (lj2Var.d() >> 32)) * 0.5f) / lj2Var.C(d);
        if (fIntBitsToFloat2 > 1.0f) {
            fIntBitsToFloat2 = 1.0f;
        }
        int i = 0;
        for (Object obj : b) {
            int i2 = i + 1;
            if (i < 0) {
                qz8.q();
                throw null;
            }
            xe3 xe3Var = (xe3) obj;
            float f10 = xe3Var.d;
            float f11 = f5;
            float[] fArr = xe3Var.f;
            float fI = ln4.i((lj2Var.C(f10) * f9) * f11) / f11;
            float f12 = f8 - fI;
            float f13 = f12 - fI;
            float f14 = f7;
            float fC2 = lj2Var.C(xe3Var.a) * fIntBitsToFloat2 * f2;
            if (f13 > f14 && fC2 > f14) {
                float fMin = Math.min(fC2, f13);
                float fB2 = xu9.b(f13 / Math.min(fC2, lj2Var.C(c)), f14, 1.0f);
                float fA2 = j33.a(fB2, f11, 3.0f, fB2 * fB2);
                float fZ = uq1.z(fA2, 0.5f, 0.5f, fA);
                float fC3 = lj2Var.C(xe3Var.b) * fZ;
                float fC4 = lj2Var.C(xe3Var.c) * fZ;
                float fE = ef1.e(j);
                float f15 = xe3Var.e * f2;
                if (f15 > 1.0f) {
                    f15 = 1.0f;
                }
                float f16 = fE * f15 * fA2;
                re3 re3Var = (re3) list.get(i);
                float f17 = re3Var.c;
                Path path = re3Var.b;
                Paint paint = re3Var.a;
                if (fI != f17) {
                    re3Var.c = fI;
                    paint.setMaskFilter(fI > 0.0f ? new BlurMaskFilter(fI, BlurMaskFilter.Blur.NORMAL) : null);
                }
                float f18 = f12 - fMin;
                int length = fArr.length;
                int[] iArr = new int[length];
                int i3 = 0;
                while (i3 < length) {
                    iArr[i3] = hw4.j(ef1.b(f16 * fArr[i3], j));
                    i3++;
                    length = length;
                }
                paint.setShader(new LinearGradient(f18, 0.0f, f12, 0.0f, iArr, a, Shader.TileMode.CLAMP));
                float fMax = Math.max(f18, f12 - fC3);
                path.reset();
                path.moveTo(f18, fIntBitsToFloat - fC4);
                float f19 = fIntBitsToFloat - fC3;
                path.lineTo(fMax, f19);
                path.arcTo(fMax - (f12 - fMax), f19, f12, fIntBitsToFloat + fC3, -90.0f, 180.0f, false);
                path.lineTo(f18, fIntBitsToFloat + fC4);
                path.close();
                zb.a(lj2Var.J().q()).drawPath(path, paint);
            }
            f9 = f9;
            i = i2;
            f8 = f8;
            fA = fA;
            f6 = 1.0f;
            f7 = 0.0f;
            f5 = 2.0f;
        }
        float f20 = f6;
        float f21 = fB < f20 ? f20 : fB;
        float fB3 = xu9.b(f20 - (lj2Var.C(e) / f21), 0.0f, f20);
        long j3 = ef1.e;
        float f22 = f2 * 0.6f;
        if (f22 > f20) {
            f22 = 1.0f;
        }
        lj2.H0(lj2Var, k6a.r(new ch5[]{new ch5(Float.valueOf(0.0f), new ef1(ef1.b(ef1.e(j) * 0.75f, j))), new ch5(Float.valueOf(fB3), new ef1(j)), new ch5(Float.valueOf(1.0f), new ef1(hw4.h(j, j3, f22)))}, 0.0f, f21, 8), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), (((long) Float.floatToRawIntBits(fB)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), fC, 0.0f, 480);
    }

    public static final List d(ra3 ra3Var) {
        Object objO = ra3Var.O();
        Object obj = objO;
        if (objO == wk1.a) {
            List<xe3> list = b;
            ArrayList arrayList = new ArrayList(ye1.r(list, 10));
            for (xe3 xe3Var : list) {
                arrayList.add(new re3());
            }
            ra3Var.k0(arrayList);
            obj = arrayList;
        }
        return (List) obj;
    }
}

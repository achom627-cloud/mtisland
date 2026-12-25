package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u79 {
    public static final float[] a = {0.0f, 0.2f, 0.45f, 0.62f, 0.78f, 0.9f, 1.0f};
    public static final float[] b = {0.14f, 0.3f, 0.46f, 0.46f, 0.32f, 0.14f, 0.0f};
    public static final float[] c = {0.95f, 0.66f, 0.44f, 0.31f, 0.18f, 0.08f, 0.0f};

    public static final void a(final lu4 lu4Var, final ev6 ev6Var, final long j, final long j2, final long j3, final List list, final float f, final z83 z83Var, final z83 z83Var2, final float f2, final float f3, ra3 ra3Var, final int i) {
        int i2;
        ra3 ra3Var2 = ra3Var;
        lu4Var.getClass();
        z83Var.getClass();
        z83Var2.getClass();
        ra3Var2.c0(1888634202);
        if ((i & 6) == 0) {
            i2 = (ra3Var2.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var2.d(ev6Var == null ? -1 : ev6Var.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var2.e(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var2.e(j2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var2.e(j3) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= (i & 262144) == 0 ? ra3Var2.f(list) : ra3Var2.h(list) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((i & 1572864) == 0) {
            i2 |= ra3Var2.c(f) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= ra3Var2.h(z83Var) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= ra3Var2.h(z83Var2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= ra3Var2.c(f2) ? 536870912 : 268435456;
        }
        int i3 = ra3Var2.c(f3) ? 4 : 2;
        int i4 = i2;
        if (ra3Var2.R(i4 & 1, ((i2 & 306783379) == 306783378 && (i3 & 3) == 2) ? false : true)) {
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = j33.h(-1, ra3Var2);
            }
            gi5 gi5Var = (gi5) objO;
            Float fValueOf = Float.valueOf(f);
            Integer numValueOf = Integer.valueOf(list.size());
            int i5 = i4 & 3670016;
            boolean z = ((i4 & 458752) == 131072 || ((i4 & 262144) != 0 && ra3Var2.h(list))) | (i5 == 1048576);
            Object objO2 = ra3Var2.O();
            if (z || objO2 == lo8Var) {
                objO2 = new cj(list, f, gi5Var, (rp1) null);
                ra3Var2.k0(objO2);
            }
            f79.d(fValueOf, numValueOf, (n93) objO2, ra3Var2);
            sn4 sn4VarD = o70.d(ro3.Y, false);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4Var);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, sn4VarD);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD);
            if (ev6Var == ev6.X || ev6Var == ev6.Y) {
                ra3Var2.a0(1833486502);
                int iA = gi5Var.a();
                int i6 = i4 >> 3;
                u7a.a(j2, j, j3, f3, iA, f, z83Var, z83Var2, f2, ra3Var2, ((i4 >> 9) & 14) | (i6 & 112) | ((i4 >> 6) & 896) | ((i3 << 9) & 7168) | (i6 & 458752) | (i6 & 3670016) | (i6 & 29360128) | (i6 & 234881024));
                ra3Var2.p(false);
            } else if (ev6Var == ev6.W) {
                ra3Var2.a0(1833857510);
                int iA2 = gi5Var.a();
                int i7 = i4 >> 3;
                c89.a(j, j2, j3, f3 - 4.0f, 6.0f, iA2, f, z83Var, z83Var2, f2, ra3Var2, (i7 & 7168) | (i7 & 112) | 113442822 | (i7 & 896) | ((i4 << 9) & 1879048192), (i4 >> 21) & 1022);
                ra3Var2 = ra3Var2;
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(1834281745);
                int iA3 = gi5Var.a();
                int i8 = i4 >> 3;
                k19.a(ev6Var, j2, j, j3, f3, iA3, f, z83Var, z83Var2, f2, ra3Var2, (i8 & 7168) | (i8 & 14) | ((i4 >> 6) & 112) | (i4 & 896) | ((i3 << 12) & 57344) | i5 | (i4 & 29360128) | (i4 & 234881024) | (i4 & 1879048192));
                ra3Var2 = ra3Var2;
                ra3Var2.p(false);
            }
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: ct1
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i | 1);
                    u79.a(lu4Var, ev6Var, j, j2, j3, list, f, z83Var, z83Var2, f2, f3, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(final lu4 lu4Var, final float f, final long j, final long j2, final long j3, z83 z83Var, z83 z83Var2, x83 x83Var, boolean z, ra3 ra3Var, final int i, final int i2) {
        int i3;
        z83 z83Var3;
        int i4;
        z83 z83Var4;
        int i5;
        x83 x83Var2;
        int i6;
        int i7;
        ra3 ra3Var2;
        final boolean z2;
        final z83 z83Var5;
        final x83 x83Var3;
        int i8;
        lu4Var.getClass();
        ra3Var.c0(-1830415836);
        if ((i & 6) == 0) {
            i3 = i | (ra3Var.f(lu4Var) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ra3Var.c(f) ? 32 : 16;
        }
        int i9 = i3 | (ra3Var.e(j) ? 256 : 128) | (ra3Var.e(j2) ? 2048 : 1024) | (ra3Var.e(j3) ? 16384 : 8192);
        int i10 = i2 & 32;
        if (i10 != 0) {
            i4 = i9 | 196608;
            z83Var3 = z83Var;
        } else {
            z83Var3 = z83Var;
            i4 = i9 | (ra3Var.h(z83Var3) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND);
        }
        int i11 = i2 & 64;
        if (i11 != 0) {
            i5 = i4 | 1572864;
            z83Var4 = z83Var2;
        } else {
            z83Var4 = z83Var2;
            i5 = i4 | (ra3Var.h(z83Var4) ? 1048576 : 524288);
        }
        int i12 = i2 & 128;
        if (i12 != 0) {
            i6 = i5 | 12582912;
            x83Var2 = x83Var;
        } else {
            x83Var2 = x83Var;
            i6 = i5 | (ra3Var.h(x83Var2) ? 8388608 : 4194304);
        }
        int i13 = i6;
        int i14 = i2 & 256;
        if (i14 != 0) {
            i14 = i14;
            i7 = i13 | 100663296;
        } else {
            if ((i & 100663296) == 0) {
                i13 |= ra3Var.g(z) ? 67108864 : 33554432;
            }
            i7 = i13;
        }
        int i15 = i7;
        if (ra3Var.R(i15 & 1, (38347923 & i7) != 38347922)) {
            lo8 lo8Var = wk1.a;
            if (i10 != 0) {
                Object objO = ra3Var.O();
                if (objO == lo8Var) {
                    objO = new ri6(22);
                    ra3Var.k0(objO);
                }
                z83Var3 = (z83) objO;
            }
            if (i11 != 0) {
                Object objO2 = ra3Var.O();
                if (objO2 == lo8Var) {
                    i8 = 2;
                    objO2 = new wa7(i8);
                    ra3Var.k0(objO2);
                } else {
                    i8 = 2;
                }
                z83Var4 = (z83) objO2;
            } else {
                i8 = 2;
            }
            if (i12 != 0) {
                Object objO3 = ra3Var.O();
                if (objO3 == lo8Var) {
                    objO3 = new gg1(i8);
                    ra3Var.k0(objO3);
                }
                x83Var2 = (x83) objO3;
            }
            boolean z3 = i14 != 0 ? true : z;
            Object objO4 = ra3Var.O();
            if (objO4 == lo8Var) {
                objO4 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO4);
            }
            oy4 oy4Var = (oy4) objO4;
            x83 x83Var4 = x83Var2;
            final qz6 qz6VarB = wj.b(xu9.b(f, 0.0f, 1.0f), u2a.e(1.0f, ((Boolean) oy4Var.getValue()).booleanValue() ? 10000.0f : 400.0f, null, 4), "flashlightLevel", ra3Var, 3072, 20);
            ra3Var2 = ra3Var;
            Object objO5 = ra3Var2.O();
            if (objO5 == lo8Var) {
                objO5 = j33.g(1.0f, ra3Var2);
            }
            fi5 fi5Var = (fi5) objO5;
            if (f > 0.01f) {
                fi5Var.k(f);
            }
            oy4 oy4VarN = a5a.n(Float.valueOf(f), ra3Var2);
            oy4 oy4VarN2 = a5a.n(z83Var3, ra3Var2);
            oy4 oy4VarN3 = a5a.n(z83Var4, ra3Var2);
            oy4 oy4VarN4 = a5a.n(x83Var4, ra3Var2);
            final zg5 zg5VarB = r89.b(R.drawable.ic_flashlight_on, ra3Var2, 0);
            lu4 lu4VarA = iu4.b;
            if (z3) {
                ra3Var2.a0(1907010925);
                boolean zF = ra3Var2.f(oy4VarN2) | ra3Var2.f(oy4VarN) | ra3Var2.f(oy4VarN4) | ra3Var2.f(oy4VarN3);
                Object objO6 = ra3Var2.O();
                if (zF || objO6 == lo8Var) {
                    objO6 = new s03(oy4VarN2, oy4VarN, fi5Var, oy4VarN4, oy4Var, oy4VarN3);
                    ra3Var2.k0(objO6);
                }
                lu4VarA = h67.a(lu4VarA, mm7.a, (PointerInputEventHandler) objO6);
            } else {
                ra3Var2.a0(1907008812);
            }
            ra3Var2.p(false);
            lu4 lu4VarC = lu4Var.c(lu4VarA);
            boolean zF2 = ra3Var2.f(qz6VarB) | ((57344 & i15) == 16384) | ((i15 & 896) == 256) | ((i15 & 7168) == 2048) | ra3Var2.h(zg5VarB);
            Object objO7 = ra3Var2.O();
            if (zF2 || objO7 == lo8Var) {
                objO7 = new z83() { // from class: p03
                    @Override // defpackage.z83
                    public final Object n(Object obj) throws Throwable {
                        long j4;
                        float f2;
                        float f3;
                        float f4;
                        int i16;
                        float f5;
                        float f6;
                        float f7;
                        float f8;
                        zg5 zg5Var = zg5VarB;
                        lj2 lj2Var = (lj2) obj;
                        lj2Var.getClass();
                        char c2 = ' ';
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (lj2Var.d() >> 32));
                        long j5 = 4294967295L;
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L));
                        float fC = lj2Var.C(10.0f);
                        float fC2 = lj2Var.C(14.0f);
                        float f9 = fIntBitsToFloat / 2.0f;
                        float f10 = 0.62f * fIntBitsToFloat;
                        float f11 = fIntBitsToFloat2 - f10;
                        float f12 = f11 - fC;
                        qz6 qz6Var = qz6VarB;
                        float fFloatValue = f12 - ((f12 - fC2) * ((Number) qz6Var.getValue()).floatValue());
                        boolean z4 = ((Number) qz6Var.getValue()).floatValue() > 0.001f;
                        float fC3 = lj2Var.C(8.0f);
                        float f13 = fIntBitsToFloat * 0.42f;
                        float f14 = 8.0f;
                        float fC4 = lj2Var.C(1.6f);
                        int i17 = 0;
                        while (i17 < 9) {
                            qz6 qz6Var2 = qz6Var;
                            float f15 = fC4;
                            lj2.x(lj2Var, j3, f15, u79.c(f9, fC2, f13, fC3, i17 / f14), null, 0, 120);
                            i17++;
                            f11 = f11;
                            fC4 = f15;
                            fFloatValue = fFloatValue;
                            f10 = f10;
                            f14 = f14;
                            fC3 = fC3;
                            f13 = f13;
                            qz6Var = qz6Var2;
                            c2 = c2;
                            j5 = j5;
                        }
                        float f16 = f13;
                        float f17 = f11;
                        qz6 qz6Var3 = qz6Var;
                        float f18 = fC3;
                        char c3 = c2;
                        long j6 = j5;
                        float f19 = f10;
                        float f20 = fFloatValue;
                        long j7 = j;
                        if (z4) {
                            float fMin = Math.min(0.26f * f19, (f12 - f20) * 0.28f);
                            float f21 = 1.15f * fMin;
                            float fFloatValue2 = (((Number) qz6Var3.getValue()).floatValue() * (f16 - f21)) + f21;
                            float f22 = f12 - fMin;
                            float f23 = f18 * (fFloatValue2 / f16);
                            float fFloatValue3 = ((Number) qz6Var3.getValue()).floatValue();
                            float f24 = f20 + f23;
                            float f25 = f23;
                            double d = fFloatValue2;
                            float f26 = f9;
                            double d2 = f24 - f22;
                            float fHypot = (float) Math.hypot(d, d2);
                            float f27 = 0.5f + fMin;
                            if (fHypot < f27) {
                                fHypot = f27;
                            }
                            double dAtan2 = ((float) Math.atan2(d2, d)) + ((float) Math.acos(xu9.b(fMin / fHypot, -1.0f, 1.0f)));
                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((((float) Math.cos(dAtan2)) * fMin) + f26)) << c3) | (((long) Float.floatToRawIntBits((((float) Math.sin(dAtan2)) * fMin) + f22)) & j6);
                            int i18 = (int) (jFloatToRawIntBits >> c3);
                            float fIntBitsToFloat3 = (2.0f * f26) - Float.intBitsToFloat(i18);
                            int i19 = i18;
                            int i20 = (int) (jFloatToRawIntBits & j6);
                            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i20))) & j6) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << c3);
                            float degrees = (float) Math.toDegrees(dAtan2);
                            float f28 = 180.0f - degrees;
                            zf zfVarA = bg.a();
                            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> c3));
                            float fIntBitsToFloat5 = Float.intBitsToFloat((int) (jFloatToRawIntBits2 & j6));
                            Path path = zfVarA.a;
                            zfVarA.i(fIntBitsToFloat4, fIntBitsToFloat5);
                            zfVarA.h(f26 - fFloatValue2, f24);
                            int i21 = 0;
                            while (true) {
                                f3 = f24;
                                f4 = f26;
                                i16 = i19;
                                f5 = f25;
                                long jC = u79.c(f4, f20, fFloatValue2, f5, i21 / 16.0f);
                                f6 = fFloatValue2;
                                f7 = f28;
                                f8 = f20;
                                zfVarA.h(Float.intBitsToFloat((int) (jC >> c3)), Float.intBitsToFloat((int) (jC & j6)));
                                if (i21 == 16) {
                                    break;
                                }
                                i21++;
                                f20 = f8;
                                f24 = f3;
                                f28 = f7;
                                fFloatValue2 = f6;
                                f25 = f5;
                                i19 = i16;
                                f26 = f4;
                            }
                            zfVarA.h(Float.intBitsToFloat(i16), Float.intBitsToFloat(i20));
                            float f29 = f4 - fMin;
                            float f30 = f22 - fMin;
                            float f31 = f4 + fMin;
                            float f32 = f22 + fMin;
                            float f33 = f6;
                            float f34 = f7 - degrees;
                            float f35 = f8;
                            if (zfVarA.b == null) {
                                zfVarA.b = new RectF();
                            }
                            RectF rectF = zfVarA.b;
                            rectF.getClass();
                            rectF.set(f29, f30, f31, f32);
                            RectF rectF2 = zfVarA.b;
                            rectF2.getClass();
                            int i22 = 0;
                            path.arcTo(rectF2, degrees, f34, false);
                            zfVarA.e();
                            float fB = xu9.b(fFloatValue3, 0.0f, 1.0f);
                            float fMax = Math.max(f32 - f35, (float) Math.hypot(d, f32 - f3)) / 0.85f;
                            if (fMax < 1.0f) {
                                fMax = 1.0f;
                            }
                            Canvas canvasA = zb.a(lj2Var.J().q());
                            canvasA.drawPath(path, u79.d(f4, f32, fMax, fB, j7, new sd2(20), 0.0f));
                            Paint paintD = u79.d(f4, f32, fMax, fB, j7, new sd2(21), f33 * 0.22f);
                            f2 = f4;
                            j4 = j7;
                            canvasA.drawPath(path, paintD);
                            zf zfVarA2 = bg.a();
                            while (true) {
                                float f36 = f35;
                                float f37 = f33;
                                long jC2 = u79.c(f2, f36, f37, f5, i22 / 24.0f);
                                if (i22 == 0) {
                                    zfVarA2.i(Float.intBitsToFloat((int) (jC2 >> c3)), Float.intBitsToFloat((int) (jC2 & j6)));
                                } else {
                                    zfVarA2.h(Float.intBitsToFloat((int) (jC2 >> c3)), Float.intBitsToFloat((int) (jC2 & j6)));
                                }
                                if (i22 == 24) {
                                    break;
                                }
                                i22++;
                                f33 = f37;
                                f35 = f36;
                            }
                            lj2.G0(lj2Var, zfVarA2, ef1.b((((Number) qz6Var3.getValue()).floatValue() * 0.45f) + 0.55f, j4), 0.0f, new a37(lj2Var.C(4.0f), 0.0f, 1, 1, 18), 52);
                        } else {
                            j4 = j7;
                            f2 = f9;
                        }
                        float fFloatValue4 = ((Number) qz6Var3.getValue()).floatValue() * 3.0f;
                        if (fFloatValue4 > 1.0f) {
                            fFloatValue4 = 1.0f;
                        }
                        long jB = ef1.b(uq1.z(fFloatValue4, 0.75f, 0.25f, ef1.e(j4)), j4);
                        long jH = hw4.h(j4, j2, fFloatValue4);
                        float f38 = f19 / 2.0f;
                        lj2.K(lj2Var, jB, (((long) Float.floatToRawIntBits(f2 - f38)) << c3) | (((long) Float.floatToRawIntBits(f17)) & j6), (((long) Float.floatToRawIntBits(f19)) << c3) | (((long) Float.floatToRawIntBits(f19)) & j6), (((long) Float.floatToRawIntBits(f38)) & j6) | (((long) Float.floatToRawIntBits(f38)) << c3), null, 0.0f, 240);
                        float f39 = f19 * 0.46f;
                        float f40 = f2 - (f39 / 2.0f);
                        float fX = uq1.x(f19, f39, 2.0f, f17);
                        ((i36) lj2Var.J().V).U(f40, fX);
                        try {
                            try {
                                try {
                                    zg5.h(zg5Var, lj2Var, (((long) Float.floatToRawIntBits(f39)) << c3) | (((long) Float.floatToRawIntBits(f39)) & j6), new o40(5, jH), 2);
                                    ((i36) lj2Var.J().V).U(-f40, -fX);
                                    return mm7.a;
                                } catch (Throwable th) {
                                    th = th;
                                    lj2Var = lj2Var;
                                    ((i36) lj2Var.J().V).U(-f40, -fX);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                lj2Var = lj2Var;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                };
                ra3Var2.k0(objO7);
            }
            naa.a(lu4VarC, (z83) objO7, ra3Var2, 0);
            z83Var5 = z83Var3;
            x83Var3 = x83Var4;
            z2 = z3;
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
            z2 = z;
            z83Var5 = z83Var3;
            x83Var3 = x83Var2;
        }
        final z83 z83Var6 = z83Var4;
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: q03
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i | 1);
                    u79.b(lu4Var, f, j, j2, j3, z83Var5, z83Var6, x83Var3, z2, (ra3) obj, iJ, i2);
                    return mm7.a;
                }
            };
        }
    }

    public static final long c(float f, float f2, float f3, float f4, float f5) {
        float f6 = (f5 * 2.0f) - 1.0f;
        return (((long) Float.floatToRawIntBits((f3 * f6) + f)) << 32) | (((long) Float.floatToRawIntBits((f6 * f6 * f4) + f2)) & 4294967295L);
    }

    public static final Paint d(float f, float f2, float f3, float f4, long j, z83 z83Var, float f5) {
        float[] fArr;
        Paint paint = (Paint) j2a.b().c;
        paint.setAntiAlias(true);
        int[] iArr = new int[7];
        int i = 0;
        while (true) {
            fArr = a;
            if (i >= 7) {
                break;
            }
            float f6 = b[i];
            iArr[i] = hw4.j(ef1.b(xu9.b(((Number) z83Var.n(Float.valueOf(fArr[i]))).floatValue() * uq1.b(c[i], f6, f4, f6), 0.0f, 1.0f), j));
            i++;
        }
        paint.setShader(new RadialGradient(f, f2, f3, iArr, fArr, Shader.TileMode.CLAMP));
        if (f5 > 0.5f) {
            paint.setMaskFilter(new BlurMaskFilter(f5, BlurMaskFilter.Blur.NORMAL));
        }
        return paint;
    }

    public static final void e(nd5 nd5Var, int i, Object obj) {
        nd5Var.f[(nd5Var.g - nd5Var.b[nd5Var.c - 1].b) + i] = obj;
    }

    public static final void f(nd5 nd5Var, int i, Object obj, int i2, Object obj2) {
        int i3 = nd5Var.g - nd5Var.b[nd5Var.c - 1].b;
        Object[] objArr = nd5Var.f;
        objArr[i + i3] = obj;
        objArr[i3 + i2] = obj2;
    }

    public static /* synthetic */ boolean g(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, kt8 kt8Var, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(kt8Var, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(kt8Var) != obj && atomicReferenceFieldUpdater.get(kt8Var) != obj) {
                return false;
            }
        }
        return true;
    }
}

package defpackage;

import android.util.LruCache;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m49 {
    public static final ij1 a = new ij1(172144336, false, new uj1(22));
    public static final ij1 b = new ij1(718536977, false, new uj1(23));
    public static final ij1 c = new ij1(208993271, false, new uj1(24));
    public static kt3 d;

    public static final void a(lu4 lu4Var, final float[] fArr, final float f, z83 z83Var, ra3 ra3Var, int i) {
        int i2;
        lu4Var.getClass();
        z83Var.getClass();
        ra3Var.c0(988769380);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(fArr) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.c(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.h(z83Var) ? 2048 : 1024;
        }
        if (ra3Var.R(i2 & 1, (i2 & 1171) != 1170)) {
            dx5 dx5Var = jn4.a;
            final long j = ((hn4) ra3Var.j(dx5Var)).a.a;
            final long jB = ef1.b(0.35f, ((hn4) ra3Var.j(dx5Var)).a.s);
            dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            oy4 oy4VarN = a5a.n(z83Var, ra3Var);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (objO == obj) {
                objO = a5a.k(null);
                ra3Var.k0(objO);
            }
            final oy4 oy4Var = (oy4) objO;
            boolean zH = ra3Var.h(dt7Var) | ra3Var.f(oy4VarN);
            Object objO2 = ra3Var.O();
            if (zH || objO2 == obj) {
                objO2 = new wt1(dt7Var, oy4VarN, 1);
                ra3Var.k0(objO2);
            }
            mm7 mm7Var = mm7.a;
            lu4 lu4VarA = h67.a(lu4Var, mm7Var, (PointerInputEventHandler) objO2);
            boolean zF = ra3Var.f(oy4VarN);
            Object objO3 = ra3Var.O();
            if (zF || objO3 == obj) {
                objO3 = new aa0(3, oy4Var, (Object) oy4VarN);
                ra3Var.k0(objO3);
            }
            lu4 lu4VarA2 = h67.a(lu4VarA, mm7Var, (PointerInputEventHandler) objO3);
            boolean zH2 = ra3Var.h(fArr) | ((i2 & 896) == 256) | ra3Var.e(j) | ra3Var.e(jB);
            Object objO4 = ra3Var.O();
            if (zH2 || objO4 == obj) {
                Object obj2 = new z83() { // from class: t45
                    @Override // defpackage.z83
                    public final Object n(Object obj3) {
                        float f2;
                        float[] fArr2;
                        lj2 lj2Var = (lj2) obj3;
                        lj2Var.getClass();
                        float fC = lj2Var.C(3.0f);
                        float f3 = 2.0f;
                        int iC = (int) ((lj2Var.C(2.0f) + Float.intBitsToFloat((int) (lj2Var.d() >> 32))) / (lj2Var.C(2.0f) + fC));
                        if (iC < 1) {
                            iC = 1;
                        }
                        float fIntBitsToFloat = iC > 1 ? (Float.intBitsToFloat((int) (lj2Var.d() >> 32)) - (iC * fC)) / (iC - 1) : 0.0f;
                        float[] fArr3 = fArr;
                        if (fArr3 != null) {
                            LruCache lruCache = sv7.a;
                            if (iC <= 0) {
                                fArr2 = new float[0];
                            } else if (fArr3.length == 0) {
                                fArr2 = new float[iC];
                            } else {
                                float[] fArr4 = new float[iC];
                                int i3 = 0;
                                while (i3 < iC) {
                                    long j2 = iC;
                                    int length = (int) ((((long) i3) * ((long) fArr3.length)) / j2);
                                    int i4 = i3 + 1;
                                    float[] fArr5 = fArr4;
                                    float f4 = f3;
                                    int iC2 = xu9.c((int) ((((((long) i4) * ((long) fArr3.length)) + j2) - 1) / j2), length + 1, fArr3.length);
                                    float f5 = 0.0f;
                                    while (length < iC2) {
                                        float f6 = fArr3[length];
                                        if (f6 > f5) {
                                            f5 = f6;
                                        }
                                        length++;
                                    }
                                    fArr5[i3] = f5;
                                    i3 = i4;
                                    fArr4 = fArr5;
                                    f3 = f4;
                                }
                                f2 = f3;
                                fArr2 = fArr4;
                            }
                            f2 = 2.0f;
                        } else {
                            f2 = 2.0f;
                            fArr2 = null;
                        }
                        float[] fArr6 = fArr2;
                        float fC2 = lj2Var.C(3.0f);
                        Float f7 = (Float) oy4Var.getValue();
                        float f8 = 0.0f;
                        float fB = xu9.b(f7 != null ? f7.floatValue() : f, 0.0f, 1.0f) * iC;
                        int i5 = 0;
                        while (i5 < iC) {
                            float fIntBitsToFloat2 = ((Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) - fC2) * (fArr6 != null ? fArr6[i5] : f8)) + fC2;
                            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L));
                            if (fIntBitsToFloat2 > fIntBitsToFloat3) {
                                fIntBitsToFloat2 = fIntBitsToFloat3;
                            }
                            float f9 = i5;
                            float f10 = (fC + fIntBitsToFloat) * f9;
                            float f11 = fIntBitsToFloat2;
                            float f12 = fC / f2;
                            lj2.K(lj2Var, f9 < fB ? j : jB, (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) - f11) / f2)) & 4294967295L) | (((long) Float.floatToRawIntBits(f10)) << 32), (((long) Float.floatToRawIntBits(fC)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), (((long) Float.floatToRawIntBits(f12)) & 4294967295L) | (((long) Float.floatToRawIntBits(f12)) << 32), null, 0.0f, 240);
                            i5++;
                            fC = fC;
                            iC = iC;
                            f8 = 0.0f;
                        }
                        return mm7.a;
                    }
                };
                ra3Var.k0(obj2);
                objO4 = obj2;
            }
            naa.a(lu4VarA2, (z83) objO4, ra3Var, 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new u03(lu4Var, fArr, f, z83Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(ArrayList arrayList, ob0 ob0Var, pj7 pj7Var, Charset charset, sp1 sp1Var) {
        do1 do1Var;
        pj7 pj7Var2;
        ob0 ob0Var2;
        if (sp1Var instanceof do1) {
            do1Var = (do1) sp1Var;
            int i = do1Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                do1Var.a0 = i - Integer.MIN_VALUE;
            } else {
                do1Var = new do1(sp1Var);
            }
        } else {
            do1Var = new do1(sp1Var);
        }
        Object objM = do1Var.Z;
        int i2 = do1Var.a0;
        int i3 = 1;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(objM);
            yq0 yq0Var = new yq0(new tw0(5, arrayList), charset, pj7Var, ob0Var, 1);
            bb1 bb1Var = new bb1(ob0Var, rp1Var, i3);
            do1Var.X = ob0Var;
            do1Var.Y = pj7Var;
            do1Var.a0 = 1;
            objM = pz9.m(yq0Var, bb1Var, do1Var);
            hr1 hr1Var = hr1.U;
            if (objM == hr1Var) {
                return hr1Var;
            }
            pj7Var2 = pj7Var;
            ob0Var2 = ob0Var;
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            pj7Var2 = do1Var.Y;
            ob0Var2 = do1Var.X;
            fy9.e(objM);
        }
        if (objM != null) {
            return objM;
        }
        if (!ob0Var2.g()) {
            return ob0Var2;
        }
        if (pj7Var2.b) {
            return n85.a;
        }
        throw new k30("No suitable converter found for " + pj7Var2, null);
    }

    public static final kt3 c() {
        kt3 kt3Var = d;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.WifiCalling", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(22.0f, 4.95f));
        arrayList.add(new ij5(21.79f, 4.78f, 19.67f, 3.0f, 16.5f, 3.0f));
        arrayList.add(new qj5(-3.18f, 0.0f, -5.29f, 1.78f, -5.5f, 1.95f));
        arrayList.add(new kj5(16.5f, 12.0f));
        arrayList.add(new kj5(22.0f, 4.95f));
        arrayList.add(hj5.c);
        jt3.a(jt3Var, arrayList, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        bj5 bj5VarW = j33.w(19.2f, 15.28f, -2.54f, -0.29f);
        bj5VarW.e(-0.61f, -0.07f, -1.21f, 0.14f, -1.64f, 0.57f);
        bj5VarW.i(-1.84f, 1.84f);
        bj5VarW.e(-2.83f, -1.44f, -5.15f, -3.75f, -6.59f, -6.59f);
        bj5VarW.i(1.85f, -1.85f);
        bj5VarW.e(0.43f, -0.43f, 0.64f, -1.04f, 0.57f, -1.64f);
        bj5VarW.h(8.72f, 4.8f);
        bj5VarW.d(8.6f, 3.79f, 7.75f, 3.03f, 6.73f, 3.03f);
        bj5VarW.f(5.0f);
        bj5VarW.e(-1.13f, 0.0f, -2.07f, 0.94f, -2.0f, 2.07f);
        bj5VarW.d(3.53f, 13.64f, 10.36f, 20.47f, 18.9f, 21.0f);
        bj5VarW.e(1.13f, 0.07f, 2.07f, -0.87f, 2.07f, -2.0f);
        bj5VarW.o(-1.73f);
        bj5VarW.d(20.97f, 16.25f, 20.21f, 15.4f, 19.2f, 15.28f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var2);
        kt3 kt3VarB = jt3Var.b();
        d = kt3VarB;
        return kt3VarB;
    }
}

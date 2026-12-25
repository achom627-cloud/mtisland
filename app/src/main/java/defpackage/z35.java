package defpackage;

import android.graphics.Paint;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.os.Build;
import android.view.ViewParent;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z35 extends ah4 implements nn4, c64 {
    public static final i35 P0 = new i35(5);
    public static final i35 Q0 = new i35(6);
    public static final v66 R0 = new v66();
    public static final z54 S0 = new z54();
    public static final float[] T0 = mn4.a();
    public static final x35 U0 = new x35();
    public static final tm9 V0 = new tm9(19);
    public float A0;
    public gy4 B0;
    public z54 C0;
    public x16 E0;
    public x16 F0;
    public boolean G0;
    public boolean H0;
    public tg3 I0;
    public am0 J0;
    public ow4 K0;
    public final w35 L0;
    public boolean M0;
    public nf5 N0;
    public tg3 O0;
    public final u64 o0;
    public z35 p0;
    public z35 q0;
    public boolean r0;
    public boolean s0;
    public z83 t0;
    public dc2 u0;
    public d64 v0;
    public un4 x0;
    public ux4 y0;
    public float w0 = 0.8f;
    public long z0 = 0;
    public mo6 D0 = ej9.a;

    public z35(u64 u64Var) {
        this.o0 = u64Var;
        this.u0 = u64Var.s0;
        this.v0 = u64Var.t0;
        x16 x16Var = x16.e;
        this.E0 = x16Var;
        this.F0 = x16Var;
        this.L0 = new w35(this, 1);
    }

    public static z35 B1(c64 c64Var) {
        z35 z35Var;
        dh4 dh4Var = c64Var instanceof dh4 ? (dh4) c64Var : null;
        if (dh4Var != null && (z35Var = dh4Var.U.o0) != null) {
            return z35Var;
        }
        c64Var.getClass();
        return (z35) c64Var;
    }

    public final void A1(ku4 ku4Var, y35 y35Var, long j, jk3 jk3Var, int i, boolean z, float f) {
        int i2;
        if (ku4Var == null) {
            m1(y35Var, j, jk3Var, i, z);
            return;
        }
        if (!y35Var.e(ku4Var)) {
            A1(k49.b(ku4Var, y35Var.c()), y35Var, j, jk3Var, i, z, f);
            return;
        }
        if (!y35Var.a(ku4Var)) {
            u1(k49.b(ku4Var, y35Var.c()), y35Var, j, jk3Var, i, z, f, false);
            return;
        }
        px4 px4Var = jk3Var.V;
        yx4 yx4Var = jk3Var.U;
        int i3 = jk3Var.W;
        int i4 = yx4Var.b;
        if (i3 != i4 - 1) {
            long jB = jk3Var.b();
            int i5 = jk3Var.W;
            int i6 = yx4Var.b;
            int i7 = i6 - 1;
            jk3Var.W = i7;
            jk3Var.c(i6, yx4Var.b);
            jk3Var.W++;
            yx4Var.a(ku4Var);
            px4Var.a(r3a.b(f, z, false));
            u1(k49.b(ku4Var, y35Var.c()), y35Var, j, jk3Var, i, z, f, false);
            jk3Var.W = i7;
            long jB2 = jk3Var.b();
            if (jk3Var.W + 1 >= yx4Var.b - 1 || kc9.a(jB, jB2) <= 0) {
                jk3Var.c(jk3Var.W + 1, yx4Var.b);
            } else {
                int i8 = i5 + 1;
                boolean zE = kc9.e(jB2);
                int i9 = jk3Var.W;
                jk3Var.c(i8, zE ? i9 + 2 : i9 + 1);
            }
            jk3Var.W = i5;
            return;
        }
        int i10 = i3 + 1;
        jk3Var.c(i10, i4);
        jk3Var.W++;
        yx4Var.a(ku4Var);
        px4Var.a(r3a.b(f, z, false));
        u1(k49.b(ku4Var, y35Var.c()), y35Var, j, jk3Var, i, z, f, false);
        jk3Var.W = i3;
        if (i10 == yx4Var.b - 1 || kc9.e(jk3Var.b())) {
            int i11 = jk3Var.W;
            int i12 = i11 + 1;
            yx4Var.l(i12);
            if (i12 < 0 || i12 >= (i2 = px4Var.b)) {
                ev2.j("Index must be between 0 and size");
                return;
            }
            long[] jArr = px4Var.a;
            long j2 = jArr[i12];
            if (i12 != i2 - 1) {
                bt.m(jArr, jArr, i12, i11 + 2, i2);
            }
            px4Var.b--;
        }
    }

    @Override // defpackage.ah4
    public final ah4 B0() {
        return this.p0;
    }

    public final x16 C1() {
        if (f1().h0) {
            c64 c64VarD = g8a.d(this);
            gy4 gy4Var = this.B0;
            if (gy4Var == null) {
                gy4Var = new gy4();
                this.B0 = gy4Var;
            }
            long jW0 = W0(e1());
            float f = g1() ? this.E0.a : 0.0f;
            float f2 = g1() ? this.E0.b : 0.0f;
            float fL0 = g1() ? this.E0.c : l0();
            float fJ0 = g1() ? this.E0.d : j0();
            int i = (int) (jW0 >> 32);
            gy4Var.b = f - Float.intBitsToFloat(i);
            int i2 = (int) (jW0 & 4294967295L);
            gy4Var.c = f2 - Float.intBitsToFloat(i2);
            gy4Var.d = Float.intBitsToFloat(i) + fL0;
            gy4Var.e = Float.intBitsToFloat(i2) + fJ0;
            while (this != c64VarD) {
                this.x1(gy4Var, false, true);
                if (!gy4Var.b()) {
                    this = this.q0;
                    this.getClass();
                }
            }
            return new x16(gy4Var.b, gy4Var.c, gy4Var.d, gy4Var.e);
        }
        return x16.e;
    }

    @Override // defpackage.ah4, defpackage.pf5
    public final boolean D() {
        return (this.N0 == null || this.r0 || !this.o0.I()) ? false : true;
    }

    public final void D1(z35 z35Var, float[] fArr) {
        float[] fArrA;
        if (oz3.d(z35Var, this)) {
            return;
        }
        z35 z35Var2 = this.q0;
        z35Var2.getClass();
        z35Var2.D1(z35Var, fArr);
        if (!lx3.b(this.z0, 0L)) {
            float[] fArr2 = T0;
            mn4.d(fArr2);
            long j = this.z0;
            mn4.i(fArr2, -((int) (j >> 32)), -((int) (j & 4294967295L)));
            mn4.h(fArr, fArr2);
        }
        nf5 nf5Var = this.N0;
        if (nf5Var == null || (fArrA = ((vg3) nf5Var).a()) == null) {
            return;
        }
        mn4.h(fArr, fArrA);
    }

    @Override // defpackage.ah4
    public final boolean E0() {
        return this.x0 != null;
    }

    public final void E1(z35 z35Var, float[] fArr) {
        while (!this.equals(z35Var)) {
            nf5 nf5Var = this.N0;
            if (nf5Var != null) {
                mn4.h(fArr, ((vg3) nf5Var).b());
            }
            long j = this.z0;
            if (!lx3.b(j, 0L)) {
                float[] fArr2 = T0;
                mn4.d(fArr2);
                mn4.i(fArr2, (int) (j >> 32), (int) (j & 4294967295L));
                mn4.h(fArr, fArr2);
            }
            this = this.q0;
            this.getClass();
        }
    }

    @Override // defpackage.c64
    public final boolean F() {
        return f1().h0;
    }

    public final void F1(z83 z83Var, boolean z) {
        of5 of5Var;
        ty4 ty4Var;
        Reference referencePoll;
        if (z83Var != null && this.O0 != null) {
            vv3.a("layerBlock can't be provided when explicitLayer is provided");
        }
        int i = 0;
        u64 u64Var = this.o0;
        boolean z2 = (!z && this.t0 == z83Var && oz3.d(this.u0, u64Var.s0) && this.v0 == u64Var.t0) ? false : true;
        this.u0 = u64Var.s0;
        this.v0 = u64Var.t0;
        boolean zI = u64Var.I();
        w35 w35Var = this.L0;
        if (zI && z83Var != null) {
            this.t0 = z83Var;
            if (this.N0 != null) {
                if (z2) {
                    G1(true);
                    return;
                }
                return;
            }
            of5 of5VarA = x64.a(u64Var);
            ow4 ow4Var = this.K0;
            if (ow4Var == null) {
                ow4 ow4Var2 = new ow4(5, this, new w35(this, i));
                this.K0 = ow4Var2;
                ow4Var = ow4Var2;
            }
            nf5 nf5VarF = ((uc) of5VarA).f(ow4Var, w35Var, null);
            vg3 vg3Var = (vg3) nf5VarF;
            vg3Var.e(this.W);
            vg3Var.d(this.z0);
            this.N0 = nf5VarF;
            G1(true);
            u64Var.D0 = true;
            w35Var.c();
            return;
        }
        this.t0 = null;
        nf5 nf5Var = this.N0;
        if (nf5Var != null) {
            vg3 vg3Var2 = (vg3) nf5Var;
            if (!s58.d(vg3Var2.b())) {
                u64Var.O(this);
            }
            vg3Var2.X = null;
            vg3Var2.Y = null;
            vg3Var2.a0 = true;
            vg3Var2.f(false);
            rg3 rg3Var = vg3Var2.V;
            if (rg3Var != null) {
                rg3Var.a(vg3Var2.U);
                uc ucVar = vg3Var2.W;
                e26 e26Var = ucVar.i1;
                do {
                    ReferenceQueue referenceQueue = (ReferenceQueue) e26Var.W;
                    ty4Var = (ty4) e26Var.V;
                    referencePoll = referenceQueue.poll();
                    if (referencePoll != null) {
                        ty4Var.m(referencePoll);
                    }
                } while (referencePoll != null);
                ty4Var.c(new WeakReference(vg3Var2, (ReferenceQueue) e26Var.W));
                ucVar.x0.k(vg3Var2);
            }
            this.N0 = null;
            u64Var.D0 = true;
            w35Var.c();
            if (f1().h0 && u64Var.J() && (of5Var = u64Var.h0) != null) {
                ((uc) of5Var).v(u64Var);
            }
        }
        this.M0 = false;
    }

    public final void G1(boolean z) {
        long j;
        char c;
        int i;
        boolean z2;
        u64 u64Var;
        x83 x83Var;
        int i2;
        RenderEffect renderEffectO;
        x83 x83Var2;
        if (this.O0 != null) {
            return;
        }
        nf5 nf5Var = this.N0;
        z83 z83Var = this.t0;
        if (nf5Var == null) {
            if (z83Var == null) {
                return;
            }
            vv3.b("null layer with a non-null layerBlock");
            return;
        }
        if (z83Var == null) {
            throw uq1.f("updateLayerParameters requires a non-null layerBlock");
        }
        v66 v66Var = R0;
        v66Var.a();
        u64 u64Var2 = this.o0;
        v66Var.n0 = u64Var2.s0;
        v66Var.o0 = u64Var2.t0;
        v66Var.l0 = m6a.f(this.W);
        f26 f26Var = new f26();
        ((uc) x64.a(u64Var2)).getSnapshotObserver().a.d(this, P0, new e5(23, z83Var, this, f26Var));
        z54 z54Var = this.C0;
        if (z54Var == null) {
            z54Var = new z54();
            this.C0 = z54Var;
        }
        z54 z54Var2 = S0;
        z54Var2.getClass();
        z54Var2.a = z54Var.a;
        z54Var2.b = z54Var.b;
        z54Var2.c = z54Var.c;
        z54Var2.d = z54Var.d;
        z54Var2.e = z54Var.e;
        z54Var2.f = z54Var.f;
        z54Var2.g = z54Var.g;
        z54Var2.h = z54Var.h;
        z54Var2.i = z54Var.i;
        z54Var.a = v66Var.V;
        z54Var.b = v66Var.W;
        z54Var.c = v66Var.Y;
        z54Var.d = v66Var.Z;
        z54Var.e = v66Var.d0;
        z54Var.f = v66Var.e0;
        z54Var.g = v66Var.f0;
        z54Var.h = v66Var.g0;
        z54Var.i = v66Var.h0;
        vg3 vg3Var = (vg3) nf5Var;
        uc ucVar = vg3Var.W;
        int i3 = v66Var.U | vg3Var.h0;
        vg3Var.f0 = v66Var.o0;
        dc2 dc2Var = v66Var.n0;
        vg3Var.e0 = dc2Var;
        float f = 0.0f;
        if ((1048576 & i3) != 0) {
            tg3 tg3Var = vg3Var.U;
            v66Var.m0.getClass();
            int iW = dc2Var.W(0.0f);
            v66Var.m0.getClass();
            int iW2 = dc2Var.W(0.0f);
            v66Var.m0.getClass();
            int iW3 = dc2Var.W(0.0f);
            v66Var.m0.getClass();
            int iW4 = dc2Var.W(0.0f);
            tg3Var.v = iW;
            tg3Var.w = iW2;
            tg3Var.x = iW3;
            tg3Var.y = iW4;
            xg3 xg3Var = tg3Var.a;
            if (iW < 0 || iW2 < 0 || iW3 < 0 || iW4 < 0) {
                StringBuilder sbN = hi0.n(iW, iW2, "Outsets cannot be negative! Left: ", ", Top: ", ", Right: ");
                sbN.append(iW3);
                sbN.append(", Bottom: ");
                sbN.append(iW4);
                uv3.a(sbN.toString());
            }
            int i4 = xg3Var.w;
            if (iW != i4 || iW2 != xg3Var.x || iW3 != xg3Var.y || iW4 != xg3Var.z) {
                boolean z3 = (iW == i4 && iW2 == xg3Var.x) ? false : true;
                xg3Var.w = iW;
                xg3Var.x = iW2;
                xg3Var.y = iW3;
                xg3Var.z = iW4;
                xg3Var.e();
                if (z3) {
                    xg3Var.d();
                }
            }
            vg3Var.c();
        } else {
            u64Var2 = u64Var2;
            f = 0.0f;
        }
        int i5 = i3 & 4096;
        if (i5 != 0) {
            vg3Var.i0 = v66Var.h0;
        }
        if ((i3 & 1) != 0) {
            tg3 tg3Var2 = vg3Var.U;
            float f2 = v66Var.V;
            xg3 xg3Var2 = tg3Var2.a;
            if (xg3Var2.k != f2) {
                xg3Var2.k = f2;
                xg3Var2.c.setScaleX(f2);
            }
        }
        if ((i3 & 2) != 0) {
            tg3 tg3Var3 = vg3Var.U;
            float f3 = v66Var.W;
            xg3 xg3Var3 = tg3Var3.a;
            if (xg3Var3.l != f3) {
                xg3Var3.l = f3;
                xg3Var3.c.setScaleY(f3);
            }
        }
        if ((i3 & 4) != 0) {
            vg3Var.U.g(v66Var.X);
        }
        if ((i3 & 8) != 0) {
            tg3 tg3Var4 = vg3Var.U;
            float f4 = v66Var.Y;
            xg3 xg3Var4 = tg3Var4.a;
            if (xg3Var4.m != f4) {
                xg3Var4.m = f4;
                xg3Var4.c.setTranslationX(f4);
            }
        }
        if ((i3 & 16) != 0) {
            tg3 tg3Var5 = vg3Var.U;
            float f5 = v66Var.Z;
            xg3 xg3Var5 = tg3Var5.a;
            if (xg3Var5.n != f5) {
                xg3Var5.n = f5;
                xg3Var5.c.setTranslationY(f5);
            }
        }
        if ((i3 & 32) != 0) {
            tg3 tg3Var6 = vg3Var.U;
            float f6 = v66Var.a0;
            xg3 xg3Var6 = tg3Var6.a;
            if (xg3Var6.o != f6) {
                xg3Var6.o = f6;
                xg3Var6.c.setElevation(f6);
                tg3Var6.g = true;
                tg3Var6.a();
            }
            if (v66Var.a0 > f && !vg3Var.n0 && (x83Var2 = vg3Var.Y) != null) {
                x83Var2.c();
            }
        }
        if ((i3 & 64) != 0) {
            tg3 tg3Var7 = vg3Var.U;
            long j2 = v66Var.b0;
            xg3 xg3Var7 = tg3Var7.a;
            if (!ef1.d(j2, xg3Var7.p)) {
                xg3Var7.p = j2;
                xg3Var7.c.setAmbientShadowColor(hw4.j(j2));
            }
        }
        if ((i3 & 128) != 0) {
            tg3 tg3Var8 = vg3Var.U;
            long j3 = v66Var.c0;
            xg3 xg3Var8 = tg3Var8.a;
            if (!ef1.d(j3, xg3Var8.q)) {
                xg3Var8.q = j3;
                xg3Var8.c.setSpotShadowColor(hw4.j(j3));
            }
        }
        if ((i3 & 1024) != 0) {
            tg3 tg3Var9 = vg3Var.U;
            float f7 = v66Var.f0;
            xg3 xg3Var9 = tg3Var9.a;
            if (xg3Var9.t != f7) {
                xg3Var9.t = f7;
                xg3Var9.c.setRotationZ(f7);
            }
        }
        if ((i3 & 256) != 0) {
            tg3 tg3Var10 = vg3Var.U;
            float f8 = v66Var.d0;
            xg3 xg3Var10 = tg3Var10.a;
            if (xg3Var10.r != f8) {
                xg3Var10.r = f8;
                xg3Var10.c.setRotationX(f8);
            }
        }
        if ((i3 & 512) != 0) {
            tg3 tg3Var11 = vg3Var.U;
            float f9 = v66Var.e0;
            xg3 xg3Var11 = tg3Var11.a;
            if (xg3Var11.s != f9) {
                xg3Var11.s = f9;
                xg3Var11.c.setRotationY(f9);
            }
        }
        if ((i3 & 2048) != 0) {
            tg3 tg3Var12 = vg3Var.U;
            float f10 = v66Var.g0;
            xg3 xg3Var12 = tg3Var12.a;
            if (xg3Var12.u != f10) {
                xg3Var12.u = f10;
                xg3Var12.c.setCameraDistance(f10);
            }
        }
        if (i5 != 0) {
            j = 4294967295L;
            boolean zA = qh7.a(vg3Var.i0, qh7.b);
            tg3 tg3Var13 = vg3Var.U;
            if (zA) {
                tg3Var13.h(9205357640488583168L);
                c = ' ';
            } else {
                c = ' ';
                tg3Var13.h((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (vg3Var.i0 & 4294967295L)) * ((int) (vg3Var.Z & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (vg3Var.i0 >> 32)) * ((int) (vg3Var.Z >> 32)))) << 32));
            }
        } else {
            j = 4294967295L;
            c = ' ';
        }
        if ((i3 & 16384) != 0) {
            tg3 tg3Var14 = vg3Var.U;
            boolean z4 = v66Var.j0;
            if (tg3Var14.A != z4) {
                tg3Var14.A = z4;
                tg3Var14.g = true;
                tg3Var14.a();
            }
        }
        if ((131072 & i3) != 0) {
            tg3 tg3Var15 = vg3Var.U;
            p00 p00Var = v66Var.p0;
            xg3 xg3Var13 = tg3Var15.a;
            if (!oz3.d(xg3Var13.E, p00Var)) {
                xg3Var13.E = p00Var;
                RenderNode renderNode = xg3Var13.c;
                if (p00Var != null) {
                    renderEffectO = (RenderEffect) p00Var.b;
                    if (renderEffectO == null) {
                        renderEffectO = p00Var.o();
                        p00Var.b = renderEffectO;
                    }
                } else {
                    renderEffectO = null;
                }
                renderNode.setRenderEffect(renderEffectO);
            }
        }
        if ((262144 & i3) != 0) {
            xg3 xg3Var14 = vg3Var.U.a;
        }
        if ((524288 & i3) != 0) {
            tg3 tg3Var16 = vg3Var.U;
            int i6 = v66Var.q0;
            xg3 xg3Var15 = tg3Var16.a;
            if (xg3Var15.i != i6) {
                xg3Var15.i = i6;
                Paint paint = xg3Var15.e;
                if (paint == null) {
                    paint = new Paint();
                    xg3Var15.e = paint;
                }
                paint.setBlendMode(w1a.c(i6));
                xg3Var15.c();
            }
        }
        if ((32768 & i3) != 0) {
            tg3 tg3Var17 = vg3Var.U;
            int i7 = v66Var.k0;
            if (i7 == 0) {
                i2 = 0;
            } else if (i7 == 1) {
                i2 = 1;
            } else {
                i2 = 2;
                if (i7 != 2) {
                    ev2.r("Not supported composition strategy");
                    return;
                }
            }
            xg3 xg3Var16 = tg3Var17.a;
            if (xg3Var16.F != i2) {
                xg3Var16.F = i2;
                xg3Var16.c();
            }
        }
        if ((i3 & 7963) != 0) {
            vg3Var.k0 = true;
            vg3Var.l0 = true;
        }
        if (oz3.d(vg3Var.j0, v66Var.r0)) {
            i = i3;
            z2 = false;
        } else {
            c89 c89Var = v66Var.r0;
            vg3Var.j0 = c89Var;
            if (c89Var == null) {
                i = i3;
            } else {
                tg3 tg3Var18 = vg3Var.U;
                if (c89Var instanceof de5) {
                    x16 x16Var = ((de5) c89Var).a;
                    float f11 = x16Var.a;
                    float f12 = x16Var.b;
                    i = i3;
                    tg3Var18.j((((long) Float.floatToRawIntBits(f11)) << c) | (((long) Float.floatToRawIntBits(f12)) & j), (((long) Float.floatToRawIntBits(x16Var.c - f11)) << c) | (((long) Float.floatToRawIntBits(x16Var.d - f12)) & j), 0.0f);
                } else {
                    i = i3;
                    if (c89Var instanceof ce5) {
                        zf zfVar = ((ce5) c89Var).a;
                        tg3Var18.k = null;
                        tg3Var18.i = 9205357640488583168L;
                        tg3Var18.h = 0L;
                        tg3Var18.j = f;
                        tg3Var18.g = true;
                        tg3Var18.n = false;
                        tg3Var18.l = zfVar;
                        tg3Var18.a();
                    } else {
                        if (!(c89Var instanceof ee5)) {
                            ev2.m();
                            return;
                        }
                        ee5 ee5Var = (ee5) c89Var;
                        zf zfVar2 = ee5Var.b;
                        if (zfVar2 != null) {
                            tg3Var18.k = null;
                            tg3Var18.i = 9205357640488583168L;
                            tg3Var18.h = 0L;
                            tg3Var18.j = 0.0f;
                            tg3Var18.g = true;
                            tg3Var18.n = false;
                            tg3Var18.l = zfVar2;
                            tg3Var18.a();
                        } else {
                            p86 p86Var = ee5Var.a;
                            tg3Var18.j((((long) Float.floatToRawIntBits(p86Var.a)) << c) | (((long) Float.floatToRawIntBits(p86Var.b)) & j), (((long) Float.floatToRawIntBits(p86Var.b())) << c) | (((long) Float.floatToRawIntBits(p86Var.a())) & j), Float.intBitsToFloat((int) (p86Var.h >> c)));
                        }
                    }
                }
                if (Build.VERSION.SDK_INT < 33 && (((c89Var instanceof ce5) || ((c89Var instanceof ee5) && !py9.g(((ee5) c89Var).a))) && (x83Var = vg3Var.Y) != null)) {
                    x83Var.c();
                }
            }
            z2 = true;
        }
        vg3Var.h0 = v66Var.U;
        if (i != 0 || z2) {
            ViewParent parent = ucVar.getParent();
            if (parent != null) {
                parent.onDescendantInvalidated(ucVar, ucVar);
            }
            if (uc.k()) {
                ucVar.L(0.0f);
            }
        }
        boolean z5 = this.s0;
        this.s0 = v66Var.j0;
        this.w0 = v66Var.X;
        boolean z6 = z54Var2.a == z54Var.a && z54Var2.b == z54Var.b && z54Var2.c == z54Var.c && z54Var2.d == z54Var.d && z54Var2.e == z54Var.e && z54Var2.f == z54Var.f && z54Var2.g == z54Var.g && z54Var2.h == z54Var.h && qh7.a(z54Var2.i, z54Var.i);
        if (!z || (z6 && z5 == this.s0 && !f26Var.U)) {
            u64Var = u64Var2;
        } else {
            u64Var = u64Var2;
            of5 of5Var = u64Var.h0;
            if (of5Var != null) {
                ((uc) of5Var).v(u64Var);
            }
        }
        if (z6) {
            return;
        }
        u64Var.O(this);
        if (u64Var.J0 > 0) {
            uc ucVar2 = (uc) x64.a(u64Var);
            ds1 ds1Var = ucVar2.M0.e;
            ds1Var.getClass();
            if (u64Var.J0 > 0) {
                ((ty4) ds1Var.V).c(u64Var);
                u64Var.I0 = true;
            }
            ucVar2.E(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x017c  */
    public final boolean H1(long j) {
        boolean z;
        boolean z2;
        boolean zD;
        if ((((9187343241974906880L ^ (j & 9187343241974906880L)) - 4294967297L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        nf5 nf5Var = this.N0;
        if (nf5Var == null || !this.s0) {
            return true;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        tg3 tg3Var = ((vg3) nf5Var).U;
        if (tg3Var.A) {
            c89 c89VarD = tg3Var.d();
            if (c89VarD instanceof de5) {
                x16 x16Var = ((de5) c89VarD).a;
                if (x16Var.a > fIntBitsToFloat || fIntBitsToFloat >= x16Var.c || x16Var.b > fIntBitsToFloat2 || fIntBitsToFloat2 >= x16Var.d) {
                    z = false;
                    z2 = true;
                }
                z = false;
                z2 = true;
            } else if (c89VarD instanceof ee5) {
                p86 p86Var = ((ee5) c89VarD).a;
                float f = p86Var.a;
                long j2 = p86Var.f;
                long j3 = p86Var.h;
                long j4 = p86Var.g;
                float f2 = p86Var.d;
                float f3 = p86Var.b;
                z = false;
                float f4 = p86Var.c;
                z2 = true;
                long j5 = p86Var.e;
                if (fIntBitsToFloat >= f && fIntBitsToFloat < f4 && fIntBitsToFloat2 >= f3 && fIntBitsToFloat2 < f2) {
                    int i = (int) (j5 >> 32);
                    int i2 = (int) (j2 >> 32);
                    if (Float.intBitsToFloat(i2) + Float.intBitsToFloat(i) <= p86Var.b()) {
                        int i3 = (int) (j3 >> 32);
                        int i4 = (int) (j4 >> 32);
                        if (Float.intBitsToFloat(i4) + Float.intBitsToFloat(i3) <= p86Var.b()) {
                            int i5 = (int) (j5 & 4294967295L);
                            int i6 = (int) (j3 & 4294967295L);
                            if (Float.intBitsToFloat(i6) + Float.intBitsToFloat(i5) <= p86Var.a()) {
                                int i7 = (int) (j2 & 4294967295L);
                                int i8 = (int) (j4 & 4294967295L);
                                if (Float.intBitsToFloat(i8) + Float.intBitsToFloat(i7) <= p86Var.a()) {
                                    float fIntBitsToFloat3 = Float.intBitsToFloat(i) + f;
                                    float fIntBitsToFloat4 = Float.intBitsToFloat(i5) + f3;
                                    float fIntBitsToFloat5 = f4 - Float.intBitsToFloat(i2);
                                    float fIntBitsToFloat6 = Float.intBitsToFloat(i7) + f3;
                                    float fIntBitsToFloat7 = f4 - Float.intBitsToFloat(i4);
                                    float fIntBitsToFloat8 = f2 - Float.intBitsToFloat(i8);
                                    float fIntBitsToFloat9 = f2 - Float.intBitsToFloat(i6);
                                    float fIntBitsToFloat10 = Float.intBitsToFloat(i3) + f;
                                    if (fIntBitsToFloat < fIntBitsToFloat3 && fIntBitsToFloat2 < fIntBitsToFloat4) {
                                        zD = b3a.d(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, p86Var.e);
                                    } else if (fIntBitsToFloat < fIntBitsToFloat10 && fIntBitsToFloat2 > fIntBitsToFloat9) {
                                        zD = b3a.d(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat10, fIntBitsToFloat9, p86Var.h);
                                    } else if (fIntBitsToFloat <= fIntBitsToFloat5 || fIntBitsToFloat2 >= fIntBitsToFloat6) {
                                        zD = (fIntBitsToFloat <= fIntBitsToFloat7 || fIntBitsToFloat2 <= fIntBitsToFloat8) ? z2 : b3a.d(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat7, fIntBitsToFloat8, p86Var.g);
                                    } else {
                                        zD = b3a.d(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat5, fIntBitsToFloat6, p86Var.f);
                                    }
                                } else {
                                    zf zfVarA = bg.a();
                                    zf.c(zfVarA, p86Var);
                                    zD = b3a.c(zfVarA, fIntBitsToFloat, fIntBitsToFloat2);
                                }
                            } else {
                                zf zfVarA2 = bg.a();
                                zf.c(zfVarA2, p86Var);
                                zD = b3a.c(zfVarA2, fIntBitsToFloat, fIntBitsToFloat2);
                            }
                        } else {
                            zf zfVarA3 = bg.a();
                            zf.c(zfVarA3, p86Var);
                            zD = b3a.c(zfVarA3, fIntBitsToFloat, fIntBitsToFloat2);
                        }
                    } else {
                        zf zfVarA4 = bg.a();
                        zf.c(zfVarA4, p86Var);
                        zD = b3a.c(zfVarA4, fIntBitsToFloat, fIntBitsToFloat2);
                    }
                }
            } else {
                z = false;
                z2 = true;
                if (!(c89VarD instanceof ce5)) {
                    ev2.m();
                    return false;
                }
                zD = b3a.c(((ce5) c89VarD).a, fIntBitsToFloat, fIntBitsToFloat2);
            }
            zD = z;
        } else {
            z = false;
            z2 = true;
        }
        return zD ? z2 : z;
    }

    @Override // defpackage.c64
    public final void I(float[] fArr) {
        of5 of5VarA = x64.a(this.o0);
        z35 z35VarB1 = B1(g8a.d(this));
        E1(z35VarB1, fArr);
        if (of5VarA instanceof uc) {
            ((uc) of5VarA).o(fArr);
            return;
        }
        long jC = z35VarB1.c(0L);
        if ((9223372034707292159L & jC) != 9205357640488583168L) {
            mn4.i(fArr, Float.intBitsToFloat((int) (jC >> 32)), Float.intBitsToFloat((int) (jC & 4294967295L)));
        }
    }

    @Override // defpackage.c64
    public final long L(c64 c64Var, long j) {
        if (c64Var instanceof dh4) {
            dh4 dh4Var = (dh4) c64Var;
            dh4Var.U.o0.p1();
            return dh4Var.L(this, j ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
        }
        z35 z35VarB1 = B1(c64Var);
        z35VarB1.p1();
        z35 z35VarB2 = b1(z35VarB1);
        while (z35VarB1 != z35VarB2) {
            nf5 nf5Var = z35VarB1.N0;
            if (nf5Var != null) {
                vg3 vg3Var = (vg3) nf5Var;
                float[] fArrB = vg3Var.b();
                if (!vg3Var.m0) {
                    j = mn4.b(j, fArrB);
                }
            }
            j = h6a.d(j, z35VarB1.z0);
            z35VarB1 = z35VarB1.q0;
            z35VarB1.getClass();
        }
        return V0(z35VarB2, j);
    }

    @Override // defpackage.ah4
    public final u64 L0() {
        return this.o0;
    }

    @Override // defpackage.ah4
    public final un4 M0() {
        un4 un4Var = this.x0;
        if (un4Var != null) {
            return un4Var;
        }
        ev2.r("Asking for measurement result of unmeasured layout modifier");
        return null;
    }

    @Override // defpackage.ah4
    public final ah4 N0() {
        return this.q0;
    }

    @Override // defpackage.c64
    public final void O(c64 c64Var, float[] fArr) {
        z35 z35VarB1 = B1(c64Var);
        z35VarB1.p1();
        z35 z35VarB2 = b1(z35VarB1);
        mn4.d(fArr);
        z35VarB1.E1(z35VarB2, fArr);
        D1(z35VarB2, fArr);
    }

    @Override // defpackage.ah4
    public final long O0() {
        return this.z0;
    }

    @Override // defpackage.c64
    public final x16 Q(c64 c64Var, boolean z) {
        if (!f1().h0) {
            vv3.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!c64Var.F()) {
            vv3.b("LayoutCoordinates " + c64Var + " is not attached!");
        }
        z35 z35VarB1 = B1(c64Var);
        z35VarB1.p1();
        z35 z35VarB2 = b1(z35VarB1);
        gy4 gy4Var = this.B0;
        if (gy4Var == null) {
            gy4Var = new gy4();
            this.B0 = gy4Var;
        }
        gy4Var.b = 0.0f;
        gy4Var.c = 0.0f;
        gy4Var.d = (int) (c64Var.S() >> 32);
        gy4Var.e = (int) (c64Var.S() & 4294967295L);
        while (z35VarB1 != z35VarB2) {
            z35VarB1.x1(gy4Var, z, false);
            if (gy4Var.b()) {
                return x16.e;
            }
            z35VarB1 = z35VarB1.q0;
            z35VarB1.getClass();
        }
        U0(z35VarB2, gy4Var, z);
        return new x16(gy4Var.b, gy4Var.c, gy4Var.d, gy4Var.e);
    }

    @Override // defpackage.c64
    public final long S() {
        return this.W;
    }

    @Override // defpackage.ah4
    public final void S0() {
        tg3 tg3Var = this.O0;
        long j = this.z0;
        if (tg3Var != null) {
            o0(j, this.A0, tg3Var);
        } else {
            n0(j, this.A0, this.t0);
        }
    }

    @Override // defpackage.c64
    public final long T(long j) {
        if (!f1().h0) {
            vv3.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        p1();
        while (this != null) {
            u64 u64Var = this.o0;
            if (this == ((z35) u64Var.z0.e) && !u64Var.W) {
                long jB = ((uc) x64.a(u64Var)).getRectManager().b(u64Var);
                if (!lx3.b(jB, 9223372034707292159L)) {
                    return h6a.d(j, jB);
                }
            }
            nf5 nf5Var = this.N0;
            if (nf5Var != null) {
                vg3 vg3Var = (vg3) nf5Var;
                float[] fArrB = vg3Var.b();
                if (!vg3Var.m0) {
                    j = mn4.b(j, fArrB);
                }
            }
            j = h6a.d(j, this.z0);
            this = this.q0;
        }
        return j;
    }

    public final void U0(z35 z35Var, gy4 gy4Var, boolean z) {
        if (z35Var == this) {
            return;
        }
        z35 z35Var2 = this.q0;
        if (z35Var2 != null) {
            z35Var2.U0(z35Var, gy4Var, z);
        }
        long j = this.z0;
        float f = (int) (j >> 32);
        gy4Var.b -= f;
        gy4Var.d -= f;
        float f2 = (int) (j & 4294967295L);
        gy4Var.c -= f2;
        gy4Var.e -= f2;
        nf5 nf5Var = this.N0;
        if (nf5Var != null) {
            vg3 vg3Var = (vg3) nf5Var;
            float[] fArrA = vg3Var.a();
            if (!vg3Var.m0) {
                if (fArrA == null) {
                    gy4Var.b = 0.0f;
                    gy4Var.c = 0.0f;
                    gy4Var.d = 0.0f;
                    gy4Var.e = 0.0f;
                } else {
                    mn4.c(fArrA, gy4Var);
                }
            }
            if (this.s0 && z) {
                long j2 = this.W;
                gy4Var.a(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
            }
        }
    }

    public final long V0(z35 z35Var, long j) {
        if (z35Var == this) {
            return j;
        }
        z35 z35Var2 = this.q0;
        return (z35Var2 == null || oz3.d(z35Var, z35Var2)) ? c1(j) : c1(z35Var2.V0(z35Var, j));
    }

    public final long W0(long j) {
        float fL0;
        float fJ0;
        if (g1()) {
            x16 x16Var = this.E0;
            fL0 = x16Var.c - x16Var.a;
        } else {
            fL0 = l0();
        }
        if (g1()) {
            x16 x16Var2 = this.E0;
            fJ0 = x16Var2.d - x16Var2.b;
        } else {
            fJ0 = j0();
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - fL0;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - fJ0;
        float fMax = Math.max(0.0f, fIntBitsToFloat / 2.0f);
        return (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat2 / 2.0f))) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32);
    }

    public final float X0(long j, long j2) {
        if (l0() >= Float.intBitsToFloat((int) (j2 >> 32)) && j0() >= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
            return Float.POSITIVE_INFINITY;
        }
        long jW0 = W0(j2);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jW0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jW0 & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        float fMax = Math.max(0.0f, fIntBitsToFloat3 < 0.0f ? -fIntBitsToFloat3 : fIntBitsToFloat3 - l0());
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat4 < 0.0f ? -fIntBitsToFloat4 : fIntBitsToFloat4 - j0()))) & 4294967295L);
        if (fIntBitsToFloat > 0.0f || fIntBitsToFloat2 > 0.0f) {
            int i = (int) (jFloatToRawIntBits >> 32);
            if (Float.intBitsToFloat(i) <= fIntBitsToFloat) {
                int i2 = (int) (jFloatToRawIntBits & 4294967295L);
                if (Float.intBitsToFloat(i2) <= fIntBitsToFloat2) {
                    float fIntBitsToFloat5 = Float.intBitsToFloat(i);
                    float fIntBitsToFloat6 = Float.intBitsToFloat(i2);
                    return (fIntBitsToFloat6 * fIntBitsToFloat6) + (fIntBitsToFloat5 * fIntBitsToFloat5);
                }
            }
        }
        return Float.POSITIVE_INFINITY;
    }

    public final void Y0(am0 am0Var, tg3 tg3Var) {
        nf5 nf5Var = this.N0;
        if (nf5Var == null) {
            long j = this.z0;
            float f = (int) (j >> 32);
            float f2 = (int) (j & 4294967295L);
            am0Var.g(f, f2);
            Z0(am0Var, tg3Var);
            am0Var.g(-f, -f2);
            return;
        }
        vg3 vg3Var = (vg3) nf5Var;
        cm0 cm0Var = vg3Var.g0;
        vg3Var.g();
        vg3Var.n0 = vg3Var.U.a.o > 0.0f;
        ic1 ic1Var = cm0Var.V;
        ic1Var.E(am0Var);
        ic1Var.W = tg3Var;
        g2a.b(cm0Var, vg3Var.U);
    }

    public final void Z0(am0 am0Var, tg3 tg3Var) {
        z35 z35Var;
        am0 am0Var2;
        tg3 tg3Var2;
        ku4 ku4VarH1 = h1(4);
        if (ku4VarH1 == null) {
            v1(am0Var, tg3Var);
            return;
        }
        u64 u64Var = this.o0;
        u64Var.getClass();
        w64 sharedDrawScope = ((uc) x64.a(u64Var)).getSharedDrawScope();
        long jF = m6a.f(this.W);
        sharedDrawScope.getClass();
        ty4 ty4Var = null;
        while (ku4VarH1 != null) {
            if (ku4VarH1 instanceof kj2) {
                z35Var = this;
                am0Var2 = am0Var;
                tg3Var2 = tg3Var;
                sharedDrawScope.c(am0Var2, jF, z35Var, (kj2) ku4VarH1, tg3Var2);
            } else {
                z35Var = this;
                am0Var2 = am0Var;
                tg3Var2 = tg3Var;
                if ((ku4VarH1.W & 4) != 0 && (ku4VarH1 instanceof qb2)) {
                    int i = 0;
                    for (ku4 ku4Var = ((qb2) ku4VarH1).j0; ku4Var != null; ku4Var = ku4Var.Z) {
                        if ((ku4Var.W & 4) != 0) {
                            i++;
                            if (i == 1) {
                                ku4VarH1 = ku4Var;
                            } else {
                                if (ty4Var == null) {
                                    ty4Var = new ty4(new ku4[16]);
                                }
                                if (ku4VarH1 != null) {
                                    ty4Var.c(ku4VarH1);
                                    ku4VarH1 = null;
                                }
                                ty4Var.c(ku4Var);
                            }
                        }
                    }
                    if (i == 1) {
                    }
                }
                am0Var = am0Var2;
                this = z35Var;
                tg3Var = tg3Var2;
            }
            ku4VarH1 = x99.b(ty4Var);
            am0Var = am0Var2;
            this = z35Var;
            tg3Var = tg3Var2;
        }
    }

    public abstract void a1();

    @Override // defpackage.dc2
    public final float b() {
        return this.o0.s0.b();
    }

    public final z35 b1(z35 z35Var) {
        u64 u64VarU = z35Var.o0;
        u64 u64Var = this.o0;
        if (u64VarU == u64Var) {
            ku4 ku4VarF1 = z35Var.f1();
            ku4 ku4VarF2 = f1();
            if (!ku4VarF2.U.h0) {
                vv3.b("visitLocalAncestors called on an unattached node");
            }
            for (ku4 ku4Var = ku4VarF2.U.Y; ku4Var != null; ku4Var = ku4Var.Y) {
                if ((ku4Var.W & 2) != 0 && ku4Var == ku4VarF1) {
                    return z35Var;
                }
            }
            return this;
        }
        while (u64VarU.j0 > u64Var.j0) {
            u64VarU = u64VarU.u();
            u64VarU.getClass();
        }
        u64 u64VarU2 = u64Var;
        while (u64VarU2.j0 > u64VarU.j0) {
            u64VarU2 = u64VarU2.u();
            u64VarU2.getClass();
        }
        while (u64VarU != u64VarU2) {
            u64VarU = u64VarU.u();
            u64VarU2 = u64VarU2.u();
            if (u64VarU == null || u64VarU2 == null) {
                ev2.o("layouts are not part of the same hierarchy");
                return null;
            }
        }
        if (u64VarU2 != u64Var) {
            if (u64VarU != z35Var.o0) {
                return (bw3) u64VarU.z0.d;
            }
            return z35Var;
        }
        return this;
    }

    @Override // defpackage.c64
    public final long c(long j) {
        if (!f1().h0) {
            vv3.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return ((uc) x64.a(this.o0)).p(T(j));
    }

    public final long c1(long j) {
        long j2 = this.z0;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - ((int) (j2 >> 32));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        nf5 nf5Var = this.N0;
        if (nf5Var != null) {
            vg3 vg3Var = (vg3) nf5Var;
            float[] fArrA = vg3Var.a();
            if (fArrA == null) {
                return 9187343241974906880L;
            }
            if (!vg3Var.m0) {
                return mn4.b(jFloatToRawIntBits, fArrA);
            }
        }
        return jFloatToRawIntBits;
    }

    public abstract ch4 d1();

    public final long e1() {
        return this.u0.g0(this.o0.u0.g());
    }

    public abstract ku4 f1();

    public final boolean g1() {
        return this.G0 && !this.E0.g();
    }

    @Override // defpackage.fz3
    public final d64 getLayoutDirection() {
        return this.o0.t0;
    }

    public final ku4 h1(int i) {
        boolean zG = a45.g(i);
        ku4 ku4VarF1 = f1();
        if (!zG && (ku4VarF1 = ku4VarF1.Y) == null) {
            return null;
        }
        for (ku4 ku4VarI1 = i1(zG); ku4VarI1 != null && (ku4VarI1.X & i) != 0; ku4VarI1 = ku4VarI1.Z) {
            if ((ku4VarI1.W & i) != 0) {
                return ku4VarI1;
            }
            if (ku4VarI1 == ku4VarF1) {
                return null;
            }
        }
        return null;
    }

    @Override // defpackage.c64
    public final long i(long j) {
        if (!f1().h0) {
            vv3.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        c64 c64VarD = g8a.d(this);
        uc ucVar = (uc) x64.a(this.o0);
        ucVar.A();
        return L(c64VarD, p95.g(mn4.b(j, ucVar.S0), c64VarD.T(0L)));
    }

    public final ku4 i1(boolean z) {
        ku4 ku4VarF1;
        gb gbVar = this.o0.z0;
        if (((z35) gbVar.e) == this) {
            return (ku4) gbVar.g;
        }
        z35 z35Var = this.q0;
        if (!z) {
            if (z35Var != null) {
                return z35Var.f1();
            }
            return null;
        }
        if (z35Var == null || (ku4VarF1 = z35Var.f1()) == null) {
            return null;
        }
        return ku4VarF1.Z;
    }

    public final void j1(ku4 ku4Var, y35 y35Var, long j, jk3 jk3Var, int i, boolean z) {
        if (ku4Var == null) {
            m1(y35Var, j, jk3Var, i, z);
            return;
        }
        if (!y35Var.e(ku4Var)) {
            j1(k49.b(ku4Var, y35Var.c()), y35Var, j, jk3Var, i, z);
            return;
        }
        int i2 = jk3Var.W;
        yx4 yx4Var = jk3Var.U;
        jk3Var.c(i2 + 1, yx4Var.b);
        jk3Var.W++;
        yx4Var.a(ku4Var);
        jk3Var.V.a(r3a.b(-1.0f, z, false));
        j1(k49.b(ku4Var, y35Var.c()), y35Var, j, jk3Var, i, z);
        jk3Var.W = i2;
    }

    @Override // defpackage.c64
    public final long k(long j) {
        long jT = T(j);
        uc ucVar = (uc) x64.a(this.o0);
        ucVar.A();
        return mn4.b(jT, ucVar.R0);
    }

    public final void k1(ku4 ku4Var, y35 y35Var, long j, jk3 jk3Var, int i, boolean z, float f) {
        if (ku4Var == null) {
            m1(y35Var, j, jk3Var, i, z);
            return;
        }
        if (!y35Var.e(ku4Var)) {
            k1(k49.b(ku4Var, y35Var.c()), y35Var, j, jk3Var, i, z, f);
            return;
        }
        int i2 = jk3Var.W;
        yx4 yx4Var = jk3Var.U;
        jk3Var.c(i2 + 1, yx4Var.b);
        jk3Var.W++;
        yx4Var.a(ku4Var);
        jk3Var.V.a(r3a.b(f, z, false));
        u1(k49.b(ku4Var, y35Var.c()), y35Var, j, jk3Var, i, z, f, true);
        jk3Var.W = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [ku4] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [ku4] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [ty4] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [ty4] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v4 */
    @Override // defpackage.tl5, defpackage.nn4
    public final Object l() {
        u64 u64Var = this.o0;
        if (!u64Var.z0.j(64)) {
            return null;
        }
        f1();
        Object objV0 = null;
        for (ku4 ku4Var = (w77) u64Var.z0.f; ku4Var != null; ku4Var = ku4Var.Y) {
            if ((ku4Var.W & 64) != 0) {
                ?? B = ku4Var;
                ?? ty4Var = 0;
                while (B != 0) {
                    if (B instanceof ki5) {
                        objV0 = ((ki5) B).v0(objV0);
                    } else if ((B.W & 64) != 0 && (B instanceof qb2)) {
                        ku4 ku4Var2 = ((qb2) B).j0;
                        int i = 0;
                        B = B;
                        ty4Var = ty4Var;
                        while (ku4Var2 != null) {
                            if ((ku4Var2.W & 64) != 0) {
                                i++;
                                ty4Var = ty4Var;
                                if (i == 1) {
                                    B = ku4Var2;
                                } else {
                                    if (ty4Var == 0) {
                                        ty4Var = new ty4(new ku4[16]);
                                    }
                                    if (B != 0) {
                                        ty4Var.c(B);
                                        B = 0;
                                    }
                                    ty4Var.c(ku4Var2);
                                }
                            }
                            ku4Var2 = ku4Var2.Z;
                            B = B;
                            ty4Var = ty4Var;
                        }
                        if (i == 1) {
                        }
                    }
                    B = x99.b(ty4Var);
                }
            }
        }
        return objV0;
    }

    public final void l1(y35 y35Var, long j, jk3 jk3Var, int i, boolean z) {
        boolean z2;
        boolean z3;
        ku4 ku4VarH1 = h1(y35Var.c());
        if (!H1(j)) {
            if (i == 1) {
                float fX0 = X0(j, e1());
                if ((Float.floatToRawIntBits(fX0) & Integer.MAX_VALUE) < 2139095040) {
                    if (jk3Var.W != jk3Var.U.b - 1) {
                        if (kc9.a(jk3Var.b(), r3a.b(fX0, false, false)) <= 0) {
                            return;
                        }
                    }
                    k1(ku4VarH1, y35Var, j, jk3Var, i, false, fX0);
                    return;
                }
                return;
            }
            return;
        }
        if (ku4VarH1 == null) {
            m1(y35Var, j, jk3Var, i, z);
            return;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        if (fIntBitsToFloat >= 0.0f && fIntBitsToFloat2 >= 0.0f && fIntBitsToFloat < l0() && fIntBitsToFloat2 < j0()) {
            j1(ku4VarH1, y35Var, j, jk3Var, i, z);
            return;
        }
        float fX1 = i == 1 ? X0(j, e1()) : Float.POSITIVE_INFINITY;
        if ((Float.floatToRawIntBits(fX1) & Integer.MAX_VALUE) < 2139095040) {
            if (jk3Var.W != jk3Var.U.b - 1) {
                z2 = z;
                if (kc9.a(jk3Var.b(), r3a.b(fX1, z2, false)) > 0) {
                }
                u1(ku4VarH1, y35Var, j, jk3Var, i, z2, fX1, z3);
            }
            z2 = z;
            z3 = true;
            u1(ku4VarH1, y35Var, j, jk3Var, i, z2, fX1, z3);
        }
        z2 = z;
        z3 = false;
        u1(ku4VarH1, y35Var, j, jk3Var, i, z2, fX1, z3);
    }

    @Override // defpackage.c64
    public final c64 m() {
        boolean z = f1().h0;
        u64 u64Var = this.o0;
        if (!z) {
            StringBuilder sb = new StringBuilder("LayoutCoordinate operations are only valid when isAttached is true");
            for (u64 u64VarU = u64Var; u64VarU != null; u64VarU = u64VarU.u()) {
                sb.append("\n|");
                sb.append(u64VarU);
                sb.append(" isAttached=");
                sb.append(u64VarU.I());
                sb.append(" modifier=");
                sb.append(u64VarU.E0);
                sb.append(" tail=");
                sb.append(f1());
            }
            vv3.b(sb.toString());
        }
        p1();
        return ((z35) u64Var.z0.e).q0;
    }

    public void m1(y35 y35Var, long j, jk3 jk3Var, int i, boolean z) {
        z35 z35Var = this.p0;
        if (z35Var != null) {
            z35Var.l1(y35Var, z35Var.c1(j), jk3Var, i, z);
        }
    }

    public final void n1() {
        nf5 nf5Var = this.N0;
        if (nf5Var != null) {
            ((vg3) nf5Var).c();
            return;
        }
        z35 z35Var = this.q0;
        if (z35Var != null) {
            z35Var.n1();
        }
    }

    @Override // defpackage.dc2
    public final float o() {
        return this.o0.s0.o();
    }

    @Override // defpackage.tl5
    public abstract void o0(long j, float f, tg3 tg3Var);

    public final boolean o1() {
        if (this.N0 != null && this.w0 <= 0.0f) {
            return true;
        }
        z35 z35Var = this.q0;
        if (z35Var != null) {
            return z35Var.o1();
        }
        return false;
    }

    public final void p1() {
        this.o0.A0.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [ku4] */
    /* JADX WARN: Type inference failed for: r7v7, types: [ku4] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [ty4] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [ty4] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public final void q1() {
        ku4 ku4VarF1;
        boolean zG = a45.g(128);
        ku4 ku4VarI1 = i1(zG);
        if (ku4VarI1 == null || (ku4VarI1.U.X & 128) == 0) {
            return;
        }
        dw6 dw6VarD = x4a.d();
        z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
        dw6 dw6VarE = x4a.e(dw6VarD);
        try {
            if (!zG) {
                ku4VarF1 = f1().Y;
                if (ku4VarF1 == null) {
                }
                x4a.g(dw6VarD, dw6VarE, z83VarE);
            }
            ku4VarF1 = f1();
            for (ku4 ku4VarI2 = i1(zG); ku4VarI2 != null && (ku4VarI2.X & 128) != 0; ku4VarI2 = ku4VarI2.Z) {
                if ((ku4VarI2.W & 128) != 0) {
                    ?? B = ku4VarI2;
                    ?? ty4Var = 0;
                    while (B != 0) {
                        if (B instanceof zn4) {
                            ((zn4) B).c(this.W);
                        } else if ((B.W & 128) != 0 && (B instanceof qb2)) {
                            ku4 ku4Var = ((qb2) B).j0;
                            int i = 0;
                            B = B;
                            ty4Var = ty4Var;
                            while (ku4Var != null) {
                                if ((ku4Var.W & 128) != 0) {
                                    i++;
                                    ty4Var = ty4Var;
                                    if (i == 1) {
                                        B = ku4Var;
                                    } else {
                                        if (ty4Var == 0) {
                                            ty4Var = new ty4(new ku4[16]);
                                        }
                                        if (B != 0) {
                                            ty4Var.c(B);
                                            B = 0;
                                        }
                                        ty4Var.c(ku4Var);
                                    }
                                }
                                ku4Var = ku4Var.Z;
                                B = B;
                                ty4Var = ty4Var;
                            }
                            if (i == 1) {
                            }
                        }
                        B = x99.b(ty4Var);
                    }
                }
                if (ku4VarI2 == ku4VarF1) {
                    break;
                }
            }
            x4a.g(dw6VarD, dw6VarE, z83VarE);
        } catch (Throwable th) {
            x4a.g(dw6VarD, dw6VarE, z83VarE);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [ku4] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [ku4] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [ty4] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [ty4] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void r1() {
        boolean zG = a45.g(4194304);
        ku4 ku4VarF1 = f1();
        if (!zG && (ku4VarF1 = ku4VarF1.Y) == null) {
            return;
        }
        for (ku4 ku4VarI1 = i1(zG); ku4VarI1 != null && (ku4VarI1.X & 4194304) != 0; ku4VarI1 = ku4VarI1.Z) {
            if ((ku4VarI1.W & 4194304) != 0) {
                ?? B = ku4VarI1;
                ?? ty4Var = 0;
                while (B != 0) {
                    if (B instanceof a64) {
                        ((a64) B).s(this);
                    } else if ((B.W & 4194304) != 0 && (B instanceof qb2)) {
                        ku4 ku4Var = ((qb2) B).j0;
                        int i = 0;
                        B = B;
                        ty4Var = ty4Var;
                        while (ku4Var != null) {
                            if ((ku4Var.W & 4194304) != 0) {
                                i++;
                                ty4Var = ty4Var;
                                if (i == 1) {
                                    B = ku4Var;
                                } else {
                                    if (ty4Var == 0) {
                                        ty4Var = new ty4(new ku4[16]);
                                    }
                                    if (B != 0) {
                                        ty4Var.c(B);
                                        B = 0;
                                    }
                                    ty4Var.c(ku4Var);
                                }
                            }
                            ku4Var = ku4Var.Z;
                            B = B;
                            ty4Var = ty4Var;
                        }
                        if (i == 1) {
                        }
                    }
                    B = x99.b(ty4Var);
                }
            }
            if (ku4VarI1 == ku4VarF1) {
                return;
            }
        }
    }

    public final void s1() {
        this.r0 = true;
        this.L0.c();
        y1();
        if (lx3.b(this.z0, 0L)) {
            return;
        }
        this.o0.O(this);
    }

    public final void t1() {
        boolean zG = a45.g(1048576);
        ku4 ku4VarI1 = i1(zG);
        if (ku4VarI1 == null || (ku4VarI1.U.X & 1048576) == 0) {
            return;
        }
        ku4 ku4VarF1 = f1();
        if (!zG && (ku4VarF1 = ku4VarF1.Y) == null) {
            return;
        }
        for (ku4 ku4VarI2 = i1(zG); ku4VarI2 != null && (ku4VarI2.X & 1048576) != 0; ku4VarI2 = ku4VarI2.Z) {
            if ((ku4VarI2.W & 1048576) != 0) {
                ku4 ku4VarB = ku4VarI2;
                ty4 ty4Var = null;
                while (ku4VarB != null) {
                    if (ku4VarB instanceof b53) {
                    } else if ((ku4VarB.W & 1048576) != 0 && (ku4VarB instanceof qb2)) {
                        int i = 0;
                        for (ku4 ku4Var = ((qb2) ku4VarB).j0; ku4Var != null; ku4Var = ku4Var.Z) {
                            if ((ku4Var.W & 1048576) != 0) {
                                i++;
                                if (i == 1) {
                                    ku4VarB = ku4Var;
                                } else {
                                    if (ty4Var == null) {
                                        ty4Var = new ty4(new ku4[16]);
                                    }
                                    if (ku4VarB != null) {
                                        ty4Var.c(ku4VarB);
                                        ku4VarB = null;
                                    }
                                    ty4Var.c(ku4Var);
                                }
                            }
                        }
                        if (i == 1) {
                        }
                    }
                    ku4VarB = x99.b(ty4Var);
                }
            }
            if (ku4VarI2 == ku4VarF1) {
                return;
            }
        }
    }

    @Override // defpackage.c64
    public final long u(c64 c64Var, long j) {
        return L(c64Var, j);
    }

    /* JADX WARN: Code duplicated, block: B:73:0x01d0 A[PHI: r4
      0x01d0: PHI (r4v12 ??) = (r4v1 ??), (r4v1 ??), (r4v14 ??) binds: [B:55:0x019a, B:57:0x019e, B:71:0x01c7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [ku4] */
    /* JADX WARN: Type inference failed for: r3v18, types: [ku4] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v12, types: [ty4] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16, types: [ty4] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    public final void u1(ku4 ku4Var, y35 y35Var, long j, jk3 jk3Var, int i, boolean z, float f, boolean z2) {
        ?? B;
        if (ku4Var == null) {
            m1(y35Var, j, jk3Var, i, z);
            return;
        }
        if (!y35Var.e(ku4Var)) {
            u1(k49.b(ku4Var, y35Var.c()), y35Var, j, jk3Var, i, z, f, z2);
            return;
        }
        int i2 = i;
        char c = 3;
        if (i2 == 3 || i2 == 4) {
            ?? r3 = ku4Var;
            ?? ty4Var = 0;
            while (r3 != 0) {
                int i3 = 0;
                if (r3 instanceof oq5) {
                    long jU = ((oq5) r3).u();
                    int i4 = (int) (j >> 32);
                    float fIntBitsToFloat = Float.intBitsToFloat(i4);
                    u64 u64Var = this.o0;
                    d64 d64Var = u64Var.t0;
                    int i5 = eh7.b;
                    long j2 = Long.MIN_VALUE & jU;
                    d64 d64Var2 = d64.U;
                    if (fIntBitsToFloat < (-((j2 == 0 || d64Var == d64Var2) ? wd1.q(0, jU) : wd1.q(2, jU)))) {
                        break;
                    }
                    if (Float.intBitsToFloat(i4) >= l0() + ((j2 == 0 || u64Var.t0 == d64Var2) ? wd1.q(2, jU) : wd1.q(0, jU))) {
                        break;
                    }
                    int i6 = (int) (j & 4294967295L);
                    float fIntBitsToFloat2 = Float.intBitsToFloat(i6);
                    int i7 = eh7.b;
                    if (fIntBitsToFloat2 < (-wd1.q(1, jU))) {
                        break;
                    }
                    if (Float.intBitsToFloat(i6) >= wd1.q(3, jU) + j0()) {
                        break;
                    }
                    px4 px4Var = jk3Var.V;
                    yx4 yx4Var = jk3Var.U;
                    int i8 = jk3Var.W;
                    int i9 = yx4Var.b;
                    if (i8 == i9 - 1) {
                        jk3Var.c(i8 + 1, i9);
                        jk3Var.W++;
                        yx4Var.a(ku4Var);
                        px4Var.a(r3a.b(0.0f, z, true));
                        u1(k49.b(ku4Var, y35Var.c()), y35Var, j, jk3Var, i2, z, f, z2);
                        jk3Var.W = i8;
                        return;
                    }
                    long jB = jk3Var.b();
                    int i10 = jk3Var.W;
                    if (!kc9.e(jB)) {
                        if (kc9.c(jB) > 0.0f) {
                            int i11 = jk3Var.W;
                            jk3Var.c(i11 + 1, yx4Var.b);
                            jk3Var.W++;
                            yx4Var.a(ku4Var);
                            px4Var.a(r3a.b(0.0f, z, true));
                            u1(k49.b(ku4Var, y35Var.c()), y35Var, j, jk3Var, i, z, f, z2);
                            jk3Var.W = i11;
                            return;
                        }
                        return;
                    }
                    int i12 = yx4Var.b;
                    int i13 = i12 - 1;
                    jk3Var.W = i13;
                    jk3Var.c(i12, yx4Var.b);
                    jk3Var.W++;
                    yx4Var.a(ku4Var);
                    px4Var.a(r3a.b(0.0f, z, true));
                    u1(k49.b(ku4Var, y35Var.c()), y35Var, j, jk3Var, i, z, f, z2);
                    jk3Var.W = i13;
                    if (kc9.c(jk3Var.b()) < 0.0f) {
                        jk3Var.c(i10 + 1, jk3Var.W + 1);
                    }
                    jk3Var.W = i10;
                    return;
                }
                char c2 = c;
                if ((r3.W & 16) == 0 || !(r3 instanceof qb2)) {
                    B = x99.b(ty4Var);
                } else {
                    ku4 ku4Var2 = ((qb2) r3).j0;
                    B = r3;
                    ty4Var = ty4Var;
                    while (ku4Var2 != null) {
                        if ((ku4Var2.W & 16) != 0) {
                            i3++;
                            ty4Var = ty4Var;
                            if (i3 == 1) {
                                B = ku4Var2;
                            } else {
                                if (ty4Var == 0) {
                                    ty4Var = new ty4(new ku4[16]);
                                }
                                if (B != 0) {
                                    ty4Var.c(B);
                                    B = 0;
                                }
                                ty4Var.c(ku4Var2);
                            }
                        }
                        ku4Var2 = ku4Var2.Z;
                        B = B;
                        ty4Var = ty4Var;
                    }
                    if (i3 != 1) {
                        B = x99.b(ty4Var);
                    }
                }
                i2 = i;
                c = c2;
                r3 = B;
                ty4Var = ty4Var;
            }
        }
        if (z2) {
            k1(ku4Var, y35Var, j, jk3Var, i, z, f);
        } else {
            A1(ku4Var, y35Var, j, jk3Var, i, z, f);
        }
    }

    public abstract void v1(am0 am0Var, tg3 tg3Var);

    public final void w1(long j, float f, z83 z83Var, tg3 tg3Var) {
        int i = 0;
        u64 u64Var = this.o0;
        if (tg3Var != null) {
            if (z83Var != null) {
                vv3.a("both ways to create layers shouldn't be used together");
            }
            if (this.O0 != tg3Var) {
                this.O0 = null;
                F1(null, false);
                this.O0 = tg3Var;
            }
            if (this.N0 == null) {
                of5 of5VarA = x64.a(u64Var);
                ow4 ow4Var = this.K0;
                if (ow4Var == null) {
                    ow4 ow4Var2 = new ow4(5, this, new w35(this, i));
                    this.K0 = ow4Var2;
                    ow4Var = ow4Var2;
                }
                w35 w35Var = this.L0;
                nf5 nf5VarF = ((uc) of5VarA).f(ow4Var, w35Var, tg3Var);
                vg3 vg3Var = (vg3) nf5VarF;
                vg3Var.e(this.W);
                vg3Var.d(j);
                this.N0 = nf5VarF;
                u64Var.D0 = true;
                w35Var.c();
            }
        } else {
            if (this.O0 != null) {
                this.O0 = null;
                F1(null, false);
            }
            F1(z83Var, false);
        }
        if (!lx3.b(this.z0, j)) {
            ((uc) x64.a(u64Var)).L(-4.0f);
            this.z0 = j;
            nf5 nf5Var = this.N0;
            if (nf5Var != null) {
                ((vg3) nf5Var).d(j);
            } else {
                z35 z35Var = this.q0;
                if (z35Var != null) {
                    z35Var.n1();
                }
            }
            u64Var.O(this);
            ah4.Q0(this);
            of5 of5Var = u64Var.h0;
            if (of5Var != null) {
                ((uc) of5Var).v(u64Var);
            }
        }
        this.A0 = f;
        if (this == ((z35) u64Var.z0.e) && !this.i0) {
            ((uc) x64.a(u64Var)).getRectManager().h(u64Var);
        }
        if (this.i0) {
            return;
        }
        z0(M0());
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0082  */
    public final void x1(gy4 gy4Var, boolean z, boolean z2) {
        long jFloatToRawIntBits;
        nf5 nf5Var = this.N0;
        if (nf5Var != null) {
            if (this.s0) {
                if (z2) {
                    long jE1 = e1();
                    float f = gy4Var.b;
                    float f2 = gy4Var.c;
                    if (gy4Var.d >= 0.0f) {
                        long j = this.W;
                        if (f > ((int) (j >> 32)) || gy4Var.e < 0.0f || f2 > ((int) (j & 4294967295L))) {
                            jFloatToRawIntBits = 0;
                        } else {
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (jE1 >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jE1 & 4294967295L));
                            float f3 = (fIntBitsToFloat - (gy4Var.d - gy4Var.b)) / 2.0f;
                            if (f3 > 0.0f) {
                                f -= f3;
                            } else {
                                float f4 = (-fIntBitsToFloat) / 2.0f;
                                if (f < f4) {
                                    f = f4;
                                }
                            }
                            float f5 = (fIntBitsToFloat2 - (gy4Var.e - gy4Var.c)) / 2.0f;
                            if (f5 > 0.0f) {
                                f2 -= f5;
                            } else {
                                float f6 = (-fIntBitsToFloat2) / 2.0f;
                                if (f2 < f6) {
                                    f2 = f6;
                                }
                            }
                            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
                        }
                    } else {
                        jFloatToRawIntBits = 0;
                    }
                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
                    float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
                    long j2 = this.W;
                    float f7 = (int) (j2 >> 32);
                    int i = (int) (jE1 >> 32);
                    float f8 = (int) (j2 & 4294967295L);
                    int i2 = (int) (jE1 & 4294967295L);
                    gy4Var.a(fIntBitsToFloat3, fIntBitsToFloat4, Math.min(Float.intBitsToFloat(i) + f7, Math.max(f7, Float.intBitsToFloat(i) + fIntBitsToFloat3)), Math.min(Float.intBitsToFloat(i2) + f8, Math.max(f8, Float.intBitsToFloat(i2) + fIntBitsToFloat4)));
                } else if (z) {
                    long j3 = this.W;
                    gy4Var.a(0.0f, 0.0f, (int) (j3 >> 32), (int) (j3 & 4294967295L));
                }
                if (gy4Var.b()) {
                    return;
                }
            }
            vg3 vg3Var = (vg3) nf5Var;
            float[] fArrB = vg3Var.b();
            if (!vg3Var.m0) {
                if (fArrB == null) {
                    gy4Var.b = 0.0f;
                    gy4Var.c = 0.0f;
                    gy4Var.d = 0.0f;
                    gy4Var.e = 0.0f;
                } else {
                    mn4.c(fArrB, gy4Var);
                }
            }
        }
        long j4 = this.z0;
        float f9 = (int) (j4 >> 32);
        gy4Var.b += f9;
        gy4Var.d += f9;
        float f10 = (int) (j4 & 4294967295L);
        gy4Var.c += f10;
        gy4Var.e += f10;
    }

    public final void y1() {
        if (this.N0 != null) {
            if (this.O0 != null) {
                this.O0 = null;
            }
            F1(null, false);
            this.o0.V(false);
        }
    }

    @Override // defpackage.c64
    public final long z(long j) {
        if (!f1().h0) {
            vv3.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return L(g8a.d(this), ((uc) x64.a(this.o0)).F(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [ku4] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [ku4] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [ty4] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [ty4] */
    public final void z1(un4 un4Var) {
        z35 z35Var;
        un4 un4Var2 = this.x0;
        if (un4Var != un4Var2) {
            this.x0 = un4Var;
            u64 u64Var = this.o0;
            int i = 0;
            if (un4Var2 == null || un4Var.c() != un4Var2.c() || un4Var.b() != un4Var2.b()) {
                int iC = un4Var.c();
                int iB = un4Var.b();
                nf5 nf5Var = this.N0;
                if (nf5Var != null) {
                    ((vg3) nf5Var).e((((long) iC) << 32) | (((long) iB) & 4294967295L));
                } else if (u64Var.J() && (z35Var = this.q0) != null) {
                    z35Var.n1();
                }
                q0((((long) iB) & 4294967295L) | (((long) iC) << 32));
                if (this.t0 != null) {
                    G1(false);
                }
                boolean zG = a45.g(4);
                ku4 ku4VarF1 = f1();
                if (zG || (ku4VarF1 = ku4VarF1.Y) != null) {
                    for (ku4 ku4VarI1 = i1(zG); ku4VarI1 != null && (ku4VarI1.X & 4) != 0; ku4VarI1 = ku4VarI1.Z) {
                        if ((ku4VarI1.W & 4) != 0) {
                            ?? B = ku4VarI1;
                            ?? ty4Var = 0;
                            while (B != 0) {
                                if (B instanceof kj2) {
                                    ((kj2) B).w0();
                                } else if ((B.W & 4) != 0 && (B instanceof qb2)) {
                                    ku4 ku4Var = ((qb2) B).j0;
                                    int i2 = 0;
                                    B = B;
                                    ty4Var = ty4Var;
                                    while (ku4Var != null) {
                                        if ((ku4Var.W & 4) != 0) {
                                            i2++;
                                            ty4Var = ty4Var;
                                            if (i2 == 1) {
                                                B = ku4Var;
                                            } else {
                                                if (ty4Var == 0) {
                                                    ty4Var = new ty4(new ku4[16]);
                                                }
                                                if (B != 0) {
                                                    ty4Var.c(B);
                                                    B = 0;
                                                }
                                                ty4Var.c(ku4Var);
                                            }
                                        }
                                        ku4Var = ku4Var.Z;
                                        B = B;
                                        ty4Var = ty4Var;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                B = x99.b(ty4Var);
                            }
                        }
                        if (ku4VarI1 == ku4VarF1) {
                            break;
                        }
                    }
                }
                of5 of5Var = u64Var.h0;
                if (of5Var != null) {
                    ((uc) of5Var).v(u64Var);
                }
                u64Var.O(this);
            }
            ux4 ux4Var = this.y0;
            if ((ux4Var == null || ux4Var.e == 0) && un4Var.a().isEmpty()) {
                return;
            }
            ux4 ux4Var2 = this.y0;
            Map mapA = un4Var.a();
            if (ux4Var2 != null && ux4Var2.e == mapA.size()) {
                Object[] objArr = ux4Var2.b;
                int[] iArr = ux4Var2.c;
                long[] jArr = ux4Var2.a;
                int length = jArr.length - 2;
                if (length < 0) {
                    return;
                }
                int i3 = 0;
                loop0: while (true) {
                    long j = jArr[i3];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = i; i5 < i4; i5++) {
                            if ((255 & j) < 128) {
                                int i6 = (i3 << 3) + i5;
                                Object obj = objArr[i6];
                                int i7 = iArr[i6];
                                Integer num = (Integer) mapA.get((p9) obj);
                                if (num == null || num.intValue() != i7) {
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i4 != 8) {
                            return;
                        }
                    }
                    if (i3 == length) {
                        return;
                    }
                    i3++;
                    i = 0;
                }
            }
            u64Var.A0.p.s0.f();
            ux4 ux4Var3 = this.y0;
            if (ux4Var3 == null) {
                ux4 ux4Var4 = z85.a;
                ux4Var3 = new ux4();
                this.y0 = ux4Var3;
            }
            ux4Var3.a();
            for (Map.Entry entry : un4Var.a().entrySet()) {
                ux4Var3.g(((Number) entry.getValue()).intValue(), entry.getKey());
            }
        }
    }

    @Override // defpackage.ah4
    public final c64 C0() {
        return this;
    }
}

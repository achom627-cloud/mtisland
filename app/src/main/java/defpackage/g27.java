package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.widget.EdgeEffect;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g27 extends qb2 implements kj2 {
    public final ie k0;
    public final tm2 l0;
    public RenderNode m0;

    public g27(l67 l67Var, ie ieVar, tm2 tm2Var) {
        this.k0 = ieVar;
        this.l0 = tm2Var;
        X0(l67Var);
    }

    public static boolean a1(float f, EdgeEffect edgeEffect, Canvas canvas) {
        if (f == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int iSave = canvas.save();
        canvas.rotate(f);
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    /* JADX WARN: Code duplicated, block: B:139:0x0277 A[PHI: r20
      0x0277: PHI (r20v2 boolean) = (r20v1 boolean), (r20v12 boolean) binds: [B:121:0x0235, B:129:0x0250] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:168:0x02e4 A[PHI: r20
      0x02e4: PHI (r20v4 boolean) = (r20v3 boolean), (r20v9 boolean) binds: [B:150:0x02a2, B:158:0x02be] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.kj2
    public final void T(w64 w64Var) {
        long j;
        boolean zA1;
        vd5 vd5Var;
        vd5 vd5Var2;
        vd5 vd5Var3;
        boolean z;
        float distance;
        float distance2;
        float distance3;
        float distance4;
        cm0 cm0Var = w64Var.U;
        long jD = cm0Var.d();
        ie ieVar = this.k0;
        boolean zA = ht6.a(ieVar.g, 0L);
        boolean zA2 = ht6.a(jD, ieVar.g);
        ieVar.g = jD;
        if (!zA2) {
            tm2 tm2Var = ieVar.c;
            long jI = (((long) ln4.i(Float.intBitsToFloat((int) (jD & 4294967295L)))) & 4294967295L) | (((long) ln4.i(Float.intBitsToFloat((int) (jD >> 32)))) << 32);
            tm2Var.c = jI;
            EdgeEffect edgeEffect = tm2Var.d;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (jI >> 32), (int) (jI & 4294967295L));
            }
            EdgeEffect edgeEffect2 = tm2Var.e;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (jI >> 32), (int) (jI & 4294967295L));
            }
            EdgeEffect edgeEffect3 = tm2Var.f;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (jI & 4294967295L), (int) (jI >> 32));
            }
            EdgeEffect edgeEffect4 = tm2Var.g;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (jI & 4294967295L), (int) (jI >> 32));
            }
            EdgeEffect edgeEffect5 = tm2Var.h;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (jI >> 32), (int) (jI & 4294967295L));
            }
            EdgeEffect edgeEffect6 = tm2Var.i;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (jI >> 32), (int) (jI & 4294967295L));
            }
            EdgeEffect edgeEffect7 = tm2Var.j;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (jI & 4294967295L), (int) (jI >> 32));
            }
            EdgeEffect edgeEffect8 = tm2Var.k;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (jI & 4294967295L), (int) (jI >> 32));
            }
        }
        if (!zA && !zA2) {
            ieVar.a();
        }
        Canvas canvasA = zb.a(cm0Var.V.q());
        ieVar.d.getValue();
        if (ht6.f(cm0Var.d())) {
            w64Var.a();
            return;
        }
        boolean zIsHardwareAccelerated = canvasA.isHardwareAccelerated();
        tm2 tm2Var2 = this.l0;
        if (!zIsHardwareAccelerated) {
            EdgeEffect edgeEffect9 = tm2Var2.d;
            if (edgeEffect9 != null) {
                edgeEffect9.finish();
            }
            EdgeEffect edgeEffect10 = tm2Var2.e;
            if (edgeEffect10 != null) {
                edgeEffect10.finish();
            }
            EdgeEffect edgeEffect11 = tm2Var2.f;
            if (edgeEffect11 != null) {
                edgeEffect11.finish();
            }
            EdgeEffect edgeEffect12 = tm2Var2.g;
            if (edgeEffect12 != null) {
                edgeEffect12.finish();
            }
            EdgeEffect edgeEffect13 = tm2Var2.h;
            if (edgeEffect13 != null) {
                edgeEffect13.finish();
            }
            EdgeEffect edgeEffect14 = tm2Var2.i;
            if (edgeEffect14 != null) {
                edgeEffect14.finish();
            }
            EdgeEffect edgeEffect15 = tm2Var2.j;
            if (edgeEffect15 != null) {
                edgeEffect15.finish();
            }
            EdgeEffect edgeEffect16 = tm2Var2.k;
            if (edgeEffect16 != null) {
                edgeEffect16.finish();
            }
            w64Var.a();
            return;
        }
        float fC = w64Var.C(30.0f);
        boolean z2 = tm2.f(tm2Var2.d) || tm2.g(tm2Var2.h) || tm2.f(tm2Var2.e) || tm2.g(tm2Var2.i);
        boolean z3 = tm2.f(tm2Var2.f) || tm2.g(tm2Var2.j) || tm2.f(tm2Var2.g) || tm2.g(tm2Var2.k);
        if (z2 && z3) {
            j = 4294967295L;
            b1().setPosition(0, 0, canvasA.getWidth(), canvasA.getHeight());
        } else {
            j = 4294967295L;
            if (z2) {
                b1().setPosition(0, 0, (ln4.i(fC) * 2) + canvasA.getWidth(), canvasA.getHeight());
            } else {
                if (!z3) {
                    w64Var.a();
                    return;
                }
                b1().setPosition(0, 0, canvasA.getWidth(), (ln4.i(fC) * 2) + canvasA.getHeight());
            }
        }
        RecordingCanvas recordingCanvasBeginRecording = b1().beginRecording();
        boolean zG = tm2.g(tm2Var2.j);
        vd5 vd5Var4 = vd5.V;
        if (zG) {
            EdgeEffect edgeEffectA = tm2Var2.j;
            if (edgeEffectA == null) {
                edgeEffectA = tm2Var2.a(vd5Var4);
                tm2Var2.j = edgeEffectA;
            }
            a1(90.0f, edgeEffectA, recordingCanvasBeginRecording);
            edgeEffectA.finish();
        }
        if (tm2.f(tm2Var2.f)) {
            EdgeEffect edgeEffectC = tm2Var2.c();
            zA1 = a1(270.0f, edgeEffectC, recordingCanvasBeginRecording);
            if (tm2.g(tm2Var2.f)) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (ieVar.c() & j));
                EdgeEffect edgeEffectA2 = tm2Var2.j;
                if (edgeEffectA2 == null) {
                    edgeEffectA2 = tm2Var2.a(vd5Var4);
                    tm2Var2.j = edgeEffectA2;
                }
                try {
                    distance4 = edgeEffectC.getDistance();
                } catch (Throwable unused) {
                    distance4 = 0.0f;
                }
                float f = 1.0f - fIntBitsToFloat;
                try {
                    edgeEffectA2.onPullDistance(distance4, f);
                } catch (Throwable unused2) {
                    edgeEffectA2.onPull(distance4, f);
                }
            }
        } else {
            zA1 = false;
        }
        boolean zG2 = tm2.g(tm2Var2.h);
        vd5 vd5Var5 = vd5.U;
        if (zG2) {
            EdgeEffect edgeEffectA3 = tm2Var2.h;
            if (edgeEffectA3 == null) {
                edgeEffectA3 = tm2Var2.a(vd5Var5);
                tm2Var2.h = edgeEffectA3;
            }
            a1(180.0f, edgeEffectA3, recordingCanvasBeginRecording);
            edgeEffectA3.finish();
        }
        if (tm2.f(tm2Var2.d)) {
            EdgeEffect edgeEffectE = tm2Var2.e();
            zA1 = a1(0.0f, edgeEffectE, recordingCanvasBeginRecording) || zA1;
            if (tm2.g(tm2Var2.d)) {
                vd5Var = vd5Var4;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (ieVar.c() >> 32));
                EdgeEffect edgeEffectA4 = tm2Var2.h;
                if (edgeEffectA4 == null) {
                    edgeEffectA4 = tm2Var2.a(vd5Var5);
                    tm2Var2.h = edgeEffectA4;
                }
                try {
                    distance3 = edgeEffectE.getDistance();
                } catch (Throwable unused3) {
                    distance3 = 0.0f;
                }
                try {
                    edgeEffectA4.onPullDistance(distance3, fIntBitsToFloat2);
                } catch (Throwable unused4) {
                    edgeEffectA4.onPull(distance3, fIntBitsToFloat2);
                }
            } else {
                vd5Var = vd5Var4;
            }
        } else {
            vd5Var = vd5Var4;
        }
        if (tm2.g(tm2Var2.k)) {
            EdgeEffect edgeEffectA5 = tm2Var2.k;
            if (edgeEffectA5 == null) {
                vd5Var2 = vd5Var;
                edgeEffectA5 = tm2Var2.a(vd5Var2);
                tm2Var2.k = edgeEffectA5;
            } else {
                vd5Var2 = vd5Var;
            }
            a1(270.0f, edgeEffectA5, recordingCanvasBeginRecording);
            edgeEffectA5.finish();
        } else {
            vd5Var2 = vd5Var;
        }
        if (tm2.f(tm2Var2.g)) {
            EdgeEffect edgeEffectD = tm2Var2.d();
            zA1 = a1(90.0f, edgeEffectD, recordingCanvasBeginRecording) || zA1;
            if (tm2.g(tm2Var2.g)) {
                vd5Var3 = vd5Var5;
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (ieVar.c() & j));
                EdgeEffect edgeEffectA6 = tm2Var2.k;
                if (edgeEffectA6 == null) {
                    edgeEffectA6 = tm2Var2.a(vd5Var2);
                    tm2Var2.k = edgeEffectA6;
                }
                try {
                    distance2 = edgeEffectD.getDistance();
                } catch (Throwable unused5) {
                    distance2 = 0.0f;
                }
                try {
                    edgeEffectA6.onPullDistance(distance2, fIntBitsToFloat3);
                } catch (Throwable unused6) {
                    edgeEffectA6.onPull(distance2, fIntBitsToFloat3);
                }
            } else {
                vd5Var3 = vd5Var5;
            }
        } else {
            vd5Var3 = vd5Var5;
        }
        if (tm2.g(tm2Var2.i)) {
            EdgeEffect edgeEffectA7 = tm2Var2.i;
            if (edgeEffectA7 == null) {
                edgeEffectA7 = tm2Var2.a(vd5Var3);
                tm2Var2.i = edgeEffectA7;
            }
            a1(0.0f, edgeEffectA7, recordingCanvasBeginRecording);
            edgeEffectA7.finish();
        }
        if (tm2.f(tm2Var2.e)) {
            EdgeEffect edgeEffectB = tm2Var2.b();
            boolean z4 = a1(180.0f, edgeEffectB, recordingCanvasBeginRecording) || zA1;
            if (tm2.g(tm2Var2.e)) {
                z = z4;
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (ieVar.c() >> 32));
                EdgeEffect edgeEffectA8 = tm2Var2.i;
                if (edgeEffectA8 == null) {
                    edgeEffectA8 = tm2Var2.a(vd5Var3);
                    tm2Var2.i = edgeEffectA8;
                }
                try {
                    distance = edgeEffectB.getDistance();
                } catch (Throwable unused7) {
                    distance = 0.0f;
                }
                float f2 = 1.0f - fIntBitsToFloat4;
                try {
                    edgeEffectA8.onPullDistance(distance, f2);
                } catch (Throwable unused8) {
                    edgeEffectA8.onPull(distance, f2);
                }
            } else {
                z = z4;
            }
            zA1 = z;
        }
        if (zA1) {
            ieVar.d();
        }
        float f3 = z3 ? 0.0f : fC;
        if (z2) {
            fC = 0.0f;
        }
        d64 layoutDirection = w64Var.getLayoutDirection();
        yb ybVar = new yb();
        ybVar.a = recordingCanvasBeginRecording;
        long jD2 = cm0Var.d();
        dc2 dc2VarS = cm0Var.V.s();
        d64 d64VarU = cm0Var.V.u();
        am0 am0VarQ = cm0Var.V.q();
        long jY = cm0Var.V.y();
        ic1 ic1Var = cm0Var.V;
        tg3 tg3Var = (tg3) ic1Var.W;
        ic1Var.F(w64Var);
        ic1Var.G(layoutDirection);
        ic1Var.E(ybVar);
        ic1Var.H(jD2);
        ic1Var.W = null;
        ybVar.m();
        try {
            ((i36) cm0Var.V.V).U(f3, fC);
            try {
                w64Var.a();
                float f4 = -f3;
                float f5 = -fC;
                ((i36) cm0Var.V.V).U(f4, f5);
                ybVar.j();
                ic1 ic1Var2 = cm0Var.V;
                ic1Var2.F(dc2VarS);
                ic1Var2.G(d64VarU);
                ic1Var2.E(am0VarQ);
                ic1Var2.H(jY);
                ic1Var2.W = tg3Var;
                b1().endRecording();
                int iSave = canvasA.save();
                canvasA.translate(f4, f5);
                canvasA.drawRenderNode(b1());
                canvasA.restoreToCount(iSave);
            } catch (Throwable th) {
                ((i36) cm0Var.V.V).U(-f3, -fC);
                throw th;
            }
        } catch (Throwable th2) {
            ybVar.j();
            ic1 ic1Var3 = cm0Var.V;
            ic1Var3.F(dc2VarS);
            ic1Var3.G(d64VarU);
            ic1Var3.E(am0VarQ);
            ic1Var3.H(jY);
            ic1Var3.W = tg3Var;
            throw th2;
        }
    }

    public final RenderNode b1() {
        RenderNode renderNode = this.m0;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNode2 = new RenderNode("AndroidEdgeEffectOverscrollEffect");
        this.m0 = renderNode2;
        return renderNode2;
    }
}

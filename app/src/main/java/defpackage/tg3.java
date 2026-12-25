package defpackage;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tg3 {
    public boolean A;
    public RectF B;
    public final xg3 a;
    public Outline f;
    public float j;
    public c89 k;
    public zf l;
    public zf m;
    public boolean n;
    public cm0 o;
    public sf p;
    public int q;
    public boolean s;
    public long t;
    public long u;
    public int v;
    public int w;
    public int x;
    public int y;
    public long z;
    public dc2 b = b79.a;
    public d64 c = d64.U;
    public z83 d = yj.k0;
    public final tk e = new tk(2, this);
    public boolean g = true;
    public long h = 0;
    public long i = 9205357640488583168L;
    public final jh r = new jh();

    static {
        oz3.d(Build.FINGERPRINT, "robolectric");
    }

    public tg3(xg3 xg3Var) {
        this.a = xg3Var;
        xg3Var.v = false;
        xg3Var.a();
        this.t = 0L;
        this.u = 0L;
        this.z = 9205357640488583168L;
    }

    public final void a() {
        xg3 xg3Var = this.a;
        RenderNode renderNode = xg3Var.c;
        if (this.g) {
            boolean z = this.A;
            if (z || xg3Var.o > 0.0f) {
                zf zfVar = this.l;
                if (zfVar != null) {
                    RectF rectF = this.B;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.B = rectF;
                    }
                    boolean z2 = zfVar instanceof zf;
                    if (!z2) {
                        b66.o("Unable to obtain android.graphics.Path");
                        return;
                    }
                    Path path = zfVar.a;
                    path.computeBounds(rectF, false);
                    Outline outline = this.f;
                    if (outline == null) {
                        outline = new Outline();
                        this.f = outline;
                    }
                    if (!z2) {
                        b66.o("Unable to obtain android.graphics.Path");
                        return;
                    }
                    outline.setPath(path);
                    outline.offset(this.v, this.w);
                    this.n = !outline.canClip();
                    this.l = zfVar;
                    outline.setAlpha(xg3Var.h);
                    Math.round(rectF.width());
                    Math.round(rectF.height());
                    renderNode.setOutline(outline);
                    xg3Var.g = true;
                    xg3Var.a();
                    if (this.n && this.A) {
                        xg3Var.v = false;
                        xg3Var.a();
                        renderNode.discardDisplayList();
                    } else {
                        xg3Var.v = this.A;
                        xg3Var.a();
                    }
                } else {
                    xg3Var.v = z;
                    xg3Var.a();
                    Outline outline2 = this.f;
                    if (outline2 == null) {
                        outline2 = new Outline();
                        this.f = outline2;
                    }
                    Outline outline3 = outline2;
                    long jF = m6a.f(this.u);
                    long j = this.h;
                    long j2 = this.i;
                    if (j2 != 9205357640488583168L) {
                        jF = j2;
                    }
                    int i = (int) (j >> 32);
                    int i2 = (int) (j & 4294967295L);
                    int i3 = (int) (jF >> 32);
                    int i4 = (int) (jF & 4294967295L);
                    outline3.setRoundRect(Math.round(Float.intBitsToFloat(i)), Math.round(Float.intBitsToFloat(i2)), Math.round(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i)), Math.round(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i2)), this.j);
                    outline3.setAlpha(xg3Var.h);
                    Math.round(Float.intBitsToFloat(i3));
                    Math.round(Float.intBitsToFloat(i4));
                    renderNode.setOutline(outline3);
                    xg3Var.g = true;
                    xg3Var.a();
                }
            } else {
                xg3Var.v = false;
                xg3Var.a();
                renderNode.setOutline(null);
                xg3Var.g = false;
                xg3Var.a();
            }
        }
        this.g = false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x006a A[LOOP:0: B:14:0x002d->B:24:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x006d A[EDGE_INSN: B:29:0x006d->B:25:0x006d BREAK  A[LOOP:0: B:14:0x002d->B:24:0x006a], SYNTHETIC] */
    public final void b() {
        if (this.s && this.q == 0) {
            jh jhVar = this.r;
            tg3 tg3Var = (tg3) jhVar.b;
            if (tg3Var != null) {
                tg3Var.q--;
                tg3Var.b();
                jhVar.b = null;
            }
            iy4 iy4Var = (iy4) jhVar.d;
            if (iy4Var != null) {
                Object[] objArr = iy4Var.b;
                long[] jArr = iy4Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i != length) {
                                break;
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    tg3 tg3Var2 = (tg3) objArr[(i << 3) + i3];
                                    tg3Var2.q--;
                                    tg3Var2.b();
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            } else if (i != length) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                iy4Var.b();
            }
            this.a.c.discardDisplayList();
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0096 A[LOOP:0: B:20:0x0059->B:30:0x0096, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0099 A[EDGE_INSN: B:34:0x0099->B:31:0x0099 BREAK  A[LOOP:0: B:20:0x0059->B:30:0x0096], SYNTHETIC] */
    public final void c(lj2 lj2Var) {
        jh jhVar = this.r;
        jhVar.c = (tg3) jhVar.b;
        iy4 iy4Var = (iy4) jhVar.d;
        if (iy4Var != null && iy4Var.h()) {
            iy4 iy4Var2 = (iy4) jhVar.e;
            if (iy4Var2 == null) {
                iy4 iy4Var3 = sb6.a;
                iy4Var2 = new iy4();
                jhVar.e = iy4Var2;
            }
            iy4Var2.j(iy4Var);
            iy4Var.b();
        }
        jhVar.a = true;
        this.d.n(lj2Var);
        jhVar.a = false;
        tg3 tg3Var = (tg3) jhVar.c;
        if (tg3Var != null) {
            tg3Var.q--;
            tg3Var.b();
        }
        iy4 iy4Var4 = (iy4) jhVar.e;
        if (iy4Var4 == null || !iy4Var4.h()) {
            return;
        }
        Object[] objArr = iy4Var4.b;
        long[] jArr = iy4Var4.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            tg3 tg3Var2 = (tg3) objArr[(i << 3) + i3];
                            tg3Var2.q--;
                            tg3Var2.b();
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i != length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        iy4Var4.b();
    }

    public final c89 d() {
        c89 de5Var;
        c89 c89Var = this.k;
        zf zfVar = this.l;
        if (c89Var != null) {
            return c89Var;
        }
        if (zfVar != null) {
            ce5 ce5Var = new ce5(zfVar);
            this.k = ce5Var;
            return ce5Var;
        }
        long jF = m6a.f(this.u);
        long j = this.h;
        long j2 = this.i;
        if (j2 != 9205357640488583168L) {
            jF = j2;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jF >> 32)) + fIntBitsToFloat;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jF & 4294967295L)) + fIntBitsToFloat2;
        float f = this.j;
        if (f > 0.0f) {
            de5Var = new ee5(py9.c(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, (((long) Float.floatToRawIntBits(f)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f)))));
        } else {
            de5Var = new de5(new x16(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4));
        }
        this.k = de5Var;
        return de5Var;
    }

    public final void e(dc2 dc2Var, d64 d64Var, long j, z83 z83Var) {
        if (!tx3.a(this.u, j)) {
            this.u = j;
            i(this.t, j);
            if (this.i == 9205357640488583168L) {
                this.g = true;
                a();
            }
        }
        this.b = dc2Var;
        this.c = d64Var;
        this.d = z83Var;
        f();
    }

    public final void f() {
        dc2 dc2Var = this.b;
        d64 d64Var = this.c;
        xg3 xg3Var = this.a;
        cm0 cm0Var = xg3Var.b;
        RenderNode renderNode = xg3Var.c;
        RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
        float f = xg3Var.w;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(xg3Var.x)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        try {
            dm0 dm0Var = xg3Var.a;
            yb ybVar = dm0Var.a;
            Canvas canvas = ybVar.a;
            ybVar.a = recordingCanvasBeginRecording;
            ic1 ic1Var = cm0Var.V;
            ic1Var.F(dc2Var);
            ic1Var.G(d64Var);
            ic1Var.W = this;
            ic1Var.H(xg3Var.d);
            ic1Var.E(ybVar);
            float f2 = xg3Var.w;
            tk tkVar = this.e;
            if (f2 > 0.0f || xg3Var.x > 0.0f) {
                int i = (int) (jFloatToRawIntBits >> 32);
                int i2 = (int) (jFloatToRawIntBits & 4294967295L);
                ybVar.g(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
                tkVar.n(cm0Var);
                ybVar.g(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
            } else {
                tkVar.n(cm0Var);
            }
            dm0Var.a.a = canvas;
        } finally {
            renderNode.endRecording();
        }
    }

    public final void g(float f) {
        xg3 xg3Var = this.a;
        if (xg3Var.h == f) {
            return;
        }
        xg3Var.h = f;
        xg3Var.c.setAlpha(f);
    }

    public final void h(long j) {
        if (p95.c(this.z, j)) {
            return;
        }
        this.z = j;
        xg3 xg3Var = this.a;
        xg3Var.j = j;
        xg3Var.d();
    }

    public final void i(long j, long j2) {
        xg3 xg3Var = this.a;
        RenderNode renderNode = xg3Var.c;
        xg3Var.C = (int) (j >> 32);
        xg3Var.D = (int) (j & 4294967295L);
        boolean zA = ht6.a(xg3Var.d, m6a.f(j2));
        xg3Var.d = m6a.f(j2);
        xg3Var.e();
        if (zA || !p95.c(xg3Var.j, 9205357640488583168L)) {
            return;
        }
        renderNode.setPivotX((((int) (j2 >> 32)) / 2.0f) + xg3Var.w);
        renderNode.setPivotY((((int) (j2 & 4294967295L)) / 2.0f) + xg3Var.x);
    }

    public final void j(long j, long j2, float f) {
        float f2 = this.v;
        long jH = p95.h(j, (((long) Float.floatToRawIntBits(this.w)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32));
        if (p95.c(this.h, jH) && ht6.a(this.i, j2) && this.j == f && this.l == null) {
            return;
        }
        this.k = null;
        this.l = null;
        this.g = true;
        this.n = false;
        this.h = jH;
        this.i = j2;
        this.j = f;
        a();
    }
}

package defpackage;

import android.content.Context;
import android.widget.EdgeEffect;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ie {
    public final dc2 a;
    public long b = 9205357640488583168L;
    public final tm2 c;
    public final ji5 d;
    public final boolean e;
    public boolean f;
    public long g;
    public long h;
    public final g27 i;

    public ie(Context context, dc2 dc2Var, long j) {
        this.a = dc2Var;
        tm2 tm2Var = new tm2(context, hw4.j(j));
        this.c = tm2Var;
        this.d = new ji5(mm7.a, lo8.Z);
        this.e = true;
        this.g = 0L;
        this.h = -1L;
        he heVar = new he(0, this);
        dq5 dq5Var = h67.a;
        this.i = new g27(new l67(null, null, null, heVar), this, tm2Var);
    }

    public final void a() {
        boolean z;
        tm2 tm2Var = this.c;
        EdgeEffect edgeEffect = tm2Var.d;
        boolean z2 = true;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = !edgeEffect.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = tm2Var.e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z = !edgeEffect2.isFinished() || z;
        }
        EdgeEffect edgeEffect3 = tm2Var.f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z = !edgeEffect3.isFinished() || z;
        }
        EdgeEffect edgeEffect4 = tm2Var.g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            if (edgeEffect4.isFinished() && !z) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0129, code lost:
    
        if (r4 == r6) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(long r19, defpackage.n93 r21, defpackage.sp1 r22) {
        /*
            Method dump skipped, instruction units count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie.b(long, n93, sp1):java.lang.Object");
    }

    public final long c() {
        long jC = this.b;
        if ((9223372034707292159L & jC) == 9205357640488583168L) {
            jC = e4a.c(this.g);
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jC >> 32)) / Float.intBitsToFloat((int) (this.g >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jC & 4294967295L)) / Float.intBitsToFloat((int) (this.g & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public final void d() {
        if (this.e) {
            this.d.setValue(mm7.a);
        }
    }

    public final boolean e() {
        float distance;
        float distance2;
        float distance3;
        float distance4;
        tm2 tm2Var = this.c;
        EdgeEffect edgeEffect = tm2Var.d;
        if (edgeEffect != null) {
            try {
                distance = edgeEffect.getDistance();
            } catch (Throwable unused) {
                distance = 0.0f;
            }
            if (distance != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect2 = tm2Var.e;
        if (edgeEffect2 != null) {
            try {
                distance2 = edgeEffect2.getDistance();
            } catch (Throwable unused2) {
                distance2 = 0.0f;
            }
            if (distance2 != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect3 = tm2Var.f;
        if (edgeEffect3 != null) {
            try {
                distance3 = edgeEffect3.getDistance();
            } catch (Throwable unused3) {
                distance3 = 0.0f;
            }
            if (distance3 != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect4 = tm2Var.g;
        if (edgeEffect4 == null) {
            return false;
        }
        try {
            distance4 = edgeEffect4.getDistance();
        } catch (Throwable unused4) {
            distance4 = 0.0f;
        }
        return distance4 != 0.0f;
    }

    public final float f(long j) {
        float fOnPullDistance;
        float distance;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c() >> 32));
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g & 4294967295L));
        EdgeEffect edgeEffectB = this.c.b();
        float f = -fIntBitsToFloat2;
        float f2 = 1.0f - fIntBitsToFloat;
        try {
            fOnPullDistance = edgeEffectB.onPullDistance(f, f2);
        } catch (Throwable unused) {
            edgeEffectB.onPull(f, f2);
            fOnPullDistance = 0.0f;
        }
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (4294967295L & this.g)) * (-fOnPullDistance);
        try {
            distance = edgeEffectB.getDistance();
        } catch (Throwable unused2) {
            distance = 0.0f;
        }
        return distance == 0.0f ? fIntBitsToFloat3 : Float.intBitsToFloat(i);
    }

    public final float g(long j) {
        float fOnPullDistance;
        float distance;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c() & 4294967295L));
        int i = (int) (j >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g >> 32));
        EdgeEffect edgeEffectC = this.c.c();
        float f = 1.0f - fIntBitsToFloat;
        try {
            fOnPullDistance = edgeEffectC.onPullDistance(fIntBitsToFloat2, f);
        } catch (Throwable unused) {
            edgeEffectC.onPull(fIntBitsToFloat2, f);
            fOnPullDistance = 0.0f;
        }
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (this.g >> 32)) * fOnPullDistance;
        try {
            distance = edgeEffectC.getDistance();
        } catch (Throwable unused2) {
            distance = 0.0f;
        }
        return distance == 0.0f ? fIntBitsToFloat3 : Float.intBitsToFloat(i);
    }

    public final float h(long j) {
        float fOnPullDistance;
        float distance;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c() & 4294967295L));
        int i = (int) (j >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g >> 32));
        EdgeEffect edgeEffectD = this.c.d();
        float f = -fIntBitsToFloat2;
        try {
            fOnPullDistance = edgeEffectD.onPullDistance(f, fIntBitsToFloat);
        } catch (Throwable unused) {
            edgeEffectD.onPull(f, fIntBitsToFloat);
            fOnPullDistance = 0.0f;
        }
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (this.g >> 32)) * (-fOnPullDistance);
        try {
            distance = edgeEffectD.getDistance();
        } catch (Throwable unused2) {
            distance = 0.0f;
        }
        return distance == 0.0f ? fIntBitsToFloat3 : Float.intBitsToFloat(i);
    }

    public final float i(long j) {
        float fOnPullDistance;
        float distance;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c() >> 32));
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g & 4294967295L));
        EdgeEffect edgeEffectE = this.c.e();
        try {
            fOnPullDistance = edgeEffectE.onPullDistance(fIntBitsToFloat2, fIntBitsToFloat);
        } catch (Throwable unused) {
            edgeEffectE.onPull(fIntBitsToFloat2, fIntBitsToFloat);
            fOnPullDistance = 0.0f;
        }
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (this.g & 4294967295L)) * fOnPullDistance;
        try {
            distance = edgeEffectE.getDistance();
        } catch (Throwable unused2) {
            distance = 0.0f;
        }
        return distance == 0.0f ? fIntBitsToFloat3 : Float.intBitsToFloat(i);
    }
}

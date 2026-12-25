package defpackage;

import android.graphics.RenderEffect;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.CaptureResult;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wv5 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ wv5(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        hb4 hb4Var;
        int i = this.U;
        boolean z = true;
        Object obj2 = this.V;
        switch (i) {
            case 0:
                vd6 vd6Var = (vd6) obj;
                vd6Var.getClass();
                return vd6.b(vd6Var, null, false, 0, 0, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0, null, 0.0f, null, false, null, null, false, null, (is4) obj2, false, false, false, null, null, 132120575);
            case 1:
                ow5 ow5Var = (ow5) obj2;
                ((Float) obj).getClass();
                return Float.valueOf(ow5Var == ow5.W ? 1.0f : 0.0f);
            case 2:
                mm7 mm7Var = mm7.a;
                ((ei1) obj2).e0(mm7Var);
                return mm7Var;
            case 3:
                ei1 ei1Var = ((t46) obj2).b;
                mm7 mm7Var2 = mm7.a;
                ei1Var.e0(mm7Var2);
                return mm7Var2;
            case 4:
                s3 s3Var = (s3) obj;
                s3Var.getClass();
                ((o90) ((yx5) obj2).e.e).c(new r46(s3Var));
                return mm7.a;
            case 5:
                ((rs) ((xo) obj2).f).addLast(obj);
                return mm7.a;
            case 6:
                fy5 fy5Var = (fy5) obj2;
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                v66Var.i(false);
                fy5Var.j0.setFloatUniform("resolution", Float.intBitsToFloat((int) (v66Var.l0 >> 32)), Float.intBitsToFloat((int) (4294967295L & v66Var.l0)));
                fy5Var.j0.setFloatUniform("time", ((Number) fy5Var.k0.e()).floatValue());
                fy5Var.j0.setFloatUniform("intensity", fy5Var.i0);
                RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(fy5Var.j0, "composable");
                renderEffectCreateRuntimeShaderEffect.getClass();
                v66Var.k(new tg(renderEffectCreateRuntimeShaderEffect));
                return mm7.a;
            case 7:
                xz5 xz5Var = (xz5) obj2;
                Throwable th = (Throwable) obj;
                if (th != null) {
                    CancellationException cancellationExceptionB = th instanceof CancellationException ? (CancellationException) th : null;
                    if (cancellationExceptionB == null) {
                        String message = th.getMessage();
                        if (message == null) {
                            message = "Channel was cancelled";
                        }
                        cancellationExceptionB = dv9.b(message, th);
                    }
                    if (xz5Var.c == null) {
                        xz5Var.c = new xd1(cancellationExceptionB);
                        xz5Var.b.close();
                    }
                }
                return mm7.a;
            case 8:
                s16 s16Var = (s16) obj2;
                Throwable th2 = (Throwable) obj;
                CancellationException cancellationExceptionB2 = dv9.b("Recomposer effect job completed", th2);
                synchronized (s16Var.c) {
                    try {
                        t04 t04Var = s16Var.d;
                        if (t04Var != null) {
                            tz6 tz6Var = s16Var.u;
                            p16 p16Var = p16.V;
                            tz6Var.getClass();
                            tz6Var.l(null, p16Var);
                            t04Var.m(cancellationExceptionB2);
                            s16Var.r = null;
                            t04Var.b0(new qp5(4, s16Var, th2));
                        } else {
                            s16Var.e = cancellationExceptionB2;
                            tz6 tz6Var2 = s16Var.u;
                            p16 p16Var2 = p16.U;
                            tz6Var2.getClass();
                            tz6Var2.l(null, p16Var2);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return mm7.a;
            case 9:
                ((il1) obj2).y(obj);
                return mm7.a;
            case 10:
                ((v16) obj2).a((fo2) obj);
                return mm7.a;
            case 11:
                te teVar = (te) obj;
                teVar.getClass();
                for (Map.Entry entry : ((Map) obj2).entrySet()) {
                    CaptureResult.Key key = (CaptureResult.Key) entry.getKey();
                    List list = (List) entry.getValue();
                    key.getClass();
                    if (!df1.y(list, teVar.U.get(key))) {
                        z = false;
                        return Boolean.valueOf(z);
                    }
                }
                return Boolean.valueOf(z);
            case 12:
                n83 n83Var = (n83) obj;
                n83Var.getClass();
                ((kz2) obj2).i = n83Var;
                return mm7.a;
            case 13:
                ka6 ka6Var = ((ia6) obj2).W;
                return Boolean.valueOf(ka6Var != null ? ka6Var.d(obj) : true);
            case 14:
                ey eyVar = (ey) obj2;
                lj2 lj2Var = (lj2) obj;
                lj2Var.getClass();
                if (((Boolean) eyVar.g.getValue()).booleanValue()) {
                    g2a.b(lj2Var, eyVar.f);
                }
                return mm7.a;
            case 15:
                ze6 ze6Var = (ze6) obj2;
                float fFloatValue = ((Float) obj).floatValue();
                gi5 gi5Var = ze6Var.a;
                float fA = gi5Var.a() + fFloatValue + ze6Var.g;
                float fB = xu9.b(fA, 0.0f, ze6Var.f.a());
                z = fA == fB;
                float fA2 = fB - gi5Var.a();
                int iRound = Math.round(fA2);
                gi5Var.i(gi5Var.a() + iRound);
                ze6Var.g = fA2 - iRound;
                if (!z) {
                    fFloatValue = fA2;
                }
                return Float.valueOf(fFloatValue);
            case 16:
                wf6 wf6Var = (wf6) obj2;
                return new p95(wf6Var.d(wf6Var.k, ((p95) obj).a, wf6Var.j));
            case 17:
                wg6 wg6Var = (wg6) obj2;
                String str = (String) obj;
                str.getClass();
                xq7.I(wg6Var, new bb1(wg6Var, str, null == true ? 1 : 0, 26));
                return mm7.a;
            case 18:
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                List list2 = sv2.a;
                j94Var.h(list2.size(), null, new j5(17, list2), new ij1(2039820996, true, new yg6(list2, (vw6) obj2)));
                return mm7.a;
            case 19:
                x8a x8aVar = (x8a) obj2;
                lq5 lq5Var = (lq5) obj;
                long j = lq5Var.c;
                rb7 rb7Var = (rb7) x8aVar.X;
                if (!rb7Var.k() || rb7Var.n().a.V.length() == 0 || (hb4Var = rb7Var.d) == null || hb4Var.d() == null) {
                    z = false;
                } else {
                    x8aVar.t(rb7Var.n(), j, false, ro3.q0);
                }
                if (z) {
                    lq5Var.a();
                }
                return mm7.a;
            case 20:
                xk6.k((zk6) obj, ((y76) obj2).a);
                return mm7.a;
            case 21:
                ((List) obj).add((Float) ((f94) obj2).c());
                return true;
            case 22:
                obj.getClass();
                return ((e4) obj2).c();
            case 23:
                fo6 fo6Var = (fo6) obj2;
                xq7.I(fo6Var, new c6(fo6Var, ((Boolean) obj).booleanValue(), null == true ? 1 : 0, 10));
                return mm7.a;
            case 24:
                jo6 jo6Var = (jo6) obj2;
                v66 v66Var2 = (v66) obj;
                v66Var2.t(v66Var2.n0.b() * jo6Var.b);
                v66Var2.u(jo6Var.c);
                v66Var2.i(jo6Var.d);
                v66Var2.e(jo6Var.e);
                v66Var2.z(jo6Var.f);
                return mm7.a;
            case 25:
                zk6 zk6Var = (zk6) obj;
                zk6Var.getClass();
                xk6.e(zk6Var, ((mr6) obj2).c);
                xk6.k(zk6Var, 0);
                return mm7.a;
            case 26:
                ss6 ss6Var = (ss6) obj2;
                v66 v66Var3 = (v66) obj;
                v66Var3.r(ss6Var.i0);
                v66Var3.s(ss6Var.j0);
                v66Var3.c(ss6Var.k0);
                v66Var3.F(ss6Var.l0);
                v66Var3.I(0.0f);
                v66Var3.t(ss6Var.m0);
                v66Var3.l(0.0f);
                v66Var3.m(0.0f);
                v66Var3.p(ss6Var.n0);
                v66Var3.g(ss6Var.o0);
                v66Var3.D(ss6Var.p0);
                v66Var3.u(ss6Var.q0);
                v66Var3.i(ss6Var.r0);
                v66Var3.k(ss6Var.s0);
                v66Var3.e(ss6Var.t0);
                v66Var3.z(ss6Var.u0);
                v66Var3.j(ss6Var.v0);
                int i2 = ss6Var.w0;
                if (v66Var3.q0 != i2) {
                    v66Var3.U |= 524288;
                    v66Var3.q0 = i2;
                }
                x54 x54Var = ss6Var.x0;
                if (!oz3.d(v66Var3.m0, x54Var)) {
                    v66Var3.U |= 1048576;
                    v66Var3.m0 = x54Var;
                }
                return mm7.a;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                zs6 zs6Var = (zs6) obj2;
                il6 il6Var = zs6Var.g;
                il6Var.getClass();
                if (!oz3.d(zs6Var.g, il6Var)) {
                    wr5.b("Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions");
                }
                iy4 iy4Var = zs6Var.f;
                Object obj3 = zs6Var.d;
                if (iy4Var != null) {
                    if (obj3 != null) {
                        wr5.b("workingSoleWatchedObject must be null when workingWatchSet is non-null");
                    }
                    iy4Var.a(obj);
                } else if (obj3 == null) {
                    zs6Var.d = obj;
                } else {
                    iy4 iy4Var2 = sb6.a;
                    iy4 iy4Var3 = new iy4();
                    iy4Var3.a(obj3);
                    iy4Var3.a(obj);
                    zs6Var.f = iy4Var3;
                    zs6Var.d = null;
                }
                return mm7.a;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                xw6 xw6Var = (xw6) obj2;
                synchronized (xw6Var.g) {
                    ww6 ww6Var = xw6Var.i;
                    ww6Var.getClass();
                    Object obj4 = ww6Var.b;
                    obj4.getClass();
                    int i3 = ww6Var.d;
                    ux4 ux4Var = ww6Var.c;
                    if (ux4Var == null) {
                        ux4Var = new ux4();
                        ww6Var.c = ux4Var;
                        ww6Var.f.m(obj4, ux4Var);
                    }
                    ww6Var.b(obj, i3, obj4, ux4Var);
                }
                return mm7.a;
            default:
                Drawable drawable = (Drawable) obj2;
                lj2 lj2Var2 = (lj2) obj;
                am0 am0VarQ = lj2Var2.J().q();
                drawable.setBounds(0, 0, (int) Float.intBitsToFloat((int) (lj2Var2.d() >> 32)), (int) Float.intBitsToFloat((int) (4294967295L & lj2Var2.d())));
                drawable.draw(zb.a(am0VarQ));
                return mm7.a;
        }
    }
}

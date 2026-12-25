package defpackage;

import android.content.Context;
import android.media.session.MediaController;
import android.view.MotionEvent;
import android.view.TextureView;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h84 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ h84(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [rp1] */
    /* JADX WARN: Type inference failed for: r7v1 */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        o94 o94Var;
        oa4 oa4Var;
        int i = this.U;
        float f = 0.0f;
        o94 o94Var2 = 0;
        oa4 oa4Var2 = null;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.V;
        switch (i) {
            case 0:
                return new j4(10, (i84) obj2);
            case 1:
                return new j4(12, (s84) obj2);
            case 2:
                ((Integer) obj).getClass();
                return obj2;
            case 3:
                v94 v94Var = (v94) obj2;
                float f2 = -((Float) obj).floatValue();
                if ((f2 >= 0.0f || v94Var.c()) && (f2 <= 0.0f || v94Var.a())) {
                    if (Math.abs(v94Var.h) > 0.5f) {
                        yv3.c("entered drag with non-zero pending scroll");
                    }
                    v94Var.d = true;
                    float f3 = v94Var.h + f2;
                    v94Var.h = f3;
                    if (Math.abs(f3) > 0.5f) {
                        float f4 = v94Var.h;
                        int iRound = Math.round(f4);
                        o94 o94VarH = ((o94) v94Var.f.getValue()).h(iRound, !v94Var.b);
                        if (o94VarH == null || (o94Var = v94Var.c) == null) {
                            o94Var2 = o94VarH;
                        } else {
                            o94 o94VarH2 = o94Var.h(iRound, true);
                            if (o94VarH2 != null) {
                                v94Var.c = o94VarH2;
                                o94Var2 = o94VarH;
                            }
                        }
                        if (o94Var2 != 0) {
                            v94Var.g(o94Var2, v94Var.b, true);
                            v94Var.w.setValue(mm7Var);
                            v94Var.k(f4 - v94Var.h, o94Var2);
                        } else {
                            u64 u64Var = v94Var.l;
                            if (u64Var != null) {
                                u64Var.k();
                            }
                            v94Var.k(f4 - v94Var.h, v94Var.j());
                        }
                    }
                    if (Math.abs(v94Var.h) > 0.5f) {
                        f2 -= v94Var.h;
                        v94Var.h = 0.0f;
                    }
                    f = f2;
                }
                return Float.valueOf(-f);
            case 4:
                ka6 ka6Var = (ka6) obj2;
                return Boolean.valueOf(ka6Var != null ? ka6Var.d(obj) : true);
            case 5:
                lo8 lo8Var = (lo8) obj2;
                ((Integer) obj).getClass();
                return lo8Var;
            case 6:
                va4 va4Var = (va4) obj2;
                float f5 = -((Float) obj).floatValue();
                ji5 ji5Var = va4Var.d;
                if ((f5 >= 0.0f || va4Var.c()) && (f5 <= 0.0f || va4Var.a())) {
                    if (Math.abs(va4Var.o) > 0.5f) {
                        yv3.c("entered drag with non-zero pending scroll");
                    }
                    float f6 = va4Var.o + f5;
                    va4Var.o = f6;
                    if (Math.abs(f6) > 0.5f) {
                        float f7 = va4Var.o;
                        int i2 = ln4.i(f7);
                        oa4 oa4VarH = ((oa4) ji5Var.getValue()).h(i2, !va4Var.a);
                        if (oa4VarH == null || (oa4Var = va4Var.b) == null) {
                            oa4Var2 = oa4VarH;
                        } else {
                            oa4 oa4VarH2 = oa4Var.h(i2, true);
                            if (oa4VarH2 != null) {
                                va4Var.b = oa4VarH2;
                                oa4Var2 = oa4VarH;
                            }
                        }
                        if (oa4Var2 != null) {
                            va4Var.f(oa4Var2, va4Var.a, true);
                            va4Var.u.setValue(mm7Var);
                            va4Var.h(f7 - va4Var.o, oa4Var2);
                        } else {
                            u64 u64Var2 = va4Var.h;
                            if (u64Var2 != null) {
                                u64Var2.k();
                            }
                            va4Var.h(f7 - va4Var.o, (oa4) ji5Var.getValue());
                        }
                    }
                    if (Math.abs(va4Var.o) > 0.5f) {
                        f5 -= va4Var.o;
                        va4Var.o = 0.0f;
                    }
                    f = f5;
                }
                return Float.valueOf(-f);
            case 7:
                return ((ml0) obj2).m;
            case 8:
                TextureView textureView = (TextureView) obj2;
                ((Context) obj).getClass();
                return textureView;
            case 9:
                return ((gm4) obj2).c(((Integer) obj).intValue());
            case 10:
                MediaController mediaController = (MediaController) obj2;
                long jLongValue = ((Long) obj).longValue();
                mediaController.getTransportControls().pause();
                mediaController.getTransportControls().seekTo(jLongValue);
                mediaController.getTransportControls().play();
                return mm7Var;
            case 11:
                ((Float) obj).getClass();
                return Float.valueOf(((dc2) obj2).C(56.0f));
            case 12:
                ot4 ot4Var = (ot4) obj2;
                ot4Var.show();
                return new j4(13, ot4Var);
            case 13:
                ((ez4) obj2).g(null);
                return mm7Var;
            case 14:
                s15 s15Var = (s15) obj2;
                uz4 uz4Var = (uz4) obj;
                uz4Var.getClass();
                wz4 wz4Var = uz4Var.b0;
                j05 j05Var = uz4Var.V;
                if (j05Var == null) {
                    j05Var = null;
                }
                if (j05Var == null) {
                    return null;
                }
                wz4Var.a();
                j05 j05VarC = s15Var.c(j05Var);
                if (j05VarC == null) {
                    return null;
                }
                return j05VarC.equals(j05Var) ? uz4Var : s15Var.b().b(j05VarC, j05VarC.b(wz4Var.a()));
            case 15:
                ((yx4) obj2).a((ju4) obj);
                return Boolean.TRUE;
            case 16:
                zb5 zb5Var = (zb5) obj2;
                ((Integer) obj).getClass();
                xq7.I(zb5Var, new hn3(zb5Var, (yb5) zb5Var.h.getValue(), o94Var2, 29));
                return mm7Var;
            case 17:
                ((gi5) obj2).i((int) (((tx3) obj).a & 4294967295L));
                return mm7Var;
            case 18:
                float fFloatValue = ((Float) obj).floatValue();
                ug5 ug5Var = ((yg5) obj2).b;
                ug5Var.q.i(ug5Var.j(ug5Var.k() + ln4.i(ug5Var.o() != 0 ? fFloatValue / ug5Var.o() : 0.0f)));
                return mm7Var;
            case 19:
                oc0 oc0Var = (oc0) obj;
                oc0Var.getClass();
                zf zfVarA = bg.a();
                d89.a(zfVarA, ((mo6) obj2).a(oc0Var.U.d(), oc0Var.U.getLayoutDirection(), oc0Var));
                return oc0Var.a(new h84(20, zfVarA));
            case 20:
                zf zfVar = (zf) obj2;
                w64 w64Var = (w64) obj;
                w64Var.getClass();
                ic1 ic1Var = w64Var.U.V;
                long jY = ic1Var.y();
                ic1Var.q().m();
                try {
                    ((i36) ic1Var.V).E(zfVar, 1);
                    w64Var.a();
                    return mm7Var;
                } finally {
                    uq1.r(ic1Var, jY);
                }
            case 21:
                rl6 rl6Var = (rl6) obj2;
                int iIntValue = ((Integer) obj).intValue();
                return rl6Var.e(iIntValue) + ": " + rl6Var.j(iIntValue).b();
            case 22:
                ((rq5) obj2).d().n((MotionEvent) obj);
                return mm7Var;
            case 23:
                qb1 qb1Var = (qb1) obj;
                qb1Var.getClass();
                qb1.a(qb1Var, "type", l27.b);
                qb1.a(qb1Var, "value", b2a.d("kotlinx.serialization.Polymorphic<" + ((wq5) obj2).a.d() + '>', ul6.b, new rl6[0]));
                return mm7Var;
            case 24:
                ((rs) ((kf1) obj2).Z).addLast(obj);
                return mm7Var;
            case 25:
                vd6 vd6Var = (vd6) obj;
                vd6Var.getClass();
                return vd6.b(vd6Var, null, false, 0, 0, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0, null, 0.0f, null, false, (mt0) obj2, null, false, null, null, false, false, false, null, null, 134086655);
            case 26:
                vd6 vd6Var2 = (vd6) obj;
                vd6Var2.getClass();
                return vd6.b(vd6Var2, null, false, 0, 0, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0, null, 0.0f, (lt0) obj2, false, null, null, false, null, null, false, false, false, null, null, 134184959);
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                vd6 vd6Var3 = (vd6) obj;
                vd6Var3.getClass();
                return vd6.b(vd6Var3, null, false, 0, 0, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0, null, 0.0f, null, false, null, (bx2) obj2, false, null, null, false, false, false, null, null, 133955583);
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                vd6 vd6Var4 = (vd6) obj;
                vd6Var4.getClass();
                return vd6.b(vd6Var4, null, false, 0, 0, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0, (vr4) obj2, 0.0f, null, false, null, null, false, null, null, false, false, false, null, null, 134209535);
            default:
                vd6 vd6Var5 = (vd6) obj;
                vd6Var5.getClass();
                return vd6.b(vd6Var5, null, false, 0, 0, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0, null, 0.0f, null, false, null, null, false, (te1) obj2, null, false, false, false, null, null, 133169151);
        }
    }

    public /* synthetic */ h84(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
    }
}

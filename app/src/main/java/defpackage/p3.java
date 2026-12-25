package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.hardware.camera2.CameraManager;
import android.view.KeyEvent;
import com.pryshedko.mtisland.AppActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p3 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public /* synthetic */ p3(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }

    @Override // defpackage.x83
    public final Object c() {
        ra6 ra6VarA;
        String strE;
        sk6 sk6Var;
        u64 u64Var;
        x16 x16Var;
        int i = this.U;
        int i2 = 2;
        int i3 = 0;
        float fA = 0.0f;
        int i4 = 1;
        rp1 rp1Var = null;
        mm7 mm7Var = mm7.a;
        Object obj = this.W;
        Object obj2 = this.V;
        switch (i) {
            case 0:
                ((wv5) obj2).n((s3) obj);
                return mm7Var;
            case 1:
                q05 q05Var = (q05) obj2;
                e6 e6Var = (e6) obj;
                i07 i07Var = xq7.a;
                q05Var.getClass();
                uz4 uz4VarG = q05Var.b.g();
                f00 f00Var = (uz4VarG == null || (ra6VarA = uz4VarG.a()) == null) ? null : (f00) ra6VarA.b("extra_barcode_result");
                if (f00Var != null) {
                    xq7.I(e6Var, new o(e6Var, f00Var, rp1Var, i2));
                }
                return mm7Var;
            case 2:
                j7 j7Var = (j7) obj2;
                q05 q05Var2 = (q05) obj;
                tz6 tz6Var = j7Var.k;
                q05Var2.getClass();
                int iOrdinal = j7Var.u.ordinal();
                if (iOrdinal == 0) {
                    List list = hc6.b;
                    strE = hc6.e(j7Var.v, j7Var.w, ((n31) tz6Var.getValue()).b);
                } else if (iOrdinal == 1 || iOrdinal != 2) {
                    strE = z50.a.f(j7Var.v, j7Var.w, ((n31) tz6Var.getValue()).b);
                } else {
                    List list2 = x50.a;
                    long j = j7Var.v;
                    long j2 = j7Var.w;
                    boolean z = ((n31) tz6Var.getValue()).b;
                    StringBuilder sbS = kq5.s(j, "add_application_intent/", "/");
                    sbS.append(j2);
                    sbS.append("/");
                    sbS.append(z);
                    strE = sbS.toString();
                }
                xq7.S(q05Var2, strE);
                return mm7Var;
            case 3:
                w7 w7Var = (w7) obj2;
                Context context = (Context) obj;
                context.getClass();
                xq7.I(w7Var, new o(context, w7Var, rp1Var, 7));
                return mm7Var;
            case 4:
                return Boolean.valueOf(uc.b((uc) obj2, (KeyEvent) obj));
            case 5:
                we6 we6Var = (we6) obj2;
                bd bdVar = (bd) obj;
                le6 le6Var = we6Var.Y;
                le6 le6Var2 = we6Var.Z;
                Float f = we6Var.W;
                Float f2 = we6Var.X;
                float fFloatValue = (le6Var == null || f == null) ? 0.0f : ((Number) le6Var.a.c()).floatValue() - f.floatValue();
                float fFloatValue2 = (le6Var2 == null || f2 == null) ? 0.0f : ((Number) le6Var2.a.c()).floatValue() - f2.floatValue();
                if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
                    int iV = bdVar.v(we6Var.U);
                    uk6 uk6Var = (uk6) bdVar.n().b(bdVar.e0);
                    if (uk6Var != null) {
                        try {
                            i2 i2Var = bdVar.g0;
                            if (i2Var != null) {
                                i2Var.a.setBoundsInScreen(bdVar.f(uk6Var));
                            }
                            break;
                        } catch (IllegalStateException unused) {
                        }
                    }
                    uk6 uk6Var2 = (uk6) bdVar.n().b(bdVar.f0);
                    if (uk6Var2 != null) {
                        try {
                            i2 i2Var2 = bdVar.h0;
                            if (i2Var2 != null) {
                                i2Var2.a.setBoundsInScreen(bdVar.f(uk6Var2));
                            }
                            break;
                        } catch (IllegalStateException unused2) {
                        }
                    }
                    bdVar.X.invalidate();
                    uk6 uk6Var3 = (uk6) bdVar.n().b(iV);
                    if (uk6Var3 != null && (sk6Var = uk6Var3.a) != null && (u64Var = sk6Var.c) != null) {
                        if (le6Var != null) {
                            bdVar.j0.i(iV, le6Var);
                        }
                        if (le6Var2 != null) {
                            bdVar.k0.i(iV, le6Var2);
                        }
                        bdVar.r(u64Var);
                    }
                }
                if (le6Var != null) {
                    we6Var.W = (Float) le6Var.a.c();
                }
                if (le6Var2 != null) {
                    we6Var.X = (Float) le6Var2.a.c();
                }
                return mm7Var;
            case 6:
                ((j26) obj2).U = ((x83) obj).c();
                return mm7Var;
            case 7:
                ((q81) obj2).c(obj);
                return mm7Var;
            case 8:
                int i5 = AppActivity.z0;
                xj4 xj4VarX = ((AppActivity) obj2).x();
                xq7.I(xj4VarX, new uj4(xj4VarX, rp1Var, i4));
                xq7.M((Context) obj, "https://play.google.com/store/apps/details?id=com.pryshedko.mtisland");
                return mm7Var;
            case 9:
                ((oq) obj2).c.n((lq) obj);
                return mm7Var;
            case 10:
                ((z83) obj2).n(Boolean.valueOf(!((oq3) obj).e));
                return mm7Var;
            case 11:
                qx0 qx0Var = (qx0) obj2;
                qx0Var.n(new tu0(qx0Var, ((oq3) obj).b, rp1Var, i4));
                return mm7Var;
            case 12:
                ((zj1) obj2).c = (x83) obj;
                return mm7Var;
            case 13:
                zy zyVar = (zy) obj2;
                w64 w64Var = (w64) obj;
                zyVar.o0 = zyVar.j0.a(w64Var.U.d(), w64Var.getLayoutDirection(), w64Var);
                return mm7Var;
            case 14:
                ac7 ac7Var = (ac7) obj2;
                oy4 oy4Var = (oy4) obj;
                if (!ad7.b(ac7Var.b, ((ac7) oy4Var.getValue()).b) || !oz3.d(ac7Var.c, ((ac7) oy4Var.getValue()).c)) {
                    oy4Var.setValue(ac7Var);
                }
                return mm7Var;
            case 15:
                t7a.e((gr1) obj2, null, null, new l20((xg7) obj, rp1Var, i3), 3);
                return Boolean.TRUE;
            case 16:
                sq6 sq6Var = (sq6) obj2;
                gr1 gr1Var = (gr1) obj;
                if (((Boolean) sq6Var.c.n(tq6.W)).booleanValue()) {
                    t7a.e(gr1Var, null, null, new w60(sq6Var, rp1Var, 5), 3);
                }
                return Boolean.TRUE;
            case 17:
                yz4 yz4VarB = ((d70) obj2).b();
                uz4 uz4Var = (uz4) ((oy4) obj).getValue();
                uz4Var.getClass();
                yz4VarB.e(uz4Var, false);
                return mm7Var;
            case 18:
                ((ContentResolver) obj2).unregisterContentObserver((x70) obj);
                return mm7Var;
            case 19:
                z70 z70Var = (z70) obj2;
                z70Var.b.unregisterContentObserver((x70) obj);
                z70Var.c.m(null);
                return mm7Var;
            case 20:
                x83 x83Var = (x83) obj2;
                z35 z35Var = (z35) obj;
                if (x83Var != null && (x16Var = (x16) x83Var.c()) != null) {
                    return x16Var;
                }
                if (!z35Var.f1().h0) {
                    z35Var = null;
                }
                if (z35Var != null) {
                    return nv9.c(0L, m6a.f(z35Var.W));
                }
                return null;
            case 21:
                ((nc0) obj2).k0.n((oc0) obj);
                return mm7Var;
            case 22:
                ((CameraManager) obj2).unregisterAvailabilityCallback((se0) obj);
                return mm7Var;
            case 23:
                ((kf0) obj2).W.unregisterAvailabilityCallback((jf0) obj);
                return mm7Var;
            case 24:
                ((CameraManager) obj2).unregisterAvailabilityCallback((jf0) obj);
                return mm7Var;
            case 25:
                return Float.valueOf(((Number) ((qz6) obj).getValue()).floatValue() * ((Number) ((an0) obj2).e.e()).floatValue());
            case 26:
                ed0 ed0Var = (ed0) obj2;
                an0 an0Var = (an0) obj;
                if (ed0Var.w()) {
                    float f3 = ed0Var.m.i;
                    float f4 = ed0Var.k.i - f3;
                    if (f4 > 1.0f) {
                        float fB = xu9.b((xu9.b((((Number) an0Var.c.e()).floatValue() - f3) / f4, 0.0f, 1.0f) - 0.35f) / 0.6f, 0.0f, 1.0f);
                        fA = j33.a(fB, 2.0f, 3.0f, fB * fB);
                    }
                } else {
                    bn0 bn0Var = ed0Var.g;
                    float f5 = bn0Var.f + bn0Var.j;
                    bn0 bn0Var2 = ed0Var.k;
                    float f6 = (bn0Var2.f + bn0Var2.j) - f5;
                    if (f6 > 1.0f) {
                        float fB2 = xu9.b((xu9.b(((((Number) an0Var.d.e()).floatValue() + ((Number) an0Var.b.e()).floatValue()) - f5) / f6, 0.0f, 1.0f) - 0.35f) / 0.6f, 0.0f, 1.0f);
                        fA = j33.a(fB2, 2.0f, 3.0f, fB2 * fB2);
                    }
                }
                return Float.valueOf(fA);
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                ((z83) obj2).n((g70) obj);
                return mm7Var;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                ((z83) obj2).n((cm) obj);
                return mm7Var;
            default:
                qx0 qx0Var2 = (qx0) obj;
                if (((f21) ((g21) obj2)).d) {
                    qx0Var2.o();
                }
                return mm7Var;
        }
    }
}

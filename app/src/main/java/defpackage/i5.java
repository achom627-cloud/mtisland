package defpackage;

import android.view.Choreographer;
import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class i5 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public /* synthetic */ i5(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        v16 v16Var;
        long j;
        z = false;
        z = false;
        boolean z = false;
        switch (this.U) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                return ((z4) this.V).k(Integer.valueOf(iIntValue), ((List) this.W).get(iIntValue));
            case 1:
                gw3 gw3Var = (gw3) this.V;
                synchronized (gw3Var.c) {
                    try {
                        gw3Var.e = true;
                        ty4 ty4Var = gw3Var.d;
                        Object[] objArr = ty4Var.U;
                        int i = ty4Var.W;
                        for (int i2 = 0; i2 < i; i2++) {
                            s85 s85Var = (s85) ((yw7) objArr[i2]).get();
                            if (s85Var != null && (v16Var = s85Var.b) != null) {
                                v16Var.closeConnection();
                                s85Var.b = null;
                            }
                        }
                        gw3Var.d.j();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                fc7 fc7Var = ((eg) this.W).V;
                fc7Var.b.set(null);
                fc7Var.a.g();
                return mm7.a;
            case 2:
                di diVar = (di) this.V;
                ei eiVar = (ei) this.W;
                synchronized (diVar.Y) {
                    diVar.a0.remove(eiVar);
                }
                return mm7.a;
            case 3:
                ((Choreographer) ((fi) this.V).V).removeFrameCallback((ei) this.W);
                return mm7.a;
            case 4:
                int iIntValue2 = ((Number) obj).intValue();
                return ((z4) this.V).k(Integer.valueOf(iIntValue2), ((List) this.W).get(iIntValue2));
            case 5:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                xx0 xx0Var = (xx0) this.V;
                String str = ((vd6) this.W).a;
                str.getClass();
                xq7.I(xx0Var, new m10(xx0Var, str, zBooleanValue, (rp1) null, 2));
                return mm7.a;
            case 6:
                int iIntValue3 = ((Number) obj).intValue();
                return ((z4) this.V).k(Integer.valueOf(iIntValue3), ((List) this.W).get(iIntValue3));
            case 7:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                h01 h01Var = (h01) this.V;
                xq7.I(h01Var, new m10(h01Var, ((oq3) this.W).b, zBooleanValue2, (rp1) null, 3));
                return mm7.a;
            case 8:
                int iIntValue4 = ((Number) obj).intValue();
                return ((z4) this.V).k(Integer.valueOf(iIntValue4), ((List) this.W).get(iIntValue4));
            case 9:
                int iIntValue5 = ((Number) obj).intValue();
                return ((z4) this.V).k(Integer.valueOf(iIntValue5), ((List) this.W).get(iIntValue5));
            case 10:
                int iIntValue6 = ((Number) obj).intValue();
                return ((z4) this.V).k(Integer.valueOf(iIntValue6), ((List) this.W).get(iIntValue6));
            case 11:
                int iIntValue7 = ((Number) obj).intValue();
                return ((z4) this.V).k(Integer.valueOf(iIntValue7), ((List) this.W).get(iIntValue7));
            case 12:
                int iIntValue8 = ((Number) obj).intValue();
                return ((z4) this.V).k(Integer.valueOf(iIntValue8), ((List) this.W).get(iIntValue8));
            case 13:
                int iIntValue9 = ((Number) obj).intValue();
                return ((z4) this.V).k(Integer.valueOf(iIntValue9), ((List) this.W).get(iIntValue9));
            case 14:
                KeyEvent keyEvent = ((x34) obj).a;
                if (((hb4) this.V).a() == ci3.V && keyEvent.getKeyCode() == 4 && e7a.d(keyEvent) == 1) {
                    ((rb7) this.W).g(null);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 15:
                int iIntValue10 = ((Number) obj).intValue();
                return ((xj1) this.V).k(Integer.valueOf(iIntValue10), ((List) this.W).get(iIntValue10));
            case 16:
                hw6 hw6Var = (hw6) obj;
                synchronized (iw6.c) {
                    j = iw6.e;
                    iw6.e = 1 + j;
                }
                return new my4(j, hw6Var, (z83) this.V, (z83) this.W);
            case 17:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ((vw6) this.V).put(Long.valueOf(((k21) this.W).a), bool);
                return mm7.a;
            case 18:
                int iIntValue11 = ((Number) obj).intValue();
                return ((xj1) this.V).k(Integer.valueOf(iIntValue11), ((List) this.W).get(iIntValue11));
            case 19:
                return ((kc) this.V).n(((ArrayList) this.W).get(((Number) obj).intValue()));
            case 20:
                j30 j30Var = (j30) this.V;
                Object obj2 = j30Var.c;
                wl0 wl0Var = (wl0) this.W;
                synchronized (obj2) {
                    ((ArrayList) j30Var.e).remove(wl0Var);
                }
                return mm7.a;
            case 21:
                ei1 ei1Var = (ei1) this.V;
                hj4 hj4Var = (hj4) this.W;
                if (ei1Var == hj4Var.h) {
                    hj4Var.h = null;
                }
                return mm7.a;
            case 22:
                long j2 = ((p95) obj).a;
                oy4 oy4Var = (oy4) this.W;
                s86 s86Var = lk4.a;
                oy4Var.setValue(Boolean.TRUE);
                ((dt7) this.V).e();
                return mm7.a;
            case 23:
                return ((ib4) this.V).n(((List) this.W).get(((Number) obj).intValue()));
            case 24:
                return ((i35) this.V).n(((List) this.W).get(((Number) obj).intValue()));
            case 25:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                ((vw6) this.V).put((ez) this.W, bool2);
                return mm7.a;
            case 26:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                ((vw6) this.V).put((rv2) this.W, bool3);
                return mm7.a;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                int iIntValue12 = ((Number) obj).intValue();
                return ((fb6) this.V).k(Integer.valueOf(iIntValue12), ((List) this.W).get(iIntValue12));
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                int iIntValue13 = ((Number) obj).intValue();
                return ((fb6) this.V).k(Integer.valueOf(iIntValue13), ((List) this.W).get(iIntValue13));
            default:
                int iIntValue14 = ((Number) obj).intValue();
                return ((fb6) this.V).k(Integer.valueOf(iIntValue14), ((List) this.W).get(iIntValue14));
        }
    }
}

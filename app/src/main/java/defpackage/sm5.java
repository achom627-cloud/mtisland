package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sm5 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ sm5(int i, Object obj, Object obj2, Object obj3) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0072  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x83
    public final Object c() {
        int i;
        int i2 = this.U;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        mm7 mm7Var = mm7.a;
        Object obj = this.X;
        Object obj2 = this.W;
        Object obj3 = this.V;
        switch (i2) {
            case 0:
                dt7 dt7Var = (dt7) obj2;
                an5 an5Var = (an5) obj;
                if (((k21) obj3).d0) {
                    dt7Var.d();
                }
                if (an5Var != null) {
                    an5Var.d.c();
                }
                return mm7Var;
            case 1:
                uz4 uz4Var = (uz4) obj2;
                Object value = ((lk) obj3).a.a().d.getValue();
                float f = pd6.a;
                uz4 uz4Var2 = (uz4) ((qz6) obj).getValue();
                return new ch5(value, Boolean.valueOf(oz3.d(uz4Var2 != null ? uz4Var2.Z : null, uz4Var.Z)));
            case 2:
                ((dt7) obj2).d();
                ((z83) obj3).n(Boolean.valueOf(!((vd6) obj).b));
                return mm7Var;
            case 3:
                wg6 wg6Var = (wg6) obj2;
                q05 q05Var = (q05) obj;
                if (((vg6) ((oy4) obj3).getValue()).a) {
                    xq7.I(wg6Var, new bb1(wg6Var, "", objArr2 == true ? 1 : 0, 26));
                    xq7.I(wg6Var, new o5(wg6Var, z, objArr == true ? 1 : 0, 14));
                } else {
                    xq7.U(q05Var);
                }
                return mm7Var;
            case 4:
                ((dt7) obj2).d();
                ((n93) obj3).k(Long.valueOf(((gf1) obj).a), Boolean.TRUE);
                return mm7Var;
            case 5:
                da2 da2Var = af2.a;
                t7a.e((gr1) obj3, o92.W, null, new bb1((Context) obj2, (hf1) obj, objArr3 == true ? 1 : 0, 27), 2);
                return mm7Var;
            case 6:
                ((dt7) obj2).d();
                ((z83) obj3).n(Long.valueOf(((hf1) obj).a));
                return mm7Var;
            case 7:
                oy4 oy4Var = (oy4) obj2;
                fi5 fi5Var = (fi5) obj;
                if (SystemClock.uptimeMillis() - ((hi5) obj3).i() > 600) {
                    fi5Var.k(ln4.i(((Number) oy4Var.getValue()).floatValue()));
                }
                return mm7Var;
            case 8:
                ((z83) obj3).n(Float.valueOf(((Number) ((oy4) obj).getValue()).floatValue()));
                ((x83) obj2).c();
                return mm7Var;
            case 9:
                ((dt7) obj2).d();
                tz6 tz6Var = ((b47) obj3).e;
                tz6Var.getClass();
                tz6Var.l(null, (om7) obj);
                return mm7Var;
            case 10:
                qz6 qz6Var = (qz6) obj2;
                oy4 oy4Var2 = (oy4) obj;
                if (((Boolean) ((oy4) obj3).getValue()).booleanValue() && ((Boolean) qz6Var.getValue()).booleanValue() && !((Boolean) oy4Var2.getValue()).booleanValue()) {
                    oy4Var2.setValue(Boolean.TRUE);
                }
                return mm7Var;
            case 11:
                ((dt7) obj2).d();
                ((en7) obj3).e((om7) obj);
                return mm7Var;
            case 12:
                lm6 lm6Var = (lm6) obj3;
                zh0 zh0Var = (zh0) obj2;
                qg3 qg3Var = (qg3) obj;
                jm6 jm6Var = ((im6) lm6Var.e.getValue()).c() ? (jm6) lm6Var.f.getValue() : null;
                if (jm6Var != null) {
                    int i3 = jm6Var.h;
                    if (i3 == 1) {
                        i = 1;
                    } else if (i3 == 0) {
                        i = 0;
                    } else {
                        if (i3 == 0 || i3 == 1) {
                            Log.e("CXCP", "Custom operating mode " + i3 + " conflicts with standard modes");
                            ev2.o("kotlin.Unit");
                            return null;
                        }
                        i = i3;
                    }
                } else {
                    i = 0;
                }
                return zh0Var.a(i, jm6Var, false, qg3Var, null, (Map) lm6Var.c.getValue(), (Map) lm6Var.d.getValue());
            case 13:
                c0 c0Var = (c0) obj3;
                c0Var.removeOnAttachStateChangeListener((wt7) obj2);
                wg9.d(c0Var).a.remove((b66) obj);
                return mm7Var;
            default:
                return Float.valueOf(((((hi5) obj3).i() - ((Number) ((oy4) obj2).getValue()).longValue()) - (((Number) ((oy4) obj).getValue()).longValue() * 80)) / 80.0f);
        }
    }

    public /* synthetic */ sm5(dt7 dt7Var, Object obj, Object obj2, int i) {
        this.U = i;
        this.W = dt7Var;
        this.V = obj;
        this.X = obj2;
    }
}

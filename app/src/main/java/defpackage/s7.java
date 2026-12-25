package defpackage;

import android.content.Context;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s7 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ s7(Set set, x83 x83Var, x83 x83Var2, z83 z83Var, boolean z) {
        this.U = 8;
        this.X = set;
        this.V = x83Var;
        this.Y = z83Var;
        this.W = z;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        boolean z = this.W;
        Object obj = this.Y;
        Object obj2 = this.V;
        Object obj3 = this.X;
        switch (i) {
            case 0:
                qz6 qz6Var = (qz6) obj3;
                Context context = (Context) obj2;
                w7 w7Var = (w7) obj;
                if (((y31) qz6Var.getValue()).a.c == x31.a0) {
                    boolean zD = aa9.d(context);
                    if (!z && zD && !((y31) qz6Var.getValue()).a.K && ((Number) w7Var.i.U.getValue()).intValue() < 2) {
                        w7Var.j();
                    }
                }
                return mm7Var;
            case 1:
                j6 j6Var = (j6) obj;
                qz6 qz6Var2 = (qz6) obj3;
                boolean zD2 = aa9.d((Context) obj2);
                if (!z && zD2 && !((y31) qz6Var2.getValue()).a.K) {
                    j6Var.j();
                }
                return mm7Var;
            case 2:
                bn0 bn0Var = (bn0) obj2;
                bn0 bn0Var2 = ((ed0) obj3).m;
                float fFloatValue = ((Number) ((lj) obj).e()).floatValue();
                return new rs1(q58.e(bn0Var2.e, bn0Var.e, fFloatValue), q58.e(bn0Var2.f, bn0Var.f, fFloatValue), q58.e(bn0Var2.i, bn0Var.i, fFloatValue), q58.e(bn0Var2.j, bn0Var.j, fFloatValue), q58.e(bn0Var2.g, bn0Var.g, fFloatValue), q58.e(bn0Var2.h, bn0Var.h, fFloatValue), q58.e(bn0Var2.b, bn0Var.b, fFloatValue), this.W);
            case 3:
                x6 x6Var = (x6) obj;
                qz6 qz6Var3 = (qz6) obj3;
                boolean zD3 = aa9.d((Context) obj2);
                if (!z && zD3 && !((y31) qz6Var3.getValue()).a.K) {
                    x6Var.j();
                }
                return mm7Var;
            case 4:
                z6 z6Var = (z6) obj;
                qz6 qz6Var4 = (qz6) obj3;
                boolean zD4 = aa9.d((Context) obj2);
                if (!z && zD4 && !((y31) qz6Var4.getValue()).a.K) {
                    z6Var.j();
                }
                return mm7Var;
            case 5:
                b8 b8Var = (b8) obj;
                qz6 qz6Var5 = (qz6) obj3;
                boolean zD5 = aa9.d((Context) obj2);
                if (!z && zD5 && !((y31) qz6Var5.getValue()).a.K) {
                    b8Var.j();
                }
                return mm7Var;
            case 6:
                ((dt7) obj3).d();
                ((n93) obj2).k(Long.valueOf(((ff1) obj).a), Boolean.valueOf(z));
                return mm7Var;
            case 7:
                ((dt7) obj3).d();
                ((n93) obj2).k(Long.valueOf(((if1) obj).a), Boolean.valueOf(z));
                return mm7Var;
            default:
                return new sq6((Set) obj3, (x83) obj2, tq6.U, (z83) obj, this.W);
        }
    }

    public /* synthetic */ s7(oy4 oy4Var, Context context, boolean z, w7 w7Var) {
        this.U = 0;
        this.X = oy4Var;
        this.V = context;
        this.W = z;
        this.Y = w7Var;
    }

    public /* synthetic */ s7(Context context, boolean z, u10 u10Var, oy4 oy4Var, int i) {
        this.U = i;
        this.V = context;
        this.W = z;
        this.Y = u10Var;
        this.X = oy4Var;
    }

    public /* synthetic */ s7(int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.U = i;
        this.X = obj;
        this.V = obj2;
        this.Y = obj3;
        this.W = z;
    }
}

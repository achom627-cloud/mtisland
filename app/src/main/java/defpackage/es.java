package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class es {
    public final Context a;
    public final lc0 b;
    public dz6 c;
    public final tz6 d;
    public final g06 e;
    public final tz6 f;
    public final tz6 g;
    public final g06 h;
    public final tz6 i;
    public final g06 j;
    public final tz6 k;
    public final g06 l;

    public es(Context context) {
        this.a = context;
        y37 y37VarA = e7a.a();
        da2 da2Var = af2.a;
        o92 o92Var = o92.W;
        lc0 lc0VarA = l69.a(e69.h(y37VarA, o92Var));
        this.b = lc0VarA;
        lr2 lr2Var = lr2.U;
        tz6 tz6VarA = ws9.a(lr2Var);
        this.d = tz6VarA;
        this.e = pz9.b(tz6VarA);
        Boolean bool = Boolean.FALSE;
        this.f = ws9.a(bool);
        tz6 tz6VarA2 = ws9.a(bool);
        this.g = tz6VarA2;
        this.h = pz9.s(pz9.n(new x72(tz6VarA, tz6VarA2, new ds(this, null, 0), 2), o92Var), lc0VarA, jq6.a, lr2Var);
        tz6 tz6VarA3 = ws9.a(bool);
        this.i = tz6VarA3;
        this.j = pz9.b(tz6VarA3);
        tz6 tz6VarA4 = ws9.a(bool);
        this.k = tz6VarA4;
        this.l = pz9.b(tz6VarA4);
        g77 g77Var = new g77(new as(this, 0));
        dz6 dz6Var = this.c;
        if (dz6Var != null) {
            dz6Var.m(null);
        }
        this.c = t7a.e(lc0VarA, null, null, new bs(this, null), 3);
        xq7.W(context, (sn) g77Var.getValue());
    }

    public final qq a(String str) {
        str.getClass();
        float f = gn1.a;
        int i = xq7.i(this.a, 48);
        oq3 oq3Var = (oq3) ((Map) this.e.U.getValue()).get(str);
        if (oq3Var == null) {
            return null;
        }
        ye yeVar = new ye(oq3Var.b(i));
        Bitmap bitmapC = oq3Var.c(i);
        return new qq(str, yeVar, bitmapC != null ? new ye(bitmapC) : null);
    }

    public final void b(List list) {
        list.getClass();
        float f = gn1.a;
        int i = xq7.i(this.a, 48);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            mr6 mr6Var = (mr6) it.next();
            try {
                oq3 oq3Var = (oq3) ((Map) this.e.U.getValue()).get(mr6Var.o);
                if (oq3Var != null) {
                    mr6Var.u = oq3Var.b(i);
                    mr6Var.v = oq3Var.c(i);
                    Bitmap bitmap = mr6Var.u;
                    if (bitmap != null) {
                        mr6Var.w = new ye(xq7.f(bitmap, i));
                    }
                    Bitmap bitmap2 = mr6Var.v;
                    if (bitmap2 != null) {
                        mr6Var.x = new ye(bitmap2);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }
}

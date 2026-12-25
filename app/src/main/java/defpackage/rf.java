package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rf implements h11 {
    public final he7 a;
    public final uh0 b;
    public final t17 c;

    public rf(he7 he7Var, uh0 uh0Var, t17 t17Var) {
        he7Var.getClass();
        uh0Var.getClass();
        this.a = he7Var;
        this.b = uh0Var;
        this.c = t17Var;
    }

    @Override // defpackage.h11
    public final g11 a(nh0 nh0Var, Map map, m11 m11Var) throws Exception {
        int i;
        g11 g11Var;
        ArrayList arrayList;
        tm9 tm9Var = tm9.W;
        nh0Var.getClass();
        map.getClass();
        m11Var.getClass();
        uh0 uh0Var = this.b;
        int i2 = uh0Var.h;
        if (i2 == 0) {
            i = 0;
        } else if (i2 == 1) {
            i = 1;
        } else {
            if (i2 == 2) {
                throw new IllegalArgumentException("Unsupported session mode: " + ((Object) y9a.d(uh0Var.h)));
            }
            i = i2;
        }
        fe5 fe5VarB = eba.b(uh0Var, this.c, map);
        ArrayList arrayList2 = fe5VarB.a;
        if (arrayList2.isEmpty()) {
            Log.w("CXCP", "Failed to create OutputConfigurations for " + uh0Var);
            m11Var.a();
            return tm9Var;
        }
        ArrayList arrayList3 = uh0Var.d;
        if (arrayList3 != null) {
            arrayList = new ArrayList(ye1.r(arrayList3, 10));
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList3.get(i3);
                i3++;
                re5 re5Var = (re5) df1.d0(((lw3) obj).a.a);
                arrayList.add(new dw3(re5Var.a.getWidth(), re5Var.a.getHeight(), re5Var.b));
            }
            g11Var = null;
        } else {
            g11Var = null;
            arrayList = null;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList.get(i4);
                i4++;
                if (((dw3) obj2).c != ((dw3) arrayList.get(0)).c) {
                    ev2.r("All InputStream.Config objects must have the same format for multi resolution");
                    return g11Var;
                }
            }
        }
        if (nh0Var.Z(new mm6(i, arrayList, arrayList2, (Executor) this.a.h.getValue(), m11Var, uh0Var.f, uh0Var.g))) {
            return new f11(fe5VarB.b, fe5VarB.d);
        }
        Log.w("CXCP", "Failed to create capture session from " + nh0Var + " for " + m11Var + '!');
        m11Var.a();
        return tm9Var;
    }
}

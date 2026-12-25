package defpackage;

import android.os.Build;
import android.util.Log;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gg3 {
    public final ai0 a;
    public final fg3 b;
    public final List c;
    public final tz6 d;

    public gg3(he7 he7Var, ai0 ai0Var, uh0 uh0Var, me4 me4Var, List list, dg0 dg0Var) {
        he7Var.getClass();
        uh0Var.getClass();
        me4Var.getClass();
        list.getClass();
        dg0Var.getClass();
        this.a = ai0Var;
        this.c = uh0Var.l;
        Map map = uh0Var.j;
        Map map2 = uh0Var.m;
        cr4 cr4Var = dj0.c;
        Object obj = map.get(cr4Var);
        Boolean bool = Boolean.TRUE;
        if (oz3.d(obj, bool) || oz3.d(map2.get(cr4Var), bool)) {
            Log.i("CXCP", cr4Var + " is set to true, ignoring GraphState3A parameters.");
        }
        wh0 wh0Var = uh0Var.o;
        wh0Var.getClass();
        dg0Var.b.getClass();
        ko6 ko6Var = wh0Var.b;
        Set set = (Set) dg0.c.get(Build.MANUFACTURER);
        int iMax = (set == null || !set.contains(Build.DEVICE) || Build.VERSION.SDK_INT >= 34) ? 0 : Math.max(0, 10);
        ko6Var.getClass();
        int iMax2 = Math.max(iMax, ko6Var.U);
        u01 u01Var = iMax2 != 0 ? new u01(iMax2) : null;
        fg3 fg3Var = new fg3(ai0Var, map, map2, df1.U(list, u01Var != null ? qz8.k(u01Var) : kr2.U), bt.w(new Object[]{me4Var, u01Var}), he7Var.a, he7Var.f);
        this.b = fg3Var;
        if (u01Var != null) {
            if (u01Var.W != null) {
                ev2.r("GraphLoop has already been set!");
                throw null;
            }
            u01Var.W = fg3Var;
            fg3Var.G(false);
            Log.w("CXCP", "Capture processing has been disabled for " + fg3Var + " until " + u01Var.U + " frames have been completed.");
        }
        this.d = ws9.a(mg3.b);
    }

    public final void a(kg3 kg3Var) {
        tz6 tz6Var;
        Object value;
        pg3 pg3Var;
        Log.d("CXCP", this + " onGraphError(" + kg3Var + ')');
        do {
            tz6Var = this.d;
            value = tz6Var.getValue();
            pg3Var = (pg3) value;
        } while (!tz6Var.j(value, ((pg3Var instanceof ng3) || (pg3Var instanceof mg3)) ? mg3.b : kg3Var));
        for (qg3 qg3Var : this.c) {
            qg3Var.getClass();
            qg3Var.a.b(qg3Var.a(), kg3Var);
        }
    }

    public final void b(p01 p01Var) {
        Log.d("CXCP", this + " onGraphStarted");
        lg3 lg3Var = lg3.b;
        this.d.k(lg3Var);
        this.b.I(p01Var);
        for (qg3 qg3Var : this.c) {
            qg3Var.a.b(qg3Var.a(), lg3Var);
        }
    }

    public final void c() {
        Log.d("CXCP", this + " onGraphStopped");
        tz6 tz6Var = this.d;
        mg3 mg3Var = mg3.b;
        tz6Var.k(mg3Var);
        this.b.I(null);
        for (qg3 qg3Var : this.c) {
            qg3Var.a.b(qg3Var.a(), mg3Var);
        }
    }

    public final void d(m46 m46Var) {
        fg3 fg3Var = this.b;
        synchronized (fg3Var.b0) {
            try {
                m46 m46Var2 = fg3Var.e0;
                fg3Var.e0 = m46Var;
                if (m46Var2 != null || m46Var != null) {
                    kf1 kf1Var = fg3Var.a0;
                    if (m46Var != null) {
                        kf1Var.N(new xf3(m46Var));
                    } else {
                        kf1Var.N(tf3.d);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (m46Var == null) {
            int size = fg3Var.X.size();
            for (int i = 0; i < size; i++) {
                ((bg3) fg3Var.X.get(i)).c();
            }
        }
    }

    public final void e(LinkedHashMap linkedHashMap) {
        fg3 fg3Var = this.b;
        fg3Var.getClass();
        synchronized (fg3Var.b0) {
            fg3Var.a0.N(new wf3(fg3Var.f0, linkedHashMap));
        }
    }

    public final String toString() {
        return "GraphProcessor(cameraGraph: " + this.a + ')';
    }
}

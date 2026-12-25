package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uk3 {
    public c64 c;
    public boolean i;
    public boolean k;
    public boolean m;
    public final ji5 a = a5a.k(null);
    public final gi5 b = new gi5(-1);
    public final HashMap d = new HashMap();
    public x16 e = x16.e;
    public final ji5 f = a5a.k(new p95(0));
    public final lj g = new lj(new p95(0), hv9.f, null, 12);
    public final gi5 h = new gi5(0);
    public final gi5 j = new gi5(0);
    public long l = 0;
    public float n = Float.MAX_VALUE;

    public static int b(LinkedHashMap linkedHashMap, long j) {
        float fIntBitsToFloat;
        float fIntBitsToFloat2;
        Object obj;
        Iterator it = linkedHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                x16 x16Var = (x16) ((Map.Entry) next).getValue();
                int i = (int) (j & 4294967295L);
                float fIntBitsToFloat3 = Float.intBitsToFloat(i);
                float f = x16Var.b;
                float f2 = x16Var.d;
                if (fIntBitsToFloat3 < f) {
                    fIntBitsToFloat = f - Float.intBitsToFloat(i);
                } else {
                    fIntBitsToFloat = Float.intBitsToFloat(i) > f2 ? Float.intBitsToFloat(i) - f2 : 0.0f;
                }
                do {
                    Object next2 = it.next();
                    x16 x16Var2 = (x16) ((Map.Entry) next2).getValue();
                    float fIntBitsToFloat4 = Float.intBitsToFloat(i);
                    float f3 = x16Var2.b;
                    float f4 = x16Var2.d;
                    if (fIntBitsToFloat4 < f3) {
                        fIntBitsToFloat2 = f3 - Float.intBitsToFloat(i);
                    } else {
                        fIntBitsToFloat2 = Float.intBitsToFloat(i) > f4 ? Float.intBitsToFloat(i) - f4 : 0.0f;
                    }
                    if (Float.compare(fIntBitsToFloat, fIntBitsToFloat2) > 0) {
                        next = next2;
                        fIntBitsToFloat = fIntBitsToFloat2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry != null) {
            return ((Number) entry.getKey()).intValue();
        }
        return -1;
    }

    public final void a() {
        this.a.setValue(null);
        this.b.i(-1);
        this.m = false;
        this.i = false;
        this.k = false;
        c(0L);
        this.l = 0L;
    }

    public final void c(long j) {
        this.f.setValue(new p95(j));
    }
}

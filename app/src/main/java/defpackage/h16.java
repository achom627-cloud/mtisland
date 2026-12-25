package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h16 implements es7 {
    public long U;
    public long V;
    public final Object W;
    public final Object X;

    public h16(jj4 jj4Var, long j) {
        this.X = jj4Var;
        this.W = new LinkedHashMap(0, 0.75f, true);
        this.U = j;
        if (j > 0) {
            return;
        }
        ev2.o("maxSize <= 0");
        throw null;
    }

    @Override // defpackage.es7
    public boolean a() {
        return true;
    }

    @Override // defpackage.es7
    public long b(hm hmVar, hm hmVar2, hm hmVar3) {
        return Long.MAX_VALUE;
    }

    public void c(Object obj, Object obj2, g16 g16Var) {
        g16 g16Var2 = (g16) obj2;
        ((ts8) ((jj4) this.X).V).m((rp4) obj, g16Var2.a, g16Var2.b, g16Var2.c);
    }

    public long d() {
        if (this.V == -1) {
            long jG = 0;
            for (Map.Entry entry : ((LinkedHashMap) this.W).entrySet()) {
                jG += g(entry.getKey(), entry.getValue());
            }
            this.V = jG;
        }
        return this.V;
    }

    public long e(long j) {
        long j2 = this.V;
        if (j + j2 <= 0) {
            return 0L;
        }
        long j3 = j + j2;
        long j4 = this.U;
        long j5 = j3 / j4;
        return (((c46) this.X) == c46.U || j5 % 2 == 0) ? j3 - (j5 * j4) : ((j5 + 1) * j4) - j3;
    }

    public hm f(long j, hm hmVar, hm hmVar2, hm hmVar3) {
        long j2 = this.V;
        long j3 = j + j2;
        long j4 = this.U;
        return j3 > j4 ? ((gs7) this.W).l(j4 - j2, hmVar, hmVar3, hmVar2) : hmVar2;
    }

    public long g(Object obj, Object obj2) throws Exception {
        try {
            long j = ((g16) obj2).c;
            if (j >= 0) {
                return j;
            }
            throw new IllegalStateException(("sizeOf(" + obj + ", " + obj2 + ") returned a negative value: " + j).toString());
        } catch (Exception e) {
            this.V = -1L;
            throw e;
        }
    }

    public void h(long j) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.W;
        while (d() > j) {
            if (linkedHashMap.isEmpty()) {
                if (d() == 0) {
                    return;
                }
                ev2.r("sizeOf() is returning inconsistent values");
                return;
            } else {
                Map.Entry entry = (Map.Entry) df1.E(linkedHashMap.entrySet());
                Object key = entry.getKey();
                Object value = entry.getValue();
                linkedHashMap.remove(key);
                this.V = d() - g(key, value);
                c(key, value, null);
            }
        }
    }

    @Override // defpackage.es7
    public hm l(long j, hm hmVar, hm hmVar2, hm hmVar3) {
        return ((gs7) this.W).l(e(j), hmVar, hmVar2, f(j, hmVar, hmVar3, hmVar2));
    }

    @Override // defpackage.es7
    public hm p(long j, hm hmVar, hm hmVar2, hm hmVar3) {
        return ((gs7) this.W).p(e(j), hmVar, hmVar2, f(j, hmVar, hmVar3, hmVar2));
    }

    public h16(gs7 gs7Var, c46 c46Var, long j) {
        this.W = gs7Var;
        this.X = c46Var;
        this.U = ((long) (gs7Var.o() + gs7Var.k())) * 1000000;
        this.V = j * 1000000;
    }
}

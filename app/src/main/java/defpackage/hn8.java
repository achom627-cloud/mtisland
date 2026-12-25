package defpackage;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hn8 extends be8 {
    public final boolean a;
    public final ch8 b;

    public hn8(boolean z, ch8 ch8Var) {
        this.a = z;
        this.b = ch8Var;
    }

    public final wd8 a(Map map) {
        Object obj;
        dn8 dn8Var;
        al8 al8Var;
        Map mapH;
        try {
            wd8 wd8VarC = this.b.c(map);
            if (wd8VarC == null) {
                obj = null;
            } else {
                pe8 pe8Var = wd8VarC.a;
                if (pe8Var != null) {
                    return new wd8(pe8Var);
                }
                obj = wd8VarC.b;
            }
            boolean z = this.a;
            if (!z || map == null || (mapH = s69.h("retryThrottling", map)) == null) {
                dn8Var = null;
            } else {
                Double dI = s69.i("maxTokens", mapH);
                c89.n(dI, "maxTokens cannot be empty");
                float fFloatValue = dI.floatValue();
                Double dI2 = s69.i("tokenRatio", mapH);
                c89.n(dI2, "tokenRatio cannot be empty");
                float fFloatValue2 = dI2.floatValue();
                c89.k("maxToken should be greater than zero", fFloatValue > 0.0f);
                c89.k("tokenRatio should be greater than zero", fFloatValue2 > 0.0f);
                dn8Var = new dn8(fFloatValue, fFloatValue2);
            }
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            Map mapH2 = map == null ? null : s69.h("healthCheckConfig", map);
            List<Map> listF = s69.f("methodConfig", map);
            if (listF == null) {
                listF = null;
            } else {
                s69.n(listF);
            }
            if (listF == null) {
                al8Var = new al8(null, map2, map3, dn8Var, obj, mapH2);
            } else {
                yk8 yk8Var = null;
                for (Map map4 : listF) {
                    yk8 yk8Var2 = new yk8(map4, z);
                    List<Map> listF2 = s69.f("name", map4);
                    if (listF2 == null) {
                        listF2 = null;
                    } else {
                        s69.n(listF2);
                    }
                    if (listF2 != null && !listF2.isEmpty()) {
                        for (Map map5 : listF2) {
                            String strK = s69.k("service", map5);
                            String strK2 = s69.k("method", map5);
                            if (a89.f(strK)) {
                                c89.h(strK2, "missing service name for method %s", a89.f(strK2));
                                c89.h(map, "Duplicate default method config in service config %s", yk8Var == null);
                                yk8Var = yk8Var2;
                            } else if (a89.f(strK2)) {
                                c89.h(strK, "Duplicate service %s", !map3.containsKey(strK));
                                map3.put(strK, yk8Var2);
                            } else {
                                String strD = ng5.d(strK, strK2);
                                c89.h(strD, "Duplicate method name %s", !map2.containsKey(strD));
                                map2.put(strD, yk8Var2);
                            }
                        }
                    }
                }
                al8Var = new al8(yk8Var, map2, map3, dn8Var, obj, mapH2);
            }
            return new wd8(al8Var);
        } catch (RuntimeException e) {
            return new wd8(pe8.g.e("failed to parse service config").d(e));
        } catch (Throwable th) {
            return new wd8(pe8.m.e("Unexpected error parsing service config").d(th));
        }
    }
}

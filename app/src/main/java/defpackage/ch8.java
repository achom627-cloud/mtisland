package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ch8 extends yc8 {
    public final bd8 b;
    public final yc8 c;

    public ch8(bd8 bd8Var) {
        yc8 ri8Var;
        c89.n(bd8Var, "registry");
        this.b = bd8Var;
        synchronized (bd8Var) {
            ri8Var = (yc8) bd8Var.b.get("pick_first");
        }
        if (ri8Var == null) {
            pe8 pe8Var = pe8.m;
            StringBuilder sb = new StringBuilder(192);
            sb.append("Could not find policy 'pick_first'. Make sure its implementation is either registered to LoadBalancerRegistry or included in META-INF/services/io.grpc.LoadBalancerProvider from your jar files.");
            pe8 pe8VarE = pe8Var.e(sb.toString());
            ri8Var = new ri8(new mc8(pc8.a(pe8VarE)), pe8VarE);
        }
        this.c = ri8Var;
    }

    @Override // defpackage.lc8
    public final /* synthetic */ wc8 a(nc8 nc8Var) {
        return new bh8(this, nc8Var);
    }

    @Override // defpackage.yc8
    public final String b() {
        return "auto_configured_internal";
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0041  */
    @Override // defpackage.yc8
    public final wd8 c(Map map) {
        List<on8> listUnmodifiableList;
        String strK;
        yc8 yc8Var;
        if (map != null) {
            try {
                ArrayList arrayList = new ArrayList();
                if (map.containsKey("loadBalancingConfig")) {
                    List listF = s69.f("loadBalancingConfig", map);
                    if (listF == null) {
                        listF = null;
                    } else {
                        s69.n(listF);
                    }
                    arrayList.addAll(listF);
                }
                if (arrayList.isEmpty() && (strK = s69.k("loadBalancingPolicy", map)) != null) {
                    arrayList.add(Collections.singletonMap(strK.toLowerCase(Locale.ROOT), Collections.EMPTY_MAP));
                }
                List<Map> listUnmodifiableList2 = Collections.unmodifiableList(arrayList);
                if (listUnmodifiableList2 == null) {
                    listUnmodifiableList = null;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    for (Map map2 : listUnmodifiableList2) {
                        if (map2.size() != 1) {
                            int size = map2.size();
                            String strValueOf = String.valueOf(map2);
                            StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 83 + strValueOf.length());
                            sb.append("There are ");
                            sb.append(size);
                            sb.append(" fields in a LoadBalancingConfig object. Exactly one is expected. Config=");
                            sb.append(strValueOf);
                            throw new RuntimeException(sb.toString());
                        }
                        String str = (String) ((Map.Entry) map2.entrySet().iterator().next()).getKey();
                        arrayList2.add(new on8(str, s69.h(str, map2)));
                    }
                    listUnmodifiableList = Collections.unmodifiableList(arrayList2);
                }
            } catch (RuntimeException e) {
                return new wd8(pe8.g.e("can't parse load balancer configuration").d(e));
            }
        } else {
            listUnmodifiableList = null;
        }
        if (listUnmodifiableList == null || listUnmodifiableList.isEmpty()) {
            return null;
        }
        bd8 bd8Var = this.b;
        ArrayList arrayList3 = new ArrayList();
        for (on8 on8Var : listUnmodifiableList) {
            String str2 = on8Var.a;
            synchronized (bd8Var) {
                yc8Var = (yc8) bd8Var.b.get(str2);
            }
            if (yc8Var != null) {
                if (!arrayList3.isEmpty()) {
                    Logger.getLogger(qn8.class.getName()).logp(Level.FINEST, "io.grpc.internal.ServiceConfigUtil", "selectLbPolicyFromList", "{0} specified by Service Config are not available", arrayList3);
                }
                wd8 wd8VarC = yc8Var.c(on8Var.b);
                return wd8VarC.a == null ? new wd8(new pn8(yc8Var, wd8VarC.b)) : wd8VarC;
            }
            arrayList3.add(str2);
        }
        pe8 pe8Var = pe8.g;
        String string = arrayList3.toString();
        StringBuilder sb2 = new StringBuilder(string.length() + 51);
        sb2.append("None of ");
        sb2.append(string);
        sb2.append(" specified by Service Config are available.");
        return new wd8(pe8Var.e(sb2.toString()));
    }
}

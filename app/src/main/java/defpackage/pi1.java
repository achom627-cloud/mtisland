package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pi1 implements ya6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pi1(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.ya6
    public final Bundle a() {
        ch5[] ch5VarArr;
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                Bundle bundle = new Bundle();
                ti1 ti1Var = ((ui1) obj).c0;
                ti1Var.getClass();
                LinkedHashMap linkedHashMap = ti1Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(ti1Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(ti1Var.g));
                return bundle;
            case 1:
                Map mapE = ((la6) obj).e();
                Bundle bundle2 = new Bundle();
                for (Map.Entry entry : mapE.entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    bundle2.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
                }
                return bundle2;
            case 2:
                vn vnVar = (vn) obj;
                while (vn.q(((g73) vnVar.p0.V).Y)) {
                }
                vnVar.q0.d(rb4.ON_STOP);
                return new Bundle();
            case 3:
                return ((r73) obj).R();
            default:
                kf1 kf1Var = (kf1) obj;
                for (Map.Entry entry2 : xl4.j((LinkedHashMap) kf1Var.Y).entrySet()) {
                    kf1Var.L(((tz6) ((py4) entry2.getValue())).getValue(), (String) entry2.getKey());
                }
                for (Map.Entry entry3 : xl4.j((LinkedHashMap) kf1Var.W).entrySet()) {
                    kf1Var.L(((ya6) entry3.getValue()).a(), (String) entry3.getKey());
                }
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) kf1Var.V;
                if (linkedHashMap2.isEmpty()) {
                    ch5VarArr = new ch5[0];
                } else {
                    ArrayList arrayList = new ArrayList(linkedHashMap2.size());
                    for (Map.Entry entry4 : linkedHashMap2.entrySet()) {
                        arrayList.add(new ch5((String) entry4.getKey(), entry4.getValue()));
                    }
                    ch5VarArr = (ch5[]) arrayList.toArray(new ch5[0]);
                }
                return w7a.a((ch5[]) Arrays.copyOf(ch5VarArr, ch5VarArr.length));
        }
    }
}

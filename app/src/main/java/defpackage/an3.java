package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class an3 implements z83 {
    public final /* synthetic */ int U;

    public /* synthetic */ an3(int i, o94 o94Var) {
        this.U = 26;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x02df  */
    /* JADX WARN: Code duplicated, block: B:113:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:118:0x0308  */
    /* JADX WARN: Code duplicated, block: B:120:0x0314  */
    /* JADX WARN: Code duplicated, block: B:125:0x032f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0347  */
    /* JADX WARN: Code duplicated, block: B:164:0x0317 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x038f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x02f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:? A[LOOP:5: B:111:0x02e3->B:170:?, LOOP_END, SYNTHETIC] */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        Set setKeySet;
        Iterator it;
        String string;
        StringBuilder sb;
        double d;
        int i = this.U;
        int i2 = 6;
        int i3 = 5;
        int i4 = 2;
        int i5 = 4;
        int i6 = 3;
        rp1 rp1Var = null;
        boolean z = false;
        int i7 = 1;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                cn3 cn3Var = (cn3) obj;
                cn3Var.getClass();
                eg4 eg4Var = ya2.a;
                cn3Var.X.f(ho3.m, new db(i6, i6, rp1Var));
                ho3 ho3Var = cn3Var.Y;
                nn1 nn1Var = ho3.p;
                ho3Var.f(nn1Var, new xa2(cn3Var, null));
                ho3Var.f(nn1Var, new db(i6, i5, rp1Var));
                return mm7Var;
            case 1:
                ((aa5) obj).getClass();
                return mm7Var;
            case 2:
                obj.getClass();
                return mm7Var;
            case 3:
                hc1 hc1Var = (hc1) obj;
                hc1Var.getClass();
                co3 co3Var = (co3) hc1Var.b;
                LinkedHashMap linkedHashMap = co3Var.b;
                LinkedHashSet linkedHashSet = co3Var.a;
                linkedHashMap.getClass();
                int size = linkedHashMap.size();
                List listK = kr2.U;
                if (size != 0) {
                    Iterator it2 = linkedHashMap.entrySet().iterator();
                    if (it2.hasNext()) {
                        Map.Entry entry = (Map.Entry) it2.next();
                        if (it2.hasNext()) {
                            ArrayList arrayList = new ArrayList(linkedHashMap.size());
                            arrayList.add(new ch5(entry.getKey(), entry.getValue()));
                            do {
                                Map.Entry entry2 = (Map.Entry) it2.next();
                                arrayList.add(new ch5(entry2.getKey(), entry2.getValue()));
                            } while (it2.hasNext());
                            listK = arrayList;
                        } else {
                            listK = qz8.k(new ch5(entry.getKey(), entry.getValue()));
                        }
                    }
                }
                List<ch5> listG0 = df1.g0(listK, new e53(25));
                Charset charset = co3Var.c;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : linkedHashSet) {
                    if (!linkedHashMap.containsKey((Charset) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                List<Charset> listG1 = df1.g0(arrayList2, new e53(24));
                if (linkedHashSet.isEmpty()) {
                    setKeySet = linkedHashMap.keySet();
                    if ((setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                        it = setKeySet.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (!oz3.d((Charset) it.next(), fa1.a)) {
                                    sb = new StringBuilder();
                                    for (Charset charset2 : listG1) {
                                        if (sb.length() > 0) {
                                            sb.append(",");
                                        }
                                        charset2.getClass();
                                        String strName = charset2.name();
                                        strName.getClass();
                                        sb.append(strName);
                                    }
                                    for (ch5 ch5Var : listG0) {
                                        Charset charset3 = (Charset) ch5Var.U;
                                        float fFloatValue = ((Number) ch5Var.V).floatValue();
                                        if (sb.length() > 0) {
                                            sb.append(",");
                                        }
                                        d = fFloatValue;
                                        if (0.0d <= d || d > 1.0d) {
                                            ev2.r("Check failed.");
                                            return null;
                                        }
                                        double dI = ((double) ln4.i(100.0f * fFloatValue)) / 100.0d;
                                        StringBuilder sb2 = new StringBuilder();
                                        charset3.getClass();
                                        String strName2 = charset3.name();
                                        strName2.getClass();
                                        sb2.append(strName2);
                                        sb2.append(";q=");
                                        sb2.append(dI);
                                        sb.append(sb2.toString());
                                    }
                                    string = sb.toString();
                                }
                            }
                        }
                    }
                    string = null;
                } else {
                    Iterator it3 = linkedHashSet.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            setKeySet = linkedHashMap.keySet();
                            if (setKeySet instanceof Collection) {
                                it = setKeySet.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (!oz3.d((Charset) it.next(), fa1.a)) {
                                        }
                                    }
                                }
                            } else {
                                it = setKeySet.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (!oz3.d((Charset) it.next(), fa1.a)) {
                                        }
                                    }
                                }
                            }
                            string = null;
                        } else if (!oz3.d((Charset) it3.next(), fa1.a)) {
                        }
                        sb = new StringBuilder();
                        while (r3.hasNext()) {
                            if (sb.length() > 0) {
                                sb.append(",");
                            }
                            charset2.getClass();
                            String strName3 = charset2.name();
                            strName3.getClass();
                            sb.append(strName3);
                        }
                        while (r3.hasNext()) {
                            Charset charset4 = (Charset) ch5Var.U;
                            float fFloatValue2 = ((Number) ch5Var.V).floatValue();
                            if (sb.length() > 0) {
                                sb.append(",");
                            }
                            d = fFloatValue2;
                            if (0.0d <= d) {
                            }
                            ev2.r("Check failed.");
                            return null;
                        }
                        string = sb.toString();
                    }
                }
                Charset charset5 = (Charset) df1.H(listG1);
                if (charset5 == null) {
                    ch5 ch5Var2 = (ch5) df1.H(listG0);
                    charset5 = ch5Var2 != null ? (Charset) ch5Var2.U : null;
                    if (charset5 == null) {
                        charset5 = fa1.a;
                    }
                }
                hc1Var.a(sv4.a0, new eo3(string, charset5, null));
                hc1Var.a(sv4.c0, new ce3(charset, rp1Var, i7));
                return mm7Var;
            case 4:
                hc1 hc1Var2 = (hc1) obj;
                hc1Var2.getClass();
                ((io3) hc1Var2.b).getClass();
                hc1Var2.a(hu4.b0, new r8(hc1Var2, rp1Var, i3));
                return mm7Var;
            case 5:
                hc1 hc1Var3 = (hc1) obj;
                hc1Var3.getClass();
                hc1Var3.a(fa6.g0, new t23(hc1Var3, rp1Var, i2));
                return mm7Var;
            case 6:
                hc1 hc1Var4 = (hc1) obj;
                hc1Var4.getClass();
                kp3 kp3Var = (kp3) hc1Var4.b;
                hc1Var4.a(hu4.b0, new in3(kp3Var.a, kp3Var.b, kp3Var.c, null));
                return mm7Var;
            case 7:
                xk6.k((zk6) obj, 0);
                return mm7Var;
            case 8:
                ((zk6) obj).getClass();
                return mm7Var;
            case 9:
                ((zk6) obj).getClass();
                return mm7Var;
            case 10:
                ((zk6) obj).getClass();
                return mm7Var;
            case 11:
                ((zk6) obj).getClass();
                return mm7Var;
            case 12:
                tm4 tm4Var = (tm4) obj;
                tm4Var.getClass();
                return tm4Var.a;
            case 13:
                ((mk) obj).getClass();
                return new bp1(ts2.e(u2a.f(220, 60, null, 4), 2), ts2.g(u2a.f(120, 0, null, 6), 2));
            case 14:
                return mm7Var;
            case 15:
                return Boolean.valueOf(((Character) obj).charValue() == '-');
            case 16:
                return Boolean.valueOf(((Character) obj).charValue() == '-');
            case 17:
                char cCharValue = ((Character) obj).charValue();
                return Boolean.valueOf(cCharValue == 'T' || cCharValue == 't');
            case 18:
                return Boolean.valueOf(((Character) obj).charValue() == ':');
            case 19:
                return Boolean.valueOf(((Character) obj).charValue() == ':');
            case 20:
                char cCharValue2 = ((Character) obj).charValue();
                if ('0' <= cCharValue2 && cCharValue2 < ':') {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 21:
                qb1 qb1Var = (qb1) obj;
                qb1Var.getClass();
                qb1.a(qb1Var, "JsonPrimitive", new d24(new e04(i7)));
                qb1.a(qb1Var, "JsonNull", new d24(new e04(i4)));
                qb1.a(qb1Var, "JsonLiteral", new d24(new e04(i6)));
                qb1.a(qb1Var, "JsonObject", new d24(new e04(i5)));
                qb1.a(qb1Var, "JsonArray", new d24(new e04(i3)));
                return mm7Var;
            case 22:
                Map.Entry entry3 = (Map.Entry) obj;
                entry3.getClass();
                String str = (String) entry3.getKey();
                z14 z14Var = (z14) entry3.getValue();
                StringBuilder sb3 = new StringBuilder();
                k27.a(sb3, str);
                sb3.append(':');
                sb3.append(z14Var);
                return sb3.toString();
            case 23:
                o14 o14Var = (o14) obj;
                o14Var.getClass();
                o14Var.a = true;
                o14Var.c = true;
                o14Var.d = true;
                o14Var.e = true;
                return mm7Var;
            case 24:
                ((Integer) obj).getClass();
                return null;
            case 25:
                List list = (List) obj;
                return new v94(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
            case 26:
                return mm7Var;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                List list2 = (List) obj;
                return new va4((int[]) list2.get(0), (int[]) list2.get(1));
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return mm7Var;
            default:
                return mm7Var;
        }
    }

    public /* synthetic */ an3(int i) {
        this.U = i;
    }
}

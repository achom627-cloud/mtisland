package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x30 {
    public final Context a;
    public final g32 b;
    public final h72 c;
    public y37 d;
    public lc0 e;
    public final dq6 f;
    public final e06 g;
    public final tz6 h;
    public final tz6 i;
    public final g06 j;
    public final g06 k;
    public h30 l;
    public List m;
    public final List n;
    public final List o;
    public final Set p;
    public List q;
    public final tz6 r;
    public final g06 s;
    public final List t;
    public final i86 u;
    public final ez4 v;

    public x30(Context context, g32 g32Var, h72 h72Var) {
        this.a = context;
        this.b = g32Var;
        this.c = h72Var;
        y37 y37VarA = e7a.a();
        this.d = y37VarA;
        da2 da2Var = af2.a;
        o92 o92Var = o92.W;
        o92Var.getClass();
        this.e = l69.a(e69.h(o92Var, y37VarA));
        dq6 dq6VarB = es9.b(0, 7, null);
        this.f = dq6VarB;
        this.g = pz9.a(dq6VarB);
        kr2 kr2Var = kr2.U;
        tz6 tz6VarA = ws9.a(kr2Var);
        this.h = tz6VarA;
        tz6 tz6VarA2 = ws9.a(kr2Var);
        this.i = tz6VarA2;
        ws9.a(new g68(10));
        this.j = pz9.b(tz6VarA);
        this.k = pz9.b(tz6VarA2);
        this.m = kr2Var;
        this.n = qz8.l(new dv5("sku_five_dollars", "inapp"), new dv5("sku_extra_option_one", "inapp"), new dv5("sku_extra_option_two", "inapp"), new dv5("sku_extra_option_three", "inapp"));
        List listL = qz8.l(new dv5("sku_support_1", "inapp"), new dv5("sku_support_3", "inapp"), new dv5("sku_support_5", "inapp"), new dv5("sku_support_7", "inapp"), new dv5("sku_support_8", "inapp"), new dv5("sku_support_9", "inapp"));
        this.o = listL;
        ArrayList arrayList = new ArrayList(ye1.r(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(((dv5) it.next()).a);
        }
        this.p = df1.r0(arrayList);
        this.q = kr2Var;
        tz6 tz6VarA3 = ws9.a(kr2Var);
        this.r = tz6VarA3;
        this.s = pz9.b(tz6VarA3);
        this.t = qz8.l(new dv5("sku_one_dollar_with_trial", "subs"), new dv5("sku_one_half_dollars", "subs"));
        this.u = new i86(11, this);
        this.v = new ez4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ArrayList a(x30 x30Var, List list) {
        Object obj;
        double d;
        Object obj2;
        boolean z;
        Iterator it;
        bj5 bj5Var;
        ArrayList arrayList;
        om7 om7Var;
        String str;
        String str2;
        Object obj3;
        String str3;
        String str4;
        ArrayList arrayList2;
        List listG0 = df1.g0(list, new e53(10));
        ArrayList arrayList3 = new ArrayList(ye1.r(listG0, 10));
        Iterator it2 = listG0.iterator();
        while (it2.hasNext()) {
            hv5 hv5Var = (hv5) it2.next();
            String str5 = hv5Var.d;
            String str6 = hv5Var.f;
            String str7 = hv5Var.c;
            double d2 = 1000000.0d;
            String str8 = "";
            if (oz3.d(str5, "inapp")) {
                ev5 ev5VarA = hv5Var.a();
                boolean zContains = (ev5VarA == null || (arrayList2 = ev5VarA.e) == null) ? false : arrayList2.contains("popular");
                str7.getClass();
                str6.getClass();
                if (ev5VarA != null && (str4 = ev5VarA.a) != null) {
                    str8 = str4;
                }
                om7Var = new om7(str7, str6, str7, str8, "inapp", ev5VarA != null ? ev5VarA.b / 1000000.0d : 0.0d, (ev5VarA == null || (str3 = ev5VarA.c) == null) ? "USD" : str3, false, zContains);
                it = it2;
            } else {
                List list2 = hv5Var.i;
                if (list2 == null) {
                    list2 = kr2.U;
                }
                Iterator it3 = list2.iterator();
                while (true) {
                    obj = null;
                    if (!it3.hasNext()) {
                        d = d2;
                        obj2 = null;
                        break;
                    }
                    Object next = it3.next();
                    gv5 gv5Var = (gv5) next;
                    d = d2;
                    if (gv5Var.c.contains("trial")) {
                        obj3 = next;
                    } else {
                        ArrayList arrayList4 = gv5Var.b.a;
                        arrayList4.getClass();
                        if (!arrayList4.isEmpty()) {
                            int size = arrayList4.size();
                            int i = 0;
                            while (true) {
                                if (i < size) {
                                    Object obj4 = arrayList4.get(i);
                                    i++;
                                    obj3 = next;
                                    if (((fv5) obj4).b != 0) {
                                        next = obj3;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        d2 = d;
                    }
                    obj2 = obj3;
                    break;
                }
                gv5 gv5Var2 = (gv5) obj2;
                if (!list2.isEmpty()) {
                    Iterator it4 = list2.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            z = false;
                            break;
                        }
                        if (((gv5) it4.next()).c.contains("popular")) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                }
                boolean z2 = gv5Var2 != null;
                if (gv5Var2 != null) {
                    ArrayList arrayList5 = gv5Var2.b.a;
                    arrayList5.getClass();
                    int size2 = arrayList5.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size2) {
                            it = it2;
                            break;
                        }
                        Object obj5 = arrayList5.get(i2);
                        i2++;
                        it = it2;
                        ArrayList arrayList6 = arrayList5;
                        if (((fv5) obj5).b > 0) {
                            obj = obj5;
                            break;
                        }
                        arrayList5 = arrayList6;
                        it2 = it;
                    }
                    obj = (fv5) obj;
                } else {
                    it = it2;
                    gv5 gv5Var3 = (gv5) df1.H(list2);
                    if (gv5Var3 != null && (bj5Var = gv5Var3.b) != null && (arrayList = bj5Var.a) != null) {
                        obj = (fv5) df1.H(arrayList);
                    }
                }
                boolean z3 = z;
                fv5 fv5Var = obj;
                str7.getClass();
                str6.getClass();
                om7Var = new om7(str7, str6, str7, (fv5Var == 0 || (str2 = fv5Var.a) == null) ? "" : str2, "subscription", fv5Var != 0 ? fv5Var.b / d : 0.0d, (fv5Var == 0 || (str = fv5Var.c) == null) ? "USD" : str, z2, z3);
            }
            arrayList3.add(om7Var);
            it2 = it;
        }
        return arrayList3;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008e  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:48:0x009d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x008c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object b(x30 x30Var, sp1 sp1Var) {
        u30 u30Var;
        Object objN;
        List list;
        Object objN2;
        ArrayList arrayListU;
        ArrayList arrayList;
        int size;
        int i;
        int i2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int size2;
        List list2;
        Object obj;
        Object obj2;
        List list3;
        x30Var.getClass();
        if (sp1Var instanceof u30) {
            u30Var = (u30) sp1Var;
            int i3 = u30Var.b0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                u30Var.b0 = i3 - Integer.MIN_VALUE;
            } else {
                u30Var = new u30(x30Var, sp1Var);
            }
        } else {
            u30Var = new u30(x30Var, sp1Var);
        }
        Object obj3 = u30Var.Z;
        int i4 = u30Var.b0;
        Object obj4 = hr1.U;
        if (i4 == 0) {
            fy9.e(obj3);
            u30Var.b0 = 1;
            objN = x30Var.n("inapp", u30Var);
            if (objN != obj4) {
            }
            return obj4;
        }
        if (i4 == 1) {
            fy9.e(obj3);
            objN = ((j66) obj3).U;
        } else {
            if (i4 == 2) {
                list = u30Var.X;
                fy9.e(obj3);
                objN2 = ((j66) obj3).U;
                fy9.e(objN2);
                arrayListU = df1.U(list, (List) objN2);
                arrayList = new ArrayList();
                size = arrayListU.size();
                i = 0;
                i2 = 0;
                while (i2 < size) {
                    obj2 = arrayListU.get(i2);
                    i2++;
                    if (((hy5) obj2).a() == 1) {
                        arrayList.add(obj2);
                    }
                }
                arrayList2 = new ArrayList();
                arrayList3 = new ArrayList();
                size2 = arrayList.size();
                while (i < size2) {
                    obj = arrayList.get(i);
                    i++;
                    if (x30Var.k((hy5) obj)) {
                        arrayList2.add(obj);
                    } else {
                        arrayList3.add(obj);
                    }
                }
                u30Var.X = null;
                u30Var.Y = arrayList3;
                u30Var.b0 = 3;
                if (x30Var.g(arrayList2, u30Var) != obj4) {
                    list2 = arrayList3;
                    u30Var.X = null;
                    u30Var.Y = list2;
                    u30Var.b0 = 4;
                    if (x30Var.d(list2, u30Var) != obj4) {
                        list3 = list2;
                    }
                }
                return obj4;
            }
            if (i4 == 3) {
                list2 = u30Var.Y;
                fy9.e(obj3);
                u30Var.X = null;
                u30Var.Y = list2;
                u30Var.b0 = 4;
                if (x30Var.d(list2, u30Var) != obj4) {
                    list3 = list2;
                }
                return obj4;
            }
            if (i4 != 4) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list3 = u30Var.Y;
            fy9.e(obj3);
        }
        return Boolean.valueOf(!list3.isEmpty());
        fy9.e(objN);
        list = (List) objN;
        u30Var.X = list;
        u30Var.b0 = 2;
        objN2 = x30Var.n("subs", u30Var);
        if (objN2 != obj4) {
            fy9.e(objN2);
            arrayListU = df1.U(list, (List) objN2);
            arrayList = new ArrayList();
            size = arrayListU.size();
            i = 0;
            i2 = 0;
            while (i2 < size) {
                obj2 = arrayListU.get(i2);
                i2++;
                if (((hy5) obj2).a() == 1) {
                    arrayList.add(obj2);
                }
            }
            arrayList2 = new ArrayList();
            arrayList3 = new ArrayList();
            size2 = arrayList.size();
            while (i < size2) {
                obj = arrayList.get(i);
                i++;
                if (x30Var.k((hy5) obj)) {
                    arrayList2.add(obj);
                } else {
                    arrayList3.add(obj);
                }
            }
            u30Var.X = null;
            u30Var.Y = arrayList3;
            u30Var.b0 = 3;
            if (x30Var.g(arrayList2, u30Var) != obj4) {
                list2 = arrayList3;
                u30Var.X = null;
                u30Var.Y = list2;
                u30Var.b0 = 4;
                if (x30Var.d(list2, u30Var) != obj4) {
                    list3 = list2;
                    return Boolean.valueOf(!list3.isEmpty());
                }
            }
        }
        return obj4;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(hy5 hy5Var, sp1 sp1Var) {
        l30 l30Var;
        if (sp1Var instanceof l30) {
            l30Var = (l30) sp1Var;
            int i = l30Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                l30Var.Z = i - Integer.MIN_VALUE;
            } else {
                l30Var = new l30(this, sp1Var);
            }
        } else {
            l30Var = new l30(this, sp1Var);
        }
        Object obj = l30Var.X;
        int i2 = l30Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            l30Var.Z = 1;
            wl0 wl0Var = new wl0(1, o6a.c(l30Var));
            wl0Var.x();
            if (this.l == null) {
                wl0Var.j(new g66(new IllegalStateException("BillingClient is null")));
            } else {
                JSONObject jSONObject = hy5Var.c;
                String strOptString = jSONObject.optString("token", jSONObject.optString("purchaseToken"));
                if (strOptString == null) {
                    ev2.o("Purchase token must be set");
                    return null;
                }
                v2 v2Var = new v2(0);
                v2Var.b = strOptString;
                h30 h30Var = this.l;
                if (h30Var != null) {
                    h30Var.a(v2Var, new m30(wl0Var));
                }
            }
            Object objV = wl0Var.v();
            hr1 hr1Var = hr1.U;
            if (objV == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x0088  */
    /* JADX WARN: Code duplicated, block: B:38:0x0096  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0076 -> B:32:0x0079). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x007b -> B:34:0x0082). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(java.util.List r7, defpackage.sp1 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.n30
            if (r0 == 0) goto L13
            r0 = r8
            n30 r0 = (defpackage.n30) r0
            int r1 = r0.b0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.b0 = r1
            goto L18
        L13:
            n30 r0 = new n30
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.Z
            int r1 = r0.b0
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L32
            if (r1 != r3) goto L2c
            hy5 r7 = r0.Y
            java.util.Iterator r1 = r0.X
            defpackage.fy9.e(r8)     // Catch: java.lang.Throwable -> L2a
            goto L79
        L2a:
            r8 = move-exception
            goto L7b
        L2c:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r6)
            return r2
        L32:
            defpackage.fy9.e(r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r7 = r7.iterator()
        L3e:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L59
            java.lang.Object r1 = r7.next()
            r4 = r1
            hy5 r4 = (defpackage.hy5) r4
            org.json.JSONObject r4 = r4.c
            java.lang.String r5 = "acknowledged"
            boolean r4 = r4.optBoolean(r5, r3)
            if (r4 != 0) goto L3e
            r8.add(r1)
            goto L3e
        L59:
            java.util.Iterator r7 = r8.iterator()
            r1 = r7
        L5e:
            boolean r7 = r1.hasNext()
            if (r7 == 0) goto Lab
            java.lang.Object r7 = r1.next()
            hy5 r7 = (defpackage.hy5) r7
            r0.X = r1     // Catch: java.lang.Throwable -> L2a
            r0.Y = r7     // Catch: java.lang.Throwable -> L2a
            r0.b0 = r3     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r8 = r6.c(r7, r0)     // Catch: java.lang.Throwable -> L2a
            hr1 r4 = defpackage.hr1.U
            if (r8 != r4) goto L79
            return r4
        L79:
            r8 = r7
            goto L82
        L7b:
            g66 r4 = new g66
            r4.<init>(r8)
            r8 = r7
            r7 = r4
        L82:
            java.lang.Throwable r7 = defpackage.j66.a(r7)
            if (r7 == 0) goto L5e
            org.json.JSONObject r8 = r8.c
            java.lang.String r4 = "orderId"
            java.lang.String r8 = r8.optString(r4)
            boolean r4 = android.text.TextUtils.isEmpty(r8)
            if (r4 == 0) goto L97
            r8 = r2
        L97:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Failed to acknowledge purchase: "
            r4.<init>(r5)
            r4.append(r8)
            java.lang.String r8 = r4.toString()
            java.lang.String r4 = "Billing"
            android.util.Log.e(r4, r8, r7)
            goto L5e
        Lab:
            mm7 r6 = defpackage.mm7.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x30.d(java.util.List, sp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0082  */
    /* JADX WARN: Code duplicated, block: B:34:0x0083 A[Catch: all -> 0x00a9, TryCatch #0 {all -> 0x00a9, blocks: (B:13:0x002a, B:18:0x0039, B:31:0x0073, B:34:0x0083, B:36:0x008a, B:38:0x0098, B:21:0x0043, B:27:0x005b, B:24:0x004e), top: B:44:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x008a A[Catch: all -> 0x00a9, TryCatch #0 {all -> 0x00a9, blocks: (B:13:0x002a, B:18:0x0039, B:31:0x0073, B:34:0x0083, B:36:0x008a, B:38:0x0098, B:21:0x0043, B:27:0x005b, B:24:0x004e), top: B:44:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:? A[LOOP:0: B:35:0x0088->B:47:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a6, code lost:
    
        if (r9.b(r10, r0) == r6) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.sp1 r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof defpackage.o30
            if (r0 == 0) goto L13
            r0 = r10
            o30 r0 = (defpackage.o30) r0
            int r1 = r0.b0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.b0 = r1
            goto L18
        L13:
            o30 r0 = new o30
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.Z
            int r1 = r0.b0
            r2 = 3
            r3 = 0
            r4 = 2
            r5 = 1
            hr1 r6 = defpackage.hr1.U
            if (r1 == 0) goto L4b
            if (r1 == r5) goto L41
            if (r1 == r4) goto L35
            if (r1 != r2) goto L2f
            defpackage.fy9.e(r10)     // Catch: java.lang.Throwable -> La9
            goto La9
        L2f:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r9)
            return r3
        L35:
            java.util.List r9 = r0.Y
            x30 r1 = r0.X
            defpackage.fy9.e(r10)     // Catch: java.lang.Throwable -> La9
            j66 r10 = (defpackage.j66) r10     // Catch: java.lang.Throwable -> La9
            java.lang.Object r10 = r10.U     // Catch: java.lang.Throwable -> La9
            goto L73
        L41:
            x30 r9 = r0.X
            defpackage.fy9.e(r10)     // Catch: java.lang.Throwable -> La9
            j66 r10 = (defpackage.j66) r10     // Catch: java.lang.Throwable -> La9
            java.lang.Object r10 = r10.U     // Catch: java.lang.Throwable -> La9
            goto L5b
        L4b:
            defpackage.fy9.e(r10)
            java.lang.String r10 = "inapp"
            r0.X = r9     // Catch: java.lang.Throwable -> La9
            r0.b0 = r5     // Catch: java.lang.Throwable -> La9
            java.lang.Object r10 = r9.n(r10, r0)     // Catch: java.lang.Throwable -> La9
            if (r10 != r6) goto L5b
            goto La8
        L5b:
            defpackage.fy9.e(r10)     // Catch: java.lang.Throwable -> La9
            java.util.List r10 = (java.util.List) r10     // Catch: java.lang.Throwable -> La9
            java.lang.String r1 = "subs"
            r0.X = r9     // Catch: java.lang.Throwable -> La9
            r0.Y = r10     // Catch: java.lang.Throwable -> La9
            r0.b0 = r4     // Catch: java.lang.Throwable -> La9
            java.lang.Object r1 = r9.n(r1, r0)     // Catch: java.lang.Throwable -> La9
            if (r1 != r6) goto L6f
            goto La8
        L6f:
            r8 = r1
            r1 = r9
            r9 = r10
            r10 = r8
        L73:
            defpackage.fy9.e(r10)     // Catch: java.lang.Throwable -> La9
            java.util.List r10 = (java.util.List) r10     // Catch: java.lang.Throwable -> La9
            java.util.ArrayList r9 = defpackage.df1.U(r9, r10)     // Catch: java.lang.Throwable -> La9
            boolean r10 = r9.isEmpty()     // Catch: java.lang.Throwable -> La9
            if (r10 == 0) goto L83
            goto La9
        L83:
            int r10 = r9.size()     // Catch: java.lang.Throwable -> La9
            r5 = 0
        L88:
            if (r5 >= r10) goto La9
            java.lang.Object r7 = r9.get(r5)     // Catch: java.lang.Throwable -> La9
            int r5 = r5 + 1
            hy5 r7 = (defpackage.hy5) r7     // Catch: java.lang.Throwable -> La9
            int r7 = r7.a()     // Catch: java.lang.Throwable -> La9
            if (r7 != r4) goto L88
            dq6 r9 = r1.f     // Catch: java.lang.Throwable -> La9
            ly5 r10 = defpackage.ly5.a     // Catch: java.lang.Throwable -> La9
            r0.X = r3     // Catch: java.lang.Throwable -> La9
            r0.Y = r3     // Catch: java.lang.Throwable -> La9
            r0.b0 = r2     // Catch: java.lang.Throwable -> La9
            java.lang.Object r9 = r9.b(r10, r0)     // Catch: java.lang.Throwable -> La9
            if (r9 != r6) goto La9
        La8:
            return r6
        La9:
            mm7 r9 = defpackage.mm7.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x30.e(sp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(sp1 sp1Var) {
        p30 p30Var;
        if (sp1Var instanceof p30) {
            p30Var = (p30) sp1Var;
            int i = p30Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                p30Var.Z = i - Integer.MIN_VALUE;
            } else {
                p30Var = new p30(this, sp1Var);
            }
        } else {
            p30Var = new p30(this, sp1Var);
        }
        Object obj = p30Var.X;
        int i2 = p30Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            p30Var.Z = 1;
            wl0 wl0Var = new wl0(1, o6a.c(p30Var));
            wl0Var.x();
            if (this.l == null && (wl0Var.w() instanceof p45)) {
                wl0Var.j(new g66(new IllegalStateException("Client not found")));
            } else {
                h30 h30Var = this.l;
                if (h30Var != null) {
                    h30Var.f(new q30(wl0Var));
                }
            }
            Object objV = wl0Var.v();
            hr1 hr1Var = hr1.U;
            if (objV == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x0056 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0064  */
    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0054 -> B:26:0x0057). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0059 -> B:28:0x005e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:21:0x0042
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object g(java.util.List r8, defpackage.sp1 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.r30
            if (r0 == 0) goto L13
            r0 = r9
            r30 r0 = (defpackage.r30) r0
            int r1 = r0.b0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.b0 = r1
            goto L18
        L13:
            r30 r0 = new r30
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.Z
            int r1 = r0.b0
            r2 = 0
            mm7 r3 = defpackage.mm7.a
            r4 = 1
            if (r1 == 0) goto L34
            if (r1 != r4) goto L2e
            hy5 r8 = r0.Y
            java.util.Iterator r1 = r0.X
            defpackage.fy9.e(r9)     // Catch: java.lang.Throwable -> L2c
            goto L57
        L2c:
            r9 = move-exception
            goto L59
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r7)
            return r2
        L34:
            defpackage.fy9.e(r9)
            java.util.Iterator r8 = r8.iterator()
            r1 = r8
        L3c:
            boolean r8 = r1.hasNext()
            if (r8 == 0) goto L87
            java.lang.Object r8 = r1.next()
            hy5 r8 = (defpackage.hy5) r8
            r0.X = r1     // Catch: java.lang.Throwable -> L2c
            r0.Y = r8     // Catch: java.lang.Throwable -> L2c
            r0.b0 = r4     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r9 = r7.h(r8, r0)     // Catch: java.lang.Throwable -> L2c
            hr1 r5 = defpackage.hr1.U
            if (r9 != r5) goto L57
            return r5
        L57:
            r5 = r3
            goto L5e
        L59:
            g66 r5 = new g66
            r5.<init>(r9)
        L5e:
            java.lang.Throwable r9 = defpackage.j66.a(r5)
            if (r9 == 0) goto L3c
            org.json.JSONObject r8 = r8.c
            java.lang.String r5 = "orderId"
            java.lang.String r8 = r8.optString(r5)
            boolean r5 = android.text.TextUtils.isEmpty(r8)
            if (r5 == 0) goto L73
            r8 = r2
        L73:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Failed to consume donation: "
            r5.<init>(r6)
            r5.append(r8)
            java.lang.String r8 = r5.toString()
            java.lang.String r5 = "Billing"
            android.util.Log.e(r5, r8, r9)
            goto L3c
        L87:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x30.g(java.util.List, sp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(hy5 hy5Var, sp1 sp1Var) {
        s30 s30Var;
        if (sp1Var instanceof s30) {
            s30Var = (s30) sp1Var;
            int i = s30Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                s30Var.Z = i - Integer.MIN_VALUE;
            } else {
                s30Var = new s30(this, sp1Var);
            }
        } else {
            s30Var = new s30(this, sp1Var);
        }
        Object obj = s30Var.X;
        int i2 = s30Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            s30Var.Z = 1;
            wl0 wl0Var = new wl0(1, o6a.c(s30Var));
            wl0Var.x();
            h30 h30Var = this.l;
            if (h30Var == null) {
                wl0Var.j(new g66(new IllegalStateException("BillingClient is null")));
            } else {
                JSONObject jSONObject = hy5Var.c;
                String strOptString = jSONObject.optString("token", jSONObject.optString("purchaseToken"));
                if (strOptString == null) {
                    ev2.o("Purchase token must be set");
                    return null;
                }
                nn1 nn1Var = new nn1(0);
                nn1Var.V = strOptString;
                h30Var.b(new m30(wl0Var), nn1Var);
            }
            Object objV = wl0Var.v();
            hr1 hr1Var = hr1.U;
            if (objV == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    public final void i(boolean z) {
        if (!this.d.h()) {
            h30 h30Var = this.l;
            if (h30Var != null) {
                h30Var.c();
            }
            this.l = null;
            y37 y37VarA = e7a.a();
            this.d = y37VarA;
            da2 da2Var = af2.a;
            o92 o92Var = o92.W;
            o92Var.getClass();
            this.e = l69.a(e69.h(o92Var, y37VarA));
        }
        t7a.e(this.e, null, null, new t30(this, z, null), 3);
    }

    public final Object j(List list, t30 t30Var) {
        wl0 wl0Var = new wl0(1, o6a.c(t30Var));
        wl0Var.x();
        h30 h30Var = this.l;
        if (h30Var == null || !h30Var.G()) {
            wl0Var.j(new g66(new k30("BillingClient not ready")));
        } else {
            ArrayList arrayList = new ArrayList(ye1.r(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                dv5 dv5Var = (dv5) it.next();
                ze3 ze3Var = new ze3(3);
                ze3Var.b = dv5Var.a;
                String str = dv5Var.b;
                ze3Var.c = str;
                if ("first_party".equals(str)) {
                    ev2.o("Serialized doc id must be provided for first party products.");
                    return null;
                }
                if (ze3Var.b == null) {
                    ev2.o("Product id must be provided.");
                    return null;
                }
                arrayList.add(new sy5(ze3Var));
            }
            o83 o83Var = new o83();
            if (arrayList.isEmpty()) {
                ev2.o("Product list cannot be empty.");
                return null;
            }
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                sy5 sy5Var = (sy5) obj;
                if (!"play_pass_subs".equals(sy5Var.b)) {
                    hashSet.add(sy5Var.b);
                }
            }
            if (hashSet.size() > 1) {
                ev2.o("All products should be of the same product type.");
                return null;
            }
            wq8 wq8VarM = wq8.m(arrayList);
            o83Var.U = wq8VarM;
            if (wq8VarM == null) {
                ev2.o("Product list must be set to a non empty list.");
                return null;
            }
            zm4 zm4Var = new zm4();
            zm4Var.U = (wq8) o83Var.U;
            h30Var.e(zm4Var, new q30(wl0Var));
        }
        return wl0Var.v();
    }

    public final boolean k(hy5 hy5Var) {
        hy5Var.getClass();
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject = hy5Var.c;
        if (jSONObject.has("productIds")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("productIds");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    arrayList.add(jSONArrayOptJSONArray.optString(i));
                }
            }
        } else if (jSONObject.has("productId")) {
            arrayList.add(jSONObject.optString("productId"));
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (this.p.contains((String) obj)) {
                return true;
            }
        }
        return false;
    }

    public final void l(Activity activity, om7 om7Var) {
        h30 h30Var;
        String str;
        Object obj;
        gv5 gv5Var;
        gv5 gv5Var2;
        gv5 gv5Var3;
        String str2;
        Object obj2;
        activity.getClass();
        h30 h30Var2 = this.l;
        if (h30Var2 == null || !h30Var2.G() || (h30Var = this.l) == null) {
            return;
        }
        ArrayList arrayListU = df1.U(this.m, this.q);
        int size = arrayListU.size();
        boolean z = false;
        int i = 0;
        do {
            str = null;
            if (i >= size) {
                obj = null;
                break;
            } else {
                obj = arrayListU.get(i);
                i++;
            }
        } while (!((hv5) obj).c.equals(om7Var.a));
        hv5 hv5Var = (hv5) obj;
        if (hv5Var != null) {
            int i2 = 15;
            int i3 = 16;
            if (oz3.d(hv5Var.d, "inapp")) {
                fw3 fw3Var = new fw3(i3, z);
                fw3Var.V = hv5Var;
                if (hv5Var.a() != null) {
                    hv5Var.a().getClass();
                    String str3 = hv5Var.a().d;
                    if (str3 != null) {
                        fw3Var.W = str3;
                    }
                }
                if (((hv5) fw3Var.V) == null) {
                    b66.d("ProductDetails is required for constructing ProductDetailsParams.");
                    return;
                }
                List listK = qz8.k(new i30(fw3Var));
                fw3 fw3Var2 = new fw3(i2, z);
                fw3Var2.W = new g68(11);
                fw3Var2.V = new ArrayList(listK);
                h30Var.d(activity, fw3Var2.e()).getClass();
                return;
            }
            boolean z2 = om7Var.h;
            ArrayList arrayList = hv5Var.i;
            if (z2) {
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    int i4 = 0;
                    do {
                        if (i4 >= size2) {
                            obj2 = null;
                            break;
                        } else {
                            obj2 = arrayList.get(i4);
                            i4++;
                        }
                    } while (!((gv5) obj2).c.contains("trial"));
                    gv5Var2 = (gv5) obj2;
                } else {
                    gv5Var2 = null;
                }
                if (gv5Var2 != null && (str2 = gv5Var2.a) != null) {
                    str = str2;
                } else if (arrayList != null && (gv5Var3 = (gv5) df1.H(arrayList)) != null) {
                    str = gv5Var3.a;
                }
            } else if (arrayList != null && (gv5Var = (gv5) df1.H(arrayList)) != null) {
                str = gv5Var.a;
            }
            if (str != null) {
                fw3 fw3Var3 = new fw3(i3, z);
                fw3Var3.V = hv5Var;
                if (hv5Var.a() != null) {
                    hv5Var.a().getClass();
                    String str4 = hv5Var.a().d;
                    if (str4 != null) {
                        fw3Var3.W = str4;
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    ev2.o("offerToken can not be empty");
                    return;
                }
                fw3Var3.W = str;
                if (((hv5) fw3Var3.V) == null) {
                    b66.d("ProductDetails is required for constructing ProductDetailsParams.");
                    return;
                }
                i30 i30Var = new i30(fw3Var3);
                fw3 fw3Var4 = new fw3(i2, z);
                fw3Var4.W = new g68(11);
                fw3Var4.V = new ArrayList(qz8.k(i30Var));
                h30Var.d(activity, fw3Var4.e()).getClass();
            }
        }
    }

    public final void m() {
        h30 h30Var = this.l;
        if (h30Var != null) {
            h30Var.c();
        }
        this.l = null;
        this.d.m(null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(String str, sp1 sp1Var) {
        v30 v30Var;
        if (sp1Var instanceof v30) {
            v30Var = (v30) sp1Var;
            int i = v30Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                v30Var.Z = i - Integer.MIN_VALUE;
            } else {
                v30Var = new v30(this, sp1Var);
            }
        } else {
            v30Var = new v30(this, sp1Var);
        }
        Object objV = v30Var.X;
        int i2 = v30Var.Z;
        if (i2 == 0) {
            fy9.e(objV);
            v30Var.Z = 1;
            wl0 wl0Var = new wl0(1, o6a.c(v30Var));
            wl0Var.x();
            h30 h30Var = this.l;
            if (h30Var == null || !h30Var.G()) {
                wl0Var.j(new j66(new g66(new IllegalStateException("BillingClient not ready"))));
            } else {
                if (str == null) {
                    ev2.o("Product type must be set");
                    return null;
                }
                m30 m30Var = new m30(wl0Var);
                if (h30.h(new k88(h30Var, m30Var, str), 30000L, new ju8(6, h30Var, m30Var), h30Var.i(), h30Var.g()) == null) {
                    z30 z30VarL = h30Var.l();
                    h30Var.t(25, 9, z30VarL);
                    kq8 kq8Var = wq8.V;
                    m30Var.c(z30VarL, sr8.Y);
                }
            }
            objV = wl0Var.v();
            hr1 hr1Var = hr1.U;
            if (objV == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(objV);
        }
        return ((j66) objV).U;
    }
}

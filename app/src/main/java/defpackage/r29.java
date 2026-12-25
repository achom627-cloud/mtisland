package defpackage;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r29 {
    public static final ij1 a = new ij1(1654438292, false, new yj1(5));
    public static kt3 b;

    /* JADX WARN: Code duplicated, block: B:239:0x0487  */
    /* JADX WARN: Code duplicated, block: B:241:0x048b  */
    /* JADX WARN: Code duplicated, block: B:243:0x0496  */
    /* JADX WARN: Code duplicated, block: B:244:0x0499  */
    /* JADX WARN: Code duplicated, block: B:245:0x049b  */
    /* JADX WARN: Code duplicated, block: B:248:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:260:0x04de  */
    /* JADX WARN: Code duplicated, block: B:261:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:263:0x0504  */
    /* JADX WARN: Code duplicated, block: B:279:0x0565 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:280:0x0567  */
    /* JADX WARN: Code duplicated, block: B:281:0x0569  */
    /* JADX WARN: Code duplicated, block: B:284:0x056e  */
    /* JADX WARN: Code duplicated, block: B:286:0x0576  */
    /* JADX WARN: Code duplicated, block: B:287:0x0585  */
    /* JADX WARN: Code duplicated, block: B:290:0x0589  */
    /* JADX WARN: Code duplicated, block: B:292:0x0596 A[LOOP:10: B:288:0x0586->B:292:0x0596, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:296:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:298:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:300:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:301:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:303:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:305:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:308:0x05ed A[LOOP:12: B:308:0x05ed->B:310:0x05fc, LOOP_START, PHI: r12
      0x05ed: PHI (r12v11 j05) = (r12v10 j05), (r12v13 j05) binds: [B:306:0x05e9, B:310:0x05fc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:310:0x05fc A[LOOP:12: B:308:0x05ed->B:310:0x05fc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:312:0x0608  */
    /* JADX WARN: Code duplicated, block: B:318:0x0654  */
    /* JADX WARN: Code duplicated, block: B:349:0x0738  */
    /* JADX WARN: Code duplicated, block: B:350:0x073d  */
    /* JADX WARN: Code duplicated, block: B:352:0x0740  */
    /* JADX WARN: Code duplicated, block: B:354:0x0746  */
    /* JADX WARN: Code duplicated, block: B:356:0x0760  */
    /* JADX WARN: Code duplicated, block: B:358:0x077a  */
    /* JADX WARN: Code duplicated, block: B:361:0x0789  */
    /* JADX WARN: Code duplicated, block: B:364:0x07a2  */
    /* JADX WARN: Code duplicated, block: B:365:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:371:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:375:0x07e8  */
    /* JADX WARN: Code duplicated, block: B:378:0x0807  */
    /* JADX WARN: Code duplicated, block: B:381:0x082c  */
    /* JADX WARN: Code duplicated, block: B:384:0x083d  */
    /* JADX WARN: Code duplicated, block: B:394:0x0868  */
    /* JADX WARN: Code duplicated, block: B:395:0x086a  */
    /* JADX WARN: Code duplicated, block: B:401:0x087c  */
    /* JADX WARN: Code duplicated, block: B:412:0x08b5  */
    /* JADX WARN: Code duplicated, block: B:413:0x08b8  */
    /* JADX WARN: Code duplicated, block: B:419:0x08c5  */
    /* JADX WARN: Code duplicated, block: B:422:0x08dd  */
    /* JADX WARN: Code duplicated, block: B:423:0x08e0  */
    /* JADX WARN: Code duplicated, block: B:427:0x08e9  */
    /* JADX WARN: Code duplicated, block: B:431:0x0903  */
    /* JADX WARN: Code duplicated, block: B:434:0x0917  */
    /* JADX WARN: Code duplicated, block: B:437:0x0935  */
    /* JADX WARN: Code duplicated, block: B:442:0x095d  */
    /* JADX WARN: Code duplicated, block: B:445:0x0981  */
    /* JADX WARN: Code duplicated, block: B:450:0x09a6  */
    /* JADX WARN: Code duplicated, block: B:457:0x09e8  */
    /* JADX WARN: Code duplicated, block: B:460:0x0a0f  */
    /* JADX WARN: Code duplicated, block: B:464:0x0a7c  */
    /* JADX WARN: Code duplicated, block: B:468:0x0aa4  */
    /* JADX WARN: Code duplicated, block: B:471:0x0aba  */
    /* JADX WARN: Code duplicated, block: B:472:0x0abe  */
    /* JADX WARN: Code duplicated, block: B:474:0x0ac2  */
    /* JADX WARN: Code duplicated, block: B:476:0x0ac8  */
    /* JADX WARN: Code duplicated, block: B:478:0x0ae3  */
    /* JADX WARN: Code duplicated, block: B:513:0x04db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:514:0x04a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:524:0x05a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:527:0x062c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:529:0x0629 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:531:0x0606 A[EDGE_INSN: B:531:0x0606->B:311:0x0606 BREAK  A[LOOP:12: B:308:0x05ed->B:310:0x05fc], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:547:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:548:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:260:0x04de, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(q05 q05Var, m05 m05Var, lu4 lu4Var, o9 o9Var, final z83 z83Var, final z83 z83Var2, final z83 z83Var3, final z83 z83Var4, ra3 ra3Var, int i) {
        t15 t15Var;
        fc4 fc4Var;
        ek1 ek1Var;
        t15 t15Var2;
        s15 s15VarB;
        final ek1 ek1Var2;
        ra3 ra3Var2;
        oy4 oy4VarC;
        Object objO;
        lo8 lo8Var;
        fi5 fi5Var;
        Object objO2;
        final oy4 oy4Var;
        boolean z;
        boolean zF;
        Object objO3;
        oy4 oy4Var2;
        fc4 fc4Var2;
        boolean zH;
        Object objO4;
        ia6 ia6VarB;
        oy4 oy4VarC2;
        Object objO5;
        qz6 qz6Var;
        uz4 uz4Var;
        Object objO6;
        tx4 tx4Var;
        ek1 ek1Var3;
        t15 t15Var3;
        s15 s15VarB2;
        od2 od2Var;
        m16 m16VarT;
        boolean z2;
        boolean z3;
        Object objO7;
        boolean z4;
        z83 z83Var5;
        boolean z5;
        boolean z6;
        Object objO8;
        z83 z83Var6;
        boolean z7;
        Object objO9;
        z83 z83Var7;
        boolean zH2;
        Object objO10;
        Object objO11;
        jg6 jg6Var;
        fi7 fi7VarM;
        boolean zH3;
        Object objO12;
        fi7 fi7Var;
        jg6 jg6Var2;
        boolean zH4;
        Object objO13;
        qz6 qz6Var2;
        tx4 tx4Var2;
        ek1 ek1Var4;
        Object objO14;
        qz6 qz6Var3;
        fi7 fi7Var2;
        boolean zF2;
        Object objO15;
        boolean zF3;
        Object objO16;
        m16 m16VarT2;
        int[] intArray;
        int[] iArr;
        ArrayList arrayList;
        m05 m05Var2;
        int length;
        int i2;
        String strB;
        int length2;
        Bundle[] bundleArr;
        int i3;
        int i4;
        boolean z8;
        int i5;
        m05 m05Var3;
        int length3;
        int i6;
        Bundle bundle;
        j05 j05VarH;
        m05 m05Var4;
        p01 p01Var;
        int i7;
        int i8;
        int i9;
        Bundle bundle2;
        j05 j05VarD;
        Bundle bundle3;
        int i10;
        j05 j05VarH2;
        m05 m05Var5;
        m05 m05Var6;
        boolean z9;
        ra3Var.c0(-1964664536);
        int i11 = (i & 6) == 0 ? (ra3Var.h(q05Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i11 |= ra3Var.h(m05Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i11 |= ra3Var.f(lu4Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i11 |= ra3Var.f(o9Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i11 |= ra3Var.h(z83Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i11 |= ra3Var.h(z83Var2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((i & 1572864) == 0) {
            i11 |= ra3Var.h(z83Var3) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i11 |= ra3Var.h(z83Var4) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i11 |= ra3Var.h(null) ? 67108864 : 33554432;
        }
        int i12 = i11;
        if ((38347923 & i12) == 38347922 && ra3Var.D()) {
            ra3Var.U();
            ra3Var2 = ra3Var;
        } else {
            ra3Var.W();
            if ((i & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            fc4 fc4Var3 = (fc4) ra3Var.j(df4.a);
            ju7 ju7VarA = if4.a(ra3Var);
            if (ju7VarA == null) {
                ev2.r("NavHost requires a ViewModelStoreOwner to be provided via LocalViewModelStoreOwner");
                return;
            }
            iu7 iu7VarH = ju7VarA.h();
            q05Var.getClass();
            b05 b05Var = q05Var.b;
            iu7VarH.getClass();
            b05Var.getClass();
            t15 t15Var4 = b05Var.s;
            if (!oz3.d(b05Var.o, v19.b(iu7VarH))) {
                if (!b05Var.f.isEmpty()) {
                    ev2.r("ViewModelStore should be set before setGraph call");
                    return;
                }
                b05Var.o = v19.b(iu7VarH);
            }
            m05Var.getClass();
            b05Var.getClass();
            LinkedHashMap linkedHashMap = b05Var.t;
            p01 p01Var2 = m05Var.Z;
            rs<uz4> rsVar = b05Var.f;
            if (!rsVar.isEmpty() && b05Var.j() == sb4.U) {
                ev2.r("You cannot set a new graph on a NavController with entries on the back stack after the NavController has been destroyed. Please ensure that your NavHost has the same lifetime as your NavController.");
                return;
            }
            boolean z10 = false;
            if (oz3.d(b05Var.c, m05Var)) {
                t15Var = t15Var4;
                i12 = i12;
                fc4Var = fc4Var3;
                ek1Var = null;
                int iE = ((hy6) p01Var2.d).e();
                for (int i13 = 0; i13 < iE; i13++) {
                    j05 j05Var = (j05) ((hy6) p01Var2.d).f(i13);
                    m05 m05Var7 = b05Var.c;
                    m05Var7.getClass();
                    int iC = ((hy6) m05Var7.Z.d).c(i13);
                    m05 m05Var8 = b05Var.c;
                    m05Var8.getClass();
                    hy6 hy6Var = (hy6) m05Var8.Z.d;
                    if (hy6Var.U) {
                        us9.b(hy6Var);
                    }
                    int iA = e69.a(hy6Var.X, iC, hy6Var.V);
                    if (iA >= 0) {
                        Object[] objArr = hy6Var.W;
                        Object obj = objArr[iA];
                        objArr[iA] = j05Var;
                    }
                }
                for (uz4 uz4Var2 : rsVar) {
                    int i14 = j05.Y;
                    fm4 fm4Var = new fm4(nl6.f(x19.c(uz4Var2.V)));
                    j05 j05VarH3 = b05Var.c;
                    j05VarH3.getClass();
                    Iterator it = fm4Var.iterator();
                    while (true) {
                        ListIterator listIterator = (ListIterator) ((x66) it).V;
                        if (listIterator.hasPrevious()) {
                            j05 j05Var2 = (j05) listIterator.previous();
                            if (!oz3.d(j05Var2, b05Var.c) || !j05VarH3.equals(m05Var)) {
                                if (j05VarH3 instanceof m05) {
                                    j05VarH3 = ((m05) j05VarH3).Z.h(j05Var2.V.a);
                                    j05VarH3.getClass();
                                }
                            }
                        }
                    }
                    uz4Var2.V = j05VarH3;
                }
            } else {
                m05 m05Var9 = b05Var.c;
                if (m05Var9 != null) {
                    ArrayList arrayList2 = new ArrayList(b05Var.l.keySet());
                    int size = arrayList2.size();
                    int i15 = 0;
                    while (i15 < size) {
                        Object obj2 = arrayList2.get(i15);
                        i15++;
                        Integer num = (Integer) obj2;
                        num.getClass();
                        ArrayList arrayList3 = arrayList2;
                        int iIntValue = num.intValue();
                        Iterator it2 = linkedHashMap.values().iterator();
                        while (it2.hasNext()) {
                            ((yz4) it2.next()).d = true;
                            size = size;
                        }
                        int i16 = size;
                        boolean zT = b05Var.t(iIntValue, null, new y05(z10, true, -1, z10, z10, -1, -1));
                        for (Iterator it3 = linkedHashMap.values().iterator(); it3.hasNext(); it3 = it3) {
                            ((yz4) it3.next()).d = false;
                            zT = zT;
                        }
                        if (zT) {
                            b05Var.o(iIntValue, true, false);
                        }
                        arrayList2 = arrayList3;
                        size = i16;
                        z10 = false;
                    }
                    b05Var.o(m05Var9.V.a, true, false);
                }
                b05Var.c = m05Var;
                t15 t15Var5 = b05Var.s;
                q05 q05Var2 = b05Var.a;
                xr xrVar = q05Var2.c;
                Bundle bundle4 = b05Var.d;
                if (bundle4 != null && bundle4.containsKey("android-support-nav:controller:navigatorState:names")) {
                    ArrayList<String> stringArrayList = bundle4.getStringArrayList("android-support-nav:controller:navigatorState:names");
                    if (stringArrayList == null) {
                        b0a.b("android-support-nav:controller:navigatorState:names");
                        throw null;
                    }
                    int size2 = stringArrayList.size();
                    int i17 = 0;
                    while (i17 < size2) {
                        String str = stringArrayList.get(i17);
                        i17++;
                        ArrayList<String> arrayList4 = stringArrayList;
                        String str2 = str;
                        t15Var5.b(str2);
                        if (bundle4.containsKey(str2) && bundle4.getBundle(str2) == null) {
                            b0a.b(str2);
                            throw null;
                        }
                        stringArrayList = arrayList4;
                    }
                }
                Bundle[] bundleArr2 = b05Var.e;
                if (bundleArr2 != null) {
                    int length4 = bundleArr2.length;
                    int i18 = 0;
                    while (i18 < length4) {
                        Bundle[] bundleArr3 = bundleArr2;
                        Bundle bundle5 = bundleArr3[i18];
                        bundle5.getClass();
                        int i19 = length4;
                        bundle5.setClassLoader(xz4.class.getClassLoader());
                        String string = bundle5.getString("nav-entry-state:id");
                        if (string == null) {
                            b0a.b("nav-entry-state:id");
                            throw null;
                        }
                        int iD = zz9.d("nav-entry-state:destination-id", bundle5);
                        int i20 = i18;
                        Bundle bundle6 = bundle5.getBundle("nav-entry-state:args");
                        if (bundle6 == null) {
                            b0a.b("nav-entry-state:args");
                            throw null;
                        }
                        Bundle bundle7 = bundle5.getBundle("nav-entry-state:saved-state");
                        if (bundle7 == null) {
                            b0a.b("nav-entry-state:saved-state");
                            throw null;
                        }
                        j05 j05VarD2 = b05Var.d(iD, null);
                        if (j05VarD2 == null) {
                            int i21 = j05.Y;
                            StringBuilder sbN = uq1.n("Restoring the Navigation back stack failed: destination ", x19.b(xrVar, iD), " cannot be found from the current destination ");
                            sbN.append(b05Var.h());
                            throw new IllegalStateException(sbN.toString());
                        }
                        sb4 sb4VarJ = b05Var.j();
                        c05 c05Var = b05Var.o;
                        xrVar.getClass();
                        sb4VarJ.getClass();
                        Context context = xrVar.U;
                        bundle6.setClassLoader(context != null ? context.getClassLoader() : null);
                        uz4 uz4Var3 = new uz4(xrVar, j05VarD2, bundle6, sb4VarJ, c05Var, string, bundle7);
                        s15 s15VarB3 = t15Var5.b(j05VarD2.U);
                        Object obj3 = linkedHashMap.get(s15VarB3);
                        Object obj4 = obj3;
                        if (obj3 == null) {
                            yz4 yz4Var = new yz4(q05Var2, s15VarB3);
                            linkedHashMap.put(s15VarB3, yz4Var);
                            obj4 = yz4Var;
                        }
                        rsVar.addLast(uz4Var3);
                        ((yz4) obj4).a(uz4Var3);
                        m05 m05Var10 = uz4Var3.V.W;
                        if (m05Var10 != null) {
                            b05Var.l(uz4Var3, b05Var.f(m05Var10.V.a));
                        }
                        i18 = i20 + 1;
                        bundleArr2 = bundleArr3;
                        length4 = i19;
                    }
                    b05Var.b.c();
                    b05Var.e = null;
                }
                Collection collectionValues = xl4.j(t15Var5.a).values();
                ArrayList arrayList5 = new ArrayList();
                for (Object obj5 : collectionValues) {
                    if (!((s15) obj5).b) {
                        arrayList5.add(obj5);
                    }
                }
                int size3 = arrayList5.size();
                int i22 = 0;
                while (i22 < size3) {
                    Object obj6 = arrayList5.get(i22);
                    i22++;
                    s15 s15Var = (s15) obj6;
                    Object yz4Var2 = linkedHashMap.get(s15Var);
                    if (yz4Var2 == null) {
                        s15Var.getClass();
                        yz4Var2 = new yz4(q05Var2, s15Var);
                        linkedHashMap.put(s15Var, yz4Var2);
                    }
                    s15Var.e((yz4) yz4Var2);
                }
                if (b05Var.c == null || !rsVar.isEmpty()) {
                    t15Var = t15Var4;
                    i12 = i12;
                    fc4Var = fc4Var3;
                    ek1Var = null;
                    b05Var.b();
                } else {
                    Activity activity = q05Var2.d;
                    if (q05Var2.e || activity == null) {
                        t15Var = t15Var4;
                        i12 = i12;
                        fc4Var = fc4Var3;
                        m05 m05Var11 = b05Var.c;
                        m05Var11.getClass();
                        ek1Var = null;
                        b05Var.m(m05Var11, null, null);
                    } else {
                        Intent intent = activity.getIntent();
                        b05 b05Var2 = q05Var2.b;
                        if (intent == null) {
                            t15Var = t15Var4;
                            i12 = i12;
                            fc4Var = fc4Var3;
                        } else {
                            Bundle extras = intent.getExtras();
                            if (extras != null) {
                                try {
                                    intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
                                } catch (Exception e) {
                                    Log.e("NavController", "handleDeepLink() could not extract deepLink from " + intent, e);
                                    intArray = null;
                                }
                            } else {
                                intArray = null;
                            }
                            ArrayList parcelableArrayList = extras != null ? extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs") : null;
                            Bundle bundleA = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
                            Bundle bundle8 = extras != null ? extras.getBundle("android-support-nav:controller:deepLinkExtras") : null;
                            if (bundle8 != null) {
                                bundleA.putAll(bundle8);
                            }
                            if (intArray == null || intArray.length == 0) {
                                m05 m05VarK = b05Var2.k();
                                fc4Var = fc4Var3;
                                t15Var = t15Var4;
                                i05 i05VarH = m05VarK.h(new uu4(1, intent.getData(), intent.getAction(), intent.getType()), m05VarK);
                                if (i05VarH != null) {
                                    j05 j05Var3 = i05VarH.U;
                                    rs rsVar2 = new rs();
                                    j05 j05Var4 = j05Var3;
                                    while (true) {
                                        xn xnVar = j05Var4.V;
                                        m05 m05Var12 = j05Var4.W;
                                        if (m05Var12 == null || m05Var12.Z.c != xnVar.a) {
                                            rsVar2.addFirst(j05Var4);
                                        }
                                        if (oz3.d(m05Var12, null) || m05Var12 == null) {
                                            break;
                                        } else {
                                            j05Var4 = m05Var12;
                                        }
                                    }
                                    List listM0 = df1.m0(rsVar2);
                                    ArrayList arrayList6 = new ArrayList(ye1.r(listM0, 10));
                                    Iterator it4 = listM0.iterator();
                                    while (it4.hasNext()) {
                                        arrayList6.add(Integer.valueOf(((j05) it4.next()).V.a));
                                    }
                                    int[] iArrL0 = df1.l0(arrayList6);
                                    Bundle bundleB = j05Var3.b(i05VarH.V);
                                    if (bundleB != null) {
                                        bundleA.putAll(bundleB);
                                    }
                                    iArr = iArrL0;
                                    arrayList = null;
                                }
                                if (iArr != null && iArr.length != 0) {
                                    b05Var2.getClass();
                                    m05Var2 = b05Var2.c;
                                    length = iArr.length;
                                    i2 = 0;
                                    while (true) {
                                        if (i2 < length) {
                                            strB = null;
                                            break;
                                        }
                                        i10 = iArr[i2];
                                        if (i2 == 0) {
                                            m05Var6 = b05Var2.c;
                                            m05Var6.getClass();
                                            if (m05Var6.V.a == i10) {
                                                j05VarH2 = b05Var2.c;
                                            } else {
                                                j05VarH2 = null;
                                            }
                                        } else {
                                            m05Var2.getClass();
                                            j05VarH2 = m05Var2.Z.h(i10);
                                        }
                                        if (j05VarH2 == null) {
                                            int i23 = j05.Y;
                                            strB = x19.b(b05Var2.a.c, i10);
                                            break;
                                        }
                                        if (i2 == iArr.length - 1 && (j05VarH2 instanceof m05)) {
                                            while (true) {
                                                m05Var5 = (m05) j05VarH2;
                                                m05Var5.getClass();
                                                p01 p01Var3 = m05Var5.Z;
                                                if (!(p01Var3.h(p01Var3.c) instanceof m05)) {
                                                    break;
                                                } else {
                                                    j05VarH2 = p01Var3.h(p01Var3.c);
                                                }
                                            }
                                            m05Var2 = m05Var5;
                                        }
                                        i2++;
                                    }
                                    if (strB != null) {
                                        Log.i("NavController", "Could not find destination " + strB + " in the navigation graph, ignoring the deep link from " + intent);
                                    } else {
                                        bundleA.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
                                        length2 = iArr.length;
                                        bundleArr = new Bundle[length2];
                                        for (i3 = 0; i3 < length2; i3++) {
                                            Bundle bundleA2 = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
                                            bundleA2.putAll(bundleA);
                                            if (arrayList == null && (bundle3 = (Bundle) arrayList.get(i3)) != null) {
                                                bundleA2.putAll(bundle3);
                                            }
                                            bundleArr[i3] = bundleA2;
                                        }
                                        int flags = intent.getFlags();
                                        i4 = 268435456 & flags;
                                        if (i4 == 0 && (flags & 32768) == 0) {
                                            intent.addFlags(32768);
                                            u87 u87Var = new u87(q05Var2.a);
                                            ComponentName component = intent.getComponent();
                                            if (component == null) {
                                                component = intent.resolveActivity(u87Var.V.getPackageManager());
                                            }
                                            if (component != null) {
                                                u87Var.b(component);
                                            }
                                            u87Var.U.add(intent);
                                            u87Var.c();
                                            activity.finish();
                                            activity.overridePendingTransition(0, 0);
                                        } else {
                                            if (i4 != 0) {
                                                z8 = true;
                                            } else {
                                                z8 = false;
                                            }
                                            if (z8) {
                                                if (b05Var2.f.isEmpty()) {
                                                    i7 = 0;
                                                } else {
                                                    m05 m05Var13 = b05Var2.c;
                                                    m05Var13.getClass();
                                                    i7 = 0;
                                                    b05Var2.o(m05Var13.V.a, true, false);
                                                }
                                                while (i7 < iArr.length) {
                                                    i8 = iArr[i7];
                                                    i9 = i7 + 1;
                                                    bundle2 = bundleArr[i7];
                                                    j05VarD = b05Var2.d(i8, null);
                                                    if (j05VarD == null) {
                                                        int i24 = j05.Y;
                                                        StringBuilder sbN2 = uq1.n("Deep Linking failed: destination ", x19.b(xrVar, i8), " cannot be found from the current destination ");
                                                        sbN2.append(b05Var2.h());
                                                        throw new IllegalStateException(sbN2.toString());
                                                    }
                                                    b05Var2.m(j05VarD, bundle2, t29.b(new z94(6, j05VarD, q05Var2)));
                                                    i7 = i9;
                                                }
                                                q05Var2.e = true;
                                            } else {
                                                m05Var3 = b05Var2.c;
                                                length3 = iArr.length;
                                                for (i5 = 0; i5 < length3; i5++) {
                                                    i6 = iArr[i5];
                                                    bundle = bundleArr[i5];
                                                    if (i5 == 0) {
                                                        j05VarH = b05Var2.c;
                                                    } else {
                                                        m05Var3.getClass();
                                                        j05VarH = m05Var3.Z.h(i6);
                                                    }
                                                    if (j05VarH == null) {
                                                        int i25 = j05.Y;
                                                        throw new IllegalStateException("Deep Linking failed: destination " + x19.b(xrVar, i6) + " cannot be found in graph " + m05Var3);
                                                    }
                                                    if (i5 == iArr.length - 1) {
                                                        m05 m05Var14 = b05Var2.c;
                                                        m05Var14.getClass();
                                                        b05Var2.m(j05VarH, bundle, new y05(false, false, m05Var14.V.a, true, false, 0, 0));
                                                    } else if (j05VarH instanceof m05) {
                                                        while (true) {
                                                            m05Var4 = (m05) j05VarH;
                                                            m05Var4.getClass();
                                                            p01Var = m05Var4.Z;
                                                            if (!(p01Var.h(p01Var.c) instanceof m05)) {
                                                                break;
                                                            } else {
                                                                j05VarH = p01Var.h(p01Var.c);
                                                            }
                                                        }
                                                        m05Var3 = m05Var4;
                                                    }
                                                }
                                                q05Var2.e = true;
                                            }
                                        }
                                        ek1Var = null;
                                    }
                                }
                            } else {
                                t15Var = t15Var4;
                                fc4Var = fc4Var3;
                            }
                            arrayList = parcelableArrayList;
                            iArr = intArray;
                            if (iArr != null) {
                                b05Var2.getClass();
                                m05Var2 = b05Var2.c;
                                length = iArr.length;
                                i2 = 0;
                                while (true) {
                                    if (i2 < length) {
                                        strB = null;
                                        break;
                                    }
                                    i10 = iArr[i2];
                                    if (i2 == 0) {
                                        m05Var6 = b05Var2.c;
                                        m05Var6.getClass();
                                        if (m05Var6.V.a == i10) {
                                            j05VarH2 = b05Var2.c;
                                        } else {
                                            j05VarH2 = null;
                                        }
                                    } else {
                                        m05Var2.getClass();
                                        j05VarH2 = m05Var2.Z.h(i10);
                                    }
                                    if (j05VarH2 == null) {
                                        int i26 = j05.Y;
                                        strB = x19.b(b05Var2.a.c, i10);
                                        break;
                                    } else {
                                        if (i2 == iArr.length - 1) {
                                        }
                                        i2++;
                                    }
                                }
                                if (strB != null) {
                                    Log.i("NavController", "Could not find destination " + strB + " in the navigation graph, ignoring the deep link from " + intent);
                                } else {
                                    bundleA.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
                                    length2 = iArr.length;
                                    bundleArr = new Bundle[length2];
                                    while (i3 < length2) {
                                        Bundle bundleA3 = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
                                        bundleA3.putAll(bundleA);
                                        if (arrayList == null) {
                                        }
                                        bundleArr[i3] = bundleA3;
                                    }
                                    int flags2 = intent.getFlags();
                                    i4 = 268435456 & flags2;
                                    if (i4 == 0) {
                                        if (i4 != 0) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        if (z8) {
                                            if (b05Var2.f.isEmpty()) {
                                                m05 m05Var15 = b05Var2.c;
                                                m05Var15.getClass();
                                                i7 = 0;
                                                b05Var2.o(m05Var15.V.a, true, false);
                                            } else {
                                                i7 = 0;
                                            }
                                            while (i7 < iArr.length) {
                                                i8 = iArr[i7];
                                                i9 = i7 + 1;
                                                bundle2 = bundleArr[i7];
                                                j05VarD = b05Var2.d(i8, null);
                                                if (j05VarD == null) {
                                                    int i27 = j05.Y;
                                                    StringBuilder sbN3 = uq1.n("Deep Linking failed: destination ", x19.b(xrVar, i8), " cannot be found from the current destination ");
                                                    sbN3.append(b05Var2.h());
                                                    throw new IllegalStateException(sbN3.toString());
                                                }
                                                b05Var2.m(j05VarD, bundle2, t29.b(new z94(6, j05VarD, q05Var2)));
                                                i7 = i9;
                                            }
                                            q05Var2.e = true;
                                        } else {
                                            m05Var3 = b05Var2.c;
                                            length3 = iArr.length;
                                            while (i5 < length3) {
                                                i6 = iArr[i5];
                                                bundle = bundleArr[i5];
                                                if (i5 == 0) {
                                                    j05VarH = b05Var2.c;
                                                } else {
                                                    m05Var3.getClass();
                                                    j05VarH = m05Var3.Z.h(i6);
                                                }
                                                if (j05VarH == null) {
                                                    int i28 = j05.Y;
                                                    throw new IllegalStateException("Deep Linking failed: destination " + x19.b(xrVar, i6) + " cannot be found in graph " + m05Var3);
                                                }
                                                if (i5 == iArr.length - 1) {
                                                    m05 m05Var16 = b05Var2.c;
                                                    m05Var16.getClass();
                                                    b05Var2.m(j05VarH, bundle, new y05(false, false, m05Var16.V.a, true, false, 0, 0));
                                                } else if (j05VarH instanceof m05) {
                                                    while (true) {
                                                        m05Var4 = (m05) j05VarH;
                                                        m05Var4.getClass();
                                                        p01Var = m05Var4.Z;
                                                        if (!(p01Var.h(p01Var.c) instanceof m05)) {
                                                            break;
                                                            break;
                                                        }
                                                        j05VarH = p01Var.h(p01Var.c);
                                                    }
                                                    m05Var3 = m05Var4;
                                                }
                                            }
                                            q05Var2.e = true;
                                        }
                                    } else {
                                        if (i4 != 0) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        if (z8) {
                                            if (b05Var2.f.isEmpty()) {
                                                m05 m05Var17 = b05Var2.c;
                                                m05Var17.getClass();
                                                i7 = 0;
                                                b05Var2.o(m05Var17.V.a, true, false);
                                            } else {
                                                i7 = 0;
                                            }
                                            while (i7 < iArr.length) {
                                                i8 = iArr[i7];
                                                i9 = i7 + 1;
                                                bundle2 = bundleArr[i7];
                                                j05VarD = b05Var2.d(i8, null);
                                                if (j05VarD == null) {
                                                    int i29 = j05.Y;
                                                    StringBuilder sbN4 = uq1.n("Deep Linking failed: destination ", x19.b(xrVar, i8), " cannot be found from the current destination ");
                                                    sbN4.append(b05Var2.h());
                                                    throw new IllegalStateException(sbN4.toString());
                                                }
                                                b05Var2.m(j05VarD, bundle2, t29.b(new z94(6, j05VarD, q05Var2)));
                                                i7 = i9;
                                            }
                                            q05Var2.e = true;
                                        } else {
                                            m05Var3 = b05Var2.c;
                                            length3 = iArr.length;
                                            while (i5 < length3) {
                                                i6 = iArr[i5];
                                                bundle = bundleArr[i5];
                                                if (i5 == 0) {
                                                    j05VarH = b05Var2.c;
                                                } else {
                                                    m05Var3.getClass();
                                                    j05VarH = m05Var3.Z.h(i6);
                                                }
                                                if (j05VarH == null) {
                                                    int i210 = j05.Y;
                                                    throw new IllegalStateException("Deep Linking failed: destination " + x19.b(xrVar, i6) + " cannot be found in graph " + m05Var3);
                                                }
                                                if (i5 == iArr.length - 1) {
                                                    m05 m05Var18 = b05Var2.c;
                                                    m05Var18.getClass();
                                                    b05Var2.m(j05VarH, bundle, new y05(false, false, m05Var18.V.a, true, false, 0, 0));
                                                } else if (j05VarH instanceof m05) {
                                                    while (true) {
                                                        m05Var4 = (m05) j05VarH;
                                                        m05Var4.getClass();
                                                        p01Var = m05Var4.Z;
                                                        if (!(p01Var.h(p01Var.c) instanceof m05)) {
                                                            break;
                                                            break;
                                                        }
                                                        j05VarH = p01Var.h(p01Var.c);
                                                    }
                                                    m05Var3 = m05Var4;
                                                }
                                            }
                                            q05Var2.e = true;
                                        }
                                    }
                                    ek1Var = null;
                                }
                            }
                        }
                        m05 m05Var19 = b05Var.c;
                        m05Var19.getClass();
                        ek1Var = null;
                        b05Var.m(m05Var19, null, null);
                    }
                    t15Var2 = t15Var;
                    s15VarB = t15Var2.b("composable");
                    if (s15VarB instanceof ek1) {
                        ek1Var2 = (ek1) s15VarB;
                    } else {
                        ek1Var2 = ek1Var;
                    }
                    if (ek1Var2 == null) {
                        m16VarT2 = ra3Var.t();
                        if (m16VarT2 != null) {
                            m16VarT2.d = new u05(q05Var, m05Var, lu4Var, o9Var, z83Var, z83Var2, z83Var3, z83Var4, i, 2);
                            return;
                        }
                        return;
                    }
                    ra3Var2 = ra3Var;
                    oy4VarC = a5a.c(ek1Var2.b().e, ra3Var2);
                    objO = ra3Var2.O();
                    lo8Var = wk1.a;
                    if (objO == lo8Var) {
                        objO = j33.g(0.0f, ra3Var2);
                    }
                    fi5Var = (fi5) objO;
                    objO2 = ra3Var2.O();
                    if (objO2 == lo8Var) {
                        objO2 = a5a.k(Boolean.FALSE);
                        ra3Var2.k0(objO2);
                    }
                    oy4Var = (oy4) objO2;
                    if (((List) oy4VarC.getValue()).size() > 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zF = ra3Var2.f(oy4VarC) | ra3Var2.h(ek1Var2);
                    objO3 = ra3Var2.O();
                    if (!zF || objO3 == lo8Var) {
                        objO3 = new gf(ek1Var2, oy4VarC, fi5Var, oy4Var, (rp1) null, 9);
                        oy4Var2 = oy4VarC;
                        ra3Var2.k0(objO3);
                    } else {
                        oy4Var2 = oy4VarC;
                    }
                    u19.b(z, (n93) objO3, ra3Var2, 0);
                    fc4Var2 = fc4Var;
                    zH = ra3Var2.h(q05Var) | ra3Var2.h(fc4Var2);
                    objO4 = ra3Var2.O();
                    if (zH || objO4 == lo8Var) {
                        objO4 = new z94(8, q05Var, fc4Var2);
                        ra3Var2.k0(objO4);
                    }
                    f79.a(fc4Var2, (z83) objO4, ra3Var2);
                    ia6VarB = rz9.b(ra3Var2);
                    oy4VarC2 = a5a.c(b05Var.i, ra3Var2);
                    objO5 = ra3Var2.O();
                    if (objO5 == lo8Var) {
                        objO5 = a5a.e(new fq0(oy4VarC2, 20));
                        ra3Var2.k0(objO5);
                    }
                    qz6Var = (qz6) objO5;
                    uz4Var = (uz4) df1.Q((List) qz6Var.getValue());
                    objO6 = ra3Var2.O();
                    if (objO6 == lo8Var) {
                        int i30 = y85.a;
                        objO6 = new tx4(6);
                        ra3Var2.k0(objO6);
                    }
                    tx4Var = (tx4) objO6;
                    if (uz4Var != null) {
                        ra3Var2.a0(-1797563167);
                        boolean zH5 = ra3Var2.h(ek1Var2) | ((((i12 & 3670016) ^ 1572864) <= 1048576 && ra3Var2.f(z83Var3)) || (i12 & 1572864) == 1048576);
                        if ((i12 & 57344) == 16384) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = zH5 | z2;
                        objO7 = ra3Var2.O();
                        if (!z3 || objO7 == lo8Var) {
                            final int i31 = 0;
                            z4 = true;
                            z83 z83Var8 = new z83() { // from class: v05
                                @Override // defpackage.z83
                                public final Object n(Object obj7) {
                                    int i32 = i31;
                                    oy4 oy4Var3 = oy4Var;
                                    z83 z83Var9 = z83Var;
                                    z83 z83Var10 = z83Var3;
                                    ek1 ek1Var5 = ek1Var2;
                                    mk mkVar = (mk) obj7;
                                    switch (i32) {
                                        case 0:
                                            j05 j05Var5 = ((uz4) mkVar.d()).V;
                                            j05Var5.getClass();
                                            dk1 dk1Var = (dk1) j05Var5;
                                            if (((Boolean) ek1Var5.c.getValue()).booleanValue() || ((Boolean) oy4Var3.getValue()).booleanValue()) {
                                                int i33 = j05.Y;
                                                for (j05 j05Var6 : x19.c(dk1Var)) {
                                                }
                                                return (ys2) z83Var10.n(mkVar);
                                            }
                                            int i34 = j05.Y;
                                            for (j05 j05Var7 : x19.c(dk1Var)) {
                                            }
                                            return (ys2) z83Var9.n(mkVar);
                                        default:
                                            j05 j05Var8 = ((uz4) mkVar.c()).V;
                                            j05Var8.getClass();
                                            dk1 dk1Var2 = (dk1) j05Var8;
                                            if (((Boolean) ek1Var5.c.getValue()).booleanValue() || ((Boolean) oy4Var3.getValue()).booleanValue()) {
                                                int i35 = j05.Y;
                                                for (j05 j05Var9 : x19.c(dk1Var2)) {
                                                }
                                                return (zw2) z83Var10.n(mkVar);
                                            }
                                            int i36 = j05.Y;
                                            for (j05 j05Var10 : x19.c(dk1Var2)) {
                                            }
                                            return (zw2) z83Var9.n(mkVar);
                                    }
                                }
                            };
                            ra3Var2.k0(z83Var8);
                            objO7 = z83Var8;
                        } else {
                            z4 = true;
                        }
                        z83Var5 = (z83) objO7;
                        boolean zH6 = ra3Var2.h(ek1Var2) | (((((i12 & 29360128) ^ 12582912) > 8388608 || !ra3Var2.f(z83Var4)) && (i12 & 12582912) != 8388608) ? false : z4);
                        if ((i12 & 458752) == 131072) {
                            z5 = z4;
                        } else {
                            z5 = false;
                        }
                        z6 = zH6 | z5;
                        objO8 = ra3Var2.O();
                        if (z6 || objO8 == lo8Var) {
                            final int i32 = 1;
                            z83 z83Var9 = new z83() { // from class: v05
                                @Override // defpackage.z83
                                public final Object n(Object obj7) {
                                    int i33 = i32;
                                    oy4 oy4Var3 = oy4Var;
                                    z83 z83Var10 = z83Var2;
                                    z83 z83Var11 = z83Var4;
                                    ek1 ek1Var5 = ek1Var2;
                                    mk mkVar = (mk) obj7;
                                    switch (i33) {
                                        case 0:
                                            j05 j05Var5 = ((uz4) mkVar.d()).V;
                                            j05Var5.getClass();
                                            dk1 dk1Var = (dk1) j05Var5;
                                            if (((Boolean) ek1Var5.c.getValue()).booleanValue() || ((Boolean) oy4Var3.getValue()).booleanValue()) {
                                                int i34 = j05.Y;
                                                for (j05 j05Var6 : x19.c(dk1Var)) {
                                                }
                                                return (ys2) z83Var11.n(mkVar);
                                            }
                                            int i35 = j05.Y;
                                            for (j05 j05Var7 : x19.c(dk1Var)) {
                                            }
                                            return (ys2) z83Var10.n(mkVar);
                                        default:
                                            j05 j05Var8 = ((uz4) mkVar.c()).V;
                                            j05Var8.getClass();
                                            dk1 dk1Var2 = (dk1) j05Var8;
                                            if (((Boolean) ek1Var5.c.getValue()).booleanValue() || ((Boolean) oy4Var3.getValue()).booleanValue()) {
                                                int i36 = j05.Y;
                                                for (j05 j05Var9 : x19.c(dk1Var2)) {
                                                }
                                                return (zw2) z83Var11.n(mkVar);
                                            }
                                            int i37 = j05.Y;
                                            for (j05 j05Var10 : x19.c(dk1Var2)) {
                                            }
                                            return (zw2) z83Var10.n(mkVar);
                                    }
                                }
                            };
                            ra3Var2.k0(z83Var9);
                            objO8 = z83Var9;
                        }
                        z83Var6 = (z83) objO8;
                        if ((i12 & 234881024) == 67108864) {
                            z7 = z4;
                        } else {
                            z7 = false;
                        }
                        objO9 = ra3Var2.O();
                        if (z7 || objO9 == lo8Var) {
                            objO9 = new ib4(28);
                            ra3Var2.k0(objO9);
                        }
                        z83Var7 = (z83) objO9;
                        Boolean bool = Boolean.TRUE;
                        zH2 = ra3Var2.h(ek1Var2);
                        objO10 = ra3Var2.O();
                        if (zH2 || objO10 == lo8Var) {
                            objO10 = new z94(7, qz6Var, ek1Var2);
                            ra3Var2.k0(objO10);
                        }
                        f79.a(bool, (z83) objO10, ra3Var2);
                        objO11 = ra3Var2.O();
                        if (objO11 == lo8Var) {
                            objO11 = new jg6(uz4Var);
                            ra3Var2.k0(objO11);
                        }
                        jg6Var = (jg6) objO11;
                        fi7VarM = lu9.m(jg6Var, "entry", ra3Var2, 56);
                        if (((Boolean) oy4Var.getValue()).booleanValue()) {
                            ra3Var2.a0(-1795329152);
                            Float fValueOf = Float.valueOf(fi5Var.i());
                            zF3 = ra3Var2.f(oy4Var2) | ra3Var2.h(jg6Var);
                            objO16 = ra3Var2.O();
                            if (!zF3 || objO16 == lo8Var) {
                                ek1Var3 = null;
                                objO16 = new cz1((Object) jg6Var, (Object) oy4Var2, (Object) fi5Var, (rp1) (false ? 1 : 0), 22);
                                ra3Var2.k0(objO16);
                            } else {
                                ek1Var3 = null;
                            }
                            f79.c((n93) objO16, ra3Var2, fValueOf);
                            ra3Var2.p(false);
                            fi7Var = fi7VarM;
                            jg6Var2 = jg6Var;
                        } else {
                            ek1Var3 = null;
                            z9 = false;
                            ra3Var2.a0(-1794910745);
                            zH3 = ra3Var2.h(jg6Var) | ra3Var2.h(uz4Var) | ra3Var2.f(fi7VarM);
                            objO12 = ra3Var2.O();
                            if (!zH3 || objO12 == lo8Var) {
                                fi7Var = fi7VarM;
                                jg6Var2 = jg6Var;
                                objO12 = new hf((Object) jg6Var2, (Object) uz4Var, (Object) fi7Var, (rp1) (z9 ? 1 : 0), 17);
                                ra3Var2.k0(objO12);
                            } else {
                                fi7Var = fi7VarM;
                                jg6Var2 = jg6Var;
                            }
                            f79.c((n93) objO12, ra3Var2, uz4Var);
                            ra3Var2.p(false);
                        }
                        zH4 = ra3Var2.h(tx4Var) | ra3Var2.h(ek1Var2) | ra3Var2.f(z83Var5) | ra3Var2.f(z83Var6) | ra3Var2.f(z83Var7);
                        objO13 = ra3Var2.O();
                        if (!zH4 || objO13 == lo8Var) {
                            ek1 ek1Var5 = ek1Var2;
                            qz6Var2 = qz6Var;
                            objO13 = new is0(tx4Var, ek1Var5, z83Var5, z83Var6, z83Var7, qz6Var2, oy4Var, 4);
                            tx4Var2 = tx4Var;
                            ek1Var4 = ek1Var5;
                            ra3Var2.k0(objO13);
                        } else {
                            tx4Var2 = tx4Var;
                            qz6Var2 = qz6Var;
                            ek1Var4 = ek1Var2;
                        }
                        z83 z83Var10 = (z83) objO13;
                        objO14 = ra3Var2.O();
                        if (objO14 == lo8Var) {
                            objO14 = new ib4(27);
                            ra3Var2.k0(objO14);
                        }
                        qz6Var3 = qz6Var2;
                        fi7Var2 = fi7Var;
                        ln4.a(fi7Var2, lu4Var, z83Var10, o9Var, (z83) objO14, i29.c(820763100, new x05(jg6Var2, uz4Var, ia6VarB, oy4Var, qz6Var3), ra3Var2), ra3Var2, ((i12 >> 3) & 112) | 221184 | (i12 & 7168));
                        Object objU = fi7Var2.a.u();
                        Object value = fi7Var2.d.getValue();
                        zF2 = ra3Var2.f(fi7Var2) | ra3Var2.h(q05Var) | ra3Var2.h(uz4Var) | ra3Var2.h(ek1Var4) | ra3Var2.h(tx4Var2);
                        objO15 = ra3Var2.O();
                        if (!zF2 || objO15 == lo8Var) {
                            t15Var3 = t15Var2;
                            tz tzVar = new tz(fi7Var2, q05Var, uz4Var, tx4Var2, qz6Var3, ek1Var4, null, 4);
                            ra3Var2.k0(tzVar);
                            objO15 = tzVar;
                        } else {
                            t15Var3 = t15Var2;
                        }
                        f79.d(objU, value, (n93) objO15, ra3Var2);
                        ra3Var2.p(false);
                    } else {
                        ek1Var3 = ek1Var;
                        t15Var3 = t15Var2;
                        ra3Var2.a0(-1789758886);
                        ra3Var2.p(false);
                    }
                    s15VarB2 = t15Var3.b("dialog");
                    if (s15VarB2 instanceof od2) {
                        od2Var = (od2) s15VarB2;
                    } else {
                        od2Var = ek1Var3;
                    }
                    if (od2Var == 0) {
                        m16VarT = ra3Var2.t();
                        if (m16VarT != null) {
                            m16VarT.d = new u05(q05Var, m05Var, lu4Var, o9Var, z83Var, z83Var2, z83Var3, z83Var4, i, 0);
                            return;
                        }
                        return;
                    }
                    ib9.a(od2Var, ra3Var2, 0);
                }
            }
            t15Var2 = t15Var;
            s15VarB = t15Var2.b("composable");
            if (s15VarB instanceof ek1) {
                ek1Var2 = (ek1) s15VarB;
            } else {
                ek1Var2 = ek1Var;
            }
            if (ek1Var2 == null) {
                m16VarT2 = ra3Var.t();
                if (m16VarT2 != null) {
                    m16VarT2.d = new u05(q05Var, m05Var, lu4Var, o9Var, z83Var, z83Var2, z83Var3, z83Var4, i, 2);
                    return;
                }
                return;
            }
            ra3Var2 = ra3Var;
            oy4VarC = a5a.c(ek1Var2.b().e, ra3Var2);
            objO = ra3Var2.O();
            lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = j33.g(0.0f, ra3Var2);
            }
            fi5Var = (fi5) objO;
            objO2 = ra3Var2.O();
            if (objO2 == lo8Var) {
                objO2 = a5a.k(Boolean.FALSE);
                ra3Var2.k0(objO2);
            }
            oy4Var = (oy4) objO2;
            if (((List) oy4VarC.getValue()).size() > 1) {
                z = true;
            } else {
                z = false;
            }
            zF = ra3Var2.f(oy4VarC) | ra3Var2.h(ek1Var2);
            objO3 = ra3Var2.O();
            if (zF) {
                objO3 = new gf(ek1Var2, oy4VarC, fi5Var, oy4Var, (rp1) null, 9);
                oy4Var2 = oy4VarC;
                ra3Var2.k0(objO3);
            } else {
                objO3 = new gf(ek1Var2, oy4VarC, fi5Var, oy4Var, (rp1) null, 9);
                oy4Var2 = oy4VarC;
                ra3Var2.k0(objO3);
            }
            u19.b(z, (n93) objO3, ra3Var2, 0);
            fc4Var2 = fc4Var;
            zH = ra3Var2.h(q05Var) | ra3Var2.h(fc4Var2);
            objO4 = ra3Var2.O();
            if (zH) {
                objO4 = new z94(8, q05Var, fc4Var2);
                ra3Var2.k0(objO4);
            } else {
                objO4 = new z94(8, q05Var, fc4Var2);
                ra3Var2.k0(objO4);
            }
            f79.a(fc4Var2, (z83) objO4, ra3Var2);
            ia6VarB = rz9.b(ra3Var2);
            oy4VarC2 = a5a.c(b05Var.i, ra3Var2);
            objO5 = ra3Var2.O();
            if (objO5 == lo8Var) {
                objO5 = a5a.e(new fq0(oy4VarC2, 20));
                ra3Var2.k0(objO5);
            }
            qz6Var = (qz6) objO5;
            uz4Var = (uz4) df1.Q((List) qz6Var.getValue());
            objO6 = ra3Var2.O();
            if (objO6 == lo8Var) {
                int i33 = y85.a;
                objO6 = new tx4(6);
                ra3Var2.k0(objO6);
            }
            tx4Var = (tx4) objO6;
            if (uz4Var != null) {
                ra3Var2.a0(-1797563167);
                boolean zH7 = ra3Var2.h(ek1Var2) | ((((i12 & 3670016) ^ 1572864) <= 1048576 && ra3Var2.f(z83Var3)) || (i12 & 1572864) == 1048576);
                if ((i12 & 57344) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = zH7 | z2;
                objO7 = ra3Var2.O();
                if (z3) {
                    final int i34 = 0;
                    z4 = true;
                    z83 z83Var11 = new z83() { // from class: v05
                        @Override // defpackage.z83
                        public final Object n(Object obj7) {
                            int i35 = i34;
                            oy4 oy4Var3 = oy4Var;
                            z83 z83Var12 = z83Var;
                            z83 z83Var13 = z83Var3;
                            ek1 ek1Var6 = ek1Var2;
                            mk mkVar = (mk) obj7;
                            switch (i35) {
                                case 0:
                                    j05 j05Var5 = ((uz4) mkVar.d()).V;
                                    j05Var5.getClass();
                                    dk1 dk1Var = (dk1) j05Var5;
                                    if (((Boolean) ek1Var6.c.getValue()).booleanValue() || ((Boolean) oy4Var3.getValue()).booleanValue()) {
                                        int i36 = j05.Y;
                                        for (j05 j05Var6 : x19.c(dk1Var)) {
                                        }
                                        return (ys2) z83Var13.n(mkVar);
                                    }
                                    int i37 = j05.Y;
                                    for (j05 j05Var7 : x19.c(dk1Var)) {
                                    }
                                    return (ys2) z83Var12.n(mkVar);
                                default:
                                    j05 j05Var8 = ((uz4) mkVar.c()).V;
                                    j05Var8.getClass();
                                    dk1 dk1Var2 = (dk1) j05Var8;
                                    if (((Boolean) ek1Var6.c.getValue()).booleanValue() || ((Boolean) oy4Var3.getValue()).booleanValue()) {
                                        int i38 = j05.Y;
                                        for (j05 j05Var9 : x19.c(dk1Var2)) {
                                        }
                                        return (zw2) z83Var13.n(mkVar);
                                    }
                                    int i39 = j05.Y;
                                    for (j05 j05Var10 : x19.c(dk1Var2)) {
                                    }
                                    return (zw2) z83Var12.n(mkVar);
                            }
                        }
                    };
                    ra3Var2.k0(z83Var11);
                    objO7 = z83Var11;
                } else {
                    final int i35 = 0;
                    z4 = true;
                    z83 z83Var12 = new z83() { // from class: v05
                        @Override // defpackage.z83
                        public final Object n(Object obj7) {
                            int i36 = i35;
                            oy4 oy4Var3 = oy4Var;
                            z83 z83Var13 = z83Var;
                            z83 z83Var14 = z83Var3;
                            ek1 ek1Var6 = ek1Var2;
                            mk mkVar = (mk) obj7;
                            switch (i36) {
                                case 0:
                                    j05 j05Var5 = ((uz4) mkVar.d()).V;
                                    j05Var5.getClass();
                                    dk1 dk1Var = (dk1) j05Var5;
                                    if (((Boolean) ek1Var6.c.getValue()).booleanValue() || ((Boolean) oy4Var3.getValue()).booleanValue()) {
                                        int i37 = j05.Y;
                                        for (j05 j05Var6 : x19.c(dk1Var)) {
                                        }
                                        return (ys2) z83Var14.n(mkVar);
                                    }
                                    int i38 = j05.Y;
                                    for (j05 j05Var7 : x19.c(dk1Var)) {
                                    }
                                    return (ys2) z83Var13.n(mkVar);
                                default:
                                    j05 j05Var8 = ((uz4) mkVar.c()).V;
                                    j05Var8.getClass();
                                    dk1 dk1Var2 = (dk1) j05Var8;
                                    if (((Boolean) ek1Var6.c.getValue()).booleanValue() || ((Boolean) oy4Var3.getValue()).booleanValue()) {
                                        int i39 = j05.Y;
                                        for (j05 j05Var9 : x19.c(dk1Var2)) {
                                        }
                                        return (zw2) z83Var14.n(mkVar);
                                    }
                                    int i310 = j05.Y;
                                    for (j05 j05Var10 : x19.c(dk1Var2)) {
                                    }
                                    return (zw2) z83Var13.n(mkVar);
                            }
                        }
                    };
                    ra3Var2.k0(z83Var12);
                    objO7 = z83Var12;
                }
                z83Var5 = (z83) objO7;
                boolean zH8 = ra3Var2.h(ek1Var2) | (((((i12 & 29360128) ^ 12582912) > 8388608 || !ra3Var2.f(z83Var4)) && (i12 & 12582912) != 8388608) ? false : z4);
                if ((i12 & 458752) == 131072) {
                    z5 = z4;
                } else {
                    z5 = false;
                }
                z6 = zH8 | z5;
                objO8 = ra3Var2.O();
                if (z6) {
                    final int i36 = 1;
                    z83 z83Var13 = new z83() { // from class: v05
                        @Override // defpackage.z83
                        public final Object n(Object obj7) {
                            int i37 = i36;
                            oy4 oy4Var3 = oy4Var;
                            z83 z83Var14 = z83Var2;
                            z83 z83Var15 = z83Var4;
                            ek1 ek1Var6 = ek1Var2;
                            mk mkVar = (mk) obj7;
                            switch (i37) {
                                case 0:
                                    j05 j05Var5 = ((uz4) mkVar.d()).V;
                                    j05Var5.getClass();
                                    dk1 dk1Var = (dk1) j05Var5;
                                    if (((Boolean) ek1Var6.c.getValue()).booleanValue() || ((Boolean) oy4Var3.getValue()).booleanValue()) {
                                        int i38 = j05.Y;
                                        for (j05 j05Var6 : x19.c(dk1Var)) {
                                        }
                                        return (ys2) z83Var15.n(mkVar);
                                    }
                                    int i39 = j05.Y;
                                    for (j05 j05Var7 : x19.c(dk1Var)) {
                                    }
                                    return (ys2) z83Var14.n(mkVar);
                                default:
                                    j05 j05Var8 = ((uz4) mkVar.c()).V;
                                    j05Var8.getClass();
                                    dk1 dk1Var2 = (dk1) j05Var8;
                                    if (((Boolean) ek1Var6.c.getValue()).booleanValue() || ((Boolean) oy4Var3.getValue()).booleanValue()) {
                                        int i310 = j05.Y;
                                        for (j05 j05Var9 : x19.c(dk1Var2)) {
                                        }
                                        return (zw2) z83Var15.n(mkVar);
                                    }
                                    int i311 = j05.Y;
                                    for (j05 j05Var10 : x19.c(dk1Var2)) {
                                    }
                                    return (zw2) z83Var14.n(mkVar);
                            }
                        }
                    };
                    ra3Var2.k0(z83Var13);
                    objO8 = z83Var13;
                } else {
                    final int i37 = 1;
                    z83 z83Var14 = new z83() { // from class: v05
                        @Override // defpackage.z83
                        public final Object n(Object obj7) {
                            int i38 = i37;
                            oy4 oy4Var3 = oy4Var;
                            z83 z83Var15 = z83Var2;
                            z83 z83Var16 = z83Var4;
                            ek1 ek1Var6 = ek1Var2;
                            mk mkVar = (mk) obj7;
                            switch (i38) {
                                case 0:
                                    j05 j05Var5 = ((uz4) mkVar.d()).V;
                                    j05Var5.getClass();
                                    dk1 dk1Var = (dk1) j05Var5;
                                    if (((Boolean) ek1Var6.c.getValue()).booleanValue() || ((Boolean) oy4Var3.getValue()).booleanValue()) {
                                        int i39 = j05.Y;
                                        for (j05 j05Var6 : x19.c(dk1Var)) {
                                        }
                                        return (ys2) z83Var16.n(mkVar);
                                    }
                                    int i310 = j05.Y;
                                    for (j05 j05Var7 : x19.c(dk1Var)) {
                                    }
                                    return (ys2) z83Var15.n(mkVar);
                                default:
                                    j05 j05Var8 = ((uz4) mkVar.c()).V;
                                    j05Var8.getClass();
                                    dk1 dk1Var2 = (dk1) j05Var8;
                                    if (((Boolean) ek1Var6.c.getValue()).booleanValue() || ((Boolean) oy4Var3.getValue()).booleanValue()) {
                                        int i311 = j05.Y;
                                        for (j05 j05Var9 : x19.c(dk1Var2)) {
                                        }
                                        return (zw2) z83Var16.n(mkVar);
                                    }
                                    int i312 = j05.Y;
                                    for (j05 j05Var10 : x19.c(dk1Var2)) {
                                    }
                                    return (zw2) z83Var15.n(mkVar);
                            }
                        }
                    };
                    ra3Var2.k0(z83Var14);
                    objO8 = z83Var14;
                }
                z83Var6 = (z83) objO8;
                if ((i12 & 234881024) == 67108864) {
                    z7 = z4;
                } else {
                    z7 = false;
                }
                objO9 = ra3Var2.O();
                if (z7) {
                    objO9 = new ib4(28);
                    ra3Var2.k0(objO9);
                } else {
                    objO9 = new ib4(28);
                    ra3Var2.k0(objO9);
                }
                z83Var7 = (z83) objO9;
                Boolean bool2 = Boolean.TRUE;
                zH2 = ra3Var2.h(ek1Var2);
                objO10 = ra3Var2.O();
                if (zH2) {
                    objO10 = new z94(7, qz6Var, ek1Var2);
                    ra3Var2.k0(objO10);
                } else {
                    objO10 = new z94(7, qz6Var, ek1Var2);
                    ra3Var2.k0(objO10);
                }
                f79.a(bool2, (z83) objO10, ra3Var2);
                objO11 = ra3Var2.O();
                if (objO11 == lo8Var) {
                    objO11 = new jg6(uz4Var);
                    ra3Var2.k0(objO11);
                }
                jg6Var = (jg6) objO11;
                fi7VarM = lu9.m(jg6Var, "entry", ra3Var2, 56);
                if (((Boolean) oy4Var.getValue()).booleanValue()) {
                    ra3Var2.a0(-1795329152);
                    Float fValueOf2 = Float.valueOf(fi5Var.i());
                    zF3 = ra3Var2.f(oy4Var2) | ra3Var2.h(jg6Var);
                    objO16 = ra3Var2.O();
                    if (zF3) {
                        ek1Var3 = null;
                        objO16 = new cz1((Object) jg6Var, (Object) oy4Var2, (Object) fi5Var, (rp1) (false ? 1 : 0), 22);
                        ra3Var2.k0(objO16);
                    } else {
                        ek1Var3 = null;
                        objO16 = new cz1((Object) jg6Var, (Object) oy4Var2, (Object) fi5Var, (rp1) (false ? 1 : 0), 22);
                        ra3Var2.k0(objO16);
                    }
                    f79.c((n93) objO16, ra3Var2, fValueOf2);
                    ra3Var2.p(false);
                    fi7Var = fi7VarM;
                    jg6Var2 = jg6Var;
                } else {
                    ek1Var3 = null;
                    z9 = false;
                    ra3Var2.a0(-1794910745);
                    zH3 = ra3Var2.h(jg6Var) | ra3Var2.h(uz4Var) | ra3Var2.f(fi7VarM);
                    objO12 = ra3Var2.O();
                    if (zH3) {
                        fi7Var = fi7VarM;
                        jg6Var2 = jg6Var;
                        objO12 = new hf((Object) jg6Var2, (Object) uz4Var, (Object) fi7Var, (rp1) (z9 ? 1 : 0), 17);
                        ra3Var2.k0(objO12);
                    } else {
                        fi7Var = fi7VarM;
                        jg6Var2 = jg6Var;
                        objO12 = new hf((Object) jg6Var2, (Object) uz4Var, (Object) fi7Var, (rp1) (z9 ? 1 : 0), 17);
                        ra3Var2.k0(objO12);
                    }
                    f79.c((n93) objO12, ra3Var2, uz4Var);
                    ra3Var2.p(false);
                }
                zH4 = ra3Var2.h(tx4Var) | ra3Var2.h(ek1Var2) | ra3Var2.f(z83Var5) | ra3Var2.f(z83Var6) | ra3Var2.f(z83Var7);
                objO13 = ra3Var2.O();
                if (zH4) {
                    ek1 ek1Var6 = ek1Var2;
                    qz6Var2 = qz6Var;
                    objO13 = new is0(tx4Var, ek1Var6, z83Var5, z83Var6, z83Var7, qz6Var2, oy4Var, 4);
                    tx4Var2 = tx4Var;
                    ek1Var4 = ek1Var6;
                    ra3Var2.k0(objO13);
                } else {
                    ek1 ek1Var7 = ek1Var2;
                    qz6Var2 = qz6Var;
                    objO13 = new is0(tx4Var, ek1Var7, z83Var5, z83Var6, z83Var7, qz6Var2, oy4Var, 4);
                    tx4Var2 = tx4Var;
                    ek1Var4 = ek1Var7;
                    ra3Var2.k0(objO13);
                }
                z83 z83Var15 = (z83) objO13;
                objO14 = ra3Var2.O();
                if (objO14 == lo8Var) {
                    objO14 = new ib4(27);
                    ra3Var2.k0(objO14);
                }
                qz6Var3 = qz6Var2;
                fi7Var2 = fi7Var;
                ln4.a(fi7Var2, lu4Var, z83Var15, o9Var, (z83) objO14, i29.c(820763100, new x05(jg6Var2, uz4Var, ia6VarB, oy4Var, qz6Var3), ra3Var2), ra3Var2, ((i12 >> 3) & 112) | 221184 | (i12 & 7168));
                Object objU2 = fi7Var2.a.u();
                Object value2 = fi7Var2.d.getValue();
                zF2 = ra3Var2.f(fi7Var2) | ra3Var2.h(q05Var) | ra3Var2.h(uz4Var) | ra3Var2.h(ek1Var4) | ra3Var2.h(tx4Var2);
                objO15 = ra3Var2.O();
                if (zF2) {
                    t15Var3 = t15Var2;
                    tz tzVar2 = new tz(fi7Var2, q05Var, uz4Var, tx4Var2, qz6Var3, ek1Var4, null, 4);
                    ra3Var2.k0(tzVar2);
                    objO15 = tzVar2;
                } else {
                    t15Var3 = t15Var2;
                    tz tzVar3 = new tz(fi7Var2, q05Var, uz4Var, tx4Var2, qz6Var3, ek1Var4, null, 4);
                    ra3Var2.k0(tzVar3);
                    objO15 = tzVar3;
                }
                f79.d(objU2, value2, (n93) objO15, ra3Var2);
                ra3Var2.p(false);
            } else {
                ek1Var3 = ek1Var;
                t15Var3 = t15Var2;
                ra3Var2.a0(-1789758886);
                ra3Var2.p(false);
            }
            s15VarB2 = t15Var3.b("dialog");
            if (s15VarB2 instanceof od2) {
                od2Var = (od2) s15VarB2;
            } else {
                od2Var = ek1Var3;
            }
            if (od2Var == 0) {
                m16VarT = ra3Var2.t();
                if (m16VarT != null) {
                    m16VarT.d = new u05(q05Var, m05Var, lu4Var, o9Var, z83Var, z83Var2, z83Var3, z83Var4, i, 0);
                    return;
                }
                return;
            }
            ib9.a(od2Var, ra3Var2, 0);
        }
        m16 m16VarT3 = ra3Var2.t();
        if (m16VarT3 != null) {
            m16VarT3.d = new u05(q05Var, m05Var, lu4Var, o9Var, z83Var, z83Var2, z83Var3, z83Var4, i, 1);
        }
    }

    public static final void b(q05 q05Var, String str, lu4 lu4Var, o9 o9Var, z83 z83Var, z83 z83Var2, z83 z83Var3, z83 z83Var4, z83 z83Var5, ra3 ra3Var, int i) {
        lu4 lu4Var2;
        o9 o9Var2;
        o9 o9Var3;
        ra3Var.c0(1840250294);
        int i2 = (ra3Var.h(q05Var) ? 4 : 2) | i | (ra3Var.f(str) ? 32 : 16);
        if ((i & 384) == 0) {
            lu4Var2 = lu4Var;
            i2 |= ra3Var.f(lu4Var2) ? 256 : 128;
        } else {
            lu4Var2 = lu4Var;
        }
        int i3 = i2 | 805334016;
        char c = ra3Var.h(z83Var5) ? (char) 4 : (char) 2;
        if ((306783379 & i3) == 306783378 && (c & 3) == 2 && ra3Var.D()) {
            ra3Var.U();
            o9Var3 = o9Var;
        } else {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                o9Var2 = ro3.V;
            } else {
                ra3Var.U();
                o9Var2 = o9Var;
            }
            ra3Var.q();
            boolean z = ((i3 & 112) == 32) | ((c & 14) == 4);
            Object objO = ra3Var.O();
            if (z || objO == wk1.a) {
                n05 n05Var = new n05(q05Var.b.s, str);
                z83Var5.n(n05Var);
                objO = n05Var.a();
                ra3Var.k0(objO);
            }
            o9 o9Var4 = o9Var2;
            a(q05Var, (m05) objO, lu4Var2, o9Var4, z83Var, z83Var2, z83Var3, z83Var4, ra3Var, (i3 & 8078) | 115040256);
            o9Var3 = o9Var4;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new t05(q05Var, str, lu4Var, o9Var3, z83Var, z83Var2, z83Var3, z83Var4, z83Var5, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [d06, p00] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [ma3] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Integer] */
    public static final List c(mv6 mv6Var, Integer num, int i, Integer num2) {
        int iE;
        int iS;
        yx4 yx4Var;
        if (mv6Var.w || mv6Var.p() == 0) {
            return kr2.U;
        }
        ?? d06Var = new d06(mv6Var);
        if (num2 != null) {
            iE = num2.intValue();
        } else {
            iE = mv6Var.v;
            if (iE < 0) {
                iE = mv6Var.E(mv6Var.b, i);
            }
        }
        if (num == 0) {
            int iN = mv6Var.i - mv6Var.N(mv6Var.b, mv6Var.r(i));
            lx4 lx4Var = mv6Var.s;
            num = Integer.valueOf(iN + ((lx4Var == null || (yx4Var = (yx4) lx4Var.b(i)) == null) ? 0 : yx4Var.b));
        }
        int iR = mv6Var.r(i) * 5;
        int[] iArr = mv6Var.b;
        if (iR < iArr.length) {
            iS = mv6Var.s(i);
        } else {
            int iE2 = iE >= 0 ? mv6Var.E(iArr, iE) : iE;
            iS = mv6Var.s(iE);
            int i2 = iE;
            iE = iE2;
            i = i2;
        }
        while (i >= 0) {
            d06Var.z(iS, (mv6Var.b[(mv6Var.r(i) * 5) + 1] & 536870912) != 0 ? mv6Var.t(i) : wk1.a, mv6Var.O(i), num);
            num = mv6Var.b(i);
            if (iE >= 0) {
                int iE3 = mv6Var.E(mv6Var.b, iE);
                iS = mv6Var.s(iE);
                int i3 = iE;
                iE = iE3;
                i = i3;
            } else {
                i = iE;
            }
        }
        return (ArrayList) d06Var.b;
    }

    public static final Integer d(iv6 iv6Var, dl1 dl1Var, int i, int i2) {
        Integer numD;
        int[] iArr = iv6Var.b;
        while (true) {
            if (i >= i2) {
                return null;
            }
            int i3 = iArr[(i * 5) + 3] + i;
            if (iv6Var.j(i) && iv6Var.i(i) == 206 && oz3.d(iv6Var.p(iArr, i), al1.e)) {
                Object objH = iv6Var.h(i, 0);
                va3 va3Var = objH instanceof va3 ? (va3) objH : null;
                c36 c36Var = va3Var != null ? va3Var.a : null;
                oa3 oa3Var = c36Var instanceof oa3 ? (oa3) c36Var : null;
                if (oa3Var != null && oa3Var.U == dl1Var) {
                    return Integer.valueOf(i);
                }
            }
            if (iv6Var.d(i) && (numD = d(iv6Var, dl1Var, i + 1, i3)) != null) {
                return Integer.valueOf(numD.intValue());
            }
            i = i3;
        }
    }

    public static final kt3 e() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("AutoMirrored.Outlined.VolumeUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(3.0f, 9.0f);
        bj5Var.o(6.0f);
        bj5Var.g(4.0f);
        bj5Var.i(5.0f, 5.0f);
        bj5Var.h(12.0f, 4.0f);
        hi0.A(bj5Var, 7.0f, 9.0f, 3.0f, 9.0f);
        bj5Var.j(10.0f, 8.83f);
        bj5Var.o(6.34f);
        bj5Var.h(7.83f, 13.0f);
        kq5.B(bj5Var, 5.0f, 13.0f, -2.0f, 2.83f);
        hi0.z(bj5Var, 10.0f, 8.83f, 16.5f, 12.0f);
        bj5Var.e(0.0f, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
        bj5Var.o(8.05f);
        bj5Var.e(1.48f, -0.73f, 2.5f, -2.25f, 2.5f, -4.02f);
        kq5.u(bj5Var, 14.0f, 3.23f, 2.06f);
        bj5Var.e(2.89f, 0.86f, 5.0f, 3.54f, 5.0f, 6.71f);
        bj5Var.m(-2.11f, 5.85f, -5.0f, 6.71f);
        bj5Var.o(2.06f);
        bj5Var.e(4.01f, -0.91f, 7.0f, -4.49f, 7.0f, -8.77f);
        bj5Var.e(0.0f, -4.28f, -2.99f, -7.86f, -7.0f, -8.77f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [d06, p00] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public static final ArrayList f(iv6 iv6Var, int i, Integer num) {
        ?? d06Var = new d06(iv6Var);
        i = iv6Var.q(i);
        ma3 ma3VarA = iv6Var.a(i);
        while (i >= 0) {
            d06Var.z(iv6Var.i(i), iv6Var.k(i) ? iv6Var.p(iv6Var.b, i) : wk1.a, iv6Var.a.j(i), num);
            if (i >= 0) {
                ma3 ma3Var = ma3VarA;
                ma3VarA = iv6Var.a(i);
                i = iv6Var.q(i);
                num = ma3Var;
            } else {
                num = ma3VarA;
            }
        }
        return (ArrayList) d06Var.b;
    }
}

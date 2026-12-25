package defpackage;

import android.app.ActivityManager;
import android.app.admin.DevicePolicyManager;
import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.ContextThemeWrapper;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.model.room.MIRepository;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xu1 implements hx5 {
    public final /* synthetic */ int a;
    public final int b;
    public final Object c;

    public /* synthetic */ xu1(Object obj, int i, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = i;
    }

    @Override // defpackage.ix5
    public final Object get() {
        String name;
        fq2 fq2VarC;
        boolean zContainsKey;
        Object r07Var;
        Object v04Var;
        Map map;
        String string;
        Object cg0Var;
        int i = this.a;
        int i2 = 20;
        int i3 = this.b;
        Object obj = this.c;
        int i4 = 5;
        int i5 = 1;
        int i6 = 0;
        i47 i47Var = null;
        df0Var = null;
        df0Var = null;
        df0 df0Var = null;
        i47Var = null;
        switch (i) {
            case 0:
                yu1 yu1Var = (yu1) obj;
                int i7 = 2;
                int i8 = 26;
                int i9 = 3;
                switch (i3) {
                    case 0:
                        lo8 lo8Var = yu1Var.a;
                        Context context = yu1Var.b.U;
                        yc2 yc2Var = (yc2) yu1Var.o.get();
                        ty1 ty1Var = (ty1) yu1Var.p.get();
                        yc2Var.getClass();
                        ty1Var.getClass();
                        return new p72(context, yc2Var, ty1Var);
                    case 1:
                        k6a k6aVar = yu1Var.c;
                        return new yc2(yu1Var.b.U);
                    case 2:
                        lo8 lo8Var2 = yu1Var.a;
                        return new ty1();
                    case 3:
                        lo8 lo8Var3 = yu1Var.a;
                        gr1 gr1Var = (gr1) yu1Var.r.get();
                        p72 p72Var = (p72) yu1Var.q.get();
                        sy1 sy1Var = (sy1) yu1Var.s.get();
                        gr1Var.getClass();
                        p72Var.getClass();
                        sy1Var.getClass();
                        return new h72(gr1Var, q72.c(p72Var.a), sy1Var);
                    case 4:
                        return l69.a(e69.h(e7a.a(), af2.a));
                    case 5:
                        lo8 lo8Var4 = yu1Var.a;
                        p72 p72Var2 = (p72) yu1Var.q.get();
                        ty1 ty1Var2 = (ty1) yu1Var.p.get();
                        p72Var2.getClass();
                        ty1Var2.getClass();
                        return new sy1(q72.a(p72Var2.a), ty1Var2);
                    case 6:
                        z09 z09Var = yu1Var.d;
                        Context context2 = yu1Var.b.U;
                        if (r27.G("the_database.db")) {
                            ev2.o("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
                            return null;
                        }
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        o83 o83Var = new o83(21);
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                        ArrayList arrayList3 = new ArrayList();
                        pb1 pb1VarA = m26.a(MIRepository.class);
                        int i10 = 16;
                        rr4[] rr4VarArr = {MIRepository.l, MIRepository.m, MIRepository.n, MIRepository.o, MIRepository.p, MIRepository.q, MIRepository.r, MIRepository.s, MIRepository.t, MIRepository.u, MIRepository.v, MIRepository.w, MIRepository.x, MIRepository.y, MIRepository.z, MIRepository.A, MIRepository.B, MIRepository.C, MIRepository.D, MIRepository.E, MIRepository.F, MIRepository.G, MIRepository.H, MIRepository.I, MIRepository.J, MIRepository.K, MIRepository.L, MIRepository.M, MIRepository.N, MIRepository.O, MIRepository.P, MIRepository.Q, MIRepository.R, MIRepository.S, MIRepository.T, MIRepository.U, MIRepository.V, MIRepository.W, MIRepository.X, MIRepository.Y, MIRepository.Z, MIRepository.a0, MIRepository.b0, MIRepository.d0, MIRepository.c0};
                        for (int i11 = 0; i11 < 45; i11++) {
                            rr4 rr4Var = rr4VarArr[i11];
                            linkedHashSet2.add(Integer.valueOf(rr4Var.a));
                            linkedHashSet2.add(Integer.valueOf(rr4Var.b));
                        }
                        for (rr4 rr4Var2 : (rr4[]) Arrays.copyOf(rr4VarArr, 45)) {
                            o83Var.o(rr4Var2);
                        }
                        if (!linkedHashSet2.isEmpty()) {
                            Iterator it = linkedHashSet2.iterator();
                            while (it.hasNext()) {
                                int iIntValue = ((Number) it.next()).intValue();
                                if (linkedHashSet.contains(Integer.valueOf(iIntValue))) {
                                    ev2.g(kq5.n("Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: ", iIntValue));
                                    return null;
                                }
                            }
                        }
                        sv4 sv4Var = new sv4(i10);
                        Object systemService = context2.getSystemService("activity");
                        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                        b86 b86Var = (activityManager == null || activityManager.isLowRamDevice()) ? b86.U : b86.V;
                        gs gsVar = hs.d;
                        e82 e82Var = new e82(context2, "the_database.db", sv4Var, o83Var, arrayList, false, b86Var, gsVar, gsVar, null, false, true, linkedHashSet, null, null, null, arrayList2, arrayList3, true, null, null);
                        Class clsB = a7a.b(pb1VarA);
                        Package r0 = clsB.getPackage();
                        if (r0 == null || (name = r0.getName()) == null) {
                            name = "";
                        }
                        String canonicalName = clsB.getCanonicalName();
                        canonicalName.getClass();
                        if (name.length() != 0) {
                            canonicalName = canonicalName.substring(name.length() + 1);
                        }
                        String strReplace = canonicalName.replace('.', '_');
                        strReplace.getClass();
                        String strConcat = strReplace.concat("_Impl");
                        try {
                            Class<?> cls = Class.forName(name.length() == 0 ? strConcat : name + '.' + strConcat, true, clsB.getClassLoader());
                            cls.getClass();
                            c86 c86Var = (c86) cls.getDeclaredConstructor(null).newInstance(null);
                            c86Var.getClass();
                            c86Var.k = true;
                            try {
                                fq2VarC = c86Var.c();
                                fq2VarC.getClass();
                            } catch (q45 unused) {
                                fq2VarC = null;
                            }
                            if (fq2VarC == null) {
                                new kz2(e82Var, new sn5(c86Var), new mn(2, c86Var, d86.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1, 0, 6));
                                throw null;
                            }
                            c86Var.e = new kz2(e82Var, fq2VarC, new mn(2, c86Var, d86.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1, 0, 7));
                            c86Var.f = c86Var.b();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Set setF = c86Var.f();
                            List list = e82Var.n;
                            int size = list.size();
                            boolean[] zArr = new boolean[size];
                            Iterator it2 = setF.iterator();
                            while (true) {
                                int i12 = -1;
                                if (!it2.hasNext()) {
                                    int size2 = list.size() - 1;
                                    if (size2 >= 0) {
                                        while (true) {
                                            int i13 = size2 - 1;
                                            if (size2 >= size || !zArr[size2]) {
                                                ev2.o("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                                                return null;
                                            }
                                            if (i13 >= 0) {
                                                size2 = i13;
                                            }
                                        }
                                    }
                                    for (rr4 rr4Var3 : c86Var.a(linkedHashMap)) {
                                        int i14 = rr4Var3.a;
                                        int i15 = rr4Var3.b;
                                        o83 o83Var2 = e82Var.d;
                                        LinkedHashMap linkedHashMap2 = (LinkedHashMap) o83Var2.U;
                                        if (linkedHashMap2.containsKey(Integer.valueOf(i14))) {
                                            Map map2 = (Map) linkedHashMap2.get(Integer.valueOf(i14));
                                            if (map2 == null) {
                                                map2 = lr2.U;
                                            }
                                            zContainsKey = map2.containsKey(Integer.valueOf(i15));
                                        } else {
                                            zContainsKey = false;
                                        }
                                        if (!zContainsKey) {
                                            o83Var2.o(rr4Var3);
                                        }
                                    }
                                    LinkedHashMap linkedHashMapG = c86Var.g();
                                    List list2 = e82Var.m;
                                    boolean[] zArr2 = new boolean[list2.size()];
                                    for (Map.Entry entry : linkedHashMapG.entrySet()) {
                                        pb1 pb1Var = (pb1) entry.getKey();
                                        for (pb1 pb1Var2 : (List) entry.getValue()) {
                                            int size3 = list2.size() - 1;
                                            if (size3 >= 0) {
                                                while (true) {
                                                    int i16 = size3 - 1;
                                                    if (pb1Var2.e(list2.get(size3))) {
                                                        zArr2[size3] = true;
                                                    } else if (i16 < 0) {
                                                        size3 = -1;
                                                    } else {
                                                        size3 = i16;
                                                    }
                                                }
                                            } else {
                                                size3 = -1;
                                            }
                                            if (size3 < 0) {
                                                b66.h("A required type converter (", pb1Var2.c(), ") for ", pb1Var.c(), " is missing in the database configuration.");
                                                return null;
                                            }
                                            Object obj2 = list2.get(size3);
                                            pb1Var2.getClass();
                                            obj2.getClass();
                                            c86Var.j.put(pb1Var2, obj2);
                                        }
                                    }
                                    int size4 = list2.size() - 1;
                                    if (size4 >= 0) {
                                        while (true) {
                                            int i17 = size4 - 1;
                                            if (!zArr2[size4]) {
                                                throw new IllegalArgumentException("Unexpected type converter " + list2.get(size4) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                                            }
                                            if (i17 >= 0) {
                                                size4 = i17;
                                            }
                                        }
                                    }
                                    c86Var.c = e82Var.h;
                                    c86Var.d = new ho(e82Var.i);
                                    Executor executor = c86Var.c;
                                    if (executor == null) {
                                        oz3.i("internalQueryExecutor");
                                        throw null;
                                    }
                                    lc0 lc0VarA = l69.a(e69.h(jv9.b(executor), e7a.a()));
                                    c86Var.a = lc0VarA;
                                    xq1 xq1Var = lc0VarA.V;
                                    ho hoVar = c86Var.d;
                                    if (hoVar == null) {
                                        oz3.i("internalTransactionExecutor");
                                        throw null;
                                    }
                                    c86Var.b = xq1Var.F(jv9.b(hoVar));
                                    c86Var.h = e82Var.f;
                                    kz2 kz2Var = c86Var.e;
                                    if (kz2Var == null) {
                                        oz3.i("connectionManager");
                                        throw null;
                                    }
                                    i47 i47VarG = (i47) kz2Var.h;
                                    if (i47VarG == null) {
                                        i47VarG = null;
                                    } else {
                                        while (!(i47VarG instanceof qr5)) {
                                            if (i47VarG instanceof rb2) {
                                                i47VarG = ((rb2) i47VarG).g();
                                            } else {
                                                i47VarG = null;
                                            }
                                        }
                                    }
                                    kz2 kz2Var2 = c86Var.e;
                                    if (kz2Var2 == null) {
                                        oz3.i("connectionManager");
                                        throw null;
                                    }
                                    i47 i47VarG2 = (i47) kz2Var2.h;
                                    if (i47VarG2 != null) {
                                        while (!(i47VarG2 instanceof lv)) {
                                            if (i47VarG2 instanceof rb2) {
                                                i47VarG2 = ((rb2) i47VarG2).g();
                                            }
                                        }
                                        i47Var = i47VarG2;
                                    }
                                    return (MIRepository) c86Var;
                                }
                                pb1 pb1Var3 = (pb1) it2.next();
                                int size5 = list.size() - 1;
                                if (size5 >= 0) {
                                    while (true) {
                                        int i18 = size5 - 1;
                                        if (pb1Var3.e(list.get(size5))) {
                                            zArr[size5] = true;
                                            i12 = size5;
                                        } else if (i18 >= 0) {
                                            size5 = i18;
                                        }
                                    }
                                }
                                if (i12 < 0) {
                                    b66.m("A required auto migration spec (", pb1Var3.c(), ") is missing in the database configuration.");
                                    return null;
                                }
                                linkedHashMap.put(pb1Var3, list.get(i12));
                            }
                        } catch (ClassNotFoundException e) {
                            throw new RuntimeException("Cannot find implementation for " + clsB.getCanonicalName() + ". " + strConcat + " does not exist. Is Room annotation processor correctly configured?", e);
                        } catch (IllegalAccessException e2) {
                            throw new RuntimeException("Cannot access the constructor " + clsB.getCanonicalName(), e2);
                        } catch (InstantiationException e3) {
                            throw new RuntimeException("Failed to create an instance of " + clsB.getCanonicalName(), e3);
                        }
                        break;
                        break;
                    case 7:
                        return new ir6(yu1Var.b.U);
                    case 8:
                        r07Var = new r07(yu1Var.b.U, (ir6) yu1Var.v.get(), (b52) yu1Var.w.get(), (g32) yu1Var.x.get(), (gr1) yu1Var.r.get());
                        break;
                    case 9:
                        lo8 lo8Var5 = yu1Var.a;
                        p72 p72Var3 = (p72) yu1Var.q.get();
                        ty1 ty1Var3 = (ty1) yu1Var.p.get();
                        p72Var3.getClass();
                        ty1Var3.getClass();
                        return new b52(q72.a(p72Var3.a), ty1Var3);
                    case 10:
                        lo8 lo8Var6 = yu1Var.a;
                        p72 p72Var4 = (p72) yu1Var.q.get();
                        p72Var4.getClass();
                        return new g32(q72.a(p72Var4.a));
                    case 11:
                        return new pj3((ir6) yu1Var.v.get(), (d12) yu1Var.z.get(), (gr1) yu1Var.r.get());
                    case 12:
                        lo8 lo8Var7 = yu1Var.a;
                        p72 p72Var5 = (p72) yu1Var.q.get();
                        ty1 ty1Var4 = (ty1) yu1Var.p.get();
                        p72Var5.getClass();
                        ty1Var4.getClass();
                        return new d12(q72.a(p72Var5.a), ty1Var4);
                    case 13:
                        return new j55(yu1Var.b.U, (MIRepository) yu1Var.u.get());
                    case 14:
                        lo8 lo8Var8 = yu1Var.a;
                        p72 p72Var6 = (p72) yu1Var.q.get();
                        ty1 ty1Var5 = (ty1) yu1Var.p.get();
                        p72Var6.getClass();
                        ty1Var5.getClass();
                        return new v22(q72.a(p72Var6.a), ty1Var5);
                    case 15:
                        z09 z09Var2 = yu1Var.e;
                        return new es(yu1Var.b.U);
                    case 16:
                        cn2 cn2Var = yu1Var.f;
                        return new sd6(yu1Var.b.U);
                    case 17:
                        fa6 fa6Var = yu1Var.g;
                        return new dk5();
                    case 18:
                        fa6 fa6Var2 = yu1Var.h;
                        Context context3 = yu1Var.b.U;
                        gr1 gr1Var2 = (gr1) yu1Var.r.get();
                        bm1 bm1Var = (bm1) yu1Var.G.get();
                        MIRepository mIRepository = (MIRepository) yu1Var.u.get();
                        gr1Var2.getClass();
                        bm1Var.getClass();
                        mIRepository.getClass();
                        return new fh1(context3, gr1Var2, bm1Var, mIRepository);
                    case 19:
                        tm9 tm9Var = yu1Var.i;
                        return new bm1(yu1Var.b.U);
                    case 20:
                        lo8 lo8Var9 = yu1Var.a;
                        p72 p72Var7 = (p72) yu1Var.q.get();
                        ty1 ty1Var6 = (ty1) yu1Var.p.get();
                        p72Var7.getClass();
                        ty1Var6.getClass();
                        return new s62(q72.b(p72Var7.a), ty1Var6);
                    case 21:
                        ro3 ro3Var = yu1Var.j;
                        Context context4 = yu1Var.b.U;
                        gr1 gr1Var3 = (gr1) yu1Var.r.get();
                        bm1 bm1Var2 = (bm1) yu1Var.G.get();
                        yc2 yc2Var2 = (yc2) yu1Var.o.get();
                        c82 c82Var = (c82) yu1Var.J.get();
                        b52 b52Var = (b52) yu1Var.w.get();
                        sy1 sy1Var2 = (sy1) yu1Var.s.get();
                        v22 v22Var = (v22) yu1Var.C.get();
                        gr1Var3.getClass();
                        bm1Var2.getClass();
                        yc2Var2.getClass();
                        c82Var.getClass();
                        b52Var.getClass();
                        sy1Var2.getClass();
                        v22Var.getClass();
                        r07Var = new be6(context4, gr1Var3, bm1Var2, yc2Var2, c82Var, b52Var, sy1Var2, v22Var);
                        break;
                    case 22:
                        lo8 lo8Var10 = yu1Var.a;
                        p72 p72Var8 = (p72) yu1Var.q.get();
                        p72Var8.getClass();
                        return new c82(q72.d(p72Var8.a));
                    case 23:
                        sv4 sv4Var2 = yu1Var.k;
                        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(new ContextThemeWrapper(yu1Var.b.U, R.style.WidgetHostTheme));
                        xi9.c(appWidgetManager);
                        return appWidgetManager;
                    case 24:
                        sv4 sv4Var3 = yu1Var.k;
                        Context context5 = yu1Var.b.U;
                        float f = gn1.a;
                        return new AppWidgetHost(context5, 102);
                    case 25:
                        lo8 lo8Var11 = yu1Var.l;
                        yx3 yx3Var = (yx3) yu1Var.O.get();
                        dy3 dy3Var = (dy3) yu1Var.P.get();
                        n72 n72Var = (n72) yu1Var.Q.get();
                        yx3Var.getClass();
                        dy3Var.getClass();
                        n72Var.getClass();
                        return new fy3(yx3Var, dy3Var, n72Var);
                    case 26:
                        lo8 lo8Var12 = yu1Var.l;
                        cn3 cn3Var = (cn3) yu1Var.N.get();
                        cn3Var.getClass();
                        return new yx3(cn3Var);
                    case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                        fn3 fn3Var = new fn3();
                        fn3Var.d = new s61(i8, fn3Var.d, new i35(i6));
                        fn3Var.a(uo1.e, new i35(i5));
                        i35 i35Var = new i35(i7);
                        eg4 eg4Var = aa2.a;
                        fn3Var.a(z92.b, new ip1(i9, i35Var));
                        z83 z83Var = fn3Var.d;
                        z83Var.getClass();
                        aa5 aa5Var = new aa5();
                        aa5Var.a = new p75(i9);
                        aa5Var.b = 10;
                        z83Var.n(aa5Var);
                        return new cn3(new ea5(aa5Var), fn3Var);
                    case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                        lo8 lo8Var13 = yu1Var.l;
                        return new dy3(yu1Var.b.U);
                    case 29:
                        lo8 lo8Var14 = yu1Var.a;
                        p72 p72Var9 = (p72) yu1Var.q.get();
                        p72Var9.getClass();
                        return new n72(q72.a(p72Var9.a));
                    case 30:
                        tm9 tm9Var2 = yu1Var.m;
                        Context context6 = yu1Var.b.U;
                        g32 g32Var = (g32) yu1Var.x.get();
                        h72 h72Var = (h72) yu1Var.t.get();
                        g32Var.getClass();
                        h72Var.getClass();
                        return new x30(context6, g32Var, h72Var);
                    case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                        return new bn6(yu1Var.b.U, (MIRepository) yu1Var.u.get());
                    case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                        return new pw5();
                    case 33:
                        gr1 gr1Var4 = (gr1) yu1Var.r.get();
                        gr1Var4.getClass();
                        return new vd1(gr1Var4);
                    case 34:
                        gr1 gr1Var5 = (gr1) yu1Var.r.get();
                        gr1Var5.getClass();
                        return new ce0(gr1Var5);
                    case 35:
                        return new f85();
                    case 36:
                        return new bo6(yu1Var.b.U, (ir6) yu1Var.v.get(), (b52) yu1Var.w.get(), (g32) yu1Var.x.get(), (r07) yu1Var.y.get());
                    default:
                        throw new AssertionError(i3);
                }
                return r07Var;
            default:
                gv1 gv1Var = (gv1) obj;
                switch (i3) {
                    case 0:
                        return new hj0((t04) gv1Var.d.get());
                    case 1:
                        v04Var = new v04(null);
                        return v04Var;
                    case 2:
                        return new oh0((hg0) gv1Var.w.get());
                    case 3:
                        yi0 yi0Var = (yi0) gv1Var.a.V;
                        xu1 xu1Var = gv1Var.v;
                        Context contextA = gv1Var.a();
                        he7 he7Var = (he7) gv1Var.f.get();
                        hj0 hj0Var = (hj0) gv1Var.e.get();
                        xu1Var.getClass();
                        he7Var.getClass();
                        hj0Var.getClass();
                        i36 i36Var = yi0Var.d;
                        i36Var.getClass();
                        Map map3 = (Map) i36Var.V;
                        try {
                            Trace.beginSection("Initialize defaultCameraBackend");
                            re0 re0Var = (re0) xu1Var.get();
                            Trace.endSection();
                            String str = "CXCP-Camera2";
                            if (map3.containsKey(new gg0(str))) {
                                ev2.p("CameraBackendConfig#cameraBackends should not contain a backend with ", gg0.a("CXCP-Camera2"), ". Use CameraBackendConfig#internalBackend field instead.");
                                return null;
                            }
                            gg0 gg0Var = new gg0(str);
                            ij0 ij0Var = new ij0(re0Var);
                            if (map3.isEmpty()) {
                                Map mapSingletonMap = Collections.singletonMap(gg0Var, ij0Var);
                                mapSingletonMap.getClass();
                                map = mapSingletonMap;
                            } else {
                                LinkedHashMap linkedHashMap3 = new LinkedHashMap(map3);
                                linkedHashMap3.put(gg0Var, ij0Var);
                                map = linkedHashMap3;
                            }
                            if (map.containsKey(new gg0(str))) {
                                return new hg0("CXCP-Camera2", map, contextA, he7Var, hj0Var);
                            }
                            StringBuilder sb = new StringBuilder("Failed to find ");
                            sb.append((Object) gg0.a("CXCP-Camera2"));
                            ev2.l(sb, " in the list of available CameraPipe backends! Available values are ", map.keySet());
                            return null;
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    case 4:
                        v04Var = new re0((he7) gv1Var.f.get(), (wf0) gv1Var.k.get(), (cg0) gv1Var.n.get(), (yx5) gv1Var.u.get(), new i86(i2, gv1Var), gv1Var.a());
                        return v04Var;
                    case 5:
                        op2 op2Var = gv1Var.b;
                        hj0 hj0Var2 = (hj0) gv1Var.e.get();
                        t04 t04Var = (t04) gv1Var.d.get();
                        int i19 = op2Var.e;
                        hj0Var2.getClass();
                        t04Var.getClass();
                        ArrayList arrayList4 = new ArrayList();
                        ((aj0) op2Var.f).getClass();
                        ThreadFactory threadFactory = zh.b;
                        ScheduledExecutorService scheduledExecutorServiceA = zh.a(new wh(i19, zh.b(threadFactory, "CXCP-IO-")), 8);
                        arrayList4.add(scheduledExecutorServiceA);
                        zq1 zq1VarB = jv9.b(scheduledExecutorServiceA);
                        ScheduledExecutorService scheduledExecutorServiceA2 = zh.a(new wh(i19, zh.b(threadFactory, "CXCP-BG-")), op2Var.c);
                        arrayList4.add(scheduledExecutorServiceA2);
                        zq1 zq1VarB2 = jv9.b(scheduledExecutorServiceA2);
                        ScheduledExecutorService scheduledExecutorServiceA3 = zh.a(new wh(op2Var.d, zh.b(threadFactory, "CXCP-")), op2Var.b);
                        arrayList4.add(scheduledExecutorServiceA3);
                        zq1 zq1VarB3 = jv9.b(scheduledExecutorServiceA3);
                        hj0Var2.a(fj0.W, new cx6(i4, arrayList4));
                        yd7 yd7Var = new yd7(op2Var, hj0Var2, i6);
                        yd7 yd7Var2 = new yd7(op2Var, hj0Var2, i5);
                        j26 j26Var = new j26();
                        j26 j26Var2 = new j26();
                        j26Var.U = l69.a(e69.h(new y37(t04Var), zq1VarB3).F(new cr1("CXCP")));
                        j26Var2.U = l69.a(e69.h(new y37(t04Var), new cr1("CXCP-Dispatch")));
                        hj0Var2.a(fj0.V, new yc6(i4, j26Var, j26Var2));
                        return new he7((gr1) j26Var.U, (gr1) j26Var2.U, scheduledExecutorServiceA, zq1VarB, scheduledExecutorServiceA2, zq1VarB2, scheduledExecutorServiceA3, zq1VarB3, yd7Var, yd7Var2);
                    case 6:
                        v04Var = new wf0(gv1Var.g, (he7) gv1Var.f.get(), gv1Var.a(), (PackageManager) gv1Var.h.get(), (zf0) gv1Var.i.get(), gv1Var.j, (hj0) gv1Var.e.get(), (t04) gv1Var.d.get());
                        return v04Var;
                    case 7:
                        Object systemService2 = gv1Var.a().getSystemService("camera");
                        systemService2.getClass();
                        return (CameraManager) systemService2;
                    case 8:
                        PackageManager packageManager = gv1Var.a().getPackageManager();
                        packageManager.getClass();
                        return packageManager;
                    case 9:
                        return new zf0();
                    case 10:
                        Context contextA2 = gv1Var.a();
                        mh0 mh0Var = new mh0();
                        if (Build.VERSION.SDK_INT >= 35) {
                            mh0Var.b = new df0(contextA2);
                        }
                        try {
                            ServiceInfo[] serviceInfoArr = contextA2.getPackageManager().getPackageInfo(contextA2.getPackageName(), 132).services;
                            if (serviceInfoArr != null) {
                                int length = serviceInfoArr.length;
                                String str2 = null;
                                while (i6 < length) {
                                    Bundle bundle = serviceInfoArr[i6].metaData;
                                    if (bundle != null && (string = bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY")) != null) {
                                        if (str2 != null) {
                                            ev2.r("Multiple Play Services CameraDeviceSetupCompat implementations found in the manifest.");
                                            return null;
                                        }
                                        str2 = string;
                                    }
                                    i6++;
                                }
                                if (str2 != null) {
                                    try {
                                        df0Var = (df0) Class.forName(str2).getConstructor(Context.class).newInstance(contextA2);
                                    } catch (Exception e4) {
                                        throw new IllegalStateException("Failed to instantiate Play Services CameraDeviceSetupCompat implementation", e4);
                                    }
                                }
                            }
                            break;
                        } catch (PackageManager.NameNotFoundException unused2) {
                        }
                        mh0Var.a = df0Var;
                        cg0Var = mh0Var;
                        return cg0Var;
                    case 11:
                        Context contextA3 = gv1Var.a();
                        he7 he7Var2 = (he7) gv1Var.f.get();
                        nk5 nk5Var = (nk5) gv1Var.l.get();
                        fw3 fw3Var = ((yi0) gv1Var.a.V).c;
                        xi9.c(fw3Var);
                        cg0Var = new cg0(contextA3, he7Var2, nk5Var, fw3Var, (o77) gv1Var.m.get());
                        return cg0Var;
                    case 12:
                        return new nk5(gv1Var.a());
                    case 13:
                        return new o77();
                    case 14:
                        v04Var = new yx5((nk5) gv1Var.l.get(), (t66) gv1Var.s.get(), (xf0) gv1Var.t.get(), (zf0) gv1Var.i.get(), (he7) gv1Var.f.get());
                        return v04Var;
                    case 15:
                        hx5 hx5Var = gv1Var.g;
                        i86 i86Var = gv1Var.a;
                        fw3 fw3Var2 = new fw3(hx5Var, (he7) gv1Var.f.get());
                        cg0 cg0Var2 = (cg0) gv1Var.n.get();
                        zf0 zf0Var = (zf0) gv1Var.i.get();
                        dg0 dg0Var = (dg0) gv1Var.p.get();
                        o77 o77Var = (o77) gv1Var.m.get();
                        xi0 xi0Var = ((yi0) i86Var.V).e;
                        xi9.c(xi0Var);
                        kk0 kk0Var = new kk0(fw3Var2, cg0Var2, zf0Var, dg0Var, o77Var, xi0Var, (he7) gv1Var.f.get());
                        zf0 zf0Var2 = (zf0) gv1Var.i.get();
                        gh5 gh5Var = new gh5(gv1Var.g, (he7) gv1Var.f.get(), (t04) gv1Var.d.get());
                        o77 o77Var2 = (o77) gv1Var.m.get();
                        ud udVar = (ud) gv1Var.q.get();
                        qu quVar = (qu) gv1Var.r.get();
                        xi0 xi0Var2 = ((yi0) i86Var.V).e;
                        xi9.c(xi0Var2);
                        return new t66(kk0Var, zf0Var2, gh5Var, o77Var2, udVar, quVar, xi0Var2, (he7) gv1Var.f.get());
                    case 16:
                        return new dg0((cg0) gv1Var.n.get(), (h27) gv1Var.o.get());
                    case 17:
                        xi9.c(((yi0) gv1Var.a.V).f);
                        return new h27();
                    case 18:
                        Object systemService3 = gv1Var.a().getSystemService("device_policy");
                        systemService3.getClass();
                        return new ud((DevicePolicyManager) systemService3);
                    case 19:
                        return new qu((he7) gv1Var.f.get(), (hj0) gv1Var.e.get(), (t04) gv1Var.d.get());
                    case 20:
                        return new xf0((he7) gv1Var.f.get(), (dg0) gv1Var.p.get(), (t66) gv1Var.s.get());
                    case 21:
                        gv1Var.a();
                        he7 he7Var3 = (he7) gv1Var.f.get();
                        hg0 hg0Var = (hg0) gv1Var.w.get();
                        he7Var3.getClass();
                        hg0Var.getClass();
                        return new jj0();
                    case 22:
                        return new wk0();
                    case 23:
                        return new xl1();
                    default:
                        throw new AssertionError(i3);
                }
        }
    }
}

package defpackage;

import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.media.session.MediaSessionManager;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import com.pryshedko.mtisland.model.room.MIRepository;
import com.pryshedko.mtisland.service.GlobalActionBarService;
import com.pryshedko.mtisland.service.NotificationService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bb1 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bb1(Object obj, Object obj2, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = obj;
        this.a0 = obj2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) throws Throwable {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ((bb1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 1:
                return ((bb1) v((rp1) obj2, obj)).x(mm7Var);
            case 2:
                ((bb1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 3:
                return ((bb1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 4:
                return ((bb1) v((rp1) obj2, (mz6) obj)).x(mm7Var);
            case 5:
                ((bb1) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 6:
                return ((bb1) v((rp1) obj2, (v9) obj)).x(mm7Var);
            case 7:
                ((bb1) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 8:
                ((bb1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 9:
                ((bb1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 10:
                ((bb1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 11:
                ((bb1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 12:
                ((bb1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 13:
                ((bb1) v((rp1) obj2, (xc3) obj)).x(mm7Var);
                return mm7Var;
            case 14:
                ((bb1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 15:
                ((bb1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 16:
                return ((bb1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 17:
                return ((bb1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 18:
                ((bb1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 19:
                return ((bb1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 20:
                return ((bb1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 21:
                ((bb1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 22:
                ((bb1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 23:
                ((bb1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 24:
                ((bb1) v((rp1) obj2, obj)).x(mm7Var);
                return mm7Var;
            case 25:
                return ((bb1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 26:
                ((bb1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                ((bb1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return ((bb1) v((rp1) obj2, (v9) obj)).x(mm7Var);
            default:
                ((bb1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.a0;
        switch (i) {
            case 0:
                return new bb1((cb1) this.Z, (String) obj2, rp1Var, 0);
            case 1:
                bb1 bb1Var = new bb1((ob0) obj2, rp1Var, 1);
                bb1Var.Z = obj;
                return bb1Var;
            case 2:
                bb1 bb1Var2 = new bb1((xr1) obj2, rp1Var, 2);
                bb1Var2.Z = obj;
                return bb1Var2;
            case 3:
                bb1 bb1Var3 = new bb1((ts1) obj2, rp1Var, 3);
                bb1Var3.Z = obj;
                return bb1Var3;
            case 4:
                bb1 bb1Var4 = new bb1((mz6) obj2, rp1Var, 4);
                bb1Var4.Z = obj;
                return bb1Var4;
            case 5:
                bb1 bb1Var5 = new bb1((d12) obj2, rp1Var, 5);
                bb1Var5.Z = obj;
                return bb1Var5;
            case 6:
                bb1 bb1Var6 = new bb1((xc3) obj2, rp1Var, 6);
                bb1Var6.Z = obj;
                return bb1Var6;
            case 7:
                bb1 bb1Var7 = new bb1((p72) obj2, rp1Var, 7);
                bb1Var7.Z = obj;
                return bb1Var7;
            case 8:
                return new bb1((sl2) this.Z, (List) obj2, rp1Var, 8);
            case 9:
                return new bb1((ln2) this.Z, (xr0) obj2, rp1Var, 9);
            case 10:
                return new bb1((ln2) this.Z, (ur0) obj2, rp1Var, 10);
            case 11:
                return new bb1((ln2) this.Z, (List) obj2, rp1Var, 11);
            case 12:
                return new bb1((qc3) this.Z, (xc3) obj2, rp1Var, 12);
            case 13:
                bb1 bb1Var8 = new bb1((qc3) obj2, rp1Var, 13);
                bb1Var8.Z = obj;
                return bb1Var8;
            case 14:
                return new bb1((j26) this.Z, (String) obj2, rp1Var, 14);
            case 15:
                return new bb1((GlobalActionBarService) this.Z, (String) obj2, rp1Var, 15);
            case 16:
                bb1 bb1Var9 = new bb1((o8) obj2, rp1Var, 16);
                bb1Var9.Z = obj;
                return bb1Var9;
            case 17:
                return new bb1((hj4) this.Z, (List) obj2, rp1Var, 17);
            case 18:
                return new bb1((MediaSessionManager) this.Z, (go4) obj2, rp1Var, 18);
            case 19:
                return new bb1((pp4) this.Z, (String) obj2, rp1Var, 19);
            case 20:
                return new bb1((NotificationService) this.Z, (mw5) obj2, rp1Var, 20);
            case 21:
                return new bb1((m85) this.Z, (String) obj2, rp1Var, 21);
            case 22:
                return new bb1((gf1) this.Z, (zb5) obj2, rp1Var, 22);
            case 23:
                return new bb1((jl5) this.Z, (ie0) obj2, rp1Var, 23);
            case 24:
                bb1 bb1Var10 = new bb1((xo) obj2, rp1Var, 24);
                bb1Var10.Z = obj;
                return bb1Var10;
            case 25:
                bb1 bb1Var11 = new bb1((n93) obj2, rp1Var, 25);
                bb1Var11.Z = obj;
                return bb1Var11;
            case 26:
                return new bb1((wg6) this.Z, (String) obj2, rp1Var, 26);
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return new bb1((Context) this.Z, (hf1) obj2, rp1Var, 27);
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return new bb1((bn6) this.Z, (byte[]) obj2, rp1Var, 28);
            default:
                return new bb1((oy4) this.Z, (Context) obj2, rp1Var, 29);
        }
    }

    /* JADX WARN: Code duplicated, block: B:217:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:245:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:246:0x0601  */
    /* JADX WARN: Code duplicated, block: B:249:0x062b  */
    /* JADX WARN: Code duplicated, block: B:250:0x062d  */
    /* JADX WARN: Code duplicated, block: B:254:0x0636  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v89, types: [java.lang.Comparable] */
    /* JADX WARN: Type inference failed for: r2v50, types: [jl5] */
    /* JADX WARN: Type inference failed for: r4v0, types: [rp1] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r8v24, types: [ie0] */
    @Override // defpackage.u00
    public final Object x(Object obj) throws Throwable {
        Object value;
        mr6 mr6Var;
        mr6 mr6VarA;
        Object value2;
        sc2 sc2Var;
        int i;
        ActivityManager.MemoryInfo memoryInfo;
        ?? r4;
        Object value3;
        Object value4;
        Object value5;
        Object value6;
        ex7 ex7Var;
        int i2;
        qq qqVarA;
        ji0 ji0VarA;
        int i3 = this.Y;
        int i4 = 4;
        int i5 = 3;
        ?? r5 = 0;
        Long l = null;
        String str = null;
        boolean z = false;
        int i6 = 0;
        z = false;
        boolean z2 = false;
        boolean z3 = false;
        int i7 = 1;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.a0;
        switch (i3) {
            case 0:
                fy9.e(obj);
                tz6 tz6Var = ((cb1) this.Z).g;
                ab1 ab1VarA = ab1.a((ab1) tz6Var.getValue(), false, (String) obj2, 1);
                tz6Var.getClass();
                tz6Var.l(null, ab1VarA);
                return mm7Var;
            case 1:
                Object obj3 = this.Z;
                fy9.e(obj);
                return Boolean.valueOf(obj3 != null || ((ob0) obj2).g());
            case 2:
                fy9.e(obj);
                xr1 xr1Var = (xr1) obj2;
                try {
                    ra6 ra6Var = xr1Var.b;
                    MIRepository mIRepository = xr1Var.c;
                    Object objA = ra6Var.a("card_id_argument");
                    if (objA == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    long jLongValue = ((Number) objA).longValue();
                    Object objA2 = ra6Var.a("shortcut_id_argument");
                    if (objA2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    long jLongValue2 = ((Number) objA2).longValue();
                    Boolean bool = (Boolean) ra6Var.a("is_night_argument");
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    t41 t41VarM = mIRepository.m();
                    k21 k21Var = (k21) f89.g(t41VarM.a, true, true, new v5(6, jLongValue, t41VarM));
                    qr6 qr6VarP = mIRepository.p();
                    mr6 mr6Var2 = (mr6) f89.g(qr6VarP.a, true, true, new v5(29, jLongValue2, qr6VarP));
                    tz6 tz6Var2 = xr1Var.g;
                    do {
                        value = tz6Var2.getValue();
                    } while (!tz6Var2.j(value, k21.a(k21Var, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, null, 0L, 0L, null, null, null, null, null, -1, -1, -1, 32767)));
                    tz6 tz6Var3 = xr1Var.f;
                    while (true) {
                        Object value7 = tz6Var3.getValue();
                        mr6 mr6Var3 = (mr6) value7;
                        if (mr6Var2 != null) {
                            mr6 mr6Var4 = mr6Var2;
                            mr6VarA = mr6.a(mr6Var4, 0L, null, null, null, null, null, null, 0, 67108863);
                            mr6Var = mr6Var4;
                        } else {
                            mr6Var = mr6Var2;
                            mr6VarA = mr6.a(mr6Var3, jLongValue, null, null, null, null, null, null, 0, 67108861);
                        }
                        if (tz6Var3.j(value7, mr6VarA)) {
                            tz6 tz6Var4 = xr1Var.h;
                            do {
                                value2 = tz6Var4.getValue();
                                ((y61) value2).getClass();
                            } while (!tz6Var4.j(value2, new y61(zBooleanValue)));
                            return mm7Var;
                        }
                        mr6Var2 = mr6Var;
                    }
                } catch (Throwable unused) {
                }
                break;
            case 3:
                fy9.e(obj);
                gr1 gr1Var = (gr1) this.Z;
                ts1 ts1Var = (ts1) obj2;
                t04 t04Var = (t04) ts1Var.b.getAndSet(null);
                AtomicReference atomicReference = ts1Var.b;
                dz6 dz6VarE = t7a.e(gr1Var, null, null, new ou0(t04Var, ts1Var, (rp1) r5, 20), 3);
                while (!atomicReference.compareAndSet(null, dz6VarE)) {
                    if (atomicReference.get() != null) {
                        return Boolean.valueOf(z3);
                    }
                }
                z3 = true;
                return Boolean.valueOf(z3);
            case 4:
                fy9.e(obj);
                mz6 mz6Var = (mz6) this.Z;
                if ((mz6Var instanceof iv1) && ((iv1) mz6Var).a <= ((iv1) ((mz6) obj2)).a) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 5:
                dy4 dy4Var = (dy4) this.Z;
                fy9.e(obj);
                dy4Var.e(((d12) obj2).b.M0, Boolean.TRUE);
                return mm7Var;
            case 6:
                v9 v9Var = (v9) this.Z;
                fy9.e(obj);
                vy3 vy3VarW = v9Var.w();
                vy3VarW.getClass();
                xc3 xc3Var = (xc3) obj2;
                Iterator it = vy3VarW.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i6 = -1;
                    } else if (((vc3) it.next()).m0() != e58.p(xc3Var.b)) {
                        i6++;
                    }
                }
                if (i6 == -1) {
                    return v9Var;
                }
                u9 u9Var = (u9) v9Var.r();
                u9Var.f(i6, e58.o(xc3Var));
                return u9Var.a();
            case 7:
                dy4 dy4Var2 = (dy4) this.Z;
                fy9.e(obj);
                p72 p72Var = (p72) obj2;
                ty1 ty1Var = p72Var.c;
                dy4Var2.e(ty1Var.e, new Long(System.currentTimeMillis()));
                dy4Var2.e(ty1Var.s, Boolean.TRUE);
                bs5 bs5Var = ty1Var.f;
                for (Object obj4 : p72Var.b.b) {
                    sc2 sc2Var2 = (sc2) obj4;
                    if (sc2Var2.a.equals(Build.MANUFACTURER) && sc2Var2.b.equals(Build.DEVICE)) {
                        r5 = obj4;
                        sc2Var = (sc2) r5;
                        if (sc2Var != null) {
                            i = sc2Var.i;
                        } else {
                            i = 255;
                        }
                        hi0.s(i, dy4Var2, bs5Var);
                        bs5 bs5Var2 = ty1Var.n;
                        Context context = p72Var.a;
                        i07 i07Var = xq7.a;
                        Object systemService = context.getSystemService("activity");
                        systemService.getClass();
                        ActivityManager activityManager = (ActivityManager) systemService;
                        memoryInfo = new ActivityManager.MemoryInfo();
                        activityManager.getMemoryInfo(memoryInfo);
                        if (memoryInfo.totalMem / 1048576 < 4096) {
                            r4 = true;
                        } else {
                            r4 = false;
                        }
                        dy4Var2.e(bs5Var2, Boolean.valueOf(!activityManager.isLowRamDevice() || r4 == true));
                        hi0.s(1, dy4Var2, ty1Var.Q0);
                        return mm7Var;
                    }
                }
                sc2Var = (sc2) r5;
                if (sc2Var != null) {
                    i = sc2Var.i;
                } else {
                    i = 255;
                }
                hi0.s(i, dy4Var2, bs5Var);
                bs5 bs5Var3 = ty1Var.n;
                Context context2 = p72Var.a;
                i07 i07Var2 = xq7.a;
                Object systemService2 = context2.getSystemService("activity");
                systemService2.getClass();
                ActivityManager activityManager2 = (ActivityManager) systemService2;
                memoryInfo = new ActivityManager.MemoryInfo();
                activityManager2.getMemoryInfo(memoryInfo);
                if (memoryInfo.totalMem / 1048576 < 4096) {
                    r4 = true;
                } else {
                    r4 = false;
                }
                dy4Var2.e(bs5Var3, Boolean.valueOf(!activityManager2.isLowRamDevice() || r4 == true));
                hi0.s(1, dy4Var2, ty1Var.Q0);
                return mm7Var;
            case 8:
                fy9.e(obj);
                t41 t41VarM2 = ((sl2) this.Z).b.m();
                List list = (List) obj2;
                t41VarM2.getClass();
                list.getClass();
                f89.g(t41VarM2.a, false, true, new n(27, t41VarM2, list));
                return mm7Var;
            case 9:
                fy9.e(obj);
                tz6 tz6Var5 = ((ln2) this.Z).j;
                xr0 xr0Var = (xr0) obj2;
                do {
                    value3 = tz6Var5.getValue();
                } while (!tz6Var5.j(value3, nv2.a((nv2) value3, null, null, null, null, 0L, 0L, 0L, 0L, false, false, false, false, 0, 0, null, null, xr0Var, null, 0L, 0L, false, false, null, null, 1072693247)));
                return mm7Var;
            case 10:
                fy9.e(obj);
                tz6 tz6Var6 = ((ln2) this.Z).j;
                ur0 ur0Var = (ur0) obj2;
                do {
                    value4 = tz6Var6.getValue();
                } while (!tz6Var6.j(value4, nv2.a((nv2) value4, null, null, null, null, 0L, 0L, 0L, 0L, false, false, false, false, 0, 0, null, null, null, ur0Var, 0L, 0L, false, false, null, null, 1071644671)));
                return mm7Var;
            case 11:
                fy9.e(obj);
                tz6 tz6Var7 = ((ln2) this.Z).l;
                List list2 = (List) obj2;
                do {
                    value5 = tz6Var7.getValue();
                } while (!tz6Var7.j(value5, list2));
                return mm7Var;
            case 12:
                fy9.e(obj);
                qc3 qc3Var = (qc3) this.Z;
                ex7 ex7VarB = qc3Var.d.b(((xc3) obj2).i);
                tz6 tz6Var8 = qc3Var.f;
                do {
                    value6 = tz6Var8.getValue();
                    ex7Var = (ex7) value6;
                    if (!oz3.d(ex7Var != null ? ex7Var.a : null, ex7VarB != null ? ex7VarB.a : null)) {
                        ex7Var = ex7VarB;
                    } else if (!oz3.d(ex7Var != null ? ex7Var.b : null, ex7VarB != null ? ex7VarB.b : null)) {
                        ex7Var = ex7VarB;
                    } else if (!oz3.d(ex7Var != null ? Boolean.valueOf(ex7Var.j) : null, ex7VarB != null ? Boolean.valueOf(ex7VarB.j) : null)) {
                        ex7Var = ex7VarB;
                    } else if (!oz3.d(ex7Var != null ? Boolean.valueOf(ex7Var.i) : null, ex7VarB != null ? Boolean.valueOf(ex7VarB.i) : null)) {
                        ex7Var = ex7VarB;
                    } else if (!oz3.d(ex7Var != null ? Integer.valueOf(ex7Var.f) : null, ex7VarB != null ? Integer.valueOf(ex7VarB.f) : null)) {
                        ex7Var = ex7VarB;
                    } else if (!oz3.d(ex7Var != null ? Integer.valueOf(ex7Var.e) : null, ex7VarB != null ? Integer.valueOf(ex7VarB.e) : null)) {
                        ex7Var = ex7VarB;
                    } else if (!oz3.d(ex7Var != null ? Integer.valueOf(ex7Var.h) : null, ex7VarB != null ? Integer.valueOf(ex7VarB.h) : null)) {
                        ex7Var = ex7VarB;
                    } else if (!oz3.d(ex7Var != null ? Integer.valueOf(ex7Var.g) : null, ex7VarB != null ? Integer.valueOf(ex7VarB.g) : null)) {
                        ex7Var = ex7VarB;
                    }
                } while (!tz6Var8.j(value6, ex7Var));
                return mm7Var;
            case 13:
                xc3 xc3Var2 = (xc3) this.Z;
                fy9.e(obj);
                qc3 qc3Var2 = (qc3) obj2;
                xq7.I(qc3Var2, new bb1(qc3Var2, xc3Var2, r5, 12));
                return mm7Var;
            case 14:
                fy9.e(obj);
                ((oy4) ((j26) this.Z).U).setValue((String) obj2);
                return mm7Var;
            case 15:
                fy9.e(obj);
                qx0 qx0VarF = ((GlobalActionBarService) this.Z).f();
                qx0VarF.n(new tu0(qx0VarF, (String) obj2, r5, z ? 1 : 0));
                return mm7Var;
            case 16:
                gr1 gr1Var2 = (gr1) this.Z;
                fy9.e(obj);
                xq1 xq1VarG = gr1Var2.g();
                o8 o8Var = (o8) obj2;
                try {
                    fe7 fe7Var = new fe7();
                    fe7Var.c0 = u6a.f(u6a.e(xq1VarG), true, fe7Var);
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = fe7.d0;
                    try {
                        do {
                            i2 = atomicIntegerFieldUpdater.get(fe7Var);
                            if (i2 != 0) {
                                if (i2 != 2 && i2 != 3) {
                                    fe7.u(i2);
                                    throw null;
                                }
                            }
                            return o8Var.c();
                        } while (!atomicIntegerFieldUpdater.compareAndSet(fe7Var, i2, 0));
                        return o8Var.c();
                    } finally {
                        fe7Var.t();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 17:
                fy9.e(obj);
                im6 im6Var = new im6();
                Iterator it2 = ((List) obj2).iterator();
                while (it2.hasNext()) {
                    im6Var.a(((to7) it2.next()).o);
                }
                return Boolean.valueOf(((Number) im6Var.b().g.a().getUpper()).intValue() > 30);
            case 18:
                fy9.e(obj);
                try {
                    ((MediaSessionManager) this.Z).removeOnActiveSessionsChangedListener((go4) obj2);
                    break;
                } catch (Exception unused2) {
                }
                return mm7Var;
            case 19:
                fy9.e(obj);
                pp4 pp4Var = (pp4) this.Z;
                ContentResolver contentResolver = pp4Var.a.getContentResolver();
                contentResolver.getClass();
                Uri uri = Uri.parse((String) obj2);
                uri.getClass();
                return a6a.a(contentResolver, uri, pp4Var.c * 4, true);
            case 20:
                String str2 = ((mw5) obj2).b;
                fy9.e(obj);
                NotificationService notificationService = (NotificationService) this.Z;
                qq qqVar = notificationService.v0;
                if (oz3.d(qqVar != null ? qqVar.a : null, str2)) {
                    qqVarA = notificationService.v0;
                } else {
                    es esVar = notificationService.d0;
                    if (esVar == null) {
                        oz3.i("appsUtil");
                        throw null;
                    }
                    qqVarA = esVar.a(str2);
                    notificationService.v0 = qqVarA;
                }
                ch5 ch5Var = notificationService.w0;
                if (oz3.d(ch5Var != null ? (String) ch5Var.U : null, str2)) {
                    ch5 ch5Var2 = notificationService.w0;
                    if (ch5Var2 != null) {
                        str = (String) ch5Var2.V;
                    }
                } else {
                    es esVar2 = notificationService.d0;
                    if (esVar2 == null) {
                        oz3.i("appsUtil");
                        throw null;
                    }
                    str2.getClass();
                    oq3 oq3Var = (oq3) ((Map) esVar2.e.U.getValue()).get(str2);
                    str = oq3Var != null ? oq3Var.a : "";
                    notificationService.w0 = new ch5(str2, str);
                }
                return new ch5(qqVarA, str != null ? str : "");
            case 21:
                fy9.e(obj);
                y65 y65VarO = ((m85) this.Z).f.o();
                y65VarO.getClass();
                f89.g(y65VarO.a, false, true, new m5((String) obj2, 28));
                return mm7Var;
            case 22:
                zb5 zb5Var = (zb5) obj2;
                fy9.e(obj);
                gf1 gf1Var = (gf1) this.Z;
                long jMax = gf1Var.a;
                if (jMax < 1000000) {
                    Iterator it3 = ((pg1) zb5Var.b.k.getValue()).f.iterator();
                    if (it3.hasNext()) {
                        Long l2 = new Long(((gf1) it3.next()).a);
                        while (true) {
                            l = l2;
                            while (true) {
                                if (it3.hasNext()) {
                                    l2 = new Long(((gf1) it3.next()).a);
                                    if (l.compareTo(l2) < 0) {
                                    }
                                }
                            }
                        }
                    }
                    jMax = Math.max(l != null ? l.longValue() : 0L, 999999L) + 1;
                }
                long j = jMax;
                iq7 iq7VarR = zb5Var.c.r();
                gf1 gf1VarA = gf1.a(gf1Var, j, 0, null, 6);
                iq7VarR.getClass();
                f89.g(iq7VarR.a, false, true, new yj7(i4, iq7VarR, gf1VarA));
                return mm7Var;
            case 23:
                ?? r8 = (ie0) obj2;
                ?? r2 = (jl5) this.Z;
                fy9.e(obj);
                try {
                    String[] cameraIdList = r2.d0.getCameraIdList();
                    cameraIdList.getClass();
                    ArrayList arrayList = new ArrayList();
                    for (String str3 : cameraIdList) {
                        try {
                            str3.getClass();
                            ji0VarA = z9a.a(str3, null, null);
                        } catch (IllegalArgumentException e2) {
                            Log.w("PipePresenceSrc", "Could not create CameraIdentifier for system ID: " + str3, e2);
                            ji0VarA = null;
                        }
                        if (ji0VarA != null) {
                            arrayList.add(ji0VarA);
                        }
                        break;
                    }
                    Log.d("PipePresenceSrc", "[FetchData] Refreshed camera list from hardware: " + arrayList);
                    r2.d(arrayList, null);
                    r8.a(arrayList);
                    break;
                } catch (Exception e3) {
                    Log.e("PipePresenceSrc", "[FetchData] Failed to refresh camera list from hardware.", e3);
                    r2.d(null, e3);
                    r8.c(e3);
                }
                return mm7Var;
            case 24:
                fy9.e(obj);
                Object obj5 = this.Z;
                xo xoVar = (xo) obj2;
                rs rsVar = (rs) xoVar.f;
                rsVar.addLast(obj5);
                o90 o90Var = (o90) xoVar.e;
                for (Object objQ = o90Var.q(); !(objQ instanceof b91); objQ = o90Var.q()) {
                    c91.c(objQ);
                    rsVar.addLast(objQ);
                }
                Log.d("CXCP", "PruningProcessingQueue: Pruning " + rsVar);
                ((z83) xoVar.a).n(rsVar);
                return mm7Var;
            case 25:
                fy9.e(obj);
                vq1 vq1VarQ = ((gr1) this.Z).g().Q(sv4.W);
                vq1VarQ.getClass();
                zq1 zq1Var = (zq1) vq1VarQ;
                ei1 ei1Var = new ei1();
                t7a.d(me3.U, zq1Var, jr1.X, new zx5(ei1Var, (n93) obj2, r5, 5));
                while (!ei1Var.Z()) {
                    try {
                        return t7a.f(zq1Var, new ue0(ei1Var, r5, i7));
                    } catch (InterruptedException unused3) {
                    }
                }
                return ei1Var.K();
            case 26:
                fy9.e(obj);
                tz6 tz6Var9 = ((wg6) this.Z).e;
                vg6 vg6VarA = vg6.a((vg6) tz6Var9.getValue(), false, (String) obj2, 1);
                tz6Var9.getClass();
                tz6Var9.l(null, vg6VarA);
                return mm7Var;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                fy9.e(obj);
                Context context3 = (Context) this.Z;
                context3.getClass();
                Context applicationContext = context3.getApplicationContext();
                applicationContext.getClass();
                MIRepository mIRepository2 = (MIRepository) ((yu1) ((hh5) ys9.b(applicationContext, hh5.class))).u.get();
                iq7 iq7VarR2 = mIRepository2.r();
                long j2 = ((hf1) obj2).a;
                f89.g(iq7VarR2.a, false, true, new pr6(i5, j2));
                f89.g(mIRepository2.m().a, false, true, new v5(11, j2));
                return mm7Var;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                fy9.e(obj);
                bn6 bn6Var = (bn6) this.Z;
                v9 v9VarZ = v9.z((byte[]) obj2);
                v9VarZ.getClass();
                fa6 fa6Var = bn6.c;
                bn6Var.getClass();
                u9 u9Var2 = (u9) v9VarZ.r();
                vy3 vy3VarW2 = v9VarZ.w();
                vy3VarW2.getClass();
                int i8 = 0;
                for (Object obj6 : vy3VarW2) {
                    int i9 = i8 + 1;
                    if (i8 < 0) {
                        qz8.q();
                        throw null;
                    }
                    vc3 vc3Var = (vc3) obj6;
                    if (vc3Var.o0() != 0) {
                        uc3 uc3Var = (uc3) vc3Var.r();
                        uc3Var.f(false);
                        uc3Var.c();
                        vc3.y(0, (vc3) uc3Var.V);
                        uc3Var.c();
                        vc3.O(0, (vc3) uc3Var.V);
                        u9Var2.f(i8, (vc3) uc3Var.a());
                    }
                    i8 = i9;
                }
                return (v9) u9Var2.a();
            default:
                fy9.e(obj);
                ((oy4) this.Z).setValue(Boolean.valueOf(!xq7.G((Context) obj2)));
                return mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bb1(Object obj, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = obj;
    }
}

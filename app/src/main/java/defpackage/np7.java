package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class np7 {
    public final vp7 a;
    public final y87 b;
    public final Object c;
    public ei1 d;
    public final lu e;
    public final rs f;
    public boolean g;
    public final LinkedHashMap h;
    public final LinkedHashMap i;
    public final LinkedHashSet j;
    public final LinkedHashSet k;
    public c56 l;
    public p8 m;
    public q8 n;
    public cy o;
    public final jp7 p;
    public final lu q;

    public np7(vp7 vp7Var, y87 y87Var) {
        vp7Var.getClass();
        this.a = vp7Var;
        this.b = y87Var;
        this.c = new Object();
        this.e = f4a.b(0);
        this.f = new rs();
        this.h = new LinkedHashMap();
        this.i = new LinkedHashMap();
        this.j = new LinkedHashSet();
        this.k = new LinkedHashSet();
        this.p = new jp7(this);
        this.q = f4a.b(0);
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0145  */
    /* JADX WARN: Code duplicated, block: B:75:0x015f A[Catch: all -> 0x0168, TRY_LEAVE, TryCatch #5 {, blocks: (B:73:0x015b, B:75:0x015f), top: B:96:0x015b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:96:0x015b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x0145, please report this as an issue */
    public final Object a(sp1 sp1Var) {
        lp7 lp7Var;
        j26 j26Var;
        m46 m46Var;
        ei1 ei1Var;
        int iIncrementAndGet;
        if (sp1Var instanceof lp7) {
            lp7Var = (lp7) sp1Var;
            int i = lp7Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                lp7Var.a0 = i - Integer.MIN_VALUE;
            } else {
                lp7Var = new lp7(this, sp1Var);
            }
        } else {
            lp7Var = new lp7(this, sp1Var);
        }
        Object objH = lp7Var.Y;
        hr1 hr1Var = hr1.U;
        int i2 = lp7Var.a0;
        if (i2 == 0) {
            j26 j26VarJ = kq5.j(objH);
            try {
                ci0 ci0VarA = this.a.a();
                lp7Var.X = j26VarJ;
                lp7Var.a0 = 1;
                objH = ci0VarA.h(lp7Var);
                if (objH == hr1Var) {
                    return hr1Var;
                }
                j26Var = j26VarJ;
            } catch (CancellationException e) {
                e = e;
                j26Var = j26VarJ;
                if (cba.f("CXCP", 3)) {
                    Log.d("CXCP", "Cannot acquire session at " + this, e);
                }
                synchronized (this.c) {
                    if (this.g) {
                        this.g = false;
                        j26Var.U = this.d;
                        this.d = null;
                    }
                }
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j26Var = lp7Var.X;
            try {
                fy9.e(objH);
            } catch (CancellationException e2) {
                e = e2;
                if (cba.f("CXCP", 3)) {
                    Log.d("CXCP", "Cannot acquire session at " + this, e);
                }
                synchronized (this.c) {
                    if (this.g) {
                        this.g = false;
                        j26Var.U = this.d;
                        this.d = null;
                    }
                }
            }
        }
        AutoCloseable autoCloseable = (AutoCloseable) objH;
        try {
            fi0 fi0Var = (fi0) autoCloseable;
            synchronized (this.c) {
                if (this.j.isEmpty()) {
                    m46Var = null;
                } else {
                    c56 c56Var = this.l;
                    List listM0 = df1.m0(this.j);
                    LinkedHashMap linkedHashMapF = xl4.f(this.b.b(this.l), xl4.j(this.h));
                    LinkedHashMap linkedHashMapK = xl4.k(this.i);
                    cr4 cr4Var = v77.b;
                    lu luVar = this.e;
                    luVar.getClass();
                    linkedHashMapK.put(cr4Var, new Integer(lu.b.incrementAndGet(luVar)));
                    ArrayList arrayListO0 = df1.o0(this.k);
                    arrayListO0.add(this.p);
                    m46Var = new m46(listM0, linkedHashMapF, linkedHashMapK, arrayListO0, c56Var, 32);
                }
                ei1Var = this.d;
                this.g = false;
                this.d = null;
            }
            if (m46Var == null) {
                if (fi0Var.U.a()) {
                    ev2.p("Cannot call stopRepeating on ", fi0Var, " after close.");
                } else {
                    fi0Var.V.d(null);
                }
                j26Var.U = ei1Var;
            } else {
                if (ei1Var != null) {
                    synchronized (this.c) {
                        this.f.addLast(new kp7(this.e.a, ei1Var));
                        lu luVar2 = this.q;
                        luVar2.getClass();
                        iIncrementAndGet = lu.b.incrementAndGet(luVar2);
                    }
                    c7a.a(iIncrementAndGet);
                }
                if (cba.f("CXCP", 3)) {
                    Log.d("CXCP", "Update RepeatingRequest: " + m46Var);
                }
                fi0Var.getClass();
                m46Var.getClass();
                if (fi0Var.U.a()) {
                    ev2.p("Cannot call startRepeating on ", fi0Var, " after close.");
                } else {
                    fi0Var.V.d(m46Var);
                }
                b(fi0Var, m46Var.b);
            }
            q4a.c(autoCloseable, null);
            ei1 ei1Var2 = (ei1) j26Var.U;
            if (ei1Var2 != null) {
                ei1Var2.e0(mm7.a);
            }
            return mm7.a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                q4a.c(autoCloseable, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(fi0 fi0Var, Map map) {
        p8 p8VarB;
        q8 q8Var;
        Object next;
        CaptureRequest.Key key = CaptureRequest.CONTROL_AE_MODE;
        key.getClass();
        Object obj = null;
        Object obj2 = map != null ? map.get(key) : null;
        Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
        if (num != null) {
            int iIntValue = num.intValue();
            List list = p8.b;
            p8VarB = l1a.b(iIntValue);
        } else {
            p8VarB = null;
        }
        CaptureRequest.Key key2 = CaptureRequest.CONTROL_AF_MODE;
        key2.getClass();
        Object obj3 = map != null ? map.get(key2) : null;
        Integer num2 = obj3 instanceof Integer ? (Integer) obj3 : null;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            Iterator it = q8.b.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((q8) next).a != iIntValue2);
            q8Var = (q8) next;
        } else {
            q8Var = null;
        }
        CaptureRequest.Key key3 = CaptureRequest.CONTROL_AWB_MODE;
        key3.getClass();
        Object obj4 = map != null ? map.get(key3) : null;
        Integer num3 = obj4 instanceof Integer ? (Integer) obj4 : null;
        if (num3 != null) {
            int iIntValue3 = num3.intValue();
            for (Object obj5 : cy.b) {
                if (((cy) obj5).a == iIntValue3) {
                    obj = obj5;
                    break;
                }
            }
            obj = (cy) obj;
        }
        cy cyVar = obj;
        boolean z = false;
        boolean z2 = (p8VarB == null || p8VarB.equals(this.m)) ? false : true;
        boolean z3 = (q8Var == null || q8Var.equals(this.n)) ? false : true;
        if (cyVar != 0 && !cyVar.equals(this.o)) {
            z = true;
        }
        if (z2 || z3 || z) {
            if (cba.f("CXCP", 3)) {
                Log.d("CXCP", "UseCaseCameraState: Updating 3A modes: AE(" + p8VarB + ", changed=" + z2 + "), AF(" + q8Var + ", changed=" + z3 + "), AWB(" + cyVar + ", changed=" + z + ')');
            }
            kh0.g(fi0Var, p8VarB, q8Var, cyVar, null, null, null, 56);
            if (p8VarB != null) {
                this.m = p8VarB;
            }
            if (q8Var != null) {
                this.n = q8Var;
            }
            if (cyVar != 0) {
                this.o = cyVar;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object c(LinkedHashMap linkedHashMap, Map map, Set set, c56 c56Var, Set set2, sp1 sp1Var) {
        mp7 mp7Var;
        j26 j26Var;
        if (sp1Var instanceof mp7) {
            mp7Var = (mp7) sp1Var;
            int i = mp7Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                mp7Var.a0 = i - Integer.MIN_VALUE;
            } else {
                mp7Var = new mp7(this, sp1Var);
            }
        } else {
            mp7Var = new mp7(this, sp1Var);
        }
        Object obj = mp7Var.Y;
        Object obj2 = hr1.U;
        int i2 = mp7Var.a0;
        if (i2 == 0) {
            j26 j26VarJ = kq5.j(obj);
            synchronized (this.c) {
                try {
                    if (cba.f("CXCP", 3)) {
                        Log.d("CXCP", "UseCaseCameraState#updateState: parameters = " + linkedHashMap + ", internalParameters = " + map + ", streams = " + set + ", template = " + c56Var);
                    }
                    if (linkedHashMap != null) {
                        this.h.clear();
                        this.h.putAll(linkedHashMap);
                    }
                    if (map != null) {
                        this.i.clear();
                        this.i.putAll(map);
                    }
                    if (set != null) {
                        this.j.clear();
                        this.j.addAll(set);
                    }
                    if (c56Var != null) {
                        this.l = c56Var;
                    }
                    if (set2 != null) {
                        this.k.clear();
                        this.k.addAll(set2);
                    }
                    if (this.d == null) {
                        this.d = new ei1();
                    }
                    if (this.g) {
                        ei1 ei1Var = this.d;
                        ei1Var.getClass();
                        return ei1Var;
                    }
                    this.g = true;
                    ei1 ei1Var2 = this.d;
                    ei1Var2.getClass();
                    j26VarJ.U = ei1Var2;
                    mp7Var.X = j26VarJ;
                    mp7Var.a0 = 1;
                    if (a(mp7Var) == obj2) {
                        return obj2;
                    }
                    j26Var = j26VarJ;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j26Var = mp7Var.X;
            fy9.e(obj);
        }
        return j26Var.U;
    }
}

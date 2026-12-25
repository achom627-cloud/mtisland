package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ActionMode;
import android.view.View;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xa extends e67 implements z83 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ Object a0;
    public Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xa(Object obj, Object obj2, rp1 rp1Var, int i) {
        super(1, rp1Var);
        this.Y = i;
        this.b0 = obj;
        this.a0 = obj2;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        rp1 rp1Var = (rp1) obj;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
        }
        return ((xa) u(rp1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 u(rp1 rp1Var) {
        int i = this.Y;
        Object obj = this.a0;
        switch (i) {
            case 0:
                return new xa((fb) this.b0, (o93) obj, rp1Var, 0);
            case 1:
                return new xa((gb) this.b0, (o93) obj, rp1Var, 1);
            case 2:
                return new xa((ph) this.b0, (q97) obj, rp1Var, 2);
            case 3:
                return new xa((b20) this.b0, (a20) obj, rp1Var, 3);
            case 4:
                return new xa((bp0) this.b0, (g70) obj, rp1Var, 4);
            case 5:
                return new xa((nz1) obj, rp1Var, 5);
            case 6:
                return new xa((mz2) obj, rp1Var, 6);
            case 7:
                return new xa((u13) this.b0, (j26) obj, rp1Var, 7);
            case 8:
                return new xa((ip7) obj, rp1Var, 8);
            case 9:
                return new xa((ip7) this.b0, (List) obj, rp1Var, 9);
            default:
                return new xa((cv5) this.b0, (ky6) obj, rp1Var, 10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:340:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x018d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.u00
    public final Object x(Object obj) throws Exception {
        nh nhVar;
        Object objA;
        mz6 yz5Var;
        Object objF;
        Object dy4Var;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        Throwable th;
        Object objG;
        eb2 eb2Var;
        Object objH;
        AutoCloseable autoCloseable;
        Object objH2;
        AutoCloseable autoCloseable2;
        Object objM;
        AutoCloseable autoCloseable3;
        Throwable th2;
        int i = this.Y;
        int i2 = 2;
        ?? r5 = 3;
        char c = 3;
        char c2 = 3;
        char c3 = 3;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.a0;
        hr1 hr1Var = hr1.U;
        int i3 = 1;
        ag0 ag0Var = null;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        switch (i) {
            case 0:
                int i4 = this.Z;
                if (i4 != 0) {
                    if (i4 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                fb fbVar = (fb) this.b0;
                ua uaVar = new ua(fbVar, c);
                q qVar = new q((o93) obj2, fbVar, z ? 1 : 0, i3);
                this.Z = 1;
                return t1a.a(uaVar, qVar, this) == hr1Var ? hr1Var : mm7Var;
            case 1:
                gb gbVar = (gb) this.b0;
                int i5 = this.Z;
                if (i5 == 0) {
                    fy9.e(obj);
                    va vaVar = new va(gbVar, i2);
                    q qVar2 = new q((o93) obj2, gbVar, z2 ? 1 : 0, i2);
                    this.Z = 1;
                    if (o82.a(vaVar, qVar2, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i5 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                c92 c92VarG = gbVar.g();
                fi5 fi5Var = (fi5) gbVar.i;
                Object objA2 = c92VarG.a(fi5Var.i());
                if (objA2 == null) {
                    return mm7Var;
                }
                if (Math.abs(fi5Var.i() - gbVar.g().f(objA2)) >= 0.5f || !((Boolean) ((z83) gbVar.b).n(objA2)).booleanValue()) {
                    return mm7Var;
                }
                ((ji5) gbVar.e).setValue(objA2);
                gbVar.o(objA2);
                return mm7Var;
            case 2:
                ph phVar = (ph) this.b0;
                xw6 xw6Var = phVar.e;
                View view = phVar.a;
                int i6 = this.Z;
                try {
                    if (i6 == 0) {
                        fy9.e(obj);
                        oh ohVar = new oh();
                        q97 q97Var = (q97) obj2;
                        nh nhVar2 = new nh(ohVar, new lh(phVar, q97Var, 0), new lh(phVar, q97Var, 1), view);
                        z83 z83Var = phVar.b;
                        if (z83Var != null && (nhVar = (nh) z83Var.n(nhVar2)) != null) {
                            nhVar2 = nhVar;
                        }
                        Looper looperMyLooper = Looper.myLooper();
                        Handler handler = view.getHandler();
                        if (looperMyLooper != (handler != null ? handler.getLooper() : null)) {
                            k kVar = phVar.i;
                            if (kVar == null) {
                                kVar = new k(i3, phVar, nhVar2, ohVar);
                                phVar.i = kVar;
                            }
                            view.post(kVar);
                        } else {
                            ActionMode actionModeStartActionMode = view.startActionMode(new r13(nhVar2), 1);
                            if (actionModeStartActionMode == null) {
                                return mm7Var;
                            }
                            phVar.h = actionModeStartActionMode;
                        }
                        this.Z = 1;
                        o90 o90Var = ohVar.a;
                        o90Var.getClass();
                        Object objL = o90.L(o90Var, this);
                        if (objL != hr1Var) {
                            objL = mm7Var;
                        }
                        if (objL == hr1Var) {
                            return hr1Var;
                        }
                    } else {
                        if (i6 != 1) {
                            ev2.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        fy9.e(obj);
                    }
                    xw6Var.a();
                    Looper looperMyLooper2 = Looper.myLooper();
                    Handler handler2 = view.getHandler();
                    if (looperMyLooper2 != (handler2 != null ? handler2.getLooper() : null)) {
                        Runnable b0Var = phVar.j;
                        if (b0Var == null) {
                            b0Var = new b0(c3, phVar);
                            phVar.j = b0Var;
                        }
                        view.post(b0Var);
                    } else {
                        ActionMode actionMode = phVar.h;
                        if (actionMode != null) {
                            actionMode.finish();
                        }
                    }
                    k kVar2 = phVar.i;
                    if (kVar2 != null) {
                        view.removeCallbacks(kVar2);
                    }
                    phVar.h = null;
                    return mm7Var;
                } catch (Throwable th3) {
                    xw6Var.a();
                    Looper looperMyLooper3 = Looper.myLooper();
                    Handler handler3 = view.getHandler();
                    if (looperMyLooper3 != (handler3 != null ? handler3.getLooper() : null)) {
                        Runnable b0Var2 = phVar.j;
                        if (b0Var2 == null) {
                            b0Var2 = new b0(c2, phVar);
                            phVar.j = b0Var2;
                        }
                        view.post(b0Var2);
                    } else {
                        ActionMode actionMode2 = phVar.h;
                        if (actionMode2 != null) {
                            actionMode2.finish();
                        }
                    }
                    k kVar3 = phVar.i;
                    if (kVar3 != null) {
                        view.removeCallbacks(kVar3);
                    }
                    phVar.h = null;
                    throw th3;
                }
            case 3:
                a20 a20Var = (a20) obj2;
                ji5 ji5Var = ((b20) this.b0).c;
                int i7 = this.Z;
                try {
                    if (i7 == 0) {
                        fy9.e(obj);
                        ji5Var.setValue(a20Var);
                        this.Z = 1;
                        o90 o90Var2 = a20Var.b;
                        o90Var2.getClass();
                        Object objL2 = o90.L(o90Var2, this);
                        if (objL2 != hr1Var) {
                            objL2 = mm7Var;
                        }
                        if (objL2 == hr1Var) {
                            return hr1Var;
                        }
                    } else {
                        if (i7 != 1) {
                            ev2.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        fy9.e(obj);
                    }
                    ji5Var.setValue(null);
                    return mm7Var;
                } catch (Throwable th4) {
                    ji5Var.setValue(null);
                    throw th4;
                }
            case 4:
                int i8 = this.Z;
                if (i8 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    return ((bp0) this.b0).b.x((g70) obj2, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i8 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                nz1 nz1Var = (nz1) obj2;
                int i9 = this.Z;
                try {
                    if (i9 == 0) {
                        fy9.e(obj);
                        this.Z = 1;
                        objF = nz1.f(nz1Var, true, this);
                        if (objF == hr1Var) {
                            return hr1Var;
                        }
                    } else {
                        if (i9 != 1) {
                            if (i9 != 2) {
                                ev2.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            th = (Throwable) this.b0;
                            fy9.e(obj);
                            objA = obj;
                            yz5Var = new yz5(th, ((Number) objA).intValue());
                            return new ch5(yz5Var, Boolean.TRUE);
                        }
                        fy9.e(obj);
                        objF = obj;
                    }
                    yz5Var = (mz6) objF;
                    break;
                } catch (Throwable th5) {
                    th = th5;
                    ys6 ys6VarG = nz1Var.g();
                    this.b0 = th;
                    this.Z = 2;
                    objA = ys6VarG.a();
                    if (objA == hr1Var) {
                        return hr1Var;
                    }
                }
                return new ch5(yz5Var, Boolean.TRUE);
            case 6:
                wd1 wd1Var = wd1.c0;
                File file = ((mz2) obj2).a;
                int i10 = this.Z;
                try {
                    try {
                        try {
                            if (i10 == 0) {
                                fy9.e(obj);
                                FileInputStream fileInputStream3 = new FileInputStream(file);
                                this.b0 = fileInputStream3;
                                this.Z = 1;
                                dy4Var = wd1Var.i(fileInputStream3);
                                r5 = fileInputStream3;
                                if (dy4Var == hr1Var) {
                                    return hr1Var;
                                }
                            } else {
                                if (i10 != 1) {
                                    if (i10 != 2) {
                                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    fileInputStream2 = (FileInputStream) this.b0;
                                    try {
                                        fy9.e(obj);
                                        dy4Var = obj;
                                        ip8.a(fileInputStream2, null);
                                        return dy4Var;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        fileInputStream = fileInputStream2;
                                        th = th;
                                        try {
                                            throw th;
                                        } catch (Throwable th7) {
                                            ip8.a(fileInputStream, th);
                                            throw th7;
                                        }
                                    }
                                }
                                FileInputStream fileInputStream4 = (FileInputStream) this.b0;
                                fy9.e(obj);
                                dy4Var = obj;
                                r5 = fileInputStream4;
                            }
                            ip8.a(r5, null);
                            break;
                        } catch (Throwable th8) {
                            ?? r6 = r5;
                            try {
                                throw th8;
                            } catch (Throwable th9) {
                                ip8.a(r6, th8);
                                throw th9;
                            }
                        }
                    } catch (FileNotFoundException unused) {
                        if (file.exists()) {
                            fileInputStream = new FileInputStream(file);
                            try {
                                this.b0 = fileInputStream;
                                this.Z = 2;
                                dy4Var = wd1Var.i(fileInputStream);
                                if (dy4Var == hr1Var) {
                                    return hr1Var;
                                }
                                fileInputStream2 = fileInputStream;
                                ip8.a(fileInputStream2, null);
                            } catch (Throwable th10) {
                                th = th10;
                                th = th;
                                throw th;
                            }
                        } else {
                            dy4Var = new dy4(true);
                        }
                        return dy4Var;
                    }
                    return dy4Var;
                } catch (Exception e) {
                    if (e instanceof FileNotFoundException) {
                        throw zb9.b(file.getParent(), (FileNotFoundException) e);
                    }
                    throw e;
                }
            case 7:
                j26 j26Var = (j26) obj2;
                int i11 = this.Z;
                if (i11 == 0) {
                    fy9.e(obj);
                    u13 u13Var = (u13) this.b0;
                    Object obj3 = j26Var.U;
                    if (obj3 == xc9.a) {
                        obj3 = null;
                    }
                    this.Z = 1;
                    if (u13Var.b(obj3, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i11 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                j26Var.U = null;
                return mm7Var;
            case 8:
                vp7 vp7Var = ((ip7) obj2).c;
                int i12 = this.Z;
                try {
                    try {
                        try {
                            if (i12 == 0) {
                                fy9.e(obj);
                                if (cba.f("CXCP", 3)) {
                                    Log.d("CXCP", "UseCaseCameraRequestControlImpl#cancelFocusAndMeteringAsync");
                                }
                                ci0 ci0VarA = vp7Var.a();
                                this.Z = 1;
                                objH2 = ci0VarA.h(this);
                                if (objH2 == hr1Var) {
                                    return hr1Var;
                                }
                            } else {
                                if (i12 != 1) {
                                    if (i12 == 2) {
                                        autoCloseable3 = (AutoCloseable) this.b0;
                                        try {
                                            fy9.e(obj);
                                            objM = obj;
                                            eb2Var = (eb2) objM;
                                            q4a.c(autoCloseable3, null);
                                            this.b0 = null;
                                            this.Z = 3;
                                            if (eb2Var.I(this) == hr1Var) {
                                                return hr1Var;
                                            }
                                            ci0 ci0VarA2 = vp7Var.a();
                                            this.Z = 4;
                                            objH = ci0VarA2.h(this);
                                            if (objH == hr1Var) {
                                                return hr1Var;
                                            }
                                        } catch (Throwable th11) {
                                            th = th11;
                                            autoCloseable2 = autoCloseable3;
                                            th2 = th;
                                            try {
                                                throw th2;
                                            } catch (Throwable th12) {
                                                q4a.c(autoCloseable2, th2);
                                                throw th12;
                                            }
                                        }
                                    } else if (i12 == 3) {
                                        fy9.e(obj);
                                        ci0 ci0VarA3 = vp7Var.a();
                                        this.Z = 4;
                                        objH = ci0VarA3.h(this);
                                        if (objH == hr1Var) {
                                            return hr1Var;
                                        }
                                    } else {
                                        if (i12 != 4) {
                                            ev2.r("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        fy9.e(obj);
                                        objH = obj;
                                    }
                                    autoCloseable = (AutoCloseable) objH;
                                    try {
                                        MeteringRectangle[] meteringRectangleArr = vh0.a;
                                        List listD = bt.d(meteringRectangleArr);
                                        List listAsList = Arrays.asList(meteringRectangleArr);
                                        listAsList.getClass();
                                        List listAsList2 = Arrays.asList(meteringRectangleArr);
                                        listAsList2.getClass();
                                        objG = kh0.g((fi0) autoCloseable, null, null, null, listD, listAsList, listAsList2, 7);
                                        q4a.c(autoCloseable, null);
                                        return objG;
                                    } catch (Throwable th13) {
                                        try {
                                            throw th13;
                                        } catch (Throwable th14) {
                                            q4a.c(autoCloseable, th13);
                                            throw th14;
                                        }
                                    }
                                }
                                fy9.e(obj);
                                objH2 = obj;
                            }
                            this.b0 = autoCloseable2;
                            this.Z = 2;
                            objM = fi0.m((fi0) autoCloseable2, 0L, 56);
                            if (objM == hr1Var) {
                                return hr1Var;
                            }
                            autoCloseable3 = autoCloseable2;
                            eb2Var = (eb2) objM;
                            q4a.c(autoCloseable3, null);
                            this.b0 = null;
                            this.Z = 3;
                            if (eb2Var.I(this) == hr1Var) {
                                return hr1Var;
                            }
                            ci0 ci0VarA4 = vp7Var.a();
                            this.Z = 4;
                            objH = ci0VarA4.h(this);
                            if (objH == hr1Var) {
                                return hr1Var;
                            }
                            autoCloseable = (AutoCloseable) objH;
                            MeteringRectangle[] meteringRectangleArr2 = vh0.a;
                            List listD2 = bt.d(meteringRectangleArr2);
                            List listAsList3 = Arrays.asList(meteringRectangleArr2);
                            listAsList3.getClass();
                            List listAsList4 = Arrays.asList(meteringRectangleArr2);
                            listAsList4.getClass();
                            objG = kh0.g((fi0) autoCloseable, null, null, null, listD2, listAsList3, listAsList4, 7);
                            q4a.c(autoCloseable, null);
                            return objG;
                        } catch (Throwable th15) {
                            th = th15;
                            th2 = th;
                            throw th2;
                        }
                        autoCloseable2 = (AutoCloseable) objH2;
                    } catch (CancellationException e2) {
                        if (cba.f("CXCP", 3)) {
                            Log.d("CXCP", "Cannot acquire the CameraGraph.Session", e2);
                        }
                        eb2Var = ip7.l;
                    }
                } catch (CancellationException e3) {
                    if (cba.f("CXCP", 3)) {
                        Log.d("CXCP", "Cannot acquire the CameraGraph.Session", e3);
                    }
                    objG = ip7.l;
                }
                break;
            case 9:
                ip7 ip7Var = (ip7) this.b0;
                LinkedHashMap linkedHashMap = ip7Var.k;
                List list = (List) obj2;
                int i13 = this.Z;
                if (i13 != 0) {
                    if (i13 == 1) {
                        fy9.e(obj);
                        return obj;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                boolean zF = cba.f("CXCP", 3);
                ap7 ap7Var = ap7.V;
                if (zF) {
                    Log.d("CXCP", "UseCaseCameraRequestControlImpl#removeParametersAsync: [" + ap7Var + "] keys = " + list);
                }
                Object obj4 = linkedHashMap.get(ap7Var);
                Object obj5 = obj4;
                if (obj4 == null) {
                    dp7 dp7Var = new dp7(ag0Var, (LinkedHashMap) (z4 ? 1 : 0), (c56) (z3 ? 1 : 0), 15);
                    linkedHashMap.put(ap7Var, dp7Var);
                    obj5 = dp7Var;
                }
                dp7 dp7Var2 = (dp7) obj5;
                ag0 ag0Var2 = new ag0(0);
                ag0Var2.b(dp7Var2.a.V);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ag0Var2.V.u(n9a.c((CaptureRequest.Key) it.next()));
                }
                linkedHashMap.put(ap7Var, new dp7(ag0Var2, xl4.k(dp7Var2.b), df1.q0(dp7Var2.c), dp7Var2.d));
                dp7 dp7VarK = ip7.k(ip7Var.k);
                this.Z = 1;
                Object objM2 = ip7Var.m(dp7VarK, null, this);
                return objM2 == hr1Var ? hr1Var : objM2;
            default:
                int i14 = this.Z;
                fy9.e(obj);
                if (i14 != 0) {
                    return mm7Var;
                }
                cv5 cv5Var = (cv5) this.b0;
                qo8 qo8VarN = qp8.n();
                qo8VarN.getClass();
                kp8 kp8VarN = kp8.n();
                kp8VarN.getClass();
                qo8VarN.a();
                ((qp8) qo8VarN.V).q(kp8VarN);
                qp8 qp8Var = (qp8) qo8VarN.d();
                this.Z = 1;
                return cv5Var.Z.b(this, qp8Var) == hr1Var ? hr1Var : mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xa(Object obj, rp1 rp1Var, int i) {
        super(1, rp1Var);
        this.Y = i;
        this.a0 = obj;
    }
}

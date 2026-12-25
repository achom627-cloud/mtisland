package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fi8 implements fl8 {
    public final Executor c;
    public final we8 d;
    public di8 e;
    public di8 f;
    public di8 g;
    public bl8 h;
    public volatile i58 j;
    public final ic8 a = ic8.a(fi8.class, null);
    public final Object b = new Object();
    public LinkedHashSet i = new LinkedHashSet();

    public fi8(Executor executor, we8 we8Var) {
        Object obj = null;
        this.j = new i58(obj, obj);
        this.c = executor;
        this.d = we8Var;
    }

    public static String h(pc8 pc8Var) {
        if (pc8Var == null) {
            return "client channel: waiting for picker";
        }
        pe8 pe8Var = pc8Var.b;
        if (pc8Var.a != null) {
            return "subchannel returned by LB picker has no connected subchannel";
        }
        if (pe8Var.f()) {
            String str = pc8Var.e;
            return str != null ? str : "client channel: waiting for picker";
        }
        String string = pe8Var.a.toString();
        String str2 = pe8Var.b;
        String strConcat = str2 == null ? "" : ": ".concat(String.valueOf(str2));
        return kq5.r(new StringBuilder(strConcat.length() + string.length() + 39), "wait_for_ready RPC failed with status: ", string, strConcat);
    }

    @Override // defpackage.hc8
    public final ic8 a() {
        return this.a;
    }

    @Override // defpackage.fl8
    public final void b(pe8 pe8Var) {
        di8 di8Var;
        synchronized (this.b) {
            try {
                if (((pe8) this.j.V) != null) {
                    return;
                }
                this.j = new i58((uc8) this.j.U, pe8Var);
                we8 we8Var = this.d;
                we8Var.b(new ca3(this, pe8Var, false, 11));
                if (!f() && (di8Var = this.g) != null) {
                    we8Var.b(di8Var);
                    this.g = null;
                }
                this.d.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.fl8
    public final Runnable c(bl8 bl8Var) {
        this.h = bl8Var;
        this.e = new di8(this, bl8Var, 0);
        this.f = new di8(this, bl8Var, 1);
        this.g = new di8(this, bl8Var, 2);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096 A[Catch: all -> 0x009b, TryCatch #6 {all -> 0x009b, blocks: (B:40:0x0075, B:43:0x0084, B:45:0x0088, B:51:0x0096, B:54:0x009e, B:55:0x00a3, B:59:0x00ad, B:60:0x00b4, B:62:0x00b7, B:63:0x00bc, B:70:0x00c7, B:81:0x00dd, B:79:0x00d7, B:56:0x00a4, B:57:0x00aa), top: B:103:0x00d7, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x00a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    @Override // defpackage.rh8
    public final nh8 e(ng5 ng5Var, od8 od8Var, ia8 ia8Var, wa8[] wa8VarArr) throws Throwable {
        Throwable th;
        nh8 oi8Var;
        pc8 pc8VarA;
        Throwable th2;
        i58 i58Var;
        Throwable th3;
        String str;
        ei8 ei8Var;
        wa8[] wa8VarArr2;
        int i;
        int size;
        boolean z;
        wa8[] wa8VarArr3;
        try {
            vl8 vl8Var = new vl8(ng5Var, od8Var, ia8Var, new tm9(27));
            i58 i58Var2 = this.j;
            while (true) {
                try {
                    pe8 pe8Var = (pe8) i58Var2.V;
                    if (pe8Var != null) {
                        oi8Var = new oi8(pe8Var, oh8.U, wa8VarArr);
                        break;
                    }
                    uc8 uc8Var = (uc8) i58Var2.U;
                    if (uc8Var != null) {
                        try {
                            pc8VarA = uc8Var.a();
                            ia8 ia8Var2 = vl8Var.a;
                            rh8 rh8VarB = dj8.b(pc8VarA, ia8Var2.c());
                            if (rh8VarB != null) {
                                oi8Var = rh8VarB.e(vl8Var.c, vl8Var.b, ia8Var2, wa8VarArr);
                                break;
                            }
                            this.d.a();
                            return oi8Var;
                        } catch (Throwable th4) {
                            th = th4;
                            this = this;
                            this.d.a();
                            throw th;
                        }
                    }
                    pc8VarA = null;
                    Object obj = this.b;
                    synchronized (obj) {
                        try {
                            i58Var = this.j;
                            if (i58Var2 == i58Var) {
                                if (pc8VarA != null) {
                                    if (pc8VarA.a != null) {
                                        str = "subchannel_state_mismatch";
                                    } else {
                                        try {
                                            try {
                                                if (pc8VarA.b.f()) {
                                                    str = pc8VarA.d;
                                                    if (str != null) {
                                                    }
                                                } else {
                                                    str = "picker_failing_with_wait_for_ready";
                                                }
                                            } catch (Throwable th5) {
                                                th3 = th5;
                                                th2 = th3;
                                                try {
                                                    throw th2;
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    th = th;
                                                    this.d.a();
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th7) {
                                            th3 = th7;
                                        }
                                    }
                                    this = this;
                                    wa8VarArr2 = wa8VarArr;
                                    ei8Var = new ei8(this, vl8Var, wa8VarArr2, str, h(pc8VarA));
                                    if (vl8Var.a.c() && pc8VarA != null) {
                                        if (pc8VarA.a == null || !pc8VarA.b.f()) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (z) {
                                            ei8Var.h0 = pc8VarA.b;
                                        }
                                    }
                                    this.i.add(ei8Var);
                                    synchronized (obj) {
                                        size = this.i.size();
                                    }
                                    oi8Var = ei8Var;
                                    this.d.a();
                                    return oi8Var;
                                }
                                str = "connecting";
                                this = this;
                                wa8VarArr2 = wa8VarArr;
                                ei8Var = new ei8(this, vl8Var, wa8VarArr2, str, h(pc8VarA));
                                if (vl8Var.a.c()) {
                                    if (pc8VarA.a == null) {
                                        z = true;
                                    } else {
                                        z = true;
                                    }
                                    if (z) {
                                        ei8Var.h0 = pc8VarA.b;
                                    }
                                }
                                this.i.add(ei8Var);
                                synchronized (obj) {
                                    size = this.i.size();
                                }
                            } else {
                                this = this;
                                wa8VarArr3 = wa8VarArr;
                                try {
                                } catch (Throwable th8) {
                                    th = th8;
                                }
                            }
                            th = th8;
                        } catch (Throwable th9) {
                            th = th9;
                            this = this;
                        }
                        th2 = th;
                    }
                    if (size == 1) {
                        this.d.b(this.e);
                    }
                    for (wa8 wa8Var : wa8VarArr2) {
                    }
                    oi8Var = ei8Var;
                    this.d.a();
                    return oi8Var;
                    i58Var2 = i58Var;
                    this = this;
                    wa8VarArr = wa8VarArr3;
                } catch (Throwable th10) {
                    this = this;
                    th = th10;
                }
            }
            this = this;
            this.d.a();
            return oi8Var;
        } catch (Throwable th11) {
            th = th11;
            this = this;
        }
    }

    public final boolean f() {
        boolean z;
        synchronized (this.b) {
            z = !this.i.isEmpty();
        }
        return z;
    }

    public final void g(uc8 uc8Var) {
        di8 di8Var;
        String str;
        synchronized (this.b) {
            this.j = new i58(uc8Var, (pe8) this.j.V);
            if (uc8Var != null && f()) {
                ArrayList arrayList = new ArrayList(this.i);
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (true) {
                    hi8 hi8Var = null;
                    if (i2 >= size) {
                        break;
                    }
                    ei8 ei8Var = (ei8) arrayList.get(i2);
                    vl8 vl8Var = ei8Var.e0;
                    pc8 pc8VarA = uc8Var.a();
                    ia8 ia8Var = ei8Var.e0.a;
                    if (ia8Var.c() && (pc8VarA.a != null || !pc8VarA.b.f())) {
                        ei8Var.h0 = pc8VarA.b;
                    }
                    rh8 rh8VarB = dj8.b(pc8VarA, ia8Var.c());
                    if (rh8VarB != null) {
                        ei8Var.c();
                        Executor executor = this.c;
                        Executor executor2 = ia8Var.b;
                        if (executor2 != null) {
                            executor = executor2;
                        }
                        lb8 lb8VarA = ei8Var.f0.a();
                        try {
                            vl8 vl8Var2 = ei8Var.e0;
                            nh8 nh8VarE = rh8VarB.e(vl8Var2.c, vl8Var2.b, vl8Var2.a, ei8Var.g0);
                            ei8Var.f0.b(lb8VarA);
                            ei8Var.c();
                            synchronized (ei8Var) {
                                try {
                                    nh8 nh8Var = ei8Var.X;
                                    if (nh8Var == null) {
                                        c89.l(nh8Var, "realStream already set to %s", nh8Var == null);
                                        ei8Var.X = nh8VarE;
                                        ei8Var.c0 = System.nanoTime();
                                        ph8 ph8Var = ei8Var.W;
                                        if (ph8Var == null) {
                                            ei8Var.Z = null;
                                            ei8Var.V = true;
                                        }
                                        if (ph8Var != null) {
                                            ArrayList arrayList3 = ei8Var.d0;
                                            int size2 = arrayList3.size();
                                            int i3 = 0;
                                            while (i3 < size2) {
                                                Object obj = arrayList3.get(i3);
                                                i3++;
                                                ((Runnable) obj).run();
                                            }
                                            ei8Var.d0 = null;
                                            ei8Var.X.s(ph8Var);
                                            hi8Var = new hi8(ei8Var, 1);
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (hi8Var != null) {
                                executor.execute(hi8Var);
                            }
                            arrayList2.add(ei8Var);
                        } catch (Throwable th2) {
                            ei8Var.f0.b(lb8VarA);
                            throw th2;
                        }
                    } else {
                        if (pc8VarA.a != null) {
                            str = "subchannel_state_mismatch";
                        } else if (pc8VarA.b.f()) {
                            str = pc8VarA.d;
                            if (str == null) {
                                str = "connecting";
                            }
                        } else {
                            str = "picker_failing_with_wait_for_ready";
                        }
                        String strH = h(pc8VarA);
                        synchronized (ei8Var) {
                            try {
                                if (ei8Var.X == null) {
                                    if (!str.equals(ei8Var.i0)) {
                                        ei8Var.c();
                                        ei8Var.i0 = str;
                                        ei8Var.j0 = strH;
                                        for (wa8 wa8Var : ei8Var.g0) {
                                        }
                                    } else if (!strH.equals(ei8Var.j0)) {
                                        ei8Var.j0 = strH;
                                        for (wa8 wa8Var2 : ei8Var.g0) {
                                        }
                                    }
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                    i2++;
                }
                synchronized (this.b) {
                    try {
                        if (f()) {
                            int size3 = arrayList2.size();
                            while (i < size3) {
                                Object obj2 = arrayList2.get(i);
                                i++;
                                this.i.remove((ei8) obj2);
                            }
                            if (this.i.isEmpty()) {
                                this.i = new LinkedHashSet();
                            }
                            if (!f()) {
                                we8 we8Var = this.d;
                                we8Var.b(this.f);
                                if (((pe8) this.j.V) != null && (di8Var = this.g) != null) {
                                    we8Var.b(di8Var);
                                    this.g = null;
                                }
                            }
                            this.d.a();
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
        }
    }
}

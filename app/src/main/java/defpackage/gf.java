package defpackage;

import android.content.Context;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gf extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public Object a0;
    public Object b0;
    public Object c0;
    public Object d0;
    public final /* synthetic */ Object e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gf(z83 z83Var, oy4 oy4Var, ug5 ug5Var, Object obj, gi5 gi5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 12;
        this.c0 = z83Var;
        this.b0 = oy4Var;
        this.d0 = ug5Var;
        this.a0 = obj;
        this.e0 = gi5Var;
    }

    private final Object A(Object obj) {
        int i = this.Z;
        if (i != 0) {
            if (i == 1) {
                fy9.e(obj);
                return obj;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        ct3 ct3Var = (ct3) this.a0;
        a16 a16Var = new a16(ct3Var, ((w06) this.b0).d.a, 0, ct3Var, (gt6) this.c0, (sv4) this.d0, ((lr3) this.e0) != null);
        this.Z = 1;
        Object objD = a16Var.d(this);
        hr1 hr1Var = hr1.U;
        return objD == hr1Var ? hr1Var : objD;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0149 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x017b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x014d A[Catch: all -> 0x0150, TryCatch #0 {all -> 0x0150, blocks: (B:69:0x0149, B:71:0x014d, B:74:0x0152, B:76:0x0158), top: B:110:0x0149 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0158 A[Catch: all -> 0x0150, TRY_LEAVE, TryCatch #0 {all -> 0x0150, blocks: (B:69:0x0149, B:71:0x014d, B:74:0x0152, B:76:0x0158), top: B:110:0x0149 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x017f A[Catch: all -> 0x0182, TryCatch #2 {all -> 0x0182, blocks: (B:87:0x017b, B:89:0x017f, B:92:0x0184, B:94:0x018a), top: B:113:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:94:0x018a A[Catch: all -> 0x0182, TRY_LEAVE, TryCatch #2 {all -> 0x0182, blocks: (B:87:0x017b, B:89:0x017f, B:92:0x0184, B:94:0x018a), top: B:113:0x017b }] */
    private final Object B(Object obj) throws Throwable {
        t04 t04VarE;
        tz6 tz6Var;
        al5 al5Var;
        al5 al5Var2;
        tq1 tq1Var;
        Throwable th;
        List listD;
        il1 il1Var;
        s16 s16Var;
        s16 s16Var2;
        hr1 hr1Var = hr1.U;
        int i = this.Z;
        rp1 rp1Var = null;
        if (i != 0) {
            if (i != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tq1Var = (tq1) this.b0;
            t04VarE = (t04) this.a0;
            try {
                fy9.e(obj);
                tq1Var.h();
                s16Var2 = (s16) this.c0;
                synchronized (s16Var2.c) {
                    try {
                        if (s16Var2.d == t04VarE) {
                            s16Var2.d = null;
                        }
                        if (s16Var2.y() != null) {
                            al1.a("called outside of runRecomposeAndApplyChanges");
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                tz6 tz6Var2 = s16.z;
                m7a.o(((s16) this.c0).y);
                return mm7.a;
            } catch (Throwable th3) {
                th = th3;
                tq1Var.h();
                s16Var = (s16) this.c0;
                synchronized (s16Var.c) {
                    try {
                        if (s16Var.d == t04VarE) {
                            s16Var.d = null;
                        }
                        if (s16Var.y() != null) {
                            al1.a("called outside of runRecomposeAndApplyChanges");
                        }
                        tz6 tz6Var3 = s16.z;
                        m7a.o(((s16) this.c0).y);
                        throw th;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
        }
        fy9.e(obj);
        t04VarE = u6a.e(((gr1) this.a0).g());
        s16 s16Var3 = (s16) this.c0;
        synchronized (s16Var3.c) {
            Throwable th5 = s16Var3.e;
            if (th5 != null) {
                throw th5;
            }
            if (((p16) s16Var3.u.getValue()).compareTo(p16.V) <= 0) {
                throw new IllegalStateException("Recomposer shut down");
            }
            if (s16Var3.d != null) {
                throw new IllegalStateException("Recomposer already running");
            }
            s16Var3.d = t04VarE;
            if (s16Var3.y() != null) {
                al1.a("called outside of runRecomposeAndApplyChanges");
            }
        }
        aw4 aw4Var = new aw4(9, (s16) this.c0);
        iw6.e(iw6.a);
        synchronized (iw6.c) {
            iw6.h = df1.V(iw6.h, aw4Var);
        }
        tq1 tq1Var2 = new tq1(13, aw4Var);
        tz6 tz6Var4 = s16.z;
        wd1 wd1Var = ((s16) this.c0).y;
        do {
            tz6Var = s16.z;
            al5Var = (al5) tz6Var.getValue();
            ro3 ro3Var = ro3.n0;
            rk5 rk5Var = al5Var.W;
            if (rk5Var.containsKey(wd1Var)) {
                al5Var2 = al5Var;
            } else if (al5Var.isEmpty()) {
                al5Var2 = new al5(wd1Var, wd1Var, rk5Var.c(wd1Var, new md4(ro3Var, ro3Var)));
            } else {
                Object obj2 = al5Var.V;
                Object obj3 = rk5Var.get(obj2);
                obj3.getClass();
                al5Var2 = new al5(al5Var.U, wd1Var, rk5Var.c(obj2, new md4(((md4) obj3).a, wd1Var)).c(wd1Var, new md4(obj2, ro3Var)));
            }
            if (al5Var == al5Var2) {
                break;
            }
        } while (!tz6Var.j(al5Var, al5Var2));
        try {
            s16 s16Var4 = (s16) this.c0;
            synchronized (s16Var4.c) {
                listD = s16Var4.D();
            }
            int size = listD.size();
            for (int i2 = 0; i2 < size; i2++) {
                for (Object obj4 : ((il1) listD.get(i2)).Z.W) {
                    m16 m16Var = obj4 instanceof m16 ? (m16) obj4 : null;
                    if (m16Var != null && (il1Var = m16Var.a) != null) {
                        il1Var.s(m16Var, null);
                    }
                }
            }
            zx5 zx5Var = new zx5((r16) this.d0, (fi) this.e0, rp1Var, 3);
            this.a0 = t04VarE;
            this.b0 = tq1Var2;
            this.Z = 1;
            if (l69.d(zx5Var, this) == hr1Var) {
                return hr1Var;
            }
            tq1Var = tq1Var2;
            tq1Var.h();
            s16Var2 = (s16) this.c0;
            synchronized (s16Var2.c) {
                if (s16Var2.d == t04VarE) {
                    s16Var2.d = null;
                }
                if (s16Var2.y() != null) {
                    al1.a("called outside of runRecomposeAndApplyChanges");
                }
                tz6 tz6Var5 = s16.z;
                m7a.o(((s16) this.c0).y);
                return mm7.a;
            }
        } catch (Throwable th6) {
            tq1Var = tq1Var2;
            th = th6;
            tq1Var.h();
            s16Var = (s16) this.c0;
            synchronized (s16Var.c) {
                if (s16Var.d == t04VarE) {
                    s16Var.d = null;
                }
                if (s16Var.y() != null) {
                    al1.a("called outside of runRecomposeAndApplyChanges");
                }
            }
            tz6 tz6Var6 = s16.z;
            m7a.o(((s16) this.c0).y);
            throw th;
        }
    }

    private final Object C(Object obj) {
        int i = this.Z;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        if (i == 0) {
            fy9.e(obj);
            this.Z = 1;
            if (u99.b(90L, this) != hr1Var) {
            }
            return hr1Var;
        }
        if (i != 1) {
            if (i == 2) {
                fy9.e(obj);
                return mm7Var;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        if (!((f26) this.a0).U) {
            nk3.z((f26) this.c0, (gr1) this.d0, (lj) this.e0, true);
            lj ljVar = (lj) this.b0;
            Float f = new Float(0.35f);
            lj7 lj7VarF = u2a.f(380, 0, nm2.a, 2);
            this.Z = 2;
            if (lj.c(ljVar, f, lj7VarF, null, null, this, 12) == hr1Var) {
                return hr1Var;
            }
        }
        return mm7Var;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00db  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:79:0x017c A[PHI: r24
      0x017c: PHI (r24v5 float) = (r24v1 float), (r24v6 float) binds: [B:77:0x0179, B:13:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    private final Object D(Object obj) {
        ez4 ez4Var;
        jg6 jg6Var;
        Object objL;
        ji5 ji5Var;
        fi5 fi5Var;
        float f;
        cg6 cg6Var;
        fi7 fi7Var = (fi7) this.e0;
        Object obj2 = this.a0;
        jg6 jg6Var2 = (jg6) this.d0;
        int i = this.Z;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        try {
            if (i == 0) {
                fy9.e(obj);
                Object value = jg6Var2.c.getValue();
                if (!obj2.equals(value)) {
                    jg6.H(jg6Var2);
                    jg6Var2.Q(0.0f);
                    fi7Var.r(obj2);
                    fi7Var.o(0L);
                    jg6Var2.C(value);
                    jg6Var2.c.setValue(obj2);
                }
                ez4 ez4Var2 = jg6Var2.l;
                this.b0 = ez4Var2;
                this.c0 = jg6Var2;
                this.Z = 1;
                if (ez4Var2.h(this) != hr1Var) {
                    ez4Var = ez4Var2;
                    jg6Var = jg6Var2;
                }
            }
            if (i == 1) {
                jg6Var = (jg6) this.c0;
                ez4Var = (ez4) this.b0;
                fy9.e(obj);
            } else {
                if (i == 2) {
                    fy9.e(obj);
                    this.Z = 3;
                    if (jg6.K(jg6Var2, this) != hr1Var) {
                        ji5Var = jg6Var2.d;
                        fi5Var = jg6Var2.j;
                        if (!oz3.d(ji5Var.getValue(), obj2)) {
                            if (fi5Var.i() < 1.0f) {
                                f = 0.0f;
                            } else {
                                f = 0.0f;
                            }
                            this.b0 = null;
                            this.c0 = null;
                            this.Z = 4;
                            if (jg6.I(jg6Var2, this) != hr1Var) {
                            }
                        }
                    }
                }
                if (i == 3) {
                    fy9.e(obj);
                    ji5Var = jg6Var2.d;
                    fi5Var = jg6Var2.j;
                    if (!oz3.d(ji5Var.getValue(), obj2)) {
                        if (fi5Var.i() < 1.0f || ((cg6Var = jg6Var2.p) != null && oz3.d(null, cg6Var.b))) {
                            f = 0.0f;
                        } else {
                            hs7 hs7Var = cg6Var != null ? cg6Var.b : null;
                            dm dmVar = jg6.t;
                            if (hs7Var != null) {
                                long j = cg6Var.a;
                                dm dmVar2 = cg6Var.e;
                                f = 0.0f;
                                dm dmVar3 = cg6Var.f;
                                dmVar = (dm) hs7Var.l(j, dmVar2, jg6.u, dmVar3 == null ? dmVar : dmVar3);
                            } else {
                                f = 0.0f;
                                if (cg6Var != null && cg6Var.a != 0) {
                                    long j2 = cg6Var.g;
                                    if (j2 == Long.MIN_VALUE) {
                                        j2 = jg6Var2.g;
                                    }
                                    float f2 = j2 / 1.0E9f;
                                    if (f2 > 0.0f) {
                                        dmVar = new dm(1.0f / f2);
                                    }
                                }
                            }
                            if (cg6Var == null) {
                                cg6Var = new cg6();
                            }
                            dm dmVar4 = cg6Var.e;
                            cg6Var.b = null;
                            cg6Var.c = false;
                            cg6Var.d = fi5Var.i();
                            dmVar4.e(0, fi5Var.i());
                            long j3 = jg6Var2.g;
                            cg6Var.g = j3;
                            cg6Var.a = 0L;
                            cg6Var.f = dmVar;
                            cg6Var.h = ln4.j((1.0d - ((double) fi5Var.i())) * j3);
                            jg6Var2.p = cg6Var;
                        }
                        this.b0 = null;
                        this.c0 = null;
                        this.Z = 4;
                        if (jg6.I(jg6Var2, this) != hr1Var) {
                        }
                    }
                }
                if (i != 4) {
                    if (i == 5) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                f = 0.0f;
            }
            jg6Var2.C(obj2);
            jg6Var2.Q(f);
            fi7Var.j();
            this.Z = 5;
            return jg6.J(jg6Var2, this) == hr1Var ? hr1Var : mm7Var;
            Object obj3 = jg6Var.e;
            ez4Var.g(null);
            if (obj2.equals(obj3)) {
                ji5Var = jg6Var2.d;
                fi5Var = jg6Var2.j;
                if (!oz3.d(ji5Var.getValue(), obj2)) {
                    if (fi5Var.i() < 1.0f) {
                        f = 0.0f;
                    } else {
                        f = 0.0f;
                    }
                    this.b0 = null;
                    this.c0 = null;
                    this.Z = 4;
                    if (jg6.I(jg6Var2, this) != hr1Var) {
                        jg6Var2.C(obj2);
                        jg6Var2.Q(f);
                        fi7Var.j();
                        this.Z = 5;
                        if (jg6.J(jg6Var2, this) == hr1Var) {
                        }
                    }
                }
            }
            this.b0 = null;
            this.c0 = null;
            this.Z = 2;
            if (jg6Var2.n == Long.MIN_VALUE) {
                objL = op8.b(i()).a(jg6Var2.q, this);
                if (objL != hr1Var) {
                    objL = mm7Var;
                }
            } else {
                objL = jg6Var2.L(this);
                if (objL != hr1Var) {
                    objL = mm7Var;
                }
            }
            if (objL != hr1Var) {
                this.Z = 3;
                if (jg6.K(jg6Var2, this) != hr1Var) {
                    ji5Var = jg6Var2.d;
                    fi5Var = jg6Var2.j;
                    if (!oz3.d(ji5Var.getValue(), obj2)) {
                        if (fi5Var.i() < 1.0f) {
                            f = 0.0f;
                        } else {
                            f = 0.0f;
                        }
                        this.b0 = null;
                        this.c0 = null;
                        this.Z = 4;
                        if (jg6.I(jg6Var2, this) != hr1Var) {
                            jg6Var2.C(obj2);
                            jg6Var2.Q(f);
                            fi7Var.j();
                            this.Z = 5;
                            if (jg6.J(jg6Var2, this) == hr1Var) {
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            ez4Var.g(null);
            throw th;
        }
    }

    private final Object E(Object obj) {
        v94 v94Var = (v94) this.a0;
        int i = this.Z;
        if (i == 0) {
            fy9.e(obj);
            h26 h26Var = new h26();
            h26Var.U = v94Var.h();
            h26 h26Var2 = new h26();
            h26Var2.U = v94Var.i();
            g26 g26Var = new g26();
            tw0 tw0VarO = a5a.o(new fj2(v94Var, 7));
            od6 od6Var = new od6((oy4) this.b0, h26Var, h26Var2, g26Var, (gi5) this.c0, (fi5) this.d0, (fi5) this.e0);
            this.Z = 1;
            Object objA = tw0VarO.a(od6Var, this);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0090  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b1 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if (r12 == r8) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object F(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.c0
            wn6 r0 = (defpackage.wn6) r0
            android.content.Context r1 = r0.g
            java.lang.Object r2 = r11.b0
            gr1 r2 = (defpackage.gr1) r2
            int r2 = r11.Z
            r3 = 3
            r4 = 2
            r5 = 1
            mm7 r6 = defpackage.mm7.a
            r7 = 0
            hr1 r8 = defpackage.hr1.U
            if (r2 == 0) goto L37
            if (r2 == r5) goto L2d
            if (r2 == r4) goto L27
            if (r2 != r3) goto L21
            defpackage.fy9.e(r12)
            goto Lb2
        L21:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r11)
            return r7
        L27:
            java.lang.Object r2 = r11.a0
            defpackage.fy9.e(r12)
            goto L8a
        L2d:
            java.lang.Object r2 = r11.a0
            gr1 r2 = (defpackage.gr1) r2
            defpackage.fy9.e(r12)     // Catch: java.lang.Throwable -> L35
            goto L61
        L35:
            r12 = move-exception
            goto L63
        L37:
            defpackage.fy9.e(r12)
            java.lang.Object r12 = r11.d0
            cn6 r12 = (defpackage.cn6) r12
            java.lang.Object r2 = r11.e0
            java.util.Set r2 = (java.util.Set) r2
            bn6 r9 = r0.i     // Catch: java.lang.Throwable -> L35
            r11.b0 = r7     // Catch: java.lang.Throwable -> L35
            r11.a0 = r7     // Catch: java.lang.Throwable -> L35
            r11.Z = r5     // Catch: java.lang.Throwable -> L35
            r9.getClass()     // Catch: java.lang.Throwable -> L35
            da2 r5 = defpackage.af2.a     // Catch: java.lang.Throwable -> L35
            o92 r5 = defpackage.o92.W     // Catch: java.lang.Throwable -> L35
            vj r10 = new vj     // Catch: java.lang.Throwable -> L35
            r10.<init>(r2, r12, r9, r7)     // Catch: java.lang.Throwable -> L35
            java.lang.Object r12 = defpackage.t7a.g(r5, r10, r11)     // Catch: java.lang.Throwable -> L35
            if (r12 != r8) goto L5d
            goto L5e
        L5d:
            r12 = r6
        L5e:
            if (r12 != r8) goto L61
            goto Lb1
        L61:
            r2 = r6
            goto L68
        L63:
            g66 r2 = new g66
            r2.<init>(r12)
        L68:
            boolean r12 = r2 instanceof defpackage.g66
            if (r12 != 0) goto L8a
            r12 = r2
            mm7 r12 = (defpackage.mm7) r12
            rq r12 = defpackage.c3a.a(r1)
            r5 = 2131820755(0x7f1100d3, float:1.9274234E38)
            java.lang.String r12 = r12.getString(r5)
            r12.getClass()
            r11.b0 = r7
            r11.a0 = r2
            r11.Z = r4
            java.lang.Object r12 = defpackage.wn6.e(r0, r12, r11)
            if (r12 != r8) goto L8a
            goto Lb1
        L8a:
            java.lang.Throwable r12 = defpackage.j66.a(r2)
            if (r12 == 0) goto Lb2
            java.lang.String r4 = "SettingsBackup"
            java.lang.String r5 = "restore failed"
            android.util.Log.e(r4, r5, r12)
            rq r12 = defpackage.c3a.a(r1)
            r1 = 2131820751(0x7f1100cf, float:1.9274226E38)
            java.lang.String r12 = r12.getString(r1)
            r12.getClass()
            r11.b0 = r7
            r11.a0 = r2
            r11.Z = r3
            java.lang.Object r11 = defpackage.wn6.e(r0, r12, r11)
            if (r11 != r8) goto Lb2
        Lb1:
            return r8
        Lb2:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf.F(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0080  */
    /* JADX WARN: Code duplicated, block: B:25:0x0081 A[Catch: all -> 0x0026, PHI: r1 r4 r7 r8
      0x0081: PHI (r1v3 java.lang.Object) = (r1v2 java.lang.Object), (r1v7 java.lang.Object) binds: [B:23:0x007e, B:15:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x0081: PHI (r4v7 ??) = (r4v12 ??), (r4v13 ??) binds: [B:23:0x007e, B:15:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x0081: PHI (r7v4 ??) = (r7v9 ??), (r7v10 ??) binds: [B:23:0x007e, B:15:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x0081: PHI (r8v3 u13) = (r8v2 u13), (r8v7 u13) binds: [B:23:0x007e, B:15:0x003d] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0026, blocks: (B:15:0x003d, B:25:0x0081, B:22:0x0070, B:27:0x008b, B:8:0x0022), top: B:42:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:27:0x008b A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #0 {all -> 0x0026, blocks: (B:15:0x003d, B:25:0x0081, B:22:0x0070, B:27:0x008b, B:8:0x0022), top: B:42:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:30:0x009c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2, types: [p00] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v2, types: [q81] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, q81] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object, q81] */
    /* JADX WARN: Type inference failed for: r7v1, types: [zm4] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, zm4] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object, zm4] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0089 -> B:22:0x0070). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x009c -> B:22:0x0070). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    private final java.lang.Object G(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.e0
            x83 r0 = (defpackage.x83) r0
            int r1 = r10.Z
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            hr1 r6 = defpackage.hr1.U
            if (r1 == 0) goto L41
            if (r1 == r4) goto L14
            if (r1 == r3) goto L2f
            if (r1 != r2) goto L29
        L14:
            java.lang.Object r1 = r10.a0
            java.lang.Object r4 = r10.c0
            q81 r4 = (defpackage.q81) r4
            java.lang.Object r7 = r10.b0
            zm4 r7 = (defpackage.zm4) r7
            java.lang.Object r8 = r10.d0
            u13 r8 = (defpackage.u13) r8
            defpackage.fy9.e(r11)     // Catch: java.lang.Throwable -> L26
            goto L70
        L26:
            r10 = move-exception
            goto La0
        L29:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r10)
            return r5
        L2f:
            java.lang.Object r1 = r10.a0
            java.lang.Object r4 = r10.c0
            q81 r4 = (defpackage.q81) r4
            java.lang.Object r7 = r10.b0
            zm4 r7 = (defpackage.zm4) r7
            java.lang.Object r8 = r10.d0
            u13 r8 = (defpackage.u13) r8
            defpackage.fy9.e(r11)     // Catch: java.lang.Throwable -> L26
            goto L81
        L41:
            defpackage.fy9.e(r11)
            java.lang.Object r11 = r10.d0
            r8 = r11
            u13 r8 = (defpackage.u13) r8
            zm4 r7 = new zm4
            r7.<init>()
            zs6 r11 = new zs6
            r11.<init>()
            r7.U = r11
            r11 = 6
            o90 r11 = defpackage.d58.a(r4, r5, r5, r11)
            java.lang.Object r1 = r7.H(r11, r0)     // Catch: java.lang.Throwable -> L9e
            r10.d0 = r8     // Catch: java.lang.Throwable -> L9e
            r10.b0 = r7     // Catch: java.lang.Throwable -> L9e
            r10.c0 = r11     // Catch: java.lang.Throwable -> L9e
            r10.a0 = r1     // Catch: java.lang.Throwable -> L9e
            r10.Z = r4     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r4 = r8.b(r1, r10)     // Catch: java.lang.Throwable -> L9e
            if (r4 != r6) goto L6f
            goto L9b
        L6f:
            r4 = r11
        L70:
            r10.d0 = r8     // Catch: java.lang.Throwable -> L26
            r10.b0 = r7     // Catch: java.lang.Throwable -> L26
            r10.c0 = r4     // Catch: java.lang.Throwable -> L26
            r10.a0 = r1     // Catch: java.lang.Throwable -> L26
            r10.Z = r3     // Catch: java.lang.Throwable -> L26
            java.lang.Object r11 = r4.o(r10)     // Catch: java.lang.Throwable -> L26
            if (r11 != r6) goto L81
            goto L9b
        L81:
            java.lang.Object r11 = r7.H(r4, r0)     // Catch: java.lang.Throwable -> L26
            boolean r9 = defpackage.oz3.d(r11, r1)     // Catch: java.lang.Throwable -> L26
            if (r9 != 0) goto L70
            r10.d0 = r8     // Catch: java.lang.Throwable -> L26
            r10.b0 = r7     // Catch: java.lang.Throwable -> L26
            r10.c0 = r4     // Catch: java.lang.Throwable -> L26
            r10.a0 = r11     // Catch: java.lang.Throwable -> L26
            r10.Z = r2     // Catch: java.lang.Throwable -> L26
            java.lang.Object r1 = r8.b(r11, r10)     // Catch: java.lang.Throwable -> L26
            if (r1 != r6) goto L9c
        L9b:
            return r6
        L9c:
            r1 = r11
            goto L70
        L9e:
            r10 = move-exception
            r4 = r11
        La0:
            java.lang.Object r11 = r7.U
            p00 r11 = (defpackage.p00) r11
            if (r11 == 0) goto La9
            r11.B(r4)
        La9:
            java.lang.Object r11 = r7.U
            p00 r11 = (defpackage.p00) r11
            if (r11 == 0) goto Lb0
            goto Lb5
        Lb0:
            java.lang.String r0 = "Called dispose on a manager that has been disposed of"
            defpackage.wr5.b(r0)
        Lb5:
            r11.p()
            r7.U = r5
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf.G(java.lang.Object):java.lang.Object");
    }

    private final Object H(Object obj) {
        int i = this.Z;
        if (i == 0) {
            fy9.e(obj);
            gr1 gr1Var = (gr1) this.a0;
            pq5 pq5Var = (pq5) this.b0;
            bi2 bi2Var = new bi2(gr1Var, (gb7) this.c0, (sh) this.d0, (ss5) this.e0, (rp1) null, 2);
            this.Z = 1;
            Object objB = w0a.b(pq5Var, bi2Var, this);
            hr1 hr1Var = hr1.U;
            if (objB == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x005f  */
    /* JADX WARN: Code duplicated, block: B:13:0x0076 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0077  */
    /* JADX WARN: Code duplicated, block: B:17:0x00af  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0077 -> B:15:0x0079). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    private final java.lang.Object I(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf.I(java.lang.Object):java.lang.Object");
    }

    private final Object J(Object obj) {
        int i = this.Z;
        if (i == 0) {
            fy9.e(obj);
            aq6 aq6Var = (aq6) this.a0;
            xq0 xq0Var = new xq0((q05) this.b0, (Context) this.c0, (String) this.d0, (String) this.e0, 7);
            this.Z = 1;
            Object objA = aq6Var.a(xq0Var, this);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        ev2.q();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d2  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0103, code lost:
    
        if (defpackage.t7a.g(r0, r2, r18) == r8) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object z(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf.z(java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) throws Throwable {
        int i = this.Y;
        hr1 hr1Var = hr1.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ((gf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return hr1Var;
            case 1:
                return ((gf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 2:
                return ((gf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 3:
                return ((gf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 4:
                return ((gf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 5:
                return ((gf) v((rp1) obj2, obj)).x(mm7Var);
            case 6:
                return ((gf) v((rp1) obj2, (jc0) obj)).x(mm7Var);
            case 7:
                return ((gf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 8:
                return ((gf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 9:
                return ((gf) v((rp1) obj2, (t13) obj)).x(mm7Var);
            case 10:
                return ((gf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 11:
                return ((gf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 12:
                return ((gf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 13:
                return ((gf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 14:
                return ((gf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 15:
                return ((gf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 16:
                return ((gf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 17:
                return ((gf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 18:
                return ((gf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 19:
                ((gf) v((rp1) obj2, (u13) obj)).x(mm7Var);
                return hr1Var;
            case 20:
                return ((gf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 21:
                return ((gf) v((rp1) obj2, (vf6) obj)).x(mm7Var);
            case 22:
                ((gf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return hr1Var;
            default:
                return ((gf) v((rp1) obj2, (gr1) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.e0;
        switch (i) {
            case 0:
                gf gfVar = new gf((eg) this.b0, (z83) this.c0, (jf) this.d0, (cb4) obj2, rp1Var, 0);
                gfVar.a0 = obj;
                return gfVar;
            case 1:
                gf gfVar2 = new gf((n93) this.d0, (eb0) obj2, rp1Var, 1);
                gfVar2.a0 = obj;
                return gfVar2;
            case 2:
                return new gf((qx0) this.c0, (j21) this.d0, (Long) obj2, rp1Var, 2);
            case 3:
                return new gf((hb4) this.a0, (oy4) this.b0, (fc7) this.c0, (rb7) this.d0, (qt3) obj2, rp1Var, 3);
            case 4:
                return new gf((g80) this.a0, (ac7) this.b0, (hb4) this.c0, (tc7) this.d0, (s95) obj2, rp1Var, 4);
            case 5:
                gf gfVar3 = new gf((List) this.d0, (ArrayList) obj2, rp1Var, 5);
                gfVar3.c0 = obj;
                return gfVar3;
            case 6:
                gf gfVar4 = new gf((h54) this.b0, this.c0, (p34) this.d0, (Charset) obj2, rp1Var, 6);
                gfVar4.a0 = obj;
                return gfVar4;
            case 7:
                return new gf((lj) this.a0, (xy6) this.b0, (List) this.c0, (gi5) this.d0, (fi5) obj2, rp1Var, 7);
            case 8:
                gf gfVar5 = new gf((j26) this.b0, (cv5) this.c0, (j26) this.d0, (j26) obj2, rp1Var, 8);
                gfVar5.a0 = obj;
                return gfVar5;
            case 9:
                gf gfVar6 = new gf((ek1) this.b0, (oy4) this.c0, (fi5) this.d0, (oy4) obj2, rp1Var, 9);
                gfVar6.a0 = obj;
                return gfVar6;
            case 10:
                gf gfVar7 = new gf((j55) this.b0, (r45) this.c0, (String) this.d0, (x55) obj2, rp1Var, 10);
                gfVar7.a0 = obj;
                return gfVar7;
            case 11:
                return new gf((ug5) this.a0, (boolean[]) this.b0, (dt7) this.c0, (oy4) this.d0, (oy4) obj2, rp1Var, 11);
            case 12:
                return new gf((z83) this.c0, (oy4) this.b0, (ug5) this.d0, this.a0, (gi5) obj2, rp1Var);
            case 13:
                return new gf((ct3) this.a0, (w06) this.b0, (gt6) this.c0, (sv4) this.d0, (lr3) obj2, rp1Var, 13);
            case 14:
                gf gfVar8 = new gf((s16) this.c0, (r16) this.d0, (fi) obj2, rp1Var, 14);
                gfVar8.a0 = obj;
                return gfVar8;
            case 15:
                return new gf((f26) this.a0, (lj) this.b0, (f26) this.c0, (gr1) this.d0, (lj) obj2, rp1Var, 15);
            case 16:
                return new gf((jg6) this.d0, this.a0, (fi7) obj2, rp1Var);
            case 17:
                return new gf((v94) this.a0, (oy4) this.b0, (gi5) this.c0, (fi5) this.d0, (fi5) obj2, rp1Var, 17);
            case 18:
                gf gfVar9 = new gf((wn6) this.c0, (cn6) this.d0, (Set) obj2, rp1Var, 18);
                gfVar9.b0 = obj;
                return gfVar9;
            case 19:
                gf gfVar10 = new gf((x83) obj2, rp1Var, 19);
                gfVar10.d0 = obj;
                return gfVar10;
            case 20:
                gf gfVar11 = new gf((pq5) this.b0, (gb7) this.c0, (sh) this.d0, (ss5) obj2, rp1Var, 20);
                gfVar11.a0 = obj;
                return gfVar11;
            case 21:
                gf gfVar12 = new gf((ih7) this.c0, (wf6) this.d0, (j26) obj2, rp1Var, 21);
                gfVar12.a0 = obj;
                return gfVar12;
            case 22:
                return new gf((aq6) this.a0, (q05) this.b0, (Context) this.c0, (String) this.d0, (String) obj2, rp1Var, 22);
            default:
                return new gf((File) obj2, rp1Var, 23);
        }
    }

    /* JADX WARN: Code duplicated, block: B:288:0x067c  */
    /* JADX WARN: Code duplicated, block: B:311:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:314:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:316:0x0706  */
    /* JADX WARN: Code duplicated, block: B:319:0x071f  */
    /* JADX WARN: Code duplicated, block: B:323:0x0728  */
    /* JADX WARN: Code duplicated, block: B:333:0x0754 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:334:0x0756  */
    /* JADX WARN: Code duplicated, block: B:337:0x075d  */
    /* JADX WARN: Code duplicated, block: B:340:0x0762  */
    /* JADX WARN: Code duplicated, block: B:343:0x077c  */
    /* JADX WARN: Code duplicated, block: B:345:0x0781  */
    /* JADX WARN: Code duplicated, block: B:346:0x0783  */
    /* JADX WARN: Code duplicated, block: B:349:0x078a  */
    /* JADX WARN: Code duplicated, block: B:352:0x078f  */
    /* JADX WARN: Code duplicated, block: B:355:0x07a8  */
    /* JADX WARN: Code duplicated, block: B:357:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:359:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:361:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:363:0x07bb  */
    /* JADX WARN: Code duplicated, block: B:365:0x07be  */
    /* JADX WARN: Code duplicated, block: B:367:0x07c1  */
    /* JADX WARN: Code duplicated, block: B:368:0x07c3  */
    /* JADX WARN: Code duplicated, block: B:370:0x07d1  */
    /* JADX WARN: Code duplicated, block: B:371:0x07d4  */
    /* JADX WARN: Code duplicated, block: B:373:0x07e2  */
    /* JADX WARN: Code duplicated, block: B:374:0x07e5  */
    /* JADX WARN: Code duplicated, block: B:376:0x07f3  */
    /* JADX WARN: Code duplicated, block: B:377:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:379:0x0804  */
    /* JADX WARN: Code duplicated, block: B:380:0x0807  */
    /* JADX WARN: Code duplicated, block: B:382:0x0815  */
    /* JADX WARN: Code duplicated, block: B:384:0x0819  */
    /* JADX WARN: Code duplicated, block: B:387:0x082f  */
    /* JADX WARN: Code duplicated, block: B:389:0x0834  */
    /* JADX WARN: Code duplicated, block: B:391:0x0837  */
    /* JADX WARN: Code duplicated, block: B:394:0x0849  */
    /* JADX WARN: Code duplicated, block: B:396:0x085d  */
    /* JADX WARN: Code duplicated, block: B:406:0x0878  */
    /* JADX WARN: Code duplicated, block: B:408:0x0888  */
    /* JADX WARN: Code duplicated, block: B:409:0x088d  */
    /* JADX WARN: Code duplicated, block: B:413:0x08a7  */
    /* JADX WARN: Code duplicated, block: B:439:0x0933 A[Catch: all -> 0x08f0, TRY_LEAVE, TryCatch #9 {all -> 0x08f0, blocks: (B:429:0x08ec, B:437:0x0922, B:439:0x0933, B:434:0x0902), top: B:496:0x08b8 }] */
    /* JADX WARN: Code duplicated, block: B:443:0x0950 A[Catch: all -> 0x09a9, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x09a9, blocks: (B:424:0x08d9, B:450:0x0979, B:443:0x0950), top: B:496:0x08b8 }] */
    /* JADX WARN: Code duplicated, block: B:459:0x09a8  */
    /* JADX WARN: Code duplicated, block: B:519:0x086d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:530:0x068e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:542:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:543:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:574:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:577:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:578:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0148 A[Catch: all -> 0x018c, TRY_LEAVE, TryCatch #7 {all -> 0x018c, blocks: (B:56:0x0140, B:58:0x0148), top: B:501:0x0140 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0171  */
    /* JADX WARN: Code duplicated, block: B:64:0x0178 A[Catch: all -> 0x005d, TryCatch #13 {all -> 0x005d, blocks: (B:19:0x0058, B:72:0x0191, B:24:0x0074, B:62:0x0172, B:64:0x0178, B:67:0x018b, B:27:0x0087), top: B:512:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:66:0x018a  */
    /* JADX WARN: Code duplicated, block: B:67:0x018b A[Catch: all -> 0x005d, TryCatch #13 {all -> 0x005d, blocks: (B:19:0x0058, B:72:0x0191, B:24:0x0074, B:62:0x0172, B:64:0x0178, B:67:0x018b, B:27:0x0087), top: B:512:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0190  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v176 */
    /* JADX WARN: Type inference failed for: r0v177 */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v50, types: [su] */
    /* JADX WARN: Type inference failed for: r1v51 */
    /* JADX WARN: Type inference failed for: r1v53 */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r1v55, types: [su] */
    /* JADX WARN: Type inference failed for: r1v57, types: [su] */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59, types: [ky6] */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r2v66 */
    /* JADX WARN: Type inference failed for: r2v75 */
    /* JADX WARN: Type inference failed for: r2v76 */
    /* JADX WARN: Type inference failed for: r2v77, types: [ky6] */
    /* JADX WARN: Type inference failed for: r2v86, types: [ky6] */
    /* JADX WARN: Type inference failed for: r2v87 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v3, types: [f14] */
    /* JADX WARN: Type inference failed for: r4v5, types: [f14, v04] */
    /* JADX WARN: Type inference failed for: r4v68 */
    /* JADX WARN: Type inference failed for: r4v69 */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v17 java.lang.Object, still in use, count: 2, list:
          (r11v17 java.lang.Object) from 0x06e9: PHI (r11 I:??) = (r11v6 java.lang.Object), (r11v17 java.lang.Object) binds: [B:305:0x06e8, B:537:0x06e9] A[DONT_GENERATE, DONT_INLINE]
          (r11v17 java.lang.Object) from 0x06da: CHECK_CAST (y31) (r11v17 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2668
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gf(jg6 jg6Var, Object obj, fi7 fi7Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 16;
        this.d0 = jg6Var;
        this.a0 = obj;
        this.e0 = fi7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gf(Object obj, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.e0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gf(Object obj, Object obj2, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.d0 = obj;
        this.e0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gf(Object obj, Object obj2, Object obj3, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.c0 = obj;
        this.d0 = obj2;
        this.e0 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gf(Object obj, Object obj2, Object obj3, Object obj4, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.b0 = obj;
        this.c0 = obj2;
        this.d0 = obj3;
        this.e0 = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gf(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = obj;
        this.b0 = obj2;
        this.c0 = obj3;
        this.d0 = obj4;
        this.e0 = obj5;
    }
}

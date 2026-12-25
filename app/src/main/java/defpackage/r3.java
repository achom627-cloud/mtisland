package defpackage;

import android.util.Log;
import com.pryshedko.mtisland.App;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r3 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r3(u10 u10Var, int i, rp1 rp1Var, int i2) {
        super(2, rp1Var);
        this.Y = i2;
        this.a0 = u10Var;
        this.Z = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) throws Throwable {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
            case 1:
                ((r3) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            case 2:
                ((r3) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            case 3:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
            case 4:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
            case 5:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
            case 6:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
            case 7:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
            case 8:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
            case 9:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
            case 10:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
            case 11:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
            case 12:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
            case 13:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
            case 14:
                ((r3) v(rp1Var, gr1Var)).x(mm7Var);
                return hr1.U;
            case 15:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
            case 16:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
            case 17:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
            case 18:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
            case 19:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
            case 20:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
            case 21:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
            case 22:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
            case 23:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
            case 24:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
            case 25:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
            case 26:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
            default:
                return ((r3) v(rp1Var, gr1Var)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.a0;
        switch (i) {
            case 0:
                return new r3((s3) obj2, rp1Var, 0);
            case 1:
                return new r3((q6) obj2, this.Z, rp1Var, 1);
            case 2:
                return new r3((z6) obj2, this.Z, rp1Var, 2);
            case 3:
                return new r3((j7) obj2, rp1Var, 3);
            case 4:
                return new r3((w7) obj2, rp1Var, 4);
            case 5:
                return new r3((App) obj2, rp1Var, 5);
            case 6:
                return new r3((d70) obj2, rp1Var, 6);
            case 7:
                return new r3((w80) obj2, rp1Var, 7);
            case 8:
                return new r3((gb0) obj2, rp1Var, 8);
            case 9:
                return new r3((kf0) obj2, rp1Var, 9);
            case 10:
                return new r3((hg0) obj2, rp1Var, 10);
            case 11:
                return new r3((kk0) obj2, rp1Var, 11);
            case 12:
                return new r3((xb) obj2, rp1Var, 12);
            case 13:
                return new r3((bp0) obj2, rp1Var, 13);
            case 14:
                return new r3((p61) obj2, rp1Var, 14);
            case 15:
                return new r3((c71) obj2, rp1Var, 15);
            case 16:
                return new r3((k81) obj2, rp1Var, 16);
            case 17:
                return new r3((a92) obj2, rp1Var, 17);
            case 18:
                return new r3((tn2) obj2, rp1Var, 18);
            case 19:
                return new r3((jo2) obj2, rp1Var, 19);
            case 20:
                return new r3((t13) obj2, rp1Var, 20);
            case 21:
                return new r3((g53) obj2, rp1Var, 21);
            case 22:
                return new r3((pt) obj2, rp1Var, 22);
            case 23:
                return new r3((qd3) obj2, rp1Var, 23);
            case 24:
                return new r3((wd3) obj2, rp1Var, 24);
            case 25:
                return new r3((yf3) obj2, rp1Var, 25);
            case 26:
                return new r3((qh3) obj2, rp1Var, 26);
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return new r3((sh3) obj2, rp1Var, 27);
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return new r3((vi3) obj2, rp1Var, 28);
            default:
                return new r3((pj3) obj2, rp1Var, 29);
        }
    }

    /* JADX WARN: Code duplicated, block: B:201:0x0326  */
    /* JADX WARN: Code duplicated, block: B:387:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:431:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [rp1] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.util.Map] */
    @Override // defpackage.u00
    public final Object x(Object obj) throws Throwable {
        List list;
        Object objK;
        Object objL;
        int i = this.Y;
        int i2 = 5;
        int i3 = 3;
        kl7 kl7Var = kl7.a;
        int i4 = 0;
        int i5 = 2;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        Object obj2 = this.a0;
        ?? arrayList = 0;
        arrayList = 0;
        switch (i) {
            case 0:
                s3 s3Var = (s3) obj2;
                int i6 = this.Z;
                if (i6 == 0) {
                    fy9.e(obj);
                    tz6 tz6Var = s3Var.a.t;
                    q3 q3Var = new q3(i5, i4, arrayList);
                    this.Z = 1;
                    if (pz9.l(tz6Var, q3Var, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i6 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                s3Var.d.b();
                return mm7Var;
            case 1:
                fy9.e(obj);
                q6 q6Var = (q6) obj2;
                f89.g(q6Var.e.m().a, false, true, new k41(this.Z, 1, q6Var.w));
                return mm7Var;
            case 2:
                fy9.e(obj);
                z6 z6Var = (z6) obj2;
                f89.g(z6Var.e.m().a, false, true, new gn0(7, this.Z, z6Var.w));
                return mm7Var;
            case 3:
                j7 j7Var = (j7) obj2;
                int i7 = this.Z;
                if (i7 != 0) {
                    if (i7 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                y31 y31Var = (y31) j7Var.p.U.getValue();
                if (y31Var != null && (list = y31Var.b) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj3 : list) {
                        if (((mr6) obj3).v == null) {
                            arrayList2.add(obj3);
                        }
                    }
                    arrayList = new ArrayList(ye1.r(arrayList2, 10));
                    int size = arrayList2.size();
                    while (i4 < size) {
                        Object obj4 = arrayList2.get(i4);
                        i4++;
                        arrayList.add(((mr6) obj4).c);
                    }
                }
                ?? r15 = arrayList;
                String strO = r15 != 0 ? df1.O(r15, ", ", null, null, null, 62) : "";
                dq6 dq6Var = j7Var.q;
                ql7 ql7Var = new ql7(strO);
                this.Z = 1;
                return dq6Var.b(ql7Var, this) == hr1Var ? hr1Var : mm7Var;
            case 4:
                int i8 = this.Z;
                if (i8 != 0) {
                    if (i8 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                dq6 dq6Var2 = ((w7) obj2).q;
                List list2 = td2.b;
                jl7 jl7Var = new jl7(td2.c(rh3.X));
                this.Z = 1;
                return dq6Var2.b(jl7Var, this) == hr1Var ? hr1Var : mm7Var;
            case 5:
                int i9 = this.Z;
                if (i9 != 0) {
                    if (i9 == 1) {
                        fy9.e(obj);
                        return obj;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                ir6 ir6Var = ((App) obj2).a0;
                if (ir6Var == null) {
                    oz3.i("shizukuUtil");
                    throw null;
                }
                g06 g06Var = ir6Var.c;
                q3 q3Var2 = new q3(i5, i5, arrayList);
                this.Z = 1;
                Object objL2 = pz9.l(g06Var, q3Var2, this);
                return objL2 == hr1Var ? hr1Var : objL2;
            case 6:
                int i10 = this.Z;
                if (i10 != 0) {
                    if (i10 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                cu4 cu4Var = ((d70) obj2).c;
                fb fbVar = cu4Var.b;
                this.Z = 1;
                ?? r2 = fbVar.d().a;
                du4 du4Var = du4.V;
                boolean zContainsKey = r2.containsKey(du4Var);
                if (bu4.a[((du4) fbVar.g.getValue()).ordinal()] == 1) {
                    Map map = fbVar.d().a;
                    du4 du4Var2 = du4.W;
                    if (map.containsKey(du4Var2)) {
                        du4Var = du4Var2;
                    }
                } else if (!zContainsKey) {
                    du4Var = du4.U;
                }
                Object objA = cu4.a(cu4Var, du4Var, this);
                if (objA != hr1Var) {
                    objA = mm7Var;
                }
                return objA == hr1Var ? hr1Var : mm7Var;
            case 7:
                w80 w80Var = (w80) obj2;
                int i11 = this.Z;
                if (i11 == 0) {
                    fy9.e(obj);
                    t13 t13VarI = pz9.i(new q52(w80Var.c.a.v(), rv2.f0, 0));
                    this.Z = 1;
                    objK = pz9.k(t13VarI, this);
                    if (objK == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i11 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                    objK = obj;
                }
                nv2 nv2Var = (nv2) objK;
                if (!nv2Var.a) {
                    return mm7Var;
                }
                w80Var.g.r(nv2Var.e());
                return mm7Var;
            case 8:
                int i12 = this.Z;
                if (i12 != 0) {
                    if (i12 == 1) {
                        fy9.e(obj);
                        return obj;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                ob0 ob0Var = (ob0) ((gb0) obj2).V;
                this.Z = 1;
                nb0 nb0Var = ob0.a;
                Object objH = ob0Var.h(1, this);
                return objH == hr1Var ? hr1Var : objH;
            case 9:
                int i13 = this.Z;
                if (i13 != 0) {
                    if (i13 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                kf0 kf0Var = (kf0) obj2;
                he0 he0Var = kf0Var.d0;
                ef efVar = new ef(i3, kf0Var);
                this.Z = 1;
                return he0Var.a(efVar, this) == hr1Var ? hr1Var : mm7Var;
            case 10:
                int i14 = this.Z;
                if (i14 != 0) {
                    if (i14 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                this.Z = 1;
                Log.d("CXCP", "CameraBackends#shutdown");
                LinkedHashMap linkedHashMap = ((hg0) obj2).c;
                ArrayList arrayList3 = new ArrayList(linkedHashMap.size());
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    re0 re0Var = (re0) ((Map.Entry) it.next()).getValue();
                    re0Var.getClass();
                    Log.d("CXCP", "Camera2Backend#shutdownAsync");
                    l69.c(re0Var.b.e, null);
                    arrayList3.add(t7a.b(re0Var.a.a, null, new q(re0Var, (rp1) arrayList, 18), 3));
                }
                Object objB = y4a.b(arrayList3, this);
                if (objB != hr1Var) {
                    objB = mm7Var;
                }
                return objB == hr1Var ? hr1Var : mm7Var;
            case 11:
                int i15 = this.Z;
                if (i15 == 0) {
                    fy9.e(obj);
                    ei1 ei1Var = (ei1) ((kk0) obj2).h;
                    this.Z = 1;
                    if (ei1Var.k(this) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i15 != 1) {
                    if (i15 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                this.Z = 2;
                if (u99.b(2000L, this) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            case 12:
                xb xbVar = (xb) obj2;
                int i16 = this.Z;
                if (i16 != 0) {
                    if (i16 == 1) {
                        fy9.e(obj);
                        objL = obj;
                    } else {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                fy9.e(obj);
                tz6 tz6Var2 = xbVar.t;
                q3 q3Var3 = new q3(i5, i2, arrayList);
                this.Z = 1;
                objL = pz9.l(tz6Var2, q3Var3, this);
                if (objL == hr1Var) {
                    return hr1Var;
                }
                zj0 zj0Var = (zj0) objL;
                if (zj0Var instanceof ek0) {
                    return new cc5(xbVar, null, 2);
                }
                if (zj0Var instanceof dk0) {
                    xbVar.a();
                    return new cc5(null, ((dk0) zj0Var).a, 1);
                }
                if (zj0Var instanceof ck0) {
                    xbVar.a();
                    return new cc5(null, ((ck0) zj0Var).i, 1);
                }
                if (zj0Var instanceof lk0) {
                    xbVar.a();
                    e83.z(zj0Var, "Unexpected CameraState: ");
                } else {
                    ev2.m();
                }
                return null;
            case 13:
                sy1 sy1Var = ((bp0) obj2).b;
                int i17 = this.Z;
                if (i17 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    if (sy1Var.w(cm.U, this) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i17 == 1) {
                    fy9.e(obj);
                } else {
                    if (i17 == 2) {
                        fy9.e(obj);
                        this.Z = 3;
                        if (sy1Var.v(0.0f, this) != hr1Var) {
                            this.Z = 4;
                            if (sy1Var.x(g70.V, this) != hr1Var) {
                            }
                        }
                        return hr1Var;
                    }
                    if (i17 == 3) {
                        fy9.e(obj);
                        this.Z = 4;
                        if (sy1Var.x(g70.V, this) != hr1Var) {
                        }
                        return hr1Var;
                    }
                    if (i17 != 4) {
                        if (i17 == 5) {
                            fy9.e(obj);
                            return mm7Var;
                        }
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                this.Z = 5;
                if (sy1Var.y(false, this) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
                this.Z = 2;
                if (sy1Var.u(am.W, this) != hr1Var) {
                    this.Z = 3;
                    if (sy1Var.v(0.0f, this) != hr1Var) {
                        this.Z = 4;
                        if (sy1Var.x(g70.V, this) != hr1Var) {
                            this.Z = 5;
                            if (sy1Var.y(false, this) != hr1Var) {
                                return mm7Var;
                            }
                        }
                    }
                }
                return hr1Var;
            case 14:
                int i18 = this.Z;
                if (i18 != 0) {
                    if (i18 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        fy9.e(obj);
                        ev2.q();
                    }
                    return null;
                }
                fy9.e(obj);
                p61 p61Var = (p61) obj2;
                tz6 tz6Var3 = p61Var.i;
                ef efVar2 = new ef(7, p61Var);
                this.Z = 1;
                tz6Var3.a(efVar2, this);
                return hr1Var;
            case 15:
                c71 c71Var = (c71) obj2;
                int i19 = this.Z;
                if (i19 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    if (u99.b(200L, this) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i19 != 1) {
                    if (i19 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                c71Var.c.p().c((mr6) c71Var.f.getValue());
                dq6 dq6Var3 = c71Var.d;
                this.Z = 2;
                if (dq6Var3.b(kl7Var, this) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            case 16:
                int i20 = this.Z;
                if (i20 != 0) {
                    if (i20 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                dq6 dq6Var4 = ((k81) obj2).f;
                List list3 = rd2.b;
                jl7 jl7Var2 = new jl7(rd2.c(-16777216));
                this.Z = 1;
                return dq6Var4.b(jl7Var2, this) == hr1Var ? hr1Var : mm7Var;
            case 17:
                int i21 = this.Z;
                if (i21 != 0) {
                    if (i21 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                h26 h26Var = new h26();
                h26 h26Var2 = new h26();
                h26 h26Var3 = new h26();
                a92 a92Var = (a92) obj2;
                dq6 dq6Var5 = a92Var.i0.a;
                xq0 xq0Var = new xq0(h26Var, h26Var2, h26Var3, a92Var, 4);
                this.Z = 1;
                dq6Var5.a(xq0Var, this);
                return hr1Var;
            case 18:
                int i22 = this.Z;
                if (i22 == 0) {
                    fy9.e(obj);
                    dq6 dq6Var6 = ((tn2) obj2).c;
                    this.Z = 1;
                    return dq6Var6.b(kl7Var, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i22 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 19:
                int i23 = this.Z;
                if (i23 == 0) {
                    fy9.e(obj);
                    dq6 dq6Var7 = ((jo2) obj2).c;
                    this.Z = 1;
                    return dq6Var7.b(kl7Var, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i23 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 20:
                int i24 = this.Z;
                if (i24 != 0) {
                    if (i24 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                this.Z = 1;
                Object objA2 = ((t13) obj2).a(o45.U, this);
                if (objA2 != hr1Var) {
                    objA2 = mm7Var;
                }
                return objA2 == hr1Var ? hr1Var : mm7Var;
            case 21:
                int i25 = this.Z;
                if (i25 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    return l7a.b((g53) obj2, null, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i25 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 22:
                int i26 = this.Z;
                if (i26 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    return ((pt) obj2).b(this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i26 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 23:
                int i27 = this.Z;
                if (i27 != 0) {
                    if (i27 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                dq6 dq6Var8 = ((qd3) obj2).c;
                jl7 jl7Var3 = new jl7("unlock_pro/");
                this.Z = 1;
                return dq6Var8.b(jl7Var3, this) == hr1Var ? hr1Var : mm7Var;
            case 24:
                wd3 wd3Var = (wd3) obj2;
                int i28 = this.Z;
                if (i28 == 0) {
                    fy9.e(obj);
                    lj ljVar = wd3Var.j0;
                    Float f = new Float(0.0f);
                    this.Z = 1;
                    if (ljVar.h(this, f) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i28 != 1) {
                    if (i28 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                if (wd3Var.i0 == null) {
                    return mm7Var;
                }
                lj ljVar2 = wd3Var.j0;
                Float f2 = new Float(314.15927f);
                iv3 iv3VarB = u2a.b(u2a.f(60000, 0, nm2.d, 2), c46.U, 0L, 4);
                this.Z = 2;
                if (lj.c(ljVar2, f2, iv3VarB, null, null, this, 12) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            case 25:
                yf3 yf3Var = (yf3) obj2;
                int i29 = this.Z;
                if (i29 == 0) {
                    fy9.e(obj);
                    p01 p01Var = yf3Var.a;
                    if (p01Var != null) {
                        this.Z = 1;
                        p01Var.l();
                        if (mm7Var != hr1Var) {
                        }
                    }
                    return hr1Var;
                }
                if (i29 != 1) {
                    if (i29 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                p01 p01Var2 = yf3Var.b;
                if (p01Var2 == null) {
                    return mm7Var;
                }
                this.Z = 2;
                p01Var2.l();
                if (mm7Var != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            case 26:
                int i30 = this.Z;
                if (i30 == 0) {
                    fy9.e(obj);
                    dq6 dq6Var9 = ((qh3) obj2).b;
                    this.Z = 1;
                    return dq6Var9.b(kl7Var, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i30 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                int i31 = this.Z;
                if (i31 == 0) {
                    fy9.e(obj);
                    dq6 dq6Var10 = ((sh3) obj2).b;
                    this.Z = 1;
                    return dq6Var10.b(kl7Var, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i31 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                sy1 sy1Var2 = ((vi3) obj2).b;
                int i32 = this.Z;
                if (i32 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    if (sy1Var2.l(true, this) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i32 == 1) {
                    fy9.e(obj);
                } else {
                    if (i32 != 2) {
                        if (i32 == 3) {
                            fy9.e(obj);
                            return mm7Var;
                        }
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                this.Z = 3;
                if (sy1Var2.j(true, this) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
                this.Z = 2;
                if (sy1Var2.i(true, this) != hr1Var) {
                    this.Z = 3;
                    if (sy1Var2.j(true, this) != hr1Var) {
                        return mm7Var;
                    }
                }
                return hr1Var;
            default:
                int i33 = this.Z;
                if (i33 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    return ((pj3) obj2).a(false, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i33 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r3(Object obj, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = obj;
    }
}

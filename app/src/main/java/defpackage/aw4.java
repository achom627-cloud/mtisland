package defpackage;

import android.app.RemoteAction;
import android.content.Context;
import android.view.textclassifier.TextClassification;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.widget.WidgetPickerActivity;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class aw4 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ aw4(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0357 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x0359 A[LOOP:3: B:111:0x0323->B:124:0x0359, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:179:0x0495  */
    /* JADX WARN: Code duplicated, block: B:189:0x04aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:192:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:304:0x0766 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:305:0x0768 A[Catch: all -> 0x0785, LOOP:9: B:295:0x073c->B:305:0x0768, LOOP_END, TryCatch #2 {, blocks: (B:292:0x0727, B:295:0x073c, B:297:0x0748, B:299:0x0752, B:301:0x0758, B:302:0x0760, B:305:0x0768, B:306:0x076b, B:308:0x0771, B:310:0x0777), top: B:322:0x0727 }] */
    /* JADX WARN: Code duplicated, block: B:332:0x035c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:357:0x076b A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:192:0x04b1, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        char c;
        char c2;
        Object objU;
        int i;
        char c3 = 7;
        ul0 ul0VarY = null;
        il6Var = null;
        il6Var = null;
        il6Var = null;
        il6 il6Var = null;
        t04 t04Var = null;
        int i2 = 2;
        int i3 = 3;
        switch (this.U) {
            case 0:
                ew4 ew4Var = (ew4) this.V;
                Set set = (Set) obj;
                j26 j26Var = new j26();
                synchronized (ew4Var.b) {
                    hy4 hy4Var = ew4Var.c;
                    ni niVar = new ni(28, set, ew4Var, j26Var);
                    qj7.f(1, niVar);
                    Object[] objArr = hy4Var.b;
                    long[] jArr = hy4Var.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i4 = 0;
                        while (true) {
                            long j = jArr[i4];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i5 = 8 - ((~(i4 - length)) >>> 31);
                                for (int i6 = 0; i6 < i5; i6++) {
                                    if ((j & 255) < 128) {
                                        niVar.n(objArr[(i4 << 3) + i6]);
                                    }
                                    j >>= 8;
                                }
                                if (i5 == 8) {
                                    if (i4 != length) {
                                        i4++;
                                    }
                                }
                            } else if (i4 != length) {
                                i4++;
                            }
                        }
                    }
                    List list = (List) j26Var.U;
                    if (list != null) {
                        int size = list.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            ((il6) list.get(i7)).c(mm7.a);
                        }
                    }
                }
                return mm7.a;
            case 1:
                g65 g65Var = (g65) this.V;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ln4.b(g65Var, null, null, null, "notesViewMode", null, t29.e, ra3Var, 1597440, 46);
                } else {
                    ra3Var.U();
                }
                return mm7.a;
            case 2:
                q65 q65Var = (q65) this.V;
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                if (!r27.G(str) || !r27.G(str2)) {
                    j55 j55Var = q65Var.c;
                    j55Var.getClass();
                    t7a.e(j55Var.c, null, null, new h55(j55Var, str, str2, System.currentTimeMillis(), (rp1) null), 3);
                }
                return mm7.a;
            case 3:
                ((Integer) obj2).getClass();
                w59.a((us6) this.V, (ra3) obj, hv9.j(9));
                return mm7.a;
            case 4:
                b75 b75Var = (b75) this.V;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    nc7.b(p6a.c(R.string.notification_text_field_placeholder, ra3Var2), null, b75Var.g, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ze9.n(((hn4) ra3Var2.j(jn4.a)).b.k, b75Var.i), ra3Var2, 0, 0, 131066);
                } else {
                    ra3Var2.U();
                }
                return mm7.a;
            case 5:
                qz6 qz6Var = (qz6) this.V;
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    od9.b(((ef1) qz6Var.getValue()).a, ra3Var3, 0);
                } else {
                    ra3Var3.U();
                }
                return mm7.a;
            case 6:
                ((Integer) obj2).getClass();
                ia9.b((mk5) this.V, (ra3) obj, hv9.j(7));
                return mm7.a;
            case 7:
                ((Integer) obj2).getClass();
                ((nr5) this.V).a(hv9.j(1), (ra3) obj);
                return mm7.a;
            case 8:
                ((Integer) obj2).getClass();
                yr9.a((qc3) this.V, (ra3) obj, hv9.j(9));
                return mm7.a;
            case 9:
                s16 s16Var = (s16) this.V;
                Set set2 = (Set) obj;
                synchronized (s16Var.c) {
                    try {
                        if (((p16) s16Var.u.getValue()).compareTo(p16.Y) >= 0) {
                            iy4 iy4Var = s16Var.h;
                            if (set2 instanceof tb6) {
                                iy4 iy4Var2 = ((tb6) set2).U;
                                Object[] objArr2 = iy4Var2.b;
                                long[] jArr2 = iy4Var2.a;
                                int length2 = jArr2.length - 2;
                                if (length2 >= 0) {
                                    int i8 = 0;
                                    while (true) {
                                        long j2 = jArr2[i8];
                                        if ((((~j2) << c3) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i9 = 8 - ((~(i8 - length2)) >>> 31);
                                            int i10 = 0;
                                            while (i10 < i9) {
                                                if ((j2 & 255) < 128) {
                                                    Object obj3 = objArr2[(i8 << 3) + i10];
                                                    c2 = c3;
                                                    if (!(obj3 instanceof a07) || ((a07) obj3).g(1)) {
                                                        iy4Var.a(obj3);
                                                    }
                                                } else {
                                                    c2 = c3;
                                                }
                                                j2 >>= 8;
                                                i10++;
                                                c3 = c2;
                                            }
                                            c = c3;
                                            if (i9 == 8) {
                                            }
                                        } else {
                                            c = c3;
                                        }
                                        if (i8 != length2) {
                                            i8++;
                                            c3 = c;
                                        }
                                    }
                                }
                            } else {
                                for (Object obj4 : set2) {
                                    if (!(obj4 instanceof a07) || ((a07) obj4).g(1)) {
                                        iy4Var.a(obj4);
                                    }
                                }
                            }
                            ul0VarY = s16Var.y();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                if (ul0VarY != null) {
                    ((wl0) ul0VarY).j(mm7.a);
                }
                return mm7.a;
            case 10:
                u96 u96Var = (u96) this.V;
                int iIntValue4 = ((Integer) obj).intValue();
                vq1 vq1Var = (vq1) obj2;
                wq1 key = vq1Var.getKey();
                vq1 vq1VarQ = u96Var.Y.Q(key);
                if (key == m7a.d0) {
                    t04 t04Var2 = (t04) vq1VarQ;
                    t04 parent = (t04) vq1Var;
                    while (parent != null) {
                        if (parent != t04Var2 && (parent instanceof cc6)) {
                            qa1 qa1VarP = ((cc6) parent).P();
                            parent = qa1VarP != null ? qa1VarP.getParent() : null;
                        } else {
                            t04Var = parent;
                            if (t04Var == t04Var2) {
                                throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + t04Var + ", expected child of " + t04Var2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                            }
                            if (t04Var2 != null) {
                                iIntValue4++;
                            }
                        }
                    }
                    if (t04Var == t04Var2) {
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + t04Var + ", expected child of " + t04Var2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                    if (t04Var2 != null) {
                        iIntValue4++;
                    }
                } else if (vq1Var != vq1VarQ) {
                    iIntValue4 = Integer.MIN_VALUE;
                } else {
                    iIntValue4++;
                }
                return Integer.valueOf(iIntValue4);
            case 11:
                vd6 vd6Var = (vd6) this.V;
                ra3 ra3Var4 = (ra3) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (ra3Var4.R(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    uq3.a(vd6Var.b ? w58.b() : gp8.a(), null, nt6.i(iu4.b, 14.0f), 0L, ra3Var4, 432, 8);
                } else {
                    ra3Var4.U();
                }
                return mm7.a;
            case 12:
                i26 i26Var = (i26) this.V;
                ((lq5) obj).a();
                i26Var.U = ((p95) obj2).a;
                return mm7.a;
            case 13:
                wn6 wn6Var = (wn6) this.V;
                ra3 ra3Var5 = (ra3) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                lo8 lo8Var = wk1.a;
                if (ra3Var5.R(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    boolean zH = ra3Var5.h(wn6Var);
                    Object objO = ra3Var5.O();
                    if (zH || objO == lo8Var) {
                        objO = new pn6(wn6Var, i2);
                        ra3Var5.k0(objO);
                    }
                    x83 x83Var = (x83) objO;
                    boolean zH2 = ra3Var5.h(wn6Var);
                    Object objO2 = ra3Var5.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new pn6(wn6Var, i3);
                        ra3Var5.k0(objO2);
                    }
                    r2a.b(x83Var, (x83) objO2, ra3Var5, 0);
                } else {
                    ra3Var5.U();
                }
                return mm7.a;
            case 14:
                zm4 zm4Var = (zm4) this.V;
                ra3 ra3Var6 = (ra3) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (ra3Var6.R(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    nc7.b(p6a.c(((Integer) zm4Var.U).intValue(), ra3Var6), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ra3Var6, 0, 0, 262142);
                } else {
                    ra3Var6.U();
                }
                return mm7.a;
            case 15:
                zs6 zs6Var = (zs6) this.V;
                Set set3 = (Set) obj;
                synchronized (zs6Var.b) {
                    try {
                        iy4 iy4Var3 = zs6Var.e;
                        if (iy4Var3 != null) {
                            Object[] objArr3 = iy4Var3.b;
                            long[] jArr3 = iy4Var3.a;
                            int length3 = jArr3.length - 2;
                            if (length3 >= 0) {
                                int i11 = 0;
                                while (true) {
                                    long j3 = jArr3[i11];
                                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i12 = 8 - ((~(i11 - length3)) >>> 31);
                                        int i13 = 0;
                                        while (true) {
                                            if (i13 < i12) {
                                                if ((j3 & 255) >= 128 || !set3.contains(objArr3[(i11 << 3) + i13])) {
                                                    j3 >>= 8;
                                                    i13++;
                                                } else {
                                                    il6Var = zs6Var.g;
                                                }
                                            } else if (i12 == 8) {
                                                if (i11 != length3) {
                                                    i11++;
                                                }
                                            }
                                        }
                                    } else if (i11 != length3) {
                                        i11++;
                                    }
                                }
                            }
                        } else if (df1.y(set3, zs6Var.c)) {
                            il6Var = zs6Var.g;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (il6Var != null) {
                    il6Var.c(mm7.a);
                }
                return mm7.a;
            case 16:
                xw6 xw6Var = (xw6) this.V;
                Set set4 = (Set) obj;
                AtomicReference atomicReference = xw6Var.b;
                while (true) {
                    Object obj5 = atomicReference.get();
                    if (obj5 == null) {
                        objU = set4;
                    } else if (obj5 instanceof Set) {
                        objU = qz8.l(obj5, set4);
                    } else {
                        if (!(obj5 instanceof List)) {
                            al1.b("Unexpected notification");
                            ev2.q();
                            return null;
                        }
                        objU = df1.U((Collection) obj5, qz8.k(set4));
                    }
                    do {
                        if (atomicReference.compareAndSet(obj5, objU)) {
                            if (xw6Var.c()) {
                                xw6Var.a.n(new fa5(23, xw6Var));
                            }
                            return mm7.a;
                        }
                    } while (atomicReference.get() == obj5);
                }
                break;
            case 17:
                l07 l07Var = (l07) this.V;
                ra3 ra3Var7 = (ra3) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (ra3Var7.R(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    int iOrdinal = l07Var.ordinal();
                    if (iOrdinal == 0) {
                        i = R.string.status_bar_hiding_collapsed;
                    } else if (iOrdinal == 1) {
                        i = R.string.status_bar_hiding_mini;
                    } else {
                        if (iOrdinal != 2) {
                            ev2.m();
                            return null;
                        }
                        i = R.string.status_bar_hiding_expanded;
                    }
                    vt5.c(i, ra3Var7, 0);
                } else {
                    ra3Var7.U();
                }
                return mm7.a;
            case 18:
                p00 p00Var = (p00) this.V;
                String str3 = (String) obj;
                List list2 = (List) obj2;
                str3.getClass();
                list2.getClass();
                p00Var.d(str3, list2);
                return mm7.a;
            case 19:
                char[] cArr = (char[]) this.V;
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                charSequence.getClass();
                int iF = r27.F(charSequence, cArr, iIntValue9, false);
                if (iF < 0) {
                    return null;
                }
                return new ch5(Integer.valueOf(iF), 1);
            case 20:
                TextClassification textClassification = (TextClassification) this.V;
                ra3 ra3Var8 = (ra3) obj;
                ((Integer) obj2).intValue();
                ra3Var8.a0(950061013);
                String strValueOf = String.valueOf(textClassification.getLabel());
                ra3Var8.p(false);
                return strValueOf;
            case 21:
                RemoteAction remoteAction = (RemoteAction) this.V;
                ra3 ra3Var9 = (ra3) obj;
                ((Integer) obj2).intValue();
                ra3Var9.a0(-1376593684);
                String string = remoteAction.getTitle().toString();
                ra3Var9.p(false);
                return string;
            case 22:
                al7 al7Var = (al7) this.V;
                String str4 = (String) obj;
                List list3 = (List) obj2;
                str4.getClass();
                list3.getClass();
                al7Var.i.d(str4, list3);
                return mm7.a;
            case 23:
                pu5 pu5Var = (pu5) this.V;
                ra3 ra3Var10 = (ra3) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                if (ra3Var10.R(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    String strC = p6a.c(pu5Var.b, ra3Var10);
                    i07 i07Var = jn4.a;
                    nc7.b(strC, null, ((hn4) ra3Var10.j(i07Var)).a.q, null, 0L, null, null, 0L, new z87(5), 0L, 2, false, 3, 0, ((hn4) ra3Var10.j(i07Var)).b.n, ra3Var10, 0, 24960, 109562);
                } else {
                    ra3Var10.U();
                }
                return mm7.a;
            case 24:
                ha5 ha5Var = (ha5) this.V;
                String str5 = (String) obj;
                List list4 = (List) obj2;
                str5.getClass();
                list4.getClass();
                if (!"Content-Length".equals(str5) && !"Content-Type".equals(str5)) {
                    if (yq7.a.contains(str5)) {
                        Iterator it = list4.iterator();
                        while (it.hasNext()) {
                            ha5Var.k(str5, (String) it.next());
                        }
                    } else {
                        ha5Var.k(str5, df1.O(list4, "Cookie".equals(str5) ? "; " : ",", null, null, null, 62));
                    }
                }
                return mm7.a;
            case 25:
                WidgetPickerActivity widgetPickerActivity = (WidgetPickerActivity) this.V;
                ra3 ra3Var11 = (ra3) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                int i14 = WidgetPickerActivity.A0;
                if (ra3Var11.R(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    e39.a(xq7.a.a(a5a.c(widgetPickerActivity.x().h.k, ra3Var11).getValue()), i29.c(1689800188, new vq3(a5a.b(widgetPickerActivity.x().d.b(), 0, null, ra3Var11, 48, 2), a5a.b(widgetPickerActivity.x().d.a(), 0, null, ra3Var11, 48, 2), widgetPickerActivity, sj8.b((Context) ra3Var11.j(id.b)), 19), ra3Var11), ra3Var11, 56);
                } else {
                    ra3Var11.U();
                }
                return mm7.a;
            case 26:
                return new lx3(((long) ((z20) this.V).a(0, (int) (((tx3) obj).a >> 32), (d64) obj2)) << 32);
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return new lx3(((long) ((a30) this.V).a(0, (int) (((tx3) obj).a & 4294967295L))) & 4294967295L);
            default:
                return new lx3(((o9) this.V).a(0L, ((tx3) obj).a, (d64) obj2));
        }
    }

    public /* synthetic */ aw4(Object obj, int i, int i2) {
        this.U = i2;
        this.V = obj;
    }
}

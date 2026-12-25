package defpackage;

import android.media.session.MediaController;
import android.net.Uri;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wc3 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wc3(j26 j26Var, Object obj, Object obj2, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = j26Var;
        this.Z = obj;
        this.b0 = obj2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) throws dz {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((wc3) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            case 1:
                return ((wc3) v(rp1Var, gr1Var)).x(mm7Var);
            case 2:
                ((wc3) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            case 3:
                return ((wc3) v(rp1Var, gr1Var)).x(mm7Var);
            case 4:
                ((wc3) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            case 5:
                return ((wc3) v(rp1Var, gr1Var)).x(mm7Var);
            case 6:
                ((wc3) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            case 7:
                ((wc3) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            case 8:
                ((wc3) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            case 9:
                ((wc3) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            case 10:
                return ((wc3) v(rp1Var, gr1Var)).x(mm7Var);
            case 11:
                return ((wc3) v(rp1Var, gr1Var)).x(mm7Var);
            default:
                ((wc3) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.b0;
        Object obj3 = this.a0;
        switch (i) {
            case 0:
                wc3 wc3Var = new wc3((j26) obj3, (z83) obj2, rp1Var, 0);
                wc3Var.Z = obj;
                return wc3Var;
            case 1:
                wc3 wc3Var2 = new wc3((pq5) obj3, (ka7) obj2, rp1Var, 1);
                wc3Var2.Z = obj;
                return wc3Var2;
            case 2:
                return new wc3((j26) obj3, this.Z, obj2, rp1Var, 2);
            case 3:
                return new wc3((j26) obj3, this.Z, obj2, rp1Var, 3);
            case 4:
                return new wc3((j26) obj3, this.Z, obj2, rp1Var, 4);
            case 5:
                return new wc3((j26) obj3, this.Z, obj2, rp1Var, 5);
            case 6:
                wc3 wc3Var3 = new wc3((j55) obj3, (r45) obj2, rp1Var, 6);
                wc3Var3.Z = obj;
                return wc3Var3;
            case 7:
                wc3 wc3Var4 = new wc3((r43) obj3, (bx6) obj2, rp1Var, 7);
                wc3Var4.Z = obj;
                return wc3Var4;
            case 8:
                return new wc3((List) this.Z, (tw6) obj3, (vw6) obj2, rp1Var, 8);
            case 9:
                return new wc3((tw6) this.Z, (vw6) obj3, (String) obj2, rp1Var, 9);
            case 10:
                wc3 wc3Var5 = new wc3((bn6) obj3, (Uri) obj2, rp1Var, 10);
                wc3Var5.Z = obj;
                return wc3Var5;
            case 11:
                wc3 wc3Var6 = new wc3((ir6) obj3, (String) obj2, rp1Var, 11);
                wc3Var6.Z = obj;
                return wc3Var6;
            default:
                return new wc3((oy4) this.Z, (oy4) obj3, (oy4) obj2, rp1Var, 12);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) throws dz {
        Object g66Var;
        String str;
        Object g66Var2;
        int i = this.Y;
        int i2 = 3;
        int i3 = 0;
        int i4 = 1;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.a0;
        Object obj3 = this.b0;
        switch (i) {
            case 0:
                gr1 gr1Var = (gr1) this.Z;
                fy9.e(obj);
                pz9.p(new g23(pz9.i(pz9.h(a5a.o(new rz(5, (j26) obj2)), 300L)), new sz((z83) obj3, (rp1) null, 6), i2), gr1Var);
                return mm7Var;
            case 1:
                fy9.e(obj);
                gr1 gr1Var2 = (gr1) this.Z;
                pq5 pq5Var = (pq5) obj2;
                ka7 ka7Var = (ka7) obj3;
                jq1 jq1Var = new jq1(pq5Var, ka7Var, z2 ? 1 : 0, i4);
                jr1 jr1Var = jr1.X;
                t7a.e(gr1Var2, null, jr1Var, jq1Var, 1);
                return t7a.e(gr1Var2, null, jr1Var, new jq1(pq5Var, ka7Var, z ? 1 : 0, 2), 1);
            case 2:
                fy9.e(obj);
                j26 j26Var = (j26) obj2;
                xo4 xo4Var = (xo4) obj3;
                Iterator it = ((Iterable) j26Var.U).iterator();
                while (it.hasNext()) {
                    ((MediaController) it.next()).unregisterCallback(xo4Var);
                }
                List list = (List) this.Z;
                j26Var.U = list;
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    ((MediaController) it2.next()).registerCallback(xo4Var);
                }
                return mm7Var;
            case 3:
                oo4 oo4Var = (oo4) this.Z;
                fy9.e(obj);
                j26 j26Var2 = (j26) obj2;
                MediaController mediaController = (MediaController) j26Var2.U;
                if (mediaController != null) {
                    mediaController.unregisterCallback(oo4Var);
                }
                MediaController mediaController2 = (MediaController) obj3;
                j26Var2.U = mediaController2;
                if (mediaController2 == null) {
                    return null;
                }
                mediaController2.registerCallback(oo4Var);
                return mm7Var;
            case 4:
                fy9.e(obj);
                j26 j26Var3 = (j26) obj2;
                np4 np4Var = (np4) obj3;
                Iterator it3 = ((Iterable) j26Var3.U).iterator();
                while (it3.hasNext()) {
                    ((MediaController) it3.next()).unregisterCallback(np4Var);
                }
                List list2 = (List) this.Z;
                j26Var3.U = list2;
                Iterator it4 = list2.iterator();
                while (it4.hasNext()) {
                    ((MediaController) it4.next()).registerCallback(np4Var);
                }
                return mm7Var;
            case 5:
                gp4 gp4Var = (gp4) this.Z;
                fy9.e(obj);
                j26 j26Var4 = (j26) obj2;
                MediaController mediaController3 = (MediaController) j26Var4.U;
                if (mediaController3 != null) {
                    mediaController3.unregisterCallback(gp4Var);
                }
                MediaController mediaController4 = (MediaController) obj3;
                j26Var4.U = mediaController4;
                if (mediaController4 == null) {
                    return null;
                }
                mediaController4.registerCallback(gp4Var);
                return mm7Var;
            case 6:
                fy9.e(obj);
                r45 r45Var = (r45) obj3;
                f89.g(((j55) obj2).b.n().a, false, true, new v5(22, r45Var.a));
                String str2 = r45Var.d;
                if (str2 != null) {
                    try {
                        new File(str2).delete();
                        break;
                    } catch (Throwable unused) {
                    }
                    sv7.a.remove(str2);
                    try {
                        sv7.a(new File(str2)).delete();
                        break;
                    } catch (Throwable unused2) {
                    }
                    rv7 rv7Var = rv7.a;
                    try {
                        rv7.d(str2).delete();
                        break;
                    } catch (Throwable unused3) {
                    }
                }
                return mm7Var;
            case 7:
                gr1 gr1Var3 = (gr1) this.Z;
                fy9.e(obj);
                t7a.e(gr1Var3, null, null, new hr((r43) obj2, (bx6) obj3, z3 ? 1 : 0, i4), 3);
                return mm7Var;
            case 8:
                vw6 vw6Var = (vw6) obj3;
                tw6 tw6Var = (tw6) obj2;
                fy9.e(obj);
                List list3 = (List) this.Z;
                ArrayList arrayList = new ArrayList(ye1.r(list3, 10));
                Iterator it5 = list3.iterator();
                while (it5.hasNext()) {
                    arrayList.add(((ih5) it5.next()).a);
                }
                Set setR0 = df1.r0(arrayList);
                ArrayList arrayList2 = new ArrayList(list3);
                tw6Var.getClass();
                ListIterator listIterator = os9.e(tw6Var).c.listIterator(0);
                while (listIterator.hasNext()) {
                    Object next = listIterator.next();
                    int i5 = i3 + 1;
                    if (i3 < 0) {
                        qz8.q();
                        throw null;
                    }
                    ih5 ih5Var = (ih5) next;
                    if (!setR0.contains(ih5Var.a)) {
                        int size = arrayList2.size();
                        if (i3 > size) {
                            i3 = size;
                        }
                        arrayList2.add(i3, ih5Var);
                        vw6Var.put(ih5Var.a, Boolean.TRUE);
                    }
                    i3 = i5;
                }
                Iterator it6 = setR0.iterator();
                while (it6.hasNext()) {
                    vw6Var.remove(it6.next());
                }
                tw6Var.clear();
                tw6Var.addAll(arrayList2);
                return mm7Var;
            case 9:
                fy9.e(obj);
                String str3 = (String) obj3;
                df1.Y((tw6) this.Z, new m5(str3, 29));
                ((vw6) obj2).remove(str3);
                return mm7Var;
            case 10:
                fy9.e(obj);
                bn6 bn6Var = (bn6) obj2;
                try {
                    InputStream inputStreamOpenInputStream = bn6Var.a.getContentResolver().openInputStream((Uri) obj3);
                    inputStreamOpenInputStream.getClass();
                    try {
                        byte[] bArrD = c8a.d(inputStreamOpenInputStream);
                        inputStreamOpenInputStream.close();
                        byte[] bArr = bz.a;
                        if (bArrD.length > 16) {
                            Iterable ox3Var = new ox3(0, 3, 1);
                            if (!(ox3Var instanceof Collection) || !((Collection) ox3Var).isEmpty()) {
                                Iterator it7 = ox3Var.iterator();
                                while (true) {
                                    if (((nx3) it7).X) {
                                        int iNextInt = ((m91) it7).nextInt();
                                        if (bArrD[iNextInt] != bz.a[iNextInt]) {
                                            str = new String(bArrD, fa1.a);
                                        }
                                    }
                                }
                            }
                            str = bz.b(bArrD);
                        } else {
                            str = new String(bArrD, fa1.a);
                        }
                        g66Var = new JSONObject(str);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            ip8.a(inputStreamOpenInputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    g66Var = new g66(th3);
                }
                JSONObject jSONObject = (JSONObject) (g66Var instanceof g66 ? null : g66Var);
                if (jSONObject == null || !jSONObject.has("sections") || jSONObject.optInt("format") <= 0) {
                    throw new dz(cz.U);
                }
                if (jSONObject.optInt("format") > 1 || jSONObject.optInt("dbVersion") > bn6Var.b.e().h0().r() || jSONObject.optLong("versionCode") > 209) {
                    throw new dz(cz.V);
                }
                return new cn6(jSONObject);
            case 11:
                fy9.e(obj);
                g77 g77Var = ir6.f;
                if (((ir6) obj2).a() != er6.X) {
                    return null;
                }
                try {
                    Object objInvoke = ((Method) ir6.f.getValue()).invoke(null, new String[]{"sh", "-c", (String) obj3}, null, null);
                    objInvoke.getClass();
                    br6 br6Var = (br6) objInvoke;
                    InputStream inputStream = br6Var.getInputStream();
                    inputStream.getClass();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, fa1.a), 8192);
                    try {
                        g66Var2 = gaa.c(bufferedReader);
                        bufferedReader.close();
                        int iWaitFor = br6Var.waitFor();
                        br6Var.destroy();
                        if (iWaitFor != 0) {
                            g66Var2 = null;
                        }
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            ip8.a(bufferedReader, th4);
                            throw th5;
                        }
                    }
                } catch (Throwable th6) {
                    g66Var2 = new g66(th6);
                }
                if (g66Var2 instanceof g66) {
                    return null;
                }
                return g66Var2;
            default:
                fy9.e(obj);
                if (!((Boolean) ((oy4) this.Z).getValue()).booleanValue()) {
                    float fFloatValue = ((Number) ((oy4) obj2).getValue()).floatValue();
                    float f = wt6.a;
                    ((oy4) obj3).setValue(Float.valueOf(fFloatValue));
                }
                return mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wc3(Object obj, Object obj2, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = obj;
        this.b0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wc3(Object obj, Object obj2, Object obj3, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = obj;
        this.a0 = obj2;
        this.b0 = obj3;
    }
}

package defpackage;

import androidx.appcompat.widget.ActionBarContextView;
import java.net.Inet4Address;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements ou7 {
    public boolean a;
    public int b;
    public Object c;

    /* JADX WARN: Code duplicated, block: B:34:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static final Object d(f fVar, y82 y82Var, u00 u00Var) {
        y24 y24Var;
        LinkedHashMap linkedHashMap;
        y82 y82Var2;
        byte bG;
        f fVar2;
        h0 h0Var;
        h0 h0Var2 = (h0) fVar.c;
        if (u00Var instanceof y24) {
            y24Var = (y24) u00Var;
            int i = y24Var.e0;
            if ((i & Integer.MIN_VALUE) != 0) {
                y24Var.e0 = i - Integer.MIN_VALUE;
            } else {
                y24Var = new y24(fVar, u00Var);
            }
        } else {
            y24Var = new y24(fVar, u00Var);
        }
        Object obj = y24Var.c0;
        int i2 = y24Var.e0;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i4 = y24Var.b0;
            String str = y24Var.a0;
            linkedHashMap = y24Var.Z;
            fVar2 = y24Var.Y;
            y82Var2 = y24Var.X;
            fy9.e(obj);
            linkedHashMap.put(str, (z14) obj);
            bG = ((h0) fVar2.c).g();
            if (bG == 4) {
                i3 = i4;
                fVar = fVar2;
            } else if (bG != 7) {
                h0.r((h0) fVar2.c, "Expected end of the object or comma", 0, null, 6);
                throw null;
            }
            h0Var = (h0) fVar2.c;
            if (bG == 6) {
                h0Var.h((byte) 7);
            } else if (bG == 4) {
                w6a.c(h0Var, "object");
                throw null;
            }
            return new o24(linkedHashMap);
        }
        fy9.e(obj);
        byte bH = h0Var2.h((byte) 6);
        if (h0Var2.w() == 4) {
            h0.r(h0Var2, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        linkedHashMap = new LinkedHashMap();
        y82Var2 = y82Var;
        bG = bH;
        h0 h0Var3 = (h0) fVar.c;
        if (!h0Var3.d()) {
            fVar2 = fVar;
            h0Var = (h0) fVar2.c;
            if (bG == 6) {
                h0Var.h((byte) 7);
            } else if (bG == 4) {
                w6a.c(h0Var, "object");
                throw null;
            }
            return new o24(linkedHashMap);
        }
        String strM = fVar.a ? h0Var3.m() : h0Var3.k();
        h0Var3.h((byte) 5);
        y24Var.X = y82Var2;
        y24Var.Y = fVar;
        y24Var.Z = linkedHashMap;
        y24Var.a0 = strM;
        y24Var.b0 = i3;
        y24Var.e0 = 1;
        y82Var2.getClass();
        y82Var2.V = y24Var;
        return hr1.U;
    }

    public static final List m(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return arrayList2;
        }
        if (arrayList2.isEmpty()) {
            return arrayList;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + arrayList.size());
        for (int i = 0; i < Math.max(arrayList.size(), arrayList2.size()); i++) {
            if (i < arrayList.size()) {
                arrayList3.add((kl8) arrayList.get(i));
            }
            if (i < arrayList2.size()) {
                arrayList3.add((kl8) arrayList2.get(i));
            }
        }
        return arrayList3;
    }

    @Override // defpackage.ou7
    public void a() {
        if (this.a) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.c;
        actionBarContextView.c0 = null;
        super/*android.view.View*/.setVisibility(this.b);
    }

    @Override // defpackage.ou7
    public void b() {
        this.a = true;
    }

    @Override // defpackage.ou7
    public void c() {
        super/*android.view.View*/.setVisibility(0);
        this.a = false;
    }

    public z14 e() {
        z14 o24Var;
        Object obj;
        h0 h0Var = (h0) this.c;
        byte bW = h0Var.w();
        if (bW == 1) {
            return g(true);
        }
        if (bW == 0) {
            return g(false);
        }
        if (bW != 6) {
            if (bW == 8) {
                return f();
            }
            h0.r(h0Var, "Cannot read Json element because of unexpected ".concat(ny9.e(bW)), 0, null, 6);
            throw null;
        }
        int i = this.b + 1;
        this.b = i;
        if (i == 200) {
            x24 x24Var = new x24(this, null);
            y82 y82Var = new y82();
            y82Var.U = x24Var;
            y82Var.V = y82Var;
            hr1 hr1Var = m69.a;
            y82Var.W = hr1Var;
            while (true) {
                obj = y82Var.W;
                rp1 rp1Var = y82Var.V;
                if (rp1Var == null) {
                    break;
                }
                if (oz3.d(hr1Var, obj)) {
                    try {
                        x24 x24Var2 = y82Var.U;
                        qj7.f(3, x24Var2);
                        x24 x24Var3 = new x24(x24Var2.Y, rp1Var);
                        x24Var3.X = y82Var;
                        Object objX = x24Var3.x(mm7.a);
                        if (objX != hr1.U) {
                            rp1Var.j(objX);
                        }
                    } catch (Throwable th) {
                        rp1Var.j(new g66(th));
                    }
                } else {
                    y82Var.W = hr1Var;
                    rp1Var.j(obj);
                }
            }
            fy9.e(obj);
            o24Var = (z14) obj;
        } else {
            byte bH = h0Var.h((byte) 6);
            if (h0Var.w() == 4) {
                h0.r(h0Var, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (h0Var.d()) {
                String strM = this.a ? h0Var.m() : h0Var.k();
                h0Var.h((byte) 5);
                linkedHashMap.put(strM, e());
                bH = h0Var.g();
                if (bH != 4) {
                    if (bH == 7) {
                        break;
                    }
                    h0.r(h0Var, "Expected end of the object or comma", 0, null, 6);
                    throw null;
                }
            }
            if (bH == 6) {
                h0Var.h((byte) 7);
            } else if (bH == 4) {
                w6a.c(h0Var, "object");
                throw null;
            }
            o24Var = new o24(linkedHashMap);
        }
        this.b--;
        return o24Var;
    }

    public k14 f() {
        h0 h0Var = (h0) this.c;
        byte bG = h0Var.g();
        if (h0Var.w() == 4) {
            h0.r(h0Var, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (h0Var.d()) {
            arrayList.add(e());
            bG = h0Var.g();
            if (bG != 4) {
                boolean z = bG == 9;
                int i = h0Var.V;
                if (!z) {
                    h0.r(h0Var, "Expected end of the array or comma", i, null, 4);
                    throw null;
                }
            }
        }
        if (bG == 8) {
            h0Var.h((byte) 9);
        } else if (bG == 4) {
            w6a.c(h0Var, "array");
            throw null;
        }
        return new k14(arrayList);
    }

    public s24 g(boolean z) {
        h0 h0Var = (h0) this.c;
        String strM = (this.a || !z) ? h0Var.m() : h0Var.k();
        return (z || !oz3.d(strM, "null")) ? new i24(strM, z) : l24.INSTANCE;
    }

    public boolean h() {
        return this.b < ((List) this.c).size();
    }

    public boolean i() {
        if (!h()) {
            return false;
        }
        this.b++;
        return h();
    }

    public SocketAddress j() {
        if (h()) {
            return ((kl8) ((List) this.c).get(this.b)).b;
        }
        ev2.r("Index is past the end of the address group list");
        return null;
    }

    public void k(List list) {
        List listM;
        c89.n(list, "newGroups");
        if (this.a) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Boolean bool = null;
            for (int i = 0; i < list.size(); i++) {
                rb8 rb8Var = (rb8) list.get(i);
                int i2 = 0;
                while (true) {
                    List list2 = rb8Var.a;
                    fa8 fa8Var = rb8Var.b;
                    if (i2 < list2.size()) {
                        SocketAddress socketAddress = (SocketAddress) rb8Var.a.get(i2);
                        if ((socketAddress instanceof InetSocketAddress) && (((InetSocketAddress) socketAddress).getAddress() instanceof Inet4Address)) {
                            if (bool == null) {
                                bool = Boolean.FALSE;
                            }
                            arrayList.add(new kl8(fa8Var, socketAddress));
                        } else {
                            if (bool == null) {
                                bool = Boolean.TRUE;
                            }
                            arrayList2.add(new kl8(fa8Var, socketAddress));
                        }
                        i2++;
                    }
                }
            }
            listM = (bool == null || !bool.booleanValue()) ? m(arrayList, arrayList2) : m(arrayList2, arrayList);
        } else {
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < list.size(); i3++) {
                rb8 rb8Var2 = (rb8) list.get(i3);
                for (int i4 = 0; i4 < rb8Var2.a.size(); i4++) {
                    arrayList3.add(new kl8(rb8Var2.b, (SocketAddress) rb8Var2.a.get(i4)));
                }
            }
            listM = arrayList3;
        }
        this.c = listM;
        this.b = 0;
    }

    public boolean l(SocketAddress socketAddress) {
        c89.n(socketAddress, "needle");
        for (int i = 0; i < ((List) this.c).size(); i++) {
            if (((kl8) ((List) this.c).get(i)).b.equals(socketAddress)) {
                this.b = i;
                return true;
            }
        }
        return false;
    }
}

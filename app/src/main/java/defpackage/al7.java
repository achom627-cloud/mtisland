package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class al7 {
    public static final no7 k;
    public String a;
    public boolean b;
    public int c;
    public cl7 d;
    public String e;
    public String f;
    public String g;
    public List h;
    public ci5 i;
    public kl0 j;

    static {
        al7 al7Var = new al7();
        bl7.c(al7Var, "http://localhost");
        k = al7Var.b();
    }

    public al7() {
        bi5.b.getClass();
        nr2 nr2Var = ai5.b;
        nr2Var.getClass();
        this.a = "";
        this.b = false;
        this.c = 0;
        this.d = null;
        this.e = null;
        this.f = null;
        dt dtVar = je1.a;
        Charset charset = fa1.a;
        charset.getClass();
        byte[] bArrI = u6a.i("", charset);
        StringBuilder sb = new StringBuilder(bArrI.length);
        for (byte b : bArrI) {
            if (b == 32) {
                sb.append("%20");
            } else if (je1.a.a(b) || je1.c.a(b)) {
                sb.append((char) b);
            } else {
                je1.a(sb, b);
            }
        }
        this.g = sb.toString();
        kr2 kr2Var = kr2.U;
        this.h = new ArrayList(ye1.r(kr2Var, 10));
        ij3 ij3Var = new ij3(1);
        for (String str : nr2Var.names()) {
            List<String> listB = nr2Var.b(str);
            listB = listB == null ? kr2Var : listB;
            String strF = je1.f(str, false);
            ArrayList arrayList = new ArrayList(ye1.r(listB, 10));
            for (String str2 : listB) {
                str2.getClass();
                arrayList.add(je1.f(str2, true));
            }
            ij3Var.d(strF, arrayList);
        }
        this.i = ij3Var;
        this.j = new kl0((ci5) ij3Var);
    }

    public final void a() {
        if (this.a.length() <= 0 && !d().U.equals("file")) {
            no7 no7Var = k;
            this.a = no7Var.U;
            if (this.d == null) {
                this.d = no7Var.a0;
            }
            if (this.c == 0) {
                f(no7Var.V);
            }
        }
    }

    public final no7 b() {
        a();
        cl7 cl7Var = this.d;
        String str = this.a;
        int i = this.c;
        List list = this.h;
        ArrayList arrayList = new ArrayList(ye1.r(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(je1.d((String) it.next()));
        }
        bi5 bi5VarB = x58.b((ci5) this.j.b);
        String strE = je1.e(0, 0, 15, this.g);
        String str2 = this.e;
        String strD = str2 != null ? je1.d(str2) : null;
        String str3 = this.f;
        return new no7(cl7Var, str, i, arrayList, bi5VarB, strE, strD, str3 != null ? je1.d(str3) : null, this.b, c());
    }

    public final String c() {
        a();
        StringBuilder sb = new StringBuilder(256);
        b58.d(this, sb);
        return sb.toString();
    }

    public final cl7 d() {
        cl7 cl7Var = this.d;
        if (cl7Var != null) {
            return cl7Var;
        }
        cl7 cl7Var2 = cl7.W;
        return cl7.W;
    }

    public final void e(List list) {
        list.getClass();
        this.h = list;
    }

    public final void f(int i) {
        if (i < 0 || i >= 65536) {
            ev2.g(kq5.n("Port must be between 0 and 65535, or 0 if not set. Provided: ", i));
        } else {
            this.c = i;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(256);
        b58.d(this, sb);
        return sb.toString();
    }
}

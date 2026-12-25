package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lm implements Appendable {
    public final StringBuilder U = new StringBuilder(16);
    public final ArrayList V;

    public lm(nm nmVar) {
        new ArrayList();
        this.V = new ArrayList();
        new ArrayList();
        a(nmVar);
    }

    public final void a(nm nmVar) {
        StringBuilder sb = this.U;
        int length = sb.length();
        sb.append(nmVar.V);
        List list = nmVar.U;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                mm mmVar = (mm) list.get(i);
                this.V.add(new km(mmVar.a, mmVar.b + length, mmVar.c + length, mmVar.d));
            }
        }
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        boolean z = charSequence instanceof nm;
        StringBuilder sb = this.U;
        if (!z) {
            sb.append(charSequence, i, i2);
            return this;
        }
        nm nmVar = (nm) charSequence;
        int length = sb.length();
        sb.append((CharSequence) nmVar.V, i, i2);
        List listA = om.a(nmVar, i, i2, null);
        if (listA != null) {
            int size = listA.size();
            for (int i3 = 0; i3 < size; i3++) {
                mm mmVar = (mm) listA.get(i3);
                this.V.add(new km(mmVar.a, mmVar.b + length, mmVar.c + length, mmVar.d));
            }
        }
        return this;
    }

    public final nm b() {
        StringBuilder sb = this.U;
        String string = sb.toString();
        ArrayList arrayList = this.V;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            km kmVar = (km) arrayList.get(i);
            int length = sb.length();
            int i2 = kmVar.c;
            if (i2 != Integer.MIN_VALUE) {
                length = i2;
            }
            if (length == Integer.MIN_VALUE) {
                wv3.b("Item.end should be set first");
            }
            arrayList2.add(new mm(kmVar.a, kmVar.b, length, kmVar.d));
        }
        return new nm(string, arrayList2);
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence instanceof nm) {
            a((nm) charSequence);
            return this;
        }
        this.U.append(charSequence);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        this.U.append(c);
        return this;
    }
}

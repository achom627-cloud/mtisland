package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cj1 {
    public final List a;
    public final List b;
    public final List c;
    public List d;
    public List e;
    public final g77 f;
    public final g77 g;

    public cj1(List list, List list2, List list3, List list4, List list5) {
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
        this.e = list5;
        final int i = 0;
        this.f = new g77(new x83(this) { // from class: aj1
            public final /* synthetic */ cj1 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i2 = i;
                kr2 kr2Var = kr2.U;
                int i3 = 0;
                cj1 cj1Var = this.V;
                switch (i2) {
                    case 0:
                        List list6 = cj1Var.d;
                        ArrayList arrayList = new ArrayList();
                        int size = list6.size();
                        while (i3 < size) {
                            df1.w(arrayList, (List) ((x83) list6.get(i3)).c());
                            i3++;
                        }
                        cj1Var.d = kr2Var;
                        return arrayList;
                    default:
                        List list7 = cj1Var.e;
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = list7.size();
                        while (i3 < size2) {
                            df1.w(arrayList2, (List) ((x83) list7.get(i3)).c());
                            i3++;
                        }
                        cj1Var.e = kr2Var;
                        return arrayList2;
                }
            }
        });
        final int i2 = 1;
        this.g = new g77(new x83(this) { // from class: aj1
            public final /* synthetic */ cj1 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i3 = i2;
                kr2 kr2Var = kr2.U;
                int i4 = 0;
                cj1 cj1Var = this.V;
                switch (i3) {
                    case 0:
                        List list6 = cj1Var.d;
                        ArrayList arrayList = new ArrayList();
                        int size = list6.size();
                        while (i4 < size) {
                            df1.w(arrayList, (List) ((x83) list6.get(i4)).c());
                            i4++;
                        }
                        cj1Var.d = kr2Var;
                        return arrayList;
                    default:
                        List list7 = cj1Var.e;
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = list7.size();
                        while (i4 < size2) {
                            df1.w(arrayList2, (List) ((x83) list7.get(i4)).c());
                            i4++;
                        }
                        cj1Var.e = kr2Var;
                        return arrayList2;
                }
            }
        });
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ad2 extends RuntimeException {
    public final nk1 U;

    public ad2(nk1 nk1Var) {
        this.U = nk1Var;
        if (nk1Var.b) {
            return;
        }
        int[] iArr = {201, 202, 204, 206, 207, 125, -127, 126665345, 200};
        List list = nk1Var.a;
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            ok1 ok1Var = (ok1) list.get(i);
            if (!bt.e(iArr, ok1Var.a)) {
                if (ok1Var.a == 100) {
                    int i3 = i + 2;
                    if (i3 < size && ((ok1) list.get(i3)).a == 1000) {
                        break;
                    } else {
                        df1.b0(arrayList);
                    }
                } else {
                    arrayList.add(ok1Var);
                }
            }
            i = i2;
        }
        int size2 = arrayList.size();
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[size2];
        for (int i4 = 0; i4 < size2; i4++) {
            stackTraceElementArr[i4] = new StackTraceElement("$$compose", kq5.n("m$", ((ok1) arrayList.get(i4)).a), "SourceFile", 1);
        }
        setStackTrace(stackTraceElementArr);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        nk1 nk1Var = this.U;
        if (!nk1Var.b) {
            return "Composition stack when thrown:";
        }
        StringBuilder sb = new StringBuilder("Composition stack when thrown:\n");
        pd4 pd4VarG = qz8.g();
        List list = nk1Var.a;
        list.getClass();
        fm4 fm4Var = new fm4(list);
        int iB = fm4Var.b();
        for (int i = 0; i < iB; i++) {
            ((ok1) fm4Var.get(i)).getClass();
        }
        pd4 pd4VarF = qz8.f(pd4VarG);
        pd4VarF.getClass();
        fm4 fm4Var2 = new fm4(pd4VarF);
        int iB2 = fm4Var2.b();
        for (int i2 = 0; i2 < iB2; i2++) {
            String str = (String) fm4Var2.get(i2);
            sb.append("\tat ");
            sb.append(str);
            sb.append('\n');
        }
        return sb.toString();
    }
}

package defpackage;

import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.MultiResolutionStreamInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x2a {
    public static final /* synthetic */ int a = 0;
    public static final /* synthetic */ int b = 0;

    public static final InputConfiguration a(String str, List list) {
        list.getClass();
        str.getClass();
        if (list.isEmpty()) {
            ev2.r("Call to create InputConfiguration but list of InputConfigData is empty.");
            return null;
        }
        if (list.size() == 1) {
            dw3 dw3Var = (dw3) df1.F(list);
            return new InputConfiguration(dw3Var.a, dw3Var.b, dw3Var.c);
        }
        ArrayList arrayList = new ArrayList(ye1.r(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            dw3 dw3Var2 = (dw3) it.next();
            arrayList.add(new MultiResolutionStreamInfo(dw3Var2.a, dw3Var2.b, str));
        }
        return new InputConfiguration(arrayList, ((dw3) df1.F(list)).c);
    }
}

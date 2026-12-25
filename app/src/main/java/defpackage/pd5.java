package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pd5 {
    public static final my2[] a = new my2[0];
    public static final my2 b;
    public static final ec8 c;
    public static final ec8 d;

    static {
        my2 my2Var = new my2(1L, "vision.barcode");
        b = my2Var;
        my2 my2Var2 = new my2(1L, "vision.custom.ica");
        my2 my2Var3 = new my2(1L, "vision.face");
        my2 my2Var4 = new my2(1L, "vision.ica");
        my2 my2Var5 = new my2(1L, "vision.ocr");
        my2 my2Var6 = new my2(1L, "mlkit.langid");
        my2 my2Var7 = new my2(1L, "mlkit.nlclassifier");
        my2 my2Var8 = new my2(1L, "tflite_dynamite");
        my2 my2Var9 = new my2(1L, "mlkit.barcode.ui");
        my2 my2Var10 = new my2(1L, "mlkit.smartreply");
        cf cfVar = new cf(12);
        cfVar.x("barcode", my2Var);
        cfVar.x("custom_ica", my2Var2);
        cfVar.x("face", my2Var3);
        cfVar.x("ica", my2Var4);
        cfVar.x("ocr", my2Var5);
        cfVar.x("langid", my2Var6);
        cfVar.x("nlclassifier", my2Var7);
        cfVar.x("tflite_dynamite", my2Var8);
        cfVar.x("barcode_ui", my2Var9);
        cfVar.x("smart_reply", my2Var10);
        h58 h58Var = (h58) cfVar.X;
        if (h58Var != null) {
            throw h58Var.a();
        }
        ec8 ec8VarB = ec8.b(cfVar.V, (Object[]) cfVar.W, cfVar);
        h58 h58Var2 = (h58) cfVar.X;
        if (h58Var2 != null) {
            throw h58Var2.a();
        }
        c = ec8VarB;
        cf cfVar2 = new cf(12);
        cfVar2.x("com.google.android.gms.vision.barcode", my2Var);
        cfVar2.x("com.google.android.gms.vision.custom.ica", my2Var2);
        cfVar2.x("com.google.android.gms.vision.face", my2Var3);
        cfVar2.x("com.google.android.gms.vision.ica", my2Var4);
        cfVar2.x("com.google.android.gms.vision.ocr", my2Var5);
        cfVar2.x("com.google.android.gms.mlkit.langid", my2Var6);
        cfVar2.x("com.google.android.gms.mlkit.nlclassifier", my2Var7);
        cfVar2.x("com.google.android.gms.tflite_dynamite", my2Var8);
        cfVar2.x("com.google.android.gms.mlkit_smartreply", my2Var10);
        h58 h58Var3 = (h58) cfVar2.X;
        if (h58Var3 != null) {
            throw h58Var3.a();
        }
        ec8 ec8VarB2 = ec8.b(cfVar2.V, (Object[]) cfVar2.W, cfVar2);
        h58 h58Var4 = (h58) cfVar2.X;
        if (h58Var4 != null) {
            throw h58Var4.a();
        }
        d = ec8VarB2;
    }

    public static void a(Context context, List list) {
        w5a w5aVarD;
        cf3.b.getClass();
        if (cf3.a(context) < 221500000) {
            Intent intent = new Intent();
            intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
            intent.setAction("com.google.android.gms.vision.DEPENDENCY");
            intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", list));
            intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
            context.sendBroadcast(intent);
            return;
        }
        my2[] my2VarArrB = b(c, list);
        ArrayList arrayList = new ArrayList();
        int i = 1;
        arrayList.add(new op9(my2VarArrB, 1));
        ni9.a("APIs must not be empty.", !arrayList.isEmpty());
        v38 v38Var = new v38(context, v38.j, rm.a, af3.b);
        cn cnVarA = cn.a(arrayList, true);
        if (cnVarA.U.isEmpty()) {
            tu4 tu4Var = new tu4(0, false);
            w5aVarD = new w5a();
            w5aVarD.h(tu4Var);
        } else {
            gv3 gv3Var = new gv3();
            gv3Var.d = new my2[]{sw9.a};
            gv3Var.a = true;
            gv3Var.b = 27304;
            gv3Var.c = new u38(v38Var, cnVarA, i);
            w5aVarD = v38Var.d(0, gv3Var.a());
        }
        fa6 fa6Var = fa6.k0;
        w5aVarD.getClass();
        w5aVarD.a(q87.a, fa6Var);
    }

    public static my2[] b(ec8 ec8Var, List list) {
        my2[] my2VarArr = new my2[list.size()];
        for (int i = 0; i < list.size(); i++) {
            my2 my2Var = (my2) ec8Var.get(list.get(i));
            ni9.e(my2Var);
            my2VarArr[i] = my2Var;
        }
        return my2VarArr;
    }
}

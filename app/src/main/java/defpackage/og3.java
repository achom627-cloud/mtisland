package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class og3 {
    public final ou a = f4a.c(new oz6(null, null, null, null, null, null, null, null, null, null));

    /* JADX WARN: Code duplicated, block: B:64:0x0085  */
    /* JADX WARN: Code duplicated, block: B:73:0x009c  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ad  */
    public static void b(og3 og3Var, p8 p8Var, q8 q8Var, cy cyVar, o03 o03Var, List list, List list2, List list3, Boolean bool, Boolean bool2, Boolean bool3, int i) {
        List list4;
        List list5;
        List list6;
        p8 p8Var2 = (i & 1) != 0 ? null : p8Var;
        q8 q8Var2 = (i & 2) != 0 ? null : q8Var;
        cy cyVar2 = (i & 4) != 0 ? null : cyVar;
        o03 o03Var2 = (i & 8) != 0 ? null : o03Var;
        List list7 = (i & 16) != 0 ? null : list;
        List list8 = (i & 32) != 0 ? null : list2;
        List list9 = (i & 64) != 0 ? null : list3;
        Boolean bool4 = (i & 128) != 0 ? null : bool;
        Boolean bool5 = (i & 256) != 0 ? null : bool2;
        Boolean bool6 = (i & 512) != 0 ? null : bool3;
        ou ouVar = og3Var.a;
        while (true) {
            Object obj = ouVar.a;
            oz6 oz6Var = (oz6) obj;
            p8 p8Var3 = p8Var2 == null ? oz6Var.a : p8Var2;
            q8 q8Var3 = q8Var2 == null ? oz6Var.b : q8Var2;
            cy cyVar3 = cyVar2 == null ? oz6Var.c : cyVar2;
            Boolean bool7 = bool6;
            o03 o03Var3 = o03Var2 == null ? oz6Var.d : o03Var2;
            if (list7 == null) {
                list4 = oz6Var.e;
            } else {
                list4 = list7.isEmpty() ? null : list7;
                if (list4 == null) {
                    list4 = oz6Var.e;
                }
            }
            if (list8 == null) {
                list5 = oz6Var.f;
            } else {
                list5 = list8.isEmpty() ? null : list8;
                if (list5 == null) {
                    list5 = oz6Var.f;
                }
            }
            if (list9 == null) {
                list6 = oz6Var.g;
            } else {
                list6 = list9.isEmpty() ? null : list9;
                if (list6 == null) {
                    list6 = oz6Var.g;
                }
            }
            Boolean bool8 = bool4 == null ? oz6Var.h : bool4;
            Boolean bool9 = bool5 == null ? oz6Var.i : bool5;
            Boolean bool10 = bool7 == null ? oz6Var.j : bool7;
            oz6Var.getClass();
            if (ouVar.a(obj, new oz6(p8Var3, q8Var3, cyVar3, o03Var3, list4, list5, list6, bool8, bool9, bool10))) {
                return;
            } else {
                bool6 = bool7;
            }
        }
    }

    public final LinkedHashMap a() {
        oz6 oz6Var = (oz6) this.a.a;
        oz6Var.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        p8 p8Var = oz6Var.a;
        if (p8Var != null) {
            int i = p8Var.a;
            CaptureRequest.Key key = CaptureRequest.CONTROL_AE_MODE;
            key.getClass();
            linkedHashMap.put(key, Integer.valueOf(i));
        }
        q8 q8Var = oz6Var.b;
        if (q8Var != null) {
            int i2 = q8Var.a;
            CaptureRequest.Key key2 = CaptureRequest.CONTROL_AF_MODE;
            key2.getClass();
            linkedHashMap.put(key2, Integer.valueOf(i2));
        }
        cy cyVar = oz6Var.c;
        if (cyVar != null) {
            int i3 = cyVar.a;
            CaptureRequest.Key key3 = CaptureRequest.CONTROL_AWB_MODE;
            key3.getClass();
            linkedHashMap.put(key3, Integer.valueOf(i3));
        }
        o03 o03Var = oz6Var.d;
        if (o03Var != null) {
            int i4 = o03Var.a;
            CaptureRequest.Key key4 = CaptureRequest.FLASH_MODE;
            key4.getClass();
            linkedHashMap.put(key4, Integer.valueOf(i4));
        }
        List list = oz6Var.e;
        if (list != null) {
            CaptureRequest.Key key5 = CaptureRequest.CONTROL_AE_REGIONS;
            key5.getClass();
            linkedHashMap.put(key5, list.toArray(new MeteringRectangle[0]));
        }
        List list2 = oz6Var.f;
        if (list2 != null) {
            CaptureRequest.Key key6 = CaptureRequest.CONTROL_AF_REGIONS;
            key6.getClass();
            linkedHashMap.put(key6, list2.toArray(new MeteringRectangle[0]));
        }
        List list3 = oz6Var.g;
        if (list3 != null) {
            CaptureRequest.Key key7 = CaptureRequest.CONTROL_AWB_REGIONS;
            key7.getClass();
            linkedHashMap.put(key7, list3.toArray(new MeteringRectangle[0]));
        }
        Boolean bool = oz6Var.h;
        if (bool != null) {
            CaptureRequest.Key key8 = CaptureRequest.CONTROL_AE_LOCK;
            key8.getClass();
            linkedHashMap.put(key8, bool);
        }
        Boolean bool2 = oz6Var.j;
        if (bool2 != null) {
            CaptureRequest.Key key9 = CaptureRequest.CONTROL_AWB_LOCK;
            key9.getClass();
            linkedHashMap.put(key9, bool2);
        }
        return linkedHashMap;
    }
}

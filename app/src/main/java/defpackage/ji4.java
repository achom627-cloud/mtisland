package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ji4 {
    public HashMap c;
    public HashMap d;
    public float e;
    public HashMap f;
    public ArrayList g;
    public hy6 h;
    public wg4 i;
    public ArrayList j;
    public Rect k;
    public float l;
    public float m;
    public float n;
    public final o83 a = new o83(16);
    public final HashSet b = new HashSet();
    public int o = 0;

    public final void a(String str) {
        dg4.a(str);
        this.b.add(str);
    }

    public final float b() {
        return (long) (((this.m - this.l) / this.n) * 1000.0f);
    }

    public final Map c() {
        float fB = pq7.b();
        if (fB != this.e) {
            for (Map.Entry entry : this.d.entrySet()) {
                HashMap map = this.d;
                String str = (String) entry.getKey();
                yi4 yi4Var = (yi4) entry.getValue();
                float f = this.e / fB;
                int i = (int) (yi4Var.a * f);
                int i2 = (int) (yi4Var.b * f);
                yi4 yi4Var2 = new yi4(i, i2, yi4Var.c, yi4Var.d, yi4Var.e);
                Bitmap bitmap = yi4Var.f;
                if (bitmap != null) {
                    yi4Var2.f = Bitmap.createScaledBitmap(bitmap, i, i2, true);
                }
                map.put(str, yi4Var2);
            }
        }
        this.e = fB;
        return this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sb.append(((w54) obj).a("\t"));
        }
        return sb.toString();
    }
}

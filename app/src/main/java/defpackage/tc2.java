package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tc2 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public Object f;
    public Serializable g;

    public tc2(Context context, i86 i86Var, i58 i58Var) {
        int i = fr8.W;
        this.g = ls8.d0;
        this.b = context;
        this.c = i86Var;
        this.d = i58Var;
        this.e = new b9a(this, true);
        this.f = new b9a(this, false);
    }

    public FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            ((lv5) this.c).m();
            return null;
        }
    }

    public void b(int i, IOException iOException) {
        ((Executor) this.b).execute(new mg0(this, i, iOException, 3));
    }

    public tc2(AssetManager assetManager, Executor executor, lv5 lv5Var, String str, File file) {
        this.a = false;
        this.b = executor;
        this.c = lv5Var;
        this.e = str;
        this.d = file;
    }
}

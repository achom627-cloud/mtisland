package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class e34 extends tz2 {
    @Override // defpackage.tz2
    public final List E(aj5 aj5Var) throws IOException {
        File file = aj5Var.toFile();
        String[] list = file.list();
        if (list == null) {
            if (file.exists()) {
                b66.k(aj5Var, "failed to list ");
                return null;
            }
            ev2.n(aj5Var, "no such file: ");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            str.getClass();
            arrayList.add(aj5Var.e(str));
        }
        bf1.s(arrayList);
        return arrayList;
    }

    @Override // defpackage.tz2
    public kz2 G(aj5 aj5Var) {
        aj5Var.getClass();
        File file = aj5Var.toFile();
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        long jLastModified = file.lastModified();
        long length = file.length();
        if (!zIsFile && !zIsDirectory && jLastModified == 0 && length == 0 && !file.exists()) {
            return null;
        }
        return new kz2(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null);
    }

    @Override // defpackage.tz2
    public final d34 I(aj5 aj5Var) {
        return new d34(false, new RandomAccessFile(aj5Var.toFile(), "r"));
    }

    @Override // defpackage.tz2
    public final d34 Q(aj5 aj5Var) {
        aj5Var.getClass();
        return new d34(true, new RandomAccessFile(aj5Var.toFile(), "rw"));
    }

    @Override // defpackage.tz2
    public final ft6 R(aj5 aj5Var, boolean z) throws IOException {
        aj5Var.getClass();
        if (!z || !z(aj5Var)) {
            return new we5(new FileOutputStream(aj5Var.toFile(), false), new cf7());
        }
        throw new IOException(aj5Var + " already exists.");
    }

    @Override // defpackage.tz2
    public final ix6 T(aj5 aj5Var) {
        aj5Var.getClass();
        return new mw3(new FileInputStream(aj5Var.toFile()), cf7.d);
    }

    @Override // defpackage.tz2
    public final ft6 g(aj5 aj5Var) {
        aj5Var.getClass();
        return new we5(new FileOutputStream(aj5Var.toFile(), true), new cf7());
    }

    @Override // defpackage.tz2
    public void h(aj5 aj5Var, aj5 aj5Var2) throws IOException {
        aj5Var.getClass();
        aj5Var2.getClass();
        if (aj5Var.toFile().renameTo(aj5Var2.toFile())) {
            return;
        }
        throw new IOException("failed to move " + aj5Var + " to " + aj5Var2);
    }

    @Override // defpackage.tz2
    public final void r(aj5 aj5Var) throws IOException {
        aj5Var.getClass();
        if (aj5Var.toFile().mkdir()) {
            return;
        }
        kz2 kz2VarG = G(aj5Var);
        if (kz2VarG == null || !kz2VarG.c) {
            b66.k(aj5Var, "failed to create directory: ");
        }
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }

    @Override // defpackage.tz2
    public final void v(aj5 aj5Var) throws IOException {
        aj5Var.getClass();
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File file = aj5Var.toFile();
        if (file.delete() || !file.exists()) {
            return;
        }
        b66.k(aj5Var, "failed to delete ");
    }
}

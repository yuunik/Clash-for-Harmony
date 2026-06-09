package com.github.kr328.clash.app.main.profiles.creator;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import com.github.kr328.clash.app.shell.ShellFile;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class CreateSpec {

    public final class FileSpec extends CreateSpec {
        public final ShellFile file;

        public FileSpec(ShellFile shellFile) {
            this.file = shellFile;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof FileSpec) && UnsignedKt.areEqual(this.file, ((FileSpec) obj).file);
        }

        public final int hashCode() {
            return this.file.hashCode();
        }

        public final String toString() {
            return "FileSpec(file=" + this.file + ")";
        }
    }

    public final class URLSpec extends CreateSpec {
        public final String url;

        public URLSpec(String str) {
            this.url = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof URLSpec) && UnsignedKt.areEqual(this.url, ((URLSpec) obj).url);
        }

        public final int hashCode() {
            return this.url.hashCode();
        }

        public final String toString() {
            return _BOUNDARY$$ExternalSyntheticOutline0.m(new StringBuilder("URLSpec(url="), this.url, ")");
        }
    }
}

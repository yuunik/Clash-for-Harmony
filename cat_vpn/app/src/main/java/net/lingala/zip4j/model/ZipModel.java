package net.lingala.zip4j.model;

import androidx.compose.ui.platform.WeakCache;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ZipModel implements Cloneable {
    public final WeakCache centralDirectory;
    public final EndOfCentralDirectoryRecord endOfCentralDirectoryRecord;
    public boolean isZip64Format;
    public final ArrayList localFileHeaders = new ArrayList();
    public Zip64EndOfCentralDirectoryLocator zip64EndOfCentralDirectoryLocator;
    public Zip64EndOfCentralDirectoryRecord zip64EndOfCentralDirectoryRecord;

    public ZipModel() {
        new ArrayList();
        this.centralDirectory = new WeakCache(11);
        this.endOfCentralDirectoryRecord = new EndOfCentralDirectoryRecord();
        this.zip64EndOfCentralDirectoryLocator = new Zip64EndOfCentralDirectoryLocator();
        this.zip64EndOfCentralDirectoryRecord = new Zip64EndOfCentralDirectoryRecord();
        this.isZip64Format = false;
    }

    public final Object clone() {
        return super.clone();
    }
}
